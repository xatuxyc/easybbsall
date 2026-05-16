package com.easybbs.entity.query;

import java.util.Date;



public class LikeRecordQuery extends BaseParam {


	
	private Integer opId;

	
	private Integer opType;

	
	private String objectId;

	private String objectIdFuzzy;

	
	private String userId;

	private String userIdFuzzy;

	
	private String createTime;

	private String createTimeStart;

	private String createTimeEnd;

	
	private String authorUserId;

	private String authorUserIdFuzzy;


	public void setOpId(Integer opId){
		this.opId = opId;
	}

	public Integer getOpId(){
		return this.opId;
	}

	public void setOpType(Integer opType){
		this.opType = opType;
	}

	public Integer getOpType(){
		return this.opType;
	}

	public void setObjectId(String objectId){
		this.objectId = objectId;
	}

	public String getObjectId(){
		return this.objectId;
	}

	public void setObjectIdFuzzy(String objectIdFuzzy){
		this.objectIdFuzzy = objectIdFuzzy;
	}

	public String getObjectIdFuzzy(){
		return this.objectIdFuzzy;
	}

	public void setUserId(String userId){
		this.userId = userId;
	}

	public String getUserId(){
		return this.userId;
	}

	public void setUserIdFuzzy(String userIdFuzzy){
		this.userIdFuzzy = userIdFuzzy;
	}

	public String getUserIdFuzzy(){
		return this.userIdFuzzy;
	}

	public void setCreateTime(String createTime){
		this.createTime = createTime;
	}

	public String getCreateTime(){
		return this.createTime;
	}

	public void setCreateTimeStart(String createTimeStart){
		this.createTimeStart = createTimeStart;
	}

	public String getCreateTimeStart(){
		return this.createTimeStart;
	}
	public void setCreateTimeEnd(String createTimeEnd){
		this.createTimeEnd = createTimeEnd;
	}

	public String getCreateTimeEnd(){
		return this.createTimeEnd;
	}

	public void setAuthorUserId(String authorUserId){
		this.authorUserId = authorUserId;
	}

	public String getAuthorUserId(){
		return this.authorUserId;
	}

	public void setAuthorUserIdFuzzy(String authorUserIdFuzzy){
		this.authorUserIdFuzzy = authorUserIdFuzzy;
	}

	public String getAuthorUserIdFuzzy(){
		return this.authorUserIdFuzzy;
	}

}
