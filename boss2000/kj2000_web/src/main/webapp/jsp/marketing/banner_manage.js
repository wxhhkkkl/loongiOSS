//var  viewSizeObj = Ext.getBody().getViewSize();
//var  c_width = viewSizeObj.width;
//var  c_height = viewSizeObj.height;
var c_width = '';
var c_height = '';
var  voltage_nextPageType = '';

var button_width='60';
var l_company_id = '';		//左侧树选中的公司id
var l_company_name = '';	//左侧树选中的公司name

var m_companyId = '';		//修改时选中数据的id
var m_companyName = '';		//修改时选中数据的名称

var arrNeId = [];

var m_str=[];		//修改时：下拉复选框，页面显示的值
var m_strvalue=[];	//修改时：下拉复选框，传入后台的值

var selected_NeId = [];	//临时id数组
var selected_NeNo = [];	//临时no数组
var temp = []; 			//获取已经选中得设备id	
var temp1 = []; 		//获取已经选中得设备名字

//**************根据批次号查询target_type***************
var targetType_store = new Ext.data.Store({ 
	fields : ['target_type'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/commandPay_findTargerTypeByPasswd.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['target_type'])
});
//**************根据批次号查询设备数据***************
var pici_ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/commandPay_findCommandPayNeRelation.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});

//**************所有设备数据***************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findNeByCompanyId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});
//========================ComboBoxTree===============================

//==========================ComboBoxTree==================================

//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/commandPay_findBannerList.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		},  
		[ 
			{
				name : 'banner_id'
			}, 
			{
				name : 'banner_name'
			}, {
				name : 'banner_type'//广告条类型 1：广告  2：年卡入口
			}, 
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			}, 
			{
				name : 'banner_img'
			}, 
			{
				name : 'banner_url'
			}, {
				name : 'banner_detail'
			}, {
				name : 'create_user'	
			},
		]
	)
});
//表——单选框
var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//表——序号
Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
	renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
		if(store.lastOptions.params!=null){
			var pageindex=store.lastOptions.params.start;  
			return pageindex + rowIndex + 1;  
		} else {  
			return rowIndex + 1;  
		}  
	}
});
//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	return	'<a href="javascript:void(0)" onclick="detail_open(\'' 
				+ record.data.batch_no + '\', \'' 
				+ record.data.company_id + '\', \''
				+ record.data.passwd_id + '\')">详情</a>'
				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="ne_open(\'' 
				+ record.data.batch_no + '\', \''
				+ record.data.company_id + '\', \''
				+ record.data.passwd_id + '\')">适用范围</a>';
};
//表——内部结构
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	selectModelForChoice_stat,
	new Ext.grid.PageRowNumberer({
		header:'',
		width : 35
	}),
	{
		header : "广告ID",
		width : 50,
		hidden:true,
		dataIndex : 'banner_id',
	}, 
	{
		header : "广告名称",
		width : 80,
		dataIndex : 'banner_name',
	}, 
	{
		header : "广告类型",
		width : 60,
		dataIndex : 'banner_type'
	},
	{
		header : "状态",
		width : 120,
		dataIndex : 'enable_status',
	}, 
	
	{
		header : "广告图片URL",
		width : 60,
		hidden:true,
		dataIndex : 'banner_img',
	}, 
/*	{
		header : "状态",
		width : 60,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			var enable_status = cellmeta.json.enable_status;
			if(enable_status == 0){
				return '作废';
			}else{
				return '可用';
			};
			return value;
		},
		dataIndex : 'enable_status'
	},*/
	{
		header : "广告描述",
		width : 225,
		dataIndex : 'banner_detail'
	}, 
	{
		header : "广告链接",
		width : 80,
		dataIndex : 'banner_url'
	},
	{
		header : "创建人",
		width : 138,
		dataIndex : 'create_user'
	},
	{
		header: "操作",
		dataIndex:"detail",
		width:100,
		renderer:columnRender
	}
]);
//表——框架
var choiceTable_stat = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_stat,
	sm:selectModelForChoice_stat,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_stat,
	tbar : [
		new Ext.form.TextField({
			 id : "batch_no_s",
			 width : 150,
			 emptyText : '批次号',
			 listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
		}),'-',
		new Ext.form.TextField({ 
			id : "passwd_val_s",
			width : 150,
			emptyText : '口令号',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		}),'-',
		new Ext.form.ComboBox({
			id : 'enable_status_s',
			lazyInit :true,
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : [['2','可用'],['1','作废']]
			}),
			editable : false,
			labelWidth : 80,
			fieldLabel : '状态',
			width : 100,
			displayField : "name",
			valueField : "id",
			mode : "local",
			emptyText : "批次状态",
			triggerAction : "all",
		}),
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
	bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_stat,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg :"没有记录"
	})
});
//-------------------------------以下附加按钮区-------------------------------------
//导出按钮
var exp_btn=new Ext.Button({
	text : '导出',
	id:'command_export_main',
	iconCls :'exporticon',
	width :button_width,
	handler : function(item) {
		var count=choiceTable_stat.getStore().getCount();
		if(count<1){
			Ext.Msg.alert('提示', '无数据');
			return;
		};
		
		var param = choiceStore_stat.baseParams;
		
		var url =  webPath + 'mgr/commandPay_findDeviceCommendDetailByDayDC.action?';
		
		for(name in param){
			url = url+'&'+name+"="+encodeURIComponent(param[name]);
		}
		window.location.href =url;
	}
});
//新增按钮	
var add_btn=new Ext.Button({		
	text : '新增',
	id:'command_add',
	iconCls :'silk-add',
	width :button_width,
	handler : function(item) {
		addForm_command.form.reset();
		Ext.getCmp("company").setValue(car_company_name);
		Ext.getCmp("company_id").setValue(car_company_id);
		
		Ext.getCmp("a_arrNeNo").setValue(car_company_name);
		Ext.getCmp("a_arrNeNo").setReadOnly(true);
		
		Ext.getCmp("ne").setValue();
		Ext.getCmp("ne").setDisabled(true);
		
		addWindow_command.show();
	}
});
//修改按钮
var mod_btn=new Ext.Button({
	text : '修改',
	id :'command_modify',
	iconCls :'silk-application-edit',
	width :button_width,
	handler : function(item) {
		modiform.form.reset();
		
		selected_NeId=[];
	    selected_NeNo=[];
		temp = [];
		temp1 = [];
		
		var selArray = selectModelForChoice_stat.getSelections();
	    var firSel = selArray[0];
	    if (selArray.length == 1) {
			//获得待修改ID,并设置进框中
	    	var passwdId = firSel.get("passwd_id");
	    	Ext.getCmp("passwdId").setValue(passwdId);
	    	//获得待修改的组织的id，并设置进框中
	    	company_id = firSel.get("company_id");
	    	Ext.getCmp("m_companyId").setValue(company_id);
	    	//获得待修改组织名称,并设置进框中
	    	m_companyName = firSel.get("company_name");
	    	Ext.getCmp("m_company").setValue(m_companyName);
	    	var start_time = firSel.get("validity_period").split("~")[0];//获得开始时间
	    	var end_time = firSel.get("validity_period").split("~")[1];	 //获得结束时间
			Ext.getCmp('m_starttime').setValue(start_time);
			Ext.getCmp('m_endtime').setValue(end_time);
	    	
			Ext.getCmp("m_arrNeNo").setValue();
	
			//判断待修改类型（1组织，2设备）
			var targetType;
			
			targetType_store.load({
				baseParams : {'passwd_id':passwdId},
				callback: function(records, options, success,a){
					
					Ext.Ajax.request({
						url : webPath + 'mgr/commandPay_findTargerTypeByPasswd.action',
						params : {'passwd_id':passwdId},
						success : function(request,options) {
							var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
							targetType = json.msg;
							
							Ext.getCmp('m_target_type').setValue(targetType);
							//1、判断参与类型
					    	if(targetType == 1){// 待修改的是组织
					    		Ext.getCmp('m_company').setDisabled(false);
					    		Ext.getCmp("m_ne").setValue(); 
					    		Ext.getCmp('m_ne').setDisabled(true);
					    		Ext.getCmp("m_neId").setValue();
					    		Ext.getCmp("m_arrNeNo").setValue(m_companyName); 
					    	}else{// 待修改的是设备
					    		
					    		//获得批次号,查询当前选中得设备
//						    	var batch_no = firSel.get("batch_no");
//						    	var passwd_id = firSel.get("passwd_id");
						    	
//					    		//重新加载设备
//					    		ne_store.baseParams.companyId=company_id;
//					    		ne_store.load({
//					    			callback :function(record,options,success){
//										if(success){
//									    	pici_ne_store.load({
//									    		params : {'passwd_id':passwd_id, start:0, limit:page_size},
//										    	callback: function(records, options, success){
//										    		if(success){
//									    				for(var i=0;i<records.length;i++){
//									    					if(records[i].data.ne_id != ""){
//											    				selected_NeId.push(records[i].data.ne_id);	
//											    				selected_NeNo.push(records[i].data.ne_no);
//											    				reLoadNeBycipi(selected_NeId,selected_NeNo);
//											    				Ext.getCmp("m_arrNeNo").setValue(selected_NeNo); 
//									    					}
//										    			};
//										    		}
//										    	}
//									    	});
//										}
//								}});
						    	Ext.getCmp('m_company').setDisabled(true);
						    	Ext.getCmp('m_ne').setDisabled(false);
					    	};
						}
					});
				}
			});
			Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_stat.getSelected());	//将选中得数据，加入到表单中
			modiWindow.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		};
	}
});
//分发按钮
var dist_btn = new Ext.Button({
	text : '分发',
	id :'command_distribute',  
	iconCls :'silk-application-edit',
	width :button_width,
	handler : function(item) {
		rentform.form.reset();
		Ext.getCmp("r_company").clearValue(); 
		
		var selArray = selectModelForChoice_stat.getSelections();
	    var firSel = selArray[0];
	    
	    if (selArray.length == 1) {
	    	var enable_status = firSel.get("enable_status");
	    	if(enable_status != 0){
	    		//清空
		    	Ext.getCmp("r_arrNeNo").setValue(); 
		    	Ext.getCmp("r_batch_no").setValue();
		    	
		    	//获得数据
		    	var companyName = firSel.get("company_name");
		    	var batchNo = firSel.get("batch_no");
		    	
	    		Ext.getCmp("r_batch_no").setValue(batchNo);		//当前选中数据的组织id，回显在传往后台的框中
	    		Ext.getCmp("r_arrNeNo").setValue(companyName); 
		    		
	    		rentWindow.show();
	    	}else{
	    		Ext.Msg.alert('警告', '当前所选已作废，不可分发！');
	    	}
	    } else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		};
	}
});
//作废按钮
var on_btn=new Ext.Button({
	text : '作废',
	id:'command_invalid',
	iconCls :'silk-delete',
	width :button_width,
	handler : function(item) {
		if(selectModelForChoice_stat.hasSelection()){
			var record = selectModelForChoice_stat.getSelections()[0];
			var passwd_id = record.get("passwd_id");
			var enable_status = record.get("enable_status");
			if(enable_status == 1){	
				Ext.Msg.confirm('作废确认','是否作废所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/commandPay_cancellationPromotionPasswd.action',
							params : {'passwd_id':passwd_id,"enable_status":0},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								reloadData();
							}
						});
					}
				});
			}else{
				Ext.Msg.alert('警告', '该批次已作废，不可再次作废！');
			}
		}else{
			Ext.Msg.alert('警告', '请选择一条数据！');
		}
	}
});
//附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [add_btn,mod_btn,on_btn,dist_btn,exp_btn,]  
});
//-------------------------------以上附加按钮区-------------------------------------

	

//----------------------------以下是分发-------------------------
//表单——分发
var rentform = new Ext.FormPanel({
	id :'rent_form',
	formid :'rentform',
	frame :true,
	method :'POST',
	labelAlign :'left',
	width :'auto',
	height :'auto',
	labelWidth :100,
	bodyStyle :'padding: 5px 5px 0',
	defaults : {
		anchor :'0',
		width :90
	},
	buttonAlign :'left',
	defaultType :'textfield',
	items : [
		{
			fieldLabel :'原组织',
			id :'r_arrNeNo',
			readOnly  : true,
		},
		{
			fieldLabel :'批次号',
			id :'r_batch_no',
			name :'batch_no',
			readOnly  : true,
		},
		
	]
});
//弹窗——分发
var rentWindow = new Ext.Window( {
	title :'口令分发',
	modal :true,
	autoShow :true,
	autoScroll :true,
	closeAction :'hide',
	width :465,
	height :161,
	buttons : [ 
		{
			text :'保存',
			handler : function() {
				if (rentform.form.isValid()) {
					rentform.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/commandPay_distributionPromotionPasswd.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								Ext.getCmp('ptb').doRefresh();
								rentWindow.hide();
								rentform.form.reset();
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
				Ext.getCmp("r_arrNeNo").setValue(); 
				rentform.form.reset();
				rentWindow.hide();
			}
		}
		]
});
rentWindow.add(rentform);
//----------------------------以上是分发--------------------------

//----------------------------以下是修改-------------------------
//表单——修改
var modiform = new Ext.FormPanel({
	id :'modi_form',
	formid :'modiform',
	frame :true,
	method :'POST',
	labelAlign :'left',
	width :'auto',
	height :'auto',
	labelWidth :100,
	bodyStyle :'padding: 5px 5px 0',
	defaults : {
		anchor :'0',
		width :90
	},
	buttonAlign :'left',
	defaultType :'textfield',
	items : [
		{
			fieldLabel :'当前选中数据的batch_no',
			id :'m_batch_no',
			name :'batch_no',
			hidden:true,
			hideLabel:true
		},
//		{
//			fieldLabel :'当前选中数据的target_type',
//			id :'m_target_type',
//			name :'target_type',
//			hidden:true,
//			hideLabel:true
//		},
		{
			fieldLabel :'待修改passwdId',
			id :'passwdId',
			name :'passwd_id',
			hidden:true,
			hideLabel:true
		},
		new Ext.form.RadioGroup({
			fieldLabel: '参与类型',
			id:"m_target_type",
			width: 'auto',
			items: [
				{
					boxLabel: '组织',
					name: 'target_type',
					inputValue: '1',
					width: 30,
					handler:function(){
						if(this.checked){
							Ext.getCmp("m_arrNeNo").setReadOnly(true);
							//清空展示框，并重新赋值当前组织名称
							Ext.getCmp("m_arrNeNo").setValue();
							Ext.getCmp("m_arrNeNo").setValue(m_companyName);
							Ext.getCmp("m_company").setValue(m_companyName);
							//赋值当前的组织id
							Ext.getCmp("m_companyId").setValue(company_id);

							//清空待传往后台的设备id栏
							Ext.getCmp("m_neId").setValue();
							
							//重置设备选项为空，且不可用
							Ext.getCmp("m_ne").setValue();
							Ext.getCmp("m_ne").setDisabled(true);

//							Ext.getCmp("company").setValue(); 
							Ext.getCmp("m_company").setDisabled(false);
						}
					}
				}, 
				{
					name: 'target_type',
					inputValue: '2',
					width: 30,
					boxLabel: '设备',
					handler:function(){
						if(this.checked){
							selected_NeId=[];
						    selected_NeNo=[];
							temp = [];
							temp1 = [];
							//赋值当前的组织id
							Ext.getCmp("m_companyId").setValue(company_id);
							Ext.getCmp("m_company").setValue(m_companyName);
							Ext.getCmp('m_company').setDisabled(true);
							Ext.getCmp("m_arrNeNo").setReadOnly(false);
							Ext.getCmp("m_arrNeNo").setValue();
							Ext.getCmp("m_ne").setDisabled(false);
							//获得批次号,查询当前选中得设备
							var passwd_id = Ext.getCmp("passwdId").getValue();
//					    	var batch_no = Ext.getCmp("m_batch_no").getValue();
							
							//重新加载设备
							ne_store.baseParams.companyId=company_id;
							ne_store.load({
								callback: function(records, options, success){
									if(success){
								    	pici_ne_store.load({
								    		params : {'passwd_id':passwd_id, start:0, limit:page_size},//456
									    	callback: function(records, options, success){
									    		if(success){
								    				for(var i=0;i<records.length;i++){
								    					if(records[i].data.ne_id != ""){
										    				selected_NeId.push(records[i].data.ne_id);	
										    				selected_NeNo.push(records[i].data.ne_no);
										    				reLoadNeBycipi(selected_NeId,selected_NeNo);
										    				Ext.getCmp("m_arrNeNo").setValue(selected_NeNo); 
								    					}
									    			};
									    		}
									    	}
								    	});
									}
								}
							});
						}
					}
				},
			]
		}),
		new Ext.form.TextArea( {
			fieldLabel :'适用范围',
			height :60,
			id :'m_arrNeNo',
			labelSeparator :":",
			allowBlank : false,
			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
		}),
		{
			fieldLabel :'待传往后台的修改companyId',
			id :'m_companyId',
			name :'company_id',
			hidden:true,
			hideLabel:true
		},
		
		{	
			fieldLabel :'待传往后台的修改得设备id框',
			id :'m_neId',
			name :'ne_Wid',
			hidden:true,
			hideLabel:true
		},
		{
			xtype: 'combo',
		    fieldLabel:'选择设备',
		    id:'m_ne',
		    name:'look',
		    store:ne_store,
		    valueField:'ne_id',
		    displayField:'ne_no',
		    //原版代码
		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input name="{[values.ne_id]}" id="{[values.ne_id]}"   type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
		    mode:'local',
		    triggerAction:'all',
		    frame:true,
		    typeAhead: true,
		    selectOnFocus:true,
		    listeners:{
		        expand:function(combo) {
		        	//原所有选中的数据的设备id
		        	var values = Ext.getCmp("m_neId").getValue();	
		        	if(values != ""){
		        		//回显勾选,并设置check属性为true
			        	var selected_id = values.split(",");
			        	for(var i=0;i<selected_id.length;i++){
			        		document.getElementById(selected_id[i]).checked = true;
//			        		document.getElementById(selected_id[i]).class = '666';
//			        		document.getElementById(selected_id[i]).check = 'check';
			        	}
		        	}
		        }
		    },
		    onSelect : function(record, index){
		        if(this.fireEvent('beforeselect', this, record, index) !== false){
		        	//当前选中的设备的id和no
		        	var ne_id = record.data.ne_id;
		        	var ne_no = record.data.ne_no;
		        	//当前选中数据的原选中状态
		        	var check = record.data.check;
		        	//如果是选中的那几个需要回显的 那么需要给他加个属性，check为true
		        	var values = Ext.getCmp("m_neId").getValue();
		        	var selected_id = values.split(",");
		        	for(var i=0;i<selected_id.length;i++){
		        		if(ne_id == selected_id[i]){
		        			check = true;
		        		}
		        	};
		        	
		        	record.set('check',!check);	//反转选中状态

	                if(record.get('check')){	//选中状态是否是true
	                	temp.push(ne_id);
	 		            temp1.push(ne_no);
	                }else{
	                	temp.remove(ne_id);
	                	temp1.remove(ne_no);
	                };
		            
		            this.setValue(temp1.join());
		            this.value=temp.join();
		            this.fireEvent('select', this, record, index);
		            
		            //将选中的设备ne_id，存入设备展示框中
		            Ext.getCmp("m_neId").setValue(temp);
		            Ext.getCmp("m_arrNeNo").setValue(); 
		            Ext.getCmp("m_arrNeNo").setValue(temp1);
		        }
		    },
		},
		new Ext.form.DateField({
			fieldLabel :'开始时间',
			id : "m_starttime",
			name:"start_time",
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
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("m_endtime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
			fieldLabel :'结束时间',
			id : "m_endtime",
			name:"end_time",
			format: 'Y-m-d H:i:s',
			width : 115,
			editable : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("m_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("m_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("m_starttime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.Label({
			id:'m_tip',
			labelWidth:80,
			hideLabel:true,
			html:'<div aliggn="right"><span style="color:red">*若修改后结束时间大于当前时间，则作废批次可自动转为可用批次</span></div>'
		}),
	]
});
//弹窗——修改
var modiWindow = new Ext.Window( {
	title :'口令修改',
	modal :true,
	autoShow :true,
	autoScroll :true,
	closeAction :'hide',
	width :484,
	height :309,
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
						url : webPath + 'mgr/commandPay_updatePromotionPasswd.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								Ext.getCmp('ptb').doRefresh();
								modiWindow.hide();
								Ext.getCmp("m_arrNeNo").setValue(); 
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
				Ext.getCmp("m_arrNeNo").setValue(); 
				modiform.form.reset();
				modiWindow.hide();
			}
		}
	]
});
modiWindow.add(modiform);//将修改表单，存入修改弹窗中
//----------------------------以上是修改--------------------------
	

//---------------------------------以下:新增--------------------------------------
//表单_新增
var addForm_command = new Ext.FormPanel({
	id : 'addForm',
	frame : true,
	formid : 'addCommandFormOrg',
	height:'auto',
	width : 'auto',
	border:false,
	defaultType :'textfield',
	defaults : {
		anchor : '0',
		width : 400
	},
	items : [
		{	
			fieldLabel :'左侧树点击的公司的id',
			id :'company_id',
			name :'left_company_id',
			allowBlank :false,
			hidden:true,
			hideLabel:true,
		},
		new Ext.form.RadioGroup({
			fieldLabel: '适用范围类型',
			id:'a_target_type',
			width: 'auto',
			items: [
				{
					name: 'target_type',
					inputValue: '1',
					id:'k1',
					width: 30,
					checked:true,
					boxLabel: '组织',
					handler:function(){
						if(this.checked){
							//重置选项为空
							Ext.getCmp("ne").setValue();
							Ext.getCmp("ne").setDisabled(true);

							Ext.getCmp("company").setValue();
							Ext.getCmp("company").setValue(car_company_name);
							Ext.getCmp("company_id").setValue(car_company_id);
							
							Ext.getCmp("a_neId").setValue();
							Ext.getCmp("a_arrNeNo").setValue(car_company_name);
							Ext.getCmp("a_arrNeNo").setReadOnly(true);
						}
					}
				}, 
				{
					name: 'target_type',
					inputValue: '2',
					width: 30,
					boxLabel: '设备',
					handler:function(){
						if(this.checked){
//							Ext.getCmp("company").setDisabled(true);	//点击设备,公司下拉可用
							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
							Ext.getCmp("company").setValue(l_company_name);
							Ext.getCmp("company_id").setValue(l_company_id);
							//点击设备,设备下拉可用并将显示清空
							Ext.getCmp("ne").setValue();
							Ext.getCmp("ne").setDisabled(false);

							Ext.getCmp("a_arrNeNo").setValue();	//清空展示框
							Ext.getCmp("a_arrNeNo").setReadOnly(false);
							//重新加载设备
	                		ne_store.baseParams.companyId=l_company_id;
	    					ne_store.load({});
						}
					}
				},
			]
		}),
		new Ext.form.TextArea( {
			fieldLabel :'适用范围',
			height :60,
			id :'a_arrNeNo',
			labelSeparator :":",
			allowBlank : false,
			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
		}),
		
		{
			xtype: 'combo',
		    fieldLabel:'选择设备',
		    id:'ne',
		    name:'look',
		    store:ne_store,
		    valueField:'ne_id',
		    displayField:'ne_no',
		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
		    mode:'local',
		    triggerAction:'all',
		    frame:true,
		    typeAhead: true,
//		    allowBlank : false,
		    selectOnFocus:true,
		    allowBlank : true,
		    onSelect : function(record, index){
//		    	console.log(this);
		        if(this.fireEvent('beforeselect', this, record, index) !== false){
		        	
		            record.set('check',!record.get('check'));
		            var str=[];//页面显示的值
		            var strvalue=[];//传入后台的值
		            this.store.each(function(rc){
		                if(rc.get('check')){
		                    str.push(rc.get('ne_no'));
		                    strvalue.push(rc.get('ne_id'));
		                }
		            });
		            this.setValue(str.join());
		            this.value=strvalue.join();
		            this.fireEvent('select', this, record, index);
		            
		            if(strvalue.length!=0){
		            	Ext.getCmp("a_arrNeNo").setReadOnly(true);
		            }else{
		            	Ext.getCmp("a_arrNeNo").setReadOnly(false);
		            }
		            
		        	Ext.getCmp("a_neId").setValue(strvalue);	//讲选中的设备的ne_id动态的添加进a_neId框中，用以传往后台
		        	Ext.getCmp("a_arrNeNo").setValue(str);		//讲选中的设备的ne_no动态的添加进a_arrNeNo框中，用以给用户前台展示
		        }
		    }
		},
		{	
			fieldLabel :'选中的设备的id数组',
			id :'a_neId',
			name :'ne_Wid',
			hidden:true,
			hideLabel:true,
			readOnly : true,
			allowBlank : true
		},
		new Ext.form.NumberField({
			fieldLabel:'批次数量',
			id:"a_batch_count",
			name:"batch_count",
			allowBlank : false,
			width:90,
			labelWidth:80,
			minValue:1,
			maxValue:10,
			minText:'次数太小',
			maxText:'数量不能大于10次',
			emptyText:'数量不能大于10次',
		}),
		new Ext.form.NumberField({
			fieldLabel:'每批口令数',
			id:"batch_no_add",
			name:"batch_cnt",
			allowBlank : false,
			width:90,
			labelWidth:80,
			minValue:1,//最小值  
			maxValue:10000,//最大值
			minText:'数量太小',
			maxText:'数量不能大于10000个',
			emptyText:'数量不能大于10000个'
		}),
		new Ext.form.DateField({
			fieldLabel : '有效期',
			emptyText : '开始时间',
			id : "starttime_a",
			name:"start_time",
			format: 'Y-m-d H:i:s',
			value: currentTime,
			editable : false,
			allowBlank : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("starttime_a").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("endtime_a").getValue();
					var npse1 = new Date(npse).getTime();
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("endtime_a").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
			emptyText : '结束时间',
			id : "endtime_a",
			name:'end_time',
			format: 'Y-m-d H:i:s',
			editable : false,
			allowBlank : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("starttime_a").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("endtime_a").getValue();
					var npse1 = new Date(npse).getTime();
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "开始时间不能大于结束时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("starttime_a").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'a_remark',
			name :"remark",
			labelSeparator :":",
			regex: /^.{0,150}$/,
			regexText : '不能大于150个字符',
//			emptyText:'不能大于150个字符'
		})
	]
});
//弹窗_新增
var addWindow_command = new Ext.Window({
	id : 'addCommand_win',
	title : '口令新增',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 396,
	width : 460,
	autoShow : true,
	buttons : [ 
		{
			text : '保存',
			id : 'reverse_save',
			handler : function() {
				
				if (addForm_command.form.isValid()) {	//表单验证
					addForm_command.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/commandPay_addPromotionPasswd.action',
						success : function(form, action) {
							var msg  = action.result.msg;
							Ext.Msg.alert('提示',msg);
							addWindow_command.hide();
							reloadData();
						},
						failure : function(form, action) {
							var flag = action.result.msg;
							modiWindow.hide();
							modiform.form.reset();
							Ext.Msg.alert('提示', flag);
						}
					});
				}
			}
		},
		{
			text : '重置',
			handler : function() {
				addForm_command.form.reset();
			}
		},
		{
			text : '取消',
			handler : function() {
				addForm_command.form.reset();
				addWindow_command.hide();
			}
		}
	]
});
addWindow_command.add(addForm_command);
//---------------------------------以上:新增--------------------------------------
	
	
Ext.onReady(function() {
	// 页面尺寸发生改变
	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var pay_panel = new Ext.Panel({
		renderTo : 'banner_manage',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [choiceTable_stat]
			} 
		]
	});
	//设置按钮隐现状态
	initButton();
	checkResource();
});

//---------------------以下都是方法---------------------
function reloadData(){
	var batch_no = Ext.getCmp("batch_no_s").getValue();
	var passwd_val = Ext.getCmp("passwd_val_s").getValue();
	
//	var use_status = '' ;
	var enableStatus = '' ;
//	[['2','可用'],['3','已用'],['1','作废']]
	var status = Ext.getCmp("enable_status_s").getValue();
	if(status != null && status != ''){
		if(status == 1){
			enableStatus = 0;
		};
		if(status == 2){
			enableStatus = 1;
		};
	};
	choiceStore_stat.baseParams={
		'nextPageType' : voltage_nextPageType,
		'passwd_val' : passwd_val,
		'batch_no' : batch_no,
		'company_id':car_company_id,
		'enable_status' : enableStatus,
		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		start:0,
		limit:page_size
	};
//	choiceStore_stat.load({});
	limitQuery('search_btn',choiceStore_stat);
}
//详情
function detail_open(batch_no,company_id,id){
	if(!batch_no){
		return;
	}
	
	var passwd = Ext.getCmp("passwd_val_s").getValue();
	
	command_pay_detail_win.init(batch_no,passwd);
	command_pay_detail_win.show();
}
//关联设备
function ne_open(batch_no,company_id,passwd_id){
	if(!batch_no){
		return;
	}
	command_pay_ne_win.init(passwd_id);
	command_pay_ne_win.show();
}
function reloadDataInit(){
	choiceStore_stat.baseParams={
		'nextPageType' : voltage_nextPageType,
		'startDate' : '',
		'endDate' : '',
		start:0,
		limit:page_size
	 };
	 choiceStore_stat.load({});
}
function resetForm(){
	Ext.getCmp("batch_no_s").setValue();
	Ext.getCmp("passwd_val_s").setValue();
	Ext.getCmp("enable_status_s").setValue();
}
//---------------------以下：树——方法------------------
function initParam(){
	car_company_id = '-1';
	car_company_name = '';
}
//左侧树的快速检索
var searchtree = new Ext.util.DelayedTask(function(){
	Ext.getCmp("monite_search_company").filter.filter(searchValue_org);
});
//修改树的快速检索
var searchtree1 = new Ext.util.DelayedTask(function(){
	Ext.getCmp("m_monite_search_number1").filter.filter(searchValue_org);
});
//新增树的快速检索
var searchtree2 = new Ext.util.DelayedTask(function(){
    Ext.getCmp("monite_search_number1").filter.filter(searchValue_org_1);
});
//分发树的快速检索
var searchtree3 = new Ext.util.DelayedTask(function(){
	Ext.getCmp("r_monite_search_number1").filter.filter(searchValue_org);
});
//重新加载设备
var reLoadNe = function (companyId) {
	ne_store.load({
		baseParams : {'companyId':companyId}
	});
//	ne_store.baseParams={'companyId':companyId}
//	ne_store.baseParams.companyId=companyId;
//	ne_store.load({});
};

var reLoadNeBycipi = function (selected_NeId,selected_NeNo) {
//	var temp = []; //一个新的临时数组
//	var temp1 = []; //一个新的临时数组
	for(var i = 0; i < selected_NeId.length; i++){
	    if(temp.indexOf(selected_NeId[i]) == -1){
	        temp.push(selected_NeId[i]);
	    }
	}
	for(var i = 0; i < selected_NeNo.length; i++){
		if(temp1.indexOf(selected_NeNo[i]) == -1){
			temp1.push(selected_NeNo[i]);
		}
	}
	Ext.getCmp('m_ne').setValue(temp1);	//将选中的设备no，回显在设备下拉框中。
	Ext.getCmp('m_neId').setValue(temp);//将选中的设备id，回填在传往后台的文本框中。
};
//按钮权限
function initButton(){
	var command_add = Ext.getCmp("command_add");
	var command_modify = Ext.getCmp("command_modify");
	var command_invalid = Ext.getCmp("command_invalid");
	var command_distribute = Ext.getCmp("command_distribute");
	var command_export_main = Ext.getCmp("command_export_main");
	
	if(command_add){command_add.hide();};
	if(command_modify){command_modify.hide();};
	if(command_invalid){command_invalid.hide();};
	if(command_distribute){command_distribute.hide();};
	if(command_export_main){command_export_main.hide();};
}
//检测所具有权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=marketing/command_pay.jsp',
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
