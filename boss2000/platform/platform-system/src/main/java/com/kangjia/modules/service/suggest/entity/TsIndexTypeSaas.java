package com.kangjia.modules.service.suggest.entity;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: saas化指标建议
 * @Author: jeecg-boot
 * @Date:   2021-04-07
 * @Version: V1.0
 */
@Data
@TableName("ts_index_type_saas")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ts_index_type_saas对象", description="saas化指标建议")
public class TsIndexTypeSaas extends TsIndexType{
    
	/**saasResId*/
	@Excel(name = "saasResId", width = 15)
    @ApiModelProperty(value = "saasResId")
	private java.lang.Integer saasResId;
}
