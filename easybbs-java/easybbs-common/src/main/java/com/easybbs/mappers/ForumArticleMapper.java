package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface ForumArticleMapper<T, P> extends BaseMapper<T, P> {

    
    Integer updateByArticleId(@Param("bean") T t, @Param("articleId") String articleId);


    
    Integer deleteByArticleId(@Param("articleId") String articleId);


    
    T selectByArticleId(@Param("articleId") String articleId);


    void updateArticleCount(@Param("updateType") Integer updateType, @Param("changeCount") Integer changeCount, @Param("articleId") String articleId);

    void updateStatusBatchByUserId(@Param("status") Integer status, @Param("userId") String userId);

    void updateBoardNameBatch(@Param("boardType") Integer boardType, @Param("boardName") String boardName, @Param("boardId") Integer boardId);

    void resetCommentCount(@Param("articleIdIds") List<String> articleIdIds);
}
