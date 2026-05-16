from langchain_chroma import Chroma
from langchain_core.documents import Document
from services.embedding import get_embeddings
from config import CHROMA_PERSIST_DIR
import os


_vector_store = None


def get_vector_store() -> Chroma:
    global _vector_store
    if _vector_store is None:
        try:
            os.makedirs(CHROMA_PERSIST_DIR, exist_ok=True)
            _vector_store = Chroma(
                collection_name="easybbs_articles",
                embedding_function=get_embeddings(),
                persist_directory=CHROMA_PERSIST_DIR,
            )
            print(f"Vector store initialized at: {CHROMA_PERSIST_DIR}")
        except Exception as e:
            print(f"Vector store init failed: {e}")
            return None
    return _vector_store


def add_article(article_id: str, title: str, content: str, summary: str = None):
    vs = get_vector_store()
    if vs is None:
        return
    try:
        text = f"标题：{title}\n内容：{content[:1000]}"
        if summary:
            text += f"\n摘要：{summary}"
        vs.add_texts(
            texts=[text],
            metadatas=[{"article_id": article_id, "title": title}],
            ids=[article_id],
        )
        print(f"Article embedded successfully: {article_id}")
    except Exception as e:
        print(f"Embed article failed: {e}")
        raise


def add_articles_batch(articles: list):
    vs = get_vector_store()
    if vs is None:
        return
    try:
        texts = []
        metadatas = []
        ids = []
        for a in articles:
            text = f"标题：{a['title']}\n内容：{a['content'][:1000]}"
            if a.get("summary"):
                text += f"\n摘要：{a['summary']}"
            texts.append(text)
            metadatas.append({"article_id": a["article_id"], "title": a["title"]})
            ids.append(a["article_id"])
        vs.add_texts(texts=texts, metadatas=metadatas, ids=ids)
        print(f"Batch embedded {len(articles)} articles")
    except Exception as e:
        print(f"Batch embed failed: {e}")
        raise


def delete_article(article_id: str):
    vs = get_vector_store()
    if vs is None:
        return
    try:
        vs.delete(ids=[article_id])
        print(f"Article embedding deleted: {article_id}")
    except Exception as e:
        print(f"Delete article embedding failed: {e}")
