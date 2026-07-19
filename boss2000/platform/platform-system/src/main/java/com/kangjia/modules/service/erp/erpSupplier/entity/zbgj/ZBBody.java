package com.kangjia.modules.service.erp.erpSupplier.entity.zbgj;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ZBBody {
	private String		action  ;  //Body主体行为名称
	private String		model	;    //Body主体模型分类
	private ZBBill		bill	;    //Body主体单据对象BillClass
	private Object		report	;    //Body主体列表对象ReportClass
	private Object		panel	;    //Body主体面板对象panelClass
	private ZBSource	source	;    //Body主体数据源对象sourceClass
	private ZBMessage	    message	;    //Body主体消息对象MessageClass
	private Object	    init	;
	private Object		home	;    //Body主体首页对象HomeClass
	private Object		res 	;    //Body主体资源对象ResClass
	private Object	    sys	    ;    //Body主体系统级信息对象InitSysClass
	private Object	    fail	;    //Body主体失败信息对象InitFailClass
	private Object 	   login	;    //Body主体登录对象InitLoginClass


}
