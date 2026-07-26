package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBSource {
	private String	type	;//数据源的类型，不同的类型对应不同格式的数据。
	private Object	icoview	;//数据源图标集对象，当type_属性为icoview时，该对象有值。<成员类型:IcoViewClass>
	private Object	table	;//数据源表格对象，当type_属性为table时，该对象有值。
	private List<ZBOption>	options	;//数据源选择项对象，当type_属性为options时，该对象有值。<成员类型:OptionClass>
	private ZBTree	trees	;//数据源树结构对象，当type_属性为trees时，该对象有值。
	private String	text	;//数据源文本内容，当type_属性为text时，该属性有值。
	private String	uitype	;//UI属性：数据源呈现的UI方式，二次开发可忽略。
}
