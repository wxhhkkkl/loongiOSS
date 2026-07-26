var win_width_e = 400;
var win_height_e = 330;
window.management_batch_import_win = {
	_actionType : '',// add ,modify
	modelWindow_ne : null,
	init : function() {
		
		
		var model_from_panel = new Ext.Panel(
				{
					id : 'model_from_panel_id',
					columnWidth : 1,
					layout : 'form',
					border : false,
					labelWidth : 70,
					labelAlign : 'left',
					bodyStyle : 'padding: 10px 5px 5px 10px',
					items : [{
						html :  "<a href='../../static/ne_action_info.xlsx'>下载模板</a>",
						style : 'margin:0px 0px 20px 0px',
		    			listeners:{
		                     activate:function(tpanel){
		                    
		                     }
		                }
						
					},
					{
						html:"<iframe scrolling='false' frameborder='0' width='300px' height='100px' src='upload_common_util.jsp'></iframe>"
					}
					
//					,{
//		                xtype: 'textfield',
//		                id: 'import_file',
//		                name: 'import_file',
//		                inputType: 'file',
//		                buttonOnly: true,
//		                
//		                labelWidth : 70,
//		                fieldLabel: '上传',    
//		                listeners: {
//		                    'render':function(){}
//		                }
//		            }
//					,{
//		                xtype:'button',
//		                width:45,
//		                text:'上传文件',
//		                listeners: {
//		                    click:function (btn,e,opts) {
//		                    	ajaxUpload();
//		                    }
//		             }}
					         ]
		});
		
		
		
		var modelPanel = new Ext.Panel({
			id : 'ne_model_panel_id',
			frame : true,
			anchor : '100%',
			border : false,
			border : 0,
			height : 'auto',// win_height_e-70,
			defaults : {
				layout : 'column'
			},
			items : [ {
				defaults : {
					layout : 'form',
					labelWidth : 60,
					labelAlign : 'left',
					border : false,
					border : 0,
				},
				items : [// 左右
				model_from_panel ]
			} ]

		});
		var model_ne_formPanel = new Ext.FormPanel({
			id : 'batch_import_ne_panel',
			// baseCls: 'my-panel-no-border',
			anchor : '100%',
			// layout : 'fit',
			fileUpload : true,
			border : false,
			trackResetOnLoad : true,
			items : [modelPanel ]
		});
		
		
		
		var formSumbit=function(){
			model_ne_formPanel.form.submit({
				waitTitle :'提示',
				waitMsg :'正在提交数据，请稍候...',
				method :'POST',
				dataType:'json',
				params : {
					type : 1,
					userId:_globleUserId
				},
				url : platformPath+ 'ne/ne/importNeActiveInfo',
//				url: webPath+'mgr/device_uploadActiveNeInfo.action',
				success : function(form, action) {
					console.log(action);
					modelWindow_ne.close();
					choiceStore_car.reload();
					if(action && action.result){
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}else{
						Ext.Msg.alert('提示', "成功");
					}
					
					
				},
				failure : function(form, rs) {
					console.log(rs);
					if (rs.result != undefined&& rs.result.msg != undefined) {
						Ext.Msg.alert('警告信息',rs.result.msg);
					} else {
						Ext.Msg.alert('警告信息','未知错误');
					}
	
				}
			});
		};
		var formUpload=function(){
			model_ne_formPanel.form.submit({
				waitTitle :'提示',
				waitMsg :'正在提交数据，请稍候...',
				method :'POST',
				params : {
					type : 1
				},
				url : platformPath+ 'ne/ne/importNeActiveInfo',
				success : function(form, action) {
					console.log(form);
					console.log(action);
				},
				failure : function(form, rs) {
					console.log(rs);
					if (rs.result != undefined&& rs.result.msg != undefined) {
						Ext.Msg.alert('警告信息',rs.result.msg);
					} else {
						Ext.Msg.alert('警告信息','未知错误');
					}
	
				}
			});
		};
		var ajaxSubmit = function(){
			var fileEl = Ext.getCmp('import_file').getEl().dom;
			console.log(fileEl.files[0]);
            var fd =new FormData();
            fd.append('import_file',fileEl.files[0]);
            Ext.Ajax.request({
            	url: webPath+'mgr/device_successRet.action',
                cors:true,
                useDefaultXhrHeader:false,
                method:'post',
                rawData:fd,
                params : {
					type : 1
				},
                headers: {
                    "Content-Type":null   /* 最重要的部分，将Content-Type设置成null，ExtJs则会由内部的XMLHTTPRequest自动生成包含boundary的Content-Type，否则在使用rawData的情况下，ExtJs会将Content-Type设置成text/plain */
                },
                success:function (res,opts) {
                    alert('success');
                },
                failure:function (res,opts) {
                    alert('failure');
                }
            });

		};
		var ajaxUpload = function(){
			var fileEl = Ext.getCmp('import_file').getEl().dom;
            var fd =new FormData();
            fd.append('import_file',fileEl.files[0]);
            Ext.Ajax.request({
                url:platformPath+ 'ne/ne/importNeActiveInfo',
                cors:true,
                useDefaultXhrHeader:false,
                method:'post',
                rawData:fd,
                headers: {
                    "Content-Type":null   /* 最重要的部分，将Content-Type设置成null，ExtJs则会由内部的XMLHTTPRequest自动生成包含boundary的Content-Type，否则在使用rawData的情况下，ExtJs会将Content-Type设置成text/plain */
                },
                success:function (res,opts) {
                	console.log(res);
                	console.log(opts);
                    alert('success');
                },
                failure:function (res,opts) {
                	console.log(res);
                	console.log(opts);
                    alert('failure');
                }
            });

		};
		
		// 窗口
		modelWindow_ne = new Ext.Window(
				{
					title : '批量导入',
					modal : true,
					closeAction : 'close',
					autoScroll : true,
					autoHeight : true,
					// baseCls: 'my-panel-no-border',
					width : win_width_e,
					items : [ model_ne_formPanel ],
					autoShow : true,
					buttons : [
//							{
//								text : '保存',
//								id : 'save_btn',
//								handler : function() {
//									// 表单验证通过
//									if (!model_ne_formPanel.form.isValid()) {
//										Ext.Msg.alert('提示', "数据不完整");
//										return;
//									}
//									if (!model_ne_formPanel.form.isDirty()) {
//										Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
//										return;
//									}
//									formSumbit();
//								}
//
//							}
//							,{
//								text : '保存2',
//								id : 'save2_btn',
//								handler : function() {
//									// 表单验证通过
//									if (!model_ne_formPanel.form.isValid()) {
//										Ext.Msg.alert('提示', "数据不完整");
//										return;
//									}
//									if (!model_ne_formPanel.form.isDirty()) {
//										Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
//										return;
//									}
//									ajaxSubmit();
//								}
//
//							},{
//								text : '上传',
//								id : 'upload_btn',
//								handler : function() {
//									// 表单验证通过
//									if (!model_ne_formPanel.form.isValid()) {
//										Ext.Msg.alert('提示', "数据不完整");
//										return;
//									}
//									if (!model_ne_formPanel.form.isDirty()) {
//										Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
//										return;
//									}
//									formUpload();
//								}
//
//							},{
//								text : '上传2',
//								id : 'upload2_btn',
//								handler : function() {
//									// 表单验证通过
//									if (!model_ne_formPanel.form.isValid()) {
//										Ext.Msg.alert('提示', "数据不完整");
//										return;
//									}
//									if (!model_ne_formPanel.form.isDirty()) {
//										Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
//										return;
//									}
//									ajaxUpload();
//								}
//
//							}
							{
								text:'关闭',
								handler:function(){
									modelWindow_ne.close();
									choiceStore_car.reload();
								}
							}
							]
				});

	},

	show : function() {
		modelWindow_ne.show();
	},
	close : function() {
		modelWindow_ne.close();
	},
	extAlert:function(title,msg){
		Ext.Msg.alert(title,msg);
	}
};


