package com.kangjia.modules.service.banner.bannerVideoTemplatePage.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 视频页配置
 * @Author: jeecg-boot
 * @Date:   2021-01-25
 * @Version: V1.0
 */
@Data
@TableName("banner_video_template_page")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="banner_video_template_page对象", description="视频页配置")
public class BannerVideoTemplatePage {
    
	/**templatePageId*/
	@Excel(name = "templatePageId", width = 15)
    @ApiModelProperty(value = "templatePageId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer templatePageId;
	/**templateId*/
	@Excel(name = "templateId", width = 15)
    @ApiModelProperty(value = "templateId")
	private java.lang.Integer templateId;
	/**楼层*/
	@Excel(name = "楼层", width = 15)
    @ApiModelProperty(value = "楼层")
	private java.lang.Integer bannerFloor;
	/**视频索引位*/
	@Excel(name = "视频索引位", width = 15)
    @ApiModelProperty(value = "视频索引位")
	private java.lang.Integer bannerIndex;
	/**bannerId*/
	@Excel(name = "bannerId", width = 15)
    @ApiModelProperty(value = "bannerId")
	private java.lang.Integer bannerId;
	/**使能状态  0:禁止 1:使能*/
	@Excel(name = "使能状态  0:禁止 1:使能", width = 15)
    @ApiModelProperty(value = "使能状态  0:禁止 1:使能")
	private java.lang.Integer enableStatus;
	/**createBy*/
	@Excel(name = "createBy", width = 15)
    @ApiModelProperty(value = "createBy")
	private java.lang.String createBy;
	/**createTime*/
	@Excel(name = "createTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createTime")
	private java.util.Date createTime;
	/**updateBy*/
	@Excel(name = "updateBy", width = 15)
    @ApiModelProperty(value = "updateBy")
	private java.lang.String updateBy;
	/**updateTime*/
	@Excel(name = "updateTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateTime")
	private java.util.Date updateTime;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
}
