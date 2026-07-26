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
var company_report_type = 4;

//填充数据
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/command_findRentSalesmanHis.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'report_id'
	},{
		name : 'ne_no'
	}, {
		name : 'device_name'
	}, {
		name : 'company_name'
	}, {
		name : 'report_code'
	}, {
		name : 'report_type'
	}, {
		name : 'mobile'
	}, {
		name : 'gender'
	}, {
		name : 'nick_name'
	}, {
		name : 'inspect_date'
	}, {
		name : 'report_id'
	}, {
		name : 'pay_status'
	}, {
		name : 'pay_num'
	}, {
		name : 'report_source'
	}, {
		name : 'report_customer_type'
	},{
		name : 'salesman_code'
	},{
		name : 'age'
	},{
		name : 'total_score'
	}])
});



//
//function reloadDataByNode(node){
//	var related_no = Ext.getCmp("related_no_s").getValue();
//	var mobile = Ext.getCmp("mobile_s").getValue();
//	var device_name = Ext.getCmp("device_name_s").getValue();
//	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
//	var endtime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
//	choiceStore_car.baseParams={
//		'company_id':car_company_id,
//		'mobile':mobile,
//		'related_no':related_no,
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
		selectModelForChoice_car, {
			header : "ID",
			width : 50,
			hidden:true,
			dataIndex : 'report_id'
		}, {
			header : "机构",
			width : 180,
			dataIndex : 'company_name'
		},{
			header : "sn码",
			width : 160,
			dataIndex : 'ne_no'
		},  {
			header : "设备别名",
			width : 180,
			dataIndex : 'device_name'
		},{
			header : "报告ID",
			width : 250,
			dataIndex : 'report_code',
		}, {
			header : "电话号码",
			width : 160,
			dataIndex : 'mobile'
		}, {
			header : "昵称",
			width : 160,
			dataIndex : 'nick_name',
		}, {
			header : "性别",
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
		}, {
			header : "报告版本",
			width : 160,
			hidden:true,
			renderer:function(value){
				var index = _device_report_store.find('reportverId',value,0,true,true);
				if(index>-1){
					var rec = _device_report_store.getAt(index).get('reportName');
					return rec;
				}
				return value;
			},
			dataIndex : 'report_type',
		}, {
			header : "报告来源",
			width : 120,
			hidden:true,
			dataIndex : 'report_source',
			renderer:report_source_renderer
		}, {
			header : "检测人身份",
			width : 80,
			dataIndex : 'report_customer_type',
			renderer:report_customer_type_renderer
		},  {
			header : "生理年龄",
			width : 80,
			dataIndex : 'age',
		},  {
			header : "报告总分",
			width : 80,
			dataIndex : 'total_score',
		}, {
			header : "业务经理编码",
			width : 160,
			dataIndex : 'salesman_code',
		}, {
			header : "支付流水号/检测码",
			width : 160,
			dataIndex : 'pay_num',
		},{
			header : "检测时间",
			width : 180,
			dataIndex : 'inspect_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
				return '';
    		}
		},{
			header: "操作",
			dataIndex:"查看",
			width:200,
			renderer: function(value, cellmeta, record, rowIndex, columnIndex, store){
					return '<a href="javascript:void(0)" onclick="print(\''+ record.get('report_code') + '\', \'' 
					+ 1 + '\', \''+ null + '\', \''+ record.get('report_type') +  '\')">打印</a>'
					+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="print(\'' 
					+ record.get('report_code') + '\', \''+ 2 + '\', \''+ null  + '\', \''+ record.get('report_type') +  '\')">查看</a>';
			}
		}]);

var currentTimeValue = Ext.util.Format.date(curDate,'Y-m-d 00:00:00');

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
//                new Ext.form.Label({
//      				text : '设备别名/SN'
//      			}),
      			new Ext.form.TextField({
      				id : "device_name_s",
      				width : 120,
      				emptyText : '别名/SN'
      			}),
//      			 new Ext.form.Label({
//       				text : '组织名称'
//       			}),
       			new Ext.form.TextField({
       				id : "nick_name",
       				width : 80,
       				emptyText : '用户昵称'
       			}),
       			new Ext.form.TextField({
       				id : "report_code",
       				width : 120,
       				emptyText : '报告ID'
       			}),
//      	        new Ext.form.Label({
//      				text : '用户手机号',
//      			}),
      			new Ext.form.TextField({
      				id : "mobile_s",
      				width : 100,
      				emptyText : '完整手机号'
      			}), 
//      		new Ext.form.Label({
//   				text : '业务员号',
//   			}),
      			new Ext.form.TextField({
      				id : "related_no_s",
      				width : 120,
      				emptyText : '业务经理号'
      			}),
//       			new Ext.form.Label({
//					text : '时间范围:'
//				}),
      			
       			{
            		id: "s_starttime",
            		anchor:'95%',
            		labelAlign: "right",
            		labelSeparator: "",
            		emptyText : '开始时间',
            		xtype: "textfield",
            		cls:'Wdate',
            		value: currentTimeValue,
            		margin: "5, 0, 0, 5",
            		listeners: {
            			render: function (p) {
            				p.getEl().on('click', function () {
            					WdatePicker({
            						el: 's_starttime',
            						lang: 'zh-cn',
            						dateFmt: 'yyyy-MM-dd HH:mm:ss',
            						startDate:'%y-%M-%d 00:00:00'
            					});
            				});
            			}
            		}
               },
               {
           		id: "e_endtime",
        		anchor:'95%',
        		labelAlign: "right",
        		labelSeparator: "",
        		emptyText : '结束时间',
        		xtype: "textfield",
        		cls:'Wdate',
        		margin: "5, 0, 0, 5",
        		listeners: {
        			render: function (p) {
        				p.getEl().on('click', function () {
        					WdatePicker({
        						el: 'e_endtime',
        						lang: 'zh-cn',
        						dateFmt: 'yyyy-MM-dd HH:mm:ss',
        						startDate:'%y-%M-%d 00:00:00'
        					});
        				});
        			}
        			
        		}
           },{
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
					text : '导出列表',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button_rent',
					handler : function(item) {
						var inspect_base_ids=[];
						var selArray = selectModelForChoice_car.getSelections();
						var rowcnt = selArray.length;
						if(rowcnt>100){
							Ext.Msg.alert('提示', '选中超出100条报告时，默认导出全部');
						}else if(rowcnt<1){
							rowcnt=choiceTable_car.getStore().getCount();
							if(rowcnt<1){
								Ext.Msg.alert('提示', '无数据');
								return;
							}else if(rowcnt>65535){
								Ext.Msg.alert('提示', '超出65535条报告，请减少导出数量分批次导出');
								return;
							}
						}else{
							for(var i=0;i<rowcnt;i++){
								var oneDate = selArray[i];
								inspect_base_ids.push(oneDate.get("report_id"));
							}
						}
						Ext.Msg.confirm('确认导出报告', '请耐心等待', function(btn) {
							if (btn == 'yes') {
								disableButton("export_button_rent");
								var param = choiceStore_car.baseParams;
								var url =  webPath + 'mgr/command_findRentSalesmanHisDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								if(inspect_base_ids.length>0){
									url = url+'&inspect_base_ids='+encodeURIComponent(inspect_base_ids);
								}
								window.location.href =url;
							}
						});
						
					}
				}, {
					text : '导出报告',
					type : 'button',
//					hidden:true,
					iconCls :'exportpdficon',
					id : 'export_pdf_button',
					handler : exportPdf
				}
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
	var starttime = Ext.getCmp("s_starttime").getValue();//Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d H:m:s');
	if(starttime == null || starttime == ""){
		Ext.Msg.alert('提示', '请设置开始时间');
	}else{
		var related_no = Ext.getCmp("related_no_s").getValue();
		var mobile = Ext.getCmp("mobile_s").getValue();
		var device_name = Ext.getCmp("device_name_s").getValue();
		var endtime = Ext.getCmp("e_endtime").getValue();//Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d H:m:s');
		choiceStore_car.baseParams={
			'company_id':car_company_id,
			'mobile':mobile,
			'related_no':related_no,
			'company_report_type':company_report_type,//3为保险行业，导出时有特殊字段
			'device_name':device_name,
			'starttime':starttime,
			'endtime':endtime,
			'report_code': Ext.getCmp("report_code").getValue(),
			'nick_name': Ext.getCmp("nick_name").getValue(),
			'nextPageType':car_nextPageType,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			start:0,
			limit:page_size
		};
		limitQuery('search_btn',choiceStore_car);
	//choiceStore_car.load({});
	}
}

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
    					items : [ 
    					         {
    						region : 'center',
    						xtype : 'container',
    						layout : 'fit',
    						height : c_height,
    						items : [ choiceTable_car  ]
    					} ]
    				});
    				//car_company_name=treepanelcar2.getRootNode().text;
    				//car_company_id=treepanelcar2.getRootNode().id;
    				reloadDataBySearch();
    		});
    	}else{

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
    					items : [ 
    					          {
    						region : 'west',
    						width : 300,
    						id:'west_panel',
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
    	};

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


function changeBar(tabPanel,change_flag) {
	var tbItem = tabPanel.getTopToolbar();
	tbItem.removeAll();
	tbItem.add();
	panel.doLayout();
}  

function resetForm(){
			 Ext.getCmp("mobile_s").setValue();
			 Ext.getCmp("device_name_s").setValue();
			 Ext.getCmp("related_no_s").setValue();
			 Ext.getCmp("s_starttime").setValue(currentTimeValue);
			 Ext.getCmp("e_endtime").setValue();
			 Ext.getCmp("report_code").setValue();
			 Ext.getCmp("nick_name").setValue();
}



