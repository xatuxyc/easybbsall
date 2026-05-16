package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;


public interface ForumArticleAttachmentDownloadMapper<T,P> extends BaseMapper<T,P> {

	
	 Integer updateByFileIdAndUserId(@Param("bean") T t,@Param("fileId") String fileId,@Param("userId") String userId);


	
	 Integer deleteByFileIdAndUserId(@Param("fileId") String fileId,@Param("userId") String userId);


	
	 T selectByFileIdAndUserId(@Param("fileId") String fileId,@Param("userId") String userId);


}
