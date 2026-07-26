var winwidth = 350; // 增加或修改窗体宽度
var car_nextPageType ='';
var c_width = '';
var c_height = '';

var button_width='60';
 
//3、定义数据源，从后台获得数据，具体到哪些字段被需要
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath+'plat/platXTBM_getDicList.action',
//		url : webPath+'plat/platDictionary_getDicList.action',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		}, 
		[ {
			name : 'xtbm_id'
		},{
			name : 'sign'
		}, {
			name : 'name'
		},{
			name : 'group_id'
		}, {
			name : 'order_no'
		}, {
			name : 'isvalid'
		}, {
			name : 'pid'
		},{
			name : 'remark'
		}]
	)
});
//3.组件：复选框
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//3.页面中心模块展示（带数据的结构展示）：每一个列都展示什么
var checkModelForChoice_car = new Ext.grid.ColumnModel([//列名
	//组件1：第一列复选框
//	selectModelForChoice_car, 
	//组件2：序号
	new Ext.grid.RowNumberer(),
	//组件3：具体展示的列	
	{
		header : "类型",
		width : 150,
		dataIndex : 'group_id'
	},{
		header : "类型选项",
		width : 150,
		hidden:true,
		dataIndex : 'xtbm_id'
	},{
		header : "上级pid",
		width : 150,
		hidden:true,
		dataIndex : 'pid'
	},{
		header : "名称",
		width : 150,
		dataIndex : 'name'
	},{
		header : "标识",
		width : 100,
		hidden:true,
		dataIndex : 'sign'
	}, {
		header : "排序",
		width : 100,
		dataIndex : 'order_no'
	},{
		header : "状态",
		width : 100,
		renderer:function(value){
			if(value == 0){
				return '不可用';
			}else{
				return '可用';
			};
			return value;
		},
		dataIndex : 'isvalid'
	},{
		header : "备注",
		width : 340,
		dataIndex : 'remark'
	}
]);
checkModelForChoice_car.defaultSortable = true;
//2、配置：页面的中心模块
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,//复选框
	cm : checkModelForChoice_car,//多少列
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	//定义数据源
	store : choiceStore_car,
	tbar : [
		new Ext.form.TextField({ 
			id : "s_group_id",
			width : 150,
			emptyText : '类型',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		}),'-',
		new Ext.form.TextField({ 
			id : "s_name",
			width : 150,
			emptyText : '名称',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		}),
//		'-',
//		new Ext.form.ComboBox({
//			id : 's_isvalid',
//			lazyInit :true,
//			store : new Ext.data.SimpleStore({
//				fields : [ 'id', 'name' ],
//				data : [['1','可用'],['0','不可用']]
//			}),
//			editable : false,
//			labelWidth : 80,
//			fieldLabel : '状态',
//			width : 100,
//			displayField : "name",
//			valueField : "id",
//			mode : "local",
//			emptyText : "状态",
//			triggerAction : "all",
//		}),
		{
			text : '查询',
			id:'search_btn',
			iconCls :'silk-add',
			handler : function() {
				voltage_nextPageType = 'search';
				reloadData();
			}
		},'-',
		{
			text : '重置',
			iconCls :'silk-add',
			handler : function() {
				resetForm();
			}
		},
	],
	//附加按钮区
	listeners: {  
        'render': function () {  
        	tbar_btn.render(this.tbar);   
        }  
    },
	//定义底部按钮区
//    bbar :new Ext.PagingToolbar({
//		id :'ptb',
//		pageSize : page_size,
//		store :choiceStore_car,
//		displayInfo :true,
//		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
//		emptyMsg :"没有记录"
//	})
});


//新增
var add_b_btn=new Ext.Button({		
	text : '新增',
	id:'scene_b_add',
	type :'button',
	iconCls :'silk-add',
	width :button_width,
	handler : function() {
		b_addform.form.reset();
		b_addWindow.show();
	}
});
//修改按钮	
var mod_btn=new Ext.Button({		
	text :'修改',
	id :'scene_modify',
	width :button_width,
	type :'button',
	iconCls :'silk-application-edit',
	handler : function(item) {
		modiform.form.reset();
	    var selArray = selectModelForChoice_car.getSelections();
		if (selArray.length == 1) {
			var record=selectModelForChoice_car.getSelections()[0];
			Ext.getCmp("m_groupId").setValue(record.data.group_id);
			Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_car.getSelected());
			modiWindow.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		}
	}
});
//删除按钮	
var del_btn = new Ext.Button({		
	text : '删除',
	id:'scene_del',
	iconCls :'silk-delete',
	width :button_width,
	handler : function() {
		if(selectModelForChoice_car.hasSelection()){
			//直接获得选中的复选框
			var record = selectModelForChoice_car.getSelections()[0];
			var xtbm_id = record.get("xtbm_id");
			var id = record.get("sign");
			var pid = record.get("pid");
			Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
				if (button == 'yes') {
					Ext.Ajax.request({//ajax请求后台
						url : webPath+'plat/platXTBM_delPlatDic.action',
						params : {'xtbm_id':xtbm_id,'id':id,'pid':pid},
						success : function(request,options) {
							var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
							Ext.Msg.alert('提示',json.msg);
							reloadData();
						}
					});
				}
			})
		}else{
			Ext.Msg.alert('警告', '请先选择数据！');
		}
	}
});
//附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [add_b_btn,mod_btn,del_btn]  
});
//1、配置整个页面结构
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var carMgrPanel = new Ext.Panel({
		renderTo : 'dictionary',
		width : 'auto',
		height : c_height,
		layout : 'border',
		//页面整体布局
		items : [{
			region : 'center',
			xtype :  'container',
			layout : 'fit',
			height : c_height,
			items : [ choiceTable_car  ]
	     }]
	});
	reloadData();
//	initButton();
//	checkResource();
});


//----------------------------以下新增-------------------------
//表单——新增
var b_addform = new Ext.FormPanel({
	id : 'b_add_form',
	frame:true,
	width:'auto',
	height:'auto',
	border:false,
	defaultType :'textfield',
	defaults : {
		anchor :'0',
		width :90
	},
	items : [
		{
			fieldLabel :'类型',
			id :'a_group_id',
			name :'group_id',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		{
			fieldLabel :'ID',
			id :'a_id',
			name :'id',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		{
			fieldLabel :'名称',
			id :'ab_name',
			name :'name',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.NumberField({  
   			fieldLabel:'排序',  
			id:"ab_orderNo",
			name:"order_no",
			allowBlank : false,
			width:90,
			labelWidth:80,
		}),
		new Ext.form.RadioGroup({
			fieldLabel: '状态',
			id:"ab_isvalid",
			name:"isvalid",
			width: 'auto',
			items: [
				{
					boxLabel: '可用',
					name: 'isvalid',
					inputValue: '1',
					width: 30,
					checked:true,
				},{
					boxLabel: '不可用',
					name: 'isvalid',
					inputValue: '0',
					width: 30,
				},
			]
		}),new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'ab_remark',
			name :"remark",
			labelSeparator :":",
			regex: /^.{0,150}$/,
			regexText : '不能大于150个字符',
		})
	]
});
//弹窗——新增
var b_addWindow = new Ext.Window({
	title : '新增',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 250,
	width : 460,
	layout:'fit',
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'ab_save',
		handler : function() {
		//表单数据验证
		if (b_addform.form.isValid()) {
			b_addform.form.submit({
				waitTitle :'提示',
				waitMsg :'正在提交数据，请稍候...',
				method :'POST',
				url : webPath+'plat/platXTBM_saveDic.action',
				success : function(form, action) {
					var flag = action.result.msg;
					Ext.Msg.alert('提示', flag, function() {
//						Ext.getCmp('ptb').doRefresh();
						b_addWindow.hide();
						b_addform.form.reset();
					});
					choiceStore_car.reload();
				},
				failure : function(form, action) {
					var flag = action.result.msg;
					Ext.Msg.alert('提示', flag);
				}
			});
		}}
	},{
		text : '重置',
		handler : function() {
			b_addform.form.reset();
		}
	},{
		text : '取消',
		handler : function() {
			b_addform.form.reset();
			b_addWindow.hide();
		}
	}]
});
//将表单内容添加进弹窗中
b_addWindow.add(b_addform);
//----------------------------以上新增----------------------------

//----------------------------以下修改-------------------------
//表单——修改
var modiform = new Ext.FormPanel({
	id :'modi_form',
	formid :'modiform',
	labelWidth :100,
	method :'POST',
	labelAlign :'left',
	frame :true,
	bodyStyle :'padding: 5px 5px 0',
	width :'auto',
	height:'auto',
	defaults : {
		anchor :'0',
		width :90
	},
	buttonAlign :'left',
	defaultType :'textfield',
	items : [
		{
			name :'xtbm_id',
			hidden:true
		},
		{
			fieldLabel :'类型',
			id :'m_groupId',
			disabled:true,
		},
		{
			fieldLabel :'名称',
			id :'m_name',
			name :'name',
			allowBlank :false
		},
		new Ext.form.NumberField({  
   			fieldLabel:'排序',  
			id:"m_orderNo",
			name:"order_no",
			allowBlank : false,
			width:90,
			labelWidth:80,
		}),
		new Ext.form.RadioGroup({
			fieldLabel: '状态',
			id:"m_isvalid",
			name:"isvalid",
			width: 'auto',
			items: [
				{
					boxLabel: '可用',
					name:"isvalid",
					inputValue: '1',
					width: 30,
				},{
					boxLabel: '不可用',
					name:"isvalid",
					inputValue: '0',
					width: 30,
				},
			]
		}),
		{
			name :'sign',
			hidden:true
		},
		new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'m_remark',
			name :"remark",
			labelSeparator :":",
			regex: /^.{0,150}$/,
			regexText : '不能大于150个字符',
		}),
		{
			name :'group_id',
			hidden:true
		},
	]
});
//弹窗——修改弹窗
var modiWindow = new Ext.Window( {
	title :'修改',
	modal :true,
	closeAction :'hide',
	autoScroll :true,
	height : 281,
	width : 460,
	autoShow :true,
	buttons : [ 
		{
			text :'保存',
			handler : function() {
				//表单验证通过
				if (modiform.form.isValid()) {
					// 提交form
					modiform.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'plat/platXTBM_upPlatDic.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
//								Ext.getCmp('ptb').doRefresh();
								modiWindow.hide();
								modiform.form.reset();
							});
							choiceStore_car.reload();
						},
						failure : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag);
						}
					});
				}
			}
		}, 
		{
			text :'取消',
			handler : function() {
				modiform.form.reset();
				modiWindow.hide();
			}
		}
	]
});
//将修改表单，存入修改弹窗中
modiWindow.add(modiform);
//----------------------------以上是修改表单--------------------------

//----------------------------以下是方法-------------------------
function reloadData(){
	var s_group_id = Ext.getCmp("s_group_id").getValue();
	var s_name = Ext.getCmp("s_name").getValue();
//	var s_isvalid = Ext.getCmp("s_isvalid").getValue();
	
	choiceStore_car.baseParams={
		"s_group_id":s_group_id,
		"s_name":s_name
//		"s_isvalid":s_isvalid,
//		start:0,
//		limit:page_size
	};
//	choiceStore_car.load({});
	limitQuery('search_btn',choiceStore_car);
}
//刷新方法
function resetForm(){
	Ext.getCmp("s_group_id").setValue();
	Ext.getCmp("s_name").setValue();
//	Ext.getCmp("s_isvalid").setValue();
}
////按钮权限
//function initButton(){
//	var scene_s_add = Ext.getCmp("scene_s_add");
//	var scene_del = Ext.getCmp("scene_del");
//	var scene_modify = Ext.getCmp("scene_modify");
//	
//	if(scene_s_add){scene_s_add.hide();};
//	if(scene_del){scene_del.hide();};
//	if(scene_modify){scene_modify.hide();};
//}
////判断权限
//function checkResource(){
//	Ext.Ajax.request({
//		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=scene.jsp',
//		success : function(response, options) {
//			var btnresponseArray = Ext.util.JSON.decode(response.responseText);
//			var btnjsondata = btnresponseArray.data;
//	        var btnlength =  btnjsondata.length;
//	        if(btnlength >0){
//	        	for (var j = 0;j < btnlength ;j++) {
//	        		var btn = btnjsondata[j];
//	        		var btnUrl = btn.resourceurl;
//	        		if(!btnUrl){
//	        			continue;
//	        		};
//	        		var btn_ext =  Ext.getCmp(btnUrl);
//	        		if(btn_ext){
//	        			btn_ext.show();
//	        		}
//	        	}
//	        }
//		}
//	});
//}