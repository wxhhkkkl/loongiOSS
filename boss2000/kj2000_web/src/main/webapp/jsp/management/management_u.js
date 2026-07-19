var winwidth = 350; // 增加或修改窗体宽度
var orgid_globle = '';//组织id
var orgname_globle = '';//组织名称
var c_width = '';
var c_height = '';
var  user_nextPageType ='';
var user_cur_Id='';
var flag1='';
var ss = "";
//===========角色store 开始============
//加载编号
var teminal_store = new Ext.data.Store({ 
	fields : ['roleid', 'rolename','roleCode'], 
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/orgUser_findRoleInfo.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['roleid','rolename','roleCode'])
});
teminal_store.load();
//===========角色store 结束============
//=======================================================
Ext.ux.ComboBoxTree = function(){ 
  this.treeId = Ext.id()+'-tree'; 
  this.maxHeight = arguments[0].maxHeight || arguments[0].height
  			|| this.maxHeight; 
  this.tpl = new Ext.Template('<tpl for="."><div style="height:'
		  +this.maxHeight+'px"><div id="'+this.treeId
		  +'"></div></div></tpl>'); 
  this.store = new Ext.data.SimpleStore({fields:[],data:[[]]}); 
  this.selectedClass = ''; 
  this.mode = 'local'; 
  this.triggerAction = 'all'; 
  this.onSelect = Ext.emptyFn; 
  this.editable = false; 
  //all:所有结点都可选中 
  //exceptRoot：除根结点，其它结点都可选（默认） 
  //folder:只有目录（非叶子和非根结点）可选 
  //leaf：只有叶子结点可选 
  this.selectNodeModel = arguments[0].selectNodeModel || 'exceptRoot'; 
   
  this.addEvents('afterchange'); 

  Ext.ux.ComboBoxTree.superclass.constructor.apply(this, arguments); 

}; 

Ext.extend(Ext.ux.ComboBoxTree,Ext.form.ComboBox, { 
  expand : function(){ 
          Ext.ux.ComboBoxTree.superclass.expand.call(this); 
          if(this.tree.rendered){ 
                  return; 
          } 

          Ext.apply(this.tree,{height:this.maxHeight, border:false, autoScroll:true}); 
          if(this.tree.xtype){ 
                  this.tree = Ext.ComponentMgr.create(this.tree, this.tree.xtype); 
          } 
          this.tree.render(this.treeId); 
           
          var root = this.tree.getRootNode(); 
          if(!root.isLoaded()) 
                  root.reload(); 

          this.tree.on('click',function(node){ 
                  var selModel = this.selectNodeModel; 
                  var isLeaf = node.isLeaf(); 
                   
                  if((node == root) && selModel != 'all'){ 
                          return; 
                  }else if(selModel=='folder' && isLeaf){ 
                          return; 
                  }else if(selModel=='leaf' && !isLeaf){ 
                          return; 
                  } 
                   
                  var oldNode = this.getNode(); 
                  if(this.fireEvent('beforeselect', this, node, oldNode) !== false) { 
                          this.setValue(node.id); 
                          this.collapse(); 

                          this.fireEvent('select', this, node, oldNode); 
                          (oldNode !== node) ? this.fireEvent('afterchange', this, node, oldNode) : ''; 
                  } 
          }, this); 
	}, 
		
	// 重写onViewClick，使展开树结点是不关闭下拉框      
	onViewClick : function(doFocus) {     
		    var index = this.view.getSelectedIndexes()[0], s = this.store, r = s.getAt(index);     
		    if (r) {     
		        this.onSelect(r, index);     
		    }     
		    if (doFocus !== false) {     
		        this.el.focus();     
		    }     
	},     
		
  setValue : function(id) { 
          try { 
                  if(!Ext.isEmpty(id)){
                          var node; 
                          if(this.tree.getNodeById){ 
                                  node = this.tree.getNodeById(id); 
                          } 
                          if (node) { 
                                  this.node = node; 
                                  var text = node.text; 
                                  this.lastSelectionText = text; 
                                  if (this.hiddenField) { 
                                          this.hiddenField.value = node.id; 
                                  } 
                                  Ext.form.ComboBox.superclass.setValue.call(this, node.id); 
                                  Ext.form.ComboBox.superclass.setRawValue.call(this, text); 
                          } else { 
                                  Ext.form.ComboBox.superclass.setValue.call(this, id); 
                          } 
                  } 
          } catch (e) { 

          } 
          this.value = id; 
  }, 

//  setNode : function(node){ 
//            this.node = node; 
//      var text = node.text; 
//      this.lastSelectionText = text; 
//      if(this.hiddenField){ 
//          this.hiddenField.value = node.id; 
//      } 
//      Ext.form.ComboBox.superclass.setValue.call(this, text); 
//      this.value = node.id; 
//  }, 

	getValue : function(){ 
	    return typeof this.value != 'undefined' ? this.value : ''; 
	}, 

  getNode : function(){ 
          return this.node; 
  }, 

  clearValue : function(){ 
          Ext.ux.ComboBoxTree.superclass.clearValue.call(this); 
          this.node = null; 
  }, 
   
  // private 
	destroy: function() { 
	            Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
	            Ext.destroy([this.node,this.tree]); 
	            delete this.node; 
	} 
}); 

Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//=================用户grid store 开始================
var usesStore = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/orgUser_findUserByOrgid.action'
		})
		,listeners:{  
		    exception:function(dataProxy, type, action, options, response, arg) {
		        var o = Ext.util.JSON.decode(response.responseText);  
		        if(!o.success || o.failure){  
		            Ext.Msg.alert('错误提示',o.msg);  
		        }
		        //解放按钮
		        Ext.getCmp("searchbtn").setDisabled(false);
		    }
		}
		,
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		}, [ {
			name : 'orgid'
		}, {
			name : 'userid'
		}, {
			name : 'orgname'
		}, {
			name : 'realname'
		}, {
			name : 'roleid'
		}, {
			name : 'roleCode'
		}, {
			name : 'rolename'
		}, {
			name : 'username'
		}, {
			name : 'usertel'
		}, {
			name : 'salesman_code'
		}, {
			name : 'address'
		}, {
			name : 'useremail'
		}, {
			name : 'creator'
		}, {
			name : 'createtime'
		}, {
			name : 'remark'
		}, {
			name : 'creatorUser'
		},{
			name : 'status'
		} ])
	});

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
function pwCheck(password) {
	// var pw = Ext.getCmp('a_password').getValue();
	var regx = /^[a-z]{6,}$|^\d{6,}$|^[A-Z]{6,}$/; // 校验密码是否简单，判断依据：非纯数字或字母
	if (regx.exec(password)) {
		return true;
	} else {
		return false;
	}

}
	//================左侧树开始====================
		var root_u = new Ext.tree.AsyncTreeNode({  
		    id : "root",  
		    text : "北京康加科技"  
		});  

		var loader_u = new Ext.tree.TreeLoader({  
		    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
		});  
		loader_u.on("beforeload", function(loader, node) {  
		    loader.baseParams.companyId = node.id;  
		}); 
		loader_u.on("load", function(loader,node){ 
			expandPath3(node,treepanel_u,'west_panel',1);
		});
	var treepanel_u = new Ext.tree.TreePanel({  
		    root : root_u,  
		    loader : loader_u,  
			height : c_height,
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
		    tbar:[{  
		        iconCls: 'icon-expand-all',  
		        tooltip: '展开',  
		        handler: function(){ 
		        	treepanel_u.expandAll();
		        	},  
		        scope: this  
		      }, '-', {  
		        iconCls: 'icon-collapse-all',  
		        tooltip: '收缩',  
		        handler: function(){ 
		        	treepanel_u.collapseAll(); 
		        	},  
		        scope: this  
		      },{  
		            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
		            tooltip: '刷新',   
		            handler : function() {  
		            	//重置
		            	Ext.getCmp("monite_search_company").setValue("");
		            	searchCompany(treepanel_u);
		            }  
		        }, new Ext.form.TextField({
		            width: 170, 
		            id : 'monite_search_company',
		            emptyText:'快速检索组织',
		            enableKeyEvents: true,
		            listeners:{
		        		render: function(f){
		        			this.filter = new QM.ux.TreeFilter(treepanel_u,{
		        				clearAction : 'expand',
		        				ignoreFolder:false
		        			});
		        		},
		                keyup: {//添加键盘点击监听
		                	
		                    fn:function(t,e){
		                    	if(e.getKey()==13){
		                    		searchCompany(treepanel_u);
		                    	}
		                      }
		                  }
		        	}
		        }), '-', { 
		  		          icon :  webPath + 'img/icon/search_icon.jpg',
		  		          tooltip: '搜索',
		  		          handler: function(){
		  		        	searchCompany(treepanel_u);
		  	              }
		  	        }]
	});  
	treepanel_u.addListener('click',function(node, e){
				orgid_globle = node.id;
				orgname_globle = node.text;
			   user_nextPageType = 'orgsearch';
			   reloadData();
			  
			   var auth_vendor_btn = Ext.getCmp("auth_vendor_btn");
			   if(auth_vendor_btn){
				   if(orgid_globle=='0'){//总部用户有此权限
					 auth_vendor_btn .show();
				   }else{
					   auth_vendor_btn.hide();
				   }
			   }
			 
	});	
	treepanel_u.addListener('beforeclick',function(node, e){
		 if(!limitQueryFlag){
			 Ext.Msg.alert("提示","数据加载中,请稍后再试");
			 return false;
		 }
		
	});	
	///==============树结束================
	
	var selectModelForChoice = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	
	var checkModelForChoice = new Ext.grid.ColumnModel([ selectModelForChoice,
			{
				header : "组织id",
				width : 80,
				hidden : true,
				dataIndex : 'orgid'
			}, {
				header : "用户id",
				width : 80,
				hidden : true,
				dataIndex : 'userid'
			}, {
				header : "所属组织",
				width : 160,
				dataIndex : 'orgname'
			}, {
				header : "用户名称",
				width : 120,
				dataIndex : 'realname'
			}, {
				header : "用户id",
				width : 80,
				hidden : true,
				dataIndex : 'roleid'
			}, {
				header : "用户角色",
				width : 80,
				dataIndex : 'rolename'
			}, {
				header : "登录名",
				width : 120,
				dataIndex : 'username'
			}, {
				header : "员工编号",
				width : 120,
				dataIndex : 'salesman_code'
			}, {
				header : "地址",
				width : 160,
				dataIndex : 'address'
			}, {
				header : "联系电话",
				width : 90,
				dataIndex : 'usertel'
			}, {
				header : "邮箱",
				width : 130,
				dataIndex : 'useremail'
			}, {
				header : "创建者",
				width : 100,
				dataIndex : 'creatorUser',
			}, {
				header : "创建时间",
				width : 120,
				hidden : true,
				dataIndex : 'createtime'
					,
				renderer:function(value){
//					console.log(value);
//				       if(value instanceof Date){   
//				           return new Date(value).format("Y-m-d");   
//				       }else{   
//				           return value;   
//				       }  
				}
			}, {
				header : "备注",
				width : 100,
				dataIndex : 'remark'
			},{
				header : "启用状态",
				width : 100,
				dataIndex : 'status',
				renderer:user_status_renderer
			} ]);
	
	
	/*
	 *授权 
	 */
	//================授权树开始====================


	var area_root = new Ext.tree.AsyncTreeNode({  
		    id : "0",  
		    text : "康加总部" ,
		    expanded :true
		});  

		var tree_area_loader = new Ext.tree.TreeLoader({  
			url : webPath +  'mgr/orgUser_loadOrgAndNeTreeChecked.action'
		});  
		tree_area_loader.on("beforeload", function(loader, node) {  
		    loader.baseParams.companyId = node.id;  
		    var selArray = selectModelForChoice.getSelections();
			var userId = selArray[0].data.userid;
			 loader.baseParams.userId= userId;
		});  
		
	//组织树授权
	var vendor_tree = new Ext.tree.TreePanel({  
			    root : area_root,  
			    id:'area_vendor_tree',
			    loader : tree_area_loader, 
				region:'center', 
				split:true,
				frame: true, 
				collapsible:true,
			    collapsible: false,  
			    border : true,//表框  
			    autoScroll: true,//自动滚动条  
			    animate : true,//动画效果  
			    rootVisible: false //根节点是否可见  
			   
		});  
	

	var vendorAuth_win = new Ext.Window({
		title : '管辖组织授权',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 500,
		layout:'border',
		width : 400,
		autoShow : true,
		items:[vendor_tree],
		buttons : [ {
			text : '授权',
			id : 'vendor_auth_save',
			handler : function() {
				//获取所有被选中的节点
				var nodeArr = vendor_tree.getChecked();
				var nodeIds='';
				var nodeLen = nodeArr.length;
				
				for(var j=0; j < nodeLen; j++) {
					var node = nodeArr[j];
					var checked = node.attributes.checked;
					 var indeterminate = node.getUI().checkbox.indeterminate;
					 if(checked && !indeterminate){//去除半选中状态节点
						 nodeIds=nodeIds+','+node.id;
					 }  
				} ;
				Ext.Msg.confirm('确认授权', '确认授权选中组织?', function(btn) {
					if (btn == 'yes') {
						var selArray = selectModelForChoice.getSelections();
						var userId = selArray[0].data.userid;
						Ext.Ajax.request({
							url : webPath+'mgr/orgUser_saveUserResource.action',
							params : {'functionIds' : nodeIds,'userid':userId},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);
								if(json.failure == true){
									Ext.Msg.alert("失败",json.msg);
								}
								if(json.success == true){
								   Ext.Msg.alert("成功",json.msg);
								}
								else{
									Ext.Msg.alert("失败",json.msg);
								}
								vendorAuth_win.hide();
							},
							failure : function() {
								Ext.Msg.show({
									title : '错误提示',
									msg : '授权时发生错误!',
									buttons : Ext.Msg.OK,
									icon : Ext.Msg.ERROR
								});
							}
						});
					}
				});
			}
		}, {
			text : '重置',
			handler : function() {
				var nodes = vendor_tree.getChecked();
				if (nodes && nodes.length) {
					for (var i = 0; i < nodes.length; i++) {
						//设置UI状态为未选中状态
						nodes[i].getUI().toggleCheck(false);
						//设置节点属性为未选中状态
						nodes[i].attributes.checked = false;
					}
				}
			}
		}, {
			text : '关闭',
			handler : function() {
				vendorAuth_win.hide();
			}
		} ]
	});
	
	
	
	var tbar_btn_user =  new Ext.Toolbar({  
	    items: [ '-',{
					text : '添加',
					type : 'button',
					iconCls :'silk-add',
					id : 'add_user_u',
					handler : function(item) {
						if(orgid_globle == ''){
							Ext.Msg.alert('警告', '请选择一个组织！');
						}else{
							u_aform_with_ct.form.reset();
							Ext.getCmp('a_orgid_add').setValue(orgid_globle);
							Ext.getCmp('a_orgname_add').setValue(orgname_globle);
							u_addWindow.show();
						}
					}
				}, '-',	{
					text : '修改',
					type : 'button',
					iconCls :'silk-add',
					id : 'edit_user_u',
					handler : function(item) {
						var selArray = selectModelForChoice.getSelections();
						
						if (selArray.length == 1) {
							var roleCode = selArray[0].data.roleCode;
							disableOrEnableTextField("m_salesman_code","yewujingli"==roleCode);
							Ext.getCmp("modi-form-person").getForm().loadRecord(selectModelForChoice.getSelected());
							u_modiWindow.show();
								
						} else {
								Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
				}, '-', {
					buttonAlign : 'right',
					text : '删除',
					iconCls :'silk-add',
					id : 'del_user_u',
					handler : function() {
						var selArray = selectModelForChoice.getSelections();
						if (selArray.length == 1) {
							var record = choiceTable.getSelectionModel().getSelected();
							if(record.data.userid == _globleUserId ){
								Ext.Msg.alert('错误', '不能删除自己！');
								return;
							}
							
							Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
								if (btn == 'yes') {
									Ext.Ajax.request({
										url : webPath+'mgr/orgUser_delUserByUId.action',
										params : {'user_id' : record.data.userid},
										success : function(request,options) {
											var json = Ext.util.JSON.decode(request.responseText);
											if(json.failure == true){
												Ext.Msg.alert("失败",json.msg);
											}
											if(json.success == true){
												choiceTable.getStore().remove(record);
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
						}else{
							Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
				},'-',	{
					text : '管辖授权',//总部用户有权限
					type : 'button',
					iconCls :'silk-add',
					hidden:true,
					id : 'auth_vendor_btn',
					handler : function(item) {
						var selArray = selectModelForChoice.getSelections();
						if (selArray.length == 1 && orgid_globle=="0") {
							vendorAuth_win.show();
							if(vendor_tree){
								var userId = selArray[0].data.userid;
								vendor_tree.getLoader().baseParams.company_id= orgid_globle;
								vendor_tree.getLoader().baseParams.userId= userId;
								vendor_tree.getRootNode().reload();
							}
						} else {
								Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
				},'-',{
					text:'启用/停用',
					type:'button',
					iconCls:'silk-add',
					id:'status_switch_btn',
					handler:function(){
                        var selArray = selectModelForChoice.getSelections();
                        if (selArray.length == 1){
                            Ext.Msg.confirm('修改确认', '你确定修改该条记录?', function(btn) {
                                if (btn == 'yes') {
                                    var data = selectModelForChoice.getSelections();
                                    console.log(data);
                                    var status = data[0].data.status;
                                    var user_id = data[0].data.userid;
                                    console.log(user_id);
                                    var status_up = '';
                                    if (status == 1) {
                                        status_up = 0;
                                    } else {
                                        status_up = 1;
                                    }

                                    Ext.Ajax.request({
                                        url: webPath + 'mgr/orgUser_switchStatus.action',
                                        params: {'status': status_up, 'user_id': user_id},
                                        success: function (request, options) {
                                            var json = Ext.util.JSON.decode(request.responseText);
                                            var msg = json.msg;

                                            Ext.Msg.alert("提示", msg);
                                        },
                                        failure: function () {
                                            Ext.Msg.show({
                                                title: '错误提示',
                                                msg: '发生错误!',
                                                buttons: Ext.Msg.OK,
                                                icon: Ext.Msg.ERROR
                                            });
                                        }
                                    });
                                    reloadData();
                                }
                            })
                        }else{
                            Ext.Msg.alert('警告', '请选择1条数据！');
                        }
					}
				}]
	});  
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable = new Ext.grid.GridPanel(
			{
				height : c_height,
				sm : selectModelForChoice,
				cm : checkModelForChoice,
				viewConfig : {
					autoScroll: true
				},
				store : usesStore,
				tbar : [ 
					new Ext.form.Label({
						id:'isQueryChildrenLabel',
	  				text : '包含下级:'
	  			}),	
	  			isQueryChildrenCheckBox,
//				         new Ext.form.Label({
//					text : '所属组织名称 :'
//				}),
//				new Ext.form.TextField({
//					 id : "u_org_name_s",
//					 width : 160,
//					 emptyText : '所属组织名称'
//				}), 
//				new Ext.form.Label({
//					text : '用户名 :'
//				}),
				new Ext.form.TextField({
					id : "u_realname_s",
					width : 115,
					emptyText : '用户名'
				}),
				new Ext.form.TextField({
					id : "u_username_s",
					width : 115,
					emptyText : '登录名'
				})
				,new Ext.form.TextField({
					id : "u_telephone_s",
					width : 115,
					emptyText : '联系电话'
				}),
//				new Ext.form.Label({
//					text : '角色 :'
//				}),
//				new Ext.form.ComboBox({
//					triggerAction : "all",
//					lazyRender :true,
//					store :teminal_store,
//					editable : false,
//					
//					labelWidth : 80,
//					id : 'role_s',
////					fieldLabel : '角色',
//					width : 100,
//					displayField : "rolename",
//					valueField : "roleid",
//					mode : "local",
//					emptyText : "电话号码",
//				}),
				{
					text : '查询',
					id:'searchbtn',
					iconCls :'silk-add',
					handler : function() {
						user_nextPageType = 'orgsearch';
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
		            	tbar_btn_user.render(this.tbar);   
		            }  
		        },bbar :new Ext.PagingToolbar( {
					id :'ptb',
					pageSize : page_size,
					store : usesStore,
					displayInfo :true,
					displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
					emptyMsg :"没有记录"
				})
			});

	function reloadData(){
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
//		if(orgid_globle != ''){
			usesStore.baseParams={
					'nextPageType' : user_nextPageType,
					'isQueryChildren':_isQueryChildren,
					'companyId' : orgid_globle,
					'realname':Ext.getCmp("u_realname_s").getValue(),
					'username' : Ext.getCmp("u_username_s").getValue(),
					'telephone' : Ext.getCmp("u_telephone_s").getValue(),
					'type':1,
					start:0,
					limit:page_size
			};
//			usesStore.load({});
			limitQuery('searchbtn',usesStore);
			
//		}
}

function resetForm(){
		 Ext.getCmp("u_username_s").setValue();
		 Ext.getCmp("u_realname_s").setValue();
		 Ext.getCmp("u_telephone_s").setValue();
}

function refresh(){
//	treepanel_u.getRootNode().reload();
//	reloadData();
//	resetForm();
}

function refreshUser(){
//	treepanel_u.getRootNode().reload();
//	reloadData();
//	resetForm();
}

Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();		
	var userMgrPanel = new Ext.Panel({
		renderTo : 'managerUser_div',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ {
			region : 'west',
			width : 300,
			id:'west_panel',
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ treepanel_u ]
		}, {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [  choiceTable  ]
		} ]
	});
});


var hint = new Ext.Panel({
	border:false,
	id:'hint',
	frame : true,
	 baseCls: 'my-panel-no-border',
	autowidth: 'true',
	autoHeight:'true',
	 style:'font-size:13px',    
	bodyStyle: 'text-align:center;',//background:#E6E6E6
	html:'<h2><b><font color="red"></font></b></h2>'
});
var uhint = new Ext.Panel({
	border:false,
	id:'uhint',
	frame : true,
	 baseCls: 'my-panel-no-border',
	autowidth: 'true',
	autoHeight:'true',
	 style:'font-size:13px',    
	bodyStyle: 'text-align:center;',//background:#E6E6E6
	html:'<h2><b><font color="red"></font></b></h2>'
});

var u_modiform_c=[{
   	 fieldLabel : '组织ID',
	 id : 'm_orgid',
	 name : 'orgid',
	 hideLabel : true,
	hidden : true
 },
 {
	 fieldLabel : '用户id',
	 id : 'm_muserid',
	 name : 'userid',
	 hideLabel : true,
	hidden : true
 },
	{
		fieldLabel : '所属组织',
		id : 'm_orgname',
		name : 'orgname',
		readOnly : true,
	    style:'background:#E6E6E6'
	},
	{
		fieldLabel : '用户名称',
		id : 'm_realname',
		name : 'realname',
		allowBlank : false,
		enableKeyEvents : true,
		maxLength : 50,
		listeners : {
			'blur' : function(field) {
				field.setValue(field.getValue().trim());
			}
		},
		blankText : '用户名不允许为空',
		listeners : {

		}
	},
	{
		id : 'm_username',
		fieldLabel : '登录名',
		name : 'username',
		allowBlank : false,
		readOnly : true,
		maxLength : 50,
		listeners : {
			'blur' : function(field) {
				field.setValue(field.getValue().trim());
			}
		},
		blankText : '登录名不允许为空'
	},
	{
		xtype : 'combo',
		width:200,
		fieldLabel : '用户角色',
		id : 'm_user_role',
		allowBlank : true,
		editable : false,
		blankText : '角色不许为空',
		hiddenName : 'roleid',
		valueField :'roleid',
		displayField :'rolename',
		mode : 'remote',
		store : teminal_store,
		selectOnFocus : true,
		triggerAction : 'all',
		listeners:{
			select : function(combo, record, index) {
				var id = record.data.roleid;
				edit_tell_change_u(id);
				var roleCode = record.data.roleCode;
				disableOrEnableTextField("m_salesman_code","yewujingli"==roleCode);
			}
		}
	},uhint,{
		id : 'm_salesman_code',
		fieldLabel : '员工编号',
		name : 'salesman_code',
		maxLength : 50,
		listeners : {
			'blur' : function(field) {
				field.setValue(field.getValue().trim());
			}
		}
	},
	
	{
		id : 'm_address',
		fieldLabel : '地址',
		name : 'address',
		maxLength : 50,
	},
	{
		id : 'm_email',
		fieldLabel : '邮箱',
		name : 'useremail',
		maxLength : 50,
		vtype : 'email'
	},
	{
		id : 'm_telephone',
		fieldLabel : '联系人电话',
		//校验规则：11位手机号码,7、8位固话，带3位或4位区号-7、8位号码的固话
		regex : /(^(1(3|5|6|7|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
		regexText : "请输入正确的电话号码",
		//emptyText : "电话号码中带区号请用'-'分隔",
		name : 'usertel',
		allowBlank : true,
		listeners : {
			'blur' : function(field) {
				field.setValue(field.getValue().trim());
			}
		},
		blankText : ''
	},
	{
			id : 'm_remark',
			fieldLabel : '备注',
			name : 'remark',
			maxLength : 50
	}];

	/* 数据修改 */
	var u_modiform = new Ext.FormPanel(
			{
				id : 'modi-form-person',
				formid : 'u_modiform_person',
				labelWidth : 100, // label settings here cascade unless overridden
				method : 'POST',
				labelAlign : 'left',
				frame : true,
				bodyStyle : 'padding: 5px 5px 0',
				width : 'auto',
				defaults : {
					anchor : '0',
					width : 90
				},
				// autowidth: 'true',
				buttonAlign : 'left',
				defaultType : 'textfield',
				items : u_modiform_c
				         
			});
	var u_modiWindow = new Ext.Window({
		title : '修改用户信息',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 'auto',
		width : winwidth,
		autoShow : true,
		buttons : [ {
			text : '保存',
			id : 'm_save',
			handler : function() {
				// 表单验证通过
				if (u_modiform.form.isValid()) {
						// 提交form
						u_modiform.form.submit( {
							waitTitle :'提示',
							waitMsg :'正在提交数据，请稍候...',
							method :'POST',
							url : webPath+'mgr/orgUser_updateUserInfo.action',
							success : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag, function() {
								//	Ext.getCmp('ptb').doRefresh();
									u_modiWindow.hide();
									u_modiform.form.reset();
//									usesStore.baseParams.start=2;
									usesStore.reload();
//									this. usesStore.load({
//										params : {
//											'companyId' : orgid_globle
//										}
//									});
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
			text : '取消',
			handler : function() {
				u_modiform.form.reset();
				u_modiWindow.hide();
			}
		} ]
	});
	u_modiWindow.add(u_modiform);
	
	
	var u_aform_with_ct = new Ext.FormPanel({
		id : 'add-form-person',
		formid : 'addformperson',
		labelWidth : 100, 
		method : 'POST',
		labelAlign : 'left',
		frame : true,
		bodyStyle : 'padding: 5px 5px 0',
		width : 'auto',
		defaults : {
			anchor : '0',
			width : 90
		},
		autowidth : true,
		buttonAlign : 'center',
		defaultType : 'textfield',
		items : [
		         {
		        	 fieldLabel : '所属组织id',
		        	 id : 'a_orgid_add',
		        	 name : 'orgid',
					 hideLabel : true,
					 hidden : true
		         },
				{
					fieldLabel : '所属组织',
					id : 'a_orgname_add',
					name : 'orgname',
					readOnly : true,
				    style:'background:#E6E6E6'
				},
				{
					fieldLabel : '用户名称*',
					id : 'a_realname',
					name : 'realname',
					allowBlank : false,
					enableKeyEvents : true,
					maxLength : 50,
					listeners : {
						'blur' : function(field) {
							field.setValue(field.getValue().trim());
						}
					},
					blankText : '用户名不允许为空',
					listeners : {

					}
				},
				{
					id : 'a_username',
					fieldLabel : '登录名*',
					name : 'username',
					allowBlank : false,
					maxLength : 50,
					listeners : {
						'blur' : function(field) {
							field.setValue(field.getValue().trim());
						}
					},
					blankText : '联系人不允许为空'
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
					xtype : 'combo',
					width:200,
					fieldLabel : '用户角色*',
					id : 'a_user_role_add',
					allowBlank : false,
					blankText : '角色不许为空',
					hiddenName : 'roleid',
					valueField :'roleid',
					displayField :'rolename',
					mode : 'remote',
					store : teminal_store,
					selectOnFocus : true,
					editable : false,
					triggerAction : 'all',
					listeners:{
						select : function(combo, record, index) {
							var id = record.data.roleid;
							edit_tell_change(id);
							var roleCode = record.data.roleCode;
							if("yewujingli"==roleCode){
								Ext.Msg.alert('提示', "业务经理账号请使用康加健康APP注册");
								combo.setValue("");
							}
						}
					}
				},hint,{
					id : 'a_salesman_code',
					fieldLabel : '员工编号',
					name : 'salesman_code',
					disabled:true,
					maxLength : 50,
					listeners : {
						'blur' : function(field) {
							field.setValue(field.getValue().trim());
						}
					}
				},
				{
					id : 'a_address',	
					fieldLabel : '地址',
					name : 'address',
					maxLength : 50
				},
				{
					id : 'a_email',
					fieldLabel : '邮箱',
					name : 'useremail',
					maxLength : 50,
					vtype : 'email'
				},
				{
					id : 'a_telephone',
					fieldLabel : '联系人电话',
					//校验规则：11位手机号码,7、8位固话，带3位或4位区号-7、8位号码的固话
					regex : /(^(1(3|5|6|7|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
					regexText : "请输入正确的电话号码",
					//emptyText : "电话号码中带区号请用'-'分隔",
					name : 'usertel',
					allowBlank : true,
					listeners : {
						'blur' : function(field) {
							field.setValue(field.getValue().trim());
						}
					},
					blankText : ''
				},
				{
					id : 'a_remark',
					fieldLabel : '备注',
					name : 'remark',
					maxLength : 50
				}
				]
	});
	
	var sumbitFuc={
			waitTitle :'提示',
			waitMsg :'正在提交数据，请稍候...',
			method :'POST',
			url : webPath+'mgr/orgUser_addUserInfo.action',
			params : {
				type:'1'
			},
			success : function(form, action) {
				var flag = action.result.msg;
				Ext.Msg.alert('提示', flag, function() {
					u_addWindow.hide();
					u_aform_with_ct.form.reset();
						
						this. usesStore.load({
							params : {
								'companyId' : orgid_globle
							}
						});
				});
			},
			failure : function(form, action) {
				if(action && action.result){
					var flag = action.result.msg;
					Ext.Msg.alert('提示', flag);
				}else{
					Ext.Msg.alert('提示', "添加失败，请刷新组织结构，确认其他用户是否已删除该组织！");
				}
			}
		};
	var withctSubmit = function(){
		// 表单验证通过
		if (u_aform_with_ct.form.isValid()) { //
			// 提交form
			u_aform_with_ct.form.submit( sumbitFuc);
		}
	};
	
	//窗口
	var u_addWindow = new Ext.Window({
		title : '新增用户',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 'auto',
		width : winwidth,
		autoShow : true,
//		items:[u_aform_with_ct],
		buttons : [ {
			text : '保存',
			id : 'u_save',
			handler : function() {
				withctSubmit();
			}
		}, {
			text : '重置',
			handler : function() {
				u_aform_with_ct.form.reset();
			}
		}, {
			text : '取消',
			handler : function() {
				u_addWindow.hide();
			}
		} ]
	});
	u_addWindow.add(u_aform_with_ct);
	
	
	function edit_tell_change(roleId){
		Ext.Ajax.request({
	    	url :webPath+'mgr/orgUser_findRoleById.action',
	    	params : {'roleId' : roleId},
	    	success:function(request,options){
	    		var json = Ext.util.JSON.decode(request.responseText);
	    		var memo = json.memo;
	    		Ext.getCmp("hint").body.update('<h4><b><font color="red">'+memo+'</font></b></h4>');
	    	}
	    });
		
	};
	function edit_tell_change_u(roleId){
		Ext.Ajax.request({
	    	url :webPath+'mgr/orgUser_findRoleById.action',
	    	params : {'roleId' : roleId},
	    	success:function(request,options){
	    		var json = Ext.util.JSON.decode(request.responseText);
	    		var memo = json.memo;
	    		Ext.getCmp("uhint").body.update('<h4><b><font color="red">'+memo+'</font></b></h4>');
	    	}
	    });
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	