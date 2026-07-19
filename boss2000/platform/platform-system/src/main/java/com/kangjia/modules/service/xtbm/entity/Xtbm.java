package com.kangjia.modules.service.xtbm.entity;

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
 * @Description: 字典
 * @Author: jeecg-boot
 * @Date:   2020-12-09
 * @Version: V1.0
 */
@Data
@TableName("xtbm")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="xtbm对象", description="字典")
public class Xtbm {
    
	/**xtbmId*/
	@Excel(name = "xtbmId", width = 15)
    @ApiModelProperty(value = "xtbmId")
	private java.lang.String xtbmId;
	/**id*/
	@TableId(type = IdType.UUID)
    @ApiModelProperty(value = "id")
	private java.lang.Integer id;
	/**name*/
	@Excel(name = "name", width = 15)
    @ApiModelProperty(value = "name")
	private java.lang.String name;
	/**pid*/
	@Excel(name = "pid", width = 15)
    @ApiModelProperty(value = "pid")
	private java.lang.Integer pid;
	/**groupId*/
	@Excel(name = "groupId", width = 15)
    @ApiModelProperty(value = "groupId")
	private java.lang.String groupId;
	/**orderNo*/
	@Excel(name = "orderNo", width = 15)
    @ApiModelProperty(value = "orderNo")
	private java.lang.Integer orderNo;
	/**isvalid*/
	@Excel(name = "isvalid", width = 15)
    @ApiModelProperty(value = "isvalid")
	private java.lang.Integer isvalid;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
}
