package com.kangjia.modules.service.market.paymentGoodsPayOrder.entity;

import java.util.Date;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 支付商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-12-17
 * @Version: V1.0
 */
@Data
@TableName("payment_goods_pay_order")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="payment_goods_pay_order对象", description="支付商品订单表")
public class PaymentGoodsPayOrder {
    
	/**orderId*/
	@Excel(name = "orderId", width = 15)
    @ApiModelProperty(value = "orderId")
	private java.lang.Integer orderId;
	/**报告标识*/
	@Excel(name = "报告标识", width = 15)
    @ApiModelProperty(value = "报告标识")
	private java.lang.String inspectCode;
	/**购买人*/
	@Excel(name = "购买人", width = 15)
    @ApiModelProperty(value = "购买人")
	private java.lang.Integer customerId;
	/**微信的openID*/
	@Excel(name = "微信的openID", width = 15)
    @ApiModelProperty(value = "微信的openID")
	private java.lang.String openId;
	/**用户手机号*/
	@Excel(name = "用户手机号", width = 15)
    @ApiModelProperty(value = "用户手机号")
	private java.lang.String mobile;
	/**用户昵称*/
	@Excel(name = "用户昵称", width = 15)
    @ApiModelProperty(value = "用户昵称")
	private java.lang.String nickName;
	/**订单号*/
	@Excel(name = "订单号", width = 15)
    @ApiModelProperty(value = "订单号")
	private java.lang.String orderNum;
	/**支付流水号*/
	@Excel(name = "支付流水号", width = 15)
    @ApiModelProperty(value = "支付流水号")
	private java.lang.String payNum;
	/**订单时间*/
	@Excel(name = "订单时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "订单时间")
	private java.util.Date orderTime;
	/**支付时间*/
	@Excel(name = "支付时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "支付时间")
	private java.util.Date payTime;
	/**商品名称*/
	@Excel(name = "商品名称", width = 15)
    @ApiModelProperty(value = "商品名称")
	private java.lang.String commodityName;
	/**订单价格*/
	@Excel(name = "订单价格", width = 15)
    @ApiModelProperty(value = "订单价格")
	private java.lang.Double orderPrice;
	/**支付价格*/
	@Excel(name = "支付价格", width = 15)
    @ApiModelProperty(value = "支付价格")
	private java.lang.Double payPrice;
	/**支付方式 1 微信支付*/
	@Excel(name = "支付方式 1 微信支付", width = 15)
    @ApiModelProperty(value = "支付方式 1 微信支付")
	private java.lang.String payType;
	/**支付通道ID*/
	@Excel(name = "支付通道ID", width = 15)
    @ApiModelProperty(value = "支付通道ID")
	private java.lang.Integer payChannelId;
	/**hierarchy*/
	@Excel(name = "hierarchy", width = 15)
    @ApiModelProperty(value = "hierarchy")
	private java.lang.String hierarchy;
	/**设备id*/
	@Excel(name = "设备id", width = 15)
    @ApiModelProperty(value = "设备id")
	private java.lang.Integer deviceId;
	/**snNum*/
	@Excel(name = "snNum", width = 15)
    @ApiModelProperty(value = "snNum")
	private java.lang.String snNum;
	/**代理商ID*/
	@Excel(name = "代理商ID", width = 15)
    @ApiModelProperty(value = "代理商ID")
	private java.lang.Integer deptId;
	/**代理商名称*/
	@Excel(name = "代理商名称", width = 15)
    @ApiModelProperty(value = "代理商名称")
	private java.lang.String deptName;
	/**国家ID*/
	@Excel(name = "国家ID", width = 15)
    @ApiModelProperty(value = "国家ID")
	private java.lang.String countryId;
	/**省ID*/
	@Excel(name = "省ID", width = 15)
    @ApiModelProperty(value = "省ID")
	private java.lang.String provinceId;
	/**市ID*/
	@Excel(name = "市ID", width = 15)
    @ApiModelProperty(value = "市ID")
	private java.lang.String cityId;
	/**地区ID*/
	@Excel(name = "地区ID", width = 15)
    @ApiModelProperty(value = "地区ID")
	private java.lang.String regionId;
	/**大场景ID*/
	@Excel(name = "大场景ID", width = 15)
    @ApiModelProperty(value = "大场景ID")
	private java.lang.Integer scene1Id;
	/**小场景ID*/
	@Excel(name = "小场景ID", width = 15)
    @ApiModelProperty(value = "小场景ID")
	private java.lang.Integer scene2Id;
	/**设备别名*/
	@Excel(name = "设备别名", width = 15)
    @ApiModelProperty(value = "设备别名")
	private java.lang.String deviceName;
	/**发票状态(1：需要, 2：不需要)*/
	@Excel(name = "发票状态(1：需要, 2：不需要)", width = 15)
    @ApiModelProperty(value = "发票状态(1：需要, 2：不需要)")
	private java.lang.Integer invoiceType;
	/**发票信息*/
	@Excel(name = "发票信息", width = 15)
    @ApiModelProperty(value = "发票信息")
	private java.lang.String invoiceId;
	/**支付状态(1：未支付, 2：已支付)*/
	@Excel(name = "支付状态(1：未支付, 2：已支付)", width = 15)
    @ApiModelProperty(value = "支付状态(1：未支付, 2：已支付)")
	private java.lang.Integer payStatus;
	/**订单状态(1：待支付，2：已完成，3：已失效)*/
	@Excel(name = "订单状态(1：待支付，2：已完成，3：已失效)", width = 15)
    @ApiModelProperty(value = "订单状态(1：待支付，2：已完成，3：已失效)")
	private java.lang.Integer orderStatus;
	/**收货地址*/
	@Excel(name = "收货地址", width = 15)
    @ApiModelProperty(value = "收货地址")
	private java.lang.String receivingAddress;
	/**物流单号*/
	@Excel(name = "物流单号", width = 15)
    @ApiModelProperty(value = "物流单号")
	private java.lang.String logisticsNo;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
	private java.lang.String remark;
	
	private String salesmanCode;
	
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date startDate;
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date endDate;
	
}
