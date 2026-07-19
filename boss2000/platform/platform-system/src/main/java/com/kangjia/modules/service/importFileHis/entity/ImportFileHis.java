package com.kangjia.modules.service.importFileHis.entity;

import java.util.Date;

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
 * @Description: 文件导入历史
 * @Author: jeecg-boot
 * @Date:   2020-12-14
 * @Version: V1.0
 */
@Data
@TableName("import_file_his")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="import_file_his对象", description="文件导入历史")
public class ImportFileHis {
    
	/**importFileId*/
	@Excel(name = "importFileId", width = 15)
    @ApiModelProperty(value = "importFileId")
	@TableId(type=IdType.AUTO)
	private java.lang.Integer importFileId;
	/**文件类型：1：设备激活信息*/
	@Excel(name = "文件类型：1：设备激活信息", width = 15)
    @ApiModelProperty(value = "文件类型：1：设备激活信息")
	private java.lang.Integer fileType;
	/**文件地址*/
	@Excel(name = "文件地址", width = 15)
    @ApiModelProperty(value = "文件地址")
	private java.lang.String fileUrl;
	/**文件名称*/
	@Excel(name = "文件名称", width = 15)
    @ApiModelProperty(value = "文件名称")
	private java.lang.String fileName;
	/**记录总数*/
	@Excel(name = "记录总数", width = 15)
    @ApiModelProperty(value = "记录总数")
	private java.lang.Integer recordNum;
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
	
	public ImportFileHis() {
		super();
	}

	public ImportFileHis(Integer fileType, String fileUrl, String fileName, Integer recordNum, Integer operateResult,
			String operateDesc, String remark, Integer createBy, Date createDate) {
		super();
		this.fileType = fileType;
		this.fileUrl = fileUrl;
		this.fileName = fileName;
		this.recordNum = recordNum;
		this.operateResult = operateResult;
		this.operateDesc = operateDesc;
		this.remark = remark;
		this.createBy = createBy;
		this.createDate = createDate;
	}
	
}
