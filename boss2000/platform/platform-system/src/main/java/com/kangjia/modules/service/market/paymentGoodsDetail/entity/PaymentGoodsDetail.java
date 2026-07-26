package com.kangjia.modules.service.market.paymentGoodsDetail.entity;

import java.io.Serializable;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 商品子订单
 * @Author: jeecg-boot
 * @Date:   2022-01-19
 * @Version: V1.0
 */
@Data
@TableName("payment_goods_detail")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="payment_goods_detail对象", description="商品子订单")
public class PaymentGoodsDetail {
    
	/**detailId*/
	@Excel(name = "detailId", width = 15)
    @ApiModelProperty(value = "detailId")
	private java.lang.Integer detailId;
	/**订单号*/
	@Excel(name = "订单号", width = 15)
    @ApiModelProperty(value = "订单号")
	private java.lang.String orderNum;
	/**订单id*/
	@Excel(name = "订单id", width = 15)
    @ApiModelProperty(value = "订单id")
	private java.lang.Integer goodsOrderId;
	/**图片地址*/
	@Excel(name = "图片地址", width = 15)
    @ApiModelProperty(value = "图片地址")
	private java.lang.String goodsImg;
	/**商品超链接地址*/
	@Excel(name = "商品超链接地址", width = 15)
    @ApiModelProperty(value = "商品超链接地址")
	private java.lang.String goodsUrl;
	/**商品描述*/
	@Excel(name = "商品描述", width = 15)
    @ApiModelProperty(value = "商品描述")
	private java.lang.String goodsDetail;
	/**商品类型 1:年卡 2:套餐次数*/
	@Excel(name = "商品类型 1:年卡 2:套餐次数", width = 15)
    @ApiModelProperty(value = "商品类型 1:年卡 2:套餐次数")
	private java.lang.Integer goodsType;
	/**商品套餐数量*/
	@Excel(name = "商品套餐数量", width = 15)
    @ApiModelProperty(value = "商品套餐数量")
	private java.lang.Integer packageCount;
	/**最大使用次数 */
	@Excel(name = "最大使用次数 ", width = 15)
    @ApiModelProperty(value = "最大使用次数 ")
	private java.lang.Integer maxUseCount;
	/** 有效时间，单位天*/
	@Excel(name = " 有效时间，单位天", width = 15)
    @ApiModelProperty(value = " 有效时间，单位天")
	private java.lang.Integer validDuration;
	/**购买须知*/
	@Excel(name = "购买须知", width = 15)
    @ApiModelProperty(value = "购买须知")
	private java.lang.String purchaseInstructions;
	/**使用规则*/
	@Excel(name = "使用规则", width = 15)
    @ApiModelProperty(value = "使用规则")
	private java.lang.String useRules;
	/**商品id*/
	@Excel(name = "商品id", width = 15)
    @ApiModelProperty(value = "商品id")
	private java.lang.Integer goodsId;
	/**商品名称*/
	@Excel(name = "商品名称", width = 15)
    @ApiModelProperty(value = "商品名称")
	private java.lang.String goodsName;
	/**商品原价*/
	@Excel(name = "商品原价", width = 15)
    @ApiModelProperty(value = "商品原价")
	private java.lang.Float goodsOriginalPrice;
	/**商品现价*/
	@Excel(name = "商品现价", width = 15)
    @ApiModelProperty(value = "商品现价")
	private java.lang.Float goodsPrice;
	/**商品数量*/
	@Excel(name = "商品数量", width = 15)
    @ApiModelProperty(value = "商品数量")
	private java.lang.Integer goodsCount;
	/**购买商品总数量*/
	@Excel(name = "购买商品总数量", width = 15)
    @ApiModelProperty(value = "购买商品总数量")
	private java.lang.Integer goodsCountSum;
	/**折扣*/
	@Excel(name = "折扣", width = 15)
    @ApiModelProperty(value = "折扣")
	private java.lang.Float goodsDiscount;
	/**商品总价*/
	@Excel(name = "商品总价", width = 15)
    @ApiModelProperty(value = "商品总价")
	private java.math.BigDecimal goodsTotalPrice;
	/**vip卡号*/
	@Excel(name = "vip卡号", width = 15)
    @ApiModelProperty(value = "vip卡号")
	private java.lang.String vipCards;
	/**批次*/
	@Excel(name = "批次", width = 15)
    @ApiModelProperty(value = "批次")
	private java.lang.String batchNo;
	/**适用范围*/
	@Excel(name = "适用范围", width = 15)
    @ApiModelProperty(value = "适用范围")
	private java.lang.Integer companyId;
	/**资源类型 1:代理商 2:设备*/
	@Excel(name = "资源类型 1:代理商 2:设备", width = 15)
    @ApiModelProperty(value = "资源类型 1:代理商 2:设备")
	private java.lang.Integer resType;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
}
