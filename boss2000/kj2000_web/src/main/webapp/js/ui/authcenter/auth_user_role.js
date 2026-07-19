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
    
        Ext.QuickTips.init();
           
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
                                reloaduser(tree_user.getRootNode(),node);
                                if(roleId != ''){
                                    Ext.getCmp('makeperm').enable();
                                }
                        }
                }
        });

        tree_role.expandAll();
        
        function reloaduser(root,f){ 
        	    roleId=f.attributes.id;
                tree_user.loader.on("beforeload", function(loader, node) {
                        tree_user.loader.baseParams.roleId = roleId;
                }, tree_user.loader);
                tree_user.loader.load(root,function(){
                        root.expand(true,true);
                });
        }
        
        //用户树
        var tree_user = new Ext.tree.TreePanel({
                useArrows:true,
                animate:true,
                enableDD:true,
                containerScroll: true,
                rootVisible: false,
                root: {
                        nodeType: 'async'
                },
        
                loader: new Ext.tree.TreeLoader({
                        dataUrl: webPath+'plat/platRoleUser_queryUser.action',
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
                                childCheck(node,checked);//联动级联选择
                        },
                        'click': function(node, checked){
                                if(roleId != '' && resourceId !=''){
                                    Ext.getCmp('makeperm').enable();
                                }
                        }
                }
        });

        tree_user.getRootNode().expand(true);
        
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
        	},tree_fun.loader);
        	tree_fun.loader.load(root,function(){
        		     root.expand(false,false);
        	 })
        	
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
                     {
                        title: '请选择组织',
                        region: 'west',
                        autoScroll: true,
                        collapsible : true,//是否允许收缩
                        collapseMode: 'mini',//收缩成最窄边缘条，关闭则为收缩成稍宽的边缘条
                        margins: '5 0 5 5',
                        width: 200,
                        items : [tree_org]
                        
                },{
                        title: '请选择角色',
                        region: 'center',
                        autoScroll: true,
                        collapsible: true,
                        collapseMode: 'mini',//收缩成最窄边缘条，关闭则为收缩成稍宽的边缘条
                        margins: '5 0 5 0',
                        width:100,
                        items: [tree_role],
                        buttons: [{
                                text: '授权',
                                id:'makeperm',
                                disabled : true,
                                handler: function(){
                                        var icon = Ext.Msg.INFO;
                                        var msg = '';
                                        var selNodes = tree_user.getChecked();
                                        var userIds = '';
                                        Ext.each(selNodes, function(node){
                                                if(node){
                                                        userIds += node.id + ',';
                                                }
                                        });
                     
                          Ext.Msg.confirm('授权确认', '是否授权所选？', function(button){
							if(button=='yes'){
								Ext.Ajax.request({
									method:'post',
									url:webPath+'plat/platRoleUser_addRoleUser.action',
                                    params: {roleId: roleId,userIds:userIds},
									success: function(form,action){
                                             var data = eval('('+form.responseText+')');
                                             Ext.Msg.show({
                                                           title: '操作结果：', 
                                                           msg: data['msg'],
                                                           icon: Ext.Msg.INFO,
                                                           minWidth: 200,
                                                           buttons: Ext.Msg.OK
                                                          });
									},
									failure: function(form,action){
                                                                        }
                                                                        
								});
							};
							if(button=='no'){
                                                                Ext.Msg.show({
                                                                        title: '操作结果：', 
                                                                        msg: '用户授权失败',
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
                        title: '请选择要授权的用户',
                        region: 'east',
                        margins: '5 5 5 0',
                        autoScroll: true,
                        width: 500,
                        items: [tree_user]
                }
                ]
        });
    
        new Ext.Viewport({
                layout: 'absolute',
                autoScroll: true,
                items: items
        });
});