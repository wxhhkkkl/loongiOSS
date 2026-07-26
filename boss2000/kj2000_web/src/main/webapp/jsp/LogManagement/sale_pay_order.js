var winwidth = 350; // 增加或修改窗体宽度

var  car_nextPageType ='';
var c_width = '';
var c_height = '';

var order_id = Request['order_id'];
zd(order_id);

var searchValue_org='';
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/salePayOrder_findSalePayOrderList.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'sn_num'//SN码
	}, {
		name : 'company_name'
	}, {
		name : 'pay_source'
	}, {
		name : 'order_id'
	}, {
		name : 'order_num'
	}, {
		name : 'order_time'
	}, {
		name : 'company_id'
	}, {
		name : 'hierarchy'
	} , {
		name : 'o_expiry_date'
	}, {
		name : 'o_recharge_insepect_count'
	},{
		name : 'o_inspected_count'
	}, {
		name : 'o_rent_start_date'//原始设备租赁开始时间
	},{
		name : 'expiry_date'
	}, {
		name : 'recharge_insepect_count',
	}, {
		name : 'inspected_count',
	}, {
		name : 'recharge_count',
	}, {
		name : 'rent_start_date',//本次设备租赁开始时间
	}, {
		name : 'recharge_day',//本次充值天数
	}, {
		name : 'pay_num',
	}, {
		name : 'pay_time',
	}, {
		name : 'pay_status',
	}, {
		name : 'is_refund',
	}, {
		name : 'pay_source',
	}, {
		name : 'pay_price',
	}, {
		name : 'create_date',
	}, {
		name : 'remark'
	}, {
		name : 'create_user'
	}, {
		name : 'create_by'
	}, {
		name : 'operate'
	}])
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
		} , {
			header : "设备SN",
			width : 160,
			dataIndex : 'sn_num',	
		} , {
			header : "来源",//支付来源 1：平台 2：微信
			width : 160,
			dataIndex : 'pay_source',	
			renderer: function(val) {
				if(val && val==1){
					 return "平台";
				}
			   return "微信";
			}
		}, {
			header : "订单号",
			width : 180,
			hidden:true,
			dataIndex : 'order_num',
		}, {
			header : "订单时间",
			width : 160,
			hidden:true,
			dataIndex : 'order_time',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
		}, {
			header : "原检测总次数",
			width : 130,
//			hidden:true,
			dataIndex : 'o_recharge_insepect_count',
		},{
			header : "原已使用次数",
			width : 130,
//			hidden:true,
			dataIndex : 'o_inspected_count'
		},{
			header : "原剩余检测次数",
			width : 130,
			dataIndex : 'o_surplus_inspected_count',
			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
    			var recharge_insepect_count = cellmeta.json.o_recharge_insepect_count;
    			var inspected_count = cellmeta.json.o_inspected_count;
    			if(!isBlank(inspected_count)&&!isBlank(recharge_insepect_count)){
      				return recharge_insepect_count-inspected_count;
      			}else if(!isBlank(recharge_insepect_count)){
      				return recharge_insepect_count;
      			}else if(!isBlank(inspected_count)){
      				return '0';
      			};
      			return '';
    		}
		}, {
			header : "原开始时间",
			width : 160,
			hidden:true,
			dataIndex : 'o_rent_start_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
		}, {
			header : "原截止期",
			width : 160,
			hidden:true,
			dataIndex : 'o_expiry_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
		},{
      		header : "原有效期",
      		dataIndex : 'o_validity_period',
      		width : 260,
      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
    			var start_date = cellmeta.json.o_rent_start_date;
    			var end_date = cellmeta.json.o_expiry_date;
    			var validity_time = '';
    			if(start_date){
    				validity_time = '从'+new Date(start_date.time).format("Y-m-d H:i:s");
    			}
    			
    			if(end_date){
    				validity_time= (validity_time+'至');
    				validity_time = validity_time+ new Date(end_date.time).format("Y-m-d H:i:s");
    			}
    			return validity_time;
    		}
      	},{
			header : "新检测总次数",
			width : 130,
//			hidden:true,
			dataIndex : 'recharge_insepect_count',
		},{
			header : "新已使用次数",
			width : 130,
//			hidden:true,
			dataIndex : 'inspected_count',
		},{
			header : "新剩余检测次数",
			width : 130,
			dataIndex : 'surplus_inspected_count',
			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
    			var recharge_insepect_count = cellmeta.json.recharge_insepect_count;
    			var inspected_count = cellmeta.json.inspected_count;
    			if(!isBlank(inspected_count)&&!isBlank(recharge_insepect_count)){
      				return recharge_insepect_count-inspected_count;
      			}else if(!isBlank(recharge_insepect_count)){
      				return recharge_insepect_count;
      			}else if(!isBlank(inspected_count)){
      				return '0';
      			};
      			return '';
    		}
		}, {
			header : "新开始时间",
			width : 160,
			hidden:true,
			dataIndex : 'rent_start_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
		},{
			header : "新截至期",
			width : 160,
			hidden:true,
			dataIndex : 'expiry_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
		},{
      		header : "新有效期",
      		dataIndex : 'validity_period',
      		width : 260,
      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
    			var start_date = cellmeta.json.rent_start_date;
    			var end_date = cellmeta.json.expiry_date;
    			var validity_time = '';
    			if(start_date){
    				validity_time = '从'+new Date(start_date.time).format("Y-m-d H:i:s");
    			}
    			
    			if(end_date){
    				validity_time= (validity_time+'至');
    				validity_time = validity_time+ new Date(end_date.time).format("Y-m-d H:i:s");
    			}
    			return validity_time;
    		}
      	},{
			header : "本次充值次数",
			width : 80,
			dataIndex : 'recharge_count',
		},{
			header : "本次充值天数",
			width : 80,
			dataIndex : 'recharge_day',
		},{
			header : "支付流水号",
			width : 180,
			hidden:true,
			dataIndex : 'pay_num',
		},{
			header : "支付状态",
			width : 180,
			hidden:true,
			dataIndex : 'pay_status',
			renderer:function(val){
				if(val==1){
					 return '未支付';
				}
			   return '已支付';
			}
		},{
			header : "是否退款",
			width : 180,
			hidden:true,
			dataIndex : 'is_refund',
			renderer:function(val){
				if(val==0){
					 return '否';
				}
			   return '是';
			}
		},{
			header : "支付时间",
			width : 180,
			hidden:true,
			dataIndex : 'pay_time',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
			
		},{
			header : "记录时间",
			width : 160,
			dataIndex : 'create_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			}
		},{
			header : "创建人",
			width : 180,
			dataIndex : 'username',
		},{
			header : "备注",
			width : 100,
			dataIndex : 'remark'
		},{
			header: "订单信息",
			dataIndex:"订单信息",
			width:200,
			renderer: 
				function(value, cellmeta, record, rowIndex, columnIndex, store){
					var pay_source = record.get("pay_source");
					if(pay_source && pay_source==1){
						return;
					}
					return '<a href="javascript:void(0)" onclick="lookOrder(\''+ record.id+ '\')">订单信息</a>';
				},
		}]);

function lookOrder(id){
	console.log(choiceStore_car.getById(id));
	pay_order_info_win.init( choiceStore_car.getById(id),'info');
	pay_order_info_win.show();
}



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
       			new Ext.form.TextField({
       				id : "device_name",
       				width : 80,
       				emptyText : 'SN/别名'
       			}), 
				starttimecomponent,endtimecomponent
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
						var url =  webPath + 'mgr/salePayOrder_findSalePayOrderListDC.action?';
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
	var device_name = Ext.getCmp("device_name").getValue();
	var starttime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
	var endtime =  Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	choiceStore_car.baseParams={
		'company_id':car_company_id,
		'order_id':order_id,
		'device_name':device_name,
		'isQueryChildren':_isQueryChildren,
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
			renderTo : 'sale_pay_order_div',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 
			          {
				region : 'west',
				width : 300,
				id:'west_panel',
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
	Ext.getCmp("device_name").setValue();
	Ext.getCmp("starttime").setValue(currentTimeValue);
	Ext.getCmp("endtime").setValue();

}

