var c_width = '';
var c_height = '';
var voltage_nextPageType = '';
var button_width = '60';


//*************************************************以下：表区域*****************************************************
//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'market/marketCustomer/list',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		},  
		[
			{
				name : 'marketCustomerId'
			},{
				name : 'name'
			},{
				name : 'pym'
			},
			{
				name : 'personName'
			},
			{
				name : 'sex'
			},
			{
				name : 'mobile'
			},{
				name : 'email'
			},
			{
				name : 'ord'
			},
			{
				name : 'khid'
			},
			{
				name : 'sort1'
			},
			{
				name : 'ly'
			},
			{
				name : 'fa'
			},
			{
				name : 'qd'
			},
			{
				name : 'jf2'
			},
			{
				name : 'job'
			},{
				name : 'area'
			},{
				name : 'areaId'
			},{
				name : 'trade'
			},{
				name : 'trade_id'
			},{
				name : 'address'
			},{
				name : 'intro'
			},{
				name : 'operateResult'
			},{
				name : 'operateDesc'
			},{
				name : 'createBy'
			},{
				name : 'createDate'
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
  		header : "ID",
  		width : 70,
  		hidden:true,
  		dataIndex : 'marketCustomerId',
  	},{
  		header : "ERP唯一标识",
  		width : 70,
  		hidden:true,
  		dataIndex : 'ord',
  	},{
  		header : "客户编号",
  		width : 90,
  		dataIndex : 'khid',
  	},{
  		header : "客户名称",
  		width : 180,
  		dataIndex : 'name',
  		renderer:function(value, meta, record) {

 	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

 	       return value;

 	    }
  	},
  	{
  		header : "客户来源",//类型：173:陌生开发、171:网站注册、174:广告宣传、172:朋友介绍、288:营销活动。
  		width : 140,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 174){
  				return '广告宣传';
  			}else if(value === 171){
  				return '网站注册';
  			}else if(value === 173){
  				return '陌生开发';
  			}else if(value === 172){
  				return '朋友介绍';
  			}else if(value === 288){
  				return '营销活动';
  			}else{
  				return value;
  			}
  		},
  		dataIndex : 'ly'
  	},	{
		header : "来源渠道",//100 展版
		width : 100,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){

			if(value === 1){
				return '展页-员工健康预防系统建设方案';
			}else{
				return value;
			};
		},
		dataIndex : 'qd'
	},
  	{
		header : "营销方案",//待定
		width : 100,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return value;
			}else{
				return value;
			};
		},
		dataIndex : 'fa'
	},
	{
		header : "联系人",
		width : 130,
		dataIndex : 'personName',
  		renderer:function(value, meta, record) {

    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

    	       return value;

    	    }
	},{
		header : "职务",
		width : 130,
		dataIndex : 'job',
  		renderer:function(value, meta, record) {

    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

    	       return value;

    	    }
	},
	{
		header : "性别",
		width : 45,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			if(value === 1){
  				return '男';
  			}else{
  				return '女';
  			}
  		},
		dataIndex : 'sex',
  	},
  	{
  		header : "联系电话",
  		width : 120,
  		dataIndex : 'mobile'
  	},
  	{
  		header : "邮箱",
  		width : 150,
  		dataIndex : 'email',
  		renderer:function(value, meta, record) {

    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

    	       return value;

    	    }
  	},
  	{
		header : "客户分类",//支付方式 100 第三方收款方式
		width : 125,
		hidden:true,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === "3,7"){
				return '客户资源池';
			}else{
				return value;
			};
		},
		dataIndex : 'sort1'
	},{
  		header : "客户区域ID",
  		width : 30,
  		hidden:true,
  		dataIndex : 'areaId'
  	},{
  		header : "客户区域",
  		width : 130,
  		dataIndex : 'area',
  		renderer:function(value, meta, record) {

    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

    	       return value;

    	    }
  	},{
  		header : "客户行业D",
  		width : 30,
  		hidden:true,
  		dataIndex : 'tradeId'
  	},{
  		header : "客户行业",
  		width : 130,
  		dataIndex : 'trade'
  	},{
  		header : "客户地址",
  		width : 130,
  		dataIndex : 'address',
  		renderer:function(value, meta, record) {

    	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

    	       return value;

    	    }
  	},
  	{
  		header : "ERP同步状态",	//(1：未支付, 2：已支付)
  		width : 60,
  		hidden:true,
  		dataIndex : 'operateResult',
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value === 1){
				return '成功';
			}else if(value === 0){
				return '失败';
			}else{
				return value;
			};
		}
  	},
  	{
  		header : "ERP同步",	//订单状态，1成功，2失败
  		width : 180,
  		dataIndex : 'operateDesc',
  		renderer:function(value, meta, record) {

   	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

   	       return value;

   	    }
  	},
  	
  	{
  		header : "记录时间",
  		width : 130,
//  		hidden:true,
  		dataIndex : 'createDate'
  	},
  	{
  		header : "备注",
  		width : 180,
  		dataIndex : 'intro',
  	}
]);
//表——框架
var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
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
				id : "s_name",
				width : 160,
				emptyText : '客户',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_personName",
				width : 150,
				emptyText : '联系人',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_mobile",
				width : 150,
				emptyText : '联系人电话',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.ComboBox({
				fieldLabel : '客户来源',
				id : 's_ly',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['174','广告宣传'],['173','陌生开发'],['171','网站注册'],['172','朋友介绍'],['288','营销活动']]
				}),
				width : 100,
				labelWidth : 80,
				lazyInit :true,
				editable : false,
				mode : "local",
				emptyText : "客户来源",
				triggerAction : "all",
			}),{
				text : '查询',
				id:'searchbtn',
				iconCls :'silk-add',
				handler : function() {
					voltage_nextPageType = 'search';
					reloadDataByNode();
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

//布局——总调度
Ext.onReady(function() {
	// 页面尺寸发生改变
	var viewSizeObj = Ext.getBody().getViewSize();
	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var pay_panel = new Ext.Panel({
		renderTo : 'market_customer_info',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [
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
function reloadDataByNode(node){
	var personName = Ext.getCmp("s_personName").getValue();
	var name = Ext.getCmp("s_name").getValue();
	
	var ly = Ext.getCmp("s_ly").getValue();

//	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
//	var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
	choiceStore_stat.baseParams={
		'personName':personName,
		'name':name,
		'ly':ly,
		'mobile':Ext.getCmp("s_mobile").getValue(),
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
	Ext.getCmp("s_personName").setValue();
	Ext.getCmp("s_name").setValue();
	Ext.getCmp("s_ly").setValue();
	Ext.getCmp("s_mobile").setValue();
}

//*************************************************以上方法*****************************************************
