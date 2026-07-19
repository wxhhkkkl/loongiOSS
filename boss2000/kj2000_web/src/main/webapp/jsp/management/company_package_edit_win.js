var win_width_e=500;
var win_height_e=330;

window.edit_company_package_win = {
	edit_window:null,
	init : function(recode) {
		
		
		var edit_formPanel = new Ext.FormPanel({
		  	id : 'erp_ack_panel_id',
		  	frame : true,
		  	formid : 'erpAckPanelId',
		  	trackResetOnLoad:true,
		  	height:'auto',
		  	width : 'auto',
		  	border:false,
		  	defaultType :'textfield',
		  	defaults : {
		  		anchor : '99%',
		  		width : 400
		  	},
		  	items : [
				{
					fieldLabel :'配置源',
					xtype:'textfield',
					id :'resName',
					name :'resName',
					readOnly  : true,
    			    style:'background:#E6E6E6'
				}
				,new Ext.form.DateField({
	    			fieldLabel : '套餐有效期',
	    			emptyText : '开始时间',
	    			id : "rentStartDate",
	    			name:"rentStartDate",
	    			format: 'Y-m-d H:i:s',
	    			value: currentTime,
	    			listeners: {
	    				change: function() {
	    				}
	    			}
	    		}),
	    		new Ext.form.DateField({
	    			emptyText : '截止时间',
	    			id : "expiryDate",
	    			name:'expiryDate',
	    			format: 'Y-m-d H:i:s',
	    			editable : false,
	    			allowBlank : false,
	    			listeners: {
	    				change: function() {
	    				}
	    			}
	    		})
				,
//	    		{
//					fieldLabel : '套餐有效期',
//	    			id : "rentStartDate",
//	    			name:"rentStartDate",
////	    			anchor : '95%',
//	    			labelAlign : "right",
//	    			labelSeparator : "",
//	    			emptyText : '开始时间',
//	    			xtype : "textfield",
//	    			cls : 'Wdate',
////	    			value : currentTimeValue,
//	    			margin : "5, 0, 0, 5",
//	    			listeners : {
//	    				render : function(p) {
//	    					p.getEl().on('click', function() {
//	    						WdatePicker({
//	    							el : 'rentStartDate',
//	    							lang : 'zh-cn',
//	    							dateFmt : 'yyyy-MM-dd HH:mm:ss',
//	    							startDate : '%y-%M-%d 00:00:00'
//	    						});
//	    					});
//	    				}
//	    			}
//	    		},
//	    		{
//	    			id : "expiryDate",
//	    			name:"expiryDate",
////	    			anchor : '95%',
//	    			labelAlign : "right",
//	    			labelSeparator : "",
//	    			emptyText : '截止时间',
//	    			xtype : "textfield",
//	    			cls : 'Wdate',
////	    			value : currentTimeValue,
//	    			margin : "5, 0, 0, 5",
//	    			listeners : {
//	    				render : function(p) {
//	    					p.getEl().on('click', function() {
//	    						WdatePicker({
//	    							el : 'expiryDate',
//	    							lang : 'zh-cn',
//	    							dateFmt : 'yyyy-MM-dd HH:mm:ss',
//	    							startDate : '%y-%M-%d 00:00:00'
//	    						});
//	    					});
//	    				}
//	    			}
//	    		},
	    		{
					fieldLabel :'套餐总次数',
					xtype:'textfield',
					id :'rechargeInsepectCount',
					name :'rechargeInsepectCount'
				},{
					fieldLabel :'已使用次数',
					xtype:'textfield',
					disabled:true,
					readOnly  : true,
//    			    style:'background:#E6E6E6',
//					id :'inspectedCount',
					name :'inspectedCount'
				},{
					fieldLabel :'终端负责人',
					xtype:'textfield',
					id :'terminalManager',
					name :'terminalManager'
				},{
					fieldLabel :'终端负责人电话',
					xtype:'textfield',
					id :'tManagerPhone',
					name :'tManagerPhone'
				},{
					fieldLabel :'运营负责人',
					xtype:'textfield',
					id :'operationManager',
					name :'operationManager'
				},{
					fieldLabel :'运营负责人电话',
					xtype:'textfield',
					id :'oManagerPhone',
					name :'oManagerPhone'
				},{
					fieldLabel :'备注',
					xtype:'textfield',
					id :'remark',
					name :'remark'
				},
				{
					fieldLabel :'单ID',
					xtype:'textfield',
					id :'id',
					name :'id',
					readOnly  : true,
					hidden:true,
					hideLabel:true
				}
		  	]
		  });
		
		
		
		
		var ajaxSubmit = function(){
			// 表单验证通过
			if (!edit_formPanel.form.isValid() ) {
				return;
			}
			var jd = edit_formPanel.getForm().getValues();
            Ext.Ajax.request({
            	url : platformPath+'companyPackage/edit',
                cors:true,
                method:'post',
                jsonData: jd,//Ext.encode(data)
            
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
                			edit_window.close();
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
                	choiceStore_stat.reload();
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
		
		
		var btnTitle = recode.data.resName;
		//窗口
		edit_window = new Ext.Window({
			title : btnTitle+'   修改套餐',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			autoHeight:true,
//			 baseCls: 'my-panel-no-border',
			width : win_width_e,
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'ack_btn',
				handler : function(){
					ajaxSubmit();
				}

			},{
				text : '重置',
				handler : function() {
					edit_formPanel.getForm().loadRecord(recode);
				}
			}]
		});
		edit_window.add(edit_formPanel);
		edit_formPanel.getForm().loadRecord(recode);
	},
	
	show : function() {
		edit_window.show();
	}
};
