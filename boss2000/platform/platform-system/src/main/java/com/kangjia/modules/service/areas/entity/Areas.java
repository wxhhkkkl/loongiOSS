package com.kangjia.modules.service.areas.entity;

import java.io.Serializable;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;

/**
 * @Description: 区域
 * @Author: jeecg-boot
 * @Date:   2020-12-09
 * @Version: V1.0
 */
@Data
@TableName("areas")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="areas对象", description="区域")
public class Areas {
    
	/**区域id*/
	@Excel(name = "区域id", width = 15)
    @ApiModelProperty(value = "区域id")
	private java.lang.String areaId;
	/**区域名称*/
	@Excel(name = "区域名称", width = 15)
    @ApiModelProperty(value = "区域名称")
	private java.lang.String areaName;
	/**父区域id*/
	@Excel(name = "父区域id", width = 15)
    @ApiModelProperty(value = "父区域id")
	private java.lang.String pid;
	/**区域类型：1省，2市，3区/县*/
	@Excel(name = "区域类型：1省，2市，3区/县", width = 15)
    @ApiModelProperty(value = "区域类型：1省，2市，3区/县")
	private java.lang.Integer areaType;
}
