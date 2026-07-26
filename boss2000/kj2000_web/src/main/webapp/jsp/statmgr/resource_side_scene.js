var winwidth = 350; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_name = '';
var batch_ne_id = '';
var ne_no ='';
var pay_type ='';
var company_name ='';
var starttime ='';
var endtime ='';
var order_count='';
var sum_price='';
var c_width = '';
var c_height = '';
var his_max = 30;
//填充数据？
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/statMrg_findResourceDeviceForScene.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ 
		{
			name : 'deviceId'
		},
		{
			name : 'company_id'
		},
		{
			name : 'province_company_name'
		},
		{
			name : 'company_name'
		},{
			name : 'scene1_id'
		}, {
			name : 'sn_num'
		}, {
			name : 'device_name'
		}, {
			name : 'NAME'
		}, {
			name : 'reportNum'
		}, {
			name : 'valid_inspect_count'
		}, {
			name : 'totalFee'
		}, {
			name : 'wxPay'
		}, {
			name : 'firstfree_count'
		}, {
			name : 'password_count'
		}, {
			name : 'yearcard_count'
		}, {
			name : 'trans'
		}, {
			name : 'singlePrice'
		}, {
			name : 'output'
		},{
			name:'check_day_count'
		}])
});
//数据填充
var checkModelForChoice_car = new Ext.grid.ColumnModel([
//		/*selectModelForChoice_car,*/ 
	{
		header : "设备Id",
		width : 120,
		dataIndex : 'deviceId',
		hidden : true
	}, {
		header : "场景Id",
		width : 120,
		dataIndex : 'scene1_id',
		hidden : true
	}, {
		header : "组织Id",
		width : 120,
		dataIndex : 'company_id',
		hidden : true
	},{
		header : "组织",
		width : 180,
		dataIndex : 'company_name'
	}, {
		header : "sn码",
		width : 160,
		dataIndex : 'sn_num',
	}, {
		header : "别名",
		width : 160,
		dataIndex : 'device_name',
	}, {
		header : "设备场景",
		width :80,
		renderer:scene1_id_render,
		dataIndex : 'scene1_id'
	}, {
		header : "总检测数",
		width : 70,
		dataIndex : 'reportNum'
	}, {
		header : "净检测数",
		width : 70,
		dataIndex : 'valid_inspect_count'
	},  {
		header : "支付金额",
		width : 70,
		dataIndex : 'totalFee'
	},{
		header : "现金支付数",
		width : 70,
		dataIndex : 'wxPay'
	},{
		header : "免费支付数",
		width : 70,
		dataIndex : 'firstfree_count'
	},{
		header : "口令支付数",
		width : 70,
		dataIndex : 'password_count'
	},{
		header : "年卡支付数",
		width : 70,
		dataIndex : 'yearcard_count'
	}, {
		header : "转化率",
		width : 70,
		dataIndex : 'trans'
	}, {
		header : "客单价",
		width : 70,
		xtype: 'numbercolumn',
        format: '0.00',
		dataIndex : 'singlePrice'
	}, 
	{
		header : "单台日产出",
		width : 80,
		xtype: 'numbercolumn',
        format: '0.00',
		dataIndex : 'output'
	},{
		header : "日活跃台数累计",
		width : 100,
		xtype: 'numbercolumn',
		dataIndex :'check_day_count'
	}]);

var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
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
//                new Ext.form.Label({
//      				text : '组织名称'
//      			}),
      			new Ext.form.TextField({
      				id : "company_name_s",
      				width : 160,
      				emptyText : '组织名称'
      			}),
//      			new Ext.form.Label({
//      				text : 'SN/别名 :'
//      			}),
      			new Ext.form.TextField({
      				id : "ne_no_s",
      				width : 125,
      				emptyText : 'SN/别名'
      			}),
//      			new Ext.form.Label({
//					text : '支付方式:'
//				}),
      			new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheScene1Data()
					}),
					editable : false,
					labelWidth : 80,
					id : 'scene1_id_s',
					fieldLabel : '场景',
					width : 80,
					displayField : "name",
					valueField : "id",
					mode : "local",
					//value:0,默认值
					emptyText : "大场景",
					listeners : {
					     select : function(combo, record, index) {
					    	 /*scene2_combo.clearValue();*/
					    	// var arr = getCacheScene2Data(record.data.id);
					    	// scene2_combo.store.loadData(arr);
					     }
					}
				}),	
//      			new Ext.form.Label({
//					text : '支付时间:'
//				}),
				new Ext.form.DateField({
					id : "s_starttime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '开始时间',
					value: currentTime,
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
				
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						var chashu = (npse1 - nps1) / 86400000;
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = nps.setDate(nps.getDate() + 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("e_endtime").setValue(nps3);
						}
						
					}
				}
				}),
				new Ext.form.DateField({
					id : "e_endtime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '结束时间',
				/*	value: new Date(),*/
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						var chashu = (npse1 - nps1) / 86400000;
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = npse.setDate(npse.getDate() - 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("s_starttime").setValue(nps3);
							}
						
						}
					}
				}),
       			{
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							reloadDataBySearch();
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
						
						var param = choiceStore_car.baseParams={
								'company_name':Ext.getCmp("company_name_s").getValue(),
								'ne_no': Ext.getCmp("ne_no_s").getValue(),
								'sceneId' : Ext.getCmp("scene1_id_s").getValue(),
								'starttime':Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
								'endtime':Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
								start:0,
								limit:page_size
							};
						var url =  webPath + 'mgr/statMrg_findResourceDeviceForSceneDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				}, 
                  ]
		}],
	        bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});


function reloadDataBySearch(){
	ne_no = Ext.getCmp("ne_no_s").getValue();
	company_name = Ext.getCmp("company_name_s").getValue();
	starttime = Ext.getCmp("s_starttime").getValue();
	endtime = Ext.getCmp("e_endtime").getValue();
	choiceStore_car.baseParams={
		'company_name':company_name,
		'ne_no':ne_no,
		'sceneId' : Ext.getCmp("scene1_id_s").getValue(),
		'starttime':Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
		'endtime':Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
		start:0,
		limit:page_size
	};
//	choiceStore_car.load({});
	limitQuery('searchbtn',choiceStore_car,true);

}

Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();
		reloadDataBySearch();
		var carMgrPanel = new Ext.Panel({
			renderTo : 'resource_side_scene',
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
			}, 
			{region: "south",
				 xtype : 'label',
			     id : 'mylabel1',
			     html : "查询金额订单数汇总"
				} 
			]
		});
});




var bbarStore =function(){
	
	Ext.Ajax.request({
		url:webPath+'mgr/statMrg_findResourceDeviceForSceneSum.action',
		params:{
			'company_name':company_name,
			'sceneId' : Ext.getCmp("scene1_id_s").getValue(),
			'pay_type':pay_type,
			'starttime':Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime':Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d')
		},
		success:function(request,options){
			var json = Ext.util.JSON.decode(request.responseText);
			var je = '';
			var dd = '';
			if(json.countSum == null){
				je = 0;
				dd = 0;
			}else{
				je = json.priceSum  ;
				dd = json.countSum  ;
			}
			var tj = '<div align="center"><font size="2em" color="black">'+'本次查询金额总计：'+'<font size="2em" color="black">'+je+'</font>元,</font><font size="2em" color="black">'+'订单总计：'+'<font size="2em" color="black">'+dd+'</font>单。</font></div>';
			 document.getElementById('mylabel1').innerHTML =tj;
			 limitQueryFlag=true;
		},error : function(data){
			limitQueryFlag=true;
		}
	});
};

function resetForm(){
			 Ext.getCmp("s_starttime").setValue(currentTime);
			 Ext.getCmp("e_endtime").setValue(null);
			 Ext.getCmp("company_name_s").setValue();
			 Ext.getCmp("ne_no_s").setValue();
			 Ext.getCmp("scene1_id_s").setValue();
}








