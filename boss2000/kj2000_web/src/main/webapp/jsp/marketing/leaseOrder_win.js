window.leaseOrder_win = {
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
						},'-',{
							text : '修改',
							iconCls :'silk-add',
							handler : function(item) {
								var selArray = selectModelForChoice_u.getSelections();
								if (selArray.length == 1) {
									var record=selectModelForChoice_u.getSelections()[0];
									var data = record.data;
									var order_detail_id= data.order_detail_id;
									var order_id= data.order_id;
									var sn_num= data.sn_num;
									var supplier_company_code= data.supplier_company_code;
									var supplier_company_name= data.supplier_company_name;
									var start_date= data.start_date;
									var end_date= data.end_date;
									var rent_days= data.rent_days;
									var order_price= data.order_price;
									var tenant_username= data.tenant_username;
									var receipt_address= data.receipt_address;
									var receipt_username= data.receipt_username;
									var receipt_mobile= data.receipt_mobile;
									var tenant_mobile= data.tenant_mobile;
									var remark= data.remark;
									Ext.getCmp("sn_num_u").setValue(sn_num);
									Ext.getCmp("order_detail_id_u").setValue(order_detail_id);
									Ext.getCmp("supplier_company_code_u").setValue(supplier_company_code);
									Ext.getCmp("supplier_company_name_u").setValue(supplier_company_name);
									Ext.getCmp("start_date_u").setValue(start_date);
									Ext.getCmp("rent_days_u").setValue(rent_days);
									Ext.getCmp("end_date_u").setValue(end_date);
									Ext.getCmp("order_price_u").setValue(order_price);
									Ext.getCmp("remark_u").setValue(remark);
									Ext.getCmp("tenant_username_u").setValue(tenant_username);
									Ext.getCmp("receipt_address_u").setValue(receipt_address);
									Ext.getCmp("receipt_username_u").setValue(receipt_username);
									Ext.getCmp("receipt_mobile_u").setValue(receipt_mobile);
									Ext.getCmp("tenant_mobile_u").setValue(tenant_mobile);
									update_lease_order.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
                                reloadData();
								
							}
						},'-',{
							text : '删除',
							iconCls :'silk-add',
							handler : function() {
								var selArray = selectModelForChoice_u.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_u.getSelections()[0];
									var order_detail_id = record.get("order_detail_id");
									var order_id = record.get("order_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
                                    if (btn == 'yes') {
                                        Ext.Ajax.request({
                                            url: webPath + 'mgr/lease_delLeaseOrderNeById.action',
                                            params: {'order_detail_id': order_detail_id,'order_id': order_id},
                                            success: function (request, action) {
                                                var json = Ext.util.JSON.decode(request.responseText);
                                                var msg = json.msg;
                                                Ext.Msg.alert('提示', msg);
                                                reloadData();
                                            }
                                        })
                                    }
                                    })

								} else {
									Ext.Msg.alert('警告', '请选择1条！');
								}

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
					update_lease_order.close();
					updateLeaseNeform.form.reset();
				}
			} ]
		});
		commandPayNeWin.add(cpd_grid);
		
		
		 var updateLeaseNeform = new Ext.FormPanel({
	        	id : 'updateLeaseNeform_form',
	        	frame : true,
	        	formid :'updateLeaseNeform',
	        	trackResetOnLoad:true,
	          fileUpload : true,  
	        	height:'auto',
	        	width : 'auto',
	        	border:false,
	        	defaultType :'textfield',
	        	defaults : {
	        		anchor: '90%',
	        		width : 400
	        	},
	        	items : [
	        		{
	        			fieldLabel :'id（隐藏）',
	        			name :'order_detail_id',
	        			id :'order_detail_id_u',
	        			allowBlank : false,
	        			hidden:true,
	        			hideLabel:true,
	        		},
	        		{
	        			fieldLabel :'订单号',
	        			id :'sn_num_u',
	        			readOnly:true
	        		},
		    		{
		    			fieldLabel :'供应方编码',
		    			id :'supplier_company_code_u',
		    			readOnly:true
		    		},
		    		{
		    			fieldLabel :'供应方',
		    			id :'supplier_company_name_u',
		    			readOnly:true
		    		},
	        		new Ext.form.DateField({
	        			fieldLabel : '合同生效时间',
	        			emptyText : '开始时间',
	        			id : "start_date_u",
	        			name:"start_date",
	        			format: 'Y-m-d',
	        			editable : false,
	        			allowBlank : false,
	        			listeners: {
	        				change: function() {
	        					var day = Ext.getCmp("rent_days_u").getValue();
	        					var nps = Ext.getCmp("start_date_u").getValue();
	        					var nps1 = new Date(nps).getTime();
	        					var nps2 = day * 86400000;
	        					var nps3 = new Date(nps1+nps2).format("Y-m-d");
	    						Ext.getCmp("end_date_u").setValue(nps3);
	        				}
	        			},
	        		}),
	        		{
	        			fieldLabel :'租期（天）',
	        			name :'rent_days',
	        			id :'rent_days_u',
	        			allowBlank : false,
	        			listeners: {
	        				change: function() {
	        					var day = Ext.getCmp("rent_days_u").getValue();
	        					var nps = Ext.getCmp("start_date_u").getValue();
	        					var nps1 = new Date(nps).getTime();
	        					var nps2 = day * 86400000;
	        					var nps3 = new Date(nps1+nps2).format("Y-m-d");
	    						Ext.getCmp("end_date_u").setValue(nps3);
	        				}
	        			},
	        		},
	        		new Ext.form.DateField({
	        			fieldLabel : '截至时间',
	        			emptyText : '合同截至时间',
	        			id : "end_date_u",
	        			name:"end_date",
	        			format: 'Y-m-d',
	        			readOnly:true
	        		}),
	        		{
	        			fieldLabel :'设备租金',
	        			name :'order_price',
	        			id :'order_price_u',
	        			allowBlank : false,
	        		},
	        		{
		    			fieldLabel :'承租方联系方式',
		    			name :'tenant_mobile',
		    			id :'tenant_mobile_u',
		    			regex: /^1\d{10}$/,
		    			allowBlank : false,
		    		},
		    		{
		    			fieldLabel :'承租方联系人',
		    			name :'tenant_username',
		    			id :'tenant_username_u',
		    			allowBlank : false,
		    		},
		    		{
		    			fieldLabel :'订单收货地址',
		    			name :'receipt_address',
		    			id :'receipt_address_u',
		    			allowBlank : false,
		    		},
		    		{
		    			fieldLabel :'收货联系人',
		    			name :'receipt_username',
		    			id :'receipt_username_u',
		    			allowBlank : false,
		    		},
		    		{
		    			fieldLabel :'收货人电话',
		    			name :'receipt_mobile',
		    			id :'receipt_mobile_u',
		    			regex: /^1\d{10}$/,
		    			allowBlank : false,
		    		},
	        		new Ext.form.TextArea( {
	        			fieldLabel :"备注",
	        			id :'remark_u',
	        			name :"remark",
	        			labelSeparator :":",
	        			regex: /^.{0,150}$/,
	        			emptyText:'不能超过150个字符'
	        		})
	        	]
	        });
	    
		
		//弹窗_修改订单设备
	    var update_lease_order = new Ext.Window({
	    	id : 'updateLeaseNeform_win',
	    	title : '修改租赁设备',
	    	modal : true,
	    	closeAction : 'hide',
	    	autoScroll : true,
	    	height : 396,
	    	width : 460,
	    	autoShow : true,
	    	buttons : [ 
	    		{
	    			text : '保存',
	    			id : 'update_lease_order_save',
	    			handler : function() {
	    				if (updateLeaseNeform.form.isValid()) {	//表单验证
	    					updateLeaseNeform.form.submit( {
	    						waitTitle :'提示',
	    						waitMsg :'正在提交数据，请稍候...',
	    						method :'POST',
	    						url : webPath + 'mgr/lease_updateLeaseOrderDetail.action',
	    						success : function(form, action) {
	    							update_lease_order.hide();
	    							reloadData();
	    						},
	    						failure : function(form, action) {
	    							update_lease_order.hide();
	    							updateLeaseNeform.form.reset();
	    						}
	    					});
	    				}
	    			}
	    		},
	    		{
	    			text : '重置',
	    			handler : function() {
	    				modiformupdateLeaseNeform.form.reset();
	    			}
	    		},
	    		{
	    			text : '取消',
	    			handler : function() {
	    				updateLeaseNeform.form.reset();
	    				update_lease_order.hide();
	    			}
	    		}
	    	]
	    });
	    update_lease_order.add(updateLeaseNeform);
		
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

