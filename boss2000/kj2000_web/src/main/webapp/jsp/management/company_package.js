var c_width = '';
var c_height = '';
var voltage_nextPageType = '';
var button_width = '60';



//*************************************************以下：表区域*****************************************************
//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'companyPackage/list',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		},  
		[
			{
				name : 'id'
			},{
				name : 'resType'
			},{
				name : 'resId'
			},
			{
				name : 'hierarchy'
			},
			{
				name : 'companyId'
			},
			{
				name : 'companyName'
			},
			
			{
				name : 'resName'
			},
			{
				name : 'rentStartDate'
			},
			{
				name : 'expiryDate'
			},{
				name : 'rechargeInsepectCount'
			},
			{
				name : 'inspectedCount'
			},
			{
				name : 'terminalManager'
			},
			{
				name : 'tManagerPhone'
			},{
				name : 'operationManager'
			},
			{
				name : 'oManagerPhone'
			},
			{
				name : 'enableStatus'
			},
			{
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
				+ record.data.yearcard_id + '\')"></a>';
};
//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_stat,
	//组件2：序号
	new Ext.grid.RowNumberer(),
	{
  		header : "配置资源ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'resId',
  	},{
  		header : "配置资源ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'hierarchy',
  	},{
  		header : "机构ID",
  		width : 100,
  		hidden:true,
  		dataIndex : 'companyId',
  	},{
  		header : "机构名称",
  		width : 180,
  		hidden:true,
  		dataIndex : 'companyName',
  	},{
		header : "配置源",
		width : 140,
		dataIndex : 'resName'
	},
  	{
  		header : "类型",//类型：1VIP卡/记名计次卡
  		width : 60,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 1){
  				return '机构';
  			}else if(value === 2){
  				return '设备';
  			}else{
  				return value;
  			}
  		},
  		dataIndex : 'resType'
  	},{
		header : "开关",//销售渠道 1 第三方API渠道
		width : 65,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '已启用';
			}else if(value === 0){
				return '已停用';
			}else{
				return value;
			};
		},
		dataIndex : 'enableStatus'
	},
	{
  		header : "套餐开始时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'rentStartDate',
  	},{
  		header : "套餐截止时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'expiryDate',
  	},
  	{
  		header : "套餐总次数",
  		width : 85,
  		dataIndex : 'rechargeInsepectCount'
  	},{
  		header : "已使用次数",
  		width : 85,
  		dataIndex : 'inspectedCount'
  	},
  	{
  		header : "终端负责人",
  		width : 120,
  		dataIndex : 'terminalManager'
  	},{
  		header : "终端负责人电话",
  		width : 120,
  		dataIndex : 'tManagerPhone'
  	},{
  		header : "运营负责人",
  		width : 120,
  		dataIndex : 'operationManager'
  	},{
  		header : "运营负责人电话",
  		width : 120,
  		dataIndex : 'oManagerPhone'
  	},
  	{
  		header : "更新时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		hidden:true,
  		dataIndex : 'updateDate'
  	},
  	{
  		header : "记录时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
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
//			new Ext.form.TextField({
//				id : "s_order_no",
//				width : 160,
//				emptyText : '订单号',
//				listeners : {
//					'blur' : function(field){
//						field.setValue(field.getValue().trim());
//					}
//				},
//			}),'-',
//			new Ext.form.TextField({
//				id : "s_manager",
//				width : 120,
//				emptyText : '收/退货人',
//				listeners : {
//					'blur' : function(field){
//						field.setValue(field.getValue().trim());
//					}
//				},
//			}),'-',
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
				text : '修改',
				id:'btn_btn',
				iconCls :'silk-add',
				handler : function() {
					editForm();
				}
			},'-',{
				text : '添加',
				id:'add_btn',
				iconCls :'silk-add',
				handler : function() {
					addForm();
				}
			}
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
		renderTo : 'company_package',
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
//	var orderNo = Ext.getCmp("s_order_no").getValue();
//	var manager = Ext.getCmp("s_manager").getValue();
//	var reverseType = Ext.getCmp("s_order_type").getValue();
//	var ackStatus = Ext.getCmp("s_ack_status").getValue();
//	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
//	var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
	choiceStore_stat.baseParams={
		'companyId':car_company_id,
//		'orderNo':orderNo,
//		'manager':manager,
//		'reverseType':reverseType,
//		'ackStatus':ackStatus,
//		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		start:0,
		limit:page_size
	};
//	choiceStore_stat.load({})
	//限制查询
	limitQuery('searchbtn',choiceStore_stat);
}

//-------------------------以下：表方法--------------------------
//表——重置查询
function resetForm(){
//	Ext.getCmp("s_order_no").setValue();
//	Ext.getCmp("s_manager").setValue();
//	Ext.getCmp("s_order_type").setValue();
//	Ext.getCmp("s_ack_status").setValue();
}
//审核
function editForm(){
	var selArray = selectModelForChoice_stat.getSelections();
	console.log(selArray.length);
	if (selArray.length == 1) {
		edit_company_package_win.init(selArray[0]);
		edit_company_package_win.show();
	} else {
		Ext.Msg.alert('警告', '请选择1条数据！');
	}
}
function addForm(){
	edit_company_package_add_win.init();
	edit_company_package_add_win.show();
}
//*************************************************以上方法*****************************************************
