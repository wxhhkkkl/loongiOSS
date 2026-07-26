var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var his_max=7;
var check_rule_store = new Ext.data.Store({
    fields : ['check_rule_id', 'check_rule_name'],
    proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/orderAbnormal_findAllCheckRule.action'}),
    reader: new Ext.data.JsonReader({root:'data'},['check_rule_id','check_rule_name'])
});
check_rule_store.load({});
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/orderAbnormal_getHisOrderAbnormal.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [
		{
			name : 'check_pay_order_id'
		}, {
			name : 'first_company_name'
		}, {
			name : 'company_name'
		}, {
			name : 'company1_id'
		}, {
			name : 'company_id'
		}, {
			name : 'ne_id'
		}, {
			name : 'ne_no'
		}, {
			name : 'hierarchy'
		}, {
			name : 'order_id'
		}, {
			name : 'pay_channel_name'
		}, {
			name : 'order_num'
		}, {
			name : 'pay_num'
		}, {
			name : 'pay_type'
		},{
			name : 'check_rule_name'
		}
		, {
			name : 'pay_channel_aliasname'
		}
		, {
			name : 'pay_time'
		}
		, {
			name : 'order_price'
		}
		, {
			name : 'pay_price'
		}
		, {
			name : 'check_rule_id'
		}
		, {
			name : 'deal_type'
		}
		, {
			name : 'check_rule_msg'
		}
		, {
			name : 'realName'
		}
		, {
			name : 'ack_remark'
		},{
			name : 'create_time'
			}
		])
	});
	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : true
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
		selectModelForChoice_org,
			{
    			header : "ID",
    			width : 60,
    			hidden:true,
    			dataIndex : 'check_pay_order_id'
    		},{
				header : "一级组织id",
				width : 50,
				hidden:true,
				dataIndex : 'company1_id'
			},{
    			header : "一级组织",
    			width : 120,
    			dataIndex : 'first_company_name'
    		},{
    			header : "组织",
    			width : 120,
    			dataIndex : 'company_name'
    		},{
    			header : "组织ID",
    			width : 60,
    			hidden:true,
    			dataIndex : 'company_id'
    		},{
    			header : "设备SN",
    			width : 110,
    			dataIndex : 'ne_no'
    		},{
    			header : "设备ID",
    			width : 50,
    			hidden:true,
    			dataIndex : 'ne_id'
    		},{
    			header : "订单ID",
    			width : 50,
    			hidden:true,
    			dataIndex : 'order_id'
    		},{
    			header : "hierarchy",
    			width : 150,
    			dataIndex : 'hierarchy'
    		},{
    			header : "订单号",
    			width : 140,
    			dataIndex : 'order_num',
    		}, {
    			header : "支付流水号",
    			width : 180,
    			dataIndex : 'pay_num',
    		}, {
    			header : "支付金额",
    			width : 70,
    			dataIndex : 'pay_price',
    		}, {
    			header : "支付方式",
    			width : 80,
    			dataIndex : 'pay_type',
    			renderer:pays_type_renderer
    		},{
    			header : "支付通道ID",
    			width : 80,
    			dataIndex : 'pay_channel_id',
    			hidden:true,
    		},{
    			header : "支付通道",
    			width : 80,
    			dataIndex : 'pay_channel_name'
    		},{
    			header : "支付通道别名",
    			width : 140,
    			dataIndex : 'pay_channel_aliasname'
    		}, {
    			header : "支付时间",
    			width : 140,
    			dataIndex : 'pay_time',
    			renderer: function(val) {
    			if(val){
    				 return new Date(val.time).format("Y-m-d H:i:s");
    			}
			   return '';
	    			},
    		},{
    			header : "差异规则ID",
    			width : 150,
    			dataIndex : 'check_rule_id',
    			hidden : true
    		},{
				header : '差异名称',
				width : 130,
				dataIndex : 'check_rule_name'
        	},{
    			header : "差异说明",
    			width : 230,
    			dataIndex : 'check_rule_msg',
    		},{
    			header : "处理措施",
    			width : 250,
    			dataIndex : 'deal_type',
    		},{
    			header : "处理结果",
    			width : 100,
    			dataIndex : 'ack_remark',
    		},{
    			header : "处理人",
    			width : 80,
    			dataIndex : 'realName',
    		},{
    			header : "处理时间",
    			width : 140,
    			dataIndex : 'create_time',
    			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
	    			},
    		}]);
	
	
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.TextField({
						 id : "order_num_s",
						 width : 150,
						 emptyText : '订单号'
					}),
					new Ext.form.TextField({
						 id : "pay_num_s",
						 width : 150,
						 emptyText : '支付流水号'
					}),
					new Ext.form.TextField({
						 id : "ne_no_s",
						 width : 150,
						 emptyText : '设备SN'
					}),
                    new Ext.form.ComboBox({
                        id : 'pay_type_s',
                        width : 100,
                        editable : false,
                        name : 'pay_type',
                        mode : "local",
                        emptyText : '支付方式',
                        store : new Ext.data.SimpleStore({
                            fields : [ 'id', 'name' ],
                            data : getCachePayTypeData()
                        }),
                        triggerAction:'all',
                        valueField : 'id',
                        displayField : 'name'
                    }),
                    new Ext.form.ComboBox({
                        id : 'abnormal_s',
                        width : 150,
                        editable : false,
                        name : 'abnormal_id',
                        mode : "remote",
                        emptyText : '差异类型',
                        store : check_rule_store,
                        triggerAction:'all',
                        valueField : 'check_rule_id',
                        displayField : 'check_rule_name'
                    }),
					new Ext.form.DateField({
						id : "starttime",
						format: 'Y-m-d',
						width : 150,
						emptyText : '开始时间',
						value :yestoday(),
						listeners: {
						change: function() {
							var nps = Ext.getCmp("starttime").getValue();
							var nps1 = new Date(nps).getTime();
					
							var npse = Ext.getCmp("endtime").getValue();
							var npse1 = new Date(npse).getTime();
							var chashu = (npse1 - nps1) / 86400000;
							
							if(npse1 < nps1) {
								Ext.Msg.alert("提示", "开始时间不能大于结束时间");
								var nps2 = nps.setDate(nps.getDate() + 1);
								var nps3 = new Date(nps2).format("Y-m-d");
								Ext.getCmp("endtime").setValue(nps3);
							}
//							if(chashu > his_max) {
//								Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//								var nps4 = nps.setDate(nps.getDate() + his_max);
//								var nps5 = new Date(nps4).format("Y-m-d");
//								Ext.getCmp("endtime").setValue(nps5);
//							}
						}
					}
					}),
					new Ext.form.DateField({
						id : "endtime",
						format: 'Y-m-d',
						width : 150,
						emptyText : '结束时间',
						listeners: {
						change: function() {
							var nps = Ext.getCmp("starttime").getValue();
							var nps1 = new Date(nps).getTime();
							var npse = Ext.getCmp("endtime").getValue();
							var npse1 = new Date(npse).getTime();
							var chashu = (npse1 - nps1) / 86400000;
							
							if(npse1 < nps1) {
								Ext.Msg.alert("提示", "开始时间不能大于结束时间");
								var nps2 = npse.setDate(npse.getDate() - 1);
								var nps3 = new Date(nps2).format("Y-m-d");
								Ext.getCmp("starttime").setValue(nps3);
							}
//							if(chashu > his_max) {
//								Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//								var nps4 = npse.setDate(npse.getDate() - his_max);
//								var nps5 = new Date(nps4).format("Y-m-d");
//								Ext.getCmp("starttime").setValue(nps5);
//							}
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
						},{
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
                                var param = choiceStore_stat.baseParams;
                                var url = webPath + 'mgr/orderAbnormal_getHisOrderAbnormalDC.action?';
                                for (name in param) {
                                    url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                                }
                                window.location.href = url;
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
				'ne_no' : Ext.getCmp("ne_no_s").getValue(),
				'order_num' : Ext.getCmp("order_num_s").getValue(),
				'pay_num' : Ext.getCmp("pay_num_s").getValue(),
				'pay_type' : Ext.getCmp("pay_type_s").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
            	'abnormal_id':Ext.getCmp("abnormal_s").getValue(),
				start:0,
				limit:page_size
		 };
		 limitQuery('searchbtn',choiceStore_stat);
      }
	function resetForm(){
		Ext.getCmp("starttime").setValue();
        Ext.getCmp("endtime").setValue();
		Ext.getCmp("ne_no_s").setValue();
		Ext.getCmp("pay_type_s").setValue();
		Ext.getCmp("order_num_s").setValue();
		Ext.getCmp("pay_num_s").setValue();
        Ext.getCmp("abnormal_s").setValue();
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
			renderTo : 'order_abnormal_logs'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	    voltage_nextPageType = 'search';
//	    reloadDataInit();
});
function yestoday(){
    var today = new Date();
    today.setDate(today.getDate()-1);
    return Ext.util.Format.date(today,'Y-m-d')
}