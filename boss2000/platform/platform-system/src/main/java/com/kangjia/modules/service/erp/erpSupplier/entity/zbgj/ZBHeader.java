package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBHeader {
	private Integer status;//	会话状态
	private String message;//会话信息说明
	private String language;//语言类型 默认cn
	private String session;//会话标记
}
