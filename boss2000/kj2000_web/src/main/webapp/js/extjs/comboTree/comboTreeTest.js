Ext.onReady(function(){
    Ext.BLANK_IMAGE_URL = '../../../img/extjs/default/tree/s.gif';
	var data={
		text: 'Ext JS',
        expanded: true,
        children: [{
            text: '结点一',
            leaf: true,
            href: '#111'
        }, {
            text: '结点二',
            children: [{
                text: '结点三',
                leaf: true
            }, {
                text: '还有啊',
                leaf: true
            }, {
                text: '真的',
                children: [{
                    text: '第一',
                    leaf: true
                }, {
                    text: '第二',
                    leaf: true
                }, {
                    text: '第三',
                    children: [{
                        text: '第四',
                        leaf: true
                    }, {
                        text: '第十',
                        children: [{
                            text: '的事',
                            leaf: true
                        }, {
                            text: '这是一个很长的字符串',
                            leaf: true
                        }, {
                            text: '你好',
                            leaf: true
                        }]
                    }]
                }]
            }]
        }, {
            text: '最下面的结点',
            id: 'min',
            leaf: true
        }]
	}
	var tl_category = new Ext.tree.TreeLoader({
		dataUrl:'/ajax_cms_datas/getData',
		baseParams:{act:'cateTreeForSearch'}
		
	});
	var nodes_cate = new Ext.tree.AsyncTreeNode({
		loader: tl_category,
		expanded : true
	});
	var nodes_cate_lazy = new Ext.tree.AsyncTreeNode({
		loader: tl_category,
		expanded : true
	});
    var nodes = new Ext.tree.AsyncTreeNode(data);
    var nodes1 = new Ext.tree.AsyncTreeNode(data);
    
	new QM.ui.TreeCombo({
        applyTo: 'combo1',
        xtype: 'treecombo',
        value: '1102',
        lazyInit: false,
        editable: false, //如果树中结点不是一次全部加载请请此项设为false
        tree: {
            loader: new Ext.ux.tree.JsonTreeLoader({
                root: 'data',
            	baseParams:{act:'cateTreeForCombo'},
                url: '/ajax_cms_datas/getData'
            }),
            root: new Ext.tree.AsyncTreeNode()
        }
    });
	
	new QM.ui.TreeCombo({
        applyTo: 'combo2',
        xtype: 'treecombo',
        value: '1102',
		listWidth: 144,
        tree: {
            loader: new Ext.ux.tree.JsonTreeLoader({
                root: 'menus',
                url: 'menu.json'
            }),
            root: new Ext.tree.AsyncTreeNode()
        }
    });
	new QM.ui.TreeCombo({
        applyTo: 'combo3',
        xtype: 'treecombo',
        value: 'min',
        tree: {
            root:nodes_cate_lazy
        }
    });
	
	new QM.ui.TreeCombo({
        applyTo: 'combo4',
        xtype: 'treecombo',
		lazyInit: false,
        tree: {
            root:nodes_cate
        }
    });
})
