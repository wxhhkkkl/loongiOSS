Ext.onReady( function() {
	Ext.QuickTips.init();
	    var menuid = Ext.menuid;
	    var winwidth = 410; // 增加或修改窗体宽度
        var winheight = 280; // 增加或修改窗体高度
		
		var statusflag = 0,permissionflag=0;
	        
	    function reloadData() {
        	if(statusflag==1 &&permissionflag==1) {
        		loaddata(simple.form.getValues());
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
		//-----------------------------------级别
		var TypeStore5 = new Ext.data.SimpleStore({
		    fields : ['value', 'text'],
		    data : [['1', '1'], ['2', '2'], ['3', '3'], ['4', '4'], ['5', '5'], ['6', '6'], ['7', '7'], ['8', '8'], ['9', '9'], ['10', '10']]
		});
		// -------------------------------------------查询面板定义----------------------start-----------------------------//

		var simple = new Ext.FormPanel(
				{
					labelWidth :75, // label settings here cascade unless
					// overridden
					labelAlign :'center',
					frame :true,
					title :'查询',
					bodyStyle :'padding: 5px',
					defaults : {
						width :140,
						anchor :'0'
					},
					keys: ({//添加键盘监听，按enter键响应查询按钮
					    key: Ext.EventObject.ENTER,
					    fn: function() {
					        loaddata(simple.form.getValues());
					    },
					    scope: this
					}),
					autowidth :'true',
					buttonAlign :'left',
					items : [ {
	                    xtype :'panel',
					    layout:'column',
						items : [
							{
							    columnWidth: .33,
							    layout: 'form',
							    border: false,
							    items: [{
									name :'roleName',
									xtype :'textfield',
									fieldLabel: '角色名称',
									allowBlank :true
								}]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [{
									name :'roleCode',
									xtype :'textfield',
									fieldLabel: '角色编码',
									allowBlank :true
								}]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [new Ext.form.ComboBox( {
									store :status_store,
									hiddenName :'status',
									valueField :'keyvalue',
									displayField :'keyname',
									fieldLabel: '有效状态',
									forceSelection :true,
									typeAhead :true,
									mode :'local',
									triggerAction :'all',
									selectOnFocus :true,
									width :145,
									editable :false
								})]
							},
//							{
//								columnWidth: .33,
//								layout: 'form',
//								border: false,
//								items: [new Ext.form.ComboBox( {
//									store :status_store,
//									hiddenName :'status',
//									valueField :'keyvalue',
//									displayField :'keyname',
//									fieldLabel: '有效状态',
//									forceSelection :true,
//									typeAhead :true,
//									mode :'local',
//									triggerAction :'all',
//									selectOnFocus :true,
//									width :145,
//									editable :false
//								})]
//							},
//							{
//							    columnWidth: .33,
//							    layout: 'form',
//							    border: false,
//							    items: [{
//							        xtype: 'panel',
//							        layout: 'column',
//							        items: [{
//							            name: 'btn01',
//							            xtype: 'button',
//							            width: 60,
//							            id: 'medialocsearch',
//							            text: '查询',
//							            // disabled:
//							            // renderPermission('medialocsearch',permission_store),
//							            handler: function() {
//							                loaddata(simple.form.getValues());
//							            }
//							        },
//							        {
//							            name: 'rst01',
//							            xtype: 'button',
//							            // type : 'reset',
//							            width: 60,
//							            text: '重置',
//							            handler: function() {
//							                simple.form.reset();
//							            }
//							        }]
//							    }]
//							}
							{
								name :'btn01',
								xtype :'button',
								width :70,
								id :'cpmoviesearch',
								// disabled:
								// renderPermission('cpmoviesearch',permission_store),
								text :'查询',
								handler : function() {
										loaddata(simple.form.getValues());
								}
							},
							{
								xtype :'displayfield',
								width:20,
								value :' '
							},
							{
								name :'rst01',
								xtype :'button',
								// type : 'reset',
								width :70,
								text :'重置',
								handler : function() {
									simple.form.reset();
								}
							}]
					} ]
				});
		simple.render('formpanel');

		// -------------------------------------------查询面板定义----------------------end-----------------------------//

		var sm = new Ext.grid.CheckboxSelectionModel( {
			checkOnly :false,
			singleSelect :false
		});
		var cm = new Ext.grid.ColumnModel( [ new Ext.grid.RowNumberer(), sm, {
			header :"角色标识",
			width :120,
			dataIndex :'roleId',
			sortable :true,
			hidden :true
		}, {
			header :"角色名称",
			width :150,
			dataIndex :'roleName',
			sortable :true
		}, {
			header :"角色编码",
			width :150,
			dataIndex :'roleCode',
			sortable :true
		},{
			header :"所属组编号",
			dataIndex :'orgId',
			sortable :true,
		},
		{
			header :"角色描述",
			width :260,
			dataIndex :'memo',
			sortable :true
		},{
			header :"有效状态",
			width :100,
			dataIndex :'status',
			sortable :true,
			renderer :statusRender
		},/*{
			header :"角色所属组",
			width :100,
			dataIndex :'orgName',
			sortable :true
		},*/{
			header :"创建者",
			width :150,
			dataIndex :'creator',
			sortable :true
		},{
			header :"创建时间",
			width :200,
			dataIndex :'createTime',
			renderer:parseDate
		},{
			header :"角色等级",
			width :200,
			dataIndex :'role_gradeid',
			sortable :true
		} 
		]);
		cm.defaultSortable = true;
		
		function loaddata(obj) {
		
			var roleName = '' ;
			var roleCode = '' ;
			var status = '';
			if (obj != null) {
				roleName = obj['roleName'];
				roleCode = obj['roleCode'];
				status = obj['status'];
			}

			var ds = new Ext.data.Store( {
				baseParams : {
					roleName :roleName,
					roleCode :roleCode,
				    status :status
				},
				proxy :new Ext.data.HttpProxy( {
					method :'POST',
					url :webPath+'plat/platRole_queryPlatRole.action'
				}),
				reader :new Ext.data.JsonReader( {
					root :'data',
					totalProperty :'totalCount'
				}, 
				[ 'roleId','roleName','roleCode','memo', 'creator', 'status',
					 'createTime','orgName' ,'orgId','role_gradeid'])
			});

			var grid = new Ext.grid.GridPanel(
					{
						el :'topic-grid',
						ds :ds,
						sm :sm,
						cm :cm,
						autowidth :'true',
						height :document.body.clientHeight - simple.getHeight(),
						title :'角色定义管理',
						tbar : [
								{
									width :80,
									type :'button',
									iconCls :'silk-add',
									text :'增加',
									id :'role_add',
						//			disabled:renderPermission('role_add',permission_store),
									handler : function(item) {
										addWindow.show();
									}
								},
								{
									xtype :'tbseparator'
								},
								{
									width :80,
									type :'button',
									iconCls :'silk-application-edit',
									text :'修改',
									id :'role_modify',
//									disabled:renderPermission('role_modify',permission_store),
									handler : function(item) {
									    var selArray = sm.getSelections();
										if (selArray.length == 1) {
											Ext.getCmp("modi-form").getForm().loadRecord(sm.getSelected());
											//Ext.getCmp('combotreea').tree.loader.dataUrl = webPath+'plat/platOrg_getPlatOrgTree.action';
											modiWindow.show();
											Ext.form.ComboBox.superclass.setValue.call(Ext.getCmp('combotreea'), sm.getSelected().get('orgName'));
											Ext.getCmp('combotreea').hiddenField.value = sm.getSelected().get('orgId');
											
										} else {
											Ext.Msg.alert('警告', '请选择1条数据！');
										}
									}
								},
								{
									xtype :'tbseparator'
								},
								{
									width :80,
									type :'button',
									iconCls :'silk-delete',
									text :'删除',
									id :'role_delete',
//									disabled:renderPermission('role_delete',permission_store),
									handler : function(item) {
									if(sm.hasSelection()){
									Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
										if (button == 'yes') {
											var selArray = sm.getSelections();
											var ids = '' ;
											for ( var i = 0; i < selArray.length; i++) {
												ids += selArray[i]['data']['roleId'];
												if (i < (selArray.length - 1)) {
													ids += ',';
												}
											}
											Ext.Ajax.request( {
												        params:{delIds:ids},
														method :'post',
														url :webPath+'plat/platRole_deletePlatRole.action',
														success : function(form,action) {
															var data = eval('(' + form.responseText + ')');
															Ext.Msg.alert('删除结果',data['msg']);
															Ext.getCmp('ptb').doRefresh();
														},
														failure : function(form,action) {
														}
													});
										}
										;
										if (button == 'no') {
											// Ext.Msg.alert('提示',
											// '取消操作');
										}
										;
									});}else{
										Ext.Msg.alert('提示','请选择数据！');
									}
									}
								} ],
						bbar :new Ext.PagingToolbar( {
							id :'ptb',
							pageSize :page_size,
							store :ds,
							displayInfo :true,
							displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
							emptyMsg :"没有记录"
						})
					});

			document.getElementById('topic-grid').innerHTML = '';
			grid.render();
			ds.load( {
				params : {start :0,limit :page_size
				}
			});
		}

		/* 增加新数据 */
		var aform = new Ext.FormPanel( {
			id :'add-form',
			formid :'addform',
			labelWidth :100, // label settings here cascade unless overridden
			method :'POST',
			labelAlign :'left',
			frame :true,
			bodyStyle :'padding: 5px 5px 0',
			width :'auto',
			defaults : {
				anchor :'0',
				width :90
			},
			autowidth: true,
			buttonAlign :'center',
			defaultType :'textfield',
			items : [  
			{
				fieldLabel :'角色名称*',
				name :'roleName',
				id :'a_rolename',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank :false
			},
            {
				fieldLabel :'角色编码*',
				name :'roleCode',
				id :'a_rolecode',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank :false
			},
			/* {
		         id : "orgId",
		         xtype : "hidden",
		         name: "orgId"
	         },*/
			 {
				fieldLabel :'角色所属组',
				name :'orgId',
				id :'a_orgId',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank :false
			},
			new Ext.form.ComboBox( {
				id :'a_delstatus',
				store :status_store,
				fieldLabel :'有效状态',
				hiddenName :'status',
				valueField :'keyvalue',
				displayField :'keyname',
				forceSelection :true,
				typeAhead :true,
				value:1,
				mode :'local',
				triggerAction :'all',
				selectOnFocus :true,
				width :40,
				allowBlank :false,
				editable :false
			}),
			 new Ext.form.ComboBox( {
					id :'u_role_grade',
					store :TypeStore5,
					fieldLabel :'角色级别',
					hiddenName :'role_gradeid',
					valueField :'value',
					displayField :'text',
					forceSelection :true,
					typeAhead :true,
					value:10,
					mode :'local',
					triggerAction :'all',
					selectOnFocus :true,
					width :40,
					allowBlank :false,
					editable :false
				}),
			
			/* { 
                id : 'combotree_role', 
                xtype : 'combotree', 
                fieldLabel : '角色所属组', 
                selectNodeModel:'all', // 只有选叶子时，才设置值
                allowBlank : true, 
                height : 120,
                width : 280,
                tree : { 
                       xtype:'treepanel', 
                       rootVisible : false, 
                       autoScroll : true, 
                       firstLoad : true, 
                       loadingText : '加载中...', 
                       loader : new Ext.tree.TreeLoader(), 
                       root : new Ext.tree.AsyncTreeNode({ expanded:true }),
                       listeners : { 
                       'beforeload' : function(node) { 
                       	this.loader.dataUrl = webPath+'plat/platOrg_getPlatOrgTree.action';
                       } 
                       } 
                     }, 
                     listeners:{   
                                beforeselect: function(comboxtree,newNode,oldNode){
                                        },   
                                select: function(comboxtree,newNode,oldNode){// 选择树结点设值之后的事件
                                	           Ext.getCmp('orgId').setValue(newNode.id);
                                        },   
                                afterchange: function(comboxtree,newNode,oldNode){
                                        }   
                          }   
             },*/
			new Ext.form.TextArea( {
				height :60,
				fieldLabel :"角色描述",
				id :'a_roledesc',
				name :"memo",
				labelSeparator :":"
			})
			]
		});

		var addWindow = new Ext.Window( {
			title :'增加角色定义(带*号必填)',
			modal :true,
			closeAction :'hide',
			autoScroll :true,
			height :winheight,
			width :winwidth,
			autoShow :true,
			buttons : [ {
				text :'保存',
				handler : function() {
					// 表单验证通过
				if (aform.form.isValid()) {
					Ext.Ajax.request( {//校验编码重复
						params:{"map['tableName']":"plat_role","map['codeColumnName']":"roleCode","map['codeValue']":Ext.getCmp("a_rolecode").getValue().trim()},
						method :'POST',
						url :webPath+'plat/common_checkCodeRepeat.action',
						success : function(form,action) {
							var data = eval('(' + form.responseText + ')');
								//--------------保存------------------------------
								aform.form.submit( {
									waitTitle :'提示',
									waitMsg :'正在提交数据，请稍候...',
									method :'POST',
									url :webPath+'plat/platRole_addPlatRole.action',
									success : function(form, action) {
										var flag = action.result.msg;
							//			addWindow.returnValue = 'SUCC';
										Ext.Msg.alert('提示', flag, function() {
											Ext.getCmp('ptb').doRefresh();
											addWindow.hide();
											aform.form.reset();
										});
				
									},
									failure : function(form, action) {
										var flag = action.result.msg;
										Ext.Msg.alert('提示', flag);
				
									}
								});
								//--------------保存结束------------------------------
							
						}
					});
			}
		}
			}, {
				text :'重置',
				handler : function() {
					aform.form.reset();
				}
			}, {
				text :'取消',
				handler : function() {
					addWindow.hide();
				}
			} ]
		});
		addWindow.add(aform);

		/* 数据修改 */
		var modiform = new Ext.FormPanel( {
			id :'modi-form',
			formid :'modiform',
			labelWidth :100, // label settings here cascade unless overridden
			method :'POST',
			labelAlign :'left',
			frame :true,
			bodyStyle :'padding: 5px 5px 0',
			width :'auto',
			defaults : {
				anchor :'0',
				width :90
			},
			// autowidth: 'true',
			buttonAlign :'left',
			defaultType :'textfield',
			items : [ {
				xtype :'textfield',
				hidden :true,
				hideLabel :true,
				fieldLabel :'ID',
				name :'roleId'
			}, {
				fieldLabel :'角色名称*',
				name :'roleName',
				id :'m_rolename',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank :false
			},{
				fieldLabel :'角色编码*',
				name :'roleCode',
				id :'m_rolecode',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank :false
			},
			 {
				fieldLabel :'角色所属组',
				name :'orgId',
				id :'m_orgId',
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				allowBlank :false
			},
			new Ext.form.ComboBox( {
				id :'m_role_grade',
				store :TypeStore5,
				fieldLabel :'角色级别',
				hiddenName :'role_gradeid',
				valueField :'value',
				displayField :'text',
				forceSelection :true,
				typeAhead :true,
				value:10,
				mode :'local',
				triggerAction :'all',
				selectOnFocus :true,
				width :40,
				allowBlank :false,
				editable :false
			}), new Ext.form.ComboBox( {
				id :'m_delstatus',
				store :status_store,
				fieldLabel :'有效状态',
				hiddenName :'status',
				valueField :'keyvalue',
				displayField :'keyname',
				forceSelection :true,
				typeAhead :true,
				mode :'local',
				triggerAction :'all',
				selectOnFocus :true,
				width :40,
				allowBlank :false,
				editable :false
			}),/*{ 
                id : 'combotreea', 
                xtype : 'combotree', 
                fieldLabel : '角色所属组', 
                selectNodeModel:'all', // 只有选叶子时，才设置值
                allowBlank : true, 
                height : 120,
                width : 280,
                hiddenName:'orgId',
                tree : { 
                       xtype:'treepanel', 
                       rootVisible : false, 
                       autoScroll : true, 
                       firstLoad : true, 
                       loadingText : '加载中...', 
                       loader : new Ext.tree.TreeLoader(), 
                       root : new Ext.tree.AsyncTreeNode({ expanded:true }),
                       listeners : { 
                       'beforeload' : function(node) { 
                      	
                       } 
                       } 
                     }
                    
            },*/
			new Ext.form.TextArea( {
				height :60,
				fieldLabel :"角色描述",
				id :'m_roledesc',
				name :"memo",
				labelSeparator :":"
			}) ]

		});
		var modiWindow = new Ext.Window( {
			title :'修改角色定义',
			modal :true,
			closeAction :'hide',
			autoScroll :true,
			height :winheight,
			width :winwidth,
			autoShow :true,
			buttons : [ {
				text :'保存',
				handler : function() {
					// 表单验证通过
				if (modiform.form.isValid()) {
					// 提交form
				modiform.form.submit( {
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url :webPath+'plat/platRole_updatePlatRole.action',
					success : function(form, action) {
						var flag = action.result.msg;
			//			modiWindow.returnValue = 'SUCC';
						Ext.Msg.alert('提示', flag, function() {
							Ext.getCmp('ptb').doRefresh();
							modiWindow.hide();
							// modiform.form.reset();
							});
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);

					}
				});
			}
		}

			}, {
				text :'取消',
				handler : function() {
					modiWindow.hide();
			}
			} ]
		});
		modiWindow.add(modiform);
		
//		loaddata(null);

});
