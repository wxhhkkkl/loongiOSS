window.pay_order_info_win = {
	_actionType:'',//add ,modify
	infoWindow_ne:null,
	init : function(recode,action_type) {
		this._actionType = action_type;
		
		var pay_order_info = new Ext.FormPanel({
			id : 'pay_order_info',
			labelWidth : 100, 
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			 autowidth: 'true',
			buttonAlign : 'left',
			defaultType : 'textfield',
			items : [{
				fieldLabel : '组织',
				id : 'company_name',
				name : 'company_name',
				readOnly : true,
				
//			    style:'background:#E6E6E6'
			},{
				fieldLabel : 'SN码',
				id : 'sn_num',
				name : 'sn_num',
				readOnly : true
				
//			    style:'background:#E6E6E6'
			},
			{
				fieldLabel : '组织ID',
				id : 'company_id',
				name : 'company_id',
				
				hideLabel:true,
				readOnly : true,
				hidden : true
			},{
				fieldLabel : '订单号',
				id : 'order_num',
				name : 'order_num',
				
				readOnly : true
			},new Ext.form.DateField({
				fieldLabel : '订单时间',
				id : "order_time",
				name:"order_time",
				editable : false,
				readOnly : true,
				format: 'Y-m-d H:i:s'
			}),new Ext.form.ComboBox({
				id:'a_pay_status',
				triggerAction : "all",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [["1","未支付"],["2","已支付"]]
				}),
				editable : false,
				hiddenName : 'pay_status',
				fieldLabel : '支付状态',
				anchor:'95%',
				displayField : "name",
				valueField : "id",
				mode : "local",
				value:0,//默认值
				emptyText : "",
				readOnly : true
			}),{
				fieldLabel : '本次充值天数',
				id : 'recharge_day',
				name : 'recharge_day',
				
				readOnly : true
			},{
				fieldLabel : '本次充值次数',
				id : 'recharge_count',
				name : 'recharge_count',
				
				readOnly : true
			},{
				fieldLabel : '支付流水号',
				id : 'pay_num',
				name : 'pay_num',
				
				readOnly : true
			},{
				fieldLabel : '支付金额',
				id : 'pay_price',
				name : 'pay_price',
				
				readOnly : true
			},{
				fieldLabel : '支付时间',
				id : 'pay_time',
				name : 'pay_time',
				readOnly : true
			},new Ext.form.ComboBox({
				id:'a_is_refund',
				triggerAction : "all",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [[0,"否"],[1,"是"]]
				}),
				editable : false,
				hiddenName : 'is_refund',
				fieldLabel : '是否退款',
				anchor:'95%',
				displayField : "name",
				valueField : "id",
				mode : "local",
				value:0,//默认值
				emptyText : "",
				readOnly : true
				
			}),{
				fieldLabel : '备注',
				id : 'remark',
				name : 'remark',
				
				readOnly : true
			}
			]

		});
		//窗口
		infoWindow_ne = new Ext.Window({
				title : '订单信息',
			closable : true,
			width : 450,
			modal : true,
			height : 460,
			closeAction : 'close',
			plain : true, 
			//layout: 'border',
			layout : "fit",
			buttons : [{
				text : '关闭',
				handler : function() {
					pay_order_info.form.reset();
					infoWindow_ne.close();
				}
			} ]
		});
		infoWindow_ne.add(pay_order_info);
		console.log(recode.data);
		pay_order_info.getForm().loadRecord(recode);
		
		var start_date = recode.json.order_time;
		var order_time = '';
		if(start_date){
			order_time = new Date(start_date.time).format("Y-m-d H:i:s");
			Ext.getCmp('order_time').setValue(order_time);
		}
		var end_date = recode.json.pay_time;
		if(end_date){
			Ext.getCmp('pay_time').setValue(new Date(end_date.time).format("Y-m-d H:i:s"));
		}
		
	},
	
	show : function() {
		infoWindow_ne.show();
	}
};

