package com.easybbs.entity.query;




public class SysSettingQuery extends BaseParam {


	
	private String code;

	private String codeFuzzy;

	
	private String jsonContent;

	private String jsonContentFuzzy;


	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return this.code;
	}

	public void setCodeFuzzy(String codeFuzzy){
		this.codeFuzzy = codeFuzzy;
	}

	public String getCodeFuzzy(){
		return this.codeFuzzy;
	}

	public void setJsonContent(String jsonContent){
		this.jsonContent = jsonContent;
	}

	public String getJsonContent(){
		return this.jsonContent;
	}

	public void setJsonContentFuzzy(String jsonContentFuzzy){
		this.jsonContentFuzzy = jsonContentFuzzy;
	}

	public String getJsonContentFuzzy(){
		return this.jsonContentFuzzy;
	}

}
