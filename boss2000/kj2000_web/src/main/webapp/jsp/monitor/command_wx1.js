window.command_wx1 = {
	_neobj : null,
	_privelege : null,
	commandWindow : null,

	init : function(neobj, privelege) {
		this._neobj = neobj;
		this._privelege = privelege;

		this.judgenemodel();

		var combobox = new Ext.form.ComboBox({
			triggerAction : "all",
			store : workmodelstore,
			editable : false,
			labelWidth : 80,
			hiddenName : 'stat_worktype',
			fieldLabel : '工作模式',
			width : 80,
			displayField : "cname",
			valueField : "cid",
			value : '0',
			lastQuery : '',
			mode : "local", //数据来本地local 来之远程服务器用remote
			emptyText : "请选工作模式",
			listeners : {
				'select' : function(obj, record, index) {
					if (index == 3) {
						Ext.getCmp('modetime_interval_time_id').disable();
					} else {
						Ext.getCmp('modetime_interval_time_id').enable();
					}
				}
			}
		});

		var timecombobox = new Ext.form.ComboBox({
			triggerAction : "all",
			store : timestore,
			editable : false,
			fieldLabel : '定时回传时间',
			width : 80,
			name : 'stat_timename',
			displayField : "cname",
			valueField : "cid",
			value : '-1',
			mode : "local", //数据来本地local 来之远程服务器用remote
			emptyText : "定时回传时间"
		});

		var agpsbobox = new Ext.form.ComboBox({
			triggerAction : "all",
			store : onoffstore,
			editable : false,
			fieldLabel : 'AGPS',
			displayField : "cname",
			valueField : "cid",
			hiddenName : 'stat_agps',
			width : 80,
			value : '-1',
			mode : "local", //数据来本地local 来之远程服务器用remote
			emptyText : "AGPS"
		});

		// form
		var posform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 270,
			layout : 'form',
			style : 'padding:0px',
			items : [{
				id : "postform_set_id",
				//title: "定位设置",
				xtype : "fieldset",
				bodyPadding : 5,
				//  checkboxToggle: true,
				//checkboxName: "Description",
				items : [combobox, {
					xtype : "textarea",
					width : 500,
					height : 55,
					disabled : true,
					value : '说明：省电模式，不开启GPS，电量消耗较少，可延长设备使用时长；精准模式，开启GPS定位，消耗的电量较多，定位精度更高；智能模式，兼顾定位精度与使用寿命，设备自适应定位方式，决定是否开启GPS，推荐用户使用该模式；追车模式，固定1分钟回传间隔，设备不休眠，消耗电量较大，请谨慎使用。'
				}, timecombobox, {
					xtype : "textarea",
					disabled : true,
					width : 500,
					height : 25,
					value : '说明：设置定时回传时间，设备可在下次启动指定时间回传信息。'
				}, {
					layout : 'column',
					style : 'padding:2px',
					items : [{
						columnWidth : .4,
						layout : 'form',
						labelWidth : 100,
						labelAlign : 'left',
						items : [{
							xtype : 'textfield',
							id : 'modetime_interval_time_id',
							name : 'modetime_interval_time',
							fieldLabel : '每日定位频率',
							value : 1,
							width : 80,
							listeners : {
								"change" : function() {
									var interval_v = Number(Ext.getCmp("modetime_interval_time_id").getValue());
									if (interval_v == 'undefined' || interval_v < 1 || interval_v > 288) {
										Ext.Msg.alert('错误', "定位频率范围1≤数值≤288", function() {
											Ext.getCmp("modetime_interval_time_id").setValue(1);
										});
									}
								}
							}
						}]
					}, {
						layout : 'form',
						style : 'padding:2px',
						labelWidth : 40,
						items : [{
							html : '次/天',
							width : 40
						}]
					}]
				}, {
					xtype : "textarea",
					width : 500,
					height : 35,
					disabled : true,
					value : '说明：每日最少定位1次，最多回传288次，回传频率高会缩短设备使用时间，请合理使用。'
				}]
			}]
		});

		//服务器
		var serverform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 270,
			layout : 'form',
			labelWidth : 80,
			labelAlign : 'left',
			style : 'padding:0px',
			items : [{
				id : "serverform_set_id",
				//title: "服务器参数",
				xtype : "fieldset",
				bodyPadding : 5,
				/* 		    checkboxToggle: true,
				 checkboxName: "Description", */
				items : [{
					layout : 'form',
					items : [{
						xtype : 'textfield',
						name : 'stat_server_domain',
						fieldLabel : '服务器域名',
						width : 150
					}]
				}, {
					layout : 'form',
					items : [{
						xtype : 'textfield',
						name : 'stat_server_port',
						fieldLabel : '服务器端口',
						width : 150
					}]
				}]
			}]
		});

		//短信信息
		var notebox = new Ext.form.ComboBox({
			triggerAction : "all",
			store : onoffstore,
			editable : false,
			fieldLabel : '短信开关',
			displayField : "cname",
			valueField : "cid",
			hiddenName : 'stat_noteswitch',
			width : 90,
			value : '-1',
			mode : "local", //数据来本地local 来之远程服务器用remote
			emptyText : "短信开关"
		});

		var noteform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 300,
			layout : 'form',
			labelWidth : 80,
			labelAlign : 'left',
			style : 'padding:0px',
			items : [{
				id : "notform_set_id",
				// title: "短信参数",
				xtype : "fieldset",
				bodyPadding : 5,
				/* 	             checkboxToggle: true,
				 checkboxName: "Description", */
				items : [notebox, {
					layout : 'form',
					items : [{
						xtype : 'textfield',
						name : 'stat_noteday',
						fieldLabel : '单位日',
						width : 90
					}]
				}, {
					xtype : 'textfield',
					name : 'stat_worktime',
					fieldLabel : '工作时长(分)',
					width : 80
				}, agpsbobox, {
					xtype : 'textfield',
					name : 'stat_gpstime',
					fieldLabel : 'GPS定位时间（秒）',
					width : 80
				}, new Ext.form.ComboBox({
					triggerAction : "all",
					id : 'device_status_cb_id',
					store : devicestatusstore,
					editable : false,
					fieldLabel : '终端状态',
					displayField : "cname",
					valueField : "cid",
					hiddenName : 'device_status_id',
					width : 90,
					value : '0',
					mode : "local", //数据来本地local 来之远程服务器用remote
					emptyText : "终端状态"
				})]
			}]
		});
		//调试信息参数
		var drow1 = {
			layout : 'column',
			style : 'padding:2px',
			items : [{
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_totaltime',
					fieldLabel : '累计工时(秒)',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [{
					xtype : 'textfield',
					name : 'stat_wakeupnum',
					fieldLabel : '唤醒次数',
					width : 80
				}]
			}]
		};

		var drow2 = {
			layout : 'column',
			style : 'padding:2px',
			items : [{
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_photonum',
					fieldLabel : '光敏唤醒次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [{
					xtype : 'textfield',
					name : 'stat_timednum',
					fieldLabel : '时钟唤醒次数',
					width : 80
				}]
			}]
		};

		var drow3 = {
			layout : 'column',
			style : 'padding:2px',
			items : [{
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_resetnum',
					fieldLabel : '复位次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [{
					xtype : 'textfield',
					name : 'stat_watchdognum',
					fieldLabel : '看门狗复位次数',
					width : 80
				}]
			}]
		};

		var drow4 = {
			layout : 'column',
			style : 'padding:2px',
			items : [{
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_outagenum',
					fieldLabel : '断电复位次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [{
					xtype : 'textfield',
					name : 'stat_resnum',
					fieldLabel : 'res口复位次数',
					width : 80
				}]
			}]
		};

		var drow5 = {
			layout : 'column',
			style : 'padding:2px',
			items : [{
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_pinnum',
					fieldLabel : '引脚复位次数',
					width : 90
				}]
			}]
		};

		var debugform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 270,
			layout : 'form',
			labelWidth : 80,
			labelAlign : 'left',
			style : 'padding:0px',
			items : [{
				layout : 'form',
				items : [{
					id : "debugform_set_id",
					//title: "调试信息参数",
					xtype : "fieldset",
					bodyPadding : 5,
					/*     checkboxToggle: true,
					 checkboxName: "Description", */
					items : [drow1, drow2, drow3, drow4, drow5]
				}]
			}]
		});

		// tabs for the center
		var stat_tabs = new Ext.TabPanel({
			region : 'center',
			margins : '3 3 3 3',
			activeTab : 0,
			id : 'stat_send_command_tabs',
			defaults : {
				width : 650,
				height : 200,
				autoScroll : false
			},
			items : [{
				title : '定位参数',
				id : 's_postform_tab_id',
				items : [posform]
			}, {
				title : '服务器参数',
				id : 's_serverform_tab_id',
				items : [serverform]
			}, {
				title : '系统参数',
				id : 's_noteform_tab_id',
				items : [noteform],
				closable : false
			}, {
				title : '调试信息参数',
				id : 's_debugform_tab_id',
				items : [debugform],
				closable : false
			}]
		});

		var row = {
			layout : 'column',
			autoScroll : false,
			items : [{
				layout : 'form',
				columnWidth : .34,
				autoScroll : false,
				items : [{
					id : 'car_number_stat',
					labelWidth : 50,
					disabled : true,
					xtype : 'textfield',
					fieldLabel : '编号',
					width : 100
				}]
			}, {
				columnWidth : .33,
				layout : 'form',
				items : [{
					id : 'ne_no_stat',
					disabled : true,
					labelWidth : 50,
					xtype : 'textfield',
					fieldLabel : '终端编号',
					width : 100
				}]
			}]
		};

		var northpanel = new Ext.Panel({
			autoScroll : false,
			region : 'north',
			split : true,
			width : 650,
			height : 35,
			collapsible : false,
			margins : '0 0 0 0',
			cmargins : '0 0 0 0',
			items : [new Ext.form.FormPanel({
				frame : true,
				layout : 'form',
				labelAlign : 'left',
				style : 'padding:0px',
				items : [row]
			})]
		});

		var southGrid = new Ext.grid.GridPanel({
			height : 140,
			autoScroll : true,
			collapsible : false,
			viewConfig : {
				forceFit : true
			},
			store : choiceStore_command,
			columns : [{
				header : "编号",
				width : 80,
				hidden : true,
				dataIndex : 'car_number'
			}, {
				header : "所属企业id",
				width : 80,
				hidden : true,
				dataIndex : 'company_id'
			}, {
				header : "所属企业",
				width : 150,
				hidden : true,
				dataIndex : 'company_name'
			}, {
				header : "终端编号",
				width : 80,
				hidden : true,
				dataIndex : 'ne_no'
			}, {
				header : "命令详情",
				width : 150,
				dataIndex : 'command_info'
			}, {
				header : "执行状况",
				width : 50,
				renderer : execute_status_renderer,
				dataIndex : 'execute_status'
			}, {
				header : "车类型",
				width : 80,
				dataIndex : 'car_model',
				hidden : true
			}, {
				header : "执行时间",
				width : 80,
				dataIndex : 'execute_time'
			}, {
				header : "车主",
				width : 80,
				hidden : true,
				dataIndex : 'owner'
			}, {
				header : "SIM卡号",
				width : 80,
				hidden : true,
				dataIndex : 'ne_simcard_no'
			}, {
				header : "备注",
				width : 80,
				hidden : true,
				dataIndex : 'remark'
			}, {
				header : "操作人",
				width : 60,
				dataIndex : 'create_user'
			}, {
				header : "操作时间",
				width : 80,
				dataIndex : 'create_time'
			}],
		});

		var southpanel = new Ext.Panel({
			region : 'south',
			//split : true,
			layout : 'fit',
			width : 650,
			height : 120,
			collapsible : false,
			margins : '0 0 0 0',
			cmargins : '0 0 0 0',
			items : [southGrid]
		});

		commandWindow = new Ext.Window({
			title : '命令下发',
			autoScroll : false,
			plain : false,
			id : 'command_n',
			iconCls : "addicon",
			// 不可以随意改变大小
			resizable : false,
			/*
			 * // 是否可以拖动 draggable:false,
			 */
			collapsible : false, // 允许缩放条
			closeAction : 'close',
			closable : true,
			// 弹出模态窗体
			modal : 'true',
			buttonAlign : "center",
			bodyStyle : "padding:5px 0 0 5px",
			height : 500,
			width : 650,
			autoShow : true,
			layout : 'border',
			items : [northpanel, stat_tabs, southpanel],
			buttons : [{
				name : 'btn02',
				//xtype :'button',
				id : 'setbtn_n',
				width : 150,
				text : '设  置',
				handler : function() {
					var postform_obj = Ext.getCmp('postform_set_id');
					var postform_checked = isBlank(postform_obj);
					//是否显示状态
					var serverform_obj = Ext.getCmp('serverform_set_id');
					var serverform_checked = isBlank(serverform_obj);
					//是否显示状态
					var noteform_obj = Ext.getCmp('notform_set_id');
					var notform_checked = isBlank(noteform_obj);
					//是否显示状态
					var debugform_obj = Ext.getCmp('debugform_set_id');
					var debugform_checked = isBlank(debugform_obj);
					//是否显示状态

					var stat_arr = new Array();
					stat_tabs.items.each(function(item) {
						item.show();
						stat_arr.push(item.items.itemAt(0).form.getValues());
					});

					var indexform = -1;
					var stat_worktype = '';
					var stat_timename = '';
					var stat_interval = '';
					var modetime_interval_time = null;

					if (!postform_checked) {
						indexform = indexform + 1;
						var formValues = stat_arr[indexform];
						stat_worktype = formValues.stat_worktype == 0 ? null : formValues.stat_worktype;
						stat_timename = formValues.stat_timename == '不设置' ? null : formValues.stat_timename;
						modetime_interval_time = formValues.modetime_interval_time;
					}
					//  alert('提示' + stat_worktype + ',' + stat_timename + ',' + stat_agps + ',' +stat_locationnum + ',' + stat_worktime + ',' + stat_intervalminute + ','  + stat_intervalsencond+',' +stat_gpstime);

					var stat_server_domain = '';
					var stat_server_port = '';
					if (!serverform_checked) {
						indexform = indexform + 1;
						var serverValues = stat_arr[indexform];
						stat_server_domain = serverValues.stat_server_domain;
						stat_server_port = serverValues.stat_server_port;
					}
					//    alert('服务器提示'+stat_server_domain + ',' + stat_server_port);

					var stat_noteswitch = '';
					var stat_noteday = '';
					var stat_worktime = '';
					var stat_agps = '';
					var stat_gpstime = '';
					var device_status = '';
					if (!notform_checked) {
						indexform = indexform + 1;
						var noteformValues = stat_arr[indexform];
						stat_noteswitch = noteformValues.stat_noteswitch == -1 ? null : noteformValues.stat_noteswitch;
						stat_noteday = noteformValues.stat_noteday;
						stat_worktime = noteformValues.stat_worktime;
						stat_agps = noteformValues.stat_agps == -1 ? null : noteformValues.stat_agps;
						stat_gpstime = noteformValues.stat_gpstime;
						device_status = noteformValues.device_status_id == 0 ? null : noteformValues.device_status_id;
					}
					//   alert('短信提示'+stat_noteswitch + ',' + stat_noteday);

					var stat_totaltime = '';
					var stat_wakeupnum = '';
					var stat_photonum = '';
					var stat_timednum = '';
					var stat_resetnum = '';
					var stat_watchdognum = '';
					var stat_outagenum = '';
					var stat_resnum = '';
					var stat_pinnum = '';
					if (!debugform_checked) {
						indexform = indexform + 1;
						var debugformValues = stat_arr[indexform];
						stat_totaltime = debugformValues.stat_totaltime;
						stat_wakeupnum = debugformValues.stat_wakeupnum;
						stat_photonum = debugformValues.stat_photonum;
						stat_timednum = debugformValues.stat_timednum;
						stat_resetnum = debugformValues.stat_resetnum;
						stat_watchdognum = debugformValues.stat_watchdognum;
						stat_outagenum = debugformValues.stat_outagenum;
						stat_resnum = debugformValues.stat_resnum;
						stat_pinnum = debugformValues.stat_pinnum;
					}

					//    alert('调试提示1'+stat_totaltime + ',' + stat_wakeupnum +',' + stat_photonum+ ',' + stat_timednum+ ',' + stat_resetnum+ ',' + stat_watchdognum+ ',' + stat_outagenum+ ',' +stat_resnum + ',' + stat_pinnum);
					Ext.Ajax.request({
						url : webPath + 'mgr/command_sendCommand.action',
						method : 'post',
						params : {
							'ne_id' : command_wx1._neobj.ne_id,
							//  'worktype' : stat_worktype,
							'modetime_mode' : stat_worktype,
							'modetime_agps' : stat_agps,
							'timing_timing' : stat_timename,
							'modetime_work_time ' : stat_worktime,
							'modetime_interval_time' : Number(modetime_interval_time),
							'gpstime' : stat_gpstime,
							'serveradd_domain' : stat_server_domain,
							'serveradd_port' : stat_server_port,
							'sms_switch' : stat_noteswitch,
							'sms_interval' : stat_noteday,
							'device_status' : device_status,
							'debug_work_hours' : stat_totaltime,
							'debug_clock' : stat_timednum,
							'debug_light' : stat_photonum,
							'debug_wake' : stat_wakeupnum,
							'debug_reset' : stat_resetnum,
							'debug_wdt' : stat_watchdognum,
							'debug_power' : stat_outagenum,
							'debug_res' : stat_resnum,
							'debug_external' : stat_pinnum
						},
						success : function(resp, opts) {
							var respText = Ext.util.JSON.decode(resp.responseText);
							Ext.Msg.alert('提示', respText.msg, function() {
								stat_tabs.items.each(function(item) {
									item.show();
									item.items.itemAt(0).form.reset();
								});
								stat_tabs.setActiveTab(0);
								Ext.getCmp('modetime_interval_time_id').enable();
								commandWindow.close();
								//reloadNeData();
								//tree_grid_store.reload();

							});
						},
						failure : function(resp, opts) {
							var respText = Ext.util.JSON.decode(resp.responseText);
							Ext.Msg.alert('错误', respText.error);
						}
					});
				}
			}, {
				name : 'btn0222',
				//xtype :'button',
				id : 'closebtn_n',
				width : 150,
				text : '取消',
				handler : function() {
					commandWindow.close();
				}
			}]
		});

		Ext.getCmp('car_number_stat').setValue(this._neobj.car_number);
		Ext.getCmp('ne_no_stat').setValue(this._neobj.ne_no);
		choiceStore_command.removeAll();
		//choiceStore_command.reload();
		reloadData_hisCommand(this._neobj.ne_id);
		this.Check_User_CommandPrivelege();
	},
	show : function() {
		commandWindow.show();
	},
	judgenemodel : function() {
		workmodelstore.clearFilter();
		workmodelstore.filterBy(function(record) {
			if (command_wx1._neobj.ne_model_id == '1')
				return record.get('cid') < "5" ;
			else if (command_wx1._neobj.ne_model_id == '2')
				return record.get('cid') == "0" || record.get('cid') == "1" || record.get('cid') == "3";
		});
		//var firstValue = workmodelstore.getRange()[0].data.cid;
		//这种方法可以获得第一项的值
		//combobox.setValue(firstValue);
	},
	Check_User_CommandPrivelege : function() {
		if (!this._privelege.postform) {
			Ext.getCmp('stat_send_command_tabs').remove('s_postform_tab_id');
		}
		if (!this._privelege.serverform) {
			Ext.getCmp('stat_send_command_tabs').remove('s_serverform_tab_id');
		}
		if (!this._privelege.noteform) {
			Ext.getCmp('stat_send_command_tabs').remove('s_noteform_tab_id');
		}
		if (!this._privelege.debugform) {
			Ext.getCmp('stat_send_command_tabs').remove('s_debugform_tab_id');
		}
	}
}; 