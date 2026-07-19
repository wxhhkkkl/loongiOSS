package com.kangjia.modules.service.market.marketGoods.payOrder.entity;

import java.util.Date;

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
 * @Description: 营销商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-06-21
 * @Version: V1.0
 */
@Data
@TableName("market_goods_pay_order")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="market_goods_pay_order对象", description="营销商品订单表")
public class MarketGoodsPayOrder {
    
	/**orderId*/
	@Excel(name = "orderId", width = 15)
    @ApiModelProperty(value = "orderId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer orderId;
	/**商品编码*/
	@Excel(name = "商品编码", width = 15)
    @ApiModelProperty(value = "商品编码")
	private java.lang.String goodsNo;
	/**数量*/
	@Excel(name = "数量", width = 15)
    @ApiModelProperty(value = "数量")
	private java.lang.Integer goodsCnt;
	/**买主*/
	@Excel(name = "买主", width = 15)
    @ApiModelProperty(value = "买主")
	private java.lang.Integer buyerCompanyId;
	/**买主hierarchy*/
	@Excel(name = "买主hierarchy", width = 15)
    @ApiModelProperty(value = "买主hierarchy")
	private java.lang.String buyerHierarchy;
	/**类型：1VIP卡/记名计次卡*/
	@Excel(name = "类型：1VIP卡/记名计次卡", width = 15)
    @ApiModelProperty(value = "类型：1VIP卡/记名计次卡")
	private java.lang.Integer goodsType;
	/**销售渠道 1 第三方API渠道*/
	@Excel(name = "销售渠道 1 第三方API渠道", width = 15)
    @ApiModelProperty(value = "销售渠道 1 第三方API渠道")
	private java.lang.Integer salesChannel;
	/**支付金额*/
	@Excel(name = "支付金额", width = 15)
    @ApiModelProperty(value = "支付金额")
	private java.lang.Double payPrice;
	/**销售门店*/
	@Excel(name = "销售门店", width = 15)
    @ApiModelProperty(value = "销售门店")
	private java.lang.String shopName;
	/**销售人员*/
	@Excel(name = "销售人员", width = 15)
    @ApiModelProperty(value = "销售人员")
	private java.lang.String salesman;
	/**销售人员联系方式*/
	@Excel(name = "销售人员联系方式", width = 15)
    @ApiModelProperty(value = "销售人员联系方式")
	@TableField(value="salemanTel")
	private java.lang.String salemanTel;
	/**微信订单号*/
	@Excel(name = "微信订单号", width = 15)
    @ApiModelProperty(value = "微信订单号")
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
	/**商品名称/SKU*/
	@Excel(name = "商品名称/SKU", width = 15)
    @ApiModelProperty(value = "商品名称/SKU")
	private java.lang.String commodityName;
	/**支付方式 1 第三方收款方式*/
	@Excel(name = "支付方式 1 第三方收款方式", width = 15)
    @ApiModelProperty(value = "支付方式 1 第三方收款方式")
	private java.lang.Integer payType;
	/**支付状态(1：未支付, 2：已支付)*/
	@Excel(name = "支付状态(1：未支付, 2：已支付)", width = 15)
    @ApiModelProperty(value = "支付状态(1：未支付, 2：已支付)")
	private java.lang.Integer payStatus;
	/**订单信息*/
	@Excel(name = "订单信息", width = 15)
    @ApiModelProperty(value = "订单信息")
	private java.lang.String orderInfo;
	/**订单状态，1成功，2失败*/
	@Excel(name = "订单状态，1成功，2失败", width = 15)
    @ApiModelProperty(value = "订单状态，1成功，2失败")
	private java.lang.Integer orderStatus;
	/**订单结果描述*/
	@Excel(name = "订单结果描述", width = 15)
    @ApiModelProperty(value = "订单结果描述")
	private java.lang.String orderResultDesc;
	/**删除标志 0：正常 1：删除*/
	@Excel(name = "删除标志 0：正常 1：删除", width = 15)
    @ApiModelProperty(value = "删除标志 0：正常 1：删除")
	private java.lang.Integer delFlag;
	/**createDate*/
	@Excel(name = "createDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createDate")
	private java.util.Date createDate;
	/**updateBy*/
	@Excel(name = "updateBy", width = 15)
    @ApiModelProperty(value = "updateBy")
	private java.lang.String updateBy;
	/**updateDate*/
	@Excel(name = "updateDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateDate")
	private java.util.Date updateDate;
	/**createBy*/
	@Excel(name = "createBy", width = 15)
    @ApiModelProperty(value = "createBy")
	private java.lang.String createBy;
	/**备注*/
	@Excel(name = "备注", width = 15)
    @ApiModelProperty(value = "备注")
	private java.lang.String remark;
	
	@TableField(exist=false)
	private String buyerCompanyName;
	@TableField(exist=false)
	private String realName;
	
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date startDate;
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date endDate;
	
	
}
