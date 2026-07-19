package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("PlatRole")
public class PlatRole implements java.io.Serializable{
	
	private static final long serialVersionUID = 7705239676911915196L;
	private long roleId;
	private String roleName;
	private String roleCode;
	private Integer status;
	private String memo;
	private String creator;
	private Date createTime;
	private Long orgId;
	private String orgName ;
	private int role_gradeid;
	
	public PlatRole(){
		
	}

	public long getRoleId() {
		return roleId;
	}

	public void setRoleId(long roleId) {
		this.roleId = roleId;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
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

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public String getOrgName() {
		return orgName;
	}

	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public int getRole_gradeid() {
		return role_gradeid;
	}

	public void setRole_gradeid(int role_gradeid) {
		this.role_gradeid = role_gradeid;
	}
	
	
	
}
