window.lease_order_all_win = {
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
						name : 'true_end_date'
					},  {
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
		    			width : 125,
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
		          		header : '实际结束时间',
		          		width : 100,
		    			dataIndex : 'true_end_date'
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
		          		header : "租赁状态",
		          		width : 120,
		          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
		          			var rent_status = cellmeta.json.rent_status;
		          			if(rent_status == 0){
		          				return '未开始';
		          			}else if(rent_status == 1){
		          				return '租赁中';
		          			}else if(rent_status == 2){
		          				return '合同完成';
		          			}else if(rent_status == 3){
		          				return '已退租';
		          			};
		          			return value;
		          		},
		          		dataIndex : 'rent_status',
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
							handler : function() {
								var selArray = selectModelForChoice_u.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_u.getSelections()[0];
									var order_detail_id = record.get("order_detail_id");
									var start_date = record.get("start_date");
									var rent_days = record.get("rent_days");
									var end_date = record.get("true_end_date");
									var sn_num = record.get("sn_num");
									updForm_order_rent.form.reset();
									Ext.getCmp("u_order_detail_id").setValue(order_detail_id);
									Ext.getCmp("start_date_a").setValue(start_date);
									Ext.getCmp("rent_days").setValue(rent_days);
									Ext.getCmp("end_date_a").setValue(end_date);
									Ext.getCmp("u_sn_num").setValue(sn_num);
									updWindow_order_rent.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条！');
								}
							}
						},'-',{
							text : '退租',
							iconCls :'silk-add',
							handler : function() {
								var selArray = selectModelForChoice_u.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_u.getSelections()[0];
									var order_detail_id = record.get("order_detail_id");
									var sn_num = record.get("sn_num");
									var send_status = record.get("send_status");
									var rent_status = record.get("rent_status");
									if (rent_status == 3) {
										Ext.Msg.alert('警告', '该设备已是退租状态！');
										return;
									}
									if (send_status != 2) {
										Ext.Msg.alert('警告', '发货中设备无法退租操作！');
										return;
									}
									
                                    Ext.Msg.confirm('租赁设备退租', '设备退租前需结清财务事项，确定继续操作吗?', function(btn) {
                                    if (btn == 'yes') {
                                        Ext.Ajax.request({
                                            url: webPath + 'mgr/lease_LeaseOrderRentWithdrawal.action',
                                            params: {'order_detail_id': order_detail_id,'sn_num':sn_num},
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
			
			var updForm_order_rent = new Ext.FormPanel({
		    	id : 'addForm',
		    	frame : true,
		    	formid :'addform',
		    	trackResetOnLoad:true,
		      fileUpload : true,  
		    	height:'auto',
		    	width : 'auto',
		    	border:false,
		    	defaultType :'textfield',
		    	defaults : {
		    		anchor: '0',
		    		width : 400
		    	},
		    	items : [
			    		{
			    			name :'order_detail_id',
			    			id :'u_order_detail_id',
			    			hidden:true,
			    			hideLabel:true,
			    			allowBlank : false,
			    		},
			    		{
			    			name :'sn_num',
			    			id :'u_sn_num',
			    			hidden:true,
			    			hideLabel:true,
			    			allowBlank : false,
			    		},
			    		new Ext.form.DateField({
			    			fieldLabel : '实际生效日期',
			    			emptyText : '实际生效日期',
			    			id : "start_date_a",
			    			name:"start_date",
			    			format: 'Y-m-d',
			    			editable : false,
			    			allowBlank : false,
			    			listeners: {
			    				change: function() {
			    					var day = Ext.getCmp("rent_days").getValue();
			    					var nps = Ext.getCmp("start_date_a").getValue();
			    					var nps1 = new Date(nps).getTime();
			    					var nps2 = day * 86400000;
			    					var nps3 = new Date(nps1+nps2).format("Y-m-d");
									Ext.getCmp("end_date_a").setValue(nps3);
			    				}
			    			},
			    		}),
			    		{
			    			fieldLabel :'租期（天）',
			    			name :'rent_days',
			    			id :'rent_days',
			    			regex:/^[-+]?[\d]+$/,
			    			regexText:'请输入正确的整数',
			    			allowBlank : false,
			    			readOnly:true,
			    			listeners: {
			    				change: function() {
			    					/*var day = Ext.getCmp("rent_days").getValue();
			    					var nps = Ext.getCmp("start_date_a").getValue();
			    					var nps1 = new Date(nps).getTime();
			    					var nps2 = day * 86400000;
			    					var nps3 = new Date(nps1+nps2).format("Y-m-d");
									Ext.getCmp("end_date_a").setValue(nps3);*/
			    				}
			    			},
			    		},
			    		new Ext.form.DateField({
			    			fieldLabel : '实际结束日期',
			    			emptyText : '实际结束日期',
			    			id : "end_date_a",
			    			name:"end_date",
			    			format: 'Y-m-d',
			    			editable : false,
			    			allowBlank : false,
			    			listeners: {
			    				change: function() {
			    					/*var day = Ext.getCmp("end_date_a").getValue();
			    					var nps = Ext.getCmp("start_date_a").getValue();
			    					var nps1 = new Date(nps).getTime();
			    					var nps2 = new Date(day).getTime();
			    					var nps3 = day-nps1;
			    					var nps4 = nps3/86400000;
									Ext.getCmp("rent_days").setValue(nps4);*/
			    				}
			    			},
			    		}),
			    	]
			    });

		    		
			 //弹窗_新增
			  var updWindow_order_rent = new Ext.Window({
			  	id : 'addCommand_win',
			  	title : '修改合同时间',
			  	modal : true,
			  	closeAction : 'hide',
			  	autoScroll : true,
			  	height : 170,
			  	width : 400,
			  	autoShow : true,
			  	buttons : [ 
			  		{
			  			text : '保存',
			  			id : 'reverse_save',
			  			handler : function() {
			  				if (updForm_order_rent.form.isValid()) {	//表单验证
			  					updForm_order_rent.form.submit( {
			  						waitTitle :'提示',
			  						waitMsg :'正在提交数据，请稍候...',
			  						method :'POST',
			  						url : webPath + 'mgr/lease_updOrderRentDetail.action',
			  						success : function(form, action) {
			  							updWindow_order_rent.hide();
                                        Ext.Msg.alert('提示', 'success');
			  							reloadData();
			  						},
			  						failure : function(form, action) {
			  							updWindow_order_rent.hide();
                                        Ext.Msg.alert('提示', 'failure');
			  							updForm_order_rent.form.reset();
			  						}
			  					});
			  				}
			  			}
			  		},
			  		{
			  			text : '重置',
			  			handler : function() {
			  				updForm_order_rent.form.reset();
			  			}
			  		},
			  		{
			  			text : '取消',
			  			handler : function() {
			  				updForm_order_rent.form.reset();
			  				updWindow_order_rent.hide();
			  			}
			  		}
			  	]
			  });
			  updWindow_order_rent.add(updForm_order_rent);	
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		//窗口
		commandPayNeWin = new Ext.Window({
			title : '设备明细',
			width : 653,
			height : 400,
			modal : true,
			plain : true, 
			closable : false,
			layout : "fit",
			closeAction : 'hide',
			buttons : [ {
				text : '关闭',
				handler : function() {
					commandPayNeWin.close();
					updWindow_order_rent.close();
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

