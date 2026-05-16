package com.easybbs.service.impl;

import java.util.List;

import jakarta.annotation.Resource;

import org.springframework.stereotype.Service;

import com.easybbs.entity.enums.PageSize;
import com.easybbs.entity.query.ForumArticleAttachmentDownloadQuery;
import com.easybbs.entity.po.ForumArticleAttachmentDownload;
import com.easybbs.entity.vo.PaginationResultVO;
import com.easybbs.entity.query.SimplePage;
import com.easybbs.mappers.ForumArticleAttachmentDownloadMapper;
import com.easybbs.service.ForumArticleAttachmentDownloadService;



@Service("forumArticleAttachmentDownloadService")
public class ForumArticleAttachmentDownloadServiceImpl implements ForumArticleAttachmentDownloadService {

	@Resource
	private ForumArticleAttachmentDownloadMapper<ForumArticleAttachmentDownload,ForumArticleAttachmentDownloadQuery> forumArticleAttachmentDownloadMapper;

	
	@Override
	public List<ForumArticleAttachmentDownload> findListByParam(ForumArticleAttachmentDownloadQuery param) {
		return this.forumArticleAttachmentDownloadMapper.selectList(param);
	}

	
	@Override
	public Integer findCountByParam(ForumArticleAttachmentDownloadQuery param) {
		return this.forumArticleAttachmentDownloadMapper.selectCount(param);
	}

	
	@Override
	public PaginationResultVO<ForumArticleAttachmentDownload> findListByPage(ForumArticleAttachmentDownloadQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize()==null?PageSize.SIZE15.getSize():param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<ForumArticleAttachmentDownload> list = this.findListByParam(param);
		PaginationResultVO<ForumArticleAttachmentDownload> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(),page.getPageTotal(), list);
		return result;
	}

	
	@Override
	public Integer add(ForumArticleAttachmentDownload bean){
		return this.forumArticleAttachmentDownloadMapper.insert(bean);
	}

	
	@Override
	public Integer addBatch(List<ForumArticleAttachmentDownload> listBean){
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.forumArticleAttachmentDownloadMapper.insertBatch(listBean);
	}

	
	@Override
	public Integer addOrUpdateBatch(List<ForumArticleAttachmentDownload> listBean){
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.forumArticleAttachmentDownloadMapper.insertOrUpdateBatch(listBean);
	}

	
	@Override
	public ForumArticleAttachmentDownload getForumArticleAttachmentDownloadByFileIdAndUserId(String fileId,String userId){
		return this.forumArticleAttachmentDownloadMapper.selectByFileIdAndUserId(fileId,userId);
	}

	
	@Override
	public Integer updateForumArticleAttachmentDownloadByFileIdAndUserId(ForumArticleAttachmentDownload bean,String fileId,String userId){
		return this.forumArticleAttachmentDownloadMapper.updateByFileIdAndUserId(bean,fileId,userId);
	}

	
	@Override
	public Integer deleteForumArticleAttachmentDownloadByFileIdAndUserId(String fileId,String userId){
		return this.forumArticleAttachmentDownloadMapper.deleteByFileIdAndUserId(fileId,userId);
	}
}