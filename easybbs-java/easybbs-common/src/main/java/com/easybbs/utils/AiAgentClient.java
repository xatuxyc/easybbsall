package com.easybbs.utils;

import com.alibaba.fastjson.JSON;
import com.easybbs.entity.dto.AiAgentDto;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class AiAgentClient {

    private static final Logger logger = LoggerFactory.getLogger(AiAgentClient.class);

    private static String aiServiceUrl;
    private static Boolean aiServiceEnabled;

    private static final OkHttpClient httpClient = new OkHttpClient.Builder()
            .callTimeout(java.time.Duration.ofMinutes(10))
            .readTimeout(java.time.Duration.ofMinutes(10))
            .writeTimeout(java.time.Duration.ofMinutes(10))
            .connectTimeout(java.time.Duration.ofMinutes(10))
            .build();

    private static final ExecutorService asyncExecutor = Executors.newFixedThreadPool(5);

    @Value("${ai.service.url:http:
    public void setAiServiceUrl(String url) {
        AiAgentClient.aiServiceUrl = url;
    }

    @Value("${ai.service.enabled:true}")
    public void setAiServiceEnabled(Boolean enabled) {
        AiAgentClient.aiServiceEnabled = enabled;
    }

    public static boolean isEnabled() {
        return aiServiceEnabled != null && aiServiceEnabled;
    }

    public AiAgentDto.PolishResponse polish(String content, String style) {
        if (!isEnabled()) {
            return null;
        }
        try {
            String json = String.format("{\"content\":\"%s\",\"style\":\"%s\"}",
                    escapeJson(content), style);
            RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
            Request request = new Request.Builder()
                    .url(aiServiceUrl + "/api/agent/polish")
                    .post(body)
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    return JSON.parseObject(response.body().string(), AiAgentDto.PolishResponse.class);
                }
            }
        } catch (Exception e) {
            logger.error("AI润色调用失败", e);
        }
        return null;
    }

    public AiAgentDto.SummaryResponse generateSummary(String content, int maxLength) {
        if (!isEnabled()) {
            return null;
        }
        try {
            String json = String.format("{\"content\":\"%s\",\"max_length\":%d}",
                    escapeJson(content), maxLength);
            RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
            Request request = new Request.Builder()
                    .url(aiServiceUrl + "/api/agent/summary")
                    .post(body)
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    return JSON.parseObject(response.body().string(), AiAgentDto.SummaryResponse.class);
                }
            }
        } catch (Exception e) {
            logger.error("AI摘要生成调用失败", e);
        }
        return null;
    }

    public AiAgentDto.CoverResponse generateCover(String title, String content) {
        if (!isEnabled()) {
            return null;
        }
        try {
            String json = String.format("{\"title\":\"%s\",\"content\":\"%s\"}",
                    escapeJson(title), escapeJson(content));
            RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
            Request request = new Request.Builder()
                    .url(aiServiceUrl + "/api/agent/cover")
                    .post(body)
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    return JSON.parseObject(response.body().string(), AiAgentDto.CoverResponse.class);
                }
            }
        } catch (Exception e) {
            logger.error("AI封面生成调用失败", e);
        }
        return null;
    }

    public AiAgentDto.AuditResponse audit(String title, String content, String contentType) {
        if (!isEnabled()) {
            return null;
        }
        try {
            String json = String.format("{\"title\":\"%s\",\"content\":\"%s\",\"content_type\":\"%s\"}",
                    escapeJson(title), escapeJson(content), contentType);
            RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
            Request request = new Request.Builder()
                    .url(aiServiceUrl + "/api/agent/audit")
                    .post(body)
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    return JSON.parseObject(response.body().string(), AiAgentDto.AuditResponse.class);
                }
            }
        } catch (Exception e) {
            logger.error("AI审核调用失败", e);
        }
        return null;
    }

    public AiAgentDto.SearchResponse semanticSearch(String query, int topK) {
        if (!isEnabled()) {
            return null;
        }
        try {
            String json = String.format("{\"query\":\"%s\",\"top_k\":%d}",
                    escapeJson(query), topK);
            RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
            Request request = new Request.Builder()
                    .url(aiServiceUrl + "/api/agent/search")
                    .post(body)
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    return JSON.parseObject(response.body().string(), AiAgentDto.SearchResponse.class);
                }
            }
        } catch (Exception e) {
            logger.error("AI语义搜索调用失败", e);
        }
        return null;
    }

    public AiAgentDto.RagChatResponse ragChat(String query, String sessionId, int topK) {
        if (!isEnabled()) {
            return null;
        }
        try {
            String json = String.format("{\"query\":\"%s\",\"session_id\":\"%s\",\"top_k\":%d}",
                    escapeJson(query), escapeJson(sessionId), topK);
            RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
            Request request = new Request.Builder()
                    .url(aiServiceUrl + "/api/agent/rag/chat")
                    .post(body)
                    .build();
            try (Response response = httpClient.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    return JSON.parseObject(response.body().string(), AiAgentDto.RagChatResponse.class);
                }
            }
        } catch (Exception e) {
            logger.error("AI RAG对话调用失败", e);
        }
        return null;
    }

    public void embedArticleAsync(String articleId, String title, String content, String summary) {
        if (!isEnabled()) {
            return;
        }
        CompletableFuture.runAsync(() -> {
            try {
                String summaryStr = summary == null ? "" : summary;
                String json = String.format(
                        "{\"article_id\":\"%s\",\"title\":\"%s\",\"content\":\"%s\",\"summary\":\"%s\"}",
                        articleId, escapeJson(title), escapeJson(content), escapeJson(summaryStr));
                RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
                Request request = new Request.Builder()
                        .url(aiServiceUrl + "/api/agent/embed")
                        .post(body)
                        .build();
                try (Response response = httpClient.newCall(request).execute()) {
                    if (response.isSuccessful()) {
                        logger.info("AI向量嵌入成功, articleId={}", articleId);
                    }
                }
            } catch (Exception e) {
                logger.error("AI向量嵌入调用失败, articleId={}", articleId, e);
            }
        }, asyncExecutor);
    }

    public void deleteEmbedding(String articleId) {
        if (!isEnabled()) {
            return;
        }
        CompletableFuture.runAsync(() -> {
            try {
                Request request = new Request.Builder()
                        .url(aiServiceUrl + "/api/agent/embed/" + articleId)
                        .delete()
                        .build();
                try (Response response = httpClient.newCall(request).execute()) {
                    if (response.isSuccessful()) {
                        logger.info("AI向量删除成功, articleId={}", articleId);
                    }
                }
            } catch (Exception e) {
                logger.error("AI向量删除调用失败, articleId={}", articleId, e);
            }
        }, asyncExecutor);
    }

    private static String escapeJson(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
