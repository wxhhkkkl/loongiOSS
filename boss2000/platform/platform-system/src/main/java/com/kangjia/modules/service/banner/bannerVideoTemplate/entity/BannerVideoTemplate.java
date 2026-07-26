package com.kangjia.modules.service.banner.bannerVideoTemplate.entity;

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
 * @Description: 视频模板
 * @Author: jeecg-boot
 * @Date:   2021-01-25
 * @Version: V1.0
 */
@Data
@TableName("banner_video_template")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="banner_video_template对象", description="视频模板")
public class BannerVideoTemplate {
    
	/**templateId*/
	@Excel(name = "templateId", width = 15)
    @ApiModelProperty(value = "templateId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer templateId;
	/**模板名称*/
	@Excel(name = "模板名称", width = 15)
    @ApiModelProperty(value = "模板名称")
	private java.lang.String templateName;
	/**reportverId*/
	@Excel(name = "reportverId", width = 15)
    @ApiModelProperty(value = "reportverId")
	private java.lang.Integer reportverId;
	/**资源类型 1:代理商 2:设备*/
	@Excel(name = "资源类型 1:代理商 2:设备", width = 15)
    @ApiModelProperty(value = "资源类型 1:代理商 2:设备")
	private java.lang.Integer resType;
	/**资源ID*/
	@Excel(name = "资源ID", width = 15)
    @ApiModelProperty(value = "资源ID")
	private java.lang.Integer resId;
	/**资源层级*/
	@Excel(name = "资源层级", width = 15)
    @ApiModelProperty(value = "资源层级")
	private java.lang.String hierarchy;
	/**使能状态  0:禁止 1:使能*/
	@Excel(name = "使能状态  0:禁止 1:使能", width = 15)
    @ApiModelProperty(value = "使能状态  0:禁止 1:使能")
	private java.lang.Integer enableStatus;
	/**是否删除  1:否  -1:是*/
	@Excel(name = "是否删除  1:否  -1:是", width = 15)
    @ApiModelProperty(value = "是否删除  1:否  -1:是")
	private java.lang.Integer delFlag;
	/**createTime*/
	@Excel(name = "createTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createTime")
	private java.util.Date createTime;
	/**createUser*/
	@Excel(name = "createUser", width = 15)
    @ApiModelProperty(value = "createUser")
	private java.lang.String createUser;
	/**updateTime*/
	@Excel(name = "updateTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateTime")
	private java.util.Date updateTime;
	/**updateUser*/
	@Excel(name = "updateUser", width = 15)
    @ApiModelProperty(value = "updateUser")
	private java.lang.String updateUser;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
}
