window.management_control_win = {
	_actionType:'',//add ,modify
	controlWindow_ne:null,
	init : function(recode,action_type) {
		this._actionType = action_type;
		
		var ne_control_panel = new Ext.FormPanel({
			id : 'ne_control_panel',
			labelWidth : 100, 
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
				fieldLabel : 'SN码',
				id : 'ne_no',
				name : 'ne_no',
				readOnly : true,
				maxLength : 50,
			    style:'background:#E6E6E6'
			},
			{
				fieldLabel : '设备ID',
				id : 'ne_id',
				name : 'ne_id',
				maxLength : 50,
				hideLabel:true,
				readOnly : true,
				hidden : true
			},
			{
				fieldLabel : '所属组织',
				name : 'company_name',
				id : 'company_name',
				maxLength : 50,
				readOnly : true,
				style:'background:#E6E6E6'
			},
			{
				fieldLabel : '别名',
				id : 'device_name',
				name : 'device_name',
				maxLength : 50,
				readOnly : true,
				style:'background:#E6E6E6'
		
			},
			{
				id : 'on_time',
				fieldLabel : '开机时间',
				regex : /^(0[0-9]|1[0-9]|2[0-3])[0-5][0-9]$/,
				regexText : "请输入正确的开机时间",
				emptyText : "如早上8点30分，请输入0830",
				blankText : ''
			},{
				id : 'off_time',
				fieldLabel : '关机时间',
				regex : /^(0[0-9]|1[0-9]|2[0-3])[0-5][0-9]$/,
				regexText : "请输入正确的关机时间",
				emptyText : "如晚上8点30分，请输入2030",
				blankText : ''
			}
			]

		});
		//窗口
		controlWindow_ne = new Ext.Window({
				title : '定时开关机',
			closable : true,
			width : 450,
			modal : true,
			height : 260,
			closeAction : 'close',
			plain : true, 
			//layout: 'border',
			layout : "fit",
			buttons : [ {
				text : '设置定时',
				id : 'setTimeOnAndOff_btn',
				handler : function() {
					// 表单验证通过
					if (ne_control_panel.form.isValid()) {
						var formValues = ne_control_panel.getForm().getValues(); 
						var _on_time = formValues['on_time'];
						var _off_time = formValues['off_time'];
						if(!_on_time){
							Ext.Msg.alert('提示', "开机时间不能为空");
							return;
						}
						if(!_off_time){
							Ext.Msg.alert('提示', "关机时间不能为空");
							return;
						}
						ne_control_panel.form.submit( {
							waitTitle :'提示',
							waitMsg :'正在提交数据，请稍候...',
							method :'POST',
							url : webPath+'mgr/device_setNeTimeOnAndOff.action',
							params:{
								'ne_id':ne_control_panel.getForm().findField('ne_id').getValue(),
								'operator_type':'1',
								'on_time':_on_time,
								'off_time':_off_time
							},
							success : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag, function() {
									controlWindow_ne.close();
									ne_control_panel.form.reset();
									this. choiceStore_car.load();
								});
							},
							failure : function(form, action) {
								Ext.Msg.show({
									title : '错误提示',
									msg : '设置开关机失败!',
									buttons : Ext.Msg.OK,
									icon : Ext.Msg.ERROR
								});
							}
						});

					}
				}

			},{
				text : '关闭定时',
				id : 'removeTimeOnAndOff_btn',
				handler : function() {
					// 表单验证通过
					if (ne_control_panel.form.isValid()) {
					// 提交form
						ne_control_panel.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								url : webPath+'mgr/device_setNeTimeOnAndOff.action',
								params:{
									'ne_id':ne_control_panel.getForm().findField('ne_id').getValue(),
									'operator_type':'0'
								},
								success : function(form, action) {
									var flag = action.result.msg;
									Ext.Msg.alert('提示', flag, function() {
										controlWindow_ne.close();
										ne_control_panel.form.reset();
										this. choiceStore_car.reload();
									});
								},
								failure : function(form, action) {
									Ext.Msg.show({
										title : '错误提示',
										msg : '设置开关机失败!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
					}
				}

			}, {
				text : '取消',
				handler : function() {
					ne_control_panel.form.reset();
					controlWindow_ne.close();
				}
			} ]
		});
		controlWindow_ne.add(ne_control_panel);
		ne_control_panel.getForm().loadRecord(recode);
	},
	
	show : function() {
		controlWindow_ne.show();
	}
};

