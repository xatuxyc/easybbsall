from pydantic import BaseModel
from typing import List, Optional


class PolishRequest(BaseModel):
    content: str
    style: str = "professional"


class PolishResponse(BaseModel):
    polished_content: str


class SummaryRequest(BaseModel):
    content: str
    max_length: int = 200


class SummaryResponse(BaseModel):
    summary: str


class CoverRequest(BaseModel):
    title: str
    content: str


class CoverResponse(BaseModel):
    image_url: str
    prompt_used: str


class AuditRequest(BaseModel):
    title: str
    content: str
    content_type: str = "article"


class AuditResult(BaseModel):
    passed: bool
    risk_level: str
    reason: str
    quality_score: int
    suggested_action: str


class AuditResponse(BaseModel):
    result: AuditResult


class EmbedRequest(BaseModel):
    article_id: str
    title: str
    content: str
    summary: Optional[str] = None


class SearchRequest(BaseModel):
    query: str
    top_k: int = 10


class SearchResultItem(BaseModel):
    article_id: str
    title: str
    score: float


class SearchResponse(BaseModel):
    results: List[SearchResultItem]


class RagChatRequest(BaseModel):
    query: str
    session_id: str
    top_k: int = 5


class RagChatResponse(BaseModel):
    answer: str
    sources: List[SearchResultItem]


class EmbedBatchRequest(BaseModel):
    articles: List[EmbedRequest]
