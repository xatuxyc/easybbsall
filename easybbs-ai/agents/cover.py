import dashscope
from dashscope import ImageSynthesis
from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import StrOutputParser
from config import LLAMACPP_BASE_URL, LLAMACPP_MODEL, DASHSCOPE_API_KEY


COVER_PROMPT_PROMPT = """你是一位专业的AI绘画提示词工程师。请根据以下文章的标题和内容，生成一段用于AI绘画的英文提示词（prompt），用于生成文章封面图。

要求：
1. 提示词必须是英文
2. 风格偏向现代简约、科技感或文艺风格
3. 不要出现文字、字母或数字
4. 构图要美观，适合作为文章封面
5. 只输出提示词本身，不要加任何解释

文章标题：{title}
文章内容摘要：{content}

英文提示词："""


def get_llm(temperature: float = 0.8):
    return ChatOpenAI(
        base_url=LLAMACPP_BASE_URL,
        model=LLAMACPP_MODEL,
        temperature=temperature,
        api_key="not-needed",
        request_timeout=600,
    )


async def generate_cover_prompt(title: str, content: str) -> str:
    llm = get_llm()
    prompt = ChatPromptTemplate.from_template(COVER_PROMPT_PROMPT)
    chain = prompt | llm | StrOutputParser()
    truncated = content[:500] if len(content) > 500 else content
    result = await chain.ainvoke({"title": title, "content": truncated})
    return result.strip()


async def generate_cover_image(prompt: str) -> str:
    dashscope.api_key = DASHSCOPE_API_KEY
    rsp = ImageSynthesis.call(
        model="wanx-v1",
        prompt=prompt,
        n=1,
        size="1024*576",
    )
    if rsp.status_code == 200:
        return rsp.output.results[0].url
    else:
        raise RuntimeError(
            f"Image generation failed: code={rsp.status_code}, "
            f"message={rsp.message}"
        )


async def generate_cover(title: str, content: str) -> tuple:
    prompt = await generate_cover_prompt(title, content)
    image_url = await generate_cover_image(prompt)
    return image_url, prompt
