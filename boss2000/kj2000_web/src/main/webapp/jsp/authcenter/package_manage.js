var maxwidth = 720; // 增加或修改窗体宽度
var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
//列表
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/tariffPackage_findPackages.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ {
			name : 'tariff_package_id'
		}, {
			name : 'price'
		}, {
			name : 'name'
		}, {
			name : 'original_price'
		}, {
			name : 'create_time'
		}, {
			name : 'description'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	selectModelForChoice_stat,
			{
				header : "",
				width : 40,
				hidden:true,
				dataIndex : 'tariff_package_id'
	 		},{
    			header : "套餐名称",
    			width : 130,
    			dataIndex : 'name',
    		}, {
    			header : "套餐价格",
    			width : 80,
    			dataIndex : 'price',
    		}, {
    			header : "原价",
    			width : 80,
    			dataIndex : 'original_price'
    		}, {
    			header : "备注",
    			width : 220,
    			dataIndex : 'description'
    		}, 
    		{
    			header : "创建时间",
    			width : 170,
    			dataIndex : 'create_time'
    		}
    		]);	
	var choiceTable_stat = new Ext.grid.GridPanel({
		height : c_height,
		sm : selectModelForChoice_stat,
		cm : checkModelForChoice_stat,
		viewConfig : {
			forceFit : true
		},
				store : choiceStore_stat,
				tbar : [
      			new Ext.form.TextField({
      				id : "name_s",
      				width : 160,
      				emptyText : '套餐名称'
      			}),
      			new Ext.form.TextField({
      				id : "price_s",
      				width : 115,
      				emptyText : '套餐价格'
      			}),
      			{
							text : '查询',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						}],
						listeners: {  
				            'render': function () {  
				            	tbar_btn_sug.render(this.tbar);   
				            }  
				        },
						bbar :new Ext.PagingToolbar({
							id :'ptb',
							pageSize : page_size,
							store :choiceStore_stat,
							displayInfo :true,
							displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
							emptyMsg :"没有记录"
						}),
			});
	//-------------------------------
	
	var tbar_btn_sug =  new Ext.Toolbar({  
	    items: [ '-',{
					text : '添加',
					type : 'button',
					iconCls :'silk-add',
					id : 'add_org',
					
					handler : function(item) {
							aform_org.form.reset();
							addWindow_org.show();
					}
				}, '-',	{
					text : '修改',
					type : 'button',
					iconCls :'silk-add',
					id : 'edit_edit',
					handler : function(item) {
						var selArray = selectModelForChoice_stat.getSelections();
						if (selArray.length == 1) {
							Ext.getCmp("modi-form-org").getForm().loadRecord(selectModelForChoice_stat.getSelected());
									modiWindow_org.show();	
						} else {
							Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
				}, '-', {
					buttonAlign : 'right',
					text : '删除',
					iconCls :'silk-add',
					id : 'del_org',
					handler : function() {
						var selArray = selectModelForChoice_stat.getSelections();
						if (selArray.length == 1) {
							var record = choiceTable_stat.getSelectionModel().getSelected();
							Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
								if (btn == 'yes') {
									Ext.Ajax.request({
										url : webPath+'mgr/tariffPackage_deletePackages.action',
										params : {'tariff_package_id' : record.data.tariff_package_id},
										success : function(request,options) {
											var json = Ext.util.JSON.decode(request.responseText);
											if(json.failure == true){
												Ext.Msg.alert("失败",json.msg);
											}
											if(json.success == true){
												
												choiceTable_stat.getStore().remove(record);
												
											   Ext.Msg.alert("成功",json.msg);
											}
											else{
												Ext.Msg.alert("失败",json.msg);
											}								
										},
										failure : function() {
											Ext.Msg.show({
												title : '错误提示',
												msg : '删除时发生错误!',
												buttons : Ext.Msg.OK,
												icon : Ext.Msg.ERROR
											});
										}
									});
								}
							});
						}
						else{
							Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
					
				}]  
	});  
	//--------------添加窗口-----------------
	/* 增加新数据 */
	var aform_org = new Ext.FormPanel(
			{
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
					width : 200
				},
				autowidth : true,
				buttonAlign : 'center',
				defaultType : 'textfield',
				fileUpload : true,  
			    layout : "form",  
				items : [
					  {
			        	 fieldLabel : '套餐名称',
			        	 id : 'name_a',
			        	 name : 'name',
			        	 allowBlank : false,
			         },
					{
						fieldLabel : '套餐价格',
						id : 'price_a',
						name : 'price',
						allowBlank : false,
					},
					{
						fieldLabel : '原价',
						id : 'original_price_a',
						name : 'original_price',
						allowBlank : false,
					},
					{
						fieldLabel : '备注',
						id : 'description_a',
						name : 'description',
						 xtype: 'textarea',
						 height:150,
					}
				]
			});

	
	var addWindow_org = new Ext.Window({
		title : '新增套餐',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 'auto',
		width : maxwidth,
		autoShow : true,
		buttons : [ {
			text : '保存',
			id : 'sug_save',
			handler : function() {
				// 表单验证通过
				if (aform_org.form.isValid()) {
					// 提交form
					aform_org.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath+'mgr/tariffPackage_addPackages.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
							//	Ext.getCmp('ptb').doRefresh();
								addWindow_org.hide();
								//treepanel_org.getRootNode().reload();
								//treepanel_org.getRootNode().expand(true);
								aform_org.form.reset();
							});
							choiceStore_stat.reload();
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
				addWindow_org.hide();
			}
		} ]
	});
	addWindow_org.add(aform_org);
	//-------------------------------
	function reloadData(){
		choiceStore_stat.baseParams={
				'name' : Ext.getCmp("name_s").getValue(),
				'price' : Ext.getCmp('price_s').getValue(),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'indexName' : '',
				'proposal' : '',
				'personality' : '',
				'simpleDescription' : '',
				'index_type' : '',
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function resetForm(){
		Ext.getCmp("name_s").setValue();
		Ext.getCmp("price_s").setValue();
	}
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} ],
			renderTo : 'package_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    reloadDataInit();
});
/*
 *修改
 */
/* 数据修改 */
var modiform_org = new Ext.FormPanel(
		{
			id : 'modi-form-org',
			formid : 'modiformorg',
			labelWidth : 60, // label settings here cascade unless overridden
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
			items : [
				{
					fieldLabel : 'id',
					id : 'tariff_package_id_u',
					name : 'tariff_package_id',
					hideLabel : true,
					hidden : true
				},
				  {
		        	 fieldLabel : '套餐名称',
		        	 id : 'name_u',
		        	 name : 'name',
		         },
				{
					fieldLabel : '套餐价格',
					id : 'price_u',
					name : 'price',
				},
				{
					fieldLabel : '原价',
					id : 'original_price_u',
					name : 'original_price',
				
				},
				{
					id : 'description_u',
					fieldLabel : '备注',
					name : 'description',
					 xtype: 'textarea',
					 height:150,
				}]

		});
var modiWindow_org = new Ext.Window({
	title : '修改组织信息',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : maxwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'or_save',
		handler : function() {
			// 表单验证通过
			if (modiform_org.form.isValid()) {
				// 提交form
				modiform_org.form.submit( {
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath+'mgr/tariffPackage_updatePackages.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							modiWindow_org.hide();
							modiform_org.form.reset();
						});
						choiceStore_stat.reload();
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
			modiWindow_org.hide();
		}
	} ]
});
modiWindow_org.add(modiform_org);



/*
 *   
 * 
 */