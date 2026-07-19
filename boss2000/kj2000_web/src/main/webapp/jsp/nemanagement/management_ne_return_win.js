var win_width=600;
var win_height=500;
window.management_return_win = {
	_actionType:'',//add ,modify
	returnWindow_ne:null,
	init : function(ne_ids,ne_nos,name,cname,cid,action_type) {
		this._actionType = action_type;
		var return_from_panel = new Ext.Panel({
			id:'return_from_panel_id',
			columnWidth:.45,
            layout:'form',
            labelWidth:75,
            labelAlign:'left',
			bodyStyle : 'padding: 10px 0px 0',
			title:'From:',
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
				name:'ne_no_batch',
				anchor:'100%',
				allowBlank : false,
				readOnly : true,
				maxLength : 50,
			    style:'background:#E6E6E6'
			}),
			new Ext.form.TextField({
				fieldLabel : '设备ID',
				id : 'ne_id',
				name:'ne_id_batch',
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

		var return_to_panel = new Ext.Panel({
			id:'return_to_panel_id',
			columnWidth:.45,
            layout:'form',
            labelWidth:75,
//            baseCls: 'my-panel-no-border',
            labelAlign:'left',
			bodyStyle : 'padding: 15px 5px 0',
			title:'To:',
		    items:[
				new Ext.form.TextField({
				fieldLabel : '退回位置',
				id : 'company_name_r',
				name:'company_name',
				maxLength : 50,
				anchor:'100%',
				readOnly : true,
				style:'background:#E6E6E6'
			}),
			new Ext.form.TextField({
//				fieldLabel : '退回组织id',
				id : 'company_id_r',
				name:'company_id',
				maxLength : 50,
				anchor:'100%',
				readOnly : true,
				hidden:true,
			})
		]});
		
		var returnPanel = new Ext.Panel({
			id : 'ne_return_panel_id',
			 frame : true,
			 anchor:'100%',
			 
			 height: win_height-280,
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
                               return_from_panel,{
								columnWidth:.1,
								title:'',
									bodyStyle : 'padding: 5px 5px 0',
									border:true
							},return_to_panel
                        ]
					},new Ext.Panel({
						id:'return_reason_id',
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
					    		  fieldLabel : '退货原因',
					    		  id : 'reason',
					    		  height:40,
					    		  width : win_width-120,
					    		  } ]
					    }]
					})
			]

		});
		var return_ne_formPanel=new Ext.FormPanel({
            id:'return_ne_formPanel',
            baseCls: 'my-panel-no-border',
            anchor:'100%',
//            layout : 'fit',
            trackResetOnLoad:true,
            items:[
                   returnPanel
            ]
        });
		var return_tell = new Ext.Panel({
			border:false,
			frame : true,
			 baseCls: 'my-panel-no-border',
			autowidth: 'true',
			autoHeight:'true',
			 style:'font-size:13px',    
			bodyStyle: 'padding: 20px 15px 0;',//background:#E6E6E6
			html:'<h2><b><font color="red">说明:</font></b></h2>'+
			'<span><font color="red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;1、退货前需结清财务事项。</font></span></br>'+
			'<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;2、本操作支持将退货设备退至您自己名下。退货后套餐不会改变,但需重新激活才可再次投入使用</span></br>'+
			'<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;3、选择退货后，原客户"A"名下会移除设备"X"，但历史报告和历史收入还将保留在"A"名下。</span></br>'+
			'<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;4、设备"X"会转移到您名下，原套餐不变，但设备需要再次被激活后才可投入使用。之后产生的运营数据和原客户"A"无关。</span></br>'+
			'</br>'
		});
		//窗口
		returnWindow_ne = new Ext.Window({
			title : '退货',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : win_height,
//			 baseCls: 'my-panel-no-border',
			width : win_width,
			items:[return_ne_formPanel,return_tell],
			autoShow : true,
			buttons : [ {
				text : '确认',
				id : 'save_btn',
				handler : function() {
					var return_ne_id=Ext.getCmp("ne_id").getValue();
					if(cid==return_company_id){
						Ext.Msg.alert('提示',"只可操作下级设备向自身退货");
						return;
					}
					return_ne_formPanel.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						params : {
							'company_id':cid,
							'company_name':	Ext.getCmp("company_name").getValue(),
							'ne_id_batch' : return_ne_id,
							'ne_no_batch' : Ext.getCmp("ne_no").getValue(),
							'target_company_id': return_company_id,
							'oper_type': 1,
							'reason':Ext.getCmp("reason").getValue()
						},
						url : webPath+'mgr/device_reverseNeToCmp.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								returnWindow_ne.close();
								this. choiceStore_car.load();
							});
						},
						failure : function(form, action) {
							Ext.Msg.show({
								title : '错误提示',
								msg : '退货时发生错误!',
								buttons : Ext.Msg.OK,
								icon : Ext.Msg.ERROR
							});
						}
					});
				}

			},{
				text : '关闭',
				handler : function() {
					returnWindow_ne.close();
				}
			} ]
		});
		Ext.getCmp("company_name").setValue(cname);
		Ext.getCmp("ne_no").setValue(ne_nos);
		Ext.getCmp("ne_id").setValue(ne_ids);
		Ext.getCmp("device_name").setValue(name);

		var return_company_id='';
		var return_company_name='';
		function getReturnPosition(){
			Ext.Ajax.request({
		    	url :webPath+'mgr/device_getReturnPosition.action',
		    	success:function(request,options){
		    		var json = Ext.util.JSON.decode(request.responseText);
		    		return_company_id =json.returnPositionId;
		    		return_company_name = json.returnPositionName;
		    		console.log(return_company_id,return_company_name);
		    		Ext.getCmp("company_name_r").setValue(return_company_name);
		    		Ext.getCmp("company_id_r").setValue(return_company_id);
		    	}
		    });
		}
		getReturnPosition();
		
	},
	
	show : function() {
		returnWindow_ne.show();
	}
};

