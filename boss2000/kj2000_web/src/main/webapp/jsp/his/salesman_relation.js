var winwidth = 350; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  car_nextPageType ='';
var c_width = '';
var c_height = '';
var reverseNeNOs = "'aaa000aaa00'";
var target_company_id = -1;
var his_max = 30;

//填充数据
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/command_findSalesmanRelation.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name:'company_name'
	},{
		name : 'realName'
	},{
			name : 'username'
		},{
			name : 'userId'
		},{
			name : 'salesman_code'
		},
		{
			name : 'nick_name'
		},{
			name : 'mobile'
		},{
			name : 'gender'
		},{
			name : 'age'
		},
		{
			name : 'customer_id'
		},{
			name : 'create_date'
		},
		{
			name : 'hierarchy'
		},{
			name:'last_inspect_date'
		},{
			name:'card_number'
		},{
			name:'passwd_val'
		},{
			name:'report_code'
		}])
		});


//
//
//function reloadDataByNode(node){
//	var device_name = Ext.getCmp("device_name_s").getValue();
//	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
//	var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
//	choiceStore_car.baseParams={
//		'company_id':car_company_id,
//		'device_name':device_name,
//		'starttime':starttime,
//		'endtime':endtime,
//		'nextPageType':car_nextPageType,
//		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
//		start:0,
//		limit:page_size
//	};
//	choiceStore_car.baseParams.company_id=car_company_id;
////	choiceStore_car.load({});
//	//限制查询
//	limitQuery('search_btn',choiceStore_car);
//}
//================treepanelcar2树开始====================

var vendor_tree_tbar=[{  
    iconCls: 'icon-expand-all',  
    tooltip: '展开',  
    handler: function(){ 
    	treepanelcar2.expandAll();
    	},  
    scope: this,
  }, '-', {  
    iconCls: 'icon-collapse-all',  
    tooltip: '收缩',  
    handler: function(){ 
    	treepanelcar2.collapseAll(); 
    	},  
    scope: this,  
  },{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
        handler : function() {  
        	treepanelcar2.getRootNode().reload();
        	Ext.getCmp("monite_search_company").setValue('');
        	searchCompany(treepanelcar2);
        }  
    }, new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_company',
        emptyText:'快速检索组织',
        enableKeyEvents: true,
        listeners:{
    		render: function(f){
    			this.filter = new QM.ux.TreeFilter(treepanelcar2,{
    				clearAction : 'expand',
    				ignoreFolder:false
    			});
    		},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                	if(e.getKey()==13){
                		searchCompany(treepanelcar2);
                	}
                  }
              }
    	}
    }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  searchCompany(treepanelcar2);
	              }
	        }];

	var tree_vendor_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	tree_vendor_loader.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  
	tree_vendor_loader.on("load", function(loader,node){ 
		expandPath3(node,treepanelcar2,'west_panel',2);
	});
	var vendor_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技有限公司"  
	});


//组织树
var treepanelcar2 = new Ext.tree.TreePanel({  
	    root : vendor_root,  
	  
	    loader : tree_vendor_loader,  

		height : c_height,
	    collapsible: false,  
	    border : true,//表框  
	    autoScroll: true,//自动滚动条  
	    animate : true,//动画效果  
	    rootVisible: false, //根节点是否可见  
	    tbar:vendor_tree_tbar
}); 

treepanelcar2.addListener('click',function(node, e){
		car_company_name = node.text;
		car_company_id = node.id;
	   car_nextPageType = 'treesearch';
//	   reloadDataByNode(node);
	   reloadDataBySearch();
});	
treepanelcar2.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
	
});	
//vendor_root.expandAll();
///==============treepanelcar2树结束================


var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});


//数据填充
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		/*selectModelForChoice_car,*/ {
			header : "ID",
			width : 30,
			dataIndex : 'customer_id',
			hidden : true
		},
		 {
			header : "机构",
			width : 120,
			dataIndex : 'company_name'
		},
		 {
			header : "业务经理名称",
			width : 120,
			dataIndex : 'username'
		},
		 {
			header : "业务经理编码",
			width : 120,
			dataIndex : 'salesman_code'
		},
		 {
			header : "用户昵称",
			width : 150,
			dataIndex : 'nick_name'
		},
		{
			header : "用户手机号",
			width : 120,
			dataIndex : 'mobile'
		},  {
			header : "hierarchy",
			width : 120,
			dataIndex : 'hierarchy',
			hidden : true
		}, {
				header : "用户性别",
				width : 80,
				dataIndex : 'gender',
				renderer:function(value){
					if(value===null || value===''){
						return '--';
					}
					if(value === 1){
						return '男';
					}else if(value === 0|| value==2){
						return '女';
					}else{
						return '未知';
					}
				},
		},{
			header : "用户年龄",
			width : 60,
			dataIndex : 'age'
		}, {
			header : "受邀时间",
			width : 120,
			dataIndex : 'create_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
	    	}
		}, {
			header : "用户检测时间",
			width : 120,
			dataIndex : 'last_inspect_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
	    	}
		},
		 {
			header : "检测码账号",
			width : 150,
			dataIndex : 'card_number'
		},
		 {
			header : "检测码",
			width : 150,
			dataIndex : 'passwd_val'
		},
		 {
			header : "报告编码",
			width : 150,
			hidden : true,
			dataIndex : 'report_code'
		}]);



var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
        columns: 19,   
        floatable:true,  
        defaults: {  
            scale: 'small'  
        }, items:[
              	new Ext.form.Label({
      				text : '包含下级:',
      			}),				
      			isQueryChildrenCheckBox,
      			new Ext.form.TextField({
      				id : "salesman_code_s",
      				width : 120,
      				emptyText : '业务经理号'
      			}),
       			new Ext.form.TextField({
       				id : "mobile_s",
       				width : 80,
       				emptyText : '用户完整手机号'
       			}),
				new Ext.form.DateField({
					id : "s_starttime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '受邀时间开始',
					value: currentTime,
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
				
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = nps.setDate(nps.getDate() + 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("e_endtime").setValue(nps3);
						}
						
					}
				}
				}),
				new Ext.form.DateField({
					id : "e_endtime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '受邀时间结束',
				/*	value: new Date(),*/
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = npse.setDate(npse.getDate() - 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("s_starttime").setValue(nps3);
						}
						
					}
				}
				}),{
      				text : '查询',
      				id:'search_btn',
      				iconCls :'silk-add',
      				handler : function() {
      							car_nextPageType = 'search';
      							reloadDataBySearch();
      					   }
      			},{
      				text : '重置',
      				iconCls :'silk-add',
      				handler : function() {
      							resetForm();
      					   }
      			},{
					text : '导出',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button',
					handler : function(item) {
						var count=choiceTable_car.getStore().getCount();
						if(count<1){
							Ext.Msg.alert('提示', '无数据');
							return;
						}
						var param = choiceStore_car.baseParams;
						var url =  webPath + 'mgr/command_findSalesmanRelationDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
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


function reloadDataBySearch(){
	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');

	if(starttime == null || starttime == ""){
		Ext.Msg.alert('提示', '请设置开始时间');
	}else{
		var salesman_code = Ext.getCmp("salesman_code_s").getValue();
		var mobile = Ext.getCmp("mobile_s").getValue();
		var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
		choiceStore_car.baseParams={
			'company_id':car_company_id,
			'salesman_code':salesman_code,
			'mobile':mobile,
			'company_report_type':"2",//企业定制版
			'starttime':starttime,
			'endtime':endtime,
			'nextPageType':car_nextPageType,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			start:0,
			limit:page_size
		};
		limitQuery('search_btn',choiceStore_car);
		//choiceStore_car.load({});
	}
}

//组织tree sheet页
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织列表',
		layout : 'fit',
		items : [treepanelcar2],
		id : 'tab_vendor'
	}]
	
});

	if ("yewujingli" == _globleRoleCode) {
		Ext.onReady(function() {
			var viewSizeObj = Ext.getBody().getViewSize();
			c_width = viewSizeObj.width;
			c_height = viewSizeObj.height;
			/*	Ext.QuickTips.init();	*/
			var carMgrPanel = new Ext.Panel({
				renderTo : 'hisquery_report',
				width : 'auto',
				height : c_height,
				layout : 'border',
				items : [ {
					region : 'center',
					xtype : 'container',
					layout : 'fit',
					height : c_height,
					items : [ choiceTable_car ]
				} ]
			});
			reloadDataBySearch();
			 Ext.getCmp("salesman_code_s").disable=true;
			//car_company_name=treepanelcar2.getRootNode().text;
			//car_company_id=treepanelcar2.getRootNode().id;
	
		});
	} else {
		Ext.onReady(function() {
			var viewSizeObj = Ext.getBody().getViewSize();
			c_width = viewSizeObj.width;
			c_height = viewSizeObj.height;
			/*	Ext.QuickTips.init();	*/
			var carMgrPanel = new Ext.Panel({
				renderTo : 'hisquery_report',
				width : 'auto',
				height : c_height,
				layout : 'border',
				items : [ {
					region : 'west',
					width : 300,
					id : 'west_panel',
					collapsible : true,
					layout : 'fit',
					split : true,
					items : [ vendor_tree_sheet ]
				//treepanelcar2
				}, {
					region : 'center',
					xtype : 'container',
					layout : 'fit',
					height : c_height,
					items : [ choiceTable_car ]
				} ]
			});
	
			//car_company_name=treepanelcar2.getRootNode().text;
			//car_company_id=treepanelcar2.getRootNode().id;
	
		});
	}




function changeBar(tabPanel,change_flag) {
	var tbItem = tabPanel.getTopToolbar();
	tbItem.removeAll();
	tbItem.add();
	panel.doLayout();
}  

function resetForm(){
			 Ext.getCmp("salesman_code_s").setValue();
			 Ext.getCmp("mobile_s").setValue();
			 Ext.getCmp("s_starttime").setValue(currentTime);
			 Ext.getCmp("e_endtime").setValue();
}



