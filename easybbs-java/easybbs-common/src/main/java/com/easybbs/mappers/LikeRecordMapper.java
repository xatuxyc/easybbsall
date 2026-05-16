package com.easybbs.mappers;

import org.apache.ibatis.annotations.Param;


public interface LikeRecordMapper<T, P> extends BaseMapper<T, P> {

    
    Integer updateByOpId(@Param("bean") T t, @Param("opId") Integer opId);


    
    Integer deleteByOpId(@Param("opId") Integer opId);


    
    T selectByOpId(@Param("opId") Integer opId);


    
    Integer updateByObjectIdAndUserIdAndOpType(@Param("bean") T t, @Param("objectId") String objectId, @Param("userId") String userId, @Param("opType") Integer opType);


    
    Integer deleteByObjectIdAndUserIdAndOpType(@Param("objectId") String objectId, @Param("userId") String userId, @Param("opType") Integer opType);


    
    T selectByObjectIdAndUserIdAndOpType(@Param("objectId") String objectId, @Param("userId") String userId, @Param("opType") Integer opType);


}
