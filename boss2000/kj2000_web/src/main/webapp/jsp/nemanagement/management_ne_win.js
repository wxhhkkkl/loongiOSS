var file_btn='';
window.management_ne_win = {
	activeWindow_ne:null,
	init : function(recode) {
		var ne_active_info_panel=new Ext.FormPanel({
	        frame : true,
//	        baseCls : 'my-panel-no-border',  //去掉边框
//	        fileUpload : true,  
	        border:false,
	        layout : 'form',
	        defaults : {
				 bodyStyle:'padding-top:5px;',
				    layout:'column'
			 },
	        items: [{
	            layout:'column',
	          items:[
	                 {
	                	 columnWidth:.5,
	                labelWidth:53,
	                labelAlign:'left',
	                layout: 'form',
	                items: [{
	                	xtype:'textfield',
	    				fieldLabel : 'SN码',
	    				id : 'ne_no',
	    				name : 'ne_no',
	    				readOnly : true,
	    				anchor:'95%',
	    				maxLength : 50,
	    			    style:'background:#E6E6E6'
	    			}
	                ]
	            },{
	                columnWidth:.5,
	                layout: 'form',
	                labelWidth:70,
	                labelAlign:'left',
	                items: [{
	                	xtype:'textfield',
	    				fieldLabel : '所属组织',
	    				name : 'company_name',
	    				id : 'company_name',
	    				anchor:'95%',
	    				maxLength : 50,
	    				readOnly : true,
	    				style:'background:#E6E6E6'
	    			}]
	            }
	        ]
	        },{
	            layout:'column',
	            bodyStyle:'padding-top:0px;',
		          items:[
		                 {
		                	 columnWidth:.5,
		                labelWidth:53,
		                labelAlign:'left',
		                layout: 'form',
		                items: [{
		                	xtype:'textfield',
		                	fieldLabel : '设备ID',
		    				id : 'ne_id',
		    				name : 'ne_id',
		    				maxLength : 50,
		    				anchor:'95%',
		    				hideLabel:true,
		    				readOnly : true,
		    				hidden : true
		    			}
		                ]
		            },{
		                columnWidth:.5,
		                layout: 'form',
		                labelWidth:53,
		                labelAlign:'left',
		                items: [{
		                	xtype:'textfield',
		    				fieldLabel : '所属组织ID',
		    				name : 'company_id',
		    				id : 'company_id',
		    				maxLength : 50,
		    				anchor:'95%',
		    				readOnly : true,
		    				hideLabel:true,
		    				readOnly : true,
		    				hidden : true
		    			}]
		            }
		        ]
		        },{
		            layout:'column',
			          items:[
			                 {
			               	columnWidth:.5,
			                labelWidth:53,
			                labelAlign:'left',
			                layout: 'form',
			                items: [{
			                	xtype:'textfield',
			                	fieldLabel : 'MAC地址',
			    				id : 'mac_address',
			    				anchor:'95%',
			    				name : 'mac_address',
			    				maxLength : 50
			    			}
			                ]
			            },{
			                columnWidth:.5,
			                layout: 'form',
			                items: [new Ext.form.ComboBox({
			    				triggerAction : "all",
			    				editable : false,
			    				mode : 'local',
			    				store : new Ext.data.SimpleStore({
									fields : ['value', 'text'],
									data : [['0', '初始化'], ['1', '待激活'],['2', '已激活']]
								}),
			    				labelWidth : 50,
			    				hiddenName : 'device_status',
			    				fieldLabel : '激活状态',
			    				anchor:'95%',
			    				triggerAction : 'all',
								valueField : 'value',
								displayField : 'text',
								value : ''
			    			})]
			            }
			        ]
			        },{
			            layout:'column',
				          items:[
				                 {
				                	 columnWidth:.5,
				                labelWidth:53,
				                labelAlign:'left',
				                layout: 'form',
				                items: [{
				                	xtype:'textfield',
				                	fieldLabel : '4G卡号',
				                	id:'device_iccid',
				    				name : 'device_iccid',
				    				anchor:'95%',
				    				maxLength : 50
				    			}
				                ]
				            },{
				                columnWidth:.5,
				                layout: 'form',
				                labelWidth:90,
				                labelAlign:'left',
				                items: [{
				                	xtype:'textfield',
				                	id: 'ne_imei',
				                	name : 'ne_imei',
				                	anchor:'95%',
				    				fieldLabel : '4G-IMEI',
				    				emptyText : "",
				    				listeners : {
				    					'blur' : function(field) {
				    						field.setValue(field.getValue().trim());
				    					}
				    				},
				    				blankText : ''
				    			}]
				            }
				        ]
				        } ,{
			            layout:'column',
				          items:[
				                 {
				                	 columnWidth:.5,
				                labelWidth:53,
				                labelAlign:'left',
				                layout: 'form',
				                items: [new Ext.form.ComboBox({
				                	id:'pro_id',
				    				triggerAction : "all",
				    				lazyInit :true,
				    				store : new Ext.data.SimpleStore({
										fields : [ 'id', 'name' ],
										data : getCacheDeviceTypeIdData()
									}),
									editable : false,
									id : 'device_type_id_c',
									hiddenName : 'device_type_id',
									fieldLabel : '版本',
									anchor:'95%',
									displayField : "name",
									valueField : "id",
									mode : "local",
									value:'',//默认值
									emptyText : "版本"
				    			})
				                ]
				            } ,{
				                columnWidth:.5,
				                layout: 'form',
				                labelWidth:53,
				                labelAlign:'left',
				                items: [new Ext.form.ComboBox({
									triggerAction : "all",
									lazyInit :true,
									store : new Ext.data.SimpleStore({
										fields : [ 'id', 'name' ],
										data : getCacheTariffPackageData()
									}),
									editable : false,
									id : 'tariff_package_c',
									hiddenName : 'tariff_package_id',
									fieldLabel : '套餐',
									anchor:'95%',
									displayField : "name",
									valueField : "id",
									mode : "local",
									value:'',//默认值
									emptyText : "套餐"
								})]
				            }
				        ]
				        }
			        
			        ]

	    });
		
		
		//窗口
		activeWindow_ne = new Ext.Window({
			title : '设备维护',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 300,
			width : 650,
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'active_btn',
				handler : function() {
					// 表单验证通过
					if (ne_active_info_panel.form.isValid()) {
					// 提交form
						
//						Ext.decode(c.responseText);
						ne_active_info_panel.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								url : webPath+'mgr/device_managementNeInfo.action',
								success : function(form, action) {
									console.log('form',form);
									console.log('action',action);
									var flag = action.result.msg;
									if(flag=="outofprice"){
										Ext.Msg.alert("提示","激活时套餐不符合分润需求");
									}else{
                                        Ext.Msg.alert('提示', flag, function() {
                                            activeWindow_ne.close();
                                            ne_active_info_panel.form.reset();
                                            this. choiceStore_car.reload();
                                        });
									}

								},
								failure : function(form, action) {
									Ext.Msg.show({
										title : '错误提示',
										msg : '修改时发生错误!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
					}
				}

			}, {
				text : '取消',
				handler : function() {
					ne_active_info_panel.form.reset();
					activeWindow_ne.close();
				}
			} ]
		});
		activeWindow_ne.add(ne_active_info_panel);
		ne_active_info_panel.getForm().loadRecord(recode);
	},
	
	show : function() {
		activeWindow_ne.show();
	}
};

