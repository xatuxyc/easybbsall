package com.easybbs.service;

import com.easybbs.entity.po.UserIntegralRecord;
import com.easybbs.entity.query.UserIntegralRecordQuery;
import com.easybbs.entity.vo.PaginationResultVO;

import java.util.List;



public interface UserIntegralRecordService {

	
	List<UserIntegralRecord> findListByParam(UserIntegralRecordQuery param);

	
	Integer findCountByParam(UserIntegralRecordQuery param);

	
	PaginationResultVO<UserIntegralRecord> findListByPage(UserIntegralRecordQuery param);

	
	Integer add(UserIntegralRecord bean);

	
	Integer addBatch(List<UserIntegralRecord> listBean);

	
	Integer addOrUpdateBatch(List<UserIntegralRecord> listBean);

	
	UserIntegralRecord getUserIntegralRecordByRecordId(Integer recordId);


	
	Integer updateUserIntegralRecordByRecordId(UserIntegralRecord bean,Integer recordId);


	
	Integer deleteUserIntegralRecordByRecordId(Integer recordId);

}