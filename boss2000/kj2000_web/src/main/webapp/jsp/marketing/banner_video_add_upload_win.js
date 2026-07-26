var win_width_e = 400;
var win_height_e = 330;
window.banner_video_import_win = {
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
		                xtype: 'textfield',
		                id: 'import_file',
		                name: 'import_file',
		                inputType: 'file',
		                buttonOnly: true,
		                
		                labelWidth : 70,
		                fieldLabel: '上传',    
		                listeners: {
		                    'render':function(){}
		                }
		            }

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
		
		function setBannerVideoValue(url){
			Ext.getCmp("a_banner_video").setValue(url);
		}
		var ajaxSumbit = function(){
			var fileEl = Ext.getCmp('import_file').getEl().dom;
		    var fd = new FormData();
		    fd.append("import_file", fileEl.files[0]);
		    
//		    var msg = new Ext.window.MessageBox();
//		    msg.wait('Upload your file...');
			$.ajax({
		        url: platformPath+ 'sys/common/uploadFile',
		        type: 'POST',
		        cache: false,
		        data: fd,
		        processData: false,
		        contentType: false,
		        
		        dataType:"json",
		        beforeSend: function(){
		        	 console.log('beforeSend');
//		            uploading = true;
		        },
		        success : function(data) {
		            console.log('success',data);
//		            form.reset();
		        },
		        error: function(data) {
		        	console.log('error',data);
		            Ext.Msg.alert('Fail', 'Upload File failed.');
		        },
		        complete: function(){
		        	console.log('complete');
//		            msg.close();
		        }
		    });
		}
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
				url : platformPath+ 'sys/common/uploadFile',
				success : function(form, action) {
					setBannerVideoValue("abc");
					console.log(action);
					modelWindow_ne.close();
					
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
		
		// 窗口
		modelWindow_ne = new Ext.Window(
				{
					title : '上传',
					modal : true,
					closeAction : 'close',
					autoScroll : true,
					autoHeight : true,
					// baseCls: 'my-panel-no-border',
					width : win_width_e,
					items : [ model_ne_formPanel ],
					autoShow : true,
					buttons : [
							{
								text : '保存',
								id : 'save_btn',
								handler : function() {
									// 表单验证通过
									if (!model_ne_formPanel.form.isValid()) {
										Ext.Msg.alert('提示', "数据不完整");
										return;
									}
									if (!model_ne_formPanel.form.isDirty()) {
										Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
										return;
									}
//									formSumbit();
									ajaxSumbit();
								}

							}
					]
				});

	},

	show : function() {
		modelWindow_ne.show();
	}
};


