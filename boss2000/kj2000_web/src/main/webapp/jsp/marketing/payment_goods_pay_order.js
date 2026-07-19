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
		url : platformPath+'market/paymentGoodsPayOrder/list',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		},  
		[
			{
				name : 'orderId'
			},{
				name : 'inspectCode'
			},{
				name : 'mobile'
			},
			{
				name : 'nickName'
			},
			{
				name : 'orderNum'
			},
			{
				name : 'payNum'
			},{
				name : 'orderTime'
			},
			{
				name : 'payTime'
			},
			{
				name : 'commodityName'
			},
			{
				name : 'orderPrice'
			},
			{
				name : 'payPrice'
			},
			{
				name : 'payType'
			},
			{
				name : 'deviceId'
			},
			{
				name : 'snNum'
			},
			{
				name : 'deptId'
			},{
				name : 'deptName'
			},{
				name : 'deviceName'
			},{
				name : 'invoiceType'
			},{
				name : 'invoiceId'
			},{
				name : 'payStatus'
			},{
				name : 'orderStatus'
			},{
				name : 'receivingAddress'
			},{
				name : 'logisticsNo'
			},{
				name : 'remark'
			},{
				name : 'salesmanCode'
			}
		]
	)
});
//表——复选框
var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) {
	return	'<a href="javascript:void(0)" onclick="detail_open(\'' 
				+ record.data.orderId + '\', \''
				+ record.data.orderNum+ '\')">子订单</a>';
			
};
function detail_open(orderId,orderNum){
	payment_goods_detail_win.init(orderId,orderNum);
	payment_goods_detail_win.show();
}
//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_stat,
	//组件2：序号
	new Ext.grid.RowNumberer(),
	{
  		header : "ID",
  		width : 40,
  		hidden:true,
  		dataIndex : 'orderId',
  	},{
  		header : "机构",
  		width : 180,
  		dataIndex : 'deptName',
  	},{
  		header : "机构ID",
  		width : 40,
  		hidden:true,
  		dataIndex : 'deptId',
  	},{
  		header : "设备SN",
  		width : 120,
  		dataIndex : 'snNum',
  	},{
  		header : "设备别名",
  		width : 130,
  		dataIndex : 'deviceName',
  	},{
  		header : "商品名称",
  		width : 150,
  		dataIndex : 'commodityName',
  	},
  	{
  		header : "订单状态",//类型：1VIP卡/记名计次卡
  		width : 70,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 1){
				return '待支付';
			}else if(value === 2){
				return '已完成';
			}else if(value === 3){
				return '已失效';
			}else{
				return value;
			};
  		},
  		dataIndex : 'orderStatus'
  	},
  	{
		header : "支付状态",//销售渠道 1 第三方API渠道
		width : 70,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '未支付';
			}else if(value === 2){
				return '已支付';
			}else{
				return value;
			};
		},
		dataIndex : 'payStatus'
	},
	{
		header : "支付方式",
		width : 80,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1|| value==='1'){
				return '微信支付';
			}else{
				return value;
			};
		},
		dataIndex : 'payType'
	},
	{
		header : "支付价格",
		width : 70,
		dataIndex : 'payPrice',
  	},
	{
		header : "订单价格",
		width : 70,
		dataIndex : 'orderPrice',
  	},{
  		header : "订单时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'orderTime',
  	},{
  		header : "支付时间",
  		width : 130,
  		hidden:true,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
		   return val;
		},
  		dataIndex : 'payTime',
  	},
  	
  {
  		header : "订单号",
  		width : 150,
  		dataIndex : 'orderNum',
  	},{
  		header : "支付流水号",
  		width : 200,
  		dataIndex : 'payNum',
  	},{
  		header : "用户昵称",
  		width : 130,
  		dataIndex : 'nickName'
  	},{
  		header : "用户手机号",
  		width : 130,
  		dataIndex : 'mobile'
  	},{
  		header : "销售经理",
  		width : 130,
  		dataIndex : 'salesmanCode'
  	},
  	{
		header : "发票状态",
		width : 70,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '需要';
			}else if(value === 2){
				return '不需要';
			}else{
				return value;
			};
		},
		dataIndex : 'invoiceType'
	},
 
  	{
  		header : "备注",
  		width : 100,
  		dataIndex : 'remark',
  	},
  	{
  		header : "操作",
  		width : 100,
  		dataIndex : 'r',
  		renderer:columnRender
  	}
]);
//表——框架
//var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var choiceTable_stat = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_stat,
	sm : selectModelForChoice_stat,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_stat,
		tbar : [
//			'-',
//			new Ext.form.Label({
//				text : '包含下级:',
//			}),				
//			isQueryChildrenCheckBox,
			'-',
			new Ext.form.TextField({
				id : "s_orderNum",
				width : 130,
				emptyText : '订单号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_payNum",
				width : 130,
				emptyText : '支付流水号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_snNum",
				width : 130,
				emptyText : 'SN/别名',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_mobile",
				width : 100,
				emptyText : '用户手机号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_salesmanCode",
				width : 100,
				emptyText : '销售经理',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.ComboBox({
				fieldLabel : '支付状态',
				id : 's_payStatus',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['2','已支付订单'],['1','未支付订单']]
				}),
				width : 100,
				value:2,
				labelWidth : 80,
				lazyInit :true,
				editable : false,
				mode : "local",
				emptyText : "支付状态",
				triggerAction : "all",
			}),
			new Ext.form.ComboBox({
				fieldLabel : '订单状态',
				id : 's_orderStatus',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['2','已完成订单'],['1','待支付订单'],['3','失效订单']]
				}),
				width : 90,
				labelWidth : 80,
				value:2,
				lazyInit :true,
				editable : false,
				mode : "local",
				emptyText : "订单状态",
				triggerAction : "all",
			}),'-',
			new Ext.form.Label({
				text : '  订单从:'
			}),
			starttimecomponent
   			,
           new Ext.form.Label({
				text : '  到:'
           }),
           endtimecomponent,'-',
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
			} ,'-'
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

//*************************************************以下：左侧树*****************************************************

//--------------------以上：树工具-------------------



//*************************************************以上：树*****************************************************

var bbarStore = function(){
	 var param = choiceStore_stat.baseParams;
		var data = "";
			for(name in param){
				if(data == ""){
					data +=name+"="+encodeURIComponent(param[name]);
				}else{
					data += '&'+name+"="+encodeURIComponent(param[name]);
				}
				
			}
		$.ajax({
			type : 'POST',
			url :  platformPath+'market/paymentGoodsPayOrder/totalCount',
			data : data,
			   dataType : "json", // 返回的数据类型，设置为JSONP方式
	           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
	           jsonpCallback: 'handleResponse', //设置回调函数名
			success : function(data) {
				console.log('data',data);
				var payNumSum = 0;
				var orderSum = 0;
				var orderPriceSum=0;
				if(data&&data.result){
					payNumSum = data.result.payPriceSum  ;
					orderSum = data.result.payOrderCount  ;
					orderPriceSum = data.result.orderPriceSum  ;
				}
				var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询总计：'+'支付金额<font size="2em" color="black">'+payNumSum+'</font>元；订单金额<font size="2em" color="black">'+orderPriceSum+'</font>元</font><font size="2em" color="black">'+'；订单总计：'+'<font size="2em" color="black">'+orderSum+'</font>单</font></div>';
				 document.getElementById('mylabel1').innerHTML =tj;
				 limitQueryFlag=true;
			},
			error : function(data){
				alert(data.message);
				limitQueryFlag=true;
			}
			
		});
};

//布局——总调度
Ext.onReady(function() {
	// 页面尺寸发生改变
	var viewSizeObj = Ext.getBody().getViewSize();
	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var pay_panel = new Ext.Panel({
		renderTo : 'payment_goods_pay_order',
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
			},{
				region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询汇总",
				}
		]
	});
	//设置按钮隐现状态
//	initButton();
//	checkResource();
//  voltage_nextPageType = 'search';
//  reloadDataInit();
});

//*************************************************以下方法*****************************************************
//-------------------------以下：树方法--------------------------

//左侧树——点击事件查询
function reloadData(node){
	var snNum = Ext.getCmp("s_snNum").getValue();
	var orderNum = Ext.getCmp("s_orderNum").getValue();
	var payNum = Ext.getCmp("s_payNum").getValue();
	var payStatus = Ext.getCmp("s_payStatus").getValue();
	var orderStatus = Ext.getCmp("s_orderStatus").getValue();
	choiceStore_stat.baseParams={
		'deptId':car_company_id,
		'snNum':snNum,
		'orderNum':orderNum,
		'payNum':payNum,
		'orderStatus':orderStatus,
		'payStatus':payStatus,
		'salesmanCode':Ext.getCmp("s_salesmanCode").getValue(),
		'mobile':Ext.getCmp("s_mobile").getValue(),
		'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
		'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
		start:0,
		limit:page_size
	};
	//限制查询
	limitQuery('searchbtn',choiceStore_stat,true);
}

function initParam(){
	car_company_id = '-1';
	car_company_name = '';
}
//-------------------------以下：表方法--------------------------
//表——重置查询
function resetForm(){
	Ext.getCmp("s_snNum").setValue();
	Ext.getCmp("s_orderNum").setValue();
	Ext.getCmp("s_payNum").setValue();
	Ext.getCmp("s_mobile").setValue();
	Ext.getCmp("s_salesmanCode").setValue();
	Ext.getCmp("s_payStatus").setValue(2);
	Ext.getCmp("s_orderStatus").setValue(2);
	Ext.getCmp("starttime").setValue();
	Ext.getCmp("endtime").setValue();
	limitQueryFlag=true;
}

//*************************************************以上方法*****************************************************
