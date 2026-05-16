package com.easybbs.service;

import com.easybbs.entity.dto.UserMessageCountDto;
import com.easybbs.entity.po.UserMessage;
import com.easybbs.entity.query.UserMessageQuery;
import com.easybbs.entity.vo.PaginationResultVO;

import java.util.List;



public interface UserMessageService {

    
    List<UserMessage> findListByParam(UserMessageQuery param);

    
    Integer findCountByParam(UserMessageQuery param);

    
    PaginationResultVO<UserMessage> findListByPage(UserMessageQuery param);

    
    Integer add(UserMessage bean);

    
    Integer addBatch(List<UserMessage> listBean);

    
    Integer addOrUpdateBatch(List<UserMessage> listBean);

    
    UserMessage getUserMessageByMessageId(Integer messageId);


    
    Integer updateUserMessageByMessageId(UserMessage bean, Integer messageId);


    
    Integer deleteUserMessageByMessageId(Integer messageId);


    
    UserMessage getUserMessageByArticleIdAndCommentIdAndSendUserIdAndMessageType(String articleId, Integer commentId, String sendUserId, Integer messageType);


    
    Integer updateUserMessageByArticleIdAndCommentIdAndSendUserIdAndMessageType(UserMessage bean, String articleId, Integer commentId, String sendUserId,
                                                                                Integer messageType);


    
    Integer deleteUserMessageByArticleIdAndCommentIdAndSendUserIdAndMessageType(String articleId, Integer commentId, String sendUserId, Integer messageType);

    UserMessageCountDto getUserMessageCount(String userId);

    void readMessageByType(String receivedUserId, Integer messageType);
}