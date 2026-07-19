window.command_pay_ne_win = {
	commandPayNeWin:null,
	init : function(passwd_id) {
		var cpd_store = new Ext.data.Store({
				proxy : new Ext.data.HttpProxy({
					method : 'POST',
					url : webPath + 'mgr/insureCommandPay_findCommandPayNeRelation.action'
				}),
				reader : new Ext.data.JsonReader({
					root : 'data',
					totalProperty : 'totalCount'
				},  [
				{
					name : 'ne_no'
				}, 
				{
					name : 'target_type'
				}, 
				{
					name : 'device_name'
				}, {
					name : 'company_name'
				}, {
					name : 'necompany_name'
				}
				])
			});
//			Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
//				renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
//					if(store.lastOptions.params!=null){
//						var pageindex=store.lastOptions.params.start;  
//						return pageindex + rowIndex + 1;  
//					} else {  
//						 return rowIndex + 1;  
//					}  
//				}
//			});
			var cpd_columnMode = new Ext.grid.ColumnModel([
//			selectModelForChoice_stat,
					 new Ext.grid.PageRowNumberer({
					    header:'序号',
					    width : 35
					 }),
					 {
		    			header : "适用范围类型",
		    			width : 120,
		    			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
		    				var target_type = cellmeta.json.target_type;
		    				if(target_type == 1){
		    					return '组织';
		    				}else{
		    					return '设备';
		    				};
		    			},
		    			dataIndex : 'target_type',
		    		},
		    		{
		    			header : "组织",
		    			width : 250,
		    			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
		    				var show = '';
		    				var ne_no = cellmeta.json.ne_no;
		    				if(ne_no == null){
		    					show = cellmeta.json.company_name;
		    				}else{
		    					show = cellmeta.json.necompany_name;
		    				}
		    				return show;
		    			},
		    		},
					{
		    			header : "设备SN",
		    			width : 120,
		    			dataIndex : 'ne_no',
		    		},{
		    			header : "设备别名",
		    			width : 120,
		    			dataIndex : 'device_name',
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
							 id : "ne_no_s",
							 width : 100,
							 emptyText : 'SN码',
							 listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							 id : "device_name_s",
							 width : 120,
							 emptyText : '别名',
							 listeners : {
									'blur' : function(field){
										field.setValue(field.getValue().trim());
									}
							},
						}),{
							text : '查询',
							id:'searchbtn1',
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
							id : 'command_export_relation',
							type : 'button',
							iconCls :'exporticon',
							handler : function(item) {
								var count=cpd_grid.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								
								
								var param = cpd_store.baseParams;
								param.passwd_id = passwd_id;
								var url =  webPath + 'mgr/insureCommandPay_findNeRelationCommendDetailByDayDC.action?';
								
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								
								
								
								
								
								
//								batch_no :batch_no;
//								var ne_no_s =  Ext.getCmp("ne_no_s").getValue();
//								var device_name_s =Ext.getCmp('device_name_s').getValue();
//								window.location.href =  webPath + 'mgr/insureCommandPay_findNeRelationCommendDetailByDayDC.action?'
//								 + '&batch_no=' + batch_no
//								 + '&ne_no=' + ne_no_s
//								 + '&device_name=' + device_name_s;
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

			function resetForm(){
				Ext.getCmp("ne_no_s").setValue();
				Ext.getCmp("device_name_s").setValue();
			}
		
		//窗口
		commandPayNeWin = new Ext.Window({
			title : '关联设备列表',
			width : 653,
			height : 400,
			modal : true,
			plain : true, 
			closable : true,
			//layout: 'border',
			layout : "fit",
			closeAction : 'close',
			buttons : [ {
				text : '关闭',
				handler : function() {
					commandPayNeWin.close();
				}
			} ]
		});
		commandPayNeWin.add(cpd_grid);
		function reloadData(){
			var ne_no ='';
			var device_name ='';
			if(Ext.getCmp("ne_no_s").getValue() != null && Ext.getCmp("ne_no_s").getValue() != undefined){
				ne_no = Ext.getCmp("ne_no_s").getValue();
			};
			if(Ext.getCmp("device_name_s").getValue() != null && Ext.getCmp("device_name_s").getValue() != undefined){
				device_name = Ext.getCmp("device_name_s").getValue();
			};

			cpd_store.baseParams={
					passwd_id:passwd_id,
					ne_no:ne_no,
					device_name:device_name,
					start:0,
					limit:page_size
			 };
//			cpd_store.load({});
			limitQuery('searchbtn1',cpd_store);
	    };
	   reloadData();
		
	},
	show : function() {
		commandPayNeWin.show();
	}
};

