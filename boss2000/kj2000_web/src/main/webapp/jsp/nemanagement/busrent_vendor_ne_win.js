var win_width_e=400;
var win_height_e=330;

window.busrent_vendor_ne_win = {
	_actionType:'',//add ,modify
	returnWindow_ne:null,
	init : function(recode,action_type) {
		this._actionType = action_type;
		
		
		var return_from_panel = new Ext.FormPanel({
			id:'return_from_panel_id',
            layout:'form',
            border:false,
            frame : true,
            defaults : {
				 bodyStyle:'padding-top:5px;',
				    layout:'column'
			 },
            labelAlign:'left',
			bodyStyle : 'padding: 5px 5px 5px',
		    items:[
				new Ext.form.DateField({
					fieldLabel : '截至日期',
					width: 190,
					id : "expiry_date_m",
					name:"expiry_date",
					format: 'Y-m-d H:i:s',
//					value: currentTime,
					listeners: {
						select: function(field ,newDate ) {
							var nps1 = new Date().getTime();
							var npse1 = newDate.getTime();
							if(npse1 <= nps1) {//比当前时间小
								Ext.getCmp("rent_status_m").setValue(1);
							}else{
								Ext.getCmp("rent_status_m").setValue(2);
							}
						}
					}
				}),new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getRentStatusData()
					}),
					editable : false,
					labelWidth : 190,
					id:"rent_status_m",
					hiddenName:"rent_status",
					fieldLabel : '租赁状态',
					width : 190,
					displayField : "name",
					readOnly : true,
    				style:'background:#E6E6E6',
					valueField : "id",
					mode : "local",
//					value:1,//默认值
					emptyText : "租赁状态"
				})
		]});
		
		//窗口
		returnWindow_ne = new Ext.Window({
			title : '设备截止期',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			autoHeight:true,
//			 baseCls: 'my-panel-no-border',
			width : win_width_e,
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'save_btn',
				handler : function() {
					// 表单验证通过
					if (!return_from_panel.form.isValid() ) {
						return;
					}
					if(!return_from_panel.form.isDirty()){
						Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
						return;
					}
					
					var neIdArr = [];
					for(var i=0;i<recode.length;i++){
						var ne_id = recode[i].data.ne_id;
						neIdArr.push(ne_id);
					}
					console.log(neIdArr);
					return_from_panel.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						params : {
							'neIds' :neIdArr.join(","),
						},
						url : webPath+'mgr/device_updateNeRentInfo.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								returnWindow_ne.close();
								return_from_panel.form.reset();
								this. choiceStore_car.reload();
							});
						},
						failure : function(form, action) {
							Ext.Msg.alert('提示', action.result.msg);
						}
					});
				}

			},{
				text : '关闭',
				handler : function() {
					return_from_panel.form.reset();
					returnWindow_ne.close();
				}
			} ]
		});
		returnWindow_ne.add(return_from_panel);
		return_from_panel.getForm().loadRecord(recode[0]);
		var exporeDate = recode[0].data.expiry_date;
		if(exporeDate!=null && exporeDate!=''){
			Ext.getCmp("expiry_date_m").setValue(new Date(exporeDate.time).format("Y-m-d H:i:s"));
		}
		
		
		
	},
	
	show : function() {
		returnWindow_ne.show();
	}
};
