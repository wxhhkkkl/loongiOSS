var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findCustomerStatistics.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'ageRange'
		},{
			name : 'sex'
		}, {
			name : 'cnt'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     	  /*selectModelForChoice_stat,*/{
	  			header : "年龄范围",
				width : 200,
				dataIndex : 'ageRange',
     	  	},{
    			header : "性别",
    			width : 200,
    			dataIndex : 'sex',
    		}, {
    			header : "数量",
    			width : 200,
    			dataIndex : 'cnt',
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : true
				},
				loadMask: true,
				store : choiceStore_stat,
				tbar : [
//						new Ext.form.Label({
//							text : '性别:'
//						}),
						new Ext.form.ComboBox({
							id : 'sex_s',
							width : 80,
							xtype : 'combo',
							name : 'track_time',
							anchor : '100%',
							emptyText : '性别',
							mode : 'local',
							value : '',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '男', '男' ],[ '女', '女' ],['未知','未知']]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
							listeners : {
									'select' : function (obj,  record,  index ){	
						
									} 
								} 
						}),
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
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = choiceStore_stat.baseParams;
								var url =  webPath + 'mgr/statMrg_findCustomerStatisticsDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								/* var sex =  Ext.getCmp("sex_s").getValue();
								 window.location.href =  webPath + 'mgr/statMrg_findCustomerStatisticsDC.action?'
								 + '&nextPageType=' +  voltage_nextPageType
								 + '&sex=' +sex;*/
							}
						},  '-'],
			/*	 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					}),*/
				
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'sex' :Ext.getCmp('sex_s').getValue(),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		 limitQuery('searchbtn',choiceStore_stat);
      }
	
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'sex' :'',
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat);
      }
	function resetForm(){
		Ext.getCmp("sex_s").setValue();
		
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
			renderTo : 'customer_statistics'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    reloadDataInit();
});
