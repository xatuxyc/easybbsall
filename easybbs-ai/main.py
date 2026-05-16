import json
import asyncio
from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import StreamingResponse
from sse_starlette.sse import EventSourceResponse
from schemas import (
    PolishRequest, PolishResponse,
    SummaryRequest, SummaryResponse,
    CoverRequest, CoverResponse,
    AuditRequest, AuditResponse, AuditResult,
    SearchRequest, SearchResponse, SearchResultItem,
    RagChatRequest, RagChatResponse,
    EmbedRequest, EmbedBatchRequest,
)
from agents.polish import polish_content, polish_content_stream
from agents.summary import generate_summary
from agents.cover import generate_cover
from agents.audit import audit_content
from agents.search import semantic_search
from agents.rag import rag_chat, rag_chat_stream
from services.vector_store import add_article, add_articles_batch, delete_article
from config import AI_SERVICE_PORT

app = FastAPI(title="EasyBbs AI Service", version="1.0.0")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


@app.get("/health")
async def health():
    return {"status": "ok"}


@app.post("/api/agent/polish", response_model=PolishResponse)
async def polish(req: PolishRequest):
    try:
        result = await polish_content(req.content, req.style)
        return PolishResponse(polished_content=result)
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/polish/stream")
async def polish_stream(req: PolishRequest):
    async def event_generator():
        async for chunk in polish_content_stream(req.content, req.style):
            yield {"event": "message", "data": json.dumps({"content": chunk}, ensure_ascii=False)}
        yield {"event": "done", "data": "[DONE]"}
    return EventSourceResponse(event_generator())


@app.post("/api/agent/summary", response_model=SummaryResponse)
async def summary(req: SummaryRequest):
    try:
        result = await generate_summary(req.content, req.max_length)
        return SummaryResponse(summary=result)
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/cover", response_model=CoverResponse)
async def cover(req: CoverRequest):
    try:
        image_url, prompt_used = await generate_cover(req.title, req.content)
        return CoverResponse(image_url=image_url, prompt_used=prompt_used)
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/audit", response_model=AuditResponse)
async def audit(req: AuditRequest):
    try:
        result = await audit_content(req.title, req.content, req.content_type)
        return AuditResponse(result=AuditResult(**result))
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/search", response_model=SearchResponse)
async def search(req: SearchRequest):
    try:
        results = await semantic_search(req.query, req.top_k)
        items = [SearchResultItem(**r) for r in results]
        return SearchResponse(results=items)
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/rag/chat", response_model=RagChatResponse)
async def rag_chat_endpoint(req: RagChatRequest):
    try:
        result = await rag_chat(req.query, req.session_id, req.top_k)
        sources = [SearchResultItem(**s) for s in result["sources"]]
        return RagChatResponse(answer=result["answer"], sources=sources)
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/rag/chat/stream")
async def rag_chat_stream_endpoint(req: RagChatRequest):
    async def event_generator():
        async for chunk in rag_chat_stream(req.query, req.session_id, req.top_k):
            yield {"event": "message", "data": json.dumps({"content": chunk}, ensure_ascii=False)}
        yield {"event": "done", "data": "[DONE]"}
    return EventSourceResponse(event_generator())


@app.post("/api/agent/embed")
async def embed_article(req: EmbedRequest):
    try:
        add_article(req.article_id, req.title, req.content, req.summary)
        return {"status": "ok", "article_id": req.article_id}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/api/agent/embed/batch")
async def embed_batch(req: EmbedBatchRequest):
    try:
        articles = [a.model_dump() for a in req.articles]
        add_articles_batch(articles)
        return {"status": "ok", "count": len(articles)}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.delete("/api/agent/embed/{article_id}")
async def remove_article(article_id: str):
    try:
        delete_article(article_id)
        return {"status": "ok", "article_id": article_id}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


if __name__ == "__main__":
    import uvicorn
    uvicorn.run("main:app", host="0.0.0.0", port=AI_SERVICE_PORT, reload=True)
