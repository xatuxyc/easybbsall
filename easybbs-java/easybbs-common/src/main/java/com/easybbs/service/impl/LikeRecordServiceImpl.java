package com.easybbs.service.impl;

import com.easybbs.entity.enums.*;
import com.easybbs.entity.po.ForumArticle;
import com.easybbs.entity.po.ForumComment;
import com.easybbs.entity.po.LikeRecord;
import com.easybbs.entity.po.UserMessage;
import com.easybbs.entity.query.*;
import com.easybbs.entity.vo.PaginationResultVO;
import com.easybbs.entity.vo.web.FormArticleDetailVO;
import com.easybbs.exception.BusinessException;
import com.easybbs.mappers.ForumArticleMapper;
import com.easybbs.mappers.ForumCommentMapper;
import com.easybbs.mappers.LikeRecordMapper;
import com.easybbs.mappers.UserMessageMapper;
import com.easybbs.service.LikeRecordService;
import com.easybbs.service.UserMessageService;
import com.easybbs.utils.StringTools;
import com.easybbs.utils.SysCacheUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.Date;
import java.util.List;



@Service("likeRecordService")
public class LikeRecordServiceImpl implements LikeRecordService {

    @Resource
    private LikeRecordMapper<LikeRecord, LikeRecordQuery> likeRecordMapper;

    @Resource
    private ForumArticleMapper<ForumArticle, ForumArticleQuery> forumArticleMapper;

    @Resource
    private ForumCommentMapper<ForumComment, ForumCommentQuery> forumCommentMapper;

    @Resource
    private UserMessageMapper<UserMessage, UserMessageQuery> userMessageMapper;

    
    @Override
    public List<LikeRecord> findListByParam(LikeRecordQuery param) {
        return this.likeRecordMapper.selectList(param);
    }

    
    @Override
    public Integer findCountByParam(LikeRecordQuery param) {
        return this.likeRecordMapper.selectCount(param);
    }

    
    @Override
    public PaginationResultVO<LikeRecord> findListByPage(LikeRecordQuery param) {
        int count = this.findCountByParam(param);
        int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

        SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
        param.setSimplePage(page);
        List<LikeRecord> list = this.findListByParam(param);
        PaginationResultVO<LikeRecord> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
        return result;
    }

    
    @Override
    public Integer add(LikeRecord bean) {
        return this.likeRecordMapper.insert(bean);
    }

    
    @Override
    public Integer addBatch(List<LikeRecord> listBean) {
        if (listBean == null || listBean.isEmpty()) {
            return 0;
        }
        return this.likeRecordMapper.insertBatch(listBean);
    }

    
    @Override
    public Integer addOrUpdateBatch(List<LikeRecord> listBean) {
        if (listBean == null || listBean.isEmpty()) {
            return 0;
        }
        return this.likeRecordMapper.insertOrUpdateBatch(listBean);
    }

    
    @Override
    public LikeRecord getUserOperRecordByOpId(Integer opId) {
        return this.likeRecordMapper.selectByOpId(opId);
    }

    
    @Override
    public Integer updateUserOperRecordByOpId(LikeRecord bean, Integer opId) {
        return this.likeRecordMapper.updateByOpId(bean, opId);
    }

    
    @Override
    public Integer deleteUserOperRecordByOpId(Integer opId) {
        return this.likeRecordMapper.deleteByOpId(opId);
    }

    
    @Override
    public LikeRecord getUserOperRecordByObjectIdAndUserIdAndOpType(String objectId, String userId, Integer opType) {
        return this.likeRecordMapper.selectByObjectIdAndUserIdAndOpType(objectId, userId, opType);
    }

    
    @Override
    public Integer updateUserOperRecordByObjectIdAndUserIdAndOpType(LikeRecord bean, String objectId, String userId, Integer opType) {
        return this.likeRecordMapper.updateByObjectIdAndUserIdAndOpType(bean, objectId, userId, opType);
    }

    
    @Override
    public Integer deleteUserOperRecordByObjectIdAndUserIdAndOpType(String objectId, String userId, Integer opType) {
        return this.likeRecordMapper.deleteByObjectIdAndUserIdAndOpType(objectId, userId, opType);
    }

    @Transactional(rollbackFor = Exception.class)
    public void doLike(String objectId, String userId, String nickName, OperRecordOpTypeEnum opTypeEnum) {
        UserMessage userMessage = new UserMessage();
        userMessage.setCreateTime(new Date());
        LikeRecord likeRecord = null;
        switch (opTypeEnum) {
            case ARTICLE_LIKE:
                likeRecord = articleLike(objectId, userId, opTypeEnum);
                ForumArticle forumArticle = forumArticleMapper.selectByArticleId(objectId);
                userMessage.setArticleId(objectId);
                userMessage.setArticleTitle(forumArticle.getTitle());
                userMessage.setMessageType(MessageTypeEnum.ARTICLE_LIKE.getType());
                userMessage.setCommentId(0);
                userMessage.setReceivedUserId(forumArticle.getUserId());
                break;
            case COMMENT_LIKE:
                likeRecord = commentLike(objectId, userId, opTypeEnum);
                ForumComment forumComment = forumCommentMapper.selectByCommentId(Integer.parseInt(objectId));
                ForumArticle commentArticle = forumArticleMapper.selectByArticleId(forumComment.getArticleId());
                userMessage.setArticleId(commentArticle.getArticleId());
                userMessage.setArticleTitle(commentArticle.getTitle());
                userMessage.setMessageType(MessageTypeEnum.COMMENT_LIKE.getType());
                userMessage.setCommentId(Integer.parseInt(objectId));
                userMessage.setReceivedUserId(forumComment.getUserId());
                userMessage.setMessageContent(forumComment.getContent());
                break;
        }
        userMessage.setSendUserId(userId);
        userMessage.setSendNickName(nickName);
        userMessage.setStatus(MessageStatusEnum.NO_READ.getStatus());
        if (likeRecord == null && !userId.equals(userMessage.getReceivedUserId())) {
            userMessageMapper.insert(userMessage);
        }
    }

    
    public LikeRecord articleLike(String objectId, String userId, OperRecordOpTypeEnum opTypeEnum) {
        LikeRecord record = this.likeRecordMapper.selectByObjectIdAndUserIdAndOpType(objectId, userId, opTypeEnum.getType());
        if (record != null) {
            this.likeRecordMapper.deleteByObjectIdAndUserIdAndOpType(objectId, userId, opTypeEnum.getType());
            forumArticleMapper.updateArticleCount(UpdateArticleCountTypeEnum.GOOD_COUNT.getType(), -1, objectId);
        } else {
            ForumArticle forumArticle = forumArticleMapper.selectByArticleId(objectId);
            if (null == forumArticle) {
                throw new BusinessException("文章不存在");
            }
            LikeRecord operRecord = new LikeRecord();
            operRecord.setObjectId(objectId);
            operRecord.setUserId(userId);
            operRecord.setOpType(opTypeEnum.getType());
            operRecord.setCreateTime(new Date());
            operRecord.setAuthorUserId(forumArticle.getUserId());
            this.likeRecordMapper.insert(operRecord);
            forumArticleMapper.updateArticleCount(UpdateArticleCountTypeEnum.GOOD_COUNT.getType(), 1, objectId);
        }
        return record;
    }

    
    public LikeRecord commentLike(String objectId, String userId, OperRecordOpTypeEnum opTypeEnum) {
        LikeRecord record = this.likeRecordMapper.selectByObjectIdAndUserIdAndOpType(objectId, userId, opTypeEnum.getType());
        if (record != null) {
            this.likeRecordMapper.deleteByObjectIdAndUserIdAndOpType(objectId, userId, opTypeEnum.getType());
            forumCommentMapper.updateCommenCount(-1, Integer.parseInt(objectId));
        } else {
            ForumComment forumComment = forumCommentMapper.selectByCommentId(Integer.parseInt(objectId));
            if (null == forumComment) {
                throw new BusinessException("评论不存在");
            }
            LikeRecord likeRecord = new LikeRecord();
            likeRecord.setObjectId(objectId);
            likeRecord.setUserId(userId);
            likeRecord.setOpType(opTypeEnum.getType());
            likeRecord.setCreateTime(new Date());
            likeRecord.setAuthorUserId(forumComment.getUserId());
            this.likeRecordMapper.insert(likeRecord);
            forumCommentMapper.updateCommenCount(1, Integer.parseInt(objectId));
        }
        return record;
    }
}