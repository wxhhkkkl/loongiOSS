package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBReponse {
//	private Object post;
	private ZBHeader header;
	private ZBBody body;
}
