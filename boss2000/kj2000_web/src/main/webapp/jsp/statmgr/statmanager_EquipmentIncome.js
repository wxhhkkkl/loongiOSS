var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var searchValue_org='';
var pd=0;
var flag1='';
function GetRequest() {   
	   var url = location.search; //获取url中"?"符后的字串   
	   var theRequest = new Object();   
	   if (url.indexOf("?") != -1) {   
	      var str = url.substr(1); 
	      strs = str.split("&");   
	      for(var i = 0; i < strs.length; i ++) {   
	         theRequest[strs[i].split("=")[0]]=unescape(strs[i].split("=")[1]);   
	      }   
	   }   
	   return theRequest;   
	}   

var Request = new Object();
Request = GetRequest();
var company_id = Request['company_id'];
var starttime = Request['startDate'];
var endtime = Request['endDate'];
var _isQueryChildren = Request['_isQueryChildren'];
function zd(){
	if(company_id != null && company_id!='' ){
		pd = 1;
	}
}
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_devicestatEquipmentIncome.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_id'
		},
		{
			name : 'paytype'
		}, 
		{
			name : 'province_company_name'
		}, {
			name : 'province_company_code'
		},
		{
			name : 'company_name'
		},{
			name : 'device_id'
		},{
			name : 'sn_num'
		}, {
			name : 'alias'
		},  {
			name : 'pay_type'
		}, {
			name : 'pay_sum'
		}, {
			name : 'pay_count'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     	  /*selectModelForChoice_stat,*/
		{
			header : "一级组织",
			width : 180,
			dataIndex : 'province_company_name'
		},{
			header : "客户编码",
			width : 80,
			dataIndex : 'province_company_code'
		},{
	  			header : "组织Id",
	  			width : 200,
	  			dataIndex : 'company_id',
	  			hidden : true
     	  	},{
	  			header : "支付Id",
	  			width : 200,
	  			dataIndex : 'paytype',
	  			hidden : true
     	  	},{
    			header : "组织",
    			width : 180,
    			dataIndex : 'company_name'
    		},{
	  			header : "设备Id",
	  			width : 200,
	  			dataIndex : 'device_id',
	  			hidden : true
     	  	},{
    			header : "SN码",
    			width : 180,
    			dataIndex : 'sn_num',
    			renderer : function (sn_num, cellmeta, record, rowIndex, columnIndex, store) { //拿到当前物流单号 
    				var id = record.data['device_id'];//在此处你可以拿到当前store中任何数据 
    				return "<a href='javascript:void(0)' color = 'blue' onclick='getLogisInfo("+id+")'>"+sn_num+"</a>" 
    				//如果添加按钮可以这样 // return "<input type='button' value='跟踪物流' onclick='getLogisInfo("+trackingid+")'>" },
    			}
    			
    		}, {
    			header : "别名",
    			width : 180,
    			dataIndex : 'alias',
    		}, {
    			header : "支付方式",
    			width : 100,
    			dataIndex : 'pay_type',
				renderer:pay_type_renderer
    		}, {
    			header : "金额",
    			width : 100,
    			dataIndex : 'pay_sum'
    		}, 
    		{
    			header : "订单数量",
    			width : 100,
    			dataIndex : 'pay_count'
    		},
    		
    		{
    			header: "详情",
    			dataIndex:"查看",
    			width:200,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    			/*	return " <button type='button' onclick='jump("+record.get('agent_id')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('company_id')+","+record.get('device_id')+","+record.get('paytype')+")'>详情</a>&nbsp;&nbsp;&nbsp;&nbsp;";
    				},
    		}]);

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
							text : ' 包含下级:',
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
//		      			new Ext.form.Label({
//		      				text : '组织'
//		      			}),
//		      			new Ext.form.TextField({
//		      				id : "company_s",
//		      				width : 80,
//		      				emptyText : '组织'
//		      			}), 
//		      			new Ext.form.Label({
//							text : '支付方式:'
//						}),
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
						new Ext.form.ComboBox({
							id : 'pay_type_s',
							width : 120,
							xtype : 'combo',
							name : 'track_time',
							anchor : '100%',
							emptyText : '支付方式',
							mode : 'local',
							value : '',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '1', '现金支付' ],[ '2', '限时免费' ], [ '3', '口令支付' ], [ '4', '首次免费' ], [ '5', '支付宝支付' ], [ '6', '康加年卡' ] ]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
							listeners : {
									'select' : function (obj,  record,  index ){	

									} 
								} 
						}),
//						new Ext.form.Label({
//							text : '支付时间:'
//						}),
						new Ext.form.DateField({
							id : "s_starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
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
							emptyText : '结束时间',
							/*value: new Date(),*/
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
						} ,'-',{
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
								var url =  webPath + 'mgr/statMrg_devicestatEquipmentIncomeDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
//								console.log(start_value);
								window.location.href =url;
							}
						},  '-'],
				 bbar : 
				        new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录",
						
					}),
					
				     
					
					
					
			});
	
	
	
	
	/**
	 * 查询按钮专用
	 * 与左侧树联动
	 * 
	 * **/
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'company_id' : company_id,
//				'company_name' : Ext.getCmp("company_s").getValue(),
				'endPrice' : Ext.getCmp("sn_num_endPrice").getValue(),
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'sn_num' :Ext.getCmp('sn_num_s').getValue(),
				'pay_type' :Ext.getCmp('pay_type_s').getValue(),
				'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
				'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	
	
	function jump(company_id,deviceId,pay_type){
		var stime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
		var etime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
		var _isQueryChildren= Ext.getCmp("isQueryChildren").getValue()?1:0;
		Ext.Ajax.request({
            url:'income_detail.jsp',
            params:{company_id:company_id,deviceId:deviceId,
            	pay_type:pay_type},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
//            	  document.getElementById("mainbuttn").src="statmgr/income_detail.jsp?company_id="+company_id+"&deviceId="+deviceId+"&startDate="+stime+"&endDate="+etime+"&paytype="+pay_type+"&_isQueryChildren="+_isQueryChildren;
            	//  document.location.href="income_Analysis.jsp??company_id="+company_id+"&deviceId="+deviceId+"&startDate="+stime+"&endDate="+etime+"&paytype="+pay_type+"&_isQueryChildren="+_isQueryChildren;
           	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的 id
            	  var curtab = parenttab.getActiveTab().id;     //获得当前活动标签id
           	  var curtab = 'docs-支付明细';
           	  parenttab.remove(curtab); //关闭当前获得页签*/ 
          	      parenttab.loadClass($("#URLH").val()+"jsp/statmgr/income_detail.jsp?company_id="+company_id+"&deviceId="+deviceId+"&startDate="+stime+"&endDate="+etime+"&paytype="+pay_type+"&_isQueryChildren="+_isQueryChildren, "支付明细");
              }
            }
     });
	}

	
	function reloadDataInit(){
		var iqc = 0;
		var stime = starttime;
		var etime = endtime;
		if( pd != 1){
			iqc = Ext.getCmp("isQueryChildren").getValue()?1:0;
			stime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
			etime= Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
		}else{
			iqc = _isQueryChildren;
			Ext.getCmp("s_starttime").setValue(starttime);
			Ext.getCmp("e_endtime").setValue(endtime);
			Ext.getCmp("isQueryChildren").setValue(iqc);
		}
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
//				'company_name' : '',
				'isQueryChildren':iqc,
				'company_id' : company_id,
				'sn_num' :'',
				'pay_type' :'',
				'starttime' : stime,
				'endtime' : etime,
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	
	var bbarStore=function(){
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
				url : webPath+'mgr/statMrg_deviceStatEquipmentIncomeSelect.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					var je = '';
					var dd = '';
					if(data.data[0] == null){
						je = 0;
						dd = 0;
					}else{
						je = data.data[0].priceSum  ;
						dd = data.data[0].countSum  ;
					}
					var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询金额总计：'+'<font size="2em" color="black">'+je+'</font>元,</font><font size="2em" color="black">'+'订单总计：'+'<font size="2em" color="black">'+dd+'</font>单。</font></div>';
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
		Ext.getCmp("pay_type_s").setValue();
		Ext.getCmp("sn_num_s").setValue();
		Ext.getCmp("s_starttime").setValue(currentTime);
		Ext.getCmp("sn_num_endPrice").setValue();
		Ext.getCmp("e_endtime").setValue();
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
	        	  Ext.getCmp("monite_search_company").setValue('');
	        	  searchCompany(treepaneltrack2);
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
	  				});//初始化TreeFilter 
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
	zd();
    voltage_nextPageType = 'treesearch';
	var stat_panel='';
	if(pd==1){
		stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			 border:false,
			 baseCls: 'my-panel-no-border',
			items : [
//				{
//				region : 'west',
//				width : 300,
//				collapsible : true,
//				layout : 'fit',
//				split:true,
//				items : [ treepaneltrack2 ]
//			},
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			}/*, { region: "south",
				title:"金额订单数汇总", 
				height : 80,
				items : [choiceTable_stats],
				},  */
			, {
				region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				},
			 ],
			renderTo : 'statmanager_EquipmentIncome'
		});
		reloadDataInit();
	}else{
		stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			 border:false,
			 baseCls: 'my-panel-no-border',
			items : [ {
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
			}/*, { region: "south",
				title:"金额订单数汇总", 
				height : 80,
				items : [choiceTable_stats],
				},  */
			, {
				region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				},
			 ],
			renderTo : 'statmanager_EquipmentIncome'
		});
	}
	

		

		// 页面尺寸发生改变
		Ext.EventManager.onWindowResize(function() {
			var viewSizeObj = Ext.getBody().getViewSize();
			stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
		});
		
		
	});
