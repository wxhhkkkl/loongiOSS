package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("PlatUser")
public class PlatUser implements java.io.Serializable{
	
	private static final long serialVersionUID = -320021671557066911L;
	private Long userId;
	private String username;
	private String password;
	private String realName;
	private Integer gender;
	private String position;
	private String userTel;
	private String userEmail;
	private Integer status;
	private String creator;
	private Date createTime;
	private Long orgId;
	private String orgName;
	private String hierarchy;
	private String mgrCompanyIds;
	private Integer type;
	private Integer linkedId;
	private Integer is_manage_area;
	
	public Integer getType() {
		return type;
	}
	public void setType(Integer type) {
		this.type = type;
	}
	public Integer getLinkedId() {
		return linkedId;
	}
	public void setLinkedId(Integer linkedId) {
		this.linkedId = linkedId;
	}
	public String getOrgName() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRealName() {
		return realName;
	}
	public void setRealName(String realName) {
		this.realName = realName;
	}
	public Integer getGender() {
		return gender;
	}
	public void setGender(Integer gender) {
		this.gender = gender;
	}
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public String getUserTel() {
		return userTel;
	}
	public void setUserTel(String userTel) {
		this.userTel = userTel;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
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
	public Long getOrgId() {
		return orgId;
	}
	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}
	public String getMgrCompanyIds() {
		return mgrCompanyIds;
	}
	public void setMgrCompanyIds(String mgrCompanyIds) {
		this.mgrCompanyIds = mgrCompanyIds;
	}
	public String getHierarchy() {
		return hierarchy;
	}
	public void setHierarchy(String hierarchy) {
		this.hierarchy = hierarchy;
	}
	public Integer getIs_manage_area() {
		return is_manage_area;
	}
	public void setIs_manage_area(Integer is_manage_area) {
		this.is_manage_area = is_manage_area;
	}
	

}
