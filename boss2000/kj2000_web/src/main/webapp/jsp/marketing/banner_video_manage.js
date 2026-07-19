var viewSizeObj = Ext.getBody().getViewSize();
var c_width = viewSizeObj.width;
var c_height = viewSizeObj.height;
var voltage_nextPageType = '';
var winwidth = 450;

//表——单独设置最后列：详情及关联设备
var columnRender = function(value, cellmeta, record, rowIndex, columnIndex,
		store) {
	if (record.data.enable_status == 0) {
		abnt = "开启";
	} else {
		abnt = "关闭";
	}
	return '<a href="javascript:void(0)" onclick="status_on_off(\''
			+ record.data.enable_status
			+ '\', \''
			+ record.data.banner_type
			+ '\', \''
			+ record.data.banner_id
			+ '\')">'
			+ abnt
			+ '</a>'
			+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="banner_open(\''
			+ record.data.banner_name + '\', \'' + record.data.enable_status
			+ '\', \'' + record.data.banner_id + '\')">适用范围</a>';
};

var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/bannerVideo_findBannerList.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'banner_id'
	}, {
		name : 'banner_name'
	}, {
		name : 'banner_type'
	}, {
		name : 'enable_status'//使能状态  0:禁止 1:使能
	}, {
		name : 'banner_img'
	}, {
		name : 'banner_url'
	}, {
		name : 'del_flag'
	}, {
		name : 'banner_video'
	}, {
		name : 'banner_title'
	}, {
		name : 'banner_detail'
	}, {
		name : 'username'
	}, {
		name : 'create_time'
	}, {
		name : 'remark'
	}, ])
});

Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
	renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
		if (store.lastOptions.params != null) {
			var pageindex = store.lastOptions.params.start;
			return pageindex + rowIndex + 1;
		} else {
			return rowIndex + 1;
		}

	}
});
var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});

function openVideoSrc(url){
	console.log(url);
	window.open(url);
}

var checkModelForChoice_stat = new Ext.grid.ColumnModel(
		{
			columns : [
					//			selectModelForChoice_org,
					//			selectModelForChoice_stat,
					{
						header : "视频封面",
						dataIndex : "banner_img",
						width : 200,
						renderer : function(value, record, cellmeta, rowIndex,
								columnIndex, store) {
							var banner_img = cellmeta.json.banner_img;
							var banner_video = cellmeta.json.banner_video;
							console.log(banner_video);
							return "<img src='" + banner_img + "'  width='100%' height='80px' onclick='openVideoSrc(\""+banner_video+"\")'/>";
						}
					},
					{
						header : "视频ID",
						width : 80,
						hidden : true,
						dataIndex : 'banner_id'
					},
					{
						header : "视频名称",
						width : 120,
						dataIndex : 'banner_name',
						renderer : function(value, meta, record) {
							meta.attr = 'style="white-space:normal; word-break:break-all;"'; //实现自动换行功能
							return value;
						}
					},{
						header : "视频显示标题",
						width : 120,
						dataIndex : 'banner_title',
						renderer : function(value, meta, record) {
							meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
							return value;
						}
					},
					{
						header : "类型",
						width : 100,
						renderer : function(value){
							if(value===1){
								return "心功仪视频";
							}
							return value;
						},
						dataIndex : 'banner_type'
					},
					{
						header : "状态",
						width : 120,
						renderer : function(value, record, cellmeta, rowIndex,
								columnIndex, store) {
							var enable_status = cellmeta.json.enable_status;
							if (enable_status === 0) {
								return '禁用';
							} else {
								return '可用';
							}
							;
							return value;
						},
						dataIndex : 'enable_status'
					},
					{
						header : "视频资源地址",
						width : 180,
						dataIndex : 'banner_video',
						renderer : function(value, meta, record) {
							meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
							return "<a href=" + value + " target='_blank'>"+ value + "</a>";
						}
					},{
						header : "点击跳转链接",
						width : 180,
						dataIndex : 'banner_url',
						renderer : function(value, meta, record) {
							meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
							return "<a href=" + value + " target='_blank'>"+ value + "</a>";
						}
					},
					{
						header : "描述",
						width : 225,
						dataIndex : 'banner_detail',
						renderer : function(value, meta, record) {
							meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
							return value;
						}
					},
					{
						header : "添加时间",
						width : 180,
						hidden : true,
						dataIndex : 'create_time',
						renderer : function(value, record, cellmeta, rowIndex,
								columnIndex, store) {
							var start_date = cellmeta.json.create_time;
							var validity_time = '';
							if (start_date) {
								validity_time = new Date(start_date.time).format("Y-m-d H:i:s");
							}
							return validity_time;
						}
					},
					{
						header : "创建人",
						width : 138,
						dataIndex : 'username'
					},
					{
						header : "备注",
						width : 138,
						dataIndex : 'remark',
						renderer : function(value, meta, record) {
							meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
							return value;
						}
					}, {
						header : "操作",
						dataIndex : "detail",
						width : 150,
						renderer : columnRender
					} ],
			defaults : {
				align : 'center',
				height : 80
			},

		}

);
var choiceTable_stat = new Ext.grid.GridPanel(
		{
			cm : checkModelForChoice_stat,
			sm : selectModelForChoice_org,
			viewConfig : {
				forceFit : false,
				enableTextSelection : true
			},
			store : choiceStore_stat,
			tbar : [
					new Ext.form.TextField({
						id : "banner_name_s",
						width : 150,
						emptyText : '视频名称/标题',
						listeners : {
							'blur' : function(field) {
								field.setValue(field.getValue().trim());
							}
						},
					}),
					'-',
					//				new Ext.form.ComboBox({
					//					id : 'enable_status_s',
					//					lazyInit :true,
					//					store : new Ext.data.SimpleStore({
					//						fields : [ 'id', 'name' ],
					//						data : [['1','可用'],['0','作废']]
					//					}),
					//					editable : false,
					//					labelWidth : 80,
					//					fieldLabel : '状态',
					//					width : 100,
					//					displayField : "name",
					//					valueField : "id",
					//					mode : "local",
					//					emptyText : "状态",
					//					triggerAction : "all",
					//				}),'-',
					new Ext.form.TextField({
						id : "ne_no_s",
						width : 150,
						emptyText : 'SN精准定位视频',
						listeners : {
							'blur' : function(field) {
								field.setValue(field.getValue().trim());
							}
						},
					}),
					'-',
					{
						text : '查询',
						id : 'searchbtn',
						iconCls : 'searchicon',
						handler : function() {
							voltage_nextPageType = 'search';
							reloadData();
						}
					},
					'-',
					{
						text : '重置',
						iconCls : 'reloadicon',
						handler : function() {
							resetForm();
						}
					},
					'-',
					{
						text : '新增',
						iconCls : 'silk-add',
						handler : function() {
							banner_video_add_win.init('add',null);
							banner_video_add_win.show();
						}
					},
					'-',
					{
						text : '修改',
						iconCls : 'editicon',
						handler : function(item) {
							var selArray = selectModelForChoice_org
									.getSelections();
							if (selArray.length == 1) {
								banner_video_add_win.init('modify',selectModelForChoice_org.getSelected());
								banner_video_add_win.show();
							} else {
								Ext.Msg.alert('警告', '请选择1条规则！');
							}

						}
					},
					'-',
					{
						text : '删除',
						iconCls : 'silk-delete',
						handler : function() {
							var selArray = selectModelForChoice_org.getSelections();
							if (selArray.length == 1) {
								var record = selectModelForChoice_org.getSelections()[0];
								var banner_id = record.get("banner_id");
								Ext.Msg.confirm('确认删除','你确定删除该条记录?',
												function(btn) {
													if (btn == 'yes') {
														Ext.Ajax.request({
																	url : webPath+ 'mgr/bannerVideo_delBannerById.action',
																	params : {
																		'banner_id' : banner_id
																	},
																	success : function(
																			request,
																			action) {
																		var json = Ext.util.JSON.decode(request.responseText);
																		var msg = json.msg;
																		Ext.Msg.alert('提示',msg);
																		reloadData();
																	}
																})
													}
												})

							} else {
								Ext.Msg.alert('警告', '请选择1条！');
							}

						}
					}

					],
			bbar : new Ext.PagingToolbar({
				id : 'ptb',
				pageSize : page_size,
				store : choiceStore_stat,
				displayInfo : true,
				displayMsg : '显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg : "没有记录"
			})
		});

//查询
function reloadData() {
	var banner_name = Ext.getCmp("banner_name_s").getValue();
	choiceStore_stat.baseParams = {
		'banner_name' : banner_name,
		'ne_no' : Ext.getCmp("ne_no_s").getValue(),
		start : 0,
		limit : page_size
	};
	limitQuery('searchbtn', choiceStore_stat);
};

//重置
function resetForm() {
	Ext.getCmp("banner_name_s").setValue();
	Ext.getCmp("ne_no_s").setValue();
}

//适用范围
function banner_open(banner_name, enable_status, banner_id) {
	banner_res_win.init(banner_id, banner_name);
	banner_res_win.show();
}

//状态开关
function status_on_off(enable_status, banner_type, banner_id) {
	var estatus = 0;
	if (enable_status == 1) {
		estatus = 0;
	} else if (enable_status == 0) {
		estatus = 1;
	}
	// 直接控制开关状态
	Ext.Ajax.request({
		url : webPath + 'mgr/bannerVideo_updEnableStatus.action',
		params : {
			'table' : 'banner_video',
			'enable_status' : estatus,
			'id' : banner_id
		},
		success : function(request, action) {
			var json = Ext.util.JSON.decode(request.responseText);
			;
			var msg = json.msg;
			Ext.Msg.alert('提示', msg);
			reloadData();
		},
		failure : function() {
			Ext.Msg.show({
				title : '错误提示',
				msg : '修改时发生错误!',
				buttons : Ext.Msg.OK,
				icon : Ext.Msg.ERROR
			});
		}
	});
}

Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			items : [ choiceTable_stat ]
		} ],
		renderTo : 'banner_video_manage'
	});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	reloadData();
});
