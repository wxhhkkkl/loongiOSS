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
var target_company_id = -1;
var searchValue_org='';
var flag1='';


var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findLogOnlineInfo.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'company_name'
	}, {
		name : 'ne_no'//SN码
	}, {
		name : 'device_name'
	},{
		name : 'scene1_id'
	}, {
		name : 'scene2_id'
	}, {
		name : 'online_time'
	}, {
		name : 'offline_time'
	}, {
		name : 'duration_time'
	}])
});

///==============tree_area树结束================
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
        	searchCompany(treepanelcar2);
        	Ext.getCmp("monite_search_company").setValue('');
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
		expandPath3(node,treepanelcar2,'west_panel',1);
	});
	
	var vendor_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技有限公司"  
	});
	var searchtree = new Ext.util.DelayedTask(function(){
		Ext.getCmp("monite_search_company").filter.filter(searchValue_org);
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
treepanelcar2.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
});	
treepanelcar2.addListener('click',function(node, e){
		car_company_name = node.text;
		car_company_id = node.id;
	   reloadDataBySearch();
});	
//vendor_root.expandAll();
///==============treepanelcar2树结束================

var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		/*selectModelForChoice_car, */{
			header : "组织名称",
			width : 180,
			dataIndex : 'company_name'
		}, {
			header : "SN码",
			width : 160,
			dataIndex : 'ne_no'
		},{
			header : "设备别名",
			width : 180,
			dataIndex : 'device_name'
		}, {
			header : "大场景",
			width :80,
			renderer:scene1_id_render,
			dataIndex : 'scene1_id'
		}, {
			header : "小场景",
			width :80,
			renderer:scene2_id_render,
			dataIndex : 'scene2_id'
		}, {
			header : "上线时间",
			width : 160,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
			dataIndex : 'online_time'
		}, {
			header : "离线时间",
			width : 160,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
			dataIndex : 'offline_time'
		}, {
			header : "上线时长(分钟)",
			width : 100,
			dataIndex : 'duration_time'
		}]);


var tbar_btn =  new Ext.Toolbar({  
   
});  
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
				id:'isQueryChildrenLabel',
				text : '包含下级:'
			}),	
			isQueryChildrenCheckBox,
//                  new Ext.form.Label({
//      				text : '组织名称 :'
//      			}),
//      	        new Ext.form.Label({
//      				text : ' 别名/SN码:',
//      			}),
      			new Ext.form.TextField({
      				id : "ne_no_s",
      				width : 120,
      				emptyText : 'SN/别名'
      			}), 
//      			new Ext.form.Label({
//      				text : '设备别名',
//      			}),
//      			new Ext.form.TextField({
//      				id : "device_name_s",
//      				width : 80,
//      				emptyText : '设备别名'
//      			}), 
//       			new Ext.form.Label({
//					text : '上线时间范围:'
//				}),
				new Ext.form.DateField({
					id : "s_starttime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '开始时间',
					value:currentTime,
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
					emptyText : '结束时间',
				/*	value: new Date(),*/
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
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("s_starttime").setValue(nps3);
						}
						
					}
				}
				}),{
      				text : '查询',
      				id:'searchbtn',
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
						var url =  webPath + 'mgr/device_findLogOnlineInfoDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				}, 
      			
                  ]
		}],
	        listeners: {  
	            'render': function () {  
	            	tbar_btn.render(this.tbar);   
	            }  
	        },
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
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	var ne_no = Ext.getCmp("ne_no_s").getValue();
	var s_starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
	var e_endtime =  Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
	choiceStore_car.baseParams={
		'company_id':car_company_id,
		'ne_no':ne_no,
		'isQueryChildren':_isQueryChildren,
		'starttime':s_starttime,
		'endtime':e_endtime,
		'nextPageType':car_nextPageType,
		start:0,
		limit:page_size
	};
//	choiceStore_car.load({});
	limitQuery('searchbtn',choiceStore_car);
}

Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'loggingonline_div',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 
			          {
				region : 'west',
				id:'west_panel',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ vendor_tree_sheet ]//treepanelcar2
			}
			, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
		//car_company_name=treepanelcar2.getRootNode().text;
		//car_company_id=treepanelcar2.getRootNode().id;
		
});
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

function resetForm(){
	 Ext.getCmp("ne_no_s").setValue();
	 Ext.getCmp("s_starttime").setValue();
	 Ext.getCmp("e_endtime").setValue();
}

