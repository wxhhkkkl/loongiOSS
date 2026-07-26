var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findSummaryDeviceForScene.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_name'
		}, {
			name : 'sn_num'
		}, {
			name : 'device_name'
		}, {
			name : 'reportNum'
		}, {
			name : 'wxPay'
		}, {
			name : 'totalFee'
		}, {
			name : 'trans'
		}, {
			name : 'singlePrice'
		}, {
			name : 'output'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     		 {
    			header : "组织",
    			width : 100,
    			dataIndex : 'sn_num',
    		}, {
    			header : "SN码",
    			width : 80,
    			dataIndex : 'sn_num',
    		}, {
    			header : "别名",
    			width : 80,
    			dataIndex : 'device_name'
    		}, {
    			header : "总检测数",
    			width : 80,
    			dataIndex : 'reportNum'
    		},{
    			header : "现金支付数",
    			width : 80,
    			dataIndex : 'wxPay'
    		}, {
    			header : "支付金额",
    			width : 80,
    			dataIndex : 'totalFee'
    		}, {
    			header : "转化率",
    			width : 80,
    			dataIndex : 'trans'
    		}, {
    			header : "客单价",
    			width : 80,
    			dataIndex : 'singlePrice'
    		}, {
    			header : "单台日产出",
    			width : 80,
    			dataIndex : 'output'
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
//				new Ext.form.Label({
//							text : '时间范围:'
//						}),
						new Ext.form.DateField({
							id : "s_starttime_car",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: currentTime,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime_car").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("e_endtime_car").getValue();
								var npse1 = new Date(npse).getTime();
//								var chashu = (npse1 - nps1) / 86400000;
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("e_endtime_car").setValue(nps3);
								}
								
							}
						}
						}),
						new Ext.form.DateField({
							id : "e_endtime_car",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间',
							value: new Date(),
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime_car").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("e_endtime_car").getValue();
								var npse1 = new Date(npse).getTime();

//								var chashu = (npse1 - nps1) / 86400000;
								if((npse1 - nps1) == 0) {
									Ext.Msg.alert("提示", "时间段不能设置成同一时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("s_starttime_car").setValue(nps3);
								}
								var chashu = (npse1 - nps1) / 86400000;
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("s_starttime_car").setValue(nps3);
								}
								
							}
						}
						}),
						
						{
							text : '查询',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						} ,'-',{
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
								
							}
						}, '-'],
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
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function resetForm(){
		Ext.getCmp("s_starttime_car").setValue();
		Ext.getCmp("e_endtime_car").setValue();
	}	
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} ],
			renderTo : 'operating_summary'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    reloadData();
});
