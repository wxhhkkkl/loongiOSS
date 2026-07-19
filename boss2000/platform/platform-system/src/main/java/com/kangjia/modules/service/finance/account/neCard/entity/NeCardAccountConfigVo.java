package com.kangjia.modules.service.finance.account.neCard.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.kangjia.modules.service.ne.entity.Ne;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 4G卡结算配置
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Data
@TableName("ne_card_account_config")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne_card_account_config对象", description="4G卡结算配置")
public class NeCardAccountConfigVo extends Ne{
    
	/**accountConfigId*/
	@Excel(name = "accountConfigId", width = 15)
    @ApiModelProperty(value = "accountConfigId")
	@TableId
	private java.lang.Integer accountConfigId;
	/**代理商id*/
    @ApiModelProperty(value = "代理商id")
	private java.lang.Integer accountCompanyId;
	/**hierarchy*/
	private java.lang.String accountHierarchy;
	
	/**代理商id*/
	@Excel(name = "代理商id", width = 15)
    @ApiModelProperty(value = "代理商id")
	private java.lang.Integer neCompanyId;
	/**hierarchy*/
	@Excel(name = "hierarchy", width = 15)
	private java.lang.String neHierarchy;
	
	/**设备id*/
	@Excel(name = "设备id", width = 15)
    @ApiModelProperty(value = "设备id")
	private java.lang.Integer neId;
	/**设备id*/
	@Excel(name = "设备id", width = 15)
    @ApiModelProperty(value = "设备id")
	private java.lang.String snNum;
	/**结算周期：1年，2月*/
	@Excel(name = "结算周期：1年，2月", width = 15)
    @ApiModelProperty(value = "结算周期：1年，2月")
	private java.lang.Integer accountPeriod;
	/**结算金额*/
	@Excel(name = "结算金额", width = 15)
    @ApiModelProperty(value = "结算金额")
	private java.lang.Float accountPrice;
	/**规则生效时间*/
	@Excel(name = "规则生效时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "规则生效时间")
	private java.util.Date startDate;
	/**规则截止时间*/
	@Excel(name = "规则截止时间", width = 20, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @ApiModelProperty(value = "规则截止时间")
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
	
	@TableField(exist=false)
	private Integer orgGlobalUsed;
	@TableField(exist=false)
	private String neNos;
}
