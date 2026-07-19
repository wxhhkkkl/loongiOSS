var g_company_id = '';
var  viewSizeObj = Ext.getBody().getViewSize();
var 	c_width = viewSizeObj.width;
var 	c_height = viewSizeObj.height;
var cmd_nextPageType = '';
var g_ne_id = '';
//设备状态
var exute_status_renderer = function(value, metaData, record, rowIndex, cloIndex,store) {
	if (value == '0') {
		return '未执行';
	} else if(value == '1'){
		return '已执行';
	} else if(value == '2'){
		return '已失效';
	} 
};

var choiceStore_cmd = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/command_findCommandHis.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'ne_no'
	}, {
		name : 'ne_simcard_no'
	}, {
		name : 'car_model'
	}, {
		name : 'car_number'
	}, {
		name : 'command_info'
	}, {
		name : 'execute_status'
	}, {
		name : 'execute_time'
	}, {
		name : 'owner'
	}, {
		name : 'company_id'
	}, {
		name : 'company_name'
	}, {
		name : 'remark'
	}, {
		name : 'create_user'
	}, {
		name : 'create_time'
	} ])
});
var choiceStore_ne = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/command_findCarInfo.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ {
		name : 'ne_id'
	},{
		name : 'ne_no'
	},{
		name : 'car_number'
	}])
});
//================树开始====================
/*var root_cmd = new Ext.tree.AsyncTreeNode({  
	    id : "0",  
	    text : "北京康加科技"  
});  

var loader_cmd = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgStatCarTree.action'
});  
loader_cmd.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  */
var root_cmd = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技"  
});  

var loader_cmd = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
loader_cmd.on("beforeload", function(loader, node) {  
	//g_company_id = node.id;
    //loader.baseParams.companyId = g_company_id; 
	loader.baseParams.companyId = node.id;  
});  

var treepanelcmd2 = new Ext.tree.TreePanel({  
    root : root_cmd,  
    loader : loader_cmd,  
	height : 305,
    collapsible: false,  
    border : true,//表框  
    autoScroll: true,//自动滚动条  
    animate : true,//动画效果  
    rootVisible: false, //根节点是否可见  
    tbar:[{  
        iconCls: 'icon-expand-all',  
        tooltip: '展开',  
        handler: function(){ 
        	treepanelcmd2.expandAll();
        	},  
        scope: this  
      }, '-', {  
        iconCls: 'icon-collapse-all',  
        tooltip: '收缩',  
        handler: function(){ 
        	treepanelcmd2.collapseAll(); 
        	},  
        scope: this  
      },'-',{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
          handler : function() {  
        	  treepanelcmd2.getRootNode().reload();
          }  
      }, new Ext.form.TextField({
          width: 80, 
          id : 'monite_search_company',
          emptyText:'快速检索'
      }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		               var searchValue =Ext.getCmp("monite_search_company").getValue().trim();
                	    treepanelcmd2.getLoader().baseParams.tree_search= 'search';
                	    treepanelcmd2.getLoader().baseParams.company_name= searchValue;
                	  	treepanelcmd2.getRootNode().reload();
                	  	treepanelcmd2.getLoader().baseParams.tree_search= '';
                	  	treepanelcmd2.expandAll();
	              }
	        }]
});  
treepanelcmd2.addListener('click',function(node, e){
	g_company_id = node.id;
    choiceStore_ne.load({
		params : {
			'company_id' : g_company_id
			}
		});
    choiceStore_cmd.removeAll();
});	
///==============树结束================
//===========终端编号 开始=====================

var checkModelForChoice_ne = new Ext.grid.ColumnModel([
               {
						header : "终端id",
						width : 150,
						hidden : true,
						dataIndex : 'ne_id'
               },
               {
            	   header : "终端编号",
            	   width : 180,
            	   dataIndex : 'ne_no'
               },
				{
					header : "编号",
					width : 180,
					dataIndex : 'car_number'
				}]);

var choiceTable_ne = new Ext.grid.GridPanel(
		{
			height : c_height,
			cm : checkModelForChoice_ne,
			autoSrcoll : true,
			viewConfig : {
				forceFit : true
			},
			store : choiceStore_ne,
			tbar : ['-',new Ext.form.TextField({
					id : "ne_no_s",
					width : 115,
					emptyText : '终端编号'
				}),'-',{  
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '查找',  
			          handler : function() {  
			        	  choiceStore_ne.load({
			  				params : {
			  					'company_id' : g_company_id,
			  					'ne_no' : Ext.getCmp("ne_no_s").getValue() 
			  					}
			  				});
			          }  
			      }]
		});
choiceTable_ne.addListener("rowclick", function(row, rowIndex, e) {
	var selArray = 	choiceTable_ne.getSelectionModel().getSelections();
	var rowcnt = selArray.length; 
	if(rowcnt == 1){
/*			choiceStore_cmd.load({
				params : {
					'ne_id' : selArray[0].get('ne_id') ,
					'company_id' : g_company_id,
						start : 0,
						limit : page_size
					}
				});*/
			cmd_nextPageType = 'cmdsearch';
			g_ne_id =  selArray[0].get('ne_id');
			reloadData();
			resetForm();
	}
});
//===========终端编号 结束=====================
	var selectModelForChoice_cmd = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_cmd = new Ext.grid.ColumnModel([ selectModelForChoice_cmd,
			{
				header : "编号",
				width : 80,
				dataIndex : 'car_number'
			}, {		
				header : "所属企业id",
				width : 80,
				hidden : true,
				dataIndex : 'company_id'
		}, {
			header : "所属企业",
			width : 150,
			dataIndex : 'company_name'
		}, {
				header : "终端编号",
				width : 80,
				dataIndex : 'ne_no'
			}, {
				header : "命令详情",
				width : 80,
				dataIndex : 'command_info'
			}, {
				header : "执行状况",
				width : 80,
				renderer : exute_status_renderer,
				dataIndex : 'execute_status'
			}, {
				header : "车类型",
				width : 80,
				dataIndex : 'car_model',
				hidden : true
			}, {
				header : "执行时间",
				width : 80,
				dataIndex : 'execute_time'
			}, {
				header : "车主",
				width : 80,
				hidden : true,
				dataIndex : 'owner'
			}, {
				header : "SIM卡号",
				width : 80,
				hidden : true,
				dataIndex : 'ne_simcard_no'
			}, {
				header : "备注",
				width : 80,
				hidden : true,
				dataIndex : 'remark'
			}, {
				header : "操作人",
				width : 80,
				dataIndex : 'create_user'
			}, {
				header : "操作时间",
				width : 80,
				dataIndex : 'create_time'
			}]);

	var choiceTable_cmd = new Ext.grid.GridPanel(
			{
				height : c_height,
				sm : selectModelForChoice_cmd,
				cm : checkModelForChoice_cmd,
				viewConfig : {
					forceFit : true
				},
				store : choiceStore_cmd,
				tbar : [/* new Ext.form.Label({
									text : '企业名称 :'
								}),
							new Ext.form.TextField({
								id : "hiscmd_company_name_s",
								width : 115,
								emptyText : '企业名称'
							}),*/
/*							new Ext.form.Label({
								text : '终端编号 :'
							}),
							new Ext.form.TextField({
								id : "hiscmd_ne_no_s",
								width : 115,
								emptyText : '终端编号'
							}),*/
				        	new Ext.form.Label({
								text : '操作人 :'
							}),
							new Ext.form.TextField({
								id : "hiscmd_operator_s",
								width : 115,
								emptyText : '操作人'
							}),
							new Ext.form.Label({
								text : '操作时间范围:'
							}),
							new Ext.form.DateField({
								id : "hiscmd_starttime_s",
								format: 'Y-m-d',
								width : 115,
								emptyText : '开始时间'
							}),
							new Ext.form.DateField({
								id : "hiscmd_endtime_s",
								format: 'Y-m-d',
								width : 115,
								emptyText : '结束时间'
							}),
/*							new Ext.form.Label({
								text : '终端编号范围 :'
							}),
							new Ext.form.TextField({
								id : "hiscmd_ne_no_min_s",
								width : 115,
								emptyText : '最小终端编号'
							}),
							new Ext.form.TextField({
								id : "hiscmd_ne_no_max_s",
								width : 115,
								emptyText : '最大终端编号'
							}),*/
							{
								text : '查询',
								iconCls :'silk-add',
								handler : function() {
									cmd_nextPageType = 'search';
									reloadData();
								}
							},{
								text : '重置',
								iconCls :'silk-add',
								handler : function() {
									resetForm();
								}
							}],
							 bbar :new Ext.PagingToolbar( {
									id :'ptb',
									pageSize : page_size,
									store :choiceStore_cmd,
									displayInfo :true,
									displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
									emptyMsg :"没有记录"
								})
			});
	
	function reloadData(){
		choiceStore_cmd.baseParams={
				'nextPageType' : cmd_nextPageType,
				'ne_id' : g_ne_id,
				'company_id' : g_company_id,
	/*			'ne_no' : Ext.getCmp("hiscmd_ne_no_s").getValue(),*/
				'operator' : Ext.getCmp("hiscmd_operator_s").getValue(),
				'starttime' : Ext.getCmp("hiscmd_starttime_s").getValue(),
				'endtime' : Ext.getCmp("hiscmd_endtime_s").getValue(),
/*				'ne_no_min' : Ext.getCmp("hiscmd_ne_no_min_s").getValue(),
				'ne_no_max' : Ext.getCmp("hiscmd_ne_no_max_s").getValue(),*/
				start:0,
				limit:page_size
		};
		choiceStore_cmd.load({});
}

function resetForm(){
		 Ext.getCmp("hiscmd_ne_no_s").setValue();
		 Ext.getCmp("hiscmd_starttime_s").setValue();
		 Ext.getCmp("hiscmd_endtime_s").setValue();
		 Ext.getCmp("hiscmd_ne_no_min_s").setValue();
		 Ext.getCmp("hiscmd_ne_no_max_s").setValue();
}
	
	var leftpane_cmd = new Ext.Panel({
		layout : 'border',
		region : 'center',
		width : 1000,
		items : [{region : 'west',
					collapsed : false,
					collapsible : true,
					split:true,
					width : 220,
					layout : 'fit',
					items : [choiceTable_ne]
			}, {
			region : 'center',
			collapsed : false,
			collapsible : false,
			layout : 'fit',
			items : [ choiceTable_cmd ]
		} ]
	});

Ext.onReady(function() {
	Ext.QuickTips.init();		
	var cmdMgrPanel = new Ext.Panel({
		renderTo : 'hiscmd_div',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ {
			region : 'west',
			width : 200,
			collapsible : true,
			split:true,
			layout : 'fit',
			items : [ treepanelcmd2]
		}, {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [leftpane_cmd]
		}]
	});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		
		var viewSizeObj = Ext.getBody().getViewSize();
		cmdMgrPanel.setSize(viewSizeObj.width, viewSizeObj.height);
		
		//document.getElementById("mapDiv").style.width = (viewSizeObj.width - 315) + "px";
		//document.getElementById("mapDiv").style.height = (viewSizeObj.height - 190) + "px";
		
	});
});

