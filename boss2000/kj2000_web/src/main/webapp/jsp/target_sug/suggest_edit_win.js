var win_width_e = 350;
var win_height_e = 100;
window.batch_edit_win = {
	_actionType : '',// add ,modify
	modelWindow_ne : null,
	init : function(recode) {
		
		
		var model_from_panel = new Ext.Panel(
				{
					id : 'suggest_from_panel_id',
					columnWidth : 1,
					layout : 'form',
					border : false,
					defaults : {
						labelWidth : 60,
						labelAlign : 'left',
						border : false,
						anchor : '100%',
						border : 0
					},
					labelWidth : 70,
					labelAlign : 'left',
					bodyStyle : 'padding: 10px 5px 5px 10px',
					items : [new Ext.form.TextField({
		    			fieldLabel :'ID',
		    			id :'e_saasResId',
		    			name :'saasResId',
		    			allowBlank :false,
		    			hidden:true,
		    			hideLabel:true,
		    		}),
		    		new Ext.form.TextArea( {
		    			height :60,
//		    			hidden:true,
//		    			hiddenLabel:true,
		    			fieldLabel :"描述",
		    			id :'e_remark',
		    			name :"templateDescribe",
		    			labelSeparator :":",
		    			regex: /^.{0,100}$/,
		    			regexText : '不能超过100个字'
		    		})
				]
		});
		
		
		
		var modelPanel = new Ext.Panel({
			id : 'suggest_edit_panel_id',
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
					labelWidth : 70,
					labelAlign : 'left',
					border : false,
					anchor : '100%',
					border : 0,
				},
				items : [// 左右
				model_from_panel ]
			} ]

		});
		var model_ne_formPanel = new Ext.FormPanel({
			id : 'batch_edit_ne_panel',
			// baseCls: 'my-panel-no-border',
			anchor : '100%',
			// layout : 'fit',
			fileUpload : true,
			border : false,
			trackResetOnLoad : true,
			items : [modelPanel ]
		});
		var ajaxSubmit = function(){
            Ext.Ajax.request({
            	url :  platformPath+'suggest/tsIndexResSaas/edit',
                cors:true,
                method:'post',
                jsonData: model_ne_formPanel.getForm().getValues(),//Ext.encode(data)
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
                			modelWindow_ne.close();
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
                	choiceTable_res_store.reload();
                },
                failure:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	var msg = "异常错误";
                	if(retJson && retJson.code==200){
                		msg = retJson.message;
                	}
                	Ext.Msg.alert('警告',msg);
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
						{
							text:'保存',
							handler:function(){
								
								// 表单验证通过
								if (!model_ne_formPanel.form.isValid() ) {
									return;
								}
								if(!model_ne_formPanel.form.isDirty()){
									Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
									return;
								}
								ajaxSubmit();
							}
						},
							{
								text:'关闭',
								handler:function(){
									modelWindow_ne.close();
									choiceTable_res_store.reload();
								}
							}
							]
				});
		model_ne_formPanel.getForm().loadRecord(recode);

	},

	show : function() {
		modelWindow_ne.show();
	}
};


