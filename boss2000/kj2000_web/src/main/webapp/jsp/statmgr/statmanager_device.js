var  viewSizeObj = Ext.getBody().getViewSize();
var 	c_width = viewSizeObj.width;
var 	c_height = viewSizeObj.height;
var  device_nextPageType = '';
var choiceStore_device = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_devicestatStore.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		}, [ {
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
			name : 'device_work_hours'
		} ])
	});

var checkModelForChoice_device = new Ext.grid.ColumnModel([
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
    			header : "工作时长",
    			width : 80,
    			dataIndex : 'device_work_hours'
    		} ]);

	var choiceTable_device = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_device,
				viewConfig : {
					forceFit : true
				},
				store : choiceStore_device,
				tbar : [
//				        new Ext.form.Label({
//							text : '所属企业 :'
//						}),
						new Ext.form.TextField({
							id : "device_company",
							width : 160,
							emptyText : '所属企业'
						}),
//						new Ext.form.Label({
//							text : '时间范围:'
//						}),
						new Ext.form.DateField({
							id : "s_starttime_device",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间'
						}),
						new Ext.form.DateField({
							id : "e_endtime_device",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间'
						}),
//						new Ext.form.Label({
//							text : '工作小时 :'
//						}),
						new Ext.form.TextField({
							id : "device_work_hours_d",
							width : 115,
							emptyText : '工作小时'
						}),
						{
							text : '查询',
							iconCls :'silk-add',
							handler : function() {
								device_nextPageType = 'search';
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
						store :choiceStore_device,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});

	
	function reloadData(){
		choiceStore_device.baseParams={
				'nextPageType' : device_nextPageType,
				'company_name' : Ext.getCmp("device_company").getValue(),
				'starttime' : Ext.getCmp("s_starttime_device").getValue(),
				'endtime' : Ext.getCmp("e_endtime_device").getValue(),
				'work_hour' : Ext.getCmp("device_work_hours_d").getValue(),
				start:0,
				limit:page_size
		};
		choiceStore_device.load({});
}

	function resetForm(){
		 Ext.getCmp("device_company").setValue();
		 Ext.getCmp("s_starttime_device").setValue();
		 Ext.getCmp("e_endtime_device").setValue();
		 Ext.getCmp("device_work_hours_d").setValue();
	}
	
	resetForm();
	reloadData();
	
Ext.onReady(function() {
	Ext.QuickTips.init();	
	var devicePanel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_device]
			} ],
			renderTo : 'statmgrdevice'
		});
		// 页面尺寸发生改变
		Ext.EventManager.onWindowResize(function() {
			var viewSizeObj = Ext.getBody().getViewSize();
			devicePanel.setSize(viewSizeObj.width, viewSizeObj.height);
		});
});