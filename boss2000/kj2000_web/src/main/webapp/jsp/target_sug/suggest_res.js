
//3、定义数据源，从后台获得数据，具体到哪些字段被需要
var choiceTable_res_store = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : platformPath+'suggest/tsIndexResSaas/list',
//		url : webPath+'plat/platDictionary_getDicList.action',
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'result.records',
			totalProperty : 'result.total'
		}, 
		[ {
			name : 'saasResId'
		},{
			name : 'saasTemplateName'
		},{
			name : 'templateDescribe'
		}, {
			name : 'templateDescribeEn'
		}, {
			name : 'resType'
		}, {
			name : 'resId'
		}, {
			name : 'resName'
		}, {
			name : 'enableStatus'
		}, {
			name : 'createDate'
		}, {
			name : 'remark'
		}]
	),
//	listener:{
//	    "load":function(){
//	    	choiceTable_res_car.getSelectionModel().selectRow(0,true); 
//	   }
//	},
	exception:function(){
		Ext.Msg.alert("数据读取失败！");
    }
});
//3.组件：复选框
var selectModelForChoice_res_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//3.页面中心模块展示（带数据的结构展示）：每一个列都展示什么
var checkModelForChoice_res_car = new Ext.grid.ColumnModel([//列名
	//组件1：第一列复选框
//	selectModelForChoice_res_car, 
	//组件2：序号
//	new Ext.grid.RowNumberer(),
	//组件3：具体展示的列	
	{
		header : "ID",
		hidden:true,
		dataIndex : 'saasResId'
	},{
		header : "源ID",
		width : 50,
//		width:'20%',
		hidden:true,
		dataIndex : 'resId'
	},{
		header : "配置源",
		width:180,
		dataIndex : 'resName'
	},{
		header : "状态",
		width:40,
		dataIndex : 'enableStatus',
		renderer:function(value){
			if(value===0){
				return "禁用";
			}else{
				return "可用";
			}
		}
	},{
		header : "描述",
		width : 250,
//		width:'60%',
		dataIndex : 'templateDescribe'
	}
]);
checkModelForChoice_res_car.defaultSortable = true;
//2、配置：页面的中心模块
var choiceTable_res_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_res_car,//复选框
	cm : checkModelForChoice_res_car,//多少列
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	//定义数据源
	store : choiceTable_res_store,
	tbar : [

		new Ext.form.TextField({ 
			id : "resName",
			width : 150,
			emptyText : '完整SN或机构名',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		}),

		{
			text : '查询',
			id:'search_btn',
			iconCls :'searchicon',
			handler : function() {
				voltage_nextPageType = 'search';
				reloadResData();
			}
		},'-',
		{
			text : '重置',
			iconCls :'reloadicon',
			handler : function() {
				resetResForm();
			}
		},
	],
	//附加按钮区
	listeners: {
        'render': function () {  
        	tbar_res_btn.render(this.tbar);   
        },
        'rowclick':function(grid,rowIndex ,e) {
        	var record=choiceTable_res_store.getAt(rowIndex).json;
        	reloadResDataByClick(record.saasResId);
        }
    },
	//定义底部按钮区
    bbar :new Ext.PagingToolbar({
//		id :'ptb_res',
		pageSize : page_size,
		store :choiceTable_res_store,
		displayInfo :true,
		displayMsg :'共{2}条',
		emptyMsg :"没有记录"
	})
});

function reloadBySearch(){
	var resRecord = getClickRowRecord();
	if(resRecord){
		reloadData(resRecord.get('saasResId'));
	}
}

function getClickRowRecord(){
	var selArray = selectModelForChoice_res_car.getSelections();
	if (selArray.length == 1) {
		var record=selectModelForChoice_res_car.getSelections()[0];
		return record;
	} else {
		Ext.Msg.alert('警告', '请选择1条配置数据！');
		return null;
	}
}

function reloadResDataByClick(id){
	reloadData(id);
}

//新增
var add_b_btn=new Ext.Button({		
	text : '导入',
	id:'scene_b_add',
	type :'button',
	iconCls :'exporticon',
	width :button_width,
	handler : function() {
		batch_import_win.init();
		batch_import_win.show();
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
	    var selArray = selectModelForChoice_res_car.getSelections();
		if (selArray.length == 1) {
			var record=selectModelForChoice_res_car.getSelections()[0];
			batch_edit_win.init(record);
			batch_edit_win.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		}
	}
});

//删除按钮	
var del_res_btn = new Ext.Button({		
	text : '删除',
	id:'scene_del',
	iconCls :'silk-delete',
	width :button_width,
	handler : function() {
		var resRecord = getClickRowRecord();
		if(!resRecord){
			return;
		};
		Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
			if (button == 'yes') {
				Ext.Ajax.request({//ajax请求后台
					url : platformPath + 'suggest/tsIndexResSaas/delete',
					method:'GET',
					params : {'id':resRecord.get("saasResId")},
					  success : function(res, opts) {
						var retJson = Ext.util.JSON.decode(res.responseText);
						if (retJson && retJson.code == 200) {
							Ext.Msg.alert('提示', retJson.message);
						} else if (retJson) {
							Ext.Msg.alert('警告', retJson.message);
						} else {
							Ext.Msg.alert('警告', "失败");
						}
						choiceTable_res_store.reload();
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
	}
});
// 附加按钮总调度
var tbar_res_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [add_b_btn,mod_btn,del_res_btn]  
});



//----------------------------以下是方法-------------------------
function reloadResData(){
	choiceTable_res_store.baseParams={
		"resName":Ext.getCmp("resName").getValue(),
		start:0,
		limit:page_size
	};
//	choiceTable_res_car.load({});
	limitQuery('search_btn',choiceTable_res_store);
}
//刷新方法
function resetResForm(){
	Ext.getCmp("resName").setValue();
}
