Ext.onReady(function(){
			Ext.QuickTips.init();
                var menuid = Ext.menuid;
                var winwidth = 384;//增加或修改窗体宽度
                var winheight = 260;//增加或修改窗体高度
                
                var statusflag = 0,menuflag = 0;
    	        
        	    function reloadData() {
                	if(statusflag==1 && menuflag==1) {
                		loaddata(simple.form.getValues());
                	}
        	    }	   
        	  //权限控制
        	    var permission_store = getPermission();
/*        	    permission_store.load({
        			callback: function(records, options, success){
        				permissionflag = 1;
        				reloadData();
        			}	
        	    });*/
                        
                        
            var menu_store = new Ext.data.Store({
				// 菜单
				fields : [ 'resourceId', 'resourceName' ],
				proxy : new Ext.data.HttpProxy({
					method : 'POST',
					url : webPath+'plat/platResource_queryLeafResource.action',
				}),
				reader : new Ext.data.JsonReader({
					root : 'data'
				}, [ 'resourceId', 'resourceName' ])
			});
			menu_store.load({
    			callback: function(records, options, success){
    				menuflag = 1;
    				reloadData();
    			}
    		});

			function renderMenu(value) {
				var index = menu_store.find('resourceId', value);
    		    return menu_store.getAt(index)?menu_store.getAt(index).get('resourceName'):'';
			}

			
			var tl_category = new Ext.tree.TreeLoader({
				   url:webPath+'plat/platResource_queryMenuResource4Select.action'
				});
			var nodes_cate = new Ext.tree.AsyncTreeNode({
				loader: tl_category,
				expanded : true
			});
			var nodes_cate2 = new Ext.tree.AsyncTreeNode({
				loader: tl_category,
				expanded : true
			});
			var nodes_cate3 = new Ext.tree.AsyncTreeNode({
				loader: tl_category,
				expanded : true
			});
          
    		var status_store = new Ext.data.Store({ 
    			//	autoLoad: true,
    				fields : ['keyvalue', 'keyname'], 
    				baseParams:{keyvalue:'validstatus'},   //要请求的字典项编码
    				proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
    				reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
    			});
    		status_store.load({
    			callback: function(records, options, success){
    				statusflag = 1;
    				reloadData();
    			}
    		}); 
    		function statusRender(value) {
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
    		
    		function menuTreeReload(resourceid){
    	        var root=Ext.getCmp('m_menutree').tree.getRootNode();
    			Ext.getCmp('m_menutree').clearValue();
//    			tl_category.on("beforeload", function(loader, node) {
//    				tl_category.baseParams.epgid = epgid;
//    		    }, tl_category);
    			tl_category.load(root,function(){
    				Ext.getCmp('m_menutree').setValue(resourceid);
    			});
    		}


        // -------------------------------------------查询面板定义----------------------start-----------------------------//
	
	var simple = new Ext.FormPanel({
		labelWidth: 75, // label settings here cascade unless overridden
		labelAlign: 'center',
		frame:true,
		title: '查询',
		bodyStyle: 'padding: 5px',
		defaults: {
			width: 140,
			anchor: '0'
		},
		keys: ({//添加键盘监听，按enter键响应查询按钮
		    key: Ext.EventObject.ENTER,
		    fn: function() {
		        loaddata(simple.form.getValues());
		    },
		    scope: this
		}),
		autowidth: 'true',
		layout:'column',
		buttonAlign:'left',
		items: [
			{
			    columnWidth: .33,
			    layout: 'form',
			    border: false,
			    items: [{
			    	name : 'functionName',
			    	xtype: 'textfield',
			    	fieldLabel: '功能名称',
			    	allowBlank: true
			    }]
			},
			{
				columnWidth: .33,
				layout: 'form',
				border: false,
				items: [{
		        	name : 'functionCode',
		        	xtype: 'textfield',
		        	fieldLabel: '功能编码',
		        	allowBlank: true
		        }]
			},
			{
				columnWidth: .33,
				layout: 'form',
				border: false,
				items: [new QM.ui.TreeCombo({
     	        	id:'s_menutree',
     	        	hiddenName: 'resourceId',
     	            xtype: 'treecombo',
     	            fieldLabel: '所属菜单',
     	     //       ignoreFolder: false,
     	    //		lazyInit: false,
     	    		maxHeight: 270,
     	    		width : 145,
     	            tree: {
     	                root:nodes_cate
     	            }
//     	             listeners:{
//     				 select: function(obj){
//     				 	Ext.getCmp('contentname_id').setValue(Ext.getCmp('a_categoryid').getRawValue());
//     				 	Ext.getCmp('contenttype_id').setValue(Ext.getCmp('a_categoryid').getValue());
//     				 }
//     				}	
 			  })]
			},
			{
				columnWidth: .33,
				layout: 'form',
				border: false,
				items: [new Ext.form.ComboBox({
                    store : status_store,
                    hiddenName : 'status',
                    valueField : 'keyvalue',
                    displayField : 'keyname',
                    fieldLabel: '有效状态',
                    forceSelection : true, 
                    typeAhead : true,
                    mode : 'local',
                    triggerAction : 'all',
                    selectOnFocus : true,
                    width : 145,
                    editable :true
                })]
			},
			{
				columnWidth: .33,
				layout: 'form',
				border: false,
				items: [new Ext.form.ComboBox({
					store : status_store,
					hiddenName : 'status',
					valueField : 'keyvalue',
					displayField : 'keyname',
					fieldLabel: '有效状态',
					forceSelection : true, 
					typeAhead : true,
					mode : 'local',
					triggerAction : 'all',
					selectOnFocus : true,
					width : 145,
					editable :true
				})]
			},
			{
			    columnWidth: .33,
			    layout: 'form',
			    border: false,
			    items: [{
			        xtype: 'panel',
			        layout: 'column',
			        items: [{
			            name: 'btn01',
			            xtype: 'button',
			            width: 70,
			            id: 'medialocsearch',
			            text: '查询',
			            //disabled: renderPermission('medialocsearch',permission_store),
			            handler: function() {
			                loaddata(simple.form.getValues());
			            }
			        },
			        {
			            xtype: 'displayfield',
			            width: 20,
			            value: ' '
			        },
			        {
			            name: 'rst01',
			            xtype: 'button',
			            //type : 'reset',
			            width: 70,
			            text: '重置',
			            handler: function() {
			                simple.form.reset();
			            }
			        }]
			    }]
			}
		]
	});
	simple.render('formpanel');
        
        //-------------------------------------------查询面板定义----------------------end-----------------------------//
        
        
        
	var sm = new Ext.grid.CheckboxSelectionModel({checkOnly:false, singleSelect:false});
	var cm = new Ext.grid.ColumnModel([
                   new Ext.grid.RowNumberer(),
                   sm,
                   {header: "功能标识", width: 120, dataIndex: 'functionId', sortable: true,hidden: true},
                   {header: "功能名称", width: 160, dataIndex: 'functionName', sortable: true},
                   {header: "功能编码", width: 120, dataIndex: 'functionCode', sortable: true},
                   {header: "归属的菜单", width: 150, dataIndex: 'resourceId', sortable: true,renderer:renderMenu},
                   {header: "功能描述", width: 200, dataIndex: 'memo', sortable: true},
                   {header: "有效状态", width: 80, dataIndex: 'status', sortable: true,renderer:statusRender},
                   {header: "创建者", width: 100, dataIndex: 'creator', sortable: true},
                   {header: "创建时间", width: 150, dataIndex: 'createTime', sortable: true,renderer:parseDate}
    ]);
	cm.defaultSortable = true;
	
	function loaddata(obj){
		var funname='';
        var funcode='';
        var resid='';
        var status='';
		if(obj !=null){
			funname=obj['functionName'];
			funcode=obj['functionCode'];
            resid=obj['resourceId'];
            status=obj['status'];
		}
		modiWindow.show();
		modiWindow.hide();
		var ds=new Ext.data.Store({			
						baseParams:{functionName:funname, functionCode:funcode,resourceId:resid,status:status},
						proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platFunction_queryPlatFunction.action'}),
						reader: new Ext.data.JsonReader({
								root: 'data',
								totalProperty:'totalCount'
					    },['functionId','functionName','functionCode','resourceId','memo','status','creator','createTime'])});
		
		var grid = new Ext.grid.GridPanel({
			el: 'topic-grid',
			ds: ds,
			sm: sm,
			cm: cm,
			autowidth:'true',
            height:document.body.clientHeight-simple.getHeight(),
			title: '功能点定义管理',
			tbar:[
				{
					width:80,
					type:'button',
					iconCls: 'silk-add',
					text: '增加',
                    id: 'function_add',
//                    disabled: renderPermission('function_add',permission_store),
					handler: function(item){
						addWindow.show();
					}
				},
				{xtype:'tbseparator'},
				{
					width:80,
					type:'button',
					iconCls: 'silk-application-edit',
					text: '修改',
                    id: 'function_modify',
//                    disabled: renderPermission('function_modify',permission_store),
					handler: function(item){
					   var selArray = sm.getSelections();	
					   if(selArray.length == 1){
//					    var obj = Ext.getCmp('m_menutree');
//						    obj.tree.root.loadComplete();
					//	    alert(tree);
				//		    obj.tree.doAutoLoad();
						   
							Ext.getCmp("modi-form").getForm().loadRecord(sm.getSelected());
							modiWindow.show();
					//		menuTreeReload(sm.getSelected().get('resourceId'));
					//		Ext.getCmp('m_menutree').initInner();
						    Ext.getCmp('m_menutree').hiddenField.value = sm.getSelected().get('resourceId');
						    QM.ui.TreeCombo.superclass.setValue.call(Ext.getCmp('m_menutree'), renderMenu(sm.getSelected().get('resourceId')));
						}else{
							Ext.Msg.alert('警告','请选择1条数据！');
						}
					}
				},
				{xtype:'tbseparator'},
				{
					width:80,
					type:'button',
					iconCls: 'silk-delete',
					text: '删除',
                    id: 'function_delete',
//                    disabled: renderPermission('function_delete',permission_store),
					handler: function(item){
					if(sm.hasSelection()){
						Ext.Msg.confirm('删除确认', '是否删除所选？', function(button){
							if(button=='yes'){
								var selArray = sm.getSelections();
								var ids = '';
								for(var i = 0; i< selArray.length; i++){
									ids += selArray[i]['data']['functionId'];
									if(i< (selArray.length-1)){
										ids += ',';
									}
								};
								Ext.Ajax.request({
									 params:{delIds:ids},
									method:'post',
									url:webPath+'plat/platFunction_deletePlatFunction.action',
									success: function(form,action){
										var data = eval('('+form.responseText+')');
										Ext.Msg.alert('删除结果',data['msg']);
										Ext.getCmp('ptb').doRefresh();
									},
									failure: function(form,action){}
								}); 
							};
							if(button=='no'){
								//Ext.Msg.alert('提示', '取消操作');
							};
						});
						} else {
							Ext.Msg.alert('提示','亲，请先选择数据!');
						}
					}
				}
			],
			bbar: new Ext.PagingToolbar({
                id: 'ptb',
				pageSize: page_size,
				store: ds,
				displayInfo: true,
				displayMsg: '显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg: "没有记录"
			})
		});
		
		document.getElementById('topic-grid').innerHTML='';
		grid.render();
		ds.load({params:{start:0,limit:page_size}});
	}
	
        /*增加新数据*/
	var aform =  new Ext.FormPanel({
		id: 'add-form',
		formid: 'addform',
		labelWidth: 80, // label settings here cascade unless overridden
		method: 'POST',
		labelAlign: 'left',
		frame:true,
		bodyStyle: 'padding: 5px 5px 0',
		width :'auto',
		defaults: {
			anchor: '0',
			width: 90
		},
		//autowidth: 'true',
		buttonAlign:'left',
		defaultType: 'textfield',
		items: [
// 				{
//					xtype : 'textfield',
//					hidden : true,
//					hideLabel : true,
//					fieldLabel : 'ID',
//					name : 'funid'
//				},
		        {
                    id:'a_funname',
                    fieldLabel : '功能名称*',
		        	name : 'functionName',
		        	xtype: 'textfield',
		        	width: 100,
		        	listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
		        	allowBlank: false
		        },
		        {
                    id:'a_funcode',
                    fieldLabel : '功能编码*',
		        	name : 'functionCode',
		        	xtype: 'textfield',
		        	width: 100,
		        	allowBlank: false,
		        	listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
		        	blankText:'功能编码不允许为空'
		        },
		        {
                    id:'a_fundesc',
                    fieldLabel : '功能描述',
		        	name : 'memo',
		        	xtype: 'textarea',
		        	width: 100,
		        	height:60,
		        	maxLength:250,
		        	allowBlank: true
		        },
		        new QM.ui.TreeCombo({
     	        	id:'a_menutree',
     	        	fieldLabel : '所属菜单',
     	        	hiddenName: 'resourceId',
     	            xtype: 'treecombo',
     	            ignoreFolder: true,
     	    		lazyInit: false,
     	    		maxHeight: 270,
     	            tree: {
     	                root:nodes_cate2
     	            }
 			   }),
//                new Ext.form.ComboBox({
//                        id:'a_menuid',
//                        fieldLabel : '归属菜单',
//                        store : menu_store,
//                        hiddenName : 'resourceId',
//                        valueField : 'resourceId',
//                        displayField : 'resourceName',
//                        forceSelection : true,
//                        typeAhead : true,
//                        mode : 'local',
//                        triggerAction : 'all',
//                        selectOnFocus : true,
//                        width : 100,
//                        editable :true
//                }),
             new Ext.form.ComboBox({
                    id : 'a_delstatus',
                    store : status_store,
                    fieldLabel : '有效状态*',
                    hiddenName : 'status',
                    valueField : 'keyvalue',
                    displayField : 'keyname',
                    forceSelection : true,
                    typeAhead : true,
                    mode : 'local',
                    triggerAction : 'all',
                    selectOnFocus : true,
                    width : 40,
                    allowBlank : false,
                    editable :true,
                    value : 1
            })
	        ]
	});
	
	var addWindow = new Ext.Window({
		title: '增加功能点定义(带*号必填)',
		modal: true,
		closeAction: 'hide',
        autoScroll:true,
        height:winheight,
        width:winwidth,
        autoShow:true,
        buttons: [{
            text: '保存',
            handler: function(){
                    //表单验证通过
                    if (aform.form.isValid())
                    { 
                    	Ext.Ajax.request( {//校验编码重复
    						params:{"map['tableName']":"plat_function","map['codeColumnName']":"functionCode","map['codeValue']":Ext.getCmp("a_funcode").getValue().trim()},
    						method :'POST',
    						url :webPath+'plat/common_checkCodeRepeat.action',
    						success : function(form,action) {
    							var data = eval('(' + form.responseText + ')');
    							if(data['failure']==true) {
    								Ext.Msg.alert("添加失败","该功能编码已被使用,请更换其他编码！");
    							}else{
    								//--------------保存------------------------------
		                            //提交form
		                            aform.form.submit({
		                                    waitTitle:'提示',
		                                    waitMsg: '正在提交数据，请稍候...',
		                                    method: 'POST',
		                                    url: webPath+'plat/platFunction_addPlatFunction.action',
		                                    success: function(form, action){
		                                            var flag=action.result.msg;
		                                            addWindow.returnValue='SUCC'; 
		                                            Ext.Msg.alert('提示',flag,function(){
		                                            		Ext.getCmp('ptb').doRefresh();
		                                            		addWindow.hide();
		                                            		aform.form.reset();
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
        	text: '重置',
        	handler: function(){
        		aform.form.reset();
        	}
        },{
        	text: '取消',
        	handler: function(){
        		addWindow.hide();
        	}
        }]
	});
	addWindow.add(aform);
	
	
	
	/*数据修改*/
	var modiform =  new Ext.FormPanel({
		id: 'modi-form',
		formid: 'modiform',
		labelWidth: 80, // label settings here cascade unless overridden
		method: 'POST',
		labelAlign: 'left',
		frame:true,
		bodyStyle: 'padding: 5px 5px 0',
		width: 'auto',
		defaults: {
			anchor: '0',
			width: 90
		},
		//autowidth: 'true',
		buttonAlign:'left',
		defaultType: 'textfield',
		items: [
 				{
					xtype : 'textfield',
					hidden : true,
					hideLabel : true,
					fieldLabel : 'ID',
					name : 'functionId'
				},
			        {
                        id:'m_funname',
                        fieldLabel : '功能名称*',
			        	name : 'functionName',
			        	xtype: 'textfield',
			        	width: 100,
			        	listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
			        	allowBlank: false
			        },
			        {
                        id:'m_funcode',
                        fieldLabel : '功能编码*',
			        	name : 'functionCode',
			        	xtype: 'textfield',
			        	width: 100,
			        	disabled:true,
			        	listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
			        	allowBlank: false
			        },
			        {
	                    id:'m_fundesc',
	                    fieldLabel : '功能描述',
			        	name : 'memo',
			        	xtype: 'textarea',
			        	maxLength:250,
			        	width: 100,
			        	height: 60,
			        	allowBlank: true
			        },
			        new QM.ui.TreeCombo({
	     	        	id:'m_menutree',
	     	        	fieldLabel : '所属菜单',
	     	        	hiddenName: 'resourceId',
	     	        	value:25,
	     	            ignoreFolder: true,
	     	    		lazyInit: false,
	     	    		maxHeight: 270,
	     	            tree: {
	     	                root:nodes_cate3,
	     	                expand:true
	     	            }
//	     	            beforeBlur:function(){
//	     	        	   alert(sm.getSelected().get('resourceId'));
//	     	        	   this.setValue(sm.getSelected().get('resourceId'));
//	     	           }
	 			   }),
                    new Ext.form.ComboBox({
                            id : 'm_delstatus',
                            store : status_store,
                            fieldLabel : '有效状态*',
                            hiddenName : 'status',
                            valueField : 'keyvalue',
                            displayField : 'keyname',
                            forceSelection : true,
                            typeAhead : true,
                            mode : 'local',
                            triggerAction : 'all',
                            selectOnFocus : true,
                            width : 40,
                            allowBlank : false,
                            editable :true
                    })
		        ]
		        
		
	});
	var modiWindow = new Ext.Window({
		title: '修改功能点定义(带*号必填)',
		modal: true,
		closeAction: 'hide',
        autoScroll:true,
        height:winheight,
        width:winwidth,
        autoShow:true,
        buttons: [{
        	text: '保存',
        	handler: function()
            { 
                   // 表单验证通过
                   if (modiform.form.isValid())
                   {   
                       // 提交form
                	   modiform.form.submit({
                		   waitTitle:'提示',
                    	   waitMsg: '正在提交数据，请稍候...',
                    	   method: 'POST',
                    	   url: webPath+'plat/platFunction_updatePlatFunction.action',
                    	   success: function(form, action){
                    		   var flag=action.result.msg;
                    		   modiWindow.returnValue='SUCC'; 
                    		   Ext.Msg.alert('提示',flag,function(){
                    			   Ext.getCmp('ptb').doRefresh();
                    			   modiWindow.hide();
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
        		// alert('Cancel');
        	}
        }]
	});
	modiWindow.add(modiform);
	
	
	
//	loaddata(null);
	
});



