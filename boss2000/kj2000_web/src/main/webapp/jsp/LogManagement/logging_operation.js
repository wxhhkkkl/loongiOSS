var winwidth = 350; // 增加或修改窗体宽度

var  car_nextPageType ='';
var c_width = '';
var c_height = '';

var operlog_id = Request['operlog_id'];
zd(operlog_id);


var searchValue_org='';
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findLoggingOperation.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'company_name'//SN码
	}, {
		name : 'RES_TYPE_NAME'
	}, {
		name : 'FUN_NAME'
	},{
		name : 'RES_NAME'
	}, {
		name : 'OPER_DESC'
	}, {
		name : 'OPER_TIME'
	}, {
		name : 'USER_NAME'
	}, {
		name : 'IS_SUCCESS'
	},{
		name : 'ne_no'
	} ])
});






var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		/*selectModelForChoice_car,*/ {
			header : "组织名称",
			width : 180,
			dataIndex : 'company_name',
		} ,{
			header : "操作对象类型",
			width : 150,
			dataIndex : 'RES_TYPE_NAME',
			renderer:opre_log_renderer
		},{
			header : "操作对象",
			width : 150,
			dataIndex : 'RES_NAME',	
		},{
			header : "操作类型",
			width : 120,
			dataIndex : 'FUN_NAME',
		}, {
			header : "操作说明",
			width : 200,
			dataIndex : 'OPER_DESC',
		},{
			header : "操作时间",
			width : 160,
			dataIndex : 'OPER_TIME',
		}, {
			header : "操作人",
			width : 160,
			dataIndex : 'USER_NAME',
		}, {
			header : "操作状态",
			width : 100,
			dataIndex : 'IS_SUCCESS',
		}]);


var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
        columns: 19,   
        floatable:true,  
        defaults: {  
            scale: 'small'  
        }, items:[
        	new Ext.form.Label({
				id:'isQueryChildrenLabel',
				text : '包含下级:'
			}),	
			isQueryChildrenCheckBox,

			new Ext.form.ComboBox({
				id : 'RES_TYPE_NAME',
				width : 115,
	            xtype : 'combo', 
	            id:'RES_TYPE_NAME',
	            name : 'RES_TYPE_NAME',  
	            anchor : '100%',  
	            emptyText : '操作对象类型',  
	            mode : 'local',  
	            store : new Ext.data.SimpleStore({  
	                        fields : ['value', 'text'],  
	                        data : [['0', '全部'],  
	                                 ['user', '用户'],  
	                                 ['company', '组织'],
	                                 ['ne','设备']]
	                    }),  
	            triggerAction:'all',  
	            valueField : 'value',  
	            displayField : 'text' 
			}),
       			new Ext.form.TextField({
       				id : "funName",
       				width : 80,
       				emptyText : '操作类型'
       			}), 
//      			new Ext.form.Label({
//       				text : '操作对象名称',
//       			}),
       			new Ext.form.TextField({
       				id : "resName",
       				width : 80,
       				emptyText : '操作对象名称'
       			}),  
//       			new Ext.form.Label({
//					text : '日志时间范围:'
//				}),
       			new Ext.form.Label({
					text : '  导入时间从:'
				}),
       			starttimecomponent,
               new Ext.form.Label({
					text : '  到:'
               }),
               endtimecomponent
               ,{
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							car_nextPageType = 'search';
      							reloadData();
      					   }
      			},{
      				text : '重置',
      				iconCls :'silk-add',
      				handler : function() {
      							resetForm();
      					   }
      			},{
					text : '导出',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button',
					handler : function(item) {
						var count=choiceTable_car.getStore().getCount();
						if(count<1){
							Ext.Msg.alert('提示', '无数据');
							return;
						}
						var param = choiceStore_car.baseParams;
						var url =  webPath + 'mgr/device_findLoggingOperationDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				}, 
                  ]
		}],
	        listeners: {  
	            'render': function () {  
//	            	tbar_btn.render(this.tbar);   
	            }  
	        },
	        bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});



function reloadData(){
	var funName = Ext.getCmp("funName").getValue();
	var RES_TYPE_NAME = Ext.getCmp("RES_TYPE_NAME").getValue();
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	var resTypeName = Ext.getCmp("resName").getValue();
	var starttime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
	var endtime =  Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
	choiceStore_car.baseParams={
		'company_id':car_company_id,
		'operlog_id':operlog_id,
		'funName':funName,
		'RES_TYPE_NAME':RES_TYPE_NAME,
		'isQueryChildren':_isQueryChildren,
		'resName':resTypeName,
		'starttime':starttime,
		'endtime':endtime,
		'nextPageType':car_nextPageType,
		start:0,
		limit:page_size
	};
//	choiceStore_car.load({});
	limitQuery('searchbtn',choiceStore_car);
}




Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'logging_operation',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 
			          {
				region : 'west',
				id:'west_panel',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ vendor_tree_sheet ]//treepanelcar2
			}
			, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
});

//组织tree sheet页
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织列表',
		layout : 'fit',
		items : [treepanelcomponent],
		id : 'tab_vendor'
	}]
	
	
});

function initParam(){
	if(pd===1){
		Ext.getCmp('west_panel').collapse(false);
		Ext.getCmp("starttime").setValue();
		Ext.getCmp("endtime").setValue();
	}
}

function resetForm() {
	if (pd === 1) {
		pd = 0;
		Ext.getCmp('west_panel').expand();
	}
	Ext.getCmp("RES_TYPE_NAME").setValue('0');
	Ext.getCmp("resName").setValue();
	Ext.getCmp("funName").setValue();
	Ext.getCmp("starttime").setValue(currentTimeValue);
	Ext.getCmp("endtime").setValue();
}
