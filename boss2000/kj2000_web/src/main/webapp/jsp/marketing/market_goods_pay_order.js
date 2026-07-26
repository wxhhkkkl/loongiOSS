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
		url : platformPath+'market/marketGoods/payOrder/marketGoodsPayOrder/list',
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
				name : 'goodsType'
			},{
				name : 'commodityName'
			},
			{
				name : 'goodsNo'
			},
			{
				name : 'goodsCnt'
			},
			{
				name : 'buyerCompanyName'
			},{
				name : 'buyerCompanyId'
			},
			{
				name : 'salesChannel'
			},
			{
				name : 'payPrice'
			},
			{
				name : 'shopName'
			},
			{
				name : 'salesman'
			},
			{
				name : 'salemanTel'
			},
			{
				name : 'orderNum'
			},
			{
				name : 'payNum'
			},
			{
				name : 'orderTime'
			},{
				name : 'payTime'
			},{
				name : 'payType'
			},{
				name : 'payStatus'
			},{
				name : 'orderInfo'
			},{
				name : 'orderStatus'
			},{
				name : 'createDate'
			},{
				name : 'createBy'
			},{
				name : 'realName'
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

//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_stat,
	//组件2：序号
	new Ext.grid.RowNumberer(),
	{
  		header : "买家名称",
  		width : 180,
  		dataIndex : 'buyerCompanyName',
  	},{
  		header : "商品名称",
  		width : 80,
  		dataIndex : 'commodityName',
  	},
  	{
  		header : "商品类型",//类型：1VIP卡/记名计次卡
  		width : 140,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 1){
  				return 'VIP卡/记名计次卡';
  			}else{
  				return value;
  			}
  		},
  		dataIndex : 'goodsType'
  	},
  	{
		header : "销售渠道",//销售渠道 1 第三方API渠道
		width : 100,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '第三方API渠道';
			}else{
				return value;
			};
		},
		dataIndex : 'salesChannel'
	},
	{
		header : "商品编码",
		width : 130,
		dataIndex : 'goodsNo'
	},
	{
		header : "金额",
		width : 45,
		dataIndex : 'payPrice',
  	},
  	{
  		header : "商品数量",
  		width : 63,
  		dataIndex : 'goodsCnt',
  	},
  	{
		header : "支付方式",//支付方式 100 第三方收款方式
		width : 95,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 100){
				return '第三方收款方式';
			}else{
				return value;
			};
		},
		dataIndex : 'payType'
	},
  	{
  		header : "订单状态",	//订单状态，1成功，2失败
  		width : 80,
  		dataIndex : 'orderStatus',
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '失败：'+ cellmeta.json.orderResultDesc;
			}else if(value === 2){
				return '成功';
			}else{
				return value;
			};
		}
  	},
  	{
  		header : "支付状态",	//(1：未支付, 2：已支付)
  		width : 60,
  		dataIndex : 'payStatus',
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 2){
				return '已支付';
			}else if(value === 1){
				return '未支付';
			}else{
				return value;
			};
		}
  	},{
  		header : "订单号",
  		width : 130,
  		dataIndex : 'orderNum',
  	},{
  		header : "支付流水号",
  		width : 140,
  		dataIndex : 'payNum',
  	},{
  		header : "订单时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
//			if(val){
//				 return new Date(val.time).format("Y-m-d H:i:s");
//			}
		   return val;
		},
  		dataIndex : 'orderTime',
  	},{
  		header : "支付时间",
  		width : 130,
  		hidden:true,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
//			if(val){
//				 return new Date(val.time).format("Y-m-d H:i:s");
//			}
		   return val;
		},
  		dataIndex : 'payTime',
  	},{
  		header : "订单信息",
  		width : 230,
  		hidden:true,
  		dataIndex : 'orderInfo'
//  		,renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
//  			return	'<a href="javascript:void(0)" onclick="openOrderInfo(\'' 
//			+ value + '\')">详情</a>';
//		}
  	},{
  		header : "销售信息",
  		width : 230,
  		dataIndex : 'shopName'
  		,renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			var re = "";
  			if(value){
  				re+=("门店:"+value+'&nbsp;&nbsp;&nbsp;&nbsp;');
  			}
  			if(cellmeta.json.salesman){
  				re+=("销售人员:"+cellmeta.json.salesman+'&nbsp;&nbsp;&nbsp;&nbsp;');
  			}
  			if(cellmeta.json.salesman){
  				re+=("销售电话:"+cellmeta.json.salemanTel+'&nbsp;&nbsp;&nbsp;&nbsp;');
  			}
  			return	re;
		}
  	},
  	
  	{
  		header : "记录时间",
  		width : 130,
  		renderer: function(val,record,cellmeta,rowIndex,columnIndex,store){
  			var updateDate = cellmeta.json.updateDate;
			
			if(updateDate){
				 return updateDate;
			}
		   return val;
		},
  		hidden:true,
  		dataIndex : 'createDate'
  	},{
		header: "操作人",
		dataIndex:"realName",
		width:80
	},
  	{
  		header : "备注",
  		width : 100,
  		dataIndex : 'remark',
  	}
]);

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
				id : "s_goodsNo",
				width : 130,
				emptyText : '商品编码',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.ComboBox({
				fieldLabel : '订单状态',
				id : 's_orderStatus',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['2','成功'],['1','失败']]
				}),
				width : 100,
				labelWidth : 80,
				lazyInit :true,
				editable : false,
				mode : "local",
				emptyText : "订单状态",
				triggerAction : "all",
			}),'-',
			
			new Ext.form.TextField({
				id : "s_shopName",
				width : 100,
				emptyText : '门店',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),
			new Ext.form.TextField({
				id : "s_salesman",
				width : 100,
				emptyText : '销售/电话',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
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
			url :  platformPath+'market/marketGoods/payOrder/marketGoodsPayOrder/totalCount',
			data : data,
			   dataType : "json", // 返回的数据类型，设置为JSONP方式
	           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
	           jsonpCallback: 'handleResponse', //设置回调函数名
			success : function(data) {
				console.log('data',data);
				var payNumSum = 0;
				var orderSum = 0;
				if(data&&data.result){
					payNumSum = data.result.payPriceSum  ;
					orderSum = data.result.payOrderCount  ;
				}
				var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询总计：'+'支付金额<font size="2em" color="black">'+payNumSum+'</font>元；订单总计：'+'<font size="2em" color="black">'+orderSum+'</font>单</font></div>';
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
		renderTo : 'market_goods_pay_order',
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
	var goodsNo = Ext.getCmp("s_goodsNo").getValue();
	var orderNum = Ext.getCmp("s_orderNum").getValue();
	var orderStatus = Ext.getCmp("s_orderStatus").getValue();
	choiceStore_stat.baseParams={
		'buyerCompanyId':car_company_id,
		'goodsNo':goodsNo,
		'orderNum':orderNum,
		'payNum': Ext.getCmp("s_payNum").getValue(),
		'salesman': Ext.getCmp("s_salesman").getValue(),
		'shopName': Ext.getCmp("s_shopName").getValue(),
		'orderStatus':orderStatus,
		'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
		'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
//		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		start:0,
		limit:page_size
	};
//	choiceStore_stat.load({})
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
	Ext.getCmp("s_goodsNo").setValue();
	Ext.getCmp("s_orderNum").setValue();
	Ext.getCmp("s_orderStatus").setValue();
	Ext.getCmp("s_salesman").setValue();
	Ext.getCmp("s_shopName").setValue();
	Ext.getCmp("starttime").setValue();
	Ext.getCmp("endtime").setValue();
	
}

//*************************************************以上方法*****************************************************
