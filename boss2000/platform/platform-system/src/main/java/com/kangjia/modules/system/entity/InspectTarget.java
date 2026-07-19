package com.kangjia.modules.system.entity;

import java.util.Date;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: qwqw
 * @Author: jeecg-boot
 * @Date:   2021-04-13
 * @Version: V1.0
 */
@Data
@TableName("inspect_target")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="inspect_target对象", description="qwqw")
public class InspectTarget {
    
	/**targetId*/
	@Excel(name = "targetId", width = 15)
    @ApiModelProperty(value = "targetId")
	private Integer targetId;
	/**检测指标名称（欧阳老师那边的名字）*/
	@Excel(name = "检测指标名称（欧阳老师那边的名字）", width = 15)
    @ApiModelProperty(value = "检测指标名称（欧阳老师那边的名字）")
	private String inspectName;
	/**inspectNameEn*/
	@Excel(name = "inspectNameEn", width = 15)
    @ApiModelProperty(value = "inspectNameEn")
	private String inspectNameEn;
	/**别名（我们自己的名字）*/
	@Excel(name = "别名（我们自己的名字）", width = 15)
    @ApiModelProperty(value = "别名（我们自己的名字）")
	private String anotherName;
	/**anotherNameEn*/
	@Excel(name = "anotherNameEn", width = 15)
    @ApiModelProperty(value = "anotherNameEn")
	private String anotherNameEn;
	/**父级ID*/
	@Excel(name = "父级ID", width = 15)
    @ApiModelProperty(value = "父级ID")
	private Integer parentId;
	/**指标解释*/
	@Excel(name = "指标解释", width = 15)
    @ApiModelProperty(value = "指标解释")
	private String inspectExplain;
	/**inspectExplainEn*/
	@Excel(name = "inspectExplainEn", width = 15)
    @ApiModelProperty(value = "inspectExplainEn")
	private String inspectExplainEn;
	/**级别*/
	@Excel(name = "级别", width = 15)
    @ApiModelProperty(value = "级别")
	private Integer inspectLevel;
	/**排序*/
	@Excel(name = "排序", width = 15)
    @ApiModelProperty(value = "排序")
	private Integer sort;
	/**权重*/
	@Excel(name = "权重", width = 15)
    @ApiModelProperty(value = "权重")
	private Integer proportion;
	/**计算三级项分数的类型（1. 指标异常偏高无病理意义，即高于上限值均为90分。 2：指标异常偏低无病理意义，即低于下限值均为90分。）*/
	@Excel(name = "计算三级项分数的类型（1. 指标异常偏高无病理意义，即高于上限值均为90分。 2：指标异常偏低无病理意义，即低于下限值均为90分。）", width = 15)
    @ApiModelProperty(value = "计算三级项分数的类型（1. 指标异常偏高无病理意义，即高于上限值均为90分。 2：指标异常偏低无病理意义，即低于下限值均为90分。）")
	private Integer computeType;
	/**1: 男女通用 2： 男  3： 女*/
	@Excel(name = "1: 男女通用 2： 男  3： 女", width = 15)
    @ApiModelProperty(value = "1: 男女通用 2： 男  3： 女")
	private Integer sex;
	/**所属类型（1：小悠）*/
	@Excel(name = "所属类型（1：小悠）", width = 15)
    @ApiModelProperty(value = "所属类型（1：小悠）")
	private Integer type;
	/**normalRangeMin*/
	@Excel(name = "normalRangeMin", width = 15)
    @ApiModelProperty(value = "normalRangeMin")
	private Double normalRangeMin;
	/**normalRangeMax*/
	@Excel(name = "normalRangeMax", width = 15)
    @ApiModelProperty(value = "normalRangeMax")
	private Double normalRangeMax;
	/**ourNormalRangeMin*/
	@Excel(name = "ourNormalRangeMin", width = 15)
    @ApiModelProperty(value = "ourNormalRangeMin")
	private Double ourNormalRangeMin;
	/**ourNormalRangeMax*/
	@Excel(name = "ourNormalRangeMax", width = 15)
    @ApiModelProperty(value = "ourNormalRangeMax")
	private Double ourNormalRangeMax;
	/**optimizationFlag*/
	@Excel(name = "optimizationFlag", width = 15)
    @ApiModelProperty(value = "optimizationFlag")
	private Integer optimizationFlag;
	/**维护范围值*/
	@Excel(name = "维护范围值", width = 15)
    @ApiModelProperty(value = "维护范围值")
	private Double optimizationRange;
	/**当天优化范围*/
	@Excel(name = "当天优化范围", width = 15)
    @ApiModelProperty(value = "当天优化范围")
	private Double dayOptimizationRange;
	/**是否需要减分 1是2否*/
	@Excel(name = "是否需要减分 1是2否", width = 15)
    @ApiModelProperty(value = "是否需要减分 1是2否")
	private Integer reduction;
	/**createTime*/
	@Excel(name = "createTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createTime")
	private Date createTime;
	/**creator*/
	@Excel(name = "creator", width = 15)
    @ApiModelProperty(value = "creator")
	private Integer creator;
	/**updateTime*/
	@Excel(name = "updateTime", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateTime")
	private Date updateTime;
	/**updator*/
	@Excel(name = "updator", width = 15)
    @ApiModelProperty(value = "updator")
	private Integer updator;
	/**指标周期*/
	@Excel(name = "指标周期", width = 15)
    @ApiModelProperty(value = "指标周期")
	private Integer cycle;
	/**是否删除(1: 未删除  -1： 已删除)*/
	@Excel(name = "是否删除(1: 未删除  -1： 已删除)", width = 15)
    @ApiModelProperty(value = "是否删除(1: 未删除  -1： 已删除)")
	private Integer delFlag;
	/**图标存放路径*/
	@Excel(name = "图标存放路径", width = 15)
    @ApiModelProperty(value = "图标存放路径")
	private String iconUrl;
	/**老版图标存放路径*/
	@Excel(name = "老版图标存放路径", width = 15)
    @ApiModelProperty(value = "老版图标存放路径")
	private String oldIconUrl;
	/**计算年龄 1 是 2 否*/
	@Excel(name = "计算年龄 1 是 2 否", width = 15)
    @ApiModelProperty(value = "计算年龄 1 是 2 否")
	private Integer calculatedAge;
	/**指标年龄权重*/
	@Excel(name = "指标年龄权重", width = 15)
    @ApiModelProperty(value = "指标年龄权重")
	private Integer proportionAge;
	/**1 普通 2 重点*/
	@Excel(name = "1 普通 2 重点", width = 15)
    @ApiModelProperty(value = "1 普通 2 重点")
	private Integer targetIndex;
	/**检查周期*/
	@Excel(name = "检查周期", width = 15)
    @ApiModelProperty(value = "检查周期")
	private Integer inspectDay;
}
