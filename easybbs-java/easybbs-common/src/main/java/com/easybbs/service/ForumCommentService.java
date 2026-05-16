package com.easybbs.service;

import com.easybbs.entity.po.ForumComment;
import com.easybbs.entity.query.ForumCommentQuery;
import com.easybbs.entity.vo.PaginationResultVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;



public interface ForumCommentService {

    
    List<ForumComment> findListByParam(ForumCommentQuery param);

    
    Integer findCountByParam(ForumCommentQuery param);

    
    PaginationResultVO<ForumComment> findListByPage(ForumCommentQuery param);

    
    Integer add(ForumComment bean);

    
    Integer addBatch(List<ForumComment> listBean);

    
    Integer addOrUpdateBatch(List<ForumComment> listBean);

    
    ForumComment getForumCommentByCommentId(Integer commentId);


    
    Integer updateForumCommentByCommentId(ForumComment bean, Integer commentId);


    
    Integer deleteForumCommentByCommentId(Integer commentId);

    void postComment(ForumComment comment, MultipartFile file);

    void changeTopType(String userId, Integer commentId, Integer topType);

    void delComment(String commentIds);

    void auditComment(String commentId);
}