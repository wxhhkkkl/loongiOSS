window.info_car = {
	
	carWindow : null,

	init : function(neId) {
		var ne_id=neId;
		
		 var carPanel = new Ext.FormPanel({
			id : 'carPanel',
			labelWidth : 60, 
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			 autowidth: 'true',
			buttonAlign : 'left',
			defaultType : 'textfield',
			items : [{
						id : 'on',
						fieldLabel : '开机时间',
						regex : /^(0[0-9]|1[0-9]|2[0-3])[0-5][0-9]$/,
						regexText : "请输入正确的开机时间",
						emptyText : "如早上8点30分，请输入0830",
						blankText : ''
						},{
							id : 'off',
							fieldLabel : '关机时间',
							regex : /^(0[0-9]|1[0-9]|2[0-3])[0-5][0-9]$/,
							regexText : "请输入正确的关机时间",
							emptyText : "如晚上8点30分，请输入2030",
							blankText : ''
						}]
		});
		
		carWindow = new Ext.Window({
			title : '定时开关机',
			closable : true,
			width : 450,
			modal : true,
			height : 260,
			closeAction : 'close',
			plain : true, 
			//layout: 'border',
			layout : "fit",
			buttons:[{
				text : '保存',
				id : 'save',
				handler : function() {
						// 提交form
						if(carPanel.form.isValid()){
						carPanel.form.submit( {
							waitTitle :'提示',
							waitMsg :'正在提交数据，请稍候...',
							method :'POST',
							params : {
								'ne_id' : ne_id,
								'on_time':Ext.getCmp("on").getValue(),
								'off_time':Ext.getCmp("off").getValue(),
								'operator_type':1
							},
							url : webPath+'mgr/device_setNeTimeOnAndOff.action',
							success : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag, function() {
									carWindow.hide();
									carPanel.form.reset();
								});
							},
							failure : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag);
							}
						});
						}
				}
		},
		{
				text : '取消定时开关机',
				id : 'dele',
				handler : function() {
						// 提交form
						carPanel.form.submit( {
							waitTitle :'提示',
							waitMsg :'正在提交数据，请稍候...',
							method :'POST',
							params : {
								'ne_id' : ne_id,
								'on_time':Ext.getCmp("on").getValue(),
								'off_time':Ext.getCmp("off").getValue(),
								'operator_type':0
							},
							url : webPath+'mgr/device_setNeTimeOnAndOff.action',
							success : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag, function() {
									carWindow.hide();
									carPanel.form.reset();
								});
							},
							failure : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag);
							}
						});
				}
		}

			]
		});
		carWindow.add(carPanel);
	},
	
	show :function(){
		
		carWindow.show();
	},
	
}
