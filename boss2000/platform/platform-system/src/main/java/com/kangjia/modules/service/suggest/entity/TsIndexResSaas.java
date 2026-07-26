package com.kangjia.modules.service.suggest.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;

import java.util.Date;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: saas化指标建议适用范围
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Data
@TableName("ts_index_res_saas")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ts_index_res_saas对象", description="saas化指标建议适用范围")
public class TsIndexResSaas {
    
	/**saasResId*/
	@Excel(name = "saasResId", width = 15)
    @ApiModelProperty(value = "saasResId")
	@TableId(type = IdType.AUTO)
	private java.lang.Integer saasResId;
	/**saasTemplateName*/
	@Excel(name = "saasTemplateName", width = 15)
    @ApiModelProperty(value = "saasTemplateName")
	private java.lang.String saasTemplateName;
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
	private java.lang.String hierarchy;
	/**使能状态  0:禁止 1:使能*/
	@Excel(name = "使能状态  0:禁止 1:使能", width = 15)
    @ApiModelProperty(value = "使能状态  0:禁止 1:使能")
	private java.lang.Integer enableStatus;
	/**是否删除  1:否  -1:是*/
	@Excel(name = "是否删除  1:否  -1:是", width = 15)
    @ApiModelProperty(value = "是否删除  1:否  -1:是")
	@TableLogic(value="1",delval="-1")
	private java.lang.Integer delFlag;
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
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;

	private String  templateDescribe;
	@TableField(exist=false)
	private String resName;
	public TsIndexResSaas() {
		super();
	}
	public TsIndexResSaas(String saasTemplateName, Integer resType, Integer resId, String hierarchy,
			Integer enableStatus, Integer createBy, Date createDate,
			String remark, String templateDescribe) {
		super();
		this.saasTemplateName = saasTemplateName;
		this.resType = resType;
		this.resId = resId;
		this.hierarchy = hierarchy;
		this.enableStatus = enableStatus;
		this.createBy = createBy;
		this.createDate = createDate;
		this.remark = remark;
		this.templateDescribe = templateDescribe;
	}
	
	
	
	
}
