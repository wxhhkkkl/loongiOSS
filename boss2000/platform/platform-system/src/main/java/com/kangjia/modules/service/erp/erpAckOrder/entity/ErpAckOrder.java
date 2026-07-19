package com.kangjia.modules.service.erp.erpAckOrder.entity;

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
 * @Description: 设备流确认单
 * @Author: jeecg-boot
 * @Date:   2021-06-25
 * @Version: V1.0
 */
@Data
@TableName("erp_ack_order")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="erp_ack_order对象", description="设备流确认单")
public class ErpAckOrder {
    
	/**orderId*/
	@Excel(name = "orderId", width = 15)
    @ApiModelProperty(value = "orderId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer orderId;
	/**订单/退单号*/
	@Excel(name = "订单/退单号", width = 15)
    @ApiModelProperty(value = "订单/退单号")
	private java.lang.String orderNo;
	/**类型：1订单2退单*/
	@Excel(name = "类型：1订单2退单", width = 15)
    @ApiModelProperty(value = "类型：3订单1退单2分销")
	private java.lang.Integer reverseType;
	/**合作来源机构ID*/
	@Excel(name = "合作来源机构ID", width = 15)
    @ApiModelProperty(value = "合作来源机构ID")
	private java.lang.Integer belongCompanyId;
	/**合作来源机构层级*/
	@Excel(name = "合作来源机构层级", width = 15)
    @ApiModelProperty(value = "合作来源机构层级")
	private java.lang.String belongHierarchy;
	/**企业ID*/
	@Excel(name = "企业ID", width = 15)
    @ApiModelProperty(value = "企业ID")
	private java.lang.Integer companyId;
	/**企业层级*/
	@Excel(name = "企业层级", width = 15)
    @ApiModelProperty(value = "企业层级")
	private java.lang.String hierarchy;
	/**企业名称*/
	@Excel(name = "企业名称", width = 15)
    @ApiModelProperty(value = "企业名称")
	private java.lang.String companyName;
	/**门店ID*/
	@Excel(name = "门店ID", width = 15)
    @ApiModelProperty(value = "门店ID")
	private java.lang.Integer shopId;
	/**门店层级*/
	@Excel(name = "门店层级", width = 15)
    @ApiModelProperty(value = "门店层级")
	private java.lang.String shopHierarchy;
	/**门店名称*/
	@Excel(name = "门店名称", width = 15)
    @ApiModelProperty(value = "门店名称")
	private java.lang.String shopName;
	/**SN*/
	@Excel(name = "", width = 15)
    @ApiModelProperty(value = "SN")
	private java.lang.String snNum;
	/**数量*/
	@Excel(name = "数量", width = 15)
    @ApiModelProperty(value = "数量")
	private java.lang.Integer deviceNum;
	/**设备型号*/
	@Excel(name = "设备型号", width = 15)
    @ApiModelProperty(value = "设备型号")
	private java.lang.String deviceType;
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
	/**三方回传信息*/
	@Excel(name = "三方回传信息", width = 15)
    @ApiModelProperty(value = "三方回传信息")
	private java.lang.String callBackInfo;
	/**申请的发货/退货时间*/
	@Excel(name = "申请的发货/退货时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "申请的发货/退货时间")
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
	private Integer operType;
	
}
