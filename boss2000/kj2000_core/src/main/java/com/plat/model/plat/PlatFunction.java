package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("PlatFunction")
public class PlatFunction implements java.io.Serializable{
	private static final long serialVersionUID = 6807350902441920600L;
	private long functionId;
	private Long resourceId;
	private String functionCode;
	private String functionName;
	private Integer status;
	private String memo;
	private String creator;
	private Date createTime;
	public long getFunctionId() {
		return functionId;
	}
	public void setFunctionId(long functionId) {
		this.functionId = functionId;
	}
	
	public String getFunctionCode() {
		return functionCode;
	}
	public Long getResourceId() {
		return resourceId;
	}
	public void setResourceId(Long resourceId) {
		this.resourceId = resourceId;
	}
	public void setFunctionCode(String functionCode) {
		this.functionCode = functionCode;
	}
	public String getFunctionName() {
		return functionName;
	}
	public void setFunctionName(String functionName) {
		this.functionName = functionName;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}
	public String getCreator() {
		return creator;
	}
	public void setCreator(String creator) {
		this.creator = creator;
	}
	public Date getCreateTime() {
		return createTime;
	}
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

}
