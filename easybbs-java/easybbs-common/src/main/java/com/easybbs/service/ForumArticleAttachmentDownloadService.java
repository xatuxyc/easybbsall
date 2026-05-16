package com.easybbs.service;

import java.util.List;

import com.easybbs.entity.query.ForumArticleAttachmentDownloadQuery;
import com.easybbs.entity.po.ForumArticleAttachmentDownload;
import com.easybbs.entity.vo.PaginationResultVO;



public interface ForumArticleAttachmentDownloadService {

	
	List<ForumArticleAttachmentDownload> findListByParam(ForumArticleAttachmentDownloadQuery param);

	
	Integer findCountByParam(ForumArticleAttachmentDownloadQuery param);

	
	PaginationResultVO<ForumArticleAttachmentDownload> findListByPage(ForumArticleAttachmentDownloadQuery param);

	
	Integer add(ForumArticleAttachmentDownload bean);

	
	Integer addBatch(List<ForumArticleAttachmentDownload> listBean);

	
	Integer addOrUpdateBatch(List<ForumArticleAttachmentDownload> listBean);

	
	ForumArticleAttachmentDownload getForumArticleAttachmentDownloadByFileIdAndUserId(String fileId,String userId);


	
	Integer updateForumArticleAttachmentDownloadByFileIdAndUserId(ForumArticleAttachmentDownload bean,String fileId,String userId);


	
	Integer deleteForumArticleAttachmentDownloadByFileIdAndUserId(String fileId,String userId);

}