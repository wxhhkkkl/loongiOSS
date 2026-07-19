

Ext.onReady(function(){
	Ext.QuickTips.init();
	
    var statusflag = 0,dictypeflag = 0,permissionflag=0;
    
    function reloadData() {
    	if(statusflag == 1 && dictypeflag == 1 && permissionflag==1) {
    		loaddata(null);
    	}
    }
    //权限控制
    var permission_store = getPermission();
    permission_store.load({
		callback: function(records, options, success){
			permissionflag = 1;
			reloadData();
		}	
    });
	
	var status_store = new Ext.data.Store({ 
		//autoLoad: true,
		fields : ['keyvalue', 'keyname'],  
		baseParams:{keyvalue:'validstatus'},  
		proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
		reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
	}); 
	status_store.load({
		callback: function(records, options, success){
		    statusflag = 1;
		    reloadData();
	   }  
	}); 
	
	
	function statusRenderType(value){
		var index = status_store.find('keyvalue', value);
	    var name = status_store.getAt(index)?status_store.getAt(index).get('keyname'):'';
	    if(value == '1'){
	    	return '<span style="color:green;">' + name + '</span>';
	    }else if(value == '0'){
	    	return '<span style="color:red;">' + name + '</span>';
	    }else{
	    	return name;
	    }
	}
	
	//dictype store
	var dictype_store = new Ext.data.Store({ 
		//autoLoad: true,
		fields : ['id', 'parentid', 'keyname'],  
		proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
		reader: new Ext.data.JsonReader({root:'data'},['id','parentid','keyname'])
	}); 
	dictype_store.load({
		callback: function(records, options, success){
		    dictypeflag = 1;
		    reloadData();
		}
	}); 
	
	
//	function dictypeRenderType(value){
//		var index = dictype_store.find('id', value);
//		return dictype_store.getAt(index)?dictype_store.getAt(index).get('keyname'):'';
//	}
	
	
	
	//-------------------------------------------查询面板定义----------------------start-----------------------------//
	
	var simple = new Ext.FormPanel({
		labelWidth: 95, // label settings here cascade unless overridden
		labelAlign: 'center',
		frame:true,
		title: '查询',
		bodyStyle: 'padding: 5px',
		monitorResize: true,
		layout: 'form',
		layoutConfig:{
			align: 'stretch'
		},
		defaults: {
			width: 100,
			anchor: '0'
		},
		keys: ({//添加键盘监听，按enter键响应查询按钮
		    key: Ext.EventObject.ENTER,
		    fn: function() {
		        loaddata(simple.form.getValues());
		    },
		    scope: this
		}),
		autoScroll:true,
		autowidth: true,
		buttonAlign:'left',
		items: [{
            xtype :'panel',
		    layout:'column',
			items: [
				{
				    columnWidth: .33,
				    layout: 'form',
				    border: false,
				    items: [new Ext.form.ComboBox({
                    	id:'qkeyname',
                    	store: dictype_store,
						displayField:'keyname',
						valueField:'id',
						hiddenName:'keyname',
						fieldLabel: '字典类别名称',
						autoWidth: true,
						typeAhead: true,
						mode: 'local',
						width: 145,
						forceSelection: true,
						triggerAction: 'all',
						emptyText:'请选择字典类别',
						selectOnFocus:true
                     })]
				},
				{
					columnWidth: .33,
					layout: 'form',
					border: false,
					items: [{
						name :'keyvalue',
						xtype :'textfield',
						fieldLabel: '字典类别编码',
						allowBlank :true
					}]
				},
		       {
		        	name : 'btn01',
		        	xtype: 'button',
		        	width: 60,
		        	text:'查询',
		        	handler:function(){
		        		loaddata(simple.form.getValues());
		        	}
		        },{
					xtype :'displayfield',
					width:20,
					value :' '
				},{
		        	name : 'rst01',
		        	xtype: 'button',
		        	//type : 'reset',
		        	width: 60,
		        	text:'重置',
		        	handler: function(){
		        		simple.form.reset();
		        	}
		        }
		        ]
		}
		]
	});
	simple.render('formpanel');
	
	
	//-------------------------------------------查询面板定义----------------------end-----------------------------//
	
	
	
	//-------------------------------------------数据列表定义----------------------start-----------------------------//
	
	var sm = new Ext.grid.CheckboxSelectionModel({checkOnly:false, singleSelect:false});
	
	var cm = new Ext.grid.ColumnModel([
	                                   new Ext.grid.RowNumberer(),
	                                   sm,
	                                   {header: "id", width: 120, dataIndex: 'id', sortable: true,hidden: true},
	                                   {header: "parentid", width: 100, dataIndex: 'parentid', sortable: true, hidden: true},
	                                   {header: "字典类别名称", width: 100, dataIndex: 'parentname', sortable: true},
	                                   {header: "字典类别编码", width: 100, dataIndex: 'parentvalue', sortable: true},
	                                   {header: "字典项名称", width: 100, dataIndex: 'keyname', sortable: true},
	                                   {header: "字典项编码", width: 100, dataIndex: 'keyvalue', sortable: true},
	                                   {header: "有效状态", width: 100, dataIndex: 'status', sortable: true, renderer:statusRenderType}
	                                   ]);
	cm.defaultSortable = true;
	
	
	//-------------------------------------------数据列表定义----------------------end-----------------------------//
	
	//-------------------------------------------列表数据加载及刷新定义----------------------start-----------------------------//
	
	function loaddata(obj){
		var parentid='';
		var keyvalue='';
		if(obj != null){
			parentid=obj['keyname'];
			keyvalue=obj['keyvalue'];
		}
		var ds=new Ext.data.GroupingStore({			
						baseParams:{parentid:parentid, keyvalue:keyvalue},
						proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_queryPlatDic.action'}),
						reader: new Ext.data.JsonReader({
								root: 'data',
								totalProperty:'totalCount'
					    	},['id', 'parentid','parentname','parentvalue', 
					    	   'parentstatus','keyvalue', 'keyname', 'status']),
						groupField: 'parentname'
					});
		
		
		var grid = new Ext.grid.GridPanel({
			el: 'topic-grid',
			ds: ds,
			sm: sm,
			cm: cm,
			loadMask: {msg:"正在加载中……"},
			autoWidth:'true',
			view: new Ext.grid.GroupingView({
	            forceFit:true,
	            groupTextTpl: '{text} ({[values.rs.length]} {[values.rs.length > 1 ? "Items" : "Item"]})'
	        }),
			viewConfig: {forceFit: true},
			height:document.body.clientHeight-simple.getHeight(),//Ext.get("content").getHeight(),
			//autoheight:true,
			title: '数据字典管理',
			tbar:[
				{
					id:'dictionary_add',
					width:80,
					type:'button',
					iconCls: 'silk-add',
					text: '增加',
//					disabled: renderPermission('dictionary_add',permission_store),
					handler: function(item){
			//		    aform.form.reset();
						addWindow.show();
					}
				},
				{xtype:'tbseparator'},
				{
					id:'dictionary_modify',
					width:80,
					type:'button',
					iconCls: 'silk-application-edit',
					text: '修改',
//					disabled: renderPermission('dictionary_modify',permission_store),
					handler: function(item){
				//		dictype_store.load();
						if(sm.getSelections().length == 1){
							Ext.getCmp("modi-form").getForm().reset();
							if(sm.getSelected().get('id')){
								Ext.getCmp("modi-form").getForm().loadRecord(sm.getSelected());
							}else{
								Ext.getCmp('mid').setValue(sm.getSelected().get('parentid'));
								Ext.getCmp('mkeyname').setValue(sm.getSelected().get('parentname'));
								Ext.getCmp('mkeyvalue').setValue(sm.getSelected().get('parentvalue'));
								Ext.getCmp('mparentid').setValue(sm.getSelected().get('0'));
								Ext.getCmp('mstatus').setValue(sm.getSelected().get('parentstatus'));
							}
							modiWindow.show();
						}else{
							Ext.Msg.alert('警告','请选择1条数据！');
						}
					}
				},
				{xtype:'tbseparator'},
				{
					id:'dictionary_style_modify',
					width:80,
					type:'button',
					iconCls: 'silk-application-edit',
					text: '修改字典类别',
//					disabled: renderPermission('dictionary_style_modify',permission_store),
					handler: function(item){
	//					dictype_store.load();
						if(sm.hasSelection()){
							Ext.getCmp("modi-form").getForm().reset();
							Ext.getCmp('mid').setValue(sm.getSelected().get('parentid'));
							Ext.getCmp('mkeyname').setValue(sm.getSelected().get('parentname'));
							Ext.getCmp('mkeyvalue').setValue(sm.getSelected().get('parentvalue'));
							//Ext.getCmp('mparentid').hiddenValue = '0';
							Ext.getCmp('mparentid').setValue('');
							Ext.getCmp('mstatus').setValue(sm.getSelected().get('parentstatus'));
							modiWindow.show();
						}else{
							Ext.Msg.alert('警告','请选择数据！');
						}
					}
				},
				{xtype:'tbseparator'},
				{
					id:'dictionary_delete',
					width:80,
					type:'button',
					iconCls: 'silk-delete',
					text: '删除',
//					disabled: renderPermission('dictionary_delete',permission_store),
					handler: function(item){
					if(sm.hasSelection()){
						Ext.Msg.confirm('删除确认', '是否删除所选？', function(button){
							if(button=='yes'){
								var selArray = sm.getSelections();
								var ids = '';
								for(var i = 0; i< selArray.length; i++){
									if(selArray[i]['data']['id'] == 0 || selArray[i]['data']['id'] == null){
										ids += selArray[i]['data']['parentid'];
									}else{
										ids += selArray[i]['data']['id'];
									}
									if(i< (selArray.length-1)){
										ids += ',';
									}
								};
								//alert('Infoy'+ids);
								Ext.Ajax.request({
									params:{delIds:ids},
									method:'post',
									url:webPath+'plat/platDictionary_deletePlatDic.action',
									success: function(form,action){
										var data = eval('('+form.responseText+')');
										Ext.Msg.alert('删除结果',data['msg']);
										Ext.getCmp('ptb').doRefresh();
										dictype_store.reload();
									},
									failure: function(form,action){}
								});
							};
							if(button=='no'){
								Ext.Msg.alert('提示', '取消操作');
							};
						});
						} else {
							Ext.Msg.alert('提示', '请选择数据!');
						}
					}
				},
				{xtype:'tbseparator'},
				{
					id:'dictionary_group_cancle',
		            text:'取消分组',
		            iconCls: 'silk-package-delete',
		            handler : function(){
		            	ds.clearGrouping();
		            }
		        },
		        {xtype:'tbseparator'},
				{
		        	id:'dictionary_group_show',
		            text:'分组显示',
		            iconCls: 'silk-package',
		            handler : function(){
		            	ds.groupBy('parentname');
		            }
		        }
			],
			bbar: new Ext.PagingToolbar({
				id: 'ptb',
				pageSize: 15,
				store: ds,
				displayInfo: true,
				displayMsg: '显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg: "没有记录"
			})
		});
		
		document.getElementById('topic-grid').innerHTML='';
		grid.render();
		ds.load({params:{start:0,limit:15}});
	}
	
	
	//-------------------------------------------列表数据加载及刷新定义----------------------end-----------------------------//
	
	//-------------------------------------------数据添加面板定义----------------------start-----------------------------//
	
	
	var aform =  new Ext.FormPanel({
		id: 'add-form',
		formid: 'addform',
		labelWidth: 100, // label settings here cascade unless overridden
		method: 'POST',
		labelAlign: 'left',
		frame:true,
		title: '增加字典数据信息(带*号必填)',
		bodyStyle: 'padding: 5px 5px 0',
		//width: 350,
		defaults: {
			anchor: '-20',
			width: 90
		},
		autoWidth: true,
		buttonAlign:'center',
		defaultType: 'textfield',
		
		items: [
				{
					fieldLabel: '字典项名称*',
					id: 'akeyname',
					name: 'keyname',
					allowBlank:false,
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					blankText: '字典项名称不允许为空'
				},
		        {
		        	fieldLabel: '字典项编码*',
		        	id: 'akeyvalue',
		        	name: 'keyvalue',
		        	allowBlank:false,
		        	listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
		        	blankText: '字典项编码不允许为空'
		        },
		        new Ext.form.ComboBox({
		        	id: 'aparentid',
		        	store: dictype_store,
		        	fieldLabel: '所属字典类别',
		        	hiddenName:'parentid',
		        	valueField : 'id',
		        	displayField : 'keyname',
		        	forceSelection: true,
		        	typeAhead: true,
		        	mode : 'local',
		        	triggerAction: 'all',
		        	selectOnFocus:true
		        }),
		        new Ext.form.ComboBox({
		        	id: 'astatus',
		        	store: status_store,
		        	fieldLabel: '有效状态*',
		        	hiddenName:'status',
		        	value:1,       //默认有效状态
		        	valueField : 'keyvalue',
		        	displayField : 'keyname',
		        	forceSelection: true,
		        	typeAhead: true,
		        	mode : 'local',
		        	triggerAction: 'all',
		        	allowBlank:false,
		        	selectOnFocus:true
		        }),
		        ],
		        html:'<font color=blue>温馨提示：所属字典类别为空时,即添加新的字典类别。</font><br/>',
		        buttons: [{
		        	text: '保存',
		        	handler: function()
		            {
		                   //表单验证通过
		                   if (aform.form.isValid())
		                   {    
		                	   Ext.Ajax.request( {//校验编码重复
		   						params:{"map['tableName']":"plat_dictionary","map['codeColumnName']":"keyvalue",
		   							"map['codeValue']":Ext.getCmp("akeyvalue").getValue().trim(),
		   							"map['conditionColumnName']":"parentid","map['conditionValue']":Ext.getCmp("aparentid").getValue()},
		   						method :'POST',
		   						url :webPath+'plat/common_checkCodeRepeat.action',
		   						success : function(form,action) {
		   							var data = eval('(' + form.responseText + ')');
		   							if(data['failure']==true) {
		   								Ext.Msg.alert("添加失败","该字典项编码已被使用,请更换其他编码！");
		   							}else{
		   								//--------------保存------------------------------
				                       //提交form
				                       aform.form.submit({
				                    	   waitTitle:'提示',
				                    	   waitMsg: '正在提交数据，请稍候...',
				                    	   method: 'POST',
				                    	   url:webPath+'plat/platDictionary_addPlatDic.action',
				                    	   success: function(form, action){
				                    		   var flag=action.result.msg;
				                    		   addWindow.returnValue='SUCC'; 
				                    		   Ext.Msg.alert('提示',flag,function(){
				                    			   Ext.getCmp('ptb').doRefresh();
				                    			   addWindow.hide();
				                    			   aform.form.reset();
				                    			   dictype_store.reload();
				                    		   });
		
				                    	   },
				                    	   failure: function(form, action){
				                    		   var flag=action.result.msg;
				                    		   Ext.Msg.alert('提示', flag);
		
				                    	   }
				                       });
				                       //--------------保存结束------------------------------
									}
								}
							});
		                   }    
		           }

		        },{
		        	text: '取消',
		        	handler: function(){
		        		addWindow.hide();
		        	}
		        }]
		
	});
	
	
	var addWindow = new Ext.Window({
		//allowDomMove: false,
		autoHeight: true,
		width: 400,
		autoScroll: true,
		maximizable: true,
		modal: true,
		closeAction: 'hide'
		//height: 300,
		//width: 400,
		//autoLoad: '/v3a_special_uid_policies/add',
	});
	addWindow.add(aform);
	
	
	//-------------------------------------------数据添加面板定义----------------------end-----------------------------//
	
	
	//-------------------------------------------数据修改面板定义----------------------start-----------------------------//
	
	var modiform =  new Ext.FormPanel({
		id: 'modi-form',
		formid: 'modiform',
		labelWidth: 100, // label settings here cascade unless overridden
		method: 'POST',
		labelAlign: 'left',
		frame:true,
		title: '修改字典数据信息(带*号必填)',
		bodyStyle: 'padding: 5px 5px 0',
		//width: 350,
		defaults: {
			anchor: '-20',
			width: 90
		},
		autoWidth: 'true',
		buttonAlign:'center',
		defaultType: 'textfield',
		
		items: [
				{
					fieldLabel: 'id',
					id: 'mid',
					name: 'id',
					xtype: 'hidden',
					readOnly: true
				},{
					fieldLabel: '字典项名称*',
					id: 'mkeyname',
					name: 'keyname',
					allowBlank:false,
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					blankText: '字典项名称不允许为空'
				},{
		        	fieldLabel: '字典项编码*',
		        	id: 'mkeyvalue',
		        	name: 'keyvalue',
		        	allowBlank:false,
		        	listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
		        	disabled:true,
		        	blankText: '字典项编码不允许为空'
		        },
		        new Ext.form.ComboBox({
		        	id: 'mparentid',
		        	store: dictype_store,
		        	fieldLabel: '所属字典类别',
		        	hiddenName:'parentid',
		        	disabled : true,
		        	//hiddenValue: '0',
		        	valueField : 'id',
		        	displayField : 'keyname',
		        	forceSelection: true,
		        	typeAhead: true,
		        	mode : 'local',
		        	triggerAction: 'all',
		        	selectOnFocus:true
		        }),
		        new Ext.form.ComboBox({
		        	id: 'mstatus',
		        	store: status_store,
		        	fieldLabel: '有效状态*',
		        	hiddenName:'status',
		        	//name: 'c1',
		        	valueField : 'keyvalue',
		        	displayField : 'keyname',
		        	forceSelection: true,
		        	typeAhead: true,
		        	mode : 'local',
		        	allowBlank:false,
		        	triggerAction: 'all',
		        	selectOnFocus:true
		        })
		        ],
		        
		        buttons: [{
		        	text: '保存',
		        	handler: function()
		            {
		                   //表单验证通过
		                   if (modiform.form.isValid())
		                   {    
		                       //提交form
		                	   modiform.form.submit({
		                		   waitTitle:'提示',
		                    	   waitMsg: '正在提交数据，请稍候...',
		                    	   method: 'POST',
		                    	   url: webPath+'plat/platDictionary_updatePlatDic.action',
		                    	   success: function(form, action){
		                    		   var flag=action.result.msg;
		                    		   modiWindow.returnValue='SUCC'; 
		                    		   Ext.Msg.alert('提示',flag,function(){
		                    			   Ext.getCmp('ptb').doRefresh();
		                    			   modiWindow.hide();
		                    			   dictype_store.reload();
		                    		   });

		                    	   },
		                    	   failure: function(form, action){
		                    		   var flag=action.result.msg;
		                    		   Ext.Msg.alert('提示', flag);

		                    	   }
		                	   });
		                   }    
		           }

		        },{
		        	text: '取消',
		        	handler: function(){
		        		modiWindow.hide();
		        		//alert('Cancel');
		        	}
		        }]
		
	});
	var modiWindow = new Ext.Window({
		autoHeight:true,
		width: 400,
		autoScroll: true,
		maximizable: true,
		modal: true,
		closeAction: 'hide'
	});
	modiWindow.add(modiform);
	
	
	//-------------------------------------------数据修改面板定义----------------------end-----------------------------//
	
	
	
});



