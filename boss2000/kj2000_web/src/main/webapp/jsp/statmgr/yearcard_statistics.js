var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';

//表——数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/statMrg_findYearCardStatistics.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	},  [{
		name : 'company_name'
	},{
		name : 'user_name' 
	}, {
		name : 'mobile'
	},{
		name : 'batch_cnt'
	}, {
		name : 'use_times'
	}, {
		name : 'unused_num'
	}])
});
//复选框
var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
//表——填充
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
 	  /*selectModelForChoice_stat,*/
	{
		header : "组织名称",
		width : 205,
		dataIndex : 'company_name',
  	}, {
		header : "用户名",
		width : 180,
		dataIndex : 'user_name'
	}, {
		header : "手机号",
		width : 160,
		dataIndex : 'mobile'
	},{
		header : "总数",
		width : 100,
		dataIndex : 'batch_cnt',
	}, {
		header : "已使用",
		width : 100,
		dataIndex : 'use_times',
	}, {
		header : "未使用",
		width : 100,
		dataIndex : 'unused_num', 
	}
]);	
//表——框架
var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var choiceTable_stat = new Ext.grid.GridPanel(
	{
		cm : checkModelForChoice_stat,
		viewConfig : {
			forceFit : false
		},
		store : choiceStore_stat,
		tbar : [
			new Ext.form.Label({
				text : '包含下级:',
			}),				
			isQueryChildrenCheckBox,
			
//			new Ext.form.TextField({
//  				id : "company_name_s",
//  				width : 160,
//  				emptyText : '组织名称'
//  			}),
  			new Ext.form.TextField({
  				id : "mobile_s",
  				width : 160,
  				emptyText : '手机号'
  			}),'-',
			{
				text : '查询',
				id:'searchbtn',
				iconCls :'silk-add',
				handler : function() {
					voltage_nextPageType = 'search';
					reloadData();
				}
			},'-',{
				text : '重置',
				iconCls :'silk-add',
				handler : function() {
					resetForm();
				}
			} ,'-',{
				text : '导出',
				type : 'button',
				iconCls :'exporticon',
				id : 'export_button',
				handler : function(item) {
					var count=choiceTable_stat.getStore().getCount();
					if(count<1){
						Ext.Msg.alert('提示', '无数据');
						return;
					}
					var param = choiceStore_stat.baseParams;
					var url =  webPath + 'mgr/statMrg_findYearCardStatisticsDC.action?';
					for(name in param){
						url = url+'&'+name+"="+encodeURIComponent(param[name]);
					}
					window.location.href =url;
				}
			},  '-'],
			bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_stat,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			}),
		});

//*************************************************以下：左侧树*****************************************************
//左侧树——数据源
var tree_vendor_loader = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
tree_vendor_loader.on("beforeload", function(loader, node) {  
    loader.baseParams.companyId = node.id;  
});
//默认展开树，并默认选中《第2个节点》，且模拟一次点击
tree_vendor_loader.on("load", function(loader,node){ 
	expandPath3(node,treepanel,'vendor_tree_sheet');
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
	reloadData(node);
});	
//左侧树——框架
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织结构',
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
//布局
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [
				{
					region : 'west',
					width : 300,
					collapsible : true,
					layout : 'fit',
					split:true,
					items : [ vendor_tree_sheet ]//treepanel
				},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} ],
			renderTo : 'yearcard_statistics'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
});

//-------------------------------------------------------------------方法--------------------------------------------------------------------
//左侧树——上部的快速检索
var searchtree = new Ext.util.DelayedTask(function(){
	Ext.getCmp("monite_search_company").filter.filter(searchValue_org);
});
//以下树加载时，赋值公司id和公司name的方法
function initParam(){
	car_company_id = '-1';
	car_company_name = '';
};

//根据条件查询中间区域数据
function reloadData(){
	choiceStore_stat.baseParams={
		'company_id' : car_company_id,
		'nextPageType' : voltage_nextPageType,
		'mobile' :Ext.getCmp('mobile_s').getValue(),
		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		start:0,
		limit:page_size
	};
	limitQuery('searchbtn',choiceStore_stat);
}

function resetForm(){
	Ext.getCmp("mobile_s").setValue();
};