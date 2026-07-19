package com.kangjia.modules.service.suggest.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: saas化指标建议关系
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Data
@TableName("ts_relation_saas")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ts_relation_saas对象", description="saas化指标建议关系")
public class TsRelationSaas {
    
	/**relationId*/
	@Excel(name = "relationId", width = 15)
    @ApiModelProperty(value = "relationId")
	@TableId(type = IdType.AUTO)
	private java.lang.Integer relationId;
	/**1 、膳食建议 2、营养 3、运动*/
	@Excel(name = "1 、膳食建议 2、营养 3、运动", width = 15)
    @ApiModelProperty(value = "1 、膳食建议 2、营养 3、运动")
	private java.lang.Integer classify;
	/**对应建议ID*/
	@Excel(name = "对应建议ID", width = 15)
    @ApiModelProperty(value = "对应建议ID")
	private java.lang.Integer indexTypeId;
	/**偏高 2 偏低 3*/
	@Excel(name = "偏高 2 偏低 3", width = 15)
    @ApiModelProperty(value = "偏高 2 偏低 3")
	private java.lang.Integer inspectStandard;
	/**对应指标ID*/
	@Excel(name = "对应指标ID", width = 15)
    @ApiModelProperty(value = "对应指标ID")
	private java.lang.Integer targetId;
	/**saasResId*/
	@Excel(name = "saasResId", width = 15)
    @ApiModelProperty(value = "saasResId")
	private java.lang.Integer saasResId;
	@TableField(exist=false)
	private String targetName;
	
	@TableField(exist=false)
	private String targetNameU;
	@TableField(exist=false)
	private String targetNameL;
	@TableField(exist=false)
	private java.lang.Integer indexType;
	
	
}
