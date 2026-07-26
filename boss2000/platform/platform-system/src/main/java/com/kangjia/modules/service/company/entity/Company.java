package com.kangjia.modules.service.company.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 机构
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Data
@TableName("company")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="company对象", description="机构")
public class Company {
    
	/**companyId*/
	@Excel(name = "companyId", width = 15)
    @ApiModelProperty(value = "companyId")
	@TableId
	private java.lang.Integer companyId;
	/**companyName*/
	@Excel(name = "companyName", width = 15)
    @ApiModelProperty(value = "companyName")
	private java.lang.String companyName;
	/**companyCode*/
	@Excel(name = "companyCode", width = 15)
    @ApiModelProperty(value = "companyCode")
	private java.lang.String companyCode;
	/**保险公司编码*/
	@Excel(name = "保险公司编码", width = 15)
    @ApiModelProperty(value = "保险公司编码")
	private java.lang.String insuranceCompanyNo;
	/**机构类型：0：缺省  1：保险*/
	@Excel(name = "机构类型：0：缺省  1：保险", width = 15)
    @ApiModelProperty(value = "机构类型：0：缺省  1：保险")
	private java.lang.Integer companyType;
	/**企业用户查找*/
	@Excel(name = "企业用户查找", width = 15)
    @ApiModelProperty(value = "企业用户查找")
	private java.lang.String companySeachcode;
	/**pCompanyId*/
	@Excel(name = "pCompanyId", width = 15)
    @ApiModelProperty(value = "pCompanyId")
	@TableField(value="p_company_id")
	private java.lang.Integer pCompanyId;
	/**用户体系分组ID 1：权品*/
	@Excel(name = "用户体系分组ID 1：权品", width = 15)
    @ApiModelProperty(value = "用户体系分组ID 1：权品")
	private java.lang.Integer userplatId;
	/**companyAddress*/
	@Excel(name = "companyAddress", width = 15)
    @ApiModelProperty(value = "companyAddress")
	private java.lang.String companyAddress;
	/**companyLogo*/
	@Excel(name = "companyLogo", width = 15)
    @ApiModelProperty(value = "companyLogo")
	private java.lang.String companyLogo;
	/**connectUser*/
	@Excel(name = "connectUser", width = 15)
    @ApiModelProperty(value = "connectUser")
	private java.lang.String connectUser;
	
	private String connectMobile;
	
	/**hierarchy*/
	@Excel(name = "hierarchy", width = 15)
    @ApiModelProperty(value = "hierarchy")
	private java.lang.String hierarchy;
	/**domainName*/
	@Excel(name = "domainName", width = 15)
    @ApiModelProperty(value = "domainName")
	private java.lang.String domainName;
	/**selfmanageId*/
	@Excel(name = "selfmanageId", width = 15)
    @ApiModelProperty(value = "selfmanageId")
	private java.lang.Integer selfmanageId;
	/**是否区域代理商 0：否 1：是*/
	@Excel(name = "是否区域代理商 0：否 1：是", width = 15)
    @ApiModelProperty(value = "是否区域代理商 0：否 1：是")
	private java.lang.Integer isManageArea;
	/**缺省套餐*/
	@Excel(name = "缺省套餐", width = 15)
    @ApiModelProperty(value = "缺省套餐")
	private java.lang.Integer defaultTariffPackageId;
	/**缺省报告版本*/
	@Excel(name = "缺省报告版本", width = 15)
    @ApiModelProperty(value = "缺省报告版本")
	private java.lang.Integer defaultDeviceReport;
	/**是否开启用户统计 1：开启 ;0：关闭*/
	@Excel(name = "是否开启用户统计 1：开启 ;0：关闭", width = 15)
    @ApiModelProperty(value = "是否开启用户统计 1：开启 ;0：关闭")
	private java.lang.Integer isCustomerStatis;
	/**是否自动创建企业客户关联关系 1：是；0：否*/
	@Excel(name = "是否自动创建企业客户关联关系 1：是；0：否", width = 15)
    @ApiModelProperty(value = "是否自动创建企业客户关联关系 1：是；0：否")
	private java.lang.Integer isAutoCreateCc;
	/**报告推送地址*/
	@Excel(name = "报告推送地址", width = 15)
    @ApiModelProperty(value = "报告推送地址")
	private java.lang.String reportPushUrl;
	/**报告接口回调方式 1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送*/
	@Excel(name = "报告接口回调方式 1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送", width = 15)
    @ApiModelProperty(value = "报告接口回调方式 1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送")
	private java.lang.Integer ifReportType;
	/**报告接口推送地址*/
	@Excel(name = "报告接口推送地址", width = 15)
    @ApiModelProperty(value = "报告接口推送地址")
	private java.lang.String ifReportSendUrl;
	/**健康建议跳转地址*/
	@Excel(name = "健康建议跳转地址", width = 15)
    @ApiModelProperty(value = "健康建议跳转地址")
	private java.lang.String ifHealthSuggestUrl;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
	/**设备总数*/
	@Excel(name = "设备总数", width = 15)
    @ApiModelProperty(value = "设备总数")
	private java.lang.Integer neCount;
	/**在线设备数量*/
	@Excel(name = "在线设备数量", width = 15)
    @ApiModelProperty(value = "在线设备数量")
	private java.lang.Integer neOnlineCount;
	/**离线设备数量*/
	@Excel(name = "离线设备数量", width = 15)
    @ApiModelProperty(value = "离线设备数量")
	private java.lang.Integer neRemoveCount;
	/**设备总数,含子企业*/
	@Excel(name = "设备总数,含子企业", width = 15)
    @ApiModelProperty(value = "设备总数,含子企业")
	private java.lang.Integer totalNeCount;
	/**在线设备数量,含子企业*/
	@Excel(name = "在线设备数量,含子企业", width = 15)
    @ApiModelProperty(value = "在线设备数量,含子企业")
	private java.lang.Integer totalNeOnlineCount;
	/**离线设备数量,含子企业*/
	@Excel(name = "离线设备数量,含子企业", width = 15)
    @ApiModelProperty(value = "离线设备数量,含子企业")
	private java.lang.Integer totalNeRemoveCount;
	/**当天检测数*/
	@Excel(name = "当天检测数", width = 15)
    @ApiModelProperty(value = "当天检测数")
	private java.lang.Integer todayInspectCount;
	/**当天支付数*/
	@Excel(name = "当天支付数", width = 15)
    @ApiModelProperty(value = "当天支付数")
	private java.lang.Integer todayPayCount;
	/**当天支付金额*/
	@Excel(name = "当天支付金额", width = 15)
    @ApiModelProperty(value = "当天支付金额")
	private java.math.BigDecimal todayPaySum;
	/**总报告数*/
	@Excel(name = "总报告数", width = 15)
    @ApiModelProperty(value = "总报告数")
	private java.lang.Integer totalInspectCount;
	/**总支付数*/
	@Excel(name = "总支付数", width = 15)
    @ApiModelProperty(value = "总支付数")
	private java.lang.Integer totalPayCount;
	/**总支付金额*/
	@Excel(name = "总支付金额", width = 15)
    @ApiModelProperty(value = "总支付金额")
	private java.math.BigDecimal totalPaySum;
	/**createUser*/
	@Excel(name = "createUser", width = 15)
    @ApiModelProperty(value = "createUser")
	private java.lang.String createUser;
	/**createTime*/
	@Excel(name = "createTime", width = 15)
    @ApiModelProperty(value = "createTime")
	private java.lang.String createTime;
	/**-1(删除)*/
	@Excel(name = "-1(删除)", width = 15)
    @ApiModelProperty(value = "-1(删除)")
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
	/**删除标识：1：删除，0：正常使用*/
	@Excel(name = "删除标识：1：删除，0：正常使用", width = 15)
    @ApiModelProperty(value = "删除标识：1：删除，0：正常使用")
	@TableLogic
	private java.lang.Integer delStatus;
}
