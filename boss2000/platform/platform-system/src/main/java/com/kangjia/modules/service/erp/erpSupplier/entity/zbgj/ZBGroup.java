package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBGroup {
	private String	                   id	       ;//字段组的id，二次开发时无用。
	private String	                   caption	   ;//字段组的标题
	private Object	               bar	       ;//字段组的功能按钮对象，一般二次开发无用BarClass。
	private Boolean	               visible	   ;//表明该字段组是否可见
	private String	                   uitype	   ;//字段组的UI类型号，二次开发时无用。
	private List<ZBField> fields	 	;//字段集合。<成员类型:FieldClass>
}
