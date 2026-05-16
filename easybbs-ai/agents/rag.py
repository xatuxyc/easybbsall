import json
from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate, MessagesPlaceholder
from langchain_core.output_parsers import StrOutputParser
from langchain_core.messages import HumanMessage, AIMessage
from config import LLAMACPP_BASE_URL, LLAMACPP_MODEL
from services.vector_store import get_vector_store


RAG_SYSTEM_PROMPT = """你是 EasyBbs 论坛的智能助手。你的职责是基于论坛中的文章内容回答用户的问题。

回答规则：
1. 只基于提供的参考内容回答问题，不要编造信息
2. 如果参考内容中没有相关信息，请诚实告知用户
3. 回答时请引用来源文章的标题
4. 用中文回答，语言简洁清晰
5. 如果用户的问题与论坛内容无关，请礼貌说明你只能回答与论坛内容相关的问题"""

RAG_HUMAN_PROMPT = """参考内容：
{context}

用户问题：{question}

请基于以上参考内容回答问题："""


def get_llm(streaming: bool = False, temperature: float = 0.5):
    return ChatOpenAI(
        base_url=LLAMACPP_BASE_URL,
        model=LLAMACPP_MODEL,
        streaming=streaming,
        temperature=temperature,
        api_key="not-needed",
        timeout=600,
    )


def _build_context(docs: list) -> str:
    parts = []
    for i, doc in enumerate(docs, 1):
        title = doc.metadata.get("title", "未知标题")
        content = doc.page_content[:300]
        parts.append(f"[来源{i}] 标题：{title}\n内容：{content}")
    return "\n\n".join(parts)


_conversation_histories: dict = {}


def _get_history(session_id: str) -> list:
    return _conversation_histories.get(session_id, [])


def _append_history(session_id: str, human: str, ai: str):
    if session_id not in _conversation_histories:
        _conversation_histories[session_id] = []
    history = _conversation_histories[session_id]
    history.append(HumanMessage(content=human))
    history.append(AIMessage(content=ai))
    if len(history) > 20:
        _conversation_histories[session_id] = history[-20:]


async def rag_chat(query: str, session_id: str, top_k: int = 5) -> dict:
    vector_store = get_vector_store()
    docs = []
    if vector_store is not None:
        docs = vector_store.similarity_search(query, k=top_k)

    context = _build_context(docs)
    history = _get_history(session_id)

    messages = [
        ("system", RAG_SYSTEM_PROMPT),
        ("human", RAG_HUMAN_PROMPT),
    ]
    if history:
        messages.insert(1, MessagesPlaceholder("history"))

    prompt = ChatPromptTemplate.from_messages(messages)

    llm = get_llm()
    chain = prompt | llm | StrOutputParser()

    invoke_params = {
        "question": query,
        "context": context,
    }
    if history:
        invoke_params["history"] = history

    answer = await chain.ainvoke(invoke_params)

    _append_history(session_id, query, answer)

    sources = []
    seen = set()
    for doc in docs:
        aid = doc.metadata.get("article_id", "")
        if aid and aid not in seen:
            seen.add(aid)
            sources.append({
                "article_id": aid,
                "title": doc.metadata.get("title", ""),
                "score": 0.0,
            })

    return {"answer": answer, "sources": sources}


async def rag_chat_stream(query: str, session_id: str, top_k: int = 5):
    vector_store = get_vector_store()
    docs = []
    if vector_store is not None:
        docs = vector_store.similarity_search(query, k=top_k)

    context = _build_context(docs)
    history = _get_history(session_id)

    messages = [
        ("system", RAG_SYSTEM_PROMPT),
        ("human", RAG_HUMAN_PROMPT),
    ]
    if history:
        messages.insert(1, MessagesPlaceholder("history"))

    prompt = ChatPromptTemplate.from_messages(messages)

    llm = get_llm(streaming=True)
    chain = prompt | llm | StrOutputParser()

    invoke_params = {
        "question": query,
        "context": context,
    }
    if history:
        invoke_params["history"] = history

    full_answer = ""
    async for chunk in chain.astream(invoke_params):
        full_answer += chunk
        yield chunk

    _append_history(session_id, query, full_answer)
