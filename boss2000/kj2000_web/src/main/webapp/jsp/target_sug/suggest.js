var maxwidth = 720; // 增加或修改窗体宽度
var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = 'search';

//=====================================

//列表
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
//			url : webPath + 'mgr/suggest_findSuggestMain.action'
			url : platformPath+'suggest/tsIndexTypeSaas/list',
		}),
		reader : new Ext.data.JsonReader({
			root : 'result.records',
			totalProperty : 'result.total'
		},  [ {
			name : 'indexTypeId'
		},{
			name : 'indexType'
		}, {
			name : 'indexCode'
		}, {
			name : 'indexName'
		}, {
			name : 'proposal'
		}, {
			name : 'personality'
		},{
			name : 'expression'
		}, {
			name : 'simpleDescription'
		}, {
			name : 'simpleDescriptionEn'
		}, {
			name : 'expressionEn'
		}, {
			name : 'indexNameEn'
		}, {
			name : 'personalityEn'
		}, {
			name : 'proposalEn'
		}, {
			name : 'status'
		}, {
			name : 'saasResId'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	selectModelForChoice_stat,
			{
				header : "ID",
				width : 40,
				hidden : true,
				dataIndex : 'indexTypeId'
			}, {
				header : "ID",
				width : 40,
				hidden : true,
				dataIndex : 'saasResId'
			},{
				header : "类型",
				width : 100,
				dataIndex : 'indexType',
				renderer : function(value) {
					if (value === 1) {
						return "营养";
					} else if (value == 2) {
						return "膳食";
					} else if (value == 3) {
						return "运动";
					}
					return value;
				}
			}, {
    			header : "编号",
    			width : 100,
    			dataIndex : 'indexCode',
    		}, {
    			header : "建议名称",
    			width : 170,
    			dataIndex : 'indexName',
    		}, {
    			header : "膳食建议",
    			width : 300,
    			dataIndex : 'proposal',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		}, {
    			header : "膳食建议",
    			width : 300,
    			hidden:true,
    			dataIndex : 'proposalEn',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		}, {
    			header : "个性化建议",
    			width : 300,
    			dataIndex : 'personality',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		}, {
    			header : "个性化建议英文",
    			width : 300,
    			hidden:true,
    			dataIndex : 'personalityEn',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		}, 
    		{
    			header : "公式",
    			width : 300,
    			dataIndex : 'expression',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		},{
    			header : "公式英文",
    			width : 300,
    			hidden:true,
    			dataIndex : 'expressionEn',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		},
    		{
    			header : "简单描述",
    			width : 300,
    			dataIndex : 'simpleDescription',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
    		},{
    			header : "简单描述英文",
    			width : 300,
    			hidden:true,
    			dataIndex : 'simpleDescriptionEn',
				renderer : function(value, meta, record) {
					meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
					return value;
				}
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
					
					
					new Ext.form.ComboBox({
					id : 'indexType',
					width : 100,
					xtype : 'combo',
					name : 'indexType',
					anchor : '100%',
					emptyText : '建议类型',
					mode : 'local',
					value : '',
					store : new Ext.data.SimpleStore({
						fields : [ 'value', 'text' ],
						data : [[ '2', '膳食' ],[ '1', '营养' ], [ '3', '运动' ]]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
				}),
		       
      			new Ext.form.TextField({
      				id : "indexName",
      				width : 115,
      				emptyText : '建议名称'
      			}),
      			
      			new Ext.form.TextField({
      				id : "proposal",
      				width : 115,
      				hidden:true,
      				emptyText : '建议'
      			}),
      		
      			new Ext.form.TextField({
      				id : "personality",
      				width : 115,
      				hidden:true,
      				emptyText : '个性化建议'
      			}),
      			
      			new Ext.form.TextField({
      				id : "simpleDescription",
      				width : 115,
      				emptyText : '简单描述'
      			}),
      			
						{
							text : '查询',
							iconCls :'searchicon',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadBySearch();
								
								
							}
						},{
							text : '重置',
							iconCls :'reloadicon',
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
					iconCls :'silk-application-edit',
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
				}, '-', {//修改按钮	
					text :'关联指标',
					id :'relation_btn',
					type :'button',
					iconCls :'silk-application-edit',
					handler : function(item) {
					    var selArray = selectModelForChoice_stat.getSelections();
						if (selArray.length == 1) {
							var record=selectModelForChoice_stat.getSelections()[0];
							batch_relation_win.init(record);
							batch_relation_win.show();
						} else {
							Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
				}, '-', {
					buttonAlign : 'right',
					text : '删除',
					iconCls :'silk-delete',
					id : 'del_org',
					handler : function() {
						var selArray = selectModelForChoice_stat.getSelections();
						if (selArray.length == 1) {
							var record = choiceTable_stat.getSelectionModel().getSelected();
							var saasResId = record.get("saasResId");
							if(!saasResId){
								 var leftRecord = getClickRowRecord();
								 if(leftRecord){
									 saasResId=resRecord.get('saasResId');
								 }
								
							}
							Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
								if (btn == 'yes') {
									Ext.Ajax.request({
										url : platformPath + 'suggest/tsIndexTypeSaas/delete',
										 method:'GET',
										params : {
													'id' : record.get("indexTypeId"),
													'saasResId' : saasResId
												 },
										 success : function(res, opts) {
												var retJson = Ext.util.JSON.decode(res.responseText);
												if (retJson && retJson.code == 200) {
													Ext.Msg.alert('提示', retJson.message);
												} else if (retJson) {
													Ext.Msg.alert('警告', retJson.message);
												} else {
													Ext.Msg.alert('警告', "失败");
												}
												choiceTable_stat.getStore().reload();
											  
										},
										failure : function(res, opts) {
											var retJson = Ext.util.JSON.decode(res.responseText);
											var msg = "异常错误";
											if (retJson && retJson.code == 200) {
												msg = retJson.message;
											}
											Ext.Msg.alert('警告', msg);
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

	var ajaxAddSubmit = function(){
	    Ext.Ajax.request({
	    	url :  platformPath+'suggest/tsIndexTypeSaas/add',
	        cors:true,
	        method:'post',
	        jsonData: aform_org.getForm().getValues(),//Ext.encode(data)
	        success:function (res,opts) {
	        	var retJson = Ext.util.JSON.decode(res.responseText);
	        	if(retJson && retJson.code==200){
	        		Ext.Msg.alert('提示', retJson.message, function() {
	        			addWindow_org.hide();
	        			aform_org.form.reset();
					});
	        	}else if(retJson){
	        		Ext.Msg.alert('警告', retJson.message);
	        	}else{
	        		Ext.Msg.alert('警告', "失败");
	        	}
	        	choiceStore_stat.reload();
	        },
	        failure:function (res,opts) {
	        	var retJson = Ext.util.JSON.decode(res.responseText);
	        	var msg = "异常错误";
	        	if(retJson && retJson.code==200){
	        		msg = retJson.message;
	        	}
	        	Ext.Msg.alert('警告',msg);
	        }
	    });

	};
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
					width : 400
				},
				autowidth : true,
				buttonAlign : 'center',
				defaultType : 'textfield',
				fileUpload : true,  
			    layout : "form",  
				items : [
			         {
			        	 fieldLabel : '建议类型*',
			        	 id : 'indexType_a',
							width : 160,
							xtype : 'combo',
							anchor : '100%',
							mode : 'local',
							hiddenName: 'indexType',
							value : '',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '1', '膳食' ],[ '2', '营养' ], [ '3', '运动' ]]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
					 },
					  {
			        	 fieldLabel : '编号',
			        	 id : 'indexCode_a',
			        	 name : 'indexCode',
			        	 allowBlank : false,
					     enableKeyEvents : true,
			         },
					{
						fieldLabel : '指标名称',
						id : 'indexName_a',
						name : 'indexName',
						allowBlank : false,
					},
					{
						fieldLabel : '建议',
						id : 'proposal_a',
						name : 'proposal',
						 xtype: 'textarea',
						 height:150,
					},
					{
						id : 'personality_a',
						fieldLabel : '个性化建议',
						name : 'personality',
						 xtype: 'textarea',
						 height:150,
					},
					{	
						fieldLabel : '简单描述',
			        	 id :'simpleDescription_a',
			        	 name :'simpleDescription',
			        	 xtype: 'textarea',
			        	 height:100,
					},]
			});

	
	var addWindow_org = new Ext.Window({
		title : '新增组织',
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
					ajaxAddSubmit();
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
	function reloadData(id){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'indexName' : Ext.getCmp("indexName").getValue(),
				'proposal' : Ext.getCmp("proposal").getValue(),
				'personality' : Ext.getCmp("personality").getValue(),
				'simpleDescription' : Ext.getCmp("simpleDescription").getValue(),
				'indexType' : Ext.getCmp('indexType').getValue(),
				'saasResId':id,
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	
	function resetForm(){
		Ext.getCmp("indexName").setValue();
		Ext.getCmp("proposal").setValue();
		Ext.getCmp("personality").setValue();
		Ext.getCmp("simpleDescription").setValue();
		Ext.getCmp("indexType").setValue();
	}
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				xtype :  'container',
				layout : 'fit',
				width: 310,
				margins: '5 5 0 5',
//				height : c_height,
				items : [ choiceTable_res_car  ]
		     },{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				margins: '5 5 0 0',
				items : [choiceTable_stat]
			} ],
			renderTo : 'suggest'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    reloadResData();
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
					fieldLabel : '所属名称id',
					id : 'indexTypeId_u',
					name : 'indexTypeId',
					hideLabel : true,
					hidden : true
				},{
					fieldLabel : 'ID',
					id : 'saasResId_u',
					name : 'saasResId',
					hideLabel : true,
					hidden : true
				},
				{
		        	 fieldLabel : '建议类型*',
		        	 id : 'indexType_u',
						width : 160,
						xtype : 'combo',
						anchor : '100%',
						mode : 'local',
						hiddenName: 'indexType',
						disabled:true,
						value : '',
						store : new Ext.data.SimpleStore({
							fields : [ 'value', 'text' ],
							data : [[ '2', '膳食' ],[ '1', '营养' ], [ '3', '运动' ]]
						}),
						triggerAction : 'all',
						valueField : 'value',
						displayField : 'text',
				 },
				  {
		        	 fieldLabel : '编号',
		        	 id : 'indexCode_u',
		        	 name : 'indexCode',
		        	 allowBlank : false,
				     enableKeyEvents : true,
		         },
				{
					fieldLabel : '指标名称',
					id : 'indexName_u',
					name : 'indexName',
				},
				{
					fieldLabel : '建议',
					id : 'proposal_u',
					name : 'proposal',
					 xtype: 'textarea',
					 height:150,
				},
				{
					id : 'personality_u',
					fieldLabel : '个性化建议',
					name : 'personality',
					 xtype: 'textarea',
					 height:150,
				},
				{	
					fieldLabel : '简单描述',
		        	 id :'simpleDescription_u',
		        	 name :'simpleDescription',
		        	 xtype: 'textarea',
		        	 height:100,
				}
		,
		{	
			fieldLabel : '公式',
			id :'expression_u',
			name :'expression',
			xtype: 'textarea',
			height:100,
		}]

		});


var ajaxSubmit = function(){
	var saasResId = Ext.getCmp("saasResId_u").getValue();
	var url=platformPath+'suggest/tsIndexTypeSaas/edit';
	if(saasResId==null || saasResId==1){
		 url=platformPath+'suggest/tsIndexType/edit';
	}
    Ext.Ajax.request({
    	url :  url,
        cors:true,
        method:'post',
        jsonData: modiform_org.getForm().getValues(),//Ext.encode(data)
        success:function (res,opts) {
        	var retJson = Ext.util.JSON.decode(res.responseText);
        	if(retJson && retJson.code==200){
        		Ext.Msg.alert('提示', retJson.message, function() {
        			modiWindow_org.hide();
        			modiform_org.form.reset();
				});
        	}else if(retJson){
        		Ext.Msg.alert('警告', retJson.message);
        	}else{
        		Ext.Msg.alert('警告', "失败");
        	}
        	choiceStore_stat.reload();
        },
        failure:function (res,opts) {
        	var retJson = Ext.util.JSON.decode(res.responseText);
        	var msg = "异常错误";
        	if(retJson && retJson.code==200){
        		msg = retJson.message;
        	}
        	Ext.Msg.alert('警告',msg);
        }
    });

};
var modiWindow_org = new Ext.Window({
	title : '修改组织信息',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 600,
	width : maxwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'or_save',
		handler : function() {
			// 表单验证通过
			if (modiform_org.form.isValid()) {
				ajaxSubmit();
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