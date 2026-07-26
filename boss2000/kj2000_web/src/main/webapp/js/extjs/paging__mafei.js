Ext.onReady(function(){

	Ext.QuickTips.init();
	var sm = new Ext.grid.CheckboxSelectionModel({singleSelect:true},{header:"选择"});
    var cm = new Ext.grid.ColumnModel([
        new Ext.grid.RowNumberer(),
        sm,
		{header: "menuid", width: 120, dataIndex: 'menuid', sortable: true,hidden: true},
		{header: "menuname", width: 100, dataIndex: 'menuname', sortable: true},
		{header: "menucode", width: 100, dataIndex: 'menucode', sortable: true},
		{header: "menucode", width: 100, dataIndex: 'menucode', sortable: true},
		{header: "menucode", width: 120, dataIndex: 'menucode', sortable: true}
    ]);
    cm.defaultSortable = true;
    var ds=new Ext.data.Store({
                    proxy: new Ext.data.HttpProxy({method:'get',url:'/auth_menus/ajax'}
					),
                    reader: new Ext.data.JsonReader({
                        root: 'data',
                        totalProperty:'totalCount'
                   },['menuid','menuname', 'menucode'])});

	var tb = new Ext.Toolbar();
	//tb.render('toolbar');
	tb.addButton(new Ext.Button({width:100,type:'button',text: '放11大',handler: function(item)
		{alert('test');}}));

    var grid = new Ext.grid.GridPanel({
        el: 'topic-grid',
        ds: ds,
        autoHeight:true,
        cm:cm,
		autowidth:'true',
		//height:320,
                autoheight:'ture',
        title: '用户列表',
		/*
		tbar:[
        {
            text: '增加',handler:function(){
				alert("test");
			}
        },{
			//new Ext.Toolbar.Button({text: '放大', handler: function(item){alert('test')}})
		}],
		*/
		tbar:tb,
        bbar: new Ext.PagingToolbar({
            pageSize: 10,
            store: ds,
            displayInfo: true,
            displayMsg: '显示第 {0} 条到 {1} 条记录，一共 {2} 条',
            emptyMsg: "没有记录"
        })
    });
     grid.render();
     ds.load({params:{start:0,limit:10}});
});