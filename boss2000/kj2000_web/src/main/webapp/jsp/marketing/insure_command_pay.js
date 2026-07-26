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

var companytemp = []; 		//获取已经选中得代理商id	
var companytemp1 = []; 		//获取已经选中得名字

//**************根据批次号查询target_type***************
var targetType_store = new Ext.data.Store({ 
	fields : ['target_type'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/insureCommandPay_findTargerTypeByPasswd.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['target_type'])
});

//**************根据批次号查询代理商数据***************
var pici_command_store = new Ext.data.Store({ 
	fields : ['company_id', 'company_name'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/insureCommandPay_findCommandPayCompanyRelation.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['company_id','company_name'])
});

//**************根据批次号查询设备数据***************
var pici_ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/insureCommandPay_findCommandPayNeRelation.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});

//**************所有设备数据***************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/insureCommandPay_findNeByCompanyId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});
//========================ComboBoxTree===============================
Ext.ux.ComboBoxTree = function(){ 
this.treeId = Ext.id()+'-tree'; 
this.maxHeight = arguments[0].maxHeight || arguments[0].height || this.maxHeight; 
this.tpl = new Ext.Template('<tpl for="."><div style="height:'+this.maxHeight+'px"><div id="'+this.treeId+'"></div></div></tpl>'); 
this.store = new Ext.data.SimpleStore({fields:[],data:[[]]}); 
this.selectedClass = ''; 
this.mode = 'local'; 
this.triggerAction = 'all'; 
this.onSelect = Ext.emptyFn; 
this.editable = false; 
//all:所有结点都可选中 
//exceptRoot：除根结点，其它结点都可选（默认） 
//folder:只有目录（非叶子和非根结点）可选 
//leaf：只有叶子结点可选 
this.selectNodeModel = arguments[0].selectNodeModel || 'exceptRoot'; 
this.addEvents('afterchange'); 
Ext.ux.ComboBoxTree.superclass.constructor.apply(this, arguments); 
}; 

Ext.extend(Ext.ux.ComboBoxTree,Ext.form.ComboBox, { 
	expand : function(){ 
		Ext.ux.ComboBoxTree.superclass.expand.call(this); 
		if(this.tree.rendered){ 
			return; 
		} 

		Ext.apply(this.tree,{height:this.maxHeight, border:false, autoScroll:true}); 
		if(this.tree.xtype){ 
			this.tree = Ext.ComponentMgr.create(this.tree, this.tree.xtype); 
		} 
		this.tree.render(this.treeId); 

		var root = this.tree.getRootNode(); 
		if(!root.isLoaded()) 
			root.reload(); 
		this.tree.on('click',function(node){ 
			var selModel = this.selectNodeModel; 
			var isLeaf = node.isLeaf(); 
			if((node == root) && selModel != 'all'){ 
				return; 
			}else if(selModel=='folder' && isLeaf){ 
				return; 
			}else if(selModel=='leaf' && !isLeaf){ 
				return; 
			} 
			var oldNode = this.getNode(); 
			if(this.fireEvent('beforeselect', this, node, oldNode) !== false) { 
				this.setValue(node.id); 
				this.collapse(); 
				this.fireEvent('select', this, node, oldNode); 
				(oldNode !== node) ? this.fireEvent('afterchange', this, node, oldNode) : ''; 
			} 
		}, this); 
	}, 
	// 重写onViewClick，使展开树结点是不关闭下拉框      
	onViewClick : function(doFocus) {     
	    var index = this.view.getSelectedIndexes()[0], s = this.store, r = s.getAt(index);
	    if (r) {     
	        this.onSelect(r, index);     
	    }     
	    if (doFocus !== false) {     
	        this.el.focus();     
	    }     
	},     
	setValue : function(id) { 
		try {
			if(!Ext.isEmpty(id)){
				var node; 
				if(this.tree.getNodeById){ 
					node = this.tree.getNodeById(id); 
				} 
				if (node) { 
					this.node = node; 
					var text = node.text; 
					this.lastSelectionText = text; 
					if (this.hiddenField) { 
						this.hiddenField.value = node.id; 
					} 
					Ext.form.ComboBox.superclass.setValue.call(this, node.id); 
					Ext.form.ComboBox.superclass.setRawValue.call(this, text); 
				} else { 
					Ext.form.ComboBox.superclass.setValue.call(this, id); 
				} 
  		} 
		} catch (e) { 
		} 
		this.value = id; 
	}, 
	getValue : function(){ 
	    return typeof this.value != 'undefined' ? this.value : ''; 
	}, 
	getNode : function(){ 
		return this.node; 
	}, 
	clearValue : function(){ 
		Ext.ux.ComboBoxTree.superclass.clearValue.call(this); 
  	this.node = null; 
	}, 
// private 
	destroy: function() { 
      Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
      Ext.destroy([this.node,this.tree]); 
      delete this.node; 
	} 
}); 
Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//==========================ComboBoxTree==================================

//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/insureCommandPay_findCommandPay.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		},  
		[ 
			{
				name : 'passwd_id'
			}, 
			{
				name : 'batch_no'
//			}, {
//				name : 'company_id'
//			}, 
//			{
//				name : 'company_name'
			}, 
			{
				name : 'buyer_id'
			}, 
			{
				name : 'buyer_company_name'
			}, 
			{
				name : 'batch_cnt'
			}, {
				name : 'validity_period'
			}, {
				name : 'enable_status'	//0：禁止 ；1：使能
//			},{
//				name : 'use_status'		//0：未用 ；1：已用
			}, {
				name : 'remark'
			}, {
				name : 'create_date'
			}, 
			{
				name : 'target_type'	//1：组织  2：设备
			},
			{
				name : 'passwd_val'	
			},{
				name : 'create_by'	
			}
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
		header : "买家名称",
		width : 180,
		dataIndex : 'buyer_company_name',
	}, 
	{
		header : "买家ID",
		width : 50,
		hidden:true,
		dataIndex : 'buyer_id',
	}, 
//	{
//		header : "组织ID",
//		width : 50,
//		hidden:true,
//		dataIndex : 'company_id',
//	}, 
//	{
//		header : "组织名称",
//		width : 150,
//		dataIndex : 'company_name',
//	}, 
	{
		header : "ID",
		width : 60,
		hidden:true,
		dataIndex : 'passwd_id'
	},
	{
		header : "批次号",
		width : 120,
		dataIndex : 'batch_no',
	}, 
	
	{
		header : "检测码个数",
		width : 100,
		dataIndex : 'batch_cnt',
	}, 
	{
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
	},
	{
  		header : "有效期",
		hidden:true,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			var start_time = cellmeta.json.start_time;
			var end_time = cellmeta.json.end_time;
			
			var s_time = new Date(start_time.time).format("Y-m-d");
			var e_time = new Date(end_time.time).format("Y-m-d");
			
			var validity_time = '';
			validity_time =  s_time + '~' + e_time;
			
			return validity_time;
		},
  		width : 150,
  	},
	{
		header : "有效期",
		width : 225,
		dataIndex : 'validity_period'
	}, 
	{
		header : "创建时间",
		width : 150,
		renderer: function(val) {
			if(val){
				 return new Date(val.time).format("Y-m-d H:i:s");
			}
		   return '';
		},
		dataIndex : 'create_date'
	},
	{
		header : "设备名",
		width : 80,
		hidden:true,
		dataIndex : 'ne_no'
	},
	{
		header : "设备id",
		width : 80,
		hidden:true,
		dataIndex : 'ne_id'
	},{
		header : "创建人",
		width : 80,
		dataIndex : 'create_by'
	},
	{
		header : "备注",
		width : 138,
		dataIndex : 'remark'
	},
	{
		header: "操作",
		dataIndex:"detail",
		width:120,
		renderer:columnRender
	}
]);
//表——框架
var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var choiceTable_stat = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_stat,
	sm:selectModelForChoice_stat,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_stat,
	tbar : [
		new Ext.form.Label({
				text : '包含下级:',
			}),				
		isQueryChildrenCheckBox,'-',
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
			emptyText : '检测码号',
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
		
		var url =  webPath + 'mgr/insureCommandPay_findDeviceCommendDetailByDayDC.action?';
		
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

	    	var start_time = firSel.get("validity_period").split("~")[0];//获得开始时间
	    	var end_time = firSel.get("validity_period").split("~")[1];	 //获得结束时间
			Ext.getCmp('m_starttime').setValue(start_time);
			Ext.getCmp('m_endtime').setValue(end_time);
	    	
			Ext.getCmp("m_arrNeNo").setValue();
			
			Ext.getCmp("u_buyer_id").setValue(firSel.json.buyer_id);
    		Ext.getCmp("u_companyBuyer").setValue(firSel.json.buyer_company_name);
	
			//判断待修改类型（1组织，2设备）
			var targetType;
			
			targetType_store.load({
				baseParams : {'passwd_id':passwdId},
				callback: function(records, options, success,a){
					
					Ext.Ajax.request({
						url : webPath + 'mgr/insureCommandPay_findTargerTypeByPasswd.action',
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
					    		pici_command_store.load({
						    		params : {'passwd_id':passwdId, start:0, limit:page_size},//456
							    	callback: function(records, options, success){
							    		if(success){
						    				for(var i=0;i<records.length;i++){
						    					if(records[i].data.company_id != ""){
						    				    	//获得待修改的组织的id，并设置进框中
						    						m_companyId = records[i].data.company_id;
						    				    	Ext.getCmp("m_companyId").setValue(m_companyId);
						    				    	//获得待修改组织名称,并设置进框中
						    				    	m_companyName = records[i].data.company_name;
						    				    	Ext.getCmp("m_company").setValue(m_companyName);
						    						
//						    						selected_companyId.push(records[i].data.company_id);	
//						    						selected_companyName.push(records[i].data.company_name);
//								    				reLoadcompanyBycipi(selected_companyId,selected_companyName);
								    				Ext.getCmp("m_arrNeNo").setValue(m_companyName); 
						    					}
							    			};
							    		}
							    	}
						    	});
					    	}else{// 待修改的是设备
						    //	Ext.getCmp('m_company').setDisabled(true);
					    		Ext.getCmp('m_company').setDisabled(false);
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
		    	var companyName = firSel.get("buyer_company_name");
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
							url : webPath + 'mgr/insureCommandPay_cancellationPromotionPasswd.action',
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

//================treepanel树开始====================
//树——上部按钮
var vendor_tree_tbar=[
	{  
	    iconCls: 'icon-expand-all',  
	    tooltip: '展开',  
	    handler: function(){ 
	    	treepanel.expandAll();
	    	},  
	    scope: this,
	},'-',
	{  
	    iconCls: 'icon-collapse-all',  
	    tooltip: '收缩',  
	    handler: function(){ 
	    	treepanel.collapseAll(); 
	    	},  
	    scope: this,  
	},
	{  
		icon :  webPath + 'img/extjs/default/grid/refresh.gif',
     	tooltip: '刷新',  
        handler : function() {  
        	Ext.getCmp("monite_search_company").setValue('');
        	searchCompany(treepanel);
        }  
    }, 
    new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_company',
        emptyText:'快速检索组织',
        enableKeyEvents: true,
        listeners:{
    		render: function(f){
    			this.filter = new QM.ux.TreeFilter(treepanel,{
    				clearAction : 'expand',
    				ignoreFolder:false
    			});
    		},
            keyup: {//添加键盘点击监听
            	fn:function(t,e){
                	if(e.getKey()==13){
                		searchCompany(treepanel);
                	}
            	}
            }
    	}
    }), '-', 
    { 
    	icon :  webPath + 'img/icon/search_icon.jpg',
    	tooltip: '搜索',
    	handler: function(){
    		searchCompany(treepanel);
    	}
    }
];
//树——数据源
var tree_vendor_loader = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
tree_vendor_loader.on("beforeload", function(loader, node) {  
    loader.baseParams.companyId = node.id;  
});
//默认选中，如果只有一个，就选中第一个，如果有多级 ，就选中第二个
tree_vendor_loader.on("load", function(loader,node){ 
	expandPath3(node,treepanel,'west_panel');
});
//树——动态加载根节点
var vendor_root = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技有限公司"  
});

//组织树
var treepanel = new Ext.tree.TreePanel({  
	root : vendor_root,  
    loader : tree_vendor_loader,
    
	height : c_height,
    collapsible: false,  
    border : true,		//表框  
    autoScroll: true,	//自动滚动条  
    animate : true,		//动画效果  
    rootVisible: false, //根节点是否可见  
    tbar:vendor_tree_tbar//按钮
}); 
//树——点击事件
treepanel.addListener('click',function(node, e){
	
	l_company_id = node.id;
	l_company_name = node.text;

	car_company_name = node.text;
	car_company_id = node.id;
	car_nextPageType = 'treesearch';
	reloadData(node);
});	
//vendor_root.expandAll();
///==============treepanel树结束================

//组织tree sheet页
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织列表',
		layout : 'fit',
		items : [treepanel],
		id : 'tab_vendor'
	}],
	listeners : {
		'tabchange' : function(tabPanel, newCard, oldCard) {
			if (newCard.id == 'tab_area') {
				tree_tab_change_flag = 1;
				initParam();
			}else if(newCard.id=='tab_vendor'){
				tree_tab_change_flag = 2;
				initParam();
			}
		},
	}
});
	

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
		{	
			xtype : 'combotree',
			id : 'r_company',
			fieldLabel : '选择组织',
			hiddenName : 'company_id', 
			valueField :'company_id',
			displayField :'company_name',
			blankText : '请选择目标组织',
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
			allowBlank : false, 
			emptyText:"请选择",
			autoHeight:'true',
			tree : {
				xtype:'treepanel', 
				rootVisible : false, 
				autoScroll : true,
				id:"r_monite_search_can",
				firstLoad : true, 
				loadingText : '加载中...', 
				expanded:true,//没起作用
				loader : new Ext.tree.TreeLoader({
					url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
					root : new Ext.tree.AsyncTreeNode({ 
						id : "root",  
						text : "北京康加科技",
						expanded:true//没起作用
					}), 
					tbar:[
						{  
							iconCls: 'icon-expand-all',  
							tooltip: '展开',  
							handler: function(){ 
								Ext.getCmp('r_monite_search_can').expandAll();
							},  
							scope: this  
						}, '-', 
						{  
							iconCls: 'icon-collapse-all',  
							tooltip: '收缩',  
							handler: function(){ 
								Ext.getCmp('r_monite_search_can').collapseAll(); 
							},  
							scope: this  
						},
						new Ext.form.TextField({
							anchor : '60',
							id : 'r_monite_search_number1',
							allowBlank : true,
							emptyText:'快速检索',
							listeners : {
								render:function(f){
									this.filter = new QM.ux.TreeFilter(Ext.getCmp("r_monite_search_can"),{
										clearAction : 'expand',
										ignoreFolder: false
									});
								},
								blur : function() {
									Ext.getCmp('r_monite_search_number1').focus(true, true); //第一个textfield获得焦点
								}
							},
						}),'-',
						{  
							icon :  webPath + 'img/extjs/default/grid/refresh.gif',
							tooltip: '刷新',  
							handler : function() {  
								Ext.getCmp("r_monite_search_number1").setValue('');
								searchCompany(Ext.getCmp('r_monite_search_can'),'r_monite_search_number1');
							} 	 
						},'-',
						{
							text:'查找',
							icon :  webPath + 'img/icon/search_icon.jpg',
							tooltip: '搜索',
							handler: function(){
								searchCompany(Ext.getCmp('r_monite_search_can'),'r_monite_search_number1');
							}
						}	
						],
						listeners : {    
							'beforeload' : function(node) { 
								this.loader.baseParams.companyId = node.id;
							}
						} 
			},
			listeners:{
//				//选择树结点设值之前的事件   
//				'beforeselect': function(comboxtree,newNode,oldNode){},   
//				'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
//					var frm = Ext.getCmp("addForm").getForm(); ?????
//					frm.findField('car_company_id').setValue(newNode.id);????
//				},   
//				//选择树结点设值之后，并当新值和旧值不相等时的事件
//				'afterchange': function(comboxtree,newNode,oldNode){},
//				select : function(combo,record,index) {
//					var r_companyId = record.attributes.id;
//					var r_companyName = record.attributes.text;
//					
//					Ext.getCmp("r_company_id").setValue(r_companyId);
//					Ext.getCmp("r_arrNeNo").setValue(r_companyName); 
//				}
			}
		},
	]
});
//弹窗——分发
var rentWindow = new Ext.Window( {
	title :'检测码分发',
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
						url : webPath + 'mgr/insureCommandPay_distributionPromotionPasswd.action',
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
//	bodyStyle :'padding: 5px 5px 0',
	defaults : {
		anchor : '0',
		width : 400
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
		{
			fieldLabel :'待修改buyer_id（隐藏）',
			id :'u_buyer_id',
			name :'u_buyer_id',
			hidden:true,
			hideLabel:true
		},
		{	
			fieldLabel : '选择买家',
			id : 'u_companyBuyer',
			xtype : 'combotree',
			hiddenName : 'look', 
			valueField : 'buyer_id',
			displayField :'companyBuyer_name',
			blankText : '选择买家',
			emptyText:"请选择",
			autoHeight:'true',
			allowBlank : false,
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
			 tree : { 
	                xtype:'treepanel', 
	                rootVisible : false, 
	                autoScroll : true,
	                id:"u_monite_search_canBuyer",
	                firstLoad : true, 
	                loadingText : '加载中...', 
	                loader : new Ext.tree.TreeLoader({
	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	                root : new Ext.tree.AsyncTreeNode({ 
	        		    id : "root",  
	        		    text : "北京康加科技",
	        		    expanded:true//没起作用？
	        		    }), 
	        		tbar:[{  
	                      iconCls: 'icon-expand-all',  
	                      tooltip: '展开',  
	                      handler: function(){ 
	    	           Ext.getCmp('u_monite_search_canBuyer').expandAll();
	    	               },  
	                      scope: this  
	                        }, '-', {  
	                      iconCls: 'icon-collapse-all',  
	                      tooltip: '收缩',  
	                      handler: function(){ 
	    	         Ext.getCmp('u_monite_search_canBuyer').collapseAll(); 
	    	             },  
	                      scope: this  
	                   },new Ext.form.TextField({
	                	   anchor : '60',
	                     id : 'u_monite_search_numberBuyer',
						 allowBlank : true,
	                     emptyText:'快速检索',
						 listeners : {
	                         render: function(f){

	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("u_monite_search_canBuyer"),{
	                                 clearAction : 'expand',
	                                 ignoreFolder:false
	                             });
	                         },
	                       blur : function() {
	                    Ext.getCmp('u_monite_search_numberBuyer').focus(true, true); //第一个textfield获得焦点
	                              }
	                      },
	                  }), '-',{  
	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	                   tooltip: '刷新',  
	                   handler : function() {  
		        	       Ext.getCmp("u_monite_search_numberBuyer").setValue('');
		        	       searchCompany(Ext.getCmp("u_monite_search_canBuyer"),"u_monite_search_numberBuyer");
	                   }  
	                  },'-',{
	                	  text:'查找',
			              icon :  webPath + 'img/icon/search_icon.jpg',
			              tooltip: '搜索',
			              handler: function(){
			            	  searchCompany(Ext.getCmp("u_monite_search_canBuyer"),"u_monite_search_numberBuyer");
			              }
	                  }
			         ],
	                listeners : {
	                			'beforeload' : function(node) {
	                				this.loader.baseParams.companyId = node.id;}
	                 			}
	        		},
	        		listeners:{
	    	            select : function(combo,record,index) {
	    	            	buyer_id = record.attributes.id;
	    	            	//先清空
	    	            	Ext.getCmp("u_buyer_id").setValue();
	    	          		Ext.getCmp("u_buyer_id").setValue(buyer_id);
	    	            }
	    			}
			},
			new Ext.form.Label({
				id:'tip2',
				labelWidth:80,
				hideLabel:true,
				html:'<div aliggn="right"><span style="color:red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;*修改检测码操作前，请确认检测码买家。</span></div>'
			}),	
		{
			fieldLabel :'待修改passwdId',
			id :'passwdId',
			name :'passwd_id',
			hidden:true,
			hideLabel:true
		},
		new Ext.form.RadioGroup({
			fieldLabel: '适用范围类型',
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
							Ext.getCmp("m_companyId").setValue(m_companyId);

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
							Ext.getCmp("m_companyId").setValue(m_companyId);
							Ext.getCmp("m_company").setValue(m_companyName);
							//Ext.getCmp('m_company').setDisabled(true);
							Ext.getCmp('m_company').setDisabled(false);
							Ext.getCmp("m_arrNeNo").setReadOnly(false);
							Ext.getCmp("m_arrNeNo").setValue();
							Ext.getCmp("m_ne").setDisabled(false);
							//获得批次号,查询当前选中得设备
							var passwd_id = Ext.getCmp("passwdId").getValue();
//					    	var batch_no = Ext.getCmp("m_batch_no").getValue();
							
							//重新加载设备
							ne_store.baseParams.companyId=m_companyId;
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
			xtype : 'combotree',
			id : 'm_company',
			fieldLabel : '选择组织',
			hiddenName : 'look', 
			valueField :'company_id',
			displayField :'company_name',
			blankText : '请选择目标组织',
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
			allowBlank : false, 
			emptyText:"请选择",
			autoHeight:'true',
			tree : {
				xtype:'treepanel', 
				rootVisible : false, 
				autoScroll : true,
				id:"m_monite_search_can",
				firstLoad : true, 
				loadingText : '加载中...', 
				expanded:true,//没起作用
				loader : new Ext.tree.TreeLoader({
					url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
					root : new Ext.tree.AsyncTreeNode({ 
	        		    id : "root",  
	        		    text : "北京康加科技",
	        		    expanded:true//没起作用
					}), 
	        		tbar:[
	        			{  
		                	iconCls: 'icon-expand-all',  
		                 	tooltip: '展开',  
		                 	handler: function(){ 
		                 		Ext.getCmp('m_monite_search_can').expandAll();
		                 	},  
		                 	scope: this  
	                  	}, '-', 
	                  	{  
							iconCls: 'icon-collapse-all',  
							tooltip: '收缩',  
							handler: function(){ 
								Ext.getCmp('m_monite_search_can').collapseAll(); 
							},  
							scope: this  
	                  	},
	                  	new Ext.form.TextField({
	                  		anchor : '60',
	                  		id : 'm_monite_search_number1',
	                  		allowBlank : true,
	                  		emptyText:'快速检索',
	                  		listeners : {
	                  			render:function(f){
	                  				this.filter = new QM.ux.TreeFilter(Ext.getCmp("m_monite_search_can"),{
	                  					clearAction : 'expand',
	                  					ignoreFolder: false
	                  				});
	                  			},
	                  			blur : function() {
	                  				Ext.getCmp('m_monite_search_number1').focus(true, true); //第一个textfield获得焦点
	                  			}
	                  		},
	                  	}),'-',
	                  	{  
	                  		icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	                  		tooltip: '刷新',  
	                  		handler : function() {  
	                  			searchCompany(Ext.getCmp('m_monite_search_can'),'m_monite_search_number1');
	                  			Ext.getCmp("m_monite_search_number1").setValue('');
	                  		} 	 
	                  	},'-',
	                  	{
	                  		text:'查找',
	                  		icon :  webPath + 'img/icon/search_icon.jpg',
	                  		tooltip: '搜索',
	                  		handler: function(){
	                  			searchCompany(Ext.getCmp('m_monite_search_can'),'m_monite_search_number1');
	                  		}
	                  	}	
	                ],
                listeners : {    
              	  'beforeload' : function(node) { 
              		  this.loader.baseParams.companyId = node.id;
              	  } 
                } 
          },
          listeners:{
          	//选择树结点设值之前的事件   
          	'beforeselect': function(comboxtree,newNode,oldNode){},   
          	'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
          		var frm = Ext.getCmp("addForm").getForm(); 
          		frm.findField('car_company_id').setValue(newNode.id);
           	},   
              //选择树结点设值之后，并当新值和旧值不相等时的事件
              'afterchange': function(comboxtree,newNode,oldNode){},
              //监听下拉框展开事件
              /*,'expand':function(){
					Ext.getCmp('m_monite_search_number1').focus(true, true);
				}  */
              select : function(combo,record,index) {
            	  	var m_companyid = record.attributes.id;
            	  	var m_company_name = record.attributes.text;
            	  	
            		Ext.getCmp("m_companyId").setValue(m_companyid);
            		
            		var targettype = Ext.getCmp("m_target_type").getValue().inputValue;
            		if(targettype == 1){
            			Ext.getCmp("m_arrNeNo").setValue(m_company_name);
            		}else{
            			/*Ext.getCmp("m_arrNeNo").setValue();
            			Ext.getCmp("m_neId").setValue();
            			Ext.getCmp("m_ne").setValue(); */
            			selected_NeId=[];
            		    selected_NeNo=[];
            			temp = [];
            			temp1 = [];
            			
                		//重新加载设备
                		ne_store.baseParams.companyId=m_companyid;
    					ne_store.load({});
            		}
              }
          }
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
			        		//document.getElementById(selected_id[i]).checked = true;
//			        		document.getElementById(selected_id[i]).class = '666';
//			        		document.getElementById(selected_id[i]).check = 'check';
			        		var expandNode = document.getElementById(selected_id[i]);
			        		if(expandNode){
			        			expandNode.checked = true;
			        		}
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
		        	
		        	var m_arrNeNo_values = Ext.getCmp("m_arrNeNo").getValue();
		        	var m_arrNeNo_selected_id = m_arrNeNo_values.split(",");
		        	for(var i=0;i<m_arrNeNo_selected_id.length;i++){
		        		if( m_arrNeNo_selected_id[i]){
		        			 temp1.push(m_arrNeNo_selected_id[i]);
		        		}
		        		
		        	};
		        	var m_neId_values = Ext.getCmp("m_neId").getValue();
		        	var m_neId_selected_id = m_neId_values.split(",");
		        	for(var i=0;i<m_neId_selected_id.length;i++){
		        		if( m_neId_selected_id[i]){
		        			temp.push(m_neId_selected_id[i]);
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
		          //  Ext.getCmp("m_arrNeNo").setValue(); 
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
		new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'m_remark',
			name :"remark",
			labelSeparator :":",
			regex: /^.{0,150}$/,
			regexText : '不能大于150个字符',
//			emptyText:'不能大于150个字符'
		})
	]
});
//弹窗——修改
var modiWindow = new Ext.Window( {
	title :'检测码修改',
	modal :true,
	autoShow :true,
	autoScroll :true,
	closeAction :'hide',
	width :484,
	height :366,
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
						url : webPath + 'mgr/insureCommandPay_updatePromotionPasswd.action',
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
		{	
			fieldLabel : '选择买家',
			id : 'a_companyBuyer',
			xtype : 'combotree',
			hiddenName : 'buyer_id', 
			valueField : 'buyer_id',
			displayField :'companyBuyer_name',
			blankText : '选择买家',
			emptyText:"请选择",
			autoHeight:'true',
			allowBlank : false,
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
			 tree : { 
	                xtype:'treepanel', 
	                rootVisible : false, 
	                autoScroll : true,
	                id:"monite_search_canBuyer",
	                firstLoad : true, 
	                loadingText : '加载中...', 
	                loader : new Ext.tree.TreeLoader({
	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	                root : new Ext.tree.AsyncTreeNode({ 
	        		    id : "root",  
	        		    text : "北京康加科技",
	        		    expanded:true//没起作用？
	        		    }), 
	        		tbar:[{  
	                      iconCls: 'icon-expand-all',  
	                      tooltip: '展开',  
	                      handler: function(){ 
	    	           Ext.getCmp('monite_search_canBuyer').expandAll();
	    	               },  
	                      scope: this  
	                        }, '-', {  
	                      iconCls: 'icon-collapse-all',  
	                      tooltip: '收缩',  
	                      handler: function(){ 
	    	         Ext.getCmp('monite_search_canBuyer').collapseAll(); 
	    	             },  
	                      scope: this  
	                   },new Ext.form.TextField({
	                	   anchor : '60',
	                     id : 'monite_search_numberBuyer',
						 allowBlank : true,
	                     emptyText:'快速检索',
						 listeners : {
	                         render: function(f){

	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_canBuyer"),{
	                                 clearAction : 'expand',
	                                 ignoreFolder:false
	                             });
	                         },
	                       blur : function() {
	                    Ext.getCmp('monite_search_numberBuyer').focus(true, true); //第一个textfield获得焦点
	                              }
	                      },
	                  }), '-',{  
	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	                   tooltip: '刷新',  
	                   handler : function() {  
		        	       Ext.getCmp("monite_search_numberBuyer").setValue('');
		        	       searchCompany(Ext.getCmp("monite_search_canBuyer"),"monite_search_numberBuyer");
	                   }  
	                  },'-',{
	                	  text:'查找',
			              icon :  webPath + 'img/icon/search_icon.jpg',
			              tooltip: '搜索',
			              handler: function(){
			            	  searchCompany(Ext.getCmp("monite_search_canBuyer"),"monite_search_numberBuyer");
			              }
	                  }
			         ],
	                listeners : {
	                			'beforeload' : function(node) {
	                				this.loader.baseParams.companyId = node.id;}
	                 			}
	        		},
			},
		new Ext.form.Label({
			id:'tip1',
			labelWidth:80,
			hideLabel:true,
			html:'<div aliggn="right"><span style="color:red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;*创建检测码操作前，请确认检测码买家。</span></div>'
		}),	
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
			xtype : 'combotree',
			id : 'company',
			fieldLabel : '选择组织',
			hiddenName : 'company_id', 
			valueField :'company_id',
			blankText : '请选择目标组织',
			displayField :'company_name',
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
//			allowBlank : false,
			emptyText:"请选择",
			autoHeight:'true',
			 tree : { 
	                xtype:'treepanel', 
	                rootVisible : false, 
	                autoScroll : true,
	                id:"monite_search_can",
	                firstLoad : true, 
	                loadingText : '加载中...', 
	                loader : new Ext.tree.TreeLoader({
	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	                root : new Ext.tree.AsyncTreeNode({ 
	        		    id : "root",  
	        		    text : "北京康加科技",
	        		    expanded:true//没起作用？
	        		    }), 
	        		tbar:[{  
	                      iconCls: 'icon-expand-all',  
	                      tooltip: '展开',  
	                      handler: function(){ 
	    	           Ext.getCmp('monite_search_can').expandAll();
	    	               },  
	                      scope: this  
	                        }, '-', {  
	                      iconCls: 'icon-collapse-all',  
	                      tooltip: '收缩',  
	                      handler: function(){ 
	    	         Ext.getCmp('monite_search_can').collapseAll(); 
	    	             },  
	                      scope: this  
	                   },new Ext.form.TextField({
	                	   anchor : '60',
	                     id : 'monite_search_number1',
						 allowBlank : true,
	                     emptyText:'快速检索',
						 listeners : {
	                         render: function(f){

	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_can"),{
	                                 clearAction : 'expand',
	                                 ignoreFolder:false
	                             });
	                         },
	                       blur : function() {
	                    Ext.getCmp('monite_search_number1').focus(true, true); //第一个textfield获得焦点
	                              }
	                      },
	                  }), '-',{  
	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	                   tooltip: '刷新',  
	                   handler : function() {  
	                	   searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
	        	       Ext.getCmp("monite_search_number1").setValue('');
	                   }  
	                  },'-',{
	                  text:'查找',
			              icon :  webPath + 'img/icon/search_icon.jpg',
			              tooltip: '搜索',
			              handler: function(){
			            	 searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
		                  }
		               }	
			         ],
	                listeners : {
	                			'beforeload' : function(node) {
	                				this.loader.baseParams.companyId = node.id;}
	                 			}
	        		},

          listeners:{
          	//选择树结点设值之前的事件   
          	'beforeselect': function(comboxtree,newNode,oldNode){},   
          	'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
          		var frm = Ext.getCmp("addForm").getForm(); 
          		frm.findField('car_company_id').setValue(newNode.id);
          	},   
          	//选择树结点设值之后，并当新值和旧值不相等时的事件
          	'afterchange': function(comboxtree,newNode,oldNode){},
          	//监听下拉框展开事件
          	/*,'expand':function(){
				Ext.getCmp('monite_search_number1').focus(true, true);
			}  */
          	select : function(combo,record,index) {
			  	left_company_id = record.attributes.id;
				Ext.getCmp("company_id").setValue(left_company_id);
				
				var a_target_type = Ext.getCmp("a_target_type").getValue().inputValue;
				if(a_target_type == 1){
					Ext.getCmp("a_arrNeNo").setValue(record.attributes.text);
				}else{
					//重新加载设备
					ne_store.baseParams.companyId=left_company_id;
					ne_store.load({});
				}
          	}
          }
		},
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
			fieldLabel:'每批检测码数',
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
	title : '检测码新增',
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
					this.disable ();
					addForm_command.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/insureCommandPay_addPromotionPasswd.action',
						success : function(form, action) {
							var msg  = action.result.msg;
							Ext.Msg.alert('提示',msg);
							addWindow_command.hide();
							reloadData();
						},
						failure : function(form, action) {
							var result = action.result;
//							addWindow_command.form.reset();
							if(result){
								var flag = result.msg;
								Ext.Msg.alert('提示', flag);
							}else{
								var _batch_no=Number(Ext.getCmp("batch_no_add").getValue());
								var _batch_count=Number(Ext.getCmp("a_batch_count").getValue());
								if(_batch_count*_batch_no>5000){
									Ext.Msg.alert('提示', "一次生成检测码数量过多，请"+(_batch_count*_batch_no)/5000+"分钟之后刷新查看");
								}
								
							}
//							addWindow_command.hide();
						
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
				var save_win_btn=Ext.getCmp("reverse_save");
				if(save_win_btn && save_win_btn.disabled ){
					save_win_btn.enable();
				}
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
		renderTo : 'insure_command_pay',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [
			{
				id:'west_panel',
				region : 'west',
				width : 300,
				collapsible : true,
//				collapsed :true,//默认加载时，左侧布局为折叠状态,用于树
				layout : 'fit',
				split:true,
				items : [ vendor_tree_sheet ]//treepanel
			},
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
	var save_win_btn=Ext.getCmp("reverse_save");
	if(save_win_btn && save_win_btn.disabled ){
		save_win_btn.enable();
	}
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
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=marketing/insure_command_pay.jsp',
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
