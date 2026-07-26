package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("PlatResource")
public class PlatResource implements java.io.Serializable{
	
	private static final long serialVersionUID = -2338602425050141359L;
	private long resourceId;
	private String resourceCode;
	private String resourceName;
	private String resourceUrl;
	private Integer status;
	private int sort;
	private long resourcePid;
	private String creator;
	private Date createTime;
	private Integer isLeaf;
	private String memo;
	
	public long getResourceId() {
		return resourceId;
	}
	public void setResourceId(long resourceId) {
		this.resourceId = resourceId;
	}
	public String getResourceCode() {
		return resourceCode;
	}
	public void setResourceCode(String resourceCode) {
		this.resourceCode = resourceCode;
	}
	public String getResourceName() {
		return resourceName;
	}
	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}
	public String getResourceUrl() {
		return resourceUrl;
	}
	public void setResourceUrl(String resourceUrl) {
		this.resourceUrl = resourceUrl;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public int getSort() {
		return sort;
	}
	public void setSort(int sort) {
		this.sort = sort;
	}
	public long getResourcePid() {
		return resourcePid;
	}
	public void setResourcePid(long resourcePid) {
		this.resourcePid = resourcePid;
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
	public Integer getIsLeaf() {
		return isLeaf;
	}
	public void setIsLeaf(Integer isLeaf) {
		this.isLeaf = isLeaf;
	}
	public String getMemo() {
		return memo;
	}
	public void setMemo(String memo) {
		this.memo = memo;
	}

}
