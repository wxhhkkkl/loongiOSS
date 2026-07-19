package com.plat.model.plat;

import java.util.Date;

import org.apache.ibatis.type.Alias;

@Alias("PlatOrg")
public class PlatOrg implements java.io.Serializable{
	private static final long serialVersionUID = -847183433807918410L;
	private long orgId;
	private String orgName;
	private String orgCode;
	private String orgAddr;
	private String orgTel;
	private int status;
	private Date createTime;
	private String creator;
	private Integer isLeaf;
	private String company_logo;
	private long orgPid ;
	
	public PlatOrg(){
		
	}
	
	public PlatOrg(long orgId){
		this.orgId = orgId ;
	}
	
	public long getOrgPid() {
		return orgPid;
	}
	public void setOrgPid(long orgPid) {
		this.orgPid = orgPid;
	}
	public long getOrgId() {
		return orgId;
	}
	public void setOrgId(long orgId) {
		this.orgId = orgId;
	}
	public String getOrgName() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}
	public String getOrgCode() {
		return orgCode;
	}
	public void setOrgCode(String orgCode) {
		this.orgCode = orgCode;
	}
	public String getOrgAddr() {
		return orgAddr;
	}
	public void setOrgAddr(String orgAddr) {
		this.orgAddr = orgAddr;
	}
	public String getOrgTel() {
		return orgTel;
	}
	public void setOrgTel(String orgTel) {
		this.orgTel = orgTel;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public Date getCreateTime() {
		return createTime;
	}
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
	public String getCreator() {
		return creator;
	}
	public void setCreator(String creator) {
		this.creator = creator;
	}
	public Integer getIsLeaf() {
		return isLeaf;
	}
	public void setIsLeaf(Integer isLeaf) {
		this.isLeaf = isLeaf;
	}

	public String getCompany_logo() {
		return company_logo;
	}

	public void setCompany_logo(String company_logo) {
		this.company_logo = company_logo;
	}
	
	

}
