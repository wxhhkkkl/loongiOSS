package com.kangjia.modules.service.banner.bannerVideo.entity;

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
@TableName("banner_video")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="banner_video对象", description="视频页配置")
public class BannerVideo {
    
	/**bannerId*/
	@Excel(name = "bannerId", width = 15)
    @ApiModelProperty(value = "bannerId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer bannerId;
	/**视频名称*/
	@Excel(name = "视频名称", width = 15)
    @ApiModelProperty(value = "视频名称")
	private java.lang.String bannerName;
	/**广告类型 1：心功仪视频  2：待定义*/
	@Excel(name = "广告类型 1：心功仪视频  2：待定义", width = 15)
    @ApiModelProperty(value = "广告类型 1：心功仪视频  2：待定义")
	private java.lang.Integer bannerType;
	/**使能状态  0:禁止 1:使能*/
	@Excel(name = "使能状态  0:禁止 1:使能", width = 15)
    @ApiModelProperty(value = "使能状态  0:禁止 1:使能")
	private java.lang.Integer enableStatus;
	/**是否删除  1:否  -1:是*/
	@Excel(name = "是否删除  1:否  -1:是", width = 15)
    @ApiModelProperty(value = "是否删除  1:否  -1:是")
	private java.lang.Integer delFlag;
	/**视频图片*/
	@Excel(name = "视频图片", width = 15)
    @ApiModelProperty(value = "视频图片")
	private java.lang.String bannerImg;
	/**视频点击超链接*/
	@Excel(name = "视频点击超链接", width = 15)
    @ApiModelProperty(value = "视频点击超链接")
	private java.lang.String bannerUrl;
	/**视频文件地址*/
	@Excel(name = "视频文件地址", width = 15)
    @ApiModelProperty(value = "视频文件地址")
	private java.lang.String bannerVideo;
	/**视频标题*/
	@Excel(name = "视频标题", width = 15)
    @ApiModelProperty(value = "视频标题")
	private java.lang.String bannerTitle;
	/**视频详情*/
	@Excel(name = "视频详情", width = 15)
    @ApiModelProperty(value = "视频详情")
	private java.lang.String bannerDetail;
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
