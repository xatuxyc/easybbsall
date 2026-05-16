package com.easybbs.entity.dto;

import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serializable;
import java.util.List;

public class AiAgentDto {

    public static class PolishResponse implements Serializable {
        @JSONField(name = "polished_content")
        private String polishedContent;

        public String getPolishedContent() {
            return polishedContent;
        }

        public void setPolishedContent(String polishedContent) {
            this.polishedContent = polishedContent;
        }
    }

    public static class SummaryResponse implements Serializable {
        private String summary;

        public String getSummary() {
            return summary;
        }

        public void setSummary(String summary) {
            this.summary = summary;
        }
    }

    public static class CoverResponse implements Serializable {
        @JSONField(name = "image_url")
        private String imageUrl;
        @JSONField(name = "prompt_used")
        private String promptUsed;

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public String getPromptUsed() {
            return promptUsed;
        }

        public void setPromptUsed(String promptUsed) {
            this.promptUsed = promptUsed;
        }
    }

    public static class AuditResult implements Serializable {
        private Boolean passed;
        @JSONField(name = "risk_level")
        private String riskLevel;
        private String reason;
        @JSONField(name = "quality_score")
        private Integer qualityScore;
        @JSONField(name = "suggested_action")
        private String suggestedAction;

        public Boolean getPassed() {
            return passed;
        }

        public void setPassed(Boolean passed) {
            this.passed = passed;
        }

        public String getRiskLevel() {
            return riskLevel;
        }

        public void setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public Integer getQualityScore() {
            return qualityScore;
        }

        public void setQualityScore(Integer qualityScore) {
            this.qualityScore = qualityScore;
        }

        public String getSuggestedAction() {
            return suggestedAction;
        }

        public void setSuggestedAction(String suggestedAction) {
            this.suggestedAction = suggestedAction;
        }
    }

    public static class AuditResponse implements Serializable {
        private AuditResult result;

        public AuditResult getResult() {
            return result;
        }

        public void setResult(AuditResult result) {
            this.result = result;
        }
    }

    public static class SearchResultItem implements Serializable {
        @JSONField(name = "article_id")
        private String articleId;
        private String title;
        private Double score;

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public Double getScore() {
            return score;
        }

        public void setScore(Double score) {
            this.score = score;
        }
    }

    public static class SearchResponse implements Serializable {
        private List<SearchResultItem> results;

        public List<SearchResultItem> getResults() {
            return results;
        }

        public void setResults(List<SearchResultItem> results) {
            this.results = results;
        }
    }

    public static class RagChatResponse implements Serializable {
        private String answer;
        private List<SearchResultItem> sources;

        public String getAnswer() {
            return answer;
        }

        public void setAnswer(String answer) {
            this.answer = answer;
        }

        public List<SearchResultItem> getSources() {
            return sources;
        }

        public void setSources(List<SearchResultItem> sources) {
            this.sources = sources;
        }
    }

    public static class EmbedResponse implements Serializable {
        private String status;
        @JSONField(name = "article_id")
        private String articleId;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getArticleId() {
            return articleId;
        }

        public void setArticleId(String articleId) {
            this.articleId = articleId;
        }
    }
}
