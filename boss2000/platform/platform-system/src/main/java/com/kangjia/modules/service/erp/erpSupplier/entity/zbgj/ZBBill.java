package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBBill {
	private String	id	    ;//      单据类型的Id，一般二次开发扩展用，无实际业务含义。
	private String	caption	;//      当前单据的标题
	private String	uitype	;//      UI属性：单据UI标记
	private String	value	;//      数据唯一标识，泛指当前单据的数据标识ID值，如客户ID、合同ID等等。
	private List tools		;//   UI属性：当前单据前端操作功能集合，二次开发无用。 <成员类型:ToolClass>
	private List<ZBGroup> groups	;//	   单据所包含的字段组集合。<成员类型:GroupClass>
}
