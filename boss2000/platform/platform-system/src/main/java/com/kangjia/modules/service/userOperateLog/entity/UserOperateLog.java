package com.kangjia.modules.service.userOperateLog.entity;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 用户操作记录
 * @Author: jeecg-boot
 * @Date:   2020-12-11
 * @Version: V1.0
 */
@Data
@TableName("user_operate_log")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="user_operate_log对象", description="用户操作记录")
public class UserOperateLog {
    
	/**operlogId*/
	@Excel(name = "operlogId", width = 15)
    @ApiModelProperty(value = "operlogId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer operlogId;
	/**secUserId*/
	@Excel(name = "secUserId", width = 15)
    @ApiModelProperty(value = "secUserId")
	private java.lang.Integer secUserId;
	/**userName*/
	@Excel(name = "userName", width = 15)
    @ApiModelProperty(value = "userName")
	private java.lang.String userName;
	/**companyId*/
	@Excel(name = "companyId", width = 15)
    @ApiModelProperty(value = "companyId")
	private java.lang.Integer companyId;
	/**hierarchy*/
	@Excel(name = "hierarchy", width = 15)
    @ApiModelProperty(value = "hierarchy")
	private java.lang.String hierarchy;
	/**funId*/
	@Excel(name = "funId", width = 15)
    @ApiModelProperty(value = "funId")
	private java.lang.String funId;
	/**funName*/
	@Excel(name = "funName", width = 15)
    @ApiModelProperty(value = "funName")
	private java.lang.String funName;
	/**resTypeName*/
	@Excel(name = "resTypeName", width = 15)
    @ApiModelProperty(value = "resTypeName")
	private java.lang.String resTypeName;
	/**resId*/
	@Excel(name = "resId", width = 15)
    @ApiModelProperty(value = "resId")
	private java.lang.String resId;
	/**resName*/
	@Excel(name = "resName", width = 15)
    @ApiModelProperty(value = "resName")
	private java.lang.String resName;
	/**operDesc*/
	@Excel(name = "operDesc", width = 15)
    @ApiModelProperty(value = "operDesc")
	private java.lang.String operDesc;
	/**operTime*/
	@Excel(name = "operTime", width = 15)
    @ApiModelProperty(value = "operTime")
	private java.lang.String operTime;
	/**isSuccess*/
	@Excel(name = "isSuccess", width = 15)
    @ApiModelProperty(value = "isSuccess")
	private java.lang.Integer isSuccess;
}
