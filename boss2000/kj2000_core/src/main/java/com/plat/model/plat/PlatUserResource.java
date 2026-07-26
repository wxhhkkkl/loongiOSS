package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("PlatUserResource")
public class PlatUserResource {

	private String userResourceId;
	private String userId;
	private String resourceId;
	private String creator;
	private Date creatTime;
	
	
	
	public PlatUserResource() {
		super();
	}
	public PlatUserResource(String userResourceId, String userId, String resourceId, String creator, Date creatTime) {
		super();
		this.userResourceId = userResourceId;
		this.userId = userId;
		this.resourceId = resourceId;
		this.creator = creator;
		this.creatTime = creatTime;
	}
	public String getUserResourceId() {
		return userResourceId;
	}
	public void setUserResourceId(String userResourceId) {
		this.userResourceId = userResourceId;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getResourceId() {
		return resourceId;
	}
	public void setResourceId(String resourceId) {
		this.resourceId = resourceId;
	}
	public String getCreator() {
		return creator;
	}
	public void setCreator(String creator) {
		this.creator = creator;
	}
	public Date getCreatTime() {
		return creatTime;
	}
	public void setCreatTime(Date creatTime) {
		this.creatTime = creatTime;
	}
	
	
}
