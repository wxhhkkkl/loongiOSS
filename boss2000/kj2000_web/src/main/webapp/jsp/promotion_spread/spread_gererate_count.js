var winwidth = 300; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var root_org_id='';
var org_nextPageType = '';
var company_id_t='';

//数据源——表单
var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findPromotionUserCounts.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [{
		name : 'company_name'
	}, {
		name : 'userId'
	}, {
		name : 'realName'
	}, {
		name : 'userTel'
	}, {
		name : 'spread_code'
	},{
		name : 'company_id'
	},{
		name : 'status'
	},{
		name : 'discount_name'
	},{
		name: 'activity_name'
	},{
		name:'send_count'
	},{
		name:'use_count'
	},{
		name:'activity_id'
	},{
		name:'date'
	}])
});

//数据源——促销券
var teminal_store = new Ext.data.Store({
	fields : ['activity_rule_id', 'activity_rule_name'],
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findActivityRule.action'
	}),
	reader : new Ext.data.JsonReader(
		{root : 'data'},
		['activity_rule_id','activity_rule_name'])
});
//数据源——活动
var activity_store = new Ext.data.Store({
    fields : ['activity_id', 'activity_name'],
    proxy : new Ext.data.HttpProxy({
        method : 'POST',
        url : webPath + 'mgr/spread_findActivityByCompany.action'
    }),
    reader : new Ext.data.JsonReader(
        {root : 'data'},
        ['activity_id','activity_name'])
})


//==============树开始================
var root_org = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技"  
});  
var loader_org = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
loader_org.on("beforeload", function(loader, node) {  
    loader.baseParams.companyId = node.id;  
});  
loader_org.on("load", function(loader,node,response){
	expandPath3(node,treepanel_org,"west_panel",1);
});
//左侧树
var treepanel_org = new Ext.tree.TreePanel({  
    root : root_org,  
    loader : loader_org,  
	height : c_height,
    collapsible: false,  
    border : true,//表框  
    autoScroll: true,//自动滚动条  
    animate : true,//动画效果  
    rootVisible: false, //根节点是否可见  
    tbar:[
    	{  
    		iconCls: 'icon-expand-all',  
    		tooltip: '展开',  
    		handler: function(){ 
    			treepanel_org.expandAll();
    		},  
    		scope: this  
    	}, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepanel_org.collapseAll(); 
	        },  
	        scope: this  
    	},{  
            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
            tooltip: '刷新',  
            handler : function() {  
            	Ext.getCmp("monite_search_company").setValue('');
            	searchCompany(treepanel_org);
            }  
    	}, 
    	new Ext.form.TextField({
            width: 160, 
            id : 'monite_search_company',
            emptyText:'快速检索组织',
            enableKeyEvents: true,
            listeners:{
        		render: function(f){
        			this.filter = new QM.ux.TreeFilter(treepanel_org,{
        				clearAction : 'expand',
        				ignoreFolder:false
        			});
        		},
        		keyup: {//添加键盘点击监听
        			fn:function(t,e){
        				if(e.getKey()==13){
        					searchCompany(treepanel_org);
        				}
        			}
        		}
        	}
    	}), '-', 
    	{ 
    		icon :  webPath + 'img/icon/search_icon.jpg',
    		tooltip: '搜索',
    		handler: function(){
    			searchCompany(treepanel_org);
    		}
    	}
    ]
});  
//左侧树——点击
treepanel_org.addListener('click',function(node, e){
 	orgname_org = node.text;
	orgid_org = node.id;
    reloadData();
    resetForm();
});	
treepanel_org.addListener('beforeclick',function(node, e){
	if(!limitQueryFlag){
		Ext.Msg.alert("提示","数据加载中,请稍后再试");
		return false;
	}
});	

//==============树结束================


//表单——结构
var checkModelForChoice_org = new Ext.grid.ColumnModel([
	{
	   header:"组织id",
	   width:100,
	   hidden:true,
	   dataIndex:"company_id",
	},{
		header :"组织",
		width : 160,
		dataIndex : "company_name"
	}, {
		header : "促销员id",
		width : 80,
		hidden : true,
		dataIndex : 'userId'
	}, {
		header : "促销员",
		width : 110,
		dataIndex : 'realName'
	}, {
		header : "促销员电话",
		width : 180,
//		hidden:true,
		dataIndex : 'userTel'
	},{
		header:"活动名称",
		width:100,
		dataIndex:"activity_name"
	},{
		header:"优惠券id",
		width:200,
		hidden:true,
		dataIndex:"spread_code"
	},{
		header:"优惠券名称",
		width:200,
		dataIndex:"discount_name"
	},{
		header:"时间",
		width:100,
		dataIndex:"date"
	},{
		header:"发放个数",
		width:100,
		dataIndex:"send_count"
	},{
		header:"使用个数",
		width:100,
		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			if(value == ""){
				return 0;
			}
			return value;
		},
		dataIndex:"use_count"
	},
	{
		header:"活动id",
		width:100,
		dataIndex:'activity_id',
		hidden:true
	},
]);
var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
//表单——框架
var choiceTable_org = new Ext.grid.GridPanel({
	height : c_height,
	autoScroll: true,//自动滚动条  
	cm : checkModelForChoice_org,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_org,
	tbar : [
		new Ext.form.Label({
			id:'isQueryChildrenLabel',
		text : '包含下级:'
	}),	
	isQueryChildrenCheckBox,
	new Ext.form.TextField({
		 id : "user_name_s",
		 width : 115,
		 emptyText : '促销员'
	}),
	new Ext.form.ComboBox({
		width:150,
		fieldLabel : '优惠券名称',
		id : 'discount_name_s',
		allowBlank : true,
		emptyText:'优惠券名称',
		hiddenName : 'activity_rule_id',
		valueField :'activity_rule_id',
		displayField :'activity_rule_name',
		mode : 'remote',
		store : teminal_store,
		selectOnFocus : true,
		triggerAction : 'all'
	}),
	new Ext.form.DateField({
		id : "starttime",
		format: 'Y-m-d',
		width : 115,
		emptyText : '开始时间',
		value: currentTime,
			listeners: {
			change: function() {
				var nps = Ext.getCmp("starttime").getValue();
				var nps1 = new Date(nps).getTime();
		
				var npse = Ext.getCmp("endtime").getValue();
				var npse1 = new Date(npse).getTime();

				if(npse1 < nps1) {
					Ext.Msg.alert("提示", "开始时间不能大于结束时间");
					var nps2 = nps.setDate(nps.getDate() + 1);
					var nps3 = new Date(nps2).format("Y-m-d");
					Ext.getCmp("endtime").setValue(nps3);
				}
				
			}
		}
	}),
	new Ext.form.DateField({
		id : "endtime",
		format: 'Y-m-d',
		width : 115,
		emptyText : '结束时间',
		/*value: new Date(),*/
		listeners: {
			change: function() {
				var nps = Ext.getCmp("starttime").getValue();
				var nps1 = new Date(nps).getTime();
				var npse = Ext.getCmp("endtime").getValue();
				var npse1 = new Date(npse).getTime();
	
				var chashu = (npse1 - nps1) / 86400000;
					
				if(npse1 < nps1) {
					Ext.Msg.alert("提示", "开始时间不能大于结束时间");
					var nps2 = npse.setDate(npse.getDate() - 1);
					var nps3 = new Date(nps2).format("Y-m-d");
					Ext.getCmp("starttime").setValue(nps3);
				}
			}
		}
	}),
	{
		text : '查询',
		iconCls :'silk-add',
		handler : function() {
			reloadData();
		}
	},{
		text : '重置',
		iconCls :'silk-add',
		handler : function() {
			resetForm();
			reloadData();
		}
	},{
        text : '导出',
        iconCls :'silk-add',
        handler : function() {
            var param = choiceStore_org.baseParams;
            var url =  webPath + 'mgr/spread_findPromotionUserCountsDC.action?';
            for(name in param){
                url = url+'&'+name+"="+encodeURIComponent(param[name]);
            };
            window.location.href = url;
        }
    }],
//	listeners: {  
//        'render': function () {  
//        	tbar_btn_org.render(this.tbar);   
//        }  
//    },
    bbar :new Ext.PagingToolbar( {
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_org,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg :"没有记录"
	})
});
	
//重载
function reloadData(){
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	choiceStore_org.baseParams={
			'company_id':orgid_org,
			'isQueryChildren':_isQueryChildren,
			'activity_rule_id':Ext.getCmp("discount_name_s").getValue(),
			'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
			'realName' : Ext.getCmp("user_name_s").getValue(),
			start : 0,
			limit : page_size
	};
	choiceStore_org.load({});
}
	
//重置	
function resetForm(){
	Ext.getCmp("user_name_s").setValue();
	Ext.getCmp("discount_name_s").clearValue();
	Ext.getCmp("starttime").setValue(currentTime);
	Ext.getCmp("endtime").setValue();
}

//布局
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();		
	
	var userMgrPanel_org = '';
	Ext.Ajax.request({
		url: webPath+'mgr/orgUser_findUserRole.action',
		success:function(request,options){
			var json = Ext.util.JSON.decode(request.responseText);
			if(json.roleId==44){
				userMgrPanel_org = new Ext.Panel({
					renderTo : 'spread_gererate_count',
					width : 'auto',
					height : c_height,
					layout : 'border',
					items : [{
						region : 'center',
						xtype : 'container',
						layout : 'fit',
						height : c_height,
						items : [  choiceTable_org  ]
					} ]
				});
				
			}else{
				userMgrPanel_org = new Ext.Panel({
					renderTo : 'spread_gererate_count',
					width : 'auto',
					height : c_height,
					layout : 'border',
					items : [{
						region : 'west',
						id:'west_panel',
						width : 300,
						collapsible : true,
						layout : 'fit',
						split:true,
						items : [ treepanel_org ]
					},{
						region : 'center',
						xtype : 'container',
						layout : 'fit',
						height : c_height,
						items : [  choiceTable_org  ]
					} ]
				});
			}
		}
	});
	
});
