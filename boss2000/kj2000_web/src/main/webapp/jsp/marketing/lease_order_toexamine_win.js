window.lease_order_toexamine_win = {
	commandPayNeWin:null,
	init : function(order_id) {
		var cpd_store = new Ext.data.Store({
				proxy : new Ext.data.HttpProxy({
					method : 'POST',
					url : webPath + 'mgr/lease_selectLeaseOrderDetail.action'
				}),
				reader : new Ext.data.JsonReader({
					root : 'data',
					totalProperty : 'totalCount'
				},  [
					{
						name : 'order_id'
					}, {
						name : 'order_detail_id'
					}, {
						name : 'sn_num'
					},{
						name : 'supplier_company_id'
					}, {
						name : 'supplier_company_code'
					}, {
						name : 'supplier_company_hierarchy'
					}, {
						name : 'supplier_company_name'
					}, {
						name : 'start_date'
					}, {
						name : 'end_date'
					}, {
						name : 'supplier_pay_price'
					}, {
						name : 'partner_pay_price'
					}, {
						name : 'receipt_address'
					}, {
						name : 'receipt_username'
					}, {
						name : 'receipt_mobile'
					}, {
						name : 'tenant_username'
					}, {
						name : 'tenant_mobile'
					}, {
						name : 'send_status'
					}, {
						name : 'rent_days'
					}, {
						name : 'rent_status'
					}, {
						name : 'order_price'
					}, {
						name : 'remark'
					}
				])
			});
		var selectModelForChoice_u = new Ext.grid.CheckboxSelectionModel({
			checkOnly : false,
			singleSelect : true
		});
			var cpd_columnMode = new Ext.grid.ColumnModel([
			selectModelForChoice_u,
		    		{
		    			header : "order_id",
		    			width : 100,
		    			dataIndex : 'order_id',
		    			hidden : true
		    		},
		    		{
		    			header : "order_detail_id",
		    			width : 100,
		    			dataIndex : 'order_detail_id',
		    			hidden : true
		    		},
		    		{
		    			header : "SN",
		    			width : 100,
		    			dataIndex : 'sn_num',
		    		},
					{
		    			header : "供应方id",
		    			width : 100,
		    			dataIndex : 'supplier_company_id',
		    			hidden : true
		    		},
					{
		    			header : "供应方编码",
		    			width : 100,
		    			dataIndex : 'supplier_company_code',
		    		},
					{
		    			header : "供应方层级",
		    			width : 100,
		    			dataIndex : 'supplier_company_hierarchy',
		    			hidden : true
		    		},{
		    			header : "供应方",
		    			width : 100,
		    			dataIndex : 'supplier_company_name',
		    		},{
		    			header : "租期:天",
		    			width : 80,
		    			dataIndex : 'rent_days',
		    		},{
		    			header : "设备租金",
		    			width : 80,
		    			dataIndex : 'order_price',
		          	},{
			          	header : '合同开始时间',
		          		width : 100,
		    			dataIndex : 'start_date'
		          	},{
		          		header : '合同结束时间',
		          		width : 100,
		    			dataIndex : 'end_date'
		          	},{
		          		header : '供应商应付',
		          		width : 100,
		          		dataIndex : 'supplier_pay_price'
		          	},{
		          		header : '供应商应付',
		          		width : 100,
		          		dataIndex : 'partner_pay_price'
		          	},{
		          		header : '收货人地址',
		          		width : 100,
		          		dataIndex : 'receipt_address'
		          	},{
		          		header : '收货人姓名',
		          		width : 100,
		          		dataIndex : 'receipt_username'
		          	},{
		          		header : '收货人电话',
		          		width : 100,
		          		dataIndex : 'receipt_mobile'
		          	},{
		          		header : '承租方联系人',
		          		width : 100,
		          		dataIndex : 'tenant_username'
		          	},{
		          		header : '承租方联系电话',
		          		width : 100,
		          		dataIndex : 'tenant_mobile'
		          	},{
		    			header : "备注",
		    			width : 120,
		    			dataIndex : 'remark',
		    		},
		    		]);
			var cpd_grid = new Ext.grid.GridPanel({
						cm : cpd_columnMode,
						sm:selectModelForChoice_u,
						viewConfig : {
							forceFit : false
						},
						store : cpd_store,
						tbar : [
						new Ext.form.TextField({
							 id : "sn_num_s",
							 width : 100,
							 emptyText : 'SN码',
							 listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						{
							text : '查询',
							id:'searchbtn1',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},'-',{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						}],
						 bbar :new Ext.PagingToolbar({
								id :'ptb_cpd',
								pageSize : page_size,
								store :cpd_store,
								displayInfo :true,
								displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
								emptyMsg :"没有记录"
							})
					});

			function resetForm(){
				Ext.getCmp("sn_num_s").setValue();
			}
			
			
		//窗口
		commandPayNeWin = new Ext.Window({
			title : '设备明细',
			width : 653,
			height : 400,
			modal : true,
			plain : true, 
			layout : "fit",
			closeAction : 'hide',
			buttons : [ {
				text : '关闭',
				handler : function() {
					commandPayNeWin.hide();
				}
			} ]
		});
		commandPayNeWin.add(cpd_grid);
		
		
		function reloadData(){
			var sn_num ='';
			if(Ext.getCmp("sn_num_s").getValue() != null && Ext.getCmp("sn_num_s").getValue() != undefined){
				sn_num = Ext.getCmp("sn_num_s").getValue();
			};
			cpd_store.baseParams={
					order_id:order_id,
					sn_num:sn_num,
					start:0,
					limit:page_size
			 };
			limitQuery('searchbtn1',cpd_store);
	    };
	   reloadData();
	},
	show : function() {
		commandPayNeWin.show();
	}
};

