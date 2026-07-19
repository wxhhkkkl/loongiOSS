var win_width_e=500;
var win_height_e=330;

window.erp_ack_win = {
	erp_ack_window:null,
	init : function(recode) {
		
		var isReturn = recode.data.reverseType===1;
		function getBtnVisiable(){
			if(isReturn){//待审核的退货单    && recode.data.ackStatus===0
				return false;
			}
			return true;
		};
		
		var checkNeNo= function(value){
			if(value){
				
			}else{
				return false;
			}
		};
		console.log('isReturn',isReturn);
		var btnTitle = "";
		if(isReturn){
			btnTitle="退货";
		}else{
			btnTitle="发货";
		}
		
		var erp_ack_formPanel = new Ext.FormPanel({
		  	id : 'erp_ack_panel_id',
		  	frame : true,
		  	formid : 'erpAckPanelId',
		  	trackResetOnLoad:true,
		  	height:'auto',
		  	width : 'auto',
		  	border:false,
		  	defaultType :'textfield',
		  	defaults : {
		  		anchor : '99%',
		  		width : 400
		  	},
		  	items : [
				{
					fieldLabel :'合作商',
					xtype:'textfield',
					id :'belongCompanyName',
					name :'belongCompanyName',
					readOnly  : true,
    			    style:'background:#E6E6E6'
				},{
					fieldLabel :'企业',
					xtype:'textfield',
					id :'companyName',
					name :'companyName',
					readOnly  : true,
    			    style:'background:#E6E6E6'
				},{
					fieldLabel :'门店',
					xtype:'textfield',
					id :'shopName',
					name :'shopName',
					readOnly  : true,
    			    style:'background:#E6E6E6'
				},{
					fieldLabel :'设备SN',
					xtype:'textfield',
					id :'snNum',
//					maxLength: 2, 
//					maxLengthText:"超过支持的最大设备数",
					readOnly  : !getBtnVisiable(),
//    			    style:'background:#E6E6E6',
//					hidden:getBtnVisiable(),
//					hideLabel:getBtnVisiable(),
					regex: /^.{0,200}$/,
					regexText : '建议不能超过20个设备',
					name :'snNum'
				},{
					fieldLabel :'物流单号',
					xtype:'textfield',
					id :'expressNo',
					name :'expressNo'
				},{
					fieldLabel :'物流公司',
					xtype:'textfield',
					id :'expressName',
					name :'expressName'
				},{
					fieldLabel :'收/退货联系人',
					xtype:'textfield',
					id :'manager',
					name :'manager'
				},{
					fieldLabel :'收/退货联系电话',
					xtype:'textfield',
					id :'managerPhone',
					name :'managerPhone'
				},new Ext.form.TextArea({
					fieldLabel :'收/退货地址',
					id :'address',
					autoScroll:true,
					height :40,
					name :'address'
				}),new Ext.form.TextArea({
					fieldLabel :'审核意见',
					id :'ackInfo',
					autoScroll:true,
					height :40,
					name :'ackInfo'
				}),{
					fieldLabel :'备注',
					xtype:'textfield',
					id :'remark',
					name :'remark'
				},
				{
					fieldLabel :'单ID',
					xtype:'textfield',
					id :'orderId',
					name :'orderId',
					readOnly  : true,
					hidden:true,
					hideLabel:true
				}
		  	]
		  });
		
		
		
		var reverseNe = function(oper_type,ne_id_batch,ne_no_batch){
			Ext.Ajax.request({
				url : webPath+'mgr/device_reverseNeToCmp.action',
				params : {
					'ack_order_no':recode.data.orderNo,
					'oper_type':oper_type,
					'ne_id_batch':ne_id_batch,
					'ne_no_batch':ne_no_batch
				},
				success : function(request,options) {
					var json = Ext.util.JSON.decode(request.responseText);
					console.log('json',json);
//					Ext.Msg.alert('提示', json.msg);	
				},
				failure : function() {
					Ext.Msg.show({
						title : '错误提示',
						msg : btnTitle+'时发生错误!',
						buttons : Ext.Msg.OK,
						icon : Ext.Msg.ERROR
					});
				}
			});
		};
		
		
		var ajaxSubmit = function(ackStatus,operType){
			// 表单验证通过
			if (!erp_ack_formPanel.form.isValid() ) {
				return;
			}
			var jd = erp_ack_formPanel.getForm().getValues();
			jd['ackStatus']=ackStatus;
			jd['ackUser']=_globleUserName;
            Ext.Ajax.request({
            	url : platformPath+'erp/erpAckOrder/ackOrder',
                cors:true,
                method:'post',
                jsonData: jd,//Ext.encode(data)
            
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
                			erp_ack_window.close();
                			if(isReturn){//退货
                				reverseNe(1,null,null);
                			}else{//发货
                				var snNums = Ext.getCmp("snNum");
                				if(snNums==null || snNums=="" ){
                					Ext.Msg.alert('警告', "请填写发货SN");
                					return;
                				}
                				reverseNe(2,null,snNums);
                				
                			}
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
                	choiceStore_stat.reload();
                },
                failure:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	var msg = "异常错误";
                	if(retJson && retJson.code==200){
                		msg = retJson.message;
                	}
                	Ext.Msg.alert('警告',msg);
                }
            });

		};
		
		
		
		
		//窗口
		erp_ack_window = new Ext.Window({
			title : btnTitle+'确认单审核:'+recode.data.orderNo,
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			autoHeight:true,
//			 baseCls: 'my-panel-no-border',
			width : win_width_e,
			autoShow : true,
			buttons : [ {
				text : '通过',
				id : 'ack_btn',
				handler : function(){
					ajaxSubmit(1,0);
				}

			},{
				text : '通过并'+btnTitle,
				id : 'ackAdnDo_btn',
				hidden:getBtnVisiable(),
				handler : function(){
					ajaxSubmit(1,1);
				}

			},{
				text : '退回',
				id : 'refuse_btn',
				handler : function(){ajaxSubmit(2);}

			},{
				text : '关闭',
				handler : function() {
					erp_ack_formPanel.form.reset();
					erp_ack_window.close();
				}
			} ,{
				text : '重置',
				handler : function() {
					Ext.getCmp("remark").setValue(_payment_type_a);
					Ext.getCmp("ackInfo").setValue('');
	    			Ext.getCmp('expressName').setValue(_orgNameL);
	    			Ext.getCmp('expressNo').setValue(_orgIdL);
				}
			}]
		});
		erp_ack_window.add(erp_ack_formPanel);
		erp_ack_formPanel.getForm().loadRecord(recode);
		if(recode.data.reverseType===1){
			
		}
	},
	
	show : function() {
		erp_ack_window.show();
	}
};
