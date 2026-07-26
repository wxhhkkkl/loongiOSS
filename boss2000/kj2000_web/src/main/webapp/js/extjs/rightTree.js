
ApiRightPanel = function() {

        var ss;
        for(var p in Voole){ 
                if(p.indexOf( "nav_")>=0){
                        ss = Voole[p];
                        break;
                }
        }
        ApiRightPanel.superclass.constructor.call(this, {
                id:'api-tree',
                region:'center',
                split:true,
                header: false,
                width: 200,//主左侧栏宽度
                minSize: 175,
                maxSize: 500,
                collapsible: true,
                margins:'0 0 5 5',
                cmargins:'0 0 0 0',
                rootVisible:false,
                lines:false,
                autoScroll:true,
                animCollapse:false,
                animate: false,
                collapseMode:'mini',
                loader: new Ext.tree.TreeLoader({
                        preloadChildren: true,
                        clearOnLoad: false
                }),
                root: new Ext.tree.AsyncTreeNode({
                        text:'管理平台',
                        id:'root',
                        expanded:true,
                        children:[ss]//Voole.nav_33
                }),
                collapseFirst:false
        });
         
        // no longer needed!
        //new Ext.tree.TreeSorter(this, {folderSort:true,leafAttr:'isClass'});

        this.getSelectionModel().on('beforeselect', function(sm, node){
                return node.isLeaf();
        });
};

Ext.extend(ApiRightPanel, Ext.tree.TreePanel, {
        initComponent: function(){
                this.hiddenPkgs = [];
                Ext.apply(this, {
                        tbar:[ ' ',
                        new Ext.form.TextField({
                                width: 130,
                                emptyText:'菜单检索',
                                enableKeyEvents: true,
                                listeners:{
                                        render: function(f){
                                                this.filter = new Ext.tree.TreeFilter(this, {
                                                        clearBlank: true,
                                                        autoClear: true
                                                });
                                        },
                                        keydown: {
                                                fn: this.filterTree,
                                                buffer: 350,
                                                scope: this
                                        },
                                        scope: this
                                }
                        }), ' ', ' ',
                        {
                                iconCls: 'icon-expand-all',
                                tooltip: '展开所有节点',
                                handler: function(){
                                        this.root.expand(true);
                                },
                                scope: this
                        }, '-', {
                                iconCls: 'icon-collapse-all',
                                tooltip: '收起所有节点',
                                handler: function(){
                                        this.root.collapse(true);
                                },
                                scope: this
                        }]
                });
                ApiRightPanel.superclass.initComponent.call(this);
        },
        filterTree: function(t, e){
                var text = t.getValue();
                Ext.each(this.hiddenPkgs, function(n){
                        n.ui.show();
                });
                if(!text){
                        this.filter.clear();
                        return;
                }
                this.expandAll();
		
                var re = new RegExp('^' + Ext.escapeRe(text), 'i');
                this.filter.filterBy(function(n){
                        return !n.attributes.isClass || re.test(n.text);
                });
		
                // hide empty packages that weren't filtered
                this.hiddenPkgs = [];
                var me = this;
                this.root.cascade(function(n){
                        if(!n.attributes.isClass && n.ui.ctNode.offsetHeight < 3){
                                n.ui.hide();
                                me.hiddenPkgs.push(n);
                        }
                });
        },
        selectClass : function(cls){
                if(cls){
                        var parts = cls.split('.');
                        var last = parts.length-1;
                        var res = [];
                        var pkg = [];
                        for(var i = 0; i < last; i++){ // things get nasty - static classes can have .
                                var p = parts[i];
                                var fc = p.charAt(0);
                                var staticCls = fc.toUpperCase() == fc;
                                if(p == 'Ext' || !staticCls){
                                        pkg.push(p);
                                        res[i] = 'pkg-'+pkg.join('.');
                                }else if(staticCls){
                                        last--;
                                        res.splice(i, 1);
                                }
                        }
                        res[last] = cls;

                        this.selectPath('/root/apidocs/'+res.join('/'));
                }
        }
});


DocPanel = Ext.extend(Ext.Panel, {
        closable: true,
        autoScroll:true,
    
        initComponent : function(){
                var ps = this.cclass.split('.');
                this.title = ps[ps.length-1];
                DocPanel.superclass.initComponent.call(this);
        },

        directLink : function(){
                var link = String.format(
                        "<a href=\"{0}\" target=\"_blank\">{0}</a>",
                        document.location.href+'?class='+this.cclass );
                alert('link');
                Ext.Msg.alert('Direct Link to ' + this.cclass,link);
        },
    
        scrollToMember : function(member){
                var el = Ext.fly(this.cclass + '-' + member);
                if(el){
                        var top = (el.getOffsetsTo(this.body)[1]) + this.body.dom.scrollTop;
                        this.body.scrollTo('top', top-25, {
                                duration:'0.75',
                                callback: this.hlMember.createDelegate(this, [member])
                                });
                }
        },

        scrollToSection : function(id){
                var el = Ext.getDom(id);
                if(el){
                        var top = (Ext.fly(el).getOffsetsTo(this.body)[1]) + this.body.dom.scrollTop;
                        this.body.scrollTo('top', top-25, {
                                duration:'0.5',
                                callback: function(){
                                        Ext.fly(el).next('h2').pause('0.2').highlight('#8DB2E3', {
                                                attr:'color'
                                        });
                                }
                        });
        }
},

hlMember : function(member){
 //       var el = Ext.fly(this.cclass + '-' + member);
        if(el){
                if (tr == el.up('tr')) {
                        tr.highlight('#cadaf9');
                }
        }
}
});