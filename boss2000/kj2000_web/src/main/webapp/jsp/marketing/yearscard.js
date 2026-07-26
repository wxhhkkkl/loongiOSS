var c_width = '';
var c_height = '';
var voltage_nextPageType = '';
var button_width = '60';

var a_company_id = '';	//增加表单中，选中的树的节点的id

var update_company_id = '';		//修改时选中的那条数据的company_id
var update_company_name = '';	//修改时选中的那条数据的company_name

var m_companyId = '';		//修改时,新选中得组织的id
var m_companyName = '';		//时,新选中得组织的名称

var selected_NeId = [];	//临时id数组
var selected_NeNo = [];	//临时no数组
var temp_ID = []; 		//获取已经选中得设备id	
var temp_NO = []; 		//获取已经选中得设备名字


//使用记录
function yearcardUse(batch_no,passwd_val,use_status,yearcard_detail_id){
//	if(!passwd_val || use_status == 0){
//		Ext.Msg.alert('提示', '无使用记录。');
//		return ;
//	}
	yearcard_use.init(yearcard_detail_id);
	yearcard_use.show();
};
//**************根据批次号查询设备数据***************
var pici_ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/statMrg_getNeByYearCardId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});
//**************所有设备数据*********************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findNeByCompanyId.action'}),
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
//*************************************************以下：表区域*****************************************************
//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/statMrg_findYearCard.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		},  
		[
			{
				name : 'yearcard_id'
			},
			{
				name : 'batch_no'
			},
			{
				name : 'buyer_id'
			},
			{
				name : 'buyer_company_name'
			},
			{
				name : 'batch_cnt'
			},
			{
				name : 'enable_status'	// 0禁止  1使能
			},
			{
				name : 'remark'
			},
			{
				name : 'validity_period'
			},
			{
				name : 'target_type'
			},
			{
				name : 'start_time'
			},
			{
				name : 'end_time'
			},
			{
				name : 'yearcard_type'
			},
		]
	)
});
//表——复选框
var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//表——详情/关联设备——数据源
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) {
	return	'<a href="javascript:void(0)" onclick="detail_open(\'' 
				+ record.data.batch_no + '\', \'' 
				+ record.data.company_id + '\', \''
				+ record.data.yearcard_type + '\', \''
				+ record.data.yearcard_id + '\')">详情</a>'
				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="ne_open(\'' 
				+ record.data.batch_no + '\', \''
				+ record.data.company_id + '\', \''
				+ record.data.enable_status + '\', \''
				+ record.data.yearcard_id + '\')">适用范围</a>';
};
//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	selectModelForChoice_stat,
	//组件2：序号
	new Ext.grid.RowNumberer(),
	{
  		header : "买家名称",
  		width : 180,
  		dataIndex : 'buyer_company_name',
  	},
//	{
//  		header : "组织id(隐藏)",
//  		width : 180,
//  		hidden:true,
//  		dataIndex : 'company_id',
//  	},
//  	{
//  		header : "组织",
//  		width : 150,
//  		dataIndex : 'company_name',
//  	},
  	{
  		header : "年卡类型",
  		width : 80,
  		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
  			var yearcard_type = cellmeta.json.yearcard_type;
  			if(yearcard_type == 1){
  				return '记名计次卡';
  			}else if(yearcard_type == 2){
  				return '不记名计次卡';
  			}else if(yearcard_type == 3){
  				return '无限卡';
  			};
  		},
  		dataIndex : 'yearcard_type'
  	},
  	{
		header : "适用范围",
		width : 60,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			var target_type = cellmeta.json.target_type;
			if(target_type == 1){
				return '组织';
			}else{
				return '设备';
			};
		},
		dataIndex : 'target_type'
	},
	{
		header : "年卡ID(隐藏)",
		width : 180,
		hidden : true,
		dataIndex : 'yearcard_id',
	},
	{
		header : "批次号",
		width : 125,
		dataIndex : 'batch_no',
  	},
  	{
  		header : "年卡个数",
  		width : 63,
  		dataIndex : 'batch_cnt',
  	},
  	{
		header : "状态",
		width : 52,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			var enable_status = cellmeta.json.enable_status;
			if(enable_status == 1){
				return '可用';
			}else{
				return '不可用';
			};
		},
		dataIndex : 'enable_status'
	},
  	{
  		header : "使能状态（隐藏）",	
  		width : 180,
  		hidden:true,
  		dataIndex : 'enable_status',
  	},
  	{
  		header : "有效期",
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
  		header : "开始-结束时间",
  		width : 180,
  		hidden:true,
  		dataIndex : 'validity_period',
  	},
  	{
  		header : "备注",
  		width : 160,
  		dataIndex : 'remark',
  	},
  	{
		header: "操作",
		dataIndex:"detail",
		width:150,
		renderer:columnRender
	},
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
				id : "s_batchNo",
				width : 160,
				emptyText : '批次号',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.TextField({
				id : "s_passwdVal",
				width : 150,
				emptyText : '年卡密钥',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),'-',
			new Ext.form.ComboBox({
				fieldLabel : '状态',
				id : 's_enableStatus',
				valueField : "id",
				displayField : "name",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['2','可用'],['1','不可用']]
				}),
				width : 100,
				labelWidth : 80,
				lazyInit :true,
				editable : false,
				mode : "local",
//				value:0,//默认值
				emptyText : "年卡状态",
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

//--------------以下：表工具--------------
//新增按钮	
var add_btn=new Ext.Button({		
	text : '新增',
	id :'yearcard_add',
	iconCls :'silk-add',
	width :button_width,
	handler : function(item) {
		addYearcard_win.init();
		addYearcard_win.show();
	}
});
//修改按钮
var mod_btn=new Ext.Button({
	text : '修改',
	id :'yearcard_modify',
	iconCls :'silk-application-edit',
	width :button_width,
	handler : function(item) {
		modiform.form.reset();
		
		selected_NeId=[];
		selected_NeNo=[];
		temp_ID = [];
		temp_NO = [];

	    var selArray = selectModelForChoice_stat.getSelections();
	    var firSel = selArray[0];
	    
	    if (selArray.length == 1) {
	    	Ext.getCmp("modi_form").getForm().loadRecord(selectModelForChoice_stat.getSelected());	//将选中得数据，加入到表单中
	    	
	    	
	    	var enable_status = firSel.json.enable_status;//作废？0禁止/1使能
	    		//设置状态值
	    		Ext.getCmp("m_enable_status").setValue(enable_status);
	    		console.log(firSel.json);
	    		Ext.getCmp("u_yearcard_type").setValue(firSel.json.yearcard_type);
	    		Ext.getCmp("u_buyer_id").setValue(firSel.json.buyer_id);
	    		Ext.getCmp("u_companyBuyer").setValue(firSel.json.buyer_company_name);
		    	
	    		//获得待修改ID,并设置进框中
		    	var yearcardId = firSel.json.yearcard_id;
		    	Ext.getCmp("m_yearcard_id").setValue(yearcardId);
		    	
//		    	update_company_id = firSel.json.company_id;		//获得待修改组织id
//		    	update_company_name = firSel.json.company_name;	//获得待修改组织name
//		    	Ext.getCmp("m_company").setValue(update_company_name);	//获得回显company_name，把他设置进公司公司树文本显示框
//		    	Ext.getCmp("m_gongsiID").setValue(update_company_id);	//获得回显，把他设置进公司id文本框，这个文本框写入回显的id用于传往后台
		    	Ext.getCmp('m_target_type').setValue(firSel.json.target_type);	//回显当前数据是组织还是设备
		    	
		    	Ext.Ajax.request({
		    		url : webPath + 'mgr/statMrg_findYearCardScope.action',
		    		params : {'yearcard_id' : yearcardId},
			    	success:function(request,options){
			    		var json = Ext.util.JSON.decode(request.responseText);
			    		if(json && json.data){
			    			var resList = json.data;
			    			var idArr = [];
			    			var nameArr = [];
			    			Ext.getCmp('m_company').enable();
			    			if(firSel.json.target_type=="1"){
			    				if(resList.length>0){
			    					update_company_id = resList[0].company_id;		//获得待修改组织id
				    		    	update_company_name = resList[0].company_name;//获得待修改组织name
			    				}
			    				idArr.push(update_company_id);
			    				nameArr.push(update_company_name);
					    		Ext.getCmp('m_ne').disable(true);
			    				Ext.getCmp("m_company").setValue(update_company_name);
					    		Ext.getCmp("m_gongsiID").setValue(update_company_id);
			    			}else if(firSel.json.target_type=="2"){
			    				for(var i=0;i<resList.length;i++){
				    				idArr.push(resList[i].ne_id);
				    				nameArr.push(resList[i].ne_no);
				    			}
			    				Ext.getCmp('m_ne').enable();
			    				Ext.getCmp('m_ne').setValue(nameArr);		//将选中的设备no，回显在设备下拉框中。
			    				Ext.getCmp('m_neId').setValue(idArr);		//将选中的设备id，回填在传往后台的文本框中。
			    			}
			    			console.log(nameArr);
			    			Ext.getCmp("m_arrNeNo").setValue(nameArr);	//回显到展示所选栏中
			    		}
			    		
			    	}
			    });
		    	
		    	var st = firSel.get("validity_period").split("~")[0];	//获得开始时间
		    	var et = firSel.get("validity_period").split("~")[1];	//获得结束时间
	    		Ext.getCmp('m_starttime').setValue(st);
	    		Ext.getCmp('m_endtime').setValue(et);
				modiWindow.show();
//	    	}else{
//	    		Ext.Msg.alert('警告', '当前数据已作废，不可修改！');
//	    	}
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		}
	}
});
//作废按钮
var on_btn=new Ext.Button({
	text : '作废',
	id :'yearcard_invalid',
	iconCls :'silk-delete',
	width :button_width,
	handler : function(item) {
		if(selectModelForChoice_stat.hasSelection()){
			var record = selectModelForChoice_stat.getSelections()[0];
			var yearcard_id = record.get("yearcard_id");
			var enable_status = record.get("enable_status");
			if(enable_status != 0){
				Ext.Msg.confirm('作废确认','是否作废所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/statMrg_cancellationYearCard.action',
							params : {'yearcard_id':yearcard_id,"enable_status":0},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								reloadDataByNode(car_company_id);
							}
						});
					}
				});
			}else{
				Ext.Msg.alert('警告', '所选已不可用，不可再次作废！');
			}
		}else{
			Ext.Msg.alert('警告', '请先选择数据！');
		}
	}
});
//分发按钮
var dist_btn = new Ext.Button({
	text : '分发',
	id :'yearcard_distribute',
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
	    		Ext.Msg.alert('警告', '当前所选已不可用，不可分发！');
	    	}
	    } else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		};
	}
});
//导出按钮
var exp_btn=new Ext.Button({	
	text : '导出',
	id :'yearcard_export_main',
	iconCls :'exporticon',
	width :button_width,
	handler : function(item) {
		var count=choiceTable_stat.getStore().getCount();
		if(count<1){
			Ext.Msg.alert('提示', '无数据');
			return;
		}
		var start = 0;
		var param = choiceStore_stat.baseParams;
		
		param.start = start;
		
		var url =  webPath + 'mgr/statMrg_exportYearCard.action?';
		
		for(name in param){
			url = url+'&'+name+"="+encodeURIComponent(param[name]);
		}
		window.location.href =url;
		
//		var start = 0;
//		window.location.href =  webPath + 'mgr/statMrg_exportYearCard.action?'
//		+ '&batch_no=' + batch_no
//		+ '&isQueryChildren=' + isQueryChildren
//		+ '&use_status=' + use_status
//		+ '&enable_status=' + enable_status
//		+ '&start=' + start;
	}
});
//附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [add_btn,mod_btn,on_btn,dist_btn,exp_btn]  
});
//--------------以上：表工具--------------
//*************************************************以上：表*****************************************************

//*************************************************以下：左侧树*****************************************************
//左侧树——数据源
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
//--------------------以下：左侧树工具-------------------
//左侧树——动态加载根节点
var vendor_root = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技有限公司"  
});
//左侧树——上部按钮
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
    }),
    '-', 
    { 
    	icon :  webPath + 'img/icon/search_icon.jpg',
    	tooltip: '搜索',
    	handler: function(){
    		searchCompany(treepanel);
    	}
    }
];
//--------------------以上：树工具-------------------
//左侧树——填充
var treepanel = new Ext.tree.TreePanel({  
	root : vendor_root,  
    loader : tree_vendor_loader,
	height : c_height,
	
    border : true,		//表框  
    animate : true,		//动画效果  
    autoScroll: true,	//自动滚动条  
    collapsible: false, 
    rootVisible: false, //根节点是否可见  
    tbar:vendor_tree_tbar//按钮
}); 
//左侧树——点击事件提示
treepanel.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
});
//左侧树——点击事件
treepanel.addListener('click',function(node, e){
	car_company_name = node.text;
	car_company_id = node.id;
	car_nextPageType = 'treesearch';
	reloadDataByNode(node);
});	

//左侧树——框架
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


//↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓-以下：表单+弹窗-↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓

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
								searchCompany(Ext.getCmp("r_monite_search_can"),"r_monite_search_number1");
							} 	 
						},'-',
						{
							text:'查找',
							icon :  webPath + 'img/icon/search_icon.jpg',
							tooltip: '搜索',
							handler: function(){
								searchCompany(Ext.getCmp("r_monite_search_can"),"r_monite_search_number1");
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
	//			//选择树结点设值之前的事件   
	//			'beforeselect': function(comboxtree,newNode,oldNode){},   
	//			'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
	//				var frm = Ext.getCmp("addForm").getForm(); ?????
	//				frm.findField('car_company_id').setValue(newNode.id);????
	//			},   
	//			//选择树结点设值之后，并当新值和旧值不相等时的事件
	//			'afterchange': function(comboxtree,newNode,oldNode){},
	//			select : function(combo,record,index) {
	//				var r_companyId = record.attributes.id;
	//				var r_companyName = record.attributes.text;
	//				
	//				Ext.getCmp("r_company_id").setValue(r_companyId);
	//				Ext.getCmp("r_arrNeNo").setValue(r_companyName); 
	//			}
			}
		},
	]
});
//弹窗——分发
var rentWindow = new Ext.Window({
	title :'年卡分发',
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
						url : webPath + 'mgr/statMrg_distributionYearCardId.action',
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
rentWindow.add(rentform);//将分发表单，存入分发弹窗中
//----------------------------以上是分发--------------------------


//----------------------------以下是修改-------------------------
//表单——修改
var modiform = new Ext.FormPanel({
	id :'modi_form',
	formid :'modiform',
	frame :true,
	width :'auto',
	height :'auto',
	method :'POST',
	bodyStyle :'padding: 5px 5px 0',
	labelWidth :100,
	labelAlign :'left',
	buttonAlign :'left',
	defaultType :'textfield',
	defaults : {
		anchor :'0',
		width :90
	},
	items : [
		{
			fieldLabel :'待修改enable_status（隐藏）',
			id :'m_enable_status',
			name :'enable_status',
			hidden:true,
			hideLabel:true
		},
		{
			fieldLabel :'待修改yearcard_id（隐藏）',
			id :'m_yearcard_id',
			name :'yearcard_id',
			hidden:true,
			hideLabel:true
		},
		new Ext.form.RadioGroup({
			fieldLabel: '年卡类型',
			id:'u_yearcard_type',
			width: 'auto',
			disabled :true,
			items: [
					{
						name: 'yearcard_type',
						inputValue: '1',
//						id:'yearcard_k1',
						width: 20,
						boxLabel: '记名计次卡'
					}, 
					{
						name: 'yearcard_type',
						inputValue: '2',
						width: 20,
						boxLabel: '不记名计次卡'
					},{
						name: 'yearcard_type',
						inputValue: '3',
						width: 20,
						boxLabel: '无限卡'
					}
				]
		}),
		{
			fieldLabel :'待修改buyer_id（隐藏）',
			id :'u_buyer_id',
			name :'u_buyer_id',
			allowBlank : false,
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
		                      scope: this,
		                      handler: function(){ 
		                    	  Ext.getCmp('u_monite_search_canBuyer').expandAll();
		    	              }
	                      }, 
	                      '-', 
	                      {  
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
			html:'<div aliggn="right"><span style="color:red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;*修改年卡操作前，请确认年卡类型。</span></div>'
		}),	
		new Ext.form.RadioGroup({
			id:"m_target_type",
			fieldLabel: '适用范围类型',
			width: 'auto',
			items: [
				{
					name: 'target_type',
					inputValue: '1',
					id:'c_k1',
					width: 30,
					boxLabel: '组织',
					handler:function(){
						if(this.checked){
							Ext.getCmp("m_arrNeNo").setReadOnly(true);
							
							//清空展示框，并重新赋值当前组织名称
				    		//Ext.getCmp("m_arrNeNo").setValue();	//清空展示框
							Ext.getCmp("m_arrNeNo").setValue(update_company_name);
							//Ext.getCmp("m_gongsiID").setValue();//清空传往后台的公司id文本框
							Ext.getCmp("m_gongsiID").setValue(update_company_id);
							Ext.getCmp("m_neId").setValue();	//清空传往后台的选中设备的id显示框
				    		Ext.getCmp('m_ne').clearValue();	//清空设备下拉框展示
				    		Ext.getCmp('m_ne').disable(true);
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
							Ext.getCmp("m_arrNeNo").setReadOnly(false);
							//Ext.getCmp("m_arrNeNo").setValue();
							//如果target_type再次点击设备选项时，要把最初回显的那个组织id再写回去
							Ext.getCmp("m_company").setValue(update_company_name);
					    	//获得回显company_id，把他设置进公司id文本框，这个文本框写入回显的id用于传往后台
					    	Ext.getCmp("m_gongsiID").setValue(update_company_id);
							//点击设备,公司下拉可用
							Ext.getCmp("m_company").setDisabled(false);
////							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
////							Ext.getCmp("company").setValue(l_company_name);
////							Ext.getCmp("company_id").setValue(l_company_id);
//							//点击设备,设备下拉可用并将显示清空
							//Ext.getCmp("m_neId").setValue();
							Ext.getCmp("m_ne").setDisabled(false);
							//Ext.getCmp("m_ne").setValue();
							//重新加载设备
							reLoadNe(update_company_id);
							Ext.getCmp('m_ne').setValue();		//将选中的设备no，回显在设备下拉框中。
		    				Ext.getCmp('m_neId').setValue();		//将选中的设备id，回填在传往后台的文本框中。
		    				Ext.getCmp("m_arrNeNo").setValue();	//回显到展示所选栏中
							
							
							//获得原来选中的设备
							var yearcardId = Ext.getCmp("m_yearcard_id").getValue();
					    	pici_ne_store.load({
					    		params : {'yearcard_id' : yearcardId},
						    	callback: function(records, options, success){
						    		if(success){
						    			for(var i=0;i<records.length;i++){
						    				selected_NeId.push(records[i].data.ne_id);	
						    				selected_NeNo.push(records[i].data.ne_no);
						    				//reLoadNeBypici(selected_NeId,selected_NeNo);
						    			};
						    			Ext.getCmp('m_ne').setValue(selected_NeNo);		//将选中的设备no，回显在设备下拉框中。
					    				Ext.getCmp('m_neId').setValue(selected_NeId);		//将选中的设备id，回填在传往后台的文本框中。
					    				Ext.getCmp("m_arrNeNo").setValue(selected_NeNo);	//回显到展示所选栏中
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
			xtype : 'combotree',
			id : 'm_company',
			fieldLabel : '选择组织',
			hiddenName : 'look', 
			valueField :'company_id',
			blankText : '请选择目标组织',
			displayField :'company_name',
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
//			allowBlank : true, 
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
	                  	}, 
	                  	'-', 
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
	                  		}
	                  	}),
	                  	'-',
	                  	{  
	                  		icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	                  		tooltip: '刷新',  
	                  		handler : function() {  
	                  			searchCompany(Ext.getCmp("m_monite_search_can"),"m_monite_search_number1");
	                  			Ext.getCmp("m_monite_search_number1").setValue('');
	                  		} 	 
	                  	},
	                  	'-',
	                  	{
	                  		text:'查找',
	                  		icon :  webPath + 'img/icon/search_icon.jpg',
	                  		tooltip: '搜索',
	                  		handler: function(){
	                  			searchCompany(Ext.getCmp("m_monite_search_can"),"m_monite_search_number1");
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
	        	/*'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
	        		var frm = Ext.getCmp("addForm").getForm(); 
	                frm.findField('car_company_id').setValue(newNode.id);
	        	},   */
	            //选择树结点设值之后，并当新值和旧值不相等时的事件
	            'afterchange': function(comboxtree,newNode,oldNode){},
	            'select' : function(combo,record,index) {
	        		m_companyId = record.attributes.id;
	            	m_companyName = record.attributes.text;
	            	//Ext.getCmp("m_gongsiID").setValue();
	          		Ext.getCmp("m_gongsiID").setValue(m_companyId);
	            	//先清空
	          		var a_target_type = Ext.getCmp("m_target_type").getValue().inputValue;
	        		if(a_target_type == 1){
//		          		Ext.getCmp("m_arrNeNo").setValue();
		          		Ext.getCmp("m_arrNeNo").setValue(m_companyName);
	        		}else{
	        			//重新加载设备
						reLoadNe(m_companyId);
	        		}
	            }
			}
		},
		{
			fieldLabel :'传往后台得公司id（隐藏）',
			id :'m_gongsiID',
			name :'company_id',
			readOnly  : true,
			hidden:true,
			hideLabel:true
		},
		{	
			fieldLabel :'待修改得设备id框（隐藏）',
			id :'m_neId',
			name :'ne_Wid',
			readOnly  : true,
			hidden:true,
			hideLabel:true
		},
		{
			xtype: 'combo',
		    fieldLabel:'选择设备',
		    id:'m_ne',
		    name:'multiselect',
		    store:ne_store,
		    valueField:'ne_id',
		    displayField:'ne_no',
		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input name="{[values.ne_id]}" id="{[values.ne_id]}"   type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
		    mode:'local',
		    triggerAction:'all',
		    frame:true,
		    typeAhead: true,
		    selectOnFocus:true,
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
	                	temp_ID.push(ne_id);
	 		            temp_NO.push(ne_no);
	                }else{
	                	temp_ID.remove(ne_id);
	                	temp_NO.remove(ne_no);
	                };
	                this.setValue(temp_NO.join());
		            this.value=temp_ID.join();
		            this.fireEvent('select', this, record, index);
	                
		            //将选中的设备ne_id，存入设备展示框中
		            Ext.getCmp("m_neId").setValue(temp_ID);
		            //Ext.getCmp("m_arrNeNo").setValue(); 
		            console.log(temp_NO);
		            Ext.getCmp("m_arrNeNo").setValue(temp_NO);
		        }
		    },
		    listeners:{
		        expand:function(combo) {
		        	//原所有选中的数据的设备id
		        	var values = Ext.getCmp("m_neId").getValue();	
		        	if(values != ""){
			        	//回显勾选
			        	var selected_id = values.split(",");
			        	for(var i=0;i<selected_id.length;i++){
			        		if(document.getElementById(selected_id[i])){
			        			document.getElementById(selected_id[i]).checked = true;
			        		}
			        	}
		        	}
		        }
		    }
		},
		new Ext.form.DateField({
			fieldLabel : '有效期',
			id : "m_starttime",
			name:"start_time",
			format: 'Y-m-d H:i:s',
			width : 115,
			editable : false,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("m_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("m_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					
					if(npse1 <= nps1) {
						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("m_endtime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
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
					if(npse1 <= nps1) {
						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("m_starttime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.TextArea( {
			height :60,
			fieldLabel :"备注",
			id :'m_remark',
			name :"remark",
			labelSeparator :":",
			regex: /^.{0,100}$/,
			regexText : '不能超过100个字符',
		})
	]
});
//弹窗——修改
var modiWindow = new Ext.Window( {
	title :'年卡修改',
	width : 485,
	height : 470,
	modal : true,
	autoShow : true,
	autoScroll : true,
	closeAction : 'hide',
	buttons : [ 
		{
			text :'保存',
			handler : function() {
				console.log(modiform.form.isValid());
				// 表单验证通过
				if (modiform.form.isValid()) {
					// 提交form
					modiform.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/statMrg_updateYearCard.action',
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
							modiWindow.hide();
							modiform.form.reset();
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
modiWindow.add(modiform);
//----------------------------以上是修改--------------------------


//↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑-以上：表单+弹窗-↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑

//*************************************************以上：树*****************************************************
//布局——总调度
Ext.onReady(function() {
	// 页面尺寸发生改变
	var viewSizeObj = Ext.getBody().getViewSize();
	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var pay_panel = new Ext.Panel({
		renderTo : 'yearscard',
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
				items : [ vendor_tree_sheet ]//treepanel
			},
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_stat ]
			} 
		]
	});
	//设置按钮隐现状态
	initButton();
	checkResource();
//  voltage_nextPageType = 'search';
//  reloadDataInit();
});

//*************************************************以下方法*****************************************************
//-------------------------以下：树方法--------------------------

//左侧树——点击事件查询
function reloadDataByNode(node){
	var batch_no = Ext.getCmp("s_batchNo").getValue();
	var passwd_val = Ext.getCmp("s_passwdVal").getValue();
	var enable_status = '' ;
	
	var status = Ext.getCmp("s_enableStatus").getValue();
//	[['2','可用'],['1','作废']]
	if(status != null && status != ''){
		if(status == 1){
			enable_status = 0;
		};
		if(status == 2){
			enable_status = 1;
		};
	}
//	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
//	var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
	choiceStore_stat.baseParams={
		'nextPageType' : voltage_nextPageType,
		'company_id':car_company_id,
		'batch_no':batch_no,
		'passwd_val':passwd_val,
		'enable_status':enable_status,
		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		start:0,
		limit:page_size
	};
//	choiceStore_stat.load({})
	//限制查询
	limitQuery('searchbtn',choiceStore_stat);
}

function initParam(){
	car_company_id = '-1';
	car_company_name = '';
}
//-------------------------以下：表方法--------------------------
//表——重置查询
function resetForm(){
	Ext.getCmp("s_batchNo").setValue();
	Ext.getCmp("s_passwdVal").setValue();
	Ext.getCmp("s_enableStatus").setValue();
	
}
//表——tbar查询方法		这个方法和左侧树的reloadDataByNode方法重复，决定启用树的《reloadDataByNode方法》，取消这个方法，09：00
//function reloadData(){
//	choiceStore_stat.baseParams={       
//		'nextPageType' : voltage_nextPageType,
//		'batchNo'	   : Ext.getCmp('s_batchNo').getValue(),
//		'enableStatus' : Ext.getCmp('s_enableStatus').getValue(),
//		start : 0,
//		limit : page_size
//	};
////	choiceStore_stat.load({});
//	limitQuery('searchbtn',choiceStore_stat);
//}
//初始加载，TODO 需要修改为树加载完成后，获取登陆用户company_id，并以此进行查询，1用于展示列表，2用于查询时的下拉组织名称选项
//function reloadDataInit(){
//	choiceStore_stat.baseParams={
//		'nextPageType' : voltage_nextPageType,
//		'company_name' :'',
//		'mobile' :'',
//		start:0,
//		limit:page_size
//	 };
//	//choiceStore_stat.load({});
//	limitQuery('searchbtn',choiceStore_stat);
//}
//根据组织id，加载列表
function tableData(companyId){
	choiceStore_stat.baseParams={
		'company_id' : companyId,
		start:0,
		limit:page_size
	};
	choiceStore_stat.load({});
};
//其他方法
//关联设备
function ne_open(batch_no,company_id,enable_status,yearcard_id){
	if(!batch_no){
		return;
	};
	yearcard_relation_win.init(yearcard_id);
	yearcard_relation_win.show();
};
//详情
function detail_open(batch_no,company_id,yearcard_type,id){
	if(!batch_no){
		return;
	}
	var passwd = Ext.getCmp("s_passwdVal").getValue();
	
	yearcard_detail_win.init(batch_no,passwd,yearcard_type);
	yearcard_detail_win.show();
};
//重新加载设备
var reLoadNe = function (company_id) {
	ne_store.load({
		params : {companyId:company_id}
	});
};
//根据批次号查询设备
var reLoadNeBypici = function (selected_NeId,selected_NeNo) {
	for(var i = 0; i < selected_NeId.length; i++){
	    if(temp_ID.indexOf(selected_NeId[i]) == -1){
	    	temp_ID.push(selected_NeId[i]);
	    }
	}
	for(var i = 0; i < selected_NeNo.length; i++){
		if(temp_NO.indexOf(selected_NeNo[i]) == -1){
			temp_NO.push(selected_NeNo[i]);
		}
	}
};
//*************************************************以上方法*****************************************************
//按钮权限
function initButton(){
	var yearcard_add = Ext.getCmp("yearcard_add");
	var yearcard_modify  = Ext.getCmp("yearcard_modify");
	var yearcard_invalid = Ext.getCmp("yearcard_invalid");
	var yearcard_distribute = Ext.getCmp("yearcard_distribute");
	var yearcard_export_main = Ext.getCmp("yearcard_export_main");
	
	if(yearcard_add){yearcard_add.hide();};
	if(yearcard_modify){yearcard_modify.hide();};
	if(yearcard_invalid){yearcard_invalid.hide();};
	if(yearcard_distribute){yearcard_distribute.hide();};
	if(yearcard_export_main){yearcard_export_main.hide();};
}
//检测所具有权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=marketing/yearscard.jsp',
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