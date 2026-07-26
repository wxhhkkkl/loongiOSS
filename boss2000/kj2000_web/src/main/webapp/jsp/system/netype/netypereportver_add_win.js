window.netypereportver_add_win = {
	ntr_addWindow : null,
	init : function(record) {
		//===========角色store 开始============
		//加载编号
		var report_store = new Ext.data.Store({ 
			fields : ['reportverId', 'reportName'], 
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
			reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
		});
		report_store.load();
		//===========角色store 结束============
		
		
		var ntr_addform = new Ext.FormPanel({
			id : 'ntr_add_form',
			frame : true,
			width : 'auto',
			height : 'auto',
			border : false,
			defaultType : 'textfield',
			defaults : {
				anchor : '0',
				width : 90
			},
			items : [{
				fieldLabel : '类型ID',
//				hideLabel:true,
				readOnly : true,
//				hidden : true,
				name : 'netypeId'
			},{
				fieldLabel : '类型名称',
				name : 'netypeName',
				listeners : {
					'blur' : function(field) {
						field.setValue(field.getValue().trim());
					}
				},
				readOnly : true,
				allowBlank : false,
			    style:'background:#E6E6E6'
			},{
				xtype : 'combo',
//				width:200,
				fieldLabel : '报告版本',
				name : 'reportverId',
				allowBlank : true,
//				blankText : '角色不许为空',
				hiddenName : 'reportverId',
				valueField :'reportverId',
				displayField :'reportName',
				mode : 'remote',
				store : report_store,
				selectOnFocus : true,
				triggerAction : 'all',
				listeners:{
					select : function(combo, record, index) {
						//var id = record.data.roleid;
					}
				}
			} ]
		});
		
		var ajaxNtrSubmit = function(){
            Ext.Ajax.request({
            	url : platformPath + 'neTypeReportver/add',
                cors:true,
                method:'post',
                jsonData: ntr_addform.getForm().getValues(),//Ext.encode(data)
//                params : {
//					type : 1
//				},
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
    						ntr_addWindow.close();
    						ntr_addform.form.reset();
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
					choiceStore_ntr_car.reload();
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
		//弹窗——新增
		ntr_addWindow = new Ext.Window({
			title : '新增类型与报告版本关联',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 250,
			width : 300,
			layout : 'fit',
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'ab_save',
				handler : function() {
					//表单数据验证
					
					if (ntr_addform.form.isValid()) {
						//formSubmit();
						ajaxNtrSubmit();
					}
				}
			}, {
				text : '重置',
				handler : function() {
					ntr_addform.form.reset();
				}
			}, {
				text : '取消',
				handler : function() {
					ntr_addform.form.reset();
					ntr_addWindow.close();
				}
			} ]
		});
		//将表单内容添加进弹窗中
		ntr_addWindow.add(ntr_addform);
		console.log(record);
		ntr_addform.getForm().loadRecord(record);
	},

	show : function() {
		ntr_addWindow.show();
	}
};
