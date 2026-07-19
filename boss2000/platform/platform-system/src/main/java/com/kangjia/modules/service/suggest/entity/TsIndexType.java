package com.kangjia.modules.service.suggest.entity;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-20
 * @Version: V1.0
 */
@Data
@TableName("ts_index_type")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ts_index_type对象", description="指标建议")
public class TsIndexType {
    
	/**indexTypeId*/
	@Excel(name = "indexTypeId", width = 15)
    @ApiModelProperty(value = "indexTypeId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer indexTypeId;
	/**简单描述*/
	@Excel(name = "简单描述", width = 15)
    @ApiModelProperty(value = "简单描述")
	private java.lang.String simpleDescription;
	/**simpleDescriptionEn*/
	@Excel(name = "simpleDescriptionEn", width = 15)
    @ApiModelProperty(value = "simpleDescriptionEn")
	private java.lang.String simpleDescriptionEn;
	/**公式*/
	@Excel(name = "公式", width = 15)
    @ApiModelProperty(value = "公式")
	private java.lang.String expression;
	/**expressionEn*/
	@Excel(name = "expressionEn", width = 15)
    @ApiModelProperty(value = "expressionEn")
	private java.lang.String expressionEn;
	/**指标名称*/
	@Excel(name = "指标名称", width = 15)
    @ApiModelProperty(value = "指标名称")
	private java.lang.String indexName;
	/**indexNameEn*/
	@Excel(name = "indexNameEn", width = 15)
    @ApiModelProperty(value = "indexNameEn")
	private java.lang.String indexNameEn;
	/**编码*/
	@Excel(name = "编码", width = 15)
    @ApiModelProperty(value = "编码")
	private java.lang.String indexCode;
	/**1 、营养 2、 膳食建议3、运动*/
	@Excel(name = "1 、营养 2、 膳食建议3、运动", width = 15)
    @ApiModelProperty(value = "1 、营养 2、 膳食建议3、运动")
	private java.lang.Integer indexType;
	/**个性化建议*/
	@Excel(name = "个性化建议", width = 15)
    @ApiModelProperty(value = "个性化建议")
	private java.lang.String personality;
	/**personalityEn*/
	@Excel(name = "personalityEn", width = 15)
    @ApiModelProperty(value = "personalityEn")
	private java.lang.String personalityEn;
	/**膳食建议*/
	@Excel(name = "膳食建议", width = 15)
    @ApiModelProperty(value = "膳食建议")
	private java.lang.String proposal;
	/**proposalEn*/
	@Excel(name = "proposalEn", width = 15)
    @ApiModelProperty(value = "proposalEn")
	private java.lang.String proposalEn;
	/**状态  1 可用*/
	@Excel(name = "状态  1 可用", width = 15)
    @ApiModelProperty(value = "状态  1 可用")
	private java.lang.Integer status;
	
	@TableField(exist=false)
	private Integer saasResId=1;
}
