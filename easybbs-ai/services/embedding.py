from langchain_community.embeddings import DashScopeEmbeddings
from config import DASHSCOPE_API_KEY


_embeddings = None


def get_embeddings():
    global _embeddings
    if _embeddings is None:
        _embeddings = DashScopeEmbeddings(
            dashscope_api_key=DASHSCOPE_API_KEY,
            model="text-embedding-v3",
        )
    return _embeddings
