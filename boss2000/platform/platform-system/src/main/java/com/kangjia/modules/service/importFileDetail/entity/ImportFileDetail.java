package com.kangjia.modules.service.importFileDetail.entity;

import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 导入文件明细
 * @Author: jeecg-boot
 * @Date:   2020-12-15
 * @Version: V1.0
 */
@Data
@TableName("import_file_detail")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="import_file_detail对象", description="导入文件明细")
public class ImportFileDetail {
    
	/**detailId*/
	@Excel(name = "detailId", width = 15)
    @ApiModelProperty(value = "detailId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer detailId;
	/**文件导入ID*/
	@Excel(name = "文件导入ID", width = 15)
    @ApiModelProperty(value = "文件导入ID")
	private java.lang.Integer importFileId;
	@Excel(name = "所属组织", width = 15)
    @ApiModelProperty(value = "所属组织")
	private java.lang.Integer companyId;
	@Excel(name = "设备SN", width = 15)
    @ApiModelProperty(value = "设备SN")
	private String snNum;
	@Excel(name = "hierarchy", width = 15)
    @ApiModelProperty(value = "hierarchy")
	private String hierarchy;
	
	
	@Excel(name = "用户操作日志ID", width = 15)
    @ApiModelProperty(value = "用户操作日志ID")
	private java.lang.Integer operLogId;
	
	@Excel(name = "租赁信息变更ID", width = 15)
    @ApiModelProperty(value = "租赁信息变更ID")
	private java.lang.Integer salePayOrderId;
	/**文件信息*/
	@Excel(name = "原信息", width = 15)
    @ApiModelProperty(value = "原信息")
	private java.lang.String oldInfo;
	/**文件信息*/
	@Excel(name = "文件信息", width = 15)
    @ApiModelProperty(value = "文件信息")
	private java.lang.String fileInfo;
	/**操作结果：1：成功，0：失败*/
	@Excel(name = "操作结果：1：成功，0：失败", width = 15)
    @ApiModelProperty(value = "操作结果：1：成功，0：失败")
	private java.lang.Integer operateResult;
	/**操作结果描述*/
	@Excel(name = "操作结果描述", width = 15)
    @ApiModelProperty(value = "操作结果描述")
	private java.lang.String operateDesc;
	/**remark*/
	@Excel(name = "remark", width = 15)
    @ApiModelProperty(value = "remark")
	private java.lang.String remark;
	/**系统用户ID*/
	@Excel(name = "系统用户ID", width = 15)
    @ApiModelProperty(value = "系统用户ID")
	private java.lang.Integer createBy;
	/**createDate*/
	@Excel(name = "createDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "createDate")
	private java.util.Date createDate;
	/**系统用户ID*/
	@Excel(name = "系统用户ID", width = 15)
    @ApiModelProperty(value = "系统用户ID")
	private java.lang.Integer updateBy;
	/**updateDate*/
	@Excel(name = "updateDate", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "updateDate")
	private java.util.Date updateDate;
	@TableField(exist=false)
	private Object entity;
	
}
