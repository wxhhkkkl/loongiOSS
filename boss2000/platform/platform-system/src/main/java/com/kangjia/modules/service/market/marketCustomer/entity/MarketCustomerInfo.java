package com.kangjia.modules.service.market.marketCustomer.entity;

import java.util.Date;

import javax.validation.constraints.NotBlank;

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
 * @Description: 营销客户
 * @Author: jeecg-boot
 * @Date:   2021-09-13
 * @Version: V1.0
 */
@Data
@TableName("market_customer_info")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="market_customer_info对象", description="营销客户")
public class MarketCustomerInfo {
    
	/**marketCustomerId*/
	@Excel(name = "marketCustomerId", width = 15)
    @ApiModelProperty(value = "marketCustomerId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer marketCustomerId;
	/**客户名称*/
	@Excel(name = "客户名称", width = 15)
    @ApiModelProperty(value = "客户名称")
	private java.lang.String name;
	/**客户拼音码*/
	@Excel(name = "客户拼音码", width = 15)
    @ApiModelProperty(value = "客户拼音码")
	private java.lang.String pym;
	/**联系人*/
	@Excel(name = "联系人", width = 15)
    @ApiModelProperty(value = "联系人")
	@NotBlank
	private java.lang.String personName;
	@TableField(exist=false)
	private String smsCode;
	private String job;
	/**性别：1男2女*/
	@Excel(name = "性别：1男2女", width = 15)
    @ApiModelProperty(value = "性别：1男2女")
	private java.lang.Integer sex;
	/**手机号*/
	@Excel(name = "手机号", width = 15)
    @ApiModelProperty(value = "手机号")
	@NotBlank
	private java.lang.String mobile;
	/**邮箱*/
	@Excel(name = "邮箱", width = 15)
    @ApiModelProperty(value = "邮箱")
	private java.lang.String email;
	/**ERP数据唯一标识*/
	@Excel(name = "ERP数据唯一标识", width = 15)
    @ApiModelProperty(value = "ERP数据唯一标识")
	private java.lang.Integer ord;
	/**ERP客户编码*/
	@Excel(name = "ERP客户编码", width = 15)
    @ApiModelProperty(value = "ERP客户编码")
	private java.lang.String khid;
	/**客户分类*/
	@Excel(name = "客户分类", width = 15)
    @ApiModelProperty(value = "客户分类")
	private java.lang.String sort1;
	/**客户来源*/
	@Excel(name = "客户来源", width = 15)
    @ApiModelProperty(value = "客户来源")
	private java.lang.Integer ly;
	/**来源渠道*/
	@Excel(name = "来源渠道", width = 15)
    @ApiModelProperty(value = "来源渠道")
	private java.lang.Integer qd;
	@Excel(name = "营销方案", width = 15)
    @ApiModelProperty(value = "营销方案")
	private Integer fa;
	/**是否积分*/
	@Excel(name = "是否积分", width = 15)
    @ApiModelProperty(value = "是否积分")
	private java.lang.Integer jf2;
	/**客户区域名称*/
	@Excel(name = "客户区域名称", width = 15)
    @ApiModelProperty(value = "客户区域名称")
	private java.lang.String area;
	/**客户区域ID*/
	@Excel(name = "客户区域ID", width = 15)
    @ApiModelProperty(value = "客户区域ID")
	private java.lang.Integer areaId;
	/**客户行业*/
	@Excel(name = "客户行业", width = 15)
    @ApiModelProperty(value = "客户行业")
	private java.lang.String trade;
	/**客户行业ID*/
	@Excel(name = "客户行业ID", width = 15)
    @ApiModelProperty(value = "客户行业ID")
	private java.lang.Integer tradeId;
	/**客户地址*/
	@Excel(name = "客户地址", width = 15)
    @ApiModelProperty(value = "客户地址")
	private java.lang.String address;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
	private java.lang.String intro;
	/**ERP 同步操作结果：1：成功，0：失败*/
	@Excel(name = "ERP 同步操作结果：1：成功，0：失败", width = 15)
    @ApiModelProperty(value = "ERP 同步操作结果：1：成功，0：失败")
	private java.lang.Integer operateResult;
	/**操作结果描述*/
	@Excel(name = "操作结果描述", width = 15)
    @ApiModelProperty(value = "操作结果描述")
	private java.lang.String operateDesc;
	/**系统用户ID*/
	@Excel(name = "系统用户ID", width = 15)
    @ApiModelProperty(value = "系统用户ID")
	private java.lang.Integer createBy;
	/**createDate*/
	@Excel(name = "createDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createDate")
	private java.util.Date createDate;
	/**系统用户ID*/
	@Excel(name = "系统用户ID", width = 15)
    @ApiModelProperty(value = "系统用户ID")
	private java.lang.Integer updateBy;
	/**updateDate*/
	@Excel(name = "updateDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateDate")
	private java.util.Date updateDate;
	
	
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date startDate;
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date endDate;
}
