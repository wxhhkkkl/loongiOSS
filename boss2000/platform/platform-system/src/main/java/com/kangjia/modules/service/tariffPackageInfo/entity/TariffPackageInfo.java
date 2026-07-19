package com.kangjia.modules.service.tariffPackageInfo.entity;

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
 * @Description: 套餐
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Data
@TableName("tariff_package_info")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="tariff_package_info对象", description="套餐")
public class TariffPackageInfo {
    
	/**套餐ID*/
	@Excel(name = "套餐ID", width = 15)
    @ApiModelProperty(value = "套餐ID")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer tariffPackageId;
	/**对应的设备类型ID*/
	@Excel(name = "对应的设备类型ID", width = 15)
    @ApiModelProperty(value = "对应的设备类型ID")
	private java.lang.Integer deviceTypeId;
	/**套餐名称*/
	@Excel(name = "套餐名称", width = 15)
    @ApiModelProperty(value = "套餐名称")
	private java.lang.String name;
	/**套餐价格*/
	@Excel(name = "套餐价格", width = 15)
    @ApiModelProperty(value = "套餐价格")
	private java.lang.Double price;
	/**originalPrice*/
	@Excel(name = "originalPrice", width = 15)
    @ApiModelProperty(value = "originalPrice")
	private java.lang.Double originalPrice;
	/**每月免费检测次数*/
	@Excel(name = "每月免费检测次数", width = 15)
    @ApiModelProperty(value = "每月免费检测次数")
	private java.lang.Integer inspectCnt;
	/**1:按金额计费   2：按次数计费 */
	@Excel(name = "1:按金额计费   2：按次数计费 ", width = 15)
    @ApiModelProperty(value = "1:按金额计费   2：按次数计费 ")
	private java.lang.Integer tariffPackageType;
	/**套餐次数用完后，收费套餐id */
	@Excel(name = "套餐次数用完后，收费套餐id ", width = 15)
    @ApiModelProperty(value = "套餐次数用完后，收费套餐id ")
	private java.lang.Integer ntariffPackageId;
	/**套餐描述*/
	@Excel(name = "套餐描述", width = 15)
    @ApiModelProperty(value = "套餐描述")
	private java.lang.String description;
	/**创建时间*/
	@Excel(name = "创建时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
	private java.util.Date createTime;
	/**创建人*/
	@Excel(name = "创建人", width = 15)
    @ApiModelProperty(value = "创建人")
	private java.lang.String creator;
}
