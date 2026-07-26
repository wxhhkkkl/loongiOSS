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
		url : webPath + 'mgr/statMrg_findResourceIncome.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ 
		{
		name : 'company_name'
	}, 
	, {
		name : 'ne_no'
	}, {
		name : 'device_name'
	}, {
		name : 'pay_type'
	}, {
		name : 'income'
	}, {
		name : 'pay_count'
	}])
});

//var choiceTable_stats = new Ext.Panel({
//	id:'panle1'
//	 collapsible:false,
//	 html:'<p>总计<input type="textarea" id="device_n" />订单，总金额:<input type="textarea" id="price_t" /> '
//})

//数据填充
var checkModelForChoice_car = new Ext.grid.ColumnModel([
//		/*selectModelForChoice_car,*/ 
	{
			header : "组织名称",
			width : 180,
			dataIndex : 'company_name'
		},
		{
			header : "SN",
			width : 100,
			dataIndex : 'ne_no'
		},{
			header : "设备别名",
			width : 100,
			dataIndex : 'device_name',
		}, {
			header : "支付方式",
			width : 120,
			dataIndex : 'pay_type',
			renderer:pay_type_renderer
		}, {
			header : "金额",
			width : 160,
			dataIndex : 'income'
		},{
			header : "订单数量",
			width : 160,
			dataIndex : 'pay_count'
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
					id : 'pay_type_s',
					width : 100,
					xtype : 'combo',
					name : 'track_time',
					anchor : '100%',
					emptyText : '支付方式',
					mode : 'local',
					value : '',
					store : new Ext.data.SimpleStore({
						fields : [ 'value', 'text' ],
						data : [[ '1', '现金支付' ],[ '2', '限时免费' ], [ '3', '口令支付' ], [ '4', '首次免费' ], [ '5', '支付宝支付' ]]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
					listeners : {
							'select' : function (obj,  record,  index ){	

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
								'pay_type': Ext.getCmp("pay_type_s").getValue(),
								'starttime':Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
								'endtime':Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
								start:0,
								limit:page_size
							};
						var url =  webPath + 'mgr/statMrg_findResourceIncomeDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
						
						
						/*var userTel = Ext.getCmp("userTel_s").getValue();
						var company_name = Ext.getCmp("company_name_s").getValue();
						 window.location.href =  webPath + 'mgr/command_findCustomerManagementDC.action?'
						 + '&userTel=' + userTel
						 + '&company_name=' + company_name
						 + '&company_id=' +  car_company_id;*/
					}
				}, 
                  ]
		}],
//	        listeners: {  
//	            'render': function () {  
//	            }  
//	        },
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
	pay_type = Ext.getCmp("pay_type_s").getValue();
	company_name = Ext.getCmp("company_name_s").getValue();
	starttime = Ext.getCmp("s_starttime").getValue();
	endtime = Ext.getCmp("e_endtime").getValue();
	choiceStore_car.baseParams={
		'company_name':company_name,
		'ne_no':ne_no,
		'pay_type':pay_type,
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
			renderTo : 'customer_management',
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
//			new Ext.Panel({
//				region: "south",
//				title:'金额订单数汇总', 
//				id:'panle1',
//				collapsible:false,
//				html:'<p>总计<span id="device_n">'+order_count+'</span>订单，总金额:<span id="price_t">'+sum_price+'</span>'
//				})
			{region: "south",
				 xtype : 'label',
			     id : 'mylabel1',
			     html : "查询金额订单数汇总"
				} 
			]
		});
		
		//car_company_name=treepanelcar2.getRootNode().text;
		//car_company_id=treepanelcar2.getRootNode().id;
		
});




var bbarStore =function(){
	
	Ext.Ajax.request({
		url:webPath+'mgr/statMrg_findResourceCount.action',
		params:{
			'company_name':company_name,
			'ne_no':ne_no,
			'pay_type':pay_type,
			'starttime':Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime':Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d')
		},
		success:function(request,options){
			var json = Ext.util.JSON.decode(request.responseText);
			var je = '';
			var dd = '';
			if(json == null){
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
	
//			 Ext.getCmp("userTel_s").setValue();
			// Ext.getCmp("min_ne_no_car_s").setValue();
			// Ext.getCmp("max_ne_no_car_s").setValue();
			 Ext.getCmp("s_starttime").setValue(currentTime);
			 Ext.getCmp("e_endtime").setValue(null);
			 Ext.getCmp("company_name_s").setValue();
			 Ext.getCmp("ne_no_s").setValue();
			 Ext.getCmp("pay_type_s").setValue();
			 //Ext.getCmp("owner_company_car_s").setValue();
			 //Ext.getCmp("owner_car_s").setValue();
			// Ext.getCmp("create_user_car_s").setValue();
			 //Ext.getCmp("mount_user_car_s").setValue();
}








