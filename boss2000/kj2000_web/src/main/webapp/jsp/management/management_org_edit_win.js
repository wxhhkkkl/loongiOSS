window.org_edit_win = {
		modiWindow_org : null,
	init : function(record) {

		var device_report_combo=new Ext.form.ComboBox({
			mode : 'remote',
			store : _device_report_store,
			labelWidth : 80,
			lazyInit:false,
			triggerAction : 'all',
			editable : false,
			id:'device_report_modify',
			name:'default_device_report',
			hiddenName : 'default_device_report',
			fieldLabel : '报告版本',
			anchor:'95%',
			displayField : "reportName",
			valueField : "reportverId",
//			value:0,//默认值
			emptyText : "请选择",
			listeners:{
				select : function(combo, record, index) {
				}
			}
		});

		var modify_column_arr = [
				{
					fieldLabel : '所属名称id',
					id : 'm_org_companyid',
					name : 'company_id',
					hideLabel : true,
					hidden : true
				},
				{
					fieldLabel : '组织名称',
					id : 'm_org_companyname',
					name : 'company_name',
					//								regex:/^(?!(\d+)$)[\u4e00-\u9fffa-zA-Z\d\-_]+$/,
					//								regexText:"不能为纯数字",
					allowBlank : false,
					blankText : '组织不许为空',
					listeners : {
						blur : function(obj) {//校验
						}
					}
				},
				new Ext.form.Checkbox({
					id : "m_is_manage_area",
					name : "is_manage_area",
					inputValue : '1',
					autoScroll : false,
					width : 90,
					boxLabel : "区域组织"
				}),
				{
					fieldLabel : '所属名称id',
					id : 'm_org_p_companyid',
					name : 'p_company_id',
					hideLabel : true,
					hidden : true
				},
				{
					fieldLabel : '所属名称',
					id : 'm_org_p_companyname',
					name : 'p_company_name',
					enableKeyEvents : true,
					maxLength : 50,
					disabled : true

				},
				new Ext.form.ComboBox(
						{
							triggerAction : "all",
							lazyInit : true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCompanyTypeData()
							}),
							editable : false,
							labelWidth : 80,
							hiddenName : 'company_type',
							id : 'm_org_companytype',
							fieldLabel : '组织类型',
							anchor : '95%',
							displayField : "name",
							valueField : "id",
							mode : "local",
							value : 0,//默认值
							emptyText : "代理商/保险",
							listeners : {
								select : function(combo, record, index) {
									var id = record.data.id;
									if (id == 0) {
										Ext.getCmp("u_company_no").setReadOnly(true);
										Ext.getCmp("u_company_no").setDisabled(true);
										Ext.getCmp("u_company_no").setValue();
									} else {
										Ext.getCmp("u_company_no").setReadOnly(false);
										Ext.getCmp("u_company_no").setDisabled(false);
										var record = selectModelForChoice_org
												.getSelections()[0];
										var company_type_no = record.data.insurance_company_no;
										if (!company_type_no) {
											Ext.Ajax
													.request({
														url : webPath
																+ 'mgr/orgUser_getCompanyNoJson.action',
														success : function(request,
																options) {
															var json = Ext.util.JSON
																	.decode(request.responseText);
															company_type_no = json.companyNo;
															Ext
																	.getCmp(
																			"u_company_no")
																	.setValue(
																			company_type_no);
														}
													});
										}
									}
								}
							}
						}), {
					fieldLabel : '机构邀请码',
					id : 'u_company_no',
					name : 'insurance_company_no'
				}, {
					id : 'm_org_companyaddress',
					fieldLabel : '公司地址',
					name : 'company_address',
					maxLength : 50
				},
				//							{  
				//				                 id : 'u_upload',  
				//				                 name : 'upload',  
				//				                 inputType : "file",  
				//				                 fieldLabel : '公司logo',  
				//				                 xtype : 'textfield',  
				//				                 anchor : '80%'  
				//				             },
				{
					id : 'u_org_domain',
					fieldLabel : '域名',
					name : 'domain_name',
					maxLength : 50
				}, {
					id : 'm_org_connectuser',
					fieldLabel : '联系人',
					name : 'connect_user',
					maxLength : 50
				}, {
					id : 'm_org_remark',
					fieldLabel : '备注',
					name : 'remark',
					maxLength : 50
				} ];
		var modify_company_code = [ {
			id : 'm_org_companycode',
			fieldLabel : '客户编码',
			name : 'company_code',
			regex : length7_int_reg,
			regexText : "请输入7位数字",
			maxLength : 50
		}, new Ext.form.ComboBox({
			triggerAction : "all",
			lazyInit : true,
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : getCacheTariffPackageData()
			}),
			editable : false,
			labelWidth : 80,
			hiddenName : 'default_tariff_package_id',
			id : 'tariff_package_id_mofify',
			fieldLabel : '套餐',
			anchor : '95%',
			displayField : "name",
			valueField : "id",
			mode : "local",
			value : 0,//默认值
			emptyText : "请选择",
			listeners : {
				select : function(combo, record, index) {
					var id = record.data.id;
					//					edit_tell_change(id);
				}
			}
		}), device_report_combo];

		/* 数据修改 */
		var modiform_org = new Ext.FormPanel({
			id : 'modi-form-org',
			formid : 'modiformorg',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			buttonAlign : 'left',
			defaultType : 'textfield',
			fileUpload : true,
			layout : "form",
			items : addColumn(modify_column_arr, modify_company_code, 5)

		});
		modiWindow_org = new Ext.Window({
			title : '修改组织信息',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 'auto',
			width : winwidth,
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'or_save',
				handler : function() {
					// 表单验证通过
					if (modiform_org.form.isValid()) {
						// 提交form
						modiform_org.form.submit({
							waitTitle : '提示',
							waitMsg : '正在提交数据，请稍候...',
							method : 'POST',
							url : webPath + 'mgr/orgUser_updateOrgInfo.action',
							success : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag, function() {
									modiWindow_org.close();
									var node = treepanel_org.getNodeById(orgid_org);
									if (node) {
										node.reload();
									}
									modiform_org.form.reset();
									choiceStore_org.reload();
								});
								choiceStore_org.reload();
							},
							failure : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag);
							}
						});
					}
				}

			}, {
				text : '取消',
				handler : function() {
					modiform_org.form.reset();
					modiWindow_org.close();
				}
			} ]
		});
		modiWindow_org.add(modiform_org);
		modiform_org.getForm().loadRecord(record);
	},

	show : function() {
		modiWindow_org.show();
	}
};
