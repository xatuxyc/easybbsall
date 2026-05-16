package com.easybbs.entity.query;




public class ForumBoardQuery extends BaseParam {


	
	private Integer boardId;

	
	private Integer pBoardId;

	
	private String boardName;

	private String boardNameFuzzy;

	
	private String cover;

	private String coverFuzzy;

	
	private String boardDesc;

	private String boardDescFuzzy;

	
	private Integer sort;

	
	private Integer postType;


	public void setBoardId(Integer boardId){
		this.boardId = boardId;
	}

	public Integer getBoardId(){
		return this.boardId;
	}

	public void setpBoardId(Integer pBoardId){
		this.pBoardId = pBoardId;
	}

	public Integer getpBoardId(){
		return this.pBoardId;
	}

	public void setBoardName(String boardName){
		this.boardName = boardName;
	}

	public String getBoardName(){
		return this.boardName;
	}

	public void setBoardNameFuzzy(String boardNameFuzzy){
		this.boardNameFuzzy = boardNameFuzzy;
	}

	public String getBoardNameFuzzy(){
		return this.boardNameFuzzy;
	}

	public void setCover(String cover){
		this.cover = cover;
	}

	public String getCover(){
		return this.cover;
	}

	public void setCoverFuzzy(String coverFuzzy){
		this.coverFuzzy = coverFuzzy;
	}

	public String getCoverFuzzy(){
		return this.coverFuzzy;
	}

	public void setBoardDesc(String boardDesc){
		this.boardDesc = boardDesc;
	}

	public String getBoardDesc(){
		return this.boardDesc;
	}

	public void setBoardDescFuzzy(String boardDescFuzzy){
		this.boardDescFuzzy = boardDescFuzzy;
	}

	public String getBoardDescFuzzy(){
		return this.boardDescFuzzy;
	}

	public void setSort(Integer sort){
		this.sort = sort;
	}

	public Integer getSort(){
		return this.sort;
	}

	public void setPostType(Integer postType){
		this.postType = postType;
	}

	public Integer getPostType(){
		return this.postType;
	}

}
