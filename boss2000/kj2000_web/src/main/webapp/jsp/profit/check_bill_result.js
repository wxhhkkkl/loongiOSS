var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';

//对账执行状态 0 ：批次未开启操作   1：批次开始操作    2：对账单开始下载   3：对账单下载成功   4：对账单下载失败    5：对账单开始解析    6：对账单解析成功      7：对账单解析失败  8：对账成功   9：对账失败
var taskDesc_store = new Ext.data.SimpleStore({
	fields : [ 'task_desc_id', 'task_desc' ],
	data : [['0','批次未开启操作'],['1','批次开始操作'],['2','开始下载'],['3','下载成功'],['4','下载失败'],['5','开始解析'],['6','解析成功'],['7','解析失败'],['8','对账成功'],['9','对账失败']]
});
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
		url : webPath + 'mgr/checkBillDif_getCheckBatch.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		},  
		[
			{
				name : 'check_batch_id'
			},
			{
				name : 'pay_tenant_no'
			},
			{
				name : 'pay_channel_aliasname'
			},
			{
				name : 'task_start_time'
			},
			{
				name : 'task_end_time'
			},
			{
				name : 'task_desc'
			},
			{
				name : 'order_count'
			},
			{
				name : 'account_bill_count'
			},
			{
				name : 'mistake_count'
			},
			{
				name : 'task_status'	//sql查了，但是前台设计并没有用到
			},
		]
	)
});
//列表勾选框
//var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
//	checkOnly : false,
//	singleSelect : true
//});
//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	return	'<a href="javascript:void(0)" name="button" onclick="downLoadBill(\'' 
				+ record.data.check_batch_id + '\', \''
				+ record.data.pay_tenant_no +'\', \''
				+ new Date(record.data.task_start_time.time).format("Y-m-d H:i:s") + '\', \''
				+ new Date(record.data.task_end_time.time).format("Y-m-d H:i:s") + '\')">下载对账单</a>'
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
		header : "对账批次ID",
		width : 95,
		dataIndex : 'check_batch_id'
	},
	{
		header : "银行商户号",
		width : 100,
		dataIndex : 'pay_tenant_no',
	},
	{
		header : "商户别名",
		width : 100,
		dataIndex : 'pay_channel_aliasname',
	},
	{
		header : "对账开始时间",
		width : 140,
		dataIndex : 'task_start_time',
		renderer: function(val) {
			if(val){
				return new Date(val.time).format("Y-m-d H:i:s");
			}
		}
	},
	{
		header : "对账结束时间",
		width : 140,
		dataIndex : 'task_end_time',
		renderer: function(val) {
			if(val){
				return new Date(val.time).format("Y-m-d H:i:s");
			}
		}
	},{
//		header : "对账执行状态",
//		width : 130,
//		dataIndex : 'task_desc',
//		renderer: check_bill_status_renderer
//		对账执行状态 0 ：批次未开启操作   1：批次开始操作    2：对账单开始下载   3：对账单下载成功   4：对账单下载失败    5：对账单开始解析    6：对账单解析成功      7：对账单解析失败   8：对账成功   9：对账失败
		header : "对账执行状态",
		width : 130,
		dataIndex : 'task_desc',
		renderer: function(val) {
			if(val == 0){
				return "批次未开启操作";
			}else if(val == 1){
				return "批次开始操作";
			}else if(val == 2){
				return "开始下载";
			}else if(val == 3){
				return "下载成功";
			}else if(val == 4){
				return "下载失败";
			}else if(val == 5){
				return "开始解析";
			}else if(val == 6){
				return "解析成功";
			}else if(val == 8){
				return "对账成功";
			}else if(val == 9){
				return "对账失败";
			}else{
				return "对账单解析失败";
			}
		}
	},{
		header : "订单数量",
		width : 80,
		dataIndex : 'order_count',
	},{
		header : "对账单数量",
		width : 80,
		dataIndex : 'account_bill_count',
	},{
		header : "差错数量",
		width : 80,
		dataIndex : 'mistake_count',
	},{
		header: "操作",
		dataIndex:"detail",
		width:100,
		renderer:columnRender
	}
]);
//表——框架
var choiceTable_stat = new Ext.grid.GridPanel({
	cm : checkModelForChoice_stat,
//	sm : selectModelForChoice_org,
	viewConfig : {
		forceFit : false
	},
	loadMask: true,		//(遮罩)效果,就是在页面还没有完全显示出来之前, 加上一个转装转的效果
	store : choiceStore_stat,
	tbar : [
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
            width : 150,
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
//			id : 'task_desc_s',
//			lazyInit :true,
//			store :new Ext.data.SimpleStore({
//				fields:["id","name"],
//				data:getCheckBillStatusData(),
//			}),
//			editable : false,
//			labelWidth : 120,
//			fieldLabel : 'task_desc_s',
//			width : 130,
//			displayField : "name",
//			valueField : "id",
//			mode : "local",
//			emptyText : "对账执行状态",
//			triggerAction : "all",
//			anchor:'95%',
			
			fieldLabel : '对账执行状态',
			id : 'task_desc_s',
			name : 'task_desc_id',
			valueField : 'task_desc_id',
			displayField : 'task_desc',
			hiddenName : 'task_desc_id',
			store : taskDesc_store,
			
			triggerAction:'all',
			lazyInit :true,
			editable : false,
            width : 120,
            anchor:'95%',
        	mode : "local",
            emptyText : '对账执行状态',
		}),
		new Ext.form.DateField({
			id : "starttime",
			format: 'Y-m-d',
			width : 150,
			emptyText : '开始时间',
			value :currentTime,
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
                var url = webPath + 'mgr/checkBillDif_getCheckBatchDC.action?';
                for (name in param) {
                    url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                }
                window.location.href = url;
			}
		},
		{
			text : '对账',
			id : 'checkBtn',
			iconCls :'silk-add',
			handler : function() {

				var starttime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d 00:00:00');
	            var endtime = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d 23:59:59');
	            
	            if(starttime!=null&&starttime!=''&&endtime!=null&&endtime!=''){
					if(starttime.substring(0, 10) != endtime.substring(0, 10)){
						Ext.Msg.alert("提示","只可查询一天");
						return;
					}
	            	
					Ext.getCmp("checkBtn").disable();
					
	                Ext.Ajax.request({
	                    url : webPath + 'mgr/checkBillDif_judgeReCheck.action',
	                    params:{starttime:starttime,endtime:endtime},
	                    success :function(request,action){
	                    	
	                    	Ext.Msg.alert("提示","对账开始执行！");
	                    	
//	                    	var time = starttime + "," + endtime;
	                    	var data = {};
		                    	data["start"] = starttime;
		                    	data["end"] = endtime;
	                    	$.ajax({
	                    		url : 'http://192.168.10.29:9877/check/v1/downloadBillAndParse',
	                    		type:'POST',
	                    		contentType:'application/x-www-form-urlencoded',
	                    		data:data,
	                    		success:function(data, status,request,form,aciton){
	                    			Ext.Msg.alert("提示","对账执行结束！");
	                    			Ext.getCmp("checkBtn").enable();
	                    		},
	                    		failure:function(data, status){
	                    			Ext.Msg.alert("提示","对账执行失败！");
	                    			Ext.getCmp("checkBtn").enable();
	                    		}
	                    	});
                        },
                        failure:function (form,aciton) {
                            var json = Ext.util.JSON.decode(request.responseText);
                            var msg = json.msg;
                            Ext.Msg.alert("提示",msg);
                            Ext.getCmp("checkBtn").enable();
                        }
                    })
				}else{
                	Ext.Msg.alert("信息","请设定对账时间范围");
				}
			}
		},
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

//方法——重载
function reloadData(){
	var st = Ext.getCmp("starttime").getValue();
	if(null == st || "" == st){
		Ext.Msg.alert('提示', '请设置开始时间！');
		return;
	}
	choiceStore_stat.baseParams={
		'nextPageType' : voltage_nextPageType,
		'task_desc' : Ext.getCmp("task_desc_s").getValue(),
		'pay_tenant_no' : Ext.getCmp("pay_tenant_no_s").getValue(),
		'pay_channel_id' : Ext.getCmp("promotion_activity_s").getValue(),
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
	Ext.getCmp("endtime").setValue();
	Ext.getCmp("task_desc_s").setValue();
	Ext.getCmp("pay_tenant_no_s").setValue();
	Ext.getCmp("promotion_activity_s").setValue();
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
		renderTo : 'check_bill_result'
	});

	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
    voltage_nextPageType = 'search';
    payTenantNo_store.reload();
});

//下载对账单
function downLoadBill(check_batch_id, pay_tenant_no, task_start_time, task_end_time){
	
	if(isEmpty(check_batch_id) || isEmpty(pay_tenant_no) || isEmpty(task_start_time) || isEmpty(task_end_time)){
		Ext.Msg.alert("提示","参数为空！");
	}
	
	Ext.Msg.alert("提示","下载对账单开始！");

	$("[name='button']").attr('disabled',"true");//添加disabled属性
	
	
	var data = {};
	data["check_batch_id"] = check_batch_id;
	data["pay_tenant_no"] = pay_tenant_no;
	data["start"] = task_start_time;
	data["end"] = task_end_time;
	
	$.ajax({
		url:'http://192.168.10.29:9877/check/v1/downloadBillAndParse',
		type:'POST',
		dataType:'json',
		
		
//		timeout:15,
//		beforeSend:function(XMLHttpRequest){
//			alert('远程调用开始...');
//		},
        
        
		contentType:'application/x-www-form-urlencoded',
		data:data,
		success:function(data, status,request,form,aciton){
			Ext.Msg.alert("提示","下载对账单成功！");
		},
		failure:function(data, status){
			Ext.Msg.alert("提示","下载对账单失败！");
		}
	});
}
//判断字符是否为空的方法
function isEmpty(obj){
    if(typeof obj == "undefined" || obj == null || obj == ""){
        return true;
    }else{
        return false;
    }
}
function yestoday(){
	var today = new Date();
	today.setDate(currentTime-1);
    return Ext.util.Format.date(today,'Y-m-d')
}
