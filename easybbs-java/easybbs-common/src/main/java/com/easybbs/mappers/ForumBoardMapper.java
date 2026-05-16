package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;


public interface ForumBoardMapper<T,P> extends BaseMapper<T,P> {

	
	 Integer updateByBoardId(@Param("bean") T t,@Param("boardId") Integer boardId);


	
	 Integer deleteByBoardId(@Param("boardId") Integer boardId);


	
	 T selectByBoardId(@Param("boardId") Integer boardId);


}
