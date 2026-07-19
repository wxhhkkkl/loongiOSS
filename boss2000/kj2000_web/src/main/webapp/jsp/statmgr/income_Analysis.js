var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var  pd = 0;
var  company_id = '';
var flag1='';
function GetRequest() {   
	   var url = location.search; //获取url中"?"符后的字串   
	   var theRequest = new Object();   
	   if (url.indexOf("?") != -1) {   
	      var str = url.substr(1);   
	      strs = str.split("&");   
	      for(var i = 0; i < strs.length; i ++) {   
	         var value = unescape(strs[i].split("=")[1]);
	         theRequest[strs[i].split("=")[0]]=isBlank(value)?'':value;   
	      }   
	   }   
	   return theRequest;   
	}   
var Request = new Object();
Request = GetRequest();
var company_id = Request['company_id'];
var deviceId = Request['deviceId'];
var scene1_id = Request['scene1_id'];
var startDate = Request['startDate'];
var endDate = Request['endDate'];
var _isQueryChildren = Request['_isQueryChildren'];
function zd(){
	if(company_id != null ||deviceId != null ||scene1_id != null  ){
		pd = 1;
	}
}
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findDevicePayDetailByDay.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_name'
		}, 
		{
			name : 'sn_num'
		}, 
		{
			name : 'province_company_name'
		}, 
		{
			name : 'device_name'
		},
		{
			name : 'inspect_count'
		},
		{
			name : 'pay_sum'
		}, {
			name : 'pay_count'
		}, {
			name : 'scene1_id'
		}, {
			name : 'scene2_id'
		}, {
			name : 'pay_day'
		}, {
			name : 'device_id'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     	 /* selectModelForChoice_stat,*/
		{
			header : "一级组织",
			width :140,
			dataIndex : 'province_company_name'
		}, {
    			header : "组织名称",
    			width : 160,
    			dataIndex : 'company_name',
    		},{
	  			header : "设备Id",
	  			width : 200,
	  			dataIndex : 'device_id',
	  			hidden : true
     	  	},{
    			header : "sn",
    			width : 160,
    			dataIndex : 'sn_num',
    			renderer : function (sn_num, cellmeta, record, rowIndex, columnIndex, store) { //拿到当前物流单号 
    				var id = record.data['device_id'];//在此处你可以拿到当前store中任何数据 
    				return "<a href='javascript:void(0)' color = 'blue' onclick='getLogisInfo("+id+")'>"+sn_num+"</a>" 
    				//如果添加按钮可以这样 // return "<input type='button' value='跟踪物流' onclick='getLogisInfo("+trackingid+")'>" },
    			}
    		}, {
    			header : "别名",
    			width : 160,
    			dataIndex : 'device_name',
    		}, {
    			header : "检测数",
    			width : 65,
    			dataIndex : 'inspect_count'
    		}, {
    			header : "支付数",
    			width : 65,
    			dataIndex : 'pay_count'
    		}, {
    			header : "收入",
    			width : 100,
    			dataIndex : 'pay_sum',
    			xtype: 'numbercolumn',
    			format: '0.00',
    		}, {
    			header : "支付时间",
    			width :100,
    			dataIndex : 'pay_day'
    		}, {
    			header : "大场景",
    			width :100,
    			renderer:scene1_id_render,
    			dataIndex : 'scene1_id'
    		}, 
    		{
    			header : "小场景",
    			width :100,
    			renderer:scene2_id_render,
    			dataIndex : 'scene2_id'
    		},
    		
    		]);	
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
//				        new Ext.form.Label({
//		      				text : 'SN/别名'
//		      			}),
		      			new Ext.form.TextField({
		      				id : "sn_num_s",
		      				width : 120,
		      				emptyText : 'SN/别名'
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
//		      			new Ext.form.Label({
//		      				text : '组织'
//		      			}),
//		      			new Ext.form.TextField({
//		      				id : "company_s",
//		      				width : 80,
//		      				emptyText : '组织'
//		      			}), 
//		      			new Ext.form.Label({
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
							labelWidth : 100,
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
//						new Ext.form.Label({
//							text : '时间查询:'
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
						}),{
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
								var url =  webPath + 'mgr/statMrg_findDevicePayDetailByDayDC.action?';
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
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'company_id' : company_id,
				'deviceId' : deviceId,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'sn_num' :Ext.getCmp("sn_num_s").getValue(),
				'endPrice' : Ext.getCmp("sn_num_endPrice").getValue(),
//				'company' :Ext.getCmp("company_s").getValue(),
				'scene1_id' :Ext.getCmp("scene1_id_s").getValue(),
				'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	
	function reloadDataInit(){
		
	
		var iqc = 0;
		var stime = startDate;
		var etime = endDate;
		if( pd != 1){
			iqc = Ext.getCmp("isQueryChildren").getValue()?1:0;
			stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
			etime= Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
			scene1_id = Ext.getCmp("scene1_id_s").getValue();
			deviceId = '';
			company_id='';
		}else{
			if(deviceId=='undefind'){
				deviceId='';
			}
			iqc = _isQueryChildren;
			Ext.getCmp("starttime").setValue(startDate);
			Ext.getCmp("endtime").setValue(endDate);
		}
		
		
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':iqc,
				'company_id' : company_id,
				'deviceId' : deviceId,
				'scene1_id': scene1_id,
				'starttime' : stime,
				'endtime' : etime,
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function resetForm(){
		
		Ext.getCmp("starttime").setValue(currentTime);
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("sn_num_s").setValue();
		Ext.getCmp("sn_num_endPrice").setValue();
//		Ext.getCmp("company_s").setValue();
		Ext.getCmp("scene1_id_s").setValue();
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
	treepaneltrack2.addListener('click',function(node, e){
//			resetForm();
			company_id = node.id;
			reloadData();
	});	
	treepaneltrack2.addListener('beforeclick',function(node, e){
		 if(!limitQueryFlag){
			 Ext.Msg.alert("提示","数据加载中,请稍后再试");
			 return false;
		 }
	});	
	///==============树结束================
	 var bbarStore = function(){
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
				url : webPath+'mgr/statMrg_findDevicePayDetailByDayCount.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					if(data!=null){
						var je = '';
						var dd = '';
						var bb = '';
						if(data.data[0] == null){
							je = 0;
							dd = 0;
							bb = 0;
						}else{
							je = data.data[0].priceSum  ;
							dd = data.data[0].countSum  ;
							bb = data.data[0].inspectSum  ;
						}
						var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询金额总计：'+'<font size="2em" color="black">'+je+'</font>元,</font><font size="2em" color="black">'+'订单总计：'+'<font size="2em" color="black">'+dd+'</font>单,</font>'+'<font size="2em" color="black">检测数总计：'+'<font size="2em" color="black">'+bb+'</font>个。</font></div>';
						/*Ext.getCmp('mylabel1').setText('本次查询的汇总结果为：金额总计'+je+'元'+',订单总计'+dd+'单');*/
						 document.getElementById('mylabel1').innerHTML =tj;
					}
					limitQueryFlag=true;
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
  };
	
	
Ext.onReady(function() {
	 zd();
	 voltage_nextPageType = 'treesearch';
	 var  stat_panel = '';
	if(pd == 1){
//	 if(false){
		 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			},{
				region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				}  ],
			renderTo : 'income_Analysis'
		});
		 reloadDataInit();
	}else{
		 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			 border:false,
			 baseCls: 'my-panel-no-border',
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
			},{
				region: "south",
				   xtype :'label',
			        id :'mylabel1',
			        html : "查询金额订单数汇总",
				},
			],
			renderTo : 'income_Analysis'
		});
	}
	
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
});
