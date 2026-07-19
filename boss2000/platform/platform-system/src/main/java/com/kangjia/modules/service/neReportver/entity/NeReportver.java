package com.kangjia.modules.service.neReportver.entity;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 报告版本
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Data
@TableName("ne_reportver")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne_reportver对象", description="报告版本")
public class NeReportver {
    
	/**报告版本id,ne表device_report*/
	@Excel(name = "报告版本id,ne表device_report", width = 15)
    @ApiModelProperty(value = "报告版本id,ne表device_report")
	@TableId
	private java.lang.Integer reportverId;
	/**报告版本名称*/
	@Excel(name = "报告版本名称", width = 15)
    @ApiModelProperty(value = "报告版本名称")
	private java.lang.String reportName;
	/**报告资源路径*/
	@Excel(name = "报告资源路径", width = 15)
    @ApiModelProperty(value = "报告资源路径")
	private java.lang.String resUrl;
	/**报告打印路径*/
	@Excel(name = "报告打印路径", width = 15)
    @ApiModelProperty(value = "报告打印路径")
	private java.lang.String printUrl;
	/**是否有视频：0 无，1 有*/
	@Excel(name = "是否有视频：0 无，1 有", width = 15)
    @ApiModelProperty(value = "是否有视频：0 无，1 有")
	private java.lang.Integer hasBannerVideo;
	/**排序*/
	@Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
	private java.lang.Integer orderNo;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
}
