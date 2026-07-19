var winwidth = 350; // 增加或修改窗体宽度
var car_nextPageType ='';
var c_width = '';
var c_height = '';

var page_size='25';
var button_width='60';

//3、定义数据源，从后台获得数据，具体到哪些字段被需要
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findPromotionRule.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'rule_id'
	},{
		name : 'rule_name'
	}, {
		name : 'grant_type'
	}, {
		name : 'rule_type'
	}, {
		name : 'rule_class'
	}])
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
		header : "规则id（隐藏）",
		hidden:true,	
		dataIndex : 'rule_id'
	},{
		header : "规则名称",
		width : 130,
		dataIndex : 'rule_name'
	}, {
		header : "发放类型",
		width : 150,
		dataIndex : 'grant_type',
		renderer:grant_type_renderer
	},{
		header : "规则类型",
		width : 200,
		dataIndex : 'rule_type',
		renderer:rule_type_renderer
	},{
		header : "规则类",
		width : 340,
		dataIndex : 'rule_class'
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
	//定义顶部按钮区
	tbar : [
		{
			text : '新增',
			id:'rule_add',
			type :'button',
			iconCls :'silk-add',
			width :button_width,
			handler : function() {
				addform.form.reset();
				addWindow_rule.show();
			}
		 },{
			text : '删除',
			id:'rule_del',
			iconCls :'silk-delete',
			width :button_width,
			handler : function() {
				if(selectModelForChoice_car.hasSelection()){
					//直接获得选中的复选框
					var record = selectModelForChoice_car.getSelections()[0];
					var rule_id = record.get("rule_id");
					Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
						if (button == 'yes') {
							Ext.Ajax.request({//ajax请求后台
								url : webPath + 'mgr/promotion_deletePromotionRule.action',
								params : {'rule_id':rule_id},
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
		},{
			width :button_width,
			type :'button',
			iconCls :'silk-application-edit',
			text :'修改',
			id :'rule_modify',
			handler : function(item) {
				modiform.form.reset();
			    var selArray = selectModelForChoice_car.getSelections();
				if (selArray.length == 1) {
					var record=selectModelForChoice_car.getSelections()[0];
					var kk = record.get("rule_id");
					Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_car.getSelected());
					modiWindow.show();
				} else {
					Ext.Msg.alert('警告', '请选择1条数据！');
				}
			}
		},
	],
	//定义底部按钮区
    bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_car,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg :"没有记录"
	})
});
//1、配置整个页面结构
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	var carMgrPanel = new Ext.Panel({
		//指向具体哪个jsp页面
		renderTo : 'promotion_rule',
		width : 'auto',
		height : c_height,
		layout : 'border',
		//页面整体布局
		items : [ 
		     {
				region : 'center',//定义中间部分模块
				xtype :  'container',
				layout : 'fit',
				height : c_height,
				//指向具体模块，进行配置
				items : [ choiceTable_car  ]
		     }
		     ]
	});
	reloadData();
	initButton();
	checkResource();
});
//----------------------------以下是新增-------------------------
//表单——新增
var addform = new Ext.FormPanel({
	id : 'add_form',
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
			xtype :'textfield',
			hidden :true,
		}, {
			fieldLabel :'规则名称',
			id :'rulename',
			name :'rule_name',
			regex: /^[\u4e00-\u9fa5]+$/i,
			regexText : "请输入中文",
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			fieldLabel :'规则类型',
			id :'a_rule_type',
			hiddenName :'rule_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheRuleTypeData(),
			}),
			valueField :'id',	
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			selectOnFocus :true,
			width :40,
			allowBlank :false,
			editable :false
		}),
		new Ext.form.ComboBox( {
			id :'a_grant_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheGrantTypeData(),
			}),
			fieldLabel :'发放类型',
			hiddenName :'grant_type',
			valueField :'id',
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			width :50,
			allowBlank :false,
			editable :false
		}),{
			fieldLabel :'发放类',
			id :'ruleclass',
			name :'rule_class',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		}
	]
});
//弹窗——新增
var addWindow_rule = new Ext.Window({
	title : '新增发放规则',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 195,
	width : 460,
	layout:'fit',
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'rule_save',
		handler : function() {
		//表单数据验证
		if (addform.form.isValid()) {
			addform.form.submit({
				waitTitle :'提示',
				waitMsg :'正在提交数据，请稍候...',
				method :'POST',
				url : webPath + 'mgr/promotion_insertPromotionRule.action',
				success : function(form, action) {
					var flag = action.result.msg;
					Ext.Msg.alert('提示', flag, function() {
						Ext.getCmp('ptb').doRefresh();
						addWindow_rule.hide();
						addform.form.reset();
					});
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
			addform.form.reset();
		}
	},{
		text : '取消',
		handler : function() {
			addform.form.reset();
			addWindow_rule.hide();
		}
	}]
});
//将表单内容添加进弹窗中
addWindow_rule.add(addform);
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
			fieldLabel :'规则id',
			id :'m_rule_id',
			name :'rule_id',
			xtype :'textfield',
			hidden :true,
			hideLabel :true
		}, {
			fieldLabel :'规则名称',
			id :'m_rulename',
			name :'rule_name',
			regex: /^[\u4e00-\u9fa5]+$/i,
			regexText : "请输入中文",
			listeners : {
				'blur' : function(field){field.setValue(field.getValue().trim());}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			id :'m_rule_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheRuleTypeData(),
			}),
			fieldLabel :'规则类型',
			hiddenName :'rule_type',
			valueField :'id',	
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			selectOnFocus :true,
			width :40,
			allowBlank :false,
			editable :false
		}),
		new Ext.form.ComboBox( {
			id :'m_grant_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheGrantTypeData(),
			}),
			fieldLabel :'发放类型',
			hiddenName :'grant_type',
			valueField :'id',
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :false,
			editable :false
		}),{
			fieldLabel :'发放类',
			id :'m_ruleclass',
			name :'rule_class',
			listeners : {
				'blur' : function(field){field.setValue(field.getValue().trim());}
			},
			allowBlank :false
		}
	]
});
//弹窗——修改弹窗
var modiWindow = new Ext.Window( {
	title :'修改发放规则',
	modal :true,
	closeAction :'hide',
	autoScroll :true,
	height : 195,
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
						url : webPath + 'mgr/promotion_updatePromtionRuleById.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								Ext.getCmp('ptb').doRefresh();
								modiWindow.hide();
								modiform.form.reset();
							});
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
//刷新方法
function reloadData(){
	choiceStore_car.baseParams={
		start:0,
		limit:page_size
	};
	choiceStore_car.load({});
}

//按钮权限
function initButton(){
	var rule_add = Ext.getCmp("rule_add");
	var rule_del = Ext.getCmp("rule_del");
	var rule_modify = Ext.getCmp("rule_modify");
	
	if(rule_add){rule_add.hide();};
	if(rule_del){rule_del.hide();};
	if(rule_modify){rule_modify.hide();};
}
//判断权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=promotion_rule.jsp',
		success : function(response, options) {
			var btnresponseArray = Ext.util.JSON.decode(response.responseText);
			var btnjsondata = btnresponseArray.data;
	        var btnlength =  btnjsondata.length;
//	        console.log(btnjsondata);
	        if(btnlength >0){
	        	for (var j = 0;j < btnlength ;j++) {
	        		var btn = btnjsondata[j];
//	        		console.log(btn);
	        		var btnUrl = btn.resourceurl;
	        		if(!btnUrl){
	        			continue;
	        		};
	        		var btn_ext =  Ext.getCmp(btnUrl);
//	        		console.log(btn_ext);
	        		if(btn_ext){
	        			 btn_ext.show();
	        		  }
	        	}
	        }
		}
	});
}