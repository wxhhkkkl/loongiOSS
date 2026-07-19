var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 

var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/lease_selectLeaseOrderFinance.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'order_id'
			},{
				name : 'order_type'
			},{
				name : 'order_num'
			},{
				name : 'contract_code'
			}, {
				name : 'tenant_company_id'
			},{
				name : 'tenant_company_code'
			},{
				name : 'tenant_company_name'
			},{
				name : 'rent_days'
			},{
				name : 'start_date'	
			},{
				name : 'end_date'
			},{
				name : 'partner_company_name'
			},{
				name : 'partner_company_code'	
			},{
				name : 'partner_company_id'
			},{
				name : 'pay_price'	
			},{
				name : 'audit_status'	
			},{
				name : 'favorable_price'	
			},{
				name : 'remark'	
			},
		])
	});

	Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
		renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
			if(store.lastOptions.params!=null){
				var pageindex=store.lastOptions.params.start;  
				return pageindex + rowIndex + 1;  
			} else {  
				 return rowIndex + 1;  
			}  

		}
	});
	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : true
	});
	
	//操作栏
	var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
		var audit_status = 30;
		var	status = 10;
		var order_type = record.data.order_type;
		if(order_type == 2){
			audit_status = 40;
		}
		return	'	<a href="javascript:void(0)" onclick="leaseOrder_range(\'' 
					+ record.data.order_id + '\')">设备明细</a>&nbsp;&nbsp;&nbsp;&nbsp;'
					+'<a href="javascript:void(0)" onclick="leaseOrder_to_examine(\'' 
					+ audit_status + '\', \'' 
					+ record.data.favorable_price + '\', \'' 
					+ record.data.order_type + '\', \'' 
					+ record.data.tenant_company_id + '\', \'' 
					+ record.data.order_id + '\')">审核通过</a>'
					+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="submit_to_examine(\'' 
					+ status + '\', \''
					+ record.data.order_id + '\')">退回</a>';
	};
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
			selectModelForChoice_org,
			{ 
          		header : "订单ID",
          		width : 80,
          		hidden:true,
          		dataIndex : 'order_id',
          	},{ 
          		header : "订单类型",
          		width : 80,
          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
          			var order_type = cellmeta.json.order_type;
          			if(order_type == 1){
          				return '租赁';
          			}else{
          				return '续租';
          			};
          			return value;
          		},
          		dataIndex : 'order_type',
          	},  
          	{
          		header : "订单号",
          		width : 120,
          		dataIndex : 'order_num',
          	}, 
          	{
          		header : "合同号",
          		width : 120,
          		dataIndex : 'contract_code',
          	}, 
          	{
          		header : "承租方",
          		width : 120,
          		dataIndex : 'tenant_company_name',
          	}, 
          	{
          		header : "承租方编码",
          		width : 120,
          		dataIndex : 'tenant_company_code',
          	}, 
          	{
          		header : "租期:天",
          		width : 120,
          		dataIndex : 'rent_days',
          	}, 
          	{
	          	header : '合同开始时间',
          		width : 120,
	          	renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d");
    				}
    			   return '';
    			},
    			dataIndex : 'start_date'
          	}, 
          	{
          		header : '合同结束时间',
          		width : 120,
	          	renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d");
    				}
    			   return '';
    			},
    			dataIndex : 'end_date'
          	}, 
          	{
          		header : "合作方",
          		width : 120,
          		dataIndex : 'partner_company_name',
          	}, 
          	{
          		header : "合作方编码",
          		width : 120,
          		dataIndex : 'partner_company_code',
          	}, 
          	{
          		header : "支付价格",
          		width : 120,
          		dataIndex : 'pay_price',
          	}, 
          	{
          		header : "审核状态",
          		width : 120,
          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
          			var audit_status = cellmeta.json.audit_status;
          			if(audit_status == 10){
          				return '商务审核';
          			}else if(audit_status == 20){
          				return '财务审核';
          			}else if(audit_status == 30){
          				return '待发货';
          			}else if(audit_status == 40){
          				return '已完成';
          			}else{
          				return '已取消';
          			};
          			return value;
          		},
          		dataIndex : 'audit_status',
          	}, 
        	{
          		header : "备注",
          		width : 120,
          		dataIndex : 'remark',
          	}, 
          	{
          		header: "操作",
          		dataIndex:"detail",
          		width:180,
          		renderer:columnRender
          	}
	    		],
	defaults:{ 
		align:'center',
		height:80
		},
		
	}
			
			);
	//表——框架
//	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm:selectModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.TextField({
						id : "s_SN",
						width : 120,
						emptyText : 'SN',
						listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
					}),'-',
					new Ext.form.TextField({
						id : "s_orderNum",
						width : 120,
						emptyText : '订单号',
						listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
					}),'-',
					new Ext.form.TextField({
						id : "partner_company",
						width : 120,
						emptyText : '合作方',
						listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
					}),'-',
					new Ext.form.TextField({
						id : "tenant_company",
						width : 120,
						emptyText : '承租方',
						listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
					}),'-',
					new Ext.form.ComboBox({
						fieldLabel : '订单类型',
						id : 's_order_type',
						valueField : "id",
						displayField : "name",
						store : new Ext.data.SimpleStore({
							fields : [ 'id', 'name' ],
							data : [['1','租赁'],['2','续租']]
						}),
						width : 100,
						labelWidth : 80,
						lazyInit :true,
						editable : false,
						mode : "local",
						emptyText : "订单类型",
						triggerAction : "all",
					}),'-',
					new Ext.form.DateField({
						id : "starttime",
						format: 'Y-m-d',
						width : 120,
						emptyText : '开始时间',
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
					}),'-',
					new Ext.form.DateField({
						id : "endtime",
						format: 'Y-m-d',
						width : 120,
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
					}),'-',
					{
						text : '查询',
						id:'search_btn',
						iconCls :'silk-add',
						handler : function() {
							reloadData();
						}
					},'-',{
						text : '重置',
						id:'reset',
						iconCls :'silk-add',
						handler : function() {
							resetForm();
						}
					},'-',{
//						text : '按订单导出',
//						type : 'button',
//						iconCls :'exporticon',
//						id : 'order_export_button',
//						handler : function(item) {
//							var count=choiceTable_stat.getStore().getCount();
//							if(count<1){
//								Ext.Msg.alert('提示', '无数据');
//								return;
//							}
//							var param = choiceStore_stat.baseParams;
//							var url =  webPath + 'mgr/lease_selectLeaseOrderDC.action?';
//							for(name in param){
//								url = url+'&'+name+"="+encodeURIComponent(param[name]);
//							}
//							window.location.href =url;
//						}
//					},'-',{
						text : '导出',
						type : 'button',
						iconCls :'exporticon',
						id : 'ne_export_button',
						handler : function(item) {
							var count=choiceTable_stat.getStore().getCount();
							if(count<1){
								Ext.Msg.alert('提示', '无数据');
								return;
							}
							var param = choiceStore_stat.baseParams;
							var url =  webPath + 'mgr/lease_selectLeaseOrderDC.action?';
							for(name in param){
								url = url+'&'+name+"="+encodeURIComponent(param[name]);
							}
							window.location.href =url;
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
	
	//查询
      function reloadData(){
    		var sn_num = Ext.getCmp("s_SN").getValue();
    		var order_num = Ext.getCmp("s_orderNum").getValue();
    		var partner_company = Ext.getCmp("partner_company").getValue();
    		var tenant_company = Ext.getCmp("tenant_company").getValue();
    		var order_type = Ext.getCmp("s_order_type").getValue();
    		var start_date = Ext.getCmp("starttime").getValue();
    		var end_date = Ext.getCmp("endtime").getValue();
    		choiceStore_stat.baseParams={
    			'sn_num' : sn_num,
    			'order_num' : order_num,
    			'partner_company' : partner_company,
    			'tenant_company' : tenant_company,
    			'start_date' : start_date,
    			'order_type' : order_type,
    			'end_date' : end_date,
    			start:0,
    			limit:page_size
    		};
    		limitQuery('search_btn',choiceStore_stat);
    	}
      
	function resetForm(){
		Ext.getCmp("s_SN").setValue();
		Ext.getCmp("s_orderNum").setValue();
		Ext.getCmp("partner_company").setValue();
		Ext.getCmp("tenant_company").setValue();
		Ext.getCmp("s_order_type").setValue();
		Ext.getCmp("starttime").setValue();
		Ext.getCmp("endtime").setValue();
	}
	
	//审核通过
	function leaseOrder_to_examine(audit_status,favorable_price,order_type,tenant_company_id,order_id){
		Ext.getCmp("favorable_price_to").setValue(favorable_price);
		Ext.getCmp("order_type_to").setValue(order_type);
		Ext.getCmp("order_id_to").setValue(order_id);
		Ext.getCmp("tenant_company_id_to").setValue(tenant_company_id);
		Ext.getCmp("audit_status_to").setValue(audit_status);
		var myDate = new Date();
		Ext.getCmp("collection_time").setValue(myDate);
		leaseOrder_examine.show();
	}
	var aform_rule = new Ext.FormPanel({
		id : 'add-form',
		frame:true,
		width:450,
		height:200,
		border:false,
		items : [
			{
	            xtype:'hidden',
	            id : 'order_id_to',
	            name : 'order_id',
	        },
	        {
	        	xtype:'hidden',
	        	id : 'audit_status_to',
	        	name : 'audit_status',
	        },
	        {
	        	xtype:'hidden',
	        	id : 'favorable_price_to',
	        	name : 'favorable_price',
	        },
	        {
	        	xtype:'hidden',
	        	id : 'order_type_to',
	        	name : 'order_type',
	        },
	        {
	        	xtype:'hidden',
	        	id : 'tenant_company_id_to',
	        	name : 'tenant_company_id',
	        },
	        {
    			fieldLabel :'汇款编号',
    			xtype:"textfield",
    			name :'remittance_number',
    			id :'remittance_number',
    			anchor:"90%"
    		},
    		{
    			fieldLabel :'收款金额',
    			xtype:"textfield",
    			name :'collection_amount',
    			id :'collection_amount',
    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
    			emptyText:'0.00',
    			anchor:"90%",
    			listeners: {
    				change: function() {
    					var favorable_price = Ext.getCmp("favorable_price_to").getValue();
    					var collection = Ext.getCmp("collection_amount").getValue();
    					if (parseInt(favorable_price) < parseInt(collection)) {
    						Ext.Msg.alert('提示',"收款金额不能大于优惠价格！");
    						Ext.getCmp("collection_amount").setValue();
						}
    				}
    			},
    		},
    		{
    			xtype:"datefield",
                fieldLabel:"收款时间",
                id : "collection_time",
    			name:"collection_time",
    			format: 'Y-m-d',
                anchor:"90%"
    		},
	        {
	            xtype:'textarea',
	            fieldLabel : '备注',
	            id : 'ack_remark',
	            name : 'remark',
				allowEmpty:false,
				anchor:"90%"
	        }
		]
	});
	var leaseOrder_examine = new Ext.Window({
		title : '审核结果',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 220,
		width : 360,
		layout:'fit',
		autoShow : true,
		buttons : [ {
			text : '确定',
			id : 'rule_save',
			handler : function() {
	            if(aform_rule.form.isValid()){
	                aform_rule.form.submit({
	                    waitTitle:'提交中',
	                    waitMsg:"请稍后",
	                    method :'POST',
	                    url : webPath + 'mgr/lease_leaseOrderToexamineTrue.action',
	                    success :function(request,action){
	                        var msg = action.result.msg;
	                        Ext.Msg.alert("提示",msg);
	                        leaseOrder_examine.hide();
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
	            Ext.getCmp("remittance_number").setValue();
	         //   Ext.getCmp("depreciation_price").setValue();
	            Ext.getCmp("collection_amount").setValue();
	            Ext.getCmp("collection_time").setValue();
	            Ext.getCmp("ack_remark").setValue();
			}
		}, {
			text : '取消',
			handler : function() {
				Ext.getCmp("remittance_number").setValue();
	         //   Ext.getCmp("depreciation_price").setValue();
	            Ext.getCmp("collection_amount").setValue();
	            Ext.getCmp("collection_time").setValue();
	            Ext.getCmp("ack_remark").setValue();
	            leaseOrder_examine.hide();
			}
		} ]
	});
	leaseOrder_examine.add(aform_rule);
      
  	function submit_to_examine(audit_status,order_id){
		  Ext.Ajax.request({
          url: webPath + 'mgr/lease_leaseOrderToexamine.action',
          params: {
					'audit_status':audit_status,
					'order_id':order_id
          },
          success: function (request,action) {
              var json = Ext.util.JSON.decode(request.responseText);
              var msg = json.msg;
              Ext.Msg.alert('提示',msg);
              if(msg == "success"){
              	reloadData();
              }
          },
          failure: function () {
              Ext.Msg.show({
                  title: '错误提示',
                  msg: '修改时发生错误!',
                  buttons: Ext.Msg.OK,
                  icon: Ext.Msg.ERROR
              });
          }
      });
	}
  	
  	function leaseOrder_range(order_id){
  		lease_order_toexamine_win.init(order_id);
  		lease_order_toexamine_win.show();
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
			renderTo : 'lease_toexamine_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    reloadData();
});
function yestoday(){
    var today = new Date();
    today.setDate(today.getDate()-1);
    return Ext.util.Format.date(today,'Y-m-d')
}