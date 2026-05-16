from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import StrOutputParser
from langchain_text_splitters import RecursiveCharacterTextSplitter
from config import LLAMACPP_BASE_URL, LLAMACPP_MODEL


SUMMARY_PROMPT = """请为以下文章内容生成一段摘要。

要求：
1. 摘要长度控制在{max_length}字以内
2. 提炼文章的核心观点和关键信息
3. 语言简洁精炼
4. 直接输出摘要内容，不要加任何解释说明

文章内容：
{content}

摘要："""

MAP_PROMPT = """请为以下文章片段生成一段简短摘要，不超过100字：

{content}

片段摘要："""

REDUCE_PROMPT = """以下是一篇文章各片段的摘要，请将它们合并为一段完整的文章摘要，不超过{max_length}字：

{summaries}

完整摘要："""


def get_llm(temperature: float = 0.3):
    return ChatOpenAI(
        base_url=LLAMACPP_BASE_URL,
        model=LLAMACPP_MODEL,
        temperature=temperature,
        api_key="not-needed",
        timeout=600,
    )


async def generate_summary(content: str, max_length: int = 200) -> str:
    if len(content) < 500:
        llm = get_llm()
        prompt = ChatPromptTemplate.from_template(SUMMARY_PROMPT)
        chain = prompt | llm | StrOutputParser()
        result = await chain.ainvoke({"content": content, "max_length": max_length})
        return result

    return await _map_reduce_summary(content, max_length)


async def _map_reduce_summary(content: str, max_length: int = 200) -> str:
    llm = get_llm()
    text_splitter = RecursiveCharacterTextSplitter(
        chunk_size=800,
        chunk_overlap=100,
        separators=["\n\n", "\n", "。", "！", "？", "；", "，", " ", ""],
    )
    chunks = text_splitter.split_text(content)

    map_prompt = ChatPromptTemplate.from_template(MAP_PROMPT)
    map_chain = map_prompt | llm | StrOutputParser()

    summaries = []
    for chunk in chunks:
        summary = await map_chain.ainvoke({"content": chunk})
        summaries.append(summary)

    combined = "\n\n".join(summaries)
    reduce_prompt = ChatPromptTemplate.from_template(REDUCE_PROMPT)
    reduce_chain = reduce_prompt | llm | StrOutputParser()
    result = await reduce_chain.ainvoke({
        "summaries": combined,
        "max_length": max_length,
    })
    return result
