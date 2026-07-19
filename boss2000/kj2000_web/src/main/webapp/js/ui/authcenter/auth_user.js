Ext.onReady( function() {
	Ext.QuickTips.init();
	var menuid = Ext.menuid;
	var winwidth = 400;// 增加或修改窗体宽度
	var winheight = 442;// 增加或修改窗体高度
		
        var statusflag = 0,genderflag = 0,permissionflag = 0;
        //所有的数据store的falg都为1时才显示查询数据
        function reloadData() {
        	if(statusflag==1 && genderflag==1 && permissionflag ==1) {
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
	   
		 //用户类型
		var usertype_store = new Ext.data.Store({ 
		    baseParams:{keyvalue:'usertype'},   //要请求的字典项编码
			fields : ['keyvalue','keyname'], 
			proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
			reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
		 });
		 usertype_store.load();
		 
		 //所有组织信息
//		var agents_store = getAgent();
//		 agents_store.load();
		 
		 //所有广告主信息
//		var advertisers_store = getAdvertiser();
//		 advertisers_store.load();
		 
		var gender_store = new Ext.data.Store({ 
		//	autoLoad: true,
			fields : ['keyvalue', 'keyname'], 
			baseParams:{keyvalue:'gender'},   //要请求的字典项编码
			proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
			reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
		}); 
		gender_store.load({
			callback: function(records, options, success){
				genderflag = 1;
				reloadData();
			}
		}); 
		
		function genderRender(value) {
			var index = gender_store.find('keyvalue', value);
		    return gender_store.getAt(index)?gender_store.getAt(index).get('keyname'):'';
		}
		
		//用户类别
		function typeRender(value){
			status_arr=usertype_store.data;		
			return getkeyname(status_arr, value);
		}	
	    
//		 //关联状态
//	   	function linkedRender(value,cellmeta,record){
//	   		var type = record.data["type"];
//			if(type == 2 && value != '') {
//				var index = agents_store.find('agentno', value);
//		    	return agents_store.getAt(index)?agents_store.getAt(index).get('agentname'):'';
//			}else if(type == 3 && value != ''){
//				var index = advertisers_store.find('adverno', value);
//		    	return advertisers_store.getAt(index)?advertisers_store.getAt(index).get('advername'):'';
//			}else{
//				return ''; 
//			}
//	   	}
//		 var user_org = new Ext.tree.TreeLoader({
//				dataUrl : webPath+'plat/platOrg_getPlatOrgTree.action',
//				baseParams : {
//					
//				}
//			});
//	     var nodes_org = new Ext.tree.AsyncTreeNode({
//				loader : user_org,
//				expanded : false
//			}); 

		Ext.apply(Ext.form.VTypes, {
			password : function(val, field) {
				if (field.initialPassField) {
					var pwd = Ext.getCmp(field.initialPassField);
					return (val == pwd.getValue());
				}
				return true;
			},
			passwordText :"两次密码不一致，请确认"
		});

		// -------------------------------------------查询面板定义----------------------start-----------------------------//

		var simple = new Ext.FormPanel({
					labelWidth :75, // label settings here cascade
					// unless overridden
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
					autowidth :true,
					buttonAlign :'left',
					items : [{
		                 	xtype :'panel',
						    layout:'column',
							items : [
								{
								    columnWidth: .33,
								    layout: 'form',
								    border: false,
								    items: [{
										name :'username',
										xtype :'textfield',
										fieldLabel: '用户帐户',
										allowBlank :true
									}]
								},
								{
									columnWidth: .33,
									layout: 'form',
									border: false,
									items: [{
										name :'realname',
										xtype :'textfield',
										fieldLabel: '用户姓名',
										allowBlank :true
									}]
								},
								{
									columnWidth: .33,
									layout: 'form',
									border: false,
									items: [new Ext.form.ComboBox( {
										id:'status_id',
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
										emptyText :'请选择',
										enableKeyEvents :true,
							//			resizable :false,
										width :145
									})]
								},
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
								} ]
							} ]
				});
		simple.render('formpanel');

		// -------------------------------------------查询面板定义----------------------end-----------------------------//

		var sm = new Ext.grid.CheckboxSelectionModel( {
			checkOnly :false,
			singleSelect :false
		});
		var cm = new Ext.grid.ColumnModel( [ new Ext.grid.RowNumberer(), sm, {
			header :"用户标识",
			width :100,
			dataIndex :'userId',
			hidden :true,
			sortable :true
		}, {
			header :"用户帐号",
			width :100,
			dataIndex :'username',
			sortable :true
		}, {
			header :"用户姓名",
			width :100,
			dataIndex :'realName',
			sortable :true
		}, {
			header :"性别",
			width :80,
			dataIndex :'gender',
			sortable :true,
			renderer :genderRender
		}, {
			header :"用户类别",
			width :80,
			dataIndex :'type',
			sortable :true,
			renderer :typeRender
		}, /*{
			header :"用户类别名称",
			width :80,
			dataIndex :'linkedId',
			sortable :true,
			renderer :linkedRender
		},*/ {
			header :"用户职位",
			width :100,
			dataIndex :'position',
			sortable :true
//		renderer :renderDept
		}, {
			header :"用户电话号码",
			width :150,
			dataIndex :'userTel',
			sortable :true
		}, {
			header :"用户邮箱",
			width :150,
			dataIndex :'userEmail',
			sortable :true
		}, {
			header :"所属组",
			width :100,
			dataIndex :'orgName',
			sortable :true
		}, {
			header :"创建者",
			width :100,
			dataIndex :'creator',
			sortable :true
		},
		{
			header :"创建时间",
			width :150,
			dataIndex :'createTime',
			sortable :true,
			renderer:parseDate
		}, {
			header :"帐户状态",
			width :80,
			dataIndex :'status',
			sortable :true,
			renderer :statusRender
		} ]);
		cm.defaultSortable = true;

		function loaddata(obj) {
			var username = '';
			var realname = '';
			var status = '';
			if (obj != null) {
				username = obj['username'];
				realname = obj['realname'];
				status = obj['status'];
			}

			var ds = new Ext.data.Store( {
				baseParams : {
				    username :username,
					realName :realname,
			        status :status 
				},
				proxy :new Ext.data.HttpProxy( {
					method :'POST',
					url :webPath+'plat/platUser_queryPlatUser.action'
				}),
				reader :new Ext.data.JsonReader( {
					root :'data',
					totalProperty :'totalCount'
				}, [ 'orgId', 'position','createTime', 'username', 'status',
						'userTel', 'userId', 'gender', 'realName',
						'userEmail', 'creator' ,'orgName','type','linkedId'	])
			});

			var grid = new Ext.grid.GridPanel(
					{
						el :'topic-grid',
						ds :ds,
						sm :sm,
						cm :cm,
				//		autowidth :'true',
						width:document.body.clientWidth,
						height :document.body.clientHeight - simple.getHeight(),
						title :'系统用户信息',
						tbar : [
								{
									width :80,
									type :'button',
									iconCls :'silk-add',
									text :'增加',
									id: 'user_add',//权限code
//									disabled:renderPermission('user_add',permission_store),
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
									id: 'user_modify',//权限code
//									disabled:renderPermission('user_modify',permission_store),
									handler : function(item) {
									    var selArray = sm.getSelections();
										if (selArray.length == 1) {
										//	Ext.getCmp("modi_form").getForm().reset();
											Ext.getCmp("modi_form").getForm().loadRecord(sm.getSelected());
											Ext.getCmp('combotreea').tree.loader.dataUrl = webPath+'plat/platOrg_getPlatOrgTree.action';
											modiWindow.show();
	                                		Ext.form.ComboBox.superclass.setValue.call(Ext.getCmp('combotreea'), sm.getSelected().get('orgName'));
	                                		Ext.getCmp('combotreea').hiddenField.value = sm.getSelected().get('orgId');
//	                                		Ext.getCmp('m_agent').disable();
//								 			Ext.getCmp('m_advertiser').disable();
//	                                		if(sm.getSelected().get("type") == '2'){ //代理用户
//	                                			if(sm.getSelected().get('linkedId') != '0'){
//	                                			 	Ext.getCmp('m_agent').setValue(sm.getSelected().get('linkedId'));
//	                                			 }
//	                                			 Ext.getCmp('m_advertiser').setValue('');
//				                    			 Ext.getCmp('m_agent').enable();
//								 			}else if(sm.getSelected().get('type') == '3') { //广告主用户
//								 				if(sm.getSelected().get('linkedId') != '0'){
//								 					Ext.getCmp('m_advertiser').setValue(sm.getSelected().get('linkedId'));
//								 				}
//								 				 Ext.getCmp('m_agent').setValue('');
//								 				Ext.getCmp('m_advertiser').enable();
//								 			} else {
//								 				 Ext.getCmp('m_advertiser').setValue('');
//								 				  Ext.getCmp('m_agent').setValue('');
//								 			}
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
									id :'user_delete',// 权限code
//									disabled:renderPermission('user_delete',permission_store),
									handler : function(item) {
									if( sm.hasSelection()){
										Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
															if (button == 'yes') {
																var selArray = sm.getSelections();
																var ids = '';
																for ( var i = 0; i < selArray.length; i++) {
																	ids += selArray[i]['data']['userId'];
																	if (i < (selArray.length - 1)) {
																		ids += ',';
																	}
																	if(selArray[i]['data']['username']=='admin'){
																		Ext.Msg.alert('警告','不能删除admin帐号!');
																		return;
																	}
																}
																
																Ext.Ajax.request( {
																	        params:{delIds:ids},
																			method :'post',
																			url :webPath+'plat/platUser_deletePlatUser.action',
																			success : function(form,action) {
																				var data = eval('(' + form.responseText + ')');
																				Ext.Msg.alert('删除结果',data['msg']);
																				 Ext.getCmp('ptb').doRefresh();
																			},
																			failure : function(form,action) {
																			}
																		});
															} 
															
															if (button == 'no') {
																// Ext.Msg.alert('提示',
																// '取消操作');
															}
															;
														});
										}else{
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
				params : {
					start :0,
					limit :page_size
				}
			});
		}
		

		/* 增加新数据 */
		var aform = new Ext.FormPanel(
				{
					id :'add-form',
					formid :'addform',
					labelWidth :100, // label settings here cascade
					// unless overridden
					method :'POST',
					labelAlign :'left',
					frame :true,
					bodyStyle :'padding: 5px 5px 0',
				//	width :470,
					defaults : {
						anchor :'0',
						width :90
					},
					// autowidth: 'true',
					buttonAlign :'left',
					defaultType :'textfield',
					items : [
							{
								xtype :'textfield',
								hidden :true,
								hideLabel :true,
								fieldLabel :'ID',
								name :'userid'
							},
							{
								fieldLabel :'用户登录名*',
								id :'a_username',
								name :'username',
								maxLength:30,
								maxLengthText:"最大长度为30",
								allowBlank :false,
								blankText :'用户登录名不允许为空',
								listeners : {
									blur : function(obj) {
									  obj.setValue(obj.getValue().trim());
									  var uname = Ext.getCmp('a_username').getValue();
									   if(uname.trim()!='') {
										Ext.Ajax.request( {
											params:{username:uname},
											method :'POST',
											url :webPath+'plat/platUser_checkUsername.action',
											success : function(form,action) {
												var data = eval('(' + form.responseText + ')');
												if(data['success']==true) {
												    Ext.getCmp('usernamecheck').setValue('1');
												    Ext.getCmp('usernamehit').setValue('<font color="green">' + data['msg'] + '</font>');
												}else{
													Ext.getCmp('usernamecheck').setValue('0');
													Ext.getCmp('usernamehit').setValue('<font color="red">' + data['msg'] + '</font>');
												} 
											},
											failure : function(form,action) {
							
											}
										});
							           }	
									}
								}
							},
							{
								xtype :'compositefield',
								hideLabel :true,
								items : [ {
									xtype :'displayfield',
									id :'usernamehit',
									name :'usernamehit',
									value :'请输入用户名'
								}, {
									xtype :'hidden',
									id :'usernamecheck',
									name :'usernamecheck',
									value :'0'
								} ]
							},
							new Ext.ux.PasswordMeter( {
								fieldLabel :'用户密码*',
								id :'a_password',
								name :'password',
								inputType :'password',
								minLength :6,
								allowBlank :false,
								listeners : {
									'blur' : function(field){
										field.setValue(field.getValue().trim());
									}
								},
								blankText :'密码不能为空'
							}),

							{
								fieldLabel :'确认密码*',
								id :'a_vpassword',
								name :'vpassword',
								inputType :'password', // 密码
								minLength :6,
								allowBlank :false,
								listeners : {
									'blur' : function(field){
										field.setValue(field.getValue().trim());
									}
								},
								blankText :'用户密码不允许为空',
								vtype :'password',
								initialPassField :'a_password'
							},

							{
								fieldLabel :'真实姓名*',
								id :'a_realname',
								name :'realName',
								listeners : {
									'blur' : function(field){
										field.setValue(field.getValue().trim());
									}
								},
								maxLength:50,
								maxLengthText:"最大长度为50",
								allowBlank :false
							},
							{
					         id : "orgId",
					         xtype : "hidden",
					         name: "orgId"
				            },
							new Ext.form.ComboBox( {
								id :'a_gender',
								store :gender_store,
								fieldLabel :'性别*',
								hiddenName :'gender',
								valueField :'keyvalue',
								displayField :'keyname',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								editable :false,
								allowBlank :false
							}),new Ext.form.ComboBox( {
								id :'a_type',
								store :usertype_store,
								fieldLabel :'用户类别*',
								hiddenName :'type',
								valueField :'keyvalue',
								displayField :'keyname',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								width :70,
								allowBlank :false,
								editable :true/*,
								listeners:{
								select: function(obj){
								 	if(Ext.getCmp('a_type').getValue() == '2'){ //代理用户
				                      Ext.getCmp('a_agent').enable();
				                      Ext.getCmp('a_advertiser').disable();
								 	}else if(Ext.getCmp('a_type').getValue() == '3') { //广告主用户
								 	  Ext.getCmp('a_advertiser').enable();
								 	  Ext.getCmp('a_agent').disable();
								 	} else if(Ext.getCmp('a_type').getValue() == '1'){//普通用户
								 		Ext.getCmp('a_agent').disable();
								 		Ext.getCmp('a_advertiser').disable();
								 	}
								 }
								}	*/
							}),
							/*new Ext.form.ComboBox( {
								id :'a_agent',
								store :agents_store,
								fieldLabel :'组织用户',
								emptyText : '用户类别为组织用户时选择',
								hiddenName :'agentId',
								valueField :'agentno',
								displayField :'agentname',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								width :70,
								disabled:true,
								editable :true,	
								listeners:{
									select:function(obj){
										Ext.getCmp('linked_id').setValue(Ext.getCmp('a_agent').getValue());
									}
								}
							}),
							new Ext.form.ComboBox( {
								id :'a_advertiser',
								store :advertisers_store,
								fieldLabel :'广告主用户',
								emptyText : '用户类别为广告主用户时选择',
								hiddenName :'adverId',
								valueField :'adverno',
								displayField :'advername',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								width :70,
								disabled:true,
								editable :true,	
								listeners:{
									select:function(obj){
										Ext.getCmp('linked_id').setValue(Ext.getCmp('a_advertiser').getValue());
									}
								}
							}),*/
							 {
				              xtype : 'combotree', 	
                              id : 'combotree_orgchecksetting', 
                              fieldLabel : '用户所属组*', 
                              selectNodeModel:'all', // 只有选叶子时，才设置值
                              allowBlank : false, 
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
                                                         // Ext.getCmp("combotree_orgchecksetting").setValue(newNode.id);
                                              	           Ext.getCmp('orgId').setValue(newNode.id);
                                                      },   
                                              afterchange: function(comboxtree,newNode,oldNode){
                                                      }   
                                        }   
                            },
							{
								fieldLabel :'用户职位',
								id :'a_position',
								name :'position',
								allowBlank :true
							},
							{
								fieldLabel :'用户电话号码',
								id :'a_userTel',
								name :'userTel',
								regex:/(^(1(3|4|5|7|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
								regexText:'请输入正确的电话号码',
								emptyText:"电话号码中带区号请用'-'分隔",
								allowBlank :true
							}, {
								fieldLabel :'用户邮箱',
								id :'a_email',
								name :'userEmail',
								vtype :'email'
							},  
							new Ext.form.ComboBox( {
								id :'a_status',
								store :status_store,
								fieldLabel :'有效状态*',
								hiddenName :'status',
								valueField :'keyvalue',
								displayField :'keyname',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								editable :false,
								allowBlank :false,
								value :1
							}),
							{
								xtype:'hidden',
								id:'linked_id',
								name:'linkedId'
							}
							]
				});

		var addWindow = new Ext.Window( {
			title :'增加账户(带*号必填)',
			modal :true,
			closeAction :'hide',
			autoScroll :true,
			height :'auto',
			width :winwidth,
			autoShow :true,
			buttons : [ {
				text :'保存',
				handler : function() {
			    // 表单验证通过
				if (aform.form.isValid()) {
					if (Ext.getCmp('usernamecheck').getValue() == '0') {
						Ext.Msg.alert('提示', '用户名已经存在，请更换！');
						return;
					}
					var pw = Ext.getCmp('a_password').getValue();
					if (pwCheck(pw)) { // 判断密码设置是否过于简单
					Ext.Msg.alert('警告', '为了保护帐户安全，请您不要设置过于简单的密码！！', function() {
						return false;
					});
				} else {
					aform.form.submit( {
						submitEmptyText:false,
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url :webPath+'plat/platUser_addPlatUser.action',
						success : function(form, action) {
							var flag = action.result.msg;
							addWindow.returnValue = 'SUCC';
							Ext.Msg.alert('提示', flag, function() {
									addWindow.hide();
									aform.form.reset();
									Ext.getCmp('ptb').doRefresh();
								});

						},
						failure : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag);

						}
					});
				}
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

		function pwCheck(password) {
			// var pw = Ext.getCmp('a_password').getValue();
			var regx = /^[a-z]{6,}$|^\d{6,}$|^[A-Z]{6,}$/; // 校验密码是否简单，判断依据：非纯数字或字母
			if (regx.exec(password)) {
				return true;
			} else {
				return false;
			}

		}

		/* 数据修改 */
		var modiform = new Ext.FormPanel( {
			id :'modi_form',
			formid :'modiform',
			labelWidth :100, // label settings here cascade unless
			// overridden
			method :'POST',
			labelAlign :'left',
			frame :true,
			bodyStyle :'padding: 5px 5px 0',
	//		width :470,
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
				name :'userId'
			}, {
				fieldLabel :'用户登录名*',
				id :'m_username',
				name :'username',
				maxLength:30,
				maxLengthText:"最大长度为30",
				allowBlank :false,
				listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
				blankText :'用户登录名不允许为空',
				allowBlank :false,
				readOnly :true
			}, new Ext.ux.PasswordMeter( {
				fieldLabel :'用户密码*',
				id :'m_password',
				name :'password',
				inputType :'password',
				minLength :6,
				allowBlank :true,
				emptyText :'不输入视为不修改密码'
			}),
					{
						fieldLabel :'确认密码*',
						id :'m_vpassword',
						name :'vpassword',
						inputType :'password', // 密码
						minLength :6,
						// maxLength : 32,
						allowBlank :true,
						emptyText :'不输入视为不修改密码',
						vtype :'password',
						initialPassField :'m_password'
					}, {
						fieldLabel :'真实姓名*',
						id :'m_realname',
						name :'realName',
						listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
						maxLength:50,
						maxLengthText:"最大长度为50",
						allowBlank :false
					},
					new Ext.form.ComboBox( {
						id :'m_gender',
						store :gender_store,
						fieldLabel :'性别*',
						hiddenName :'gender',
						valueField :'keyvalue',
						displayField :'keyname',
						forceSelection :true,
						typeAhead :true,
						mode :'local',
						triggerAction :'all',
						selectOnFocus :true,
						editable :false,
						allowBlank :false
					}), new Ext.form.ComboBox( {
								id :'m_type',
								store :usertype_store,
								fieldLabel :'用户类别*',
								hiddenName :'type',
								valueField :'keyvalue',
								displayField :'keyname',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								width :70,
								allowBlank :false,
								editable :true/*,
								listeners:{
								select: function(obj){
								 	if(Ext.getCmp('m_type').getValue() == '2'){ //代理用户
				                      Ext.getCmp('m_agent').enable();
				                      Ext.getCmp('m_advertiser').disable();
				                      Ext.getCmp('m_advertiser').setValue('');
								 	}else if(Ext.getCmp('m_type').getValue() == '3') { //广告主用户
								 	  Ext.getCmp('m_advertiser').enable();
								 	  Ext.getCmp('m_agent').disable();
								 	  Ext.getCmp('m_agent').setValue('');
								 	} else if(Ext.getCmp('m_type').getValue() == '1'){//普通用户
								 		Ext.getCmp('m_agent').disable();
								 		Ext.getCmp('m_advertiser').disable();
								 	}
								 }
								}	*/
							}),
							new Ext.form.ComboBox( {
								id :'m_agent',
								store :agents_store,
								fieldLabel :'组织用户',
								emptyText : '用户类别为组织用户时选择',
								hiddenName :'agentId',
								valueField :'agentno',
								displayField :'agentname',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								width :70,
								disabled:true,
								editable :true,		
								listeners:{
									select:function(obj){
										Ext.getCmp('m_linked').setValue(Ext.getCmp('m_agent').getValue());
									}
								}
							}),
							new Ext.form.ComboBox( {
								id :'m_advertiser',
								store :advertisers_store,
								fieldLabel :'广告主用户',
								emptyText : '用户类别为广告主用户时选择',
								hiddenName :'advertiserId',
								valueField :'adverno',
								displayField :'advername',
								forceSelection :true,
								typeAhead :true,
								mode :'local',
								triggerAction :'all',
								selectOnFocus :true,
								width :70,
								disabled:true,
								editable :true,	
								listeners:{
									select:function(obj){
										Ext.getCmp('m_linked').setValue(Ext.getCmp('m_advertiser').getValue());
									}
								}
							}),
					{ 
                              id : 'combotreea', 
                              xtype : 'combotree', 
                              fieldLabel : '用户所属组*', 
                              selectNodeModel:'all', // 只有选叶子时，才设置值
                              allowBlank : false, 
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
                         //            	this.loader.dataUrl = webPath+'plat/platOrg_getPlatOrgTree.action';
                                    	
                                     } 
                                     } 
                                   }
                                  
                     },
					{
						fieldLabel :'用户职位',
						id :'m_position',
						name :'position',
						allowBlank :true
					}, 
					{
						fieldLabel :'用户电话号码',
						id :'m_mobile',
						name :'userTel',
						regex:/(^(1(3|4|5|7|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
						regexText:'请输入正确的电话号码',
						emptyText:"电话号码中带区号请用'-'分隔",
						allowBlank :true
					}, {
						fieldLabel :'用户邮箱',
						id :'m_email',
						name :'userEmail',
						vtype :'email'
					},
					new Ext.form.ComboBox( {
						id :'m_status',
						store :status_store,
						fieldLabel :'有效状态*',
						hiddenName :'status',
						valueField :'keyvalue',
						displayField :'keyname',
						forceSelection :true,
						typeAhead :true,
						mode :'local',
						triggerAction :'all',
						selectOnFocus :true,
						editable :false,
						allowBlank :false
					}),{
						xtype:'hidden',
						id:'m_linked',
						name:'linkedId'
					}
					]

		});
		var modiWindow = new Ext.Window( {
			title :'修改账户信息(带*号不能为空)',
			modal :true,
			closeAction :'hide',
			autoScroll :true,
			height :'auto',
			width :winwidth,
			autoShow :true,
			buttons : [ {
				text :'保存',
				handler : function() {
					// 表单验证通过
				if (modiform.form.isValid()) {
					var pw = Ext.getCmp('m_password').getValue();
					if (pwCheck(pw)) { // 判断密码设置是否过于简单
					Ext.Msg.alert('警告', '为了保护帐户安全，请您不要设置过于简单的密码！！', function() {
						return false;
					});
				} else {
					// 提交form
					modiform.form.submit( {
						submitEmptyText:false,
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url :webPath+'plat/platUser_updatePlatUser.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								Ext.getCmp('ptb').doRefresh();
								modiWindow.hide();
							});
						},
						failure : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('失败', flag);

						}
					});
				}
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
	});
