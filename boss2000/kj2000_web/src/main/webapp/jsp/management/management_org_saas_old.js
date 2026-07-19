//var  viewSizeObj = Ext.getBody().getViewSize();
//var  c_width = viewSizeObj.width;
//var  c_height = viewSizeObj.height;
var c_width = '';
var c_height = '';
var  voltage_nextPageType = '';
var file_btn='';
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

var car_company_id;
var car_company_name;

//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	if(record.data.enable_status == 2){
		abnt = "开启";
	}else{
		abnt = "关闭";
	}
	return	'<a href="javascript:void(0)" onclick="status_on_off(\'' 
				+ record.data.enable_status + '\', \'' 
				+ record.data.saas_id + '\')">'+abnt+'</a>';
};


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
		url : webPath + 'mgr/orgUser_findSaaSById.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		},  
		[ {
			name : 'saas_id'
		},{
			name : 'company_id'
		}, {
			name : 'company_name'
		}, {
			name : 'wx_app_id'
		},{
			name : 'wx_app_secret'
		},{
			name : 'domain_name'
		},{
			name : 'icp_no'
		}, {
			name : 'copyright'
		}, {
			name : 'host_url'
		}, {
			name : 'welcome_msg'
		}
		//,{
//			name : 'company_logo'
		//}
		,{
			name : 'welcome_img'
		}, {
			name : 'saas_logo'
		}, {
			name : 'access_token'
		}, {
			name : 'saas_type'
		}, {
			name : 'saas_name'
		},  {
			name : 'wx_qr_url'
		},{
			name : 'if_status_url'
		} ,{
			name : 'if_qr_url'
		},{
			name : 'if_report_url'
		},{
			name : 'saas_tel'
		},{
			name : 'user_notice'
		},{
			name : 'user_help'
		},{
			name : 'enable_status'
		},{
			name : 'status'
		},{
			name : 'create_by'
		},{
			name : 'create_date'
		},{
			name : 'remark'
		},{
			name : 'file_name'
		},{
			name : 'file_context'
		} ]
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
//表——内部结构
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	selectModelForChoice_stat,
	new Ext.grid.PageRowNumberer({
		header:'',
		width : 35
	}),
	{
		header : "saas_id",
		width : 80,
		hidden : true,
		dataIndex : 'saas_id'
	},{
		header : "组织id",
		width : 80,
		hidden : true,
		dataIndex : 'company_id'
	}, {
		header : "组织名称",
		width : 180,
		dataIndex : 'company_name'
	}, {
		header : "微信ID",
		width : 120,
		dataIndex : 'wx_app_id'
	}, {
		header : "微信密钥",
		width : 120,
		dataIndex : 'wx_app_secret'
	}
	, {
		header : "域名",
		width : 120,
		dataIndex : 'domain_name'
	}, {
		header : "ICP备案号",
		width : 80,
		dataIndex : 'icp_no'
	}, {
		header : "版号",
		width : 120,
		dataIndex : 'copyright'
	}, {
		header : "访问路径",
		width : 160,
		dataIndex : 'host_url'
	}, {
		header : "关注欢迎消息",
		width : 160,
		dataIndex : 'welcome_msg'
	}
	, {
		header : "关注欢迎图片",
		width : 120,
		dataIndex : 'welcome_img'
	}, {
		header : "公司logo",
		width : 120,
		dataIndex : 'saas_logo'
	}, {
		header : "存放token",
		width : 80,
		dataIndex : 'access_token'
	}, {
		header : "SaaS类型",
		width : 80,
		dataIndex : 'saas_type',
		renderer:function(value){
			if(value=='1'){
				return "普通saas";
			}else if(value=='2'){
				return "接口定制saas";
			}else if(value=='3'){
				return "微信开放平台";
			}
		}
	}, {
		header : "文件名",
		width : 100,
		dataIndex : 'file_name'
	},  {
		header : "文件内容",
		width : 120,
		dataIndex : 'file_context'
	},  {
		header : "租户名称",
		width : 130,
		dataIndex : 'saas_name'
	}, {
		header : "saas微信关注二维码",
		width : 80,
		dataIndex : 'wx_qr_url'
	} , {
		header : "状态接口回调地址",
		width : 80,
		dataIndex : 'if_status_url'
	} , {
		header : "二维码接口回调地址",
		width : 80,
		dataIndex : 'if_qr_url'
	} , {
		header : "报告接口回调地址",
		width : 80,
		dataIndex : 'if_report_url'
	} , {
		header : "用户电话",
		width : 80,
		dataIndex : 'saas_tel'
	} , {
		header : "用户须知",
		width : 80,
		dataIndex : 'user_notice'
	}, {
		header : "用户帮助",
		width : 80,
		dataIndex : 'user_help'
	}, {
		header : "状态",
		width : 70,
		dataIndex : 'enable_status',
		renderer:function(value){
			if(value=='1'){
				return "可用";
			}else if(value=='2'){
				return "禁止";
			}
		}
	}, {
		header : "微信开放平台服务状态",
		width : 120,
		dataIndex : 'status',
		renderer:function(value){
			if(value=='1'){
				return "已开通";
			}else if(value=='0'){
				return "未开通";
			}
		}
	}, {
		header : "备注",
		width : 100,
		dataIndex : 'remark'
	},
	{
  		header: "操作",
  		dataIndex:"detail",
  		width:150,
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
		new Ext.form.TextField({
			 id : "company_name_s",
			 width : 150,
			 emptyText : '组织名称',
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
				data : [['1','作废'],['2','可用']]
			}),
			editable : false,
			labelWidth : 80,
			fieldLabel : '状态',
			width : 100,
			displayField : "name",
			valueField : "id",
			mode : "local",
			emptyText : "状态",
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

//新增按钮	
var add_btn=new Ext.Button({		
	text : '配置',
	id:'command_add',
	iconCls :'silk-add',
	width :button_width,
	handler : function(item) {
		
		addSaas_win.init();
		addSaas_win.show();
	}
});
//修改按钮
var mod_btn=new Ext.Button({
	text : '修改',
	id :'command_modify',
	iconCls :'silk-application-edit',
	width :button_width,
	handler : function(item) {
		//modiform.form.reset();
		
		selected_NeId=[];
	    selected_NeNo=[];
		temp = [];
		temp1 = [];
		
		var selArray = selectModelForChoice_stat.getSelections();
	    var firSel = selArray[0];
	    if (selArray.length == 1) {
	    	saas_edit_win.init(selArray);
			//获得待修改ID,并设置进框中
	    	var saas_id = firSel.get("saas_id");
	    	var saas_type = firSel.get("saas_type");
	    	if(saas_type == 2){
	    		Ext.getCmp("u_saas_type").setValue(2);
	    	}else if(saas_type == 3){
	    		Ext.getCmp("u_saas_type").setValue(3);
	    	}else if(saas_type == 1){
	    		Ext.getCmp("u_saas_type").setValue(1);
	    	}
	    	
	    	var status = firSel.get("status");
	    	console.log(status);
	    	if(status == 1){
	    		Ext.getCmp("status_u").setValue(1);
	    	}else if(status == 0){
	    		Ext.getCmp("status_u").setValue(0);
	    	}
	    	
	    	Ext.getCmp("u_saas_id").setValue(saas_id);
			Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_stat.getSelected());	//将选中得数据，加入到表单中
			saas_edit_win.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		};
	}
});
//作废按钮
var on_btn=new Ext.Button({
	text : '删除',
	id:'command_invalid',
	iconCls :'silk-delete',
	width :button_width,
	handler : function(item) {
		if(selectModelForChoice_stat.hasSelection()){
			var record = selectModelForChoice_stat.getSelections()[0];
			var saas_id = record.get("saas_id");
			var enable_status = record.get("enable_status");
				Ext.Msg.confirm('确认','是否删除所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/orgUser_deleteSaaSById.action',
							params : {'saas_id':saas_id},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								reloadData();
							}
						});
					}
				});
		}else{
			Ext.Msg.alert('警告', '请选择一条数据！');
		}
	}
});
//附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [add_btn,mod_btn,on_btn,]  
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
	expandPath3(node,treepanel,'west_panel',1);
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
				items : [ vendor_tree_sheet ]//treepanel//  
			},
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
//				layout: {
//					
//			        align: 'middle',
//			        pack: 'center',
//			        type: 'hbox'
//				},
				defaults:{
					 bodyStyle: 'padding:10px 50px;'
				},
//				height : c_height,
				items : [addForm_command]//choiceTable_stat
			} 
		]
	});
	//设置按钮隐现状态
//	initButton();
//	checkResource();
});

function reloadData(){


	
//	choiceStore_stat.load({});
	limitQuery('search_btn',choiceStore_stat);
	loadForm(car_company_id);
	
}

//---------------------以下都是方法---------------------
function reloadData1(){
//	var use_status = '' ;
	var enableStatus = '' ;
//	[['2','可用'],['3','已用'],['1','作废']]
	var status = Ext.getCmp("enable_status_s").getValue();
	var company_name = Ext.getCmp("company_name_s").getValue();
	if(status != null && status != ''){
		if(status == 1){
			enableStatus = 2;
		};
		if(status == 2){
			enableStatus = 1;
		};
	};
	choiceStore_stat.baseParams={
		'nextPageType' : voltage_nextPageType,
		'company_id':car_company_id,
		'company_name':company_name,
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
//function reloadDataInit(){
//	choiceStore_stat.baseParams={
//		'nextPageType' : voltage_nextPageType,
//		'startDate' : '',
//		'endDate' : '',
//		start:0,
//		limit:page_size
//	 };
//	 choiceStore_stat.load({});
//}
function resetForm(){
	Ext.getCmp("enable_status_s").setValue();
	Ext.getCmp("company_name_s").setValue();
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
//状态开关
function status_on_off(enable_status,saas_id){
	var estatus;
	if(enable_status == 1){
		estatus = 2;
	}else if(enable_status == 2){
		estatus = 1;
	}
	// 直接控制开关状态
	  Ext.Ajax.request({
          url: webPath + 'mgr/orgUser_updSaasTenantStatus.action',
          params: {
				'enable_status':estatus,
				'saas_id':saas_id
          },
          success: function (request,action) {
              var json = Ext.util.JSON.decode(request.responseText);;
              var msg = json.msg;
              Ext.Msg.alert('提示',msg);
              reloadData();
          },
          failure: function () {
              Ext.Msg.show({
                  title: '错误提示',
                  msg: '修改时发生错误!',
                  buttons: Ext.Msg.OK,
                  icon: Ext.Msg.ERROR
              });
          }
      });
}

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
	
	if(command_add){command_add.hide();};
	if(command_modify){command_modify.hide();};
	if(command_invalid){command_invalid.hide();};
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
