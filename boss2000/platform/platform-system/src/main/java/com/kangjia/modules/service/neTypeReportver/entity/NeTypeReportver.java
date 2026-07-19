package com.kangjia.modules.service.neTypeReportver.entity;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 设备类型与报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Data
@TableName("ne_type_reportver")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne_type_reportver对象", description="设备类型与报告版本")
public class NeTypeReportver {
    
	
	/**netypeId*/
	@Excel(name = "netypeId", width = 15)
    @ApiModelProperty(value = "netypeId")
//	@TableId
	private java.lang.Integer netypeId;
	/**reportverId*/
	@Excel(name = "reportverId", width = 15)
    @ApiModelProperty(value = "reportverId")
	private java.lang.Integer reportverId;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
	
	@TableField(exist=false)
	private java.lang.String netypeName;
	@TableField(exist=false)
	private java.lang.Integer netypeGroup;
	@TableField(exist=false)
	private java.lang.String reportName;
	@TableField(exist=false)
	private java.lang.String resUrl;
	@TableField(exist=false)
	private java.lang.String printUrl;
	@TableField(exist=false)
	private java.lang.Integer hasBannerVideo;
	@TableField(exist=false)
	private java.lang.Integer orderNo;
	public NeTypeReportver() {
		
	}
	
	public NeTypeReportver(Integer netypeId, Integer reportverId) {
		this.netypeId=netypeId;
		this.reportverId=reportverId;
	}

	public NeTypeReportver(Integer netypeId) {
		this.netypeId=netypeId;
	}
}
