window.command_pay_detail_win = {
	commandPayDetailWin:null,
	init : function(batch_no,passwd) {
		var cpd_store = new Ext.data.Store({
			proxy : new Ext.data.HttpProxy({
				method : 'POST',
				url : webPath + 'mgr/insureCommandPay_findCommandPayDetail.action'
			}),
			reader : new Ext.data.JsonReader({
				root : 'data',
				totalProperty : 'totalCount'
			},  [ 
			{
				name : 'batch_no'
			},{
				name : 'use_status'
			}, {
				name : 'passwd_val'
			}, {
				name : 'customer_id'
			}, {
				name : 'nick_name'
			}, {
				name : 'userTel'
			}, {
				name : 'passwd_id'
			}, {
				name : 'ne_id'
			}, {
				name : 'ne_no'
			}, {
				name : 'use_date'
			}, {
				name : 'target_type'
			}, {
				name : 'company_name'
			}, {
				name : 'ne_no'
			}, {
				name : 'card_number'
			}])
		});
		
		//使用记录
		var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
				return'<a href="javascript:void(0)" onclick="showQRcode(\'' 
				+ record.data.passwd_val + '\')">查看二维码</a>';
		};
		
		var cpd_columnMode = new Ext.grid.ColumnModel([
			 new Ext.grid.PageRowNumberer({
			    header:'序号',
			    width : 35
			 }),
			 {
				 header : "检测码批次id",
				 width : 100,
				 hidden:true,
				 dataIndex : 'passwd_id',
			 },
			 {
				 header : "批次号",
				 width : 120,
				 hidden:true,
				 dataIndex : 'batch_no',
			 }, 
			 {
					header : "账号",
					width : 120,
					dataIndex : 'card_number',
			 },
			 {
					header : "密码",
					width : 120,
					dataIndex : 'passwd_val',
			 },
			 {
				 header : "检测码状态",
				 width : 65,
				 renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
						var use_status = cellmeta.json.use_status;
						if(use_status == 1){
							return '已用';
						}else{
							return '未用';
						};
					},
			 }, 
			 {
				 header : "使用状态",
				 width : 65,
				 renderer:function(value){
	    				if(value==0){
	    					return '未用';
	    				}else if(value==1){
	    					return '已用';
	    				}
	    				return value;
	    			},
    			hidden:true,
    			dataIndex : 'use_status',
			}, 
			{
				header : "用户id",
				width : 85,
				hidden:true,
				dataIndex : 'customer_id',
			}, 
			{
				header : "使用人名称",
				width : 100,
				dataIndex : 'nick_name',
			}, 
			{
				header : "使用人手机号",
				width : 100,
				dataIndex : 'userTel',
			}, 
			{
				header : "设备id",
				width : 80,
				hidden:true,
				dataIndex : 'ne_id',
			},
			{
				header : "使用设备",
				width : 80,
				dataIndex : 'ne_no',
			},
			{
				header : "使用时间",
				width : 135,
				renderer: function(val) {
					if(val){
						 return new Date(val.time).format("Y-m-d H:i:s");
					}
				   return '';
				},
				dataIndex : 'use_date'
			},
			{
    			header: "二维码",
    			dataIndex:"detail",
    			width:150,
    			renderer:columnRender
    		},
		]);
		var cpd_grid = new Ext.grid.GridPanel({
			cm : cpd_columnMode,
			viewConfig : {
				forceFit : false
			},
			store : cpd_store,
			tbar : [
				new Ext.form.TextField({
					 id : "card_number_s",
					 width : 140,
					 emptyText : '账号',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',new Ext.form.TextField({
				 id : "password_s",
				 width : 140,
				 emptyText : '密码',
				 listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
			}),'-',
			new Ext.form.ComboBox({
				fieldLabel : '状态',
				id : 'detail_status_s',
				displayField : "name",
				valueField : "id",
				triggerAction : "all",
				store : new Ext.data.SimpleStore({
					fields : [ 'id', 'name' ],
					data : [['2','未用'],['1','已用']]
				}),
				editable : false,
				labelWidth : 80,
				width : 80,
				mode : "local",
				emptyText : "检测码状态"
			}),'-',
			new Ext.form.TextField({
				 id : "user_mobile_s",
				 width : 80,
				 emptyText : '使用人手机号',
				 listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
			}), '-',
			new Ext.form.TextField({
				 id : "robot_code_s",
				 width : 80,
				 hidden:true,
				 emptyText : 'SN码',
				 listeners : {
					'blur' : function(field){
						field.setValue(field.getValue().trim());
					}
				},
			}),
			{
				text : '查询',
				iconCls :'silk-add',
				handler : function() {
					voltage_nextPageType = 'search';
					reloadData();
				}
			},'-',{
				text : '重置',
				iconCls :'silk-add',
				handler : function() {
					resetForm();
				}
			},'-',{
				text : '导出',
				id : 'command_export_detail',
				type : 'button',
				iconCls :'exporticon',
				handler : function(item) {
					var count=cpd_grid.getStore().getCount();
					if(count<1){
						Ext.Msg.alert('提示', '无数据');
						return;
					}
					var param = cpd_store.baseParams;
					var url =  webPath + 'mgr/insureCommandPay_findDetailCommendDetailByDayDC.action?';
					for(name in param){
						url = url+'&'+name+"="+encodeURIComponent(param[name]);
					};
					window.location.href =url;
					
				}
			}],
			bbar :new Ext.PagingToolbar({
				id :'ptb_cpd',
				pageSize : page_size,
				store :cpd_store,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
		});
			
		if(passwd.trim() != ""){
			Ext.getCmp("password_s").setValue(passwd);
		};
		
		function resetForm(){
			Ext.getCmp("card_number_s").setValue();
			Ext.getCmp("password_s").setValue();
			Ext.getCmp("detail_status_s").setValue();
			Ext.getCmp("user_mobile_s").setValue();
			Ext.getCmp("robot_code_s").setValue();
		}
			
		//窗口
		commandPayDetailWin = new Ext.Window({
			title : '检测码支付详情（批次号：'+batch_no+'）',
			closable : true,
			width : 635,
			modal : true,
			height : 400,
			closeAction : 'close',
			plain : true, 
			layout : "fit",
			buttons : [ {
				text : '关闭',
				handler : function() {
					commandPayDetailWin.close();
				}
			} ]
		});
		commandPayDetailWin.add(cpd_grid);
		
		function reloadData(){
			var use_status='';
			var status = Ext.getCmp("detail_status_s").getValue();
			if(status == 3){
				use_status = '';
			}else if(status == 2){
				use_status = 0;
			}else if(status == 1){
				use_status = 1;
			}else{
				use_status = '';
			};
			var card_number = '';
			var passwd_val = '';
			var mobile = '';
			var ne_no = '';
			
			if(Ext.getCmp("card_number_s").getValue() != null && Ext.getCmp("card_number_s").getValue() != undefined){
				card_number = Ext.getCmp("card_number_s").getValue();
			};
			if(Ext.getCmp("password_s").getValue() != null && Ext.getCmp("password_s").getValue() != undefined){
				passwd_val = Ext.getCmp("password_s").getValue();
			};
			if(Ext.getCmp("user_mobile_s").getValue() != null && Ext.getCmp("user_mobile_s").getValue() != undefined){
				mobile = Ext.getCmp("user_mobile_s").getValue();
			};
			if(Ext.getCmp("robot_code_s").getValue() != null && Ext.getCmp("robot_code_s").getValue()!= undefined){
				ne_no = Ext.getCmp("robot_code_s").getValue();
			};
			
			cpd_store.baseParams={
					batch_no : batch_no,
					card_number :card_number,
					passwd_val :passwd_val,
					userTel : mobile,
					ne_no : ne_no,
					use_status : use_status,
				
				start : 0,
				limit : page_size
			 };
			cpd_store.load({});
		};
		reloadData();
	},
	show : function() {
		commandPayDetailWin.show();
	}
};

var showQRcode = function(QRcode){
	if(QRcode!=null&&QRcode!=''){
        window.open(webPath +"jsp/promotion_spread/code.jsp?text="+QRcode);
	}else{
		Ext.Msg.alert("提示","检测码为空");
	}
}

