package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;


public interface ForumArticleAttachmentMapper<T, P> extends BaseMapper<T, P> {

    
    Integer updateByFileId(@Param("bean") T t, @Param("fileId") String fileId);


    
    Integer deleteByFileId(@Param("fileId") String fileId);


    
    T selectByFileId(@Param("fileId") String fileId);

    void updateDownloadCount(@Param("fileId") String fileId);

}
