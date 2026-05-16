from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import StrOutputParser
from config import LLAMACPP_BASE_URL, LLAMACPP_MODEL


def get_llm(streaming: bool = False, temperature: float = 0.7):
    return ChatOpenAI(
        base_url=LLAMACPP_BASE_URL,
        model=LLAMACPP_MODEL,
        temperature=temperature,
        api_key="not-needed",
        request_timeout=600,
    )


POLISH_PROMPT = """你是一位专业的中文内容润色编辑。请对以下文章内容进行润色优化。

润色要求：
1. 修正语法错误和错别字
2. 优化句子结构和表达方式，使其更加流畅
3. 保持原文的核心意思和风格不变
4. 风格倾向：{style}
5. 不要添加原文中没有的内容
6. 直接输出润色后的内容，不要加任何解释说明

原文内容：
{content}

请输出润色后的内容："""


async def polish_content(content: str, style: str = "professional") -> str:
    llm = get_llm(temperature=0.5)
    prompt = ChatPromptTemplate.from_template(POLISH_PROMPT)
    chain = prompt | llm | StrOutputParser()
    result = await chain.ainvoke({"content": content, "style": style})
    return result


async def polish_content_stream(content: str, style: str = "professional"):
    llm = get_llm(streaming=True, temperature=0.5)
    prompt = ChatPromptTemplate.from_template(POLISH_PROMPT)
    chain = prompt | llm | StrOutputParser()
    async for chunk in chain.astream({"content": content, "style": style}):
        yield chunk
