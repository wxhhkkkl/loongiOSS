window.org_add_win = {
	addWindow_org : null,
	init : function(orgid_org,orgname_org,default_device_report,default_tariff_package_id) {
		
		var device_report_combo=new Ext.form.ComboBox({
			mode : 'remote',
			store : _device_report_store,
			labelWidth : 80,
			lazyInit:false,
			triggerAction : 'all',
			editable : false,
			id:'device_report_a',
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
		
		
		
		var add_column_arr = [
				{
					fieldLabel : '组织名称*',
					id : 'org_companyname',
					name : 'company_name',
					// regex:/^(?!(\d+)$)[\u4e00-\u9fffa-zA-Z\d\-_]+$/,
					// regexText:"不能为纯数字",
					allowBlank : false,
					blankText : '组织不许为空',
					listeners : {
						blur : function(obj) {// 校验
						}
					}
				},
				new Ext.form.Checkbox({
					id : "a_is_manage_area",
					name : "is_manage_area",
					inputValue : '1',
					autoScroll : false,
					width : 90,
					boxLabel : "区域组织"
				}),
				{
					fieldLabel : '所属组织名称id',
					id : 'org_p_companyid',
					name : 'p_company_id',
					hideLabel : true,
					hidden : true
				},
				{
					fieldLabel : '所属组织名称',
					id : 'org_p_companyname',
					name : 'p_company_name',
					allowBlank : false,
					disabled : true,
					maxLength : 90
				},
				new Ext.form.ComboBox(
						{
							triggerAction : "all",
							// lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCompanyTypeData()
							}),
							editable : false,
							labelWidth : 80,
							hiddenName : 'company_type',
							id : 'company_type_a',
							fieldLabel : '组织类型',
							anchor : '95%',
							displayField : "name",
							valueField : "id",
							mode : "local",
							value : 0,// 默认值
							emptyText : "代理商/专业保险",
							listeners : {
								select : function(combo, record, index) {
									var id = record.data.id;
									if (id == 0) {
										Ext.getCmp("a_company_no").setReadOnly(
												true);
										Ext.getCmp("a_company_no").setDisabled(
												true);
										Ext.getCmp("a_company_no").setValue();
									} else {
										Ext.Ajax
												.request({
													url : webPath
															+ 'mgr/orgUser_getCompanyNoJson.action',
													success : function(request,
															options) {
														var json = Ext.util.JSON
																.decode(request.responseText);
														var record = json.companyNo;
														Ext.getCmp(
																"a_company_no")
																.setReadOnly(
																		false);
														Ext.getCmp(
																"a_company_no")
																.setDisabled(
																		false);
														Ext.getCmp(
																"a_company_no")
																.setValue(
																		record);
													}
												});

									}
									// edit_tell_change(id);
								}
							}
						}), {
					fieldLabel : '机构邀请码',
					id : 'a_company_no',
					name : 'company_no'
				}, {
					id : 'org_companyaddress',
					fieldLabel : '公司地址',
					name : 'company_address',
					maxLength : 50
				},
				// {
				// id : 'upload',
				// name : 'upload',
				// inputType : "file",
				// fieldLabel : '公司logo',
				// xtype : 'textfield',
				// anchor : '80%'
				// },
				{
					id : 'org_domain',
					fieldLabel : '域名',
					name : 'domain_name',
					maxLength : 50
				}, {
					id : 'org_connectuser',
					fieldLabel : '联系人',
					name : 'connect_user',
					maxLength : 50
				}, {
					id : 'org_remark',
					fieldLabel : '备注',
					name : 'remark',
					maxLength : 50
				}

		];

		var add_company_code_field = [ {
			fieldLabel : '客户编码',
			id : 'a_company_code',
			name : 'company_code',
			regex : length7_int_reg,
			regexText : "康加统一编码，请输入7位数字"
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
			id : 'tariff_package_id_a',
			fieldLabel : '套餐',
			anchor : '95%',
			displayField : "name",
			valueField : "id",
			mode : "local",
			value : 0,// 默认值
			emptyText : "请选择",
			listeners : {
				select : function(combo, record, index) {
				}
			}
		}), device_report_combo ];

		/* 增加新数据 */
		var aform_org = new Ext.FormPanel({
			id : 'add-form-org',
			formid : 'addformogr',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 400
			},
			autowidth : true,
			buttonAlign : 'center',
			defaultType : 'textfield',
			fileUpload : true,
			layout : "form",
			items : addColumn(add_column_arr, add_company_code_field, 6)
		});

		addWindow_org = new Ext.Window({
			title : '新增组织',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 'auto',
			width : winwidth,
			autoShow : true,
			buttons : [
					{
						text : '保存',
						id : 'org_save',
						handler : function() {
							// 表单验证通过
							if (aform_org.form.isValid()) {
								// 提交form
								aform_org.form.submit({
									waitTitle : '提示',
									waitMsg : '正在提交数据，请稍候...',
									method : 'POST',
									url : webPath+ 'mgr/orgUser_addOrgInfo.action',
									success : function(form, action) {
										var flag = action.result.msg;
										Ext.Msg.alert('提示', flag, function() {
											addWindow_org.close();
											Ext.Msg.alert('提示',"请尽快到【组织账号】为此组织添加登陆账号!");
											var node = treepanel_org.getNodeById("root");
											node.reload();
											aform_org.form.reset();
											this.choiceStore_org.load({
												params : {
													'companyId' : orgid_org
												}
											});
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
						text : '重置',
						handler : function() {
							aform_org.form.reset();
						}
					}, {
						text : '取消',
						handler : function() {
							addWindow_org.close();
						}
					} ]
		});

		addWindow_org.add(aform_org);
		Ext.getCmp('org_p_companyid').setValue(orgid_org);
		Ext.getCmp('org_p_companyname').setValue(orgname_org);
		Ext.getCmp('device_report_a').setValue(default_device_report);
		Ext.getCmp('tariff_package_id_a').setValue(default_tariff_package_id);
	},

	show : function() {
		addWindow_org.show();
	}
};
