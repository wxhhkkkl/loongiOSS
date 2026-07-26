var viewSizeObj = Ext.getBody().getViewSize();
var c_width = viewSizeObj.width;
var c_height = viewSizeObj.height;
var voltage_nextPageType = '';

//查询所有银行商户号
var payTenantNo_store = new Ext.data.Store({ 
	fields : ['pay_tenant_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/checkBillDif_findAllTenant.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['pay_tenant_no','pay_channel_aliasname'])
});
var teminal_store = new Ext.data.Store({ 
	fields : ['pay_channel_id', 'pay_channel_aliasname'], 
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/statMrg_findPaytypeList.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['pay_channel_id','pay_channel_aliasname'])
});
//数据源
var choiceStore_stat = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/checkBillDif_getCheckBillDif.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		}, 
		[
			{
				name : 'check_bill_id'
			},{
				name : 'order_num'
			},{
				name : 'pay_num'
			},{
				name : 'platform_type'
			},{
				name : 'pay_tenant_p'
			},{
				name : 'pay_type_p'
			},{
				name : 'pay_channel_p'
			},{
				name : 'pay_channel_b'//银行商户号sql:spc1.pay_tenant_no as pay_channel_b
			},{
				name : 'pay_type_b'
			},{
				name : 'pay_price_b'
			},{
				name : 'service_charge'
			},{
				name : 'service_rate'
			},{
				name : 'settlement_amount'
			},{
				name : 'pay_status_p'
			},{
				name : 'pay_status_b'
			},{
				name : 'check_rule_name'
			},{
				name : 'pay_time'
			},{
				name : 'create_time'
			},{
				name : 'ack_status'
			},{
				name : 'ack_remark'
			},{
				name : 'realName'
			},{
				name : 'ack_time'
			},{
				name : 'pay_channel_aliasname'
			},{
				name : 'pay_price_p'	//sql查了 ，但是前端设计时没有用到
			}
			
		]
	)
});
//勾选框
//var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
//	checkOnly : false,
//	singleSelect : true
//});
//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	return	'<a href="javascript:void(0)" onclick="outWin_deal(\'' 
				+ record.data.check_bill_id + '\', \''
				+ record.data.ack_status + '\', \''
				+ record.data.ack_remark + '\')">处理</a>'
//				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="ne_open(\'' 
//				+ record.data.batch_no + '\', \''
//				+ record.data.company_id + '\', \''
//				+ record.data.passwd_id + '\')">验证</a>'
				;
};
//表——构成
var checkModelForChoice_stat = new Ext.grid.ColumnModel([
//	selectModelForChoice_org,
	{
		header : "对账单ID",
		width : 60,
		hidden:true,
		dataIndex : 'check_bill_id'
	},{
		header : "订单号",
		width : 140,
		dataIndex : 'order_num',
	},{
		header : "流水号",
		width : 140,
		dataIndex : 'pay_num',
	},{
		header : "平台",
		width : 120,
		dataIndex : 'platform_type',
		renderer: function(val) {
			if(val){
				return "KJBOSS2000";
			}else{
				return '';
			}
		}
	},{
		header : "商户别名",
		width : 95,
		dataIndex : 'pay_channel_aliasname',
//		renderer:pay_channel_type_renderer
	},{
		header : "平台商户号",
		width : 120,
		dataIndex : 'pay_tenant_p',
	},{
		header : "平台支付方式",
		width : 110,
		dataIndex : 'pay_type_p',
		renderer:pay_channel_type_renderer
	},{
		header : "平台支付通道",
		width : 110,
		dataIndex : 'pay_channel_p',
	},{
		header : "银行商户号",
		width : 95,
		dataIndex : 'pay_channel_b',
	},{
		header : "银行支付金额",
		width : 95,
		dataIndex : 'pay_price_b',
	},{
		header : "银行手续费",
		width : 95,
		dataIndex : 'service_charge',
	},{
		header : "银行费率",
		width : 95,
		dataIndex : 'service_rate',
	},{
		header : "银行清算金额",
		width : 95,
		dataIndex : 'settlement_amount',
	},{
		header : "平台支付状态",
		width : 95,
		dataIndex : 'pay_status_p',
		renderer: function(val) {
			if(val == 2){
				return "已支付";
			}else{
				return "未支付";
			}
		}
	},{
		header : "银行支付状态",
		width : 95,
		dataIndex : 'pay_status_b',
		renderer: function(val) {
			if(val == 2){
				return "已支付";
			}else{
				return "未支付";
			}
		}
	},{
		header : "差错类型",
		width : 135,
		dataIndex : 'check_rule_name',
	},{
		header : "订单支付时间",
		width : 140,
		dataIndex : 'pay_time',
		renderer: function(val) {
			if(val){
				 return new Date(val.time).format("Y-m-d H:i:s");
			}
		}
	},{
		header : "对账时间",
		width : 140,
		dataIndex : 'create_time',
		renderer: function(val) {
			if(val){
				 return new Date(val.time).format("Y-m-d H:i:s");
			}
		}
	},{
		header : "处理状态",
		width : 100,
		dataIndex : 'ack_status',
		renderer: function(val) {
			if(val == 1){
				return "已确认";
			}else{
				return "未确认";
			}
		}
	},{
		header : "处理结果",
		width : 140,
		dataIndex : 'ack_remark',
	},{
		header : "处理人",
		width : 95,
		dataIndex : 'realName',
	},{
		header : "处理时间",
		width : 140,
		dataIndex : 'ack_time',
		renderer: function(val) {
			if(val){
				 return new Date(val.time).format("Y-m-d H:i:s");
			}
		}
	},{
		header: "操作",
		dataIndex:"detail",
		width:100,
		renderer:columnRender
	}
]);
//表——框架
var choiceTable_stat = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_stat,
//	sm : selectModelForChoice_org,
	viewConfig : {
		forceFit : false
	},
	loadMask: true,
	store : choiceStore_stat,
	tbar : [
		new Ext.form.TextField({
			 id : "order_num_s",
			 width : 140,
			 emptyText : '订单号'
		}),
		new Ext.form.TextField({
			 id : "pay_num_s",
			 width : 140,
			 emptyText : '支付流水号'
		}),
		new Ext.form.ComboBox({
			fieldLabel : '银行商户',
			id : 'pay_tenant_no_s',
			name : 'pay_tenant_no',
			valueField : 'pay_tenant_no',
			displayField : 'pay_channel_aliasname',
			hiddenName : 'pay_tenant_no',
			store : payTenantNo_store,
			
			triggerAction:'all',
			lazyInit :true,
			editable : false,
            width : 120,
            anchor:'95%',
        	mode : "local",
            emptyText : '银行商户',
        }),
        new Ext.form.ComboBox({
			width:150,
			fieldLabel : '通道名称',
			id : 'promotion_activity_s',
			allowBlank : true,
			emptyText : '支付通道',
			hiddenName : 'pay_channel_id',
			valueField :'pay_channel_id',
			displayField :'pay_channel_aliasname',
			mode : 'remote',
			store : teminal_store,
			selectOnFocus : true,
			triggerAction : 'all'
		}),
        new Ext.form.ComboBox({
            id : 'ack_status_s',
            width : 100,
            editable : false,
            name : 'ack_status',
            mode : "local",
            emptyText : '处理状态',
            store : new Ext.data.SimpleStore({
                fields : [ 'id', 'name' ],
                data : [['0','未确认'],['1','已确认']]
            }),
            triggerAction:'all',
            valueField : 'id',
            displayField : 'name'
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
				var count=choiceTable_stat.getStore().getCount();
				if(count<1){
					Ext.Msg.alert('提示', '无数据');
					return;
				};
                var param = choiceStore_stat.baseParams;
                var url = webPath + 'mgr/checkBillDif_getCheckDifDC.action?';
                
                for (name in param) {
                    url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                }
                window.location.href = url;
			}
		}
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
		renderTo : 'check_bill_difference'
	});

	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
    voltage_nextPageType = 'search';
    payTenantNo_store.reload();
});

//方法——重载
function reloadData(){
	var st = Ext.getCmp("starttime").getValue()
	if(null == st || "" == st){
		Ext.Msg.alert('提示', '请设置开始时间！');
		return;
	}
	choiceStore_stat.baseParams={
		'nextPageType' : voltage_nextPageType,
		'order_num' : Ext.getCmp("order_num_s").getValue(),
		'pay_num' : Ext.getCmp("pay_num_s").getValue(),
		'pay_tenant_no' : Ext.getCmp("pay_tenant_no_s").getValue(),
		'pay_channel_id' : Ext.getCmp("promotion_activity_s").getValue(),
		'ack_status' : Ext.getCmp("ack_status_s").getValue(),
		'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d 00:00:00'),
		'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d 23:59:59'),
		start:0,
		limit:page_size
	};
	limitQuery('searchbtn',choiceStore_stat);
}

//清空
function resetForm(){
	Ext.util.Format.date(Ext.getCmp("starttime").setValue(currentTime),'Y-m-d'),
	Ext.getCmp("order_num_s").setValue();
	Ext.getCmp("pay_num_s").setValue();
	Ext.getCmp("pay_tenant_no_s").setValue();
	Ext.getCmp("promotion_activity_s").setValue();
	Ext.getCmp("ack_status_s").setValue();
	Ext.getCmp("endtime").setValue();
}

//处理
function outWin_deal(check_bill_id,ack_status, ack_remark){
	if(ack_status == 1){
		Ext.Msg.alert("提示！","本条差异已处理！");
		return;
	}
	Ext.getCmp("check_bill_id").setValue(check_bill_id);
	Ext.getCmp("ack_remark").setValue(ack_remark);
	addWindow_rule.show();
}

//处理
var aform_rule = new Ext.FormPanel({
	id : 'add-form',
	frame:true,
	width:450,
	height:200,
	border:false,
	items : [
		{
            xtype:'hidden',
//        	fieldLabel : '结算目标组织',
            id : 'check_bill_id',
            name : 'check_bill_id',
            width:200,
            labelwidth:90
        },
        {
            xtype:'textfield',
            fieldLabel : '处理结果',
            id : 'ack_remark',
            name : 'ack_remark',
			allowEmpty:false,
            width:200,
			labelwidth:100
        }
	]
});
var addWindow_rule = new Ext.Window({
	title : '处理结果',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 110,
	width : 300,
	layout:'fit',
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'rule_save',
		handler : function() {
            if(aform_rule.form.isValid()){

                aform_rule.form.submit({
                    waitTitle:'提交中',
                    waitMsg:"请稍后",
                    method :'POST',
                    url : webPath + 'mgr/checkBillDif_dealCheckBillErr.action',
                    success :function(request,action){
                        var msg = action.result.msg;
                        Ext.Msg.alert("提示",msg);
                        Ext.getCmp("ack_remark").setValue();
                        Ext.getCmp("check_bill_id").setValue();
                        addWindow_rule.hide();
                        reloadData();
                    },
                    failure:function (form,aciton) {
                        var flag = action.result.msg;
                        Ext.Msg.alert('提示', flag);
                    }
                })
            }

		}
	}, {
		text : '重置',
		handler : function() {
			Ext.getCmp("ack_remark").setValue();
		}
	}, {
		text : '取消',
		handler : function() {
            Ext.getCmp("ack_remark").setValue();
            Ext.getCmp("check_bill_id").setValue();
			addWindow_rule.hide();
		}
	} ]
});
addWindow_rule.add(aform_rule);
function yestoday(){
    var today = new Date();
    today.setDate(today.getDate()-1);
    return Ext.util.Format.date(today,'Y-m-d')
}