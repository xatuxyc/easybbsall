package com.easybbs.service;

import com.easybbs.entity.dto.SessionWebUserDto;
import com.easybbs.entity.po.ForumArticleAttachment;
import com.easybbs.entity.query.ForumArticleAttachmentQuery;
import com.easybbs.entity.vo.PaginationResultVO;

import java.util.List;



public interface ForumArticleAttachmentService {

    
    List<ForumArticleAttachment> findListByParam(ForumArticleAttachmentQuery param);

    
    Integer findCountByParam(ForumArticleAttachmentQuery param);

    
    PaginationResultVO<ForumArticleAttachment> findListByPage(ForumArticleAttachmentQuery param);

    
    Integer add(ForumArticleAttachment bean);

    
    Integer addBatch(List<ForumArticleAttachment> listBean);

    
    Integer addOrUpdateBatch(List<ForumArticleAttachment> listBean);

    
    ForumArticleAttachment getForumArticleAttachmentByFileId(String fileId);


    
    Integer updateForumArticleAttachmentByFileId(ForumArticleAttachment bean, String fileId);


    
    Integer deleteForumArticleAttachmentByFileId(String fileId);

    ForumArticleAttachment downloadAttachment(String fileId, SessionWebUserDto sessionWebUserDto);
}