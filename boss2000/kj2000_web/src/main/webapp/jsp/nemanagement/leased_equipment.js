var  viewSizeObj = Ext.getBody().getViewSize();
var winwidth = 450; // 增加或修改窗体宽度
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var company_id = '';
var searchValue_org='';
var his_max = 30;
var flag1='';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/device_findRentNeInfo.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'ne_id'
		},
		{
			name : 'company_id'
		},{
			name : 'company1_id'
		},
		{
			name : 'province_company_name'
		},{
			name : 'province_company_code'
		},
		{
			name : 'company_name'
		}, {
			name : 'ne_no'
		}, {
			name : 'device_name'
		}, {
			name : 'start_time'
		}, {
			name : 'end_time'
		}, {
			name : 'rent_price'
		}, {
			name : 'deposit_price'
		}, {
			name : 'rent_status'
		}, {
			name : 'stop_date'
		}, {
			name : 'remark'
		}, {
			name : 'hierarchy'
		}, {
			name : 'rent_days'
		}, {
			name : 'rent_month_price'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var tbar_btn_org =  new Ext.Toolbar({  
	    items: [ '-',{
			text : '管理租期',
			type : 'button',
			iconCls :'silk-add',
			id : 'edit_tenancy',
			handler : function(item) {
				var selArray = selectModelForChoice_stat.getSelections();
				if (selArray.length == 1) {
					Ext.getCmp("modi-form-org").getForm().loadRecord(selectModelForChoice_stat.getSelected());
							modiWindow_org.show();	
				} else {
					Ext.Msg.alert('警告', '请选择一台设备！');
				}
			}
		}]  
	});  
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({columns:[
	selectModelForChoice_stat,
     		 {
    			header : "设备Id",
    			width : 120,
    			dataIndex : 'ne_id',
    			hidden : true
    		}, {
    			header : "一级组织Id",
    			width : 120,
    			dataIndex : 'company1_id',
    			hidden : true
    		},  {
    			header : "设备hierarchy",
    			width : 120,
    			dataIndex : 'hierarchy',
    			hidden : true
    		}, {
    			header : "组织Id",
    			width : 120,
    			dataIndex : 'company_id',
    			hidden : true
    		}, {
    			header : "一级组织",
    			width : 150,
    			dataIndex : 'province_company_name'
    		},{
    			header : "客户编码",
    			width : 80,
    			dataIndex : 'province_company_code'
    		},{
    			header : "组织",
    			width : 150,
    			dataIndex : 'company_name'
    		}, {
    			header : "sn码",
    			width : 120,
    			dataIndex : 'ne_no',
    		}, {
    			header : "别名",
    			width : 120,
    			dataIndex : 'device_name',
    		}, {
    			header : "开始时间",
    			width : 115,
    			dataIndex : 'start_time',
    		}, {
    			header : "结束时间",
    			width : 115,
    			dataIndex : 'end_time',
    		}, {
    			header : "租期",
    			width : 70,
    			dataIndex : 'rent_days',
    		},  {
    			header : "租金",
    			width : 70,
    			dataIndex : 'rent_price',
    		},{
    			header : "月租金",
    			width : 70,
    			dataIndex : 'rent_month_price',
    		}, {
    			header : "保证金",
    			width : 70,
    			dataIndex : 'deposit_price',
    		}, {
    			header : "租用状态",
    			width : 70,
    			dataIndex : 'rent_status',
    			renderer :function (sn_num, cellmeta, record, rowIndex, columnIndex, store) {  
    				var rent_status_type = record.data['rent_status'];
    				if(rent_status_type == 1){
    					return "有效";
    				}else if(rent_status_type == 0){
    					return "无效";
    				}else{
    					return "无效";
    				}
    			}
    		}, {
    			header : "退租时间",
    			width : 115,
    			dataIndex : 'stop_date',
    		}, {
    			header : "备注",
    			width : 100,
    			dataIndex : 'remark',
    		}]});	

	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm : selectModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.Label({
						id:'isQueryChildrenLabel',
						text : '包含下级:'
					}),	
					isQueryChildrenCheckBox,
      			new Ext.form.TextField({
      				id : "sn_num_s",
      				width : 120,
      				emptyText : '别名/SN'
      			}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								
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
							id:'searchbtn',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						},'-',{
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
								var url =  webPath + 'mgr/device_findRentNeInfoDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;

							}
						},  '-'],listeners: {  
				            'render': function () {  
				            	tbar_btn_org.render(this.tbar);   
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
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id' : company_id,
				'ne_no' : Ext.getCmp("sn_num_s").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size,
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,false);
      }
	function resetForm(){
		Ext.getCmp("sn_num_s").setValue();
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("starttime").setValue();
	}
	//================树开始====================
	var root_track = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技"  
	});  

	var loader_track = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	loader_track.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});
	loader_track.on("load", function(loader,node){ 
		expandPath3(node,treepaneltrack2,'west_panel',2);
	});
	var treepaneltrack2 = new Ext.tree.TreePanel({  
		    root : root_track,  
		    loader : loader_track,  
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
	    tbar:[{  
	        iconCls: 'icon-expand-all',  
	        tooltip: '展开',  
	        handler: function(){ 
	        	treepaneltrack2.expandAll();
	        	},  
	        scope: this  
	      }, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepaneltrack2.collapseAll(); 
	        	},  
	        scope: this  
	      }, '-',{  
	          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	          tooltip: '刷新',  
	          handler : function() {  
	        	  Ext.getCmp("monite_search_company").setValue('');
	        	  searchCompany(treepaneltrack2);
	          }  
	      }, new Ext.form.TextField({
	          width: 160, 
	          id : 'monite_search_company',
	          emptyText:'快速检索组织/客户编码',
	          enableKeyEvents: true,
	          listeners:{
	      		render: function(f){
	      			this.filter = new QM.ux.TreeFilter(treepaneltrack2,{
	      				clearAction : 'expand',
	      				ignoreFolder:false
	      			});
	      		},
	              keyup: {//添加键盘点击监听
	              	
	                  fn:function(t,e){
	                	  if(e.getKey()==13){
	                		  searchCompany(treepaneltrack2);
	                    	}
	                    }
	                }
	      	}
	      }), '-', { 
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '搜索',
			          handler: function(){
			        	  searchCompany(treepaneltrack2);
		              }
		        }]
	});  
	treepaneltrack2.addListener('beforeclick',function(node, e){
		 if(!limitQueryFlag){
			 Ext.Msg.alert("提示","数据加载中,请稍后再试");
			 return false;
		 }
	});
	treepaneltrack2.addListener('click',function(node, e){
			company_id = node.id;
			reloadData();
	});	
	var searchtree = new Ext.util.DelayedTask(function(){
		Ext.getCmp("monite_search_company").filter.filter(searchValue_org);
	});
	///==============树结束================
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				width : 300,
				id:'west_panel',
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepaneltrack2 ]
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} 
				],
			renderTo : 'leased_equipment'
		}
	);
	//设置按钮隐现状态
	initButton();
	checkResource();
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    
});

/* 数据修改 */
var modiform_org = new Ext.FormPanel(
		{
			id : 'modi-form-org',
			formid : 'modiformorg',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			buttonAlign : 'left',
			defaultType : 'textfield',
			fileUpload : true,  
		    layout : "form",
			items : [
						{	
							fieldLabel : '设备ID',
							id : 'm_ne_id',
							name : 'ne_id',
							hidden:true,
							hideLabel : true,
						},{
							fieldLabel : 'SN',
							id : 'm_sn_num',
							name : 'ne_no',
							readOnly:true
						},{
							fieldLabel : '别名',
							id : 'm_device_name',
							name : 'device_name',
							readOnly:true
						},{
							fieldLabel : '一级组织id',
							id : 'm_company1_id',
							name : 'company1_id',
							hidden:true,
							hideLabel : true,
						},{
							fieldLabel : '组织id',
							id : 'm_companyid',
							name : 'company_id',
							hidden:true,
							hideLabel : true,
						},{
							fieldLabel : '设备hierarchy',
							id : 'm_hierarchy',
							name : 'hierarchy',
							hidden:true,
							hideLabel : true,
						},{
							fieldLabel : '租期开始时间',
							id : 'm_start_time',
							name : 'start_time',
							xtype: 'datefield',
							format: 'Y-m-d',
							allowBlank:false,
						},{
							fieldLabel : '租期结束时间',
							id : 'm_end_time',
							name : 'end_time',
							xtype: 'datefield',
							format: 'Y-m-d',
							allowBlank:false
						},{
							fieldLabel : '租期(天)',
							id : 'm_rent_days',
							name : 'rent_days',
							allowBlank:false
						},{
							fieldLabel : '租金',
							id : 'm_rent_price',
							name : 'rent_price',
							allowBlank:false
						},{
							fieldLabel : '月租金',
							id : 'm_rent_month_price',
							name : 'rent_month_price',
							allowBlank:false
						},{
							fieldLabel : '保证金',
							id : 'm_deposit_price',
							name : 'deposit_price',
							allowBlank:false
						},{
							fieldLabel : '备注',
							id : 'm_remark',
							name : 'remark',
						}
						 ]

		});
var modiWindow_org = new Ext.Window({
	title : '修改租期信息',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'or_save',
		handler : function() {
			// 表单验证通过
			if (modiform_org.form.isValid()) {
				// 提交form
				console.log(modiform_org.form);
				modiform_org.form.submit( {
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath+'mgr/device_updateRentNe.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							modiWindow_org.hide();
							var node= treepanel_org.getNodeById(orgid_org);
							node.reload();
							modiform_org.form.reset();
							choiceStore_org.reload();
						});
							choiceStore_org.reload();
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}
				});
			}
		}

	}, {
		text : '取消',
		handler : function() {
			modiform_org.form.reset();
			modiWindow_org.hide();
		}
	} ]
});
modiWindow_org.add(modiform_org);
//按钮权限
function initButton(){
	var edit_tenancy = Ext.getCmp("edit_tenancy");
	
	if(edit_tenancy){edit_tenancy.hide();};
}
//检测所具有权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=leased_equipment.jsp',
		  success : function(response, options) {
	          var btnresponseArray = Ext.util.JSON.decode(response.responseText);
	          var btnjsondata = btnresponseArray.data;
	          var btnlength =  btnjsondata.length;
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
	        			  if(btn_ext){
	        				  btn_ext.show();
	        			  }else{
	        				  btn_ext.hide();
	        			  }
	        		  }
	        	  }
	          }
	      }
	}); 
}
