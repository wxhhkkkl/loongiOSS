package com.kangjia.modules.service.neType.entity;

import org.jeecgframework.poi.excel.annotation.Excel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 设备类型
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Data
@TableName("ne_type")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="ne_type对象", description="设备类型")
public class NeType {
    
	/**netypeId*/
	@Excel(name = "netypeId", width = 15)
    @ApiModelProperty(value = "netypeId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer netypeId;
	/**设备类型名称ne表kj_device_type*/
	@Excel(name = "设备类型名称ne表kj_device_type", width = 15)
    @ApiModelProperty(value = "设备类型名称ne表kj_device_type")
	private java.lang.String netypeName;
	/**设备分类 0：脉搏波 缺省 1：医疗器械*/
	@Excel(name = "设备分类 0：脉搏波 缺省 1：医疗器械", width = 15)
    @ApiModelProperty(value = "设备分类 0：脉搏波 缺省 1：医疗器械")
	private java.lang.Integer netypeGroup;
}
