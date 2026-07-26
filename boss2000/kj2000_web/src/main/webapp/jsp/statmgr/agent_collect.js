var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var his_max = 30;
var company_id = '';
var flag1='';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_agentCollect.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_id'
		},
		{
			name : 'company_name'
		}, {
			name : 'company_code'
		},
		 
		{
			name : 'device_cnt'
		}, {
			name : 'name'
		},  {
			name : 'scene1_id'
		},{
			name : 'inspect_count'
		},{
			name : 'valid_inspect_count'
		}, {
			name : 'wxpay_count'
		}, {
			name : 'firstfree_count'
		}, {
			name : 'password_count'
		}, {
			name : 'yearcard_count'
		}, {
			name : 'pay_sum'
		}, {
			name : 'output'
		}, {
			name : 'trans'
		}, {
			name : 'singlePrice'
		}, {
			name : 'check_day_count'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	/*selectModelForChoice_stat,*/
     		 {
    			header : "组织Id",
    			width : 120,
    			dataIndex : 'company_id',
    			hidden : true
    		}, {
    			header : "场景Id",
    			width : 120,
    			dataIndex : 'scene1_id',
    			hidden : true
    		}, {
    			header : "组织",
    			width : 150,
    			dataIndex : 'company_name'
    		}, {
    			header : "客户编码",
    			width : 80,
    			dataIndex : 'company_code'
    		},{
    			header : "设备台数",
    			width : 100,
    			dataIndex : 'device_cnt',
    		}, {
    			header : "场景",
    			width : 120,
    			dataIndex : 'name',
    		}, {
    			header : "总检测数",
    			width : 100,
    			dataIndex : 'inspect_count',
    		}, {
    			header : "净检测数",
    			width : 100,
    			dataIndex : 'valid_inspect_count',
    		}, {
    			header : "现金支付数",
    			width : 100,
    			dataIndex : 'wxpay_count',
    		}, {
    			header : "免费支付数",
    			width : 100,
    			dataIndex : 'firstfree_count',
    		}, {
    			header : "口令支付数",
    			width : 100,
    			dataIndex : 'password_count',
    		}, {
    			header : "年卡支付数",
    			width : 100,
    			dataIndex : 'yearcard_count',
    		}, {
    			header : "支付金额",
    			width : 100,
    			dataIndex : 'pay_sum'
    		}, {
    			header : "转化率",
    			width : 80,
    			dataIndex : 'trans'
    		}, {
    			header : "客单价",
    			width : 100,
    			dataIndex : 'singlePrice'
    		}, 
    		{
    			header : "单台日产出",
    			width : 100,
    			dataIndex : 'output'
    		},
    		
    		{
    			header: "详情",
    			dataIndex:"查看",
    			width:160,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    			/*	return " <button type='button' onclick='jump("+record.get('company_id')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('company_id')+","+record.get('scene1_id')+")'>详情</a>";
    				},
				
    		}]);	
	
	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.Label({
						text : '层级汇总:',
					}),				
					isQueryChildrenCheckBox,
//		        new Ext.form.Label({
//      				text : '组织名称 :'
//      			}),
//      			new Ext.form.TextField({
//      				id : "company_name",
//      				width : 115,
//      				emptyText : '组织名称'
//      			}),
//						new Ext.form.Label({
//							text : '时间范围:'
//						}),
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
								var chashu = (npse1 - nps1) / 86400000;
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("endtime").setValue(nps3);
								}
//								if(chashu > his_max) {
//									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//									var nps4 = nps.setDate(nps.getDate() + his_max);
//									var nps5 = new Date(nps4).format("Y-m-d");
//									Ext.getCmp("endtime").setValue(nps5);
//								}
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
//								if(chashu > his_max) {
//									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//									var nps4 = npse.setDate(npse.getDate() - his_max);
//									var nps5 = new Date(nps4).format("Y-m-d");
//									Ext.getCmp("starttime").setValue(nps5);
//								}
							}
						}
						}),
//						new Ext.form.Label({
//							text : '场景:'
//						}),
						new Ext.form.ComboBox({
							triggerAction : "all",
							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheScene1Data()
							}),
							editable : false,
							labelWidth : 80,
							id : 'scene1_id_s',
							fieldLabel : '大场景',
							width : 80,
							displayField : "name",
							valueField : "id",
							mode : "local",
							//value:0,默认值
							emptyText : "大场景",
							listeners : {
							     select : function(combo, record, index) {
							    	 /*scene2_combo.clearValue();*/
							    	 var arr = getCacheScene2Data(record.data.id);
							    	 scene2_combo.store.loadData(arr);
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
								
								
								start_value = '' ;
							    date_value = '';
							    if(param['endDate'] != null && param['endDate'] != ''){
									var date = new Date(param['endDate']);  
								    date_value=date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + date.getMinutes() + ':' + date.getSeconds();  
								}
								if(param['startDate'] != null && param['startDate'] != ''){
									var datetwo = new Date(param['startDate']);  
									start_value=datetwo.getFullYear() + '-' + (datetwo.getMonth() + 1) + '-' + datetwo.getDate() + ' ' + datetwo.getHours() + ':' + datetwo.getMinutes() + ':' + datetwo.getSeconds(); 
								}
								param['startDate'] = start_value;
								param['endDate'] =  date_value ;
								var url =  webPath + 'mgr/statMrg_agentCollectDC.action?';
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
					})
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id' : company_id,
//				'company' : Ext.getCmp("company_name").getValue(),
				'sceneId' : Ext.getCmp("scene1_id_s").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat);
      }
	
	function jump(company_id,scene1_id){
		var stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
		var etime = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		Ext.Ajax.request({
            url:'income_Analysis.jsp',
            params:{company_id:company_id,
            	scene1_id:scene1_id},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	/*  document.location.href="income_Analysis.jsp?company_id="+company_id+"&startDate="+stime+"&endDate="+etime+"&scene1_id="+scene1_id;*/
            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
            	  var curtab = 'docs-设备收入日分析';
            	  parenttab.remove(curtab);
            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/income_Analysis.jsp?company_id="+company_id+"&startDate="+stime+"&endDate="+etime+"&scene1_id="+scene1_id+"&_isQueryChildren="+_isQueryChildren, "设备收入日分析");
              }
            }
     });
	}
	
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
//				'company_name' : '',
				'company_id' : company_id,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'sceneId' : '',
				'startDate' :   Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat);
      }
	
	function resetForm(){
//		Ext.getCmp("company_name").setValue();
		Ext.getCmp("scene1_id_s").setValue();
		Ext.getCmp("starttime").setValue(currentTime);
		Ext.getCmp("endtime").setValue();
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
		expandPath3(node,treepaneltrack2,'west_panel');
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
	        	  searchCompany(treepaneltrack2);
	        	  Ext.getCmp("monite_search_company").setValue('');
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

	///==============树结束================
Ext.onReady(function() {
//    reloadDataInit();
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
			renderTo : 'agent_collect'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    
});
