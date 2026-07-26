var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 
var car_company_id;
var car_company_name;
var pd=0;

//**************所有设备数据***************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/banner_findNeByCompanyId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});
//重新加载设备
var reLoadNe = function (company_id) {
	ne_store.load({
		params : {companyId:company_id}
	});
};





//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	if(record.data.enable_status == 0){
		abnt = "开启";
	}else{
		abnt = "关闭";
	}
	return	'<a href="javascript:void(0)" onclick="status_on_off(\'' 
				+ record.data.enable_status + '\', \'' 
				+ record.data.template_id + '\')">'+abnt+'</a>'
				;
};


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/bannerVideo_findBannerTemplateList.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'template_id'
			}, 
			{
				name : 'template_name'
			},{
				name : 'reportver_id'
			}, 
			{
				name : 'company_id'
			}, 
			{
				name : 'company_name'
			},
			{
				name : 'res_type'
			}, {
				name : 'res_id'
			}, 
			{
				name : 'ne_no'
			},{
				name : 'hierarchy'
			},  
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			},
			{
				name : 'username'
			}, {
				name : 'create_date'
			}, {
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
	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : true
	});
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
		  		 {
			          		header : "模板ID",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'template_id',
			          	},{
			          		header : "模板名称",
			          		width : 200,
			          		dataIndex : 'template_name',
			          	}, {
			    			header : "报告版本",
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
			    			dataIndex : 'reportver_id'
			    		},{
			    			header : "应用范围",
			    			width : 120,
			    			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			    				var res_type = cellmeta.json.res_type;
			    				if(res_type === 1){
			    					return '全组织';
			    				}else if(res_type === 2){
			    					return '单设备';
			    				};
			    				return value;
			    			},
			    			dataIndex : 'res_type',
			    		}, {
			          		header : "所属组织ID",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'company_id'
			          	},
			          	{
			          		header : "组织",
			          		width : 120,
			          		dataIndex : 'company_name'
			          	},
						{
			    			header : "投放设备",
			    			width : 120,
			    			dataIndex : 'ne_no',
			    		}, 
			          	
			          	
			          	{
			          		header : "状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.enable_status;
			          			if(enable_status === 0){
			          				return '禁用';
			          			}else{
			          				return '可用';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'enable_status'
			          	}, {
			          		header : "页面配置",
			          		width : 120,
			          		renderer:function(value,record1,cellmeta,rowIndex,columnIndex,store){
			          			return 	'<a href="javascript:void(0)" onclick="preview(\'' 
//			    				+ record.data.enable_status + '\', \'' 
			    				+ cellmeta.data.template_id + '\')">查看</a>';
			          		},
			          		dataIndex : 'enable_status'
			          	}, 
			          {
			          		header : "创建时间",
			          		width : 180,
			          		hidden:true,
			          		dataIndex : 'create_date',
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var start_date = cellmeta.json.start_date;
			        			var validity_time = '';
			        			if(start_date){
			        				validity_time = new Date(start_date.time).format("Y-m-d H:i:s")+"</br>";
			        			}
			        			return validity_time;
			          		}
			          	},
			          	{
			          		header : "创建人",
			          		width : 138,
			          		dataIndex : 'username'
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
				}),'-',
				new Ext.form.TextField({
					 id : "ne_no_s",
					 width : 150,
					 emptyText : 'SN精准定位',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',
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
								banner_video_template_add_win.init();
								banner_video_template_add_win.show();
								
							}
						},'-',{
							text : '修改',
							iconCls :'editicon',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									banner_video_template_edit_win.init(selArray[0]);
									banner_video_template_edit_win.show();
									
									
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
							}
						},'-',{
							text : '删除',
							iconCls :'silk-delete',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var template_id = record.get("template_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
	                                    if (btn == 'yes') {
	                                        Ext.Ajax.request({
	                                            url: webPath + 'mgr/bannerVideo_delBannerTemplateById.action',
	                                            params: {'template_id': template_id},
	                                            success: function (request, action) {
	                                                var json = Ext.util.JSON.decode(request.responseText);
	                                                var msg = json.msg;
	                                                Ext.Msg.alert('提示', msg);
	                                                reloadData();
	                                            }
	                                        });
	                                    }
                                    });

								} else {
									Ext.Msg.alert('警告', '请选择1条！');
								}

							}
						}],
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
		var banner_name = Ext.getCmp("template_name_s").getValue();
		choiceStore_stat.baseParams={
				'template_name' : banner_name,
				'company_id':car_company_id,
				'ne_no':Ext.getCmp("ne_no_s").getValue(),
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat);
      };
	
    //重置
  	function resetForm(){
  		Ext.getCmp("template_name_s").setValue();
  		Ext.getCmp("enable_status_s").setValue();
  	}

  	function openOtherTab(template_id){
  		parent.Ext.getCmp("tpanel_id").setActiveTab('banner_video_template_page.jsp');
  		var param = 'banner_video_template_page.jsp?template_id='+template_id;
  		console.log(parent.document.getElementById('iframe_banner_video_template_page.jsp'));
  		parent.document.getElementById('iframe_banner_video_template_page.jsp').src=param;
  	}

	function preview(template_id){
		openOtherTab(template_id);
	}
	
	//状态开关
	function status_on_off(enable_status,template_id){
		var estatus=0;
		if(enable_status == 1){
			estatus = 0;
		}else if(enable_status == 0){
			estatus = 1;
		}
		// 直接控制开关状态
		  Ext.Ajax.request({
              url: webPath + 'mgr/bannerVideo_updTemplateEnableStatus.action',
              params: {
					'enable_status':estatus,
					'template_id':template_id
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
			title : '模板列表',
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
	var stat_panel = new Ext.Panel({
//			width : 'auto',
			id:'stat_panel',
			height : c_height,
			layout : 'border',
			items : [{
				id:'west_panel',
				region : 'west',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
//			    collapsed :true,//默认加载时，左侧布局为折叠状态,用于树
				items : [ treepanelcomponent ]
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [right_sheet]
			}],
			renderTo : 'new_banner_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
});
