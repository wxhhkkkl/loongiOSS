package com.kangjia.modules.service.erp.erpChangeNeOrder.entity;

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
 * @Description: ERP设备分销记录单
 * @Author: jeecg-boot
 * @Date:   2021-07-08
 * @Version: V1.0
 */
@Data
@TableName("erp_change_ne_order")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="erp_change_ne_order对象", description="ERP设备分销记录单")
public class ErpChangeNeOrder {
    
	/**changeOrderId*/
	@Excel(name = "changeOrderId", width = 15)
    @ApiModelProperty(value = "changeOrderId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer changeOrderId;
	/**分销单号*/
	@Excel(name = "分销单号", width = 15)
    @ApiModelProperty(value = "分销单号")
	private java.lang.String changeOrderNo;
	/**类型：2分销*/
	@Excel(name = "类型：2分销", width = 15)
    @ApiModelProperty(value = "类型：2分销")
	private java.lang.Integer reverseType;
	/**合作来源机构ID*/
	@Excel(name = "合作来源机构ID", width = 15)
    @ApiModelProperty(value = "合作来源机构ID")
	private java.lang.Integer belongCompanyId;
	/**合作来源机构层级*/
	@Excel(name = "合作来源机构层级", width = 15)
    @ApiModelProperty(value = "合作来源机构层级")
	private java.lang.String belongHierarchy;
	/**设备原归属机构*/
	@Excel(name = "设备原归属机构", width = 15)
    @ApiModelProperty(value = "设备原归属机构")
	private java.lang.Integer oldCompanyId;
	/**设备原归属机构层级*/
	@Excel(name = "设备原归属机构层级", width = 15)
    @ApiModelProperty(value = "设备原归属机构层级")
	private java.lang.String oldHierarchy;
	/**设备原企业名称(来自外部)*/
	@Excel(name = "设备原企业名称(来自外部)", width = 15)
    @ApiModelProperty(value = "设备原企业名称(来自外部)")
	private java.lang.String companyName;
	/**设备原门店名称(来自外部)*/
	@Excel(name = "设备原门店名称(来自外部)", width = 15)
    @ApiModelProperty(value = "设备原门店名称(来自外部)")
	private java.lang.String shopName;
	/**新企业ID*/
	@Excel(name = "新企业ID", width = 15)
    @ApiModelProperty(value = "新企业ID")
	private java.lang.Integer newCompanyId;
	/**新企业层级*/
	@Excel(name = "新企业层级", width = 15)
    @ApiModelProperty(value = "新企业层级")
	private java.lang.String newCompanyHierarchy;
	/**新企业名称*/
	@Excel(name = "新企业名称", width = 15)
    @ApiModelProperty(value = "新企业名称")
	private java.lang.String newCompanyName;
	/**门店ID*/
	@Excel(name = "门店ID", width = 15)
    @ApiModelProperty(value = "门店ID")
	private java.lang.Integer newShopId;
	/**门店层级*/
	@Excel(name = "门店层级", width = 15)
    @ApiModelProperty(value = "门店层级")
	private java.lang.String newShopHierarchy;
	/**门店名称*/
	@Excel(name = "门店名称", width = 15)
    @ApiModelProperty(value = "门店名称")
	private java.lang.String newShopName;
	/**snNum*/
	@Excel(name = "snNum", width = 15)
    @ApiModelProperty(value = "snNum")
	private java.lang.String snNum;
	/**地址*/
	@Excel(name = "地址", width = 15)
    @ApiModelProperty(value = "地址")
	private java.lang.String address;
	/**管理人*/
	@Excel(name = "管理人", width = 15)
    @ApiModelProperty(value = "管理人")
	private java.lang.String manager;
	/**管理人手机号*/
	@Excel(name = "管理人手机号", width = 15)
    @ApiModelProperty(value = "管理人手机号")
	private java.lang.String managerPhone;
	/**申请分销时间*/
	@Excel(name = "申请分销时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "申请分销时间")
	private java.util.Date orderTime;
	/**审核状态：1：通过，2：退回*/
	@Excel(name = "审核状态：1：通过，2：退回", width = 15)
    @ApiModelProperty(value = "审核状态：1：通过，2：退回")
	private java.lang.Integer ackStatus;
	/**审核备注*/
	@Excel(name = "审核备注", width = 15)
    @ApiModelProperty(value = "审核备注")
	private java.lang.String ackInfo;
	/**审核时间*/
	@Excel(name = "审核时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "审核时间")
	private java.util.Date ackTime;
	/**审核人*/
	@Excel(name = "审核人", width = 15)
    @ApiModelProperty(value = "审核人")
	private java.lang.String ackUser;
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
	
	
	@TableField(exist=false)
	private String belongCompanyName;
	@TableField(exist=false)
	private String oldCompanyName;
}
