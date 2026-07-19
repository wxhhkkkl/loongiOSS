var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var searchValue_org='';
var flag1='';
var startDate = '';
var endDate = '';
//var teminal_store = new Ext.data.Store({ 
//	fields : ['pay_tenant_no', 'pay_channel_aliasname'], 
//	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/statMrg_findPaytypeList.action'}),
//	reader: new Ext.data.JsonReader({root:'data'},['pay_tenant_no','pay_channel_aliasname'])
//});
//查询所有银行商户号
var payTenantNo_store = new Ext.data.Store({ 
	fields : ['pay_tenant_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url : webPath + 'mgr/checkBillDif_findAllTenant.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['pay_tenant_no','pay_channel_aliasname'])
});
payTenantNo_store.load();
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findPaymentChannelByDay.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'pay_channel_id'
		}, 
		{
			name : 'pay_tenant_no'
		}, 
		{
			name : 'pay_channel_aliasname'
//		}, 
//		{
//			name : 'pay_channel_name'
		}, {
			name : 'pay_time'
		}, {
			name : 'pay_sum'
		},{
			name : 'pay_count'
		},{
			name : 'bark_payPriceSum'
		},{
			name : 'check_err_count'
		},{
			name : 'check_err_priceSum'
		},{
			name : 'err_price'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     	  selectModelForChoice_stat,
			{
				header : "ID",
				width :120,
				hidden:true,
				dataIndex : 'pay_channel_id'
			},{
    			header : "商户号",
    			width : 120,
    			dataIndex : 'pay_tenant_no',
			},{
    			header : "商户名",
    			width : 120,
    			dataIndex : 'pay_channel_aliasname',
//    		}, {
//    			header : "支付通道",
//    			width : 120,
//    			dataIndex : 'pay_channel_name',
    		}, {
    			header : "日期",
    			width : 120,
    			dataIndex : 'pay_time'
    		}, {
    			header : "平台总金额",
    			width : 120,
    			dataIndex : 'pay_sum',
    		}, {
    			header : "支付数",
    			width : 120,
    			dataIndex : 'pay_count',
    		}, {
				header : "银行总金额",
    			width : 120,
    			dataIndex : 'bark_payPriceSum',
    		}, {
				header : "对账差错数",
    			width : 120,
    			dataIndex : 'check_err_count',
    		}, {
				header : "对账差错总金额",
    			width : 120,
    			dataIndex : 'check_err_priceSum',
    		}, {
				header : "差异（平台总金额-银行总金额）",
    			width : 120,
    			dataIndex : 'err_price',
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.ComboBox({
						width:150,
						fieldLabel : '通道名称',
						id : 'promotion_activity_s',
						allowBlank : true,
						hiddenName : 'pay_tenant_no',
						valueField :'pay_tenant_no',
						displayField :'pay_channel_aliasname',
						mode : 'remote',
						store : payTenantNo_store,
						selectOnFocus : true,
						triggerAction : 'all',
						emptyText : '银行商户',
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
					}),{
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
						},'-',{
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
								
								var url =  webPath + 'mgr/statMrg_findPaymentChannelByDayDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;

							}
						},  '-'],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					}),
				
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'pay_tenant_no' :Ext.getCmp("promotion_activity_s").getValue(),
				'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function reloadDataInit(){
		var stime = startDate;
		var etime = endDate;
			stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
			etime= Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
			pay_tenant_no = Ext.getCmp("promotion_activity_s").getValue();
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'pay_tenant_no': pay_tenant_no,
				'starttime' : stime,
				'endtime' : etime,
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function resetForm(){
		Ext.getCmp("starttime").setValue(currentTime);
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("promotion_activity_s").setValue();
	}	

	//------------底部
	 var bbarStore = function(){
		 var param = choiceStore_stat.baseParams;
	        start_value = '' ;
		    date_value = '';
		    if(param['endtime'] != null && param['endtime'] != ''){
				var date = new Date(param['endtime']);  
			    date_value=date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + date.getMinutes() + ':' + date.getSeconds();  
			}
			if(param['starttime'] != null && param['starttime'] != ''){
				var datetwo = new Date(param['starttime']);  
				start_value=datetwo.getFullYear() + '-' + (datetwo.getMonth() + 1) + '-' + datetwo.getDate() + ' ' + datetwo.getHours() + ':' + datetwo.getMinutes() + ':' + datetwo.getSeconds(); 
			}
			param['starttime'] = start_value;
			param['endtime'] =  date_value ;
			var data = "";
				for(name in param){
					if(data == ""){
						data +=name+"="+encodeURIComponent(param[name]);
					}else{
						data += '&'+name+"="+encodeURIComponent(param[name]);
					}
					
				}
			$.ajax({
				type : 'POST',
				url : webPath+'mgr/statMrg_findPaymentChannelByDayCount.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					if(data!=null){
						var je = '';
						var dd = '';
						if(data.data[0] == null){
							je = 0;
							dd = 0;
						}else{
							je = data.data[0].pay_sum  ;
							dd = data.data[0].bark_payPriceSum  ;
						}
						var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询平台总金额总计：'+'<font size="2em" color="black">'+je+'</font>元,</font><font size="2em" color="black">'+'银行金额总计：'+'<font size="2em" color="black">'+dd+'</font>元。</font></div>';
						/*Ext.getCmp('mylabel1').setText('本次查询的汇总结果为：金额总计'+je+'元'+',订单总计'+dd+'单');*/
						 document.getElementById('mylabel1').innerHTML =tj;
					}
					 limitQueryFlag=true;
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
  };
	 
	
Ext.onReady(function() {
	 voltage_nextPageType = 'treesearch';
	    reloadDataInit();
		 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			 border:false,
			 baseCls: 'my-panel-no-border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			},{
				region: "south",
				   xtype :'label',
			        id :'mylabel1',
			        html : "查询金额订单数汇总",
				},
			],
			renderTo : 'Payment_channels'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
});
function yestoday(){
    var today = new Date();
    today.setDate(today.getDate()-1);
    return Ext.util.Format.date(today,'Y-m-d')
}
