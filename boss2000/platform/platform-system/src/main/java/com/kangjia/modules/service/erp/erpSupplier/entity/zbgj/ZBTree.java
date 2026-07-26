package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBTree {
	private String	                 id	     ;//  节点的ID值，标识用途，没有特殊的业务含义。
	private String	                 ico	 ;//      作为导航数据时，表示节点的图标，一般二次开发无用。
	private String	                 action	 ;//  当节点作为导航数据时，节点链接对应的行为，一般二次开发无用。
	private String	                 text	 ;//  节点的文本信息，用于表示菜单的名称，树形数据节点的文本内容等。
	private String	                 url	 ;//      作为导航数据时，节点链接的URL网址。
	private String	                 value	 ;//  表示节点的值，一般用于存放树形数据节点的隐藏值，如id值等。
	private String	                 tag	 ;//      存储扩展信息用途，没有特殊的含义。
	private List<ZBNode> nodes	;//	包含的节点集合，此处是树型嵌套的数据结构。<成员类型:TreeClass,嵌套关系>
	private Integer	                 deep	 ;//  表示节点的深度或类型。
}
