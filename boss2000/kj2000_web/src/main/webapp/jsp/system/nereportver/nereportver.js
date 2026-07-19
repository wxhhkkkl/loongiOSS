var winwidth = 350; // 增加或修改窗体宽度
var car_nextPageType ='';
var c_width = '';
var c_height = '';

var button_width='60';
//3、定义数据源，从后台获得数据，具体到哪些字段被需要
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'neReportver/list',
//		url : webPath+'plat/platDictionary_getDicList.action',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		}, 
		[ {
			name : 'reportverId'
		},{
			name : 'reportName'
		}, {
			name : 'resUrl'
		}, {
			name : 'printUrl'
		}, {
			name : 'hasBannerVideo'
		}, {
			name : 'orderNo'
		}, {
			name : 'remark'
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
		header : "报告版本ID",
		width : 85,
		dataIndex : 'reportverId'
	},{
		header : "报告版本名称",
		width : 150,
		dataIndex : 'reportName',
		renderer:function(value, meta, record) {
			meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
	       return value;
	    }
	},{
		header : "资源路径",
		width : 300,
		dataIndex : 'resUrl',
		renderer:function(value, meta, record) {
				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
  	       return value;
  	    }
	},{
		header : "打印路径",
		width : 200,
		dataIndex : 'printUrl',
		renderer:function(value, meta, record) {
				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
  	       return value;
  	    }
	},{
		header : "是否有视频",
		width : 80,
		dataIndex : 'hasBannerVideo',
		renderer:function(value){
			if(value === 0){
				return '无';
			}else if(value === 1){
				return '有';
			};
			return value;
		}
	},{
		header : "排序",
		width : 70,
		dataIndex : 'orderNo'
	},{
		header : "备注",
		width : 150,
		dataIndex : 'remark',
		renderer : function(value, meta, record) {
			meta.attr = 'style="white-space:normal;word-break:break-all;"'; // 实现自动换行功能
			return value;
		}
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
			id : "reportName",
			width : 150,
			emptyText : '报告名称',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		}),new Ext.form.TextField({ 
			id : "reportverId",
			width : 100,
			emptyText : '报告ID',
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
		}
	],
	//附加按钮区
	listeners: {  
        'render': function () {  
        	tbar_btn.render(this.tbar);   
        }  
    },
	//定义底部按钮区
    bbar :new Ext.PagingToolbar({
		id :'ptb',
		pageSize : page_size,
		store :choiceStore_car,
		displayInfo :true,
		displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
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
				console.log(record);
				Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({//ajax请求后台
							url : platformPath + 'neReportver/delete',
							method:'GET',
							params : {'reportverId':record.get("reportverId")},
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
		renderTo : 'nereportver',
		width : 'auto',
		height : c_height,
		layout : 'border',
		//页面整体布局
		items : [{
			region : 'center',
			xtype :  'container',
			layout : 'fit',
			height : c_height,
			items : [ choiceTable_car  ]
	     }]
	});
	reloadData();
});


//----------------------------以下是方法-------------------------
function reloadData(){
	var reportName = Ext.getCmp("reportName").getValue();
	var reportverId = Ext.getCmp("reportverId").getValue();
	choiceStore_car.baseParams={
		"reportName":reportName,
		"reportverId":reportverId,
		start:0,
		limit:page_size
	};
	limitQuery('search_btn',choiceStore_car);
}
//刷新方法
function resetForm(){
	Ext.getCmp("reportName").setValue();
	Ext.getCmp("reportverId").setValue();
}
