var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/lease_selectLeaseOrderDeliver.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'order_id'
			},{
				name : 'order_detail_id'
			},{
				name : 'order_num'
			},{
				name : 'sn_num'
			},{
				name : 'contract_code'
			}, {
				name : 'tenant_company_id'
			},{
				name : 'tenant_company_code'
			},{
				name : 'tenant_company_hierarchy'
			},{
				name : 'tenant_company_name'
			},{
				name : 'tenant_mobile'
			},{
				name : 'tenant_username'
			},{
				name : 'rent_days'
			},{
				name : 'start_date'	
			},{
				name : 'end_date'
			},{
				name : 'supplier_company_name'
			},{
				name : 'supplier_company_code'	
			},{
				name : 'supplier_company_id'
			},{
				name : 'partner_company_name'
			},{
				name : 'partner_company_code'	
			},{
				name : 'partner_company_id'
			},{
				name : 'pay_price'	
			},{
				name : 'receipt_address'	
			},{
				name : 'receipt_username'	
			},{
				name : 'receipt_mobile'	
			},{
				name : 'audit_status'	
			},{
				name : 'send_status'	
			},{
				name : 'sn_num'	
			},{
				name : 'remark'	
			},
		])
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
	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : true
	});
	
	//操作栏
	var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
		var end_date = new Date(record.data.end_date.time).format("Y-m-d");
		var audit_status = 0;
		if (record.data.send_status == 1) {
			abnt = "已收货";
			send_status = 2;
		}else if(record.data.send_status == 0){
			abnt = "发货";
			send_status = 1;
		}else{
			return "";
		}
		return	'<a href="javascript:void(0)" onclick="order_deliver(\'' 
				+ send_status + '\', \'' 
				+ record.data.sn_num + '\', \'' 
				+ end_date + '\', \'' 
				+ record.data.order_id + '\', \'' 
				+ record.data.tenant_company_id + '\', \'' 
				+ record.data.order_detail_id + '\')">'+abnt+'</a>';
	};
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
			selectModelForChoice_org,
				{ 
	          		header : "订单ID",
	          		width : 80,
	          		hidden:true,
	          		dataIndex : 'order_id',
	          	}, 
	          	{ 
	          		header : "详情ID",
	          		width : 80,
	          		hidden:true,
	          		dataIndex : 'order_detail_id',
	          	}, 
	          	{ 
	          		header : "承租方ID",
	          		width : 80,
	          		hidden:true,
	          		dataIndex : 'tenant_company_id',
	          	}, 
	          	{
	          		header: "操作",
	          		dataIndex:"detail",
	          		width:100,
	          		renderer:columnRender
	          	},
	          	{
	          		header : "订单号",
	          		width : 120,
	          		dataIndex : 'order_num',
	          	}, 
	          	{
	          		header : "合同号",
	          		width : 120,
	          		dataIndex : 'contract_code',
	          	}, 
	          	{
	          		header : "SN",
	          		width : 120,
	          		dataIndex : 'sn_num',
	          	}, 
	          	{
	          		header : "承租方",
	          		width : 120,
	          		dataIndex : 'tenant_company_name',
	          	}, 
	          	{
	          		header : "承租方编码",
	          		width : 120,
	          		dataIndex : 'tenant_company_code',
	          	}, 
	          	{
	          		header : "承租方联系电话",
	          		width : 120,
	          		dataIndex : 'tenant_mobile',
	          	}, 
	          	{
	          		header : "承租方联系人",
	          		width : 120,
	          		dataIndex : 'tenant_username',
	          	}, 
	          	{
	          		header : "租期:天",
	          		width : 120,
	          		dataIndex : 'rent_days',
	          	}, 
	          	{
		          	header : '合同开始时间',
	          		width : 120,
		          	renderer: function(val) {
	    				if(val){
	    					 return new Date(val.time).format("Y-m-d");
	    				}
	    			   return '';
	    			},
	    			dataIndex : 'start_date'
	          	}, 
	          	{
	          		header : '合同结束时间',
	          		width : 120,
		          	renderer: function(val) {
	    				if(val){
	    					 return new Date(val.time).format("Y-m-d");
	    				}
	    			   return '';
	    			},
	    			dataIndex : 'end_date'
	          	}, 
	          	{
	          		header : "供应方编码",
	          		width : 120,
	          		dataIndex : 'supplier_company_code',
	          	}, 
	          	{
	          		header : "供应方",
	          		width : 120,
	          		dataIndex : 'supplier_company_name',
	          	}, 
	          	{
	          		header : "合作方",
	          		width : 120,
	          		dataIndex : 'partner_company_name',
	          	}, 
	          	{
	          		header : "合作方编码",
	          		width : 120,
	          		dataIndex : 'partner_company_code',
	          	}, 
	          	{
	          		header : "支付价格",
	          		width : 120,
	          		dataIndex : 'pay_price',
	          	}, 
	          	{
	          		header : "收货人地址",
	          		width : 120,
	          		dataIndex : 'receipt_address',
	          	}, 
	          	{
	          		header : "收货人姓名",
	          		width : 120,
	          		dataIndex : 'receipt_username',
	          	}, 
	          	{
	          		header : "收货人电话",
	          		width : 120,
	          		dataIndex : 'receipt_mobile',
	          	}, 
	          	{
	          		header : "审核状态",
	          		width : 120,
	          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
	          			var audit_status = cellmeta.json.audit_status;
	          			if(audit_status == 10){
	          				return '商务审核';
	          			}else if(audit_status == 20){
	          				return '财务审核';
	          			}else if(audit_status == 30){
	          				return '待发货';
	          			}else if(audit_status == 40){
	          				return '已完成';
	          			}else{
	          				return '已取消';
	          			};
	          			return value;
	          		},
	          		dataIndex : 'audit_status',
	          	}, 
//	          	{
//	          		header : "发货状态",
//	          		width : 120,
//	          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
//	          			var send_status = cellmeta.json.send_status;
//	          			if(send_status == 0){
//	          				return '未发货';
//	          			}else if(send_status == 1){
//	          				return '发货中';
//	          			}else if(send_status == 2){
//	          				return '发货完成';
//	          			}else{
//	          				return '发货取消';
//	          			};
//	          			return value;
//	          		},
//	          		dataIndex : 'send_status',
//	          	}, 
	        	{
	          		header : "备注",
	          		width : 120,
	          		dataIndex : 'remark',
	          	}, 
	          	
	    		],
	defaults:{ 
		align:'center',
		height:80
		},
		
	}
			
			);
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm:selectModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
						new Ext.form.TextField({
							id : "s_SN",
							width : 120,
							emptyText : 'SN',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							id : "s_orderNum",
							width : 120,
							emptyText : '订单号',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						{
							text : '查询',
							id:'search_btn',
							iconCls :'silk-add',
							handler : function() {
								reloadData();
							}
						},'-',{
							text : '重置',
							id:'reset',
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
								var url =  webPath + 'mgr/lease_selectLeaseOrderDeliverDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
							}
						}],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	
	//查询
	function reloadData(){
		var sn_num = Ext.getCmp("s_SN").getValue();
		var order_num = Ext.getCmp("s_orderNum").getValue();
		choiceStore_stat.baseParams={
			'sn_num' : sn_num,
			'order_num' : order_num,
			'audit_status' : 30,
			start:0,
			limit:page_size
		};
		 limitQuery('search_btn',choiceStore_stat);
      };
      
    function resetForm(){
    	Ext.getCmp("s_SN").setValue();
  		Ext.getCmp("s_orderNum").setValue();
  	}
	

	function order_deliver(send_status,sn_num,end_date,order_id,tenant_company_id,order_detail_id){
		Ext.Ajax.request({
            url: webPath + 'mgr/lease_leaseOrderDeliver.action',
            params: {
					'send_status':send_status,
					'sn_num':sn_num,
					'end_date':end_date,
					'order_id':order_id,
					'tenant_company_id':tenant_company_id,
					'order_detail_id':order_detail_id
            },
            success: function (request,action) {
                var json = Ext.util.JSON.decode(request.responseText);
                var msg = json.msg;
                Ext.Msg.alert('提示',msg);
                if(msg == "success"){
                	reloadData();
                }
            },
            failure: function () {
                Ext.Msg.show({
                    title: '错误提示',
                    msg: '修改时发生错误!',
                    buttons: Ext.Msg.OK,
                    icon: Ext.Msg.ERROR
                });
            }
        });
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
			renderTo : 'lease_order_deliver'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    reloadData();
});
