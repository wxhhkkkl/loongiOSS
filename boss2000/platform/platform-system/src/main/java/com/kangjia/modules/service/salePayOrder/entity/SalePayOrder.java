package com.kangjia.modules.service.salePayOrder.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 租赁变更日志
 * @Author: jeecg-boot
 * @Date:   2020-12-11
 * @Version: V1.0
 */
@Data
@TableName("sale_pay_order")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="sale_pay_order对象", description="租赁变更日志")
public class SalePayOrder {
    
	/**orderId*/
	@Excel(name = "orderId", width = 15)
    @ApiModelProperty(value = "orderId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer orderId;
	/**orderNum*/
	@Excel(name = "orderNum", width = 15)
    @ApiModelProperty(value = "orderNum")
	private java.lang.String orderNum;
	/**orderTime*/
	@Excel(name = "orderTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "orderTime")
	private java.util.Date orderTime;
	/**代理商id*/
	@Excel(name = "代理商id", width = 15)
    @ApiModelProperty(value = "代理商id")
	private java.lang.Integer companyId;
	/**层级*/
	@Excel(name = "层级", width = 15)
    @ApiModelProperty(value = "层级")
	private java.lang.String hierarchy;
	/**设备SN*/
	@Excel(name = "设备SN", width = 15)
    @ApiModelProperty(value = "设备SN")
	private java.lang.String snNum;
	/**原设备有效期*/
	@Excel(name = "原设备有效期", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "原设备有效期")
	private java.util.Date oExpiryDate;
	/**原充值检测次数*/
	@Excel(name = "原充值检测次数", width = 15)
    @ApiModelProperty(value = "原充值检测次数")
	private java.lang.Integer oRechargeInsepectCount;
	/**原始次数套餐的已检测次数*/
	@Excel(name = "原始次数套餐的已检测次数", width = 15)
    @ApiModelProperty(value = "原始次数套餐的已检测次数")
	private java.lang.Integer oInspectedCount;
	/**原始设备租赁开始时间*/
	@Excel(name = "原始设备租赁开始时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "原始设备租赁开始时间")
	private java.util.Date oRentStartDate;
	/**设备有效期*/
	@Excel(name = "设备有效期", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "设备有效期")
	private java.util.Date expiryDate;
	/**充值检测次数*/
	@Excel(name = "充值检测次数", width = 15)
    @ApiModelProperty(value = "充值检测次数")
	private java.lang.Integer rechargeInsepectCount;
	/**次数套餐的已检测次数*/
	@Excel(name = "次数套餐的已检测次数", width = 15)
    @ApiModelProperty(value = "次数套餐的已检测次数")
	private java.lang.Integer inspectedCount;
	/**本次充值次数*/
	@Excel(name = "本次充值次数", width = 15)
    @ApiModelProperty(value = "本次充值次数")
	private java.lang.Integer rechargeCount;
	/**本次设备租赁开始时间*/
	@Excel(name = "本次设备租赁开始时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "本次设备租赁开始时间")
	private java.util.Date rentStartDate;
	/**本次充值天数*/
	@Excel(name = "本次充值天数", width = 15)
    @ApiModelProperty(value = "本次充值天数")
	private java.lang.Integer rechargeDay;
	/**支付流水号*/
	@Excel(name = "支付流水号", width = 15)
    @ApiModelProperty(value = "支付流水号")
	private java.lang.String payNum;
	/**支付次数*/
	@Excel(name = "支付次数", width = 15)
    @ApiModelProperty(value = "支付次数")
	private java.math.BigDecimal payPrice;
	/**支付时间*/
	@Excel(name = "支付时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "支付时间")
	private java.util.Date payTime;
	/**支付状态(1：未支付, 2：已支付)*/
	@Excel(name = "支付状态(1：未支付, 2：已支付)", width = 15)
    @ApiModelProperty(value = "支付状态(1：未支付, 2：已支付)")
	private java.lang.Integer payStatus;
	/**是否退款 0:否 1:是*/
	@Excel(name = "是否退款 0:否 1:是", width = 15)
    @ApiModelProperty(value = "是否退款 0:否 1:是")
	private java.lang.Integer isRefund;
	/**支付来源 1：平台 2：微信*/
	@Excel(name = "支付来源 1：平台 2：微信", width = 15)
    @ApiModelProperty(value = "支付来源 1：平台 2：微信")
	private java.lang.Integer paySource;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
	private java.lang.String remark;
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
}
