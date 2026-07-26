var winwidth = 450; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var root_org_id='';
var c_height = '';
var org_nextPageType = '';
var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/profit_findHisAccount.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'account_id'
	}, {
		name : 'company_id'
	}, {
		name : 'company_name'
	}, {
		name : 'pay_sum'
	}, {
		name : 'pay_refund_sum'
	}, {
		name : 'pay_count'
	}, {
		name : 'pay_refund_count'
	}, {
		name : 'account_price'
	}, {
		name : 'receive_amount'
	}
	,{
		name : 'retreat_amount'
	}
	,{
		name : 'realName'
	}
	,{
		name : 'start_date'
	}
	,{
		name : 'end_date'
	},{
		name:'create_date'
	},{
		name:'period'
	},{
		name:'create_by'
		}])
});
var receive_store = new Ext.data.Store({
    proxy : new Ext.data.HttpProxy({
        method : 'POST',
        url : webPath + 'mgr/profit_findPayOrderList.action'
    }),
    reader : new Ext.data.JsonReader({
        root : 'data',
        totalProperty : 'totalCount'
    }, [ {
        name : 'ne_no'
    }, {
        name : 'pay_price'
    }, {
        name : 'rule'
    }, {
        name : 'account_price'
    }, {
        name : 'pay_time'
    },{
    	name : 'pay_num'
	}])
});

var retreat_store = new Ext.data.Store({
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
    }, {
        name: 'pay_num'
    },{
    	name : 'tradetime'
	}])
});

var rule_store = new Ext.data.Store({
	fields : ['rule_id', 'rule_name'], 
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/orgUser_findNeRule.action'
	}),
	reader : new Ext.data.JsonReader(
		{root : 'data'},
		['rule_id','rule_name'])
	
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
		            emptyText:'快速检索',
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
		 	orgname_org = node.text;
			orgid_org = node.id;
			org_nextPageType = 'treesearch';
		    reloadData();
	});	

	///==============树结束================

var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
    checkOnly : false,
    singleSelect : true
});

//表——单独设置最后列
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	var start_date =new Date(record.get('start_date').time).format("Y-m-d H:i:s");
    var end_date =new Date(record.get('end_date').time).format("Y-m-d H:i:s");
    var create_date =new Date(record.get('create_date').time).format("Y-m-d");
	return	'<a href="javascript:void(0)" onclick="detail_open(\'' 
				+ record.data.account_id +  '\')">下载结算单</a>';
};
	var checkModelForChoice_org = new Ext.grid.ColumnModel([selectModelForChoice_org,
			{
				header : "结算单id",
				width : 80,
				hidden : true,
				dataIndex : 'account_id'
			}, {
				header : "组织id",
				width : 160,
				hidden : true,
				dataIndex : 'company_id'
			}, {
				header : "组织",
				width : 150,
				dataIndex : 'company_name'
			},{
				header : "结算周期",
				width:180,
				dataIndex : "period"
			},{
				header : "订单数",
				width : 80,
				dataIndex : 'pay_count'
			},{
				header : "退单数",
				width : 80,
				dataIndex : 'pay_refund_count'
			},{
				header : "订单总金额",
				width : 80,
				dataIndex : 'pay_sum'
			},{
				header : "退款金额",
				width : 80,
				dataIndex : 'pay_refund_sum',
				renderer:function(value, cellmeta, record, rowIndex, columnIndex, store){
                    var start_date =new Date(record.get('start_date').time).format("Y-m-d H:i:s");
                    var end_date =new Date(record.get('end_date').time).format("Y-m-d H:i:s");
					return "<a href='javascript:void(0)' color='blue' onclick='showRetreat("+record.get('company_id')+",\""+start_date+"\",\""+end_date+"\")'>"+value+"</a>&nbsp;";
				}
			},{
				header : "结算金额",
				width : 80,
				dataIndex : 'account_price'
			}, {
				header : "实收",
				width : 80,
				dataIndex : 'receive_amount',
            	renderer:function(value, cellmeta, record, rowIndex, columnIndex, store){
					var start_date =new Date(record.get('start_date').time).format("Y-m-d H:i:s");
                    var end_date =new Date(record.get('end_date').time).format("Y-m-d H:i:s");
					return "<a href='javascript:void(0)' color='blue' onclick='showReceive("+record.get('company_id')+",\""+start_date+"\",\""+end_date+"\")'>"+value+"</a>&nbsp;";
				}

			}, {
				header : "分摊退款金额",
				width : 80,
				hidden : true,
				dataIndex : 'retreat_amount'
			},{
				header : "结算人id",
				width: 80,
				hidden:true,
				dataIndex:"create_by"
			}, {
				header : "结算时间",
				width : 160,
				dataIndex : 'create_date',
				renderer: function(val) {
					if(val){
						return new Date(val.time).format("Y-m-d H:i:s");
					}
					return '';
				},
			}, {
				header : "结算人",
				width : 100,
				dataIndex : 'realName'
			},
			{
				header: "操作",
				dataIndex:"detail",
				width:120,
				renderer:columnRender
			},{
				header : "开始时间",
				width : 30,
				hidden :true,
				dataIndex:"start_date",
				renderer: function(val) {
					if(val){
						return new Date(val.time).format("Y-m-d H:i:s");
					}
					return '';
				},
			},{
				header : "结束时间",
				width : 30,
				hidden :true,
				dataIndex:"end_date",
				renderer: function(val) {
					if(val){
						return new Date(val.time).format("Y-m-d H:i:s");
					}
					return '';
				},
			}
			]);


	var choiceTable_org = new Ext.grid.GridPanel(
			{
				height : c_height,
			    autoScroll: true,//自动滚动条
				sm : selectModelForChoice_org,
				cm : checkModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_org,
				tbar : [{
					text : '导出',
					iconCls :'silk-add',
					handler : function() {

						if(orgid_org!=null&&orgid_org!=''){
                            var param = choiceStore_org.baseParams;
                            var url =  webPath + 'mgr/profit_findHisAccountDC.action?';
                            for(name in param){
                                url = url+'&'+name+"="+encodeURIComponent(param[name]);
                            }
                            window.location.href = url;
						}else{
							Ext.Msg.alert("信息","请选择组织");
						}
						
					}
					},
                    {
                        text : '删除',
                        iconCls :'silk-add',
                        handler : function() {
                            var selArray = selectModelForChoice_org.getSelections();
                            if (selArray.length == 1) {
                                var record = selectModelForChoice_org.getSelections()[0];
                                var account_id = record.get("account_id");
                                var company_id = record.get("company_id");
                                var create_by = record.get("create_by");
                                Ext.Ajax.request({
                                    url: webPath + 'mgr/profit_delAccountById.action',
                                    params: {'account_id': account_id,'company_id':company_id,'create_by':create_by},
                                    success: function (request, options) {
                                        var json = Ext.util.JSON.decode(request.responseText);
                                        console.log(json);
                                        Ext.Msg.alert("信息",json.msg);
                                        reloadData();
                                    }
                                });

                            } else {
                                Ext.Msg.alert('警告', '请选择1条规则！');
                            }
                        }
				}],
			 bbar :new Ext.PagingToolbar( {
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_org,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
			});
	function reloadData(){
		choiceStore_org.baseParams={

				'company_id' : orgid_org,
				start:0,
				limit:page_size
		};
		choiceStore_org.load({});
}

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
			items : [  choiceTable_org  ]
		} ]
	});

});
var receive_org = new Ext.grid.ColumnModel([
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
        width : 160,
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

var retreat_org = new Ext.grid.ColumnModel([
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
        header : "退款金额",
        width : 80,
        dataIndex : 'pay_price'
    }, {
        header : "分润规则",
        width : 160,
        dataIndex : 'rule'
    }, {
        header : "退款分摊",
        width : 80,
        dataIndex : 'account_price'
    } ,{
        header : "支付流水",
        width : 160,
        dataIndex : 'pay_num'
    },{
        header : "订单时间",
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

var receivePanel = new Ext.grid.GridPanel({
    height : 450,
    layout:'fit',
    autoScroll: true,//自动滚动条
    cm : receive_org,
    viewConfig : {
        forceFit : false
    },
    store : receive_store,
    tbar : [{
        text : '导出列表',
        iconCls :'silk-add',
        handler : function() {
            var param = receive_store.baseParams;
            var url =  webPath + 'mgr/profit_findPayOrderDC.action?';
            for(name in param){
                url = url+'&'+name+"="+encodeURIComponent(param[name]);
            }
            window.location.href = url;
        }
    }],
    bbar :new Ext.PagingToolbar( {
        id :'ptb1',
        pageSize : page_size,
        store :receive_store,
        displayInfo :true,
        displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
        emptyMsg :"没有记录"
    })
});

var retreatPaenl = new Ext.grid.GridPanel({
    height : 450,
	layout:'fit',
    autoScroll: true,//自动滚动条
    cm : retreat_org,
    viewConfig : {
        forceFit : false
    },
    store : retreat_store,
    tbar : [{
        text : '导出',
        iconCls :'silk-add',
        handler : function() {
            var param = retreat_store.baseParams;
            var url =  webPath + 'mgr/profit_findPayOrderRefundDC.action?';
            for(name in param){
                url = url+'&'+name+"="+encodeURIComponent(param[name]);
            }
            window.location.href = url;
        }
    }],
    bbar :new Ext.PagingToolbar( {
        id :'ptb2',
        pageSize : page_size,
        store :retreat_store,
        displayInfo :true,
        displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
        emptyMsg :"没有记录"
    })
});

//
function detail_open(account_id){
	
    var url =  webPath + 'mgr/profit_exportAll.action?account_id='+account_id;
    window.location.href = url;
}

var receive_win = new Ext.Window({
    title : '实收详情',
    modal : true,
    closeAction : 'hide',
    autoScroll : true,
    height : 'auto',
    width : 600,
    autoShow : true,
});
receive_win.add(receivePanel);

var retreat_win = new Ext.Window({
    title : '实退详情',
    modal : true,
    closeAction : 'hide',
    autoScroll : true,
    height : 'auto',
    width : 600,
    autoShow : true,
});
retreat_win.add(retreatPaenl);
function showReceive(company_id,start_date,end_date) {

	receive_store.baseParams={
        'companyId' : company_id,
        'startDate' : start_date,
        'endDate' : end_date,
        start:0,
        limit:page_size
    };
    receive_store.load({});
    receive_win.show();
}

function showRetreat(company_id,start_date,end_date) {

    retreat_store.baseParams={
        'companyId' : company_id,
        'startDate' : start_date,
        'endDate' : end_date,
        start:0,
        limit:page_size
    };
    retreat_store.load({});
    retreat_win.show();
}
