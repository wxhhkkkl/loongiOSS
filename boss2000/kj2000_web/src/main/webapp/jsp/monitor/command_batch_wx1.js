window.command_batch_wx1 = {
	_neobjs : null,
	_privelege : null,
	_ne_ids : '',
	_ne_model_ids : ',',
	batch_wxcommandWindow : null,

	init : function(neobjs, privelege) {
		this._neobjs = neobjs;
		this._privelege = privelege;
		this._ne_ids = '';
		this._ne_model_ids = ',';

		for (var i = 0; i < neobjs.length; i++) {
			this._ne_ids = this._ne_ids + neobjs[i].ne_id + '$';
			if (this._ne_model_ids.indexOf(neobjs[i].ne_model_id, 0) == -1) {
				this._ne_model_ids = this._ne_model_ids + neobjs[i].ne_model_id + ',';
			}
		}

		this.judgenemodel();

		var batch_combobox = new Ext.form.ComboBox({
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
			mode : "local",
			emptyText : "请选择工作模式",
			listeners : {
				'select' : function(obj, record, index) {
					if (index == 3) {
						Ext.getCmp('batch_modetime_interval_time_id').disable();
					} else {
						Ext.getCmp('batch_modetime_interval_time_id').enable();
					}
				}
			}
		});

		var batch_timecombobox = new Ext.form.ComboBox({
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
		var batch_agpsbobox = new Ext.form.ComboBox({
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

		//form
		var batch_posform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 300,
			layout : 'form',
			style : 'padding:0px',
			items : [{
				id : "batch_postform_set_id",
				/* 			title: "服务器参数", */
				xtype : "fieldset",
				bodyPadding : 5,
				/* 		    checkboxToggle: true,
				 checkboxName: "Description", */
				items : [batch_combobox, {
					xtype : "textarea",
					width : 500,
					height : 55,
					disabled : true,
					value : '说明：省电模式，不开启GPS，电量消耗较少，可延长设备使用时长；精准模式，开启GPS定位，消耗的电量较多，定位精度更高；智能模式，兼顾定位精度与使用寿命，设备自适应定位方式，决定是否开启GPS，推荐用户使用该模式；追车模式，固定1分钟回传间隔，设备不休眠，消耗电量较大，请谨慎使用。'
				}, batch_timecombobox, {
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
							id : 'batch_modetime_interval_time_id',
							name : 'batch_modetime_interval_time',
							fieldLabel : '每日回传频率',
							value : '1',
							width : 80,
							listeners : {
								"change" : function() {
									var interval_v = Number(Ext.getCmp("batch_modetime_interval_time_id").getValue());
									if (interval_v == 'undefined' || interval_v < 1 || interval_v > 288) {
										//alert("定位频率范围1≤数值≤288");
										Ext.Msg.alert('错误', "定位频率范围1≤数值≤288", function() {
											Ext.getCmp("batch_modetime_interval_time_id").setValue(1);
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
		var batch_serverform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 300,
			layout : 'form',
			labelWidth : 80,
			labelAlign : 'left',
			style : 'padding:0px',
			items : [{
				id : "batch_serverform_set_id",
				/* 			title: "服务器参数", */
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
		var batch_notebox = new Ext.form.ComboBox({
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
		var batch_noteform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 300,
			layout : 'form',
			labelWidth : 80,
			labelAlign : 'left',
			style : 'padding:0px',
			items : [{
				id : "batch_notform_set_id",
				/*     title: "短信参数", */
				xtype : "fieldset",
				bodyPadding : 5,
				/*        checkboxToggle: true,
				 checkboxName: "Description", */
				items : [batch_notebox, {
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
				}, batch_agpsbobox, {
					xtype : 'textfield',
					name : 'stat_gpstime',
					fieldLabel : 'GPS定位时间（秒）',
					width : 80
				}, new Ext.form.ComboBox({
					triggerAction : "all",
					id : 'batch_device_status_cb_id',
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
		var batch_drow1 = {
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

		var batch_drow2 = {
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

		var batch_drow3 = {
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
		var batch_drow4 = {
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
		var batch_drow5 = {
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
		var batch_debugform = new Ext.form.FormPanel({
			autoScroll : false,
			frame : true,
			height : 300,
			layout : 'form',
			labelWidth : 80,
			labelAlign : 'left',
			style : 'padding:0px',
			items : [{
				layout : 'form',
				items : [{
					id : "batch_debugform_set_id",
					/* title: "调试信息参数", */
					xtype : "fieldset",
					bodyPadding : 5,
					/*   checkboxToggle: true,
					 checkboxName: "Description", */
					items : [batch_drow1, batch_drow2, batch_drow3, batch_drow4, batch_drow5]
				}]
			}]
		});

		var batch_stat_tabs = new Ext.TabPanel({
			region : 'center',
			margins : '3 3 3 3',
			activeTab : 0,
			id : 'batch_stat_send_command_tabs',
			defaults : {
				width : 650,
				height : 330,
				autoScroll : false
			},
			items : [{
				title : '定位参数',
				id : 'batch_postform_tab_id',
				items : [batch_posform]
			}, {
				title : '服务器参数',
				id : 'batch_serverform_tab_id',
				items : [batch_serverform]
			}, {
				title : '系统参数',
				id : 'batch_noteform_tab_id',
				items : [batch_noteform],
				closable : false
			}, {
				title : '调试信息参数',
				id : 'batch_debugform_tab_id',
				items : [batch_debugform],
				closable : false
			}]
		});

		var batch_southpanel = new Ext.Panel({
			autoScroll : false,
			region : 'south',
			height : 55,
			items : [new Ext.form.FormPanel({
				width : 650,
				frame : true,
				labelAlign : 'right',
				style : 'padding:0px',

				buttonAlign : "center",
				bodyStyle : "padding:5px 0 0 5px",
				//columnWidth : 1,
				layout : 'border',
				buttons : [{
					name : 'btn08',
					//xtype : 'button',
					id : 'batch_setbtn',
					width : 150,
					height : 30,
					text : '批量设置',
					handler : function() {
						var postform_obj = Ext.getCmp('batch_postform_set_id');
						var postform_checked = isBlank(postform_obj);
						//是否显示状态
						var serverform_obj = Ext.getCmp('batch_serverform_set_id');
						var serverform_checked = isBlank(serverform_obj);
						//是否显示状态
						var noteform_obj = Ext.getCmp('batch_notform_set_id');
						var notform_checked = isBlank(noteform_obj);
						//是否显示状态
						var debugform_obj = Ext.getCmp('batch_debugform_set_id');
						var debugform_checked = isBlank(debugform_obj);
						//是否显示状态
						var stat_arr = new Array();
						batch_stat_tabs.items.each(function(item) {
							item.show();
							stat_arr.push(item.items.itemAt(0).form.getValues());
						});

						var indexform = -1;

						var stat_worktype = null;
						var stat_timename = null;
						var modetime_interval_time = null;

						if (!postform_checked) {
							indexform = indexform + 1;
							var formValues = stat_arr[indexform];
							/* 					            	       stat_worktype = formValues.stat_worktype;
							 stat_timename = formValues.stat_timename;
							 modetime_interval_time = formValues.modetime_interval_time; */
							stat_worktype = formValues.stat_worktype == 0 ? null : formValues.stat_worktype;
							stat_timename = formValues.stat_timename == '不设置' ? null : formValues.stat_timename;
							modetime_interval_time = formValues.modetime_interval_time;

						}
						//  alert('提示' + stat_worktype + ',' + stat_timename + ',' + stat_agps + ',' +stat_locationnum + ',' + stat_worktime + ',' + stat_intervalminute + ','  + stat_intervalsencond+',' +stat_gpstime);
						var stat_server_domain = null;
						var stat_server_port = null;
						if (!serverform_checked) {
							indexform = indexform + 1;
							var serverValues = stat_arr[indexform];
							stat_server_domain = serverValues.stat_server_domain;
							stat_server_port = serverValues.stat_server_port.trim() == '' ? null : serverValues.stat_server_port.trim();
						}
						//    alert('服务器提示'+stat_server_domain + ',' + stat_server_port);

						var stat_noteswitch = null;
						var stat_noteday = null;
						var stat_agps = null;
						var stat_worktime = null;
						var stat_gpstime = null;
						var device_status = null;
						if (!notform_checked) {
							indexform = indexform + 1;
							var noteformValues = stat_arr[indexform];
							stat_noteswitch = noteformValues.stat_noteswitch == -1 ? null : noteformValues.stat_noteswitch;
							stat_noteday = noteformValues.stat_noteday;
							stat_worktime = noteformValues.stat_worktime;
							stat_agps = noteformValues.stat_agps == -1 ? null : noteformValues.stat_agps;
							/* stat_noteswitch = noteformValues.stat_noteswitch;
							 stat_noteday = noteformValues.stat_noteday.trim() == '' ? null :  noteformValues.stat_noteday.trim();
							 stat_agps = noteformValues.stat_agps;
							 stat_worktime = noteformValues.stat_worktime.trim() == '' ? null : noteformValues.stat_worktime.trim();*/
							stat_gpstime = noteformValues.stat_gpstime.trim() == '' ? null : noteformValues.stat_gpstime.trim();
							device_status = noteformValues.device_status_id == 0 ? null : noteformValues.device_status_id;
						}
						//   alert('短信提示'+stat_noteswitch + ',' + stat_noteday);

						var stat_totaltime = null;
						var stat_wakeupnum = null;
						var stat_photonum = null;
						var stat_timednum = null;
						var stat_resetnum = null;
						var stat_watchdognum = null;
						var stat_outagenum = null;
						var stat_resnum = null;
						var stat_pinnum = null;
						if (!debugform_checked) {
							indexform = indexform + 1;
							var debugformValues = stat_arr[indexform];
							stat_totaltime = debugformValues.stat_totaltime.trim() == '' ? null : debugformValues.stat_totaltime.trim();
							stat_wakeupnum = debugformValues.stat_wakeupnum.trim() == '' ? null : debugformValues.stat_wakeupnum.trim();
							stat_photonum = debugformValues.stat_photonum.trim() == '' ? null : debugformValues.stat_photonum.trim();
							stat_timednum = debugformValues.stat_timednum.trim() == '' ? null : debugformValues.stat_timednum.trim();
							stat_resetnum = debugformValues.stat_resetnum.trim() == '' ? null : debugformValues.stat_resetnum.trim();
							stat_watchdognum = debugformValues.stat_watchdognum.trim() == '' ? null : debugformValues.stat_watchdognum.trim();
							stat_outagenum = debugformValues.stat_outagenum.trim() == '' ? null : debugformValues.stat_outagenum.trim();
							stat_resnum = debugformValues.stat_resnum.trim() == '' ? null : debugformValues.stat_resnum.trim();
							stat_pinnum = debugformValues.stat_pinnum.trim() == '' ? null : debugformValues.stat_pinnum.trim();
						}
						//    alert('调试提示1'+stat_totaltime + ',' + stat_wakeupnum +',' + stat_photonum+ ',' + stat_timednum+ ',' + stat_resetnum+ ',' + stat_watchdognum+ ',' + stat_outagenum+ ',' +stat_resnum + ',' + stat_pinnum);
						Ext.Ajax.request({
							url : webPath + 'mgr/command_sendCommand.action',
							method : 'post',
							params : {
								'ne_id' : command_batch_wx1._ne_ids,
								//  'worktype' : stat_worktype,
								'modetime_mode' : stat_worktype,
								'modetime_agps' : stat_agps,
								'timing_timing' : stat_timename,
								'modetime_work_time ' : stat_worktime,
								'modetime_interval_time' : Number(modetime_interval_time),
								'gpstime' : stat_gpstime,
								'device_status' : device_status,
								'serveradd_domain' : stat_server_domain,
								'serveradd_port' : stat_server_port,
								'sms_switch' : stat_noteswitch,
								'sms_interval' : stat_noteday,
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
									batch_stat_tabs.items.each(function(item) {
										item.show();
										item.items.itemAt(0).form.reset();
									});
									batch_stat_tabs.setActiveTab(0);
									Ext.getCmp('batch_modetime_interval_time_id').enable();
									batch_commandWindow.close();

								});

							},
							failure : function(resp, opts) {
								var respText = Ext.util.JSON.decode(resp.responseText);
								Ext.Msg.alert('错误', respText.error);
							}
						});
					}
				}, {
					name : 'btnWxCancel',
					//xtype :'button',
					id : 'btnWxCancel',
					width : 150,
					height : 30,
					text : '取消',
					handler : function() {
						batch_wxcommandWindow.close();
					}
				}]

			})]
		});
		batch_wxcommandWindow = new Ext.Window({
			title : '命令下发',
			autoScroll : false,
			plain : false,
			iconCls : "addicon",
			// 不可以随意改变大小
			resizable : false,
			collapsible : false, // 允许缩放条
			closeAction : 'close',
			closable : true,
			// 弹出模态窗体
			modal : 'true',
			buttonAlign : "center",
			bodyStyle : "padding:5px 0 0 5px",
			height : 340,
			width : 650,
			autoShow : true,
			layout : 'border',
			items : [batch_stat_tabs, batch_southpanel]
		});

		this.Check_User_CommandPrivelege();
	},
	
	show : function() {
		batch_wxcommandWindow.show();
	},
	
	judgenemodel : function() {
		workmodelstore.clearFilter();
		workmodelstore.filterBy(function(record) {
			if (command_batch_wx1._ne_model_ids == ',1,')
				record.get('cid') < "5" ;
			else
				return record.get('cid') == "0" || record.get('cid') == "1" || record.get('cid') == "3";
		});
		//var firstValue = workmodelstore.getRange()[0].data.cid;
		//这种方法可以获得第一项的值
		//combobox.setValue(firstValue);
	},
	Check_User_CommandPrivelege : function() {
		if (!this._privelege.postform) {
			Ext.getCmp('batch_stat_send_command_tabs').remove('batch_postform_tab_id');
		}
		if (!this._privelege.serverform) {
			Ext.getCmp('batch_stat_send_command_tabs').remove('batch_serverform_tab_id');
		}
		if (!this._privelege.noteform) {
			Ext.getCmp('batch_stat_send_command_tabs').remove('batch_noteform_tab_id');
		}
		if (!this._privelege.debugform) {
			Ext.getCmp('batch_stat_send_command_tabs').remove('batch_debugform_tab_id');
		}

	}
};

