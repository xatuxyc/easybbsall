package com.easybbs.service.impl;

import java.util.List;

import jakarta.annotation.Resource;

import org.springframework.stereotype.Service;

import com.easybbs.entity.enums.PageSize;
import com.easybbs.entity.query.UserIntegralRecordQuery;
import com.easybbs.entity.po.UserIntegralRecord;
import com.easybbs.entity.vo.PaginationResultVO;
import com.easybbs.entity.query.SimplePage;
import com.easybbs.mappers.UserIntegralRecordMapper;
import com.easybbs.service.UserIntegralRecordService;



@Service("userIntegralRecordService")
public class UserIntegralRecordServiceImpl implements UserIntegralRecordService {

	@Resource
	private UserIntegralRecordMapper<UserIntegralRecord,UserIntegralRecordQuery> userIntegralRecordMapper;

	
	@Override
	public List<UserIntegralRecord> findListByParam(UserIntegralRecordQuery param) {
		return this.userIntegralRecordMapper.selectList(param);
	}

	
	@Override
	public Integer findCountByParam(UserIntegralRecordQuery param) {
		return this.userIntegralRecordMapper.selectCount(param);
	}

	
	@Override
	public PaginationResultVO<UserIntegralRecord> findListByPage(UserIntegralRecordQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize()==null?PageSize.SIZE15.getSize():param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<UserIntegralRecord> list = this.findListByParam(param);
		PaginationResultVO<UserIntegralRecord> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(),page.getPageTotal(), list);
		return result;
	}

	
	@Override
	public Integer add(UserIntegralRecord bean){
		return this.userIntegralRecordMapper.insert(bean);
	}

	
	@Override
	public Integer addBatch(List<UserIntegralRecord> listBean){
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.userIntegralRecordMapper.insertBatch(listBean);
	}

	
	@Override
	public Integer addOrUpdateBatch(List<UserIntegralRecord> listBean){
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.userIntegralRecordMapper.insertOrUpdateBatch(listBean);
	}

	
	@Override
	public UserIntegralRecord getUserIntegralRecordByRecordId(Integer recordId){
		return this.userIntegralRecordMapper.selectByRecordId(recordId);
	}

	
	@Override
	public Integer updateUserIntegralRecordByRecordId(UserIntegralRecord bean,Integer recordId){
		return this.userIntegralRecordMapper.updateByRecordId(bean,recordId);
	}

	
	@Override
	public Integer deleteUserIntegralRecordByRecordId(Integer recordId){
		return this.userIntegralRecordMapper.deleteByRecordId(recordId);
	}
}