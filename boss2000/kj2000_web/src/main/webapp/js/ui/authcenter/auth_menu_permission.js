/*!
 * Ext JS Library 3.2.1
 * Copyright(c) 2006-2010 Ext JS, Inc.
 * licensing@extjs.com
 * http://www.extjs.com/license
 */

Ext.onReady(function(){
        var items = [];
        var orgId = '';
        var roleId = '';
        var resourceId = '';
    
        Ext.QuickTips.init();
        
        /*
        var menuid = Ext.menuid;
        //菜单权限控制
        var permission_store = new Ext.data.Store({
                // 页面权限
                fields : [ 'funcode', 'funname' ],
                proxy : new Ext.data.HttpProxy({
                        method : 'POST',
                        url : '/auth_users/getpagepermjson/' + menuid
                }),
                reader : new Ext.data.JsonReader({
                        root : 'data'
                }, [ 'funcode', 'funname' ])
        });
                        
        // 根据组织ID查找角色
        var role_store = new Ext.data.Store({
                
                fields : [ 'roleid', 'rolename' ],
                proxy : new Ext.data.HttpProxy({
                        method : 'POST',
                        url : '/auth_roles/getdatanopage'
                }),
                reader : new Ext.data.JsonReader({
                        root : 'data'
                }, [ 'roleid', 'rolename' ])
        });
        role_store.load();
        function renderMenu(value, p, record) {
                var status_arr = role_store.data;
                return getkeyname2(status_arr, value,'roleid','rolename');
        }
           */             
// //公共函数
function parentCheck(node, checked) {
	// alert(checked);
	// 级联父节点
	var checkbox = node.getUI().checkbox;
	if (typeof checkbox == 'undefined')
		return;
	if (!(checked == false && checknodechild(node, checked))) {
		checkbox.checked = checked;// UI层面选中
		node.attributes.checked = checked;// 实际值选中
	}
	var parentNode = node.parentNode;
	if (parentNode !== null) {
		parentCheck(parentNode, checked);
	}
};
function childCheck(node, checked) {
	// 级联子节点
	var a = node.attributes;
	if (!a.leaf) {
		// 是父节点，增加子节点父节点选中
		var cs = node.childNodes;
		var csui;
		for ( var i = 0; i < cs.length; i++) {
			csui = cs[i].getUI();
			csui.checkbox.checked = checked;// UI层面选中
			node.attributes.checked = checked;// 实际值选中
			childCheck(cs[i], checked);
		}
	}
	if (a.leaf) {
		// 是子节点,追加父节点选中
		parentCheck(node, checked);
	}
};
//
function checknodechild(node, checked) {
	// 检查节点下是否有子节点被选中
	var ckstatus = false;
	var cs = node.childNodes;
	for ( var i = 0; i < cs.length; i++) {
		if (cs[i].attributes.checked)
			return true;
	}
	return ckstatus;
}
        
      
         //定义功能按钮Root
       /* var funRoot=new Ext.tree.AsyncTreeNode({
	         id:"funroot",
	         text:"功能列表",
	         expanded:true
	        });  
	    */
	        
        //功能按钮树
       var tree_fun = new Ext.tree.TreePanel({
                useArrows:true,
                animate:true,
                enableDD:true,
                containerScroll: true,
                root: {
                        nodeType: 'async',
                        text: '功能按钮列表',
                        expanded: true //自动展开
                },
                rootVisible: true,
                loader: new Ext.tree.TreeLoader({
                        dataUrl: webPath+'plat/platFunction_queryPlatFunctionByRoleId.action',
                        baseParams: {
                                method: 'load',autoload:'no'
                        }
                })
        });
        
          //功能展示
        var funWindow = new Ext.Window({
              	modal: true,
		        closeAction: 'hide',
		        autoScroll: true,
		        maximizable: true,
		        height: 350,
		        width: 250,
		        buttons : [ {
				text :'保存',
				handler : function() {
                    var icon = Ext.Msg.INFO;
                    var msg = '';
                    var selNodes = tree_fun.getChecked();
                    var functionIds = '';
                    Ext.each(selNodes, function(node){
                            if(node.leaf){
                                    functionIds += node.id + ',';
                            }
                    });
                    functionIds = functionIds.substr(0, functionIds.length-1);
                    //  if(functionIds != '') {
                          Ext.Msg.confirm('授权确认', '选中的功能按钮将授权给该角色<br>未选中的功能按钮表示未授权或取消授权<br>是否继续？', function(button){
							if(button=='yes'){
								Ext.Ajax.request({
									method:'post',
									url:webPath+'plat/platRoleFunction_addResourceFunction.action',
                                    params: {resourceId: resourceId,roleId:roleId,functionIds:functionIds},
									success: function(form,action){
                                             var data = eval('('+form.responseText+')');
                                             Ext.Msg.show({
                                                           title: '操作结果：', 
                                                           msg: data['msg'],
                                                           icon: Ext.Msg.INFO,
                                                           minWidth: 200,
                                                           buttons: Ext.Msg.OK
                                                          });
                                             funWindow.hide();             
									},
									failure: function(form,action){
                                             }
								});
							};
							if(button=='no'){
                                      Ext.Msg.show({
                                            title: '操作结果：', 
                                            msg: '授权功能失败',
                                            icon: Ext.Msg.ERROR,
                                            minWidth: 200,
                                            buttons: Ext.Msg.OK
                                     });
							};
						});  
//                      }
//                      else{
//                    	  Ext.Msg.alert('提示','亲，请先选择数据！');
//                      }
		        }
			}, {
				text :'取消',
				handler : function() {
					funWindow.hide();
				}
			} ]
		        
        });
        funWindow.add(tree_fun);
        
        //定义角色Root
        var roleRoot=new Ext.tree.AsyncTreeNode({
	         id:"root",
	         text:"角色列表",
	         expanded:true
	        });  
	        
        //角色树
        var tree_role = new Ext.tree.TreePanel({
                useArrows:true,
                animate:true,
                enableDD:true,
                containerScroll: true,
                root: {
                        nodeType: 'async',
                        text: '角色列表',
                        expanded: true //自动展开
                },
                rootVisible: false,
                loader: new Ext.tree.TreeLoader({
                        dataUrl: webPath+'plat/platRole_queryPlatRoleByOrgId.action',
                        baseParams: {
                                method: 'load' 
                        }
                }),
        
                listeners: {
                        'click': function(node, checked){
                                reloadmenu(tree_menu.getRootNode(),node);
                                if(roleId != ''){
                                    Ext.getCmp('makeperm').enable();
                                }
                        }
                }
        });

        tree_role.expandAll();
        
        function reloadmenu(root,f){ 
        	    roleId=(f.attributes!=null?f.attributes.id:f);
                tree_menu.loader.on("beforeload", function(loader, node) {
                        tree_menu.loader.baseParams.roleId = roleId;
                }, tree_menu.loader);
                tree_menu.loader.load(root,function(){
                        root.expand(true,true);
                });
        }
        
        //权限菜单树
        var tree_menu = new Ext.tree.TreePanel({
                useArrows:true,
                animate:true,
                enableDD:true,
                containerScroll: true,
                rootVisible: false,
                root: {
                        nodeType: 'async'
                },
        
                loader: new Ext.tree.TreeLoader({
                        dataUrl: webPath+'plat/platRoleResource_queryResourceTree.action',
                        baseParams: {
                                method: 'load',autoload:'yes'
                        }
                }),
        
                listeners: {
                        'checkchange': function(node, checked){
                                if(checked){
                                        node.getUI().addClass('complete');
                                }else{
                                        node.getUI().removeClass('complete');
                                }
                                if(node.id != 72){
                                	childCheck(node,checked);//联动级联选择
                                }
                        },
                        'click': function(node, checked){
                                if(roleId != '' && resourceId !=''){
                                    Ext.getCmp('makeperm').enable();
                                }
                                if(roleId=='') {
                            		Ext.Msg.alert('警告','请先选择角色！');
                            		return ;
                            	}
                               if(!node.attributes.checked) {
                               	Ext.Msg.alert('警告','请先授权该菜单！');
                           		return ;
                               }
                                funWindow.show();
                                reloadfun(tree_fun.getRootNode(),node);
                        }
                }
        });

        tree_menu.getRootNode().expand(true);
        
        function reloadrole(root,f){
        	    orgId=f.attributes.id;
                tree_role.loader.on("beforeload", function(loader, node) {
                     tree_role.loader.baseParams.orgId=orgId;
                }, tree_role.loader);
                tree_role.loader.load(root,function(){
                        root.expand(true,true);
                });
        }
        
        function reloadfun(root,f){
        	
        	resourceId = f.attributes.id;
        	tree_fun.loader.on("beforeload",function(loader,node){
        		    tree_fun.loader.baseParams.resourceId=resourceId;
        		    tree_fun.loader.baseParams.roleId=roleId;
        	},tree_fun.loader);
       // 	root.removeAll();
        	tree_fun.loader.load(root,function(){
        		     root.expand(true,true);
        	});
        	
        }
        
        
        //=============================================================
        // 组织树
        //=============================================================
        var tree_org = new Ext.tree.TreePanel({
                enableDD: true,
                animate:true,
                containerScroll: true,
                root: {
                        nodeType: 'async',
                        text: '组织机构列表',
                        expanded: true //自动展开
                },
        
                loader: new Ext.tree.TreeLoader({
                        dataUrl: webPath+'plat/platOrg_getPlatOrgTree.action',
                        baseParams: {
                                method: 'load',autoload:'no'
                        }
                }),
                
                listeners: {
                        'checkchange': function(node, checked){
                                if(checked){
                                        node.getUI().addClass('complete');
                                }else{
                                        node.getUI().removeClass('complete');
                                }
                        },
                        'click': function(node, checked){
                                reloadrole(tree_role.getRootNode(),node);
                        }
                        
                }
        });
        
        tree_org.expandAll();
        
        items.push({
                xtype: 'panel',
                width: document.body.clientWidth,
                height: document.body.clientHeight,
                //title: '权限管理',
                x: 0, 
                y: 0,
                layout: 'border',
                defaults: {
                        collapsible: true,
                        split: true
                },
                items: [
//                     {
//                        title: '请选择组织',
//                        region: 'west',
//                        autoScroll: true,
//                        collapsible : true,//是否允许收缩
//                        collapseMode: 'mini',//收缩成最窄边缘条，关闭则为收缩成稍宽的边缘条
//                        margins: '5 0 5 5',
//                        width: 200,
//                        items : [tree_org]
//                        
//                },
                {
                        title: '请选择角色',
                        region: 'west',
                        autoScroll: true,
                        collapsible: true,
                        collapseMode: 'mini',//收缩成最窄边缘条，关闭则为收缩成稍宽的边缘条

                        margins: '5 0 5 0',
                        width:300,

                        items: [tree_role],
                        buttons: [{
                                text: '授权',
                                id:'makeperm',
                                disabled : true,
                                handler: function(){
                                        var icon = Ext.Msg.INFO;
                                        var msg = '';
                                        var selNodes = tree_menu.getChecked();
                                        var resourceIds = '';
                                        Ext.each(selNodes, function(node){
                                                if(node){
                                                        resourceIds += node.id + ',';
                                                }
                                        });
                    
                          Ext.Msg.confirm('授权确认', '是否授权所选？', function(button){
							if(button=='yes'){
								Ext.Ajax.request({
									method:'post',
									url:webPath+'plat/platRoleResource_addRoleResource.action',
                                    params: {roleId: roleId,resourceIds:resourceIds},
									success: function(form,action){
                                             var data = eval('('+form.responseText+')');
                                             Ext.Msg.show({
                                                           title: '操作结果：', 
                                                           msg: data['msg'],
                                                           icon: Ext.Msg.INFO,
                                                           minWidth: 200,
                                                           buttons: Ext.Msg.OK
                                               });
                                             reloadmenu(tree_menu.getRootNode(),roleId);
									},
									failure: function(form,action){
                                                                        }
                                                                        
								});
							};
							if(button=='no'){
                                        Ext.Msg.show({
                                             title: '操作结果：', 
                                             msg: '取消授权菜单',
                                             icon: Ext.Msg.ERROR,
                                             minWidth: 200,
                                             buttons: Ext.Msg.OK
                                                                });
							};
						});  
                                       
                                        
                                        
                                }
                        }]
                },
                {
                        title: '请选择要授权的菜单(点击菜单选择要授权的功能点)',
                        region: 'center',
                        margins: '5 5 5 0',

                        autoScroll: true,
//                        width: 1000,
                        items: [tree_menu]
                }
                ]
        });
    
        new Ext.Viewport({
                layout: 'absolute',
                autoScroll: true,
                items: items
        });
});