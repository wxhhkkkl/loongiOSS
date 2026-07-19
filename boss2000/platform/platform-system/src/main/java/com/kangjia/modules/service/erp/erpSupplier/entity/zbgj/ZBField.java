package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBField {
	private String         id      ;//  字段的标识名称，一般保存字段数据，提交到服务器时采用此名称。
	private      String    caption ;//   字段的标题或名称。
	private     String     dbtype  ;//  字段的数据类型
	private    String      type_   ;// 字段的类型
	private    Object source  ;//       字段的数据源对象。
	private   String       text    ;// 字段的文本值
	private    String      value   ;// 字段的隐藏值，如果该值存在内容，保存数据时，服务器中会存储该值，否则才存text属性值。
	private     String     action  ;//  UI属性：链接字段的链接模式，二次开发无用。
	private   String       post    ;//UI属性：如果回调提交当前数据到服务器时，该字段的数据是否要提交，二次开发时可忽略该属性。
	private     String     uitype  ;//  UI属性：字段的UI类型，该属性决定了字段的呈现样式，二次开发可忽略。
	private      Boolean   notnull ;//    UI属性：该字段的值是否允许为空
	private       Boolean  onlyread;//     UI属性：该字段前端呈现时是否是只读。
	private   String       minv    ;//UI属性：表示字段值允许的下限描述，文本字段表示其允许的最小长度
	private   String       maxv    ;//UI属性：表示字段值允许的上限描述，文本字段表示其允许的最大长度
	private   Double       minl    ;//UI属性：表示字段值允许的下限值，文本字段表示其允许的最小长度
	private   Double       maxl    ;//UI属性：表示字段值允许的上限值，文本字段表示其允许的最大长度
	private  String        url     ;//UI属性：如果字段是链接字段，url值表示链接的路径。
	private     String     remark  ;//  字段的额外描述信息。
	private   Boolean      edit    ;// UI属性：字段是否可编辑。
	private      Boolean   visible ;//    UI属性：表示字段是否可见
	private     Boolean    canset  ;//      UI属性：是否可以设置，一般用于定义高级检索，二次开发时无用。

}
