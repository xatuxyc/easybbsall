package com.easybbs.service;

import com.easybbs.entity.po.ForumArticle;
import com.easybbs.entity.po.ForumArticleAttachment;
import com.easybbs.entity.query.ForumArticleQuery;
import com.easybbs.entity.vo.PaginationResultVO;
import com.easybbs.exception.BusinessException;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;



public interface ForumArticleService {

    
    List<ForumArticle> findListByParam(ForumArticleQuery param);

    
    Integer findCountByParam(ForumArticleQuery param);

    
    PaginationResultVO<ForumArticle> findListByPage(ForumArticleQuery param);

    
    Integer add(ForumArticle bean);

    
    Integer addBatch(List<ForumArticle> listBean);

    
    Integer addOrUpdateBatch(List<ForumArticle> listBean);

    
    ForumArticle getForumArticleByArticleId(String articleId);


    
    Integer updateForumArticleByArticleId(ForumArticle bean, String articleId);


    
    Integer deleteForumArticleByArticleId(String articleId);

    
    void postArticle(Boolean isAdmin, ForumArticle article, ForumArticleAttachment forumArticleAttachment, MultipartFile cover, MultipartFile attachment) throws BusinessException;

    
    void updateArticle(Boolean isAdmin, ForumArticle article, ForumArticleAttachment forumArticleAttachment, MultipartFile cover,
                       MultipartFile attachment) throws BusinessException;

    ForumArticle readArticle(String artcileId);

    
    void updateBoard(String articleId, Integer pBoardId, Integer boardId);

    
    void delArticle(String articleIds);

    
    void auditArticle(String articleIds);

}