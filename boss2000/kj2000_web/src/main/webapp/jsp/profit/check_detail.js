var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';

//查询所有银行商户号
var payTenantNo_store = new Ext.data.Store({ 
	fields : ['pay_tenant_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/checkBillDif_findAllTenant.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['pay_tenant_no','pay_channel_aliasname'])
});
var teminal_store = new Ext.data.Store({ 
	fields : ['pay_channel_id', 'pay_channel_aliasname'], 
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/statMrg_findPaytypeList.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['pay_channel_id','pay_channel_aliasname'])
});
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/checkBillDif_findCheckDetail.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			  {
			name : 'pay_tenant_no'
		},  {
			name : 'pay_channel_aliasname'
		},  {
			name : 'check_batch_id'
		},
		 {
			name : 'order_num'
		}, {
			name : 'pay_num'
		}, {
			name : 'is_refund'
		}, {
			name : 'pay_status'
		}, {
			name : 'customer_bank_num'
		}, {
			name : 'pay_price'
		}, {
			name : 'customer_actual_amount'
		}, {
			name : 'settlement_amount'
		}, {
			name : 'refund_num'
		}, {
			name : 'service_charge'
		}, {
			name : 'service_rate'
		}, {
			name : 'remark'
		}, {
			name : 'pay_time'
		}, {
			name : 'settlement_time'
		}, {
			name : 'pay_channel_name'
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
			header : "对账批次",
			width : 55,
			dataIndex : 'check_batch_id',
		},{
    			header : "订单号",
    			width : 150,
    			dataIndex : 'order_num',
    		}, {
    			header : "支付流水号",
    			width : 200,
    			dataIndex : 'pay_num',
    		}, {
    			header : "商户号",
    			width : 120,
    			dataIndex : 'pay_tenant_no',
    		}, {
    			header : "商户别名",
    			width : 120,
    			dataIndex : 'pay_channel_aliasname',
    		}, {
    			header : "支付金额",
    			width : 70,
    			dataIndex : 'pay_price',
    		},  {
    			header : "对方账号",
    			width : 150,
    			dataIndex : 'customer_bank_num'
    		}, {
    			header : "实付金额",
    			width : 80,
    			dataIndex : 'customer_actual_amount'
    		}, {
    			header : "清算金额",
    			width : 80,
    			dataIndex : 'settlement_amount'
    		}, {
    			header : "退款单号",
    			width : 150,
    			dataIndex : 'refund_num'
    		}, {
    			header : "手续费",
    			width : 80,
    			dataIndex : 'service_charge'
    		}, {
    			header : "费率",
    			width : 80,
    			dataIndex : 'service_rate'
    		},  {
    			header : "备注",
    			width : 120,
    			dataIndex : 'remark'
    		},  {
    			header : "支付时间",
    			width : 160,
    			dataIndex : 'pay_time',
    			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
	    			},
    		},  {
    			header : "支付完成时间",
    			width : 160,
    			dataIndex : 'settlement_time',
    			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
	    			},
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
    		},{
    			header : "支付状态",
    			width : 150,
    			dataIndex : 'pay_status',
    			renderer : pay_stats_s
    		}
    		]);
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.TextField({
						 id : "order_num_s",
						 width : 150,
						 emptyText : '订单号'
					}),
					new Ext.form.TextField({
						 id : "pay_num_s",
						 width : 150,
						 emptyText : '支付流水号'
					}),
					new Ext.form.ComboBox({
						fieldLabel : '银行商户',
						id : 'pay_tenant_no_s',
						name : 'pay_tenant_no',
						valueField : 'pay_tenant_no',
						displayField : 'pay_channel_aliasname',
						hiddenName : 'pay_tenant_no',
						store : payTenantNo_store,
						
						triggerAction:'all',
						lazyInit :true,
						editable : false,
			            width : 120,
			            anchor:'95%',
			        	mode : "local",
			            emptyText : '银行商户',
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
			        new Ext.form.ComboBox({
			            id : 'is_refund_s',
			            width : 100,
			            editable : false,
			            name : 'is_refund',
			            mode : "local",
			            emptyText : '是否退款',
			            store : new Ext.data.SimpleStore({
			                fields : [ 'id', 'name' ],
			                data : [['0','否'],['1','是']]
			            }),
			            triggerAction:'all',
			            valueField : 'id',
			            displayField : 'name'
			        }),
			        new Ext.form.DateField({
						id : "starttime",
						format: 'Y-m-d',
						width : 150,
						emptyText : '开始时间',
						value :yestoday(),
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
						width : 150,
						emptyText : '结束时间',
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
						}
						,'-',{
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
								var order_num = Ext.getCmp("order_num_s").getValue();
								var pay_num = Ext.getCmp("pay_num_s").getValue();
								var pay_tenant_no = Ext.getCmp("pay_tenant_no_s").getValue();
								var pay_channel_id = Ext.getCmp("promotion_activity_s").getValue();
								var startDate = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
								var endDate  = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
							
								 window.location.href =  webPath + 'mgr/checkBillDif_findCheckDetailDC.action?'
								 + '&order_num=' + order_num
								 + '&pay_num=' + pay_num
								 + '&pay_channel_id=' + pay_channel_id
								 + '&pay_tenant_no=' + pay_tenant_no
								 + '&endDate=' + endDate
								 + '&startDate=' +  startDate;
							}
						}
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
				'pay_tenant_no' : Ext.getCmp("pay_tenant_no_s").getValue(),
				'pay_channel_id' : Ext.getCmp("promotion_activity_s").getValue(),
				'is_refund' : Ext.getCmp("is_refund_s").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		 limitQuery('searchbtn',choiceStore_stat,true);
      }
	
	

	function resetForm(){
		Ext.util.Format.date(Ext.getCmp("starttime").setValue(currentTime),'Y-m-d'),
		Ext.util.Format.date(Ext.getCmp("endtime").setValue(),'Y-m-d'),
		Ext.getCmp("order_num_s").setValue();
		Ext.getCmp("pay_tenant_no_s").setValue();
		Ext.getCmp("promotion_activity_s").setValue();
		Ext.getCmp("pay_num_s").setValue();
		Ext.getCmp("is_refund_s").setValue();
	}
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
				url : webPath+'mgr/checkBillDif_findCheckDetailPriceSum.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					var payprice = '';
					var refundPrice = '';
					if(data==null ||data.data[0] == null){
						payprice = 0;
						refundPrice = 0;
					}else{
						payprice = data.data[0].sumPayPrice  ;
						refundPrice = data.data[0].sumRefundPrice  ;
					}
					var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询支付金额总计：'+'<font size="2em" color="black">'+payprice+'</font>元,</font><font size="2em" color="black">'+'总退款金额：'+'<font size="2em" color="black">'+refundPrice+'</font>元。</font></div>';
					 document.getElementById('mylabel1').innerHTML =tj;
					 limitQueryFlag=true;
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
  };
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
		},{
			region: "south",
			   xtype : 'label',
		        id : 'mylabel1',
		        html : "外部对账金额汇总",
			} ],
		renderTo : 'check_detail'
	});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    payTenantNo_store.reload();
//	    reloadDataInit();
});
function yestoday(){
    var today = new Date();
    today.setDate(today.getDate()-1);
    return Ext.util.Format.date(today,'Y-m-d')
}