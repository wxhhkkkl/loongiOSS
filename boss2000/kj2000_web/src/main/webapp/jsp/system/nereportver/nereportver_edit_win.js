window.netype_edit_win = {
	modiWindow : null,
	init : function(record) {
		var modiform = new Ext.FormPanel({
			id : 'modi_form',
			frame : true,
			width : 'auto',
			height : 'auto',
			border : false,
			defaultType : 'textfield',
			defaults : {
				anchor : '0',
				width : 90
			},
			items : [ {
				fieldLabel : '报告版本ID',
				id : 'm_reportverId',
				name : 'reportverId',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				},
//				hidden:true,
				readOnly : true
			},{
				fieldLabel : '报告版本名称',
				id : 'm_reportName',
				name : 'reportName',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank : false
			}, {
				fieldLabel : '资源路径',
				id : 'resUrl',
				name : 'resUrl',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				}
			},{
				fieldLabel : '打印路径',
				id : 'printUrl',
				name : 'printUrl',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				}
			},new Ext.form.RadioGroup({
				fieldLabel: '是否有视频',
				id:'hasBannerVideo',
				width: 'auto',
				items: [
					{
						name: 'hasBannerVideo',
						inputValue: '0',
						width: 30,
						checked:true,
						boxLabel: '否',
						handler:function(){
						}
					}, 
					{
						name: 'hasBannerVideo',
						inputValue: '1',
						width: 30,
						boxLabel: '是',
						handler:function(){
						}
					},
				]
			}),{
				fieldLabel : '排序',
				id : 'orderNo',
				name : 'orderNo',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				}
			},{
				fieldLabel : '备注',
				id : 'remark',
				name : 'remark',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				}
			}]
		});
		
		
		
		var ajaxSubmitEdit = function(){
            Ext.Ajax.request({
            	url : platformPath + 'neReportver/edit',
                cors:true,
                method:'post',
                jsonData: modiform.getForm().getValues(),//Ext.encode(data)
//                params : {
//					type : 1
//				},
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
                			modiWindow.close();
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
					choiceStore_car.reload();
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
		
		modiWindow = new Ext.Window( {
			title :'修改报告版本',
			modal :true,
			closeAction :'close',
			autoScroll :true,
			height : 260,
			width : 350,
			autoShow :true,
			buttons : [ 
				{
					text :'保存',
					handler : function() {
						//表单验证通过
						if (modiform.form.isValid()) {
							// 提交form
							ajaxSubmitEdit();
						}
					}
				}, 
				{
					text :'取消',
					handler : function() {
						modiform.form.reset();
						modiWindow.close();
					}
				}
			]
		});
		//将修改表单，存入修改弹窗中
		modiWindow.add(modiform);
		modiform.getForm().loadRecord(record);
	},

	show : function() {
		modiWindow.show();
	}
};
