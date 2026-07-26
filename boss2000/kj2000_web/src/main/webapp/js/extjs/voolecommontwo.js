//window.document.domain = 'voole.com';



Ext.BLANK_IMAGE_URL = webPath+'img/extjs/shared/s.gif';
//if(Ext.PAGESIZE===undefined){
//     Ext.PAGESIZE = 15;   
//}

Voole = {};

ApiPanel = function() {
        var ss;
        for(var p in Voole){ 
                if(p.indexOf( "nav_65")>=0){
                        ss = Voole[p];
                        break;
                }
        }
        ApiPanel.superclass.constructor.call(this, {
                id:'api-tree',
                region:'west',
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
				hidden:true,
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

Ext.extend(ApiPanel, Ext.tree.TreePanel, {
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
                ApiPanel.superclass.initComponent.call(this);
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


MainPanel = function(){
	
        this.searchStore = new Ext.data.Store({
                proxy: new Ext.data.ScriptTagProxy({
                        url: 'http://extjs.com/playpen/api.php'
                }),
                reader: new Ext.data.JsonReader({
                        root: 'data'
                },
                ['cls', 'member', 'type', 'doc']
                ),
                baseParams: {},
                listeners: {
                        'beforeload' : function(){
                                this.baseParams.qt = Ext.getCmp('search-type').getValue();
                        }
                }
        });
	
        MainPanel.superclass.constructor.call(this, {
                id:'doc-body',
                region:'center',
                margins:'0 5 5 0',
                resizeTabs: true,
                minTabWidth: 135,
                tabWidth: 135,
                plugins: new Ext.ux.TabCloseMenu(),
                enableTabScroll: true,
                activeTab: 0,
                items: {
                   title: '欢迎页面',
                   html: '<iframe id="iframe_welcome" src="welcometwo.jsp" width="100%" height="100%" frameborder="0" scrolling="auto"></iframe>',
                   iconCls:'icon-docs',
                   autoScroll: true
                }
        });
};

Ext.extend(MainPanel, Ext.TabPanel, {

        initEvents : function(){
                MainPanel.superclass.initEvents.call(this);
                this.body.on('click', this.onClick, this);
        },

        onClick: function(e, target){
                if(target = e.getTarget('a:not(.exi)', 3)){
                        var cls = Ext.fly(target).getAttributeNS('ext', 'cls');
                        e.stopEvent();
                        if(cls){
                                var member = Ext.fly(target).getAttributeNS('ext', 'member');
                                this.loadClass(target.href, cls, member);
                        }else if(target.className == 'inner-link'){
                                this.getActiveTab().scrollToSection(target.href.split('#')[1]);
                        }else{
                                window.open(target.href);
                        }
                }else if(target = e.getTarget('.micon', 2)){
                        e.stopEvent();
                        var tr = Ext.fly(target.parentNode);
                        if(tr.hasClass('expandable')){
                                tr.toggleClass('expanded');
                        }
                }
        },
        //
        loadClass : function(href, cls, member){
                var id = 'docs-' + cls;
                var tab = this.getComponent(id);
                if(tab){
                        this.setActiveTab(tab);
                        if(member){
                                tab.scrollToMember(member);
                        }
                }else{
                        var autoLoad = {
                                url: href
                        };
                        if(member){
                                autoLoad.callback = function(){
                                        Ext.getCmp(id).scrollToMember(member);
                                }
                        }
                        var p = this.add(new DocPanel({
                                id: id,
                                cclass : cls,
                          //      autoLoad: autoLoad,
                                //不加iframe会导致页面的js代码不执行
                                html:'<iframe id="iframe_con_voole" src='+href+' width="100%" height="100%" frameborder="0" scrolling="auto"></iframe>',
                                iconCls: Voole.icons[cls]
                        }));
                        this.setActiveTab(p);
                }
        },
	
        initSearch : function(){
                // Custom rendering Template for the View
                var resultTpl = new Ext.XTemplate(
                        '<tpl for=".">',
                        '<div class="search-item">',
                        '<a class="member" ext:cls="{cls}" ext:member="{member}" href="output/{cls}.html">',
                        '<img src="../resources/images/default/s.gif" class="item-icon icon-{type}"/>{member}',
                        '</a> ',
                        '<a class="cls" ext:cls="{cls}" href="output/{cls}.html">{cls}</a>',
                        '<p>{doc}</p>',
                        '</div></tpl>'
                        );
		
                var p = new Ext.DataView({
                        applyTo: 'search',
                        tpl: resultTpl,
                        loadingText:'Searching...',
                        store: this.searchStore,
                        itemSelector: 'div.search-item',
                        emptyText: '<h3>Use the search field above to search the Ext API for classes, properties, config options, methods and events.</h3>'
                });
        },
	
        doSearch : function(e){
                var k = e.getKey();
                if(!e.isSpecialKey()){
                        var text = e.target.value;
                        if(!text){
                                this.searchStore.baseParams.q = '';
                                this.searchStore.removeAll();
                        }else{
                                this.searchStore.baseParams.q = text;
                                this.searchStore.reload();
                        }
                }
        }
});


Ext.app.SearchField = Ext.extend(Ext.form.TwinTriggerField, {
        initComponent : function(){
                if(!this.store.baseParams){
                        this.store.baseParams = {};
                }
                Ext.app.SearchField.superclass.initComponent.call(this);
                this.on('specialkey', function(f, e){
                        if(e.getKey() == e.ENTER){
                                this.onTrigger2Click();
                        }
                }, this);
        },

        validationEvent:false,
        validateOnBlur:false,
        trigger1Class:'x-form-clear-trigger',
        trigger2Class:'x-form-search-trigger',
        hideTrigger1:true,
        width:180,
        hasSearch : false,
        paramName : 'query',

        onTrigger1Click : function(){
                if(this.hasSearch){
                        this.store.baseParams[this.paramName] = '';
                        this.store.removeAll();
                        this.el.dom.value = '';
                        this.triggers[0].hide();
                        this.hasSearch = false;
                        this.focus();
                }
        },

        onTrigger2Click : function(){
                var v = this.getRawValue();
                if(v.length < 1){
                        this.onTrigger1Click();
                        return;
                }
                if(v.length < 2){
                        Ext.Msg.alert('Invalid Search', 'You must enter a minimum of 2 characters to search the API');
                        return;
                }
                this.store.baseParams[this.paramName] = v;
                var o = {
                        start: 0
                };
                this.store.reload({
                        params:o
                });
                this.hasSearch = true;
                this.triggers[0].show();
                this.focus();
        }
});


/**
 * Makes a ComboBox more closely mimic an HTML SELECT.  Supports clicking and dragging
 * through the list, with item selection occurring when the mouse button is released.
 * When used will automatically set {@link #editable} to false and call {@link Ext.Element#unselectable}
 * on inner elements.  Re-enabling editable after calling this will NOT work.
 *
 * @author Corey Gilmore
 * http://extjs.com/forum/showthread.php?t=6392
 *
 * @history 2007-07-08 jvs
 * Slight mods for Ext 2.0
 */
Ext.ux.SelectBox = function(config){
        this.searchResetDelay = 1000;
        config = config || {};
        config = Ext.apply(config || {}, {
                editable: false,
                forceSelection: true,
                rowHeight: false,
                lastSearchTerm: false,
                triggerAction: 'all',
                mode: 'local'
        });

        Ext.ux.SelectBox.superclass.constructor.apply(this, arguments);

        this.lastSelectedIndex = this.selectedIndex || 0;
};

Ext.extend(Ext.ux.SelectBox, Ext.form.ComboBox, {
        lazyInit: false,
        initEvents : function(){
                Ext.ux.SelectBox.superclass.initEvents.apply(this, arguments);
                // you need to use keypress to capture upper/lower case and shift+key, but it doesn't work in IE
                this.el.on('keydown', this.keySearch, this, true);
                this.cshTask = new Ext.util.DelayedTask(this.clearSearchHistory, this);
        },

        keySearch : function(e, target, options) {
                var raw = e.getKey();
                var key = String.fromCharCode(raw);
                var startIndex = 0;

                if( !this.store.getCount() ) {
                        return;
                }

                switch(raw) {
                        case Ext.EventObject.HOME:
                                e.stopEvent();
                                this.selectFirst();
                                return;

                        case Ext.EventObject.END:
                                e.stopEvent();
                                this.selectLast();
                                return;

                        case Ext.EventObject.PAGEDOWN:
                                this.selectNextPage();
                                e.stopEvent();
                                return;

                        case Ext.EventObject.PAGEUP:
                                this.selectPrevPage();
                                e.stopEvent();
                                return;
                }

                // skip special keys other than the shift key
                if( (e.hasModifier() && !e.shiftKey) || e.isNavKeyPress() || e.isSpecialKey() ) {
                        return;
                }
                if( this.lastSearchTerm == key ) {
                        startIndex = this.lastSelectedIndex;
                }
                this.search(this.displayField, key, startIndex);
                this.cshTask.delay(this.searchResetDelay);
        },

        onRender : function(ct, position) {
                this.store.on('load', this.calcRowsPerPage, this);
                Ext.ux.SelectBox.superclass.onRender.apply(this, arguments);
                if( this.mode == 'local' ) {
                        this.calcRowsPerPage();
                }
        },

        onSelect : function(record, index, skipCollapse){
                if(this.fireEvent('beforeselect', this, record, index) !== false){
                        this.setValue(record.data[this.valueField || this.displayField]);
                        if( !skipCollapse ) {
                                this.collapse();
                        }
                        this.lastSelectedIndex = index + 1;
                        this.fireEvent('select', this, record, index);
                }
        },

        render : function(ct) {
                Ext.ux.SelectBox.superclass.render.apply(this, arguments);
                if( Ext.isSafari ) {
                        this.el.swallowEvent('mousedown', true);
                }
                this.el.unselectable();
                this.innerList.unselectable();
                this.trigger.unselectable();
                this.innerList.on('mouseup', function(e, target, options) {
                        if( target.id && target.id == this.innerList.id ) {
                                return;
                        }
                        this.onViewClick();
                }, this);

                this.innerList.on('mouseover', function(e, target, options) {
                        if( target.id && target.id == this.innerList.id ) {
                                return;
                        }
                        this.lastSelectedIndex = this.view.getSelectedIndexes()[0] + 1;
                        this.cshTask.delay(this.searchResetDelay);
                }, this);

                this.trigger.un('click', this.onTriggerClick, this);
                this.trigger.on('mousedown', function(e, target, options) {
                        e.preventDefault();
                        this.onTriggerClick();
                }, this);

                this.on('collapse', function(e, target, options) {
                        Ext.getDoc().un('mouseup', this.collapseIf, this);
                }, this, true);

                this.on('expand', function(e, target, options) {
                        Ext.getDoc().on('mouseup', this.collapseIf, this);
                }, this, true);
        },

        clearSearchHistory : function() {
                this.lastSelectedIndex = 0;
                this.lastSearchTerm = false;
        },

        selectFirst : function() {
                this.focusAndSelect(this.store.data.first());
        },

        selectLast : function() {
                this.focusAndSelect(this.store.data.last());
        },

        selectPrevPage : function() {
                if( !this.rowHeight ) {
                        return;
                }
                var index = Math.max(this.selectedIndex-this.rowsPerPage, 0);
                this.focusAndSelect(this.store.getAt(index));
        },

        selectNextPage : function() {
                if( !this.rowHeight ) {
                        return;
                }
                var index = Math.min(this.selectedIndex+this.rowsPerPage, this.store.getCount() - 1);
                this.focusAndSelect(this.store.getAt(index));
        },

        search : function(field, value, startIndex) {
                field = field || this.displayField;
                this.lastSearchTerm = value;
                var index = this.store.find.apply(this.store, arguments);
                if( index !== -1 ) {
                        this.focusAndSelect(index);
                }
        },

        focusAndSelect : function(record) {
                var index = typeof record === 'number' ? record : this.store.indexOf(record);
                this.select(index, this.isExpanded());
                this.onSelect(this.store.getAt(record), index, this.isExpanded());
        },

        calcRowsPerPage : function() {
                if( this.store.getCount() ) {
                        this.rowHeight = Ext.fly(this.view.getNode(0)).getHeight();
                        this.rowsPerPage = this.maxHeight / this.rowHeight;
                } else {
                        this.rowHeight = false;
                }
        }


});

Ext.Ajax.on('requestcomplete', function(ajax, xhr, o){
        if(typeof urchinTracker == 'function' && o && o.url){
                urchinTracker(o.url);
        }
});


/*
 * 加载Trees Icon,可移植到auth_menus/treejs下,或单独加载icon.js文件
 * by pengju
 */

Voole.icons = {

        "Ext.chart.Axis":"icon-cls"
        ,
        "Ext.chart.BarChart":"icon-cmp"
        ,
        "Ext.chart.BarSeries":"icon-cls"
        ,
        "Ext.chart.CartesianChart":"icon-cmp"
        ,
        "Ext.chart.CartesianSeries":"icon-cls"
        ,
        "Ext.chart.CategoryAxis":"icon-cls"
        ,
        "Ext.chart.Chart":"icon-cmp"
        ,
        "Ext.chart.ColumnChart":"icon-cmp"
        ,
        "Ext.chart.ColumnSeries":"icon-cls"
        ,
        "Ext.chart.LineChart":"icon-cmp"
        ,
        "Ext.chart.LineSeries":"icon-cls"
        ,
        "Ext.chart.NumericAxis":"icon-cls"
        ,
        "Ext.chart.PieChart":"icon-cmp"
        ,
        "Ext.chart.PieSeries":"icon-cls"
        ,
        "Ext.chart.Series":"icon-cls"
        ,
        "Ext.chart.StackedBarChart":"icon-cmp"
        ,
        "Ext.chart.StackedColumnChart":"icon-cmp"
        ,
        "Ext.chart.TimeAxis":"icon-cls"
        ,
        "Ext.data.Api":"icon-static"
        ,
        "Ext.data.Api.Error":"icon-cls"
        ,
        "Ext.data.ArrayReader":"icon-cls"
        ,
        "Ext.data.ArrayStore":"icon-cls"
        ,
        "Ext.data.Connection":"icon-cls"
        ,
        "Ext.data.DataProxy":"icon-cls"
        ,
        "Ext.data.DataProxy.Error":"icon-cls"
        ,
        "Ext.data.DataReader":"icon-cls"
        ,
        "Ext.data.DataReader.Error":"icon-cls"
        ,
        "Ext.data.DataWriter":"icon-cls"
        ,
        "Ext.data.DirectProxy":"icon-cls"
        ,
        "Ext.data.DirectStore":"icon-cls"
        ,
        "Ext.data.Field":"icon-cls"
        ,
        "Ext.data.GroupingStore":"icon-cls"
        ,
        "Ext.data.HttpProxy":"icon-cls"
        ,
        "Ext.data.JsonReader":"icon-cls"
        ,
        "Ext.data.JsonReader.Error":"icon-cls"
        ,
        "Ext.data.JsonStore":"icon-cls"
        ,
        "Ext.data.JsonWriter":"icon-cls"
        ,
        "Ext.data.MemoryProxy":"icon-cls"
        ,
        "Ext.data.Node":"icon-cls"
        ,
        "Ext.data.Record":"icon-cls"
        ,
        "Ext.data.Request":"icon-cls"
        ,
        "Ext.data.Response":"icon-cls"
        ,
        "Ext.data.ScriptTagProxy":"icon-cls"
        ,
        "Ext.data.SortTypes":"icon-static"
        ,
        "Ext.data.Store":"icon-cls"
        ,
        "Ext.data.Store.Error":"icon-cls"
        ,
        "Ext.data.Tree":"icon-cls"
        ,
        "Ext.data.Types":"icon-static"
        ,
        "Ext.data.XmlReader":"icon-cls"
        ,
        "Ext.data.XmlStore":"icon-cls"
        ,
        "Ext.data.XmlWriter":"icon-cls"
        ,
        "Ext.dd.DD":"icon-cls"
        ,
        "Ext.dd.DDProxy":"icon-cls"
        ,
        "Ext.dd.DDTarget":"icon-cls"
        ,
        "Ext.dd.DragDrop":"icon-cls"
        ,
        "Ext.dd.DragDropMgr":"icon-static"
        ,
        "Ext.dd.DragSource":"icon-cls"
        ,
        "Ext.dd.DragTracker":"icon-cls"
        ,
        "Ext.dd.DragZone":"icon-cls"
        ,
        "Ext.dd.DropTarget":"icon-cls"
        ,
        "Ext.dd.DropZone":"icon-cls"
        ,
        "Ext.dd.PanelProxy":"icon-cls"
        ,
        "Ext.dd.Registry":"icon-static"
        ,
        "Ext.dd.ScrollManager":"icon-static"
        ,
        "Ext.dd.StatusProxy":"icon-cls"
        ,
        "Ext.direct.JsonProvider":"icon-cls"
        ,
        "Ext.direct.PollingProvider":"icon-cls"
        ,
        "Ext.direct.Provider":"icon-cls"
        ,
        "Ext.direct.RemotingProvider":"icon-cls"
        ,
        "Ext.form.Action":"icon-cls"
        ,
        "Ext.form.Action.DirectLoad":"icon-cls"
        ,
        "Ext.form.Action.DirectSubmit":"icon-cls"
        ,
        "Ext.form.Action.Load":"icon-cls"
        ,
        "Ext.form.Action.Submit":"icon-cls"
        ,
        "Ext.form.BasicForm":"icon-cls"
        ,
        "Ext.form.Checkbox":"icon-cmp"
        ,
        "Ext.form.CheckboxGroup":"icon-cmp"
        ,
        "Ext.form.ComboBox":"icon-cmp"
        ,
        "Ext.form.CompositeField":"icon-cmp"
        ,
        "Ext.form.DateField":"icon-cmp"
        ,
        "Ext.form.DisplayField":"icon-cmp"
        ,
        "Ext.form.Field":"icon-cmp"
        ,
        "Ext.form.FieldSet":"icon-cmp"
        ,
        "Ext.form.FormPanel":"icon-cmp"
        ,
        "Ext.form.Hidden":"icon-cmp"
        ,
        "Ext.form.HtmlEditor":"icon-cmp"
        ,
        "Ext.form.Label":"icon-cmp"
        ,
        "Ext.form.NumberField":"icon-cmp"
        ,
        "Ext.form.Radio":"icon-cmp"
        ,
        "Ext.form.RadioGroup":"icon-cmp"
        ,
        "Ext.form.SliderField":"icon-cmp"
        ,
        "Ext.form.TextArea":"icon-cmp"
        ,
        "Ext.form.TextField":"icon-cmp"
        ,
        "Ext.form.TimeField":"icon-cmp"
        ,
        "Ext.form.TriggerField":"icon-cmp"
        ,
        "Ext.form.TwinTriggerField":"icon-cmp"
        ,
        "Ext.form.VTypes":"icon-static"
        ,
        "Ext.grid.AbstractSelectionModel":"icon-cls"
        ,
        "Ext.grid.BooleanColumn":"icon-cls"
        ,
        "Ext.grid.CellSelectionModel":"icon-cls"
        ,
        "Ext.grid.CheckboxSelectionModel":"icon-cls"
        ,
        "Ext.grid.Column":"icon-cls"
        ,
        "Ext.grid.ColumnModel":"icon-cls"
        ,
        "Ext.grid.DateColumn":"icon-cls"
        ,
        "Ext.grid.EditorGridPanel":"icon-cmp"
        ,
        "Ext.grid.GridDragZone":"icon-cls"
        ,
        "Ext.grid.GridPanel":"icon-cmp"
        ,
        "Ext.grid.GridView":"icon-cls"
        ,
        "Ext.grid.GroupingView":"icon-cls"
        ,
        "Ext.grid.NumberColumn":"icon-cls"
        ,
        "Ext.grid.PropertyColumnModel":"icon-cls"
        ,
        "Ext.grid.PropertyGrid":"icon-cmp"
        ,
        "Ext.grid.PropertyRecord":"icon-cls"
        ,
        "Ext.grid.PropertyStore":"icon-cls"
        ,
        "Ext.grid.RowNumberer":"icon-cls"
        ,
        "Ext.grid.RowSelectionModel":"icon-cls"
        ,
        "Ext.grid.TemplateColumn":"icon-cls"
        ,
        "Ext.layout.AbsoluteLayout":"icon-cls"
        ,
        "Ext.layout.AccordionLayout":"icon-cls"
        ,
        "Ext.layout.AnchorLayout":"icon-cls"
        ,
        "Ext.layout.AutoLayout":"icon-cls"
        ,
        "Ext.layout.BorderLayout":"icon-cls"
        ,
        "Ext.layout.BorderLayout.Region":"icon-cls"
        ,
        "Ext.layout.BorderLayout.SplitRegion":"icon-cls"
        ,
        "Ext.layout.BoxLayout":"icon-cls"
        ,
        "Ext.layout.CardLayout":"icon-cls"
        ,
        "Ext.layout.ColumnLayout":"icon-cls"
        ,
        "Ext.layout.ContainerLayout":"icon-cls"
        ,
        "Ext.layout.FitLayout":"icon-cls"
        ,
        "Ext.layout.FormLayout":"icon-cls"
        ,
        "Ext.layout.HBoxLayout":"icon-cls"
        ,
        "Ext.layout.MenuLayout":"icon-cls"
        ,
        "Ext.layout.TableLayout":"icon-cls"
        ,
        "Ext.layout.ToolbarLayout":"icon-cls"
        ,
        "Ext.layout.VBoxLayout":"icon-cls"
        ,
        "Ext.list.BooleanColumn":"icon-cls"
        ,
        "Ext.list.Column":"icon-cls"
        ,
        "Ext.list.ColumnResizer":"icon-cls"
        ,
        "Ext.list.DateColumn":"icon-cls"
        ,
        "Ext.list.ListView":"icon-cmp"
        ,
        "Ext.list.NumberColumn":"icon-cls"
        ,
        "Ext.list.Sorter":"icon-cls"
        ,
        "Ext.menu.BaseItem":"icon-cmp"
        ,
        "Ext.menu.CheckItem":"icon-cmp"
        ,
        "Ext.menu.ColorMenu":"icon-cmp"
        ,
        "Ext.menu.DateMenu":"icon-cmp"
        ,
        "Ext.menu.Item":"icon-cmp"
        ,
        "Ext.menu.Menu":"icon-cmp"
        ,
        "Ext.menu.MenuMgr":"icon-static"
        ,
        "Ext.menu.Separator":"icon-cmp"
        ,
        "Ext.menu.TextItem":"icon-cmp"
        ,
        "Ext.slider.MultiSlider":"icon-cmp"
        ,
        "Ext.slider.SingleSlider":"icon-cmp"
        ,
        "Ext.slider.Thumb":"icon-cls"
        ,
        "Ext.slider.Tip":"icon-cmp"
        ,
        "Ext.state.CookieProvider":"icon-cls"
        ,
        "Ext.state.Manager":"icon-static"
        ,
        "Ext.state.Provider":"icon-cls"
        ,
        "Ext.tree.AsyncTreeNode":"icon-cls"
        ,
        "Ext.tree.DefaultSelectionModel":"icon-cls"
        ,
        "Ext.tree.MultiSelectionModel":"icon-cls"
        ,
        "Ext.tree.RootTreeNodeUI":"icon-cls"
        ,
        "Ext.tree.TreeDragZone":"icon-cls"
        ,
        "Ext.tree.TreeDropZone":"icon-cls"
        ,
        "Ext.tree.TreeEditor":"icon-cmp"
        ,
        "Ext.tree.TreeFilter":"icon-cls"
        ,
        "Ext.tree.TreeLoader":"icon-cls"
        ,
        "Ext.tree.TreeNode":"icon-cls"
        ,
        "Ext.tree.TreeNodeUI":"icon-cls"
        ,
        "Ext.tree.TreePanel":"icon-cmp"
        ,
        "Ext.tree.TreeSorter":"icon-cls"
        ,
        "Ext.util.CSS":"icon-static"
        ,
        "Ext.util.ClickRepeater":"icon-cls"
        ,
        "Ext.util.Cookies":"icon-static"
        ,
        "Ext.util.DelayedTask":"icon-cls"
        ,
        "Ext.util.Format":"icon-static"
        ,
        "Ext.util.JSON":"icon-static"
        ,
        "Ext.util.MixedCollection":"icon-cls"
        ,
        "Ext.util.Observable":"icon-cls"
        ,
        "Ext.util.TaskRunner":"icon-cls"
        ,
        "Ext.util.TextMetrics":"icon-static"
        ,
        "Ext.Action":"icon-cls"
        ,
        "Ext.Ajax":"icon-static"
        ,
        "Ext.BoxComponent":"icon-cmp"
        ,
        "Ext.Button":"icon-cmp"
        ,
        "Ext.ButtonGroup":"icon-cmp"
        ,
        "Ext.ColorPalette":"icon-cmp"
        ,
        "Ext.Component":"icon-cls"
        ,
        "Ext.ComponentMgr":"icon-static"
        ,
        "Ext.CompositeElement":"icon-cls"
        ,
        "Ext.CompositeElementLite":"icon-cls"
        ,
        "Ext.Container":"icon-cmp"
        ,
        "Ext.CycleButton":"icon-cmp"
        ,
        "Ext.DataView":"icon-cmp"
        ,
        "Ext.DatePicker":"icon-cmp"
        ,
        "Ext.Direct":"icon-static"
        ,
        "Ext.Direct.Transaction":"icon-cls"
        ,
        "Ext.DomHelper":"icon-static"
        ,
        "Ext.DomQuery":"icon-static"
        ,
        "Ext.Editor":"icon-cmp"
        ,
        "Ext.Element":"icon-cls"
        ,
        "Ext.Error":"icon-cls"
        ,
        "Ext.EventManager":"icon-static"
        ,
        "Ext.EventObject":"icon-static"
        ,
        "Ext.FlashComponent":"icon-cmp"
        ,
        "Ext.FlashProxy":"icon-static"
        ,
        "Ext.Fx":"icon-cls"
        ,
        "Ext.History":"icon-static"
        ,
        "Ext.KeyMap":"icon-cls"
        ,
        "Ext.KeyNav":"icon-cls"
        ,
        "Ext.Layer":"icon-cls"
        ,
        "Ext.LoadMask":"icon-cls"
        ,
        "Ext.Loader":"icon-static"
        ,
        "Ext.MessageBox":"icon-static"
        ,
        "Ext.PagingToolbar":"icon-cmp"
        ,
        "Ext.Panel":"icon-cmp"
        ,
        "Ext.ProgressBar":"icon-cmp"
        ,
        "Ext.QuickTip":"icon-cmp"
        ,
        "Ext.QuickTips":"icon-static"
        ,
        "Ext.Resizable":"icon-cls"
        ,
        "Ext.Shadow":"icon-cls"
        ,
        "Ext.Spacer":"icon-cmp"
        ,
        "Ext.SplitBar":"icon-cls"
        ,
        "Ext.SplitBar.AbsoluteLayoutAdapter":"icon-cls"
        ,
        "Ext.SplitBar.BasicLayoutAdapter":"icon-cls"
        ,
        "Ext.SplitButton":"icon-cmp"
        ,
        "Ext.StoreMgr":"icon-static"
        ,
        "Ext.TabPanel":"icon-cmp"
        ,
        "Ext.TaskMgr":"icon-static"
        ,
        "Ext.Template":"icon-cls"
        ,
        "Ext.Tip":"icon-cmp"
        ,
        "Ext.ToolTip":"icon-cmp"
        ,
        "Ext.Toolbar":"icon-cmp"
        ,
        "Ext.Toolbar.Fill":"icon-cmp"
        ,
        "Ext.Toolbar.Item":"icon-cmp"
        ,
        "Ext.Toolbar.Separator":"icon-cmp"
        ,
        "Ext.Toolbar.Spacer":"icon-cmp"
        ,
        "Ext.Toolbar.TextItem":"icon-cmp"
        ,
        "Ext.Updater":"icon-cls"
        ,
        "Ext.Updater.BasicRenderer":"icon-cls"
        ,
        "Ext.Updater.defaults":"icon-cls"
        ,
        "Ext.Viewport":"icon-cmp"
        ,
        "Ext.Window":"icon-cmp"
        ,
        "Ext.WindowGroup":"icon-cls"
        ,
        "Ext.WindowMgr":"icon-static"
        ,
        "Ext.XTemplate":"icon-cls"
        ,
        "Array":"icon-cls"
        ,
        "Date":"icon-cls"
        ,
        "Ext":"icon-static"
        ,
        "Function":"icon-cls"
        ,
        "Number":"icon-cls"
        ,
        "String":"icon-cls"
};


