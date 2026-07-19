Ext.onReady(function(){
	Ext.QuickTips.init();
	
	
	//权限控制
    var permission_store = getPermission();
    permission_store.load({
		callback: function(records, options, success){
			permissionflag = 1;
			
		}	
    });
	
	
	var root=new Ext.tree.AsyncTreeNode({
	         id:"root",
	         text:"组织结构树",
	         expanded:true
	        });  
	
	var tree = new Ext.tree.TreePanel({
		id:'tree',//id为tree
		region:'west',//设定显示区域为东边,停靠在容器左边
		split:true,//出现拖动条
		collapseMode:'mini',//拖动条显示类型为mini,可出现拖动条中间的尖头
		width: 210,//初始宽度
		minSize: 210,//拖动最小宽度
		maxSize: 300,//拖动最大宽度
		collapsible: true,//允许隐藏
		title: "组织结构列表",
		lines:true,//出现节点间虚线
		autoScroll:true,
		loader:
		new Ext.tree.TreeLoader({dataUrl: webPath+'plat/platOrg_getPlatOrgTree.action'})
//		listeners : {
//			click : function(n){
////				var url = n.attributes.url;
////				var id = n.attributes.id;//id如果没有定义，则会自动生成一个唯一的id
//				
//		   		
//			}
//		}
	});
	tree.setRootNode(root);
	tree.expandAll();  //全部展开
//============================================树结束==================
	//var proxy  = new Ext.data.HttpProxy({url:webPath+'plat/platOrg_getAll.action'},"post");
	var proxy = new Ext.data.HttpProxy({url:webPath+'plat/platOrg_getPlatOrgByTreeId.action'},"post");
	var selectNode = '';
	var orgId ;
	var orgName;
	var orgCode;
	//=========================================树的单击事件 开始====================
	tree.on('click',function(node){//当树节点被点击时触发
	//	if(node.isLeaf()){//如果不是叶子节点则不处理
			selectNode=node;//设置选择节点为当前节点
			var params = node.id;//请求数据
			orgId = node.id ;
			orgName = node.attributes.text ;
			proxy = new Ext.data.HttpProxy({url:webPath+'plat/platOrg_getPlatOrgByTreeId.action'},"post");
			store.load({params:{orgId:params}});
			store.on('beforeload',function(){   
		        Ext.apply(   
		        this.baseParams,   
		        {   
		            orgId:params
		        });   
	  		 }); 
//			}
	});
	
      function tree_refresh(){
         var tree = Ext.getCmp('tree');
         var loader = new Ext.tree.TreeLoader({dataUrl:webPath+'plat/platOrg_getPlatOrgTree.action'});
         loader.load(tree.root);
		 tree.expandAll();
		 Ext.getCmp('ptb').doRefresh();
       }
//=========================================树的单击事件 结束====================
	//Proxy
	

	//var proxy = new Ext.data.MemoryProxy(json);
	
	//Record 定义记录结果
	var parenRecord=Ext.data.Record.create([
	                                     {name:"orgId", type:"String", mapping:"orgId"},
	                                     {name:"orgName", type:"String", mapping:"orgName"},
	                                     {name:"orgCode", type:"String", mapping:"orgCode"},
	                                     {name:"orgAddr", type:"String", mapping:"orgAddr"},
	                                     {name:"orgTel", type:"String", mapping:"orgTel"},
	                                     {name:"status", type:"int", mapping:"status"}
	]);
	
	//Reader
	var reader = new Ext.data.JsonReader(
		{totalProperty:"totalCount", root:"data"}, 
		parenRecord
	);
	
	//Store
	var store = new Ext.data.Store({
		baseParams :{
			          orgId   : orgId ,
			          orgName : orgName ,
			          orgCode : orgCode
		            },
		proxy : proxy,
		reader: reader
	//	autoLoad: true//即时加载数据
	});
	
	var status_store = new Ext.data.Store({ 
			fields : ['keyvalue', 'keyname'], 
			baseParams:{keyvalue:'validstatus'},   //要请求的字典项编码
			proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
			reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
	});
	
	status_store.load();
	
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
	//列模型
	var cm = new Ext.grid.ColumnModel([
	             {header:"组织标识",  dataIndex:"orgId",hidden: true},
	             {header:"组织名称",  dataIndex:"orgName"},
	             {header:"组织编码",  dataIndex:"orgCode"},
	             {header:"地址",  dataIndex:"orgAddr"},
	             {header:"电话",  dataIndex:"orgTel"},
	             {header:"有效状态",  dataIndex:"status",renderer: statusRender}
	]);
	//-------------------------窗口部分-----------------------------------------------------------------------------
	var categoryId;
	
	var btn_add_params = new Ext.Button({
		id:'org_add',
		text : '增加',
		iconCls :'silk-add',
		
		handler : function() {
			if(orgId){
				paramsForm.getForm().reset();
				Ext.getCmp("belongOrgId").setValue(orgId);
				if(Ext.getCmp("belongOrgId").getValue()=="root"){
					Ext.getCmp("belongOrgId").setValue(0);
				}
				Ext.getCmp("belongOrgName").setValue(orgName);
				window_add_params.show();
			}else{
				Ext.Msg.alert("提示","请从左侧树菜单选择要添加的父组织");
			}
		}
	});
	
	var paramsForm = new Ext.form.FormPanel({
		url:webPath+'plat/platOrg_addPlatOrg.action',
		method:"post",
		labelAlign:"right",
//		padding:"10px",
		labelWidth :80,
		frame:true,
        items:[
                {
					name:"orgName",
					xtype:"textfield",
					fieldLabel:"名称*",
					width:200,
					maxLength:50,
					maxLengthText:"最大长度为50",
					blankText:"名称不能为空",
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					allowBlank:false
				},{
					id:"a_orgCodeId",
					name:"orgCode",
					xtype:"textfield",
					fieldLabel:"组织代码*",
					width:200,
					maxLength:50,
					maxLengthText:"最大长度为50",
					blankText:"组织代码不能为空",
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					allowBlank:false
				},{
					name:"orgTel",
					xtype:"textfield",
					fieldLabel:"电话",
					width:200,	
					regex:/(^(1(3|4|5|7|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
					regexText:"请输入正确的电话号码",
					emptyText:"",
					allowBlank:true
				},{
					name:"orgAddr",
					xtype:"textarea",
					fieldLabel:"地址",
					width:200,
					maxLength:200,
					maxLengthText:"最大长度为200",
					allowBlank:true
				},{
					id : "belongOrgName",
					xtype:"textfield",
					fieldLabel:"所属组织*",
					width:200,
					disabled: true 
				},
				{
					id : "belongOrgId",
					xtype : "hidden",
					name: "orgPid"
				},
				{
					xtype : 'combo',
					fieldLabel : '有效状态*',
					width:200,
					allowBlank:false,
					hiddenName : 'status',
					valueField :'keyvalue',
					displayField :'keyname',
					mode : 'remote',
					store : status_store,
					selectOnFocus : true,
					editable : true,
					triggerAction : 'all'
				}
			],
			buttonAlign : 'center',
			buttons:[{
				text:"确定",
				handler:function(){
					if(paramsForm.getForm().isValid()) {
						Ext.Ajax.request({//校验编码重复
							params:{"map['tableName']":"plat_org","map['codeColumnName']":"orgCode","map['codeValue']":Ext.getCmp("a_orgCodeId").getValue().trim()},
							method :'POST',
							url :webPath+'plat/common_checkCodeRepeat.action',
							success : function(form,action) {
								var data = eval('(' + form.responseText + ')');
								if(data['failure']==true) {
									Ext.Msg.alert("添加失败","该组织代码已被使用,请更换其他代码！");
								}else{
									//--------------保存------------------------------
									paramsForm.getForm().submit({
								    submitEmptyText: false,	
								    waitTitle :'提示',
									waitMsg :'正在提交数据，请稍候...',
									success:function(paramsForm, action){
										if(action.result.success == true){
											Ext.Msg.alert("成功",action.result.msg);
											window_add_params.hide();
											tree_refresh();
											paramsForm.getForm().reset();
										}else if(action.result.success != true){
											Ext.Msg.alert("失败",action.result.msg);
										}
									},
									failure:function(){
										Ext.Msg.alert("失败","对不起，提交失败");
									}
								});
								}
							}
					});
				  }
				}	
			},{
				text:"重置",
				handler:function(){
					paramsForm.getForm().reset();
				}
			},
			 {
				text : '取消',
				handler : function() {this.ownerCt.ownerCt.ownerCt.hide();}
			}
			]
	});

	//----------------------------------------------------------编辑表单--------------------------------------
	var editForm = new Ext.form.FormPanel({
		url:webPath+'plat/platOrg_updatePlatOrg.action',
		method:"post",
//		baseParams:{orgId:orgId},
		labelWidth :80,
		labelAlign:"right",
		padding:"10px",
		frame:true,
        items:[
	        	{
					xtype : 'hidden',
					name : 'orgId'
				},{
					name:"orgName",
					xtype:"textfield",
					fieldLabel:"组织名称*",
					width:200,
					maxLength:50,
					maxLengthText:"最大长度为50",
					blankText:"名称不能为空",
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					allowBlank:false
				},{
					name:"orgCode",
					xtype:"textfield",
					fieldLabel:"组织代码*",
					width:200,
					disabled:true,
					maxLength:50,
					maxLengthText:"最大长度为50",
					blankText:"组织代码不能为空",
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					allowBlank:false
				},{
					name:"orgAddr",
					xtype:"textarea",
					fieldLabel:"地址",
					width:200,	
					maxLength:200,
					maxLengthText:"最大长度为200",
					allowBlank:true
				},{
					name:"orgTel",
					xtype:"textfield",
					fieldLabel:"电话",
					width:200,
					regex:/(^(1(3|4|5|7|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
					regexText:"请输入正确的电话号码",
					emptyText:"",
					allowBlank:true
				},
				{
					xtype : 'combo',
					fieldLabel : '有效状态*',
					width:200,
					allowBlank:false,
					id : 'status_id',
					hiddenName : 'status',
					valueField :'keyvalue',
					displayField :'keyname',
					mode : 'remote',
					store : status_store,
					selectOnFocus : true,
					editable : true,
					triggerAction : 'all'
				}
			],
			buttonAlign : 'center',
			buttons:[{
				text:"确定",
				handler:function(){
				  if(editForm.getForm().isValid()) {
					editForm.getForm().submit({
						submitEmptyText: false,
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						success:function(editForm, action){
							if(action.result.success == true){
								Ext.Msg.alert("成功",action.result.msg);
								tree_refresh();
								window_edit_params.hide();
							}else if(action.result.success != true){
								Ext.Msg.alert("失败",action.result.msg);
							} 
						},
						failure:function(){
							Ext.Msg.alert("失败","对不起，提交失败");
						}
					});  
				 }
				}
			},
			 {
				text : '取消',
				handler : function() {this.ownerCt.ownerCt.ownerCt.hide();}
			}
			]
	});
	//----------------------------------------------------------------------------编辑表单结束--------------------------
	
	var window_add_params = new Ext.Window({
		title : '添加组织(带*号必填)',
		width : 350,
		resizable : false,
		autoHeight : true,
		modal : true,
		closeAction : 'hide',
		items : [paramsForm]
	});
	
	

	var btn_edit_book = new Ext.Button({
		id:'org_modify',
		text : '修改',
		iconCls :'silk-application-edit',
		handler : function() {
			var record = grid.getSelectionModel().getSelected();
			var checkNode = tree.getChecked();
			if(record && checkNode){
				window_edit_params.show();
				editForm.getForm().loadRecord(record);			
			}else{
				Ext.Msg.alert("提示","请选择一行要修改的数据");
			}
		}
	});
	
	var window_edit_params = new Ext.Window({
		title : '修改组织结构',
		width : 350,
		resizable : false,
		autoHeight : true,
		modal : true,
		closeAction : 'hide',
//		listeners : {
//			'hide' : function() {
//				this.findById('book.bookName').ownerCt.ownerCt.ownerCt.form.reset();
//			}
//		},
		items : [editForm]
	});
//xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx                 删除参数    开始        xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
	var btn_del_book = new Ext.Button({
		id:'org_delete',
		text : '删除',
		iconCls : 'silk-delete',
		handler : function() {
			var record = grid.getSelectionModel().getSelected();
			if (record) {
				Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
					if (btn == 'yes') {
						Ext.Ajax.request({
							url : webPath+'plat/platOrg_delPlatOrg.action',
							params : {orgId : record.data.orgId},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);
								if(json.failure == true){
									Ext.Msg.alert("失败",json.msg);
								}
								if(json.success == true){
								   grid.getStore().remove(record);
								   tree_refresh();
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
				Ext.Msg.alert('提示','请选择要删除的数据');
			}
		}
		
	});
//xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx       删除参数    结束       xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx	

//>>>>>>>>>>>>>>>>>>>>>>>>>>>>     查询参数     开始      >>>>>>>>>>>>>>>>>>>>>>>	
	
//	var searchParams = function() {
////		ds_params.baseParams.conditions = text_search_params.getValue();
////		ds_params.load({params : {start : 0,limit : 20}});
//		var value = text_search_params.getValue();
//		store.load({params : {start : 0,limit : 20, inputValue:value}});
//	};
	
	
//	var btn_search_params = new Ext.Button({
//	text : '查询',
//	iconCls : 'silk-application-edit',
//	handler : searchParams
//	});
//	
//	var text_search_params = new Ext.form.TextField({
//		name : 'orgName',
//		width : 200,
//		emptyText : '请输入机构名称或编码',
//		listeners : {
//			'specialkey' : function(field, e) {
//				if (e.getKey() == Ext.EventObject.ENTER) { //按下ENTER键时触发查询
//					searchParams();
//				}
//			}
//		}
//	});
//>>>>>>>>>>>>>>>>>>>>>>>>>>>>     查询参数     结束      >>>>>>>>>>>>>>>>>>>>>>>	
	
//==========================================GridPanel  Start=====================
	var grid = new Ext.grid.GridPanel({
	id:'grid',
	border:true,
	title:'组织机构信息列表',
	region:'center',
	layout: 'fit',
	cm:cm,
	sm : new Ext.grid.RowSelectionModel({singleSelect : true}),
	store:store,
//	store:ds_params,
	autoExpandColumn:"remark",
	viewConfig: {
			sortAscText:'升序',
			sortDescText:'降序',
			columnsText:'显示列',
            forceFit:true
        },
    tbar : [btn_add_params, '-',btn_edit_book, '-', btn_del_book],    
	bbar:
	new Ext.PagingToolbar({
		id:'ptb',
		store:store,
//		store:ds_params,
		pageSize:1000,
		displayInfo:true,
		displayMsg:"本页显示第{0}条到第{1}条的记录，一共{2}条",
		emptyMsg:"没有记录"
	}),
	listeners : {
		'rowdblclick':function(grid, rowIndex){
//			alert('双击我了');
		},
		'rowclick':function(grid,rowIndex){
//			alert(grid.getStore().getAt(rowIndex).data.paramId);
		}
	}
	});
//==========================================GridPanel  End=====================

 var viewport = new Ext.Viewport({
		layout:'border',
		items:[
			tree,grid
		 ]
	});
 });
	