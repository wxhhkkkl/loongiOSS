var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';



var import_file_id = Request['import_file_id'];
var ne_no_s = Request['ne_no_s'];
var startDatew = '';
if(Request['starttime']!=null){
	startDatew = Request['starttime'];
}
var endDatew = '';
if(Request['endtime']!=null){
	endDatew = Request['endtime'];
}

function initParam(){
	if(pd===1){
		Ext.getCmp('west_panel').collapse(false);
		Ext.getCmp("starttime").setValue(startDatew);
		Ext.getCmp("endtime").setValue(endDatew);
		Ext.getCmp("ne_no").setValue(ne_no_s);
	}
}
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/importFile_findImportFileDetail.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ {
			name : 'company_name'
		}, {
			name : 'company_id'
		},
		{
			name : 'sn_num'
		}, 
		{
			name : 'old_info'
		}, {
			name : 'file_info'
		}, 
		{
			name : 'operate_result'
		}, {
			name : 'operate_desc'
		}, {
			name : 'oper_log_id'
		}, {
			name : 'sale_pay_order_id'
		}, {
			name : 'remark'
		}, {
			name : 'realName'
		}, {
			name : 'create_date'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	/*selectModelForChoice_stat,*/
			 	 
		{
    			header : "所属组织",
    			width : 180,
    			dataIndex : 'company_name'
    		}, 	 
		{
    			header : "组织ID",
    			width : 180,
    			dataIndex : 'company_id',
    				hidden : true
    		}, {
    			header : "设备SN",
    			width : 120,
    			dataIndex : 'sn_num'
    		}, {
    			header : "变更信息",
    			width : 300,
    			dataIndex : 'file_info',
    			renderer:function(value, meta, record) {
      				meta.attr ='style="white-space:normal;word-break:break-all;"';
          	       return value;
          	    }
    		},{
    			header : "原信息",
    			width : 300,
    			dataIndex : 'old_info',
    			renderer:function(value, meta, record) {
      				meta.attr ='style="white-space:normal;word-break:break-all;"';
          	       return value;
          	    }
    		}, {
    			header : "操作流水",
    			width : 70,
    			dataIndex : 'oper_log_id',
    			renderer:function(value, meta, record) {
    				var id = record.data.oper_log_id;
    				if(id){
    					return	 '<a href="javascript:void(0)" onclick="lookOperLog(\''+ id+ '\')">查看</a>';
    				}else{
    					return '无';
    				}
    				
          	    }
    		}, {
    			header : "租期变更流水",
    			width : 85,
    			dataIndex : 'sale_pay_order_id',
    			renderer:function(value, meta, record) {
    				var id = record.data.sale_pay_order_id;
    				if(id){
    					return	 '<a href="javascript:void(0)" onclick="lookSalePayOrderLog(\''+ id+ '\')">查看</a>';
    				}else{
    					return '无';
    				}
          	    }
    		}, {
    			header : "处理结果",
    			width : 70,
    			dataIndex : 'operate_result',
    			renderer:function(value){
    					if(value == 1){
    						return '成功';
    					}else{
    						return '失败';
    					}
    				},
    		},{
    			header : "结果描述",
    			width : 200,
    			dataIndex : 'operate_desc',
    			renderer:function(value, meta, record) {
      				meta.attr ='style="white-space:normal;word-break:break-all;"';
          	       return value;
          	    }
    		},
    		{
    			header : "记录时间",
    			width : 150,
    			renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d H:i:s");
    				}
    			   return '';
    			},
    			dataIndex : 'create_date'
    		}, {
    			header : "备注",
    			width : 150,
    			dataIndex : 'remark'
    		}
	]);
	
	
	function lookOperLog(id){
		parent.Ext.getCmp("tpanel_id").setActiveTab('logging_operation.jsp');
		var param = 'logging_operation.jsp?operlog_id='+id;
		parent.document.getElementById('iframe_logging_operation.jsp').src=param;
	}
	function lookSalePayOrderLog(id){
		parent.Ext.getCmp("tpanel_id").setActiveTab('sale_pay_order.jsp');
		var param = 'sale_pay_order.jsp?order_id='+id;
		parent.document.getElementById('iframe_sale_pay_order.jsp').src=param;
	}
	
	
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.Label({
						text : ' 包含下级:',
					}),				
					isQueryChildrenCheckBox,
					new Ext.form.TextField({
	       				id : "ne_no",
	       				width : 120,
	       				emptyText : '设备SN'
	       			}), 
	      			new Ext.form.ComboBox({
	    				id : 'operate_result',
	    				width : 85,
	    	            xtype : 'combo', 
	    	            name : 'operate_result',  
	    	            anchor : '100%',  
	    	            emptyText : '处理结果',  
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
					starttimecomponent
	       			,
	               new Ext.form.Label({
						text : '  到:'
	               }),
	               endtimecomponent,
	           {
					text : '查询',
					id:'searchbtn',
					iconCls :'silk-add',
					handler : function() {
						voltage_nextPageType = 'search';
						reloadData();
						
					}
				},{
					text : '重置',
					iconCls :'reloadicon',
					handler : function() {
						resetForm();
					}
				},'-',
//				{
//					text : '导出',
//					type : 'button',
//					iconCls :'exporticon',
//					id : 'export_button',
//					handler : function(item) {
//						var count=choiceTable_stat.getStore().getCount();
//						if(count<1){
//							Ext.Msg.alert('提示', '无数据');
//							return;
//						}
//						var param = choiceStore_stat.baseParams;
//						var url =  webPath + 'mgr/statMrg_findOrderPayDetailDC.action?';
//						for(name in param){
//							url = url+'&'+name+"="+encodeURIComponent(param[name]);
//						}
//						window.location.href =url;
//
//					}
//				},'-'
				  ],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	function reloadData(){
		var actTime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s');
		if(actTime == null || actTime == ""){
			Ext.Msg.alert('提示', '请设置开始时间');
		}else{
			choiceStore_stat.baseParams={
					'nextPageType' : voltage_nextPageType,
					'company_id':car_company_id,
					'import_file_id':import_file_id,
					'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
					'ne_no' : Ext.getCmp("ne_no").getValue(),
					'operate_result' : Ext.getCmp("operate_result").getValue(),
					'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
					'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
					start:0,
					limit:page_size
			 };
			limitQuery('searchbtn',choiceStore_stat,false);
      }
	}
	
	function resetForm(){
		if(pd===1){
			pd=0;
			Ext.getCmp('west_panel').expand();
			import_file_id=null;
		}
		
		Ext.getCmp("ne_no").setValue();
		Ext.getCmp("operate_result").setValue();
		Ext.getCmp("starttime").setValue(currentTimeValue);
		Ext.getCmp("endtime").setValue();
	}

	//================树开始====================
	
	///==============树结束================
	 
Ext.onReady(function() {
	
	zd(import_file_id);
	var stat_panel = '';

		 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				id:'west_panel',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepanelcomponent ]
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			}
			],
			renderTo : 'import_file_detail'
		});

		// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
});
