package com.kangjia.modules.service.erp.erpStockRecord.entity;

import java.util.Date;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: ERP发货/退货记录
 * @Author: jeecg-boot
 * @Date:   2021-07-23
 * @Version: V1.0
 */
@Data
@TableName("erp_stock_record")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="erp_stock_record对象", description="ERP发货/退货记录")
public class ErpStockRecord {
    
	/**recordId*/
	@Excel(name = "recordId", width = 15)
    @ApiModelProperty(value = "recordId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer recordId;
	/**订单/退单号*/
	@Excel(name = "订单/退单号", width = 15)
    @ApiModelProperty(value = "订单/退单号")
	private java.lang.String orderNum;
	/**订单/退单ID*/
	@Excel(name = "订单/退单ID", width = 15)
    @ApiModelProperty(value = "订单/退单ID")
	private java.lang.Integer orderId;
	/**设备ID*/
	@Excel(name = "设备ID", width = 15)
    @ApiModelProperty(value = "设备ID")
	private java.lang.Integer neId;
	/**设备SN*/
	@Excel(name = "设备SN", width = 15)
    @ApiModelProperty(value = "设备SN")
	private java.lang.String snNum;
	/**设备类型*/
	@Excel(name = "设备类型", width = 15)
    @ApiModelProperty(value = "设备类型")
	private java.lang.String neType;
	/**现在代理商ID*/
	@Excel(name = "现在代理商ID", width = 15)
    @ApiModelProperty(value = "现在代理商ID")
	private java.lang.Integer companyId;
	/**现在代理商层级*/
	@Excel(name = "现在代理商层级", width = 15)
    @ApiModelProperty(value = "现在代理商层级")
	private java.lang.String hierarchy;
	/**httypes*/
	@Excel(name = "httypes", width = 15)
    @ApiModelProperty(value = "htTypes")
	@TableField(value="htTypes")
	private java.lang.String htTypes;
	/**是否退货：1：退货，0：发货*/
	@Excel(name = "是否退货：1：退货，0：发货", width = 15)
    @ApiModelProperty(value = "是否退货：1：退货，0：发货")
	private java.lang.Integer isReturnGoods;
	/**原代理商ID*/
	@Excel(name = "原代理商ID", width = 15)
    @ApiModelProperty(value = "原代理商ID")
	@TableField(value="o_company_id")
	private java.lang.Integer oCompanyId;
	/**原代理商层级*/
	@Excel(name = "原代理商层级", width = 15)
    @ApiModelProperty(value = "原代理商层级")
	@TableField(value="o_hierarchy")
	private java.lang.String oHierarchy;
	/**操作人员*/
	@Excel(name = "操作人员", width = 15)
    @ApiModelProperty(value = "操作人员")
	private java.lang.String operateUser;
	/**ERP系统的发货/退货时间*/
	@Excel(name = "ERP系统的发货/退货时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "ERP系统的发货/退货时间")
	private java.util.Date erpTime;
	/**操作结果：1：成功，0：失败*/
	@Excel(name = "操作结果：1：成功，0：失败", width = 15)
    @ApiModelProperty(value = "操作结果：1：成功，0：失败")
	private java.lang.Integer operateResult;
	/**操作结果描述*/
	@Excel(name = "操作结果描述", width = 15)
    @ApiModelProperty(value = "操作结果描述")
	private java.lang.String operateDesc;
	/**关联确认单*/
	@Excel(name = "关联确认单", width = 15)
    @ApiModelProperty(value = "关联确认单")
	private java.lang.String ackOrderNo;
	/**收货地址*/
	@Excel(name = "收货地址", width = 15)
    @ApiModelProperty(value = "收货地址")
	private java.lang.String address;
	/**物流单号*/
	@Excel(name = "物流单号", width = 15)
    @ApiModelProperty(value = "物流单号")
	private java.lang.String expressNo;
	/**物流公司名称*/
	@Excel(name = "物流公司名称", width = 15)
    @ApiModelProperty(value = "物流公司名称")
	private java.lang.String expressName;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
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
	/**附带信息/自定义2*/
	@Excel(name = "附带信息/自定义2", width = 15)
    @ApiModelProperty(value = "附带信息/自定义2")
	private java.lang.String recordInfo;
	/**客户编码*/
	@Excel(name = "客户编码", width = 15)
    @ApiModelProperty(value = "客户编码")
	private java.lang.String companyCode;
	/**客户信息*/
	@Excel(name = "客户信息", width = 15)
    @ApiModelProperty(value = "分销位置")
	private java.lang.String companyName;
	@TableField(exist=false)
	private String oCompanyName;
	@TableField(exist=false)
	private String belongCompanyName;
	/**现在代理商ID*/
	@Excel(name = "现在代理商ID", width = 15)
    @ApiModelProperty(value = "客户ID")
	private java.lang.Integer belongCompanyId;
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@TableField(exist=false)
	private Date startTime;
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@TableField(exist=false)
	private Date endTime;
	@JsonProperty("oCompanyId")
	public java.lang.Integer getoCompanyId() {
		return oCompanyId;
	}
	public void setoCompanyId(java.lang.Integer oCompanyId) {
		this.oCompanyId = oCompanyId;
	}
	@JsonProperty("oHierarchy")
	public java.lang.String getoHierarchy() {
		return oHierarchy;
	}
	public void setoHierarchy(java.lang.String oHierarchy) {
		this.oHierarchy = oHierarchy;
	}
	@JsonProperty("oCompanyName")
	public String getoCompanyName() {
		return oCompanyName;
	}
	public void setoCompanyName(String oCompanyName) {
		this.oCompanyName = oCompanyName;
	}
	
	
	
}
