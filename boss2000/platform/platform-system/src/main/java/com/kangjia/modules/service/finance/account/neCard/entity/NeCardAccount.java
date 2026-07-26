package com.kangjia.modules.service.finance.account.neCard.entity;

import org.apache.ibatis.type.JdbcType;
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
 * @Description: 4G卡结算
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Data
@TableName("ne_card_account")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne_card_account对象", description="4G卡结算")
public class NeCardAccount {
    
	/**accountId*/
	@Excel(name = "accountId", width = 15)
    @ApiModelProperty(value = "accountId")
	@TableId(type = IdType.AUTO)
	private java.lang.Integer accountId;
	/**配置id*/
	@Excel(name = "配置id", width = 15)
    @ApiModelProperty(value = "配置id")
	private java.lang.Integer accountConfigId;
	/**代理商id*/
	private java.lang.Integer accountCompanyId;
	/**hierarchy*/
	private java.lang.String accountHierarchy;
	/**代理商id*/
	private java.lang.Integer neCompanyId;
	/**hierarchy*/
	private java.lang.String neHierarchy;
	/**设备id*/
	@Excel(name = "设备id", width = 15)
    @ApiModelProperty(value = "设备id")
	private java.lang.Integer neId;
	/**设备id*/
	@Excel(name = "设备id", width = 15)
    @ApiModelProperty(value = "设备id")
	private java.lang.String snNum;
	
	private java.lang.String deviceIccid;
	
	/**结算周期：1年，2月*/
	@Excel(name = "结算周期：1年，2月", width = 15)
    @ApiModelProperty(value = "结算周期：1年，2月")
	private java.lang.Integer accountPeriod;
	/**结算金额*/
	@Excel(name = "结算金额", width = 15)
    @ApiModelProperty(value = "结算金额")
	private java.lang.Float accountPrice;
	/**实收金额*/
	@Excel(name = "实收金额", width = 15)
    @ApiModelProperty(value = "实收金额")
	private java.lang.Float receiveAmount;
	/**确认状态*/
	@Excel(name = "确认状态", width = 15)
    @ApiModelProperty(value = "确认状态")
	private java.lang.Integer ackStatus;
	/**代理商结算ID*/
	private java.lang.Integer ackId;
	
	/**确认人*/
	@Excel(name = "确认人", width = 15)
    @ApiModelProperty(value = "确认人")
	private java.lang.Integer ackBy;
	/**确认时间*/
	@Excel(name = "确认时间", width = 20, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "确认时间")
	@TableField(jdbcType=JdbcType.DATE)
	private java.util.Date ackDate;
	
	@Excel(name = "accountDate", width = 20, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "结算时间")
	@TableField(jdbcType=JdbcType.DATE)
	private java.util.Date accountDate;
	/**startDate*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "startDate")
	@TableField(exist=false)
	private java.util.Date startDate;
	/**endDate*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "endDate")
	@TableField(exist=false)
	private java.util.Date endDate;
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
