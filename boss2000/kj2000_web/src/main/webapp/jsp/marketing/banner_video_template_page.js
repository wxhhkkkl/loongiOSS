var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 



var _template_id = Request['template_id'];
console.log('Request',Request);
console.log('template_id',_template_id);
//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	if(record.data.enable_status == 0){
		abnt = "开启";
	}else{
		abnt = "关闭";
	}
	return	'<a href="javascript:void(0)" onclick="status_on_off(\'' 
				+ record.data.enable_status + '\', \'' 
				+ record.data.res_type + '\', \''
				+ record.data.template_page_id + '\')">'+abnt+'</a>';
};


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/bannerVideo_findBannerTemplatePage.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'template_page_id'
			}, 
			{
				name : 'template_id'
			}, 
			{
				name : 'template_name'
			}, 
			{
				name : 'banner_floor'
			}, 
			{
				name : 'banner_index'
			}, 
			{
				name : 'banner_id'
			}, 
			{
				name : 'banner_img'
			}, 
			{
				name : 'banner_name'
			}, 
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			}, 
			{
				name : 'template_status'//使能状态  0:禁止 1:使能
			}, {
				name : 'create_time'
			}, {
				name : 'realName'	
			},{
				name : 'remark'	
			},
		])
	});

	Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
		renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
			if(store.lastOptions.params!=null){
				var pageindex=store.lastOptions.params.start;  
				return pageindex + rowIndex + 1;  
			} else {  
				 return rowIndex + 1;  
			}  

		}
	});
	function openVideoSrc(url){
		window.open(url);
	}
	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : true
	});
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
						 {
			          		header : "模板名称",
			          		width : 120,
			          		dataIndex : 'template_name',
			          	},{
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
						},{
			          		header : "视频名称",
			          		width : 120,
			          		dataIndex : 'banner_name',
			          		renderer : function(value, record, cellmeta, rowIndex,
									columnIndex, store) {
								var banner_name = cellmeta.json.banner_name;
								var banner_video = cellmeta.json.banner_video;
//								cellmeta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return "<a href=" + banner_video + " target='_blank'>"+ banner_name + "</a>";
							}
			          	}, {
			          		header : "主键",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'template_res_id'
			          	}, {
			          		header : "template_id",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'template_id'
			          	}, {
			          		header : "banner_id",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'banner_id'
			          	}, {
			          		header : "所属模板",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'template_name',
			          		renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal; word-break:break-all;"'; //实现自动换行功能
								return value;
							}
			          	}, 
			          	
			          	{
			          		header : "楼层",
			          		width : 70,
			          		dataIndex : 'banner_floor'
			          	}, 
			          	{
			          		header : "视频索引位",
			          		width : 90,
			          		dataIndex : 'banner_index'
			          	}, 
			         
			          	{
			          		header : "投放状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.enable_status;
			          			if(enable_status == 0){
			          				return '禁用';
			          			}else{
			          				return '可用';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'enable_status',
			          	},
			          	{
			          		header : "模板状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.template_status;
			          			if(enable_status == 0){
			          				return '不可用';
			          			}else{
			          				return '可用';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'template_status',
			          	},{
			          		header : "创建时间",
			          		width : 180,
			          		dataIndex : 'create_time',
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var create_time = cellmeta.json.create_time;
			        			var validity_time = '';
			        			if(create_time){
			        				validity_time = new Date(create_time.time).format("Y-m-d H:i:s")+"</br>";
			        			}
			        			return validity_time;
			          		}
			          	},
			          	{
			          		header : "创建人",
			          		width : 138,
			          		dataIndex : 'realName'
			          	},{
			          		header : "备注",
			          		width : 138,
			          		dataIndex : 'remark',
			          		renderer:function(value, meta, record) {
			          				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
				          	       return value;
				          	    }
			          	},
			          	{
			          		header: "操作",
			          		dataIndex:"detail",
			          		width:150,
			          		renderer:columnRender
			          	}
		    		],
		defaults:{ 
			align:'center',
			height:80
			},
		
	}
			
			);
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm:selectModelForChoice_org,
				viewConfig : {
					forceFit : false,
					enableTextSelection:true
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.TextField({
					 id : "template_name_s",
					 width : 150,
					 emptyText : '模板名称',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',new Ext.form.TextField({
					 id : "banner_name_s",
					 width : 150,
					 emptyText : '视频名称',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',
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
					 hidden:true,
					 width : 150,
					 emptyText : 'SN精准定位',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),
				{
					text : '查询',
					id:'searchbtn',
					iconCls :'searchicon',
					handler : function() {
						voltage_nextPageType = 'search';
						reloadData();
					}
				},'-',
				{
					text : '重置',
					iconCls :'reloadicon',
					handler : function() {
						resetForm();
					}
				},'-',{
							text : '新增',
							iconCls :'silk-add',
							handler : function() {
								banner_video_template_page_add_win.init();
								banner_video_template_page_add_win.show();
							}
						},
						'-',{
							text : '修改',
							iconCls :'editicon',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									banner_video_template_page_edit_win.init(selectModelForChoice_org.getSelected());
									banner_video_template_page_edit_win.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
                                reloadData();
								
							}
						},
						'-',{
							text : '删除',
							iconCls :'silk-delete',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var template_page_id = record.get("template_page_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
	                                    if (btn == 'yes') {
	                                        Ext.Ajax.request({
	                                            url: webPath + 'mgr/bannerVideo_delBannerTemplatePageById.action',
	                                            params: {'template_page_id': template_page_id},
	                                            success: function (request, action) {
	                                                var json = Ext.util.JSON.decode(request.responseText);
	                                                var msg = json.msg;
	                                                Ext.Msg.alert('提示', msg);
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
//						,'-',{
//							text : '导出',
//							type : 'button',
//							iconCls :'exporticon',
//							id : 'export_button',
//							handler : function(item) {
//								var count=choiceTable_stat.getStore().getCount();
//								if(count<1){
//									Ext.Msg.alert('提示', '无数据');
//									return;
//								}
//								var param = choiceStore_stat.baseParams;
//								var url =  webPath + 'mgr/banner_findBannerListDC.action?';
//								for(name in param){
//									url = url+'&'+name+"="+encodeURIComponent(param[name]);
//								}
//								window.location.href =url;
//							}
//						}
						],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	
	//查询
	function reloadData(){
		var template_name = Ext.getCmp("template_name_s").getValue();
//		var enable_status = Ext.getCmp("enable_status_s").getValue();
//		console.log(Ext.getCmp("ne_no_s").getValue());
		choiceStore_stat.baseParams={
				'template_name' : template_name,
				'template_id':_template_id,
//				'enable_status' : enable_status,
				'ne_no':Ext.getCmp("ne_no_s").getValue(),
				'banner_name':Ext.getCmp('banner_name_s').getValue(),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat);
      };
	
    //重置
  	function resetForm(){
  		if(pd===1){
			pd=0;
			_template_id=null;
		}
  		Ext.getCmp("template_name_s").setValue();
//  		Ext.getCmp("enable_status_s").setValue();
  	}

	
	//状态开关
	function status_on_off(enable_status,banner_type,id){
		var estatus=0;
		if(enable_status == 1){
			estatus = 0;
		}else{
			estatus = 1;
		}
		// 直接控制开关状态
		  Ext.Ajax.request({
              url: webPath + 'mgr/bannerVideo_updTemplateVideoEnableStatus.action',
              params: {
					'enable_status':estatus,
					'template_page_id':id
              },
              success: function (request,action) {
                  var json = Ext.util.JSON.decode(request.responseText);;
                  var msg = json.msg;
                  Ext.Msg.alert('提示',msg);
                  reloadData();
              },
              failure: function () {
                  Ext.Msg.show({
                      title: '错误提示',
                      msg: '修改时发生错误!',
                      buttons: Ext.Msg.OK,
                      icon: Ext.Msg.ERROR
                  });
              }
          });
	}

	
	//左侧树——框架
	var right_sheet = new Ext.TabPanel({
		id:'right_sheet',
		width : 300,
		activeTab : 0,
		border:false,
		activeItem: 'template_list' ,
		items :  [{
			title : '列表',
			layout : 'fit',
			items : [choiceTable_stat],
			hidden: true,
			id : 'template_list'
		
		}],
		listeners : {
			'tabchange' : function(tabPanel, newCard, oldCard) {
				if (newCard.id == 'template_list') {
					right_sheet.hideTabStripItem(oldCard);
				}
				right_sheet.doLayout();
			},
		}
	});
	right_sheet.items.items[0].show();
	
Ext.onReady(function() {
	zd(_template_id);
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [right_sheet]
			} ],
			renderTo : 'new_banner_res'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	reloadData();
});
