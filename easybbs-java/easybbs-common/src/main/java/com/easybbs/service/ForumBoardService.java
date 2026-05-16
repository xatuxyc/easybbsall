package com.easybbs.service;

import com.easybbs.entity.po.ForumBoard;
import com.easybbs.entity.query.ForumBoardQuery;
import com.easybbs.entity.vo.PaginationResultVO;

import java.util.List;



public interface ForumBoardService {

    
    List<ForumBoard> findListByParam(ForumBoardQuery param);

    
    Integer findCountByParam(ForumBoardQuery param);

    
    PaginationResultVO<ForumBoard> findListByPage(ForumBoardQuery param);

    
    Integer add(ForumBoard bean);

    
    Integer addBatch(List<ForumBoard> listBean);

    
    Integer addOrUpdateBatch(List<ForumBoard> listBean);

    
    ForumBoard getForumBoardByBoardId(Integer boardId);


    
    Integer updateForumBoardByBoardId(ForumBoard bean, Integer boardId);


    
    Integer deleteForumBoardByBoardId(Integer boardId);

    List<ForumBoard> getBoardTree(Integer postType);

    void saveForumBoard(ForumBoard forumBoard);

    void changeSort(String boardIds);
}