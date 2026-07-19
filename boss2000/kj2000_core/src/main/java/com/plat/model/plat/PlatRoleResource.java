package com.plat.model.plat;

import org.apache.ibatis.type.Alias;

@Alias("PlatRoleResource")
public class PlatRoleResource implements java.io.Serializable{
	
	private static final long serialVersionUID = 280965129207158117L;
	private long roleResourceId ;
	private long roleId;
	private long resourceId;
	public PlatRoleResource(){
		
	}
	public PlatRoleResource(long roleId){
		this.roleId = roleId ;
	}
	
	public PlatRoleResource(long roleId , long resourceId){
		this.roleId = roleId ;
		this.resourceId = resourceId ;
	}
	public long getRoleResourceId() {
		return roleResourceId;
	}
	public void setRoleResourceId(long roleResourceId) {
		this.roleResourceId = roleResourceId;
	}
	public long getRoleId() {
		return roleId;
	}
	public void setRoleId(long roleId) {
		this.roleId = roleId;
	}
	public long getResourceId() {
		return resourceId;
	}
	public void setResourceId(long resourceId) {
		this.resourceId = resourceId;
	}
	

}
