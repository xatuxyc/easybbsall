from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import StrOutputParser
from config import LLAMACPP_BASE_URL, LLAMACPP_MODEL
from services.vector_store import get_vector_store


QUERY_REWRITE_PROMPT = """你是一位搜索优化专家。请将用户的搜索查询改写为更适合语义搜索的形式。

要求：
1. 扩展同义词和相关术语
2. 保持原始搜索意图
3. 输出3-5个改写后的搜索查询，每行一个
4. 不要加编号或其他解释

原始查询：{query}

改写后的搜索查询："""


def get_llm(temperature: float = 0.3):
    return ChatOpenAI(
        base_url=LLAMACPP_BASE_URL,
        model=LLAMACPP_MODEL,
        temperature=temperature,
        api_key="not-needed",
        timeout=600,
    )


async def semantic_search(query: str, top_k: int = 10) -> list:
    vector_store = get_vector_store()
    if vector_store is None:
        return []

    llm = get_llm()
    rewrite_prompt = ChatPromptTemplate.from_template(QUERY_REWRITE_PROMPT)
    rewrite_chain = rewrite_prompt | llm | StrOutputParser()
    rewritten = await rewrite_chain.ainvoke({"query": query})
    queries = [query] + [q.strip() for q in rewritten.strip().split("\n") if q.strip()]

    all_results = {}
    for q in queries:
        docs = vector_store.similarity_search_with_score(q, k=top_k)
        for doc, score in docs:
            aid = doc.metadata.get("article_id", "")
            if aid:
                if aid not in all_results or score < all_results[aid]["score"]:
                    all_results[aid] = {
                        "article_id": aid,
                        "title": doc.metadata.get("title", ""),
                        "score": float(score),
                    }

    sorted_results = sorted(all_results.values(), key=lambda x: x["score"])
    return sorted_results[:top_k]
