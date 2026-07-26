var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var company_id = '';
var his_max = 30;
var flag1='';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findSummaryDeviceForScene.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'deviceId'
		},
		{
			name : 'company_id'
		},
		{
			name : 'province_company_name'
		},
		{
			name : 'company_name'
		},{
			name : 'scene1_id'
		}, {
			name : 'sn_num'
		}, {
			name : 'device_name'
		}, {
			name : 'NAME'
		}, {
			name : 'reportNum'
		}, {
			name : 'valid_inspect_count'
		}, {
			name : 'totalFee'
		}, {
			name : 'wxPay'
		}, {
			name : 'firstfree_count'
		}, {
			name : 'password_count'
		}, {
			name : 'yearcard_count'
		}, {
			name : 'trans'
		}, {
			name : 'singlePrice'
		}, {
			name : 'output'
		},{
			name:'check_day_count'
		}, {
			name : 'device_type_id'
		}])
	});


	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});

	var checkModelForChoice_stat = new Ext.grid.ColumnModel({columns:[
	/*selectModelForChoice_stat,*/
     		 {
    			header : "设备Id",
    			width : 120,
    			dataIndex : 'deviceId',
    			hidden : true
    		}, {
    			header : "场景Id",
    			width : 120,
    			dataIndex : 'scene1_id',
    			hidden : true
    		}, {
    			header : "组织Id",
    			width : 120,
    			dataIndex : 'company_id',
    			hidden : true
    		}, {
    			header : "一级组织",
    			width : 180,
    			dataIndex : 'province_company_name'
    		},{
    			header : "组织",
    			width : 180,
    			dataIndex : 'company_name'
    		}, {
    			header : "sn码",
    			width : 160,
    			dataIndex : 'sn_num',
    			renderer : function (sn_num, cellmeta, record, rowIndex, columnIndex, store) { //拿到当前物流单号 
    				var id = record.data['deviceId'];//在此处你可以拿到当前store中任何数据 
    				return "<a href='javascript:void(0)' color = 'blue' onclick='getLogisInfo("+id+")'>"+sn_num+"</a>" ;
    				//如果添加按钮可以这样 // return "<input type='button' value='跟踪物流' onclick='getLogisInfo("+trackingid+")'>" },
    			}
    		}, {
    			header : "别名",
    			width : 160,
    			dataIndex : 'device_name',
    		}, {
    			header : "设备场景",
    			width :80,
    			renderer:scene1_id_render,
    			dataIndex : 'scene1_id'
    		}, {
    			header : "总检测数",
    			width : 70,
    			dataIndex : 'reportNum'
    		}, {
    			header : "净检测数",
    			width : 70,
    			dataIndex : 'valid_inspect_count'
    		},  {
    			header : "支付金额",
    			width : 70,
    			dataIndex : 'totalFee'
    		},{
    			header : "现金支付数",
    			width : 70,
    			dataIndex : 'wxPay'
    		},{
    			header : "免费支付数",
    			width : 70,
    			dataIndex : 'firstfree_count'
    		},{
    			header : "口令支付数",
    			width : 70,
    			dataIndex : 'password_count'
    		},{
    			header : "年卡支付数",
    			width : 70,
    			dataIndex : 'yearcard_count'
    		}, {
    			header : "转化率",
    			width : 70,
    			dataIndex : 'trans'
    		}, {
    			header : "客单价",
    			width : 70,
    			xtype: 'numbercolumn',
                format: '0.00',
    			dataIndex : 'singlePrice'
    		}, 
    		{
    			header : "单台日产出",
    			width : 80,
    			xtype: 'numbercolumn',
                format: '0.00',
    			dataIndex : 'output'
    		},{
    			header : "日活跃台数累计",
    			width : 100,
    			xtype: 'numbercolumn',
    			dataIndex :'check_day_count'
    		}, {
    			header : "版本",
    			width : 100,
    			hidden : true,
    			renderer:device_type_id_render,
    			dataIndex : 'device_type_id',//1:基础版；2租赁版
    		},{
    			header: "详情",
    			dataIndex:"查看",
    			width:200,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    			/*	return " <button type='button' onclick='jump("+record.get('deviceId')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('company_id')+","+record.get('deviceId')+","+record.get('scene1_id')+","+record.get('startDate')+","+record.get('endDate')+")'>详情</a>&nbsp;&nbsp;&nbsp;&nbsp;";
    				},
				
    		}]});	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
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
//		        new Ext.form.Label({
//      				text : '组织 :'
//      			}),
//      			new Ext.form.TextField({
//      				id : "company_s",
//      				width : 115,
//      				emptyText : '组织'
//      			}),
//      			new Ext.form.Label({
//      				text : 'SN/别名 :'
//      			}),
      			new Ext.form.TextField({
      				id : "sn_num_s",
      				width : 120,
      				emptyText : '别名/SN'
      			}),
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
						new Ext.form.TextField({
		      				id : "sn_num_endPrice",
		      				width : 60,
		      				emptyText : '最大金额',
		      				listeners: {
								change: function() {
									var endPrice = Ext.getCmp("sn_num_endPrice").getValue();
									var msgPrice =  /^\d+(\.\d+)?$/;
									if (!msgPrice.exec(endPrice) && endPrice != "") {
										Ext.getCmp("sn_num_endPrice").setValue();
										Ext.Msg.alert("提示", "请输入正确的数字格式");
					                }
								}
							}
		      			}),
//						new Ext.form.Label({
//							text : '是否有营收:'
//						}),
					/*	new Ext.form.ComboBox({
							id : 'noRevenue_s',
							width : 80,
							xtype : 'combo',
							name : 'track_time',
							anchor : '100%',
							emptyText : '是否有营收',
							mode : 'local',
							value : '',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '2', '是' ],[ '1', '否' ]]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
							listeners : {
									'select' : function (obj,  record,  index ){	

									} 
								} 
						}),*/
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
							fieldLabel : '场景',
							width : 80,
							displayField : "name",
							valueField : "id",
							mode : "local",
							//value:0,默认值
							emptyText : "大场景",
							listeners : {
							     select : function(combo, record, index) {
							    	 /*scene2_combo.clearValue();*/
							    	// var arr = getCacheScene2Data(record.data.id);
							    	// scene2_combo.store.loadData(arr);
							     }
							}
						}),	
				new Ext.form.ComboBox({
							triggerAction : "all",
							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheDeviceTypeIdData()
							}),
							editable : false,
							labelWidth : 40,
							id : 'device_type_id_s',
							fieldLabel : '版本:',
							width : 80,
							displayField : "name",
							valueField : "id",
							mode : "local",
							value:'',//默认值
							emptyText : "版本"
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
								var url =  webPath + 'mgr/statMrg_findSummaryDeviceForScenefindCMp.action?';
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
//				'company' : Ext.getCmp("company_s").getValue(),
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id' : company_id,
				'endPrice' : Ext.getCmp("sn_num_endPrice").getValue(),
				'snNum' : Ext.getCmp("sn_num_s").getValue(),
				'device_type_id' : Ext.getCmp("device_type_id_s").getValue(),
			//	'noRevenue' : Ext.getCmp('noRevenue_s').getValue(),
				'sceneId' : Ext.getCmp("scene1_id_s").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size,
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }

	 function jump(company_id,deviceId,scene1_id){
			var stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
			var etime = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
			Ext.Ajax.request({
	            url:'income_Analysis.jsp',
	            params:{company_id:company_id,deviceId:deviceId,
	            	scene1_id:scene1_id},//参数列表
	            callback:function(options,success,response){//回调函数
	              if(success){
	            	 /* document.location.href="income_Analysis.jsp?company_id="+company_id+"&startDate="+stime+"&endDate="+etime+"&scene1_id="+scene1_id;*/
	            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
	            	  var curtab = 'docs-设备收入日分析';
	            	  parenttab.remove(curtab);
	            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/income_Analysis.jsp?company_id="+company_id+"&deviceId="+deviceId+"&startDate="+stime+"&endDate="+etime+"&scene1_id="+scene1_id, "设备收入日分析");
	              }
	            }
	     });
		}
	
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company' : '',
				'sn_num' : '',
				'sceneId' : '',
				'endPrice' : '',
				'noRevenue' : '',
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' :Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	 var bbarStore =  function(){
		   var param = choiceStore_stat.baseParams;
			var data = "";
			for(name in param){
				if(data == ""){
					data +=name+"="+encodeURIComponent(param[name]);
				}else{
					data += '&'+name+"="+encodeURIComponent(param[name]);
				}
				
			}
			$.ajax({
				type : 'POST',
				url : webPath+'mgr/statMrg_findSumDeviceForScene.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					var pc = '';
					var pn = '';
					var isn = '';
					if(data.data[0]==null){
						pn = 0;
						pc = 0;
						isn =0;
//						tra =0;
					}else{
						pn = data.data[0].paySum  ;
						pc = data.data[0].payCount  ;
						isn = data.data[0].inspectCount  ;
//						tra = data.data[0].tran  ;
					}
					var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询金额总计：'+'<font size="2em" color="black">'+pn+'</font>元,</font><font size="2em" color="black">'+'检测数总计：'+'<font size="2em" color="black">'+isn+'</font>单。</font>'+'<font size="2em" color="black">支付数总计：'+'<font size="2em" color="black">'+pc+'</font>单。</font></div>';
					/*Ext.getCmp('mylabel1').setText('本次查询的汇总结果为：金额总计'+je+'元'+',订单总计'+dd+'单');*/
					 document.getElementById('mylabel1').innerHTML =tj;
					 limitQueryFlag=true;
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
   };
	 
	 
	function resetForm(){
//		Ext.getCmp("company_s").setValue();
		Ext.getCmp("scene1_id_s").setValue();
		Ext.getCmp("sn_num_s").setValue();
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("device_type_id_s").setValue();
	//	Ext.getCmp("noRevenue_s").setValue();
		Ext.getCmp("sn_num_endPrice").setValue();
		Ext.getCmp("starttime").setValue(currentTime);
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
	          emptyText:'快速检索组织',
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
			, { region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				}
				],
			renderTo : 'agent_scene'
		}
	);
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    
});


	
