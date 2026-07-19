window.netype_add_win = {
	b_addWindow : null,
	init : function() {
		var b_addform = new Ext.FormPanel({
			id : 'b_add_form',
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
				fieldLabel : '类型名称',
				id : 'netypeName',
				name : 'netypeName',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank : false
			},new Ext.form.ComboBox({
				id : 'b_netypeGroup',
				width : 80,
				xtype : 'combo',
				name : 'netypeGroup',
				hiddenName : 'netypeGroup',
				fieldLabel : '设备分类',
				anchor : '100%',
				editable : false,// 是否允许输入
//				emptyText : '设备分类',
				mode : 'local',
				value : '0',
				store : new Ext.data.SimpleStore({
					fields : [ 'value', 'text' ],
					data : getNetypeGroupData()
				}),
				triggerAction : 'all',
				valueField : 'value',
				displayField : 'text',
				listeners : {
						'select' : function (obj,  record,  index ){	

						} 
					} 
			}),]
		});
		
		var ajaxSubmit = function(){
            Ext.Ajax.request({
            	url : platformPath + 'neType/add',
                cors:true,
                method:'post',
                jsonData: b_addform.getForm().getValues(),//Ext.encode(data)
//                params : {
//					type : 1
//				},
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
    						b_addWindow.close();
    						b_addform.form.reset();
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
		var formSubmit = function(){
			b_addform.form.submit({
				waitTitle : '提示',
				waitMsg : '正在提交数据，请稍候...',
				method : 'POST',
//				paramsAsHash:true,
				jsonData:{netypeName:'add'},
				headers:{'Content-Type':'application/json'},
				url : platformPath + 'neType/add',
				success : function(form, action) {
					var flag = action.result.msg;
					Ext.Msg.alert('提示', flag, function() {
						b_addWindow.close();
						b_addform.form.reset();
					});
					choiceStore_car.reload();
				},
				failure : function(form, action) {
					var flag = action.result.msg;
					Ext.Msg.alert('提示', flag);
				}
			});
		};
		
		//弹窗——新增
		b_addWindow = new Ext.Window({
			title : '新增设备类型',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 150,
			width : 300,
			layout : 'fit',
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'ab_save',
				handler : function() {
					//表单数据验证
					
					if (b_addform.form.isValid()) {
						//formSubmit();
						ajaxSubmit();
					}
				}
			}, {
				text : '重置',
				handler : function() {
					b_addform.form.reset();
				}
			}, {
				text : '取消',
				handler : function() {
					b_addform.form.reset();
					b_addWindow.close();
				}
			} ]
		});
		//将表单内容添加进弹窗中
		b_addWindow.add(b_addform);
	},

	show : function() {
		b_addWindow.show();
	}
};
