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
				id : 'm_netypeId',
				name : 'netypeId',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				},
				hidden:true,
				allowBlank : false
			},{
				fieldLabel : '类型名称',
				id : 'm_netypeName',
				name : 'netypeName',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank : false
			},new Ext.form.ComboBox({
				id : 'm_netypeGroup',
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
		
		
		
		var ajaxSubmitEdit = function(){
            Ext.Ajax.request({
            	url : platformPath + 'neType/edit',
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
			title :'修改设备类型',
			modal :true,
			closeAction :'close',
			autoScroll :true,
			height : 150,
			width : 300,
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
