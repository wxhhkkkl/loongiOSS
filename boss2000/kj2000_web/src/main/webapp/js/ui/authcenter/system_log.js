var winwidth = 900; // 增加或修改窗体宽度
var winheight = 380; // 增加或修改窗体高度
Ext.onReady( function() {
	Ext.QuickTips.init();
		//功能按钮权限控制
		var permission_store = getPermission();
	    permission_store.load();
		
	    var isExceptionDs = getDicData('isexception');
	    isExceptionDs.load();
	    
	    //加载数据
		function reloadData(){
			ds.baseParams = simple.getForm().getValues();
            ds.load({params:{start:0, limit:page_size}});                                                 
            grid.reconfigure(ds,cm);
		}
        // -------------------------------------------查询面板定义----------------------start-----------------------------//
		var simple = new Ext.FormPanel(
				{
					labelWidth :95, // label settings here cascade unless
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
					    //	alert('enter');
					    	if (simple.form.isValid()) {
					    	//	alert('enter');
					    		reloadData();
					    	}
					    },
					    scope: this
					}),
					autowidth :'true',
					buttonAlign :'left',
					items : [ {
	                    xtype :'panel',
					    layout:'column',
						items : [
							{
							    columnWidth: .33,
							    layout: 'form',
							    border: false,
							    items: [{
									xtype : 'numberfield',
									name : 'timelength',
									fieldLabel: '执行时长大于',
									maxLength : 10,
									maxLengthText : '最大长度10',
									minValue: 0,
									allowBlank : true
								}]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [new Ext.form.ComboBox({
									store :isExceptionDs,
									hiddenName :'isexception',
									valueField :'keyvalue',
									displayField :'keyname',
									fieldLabel: '是否异常',
									forceSelection :true,
									typeAhead :true,
									mode :'local',
									triggerAction :'all',
									selectOnFocus :true,
									width :145,
									editable :true
								})]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [{
									xtype : 'textfield',
									name : 'method',
									fieldLabel: '请求方法',
									allowBlank : true
								}]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [{
									name :'actionname',
									xtype :'textfield',
									fieldLabel: '请求方法名称',
									allowBlank :true
								}]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [{
									name :'starttime',
									xtype :'datetimefield',
									format: 'Y-m-d H:i:s',
									fieldLabel: '操作开始时间',
									allowBlank :true
								}]
							},
							{
								columnWidth: .33,
								layout: 'form',
								border: false,
								items: [{
									name :'endtime',
									xtype :'datetimefield',
									fieldLabel: '操作结束时间',
									format: 'Y-m-d H:i:s',
									allowBlank :true
								}]
							},
							{
								name :'btn01',
								xtype :'button',
								width :60,
								id :'medialocsearch',
								text :'查询',
								// disabled:
								// renderPermission('medialocsearch',permission_store),
								handler : function() {
								    if (simple.form.isValid()) {
								    	reloadData();
								    }	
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
								width :60,
								text :'重置',
								handler : function() {
									simple.form.reset();
								}
							} ]
					}]
				});
		simple.render('formpanel');
		// -------------------------------------------grid面板定义----------------------start-----------------------------//
		function isexceptionRender(value, metaData, record) {
			var index = isExceptionDs.find('keyvalue', record.get('isexception'));
		    var name = isExceptionDs.getAt(index) ? isExceptionDs.getAt(index).get('keyname') : '';
	    	return name;
		}
		var ds = new Ext.data.Store( {
			baseParams : {},
			proxy :new Ext.data.HttpProxy({
				method :'POST',
				url :webPath+'plat/systemLog_findPageSystemLog.action'
			}),
			reader :new Ext.data.JsonReader({root :'data',totalProperty :'totalCount'}, 
			[
			 	{name:'stamp'},
			 	{name:'isexception'},
			 	{name:'action'},
			 	{name:'method'},
			 	{name:'operator'},
			 	{name:'timelength'},
			 	{name:'params'},
			 	{name:'result'},
			 	{name:'exception'},
			 	{name:'actionname'}
			])
		});
		var sm = new Ext.grid.CheckboxSelectionModel( {
			checkOnly :false,
			singleSelect :true
		});
		var cm = new Ext.grid.ColumnModel([
		     new Ext.grid.RowNumberer(),
		     sm,
			{header :"操作时间",width :90,dataIndex :'stamp',sortable :true,renderer:parseDate},
			{header :"是否异常",width :40,dataIndex :'isexception',sortable :true,renderer:isexceptionRender},
			{header :"请求action",width :110,dataIndex :'action',sortable :true},
			{header :"请求方法",width :100,dataIndex :'method',sortable :true,hidden:true},
			{header :"action名称",width :100,dataIndex :'actionname',sortable :true},
			{header :"操作人",width :50,dataIndex :'operator',sortable :true},
			{header :"执行时长(ms)",width :60,dataIndex :'timelength',sortable :true},
			{header :"请求参数",width :130,dataIndex :'params',sortable :true,renderer:parseJsonObj},
			{header :"返回结果",width :100,dataIndex :'result',sortable :true,renderer:parseJsonObj},
			{header :"异常信息",width :100,dataIndex :'exception',sortable :true,hidden:true}
		]);
		cm.defaultSortable = true;
		var grid = new Ext.grid.GridPanel({
			title :'系统操作日志(***双击单条记录可查看详情***)',
			el :'topic-grid',
			ds :ds,
			cm :cm,
//			width :'auto',
			height :document.body.clientHeight - simple.getHeight(),
			viewConfig: {
	            forceFit:true
	        },
	        listeners:{
				rowdblclick : function(grid,row){
					Ext.getCmp("detialPanelId").getForm().loadRecord(grid.getSelectionModel().getSelected());
					Ext.getCmp("detailStartTimeId").setValue(parseDate(grid.getSelectionModel().getSelected().get('stamp')));
					Ext.getCmp("detailParamsId").setValue(parseJsonObj(grid.getSelectionModel().getSelected().get('params')));
					Ext.getCmp("detailResultId").setValue(parseJsonObj(grid.getSelectionModel().getSelected().get('result')));
					Ext.getCmp("detailExceptionId").setValue(parseJsonObj(grid.getSelectionModel().getSelected().get('exception')));
					detailWindow.show();
				}
			},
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
		reloadData();
		// -------------------------------------------grid面板定义----------------------end-----------------------------//
		var detailPanel = new Ext.FormPanel(
		{
			id :'detialPanelId',
			formid :'detailPanel',
			labelWidth :105, // label settings here cascade unless
			// overridden
			frame :true,
			bodyStyle :'padding: 5px',
			autowidth : true,
			layout:'column',
			buttonAlign :'center',
			items : [ 
						{
							columnWidth:.5,
							layout: 'form',
							border:false,
							items: [{
								xtype : 'textfield',
								name : 'operator',
								fieldLabel : '操作人',
								allowBlank : true,
								readOnly : true,
								anchor : '90%'
							}]
						},
						{
							columnWidth:.5,
							layout: 'form',
							border:false,
							items: [{
								id : 'detailStartTimeId',
								xtype : 'textfield',
								name : 'stamp',
								fieldLabel : '操作时间',
								allowBlank : true,
								readOnly : true,
								anchor : '90%'
							}]
						},
						{
							columnWidth:.5,
							layout: 'form',
							border:false,
							items: [{
								xtype : 'textfield',
								name : 'timelength',
								fieldLabel : '执行时长',
								allowBlank : true,
								readOnly : true,
								anchor : '90%'
							}]
						},
						{
							columnWidth:.5,
							layout: 'form',
							border:false,
							items: [{
								xtype : 'textfield',
								name : 'method',
								fieldLabel : '请求方法',
								allowBlank : true,
								readOnly : true,
								anchor : '90%'
							}]
						},
						{
							columnWidth:.5,
							layout: 'form',
							border:false,
							items: [{
								xtype : 'textfield',
								name : 'actionname',
								fieldLabel : '请求action名称',
								allowBlank : true,
								readOnly : true,
								anchor : '90%'
							}]
						},
						{
							columnWidth:1,
							layout: 'form',
							border:false,
							items: [{
								xtype : 'textfield',
								name : 'action',
								fieldLabel : '请求action',
								allowBlank : true,
								readOnly : true,
								anchor : '95%'
							}]
						},
						{
							columnWidth:1,
							layout: 'form',
							border:false,
							items: [{
								id : 'detailParamsId',
								xtype : 'textarea',
								height: 80,
								name : 'params',
								fieldLabel : '请求参数',
								allowBlank : true,
								readOnly : true,
								anchor : '95%'
							}]
						},
						{
							columnWidth:1,
							layout: 'form',
							border:false,
							items: [{
								id : 'detailResultId',
								xtype : 'textarea',
								name : 'result',
								fieldLabel : '返回结果',
								allowBlank : true,
								readOnly : true,
								anchor : '95%'
							}]
						},
						{
							columnWidth:1,
							layout: 'form',
							border:false,
							items: [{
								id : 'detailExceptionId',
								xtype : 'textarea',
								name : 'exception',
								fieldLabel : '异常信息',
								height: 100,
								allowBlank : true,
								readOnly : true,
								anchor : '95%'
							}]
						}
			]
		});
		var detailWindow = new Ext.Window( {
			title :'操作日志详细信息',
			modal :true,
			closeAction :'hide',
			maximizable: true,
			autoScroll :true,
			width :666,
			autoShow :true
		});
		detailWindow.add(detailPanel);
});