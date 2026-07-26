var winwidth = 350; // 增加或修改窗体宽度
var car_nextPageType ='';
var c_width = '';
var c_height = '';
//Ry
var button_width='60';
var ams = '';	//活动的修改的开始时间回显，在点击修改按钮时，进行重置并重赋值
var ame = '';	//活动的修改的结束时间回显，在点击修改按钮时，进行重置并重赋值
var startDate ='';//页面加载时，默认搜索当前时间
//------------开始----------5、定义数据源，从后台获得target_default表数据，用于活动模块中，给活动分配规则的  《缺省规则》-------------------------
var selectStore_allTarDefault = new Ext.data.Store({
	fields : ['target_default_id', 'target_default_name','rule_type','enable_status','remark'], 
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findAllDefaultTarget.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
	}, [ {
		name : 'target_default_id'
	},{
		name : 'target_default_name'
	}, {
		name : 'rule_type'
	}, {
		name : 'enable_status'
	}, {
		name : 'remark'
	}])
});
//------------开始----------5、定义数据源，从后台获得target_default表数据，用于活动模块中，给活动分配规则的  《缺省规则》-------------------------

//------------开始----------3、定义数据源，从后台获得数据，具体到哪些字段被需要-------------------------
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findActivity.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'activity_id'
	},{
		name : 'activity_name'
	}, {
		name : 'activity_type'
	}, {
		name : 'activity_status'
	}, {
		name : 'start_time'
	}, {
		name : 'end_time'
	}, {
		name : 'active_time'
	}, {
		name : 'create_date'
	},{
		name : 'target_id'
	}])
});
//------------结束----------3、定义数据源，从后台获得数据，具体到哪些字段被需要-------------------------

//3.组件：复选框
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//3.组件：复选框

//---------------开始-------3.页面中心模块展示（带数据的结构展示）：每一个列都展示什么-----------------------
var checkModelForChoice_car = new Ext.grid.ColumnModel([//列名
	//组件1：第一列复选框
//	selectModelForChoice_car, 
	//组件2：序号
	new Ext.grid.RowNumberer(),
	//组件3：具体展示的列
	{
		header : "活动id（隐藏）",
		hidden:true,	
		dataIndex : 'activity_id'
	},
	{
		header : "活动对应的规则的id（隐藏）",
		hidden:true,	
		dataIndex : 'target_id'
	},
	{
		header : "活动名称",
		width : 150,
		dataIndex : 'activity_name'
	}, {
		header : "活动类型",
		width : 150,
		dataIndex : 'activity_type',
		renderer:activity_types_renderer
	},
	{
		header : "开启/关闭",
		width : 150,
		dataIndex : 'activity_status',
		renderer:activity_type_renderer
	},
	{
		header : "开始时间",
		width : 150,
		dataIndex : 'start_time',
		renderer:parseDate
	},
	{
		header : "结束时间",
		width : 150,
		dataIndex : 'end_time',
		renderer:parseDate
	},
	{
		header : "激活时间",
		width : 150,
		dataIndex : 'active_time',
		renderer:parseDate
	},
	{
		header : "创建时间",
		width : 150,
		dataIndex : 'create_date',
		renderer:parseDate
	}
]);
//默认排序
checkModelForChoice_car.defaultSortable = true;
//-------------------结束---3.页面中心模块展示（带数据的结构展示）：每一个列都展示什么-----------------------

//-------------------开始---2、配置页面的中心模块------------------------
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
		new Ext.form.TextField({
				id : "acname",
				width : 120,
				emptyText : '活动名称',
//				//-----------------以下正则------------------
//				regex: /^[\u4e00-\u9fa5]+$/i,
//				regexText : "请输入中文",
//				//-----------------以上正则------------------
		}),
//		new Ext.form.Label({
//				text : '开始时间：',
//		}),	
		new Ext.form.DateField({
			id : "s_starttime",
			name:"startDate",
//			format: 'Y-m-d',
			format: 'Y-m-d H:i:s',
			width : 115,
			emptyText : '开始时间',
//			value: currentTime,// edit by nz 暂时去掉
			value:'',
			editable : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("s_starttime").getValue();
					var nps1 = new Date(nps).getTime();
			
					var npse = Ext.getCmp("e_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					var chashu = (npse1 - nps1) / 86400000;
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
//						var nps3 = new Date(nps2).format("Y-m-d");
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("e_endtime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
			id : "e_endtime",
			name:"endDate",
//			format: 'Y-m-d',
			format: 'Y-m-d H:i:s',
			width : 115,
			emptyText : '结束时间',
			editable : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("s_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("e_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					var chashu = (npse1 - nps1) / 86400000;
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
//						var nps3 = new Date(nps2).format("Y-m-d");
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("s_starttime").setValue(nps3);
					}
				}
			}
		}),
		{
			name :'btn01',
			xtype :'button',
			width :50,
			id :'cpmoviesearch',
			iconCls :'silk-add',
			text :'查询',
			handler : function() {
				searchReload();
			}
		},
		{
			name :'rst01',
			xtype :'button',
			width :50,
			iconCls :'silk-add',
			text :'重置',
			handler : function() {
				var activityName = Ext.getCmp("acname").setValue('');
				var startDate = Ext.util.Format.date(Ext.getCmp("s_starttime").setValue(''),'Y-m-d');
				var endDate = Ext.util.Format.date(Ext.getCmp("e_endtime").setValue(''),'Y-m-d');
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
    bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_car,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg :"没有记录"
	})
});
//…………………………………………………………………………………以下为附加按钮区……………………………………………………………………………………………………………
//修改按钮
var mod_btn=new Ext.Button({
	text : '修改',
	id :'act_modify',
	iconCls :'silk-application-edit',
	width :button_width,
	handler : function(item) {
		modiform.form.reset();
		//加载default_target数据，用于发放对象规则的缺省规则
		selectStore_allTarDefault.load({});
	    var selArray = selectModelForChoice_car.getSelections();
	    
	    if (selArray.length == 1) {
	    	var record = selArray[0];
	    	var activity_status = record.get("activity_status");
	    	
			Ext.Ajax.request({
				url : webPath + 'mgr/promotion_findTargetByActivityId.action',
				params : {'activity_id':selArray[0].get("activity_id")},
				success : function(request,options) {
					//1、先获取对象内的各个属性值
					var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
					var targetName = json.data[0].target_name;
					var ruleType = json.data[0].rule_type;
					var enableStatus = json.data[0].enable_status;
					//2、根据属性，将属性值依次set进去，并将元素对象设置只读
					//模板名
					Ext.getCmp("m_targetName").setValue(targetName);
					//黑白名单回显
					if(ruleType == "1"){
						Ext.getCmp("kk1").setValue(true); 
//							Ext.getCmp('kk2').disable();
					}else{
						Ext.getCmp("kk2").setValue(true); 
					}
					//开启/关闭回显	
					if(activity_status == "1"){
						Ext.getCmp("ee1").setValue(true); 
					}else{
						Ext.getCmp("ee0").setValue(true); 
					}
				}
			});
		    //获取数据原有的《时间》
		    var st = selArray[0].get("start_time").time;
		    var et = selArray[0].get("end_time").time;
			Ext.getCmp("m_starttime").setValue(getMyDate(st));
			Ext.getCmp("m_endtime").setValue(getMyDate(et));
			//将选中得数据，加入到表单中
			Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_car.getSelected());
			modiWindow.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		}
	}
});
//激活按钮
var on_btn=new Ext.Button({
	text : '开启/关闭',
	id:'act_on',
	iconCls :'silk-application-edit',
	width :button_width,
	handler : function(item) {
		if(selectModelForChoice_car.hasSelection()){
			var record = selectModelForChoice_car.getSelections()[0];
			var activity_id = record.get("activity_id");
			var activity_status = record.get("activity_status");
			if(activity_status == 1){
				Ext.Msg.confirm('禁止确认','是否禁用所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/promotion_updateActivityStatusById.action',
							params : {'activity_id':activity_id,"activity_status":activity_status},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								reloadData();
							}
						});
					}
				})
			}else{
				Ext.Msg.confirm('激活确认','是否激活所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/promotion_updateActivityStatusById.action',
							params : {'activity_id':activity_id,"activity_status":activity_status},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								reloadData();
							}
						});
					}
				})
			}
		}else{
			Ext.Msg.alert('警告', '请先选择数据！');
		}
	}
});
//删除按钮
var del_btn=new Ext.Button({
	text : '删除',
	id:'act_del',
	iconCls :'silk-delete',
	width :button_width,
	handler : function(item) {
		if(selectModelForChoice_car.hasSelection()){
			var record = selectModelForChoice_car.getSelections()[0];
			var activity_id = record.get("activity_id");
			Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
				if (button == 'yes') {
					Ext.Ajax.request({
						url : webPath + 'mgr/promotion_delActivityById.action',
						params : {'activity_id':activity_id},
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
//新增按钮
var add_btn=new Ext.Button({	//666
	text : '增加',
	id:'act_add',
	iconCls :'silk-add',
	width :button_width,
	handler : function(item) {
		//加载default_target数据，用于发放对象规则的缺省规则
		selectStore_allTarDefault.load({});
		addform.form.reset();
		 
		Ext.getCmp('a_enable_status').enable();
		Ext.getCmp('a_rule_type').enable();
		 
		addWindow_activity.show();
	}
});

//附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [
		'-',
		add_btn,
		del_btn,
		mod_btn,
		on_btn
	]  
}); 
//…………………………………………………………………………………以上为附加按钮区……………………………………………………………………………………………………………
//----------------------------结束：2、配置页面的中心模块----------

//----------------------------以下是新增-------------------------
//表单——新增
var addform = new Ext.FormPanel(
{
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
			fieldLabel :'活动名称',
			id :'a_activityName',
			name :'activity_name',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox( {
			fieldLabel :'活动类型',
			id :'a_activity_type',
			hiddenName :'activity_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheActivityTypesData(),
			}),
			valueField :'id',
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			selectOnFocus :true,
			width :150,
			allowBlank :false,
			editable :false
		}),
		new Ext.form.DateField({
			fieldLabel :'开始时间',
			id : "ae_starttime",
			name:"startTime",
//			format: 'Y-m-d',
			format: 'Y-m-d H:i:s',
			width : 115,
			emptyText : '开始时间',
			editable : false,
			value: currentTime,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("ae_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("ae_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					var chashu = (npse1 - nps1) / 86400000;
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
//						var nps3 = new Date(nps2).format("Y-m-d");
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("ae_endtime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
			fieldLabel :'结束时间',
			id : "ae_endtime",
			name:"endTime",
//			format: 'Y-m-d',
			format: 'Y-m-d H:i:s',
			width : 115,
			emptyText : '结束时间',
			editable : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("ae_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("ae_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					var chashu = (npse1 - nps1) / 86400000;
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
//						var nps3 = new Date(nps2).format("Y-m-d");
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("ae_starttime").setValue(nps3);
					}
				}
			}
		}),
		//-------------------------------------------以下为测试  给对象分配规则++++++++++++++++++++++++++++++++++
		new Ext.form.ComboBox({
			fieldLabel :'缺省规则',
			id :'a_target_default_id',
			hiddenName :'target_default_id',
			valueField :'target_default_id',
			displayField :'target_default_name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :true,
			editable :false,
			emptyText : '点击选择规则模板',
			store :selectStore_allTarDefault,
			listeners: {
				select : function(combo,record,index) {
//					console.log(record);
					//1、数据回显
//					Ext.getCmp("a_targetName").setValue(combo.lastSelectionText);
					
					//黑白名单
					Ext.getCmp('k1').enable();
					Ext.getCmp('k2').enable();
//					//可用不可用
					Ext.getCmp("e0").enable();
					Ext.getCmp("e1").enable();
					
					//黑白名单回显
					if(record.data.rule_type == 1){
						Ext.getCmp("k1").setValue(true);
						Ext.getCmp('k2').disable();
					}else{
						Ext.getCmp("k2").setValue(true);
						Ext.getCmp('k1').disable();
					}
//					//可用不可用回显
					if(record.data.enable_status == 1){
						Ext.getCmp("e1").setValue(true);
						Ext.getCmp("e0").disable();
					}else{
						Ext.getCmp("e0").setValue(true);
						Ext.getCmp("e1").disable();
					}
//					console.log(combo);
				}
			}
		}),
		new Ext.form.Label({
			id:'tip',
			labelWidth:80,
			hideLabel:true,
			html:'<div aliggn="right"><span style="color:red">*配置缺省规则会将缺省规则下得组织/设备名单同步到新添加得活动下</span></div>'
		}),	
//		{	//促销名称  默认改为活动名称		TODO 1 促销名称  默认改为活动名称，在后台进行添加  接收参数那里
//			fieldLabel :'促销名称',
//			id :'a_targetName',
//			name :'target_name',
//			xtype :'textfield',
//			listeners : {
//				'blur' : function(field){
//					field.setValue(field.getValue().trim());
//				}
//			},
//			allowBlank :false
//		},	//333
		new Ext.form.RadioGroup({
			fieldLabel: '规则类型',
			id:"a_rule_type",
			width: 'auto',
			items: [
				{
					boxLabel: '白名单',
					id:'k2',
					name: 'rule_type',
					inputValue: '2',
					width: 30,
//					width: 'auto',
					checked:true
				},
				{
					boxLabel: '黑名单',
					id:'k1',
					name: 'rule_type',
					inputValue: '1',
					width: 30,
				}, 
			]
		}),
		//使能状态（可用不可用）：单选
		new Ext.form.RadioGroup({
			id:"a_enable_status",
			fieldLabel: '开启状态',
			width: 'auto',
			items: [
				{
					boxLabel: '开启',
					name: 'activity_status',
					id:'e1',
					inputValue: '1',
					width: 30,
					checked:true,
				}, 
				{
					boxLabel: '关闭',
					id:'e0',
					name: 'activity_status',
					inputValue: '0',
					width: 30,
				},
			]
		}),
		//-------------------------------------------以上为测试  给对象分配规则++++++++++++++++++++++++++++++++++
	]
});
//弹窗——新增
var addWindow_activity = new Ext.Window({
	title : '新增活动',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height :290,
	width :365,
	layout:'fit',
	autoShow : true,
	buttons : [{
		text : '保存',
		id : 'rule_save',
		handler : function() {
			//表单验证通过
			if (addform.form.isValid()) {
				addform.form.submit({
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath + 'mgr/promotion_insertActivity.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							Ext.getCmp('ptb').doRefresh();
							addWindow_activity.hide();
							addform.form.reset();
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
		text : '重置',
		handler : function() {
			//黑白名单
			Ext.getCmp('k1').enable();
			Ext.getCmp('k2').enable();
			//可用不可用
			Ext.getCmp("e0").enable();
			Ext.getCmp("e1").enable();
			addform.form.reset();
		}
	},
	{
		text : '取消',
		handler : function() {
			addform.form.reset();
			addWindow_activity.hide();
		}
	}]
});
//将表单内容添加进弹窗中
addWindow_activity.add(addform);
//----------------------------以上是新增----------------------------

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
	height :'auto',
	defaults : {
		anchor :'0',
		width :90
	},
	buttonAlign :'left',
	defaultType :'textfield',
	items : [
		{
			fieldLabel :'活动名称',
			id :'m_activityName',
			name :'activity_name',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
			allowBlank :false
		},
		new Ext.form.ComboBox({
			fieldLabel :'活动类型',
			id :'m_activity_type',
			store :new Ext.data.SimpleStore({
				fields:["id","name"],
				data:getCacheActivityTypesData(),
			}),
			hiddenName :'activity_type',
			valueField :'id',
			displayField :'name',
			mode :'local',
			triggerAction :'all',
			width :150,
			allowBlank :false,
			editable :false
		}),
		new Ext.form.DateField({
			fieldLabel :'开始时间',
			id : "m_starttime",
			name:"startTime",
//			format: 'Y-m-d',
			format: 'Y-m-d H:i:s',
			width : 115,
			editable : false,
			value: currentTime,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("m_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("m_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					var chashu = (npse1 - nps1) / 86400000;
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
//						var nps3 = new Date(nps2).format("Y-m-d");
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("m_endtime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
			fieldLabel :'结束时间',
			id : "m_endtime",
			name:"endTime",
//			format: 'Y-m-d',
			format: 'Y-m-d H:i:s',
			width : 115,
			editable : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("m_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("m_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					var chashu = (npse1 - nps1) / 86400000;
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
//						var nps3 = new Date(nps2).format("Y-m-d");
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("m_starttime").setValue(nps3);
					}
				}
			}
		}),
		{
			fieldLabel :'活动id',
			id :'m_activityId',
			name :'activity_id',
			xtype :'textfield',
			hidden :true,
			hideLabel :true
		},
		
		//-------------------------------------------以下，把设置规则   添加到这个修改中--------------------------------------------
		{
			fieldLabel :'已有的规则id',
			id :'m_targetId',
			name :'target_id',
			xtype :'textfield',
			hidden :true,
			hideLabel :true
		}, 
		{	//默认为活动名称，隐藏不展示
			fieldLabel :'促销名称',
			id :'m_targetName',
			name :'target_name',
			xtype :'textfield',
			hidden :true,
			hideLabel :true
		},
		new Ext.form.RadioGroup({
			fieldLabel: '规则类型',
			id:'m_rule_type',
			width: 'auto',
			items: [
				{
					boxLabel: '白名单',
					id:'kk2',
					name: 'rule_type',
					inputValue: '2',
					width: 30,
					width: 'auto',
					checked:true
				},
				{
					boxLabel: '黑名单',
					id:'kk1',
					name: 'rule_type',
					inputValue: '1',
					width: 30,
				}, 
			]
		}),
		//激活/不激活：单选
		new Ext.form.RadioGroup({
			id:"m_enable_status",
			fieldLabel: '开启状态',
			width: 'auto',
			items: [
				{
					boxLabel: '开启',
					name: 'activity_status',
					id:'ee1',
					inputValue: '1',
					width: 30,
				}, 
				{
					boxLabel: '关闭',
					id:'ee0',
					name: 'activity_status',
					inputValue: '0',
					width: 30,
				},
			]
		}),
		//-------------------------------------------以下，把设置规则   添加到这个修改中--------------------------------------------
	]
});
//弹窗——修改
var modiWindow = new Ext.Window( {
	title :'活动修改',
	modal :true,
	closeAction :'hide',
	autoScroll :true,
	height :252,
	width :365,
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
						url : webPath + 'mgr/promotion_updateActivityById.action',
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

//1、配置整个页面结构
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	//主页面
	var carMgrPanel = new Ext.Panel({
		//指向具体哪个jsp页面
		renderTo : 'promotion_activity',
		width : 'auto',
		height : c_height,
		layout : 'border',
		//页面整体布局
		items : [ 
			{//定义中间部分模块
				region : 'center',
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
//----------------------------以下是方法-------------------------
//刷新方法	
function reloadData(obj){
	var activityName = '' ;
	var startDate = '' ;
	var endDate = '';
	if (obj != null) {
		activityName = obj['activityName'];
		startDate = obj['startDate'];
		endDate = obj['endDate'];
	}
	choiceStore_car.baseParams={
			activityName:activityName,
			startDate:startDate,
			endDate:endDate,
			start:0,
			limit:page_size
	};
	choiceStore_car.load({});
}

function searchReload(){
		var activityName = Ext.getCmp("acname").getValue();
		startDate = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
		var endDate = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
		choiceStore_car.baseParams={
				activityName:activityName,
				startDate:startDate,
				endDate:endDate,
				start:0,
				limit:page_size
		};
		choiceStore_car.load({});
}

//日期转换方法
function getMyDate(str) {
    var oDate = new Date(str),
    oYear = oDate.getFullYear(),
    oMonth = oDate.getMonth()+1,
    oDay = oDate.getDate(),
    oHour = oDate.getHours(),
    oMin = oDate.getMinutes(),
    oSen = oDate.getSeconds(),
    oTime = oYear +'-'+ addZero(oMonth) +'-'+ addZero(oDay) ;
//    oTime = oYear +'-'+ addZero(oMonth) +'-'+ addZero(oDay) +' '+ addZero(oHour) +':'+addZero(oMin) +':'+addZero(oSen);
    return oTime;
}
//补零操作
function addZero(num){
    if(parseInt(num) < 10){
        num = '0'+num;
    }
    return num;
} 

//按钮权限
function initButton(){
	var act_add = Ext.getCmp("act_add");
	var act_del = Ext.getCmp("act_del");
	var act_modify = Ext.getCmp("act_modify");
	var act_on = Ext.getCmp("act_on");
	
	if(act_add){act_add.hide();};
	if(act_del){act_del.hide();};
	if(act_modify){act_modify.hide();};
	if(act_on){act_on.hide();};
}
//检测所具有权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=promotion_activity.jsp',
		  success : function(response, options) {
	          var btnresponseArray = Ext.util.JSON.decode(response.responseText);
	          var btnjsondata = btnresponseArray.data;
	          var btnlength =  btnjsondata.length;
//	          console.log(btnjsondata);
	          if(btnlength >0){
	        	  for (var j = 0;j < btnlength ;j++) {
	        		  var btn = btnjsondata[j];
//	        		  console.log(btn);
	        		  var btnUrl = btn.resourceurl;
	        		  if(!btnUrl){
	        			  continue;
	        		  };
	        		  var btn_ext =  Ext.getCmp(btnUrl);
//	        		  console.log(btn_ext);
	        		  if(btn_ext){
		        			 btn_ext.show();
		        		  }
	        	  }
	          }
	      }
	}); 
}
