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
	expandPath3(node,treepanel,'west_panel',"/root/0/2");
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
			}else if(newCard.id=='tab_vendor'){
				tree_tab_change_flag = 2;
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

				defaults:{
					 bodyStyle: 'padding:10px 50px;'
				},
//				height : c_height,
				items : [addForm_command]//choiceTable_stat
			} 
		]
	});

});

function reloadData(){
//	limitQuery('search_btn',null);
	loadForm(car_company_id);
	
}
