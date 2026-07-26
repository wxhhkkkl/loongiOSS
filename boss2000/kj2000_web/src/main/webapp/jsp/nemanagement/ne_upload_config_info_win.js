var file_btn='';
window.ne_upload_config_info_win = {
	ne_upload_config_info:null,
	_ne_no:null,
	_recode:null,
	init : function(recode,ne_no) {
		_ne_no=ne_no;
		_recode = recode;
		var ne_active_info_panel=new Ext.FormPanel({
	        frame : true,
//	        baseCls : 'my-panel-no-border',  //去掉边框
	        fileUpload : true,  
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
	                	 columnWidth:.3,
	                labelWidth:75,
	                labelAlign:'left',
	                layout: 'form',
	                items: [{
	                	xtype:'textfield',
	    				fieldLabel : 'SN码',
	    				id : 'ne_no_w',
	    				name : 'ne_no',
	    				readOnly : true,
	    				anchor:'95%',
	    			    style:'background:#E6E6E6'
	    			}
	                ]
	            }
	        ]
	        },{
		            layout:'column',
			          items:[
			                 {
			               	columnWidth:.3,
			                labelWidth:75,
			                labelAlign:'left',
			                layout: 'form',
			                items: [{
			                	xtype:'textfield',
			                	fieldLabel : 'Bootloader',
			                	readOnly : true,
			    				id : 'bootloaderVersion',
			    				anchor:'95%',
			    				name : 'bootloaderVersion'
			    			}
			                ]
			            },{
			               	columnWidth:.7,
			                labelWidth:30,
			                labelAlign:'left',
			                layout: 'form',
			                items: [{
			                	xtype:'textfield',
			                	fieldLabel : '地址',
			                	readOnly : true,
			    				id : 'bootloaderUrl',
			    				anchor:'100%',
			    				name : 'bootloaderUrl'
			    			}
			                ]
			            }
			        ]
			        },{
			            layout:'column',
				          items:[
				                 {
				                	 columnWidth:.3,
				                labelWidth:75,
				                labelAlign:'left',
				                layout: 'form',
				                items: [{
				                	xtype:'textfield',
				                	fieldLabel : 'kangjia版本',
				                	id:'appVersion',
				                	readOnly : true,
				    				name : 'appVersion',
				    				anchor:'95%'
				    			}
				                ]
				            }, {
			                	 columnWidth:.7,
					                labelWidth:30,
					                labelAlign:'left',
					                layout: 'form',
					                items: [{
					                	xtype:'textfield',
					                	fieldLabel : '地址',
					                	id:'appUrl',
					                	readOnly : true,
					    				name : 'appUrl',
					    				anchor:'100%'
					    			}
					                ]
					            }
				        ]
				        } ,{
				            layout:'column',
					          items:[
					                 {
					                	 columnWidth:.3,
					                labelWidth:75,
					                labelAlign:'left',
					                layout: 'form',
					                items: [{
					                	xtype:'textfield',
					                	fieldLabel : 'res版本',
					                	id:'resVersion',
					                	readOnly : true,
					    				name : 'resVersion',
					    				anchor:'95%'
					    			}
					                ]
					            }, {
				                	 columnWidth:.7,
						                labelWidth:30,
						                labelAlign:'left',
						                layout: 'form',
						                items: [{
						                	xtype:'textfield',
						                	fieldLabel : '地址',
						                	id:'resUrl',
						                	readOnly : true,
						    				name : 'resUrl',
						    				anchor:'100%'
						    			}
						                ]
						            }
					        ]
					        },{
					            layout:'column',
						          items:[
						                 {
						                	 columnWidth:.3,
						                labelWidth:75,
						                labelAlign:'left',
						                layout: 'form',
						                items: [{
						                	xtype:'textfield',
						                	fieldLabel : '固件版本',
						                	id:'mcpVersion',
						                	readOnly : true,
						    				name : 'mcpVersion',
						    				anchor:'95%'
						    			}
						                ]
						            }, {
					                	 columnWidth:.7,
							                labelWidth:30,
							                labelAlign:'left',
							                layout: 'form',
							                items: [{
							                	xtype:'textfield',
							                	fieldLabel : '地址',
							                	id:'mcpUrl',
							                	readOnly : true,
							    				name : 'mcpUrl',
							    				anchor:'100%'
							    			}
							                ]
							            }
						        ]
						        }
			        
			        ]

	    });
		
		
		//窗口
		ne_upload_config_info = new Ext.Window({
			title : '设备配置版本信息',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 250,
			width : 900,
			autoShow : true,
			buttons : [ {
				text : '关闭',
				handler : function() {
					ne_active_info_panel.form.reset();
					ne_upload_config_info.close();
				}
			} ]
		});
		ne_upload_config_info.add(ne_active_info_panel);
		Ext.getCmp("ne_no_w").setValue(_ne_no);
		if(_recode){
			Ext.getCmp("mcpVersion").setValue(_recode.mcpVersion);
			Ext.getCmp("mcpUrl").setValue(_recode.mcpUrl);
			Ext.getCmp("appVersion").setValue(_recode.appVersion);
			Ext.getCmp("appUrl").setValue(_recode.appUrl);
			Ext.getCmp("resVersion").setValue(_recode.resVersion);
			Ext.getCmp("resUrl").setValue(_recode.resUrl);
			Ext.getCmp("bootloaderVersion").setValue(_recode.bootloaderVersion);
			Ext.getCmp("bootloaderUrl").setValue(_recode.bootloaderUrl);
		}
		
		
//		ne_active_info_panel.getForm().loadRecord(recode);
	},
	
	show : function() {
		ne_upload_config_info.show();
		
	}
};

