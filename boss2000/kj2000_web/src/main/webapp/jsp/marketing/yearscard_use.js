window.yearcard_use = {
	yearcardUseK:null,
	init : function(yearcard_detail_id) {
		var cpd_store = new Ext.data.Store({
			proxy : new Ext.data.HttpProxy({
				method : 'POST',
				url : webPath + 'mgr/statMrg_findYearCardUseDetail.action'
			}),
			reader : new Ext.data.JsonReader(
				{
					root : 'data',
					totalProperty : 'totalCount'
				},  
				[{name:'yearcard_used_id'},{name:'passwd_val'},{name:'nick_name'},{name:'userTel'},{name:'age'},{name:'device_name'},
					{
						name : 'use_date'
					}, 
					{
						name : 'ne_no'
					},
					{
						name : 'company_name'
					},
					{
						name : 'inspect_code'
					}
				]
			)
		});
		var cpd_columnMode = new Ext.grid.ColumnModel([
			{
    			header : "ID",
    			width : 20,
    			hidden:true,
    			dataIndex : 'yearcard_used_id'
    		},{
    			header : "组织名称",
    			width : 150,
    			dataIndex : 'company_name'
    		},{
    			header : "使用设备SN",
    			width : 120,
    			dataIndex : 'ne_no'
    		},{
    			header : "设备别名",
    			width : 120,
    			dataIndex : 'device_name'
    		},{
    			header : "年卡密钥",
    			width : 120,
    			dataIndex : 'passwd_val'
    		},{
    			header : "用户昵称",
    			width : 120,
    			dataIndex : 'nick_name'
    		},{
    			header : "用户手机号",
    			width : 120,
    			dataIndex : 'userTel'
    		},
			{
    			header : "使用时间",
    			width : 150,
    			renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d H:i:s");
    				}
    				return '';
    			},
    			dataIndex : 'use_date'
    		},
			
    		{
    			header : "报告ID",
    			width : 250,
    			dataIndex : 'inspect_code'
    		}
    		
		]);
		var cpd_grid = new Ext.grid.GridPanel({
			cm : cpd_columnMode,
			viewConfig : {
				forceFit : false
			},
			store : cpd_store,
			tbar : [
				new Ext.form.TextField({
					 id : "ne_no_d",
					 width : 140,
					 emptyText : 'SN/别名',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),
				new Ext.form.TextField({
					id : "userTel_d",
					width : 140,
					emptyText : '用户手机号',
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
				}),new Ext.form.DateField({
					id : "starttime",
					format: 'Y-m-d H:i:s',
					width : 150,
					emptyText : '开始时间',
//					value: currentTime,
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
							var nps3 = new Date(nps2).format("Y-m-d H:i:s");
							Ext.getCmp("endtime").setValue(nps3);
						}
					}
				}
				}),
				new Ext.form.DateField({
					id : "endtime",
					format: 'Y-m-d H:i:s',
					width : 150,
					emptyText : '结束时间',
				/*	value: new Date(),*/
					listeners: {
					change: function() {
						var nps = Ext.getCmp("starttime").getValue();
						var nps1 = new Date(nps).getTime();
						var npse = Ext.getCmp("endtime").getValue();
						var npse1 = new Date(npse).getTime();
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = npse.setDate(npse.getDate() - 1);
							var nps3 = new Date(nps2).format("Y-m-d H:i:s");
							Ext.getCmp("starttime").setValue(nps3);
						}
					}
				}
				}),'-',{
					text : '查询',
					id:'searchbtn1',
					iconCls :'silk-add',
					handler : function() {
						voltage_nextPageType = 'search';
						reloadData();
					}
				},'-',{
					text : '重置',
					id:'detrest',
					iconCls :'silk-add',
					handler : function() {
						resetForm();
					}
				} ,'-',{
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
						var param = cpd_store.baseParams;
						var url =  webPath + 'mgr/statMrg_findYearCardUseDetailDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				},  '-'],
			bbar :new Ext.PagingToolbar({
				id :'ptb_cpd_d',
				pageSize : page_size,
				store :cpd_store,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {0} 条',
				emptyMsg :"没有记录"
			})
		});

		//窗口
		yearcardUseK = new Ext.Window({
			title : '年卡使用记录',
			closable : true,
			width : 795,
			modal : true,
			height : 450,
			closeAction : 'close',
			plain : true, 
			layout : "fit",
			buttons : [{
				text : '关闭',
				handler : function() {
					yearcardUseK.close();
				}
			}]
		});
		yearcardUseK.add(cpd_grid);
		function reloadData(){
			var stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s');
			var etime= Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s');
			var ne_no = Ext.getCmp("ne_no_d").getValue()==undefined?"":Ext.getCmp("ne_no_d").getValue();
			var userTel = Ext.getCmp("userTel_d").getValue()==undefined?"":Ext.getCmp("userTel_d").getValue();
			cpd_store.baseParams={
					'ne_no':ne_no,
					'userTel':userTel,
					'yearcard_detail_id':yearcard_detail_id,
					'startDate' : stime,
					'endDate' : etime,
					start:0,
					limit:page_size
			};
			limitQuery('searchbtn1',cpd_store,null);
	    };
		function resetForm(){
			Ext.getCmp("ne_no_d").setValue();
			Ext.getCmp("userTel_d").setValue();
			Ext.getCmp("starttime").setValue(currentTime);
			Ext.getCmp("endtime").setValue();
		}
	   reloadData();
	   
	},
	show : function() {
		yearcardUseK.show();
	}
};

