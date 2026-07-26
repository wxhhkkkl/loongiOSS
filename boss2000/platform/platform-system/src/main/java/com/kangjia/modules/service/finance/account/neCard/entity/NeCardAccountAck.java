package com.kangjia.modules.service.finance.account.neCard.entity;

import java.util.Date;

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
 * @Description: 结算单
 * @Author: jeecg-boot
 * @Date:   2021-04-14
 * @Version: V1.0
 */
@Data
@TableName("ne_card_account_ack")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne_card_account_ack对象", description="结算单")
public class NeCardAccountAck {
    
	/**ackId*/
	@Excel(name = "ackId", width = 15)
    @ApiModelProperty(value = "ackId")
	@TableId(type = IdType.AUTO)
	private java.lang.Integer ackId;
	/**结算代理商id*/
	@Excel(name = "结算代理商id", width = 15)
    @ApiModelProperty(value = "结算代理商id")
	private java.lang.Integer accountCompanyId;
	/**accountHierarchy*/
	@Excel(name = "accountHierarchy", width = 15)
    @ApiModelProperty(value = "accountHierarchy")
	private java.lang.String accountHierarchy;
	/**结算周期：1年，2月*/
	@Excel(name = "结算周期：1年，2月", width = 15)
    @ApiModelProperty(value = "结算周期：1年，2月")
	private java.lang.Integer accountPeriod;
	/**结算金额*/
	@Excel(name = "结算金额", width = 15)
    @ApiModelProperty(value = "结算金额")
	private java.lang.Float accountPrice=0.00F;
	/**实收金额*/
	@Excel(name = "实收金额", width = 15)
    @ApiModelProperty(value = "实收金额")
	private java.lang.Float receiveAmount=0.00F;
	/**确认时间*/
	@Excel(name = "确认时间", width = 20, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
	@TableField(jdbcType=JdbcType.DATE)
    @ApiModelProperty(value = "确认时间")
	private Date ackDate;
	/**createBy*/
	@Excel(name = "createBy", width = 15)
    @ApiModelProperty(value = "createBy")
	private java.lang.Integer createBy;
	/**createDate*/
	@Excel(name = "createDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createDate")
	private Date createDate;
	/**updateBy*/
	@Excel(name = "updateBy", width = 15)
    @ApiModelProperty(value = "updateBy")
	private java.lang.Integer updateBy;
	/**updateDate*/
	@Excel(name = "updateDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateDate")
	private Date updateDate;
	@TableField(exist=false)
	private String accountCompanyName;
	
	
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date startDate;
	@TableField(exist=false)
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	private Date endDate;
	@TableField(exist=false)
	private Integer deviceCount;
}
