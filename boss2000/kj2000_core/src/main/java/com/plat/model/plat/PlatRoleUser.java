package com.plat.model.plat;

import org.apache.ibatis.type.Alias;

@Alias("PlatRoleUser")
public class PlatRoleUser implements java.io.Serializable{

	private static final long serialVersionUID = -3837877234281900405L;
	private long roleUserId ;
	private long roleId ;
	private long userId ;
	
	public PlatRoleUser(){
	}
	public PlatRoleUser(long roleId){
		this.roleId = roleId ;
	}
	public PlatRoleUser(long roleId , long userId){
		this.roleId = roleId ;
		this.userId = userId ;
	}
	public long getRoleUserId() {
		return roleUserId;
	}
	public void setRoleUserId(long roleUserId) {
		this.roleUserId = roleUserId;
	}
	public long getRoleId() {
		return roleId;
	}
	public void setRoleId(long roleId) {
		this.roleId = roleId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	

}
