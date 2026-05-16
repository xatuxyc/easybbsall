package com.easybbs.entity.po;

import com.easybbs.annotation.VerifyParam;

import java.io.Serializable;
import java.util.List;



public class ForumBoard implements Serializable {


    
    private Integer boardId;

    
    private Integer pBoardId;

    
    private String boardName;

    
    private String cover;

    
    private String boardDesc;

    
    private Integer sort;

    
    private Integer postType;

    private List<ForumBoard> children;

    public List<ForumBoard> getChildren() {
        return children;
    }

    public void setChildren(List<ForumBoard> children) {
        this.children = children;
    }

    public void setBoardId(Integer boardId) {
        this.boardId = boardId;
    }

    public Integer getBoardId() {
        return this.boardId;
    }

    public void setpBoardId(Integer pBoardId) {
        this.pBoardId = pBoardId;
    }

    public Integer getpBoardId() {
        return this.pBoardId;
    }

    public void setBoardName(String boardName) {
        this.boardName = boardName;
    }

    public String getBoardName() {
        return this.boardName;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getCover() {
        return this.cover;
    }

    public void setBoardDesc(String boardDesc) {
        this.boardDesc = boardDesc;
    }

    public String getBoardDesc() {
        return this.boardDesc;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getSort() {
        return this.sort;
    }

    public void setPostType(Integer postType) {
        this.postType = postType;
    }

    public Integer getPostType() {
        return this.postType;
    }

    @Override
    public String toString() {
        return "板块ID:" + (boardId == null ? "空" : boardId) + "，父级板块ID:" + (pBoardId == null ? "空" : pBoardId) + "，板块名:" + (boardName == null ? "空" : boardName) +
                "，封面:" + (cover == null ? "空" : cover) + "，描述:" + (boardDesc == null ? "空" : boardDesc) + "，排序:" + (sort == null ? "空" : sort) + "，0:只允许管理员发帖 " +
                "1:任何人可以发帖:" + (postType == null ? "空" : postType);
    }
}
