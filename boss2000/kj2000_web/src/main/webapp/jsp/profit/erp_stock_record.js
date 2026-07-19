var c_width = '';
var c_height = '';
var voltage_nextPageType = '';
var button_width = '60';

var a_company_id = '';	//增加表单中，选中的树的节点的id

var update_company_id = '';		//修改时选中的那条数据的company_id
var update_company_name = '';	//修改时选中的那条数据的company_name

var m_companyId = '';		//修改时,新选中得组织的id
var m_companyName = '';		//时,新选中得组织的名称




//*************************************************以下：表区域*****************************************************
//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'erp/erpStockRecord/list',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		},  
		[
			{
				name : 'recordId'
			},{
				name : 'orderNum'
			},{
				name : 'orderId'
			},
			{
				name : 'neId'
			},
			{
				name : 'snNum'
			},
			{
				name : 'neType'
			},{
				name : 'belongCompanyId'
			},{
				name : 'belongCompanyName'
			},
			{
				name : 'companyId'
			},{
				name : 'hierarchy'
			},{
				name : 'htTypes'
			},{
				name : 'isReturnGoods'
			},{
				name : 'oCompanyId'
			},{
				name : 'oHierarchy'
			},
			{
				name : 'operateUser'
			},
			{
				name : 'erpTime'
			},
			{
				name : 'operateResult'
			},{
				name : 'operateDesc'
			},
			{
				name : 'ackOrderNo'
			},
			{
				name : 'address'
			},
			{
				name : 'expressNo'
			},
			{
				name : 'expressName'
			},{
				name : 'companyCode'
			},{
				name : 'recordInfo'
			},{
				name : 'companyName'
			},{
				name : 'remark'
			},{
				name : 'createDate'
			},{
				name : 'createBy'
			},{
				name : 'remark'
			},{
				name : 'updateBy'
			},{
				name : 'updateDate'
			},{
				name : 'oCompanyName'
			},{
				name : 'oCompanyId'
			}
		]
	)
});
//表——复选框
var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});

//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_stat,
	//组件2：序号
	new Ext.grid.RowNumberer(),
	{
  		header : "记录ID",
  		width : 70,
  		hidden:true,
  		dataIndex : 'recordId',
  	},{
  		header : "客户ID",
  		width : 70,
  		hidden:true,
  		dataIndex : 'belongCompanyId',
  	},{
  		header : "ERP单号ID",
  		width : 70,
  		hidden:true,
  		dataIndex : 'orderId',
  	},{
		header : "ERP单号",
		width : 130,
		dataIndex : 'orderNum'
	},{
  		header : "类型",//类型：1VIP卡/记名计次卡
  		width : 40,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 1){
  				return '退货';
  			}else{
  				return '发货';
  			}
  		},
  		dataIndex : 'isReturnGoods'
  	},{
  		header : "客户",
  		width : 180,
  		dataIndex : 'belongCompanyName',
  		renderer:function(value, meta, record) {
    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
    	       return value;
    	    }
  	},{
  		header : "客户编码",
  		width : 70,
  		dataIndex : 'companyCode',
  	},{
  		header : "归属机构ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'companyId',
  	},{
  		header : "设备原归属机构ID",
  		width : 70,
  		hidden:true,
  		dataIndex : 'oCompanyId',
  	},{
  		header : "设备新归属机构",
  		width : 180,
  		hidden:true,
  		dataIndex : 'companyName',
  		renderer:function(value, meta, record) {
    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
    	       return value;
    	    }
  	},{
  		header : "原设备归属机构",
  		width : 180,
  		hidden:true,
  		dataIndex : 'oCompanyName',
  		renderer:function(value, meta, record) {
    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
    	       return value;
    	    }
  	},{
  		header : "设备转移详情",
  		width : 220,
  		dataIndex : 'reserveInfo',
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			return "原位置："+cellmeta.data.oCompanyName+"</br>"
  			+"新位置："+cellmeta.data.belongCompanyName+":"+cellmeta.data.companyName;
  		},
  	},{
  		header : "定制",
  		width : 65,
  		dataIndex : 'htTypes'
  	},
  	
	{
		header : "设备SN",
		width : 120,
		dataIndex : 'snNum'
  	},{
		header : "设备类型",
		width : 75,
		dataIndex : 'neType'
  	},{
  		header : "发货/退货时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'erpTime',
  	},{
  		header : "收/发货地址信息",
  		width : 180,
  		dataIndex : 'address',
  		renderer:function(value, meta, record) {
   	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
   	       return value;
   	    }
  	},{
		header : "关联确认单单号",
		width : 140,
		dataIndex : 'ackOrderNo'
	},{
  		header : "物流单号",
  		width : 100,
//  		hidden:true,
  		dataIndex : 'expressNo'
  	},{
  		header : "物流公司名称",
  		width : 150,
//  		hidden:true,
  		dataIndex : 'expressName',
  		renderer:function(value, meta, record) {
    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
    	       return value;
    	    }
  	},{
  		header : "附带信息/自定义2",
  		width : 180,
  		hidden:true,
  		dataIndex : 'recordInfo',
  		renderer:function(value, meta, record) {
   	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
   	       return value;
   	    }
  	},{
		header : "系统状态",//销售渠道 1 第三方API渠道
		width : 65,
//		hidden:true,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '成功';
			}else{
				return '失败';
			};
		},
		dataIndex : 'operateResult'
	},{
  		header : "操作人",
  		width : 75,
//  		hidden:true,
  		dataIndex : 'operateUser'
  	},{
  		header : "操作描述",
  		width : 175,
//  		hidden:true,
  		dataIndex : 'operateDesc',
  		renderer:function(value, meta, record) {
    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
    	       return value;
    	    }
  	},
  	{
  		header : "记录时间",
  		width : 130,
  		hidden:true,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
  			var updateDate = cellmeta.json.updateDate;
			
			if(updateDate){
				 return updateDate;
			}
		   return val;
		},
  		hidden:true,
  		dataIndex : 'createDate'
  	},
	{
  		header : "备注",
  		width : 200,
  		dataIndex : 'remark',
  		renderer:function(value, meta, record) {
    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
    	       return value;
    	    }
  	}
]);
//表——框架
var choiceTable_stat = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_stat,
	sm : selectModelForChoice_stat,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_stat,
		tbar : [
			'-',
			new Ext.form.Label({
				text : '包含下级:',
			}),				
			isQueryChildrenCheckBox,
			'-',
			new Ext.form.TextField({
				id : "s_order_num",
				width : 120,
				emptyText : 'ERP单号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',new Ext.form.TextField({
				id : "s_ack_order_no",
				width : 120,
				emptyText : '关联确认单号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',new Ext.form.TextField({
				id : "s_express_no",
				width : 100,
				hidden:true,
				emptyText : '物流单号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),
			new Ext.form.TextField({
				id : "s_snNum",
				width : 120,
				emptyText : '设备SN',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',new Ext.form.ComboBox({
				fieldLabel : '类型',
				id : 's_is_return_goods',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['0','发货'],['1','退货']]
				}),
				width : 60,
				labelWidth : 80,
				lazyInit :true,
				editable : false,
				mode : "local",
				emptyText : "类型",
				triggerAction : "all",
			}),'-',new Ext.form.Label({
				text : '  时间从:'
			}),
			starttimecomponent
   			,
           new Ext.form.Label({
				text : '  到:'
           }),
           endtimecomponent,
			new Ext.form.TextField({
				id : "s_address",
				width : 100,
				emptyText : '收/退货地址信息',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			
			new Ext.form.ComboBox({
				fieldLabel : '状态',
				id : 's_operate_result',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['0','失败'],['1','成功']]
				}),
				width : 60,
				labelWidth : 80,
				lazyInit :true,
				editable : false,
				mode : "local",
				emptyText : "状态",
				triggerAction : "all",
			}),
			{
				text : '查询',
				id:'searchbtn',
				iconCls :'silk-add',
				handler : function() {
					voltage_nextPageType = 'search';
					reloadData();
				}
			},'-',{
				text : '重置',
				id:'reset',
				iconCls :'silk-add',
				handler : function() {
					resetForm();
				}
			} 
//			,'-',{
//				text : '审核',
//				id:'ack_btn',
//				iconCls :'silk-add',
//				handler : function() {
//					ackForm();
//				}
//			}
		],
	
	bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_stat,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg :"没有记录"
	})
});

//--------------以上：表工具--------------
//*************************************************以上：表*****************************************************

//布局——总调度
Ext.onReady(function() {
	// 页面尺寸发生改变
	var viewSizeObj = Ext.getBody().getViewSize();
	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var pay_panel = new Ext.Panel({
		renderTo : 'erp_stock_record',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [
			{
				id:'west_panel',
				region : 'west',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
//			    collapsed :true,//默认加载时，左侧布局为折叠状态,用于树
				items : [ treepanelcomponent ]//treepanel
			},
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_stat ]
			} 
		]
	});
});

//*************************************************以下方法*****************************************************
//-------------------------以下：树方法--------------------------

//左侧树——点击事件查询
function reloadData(node){
	choiceStore_stat.baseParams={
		'companyId':car_company_id,
		'orderNum':Ext.getCmp("s_order_num").getValue(),
		'ackOrderNo':Ext.getCmp("s_ack_order_no").getValue(),
		'express_no':Ext.getCmp("s_express_no").getValue(),
		'startTime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
		'endTime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
		'address':Ext.getCmp("s_address").getValue(),
		'snNum':Ext.getCmp("s_snNum").getValue(),
		'isReturnGoods':Ext.getCmp("s_is_return_goods").getValue(),
		'operateResult':Ext.getCmp("s_operate_result").getValue(),
		
		start:0,
		limit:page_size
	};
//	choiceStore_stat.load({})
	//限制查询
	limitQuery('searchbtn',choiceStore_stat);
}

function initParam(){
	car_company_id = '-1';
	car_company_name = '';
}
//-------------------------以下：表方法--------------------------
//表——重置查询
function resetForm(){
	Ext.getCmp("s_order_num").setValue();
	Ext.getCmp("s_ack_order_no").setValue();
	Ext.getCmp("s_express_no").setValue();
	Ext.getCmp("starttime").setValue();
	Ext.getCmp("endtime").setValue();
	Ext.getCmp("s_address").setValue();
	Ext.getCmp("s_is_return_goods").setValue();
	Ext.getCmp("s_operate_result").setValue();
	Ext.getCmp("s_snNum").setValue();
}

//*************************************************以上方法*****************************************************
