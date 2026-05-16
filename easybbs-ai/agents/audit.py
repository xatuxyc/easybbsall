import json
from langchain_openai import ChatOpenAI
from langchain_core.prompts import ChatPromptTemplate
from langchain_core.output_parsers import StrOutputParser
from config import LLAMACPP_BASE_URL, LLAMACPP_MODEL


AUDIT_PROMPT = """你是一位专业的内容审核员。请对以下{content_type}内容进行多维度审核。

审核维度：
1. 敏感词检测：是否包含违禁词、敏感词
2. 内容合规性：是否涉及暴力、色情、政治敏感、违法广告等
3. 内容质量：文章结构是否完整、表达是否清晰、是否有实质内容

请严格按照以下JSON格式输出审核结果（不要输出其他任何内容）：
{{
    "passed": true或false,
    "risk_level": "low/medium/high",
    "reason": "审核原因说明",
    "quality_score": 0到100的整数,
    "suggested_action": "approve/reject/manual_review"
}}

审核标准：
- 无任何敏感内容且质量分>=60：passed=true, risk_level=low, suggested_action=approve
- 存在轻微问题或质量分<60：passed=true, risk_level=medium, suggested_action=manual_review
- 存在明显违规内容：passed=false, risk_level=high, suggested_action=reject

{content_type}标题：{title}
{content_type}内容：
{content}

请输出JSON格式的审核结果："""


def get_llm(temperature: float = 0.1):
    return ChatOpenAI(
        base_url=LLAMACPP_BASE_URL,
        model=LLAMACPP_MODEL,
        temperature=temperature,
        api_key="not-needed",
        request_timeout=600,
    )


async def audit_content(title: str, content: str, content_type: str = "article") -> dict:
    llm = get_llm()
    prompt = ChatPromptTemplate.from_template(AUDIT_PROMPT)
    chain = prompt | llm | StrOutputParser()
    truncated = content[:2000] if len(content) > 2000 else content
    result = await chain.ainvoke({
        "title": title,
        "content": truncated,
        "content_type": content_type,
    })
    try:
        cleaned = result.strip()
        if cleaned.startswith("```json"):
            cleaned = cleaned[7:]
        if cleaned.startswith("```"):
            cleaned = cleaned[3:]
        if cleaned.endswith("```"):
            cleaned = cleaned[:-3]
        cleaned = cleaned.strip()
        parsed = json.loads(cleaned)
        parsed["passed"] = bool(parsed.get("passed", False))
        parsed["risk_level"] = parsed.get("risk_level", "medium")
        parsed["reason"] = parsed.get("reason", "")
        parsed["quality_score"] = int(parsed.get("quality_score", 0))
        parsed["suggested_action"] = parsed.get("suggested_action", "manual_review")
        return parsed
    except (json.JSONDecodeError, KeyError, ValueError):
        return {
            "passed": False,
            "risk_level": "medium",
            "reason": f"AI审核结果解析失败，原始输出: {result[:200]}",
            "quality_score": 0,
            "suggested_action": "manual_review",
        }
