var winwidth = 450; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var org_nextPageType = '';
var flag1 = '';
var column_arr = [];

var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/orgUser_findOrgByPid.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'company_id'
	}, {
		name : 'company_name'
	}, {
		name : 'company_code'
	}, {
		name : 'company_type'
	}, {
		name : 'insurance_company_no'
	}, {
		name : 'p_company_id'
	}, {
		name : 'p_company_name'
	}, {
		name : 'company_address'
	}
	//,{
	//		name : 'company_logo'
	//}
	, {
		name : 'connect_user'
	}, {
		name : 'domain_name'
	}, {
		name : 'is_manage_area'
	}, {
		name : 'create_user'
	}, {
		name : 'create_time'
	}, {
		name : 'remark'
	}, {
		name : 'creatUser'
	}, {
		name : 'default_device_report'
	}, {
		name : 'default_tariff_package_id'
	}, {
		name : 'enterpriseBrain_status'
	} ])
});

/*
 *区域授权 
 */

var area_root = new Ext.tree.AsyncTreeNode({
	id : "root",
	text : "全国",
	expanded : true
});

var tree_area_loader = new Ext.tree.TreeLoader({
	url : webPath + 'plat/area_loadAreasTreeWithoutRegionWithCheck.action'
});
tree_area_loader.on("beforeload", function(loader, node) {
	var record = choiceTable_org.getSelectionModel().getSelected();
	var company_id = record.data.company_id;
	tree_area_loader.baseParams.company_id = company_id;
});

function checkChange(node, checked) {
	if (!node) {
		return;
	}
	var parentNode = node.parentNode;
	if (parentNode !== null) {
		parentCheck(parentNode, checked);
	}
	node.expand();
	node.attributes.checked = checked;
	node.eachChild(function(child) {
		child.ui.toggleCheck(checked);
		child.attributes.checked = checked;
		child.fireEvent('checkchange', child, checked);
	});
}
function childCheck(node, checked) {
	var a = node.attributes;
	if (!a.leaf) {
		var cs = node.childNodes;
		var csui;
		for ( var i = 0; i < cs.length; i++) {
			csui = cs[i].getUI();
			csui.checkbox.checked = checked;
			this.childCheck(cs[i], checked);
		}
	}
};

//private 
function parentCheck(node, checked) {
	var checkbox = node.getUI().checkbox;
	if (typeof checkbox == 'undefined')
		return;
	var state = this.childHasChecked(node, checked);

	//if(!(checked ^ checkbox.checked))return;  
	//if(!checked && childhaschecked) return; 
	if (state == 0)//全否 
	{
		checkbox.checked = false;
		checkbox.indeterminate = false;
	} else if (state == 1) //半选中 
	{
		checkbox.checked = true;
		checkbox.indeterminate = true;
	} else {
		checkbox.checked = true;
		checkbox.indeterminate = false;
	}
	// checkbox.checked = checked;  
	node.attributes.checked = checkbox.checked;
	node.getOwnerTree().fireEvent('check', node, checked);

	var parentNode = node.parentNode;
	if (parentNode !== null) {
		this.parentCheck(parentNode, checked);
	}
};

// 检查是否存在被勾选的 并且状态不为灰化的 
function childHasChecked(node, checked) {
	var childNodes = node.childNodes;
	var retValue = 0;
	if (childNodes || childNodes.length > 0) {
		for ( var i = 0; i < childNodes.length; i++) {
			var checkbox = childNodes[i].getUI().checkbox;
			// 本身是全选中状态  即 checked=true,  indeterminate=false  , 并且此次进来取消选中状态(参数checked=false) 则只需要找出子节点是否存在被选中如果存在某个子节点为半选中状态，则为半选中，否则不选中 
			if (!checked) {
				if (checkbox.checked) //存在选中 则直接退出 
				{
					return 1;//半选中状态 
				}
			} else {
				retValue = 2;
				if (!checkbox.checked
						|| (checkbox.checked && checkbox.indeterminate)) {
					return 1;
				}
			}

		}
	}
	return retValue;
};
//区域组织树
var area_vendor_tree = new Ext.tree.TreePanel({
	root : area_root,
	id : 'area_vendor_tree',
	loader : tree_area_loader,
	region : 'center',
	split : true,
	frame : true,
	collapsible : false,
	border : true,//表框  
	autoScroll : true,//自动滚动条  
	animate : true,//动画效果  
	rootVisible : true, //根节点是否可见  
	listeners : {
		checkchange : checkChange
	}
});

//================树开始====================
var root_org = new Ext.tree.AsyncTreeNode({
	id : "root",
	text : "北京康加科技",
	expanded : true
});

var loader_org = new Ext.tree.TreeLoader({
	url : webPath + 'mgr/orgUser_loadOrgAndNeTree.action'
});
loader_org.on("beforeload", function(loader, node) {
	loader.baseParams.companyId = node.id;
});
loader_org.on("load", function(loader, node, response) {
	expandPath3(node, treepanel_org);
});
var treepanel_org = new Ext.tree.TreePanel({
	root : root_org,
	loader : loader_org,
	height : c_height,
	collapsible : false,
	border : true,//表框  
	autoScroll : true,//自动滚动条  
	animate : true,//动画效果  
	rootVisible : false, //根节点是否可见  
	tbar : [ {
		iconCls : 'icon-expand-all',
		tooltip : '展开',
		handler : function() {
			treepanel_org.expandAll();
		},
		scope : this
	}, '-', {
		iconCls : 'icon-collapse-all',
		tooltip : '收缩',
		handler : function() {
			treepanel_org.collapseAll();
		},
		scope : this
	}, {
		icon : webPath + 'img/extjs/default/grid/refresh.gif',
		tooltip : '刷新',
		handler : function() {
			//重置
			Ext.getCmp("monite_search_company").setValue("");
			searchCompany(treepanel_org);
		}
	}, new Ext.form.TextField({
		width : 160,
		id : 'monite_search_company',
		emptyText : '快速检索组织/客户编码',
		enableKeyEvents : true,
		listeners : {
			render : function(f) {
				this.filter = new QM.ux.TreeFilter(treepanel_org, {
					clearAction : 'expand',
					ignoreFolder : false
				});
			},
			keyup : {//添加键盘点击监听

				fn : function(t, e) {
					if (e.getKey() == 13) {
						searchCompany(treepanel_org);
					}
				}
			}
		}
	}), '-', {
		icon : webPath + 'img/icon/search_icon.jpg',
		tooltip : '搜索',
		handler : function() {
			searchCompany(treepanel_org);
		}
	} ]
});
treepanel_org.addListener('click', function(node, e) {
	orgname_org = node.text;
	orgid_org = node.id;
	org_nextPageType = 'treesearch';
	reloadData();
	resetForm();
});
treepanel_org.addListener('beforeclick', function(node, e) {
	if (!limitQueryFlag) {
		Ext.Msg.alert("提示", "数据加载中,请稍后再试");
		return false;
	}

});
///==============树结束================

var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true,
	listeners : {
		'rowselect' : function(sm, rowIndex, record) {

			var area_auth_button = Ext.getCmp("area_auth");
			if (area_auth_button) {
				var selObj = record.data;
				if (!selObj) {

					area_auth_button.hide();
				} else {

					var isMgArea = selObj.is_manage_area;
					if (isMgArea) {
						if ("1" == isMgArea) {
							area_auth_button.show();
						} else {
							area_auth_button.hide();
						}
					} else {
						area_auth_button.hide();
					}
				}
			}
		},
		'selectionchange' : function(sm) {
			var area_auth_button = Ext.getCmp("area_auth");
			if (area_auth_button) {
				if (!sm) {
					area_auth_button.hide();
				} else {
					var lastActive = sm.lastActive;
					if (lastActive == 'false') {
						area_auth_button.hide();
					}
				}

			}
		}
	}
});
//二维码
var columnRender = function(value, cellmeta, record, rowIndex, columnIndex,
		store) {
	if (record.data.insurance_company_no) {
		return '<a href="javascript:void(0)" onclick="showQRcode(\''
				+ record.data.insurance_company_no + '\')">查看二维码</a>';
	}
	return '--';
};
var c_column_arr = [
		selectModelForChoice_org,
		{
			header : "组织id",
			width : 80,
			hidden : true,
			dataIndex : 'company_id'
		},
		{
			header : "组织名称",
			width : 180,
			dataIndex : 'company_name'
		},
		{
			header : "组织类型",
			width : 80,
			renderer : company_type_renderer,
			dataIndex : 'company_type'
		},
		{
			header : "机构邀请码",
			width : 100,
			dataIndex : 'insurance_company_no'
		},
		{
			header : "查看二维码",
			dataIndex : "detail",
			width : 120,
			renderer : columnRender
		},
		{
			header : "所属组织id",
			hidden : true,
			width : 80,
			dataIndex : 'p_company_id'
		},
		{
			header : "默认套餐",
			width : 80,
			renderer : tariff_package_render,
			dataIndex : 'default_tariff_package_id'
		},
		{
			header : "默认报告版本",
			width : 120,
			renderer : function(value) {
				var index = _device_report_store.find('reportverId', value, 0,
						true, true);
				if (index > -1) {
					var rec = _device_report_store.getAt(index).get(
							'reportName');
					return rec;
				}
				return value;
			},
			dataIndex : 'default_device_report'
		},
		{
			header : "所属组织名称",
			width : 160,
			dataIndex : 'p_company_name'
		},
		{
			header : "公司地址",
			width : 160,
			dataIndex : 'company_address'
		}
		//	, {
		//		header : "公司logo",
		//		width : 80,
		//		dataIndex : 'company_logo'
		//	}
		,
		{
			header : "联系人",
			width : 120,
			dataIndex : 'connect_user'
		},
		{
			header : "域名",
			width : 120,
			hidden : true,
			dataIndex : 'domain_name'
		},
		{
			header : "区域组织",
			width : 80,
			dataIndex : 'is_manage_area',
			renderer : function(value) {
				if (value == '1') {
					return "是";
				} else {
					return "否";
				}
			}
		},
		{
			header : "企业大脑状态",
			width : 100,
			hidden : true,
			dataIndex : 'enterpriseBrain_status',
			renderer : function(value, cellmeta, record, rowIndex, columnIndex,
					store) {
				if (record.json.is_auto_create_cc == 1
						&& record.json.is_customer_statis == 1) {
					return 1;
				}
				return 0;
			}
		},
		{
			header : "企业大脑开关",
			width : 100,
			hidden : true,
			dataIndex : 'enterpriseBrain_status_name',
			renderer : function(value, cellmeta, record, rowIndex, columnIndex,
					store) {
				if (record.json.is_auto_create_cc != 1
						&& record.json.is_customer_statis != 1) {
					return '关闭';
				}
				return '开启';
			}
		}, {
			header : "创建者",
			width : 80,
			dataIndex : 'creatUser'
		}, {
			header : "创建时间",
			width : 130,
			dataIndex : 'create_time'
		}, {
			header : "备注",
			width : 80,
			dataIndex : 'remark'
		} ];

var c_company_code = {
	header : "客户编码",
	width : 80,
	regex : length7_int_reg,
	regexText : "请输入正确的客户编码",
	dataIndex : 'company_code'
};

function addColumn(arr, column, index) {
	if (_globleIsKJUser && _globleIsKJUser == 'true') {
		arr.splice(index, 0, column);
	}
	return arr;
}
var checkModelForChoice_org = new Ext.grid.ColumnModel(addColumn(c_column_arr,c_company_code, 4));
var area_auth_btn = new Ext.Button(
		{
			text : '区域授权',
			type : 'button',
			iconCls : 'silk-add',
			hidden : true,
			id : 'area_auth',
			handler : function(item) {
				var record = choiceTable_org.getSelectionModel().getSelected();
				var isMsgArea = record.data.is_manage_area;
				if (isMsgArea == '0') {
					Ext.Msg.alert('警告', '此组织非区域组织！');
					return;
				}
				var cid = record.data.company_id;
				var firstChildNode = treepanel_org.getRootNode().firstChild;
				if (firstChildNode) {
					if (cid == firstChildNode.id) {
						Ext.Msg.alert('警告', '无法修改自身区域授权！');
						return;
					}

				}

				areaAuth_win.setTitle('区域授权：' + record.data.company_name);
				//			tree_area_loader.load();

				//			area_vendor_tree.getRootNode().reload();//
				areaAuth_win.show();
				if (area_vendor_tree) {
					area_vendor_tree.getLoader().baseParams.company_id = record.data.company_id;
					area_vendor_tree.getRootNode().reload();
				}

			}
		});
var tbar_btn_org = new Ext.Toolbar(
		{
			items : [
					'-',
					{
						text : '添加',
						type : 'button',
						iconCls : 'silk-add',
						id : 'add_org',
						handler : function(item) {
							console.log(orgid_org);
							if (orgid_org == '') {
								Ext.Msg.alert('警告', '请选择一个组织！');
								return;
							} else if (orgid_org == 0) {
								Ext.Msg.alert('警告', '不可在此添加组织！');
								return;
							} else {
								Ext.Ajax.request({
									url : webPath+ 'mgr/orgUser_defaultCompany.action',
									params : {
										'company_id' : orgid_org
									},
									success : function(request, options) {
										var default_tariff_package_id = 2;
										var default_device_report = 5;
										var json = Ext.util.JSON.decode(request.responseText);
										if (json != null) {
											if (json.default_tariff_package_id != null) {
												default_tariff_package_id = json.default_tariff_package_id;
											}
											if (json.default_device_report != null) {
												default_device_report = json.default_device_report;
											}
										}
										org_add_win.init(orgid_org,orgname_org,default_device_report,default_tariff_package_id);
										org_add_win.show();
									}
								});
							}

						}
					},
					'-',
					{
						text : '修改',
						type : 'button',
						iconCls : 'editicon',
						id : 'edit_edit',
						handler : function(item) {

							var selArray = selectModelForChoice_org.getSelections();
							if (selArray.length == 1) {
								var record = selectModelForChoice_org.getSelections()[0];
								if (record.get("company_id") < 6) {
									Ext.Msg.alert('警告', '不可修改此组织！');
									return;
								}
								org_edit_win.init(record);
								org_edit_win.show();
							} else {
								Ext.Msg.alert('警告', '请选择1条数据！');
							}
						}
					},
					'-',
					{
						buttonAlign : 'right',
						text : '删除',
						iconCls : 'silk-delete',
						id : 'del_org',
						handler : function() {
							var selArray = selectModelForChoice_org
									.getSelections();
							if (selArray.length == 1) {
								var record = selectModelForChoice_org
										.getSelections()[0];
								if (record.get("company_id") < 10) {
									Ext.Msg.alert('警告', '不可删除此组织！');
									return;
								}
								if (record.get("p_company_id") < 10) {
									Ext.Msg.alert('警告', '不可删除此组织！');
									return;
								}
								var record = choiceTable_org.getSelectionModel().getSelected();
								Ext.Msg.confirm(
												'确认删除',
												'你确定删除该条记录?',
												function(btn) {
													if (btn == 'yes') {
														Ext.Ajax
																.request({
																	url : webPath
																			+ 'mgr/orgUser_deleteOrgInfo.action',
																	params : {
																		'company_id' : record.data.company_id
																	},
																	success : function(
																			request,
																			options) {
																		var json = Ext.util.JSON
																				.decode(request.responseText);
																		if (json.failure == true) {
																			Ext.Msg
																					.alert(
																							"失败",
																							json.msg);
																		}
																		if (json.success == true) {
																			choiceTable_org
																					.getStore()
																					.remove(
																							record);
																			var node = treepanel_org
																					.getNodeById(record.data.company_id);
																			node.parentNode
																					.removeChild(node);
																			//treepanel_org.getRootNode().reload();
																			//treepanel_org.getRootNode().expand(true);
																			//root_org.root.reload();
																			Ext.Msg
																					.alert(
																							"成功",
																							json.msg);
																		} else {
																			Ext.Msg
																					.alert(
																							"失败",
																							json.msg);
																		}
																	},
																	failure : function() {
																		Ext.Msg
																				.show({
																					title : '错误提示',
																					msg : '删除时发生错误!',
																					buttons : Ext.Msg.OK,
																					icon : Ext.Msg.ERROR
																				});
																	}
																});
													}
												});
							} else {
								Ext.Msg.alert('警告', '请选择1条数据！');
							}
						}
					},
					'-',
					{
						text : '添加企业',
						type : 'button',
						iconCls : 'silk-add',
						id : 'add_company',
						handler : function(item) {
							if (orgname_org == '') {
								Ext.Msg.alert('警告', '请选择一个组织！');
								return;
							} else if (orgid_org == 0) {
								Ext.Msg.alert('警告', '不可在此添加组织！');
								return;
							} else {
								aform_company.form.reset();
								Ext.getCmp('company_p_companyid').setValue(
										orgid_org);
								Ext.getCmp('company_p_companyname').setValue(
										orgname_org);
								addWindow_company.show();
								Ext.getCmp('company_p_companyname').disabled = true;
							}

						}
					},
					'-',
					area_auth_btn,
					{
						text : '企业大脑',
						type : 'button',
						iconCls : 'silk-add',
						id : 'enterpriseBrain_btn',
						handler : function(item) {
							var selArray = selectModelForChoice_org
									.getSelections();
							if (selArray.length == 1) {
								var record = selectModelForChoice_org
										.getSelections()[0];
								ebWindow_org.show();
								Ext.getCmp("eb-form-org").getForm().loadRecord(
										selectModelForChoice_org.getSelected());
								if (record.json.is_customer_statis == 1
										&& record.json.is_auto_create_cc == 1) {
									Ext.getCmp('enterpriseBrain_status_group').items
											.get(0).el.dom.click();
								} else {
									Ext.getCmp('enterpriseBrain_status_group').items
											.get(1).el.dom.click();
								}
							} else {
								Ext.Msg.alert('警告', '请选择1条数据！');
							}
						}
					} ]
		});
var choiceTable_org = new Ext.grid.GridPanel({
	height : c_height,
	autoScroll : true,//自动滚动条  
	sm : selectModelForChoice_org,
	cm : checkModelForChoice_org,
	viewConfig : {
		forceFit : true
	},
	store : choiceStore_org,
	tbar : [
	//				new Ext.form.Label({
	//					text : '组织名称 :'
	//				}),
	new Ext.form.TextField({
		id : "org_name_s",
		width : 115,
		emptyText : '组织名称'
	}),
	//				 new Ext.form.Label({
	//						text : '所属组织名称 :'
	//					}),
	new Ext.form.TextField({
		id : "p_org_name_s",
		width : 115,
		emptyText : '所属组织名称'
	}),
	//				new Ext.form.Label({
	//					text : '联系人 :'
	//				}),
	new Ext.form.TextField({
		id : "org_connect_user_s",
		width : 115,
		emptyText : '组织联系人'
	}), {
		text : '查询',
		id : 'searchbtn',
		iconCls : 'silk-add',
		handler : function() {
			org_nextPageType = 'search';
			reloadData();
		}
	}, {
		text : '重置',
		iconCls : 'silk-add',
		handler : function() {
			resetForm();
		}
	} ],
	listeners : {
		'render' : function() {
			tbar_btn_org.render(this.tbar);
		}
	},
	bbar : new Ext.PagingToolbar({
		id : 'ptb',
		pageSize : page_size,
		store : choiceStore_org,
		displayInfo : true,
		displayMsg : '显示第 {0} 条到 {1} 条记录，一共 {2} 条',
		emptyMsg : "没有记录"
	})
});
function reloadData() {
	choiceStore_org.baseParams = {
		'nextPageType' : org_nextPageType,
		'companyId' : orgid_org,
		'company_name' : Ext.getCmp("org_name_s").getValue(),
		'p_company_name' : Ext.getCmp("p_org_name_s").getValue(),
		'connect_user' : Ext.getCmp("org_connect_user_s").getValue(),
		start : 0,
		limit : page_size
	};
	limitQuery('searchbtn', choiceStore_org);
}

function resetForm() {
	Ext.getCmp("org_name_s").setValue();
	Ext.getCmp("p_org_name_s").setValue();
	Ext.getCmp("org_connect_user_s").setValue();
}

function refresh() {
	reloadData();
	resetForm();
}

function refreshCompany() {
	//	treepanel_org.getRootNode().reload();
	//	reloadData();
	//	resetForm();
}

Ext.onReady(function() {
	var viewSizeObj = Ext.getBody().getViewSize();
	c_width = viewSizeObj.width;
	c_height = viewSizeObj.height;
	Ext.QuickTips.init();
	var userMgrPanel_org = new Ext.Panel({
		renderTo : 'managerOrg_div',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ {
			region : 'west',
			id : 'west_panel',
			width : 300,
			collapsible : true,
			layout : 'fit',
			split : true,
			items : [ treepanel_org ]
		}, {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [ choiceTable_org ]
		} ]
	});
	//设置按钮隐现状态
	initButton();
	checkResource();
});

var areaAuth_win = new Ext.Window(
		{
			title : '区域授权',
			modal : true,
			closeAction : 'hide',
			autoScroll : true,
			height : 500,
			layout : 'border',
			width : 400,
			autoShow : true,
			items : [ area_vendor_tree ],
			buttons : [
					{
						text : '授权',
						id : 'area_auth_save',
						handler : function() {
							//获取所有被选中的节点
							var nodeArr = area_vendor_tree.getChecked();
							var areaIds = '';
							var nodeLen = nodeArr.length;
							for ( var j = 0; j < nodeLen; j++) {
								var node = nodeArr[j];
								var checked = node.attributes.checked;
								var indeterminate = node.getUI().checkbox.indeterminate;
								if (checked && !indeterminate) {//去除半选中状态节点
									areaIds = areaIds + ',' + node.id;
								}
							}
							;
							var record = choiceTable_org.getSelectionModel()
									.getSelected();
							var company_id = record.data.company_id;
							if (!company_id) {
								alert("请先选择区域组织");
								return;
							}
							Ext.Msg
									.confirm(
											'确认授权',
											'确认授权选中区域?',
											function(btn) {
												if (btn == 'yes') {
													Ext.Ajax
															.request({
																url : webPath
																		+ 'plat/area_updateCompanyArea.action',
																params : {
																	'areaIds' : areaIds,
																	'company_id' : company_id
																},
																success : function(
																		request,
																		options) {
																	var json = Ext.util.JSON
																			.decode(request.responseText);
																	if (json.failure == true) {
																		Ext.Msg
																				.alert(
																						"失败",
																						json.msg);
																	}
																	if (json.success == true) {
																		Ext.Msg
																				.alert(
																						"成功",
																						json.msg);
																	} else {
																		Ext.Msg
																				.alert(
																						"失败",
																						json.msg);
																	}
																},
																failure : function() {
																	Ext.Msg
																			.show({
																				title : '错误提示',
																				msg : '授权时发生错误!',
																				buttons : Ext.Msg.OK,
																				icon : Ext.Msg.ERROR
																			});
																}
															});
												}
											});
						}
					}, {
						text : '重置',
						handler : function() {
							var nodes = area_vendor_tree.getChecked();
							if (nodes && nodes.length) {
								for ( var i = 0; i < nodes.length; i++) {
									//设置UI状态为未选中状态
									nodes[i].getUI().toggleCheck(false);
									//设置节点属性为未选中状态
									nodes[i].attributes.checked = false;
								}
							}
						}
					}, {
						text : '关闭',
						handler : function() {
							areaAuth_win.hide();
						}
					} ]
		});

/*
 * 新增企业
 * */
var aform_company = new Ext.FormPanel({
	id : 'add-form-company',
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
	items : [ {
		fieldLabel : '企业名称*',
		id : 'company_companyname',
		name : 'company_name',
		allowBlank : false,
		regex : /^(?!(\d+)$)[\u4e00-\u9fffa-zA-Z\d\-_]+$/,
		regexText : "不能为纯数字",
		blankText : '名称不许为空',
		listeners : {
			blur : function(obj) {//校验
			}
		}
	}, {
		fieldLabel : '企业编码*',
		id : 'q_company_code',
		name : 'company_companycode',
		regex : length7_int_reg,
		regexText : "请输入7位数字"
	}, {
		fieldLabel : '所属组织名称id',
		id : 'company_p_companyid',
		name : 'p_company_id',
		hideLabel : true,
		hidden : true
	}, {
		fieldLabel : '所属组织名称',
		id : 'company_p_companyname',
		name : 'p_company_name',
		allowBlank : false,
		enableKeyEvents : true,
		maxLength : 90,
		disabled : true
	}, {
		id : 'company_companyaddress',
		fieldLabel : '公司地址',
		name : 'company_address',
		maxLength : 50
	},
	//						{  
	//			                 id : 'upload',  
	//			                 name : 'upload',  
	//			                 inputType : "file",  
	//			                 fieldLabel : '公司logo',  
	//			                 xtype : 'textfield',  
	//			                 anchor : '80%'  
	//			             },
	{
		id : 'company_domain',
		fieldLabel : '域名',
		name : 'domain_name',
		maxLength : 50
	}, {
		id : 'company_connectuser',
		fieldLabel : '联系人',
		name : 'connect_user',
		maxLength : 50
	}, {
		id : 'company_remark',
		fieldLabel : '备注',
		name : 'remark',
		maxLength : 50
	} ]
});

var addWindow_company = new Ext.Window({
	title : '新增企业',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'company_save',
		handler : function() {
			// 表单验证通过
			if (aform_company.form.isValid()) {
				// 提交form
				aform_company.form.submit({
					waitTitle : '提示',
					waitMsg : '正在提交数据，请稍候...',
					method : 'POST',
					url : webPath + 'mgr/orgUser_addCompanyInfo.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							//	Ext.getCmp('ptb').doRefresh();
							addWindow_company.hide();
							Ext.Msg.alert('提示', "请尽快到【组织账号】为此企业添加登陆账号!");
							var node = treepanel_org.getNodeById("root");
							node.reload();
							aform_company.form.reset();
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
			aform_company.form.reset();
		}
	}, {
		text : '取消',
		handler : function() {
			addWindow_company.hide();
		}
	} ]
});

addWindow_company.add(aform_company);


//############################企业大脑##############################//

var detail_info = new Ext.Panel(
		{
			border : false,
			frame : true,
			baseCls : 'my-panel-no-border',
			autowidth : 'true',
			autoHeight : 'true',
			style : 'font-size:13px',
			bodyStyle : 'padding: 20px 15px 0;',//background:#E6E6E6
			html : '<h2><b><font color="red">说明:</font></b></h2>'
					+ '<span><font color="red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;1、开关开启前的历史数据不计入统计。</font></span></br>'
					+ '<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;2、开启后，系统每日凌晨自动统计前一天的数据，当日数据在第二日凌晨进行统计</span></br>'
					+ '</br>'
		});

var ebModiform_org = new Ext.FormPanel({
	id : 'eb-form-org',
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
	items : [ {
		fieldLabel : '所属名称id',
		id : 'm_eb_companyid',
		name : 'company_id',
		hideLabel : true,
		hidden : true
	}, new Ext.form.RadioGroup({
		fieldLabel : '企业大脑',
		id : 'enterpriseBrain_status_group',
		name : 'enterpriseBrain_status',
		width : 'auto',
		items : [ {
			boxLabel : '开启',
			name : 'enterpriseBrain_status',
			inputValue : '1'
		//							checked:true
		}, {
			boxLabel : '关闭',
			name : 'enterpriseBrain_status',
			inputValue : '0'
		} ],
		listeners : {
			change : function(rg, cr) {
				if (!cr) {
					return;
				}

			},
			afterrender : function(c) {

			}
		}
	}) ]

});

var ebWindow_org = new Ext.Window(
		{
			title : '企业大脑配置信息',
			modal : true,
			closeAction : 'hide',
			autoScroll : true,
			height : 'auto',
			width : winwidth,
			autoShow : true,
			buttons : [
					{
						text : '保存',
						id : 'eb_save',
						handler : function() {
							// 表单验证通过
							if (ebModiform_org.form.isValid()) {
								// 提交form
								ebModiform_org.form
										.submit({
											waitTitle : '提示',
											waitMsg : '正在提交数据，请稍候...',
											method : 'POST',
											url : webPath
													+ 'mgr/enterpriseBrain_updateEbStatus.action',
											success : function(form, action) {
												var flag = action.result.msg;
												Ext.Msg
														.alert(
																'提示',
																flag,
																function() {
																	ebWindow_org
																			.hide();
																	var node = treepanel_org
																			.getNodeById(orgid_org);
																	node
																			.reload();
																	ebModiform_org.form
																			.reset();
																	choiceStore_org
																			.reload();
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
							ebModiform_org.form.reset();
							ebWindow_org.hide();
						}
					} ]
		});
ebWindow_org.add(ebModiform_org);
ebWindow_org.add(detail_info);

//########################################################################################//

//按钮权限
function initButton() {
	var add_org = Ext.getCmp("add_org");
	var edit_edit = Ext.getCmp("edit_edit");
	var del_org = Ext.getCmp("del_org");
	var add_company = Ext.getCmp("add_company");
	var eb_save = Ext.getCmp("enterpriseBrain_btn");
	if (add_org) {
		add_org.hide();
	}
	;
	if (edit_edit) {
		edit_edit.hide();
	}
	;
	if (del_org) {
		del_org.hide();
	}
	;
	if (add_company) {
		add_company.hide();
	}
	;
	if (eb_save) {
		eb_save.hide();
	}
	;
}

//二维码 口令方法
var showQRcode = function(QRcode) {
	if (QRcode != null && QRcode != '') {
		window.open(webPath + "jsp/promotion_spread/password_code.jsp?text="
				+ QRcode);
	} else {
		Ext.Msg.alert("提示", "机构邀请码为空");
	}
};

//检测所具有权限
function checkResource() {
	Ext.Ajax
			.request({
				url : webPath
						+ 'plat/platResource_findResourceSys.action?resourcePUrl=management_org.jsp',
				success : function(response, options) {
					var btnresponseArray = Ext.util.JSON
							.decode(response.responseText);
					var btnjsondata = btnresponseArray.data;
					var btnlength = btnjsondata.length;
					if (btnlength > 0) {
						for ( var j = 0; j < btnlength; j++) {
							var btn = btnjsondata[j];
							var btnUrl = btn.resourceurl;
							if (!btnUrl) {
								continue;
							}
							;
							var btn_ext = Ext.getCmp(btnUrl);
							if (btn_ext) {
								if (btn_ext) {
									btn_ext.show();
								} else {
									btn_ext.hide();
								}
							}
						}
					}
				}
			});
}