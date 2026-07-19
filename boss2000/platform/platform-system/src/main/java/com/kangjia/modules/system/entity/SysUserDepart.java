package com.kangjia.modules.system.entity;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
@Data
@TableName("sys_user_depart")
public class SysUserDepart implements Serializable {
	private static final long serialVersionUID = 1L;
	
	/**主键id*/
    @TableId(type = IdType.UUID)
	private String id;
	/**用户id*/
	private String userId;
	/**部门id*/
	private Integer deptId;
	public SysUserDepart(String id, String userId, Integer depId) {
		super();
		this.id = id;
		this.userId = userId;
		this.deptId = depId;
	}

	public SysUserDepart(String id, Integer departId) {
		this.userId = id;
		this.deptId = departId;
	}
}
