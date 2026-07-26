package com.kangjia.modules.service.companyPackage.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 机构套餐
 * @Author: jeecg-boot
 * @Date:   2021-09-24
 * @Version: V1.0
 */
@Data
@TableName("company_package")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="company_package对象", description="机构套餐")
public class CompanyPackage {
    
	/**id*/
	@TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "id")
	private java.lang.Integer id;
	/**资源类型 1:代理商 2:设备*/
	@Excel(name = "资源类型 1:代理商 2:设备", width = 15)
    @ApiModelProperty(value = "资源类型 1:代理商 2:设备")
	private java.lang.Integer resType;
	/**资源ID*/
	@Excel(name = "资源ID", width = 15)
    @ApiModelProperty(value = "资源ID")
	private java.lang.Integer resId;
	/**hierarchy*/
	@Excel(name = "hierarchy", width = 15)
    @ApiModelProperty(value = "hierarchy")
	private String hierarchy;
	/**租户标识*/
	@Excel(name = "租户标识", width = 15)
    @ApiModelProperty(value = "租户标识")
	private java.lang.Integer companyId;
	/**套餐开始时间*/
	@Excel(name = "套餐开始时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "套餐开始时间")
	private java.util.Date rentStartDate;
	/**套餐结束时间*/
	@Excel(name = "套餐结束时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "套餐结束时间")
	private java.util.Date expiryDate;
	/**充值检测次数*/
	@Excel(name = "充值检测次数", width = 15)
    @ApiModelProperty(value = "充值检测次数")
	private java.lang.Integer rechargeInsepectCount;
	/**次数套餐的已检测次数*/
	@Excel(name = "次数套餐的已检测次数", width = 15)
    @ApiModelProperty(value = "次数套餐的已检测次数")
	private java.lang.Integer inspectedCount;
	/**终端负责人*/
	@Excel(name = "终端负责人", width = 15)
    @ApiModelProperty(value = "终端负责人")
	private String terminalManager;
	/**终端负责人联系电话*/
	@Excel(name = "终端负责人联系电话", width = 15)
    @ApiModelProperty(value = "终端负责人联系电话")
	@TableField(value="t_manager_phone")
	private String tManagerPhone;
	/**运营负责人*/
	@Excel(name = "运营负责人", width = 15)
    @ApiModelProperty(value = "运营负责人")
	private String operationManager;
	/**运营负责人联系电话*/
	@Excel(name = "运营负责人联系电话", width = 15)
    @ApiModelProperty(value = "运营负责人联系电话")
	@TableField(value="o_manager_phone")
	private String oManagerPhone;
	/**使能状态：0 禁止 1 使能*/
	@Excel(name = "使能状态：0 禁止 1 使能", width = 15)
    @ApiModelProperty(value = "使能状态：0 禁止 1 使能")
	private java.lang.Integer enableStatus;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private String remark;
	/**createBy*/
	@Excel(name = "createBy", width = 15)
    @ApiModelProperty(value = "createBy")
	private java.lang.Integer createBy;
	/**createDate*/
	@Excel(name = "createDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createDate")
	private java.util.Date createDate;
	/**updateBy*/
	@Excel(name = "updateBy", width = 15)
    @ApiModelProperty(value = "updateBy")
	private java.lang.Integer updateBy;
	/**updateDate*/
	@Excel(name = "updateDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateDate")
	private java.util.Date updateDate;
	
	@TableField(exist=false)
	private String resName;
	@TableField(exist=false)
	private String companyName;
	
	
	public String gettManagerPhone() {
		return tManagerPhone;
	}
	public void settManagerPhone(String tManagerPhone) {
		this.tManagerPhone = tManagerPhone;
	}
	public String getoManagerPhone() {
		return oManagerPhone;
	}
	public void setoManagerPhone(String oManagerPhone) {
		this.oManagerPhone = oManagerPhone;
	}
	
	
	
	
}
