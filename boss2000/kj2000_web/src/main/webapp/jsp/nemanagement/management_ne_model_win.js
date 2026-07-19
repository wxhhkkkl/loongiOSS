var win_width_e = 400;
var win_height_e = 330;
window.management_model_win = {
	_actionType : '',// add ,modify
	modelWindow_ne : null,
	init : function(recode, action_type) {
		this._actionType = action_type;
		
		var device_report_store = new Ext.data.Store({ 
			fields : ['reportverId', 'reportName'], 
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
			reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
		});
		device_report_store.load();
		var device_report_combo=new Ext.form.ComboBox({
			mode : 'remote',
			lazyInit:false,
			id:'device_report_a',
			name:'device_report',
			hiddenName : 'device_report',
			fieldLabel : '报告版本',
			anchor:'100%',
			displayField : "reportName",
			valueField : "reportverId",
			selectOnFocus : true,
			triggerAction : 'all',
			store : device_report_store,
//			value:0,//默认值
			emptyText : "请选择"
		});
		
		
		var edit_tell = new Ext.Panel({
			border : false,
			id : 'edit_tell',
			frame : true,
			baseCls : 'my-panel-no-border',
			autowidth : 'true',
			autoHeight : 'true',
			style : 'font-size:13px',
			bodyStyle : 'padding: 20px 15px 0;',// background:#E6E6E6
			html : '<h2><b><font color="red"></font></b></h2>'
		});
		function edit_tell_change(reportId, kjDeviceType) {

			if (reportId == "6" || reportId == "100" || reportId == "250") {
				Ext.getCmp("edit_tell").body
						.update('<h4><b><font color="red">当前报告版本有专属支付界面,所选支付界面版本不起作用</font></b></h4>');
			} else if (reportId == "500") {
				Ext.getCmp("edit_tell").body
						.update('<h4><b><font color="red">5.0报告只适用于KJ501设备，请谨慎选择</font></b></h4>');
			} else {
				Ext.getCmp("edit_tell").body
						.update('<h2><b><font color="red"></font></b></h2>');
			}
		}
		
		
		/**
		 * 下拉框动作
		 * @param id
		 * @param open
		 */
		function open2closeField(id,open,defaultValue){
			
			if(!id){
				return;
			}
			var ta = Ext.getCmp(id);
			
			if(open){//启用，必填
//				ta.style = '';
//				ta.readOnly = false;
//				ta.expand();
				ta.enable ();
				ta.setValue(defaultValue);
			}else{//禁用
//				ta.style='background:#E6E6E6';
//				ta.style = '';
//				ta.setValue('');
//				ta.collapse();
//				ta.readOnly = true;
				ta.setValue('');
				ta.disable ();
			}
		}
		function deviceTypeChange(id){
			var add_panel=Ext.getCmp("add_rent_count");
			if(id && id==2){//运营
				open2closeField("rent_tariff",true,"");
				open2closeField("tariff",true,"");
			}else{
				add_panel.disable();
				add_panel.setValue();
				open2closeField("tariff",false);
				open2closeField("rent_tariff",false);
				 Ext.getCmp("tariff_package_id").setValue("");
			}
		}
		;
		var model_from_panel = new Ext.Panel(
				{
					id : 'model_from_panel_id',
					columnWidth : 1,
					layout : 'form',
					border : false,
					labelWidth : 170,
					labelAlign : 'left',
					bodyStyle : 'padding: 5px 5px 5px',
					items : [
						new Ext.form.ComboBox({
							triggerAction : "all",
							lazyInit : true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheDeviceTypeIdData()
							}),
						//	editable : false,
							labelWidth : 80,
							hiddenName : 'device_type_id',
							id : 'device_type_id_a',
							anchor : '100%',
							fieldLabel : '运营版本',
						//	style : 'background:#E6E6E6',
							width : 80,
							displayField : "name",
							valueField : "id",
							mode : "local",
						//	readOnly : true,
							// value:0,//默认值
							emptyText : "请选择",
							listeners : {
								select : function() {
									 var dt = Ext.getCmp("device_type_id_a");
							    	 var type_id = dt.value;
							    	 deviceTypeChange(type_id);
							    	
						
								}
							}
						}),
						new Ext.form.ComboBox({
							id:'tariff',
							triggerAction : "all",
//							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheTariffPackageData()
							}),
							editable : false,
							labelWidth : 80,
							hiddenName : 'tariff_bus',
							fieldLabel : '运营套餐',
							anchor:'100%',
							
							displayField : "name",
							valueField : "id",
							mode : "local",
//							value:0,//默认值
							emptyText : "请选择",
							listeners : {
							     select:function(combo ,re , index  ){
							    	 open2closeField("rent_tariff",true,'');
							    	 Ext.getCmp("add_rent_count").disable();
							    	 Ext.getCmp("add_rent_count").setValue();
							    	 Ext.getCmp("tariff_package_id").setValue(re.data.id);
							    	if( !Ext.getCmp("device_type_id_a").getValue()){
							    		Ext.getCmp("device_type_id_a").setValue("2");
							    	}
							     }
							}
					    }),{xtype:'textfield',
							id : 'tariff_package_id',
							fieldLabel : '套餐',
							anchor:'95%',
							width : 80,
							emptyText:'',
							name : 'tariff_package_id',
							hideLabel:true,
							hidden : true,
							maxLength : 50},
						new Ext.form.ComboBox({
							id:'rent_tariff',
							triggerAction : "all",
							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheRentTariffPackageData()
							}),
							editable : false,
							labelWidth : 80,
							hiddenName : 'tariff_rent',
							fieldLabel : '租赁套餐',
							anchor:'100%',
							displayField : "name",
							valueField : "id",
							mode : "local",
						//	value:0,//默认值
							emptyText : "请选择",
							listeners : {
								select:function(combo ,re , index  ){
							    	 open2closeField("tariff",true,'');
							    	 Ext.getCmp("add_rent_count").enable();
							    	 Ext.getCmp("tariff_package_id").setValue(re.data.id);
							    	 if( !Ext.getCmp("device_type_id_a").getValue()){
								    		Ext.getCmp("device_type_id_a").setValue("2");
								    	}
							     }
							}
						}),
						device_report_combo,
							new Ext.form.ComboBox({
								triggerAction : "all",
								lazyInit : true,
								store : new Ext.data.SimpleStore({
									fields : [ 'id', 'name' ],
									data : getReportSourceData()
								}),
								editable : false,
								labelWidth : 80,
								hiddenName : 'report_source',
								id : 'report_source_a',
								fieldLabel : '报告来源',
								anchor : '100%',
								displayField : "name",
								valueField : "id",
								mode : "local",
								// value:1,//默认值
								emptyText : "请选择"
							}),
							new Ext.form.ComboBox({
								id:'handle_mode_e',
								triggerAction : "all",
//								lazyInit :true,
								store : new Ext.data.SimpleStore({
									fields : [ 'id', 'name' ],
									data : getHandleModeData()
								}),
								editable : false,
								hiddenName : 'handle_mode',
								fieldLabel : '业务模式',
								anchor:'100%',
								
								displayField : "name",
								valueField : "id",
								mode : "local",
//								value:0,//默认值
								emptyText : "请选择"
						    }),
						    {xtype:'textfield',
								id : 'add_rent_count',
								fieldLabel : '新充值次数',
								anchor:'100%',
								width : 80,
								regex : /^(\-|\+)?[1-9]\d*$/,
								regexText : "正数为充次数，负数为扣次数",
								name : 'add_rent_count',
								maxLength : 50,
								listeners:{
									change :function(field ,newValue,oldValue){
										if(!newValue){
											return;
										}
										if(!field.isValid()){
											return;
										}
//										var re_new_value=Number(recode.data.recharge_insepect_count)+Number(newValue);
//										if(re_new_value<0){
//											Ext.Msg.alert('提示', "套餐总次数不可小于0");
//											field.markInvalid("套餐总次数不可小于0");
//											return;
//										}
//										var sign="";
//										var re = /^[1-9][0-9]*$/ ; 
//										var result = re.test(newValue);
//										if(result){
//											sign="+";
//								        };
//								        var re_value=Number(recode.data.recharge_insepect_count)-Number(recode.data.inspected_count)+Number(newValue);
//								        if(re_value<0){
//								        	re_value=0;
//								        }
//										document.getElementById('add_insepect_count').innerText=sign+''+newValue;
//										document.getElementById('inspected_count').innerText=recode.data.inspected_count;
//										document.getElementById('re_inspected_count').innerText=re_value;
									}
								}
							},
							{
                        		id: "rent_start_date",
                        		anchor:'100%',
                        		labelAlign: "right",
                        		labelSeparator: "",
                        		fieldLabel: "设备有效期:",
                        		xtype: "textfield",
                        		cls:'Wdate',
                        		margin: "5, 0, 0, 5",
                        		listeners: {
                        			render: function (p) {
                        				p.getEl().on('click', function () {
                        					WdatePicker({
                        						el: 'rent_start_date',
                        						lang: 'zh-cn',
                        						dateFmt: 'yyyy-MM-dd HH:mm:ss',
                        						startDate:'%y-%M-%d 00:00:00'
                        					});
                        				});
                        			}
                        		}
                           },{
                       		id: "expiry_date",
                    		anchor:'100%',
                    		labelAlign: "right",
                    		labelSeparator: "",
                    		fieldLabel: "截止到:",
                    		xtype: "textfield",
                    		cls:'Wdate',
                    		margin: "5, 0, 0, 5",
                    		listeners: {
                    			render: function (p) {
                    				p.getEl().on('click', function () {
                    					WdatePicker({
                    						el: 'expiry_date',
                    						lang: 'zh-cn',
                    						dateFmt: 'yyyy-MM-dd HH:mm:ss',
                    						startDate:'%y-%M-%d 23:59:59'
                    					});
                    				});
                    			}
                    		}
                       },
                       
						  
							{
								xtype : 'combotree',
								id : 'm_company',
								fieldLabel : '目标组织',
								hiddenName : 'look',
								anchor : '100%',
								valueField : 'm_company_id',
								blankText : '请选择目标组织',
								displayField : 'm_company_name',
								selectNodeModel : 'exceptRoot', // leaf
																// 只有选叶子时，才设置值
								allowBlank : false,
								emptyText : "请选择",
								autoHeight : 'true',
								tree : {
									xtype : 'treepanel',
									rootVisible : false,
									autoScroll : true,
									id : "m_monite_search_can",
									firstLoad : true,
									loadingText : '加载中...',
									expanded : true,// 没起作用
									loader : new Ext.tree.TreeLoader(
											{
												url : webPath
														+ 'mgr/orgUser_loadOrgAndNeTree.action'
											}),
									root : new Ext.tree.AsyncTreeNode({
										id : "root",
										text : "北京康加科技",
										expanded : true
									// 没起作用
									}),
									tbar : [
											{
												iconCls : 'icon-expand-all',
												tooltip : '展开',
												handler : function() {
													Ext
															.getCmp(
																	'm_monite_search_can')
															.expandAll();
												},
												scope : this
											},
											'-',
											{
												iconCls : 'icon-collapse-all',
												tooltip : '收缩',
												handler : function() {
													Ext
															.getCmp(
																	'm_monite_search_can')
															.collapseAll();
												},
												scope : this
											},
											new Ext.form.TextField(
													{
														anchor : '100%',
														id : 'm_monite_search_number1',
														allowBlank : true,
														emptyText : '快速检索',
														listeners : {
															render : function(f) {
																this.filter = new QM.ux.TreeFilter(
																		Ext
																				.getCmp("m_monite_search_can"),
																		{
																			clearAction : 'expand',
																			ignoreFolder : false
																		})
															},
															blur : function() {
																Ext
																		.getCmp(
																				'm_monite_search_number1')
																		.focus(
																				true,
																				true); // 第一个textfield获得焦点
															}
														},
													}),
											'-',
											{
												icon : webPath
														+ 'img/extjs/default/grid/refresh.gif',
												tooltip : '刷新',
												handler : function() {
													Ext
															.getCmp(
																	"m_monite_search_number1")
															.setValue('');
													searchCompany(
															Ext
																	.getCmp('m_monite_search_can'),
															'm_monite_search_number1');
												}
											},
											'-',
											{
												text : '查找',
												icon : webPath
														+ 'img/icon/search_icon.jpg',
												tooltip : '搜索',
												handler : function() {
													searchCompany(
															Ext
																	.getCmp('m_monite_search_can'),
															'm_monite_search_number1');
												}
											} ],
									listeners : {
										'beforeload' : function(node) {
											this.loader.baseParams.companyId = node.id;
										}
									}
								},
								listeners : {
									/*
									 * 'blur' : function(field){ var ss =
									 * field.getValue(); Ext.getCmp("LLLL
									 * ").setValue(ss); alert(ss);
									 *  },
									 */
									// 选择树结点设值之前的事件
									'beforeselect' : function(comboxtree,
											newNode, oldNode) {
									},
									'select' : function(comboxtree, newNode,
											oldNode) {// 选择树结点设值之后的事件
										var frm = Ext.getCmp("addForm")
												.getForm();
										frm.findField('car_company_id')
												.setValue(newNode.id);
									},
									// 选择树结点设值之后，并当新值和旧值不相等时的事件
									'afterchange' : function(comboxtree,
											newNode, oldNode) {
									},
									// 监听下拉框展开事件
									/*
									 * ,'expand':function(){
									 * Ext.getCmp('monite_search_number1').focus(true,
									 * true); },
									 */
									select : function(combo, record, index) {
										m_companyId = record.attributes.id;
										m_companyName = record.attributes.text;
										// 先清空
										Ext.getCmp("orgIdL").setValue(
												m_companyId);
									}
								}
							}, {
								fieldLabel : '传往后台得公司id（隐藏）',
								xtype : 'textfield',
								id : 'orgIdL',
								name : 'org_id',
								readOnly : true,
								hidden : true,
								hideLabel : true
							}
//							, new Ext.form.TextArea( {
//								height :60,
//								fieldLabel :"批量设备",
//								id :'a_remark',
//								name :"remark",
//								labelSeparator :":"
//							}) 
							]
				});

		var modelPanel = new Ext.Panel({
			id : 'ne_model_panel_id',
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
					labelWidth : 100,
					labelAlign : 'left',
					border : false,
					border : 0,
				},
				items : [// 左右
				model_from_panel ]
			} ]

		});
		var model_ne_formPanel = new Ext.FormPanel({
			id : 'model_ne_formPanel',
			// baseCls: 'my-panel-no-border',
			anchor : '100%',
			// layout : 'fit',
			border : false,
			trackResetOnLoad : true,
			items : [ modelPanel ]
		});

		// 窗口
		modelWindow_ne = new Ext.Window(
				{
					title : '批量操作',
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
								text : '保存',
								id : 'save_btn',
								handler : function() {
									// 表单验证通过
									if (!model_ne_formPanel.form.isValid()) {
										Ext.Msg.alert('提示', "数据不完整");
										return;
									}
									if (!model_ne_formPanel.form.isDirty()) {
										Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
										return;
									}
									var ne_ids = [];
//									for ( var i = 0; i < recode.length; i++) {
//										var da = recode[i];
//										var neId = da.data.ne_id;
//										if (neId) {
//											ne_ids.push(neId);
//										}
//									}
//									console.log(ne_ids.join());
									model_ne_formPanel.form
											.submit({
												waitTitle : '提示',
												waitMsg : '正在提交数据，请稍候...',
												method : 'POST',
												params : {
													'ne_ids' : ne_ids.join()
												},
												url : webPath
														+ 'mgr/device_updateNeBatchInfo.action',
												success : function(request,
														options) {
													var json = options.result;
													console.log(json);
													if (json.failure
															&& json.failure == true) {
														Ext.Msg.alert("失败",
																json.msg);
													}
													if (json.success
															&& json.success == true) {
														Ext.Msg
																.alert(
																		'提示',
																		json.msg,
																		function() {
																			modelWindow_ne
																					.close();
																			model_ne_formPanel.form
																					.reset();
																			this.choiceStore_car
																					.reload();
																		});
													}
												},
												failure : function(form, rs) {
													console.log(rs);
													// form.reset();
													if (rs.result != undefined
															&& rs.result.msg != undefined) {
														Ext.Msg.alert('警告信息',
																rs.result.msg);
													} else {
														Ext.Msg.alert('警告信息',
																'未知错误');
													}

												}
											});
								}

							},
							{
								text : '关闭',
								handler : function() {
									model_ne_formPanel.form.reset();
									modelWindow_ne.close();
								}
							},
							{
								text : '重置',
								handler : function() {
									Ext.getCmp("m_company").setValue('');
									Ext.getCmp('orgIdL').setValue();
									Ext.getCmp("device_type_id_a").setValue();
									Ext.getCmp("device_report_a").setValue();
									Ext.getCmp("report_source_a").setValue();
									
									Ext.getCmp("tariff").setValue();
									Ext.getCmp("tariff_package_id").setValue();
									Ext.getCmp("rent_tariff").setValue();
									Ext.getCmp("handle_mode_e").setValue();
									Ext.getCmp("add_rent_count").setValue();
									Ext.getCmp("rent_start_date").setValue();
									Ext.getCmp("expiry_date").setValue();
								}
							} ]
				});

	},

	show : function() {
		modelWindow_ne.show();
	}
};

//修改树的快速检索
var searchtree2 = new Ext.util.DelayedTask(function() {
	Ext.getCmp("m_monite_search_number1").filter.filter(searchValue_org);
});
