
var win_width=600;
var win_height=300;
window.management_replace_win = {
	_actionType:'',//add ,modify
	replaceWindow_ne:null,
	init : function(recode,action_type) {
		this._actionType = action_type;
		
		var replace_from_panel = new Ext.Panel({
			id:'replace_from_panel_id',
			columnWidth:.45,
            layout:'form',
            labelWidth:75,
            labelAlign:'left',
			bodyStyle : 'padding: 10px 0px 0',
			title:'需换货设备:',
		    items:[
				new Ext.form.TextField({
				fieldLabel : '所属组织',
				id : 'company_name',
				maxLength : 50,
				anchor:'100%',
				readOnly : true,
				style:'background:#E6E6E6'
			}),new Ext.form.TextField({
				fieldLabel : 'SN码',
				id : 'ne_no',
				anchor:'100%',
				allowBlank : false,
				readOnly : true,
				maxLength : 50,
			    style:'background:#E6E6E6'
			}),
			new Ext.form.TextField({
				fieldLabel : '设备ID',
				id : 'ne_id',
				anchor:'100%',
				maxLength : 50,
				hideLabel:true,
				readOnly : true,
				hidden : true
			}),
			new Ext.form.TextField({
				fieldLabel : '别名',
				id : 'device_name',
				maxLength : 50,
				anchor:'100%',
				readOnly : true,
				style:'background:#E6E6E6'
		
			})
		]});

		var replace_to_panel = new Ext.Panel({
			id:'replace_to_panel_id',
			columnWidth:.45,
            layout:'form',
            labelWidth:75,
            labelAlign:'left',
			bodyStyle : 'padding: 5px 5px 0',
			title:'换货设备:',
		    items:[
				new Ext.form.TextField({
				fieldLabel : '所属组织',
				id : 'company_name_r',
				maxLength : 50,
				anchor:'100%',
				readOnly : true,
				style:'background:#E6E6E6'
			}),{
				layout : 'column',
				border:false,
				anchor:'100%',
				items : [new Ext.Panel({
					columnWidth:.91,
					anchor:'100%',
		            layout:'form',
		            labelAlign:'left',
				    items:[
				           new Ext.form.TextField({
					fieldLabel : 'SN码',
                    id : 'ne_no_r',
                    emptyText:'完整SN码',
                    allowBlank : false,
                    enableKeyEvents: true
				    })]
				}),
				{
					id:'select_sn_btn',
					xtype: 'button',
					tooltip: '搜索',
					anchor:'100%',
					columnWidth:.09,
					icon :  webPath + 'img/icon/search_icon.jpg',
					handler : function() {
						var ne_no_r =  Ext.getCmp("ne_no_r").getValue();
        				if(!ne_no_r){
        					return;
        				}
        				Ext.Ajax.request({
							url : webPath+'mgr/device_findNeByNeNo.action',
							params : {'ne_no' : ne_no_r},
							success : function(response, options) {
								var jsonNe = Ext.util.JSON.decode(response.responseText);
					            if(jsonNe){
					            	Ext.getCmp("company_name_r").setValue(jsonNe.company_name);
					            	Ext.getCmp("ne_id_r").setValue(jsonNe.ne_id);
					            	Ext.getCmp("device_name_r").setValue(jsonNe.device_name);
					            }else{
					            	Ext.Msg.alert("提示",'SN码错误，设备不存在');
					            	Ext.getCmp("company_name_r").setValue();
					            	Ext.getCmp("ne_id_r").setValue();
					            	Ext.getCmp("device_name_r").setValue();
					            }
					            
					        },
							failure : function() {
								Ext.Msg.alert("提示",'未找到该设备');
							}
						});
					}
				}
				]
			},
			new Ext.form.TextField({
				fieldLabel : '设备ID',
				id : 'ne_id_r',
				anchor:'100%',
				maxLength : 50,
				hideLabel:true,
				hidden : true
			}),
			new Ext.form.TextField({
				fieldLabel : '别名',
				id : 'device_name_r',
				maxLength : 50,
				readOnly : true,
				anchor:'100%',
				style:'background:#E6E6E6'
		
			})
		]});
		
		var replacePanel = new Ext.Panel({
			id : 'ne_replace_panel_id',
			 border:false,
			 frame : true,
			 anchor:'100%',
			 height: win_height-70,
			 defaults : {
				 layout:'column'
			 },
			 items : [
					{
						defaults : {
			                layout:'form',
			                labelWidth:75,
			                labelAlign:'left',
						 },
                        items:[//左右
                               replace_from_panel,{
								columnWidth:.1,
								title:'',
									bodyStyle : 'padding: 5px 5px 0',
									border:true
							},replace_to_panel
                        ]
					},new Ext.Panel({
						id:'replace_reason_id',
			            layout:'form',
			            labelWidth:75,
			            anchor:'100%',
			            bodyStyle : 'padding: 20px 0px 0',
			            labelAlign:'left',
					    items:[{
					    	  layout: 'form',  
					    	  colspan: 2,  
					    	  anchor:'95%' ,
					    	  items: [{
					    		  xtype : 'textarea',
					    		  fieldLabel : '换货原因',
					    		  id : 'reason',
					    		  height:60,
					    		  width : win_width-120,
					    		  } ]
					    }]
					})
			]

		});
		var replace_ne_formPanel=new Ext.FormPanel({
            id:'replace_ne_formPanel',
            anchor:'100%',
            layout : 'fit',
            trackResetOnLoad:true,
            items:[
                   replacePanel
            ]
        });
		//窗口
		replaceWindow_ne = new Ext.Window({
			title : '换货',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : win_height,
			width : win_width,
			items:[replace_ne_formPanel],
			autoShow : true,
			buttons : [ {
				text : '确认',
				id : 'save_btn',
				handler : function() {
					var replace_ne_id=Ext.getCmp("ne_id").getValue();
					var replaced_ne_id=Ext.getCmp("ne_id_r").getValue();
					var ne_no_r =  Ext.getCmp("ne_no_r").getValue();
    				if(!ne_no_r){
    					Ext.Msg.alert("提示",'设备SN码必填');
    					return;
    				};
    				if(replace_ne_id==replaced_ne_id){
    					Ext.Msg.alert("提示",'设备SN码不能相同');
    					return;
    				}
					if(!replaced_ne_id){
						Ext.Ajax.request({
							async: false,
							url : webPath+'mgr/device_findNeByNeNo.action',
							params : {'ne_no' : ne_no_r},
							success : function(response, options) {
								var jsonNe = Ext.util.JSON.decode(response.responseText);
					            if(jsonNe){
					            	Ext.getCmp("company_name_r").setValue(jsonNe.company_name);
					            	Ext.getCmp("ne_id_r").setValue(jsonNe.ne_id);
					            	replaced_ne_id=jsonNe.ne_id;
					            	Ext.getCmp("device_name_r").setValue(jsonNe.device_name);
					            }else{
					            	Ext.Msg.alert("提示",'SN码错误，设备不存在');
					            	Ext.getCmp("company_name_r").setValue();
					            	Ext.getCmp("ne_id_r").setValue();
					            	Ext.getCmp("device_name_r").setValue();
					            	return;
					            }
					            
					        },
							failure : function() {
								Ext.Msg.alert("提示",'SN码错误，设备不存在');
								return;
							}
						});
					};
					
					replace_ne_formPanel.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						params : {
							'replace_ne_id' : replace_ne_id,
							'replaced_ne_id' : replaced_ne_id,
							'reason':Ext.getCmp("reason").getValue()
						},
						url : webPath+'mgr/device_replaceNe.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								replaceWindow_ne.close();
								replace_ne_formPanel.form.reset();
								this. choiceStore_car.load();
							});
						},
						failure : function(form, action) {
							Ext.Msg.show({
								title : '错误提示',
								msg : '退换货时发生错误!',
								buttons : Ext.Msg.OK,
								icon : Ext.Msg.ERROR
							});
						}
					});
				}

			},{
				text : '关闭',
				handler : function() {
					replace_ne_formPanel.form.reset();
					replaceWindow_ne.close();
				}
			} ]
		});
		replace_ne_formPanel.getForm().loadRecord(recode);
	},
	
	show : function() {
		replaceWindow_ne.show();
	}
};

