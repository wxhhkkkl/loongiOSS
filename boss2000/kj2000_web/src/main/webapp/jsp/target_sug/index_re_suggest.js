var maxwidth = 720; // 增加或修改窗体宽度
var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var targetId = '';

//=====================================
function GetRequest() {   
	   var url = location.search; //获取url中"?"符后的字串   
	   var theRequest = new Object();   
	   if (url.indexOf("?") != -1) {   
	      var str = url.substr(1);   
	      strs = str.split("&");   
	      for(var i = 0; i < strs.length; i ++) {   
	         theRequest[strs[i].split("=")[0]]=unescape(strs[i].split("=")[1]);   
	      }   
	   }   
	   return theRequest;   
	}   
var Request = new Object();
Request = GetRequest();
targetId = Request['targetId'];
//列表
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/suggest_findIndexsugMain.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ {
			name : 'relation_id'
		},{
			name : 'classify'
		}, {
			name : 'index_code'
		}, {
			name : 'index_name'
		}, {
			name : 'proposal'
		}, {
			name : 'personality'
		},, {
			name : 'inspect_standard'
		}, {
			name : 'simple_description'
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
				dataIndex : 'relation_id'
	 			},{
	    			header : "类型",
	    			width : 100,
	    			dataIndex : 'inspect_standard'
	    		},{
    			header : "指标类型",
    			width : 100,
    			dataIndex : 'classify'
    		}, {
    			header : "编号",
    			width : 100,
    			dataIndex : 'index_code',
    		}, {
    			header : "指标名称",
    			width : 170,
    			dataIndex : 'index_name',
    		}, {
    			header : "建议",
    			width : 300,
    			dataIndex : 'proposal',
    		}, {
    			header : "个性化建议",
    			width : 300,
    			dataIndex : 'personality'
    		}, {
    			header : "简单描述",
    			width : 300,
    			dataIndex : 'simple_description'
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel({
		height : c_height,
		sm : selectModelForChoice_stat,
		cm : checkModelForChoice_stat,
		viewConfig : {
			forceFit : true
		},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.Label({
						text : '指标指数:'
						}),
						new Ext.form.ComboBox({
						id : 'inspect_standard',
						width : 160,
						xtype : 'combo',
						name : 'inspect_standard',
						anchor : '100%',
						emptyText : '类型',
						mode : 'local',
						value : '',
						store : new Ext.data.SimpleStore({
							fields : [ 'value', 'text' ],
							data : [[ '2', '偏高' ],[ '3', '偏低' ]]
						}),
						triggerAction : 'all',
						valueField : 'value',
						displayField : 'text',
					}),
					new Ext.form.Label({
					text : '建议类型:'
					}),
					new Ext.form.ComboBox({
					id : 'classify',
					width : 160,
					xtype : 'combo',
					name : 'classify',
					anchor : '100%',
					emptyText : '建议类型',
					mode : 'local',
					value : '',
					store : new Ext.data.SimpleStore({
						fields : [ 'value', 'text' ],
						data : [[ '1', '膳食建议' ],[ '2', '营养建议' ], [ '3', '运动生活方式建议' ]]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
				}),	{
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
										url : webPath+'mgr/suggest_deleteIndSugInfo.action',
										params : {'relation_id' : record.data.relation_id},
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
					width : 400
				},
				autowidth : true,
				buttonAlign : 'center',
				defaultType : 'textfield',
				fileUpload : true,  
			    layout : "form",  
				items : [
					 {
			        	 fieldLabel : '指度',
			        	 id : 'inspect_standard_a',
							width : 160,
							xtype : 'combo',
							anchor : '50%',
							mode : 'local',
							hiddenName: 'inspect_standard',
							value : '',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '2', '偏高' ],[ '3', '偏低' ]]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
					 },
					  {
			        	 fieldLabel : '编号',
			        	 id : 'index_code_a',
			        	 name : 'index_code',
			        	 width : 160,
			        	 anchor : '50%',
			        	 allowBlank : false,
					     enableKeyEvents : true,
			         }]
			});

	
	var addWindow_org = new Ext.Window({
		title : '新增关联',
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
						url : webPath+'mgr/suggest_addSugIndfo.action',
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
				'nextPageType' : voltage_nextPageType,
				targetId : targetId,
				'inspect_standard' : Ext.getCmp("inspect_standard").getValue(),
				'classify' : Ext.getCmp('classify').getValue(),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				
				targetId : targetId,
				'nextPageType' : voltage_nextPageType,
				'inspect_standard' : '',
				'classify' : '',
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function resetForm(){
		
		Ext.getCmp("inspect_standard").setValue();
		Ext.getCmp("classify").setValue();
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
			renderTo : 'in_re_suggest'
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
					fieldLabel : '所属名称id',
					id : 'index_type_id_u',
					name : 'index_type_id',
					hideLabel : true,
					hidden : true
				},
				{
		        	 fieldLabel : '建议类型*',
		        	 id : 'index_type_u',
						width : 160,
						xtype : 'combo',
						anchor : '100%',
						mode : 'local',
						hiddenName: 'index_type',
						disabled:true,
						value : '',
						store : new Ext.data.SimpleStore({
							fields : [ 'value', 'text' ],
							data : [[ '1', '膳食建议' ],[ '2', '营养建议' ], [ '3', '运动生活方式建议' ]]
						}),
						triggerAction : 'all',
						valueField : 'value',
						displayField : 'text',
				 },
				  {
		        	 fieldLabel : '编号',
		        	 id : 'index_code_u',
		        	 name : 'index_code',
		        	 allowBlank : false,
				     enableKeyEvents : true,
		         },
				{
					fieldLabel : '建议名称',
					id : 'index_name_u',
					name : 'index_name',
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
		        	 id :'simple_description_u',
		        	 name :'simple_description',
		        	 xtype: 'textarea',
		        	 height:100,
				},
		new Ext.form.CheckboxGroup({
		    id:'myGroup',
		    xtype: 'checkboxgroup',
		    fieldLabel: 'Single Column',
		    itemCls: 'x-check-group-alt',
		    // Put all controls in a single column with width 100%
		    columns: 1,
		    items: [
		        {boxLabel: 'Item 1', name: 'cb-col-1'},
		        {boxLabel: 'Item 2', name: 'cb-col-2',},
		        {boxLabel: 'Item 3', name: 'cb-col-3'}
		    ]
		}),
		{	
			fieldLabel : '公式',
			id :'expression_u',
			name :'expression',
			xtype: 'textarea',
			height:100,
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
					url : webPath+'mgr/suggest_updateSugInfo.action',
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