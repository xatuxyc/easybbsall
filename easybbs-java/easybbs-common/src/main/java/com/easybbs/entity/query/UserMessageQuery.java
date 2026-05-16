package com.easybbs.entity.query;


public class UserMessageQuery extends BaseParam {


    
    private Integer messageId;

    
    private String receivedUserId;

    private String receivedUserIdFuzzy;

    
    private String articleId;

    private String articleIdFuzzy;

    
    private String articleTitle;

    private String articleTitleFuzzy;

    
    private Integer commentId;

    
    private String sendUserId;

    private String sendUserIdFuzzy;

    
    private String sendNickName;

    private String sendNickNameFuzzy;

    
    private Integer messageType;

    
    private String messageContent;

    private String messageContentFuzzy;

    
    private Integer status;

    
    private String createTime;

    private String createTimeStart;

    private String createTimeEnd;


    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public Integer getMessageId() {
        return this.messageId;
    }

    public void setReceivedUserId(String receivedUserId) {
        this.receivedUserId = receivedUserId;
    }

    public String getReceivedUserId() {
        return this.receivedUserId;
    }

    public void setReceivedUserIdFuzzy(String receivedUserIdFuzzy) {
        this.receivedUserIdFuzzy = receivedUserIdFuzzy;
    }

    public String getReceivedUserIdFuzzy() {
        return this.receivedUserIdFuzzy;
    }

    public void setArticleId(String articleId) {
        this.articleId = articleId;
    }

    public String getArticleId() {
        return this.articleId;
    }

    public void setArticleIdFuzzy(String articleIdFuzzy) {
        this.articleIdFuzzy = articleIdFuzzy;
    }

    public String getArticleIdFuzzy() {
        return this.articleIdFuzzy;
    }

    public void setArticleTitle(String articleTitle) {
        this.articleTitle = articleTitle;
    }

    public String getArticleTitle() {
        return this.articleTitle;
    }

    public void setArticleTitleFuzzy(String articleTitleFuzzy) {
        this.articleTitleFuzzy = articleTitleFuzzy;
    }

    public String getArticleTitleFuzzy() {
        return this.articleTitleFuzzy;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }

    public Integer getCommentId() {
        return this.commentId;
    }

    public void setSendUserId(String sendUserId) {
        this.sendUserId = sendUserId;
    }

    public String getSendUserId() {
        return this.sendUserId;
    }

    public void setSendUserIdFuzzy(String sendUserIdFuzzy) {
        this.sendUserIdFuzzy = sendUserIdFuzzy;
    }

    public String getSendUserIdFuzzy() {
        return this.sendUserIdFuzzy;
    }

    public void setSendNickName(String sendNickName) {
        this.sendNickName = sendNickName;
    }

    public String getSendNickName() {
        return this.sendNickName;
    }

    public void setSendNickNameFuzzy(String sendNickNameFuzzy) {
        this.sendNickNameFuzzy = sendNickNameFuzzy;
    }

    public String getSendNickNameFuzzy() {
        return this.sendNickNameFuzzy;
    }

    public void setMessageType(Integer messageType) {
        this.messageType = messageType;
    }

    public Integer getMessageType() {
        return this.messageType;
    }

    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }

    public String getMessageContent() {
        return this.messageContent;
    }

    public void setMessageContentFuzzy(String messageContentFuzzy) {
        this.messageContentFuzzy = messageContentFuzzy;
    }

    public String getMessageContentFuzzy() {
        return this.messageContentFuzzy;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getStatus() {
        return this.status;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTimeStart(String createTimeStart) {
        this.createTimeStart = createTimeStart;
    }

    public String getCreateTimeStart() {
        return this.createTimeStart;
    }

    public void setCreateTimeEnd(String createTimeEnd) {
        this.createTimeEnd = createTimeEnd;
    }

    public String getCreateTimeEnd() {
        return this.createTimeEnd;
    }

}
