package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;


public interface SysSettingMapper<T,P> extends BaseMapper<T,P> {

	
	 Integer updateByCode(@Param("bean") T t,@Param("code") String code);


	
	 Integer deleteByCode(@Param("code") String code);


	
	 T selectByCode(@Param("code") String code);


}
