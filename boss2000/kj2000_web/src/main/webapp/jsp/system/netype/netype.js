
//3、定义数据源，从后台获得数据，具体到哪些字段被需要
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'neType/list',
//		url : webPath+'plat/platDictionary_getDicList.action',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		}, 
		[ {
			name : 'netypeId'
		},{
			name : 'netypeName'
		}, {
			name : 'netypeGroup'
		}]
	)
});
//3.组件：复选框
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//3.页面中心模块展示（带数据的结构展示）：每一个列都展示什么
var checkModelForChoice_car = new Ext.grid.ColumnModel([//列名
	//组件1：第一列复选框
//	selectModelForChoice_car, 
	//组件2：序号
//	new Ext.grid.RowNumberer(),
	//组件3：具体展示的列	
	{
		header : "类型ID",
		width : 80,
		dataIndex : 'netypeId'
	},{
		header : "类型名称",
		width : 150,
		dataIndex : 'netypeName'
	},{
		header : "分类",
		width : 80,
		dataIndex : 'netypeGroup',
		renderer:netype_group_renderer
	}
]);
checkModelForChoice_car.defaultSortable = true;
//2、配置：页面的中心模块
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,//复选框
	cm : checkModelForChoice_car,//多少列
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	//定义数据源
	store : choiceStore_car,
	tbar : [

		new Ext.form.TextField({ 
			id : "netypeName",
			width : 150,
			emptyText : '名称',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		}),

		{
			text : '查询',
			id:'search_btn',
			iconCls :'silk-add',
			handler : function() {
				voltage_nextPageType = 'search';
				reloadData();
			}
		},'-',
		{
			text : '重置',
			iconCls :'reloadicon',
			handler : function() {
				resetForm();
			}
		},
	],
	//附加按钮区
	listeners: {
        'render': function () {  
        	tbar_btn.render(this.tbar);   
        },
        'rowclick':function(grid,rowIndex ,e) {
        	var record=choiceStore_car.getAt(rowIndex).json;
        	reloadDataByClick(record.netypeId);
        }
    },
	//定义底部按钮区
    bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_car,
		displayInfo :true,
		displayMsg :'共{2}条',
		emptyMsg :"没有记录"
	})
});


//新增
var add_b_btn=new Ext.Button({		
	text : '新增',
	id:'scene_b_add',
	type :'button',
	iconCls :'silk-add',
	width :button_width,
	handler : function() {
		netype_add_win.init();
		netype_add_win.show();
	}
});
//修改按钮	
var mod_btn=new Ext.Button({		
	text :'修改',
	id :'scene_modify',
	width :button_width,
	type :'button',
	iconCls :'silk-application-edit',
	handler : function(item) {
	    var selArray = selectModelForChoice_car.getSelections();
		if (selArray.length == 1) {
			var record=selectModelForChoice_car.getSelections()[0];
			netype_edit_win.init(record);
			netype_edit_win.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		}
	}
});
//删除按钮	
var del_btn = new Ext.Button({		
	text : '删除',
	id:'scene_del',
	iconCls :'silk-delete',
	width :button_width,
	handler : function() {
		if(selectModelForChoice_car.hasSelection()){
			//直接获得选中的复选框
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1) {
				var record=selectModelForChoice_car.getSelections()[0];
				Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({//ajax请求后台
							url : platformPath + 'neType/delete',
							method:'GET',
							params : {'netypeId':record.get("netypeId")},
							  success : function(res, opts) {
								var retJson = Ext.util.JSON.decode(res.responseText);
								if (retJson && retJson.code == 200) {
									Ext.Msg.alert('提示', retJson.message);
								} else if (retJson) {
									Ext.Msg.alert('警告', retJson.message);
								} else {
									Ext.Msg.alert('警告', "失败");
								}
								choiceStore_car.reload();
							},
							failure : function(res, opts) {
								var retJson = Ext.util.JSON.decode(res.responseText);
								var msg = "异常错误";
								if (retJson && retJson.code == 200) {
									msg = retJson.message;
								}
								Ext.Msg.alert('警告', msg);
							}
						});
					}
				});
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
			
		}else{
			Ext.Msg.alert('警告', '请先选择数据！');
		}
	}
});
// 附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [add_b_btn,mod_btn,del_btn]  
});
//1、配置整个页面结构
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
 	Ext.QuickTips.init();
	var carMgrPanel = new Ext.Panel({
		renderTo : 'netype',
		width : 'auto',
		height : c_height,
		layout : 'border',
		//页面整体布局
		items : [{
			region : 'west',
			xtype :  'container',
			layout : 'fit',
			width: 310,
			margins: '5 5 0 5',
			height : c_height,
			items : [ choiceTable_car  ]
	     },{
				region : 'center',
				xtype :  'container',
				layout : 'fit',
				margins: '5 5 0 0',
				height : c_height,
				items : [ choiceTable_ntr_car  ]
		     }]
	});
	reloadData();
});


//----------------------------以下是方法-------------------------
function reloadData(){
	console.log(Ext.getCmp("netypeName"));
	var netypeName = Ext.getCmp("netypeName").getValue();
	
	choiceStore_car.baseParams={
		"netypeName":netypeName,
//		"s_isvalid":s_isvalid,
		start:0,
		limit:page_size
	};
//	choiceStore_car.load({});
	limitQuery('search_btn',choiceStore_car);
}
//刷新方法
function resetForm(){
	Ext.getCmp("netypeName").setValue();
}
