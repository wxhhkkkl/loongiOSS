var c_width = '';
var c_height = '';
var voltage_nextPageType = '';
var button_width = '60';



//*************************************************以下：表区域*****************************************************
//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'erp/erpChangeNeOrder/list',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		},  
		[
			{
				name : 'changeOrderId'
			},{
				name : 'changeOrderNo'
			},{
				name : 'reverseType'
			},
			{
				name : 'belongCompanyId'
			},
			{
				name : 'belongCompanyName'
			},
			{
				name : 'oldCompanyId'
			},
			{
				name : 'oldCompanyName'
			},{
				name : 'oldCompanyId'
			},{
				name : 'companyName'
			},{
				name : 'shopName'
			},{
				name : 'newCompanyName'
			},{
				name : 'newCompanyId'
			},
			{
				name : 'newShopId'
			},
			{
				name : 'newShopName'
			},
			{
				name : 'snNum'
			},
			{
				name : 'address'
			},
			{
				name : 'manager'
			},
			{
				name : 'managerPhone'
			},
			{
				name : 'callbackinfo'
			},{
				name : 'orderTime'
			},{
				name : 'ackStatus'
			},{
				name : 'ackInfo'
			},{
				name : 'ackTime'
			},{
				name : 'ackUser'
			},{
				name : 'expressNo'
			},{
				name : 'expressName'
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
			}
		]
	)
});
//表——复选框
var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//表——详情/关联设备——数据源
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) {
	return	'<a href="javascript:void(0)" onclick="detail_open(\'' 
				+ record.data.batch_no + '\', \'' 
				+ record.data.company_id + '\', \''
				+ record.data.yearcard_type + '\', \''
				+ record.data.yearcard_id + '\')">详情</a>'
				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="ne_open(\'' 
				+ record.data.batch_no + '\', \''
				+ record.data.company_id + '\', \''
				+ record.data.enable_status + '\', \''
				+ record.data.yearcard_id + '\')">适用范围</a>';
};
//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_stat,
	//组件2：序号
	new Ext.grid.RowNumberer(),
	{
  		header : "合作商ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'belongCompanyId',
  	},{
  		header : "合作商",
  		width : 180,
  		dataIndex : 'belongCompanyName'
  	},{
  		header : "分销详情",
  		width : 220,
  		dataIndex : 'shopName',
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			return "原位置："+cellmeta.data.companyName+","+value+"</br>"
  			+"新位置："+cellmeta.data.newCompanyName+","+cellmeta.data.newShopName;
  		},
  	},
  	{
  		header : "类型",//类型：1VIP卡/记名计次卡
  		width : 40,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 1){
  				return '退货';
  			}else if(value === 3){
  				return '发货';
  			}else if(value === 2){
  				return '分销';
  			}else{
  				return value;
  			}
  		},
  		dataIndex : 'reverseType'
  	},{
		header : "单号",
		width : 140,
		dataIndex : 'changeOrderNo'
	},
	{
		header : "设备SN",
		width : 120,
		dataIndex : 'snNum'
  	},{
  		header : "机构ID",
  		width : 10,
  		hidden:true,
  		dataIndex : 'oldCompanyId'
  	},{
  		header : "原设备归属",
  		width : 180,
  		dataIndex : 'oldCompanyName'
  	},{
  		header : "新设备企业归属ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'newCompanyId'
  	},{
  		header : "新设备门店归属ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'newShopId',
  	},{
  		header : "新设备归属",
  		width : 180,
  		dataIndex : 'newCompanyName',
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(cellmeta.data.newShopName){
  				return cellmeta.data.newShopName;
  			}else{
  				return value;
  			}
  		},
  	},{
  		header : "申请时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'orderTime',
  	},{
  		header : "收/退货人",
  		width : 60,
  		dataIndex : 'manager',
  	},{
  		header : "收/退货人电话",
  		width : 90,
  		dataIndex : 'managerPhone',
  	},{
  		header : "发货地址",
  		width : 180,
  		dataIndex : 'address',
  		renderer:function(value, meta, record) {
   	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
   	       return value;
   	    }
  	},{
  		header : "三方回传信息",
  		width : 180,
  		hidden:true,
  		dataIndex : 'callbackinfo',
  		renderer:function(value, meta, record) {
   	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
   	       return value;
   	    }
  	},{
		header : "审核状态",//销售渠道 1 第三方API渠道
		width : 65,
		hidden:true,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '通过';
			}else if(value === 2){
				return '退回';
			}else{
				return '待审核';
			};
		},
		dataIndex : 'ackStatus'
	},{
  		header : "审核人",
  		width : 60,
  		hidden:true,
  		dataIndex : 'ackUser'
  	},{
  		header : "审核时间",
  		width : 130,
  		hidden:true,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'ackTime'
  	},{
  		header : "物流单号",
  		width : 100,
  		hidden:true,
  		dataIndex : 'expressNo'
  	},{
  		header : "物流公司名称",
  		width : 150,
  		hidden:true,
  		dataIndex : 'expressName'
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
				id : "s_order_no",
				width : 160,
				emptyText : '单号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_snNum",
				width : 120,
				emptyText : '设备SN',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_manager",
				width : 120,
				emptyText : '收/退货人',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
//			new Ext.form.ComboBox({
//				fieldLabel : '类型',
//				id : 's_order_type',
//				valueField : "id",
//				displayField : "name",
//				store : new Ext.data.SimpleStore({
//					fields : [ 'id', 'name' ],
//					data : [['3','发货'],['1','退货'],['2','分销']]
//				}),
//				width : 100,
//				labelWidth : 80,
//				lazyInit :true,
//				editable : false,
//				mode : "local",
//				emptyText : "类型",
//				triggerAction : "all",
//			}),'-',
//			new Ext.form.ComboBox({
//				fieldLabel : '审核状态',
//				id : 's_ack_status',
//				valueField : "id",
//				displayField : "name",
//				store : new Ext.data.SimpleStore({
//					fields : [ 'id', 'name' ],
//					data : [['0','待审核'],['1','通过'],['2','退回']]
//				}),
//				width : 100,
//				labelWidth : 80,
//				lazyInit :true,
//				editable : false,
//				mode : "local",
//				emptyText : "审核状态",
//				triggerAction : "all",
//			}),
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
		renderTo : 'erp_change_ne_order',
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
	var orderNo = Ext.getCmp("s_order_no").getValue();
	var manager = Ext.getCmp("s_manager").getValue();
	var snNum = Ext.getCmp("s_snNum").getValue();
//	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
//	var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
	choiceStore_stat.baseParams={
		'newCompanyId':car_company_id,
		'orderNo':orderNo,
		'manager':manager,
		'snNum':snNum,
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
	Ext.getCmp("s_order_no").setValue();
	Ext.getCmp("s_manager").setValue();
	Ext.getCmp("s_snNum").setValue();
}

//*************************************************以上方法*****************************************************
