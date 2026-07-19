var winwidth = 450; // 增加或修改窗体宽度
var activity_id = '';
var activity_name = '';
var c_width = '';
var c_height = '';

var addName = '';

var button_width = 150;
var page_size ='99';

//**************所有规则数据***************
var rule_store = new Ext.data.Store({ 
	fields : ['rule_id', 'rule_name'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/promotion_findPromotionRule.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['rule_id','rule_name'])
});
rule_store.load({
	params : {start :0,limit :page_size}
}); 

//**************布局中间：开始***************
//布局中间：列表数据源
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findActivityRuleById.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'activity_rule_id'
	},{
		name : 'discount_name'
	}, {
		name : 'activity_id'
	}, {
		name : 'discount_type'
	}, {
		name : 'discount_num'
	}, {
		name : 'rule_id'
	}, {
		name : 'valid_duration'
	}, {
		name : 'create_by'
	}, {
		name : 'create_date'
	}, {
		name : 'remark'
	}, {
		name : 'rule_name'
	}, {
		name : 'realName'
	},{
		name : 'imgUrl'
	}])
});

//多选框
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//布局中间：展示结构
var checkModelForChoice_car = new Ext.grid.ColumnModel([
	selectModelForChoice_car, 
	{ 
		header : "优惠券id（隐藏）",
		width : 50,
		hidden:true,
		dataIndex : 'activity_rule_id'
	},{
		header : "优惠券名称",
		width : 130,
		dataIndex : 'discount_name'
	},  {
		header : "活动列表(隐藏)",
		width : 130,
		hidden:true,
		dataIndex : 'activity_id'
	}, {
		header : "折扣类型",
		width : 130,
		dataIndex : 'discount_type',
		renderer:discount_type_renderer
	},{
		header : "金额/比例",
		width : 130,
		dataIndex : 'discount_num',
	}, {
		header : "发放规则id(隐藏)",
		width : 130,
		dataIndex : 'rule_id',
		hidden:true
	},
	{
		header : "发放规则",
		width : 130,
		dataIndex : 'rule_name',
	},
	{
		header : "有效时长（天）",
		width : 130,
		dataIndex : 'valid_duration',
	},
	{
		header : "图片地址",
		width : 130,
		dataIndex : 'imgUrl',
	},
	{
		header : "创建人id(隐藏)",
		width : 130,
		dataIndex : 'create_by',
		hidden:true
	},
	{
		header : "创建人",
		width : 130,
		dataIndex : 'realName',
	},
	{
		header : "创建时间",
		width : 160,
		dataIndex : 'create_date',
		renderer: function(val) {
			if(val){
				 return new Date(val.time).format("Y-m-d H:i:s");
			}
		   return '';
		},
	},
	{
		header : "备注",
		width : 160,
		dataIndex : 'remark',
	},
]);

//布局中间：框架
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm:selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	store : choiceStore_car,
	tbar : [
		{
		xtype: 'buttongroup',  
        columns: 19,   
        floatable:true,  
        defaults: {  
            scale: 'small'  
        }, 
        items:[
        	{
    			text : '新增',
    			id:'acRule_add',
    			type :'button',
    			iconCls :'silk-add',
    			handler : function() {
    				addform.form.reset();
    				if(activity_id == ''){
    					Ext.MessageBox.alert("提示","请先选择一项活动.");
    				}else{
						Ext.getCmp("a_activity_id").setValue(activity_id);
        				addWindow.show();
    				}
    			}
    		 },
    		 {
 				text : '删除',
 				id:'acRule_del',
 				iconCls :'silk-delete',
 				handler : function() {
 					if(selectModelForChoice_car.hasSelection()){
 						var record = selectModelForChoice_car.getSelections()[0];
 						activity_rule_id = record.get("activity_rule_id");
 						Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
 							if (button == 'yes') {
 								Ext.Ajax.request({
 									url : webPath + 'mgr/promotion_removeActivityRule.action',
 									params : {'activity_rule_id':activity_rule_id},
 									success : function(request,options) {
 										var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
 										Ext.Msg.alert('提示',json.msg,function(){
 											//重新加载页面
     										choiceStore_car.baseParams={
 	    										activityId : activity_id,
 	    										start : 0,
 	    										limit : page_size
 	    									};
     										choiceStore_car.load({});
 										});
 									}
 								});
 							}
 						})
 					}else{
 						Ext.Msg.alert('警告', '请先选择数据！');
 					}
 				}
 			},
    		 {
    				text :'修改',
    				id :'acRule_modify',
    				type :'button',
    				iconCls :'silk-application-edit',
    				handler : function() {
    					modiform.form.reset();
    				    var selArray = selectModelForChoice_car.getSelections();
    					
    					if (selArray.length == 1) {
    						//将选中得数据，加入到表单中
    						Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_car.getSelected());
    						modiWindow.show();
    					} else {
    						Ext.Msg.alert('警告', '请选择1条数据！');
    					}
    				}
    			},
            ]
		}],
    bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_car,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg :"没有记录"
	})
});


//**************布局中间：结束***************

//==============布局左侧：开始===============
//布局左侧：活动数据源
var choiceStore_ac = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findAllActivity.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ {
		name : 'activity_id'
	},{
		name : 'activity_name'
	}])
});
choiceStore_ac.load({});

//布局左侧：展示结构
var checkModelForChoice_ac = new Ext.grid.ColumnModel([
	//序号
	new Ext.grid.RowNumberer(),
	{
		header : "活动id",	
		width : 150,
		hidden : true,
		dataIndex : 'activity_id'
	},
	{
	   	header : "活动名称",
	   	width : 420,
	   	dataIndex : 'activity_name'
	}
]);
//布局左侧：框架
var choiceTable_ac = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_ac,
	autoSrcoll : true,
	viewConfig : {
		forceFit : true
	},
	store : choiceStore_ac,
	tbar : [
		'-',
		new Ext.form.TextField({
			id : "s_activity_name",
			width : 140,
			emptyText : '活动名称'
		}),
		'-',
		{  
			icon :  webPath + 'img/icon/search_icon.jpg',
			tooltip: '查找',  
			handler : function() {  
				choiceStore_ac.baseParams={
						activity_name : Ext.getCmp("s_activity_name").getValue()
				};
				choiceStore_ac.load({});
			}  
		},
		{  
			icon :  webPath + 'img/icon/reload.png',
			tooltip: '重置',  
			handler : function() {  
				Ext.getCmp("s_activity_name").setValue("")
				choiceStore_ac.baseParams={
						activity_name : Ext.getCmp("s_activity_name").getValue()
				};
				choiceStore_ac.load({});
			}  
		}]
});
//布局左侧：数据的点击事件
choiceTable_ac.addListener("rowclick", function(row, rowIndex, e) {
	var selArray = 	choiceTable_ac.getSelectionModel().getSelections();
	var rowcnt = selArray.length; 
	//获得选中的那条活动>>活动名+活动id
	addName = selArray[0].get('activity_name');
	activity_id = selArray[0].get('activity_id');
	//活动id用于<增加表单>
	//..
	//活动名称用于<点击增加时提示是哪个活动>
	//..
	if(rowcnt == 1){
		//跳往：布局中间
		choiceStore_car.baseParams={
			activityId : activity_id,
			start : 0,
			limit : page_size
		};
		choiceStore_car.load({});
	}
});
//=================布局左侧：结束====================


//调度者
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();	
	var carMgrPanel = new Ext.Panel({
		renderTo : 'promotion_activity_rule',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ 
			{region : 'west',
				collapsed : false,
				collapsible : true,
				split:true,
				width : 220,
				layout : 'fit',
				items : [choiceTable_ac]
			}, 
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ,
		]
	});
	initButton();
	checkResource();
});


//----------------------------以下是新增-------------------------
//表单——新增
var addform = new Ext.FormPanel({
	id : 'addForm',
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
			fieldLabel :'优惠券名称',
			id :'a_discountName',
			name :'discount_name',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			fieldLabel :'折扣类型',
			id :'a_discountType',
			hiddenName :'discount_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheDiscountTypeData(),
			}),
			valueField :'id',
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :false,
			editable :false
		}),
		{
			fieldLabel :'金额/比例',
			id :'a_discountNum',
			name :'discount_num',
			regex: /^\d+(\.{0,1}\d+){0,1}$/i,
			regexText : "请输入非负数",
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			fieldLabel :'发放规则',
			id :'a_ruleId',
			hiddenName :'rule_id',
			store :rule_store,
			valueField :'rule_id',
			displayField :'rule_name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :false,
			editable :false
		}),
		{
			fieldLabel :'有效时长(天)',
			id :'a_validDuration',
			name :'valid_duration',
			regex:/^[-+]?[\d]+$/,
			regexText:'请输入正确的整数天',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		{
			fieldLabel :'图片地址',
			id :'a_imgUrl',
			name :'imgUrl',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'a_remark',
			name :"remark",
			labelSeparator :":"
		}),
		{
//			fieldLabel :'活动id',
			id :'a_activity_id',
			name :'activity_id',
			hidden:true,
			allowBlank :false
		},
	]
});
//弹窗——新增
var addWindow = new Ext.Window({
	title : '新增优惠券',
	modal : true,
	closeAction : 'hide',
	autoScroll :true,
	height : 340,
	width : winwidth,
	layout:'fit',
	autoShow : true,
	buttons : [{
		text : '保存',
		id : 'addAcRule',
		handler : function() {
			//表单验证通过
			if (addform.form.isValid()) {
				
				var discount_name = Ext.getCmp("a_discountName").getValue();
				var discount_type = Ext.getCmp("a_discountType").getValue();
				var discount_num  = Ext.getCmp("a_discountNum").getValue();
				var rule_id       = Ext.getCmp("a_ruleId").getValue();
				var remark        = Ext.getCmp("a_remark").getValue();
				var valid_duration = Ext.getCmp("a_validDuration").getValue();
				
				addform.form.submit({
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath + 'mgr/promotion_addActivityRule.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							Ext.getCmp('ptb').doRefresh();
							addWindow.hide();
							addform.form.reset();
							//重新加载页面
							choiceStore_car.baseParams={
								activityId : activity_id,
								start : 0,
								limit : page_size
							};
							choiceStore_car.load({});
						});
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}
				});
//下面这种也行				
//				Ext.Ajax.request({
//					url : webPath + 'mgr/promotion_addActivityRule.action',
//					params : {'activity_id':activity_id,discount_name,discount_type,discount_num,rule_id,remark,valid_duration},
//					success : function(form, action) {
//						var json = Ext.util.JSON.decode(form.responseText);//取出数据中的json数据
//						
//						var flag = json.msg;
//						Ext.Msg.alert('提示', flag, function() {
//							Ext.getCmp('ptb').doRefresh();
//							addWindow.hide();
//							addform.form.reset();
//							//重新加载页面
//							choiceStore_car.baseParams={
//									activityId : activity_id,
//									start : 0,
//									limit : page_size
//								};
//							choiceStore_car.load({});
//						});
//					},
//					failure : function(form, action) {
//						var flag = action.result.msg;
//						Ext.Msg.alert('提示', flag);
//					}
//				});
			}
		}
	},
	{
		text : '重置',
		handler : function() {
			addform.form.reset();
		}
	},
	{
		text : '取消',
		handler : function() {
			addform.form.reset();
			addWindow.hide();
		}
	}]
});
//将表单内容添加进弹窗中
addWindow.add(addform);
//----------------------------以上是新增-------------------------

//----------------------------以下是修改-------------------------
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
	defaults : {
		anchor :'0',
		width :90
	},
	buttonAlign :'left',
	defaultType :'textfield',
	items : [
		{
			fieldLabel :'优惠券名称',
			id :'m_discountName',
			name :'discount_name',
//			regex: /^[\u4e00-\u9fa5]+$/i,
//			regexText : "请输入中文",
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			fieldLabel :'折扣类型',
			id :'m_discountType',
			hiddenName :'discount_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheDiscountTypeData(),
			}),
			valueField :'id',
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :false,
			editable :false
		}),
		{
			fieldLabel :'折扣数量',
			id :'m_discountNum',
			name :'discount_num',
			regex: /^\d+(\.{0,1}\d+){0,1}$/i,
			regexText : "请输入非负数",
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			fieldLabel :'发放规则',
			id :'m_ruleId',
			hiddenName :'rule_id',
			store :rule_store,
			valueField :'rule_id',
			displayField :'rule_name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :false,
			editable :false
		}),
		{
			fieldLabel :'有效时长',
			id :'m_validDuration',
			name :'valid_duration',
			regex:/^[-+]?[\d]+$/,
			regexText:'请输入正确的整数',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		{
			fieldLabel :'图片地址',
			id :'m_imgUrl',
			name :'imgUrl',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :true
		},
		new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'m_remark',
			name :"remark",
			labelSeparator :":"
		}),
		{
//			fieldLabel :'活动id',
			id :'m_activity_id',
			name :'activity_id',
			hidden:true,
			allowBlank :false
		},
		{
//			fieldLabel :'优惠券id',
			id :'m_activity_rule_id',
			name :'activity_rule_id',
			hidden:true,
			allowBlank :false
		}
	]
});
//弹窗——修改
var modiWindow = new Ext.Window( {
	title :'优惠券修改',
	modal :true,
	closeAction :'hide',
	autoScroll :true,
	height :340,
	width :winwidth,
	autoShow :true,
	buttons : [ 
		{
			text :'保存',
			handler : function() {
				// 表单验证通过
				if (modiform.form.isValid()) {
					// 提交form
					modiform.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/promotion_updateActivityRule.action',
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
//----------------------------以上是修改--------------------------


//按钮权限
function initButton(){
	var acRule_add = Ext.getCmp("acRule_add");
	var acRule_del = Ext.getCmp("acRule_del");
	var acRule_modify = Ext.getCmp("acRule_modify");
	
	if(acRule_add){acRule_add.hide();};
	if(acRule_del){acRule_del.hide();};
	if(acRule_modify){acRule_modify.hide();};
}
//判断权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=promotion_activity_rule.jsp',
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