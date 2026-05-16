package com.easybbs.service;

import com.easybbs.entity.enums.OperRecordOpTypeEnum;
import com.easybbs.entity.po.LikeRecord;
import com.easybbs.entity.query.LikeRecordQuery;
import com.easybbs.entity.vo.PaginationResultVO;

import java.util.List;



public interface LikeRecordService {

    
    List<LikeRecord> findListByParam(LikeRecordQuery param);

    
    Integer findCountByParam(LikeRecordQuery param);

    
    PaginationResultVO<LikeRecord> findListByPage(LikeRecordQuery param);

    
    Integer add(LikeRecord bean);

    
    Integer addBatch(List<LikeRecord> listBean);

    
    Integer addOrUpdateBatch(List<LikeRecord> listBean);

    
    LikeRecord getUserOperRecordByOpId(Integer opId);


    
    Integer updateUserOperRecordByOpId(LikeRecord bean, Integer opId);


    
    Integer deleteUserOperRecordByOpId(Integer opId);


    
    LikeRecord getUserOperRecordByObjectIdAndUserIdAndOpType(String objectId, String userId, Integer opType);


    
    Integer updateUserOperRecordByObjectIdAndUserIdAndOpType(LikeRecord bean, String objectId, String userId, Integer opType);


    
    Integer deleteUserOperRecordByObjectIdAndUserIdAndOpType(String objectId, String userId, Integer opType);

    void doLike(String objectId, String userId, String nickName, OperRecordOpTypeEnum opTypeEnum);
}