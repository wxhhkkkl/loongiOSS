package com.plat.model.plat;

import org.apache.ibatis.type.Alias;

@Alias("PlatRoleFunction")
public class PlatRoleFunction implements java.io.Serializable{
	
	private static final long serialVersionUID = -133782640492926617L;
	private Long roleFunctionId ;
	private Long roleId ;
	private Long functionId ;
	//非数据库字段，辅助查询
	private Long resourceId;
	
	public Long getRoleFunctionId() {
		return roleFunctionId;
	}
	public void setRoleFunctionId(Long roleFunctionId) {
		this.roleFunctionId = roleFunctionId;
	}
	public Long getRoleId() {
		return roleId;
	}
	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}
	public Long getFunctionId() {
		return functionId;
	}
	public void setFunctionId(Long functionId) {
		this.functionId = functionId;
	}
	public Long getResourceId() {
		return resourceId;
	}
	public void setResourceId(Long resourceId) {
		this.resourceId = resourceId;
	}
	

}
