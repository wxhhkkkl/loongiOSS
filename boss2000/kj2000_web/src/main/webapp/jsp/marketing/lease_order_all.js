var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 
var group = 'por.order_id';
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/lease_selectLeaseOrderAll.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	},  [ 
		{
			name : 'order_id'
		},{
			name : 'order_num'
		},{
			name : 'order_type'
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
			name : 'rent_days'
		},{
			name : 'start_date'	
		},{
			name : 'end_date'
		},{
			name : 'partner_company_name'
		},{
			name : 'partner_company_code'	
		},{
			name : 'partner_company_hierarchy'	
		},{
			name : 'partner_company_id'
		},{
			name : 'supplier_company_name'
		},{
			name : 'supplier_company_code'	
		},{
			name : 'supplier_company_hierarchy'	
		},{
			name : 'supplier_company_id'
		},{
			name : 'pay_price'	
		},{
			name : 'pay_count'	
		},{
			name : 'audit_status'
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
	return	'<a href="javascript:void(0)" onclick="leaseOrder_range(\'' 
			+ record.data.order_id + '\')">设备明细</a>';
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
				      		header : "供应方",
				      		width : 120,
				      		dataIndex : 'supplier_company_name',
				      	}, 
				      	{
				      		header : "供应方编码",
				      		width : 120,
				      		dataIndex : 'supplier_company_code',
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
				      		header : "设备数量",
				      		width : 100,
				      		dataIndex : 'pay_count',
				      	}, 
				      	{
				      		header : "总支付价格",
				      		width : 120,
				      		dataIndex : 'pay_price',
				      	}, 
				      	{
				      		header : "订单类型",
				      		width : 120,
				      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
				      			var order_type = cellmeta.json.order_type;
				      			if(order_type == 1){
				      				return '租赁';
				      			}else{
				      				return '续租';
				      			}
				      			return value;
				      		},
				      		dataIndex : 'order_type',
				      	}, 
				      	{
				      		header : "发货状态",
				      		width : 120,
				      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
				      			var send_status = cellmeta.json.send_status;
				      			if(send_status == 0){
				      				return '未发货';
				      			}else if(send_status == 1){
				      				return '发货中';
				      			}else if(send_status == 2){
				      				return '发货完成';
				      			}else{
				      				return '发货取消';
				      			}
				      			return value;
				      		},
				      		dataIndex : 'send_status',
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
				    	{
				      		header : "备注",
				      		width : 120,
				      		dataIndex : 'remark',
				      	}, 
				      	{
				      		header: "操作",
				      		dataIndex:"detail",
				      		width:150,
				      		renderer:columnRender
				      	}
			    		],
			defaults:{ 
				align:'center',
				height:80
				},
				
			});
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
						new Ext.form.TextField({
							id : "partner_company",
							width : 120,
							emptyText : '合作方',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							id : "supplier_company",
							width : 120,
							emptyText : '供应方',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							id : "tenant_company",
							width : 120,
							emptyText : '承租方',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.ComboBox({
							fieldLabel : '审核状态',
							id : 's_audit_status',
							valueField : "id",
							displayField : "name",
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : [['0','未审核'],['10','商务审核'],['20','财务审核'],['30','待发货'],['40','已完成'],['50','已取消']]
							}),
							width : 100,
							labelWidth : 80,
							lazyInit :true,
							editable : false,
							mode : "local",
							emptyText : "审核状态",
							triggerAction : "all",
						}),'-',
						{
							text : '查询',
							id:'search_btn',
							iconCls :'silk-add',
							handler : function() {
								group = 'por.order_id';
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
							text : '按订单导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'order_export_button',
							handler : function(item) {
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = choiceStore_stat.baseParams;
								var url =  webPath + 'mgr/lease_selectLeaseOrderAllDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
							}
						},'-',{
							text : '按设备导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'ne_export_button',
							handler : function(item) {
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = choiceStore_stat.baseParams;
								var url =  webPath + 'mgr/lease_selectLeaseOrderAllByNeDC.action?';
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
		var partner_company = Ext.getCmp("partner_company").getValue();
		var supplier_company = Ext.getCmp("supplier_company").getValue();
		var tenant_company = Ext.getCmp("tenant_company").getValue();
		var audit_status = Ext.getCmp("s_audit_status").getValue();
		choiceStore_stat.baseParams={
			'sn_num' : sn_num,
			'order_num' : order_num,
			'partner_company' : partner_company,
			'supplier_company':supplier_company,
			'tenant_company' : tenant_company,
			'audit_status' : audit_status,
			'group':group,
			start:0,
			limit:page_size
		};
		 limitQuery('search_btn',choiceStore_stat);
      };
      
    function resetForm(){
    	Ext.getCmp("s_SN").setValue();
  		Ext.getCmp("s_orderNum").setValue();
  		Ext.getCmp("partner_company").setValue();
		Ext.getCmp("supplier_company").setValue();
		Ext.getCmp("tenant_company").setValue();
		Ext.getCmp("s_audit_status").setValue();
  	}
	
    
    function leaseOrder_range(order_id){
    	lease_order_all_win.init(order_id);
    	lease_order_all_win.show();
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
			renderTo : 'lease_order_all'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    reloadData();
});
