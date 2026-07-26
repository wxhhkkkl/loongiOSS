var winwidth = 450; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var root_org_id='';
var org_nextPageType = '';
var income_t=0;
var refund_t=0;
var settle_t=0;
var timeflag=true;
var searchflag=true;
var income_store = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/profit_findPayOrderList.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'split_pay_order_id'
	}, {
		name : 'ne_no'
	}, {
		name : 'pay_price'
	}, {
		name : 'rule'
	}, {
		name : 'account_price'
	},{
		name : 'pay_time'
	},{
		name : 'pay_num'
	}])
});
var refund_store = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/profit_findRefundList.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'split_pay_order_refund_id'
	}, {
		name : 'ne_no'
	}, {
		name : 'account_price'
	}, {
		name : 'rule'
	}, {
		name : 'pay_time'
	},{
		name : 'pay_price'
	},{
        name : 'pay_num'
    },{
		name : 'tradetime'
	}])
});


	//================树开始====================
		var root_org = new Ext.tree.AsyncTreeNode({  
		    id : "root",  
		    text : "北京康加科技"  
		});  

		var loader_org = new Ext.tree.TreeLoader({  
		    url : webPath +  'mgr/orgUser_loadRuleOrgTree.action'
		});  
		loader_org.on("beforeload", function(loader, node) {  
		    loader.baseParams.companyId = node.id;  
		});  
		loader_org.on("load", function(loader, node) {  
			treepanel_org.expandAll();
		});
	var treepanel_org = new Ext.tree.TreePanel({  
		    root : root_org,  
		    loader : loader_org,  
			height : c_height,
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
		    tbar:[{  
		        iconCls: 'icon-expand-all',  
		        tooltip: '展开',  
		        handler: function(){ 
		        	treepanel_org.expandAll();
		        	},  
		        scope: this  
		      }, '-', {  
		        iconCls: 'icon-collapse-all',  
		        tooltip: '收缩',  
		        handler: function(){ 
		        	treepanel_org.collapseAll(); 
		        	},  
		        scope: this  
		      },{  
		            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
		            tooltip: '刷新',  
		            handler : function() {  
		            	 Ext.getCmp("monite_search_company").setValue('');
	                        searchCompany(treepanel_org);
		            }  
		        }, new Ext.form.TextField({
		            width: 160,
		            id : 'monite_search_company',
		            emptyText:'快速检索组织',
		            enableKeyEvents: true,
		            listeners:{
		        		render: function(f){
		        			this.filter = new QM.ux.TreeFilter(treepanel_org,{
		        				clearAction : 'expand',
		        				ignoreFolder:false
		        			});
		        		},
		                keyup: {//添加键盘点击监听
		                	
		                	fn:function(t,e){
		                    	if(e.getKey()==13){
		                    		searchCompany(treepanel_org);
		                    	}
		                      }
		                  }
		        	}
		        }), '-', { 
		  		          icon :  webPath + 'img/icon/search_icon.jpg',
		  		          tooltip: '搜索',
		  		          handler: function(){
		  		        	searchCompany(treepanel_org);
		  	              }
		  	        }]
	});  
	treepanel_org.addListener('click',function(node, e){
        if(!node.leaf){
            treepanel_org.expandAll();
            return;
        }
       
        	searchflag=true;
		 	orgname_org = node.text;
			orgid_org = node.id;
			org_nextPageType = 'treesearch';
			console.log(orgid_org);
		//	resettime();
		    reloadData();
		    

	});	

	///==============树结束================

	var checkModelForChoice_income = new Ext.grid.ColumnModel([
			{
				header : "订单分润id",
				width : 80,
				hidden : true,
				dataIndex : 'split_pay_order_id'
			}, {
				header : "设备sn",
				width : 160,
				dataIndex : 'ne_no'
			}, {
				header : "支付金额",
				width : 80,
				dataIndex : 'pay_price'
			}, {
				header : "分润规则",
				width : 160,
				dataIndex : 'rule'
			}, {
				header : "实收",
				width : 80,
				dataIndex : 'account_price'
			} ,{
				header : "支付流水",
				width : 200,
				dataIndex : 'pay_num'
			},{
				header : "支付时间",
				width : 160,
				dataIndex : 'pay_time',
				renderer: function(val) {
					if(val){
						return new Date(val.time).format("Y-m-d H:i:s");
					}}
			}]);
	var checkModelForChoice_refund = new Ext.grid.ColumnModel([
		{
			header : "退单分润id",
			width : 80,
			hidden : true,
			dataIndex : 'split_pay_order_refund_id'
		}, {
			header : "设备sn",
			width : 160,
			dataIndex : 'ne_no'
		}, {
			header : "支付金额",
			width : 80,
			dataIndex : 'pay_price'
		}, {
			header : "分润规则",
			width : 160,
			dataIndex : 'rule'
		}, {
			header : "实退",
			width : 80,
			dataIndex : 'account_price'
		} ,{
			header : "支付流水",
			width : 160,
			dataIndex : 'pay_num'
		},{
			header : "支付时间",
			width : 160,
			dataIndex : 'pay_time',
            renderer: function(val) {
                if (val) {
                    return new Date(val.time).format("Y-m-d H:i:s");
                }
            }
		},{
            header : "退单时间",
            width : 160,
            dataIndex : 'tradetime',
            renderer: function(val) {
                if (val) {
                    return new Date(val.time).format("Y-m-d H:i:s");
                }
            }
        }]);
	
	var terminal_income_org = new Ext.grid.GridPanel(
			{
				height : 'auto',
			    autoScroll: true,//自动滚动条  
				cm : checkModelForChoice_income,
				viewConfig : {
					forceFit : false
				},
				store : income_store,
				tbar : [{
					text : '导出',
					iconCls :'silk-add',
					handler : function() {
                        if(orgid_org!=null&&orgid_org!='') {
                            var param = income_store.baseParams;
                            var url = webPath + 'mgr/profit_findPayOrderDC.action?';
                            for (name in param) {
                                url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                            }
                            window.location.href = url;
                        }else{
                        	Ext.Msg.alert("信息","请选择组织加载数据");
						}
					}
				}],
			 bbar :new Ext.PagingToolbar( {
				id :'ptb1',
				pageSize : page_size,
				store :income_store,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
			});

	function reloadData(){
        var startime =Ext.getCmp("s_starttime").getValue();
		Ext.Ajax.request({
			url:webPath+'mgr/profit_findStartTime.action',
			params:{company_id:orgid_org},
			success:function (request, action) {
				var data = Ext.util.JSON.decode(request.responseText);
				var endtime = data.endtime;
                var startime =Ext.getCmp("s_starttime").getValue();
                var endtime_t = Ext.getCmp("e_endtime").getValue();
				if(endtime==='1'){

                    if(startime!=null&&startime!=''){
                        if(endtime_t!=null&&endtime_t!=''){
                            reloadIncome.delay(10);
                            reloadRefund.delay(500);
                            reloadSettlement.delay(1000);
						}
                    }else{
                        Ext.Msg.alert("信息","请先设置结算起止时间");
                    }
				}else{

					var end=endtime.substring(0,10);

                    var start =new Date(end);

				//	Ext.getCmp("s_starttime").setValue(start);
				//	Ext.getCmp("s_starttime").setReadOnly(true);
					if(timeflag){
                        timeflag=false;
                        return;
					}
                    var endtime_tt=data.starttime;
                    if(endtime_tt!=null&&endtime_tt!=''&&endtime_tt!=undefined){
                        var endt=endtime_tt.substring(0,10);
                        var toendtime = new Date(endt);
                        console.log(toendtime);
                        endtime_t=toendtime;
                        Ext.getCmp("e_endtime").setValue(toendtime);
                        Ext.getCmp("e_endtime").setReadOnly(true);
					}
					if(endtime_t!=null&&endtime_t!=''){

                        reloadIncome.delay(10);
                        reloadRefund.delay(500);
                        reloadSettlement.delay(1000);
					}
				}
			}
		})
	}
	var reloadIncome = new Ext.util.DelayedTask(function(){
        income_store.baseParams={
            'companyId' : orgid_org,
            'startDate' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d H:i:s'),
            'endDate' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d 23:59:59'),
            start:0,
            limit:page_size
        };
        income_store.load({});
	});
	var reloadRefund = new Ext.util.DelayedTask(function () {
        refund_store.baseParams={
            'companyId' : orgid_org,
            'startDate' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d H:i:s'),
            'endDate' :Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d 23:59:59'),
            start:0,
            limit:page_size
        };
        refund_store.load({});
    });
	var paySum_t=0;
	var payCount_t=0;
	var payRefundCount_t=0;
	var inspectCount_t=0;
	var reloadSettlement = new Ext.util.DelayedTask(function () {
        var start = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d H:i:s');
        var end= Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d 23:59:59');
        Ext.Ajax.request({
            url:webPath+'mgr/profit_findSettlementSum.action',
            params:{"companyId":orgid_org,"startDate":start,"endDate":end},
            success:function (request, action) {
                var data = Ext.util.JSON.decode(request.responseText);
                refund_t=data.refundSum;//订单总退款
                income_t=data.sum;//实收
                paySum_t=data.paySum;//订单总金额
                settle_t=(paySum_t-refund_t-income_t).toFixed(2);//结算
                payCount_t=data.payCount;//订单数
                payRefundCount_t=data.payRefundCount;//退单数
                inspectCount_t=data.inspectCount;//报告数@TODO
                console.log('settle_t',settle_t);
                Ext.getCmp("settlement").setValue(settle_t);
            }
        });
    });



var terminal_refund_org = new Ext.grid.GridPanel(
		{
			height :'auto',
		    autoScroll: true,//自动滚动条  
			cm : checkModelForChoice_refund,
			viewConfig : {
				forceFit : false
			},
			store : refund_store,
			tbar : [{
				text : '导出',
				iconCls :'silk-add',
				handler : function() {
                    if(orgid_org!=null&&orgid_org!='') {
                        var param = refund_store.baseParams;
                        var url = webPath + 'mgr/profit_findPayOrderRefundDC.action?';
                        for (name in param) {
                            url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                        }
                        window.location.href = url;
                    }else{
                    	Ext.Msg.alert("信息","请选择组织后加载数据");
					}
				}
			}],
		 bbar :new Ext.PagingToolbar( {
			id :'ptb2',
			pageSize : page_size,
			store :refund_store,
			displayInfo :true,
			displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
			emptyMsg :"没有记录"
		})
		});

var terminal_income = new Ext.Panel({
	region : 'center',
	layout : 'fit',
	collapsed : false,
	collapsible : true,
	split : true,
	height : 300,
	title : '收入详情',
	items : [terminal_income_org]
});
var terminal_refund = new Ext.Panel({
	region : 'south',
	layout : 'fit',
	collapsed : false,
	collapsible : true,
	split : true,

	height : 300,
	title : '退单详情',
	items : [terminal_refund_org]
});

var right_panel = new Ext.Panel({
	layout : 'border',
	region : 'center',
	width : 'auto',
	split : true,
	autoScroll : false,
	tbar :[
		new Ext.form.Label({
			text : '结算周期:'
		}),
		new Ext.form.DateField({
			id : "s_starttime",
			format: 'Y-m-d',
			width : 115,
			emptyText : '开始时间',
//			value: currentTime,
			listeners: {
			change: function() {
				var nps = Ext.getCmp("s_starttime").getValue();
				var nps1 = new Date(nps).getTime();

				var npse = Ext.getCmp("e_endtime").getValue();
				var npse1 = new Date(npse).getTime();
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
			/*value: new Date(),*/
			listeners: {
			change: function() {
				var nps = Ext.getCmp("s_starttime").getValue();
				var nps1 = new Date(nps).getTime();
				var npse = Ext.getCmp("e_endtime").getValue();
				var npse1 = new Date(npse).getTime();
				var today = new Date().format("Y-m-d 00:00:00");
                var todayLong = new Date(today).getTime();
                console.log(npse);
                console.log(npse1);
                console.log(todayLong);

				if(npse1 < nps1) {
					Ext.Msg.alert("提示", "开始时间不能大于结束时间");
					var nps2 = npse.setDate(npse.getDate() - 1);
					var nps3 = new Date(nps2).format("Y-m-d");
					Ext.getCmp("s_starttime").setValue(nps3);
				}
				if(npse1>=todayLong){
					Ext.Msg.alert("提示","最多可结算至昨日");
					var yestoday = todayLong-3600*24*1000;
					var end= new Date(yestoday).format("Y-m-d");
					console.log(end);
                    Ext.getCmp("e_endtime").setValue(end);

				}


			}
		}
		}),
        {
            text : '查询',
            iconCls :'silk-add',
            handler : function() {
            	var end = Ext.getCmp("e_endtime").getValue();
          //  	if(orgid_org!=null&&orgid_org!=''){
            		if(end!=null&&end!=''){
                        searchflag=false;
                        reloadIncome.delay(10);
                        reloadRefund.delay(500);
                        reloadSettlement.delay(1000);
					}else{
            		    Ext.Msg.alert("提示","请先设置结算周期截止时间");
                    }

			//	}else{
            //		Ext.Msg.alert("提示","请先选择要结算的组织");
			//	}

            }
        },
        {
            text : '重置',
            iconCls :'silk-add',
            handler : function() {
            	resettime();
            }
        },'-',
		new Ext.form.Label({
			text : '结算金额:'
		}),
		new Ext.form.TextField({
			 id : "settlement",
			 width : 115,
			 readOnly : true,
		}),'-',
		{
			text : '生成结算单',
			iconCls :'silk-add',
			id : 'settlement_tolist',
			handler : function() {
				var start=Ext.getCmp("s_starttime").getValue();
				var end = Ext.getCmp("e_endtime").getValue();

				if(end!=null&&end!=''&&start!=null&&start!=''){
                	if(searchflag){
                		Ext.Msg.alert("提示","请先进行查询操作");
                		return;
					}
                    resetForm();
                    setForm();
                    settlement_window.show();
				}else{
					Ext.Msg.alert("信息","请先设置时间进行查询");
				}

			}
		}
//        ,{
//			text : '批量生成结算单',
//			iconCls :'silk-add',
//			id : 'settlement_tolistis',
//			handler : function() {
//				var start=Ext.getCmp("s_starttime").getValue();
//				var end = Ext.getCmp("e_endtime").getValue();
//				if(end!=null&&end!=''&&start!=null&&start!=''){
//                	if(searchflag){
//                		Ext.Msg.alert("提示","请先进行查询操作");
//                		return;
//					}
//                    resetAllForm();
//                    setAllForm();
//                    settlement_window_all.show();
//				}else{
//					Ext.Msg.alert("信息","请先设置时间进行查询");
//				}
//
//			}
//		}
	],
	items : [terminal_income,terminal_refund]
});


Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();		
	var userMgrPanel_org = new Ext.Panel({
		renderTo : 'managerOrg_div',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ {
			region : 'west',
			width : 300,
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ treepanel_org ]
		}, {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [  right_panel  ]
		} ]
	});
	// Ext.Ajax.request({
	// 	url : webPath+'mgr/orgUser_loadCompanyInfo.action',
	// 	success : function(request,options) {
	// 		var json = Ext.util.JSON.decode(request.responseText);
	// 		root_org_id=json.orgId;
	// 	}
	// });
});

var settlement_form = new Ext.FormPanel({
    id : 'add-form-teminal',
    formid : 'addformogr',
    labelWidth : 100, // label settings here cascade unless overridden
    method : 'POST',
    labelAlign : 'left',
    frame : true,
    bodyStyle : 'padding: 5px 5px 0',
    width : 'auto',
    defaults : {
        anchor : '0',
        width : 300
    },
    autowidth : true,
    buttonAlign : 'center',
    defaultType : 'textfield',
	items :[
        {
            xtype:'hidden',
            fieldLabel : '结算目标组织',
            id : 'company_id_t',
            name : 'company_id',
			width:200,
			labelwidth:90
        },
        {
            xtype:'textfield',
            id : 'inspectCount_f',
			name : 'inspectCount',
            width:200,
            hidden:true,
            labelwidth:90
        },
        {
            xtype:'textfield',
            fieldLabel : '订单数',
            id : 'payCount_f',
			name : 'payCount',
            width:200,
            labelwidth:90
        },{
            xtype:'textfield',
            fieldLabel : '退单数',
            id : 'payRefundCount_f',
			name : 'payRefundCount',
            width:200,
            labelwidth:90
        },{
            xtype:'textfield',
            fieldLabel : '总金额',
            id : 'totalNum_f',
			name : 'totalNum',
            width:200,
            labelwidth:90

        }
        , {
            xtype:'textfield',
            fieldLabel : '退款金额',
            id : 'refund_f',
            name : 'refund',
            width:200,
            labelwidth:90

        },
        {
            xtype:'textfield',
            fieldLabel : '结算金额',
            id : 'settlement_num',
            name : 'settlement_num',
            width:200,
            labelwidth:90

        }, 
        {
            xtype:'textfield',
            fieldLabel : '实收金额',
            id : 'income_f',
			name : 'income',
            width:200,
            labelwidth:90

        },
       
        {
            xtype:'textfield',
            fieldLabel : '开始时间',
            id : 'start_time_se',
            name : 'startDate',
            width:200,
            labelwidth:90

        }, {
            xtype:'textfield',
            fieldLabel : '结束时间',
            id : 'end_time_se',
            name : 'endDate',
            width:200,
            labelwidth:90

        },
        {
            xtype:'textfield',
            fieldLabel : '结算周期描述',
            id : 'period_describle',
            name : 'account_period',
            width:200,
            labelwidth:90

        }
	]
});


var settlement_form_all = new Ext.FormPanel({
    id : 'add-form-teminal',
    formid : 'addformogr',
    labelWidth : 100, // label settings here cascade unless overridden
    method : 'POST',
    labelAlign : 'left',
    frame : true,
    bodyStyle : 'padding: 5px 5px 0',
    width : 'auto',
    defaults : {
        anchor : '0',
        width : 300
    },
    autowidth : true,
    buttonAlign : 'center',
    defaultType : 'textfield',
	items :[
        {
            xtype:'hidden',
            fieldLabel : '结算目标组织',
            id : 'company_id_a',
            name : 'company_id',
			width:200,
			labelwidth:90
        },
        {
            xtype:'textfield',
            fieldLabel : '开始时间',
            id : 'start_time_a',
            name : 'startDate',
            width:200,
            disabled:true,
            labelwidth:90

        }, {
            xtype:'textfield',
            fieldLabel : '结束时间',
            id : 'end_time_a',
            name : 'endDate',
            width:200,
            disabled:true,
            labelwidth:90

        },
        {
            xtype:'textfield',
            fieldLabel : '结算周期描述',
            id : 'period_describle_a',
            name : 'account_period',
            width:200,
            labelwidth:90

        }
	]
});


function resettime(){
    Ext.getCmp("e_endtime").setReadOnly(false);
    Ext.getCmp("e_endtime").setValue();
};

function setForm() {
	//报告数量
	Ext.getCmp("inspectCount_f").setValue(inspectCount_t);//报告条数
	Ext.getCmp("payCount_f").setValue(payCount_t);//支付订单数
	Ext.getCmp("payRefundCount_f").setValue(payRefundCount_t);//支付订单数
	Ext.getCmp("totalNum_f").setValue(paySum_t);//总金额
    Ext.getCmp("company_id_t").setValue(orgid_org);
    Ext.getCmp("income_f").setValue(income_t);//实收
    Ext.getCmp("refund_f").setValue(refund_t);//退款
    Ext.getCmp("settlement_num").setValue(settle_t);//结算
    Ext.getCmp("start_time_se").setValue(Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'));
    var endt =Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
    Ext.getCmp("end_time_se").setValue(endt);
};
function resetForm() {
	Ext.getCmp("inspectCount_f").setValue();
	Ext.getCmp("payCount_f").setValue();
	Ext.getCmp("payRefundCount_f").setValue();
	Ext.getCmp("totalNum_f").setValue();
	Ext.getCmp("refund_f").setValue();
	Ext.getCmp("company_id_t").setValue();
    Ext.getCmp("income_f").setValue();
    Ext.getCmp("refund_f").setValue();
    Ext.getCmp("settlement_num").setValue();
    Ext.getCmp("start_time_se").setValue();
    Ext.getCmp("end_time_se").setValue();
    Ext.getCmp("period_describle").setValue();
}
function resetAllForm() {
	Ext.getCmp("start_time_a").setValue();
	Ext.getCmp("end_time_a").setValue();
}
function setAllForm() {
    Ext.getCmp("start_time_a").setValue(Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'));
    var endt =Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
    Ext.getCmp("end_time_a").setValue(endt);
}

var settlement_window = new Ext.Window({
    title : '结算单',
    modal : true,
    closeAction : 'hide',
    autoScroll : true,
    height : 'auto',
    width : 450,
    autoShow : true,
    buttons : [ {
        text : '结算',
        id : 'or_save',
        handler : function() {
            if(settlement_form.form.isValid()){
                settlement_form.form.submit({
                    waitTitle:'提交中',
                    waitMsg:"请稍后",
                    method :'POST',
                    url :webPath+'mgr/profit_settlementOrder.action',
					
                    success :function(request,action){
                        var msg = action.result.msg;
                        Ext.Msg.alert("提示",msg);

                        settlement_window.hide();
                        resettime();
                        Ext.Msg.alert("信息","结算单创建成功");
                        timeflag=true;
                        reloadData();
                    },
                    failure:function (form,aciton) {
                        var flag = action.result.msg;
                        Ext.Msg.alert('提示', flag);
                    }
                });
            }

        }

    }, {
        text : '取消',
        handler : function() {
            resetForm();
            settlement_window.hide();
        }
    } ]
});
settlement_window.add(settlement_form);



var settlement_window_all = new Ext.Window({
    title : '结算单',
    modal : true,
    closeAction : 'hide',
    autoScroll : true,
    height : 'auto',
    width : 450,
    autoShow : true,
    buttons : [ {
        text : '结算',
        id : 'or_save',
        handler : function() {
            if(settlement_form_all.form.isValid()){
                var startDate = Ext.getCmp("start_time_a").getValue();
                var endDate = Ext.getCmp("end_time_a").getValue();
                settlement_form_all.form.submit({
                    waitTitle:'提交中',
                    waitMsg:"请稍后",
                    method :'POST',
                    url :webPath+'mgr/profit_settlementOrderAll.action',
					params:{"startDate":startDate,"endDate":endDate},
                    success :function(request,action){
                        var msg = action.result.msg;
                        Ext.Msg.alert("提示",msg);
                        settlement_window_all.hide();
                        resettime();
                        Ext.Msg.alert("信息","结算单创建成功");
                        timeflag=true;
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
        text : '取消',
        handler : function() {
            resetForm();
            settlement_window_all.hide();
        }
    } ]
})
settlement_window_all.add(settlement_form_all);








