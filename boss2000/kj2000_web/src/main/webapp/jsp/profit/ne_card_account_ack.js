var winwidth = 450; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var root_org_id='';
var org_nextPageType = '';
var check_flag=0;
var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'GET',
		url :  platformPath + 'finance/account/neCardAccountAck/list'
	}),
	reader : new Ext.data.JsonReader({
		root : 'result.records',
		totalProperty : 'result.total'
	}, [ {
		name : 'ackId'
	}, {
		name : 'accountCompanyId'
	}, {
		name : 'accountCompanyName'//结算代理商
	}, {
		name : 'accountPeriod'//结算周期：1年，2月
	},{
		name : 'accountPrice'//结算金额
	},{
		name : 'deviceCount'//设备数量
	},{
		name : 'ackDate'//生成结算单时间
	}])
});


	//================树开始====================
		var root_org = new Ext.tree.AsyncTreeNode({  
		    id : "root",  
		    text : "北京康加科技"  
		});  

		var loader_org = new Ext.tree.TreeLoader({  
			url : webPath + 'mgr/orgUser_loadOrgAndNeTree.action'
		});  
		loader_org.on("beforeload", function(loader, node) {  
		    loader.baseParams.companyId = node.id;  
		});  
		loader_org.on("load", function(loader, node) {  
			expandPath3(node,treepanel_org,'west_panel',2);
		});
	var treepanel_org = new Ext.tree.TreePanel({  
		    root : root_org,  
		    loader : loader_org,  
			height : c_height,
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
		    tbar:[{  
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
		        }, new Ext.form.TextField({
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
		        }), '-', { 
		  		          icon :  webPath + 'img/icon/search_icon.jpg',
		  		          tooltip: '搜索',
		  		          handler: function(){
		  		             searchCompany(treepanel_org);
		  	              }
		  	        }]
	});  
	
	treepanel_org.addListener('beforeclick',function(node, e){
		 if(!limitQueryFlag){
			 Ext.Msg.alert("提示","数据加载中,请稍后再试");
			 return false;
		 }
		
	});	
	treepanel_org.addListener('click',function(node, e){
		orgname_org = node.text;
		orgid_org = node.id;
		   nextPageType = 'treesearch';
		   reloadData();
//		   resetForm();
	});
	
	///==============树结束================


	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_org = new Ext.grid.ColumnModel([ selectModelForChoice_org,
			{
				header :"结算配置ID",
				width :160,
				hidden:true,
				dataIndex : 'ackId'
			},{
				header :"结算代理商ID",
				width :160,
				hidden:true,
				dataIndex : 'accountCompanyId'
			},{
				header : "结算代理商",
				width : 160,
				dataIndex : 'accountCompanyName'
			}, {
				header : "设备数量",
				width : 140,
				dataIndex : 'deviceCount'
			}, {
				header : "结算周期",//结算周期：1年，2月
				width : 70,
				dataIndex : 'accountPeriod',
				renderer:function(value, cellmeta, record, rowIndex, columnIndex, store){
					if(value===1){
						return '年';
					}else if(value==2){
						return '月';
					}
					return value;
				}
			}, {
				header :"结算金额",
				width :80,
				dataIndex:'accountPrice'
			},{
				header :"结算时间",
				width:130,
				dataIndex:'ackDate'
			}]);

	var currentTimeValue = Ext.util.Format.date(curDate,'Y-m-d 00:00:00');

	var choiceTable_org = new Ext.grid.GridPanel(
			{
				height : c_height,
			    autoScroll: true,//自动滚动条  
				sm : selectModelForChoice_org,
				cm : checkModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_org,
				tbar : [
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
           },
				
				{
					text : '查询',
					iconCls :'silk-add',
					handler : function() {
						org_nextPageType = 'search';
						reloadData();
					}
				},{
					text : '重置',
					iconCls :'silk-add',
					handler : function() {
						resetForm();
					}
				}
				,{
					text : '导出',
					iconCls :'silk-add',
//					hidden:true,
					handler : function() {
                        if(orgid_org!=null&&orgid_org!='') {
                            var param = choiceStore_org.baseParams;


                            var url = webPath + 'mgr/neCardAccountAck_findNeCardAccountAckListDC.action?';
                            for (name in param) {
                                url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                            }

                            window.location.href = url;
                        }else{
                        	Ext.Msg.alert("信息","请选择组织后加载数据");
						}
					}
				}],
			 bbar :new Ext.PagingToolbar( {
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_org,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
			});
	function reloadData(){
		var actTime =Ext.getCmp("s_starttime").getValue();// Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d H:m:s');
		console.log('actTime',actTime);
		if(actTime == null || actTime == ""){
			Ext.Msg.alert('提示', '请设置开始时间');
			return;
		}
		var endtime = Ext.getCmp("e_endtime").getValue();
		choiceStore_org.baseParams={
				'accountCompanyId':orgid_org,
				'startDate':actTime,
				'endDate':endtime,
				start:0,
				limit:page_size
		};
		choiceStore_org.load({});
	}


function resetForm(){
		 Ext.getCmp("s_starttime").setValue(currentTimeValue);
		 Ext.getCmp("e_endtime").setValue();
}




Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();		
	var userMgrPanel_org = new Ext.Panel({
		renderTo : 'ne_card_account_config_div',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ {
			region : 'west',
			width : 300,
			id:'west_panel',
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ treepanel_org ]
		}, {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [  choiceTable_org  ]
		} ]
	});
	Ext.Ajax.request({
		url : webPath+'mgr/orgUser_loadCompanyInfo.action',
		success : function(request,options) {
			var json = Ext.util.JSON.decode(request.responseText);	
			root_org_id=json.orgId;
		}
	});
});

