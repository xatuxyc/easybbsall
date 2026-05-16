package com.easybbs.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;



public class ForumArticleAttachment implements Serializable {


	
	private String fileId;

	
	private String articleId;

	
	private String userId;

	
	private Long fileSize;

	
	private String fileName;

	
	private Integer downloadCount;

	
	private String filePath;

	
	private Integer fileType;

	
	private Integer integral;


	public void setFileId(String fileId){
		this.fileId = fileId;
	}

	public String getFileId(){
		return this.fileId;
	}

	public void setArticleId(String articleId){
		this.articleId = articleId;
	}

	public String getArticleId(){
		return this.articleId;
	}

	public void setUserId(String userId){
		this.userId = userId;
	}

	public String getUserId(){
		return this.userId;
	}

	public void setFileSize(Long fileSize){
		this.fileSize = fileSize;
	}

	public Long getFileSize(){
		return this.fileSize;
	}

	public void setFileName(String fileName){
		this.fileName = fileName;
	}

	public String getFileName(){
		return this.fileName;
	}

	public void setDownloadCount(Integer downloadCount){
		this.downloadCount = downloadCount;
	}

	public Integer getDownloadCount(){
		return this.downloadCount;
	}

	public void setFilePath(String filePath){
		this.filePath = filePath;
	}

	public String getFilePath(){
		return this.filePath;
	}

	public void setFileType(Integer fileType){
		this.fileType = fileType;
	}

	public Integer getFileType(){
		return this.fileType;
	}

	public void setIntegral(Integer integral){
		this.integral = integral;
	}

	public Integer getIntegral(){
		return this.integral;
	}

	@Override
	public String toString (){
		return "文件ID:"+(fileId == null ? "空" : fileId)+"，文章ID:"+(articleId == null ? "空" : articleId)+"，用户id:"+(userId == null ? "空" : userId)+"，文件大小:"+(fileSize == null ? "空" : fileSize)+"，文件名称:"+(fileName == null ? "空" : fileName)+"，下载次数:"+(downloadCount == null ? "空" : downloadCount)+"，文件路径:"+(filePath == null ? "空" : filePath)+"，文件类型:"+(fileType == null ? "空" : fileType)+"，下载所需积分:"+(integral == null ? "空" : integral);
	}
}
