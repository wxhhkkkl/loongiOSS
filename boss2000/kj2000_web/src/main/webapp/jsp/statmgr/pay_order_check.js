var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';

var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findPayOrder.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
//		      {
//			name : 'rownumber'
//		},
		{
			name : 'order_id'
		}, {
			name : 'order_num'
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
			name : 'pay_status'
		}])
	});

	Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
		renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
			if(store.lastOptions.params!=null){
				var pageindex=store.lastOptions.params.start;  
				return pageindex + rowIndex + 1;  
			} else {  
				 return rowIndex + 1;  
			}  

		}
	});
	
	var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) {  
		return   '<a href="javascript:void(0)" onclick="detail_open(\'' + record.data.order_num + '\', \'' + record.data.order_id + '\')">验证</a>';
	};
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_stat,
			
			{
    			header : "ID",
    			width : 60,
    			hidden:true,
    			dataIndex : 'order_id'
    		},{
    			header : "订单号",
    			width : 150,
    			dataIndex : 'order_num',
    		}, {
    			header : "支付流水号",
    			width : 200,
    			dataIndex : 'pay_num',
    		}, {
    			header : "支付金额",
    			width : 70,
    			dataIndex : 'pay_price',
    		}, {
    			header : "支付方式",
    			width : 80,
    			dataIndex : 'pay_type',
    			renderer:pays_type_renderer
    		}, {
    			header : "手机号",
    			width : 150,
    			dataIndex : 'mobile'
    		}, {
    			header : "支付时间",
    			width : 160,
    			dataIndex : 'pay_time',
    			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
	    			},
    		},{
    			header : "支付状态",
    			width : 150,
    			dataIndex : 'pay_status',
    			renderer : pay_stats_s
    		}
//    		,{
//    			header : "创建时间",
//    			width : 120,
//    			hidden:true,
//    			renderer: function(val) {
//    				if(val){
//    					 return new Date(val.time).format("Y-m-d H:i:s");
//    				}
//    			   return '';
//    			},
//    			dataIndex : 'crt_time'
//    		}
    		,{
    			header: "操作",
    			dataIndex:"detail",
    			width:100,
    			renderer:columnRender
    		}
    		
    		]);
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
//					new Ext.form.Label({
//						text : '订单号 :'
//					}),
					new Ext.form.TextField({
						 id : "order_num_s",
						 width : 150,
						 emptyText : '订单号'
					}),
//					new Ext.form.Label({
//						text : '支付流水号 :'
//					}),
					new Ext.form.TextField({
						 id : "pay_num_s",
						 width : 150,
						 emptyText : '支付流水号'
					}),
//					new Ext.form.Label({
//						text : '支付时间 :'
//					}),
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
							if(chashu > his_max) {
								Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
								var nps4 = nps.setDate(nps.getDate() + his_max);
								var nps5 = new Date(nps4).format("Y-m-d");
								Ext.getCmp("endtime").setValue(nps5);
							}
						}
					}
					}),
					new Ext.form.DateField({
						id : "endtime",
						format: 'Y-m-d',
						width : 115,
						emptyText : '结束时间',
					/*	value: new Date(),*/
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
							if(chashu > his_max) {
								Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
								var nps4 = npse.setDate(npse.getDate() - his_max);
								var nps5 = new Date(nps4).format("Y-m-d");
								Ext.getCmp("starttime").setValue(nps5);
							}
						}
					}
					}),
				
						{
							text : '查询',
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
						}
//						,'-',{
//							text : '导出',
//							type : 'button',
//							iconCls :'exporticon',
//							id : 'export_button',
//							handler : function(item) {
//							
//								 var batch_num_s =  Ext.getCmp("batch_num_s").getValue();
//								var status_s =Ext.getCmp('status_s').getValue();
//							
//								 window.location.href =  webPath + 'mgr/commandPay_findDeviceCommendDetailByDayDC.action?'
//								 + '&batch_num_s=' + batch_num_s
//								 + '&status_s=' + status_s
//								 + '&nextPageType=' +  voltage_nextPageType;
//							}
//						}
						],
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
				'order_num' : Ext.getCmp("order_num_s").getValue(),
				'pay_num' : Ext.getCmp("pay_num_s").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	
	function detail_open(order_num,pay_num){
		if(!order_num){
			return;
		}
		aform_teminal.form.reset();
		initwechat(order_num);
		addWindow_teminal.show();
	};
	
	function initwechat(order_num){
		Ext.Ajax.request({
			url : webPath+'mgr/statMrg_checkOrder.action',
			params :{'order_num':order_num},
		    success:function(request,options){
		    		var result = Ext.util.JSON.decode(request.responseText);
		    		Ext.getCmp("outTradeNo").setValue(result.result.outTradeNo);
		    		Ext.getCmp("transactionId").setValue(result.result.transactionId);
		    		Ext.getCmp("cashFee").setValue(result.result.cashFee/100);
		    		Ext.getCmp("tradeState").setValue(wx_pay_status(result.result.tradeState));
		    		Ext.getCmp("tradeStateDesc").setValue(result.result.tradeStateDesc);
		    		
		    	}
		});
	};
	
	var aform_teminal = new Ext.FormPanel(
			{
				id : 'add-form-teminal',
				formid : 'addformogr',
				labelWidth : 60, // label settings here cascade unless overridden
				method : 'POST',
				labelAlign : 'left',
				frame : true,
				bodyStyle : 'padding: 5px 5px 0',
				width : 'auto',
				defaults : {
					anchor : '0',
					width : 90
				},
				autowidth : true,
				buttonAlign : 'center',
				defaultType : 'textfield',
				items : [
				         
				         {
				        	 fieldLabel : '订单号',
				        	 id : 'outTradeNo',
				        	 name : 'outTradeNo',
				             disabled : true,
				        	 
						 },
						 {
				        	 fieldLabel : '微信流水号',
				        	 id : 'transactionId',
				        	 name : 'transactionId',
				             disabled : true,
				        	 
						 },
						 {
				        	 fieldLabel : '支付金额',
				        	 id : 'cashFee',
				        	 name : 'cashFee',
				             disabled : true,
				        	 
						 },
						 {
				        	 fieldLabel : '支付状态1',
				        	 id : 'tradeState',
				        	 name : 'tradeState',
				             disabled : true
				        	 
						 },
						 {
				        	 fieldLabel : '状态描述',
				        	 id : 'tradeStateDesc',
				        	 name : 'tradeStateDesc',
				             disabled : true,
				        	 
						 },
						 ]
			});
	
	
	var addWindow_teminal = new Ext.Window({
		title : '微信查询',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 'auto',
		width : 320,
		autoShow : true,
		buttons : [{
			text : '取消',   
			handler : function() {
				addWindow_teminal.hide();
			}
		} ]
	});
	addWindow_teminal.add(aform_teminal);
//	function reloadDataInit(){
//		choiceStore_stat.baseParams={
//				'nextPageType' : voltage_nextPageType,
//				start:0,
//				limit:page_size
//		 };
//		 choiceStore_stat.load({});
//      }
	function resetForm(){
		
		Ext.getCmp("order_num_s").setValue();
		Ext.getCmp("pay_num_s").setValue();
	}
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} ],
			renderTo : 'command_pay'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	    voltage_nextPageType = 'search';
//	    reloadDataInit();
});
