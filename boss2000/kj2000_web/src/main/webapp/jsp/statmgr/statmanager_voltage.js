var  viewSizeObj = Ext.getBody().getViewSize();
var 	c_width = viewSizeObj.width;
var 	c_height = viewSizeObj.height;
var voltage_nextPageType = '';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_voltagestat.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'ne_id'
		}, {
			name : 'ne_no'
		}, {
			name : 'ne_simcard_no'
		}, {
			name : 'car_id'
		}, {
			name : 'car_model'
		}, {
			name : 'car_number'
		}, {
			name : 'motor_type'
		}, {
			name : 'motor_number'
		}, {
			name : 'owner_company'
		}, {
			name : 'owner'
		}, {
			name : 'remark'
		}, {
			name : 'create_user'
		}, {
			name : 'owner_tel'
		}, {
			name : 'owner'
		}, {
			name : 'owner_address'
		}, {
			name : 'create_time'
		}, {
			name : 'device_status'
		}, {
			name : 'device_voltage'
		}])
	});

	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     		 {
    			header : "终端id",
    			width : 80,
    			dataIndex : 'ne_id',
    			hidden : true
    		}, {
    			header : "终端编号",
    			width : 80,
    			dataIndex : 'ne_no'
    		}, {
    			header : "SIM卡号",
    			width : 80,
    			dataIndex : 'ne_simcard_no',
    		}, {
    			header : "车id",
    			width : 80,
    			dataIndex : 'car_id',
    			hidden : true
    		}, {
    			header : "车类型",
    			width : 80,
    			dataIndex : 'car_model',
    		}, {
    			header : "车编号",
    			width : 80,
    			dataIndex : 'car_number'
    		}, {
    			header : "发动机型号",
    			width : 80,
    			dataIndex : 'motor_type'
    		}, {
    			header : "系列号",
    			width : 80,
    			dataIndex : 'motor_number'
    		}, {
    			header : "所属企业",
    			width : 80,
    			dataIndex : 'owner_company'
    		}, {
    			header : "机主",
    			width : 80,
    			dataIndex : 'owner'
    		}, {
    			header : "备注",
    			width : 80,
    			dataIndex : 'remark'
    		}, {
    			header : "创建人",
    			width : 80,
    			dataIndex : 'create_user'
    		}, {
    			header : "创建时间",
    			width : 80,
    			dataIndex : 'create_time'
    		}, {
    			header : "机主",
    			width : 80,
    			dataIndex : 'owner',
    			hidden : true
    		}, {
    			header : "机主电话",
    			width : 80,
    			dataIndex : 'owner_tel',
    			hidden : true
    		}, {
    			header : "机主地址",
    			width : 80,
    			dataIndex : 'owner_address',
    			hidden : true
    		}, {
    			header : "终端状态",
    			width : 80,
    			dataIndex : 'device_status',
    			hidden : true
    		}, {
    			header : "电压",
    			width : 80,
    			dataIndex : 'device_voltage'
    		} ]);

	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : true
				},
				store : choiceStore_stat,
				tbar : [
				        new Ext.form.Label({
							text : '所属企业 :'
						}),
						new Ext.form.TextField({
							id : "company_voltage",
							width : 115,
							emptyText : '所属企业'
						}),
						new Ext.form.Label({
							text : '时间范围:'
						}),
						new Ext.form.DateField({
							id : "s_starttime_voltage",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间'
						}),
						new Ext.form.DateField({
							id : "e_endtime_voltage",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间'
						}),
						new Ext.form.Label({
							text : '电压 :'
						}),
						new Ext.form.TextField({
							id : "device_voltage",
							width : 115,
							emptyText : '电压'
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
						}],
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
				'company_name' : Ext.getCmp("company_voltage").getValue(),
				'starttime' : Ext.getCmp("s_starttime_voltage").getValue(),
				'endtime' : Ext.getCmp("e_endtime_voltage").getValue(),
				'device_voltage' : Ext.getCmp("device_voltage").getValue(),
				start:0,
				limit:page_size
		};
		choiceStore_stat.load({});
}

	function resetForm(){
		 Ext.getCmp("company_voltage").setValue();
		 Ext.getCmp("s_starttime_voltage").setValue();
		 Ext.getCmp("e_endtime_voltage").setValue();
		 Ext.getCmp("device_voltage").setValue();
	}
	

	resetForm();
	reloadData();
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
			renderTo : 'statmgrvoltage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
});