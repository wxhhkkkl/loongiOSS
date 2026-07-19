/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */  
Ext.onReady(function() {
    Ext.QuickTips.init();
    
    var statusflag=0,permissionflag=0;
    
    function reloadData(){
    	if(statusflag==1 &&permissionflag==1){
			treegrideditor.getRootNode().reload();
			//Ext.getCmp('ptb').doRefresh();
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
    
    
    
//  //category type store======================================================================================
//	var categorytype_store = new Ext.data.Store({ 
//		//autoLoad: true,
//		proxy: new Ext.data.HttpProxy({method:'POST',url:'/cfg_dictionaries/getdiclist/classtype'}),
//		reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
//	}); 
//	categorytype_store.load({
//		callback: function(records, options, success){
//			categorytypeflag=1;
//			reloadData();
//		}
//	}); 
//	
//	
//	function categorytypeRenderType(value){
//		var status_arr=categorytype_store.data;		
//		return getkeyname(status_arr, value);
//	}
	
	
//	//portal store======================================================================================
//	var portal_store = new Ext.data.Store({ 
//		//autoLoad: true,
//		baseParams:{act:'cate_portal'},
//		proxy: new Ext.data.HttpProxy({method:'POST',url:'/ajax_cms_datas/getData'}),
//		reader: new Ext.data.JsonReader({root:'data'},['id','title'])
//	}); 
////	portal_store.load({
////		callback: function(records, options, success){
////			portalflag=1;
////			reloadData();
////		}
////	}); 
//	
	
//	function portalRenderType(value){
//		var index = portal_store.find('id', value);
//		return portal_store.getAt(index)?portal_store.getAt(index).get('title'):'';
//	}
	
	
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
	
	//-------------------------------------------查询面板定义----------------------start-----------------------------//
	
//	var simple = new Ext.FormPanel({
//                hidden: true,
//		labelWidth: 75, // label settings here cascade unless overridden
//		labelAlign: 'right',
//		frame:true,
//		//title: '查询',
//		bodyStyle: 'padding: 0px',
//		monitorResize: true,
//		layout: 'form',
//		layoutConfig:{
//			align: 'stretch'
//		},
//		defaults: {
//			width: 100,
//			anchor: '0'
//		},
//		autoScroll:true,
//		autowidth: true,
//		buttonAlign:'left',
//		items: [
//                        {
//			xtype: 'compositefield',
//			hideLabel:true,
//			items: [
//			        {
//			        	xtype: 'displayfield',
//			        	value: '菜单名称'
//			        },
//			        {
//			        	name : 'menuname',
//			        	xtype: 'textfield',
//			        	width: 100,
//			        	allowBlank: true
//			        },
//			        {
//			        	xtype: 'displayfield',
//			        	value: '菜单编号'
//			        },
//			        {
//			        	name : 'menucode',
//			        	xtype: 'textfield',
//			        	width: 100,
//			        	allowBlank: true
//			        },
//			        {
//			        	name : 'btn01',
//			        	xtype: 'button',
//			        	width: 60,
//			        	text:'查询',
//			        	handler:function(){
//			        		loaddata(simple.form.getValues());
//			        	}
//			        },
//			        {
//			        	name : 'rst01',
//			        	xtype: 'button',
//			        	//type : 'reset',
//			        	width: 60,
//			        	text:'重置',
//			        	handler: function(){
//			        		simple.form.reset();
//			        	}
//			        }
// 			        ]
//		}
//		]
//	});
//	simple.render('formpanel');
//	
//	
//	//-------------------------------------------查询面板定义----------------------end-----------------------------//
//	
//	
//	//-------------------------------------------列表数据加载及刷新定义----------------------start-----------------------------//
//	function loaddata(obj){
//		var menuname='';var menucode='';
//		if(obj !=null){
//			menuname=obj['menuname'];
//                        menucode=obj['menucode'];
//		}
//		var tl = new Ext.ux.tree.TreeGridEditorLoader({
//            dataUrl: '/auth_menus/getdata',
//            baseParams: {
//            	menuname:menuname,menucode:menucode
//            }
//        });
//		treegrideditor.loader=tl;
//		//treegrideditor.load();
//		treegrideditor.getRootNode().reload();
//		//tl.load();
//	}
	//-------------------------------------------列表数据加载及刷新定义----------------------end-----------------------------//
	
	
    //================================提交数据检查方法===============start=======================================
    var checkAdd = function(n) {
        //Ext.Msg.alert('Message', Ext.util.Format.htmlEncode(n.city).replace(/ /g, "&nbsp;") + '<br>' + n.nodePath + '<br>' + n.nodeParentPath + '<br>' + n.nodeParentId);
        var exist = treegrideditor.hasNode(n.parentId, {
            resourceName: n.resourceName
        });
        
        if (exist) {
            Ext.Msg.alert('Message', '菜单已存在!');
            return false;
        }
        return true;
    };
    
    var checkEdit = function(n) {
        //Ext.Msg.alert('Message', Ext.util.Format.htmlEncode(n.city).replace(/ /g, "&nbsp;") + '<br>' + n.nodePath + '<br>' + n.nodeParentPath + '<br>' + n.nodeParentId);
        var exist = treegrideditor.hasNode(n.parentId, {
        	 resourceName: n.resourceName
        }, false, false, {
            id: n.id
        }, false);
        
        if (exist) {
            Ext.Msg.alert('Message', '菜单已存在!');
            return false;
        }
        return true;
    };
    
    var checkEditDetail = function(n) {
    	//Ext.Msg.alert('Message','打开详细编辑窗口');
    	var node = n;
    	node.data = n.attributes;
    	Ext.getCmp("modi-form").getForm().loadRecord(n);
    	modiWindow.show();
    	
    };
    
     function checkRemove(n,aciton) {
        //Ext.Msg.alert('Message', Ext.util.Format.htmlEncode(n.city).replace(/ /g, "&nbsp;") + '<br>' + n.nodePath + '<br>' + n.nodeParentPath + '<br>' + n.nodeParentId);
    	if (!n.leaf) {
            Ext.Msg.alert('Message', '菜单下有子菜单!');
            return false;
        }else{
        	return confirm('确认删除所选菜单？');
//        	Ext.Msg.confirm('删除确认','确认删除所选菜单？',function(btu){
//        	   alert(btu);
//        	   if(btu=='yes'){
//        		    return true;
//        	   }else if(btu=='no'){
//        		   return false;
//        	   }
//        	   
//        	},this);

        	

        }
    //	return true;
    }
    //================================提交数据检查方法===============end=======================================
    
    // JSON动态树
    
    var treegrideditor = new Ext.ux.tree.TreeGridEditor({
        // TreeGridEditor唯一标识
        id: 'treegrideditor',
        
        // 自适应宽度
        autoWidth: true,
        //width: simple.getWidth(),
        
        // 高度
        height: document.body.clientHeight,
        
        // 渲染到DOM节点
        renderTo: 'topic-grid',
        
        //dataUrl: '/js/ui/cms/category/catdata.json',
        
        loader: new Ext.tree.TreeLoader({
            dataUrl: webPath+'plat/platResource_queryResourceTree.action'
//            baseParams: {
//                method: 'load'
//            }
        }),
        
        enableDD: true,
        
        // 最大深度（层级）
        maxDepth: 7,
        
        // mouseover事件触发显示Obar
        mouseoverShowObar: true,
        
        // 只允许同时编辑一条记录
        singleEdit: true,
        
        // 复选框
        checkbox: true,
        
        // 复选框类型，取值范围: 'multiple' 'single'
        checkMode: 'multiple',
        
        // 级联选中
        cascadeCheck: true,
        
        // 复选框插件，如需使用加载此插件
        // 在页面引用<script type="text/javascript" src="treegrideditor/plugins/TreeNodeChecked.js"></script>
        plugins: [new Ext.plugin.tree.TreeNodeChecked({
            linkedCheck: true,
            asyncCheck: false
        })],
        
        // 显示列
        columns: [{
            header: '菜单名称',
            dataIndex: 'resourceName',
            autoWidth: true,
            // 显示tip，默认false不显示；不设置tipText，则默认显示列值
            displayTip: true,
            // 设置tipText，当tipText为String时，显示String；如果为Function，则显示返回值
            // tipText : String/Function
            inputCfg: {
            	maxLength:50,
				maxLengthText:"最大长度为50",
				blankText:"菜单名称不能为空",
                allowBlank: false,
                width: 140,
                maxLength:50,
                trimmed: true
            }
        },{
            header: '菜单url地址',
            dataIndex: 'resourceUrl',
            autoWidth: true,
            displayTip: true,
            inputCfg: {
                allowBlank: false,
                width: 210,
                maxLength:120,
                trimmed: true
            }
        },
       {
        	header: '排序',
        	dataIndex: 'sort',
        	width: 70,
        	inputCfg: {
        		width: 40,
        		regex:/^-?\d{1,4}$/,
        		regexText:'排序值限制在四位数',
				blankText: '菜单排序不允许为空',
        		allowBlank:false
        	}
        },{
            header: '有效状态',
            dataIndex: 'status',
            width: 90,
            tpl: new Ext.XTemplate('{status:this.statusText}', {
            	statusText: function(v) {
                    return statusRender(v);
                }
            }),
            inputCfg: {
                cls: 'tge-inputfield-status',
                width: 80,
                inputType: 'select',
                selectOptions: {store:status_store, displayField:'keyname', valueField:'keyvalue', selectValue:'', hiddenName:'status'},
                allowBlank: false
            }
        },{
            header: '创建日期',
            dataIndex: 'createtime',
            width: 120,
            inputCfg: {
                cls: 'tge-inputfield-updatetime',
                inputType: 'date',
                dateFormat: 'Y-m-d H:i:s',
                allowBlank: true
            }
        }],
        
        // 设置Obar
        obarCfg: {
            column: {
                header: '操作',
                dataIndex: 'id',
                width: 300
            },
            btns: [{
                id: 'add',
                // 最大层级按钮状态，取值范围：'normal','hidden','disabled','uncreated'
                deepestState: 'uncreated',
                request: {
                    url: webPath+'plat/platResource_addPlatResource.action'
//                    params: {
//                        method: 'add'
//                    }
                },
                // 添加节点，保存校验函数
                validator: checkAdd
            }, {
                id: 'edit',
                // 最大层级按钮状态，取值范围：'normal','hidden','disabled','uncreated'
                deepestState: 'normal',
                request: {
                    url: webPath+'plat/platResource_updatePlatResource.action'
                }
                // 修改节点，保存校验函数
                //validator: checkEdit
            }, {
                id: 'editdetail',
                // 最大层级按钮状态，取值范围：'normal','hidden','disabled','uncreated'
                deepestState: 'normal',
                request: {
                    url: webPath+'plat/platResource_updatePlatResource.action'
                },
                // 修改节点，保存校验函数
                validator: checkEditDetail
            }, {
                id: 'remove',
                request: {
                    url: webPath+'plat/platResource_deletePlatResource.action'
                },
                // 删除节点校验函数
                validator: checkRemove
            }],
            
            listeners: {
                'afterupdatenode': function(tree, node, editMode) {
                    if (editMode === 'add' && node.getDepth() <= 2) {
                        tree.disableObar(node, 'add');
                        tree.disableObar(node, 'edit');
                    }
                    treegrideditor.getRootNode().reload();
                },
                
                'afterremovenode': function(tree, nodeAttrs) {
                    Ext.Msg.alert('Message', '删除“' + Ext.util.Format.htmlEncode(nodeAttrs.menuname).replace(/ /g, "&nbsp;") + '”成功');
                    treegrideditor.getRootNode().reload();
                }
            }
        },
        
        
        //---------------------------------功能测试---------------------------------
        
        tbar: [{
        	id:'menu_add',
            text: '新增一级菜单',
            iconCls: 'silk-add',
            listeners: {
                'click': function() {
                    treegrideditor.addNode(treegrideditor.getRootNode());
                }
            }
        },
//        {
//        	xtype:'tbseparator'
//        }, {
//            text: '批量删除',
//            iconCls: 'silk-delete',
//            listeners: {
//                'click': function() {
//                        var ids = treegrideditor.getChecked('id');
//                        if("" == ids) {
//	  						Ext.Msg.alert('提示','请选择数据！');
//	 						 return;
//  						}
//                        Ext.Msg.confirm('删除确认','删除父节点菜单后可能会导致菜单异常<br/>请谨慎操作，是否继续？',function(button) {
//                          if (button == 'yes') {
//                        	Ext.Ajax.request({ 
//                                method:'post',
//                                params:{delIds:ids},
//                                url:webPath+'plat/platResource_deletePlatResource.action',
//                                success: function(form,action){
//                                        var data = eval('('+form.responseText+')');
//                                        Ext.Msg.alert('删除结果',data['msg']);
//                                        treegrideditor.getRootNode().reload();
//                                },
//                                failure: function(form,action){
//                                	
//                                }
//                        	});
//			             }else{
//			//				Ext.Msg.alert('提示','取消操作');
//						 }
//                    });
//            }        
//          }
//        },
        {
        	xtype:'tbseparator'
        }, {
        	id:'menu_dofresh',
            text: '刷新',
            iconCls: 'x-tbar-loading',
            listeners: {
                'click': function() {
                    treegrideditor.getRootNode().reload();
                }
            }
        }],
        
        buttonAlign: 'center'
    });
    
  //-------------------------------------------数据修改面板定义----------------------start-----------------------------//
	
	var modiform =  new Ext.FormPanel({
		id: 'modi-form',
		formid: 'modiform',
		labelWidth: 100, // label settings here cascade unless overridden
		method: 'POST',
		labelAlign: 'left',
		frame:true,
		bodyStyle: 'padding: 5px 5px 0',
		//width: 350,
		defaults: {
			anchor: '-20',
			width: 90
		},
		autowidth: 'true',
		buttonAlign:'left',
		defaultType: 'textfield',
		
		items: [
				{
					fieldLabel: 'id',
					id: 'm_menuid',
					name: 'id',
					xtype: 'hidden',
					readOnly: true
				},
				{
					fieldLabel: '菜单名称*',
					id: 'm_menuname',
					name: 'resourceName',
					maxLength:50,
					allowBlank:false,
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
					maxLength:50,
					maxLengthText:"最大长度为50",
					blankText: '菜单名称不允许为空'
				},
				{
		        	fieldLabel: '菜单描述',
		        	id: 'm_menudesc',
		        	name: 'memo'
		        },
		        new Ext.form.TextArea({
		        	fieldLabel: 'URL地址*',
		        	id: 'm_menuurl',
		        	maxLength:120,
		        	allowBlank:false,
		        	listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
		        	name: 'resourceUrl'
		        }),
               {
		        	xtype: 'numberfield',
		        	fieldLabel: '菜单排序*',
		        	id: 'm_ordernum',
		        	name: 'sort',
		        	regex:/^-?\d{1,4}$/,
		        	regexText:'排序值限制在4位数',
		        	allowBlank:false,
		        	listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
				    blankText: '菜单排序不允许为空'
		        },
		        new Ext.form.ComboBox({
		        	id: 'm_delstatus',
		        	store: status_store,
		        	fieldLabel: '有效状态*',
		        	hiddenName:'status',
		        	valueField : 'keyvalue',
		        	displayField : 'keyname',
		        	forceSelection: true,
		        	typeAhead: true,
		        	mode : 'local',
		        	triggerAction: 'all',
		        	selectOnFocus:true,
                                editable: false
		        })
		        ],
		        
		        buttons: [{
		        	text: '保存',
		        	handler: function()
		            {
		                   //表单验证通过
		                   if (modiform.form.isValid())
		                   {   
		                	   modiform.form.submit({
		                		   waitTitle:'提示',
		                    	   waitMsg: '正在提交数据，请稍候...',
		                    	   method: 'POST',
		                    	   url: webPath+'plat/platResource_updatePlatResource.action',
		                    	   
		                    	   success: function(form, action){
		                    		   var flag=action.result.msg;
		                    		   modiWindow.returnValue='SUCC'; 
		                    		   Ext.Msg.alert('提示',flag,function(){
		                    			   treegrideditor.getRootNode().reload();
		                    			   modiWindow.hide();
		                    			   //modiform.form.reset();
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
		height: 265,
		width: 400,
        title: '修改菜单信息详情',
		autoScroll: true,
		modal: true,
		maximizable: true,
		closeAction: 'hide'
	});
	modiWindow.add(modiform);
	
	
	//-------------------------------------------数据修改面板定义----------------------end-----------------------------//

});

