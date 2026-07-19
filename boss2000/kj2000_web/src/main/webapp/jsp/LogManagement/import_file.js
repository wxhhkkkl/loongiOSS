var winwidth = 350; // 增加或修改窗体宽度

var  car_nextPageType ='';
var c_width = '';
var c_height = '';


var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/importFile_findImportFile.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'import_file_id'//SN码
	}, {
		name : 'file_type'//SN码
	}, {
		name : 'file_url'
	}, {
		name : 'file_name'
	}, {
		name : 'record_num'
	}, {
		name : 'success_num'
	}, {
		name : 'fail_num'
	}, {
		name : 'operate_result'
	}, {
		name : 'operate_desc'
	}, {
		name : 'remark'
	} , {
		name : 'realName'
	}, {
		name : 'create_date'
	}])
});



var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		/*selectModelForChoice_car,*/ {
			header : "序号",
			width : 60,
			dataIndex : 'import_file_id'
		} , {
			header : "文件类型",
			width : 100,
			dataIndex : 'file_type',
			renderer:function(value, meta, record) {
				if(value==1){
					return '设备激活信息';
				}else{
					return value;
				}
      	    }
		}, {
			header : "导入文件",
			width : 300,
			dataIndex : 'file_name',
			renderer: function (value, cellmeta, record, rowIndex, columnIndex, store) {
				var url = record.data.file_url;
				var name =record.data.file_name;
				if(!name){
					name = "无";
				};
				if(!url){
					return name;
				};
				return	'<a href="'+url+'" >'+record.data.file_name+'</a>';
			}
		}, {
			header : "总条数",
			width : 80,
			dataIndex : 'record_num'
		}, {
			header : "处理成功数",
			width : 80,
			dataIndex : 'success_num'
		}, {
			header : "处理失败数",
			width : 80,
			dataIndex : 'fail_num'
		},{
			header : "上传结果",
			width : 80,
			dataIndex : 'operate_result',
			renderer:function(value, cellmeta, record, rowIndex, columnIndex, store){
				var record_num = record.data.record_num;
				var fail_num = record.data.fail_num;
				if(fail_num && record_num>fail_num){
					return '部分成功';
				}else if(record_num===fail_num){
					return '失败';
				}
  				if(value==1){
  					return '成功';
  				}else{
  					return '失败';
  				}
      	    }
		}, {
			header : "结果描述",
			width : 200,
			dataIndex : 'operate_desc',
			renderer:function(value, meta, record) {
  				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
      	       return value;
      	    }
		},{
			header : "导入时间",
			width : 160,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
			dataIndex : 'create_date'
		},{
			header : "操作人",
			width : 100,
			dataIndex : 'realName'
		},{
			header: "详情",
			dataIndex:"详情",
			width:200,
			renderer: 
				function(value, cellmeta, record, rowIndex, columnIndex, store){
					var id = record.data.import_file_id;
					return '<a href="javascript:void(0)" onclick="lookDetail(\''+ id+ '\')">查看</a>';
				}
		}]);

function openOtherTab(id){
	parent.Ext.getCmp("tpanel_id").setActiveTab('import_file_detail.jsp');
	var param = 'import_file_detail.jsp?import_file_id='+id;
	if(choiceStore_car.baseParams.ne_no){
		param+='&ne_no_s='+choiceStore_car.baseParams.ne_no;
	}
	if(choiceStore_car.baseParams.starttime){
		param+='&starttime='+choiceStore_car.baseParams.starttime;
	}
	if(choiceStore_car.baseParams.endtime){
		param+='&endtime='+choiceStore_car.baseParams.endtime;
	}
	parent.document.getElementById('iframe_import_file_detail.jsp').src=param;
}
function lookDetail(id){
	openOtherTab(id);
}




var tbar_btn =  new Ext.Toolbar({  
 
});  
var currentTimeValue = Ext.util.Format.date(curDate,'Y-m-d 00:00:00');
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
//        	new Ext.form.Label({
//				id:'isQueryChildrenLabel',
//				hidden:true,
//				text : '包含下级:'
//			}),	
//			isQueryChildrenCheckBox,
//      			new Ext.form.Label({
//       				text : '设备别名 ',
//       			}),
//       			new Ext.form.TextField({
//       				id : "device_name",
//       				width : 120,
//       				emptyText : 'SN/别名'
//       			}), 
       			new Ext.form.TextField({
       				id : "ne_no",
       				width : 120,
       				emptyText : '设备SN'
       			}), 
      			new Ext.form.TextField({
      				id : "file_name",
      				emptyText : '文件名',
       				width : 120,
       			}),
       			new Ext.form.TextField({
       				id : "create_by",
       				width : 100,
       				emptyText : '操作人'
       			}),  new Ext.form.ComboBox({
    				id : 'operate_result',
    				width : 85,
    	            xtype : 'combo', 
    	            name : 'operate_result',  
    	            anchor : '100%',  
    	            emptyText : '导入状态',  
    	            mode : 'local',  
    	            store : new Ext.data.SimpleStore({  
    	                        fields : ['value', 'text'],  
    	                        data : [['0', '失败'],  
    	                                 ['1', '成功'] 
    	                                 ]
    	                    }),  
    	            triggerAction:'all',  
    	            valueField : 'value',  
    	            displayField : 'text' 
    			}),
       			new Ext.form.Label({
					text : '  导入时间从:'
				}),
       			starttimecomponent,
               new Ext.form.Label({
					text : '  到:'
               }),
               endtimecomponent,
           {
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							car_nextPageType = 'search';
      							reloadDataBySearch();
      					   }
      			},{
      				text : '重置',
      				iconCls :'reloadicon',
      				handler : function() {
      							resetForm();
      					   }
      			},
//      			{
//					text : '导出',
//					type : 'button',
//					iconCls :'exporticon',
//					id : 'export_button',
//					handler : function(item) {
//						
//						var count=choiceTable_car.getStore().getCount();
//						if(count<1){
//							Ext.Msg.alert('提示', '无数据');
//							return;
//						}
//						var param = choiceStore_car.baseParams;
//						var url =  webPath + 'mgr/device_findLoggingSaasReportSendHistoryDC.action?';
//						for(name in param){
//							url = url+'&'+name+"="+encodeURIComponent(param[name]);
//						}
//						window.location.href =url;
//					}
//				}
                  ]
		}],
	        listeners: {  
	            'render': function () {  
	            	tbar_btn.render(this.tbar);   
	            }  
	        },
	        bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : 10,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});



function reloadDataBySearch(){
//	var device_name = Ext.getCmp("device_name").getValue();
	var starttime =Ext.getCmp("starttime").getValue();// Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:m:s');
	var endtime = Ext.getCmp("endtime").getValue();// Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:m:s');
//	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	
	choiceStore_car.baseParams={
		'create_by':Ext.getCmp("create_by").getValue(),
//		'device_name':device_name,
		'ne_no':Ext.getCmp("ne_no").getValue(),
		'file_name':Ext.getCmp("file_name").getValue(),
//		'isQueryChildren':_isQueryChildren,
		'starttime':starttime,
		'endtime':endtime,
		'nextPageType':car_nextPageType,
		'operate_result':Ext.getCmp("operate_result").getValue(),
		start:0,
		limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car);
}


Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'import_file_div',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		reloadDataBySearch();
});



function resetForm(){
//			Ext.getCmp("device_name").setValue();
			Ext.getCmp("starttime").setValue(currentTimeValue);
			Ext.getCmp("endtime").setValue();
			Ext.getCmp("file_name").setValue();
			Ext.getCmp("ne_no").setValue();
			Ext.getCmp("create_by").setValue();
			Ext.getCmp("operate_result").setValue();
			
}

