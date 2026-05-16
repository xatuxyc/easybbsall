package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;


public interface ForumCommentMapper<T, P> extends BaseMapper<T, P> {

    
    Integer updateByCommentId(@Param("bean") T t, @Param("commentId") Integer commentId);


    
    Integer deleteByCommentId(@Param("commentId") Integer commentId);


    
    T selectByCommentId(@Param("commentId") Integer commentId);

    void updateCommenCount(@Param("changeCount") Integer changeCount, @Param("commentId") Integer commentId);

    void updateTopTypeByArticleId(@Param("articleId") String articleId);

    void updateStatusBatchByUserId(@Param("status") Integer status, @Param("userId") String userId);

}
