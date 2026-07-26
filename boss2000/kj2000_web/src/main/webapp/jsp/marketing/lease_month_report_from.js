var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 

var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/lease_selectLeaseMonthReportFrom.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'order_charge_id'
			},{
				name : 'order_detail_id'
			},{
				name : 'contract_code'
			}, {
				name : 'supplier_company_id'
			},{
				name : 'supplier_company_code'
			},{
				name : 'supplier_company_name'
			},{
				name : 'supplier_company_hierarchy'
			},{
				name : 'tenant_company_id'
			},{
				name : 'tenant_company_code'	
			},{
				name : 'tenant_company_name'	
			},{
				name : 'tenant_company_hierarchy'	
			},{
				name : 'partner_company_id'	
			},{
				name : 'partner_company_code'	
			},{
				name : 'partner_company_name'	
			},{
				name : 'partner_company_hierarchy'	
			},{
				name : 'charge_num'	
			},{
				name : 'debt_receive'	
			},{
				name : 'debt_true_receive'	
			},{
				name : 'partner_debt_pay'	
			},{
				name : 'depreciation_price'	
			},{
				name : 'supplier_debt_pay'	
			},{
				name : 'sn_num'	
			},{
				name : 'rent_status'	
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
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
			selectModelForChoice_org,
				{ 
	          		header : "ID",
	          		width : 80,
	          		hidden:true,
	          		dataIndex : 'order_charge_id',
	          	}, 
	          	{
	          		header : "账期（自然月）",
	          		width : 100,
	          		dataIndex : 'charge_num',
	          	}, 
	          	{
	          		header : "应收账款",
	          		width : 100,
	          		dataIndex : 'debt_receive',
	          	},
	          	{
	          		header : "SN",
	          		width : 100,
	          		dataIndex : 'sn_num',
	          	}, 
	          	{
	          		header : "实收账款",
	          		width : 100,
	          		dataIndex : 'debt_true_receive',
	          	}, 
	          	{
	          		header : "供应方",
	          		width : 100,
	          		dataIndex : 'supplier_company_name',
	          	}, 
	          	{
	          		header : "供应方客户编码",
	          		width : 100,
	          		dataIndex : 'supplier_company_code',
	          	}, 
	          	{
	          		header : "供应方应付",
	          		width : 100,
	          		dataIndex : 'supplier_debt_pay',
	          	}, 
	          	{
	          		header : "合作方",
	          		width : 100,
	          		dataIndex : 'partner_company_name',
	          	}, 
	          	{
	          		header : "合作方客户编码",
	          		width : 100,
	          		dataIndex : 'partner_company_code',
	          	}, 
	          	{
	          		header : "合作方应付",
	          		width : 100,
	          		dataIndex : 'partner_debt_pay',
	          	}, 
	          	{
	          		header : "承租方",
	          		width : 100,
	          		dataIndex : 'tenant_company_name',
	          	}, 
	          	{
	          		header : "承租客户编码",
	          		width : 100,
	          		dataIndex : 'tenant_company_code',
	          	}, 
	          	{
	          		header : "承租方应付",
	          		width : 100,
	          		dataIndex : 'receipt_address',
	          	}, 
	          	{
	          		header : "收货人姓名",
	          		width : 100,
	          		dataIndex : '',
	          	}, 
	          	{
	          		header : "状态",
	          		width : 100,
	          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
	          			var rent_status = cellmeta.json.rent_status;
	          			if(rent_status == 0){
	          				return '未开始';
	          			}else if(rent_status == 1){
	          				return '租赁中';
	          			}else if(rent_status == 2){
	          				return '合同完成';
	          			}else{
	          				return '已退租';
	          			};
	          			return value;
	          		},
	          		dataIndex : 'rent_status',
	          	}, 
	        	{
	          		header : "备注",
	          		width : 100,
	          		dataIndex : 'remark',
	          	}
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
						id : "charge_num",
						width : 120,
						emptyText : '账期:YYYYMMDD',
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
						fieldLabel : '租赁状态',
						id : 's_rent_status',
						valueField : "id",
						displayField : "name",
						store : new Ext.data.SimpleStore({
							fields : [ 'id', 'name' ],
							data : [['0','未开始'],['1','租赁中'],['2','合同完成'],['3','已退租']]
						}),
						width : 100,
						labelWidth : 80,
						lazyInit :true,
						editable : false,
						mode : "local",
						emptyText : "租赁状态",
						triggerAction : "all",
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
					},'-',
					{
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
							var url =  webPath + 'mgr/lease_selectLeaseMonthReportFromDC.action?';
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
		var charge_num = Ext.getCmp("charge_num").getValue();
		var partner_company = Ext.getCmp("partner_company").getValue();
		var supplier_company = Ext.getCmp("supplier_company").getValue();
		var tenant_company = Ext.getCmp("tenant_company").getValue();
		var rent_status = Ext.getCmp("s_rent_status").getValue();
		choiceStore_stat.baseParams={
			'sn_num' : sn_num,
			'partner_company' : partner_company,
			'supplier_company':supplier_company,
			'tenant_company' : tenant_company,
			'rent_status' : rent_status,
			start:0,
			limit:page_size
		};
		 limitQuery('search_btn',choiceStore_stat);
      };
      
    function resetForm(){
    	Ext.getCmp("s_SN").setValue();
    	Ext.getCmp("partner_company").setValue();
		Ext.getCmp("supplier_company").setValue();
		Ext.getCmp("tenant_company").setValue();
		Ext.getCmp("s_rent_status").setValue();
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
			renderTo : 'lease_month_report_from'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    reloadData();
});
