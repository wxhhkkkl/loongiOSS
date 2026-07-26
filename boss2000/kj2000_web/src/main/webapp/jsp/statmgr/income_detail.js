var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var his_max = 30;
var  pd = 0;
var url = window.location.href;
var flag1='';
var _pay_num='';
/*var company_id = url.substring(url.indexOf("company_id=")+11);*/
var company_id = '';
var teminal_store = new Ext.data.Store({ 
	fields : ['pay_channel_id', 'pay_channel_aliasname'], 
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/statMrg_findPaytypeList.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['pay_channel_id','pay_channel_aliasname'])
});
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
var startDatew = '';
if(Request['startDate']!=null){
	startDatew = Request['startDate']+' 00:00:00';
}
var endDatew = '';
if(Request['startDate']!=null){
	endDatew = Request['endDate']+' 23:59:59';
}

var pay_typew = Request['paytype'];
var _isQueryChildren =  Request['_isQueryChildren'];
_pay_num =  Request['pay_num'];
function zd(){
	if(company_id != null ||deviceId != null   ){
		pd = 1;
	}
}
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findOrderPayDetail.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ {
			name : 'company_name'
		}, 
		{
			name : 'sn_num'
		}, 
		{
			name : 'province_company_name'
		}, {
			name : 'province_company_code'
		}, 
		{
			name : 'alias'
		}, {
			name : 'pay_num'
		}, {
			name : 'pay_price'
		}, {
			name : 'pay_type'
		}, {
			name : 'mobile'
		}, {
			name : 'pay_time'
		}, {
			name : 'pay_channel_name'
		}, {
			name : 'pay_channel_id'
		}, {
			name : 'pay_channel_aliasname'
		}, {
			name : 'device_id'
		}, {
			name : 'is_refund'
		},{
			name : 'discount_name'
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
		}, 	 	 
		{
    			header : "组织",
    			width : 180,
    			dataIndex : 'company_name'
    		}, 	 
		{
    			header : "设备ID",
    			width : 180,
    			dataIndex : 'company_name',
    				hidden : true
    		}, {
    			header : "设备SN",
    			width : 150,
    			dataIndex : 'sn_num',
    			renderer : function (sn_num, cellmeta, record, rowIndex, columnIndex, store) { //拿到当前物流单号 
    				var id = record.data['device_id'];//在此处你可以拿到当前store中任何数据 
    				return "<a href='javascript:void(0)' color = 'blue' onclick='getLogisInfo("+id+")'>"+sn_num+"</a>";
    				//如果添加按钮可以这样 // return "<input type='button' value='跟踪物流' onclick='getLogisInfo("+trackingid+")'>" },
    			}
    		}, {
    			header : "别名",
    			width : 150,
    			dataIndex : 'alias',
    		}, {
    			header : "支付流水号",
    			width : 200,
    			dataIndex : 'pay_num',
    		}, {
    			header : "金额",
    			width : 60,
    			dataIndex : 'pay_price'
    		}, {
    			header : "支付方式",
    			width : 80,
    			dataIndex : 'pay_type',
				renderer:pay_type_renderer
    		},{
				header : "使用优惠券",
				width : 200,
				dataIndex : "discount_name",
				renderer:function(value){
					if(value!=null&&value!=''){
						return value;
					}else{
						return "无";
					}
				}
			},{
    			header : "支付通道",
    			width : 80,
    			dataIndex : 'pay_channel_name'
    		},{
    			header : "支付通道别名",
    			width : 80,
    			dataIndex : 'pay_channel_aliasname'
    		},{
    			header : "支付通道ID",
    			width : 80,
    			dataIndex : 'pay_channel_id',
    			hidden:true,
    		},
    		{
    			header : "手机号",
    			width : 100,
    			dataIndex : 'mobile'
    		}, {
    			header : "是否退款",
    			width : 70,
    			dataIndex : 'is_refund',
    			renderer:function(value){
    					if(value == 1){
    						return '是';
    					}else{
    						return '否';
    					}
    				},
    		},
    		{
    			header : "支付时间",
    			width : 150,
    			renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d H:i:s");
    				}
    			   return '';
    			},
    			dataIndex : 'pay_time'
    		},

	]);
	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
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
//		        new Ext.form.Label({
//      				text : '组织 :'
//      			}),
//      			new Ext.form.TextField({
//      				id : "company_name",
//      				width : 115,
//      				emptyText : '组织'
//      			}),
//      			new Ext.form.Label({
//      				text : 'SN/别名 :'
//      			}),
      			new Ext.form.TextField({
      				id : "ne_no_s",
      				width : 115,
      				emptyText : 'SN/别名'
      			}),
//      			new Ext.form.Label({
//      				text : '支付流水号 :'
//      			}),
      			new Ext.form.TextField({
      				id : "pay_num",
      				width : 115,
      				emptyText : '支付流水号'
      			}),
//      			new Ext.form.Label({
//      				text : '手机号:'
//      			}),
      			new Ext.form.TextField({
      				id : "mobile",
      				width : 115,
      				emptyText : '手机号'
      			}),
//      			new Ext.form.Label({
//					text : '支付方式:'
//				}),
				new Ext.form.ComboBox({
					id : 'pay_type_s',
					width : 80,
					xtype : 'combo',
					name : 'track_time',
					anchor : '100%',
					 editable : false,// 是否允许输入
					emptyText : '支付方式',
					mode : 'local',
					value : '',
					store : new Ext.data.SimpleStore({
						fields : [ 'value', 'text' ],
						data : [[ '1', '现金支付' ],[ '2', '限时免费' ], [ '3', '口令支付' ], [ '4', '首次免费' ], [ '5', '支付宝支付' ], [ '6', '年卡支付' ]]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
					listeners : {
							'select' : function (obj,  record,  index ){	

							} 
						} 
				}),
				new Ext.form.ComboBox({
					width:150,
					fieldLabel : '通道名称',
					id : 'promotion_activity_s',
					allowBlank : true,
					emptyText : '支付通道',
					hiddenName : 'pay_channel_id',
					valueField :'pay_channel_id',
					displayField :'pay_channel_aliasname',
					mode : 'remote',
					store : teminal_store,
					selectOnFocus : true,
					triggerAction : 'all'
				}),
//						new Ext.form.Label({
//							text : '支付时间:'
//						}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d H:i:s',
							width : 150,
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
									var nps3 = new Date(nps2).format("Y-m-d H:i:s");
									Ext.getCmp("endtime").setValue(nps3);
								}
//								if(chashu > his_max) {
//									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//									var nps4 = nps.setDate(nps.getDate() + his_max);
//									var nps5 = new Date(nps4).format("Y-m-d H:i:s");
//									Ext.getCmp("endtime").setValue(nps5);
//								}
							}
						}
						}),
						new Ext.form.DateField({
							id : "endtime",
							format: 'Y-m-d H:i:s',
							width : 150,
							emptyText : '结束时间',
						/*	value: new Date(),*/
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();
//								var chashu = (npse1 - nps1) / 86400000;
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d H:i:s");
									Ext.getCmp("starttime").setValue(nps3);
								}
//								if(chashu > his_max) {
//									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//									var nps4 = npse.setDate(npse.getDate() - his_max);
//									var nps5 = new Date(nps4).format("Y-m-d H:i:s");
//									Ext.getCmp("starttime").setValue(nps5);
//								}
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
								var url =  webPath + 'mgr/statMrg_findOrderPayDetailDC.action?';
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
		var actTime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s');
		if(actTime == null || actTime == ""){
			Ext.Msg.alert('提示', '请设置开始时间');
		}else{
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'company_id':company_id,
//				'company' : Ext.getCmp("company_name").getValue(),
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'snNum' : Ext.getCmp("ne_no_s").getValue(),
				'pay_channel_id' : Ext.getCmp("promotion_activity_s").getValue(),
				'payNum' : Ext.getCmp("pay_num").getValue(),
				'payType' : Ext.getCmp('pay_type_s').getValue(),
				'mobile' : Ext.getCmp("mobile").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
		}
	function reloadDataInit(){
		var iqc = 0;
		var stime = startDatew;
		var etime = endDatew;
		console.log(startDatew);
		console.log(endDatew);
		if( pd != 1){
			iqc = Ext.getCmp("isQueryChildren").getValue()?1:0;
			stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s');
			etime= Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s');
		}else{
			iqc = _isQueryChildren;
			Ext.getCmp("starttime").setValue(startDatew);
			Ext.getCmp("endtime").setValue(endDatew);
			Ext.getCmp("isQueryChildren").setValue(_isQueryChildren==1);
			Ext.getCmp("pay_num").setValue(_pay_num);
		}
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
//				'company_name' : '',
				'isQueryChildren':iqc,
				'company_id':company_id,
				'snNum' : '',
				'alias' : '',
				'payNum' : _pay_num,
				'payType' : pay_typew,
				'mobile' : '',
				'deviceId' :deviceId,
				'startDate' : stime,
				'endDate' : etime,
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function resetForm(){
//		Ext.getCmp("company_name").setValue();
		Ext.getCmp("ne_no_s").setValue();
//		Ext.getCmp("company_name").setValue();
		Ext.getCmp("pay_num").setValue();
		Ext.getCmp("promotion_activity_s").setValue();
		Ext.getCmp("pay_type_s").setValue();
		Ext.getCmp("mobile").setValue();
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
				url : webPath+'mgr/statMrg_findOrderPayDetailSum.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					var je = '';
					var dd = '';
					if(data==null ||data.data[0] == null){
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
Ext.onReady(function() {
	
	zd();
	var stat_panel = '';
//	if(pd == 1){
	if(pd==1){
		 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [/*{
				region : 'west',
				width : 200,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepaneltrack2 ]
			},*/{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			},{
				region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				} ],
			renderTo : 'income_detail'
		});
		 reloadDataInit();
//		 task.delay(3000);
	}else{
		 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				id:'west_panel',
				width : 300,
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
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				}
			],
			renderTo : 'income_detail'
		});
		
	}
	
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	voltage_nextPageType = 'treesearch';
//	    reloadDataInit();
//	    task.delay(3000); 
});
