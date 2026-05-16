package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


public interface UserMessageMapper<T, P> extends BaseMapper<T, P> {


    
    Integer updateByMessageId(@Param("bean") T t, @Param("messageId") Integer messageId);


    
    Integer deleteByMessageId(@Param("messageId") Integer messageId);


    
    T selectByMessageId(@Param("messageId") Integer messageId);


    
    Integer updateByArticleIdAndCommentIdAndSendUserIdAndMessageType(@Param("bean") T t, @Param("articleId") String articleId, @Param("commentId") Integer commentId,
                                                                     @Param("sendUserId") String sendUserId, @Param("messageType") Integer messageType);


    
    Integer deleteByArticleIdAndCommentIdAndSendUserIdAndMessageType(@Param("articleId") String articleId, @Param("commentId") Integer commentId,
                                                                     @Param("sendUserId") String sendUserId, @Param("messageType") Integer messageType);


    
    T selectByArticleIdAndCommentIdAndSendUserIdAndMessageType(@Param("articleId") String articleId, @Param("commentId") Integer commentId,
                                                               @Param("sendUserId") String sendUserId, @Param("messageType") Integer messageType);

    List<Map> selectUserMessageCount(@Param("userId") String userId);

    void updateMessageStatusBatch(@Param("messageIds") String[] messageIds, @Param("receivedUserId") String receivedUserId,
                                  @Param("messageType") Integer messageType, @Param("status") Integer status);
}
