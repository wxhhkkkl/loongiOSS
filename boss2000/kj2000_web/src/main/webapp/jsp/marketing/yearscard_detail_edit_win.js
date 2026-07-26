var file_btn='';
window.modify_yearscard_detail_win = {
	_recode:null,
	modiDetailWindow:null,
	init : function(recode) {
		this._recode = recode;
		var modidetailform = new Ext.FormPanel({
			id :'modi_det_form',
			formid :'modidetailform',
			frame :true,
			width :'auto',
			height :'auto',
			method :'POST',
			bodyStyle :'padding: 5px 5px 0',
			labelWidth :100,
			labelAlign :'left',
			buttonAlign :'left',
			defaultType :'textfield',
			defaults : {
				anchor :'0',
				width :90
			},
			items : [
				{
					fieldLabel :'可用',
					id :'md_enable_status',
					name :'enable_status',
					hidden:true,
					hideLabel:true
				},
				{
					fieldLabel :'待修改yearcard_detail_id（隐藏）',
					id :'md_yearcard_detail_id',
					name :'yearcard_detail_id',
					hidden:true,
					hideLabel:true
				},
//				
//				new Ext.form.DateField({
//					fieldLabel : '有效期',
//					id : "m_starttime",
//					name:"start_time",
//					format: 'Y-m-d H:i:s',
//					width : 115,
//					editable : false,
//					listeners: {
//						change: function() {
//							var nps = Ext.getCmp("m_starttime").getValue();
//							var nps1 = new Date(nps).getTime();
//							var npse = Ext.getCmp("m_endtime").getValue();
//							var npse1 = new Date(npse).getTime();
//							
//							if(npse1 <= nps1) {
//								Ext.Msg.alert("提示", "结束时间必须大于开始时间");
//								var nps2 = nps.setDate(nps.getDate() + 1);
//								var nps3 = new Date(nps2).format("Y-m-d H:i:s");
//								Ext.getCmp("m_endtime").setValue(nps3);
//							}
//						}
//					}
//				}),
//				new Ext.form.DateField({
//					id : "m_endtime",
//					name:"end_time",
//					format: 'Y-m-d H:i:s',
//					width : 115,
//					editable : false,
//					listeners: {
//						change: function() {
//							var nps = Ext.getCmp("m_starttime").getValue();
//							var nps1 = new Date(nps).getTime();
//							var npse = Ext.getCmp("m_endtime").getValue();
//							var npse1 = new Date(npse).getTime();
//							if(npse1 <= nps1) {
//								Ext.Msg.alert("提示", "结束时间必须大于开始时间");
//								var nps2 = npse.setDate(npse.getDate() - 1);
//								var nps3 = new Date(nps2).format("Y-m-d H:i:s");
//								Ext.getCmp("m_starttime").setValue(nps3);
//							}
//						}
//					}
//				}),
				new Ext.form.TextArea( {
					height :60,
					fieldLabel :"备注",
					id :'md_remark',
					name :"remark",
					emptyText:"可备注卡归属等信息",
					labelSeparator :":",
					regex: /^.{0,100}$/,
					regexText : '不能超过100个字符',
				})
			]
		});
		//弹窗——修改
		modiDetailWindow = new Ext.Window( {
			title :'年卡修改',
			width : 400,
			height : 270,
			modal : true,
			autoShow : true,
			autoScroll : true,
			closeAction : 'close',
			buttons : [ 
				{
					text :'保存',
					handler : function() {
						// 表单验证通过
						if (modidetailform.form.isValid()) {
							// 提交form
							modidetailform.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								url : webPath + 'mgr/statMrg_updateYearCardDetail.action',
								success : function(form, action) {
									var flag = action.result.msg;
									Ext.Msg.alert('提示', flag, function() {
										modiDetailWindow.close();
										modidetailform.form.reset();
									});
								},
								failure : function(form, action) {
									var flag = action.result.msg;
									modiDetailWindow.close();
									modidetailform.form.reset();
									Ext.Msg.alert('提示', flag);
								}
							});
						}
					}
				}, 
				{
					text :'取消',
					handler : function() {
						modidetailform.form.reset();
						modiDetailWindow.close();
					}
				}
			]
		});
		modiDetailWindow.add(modidetailform);
		console.log(recode);
		modidetailform.getForm().loadRecord(recode);
		
//		var start_date = recode.json.start_date;
//		var validity_time = '';
//		if(start_date){
//			validity_time = new Date(start_date.time).format("Y-m-d H:i:s");
//			Ext.getCmp('m_start_date').setValue(validity_time);
//		}
//		var end_date = recode.json.end_date;
//		if(end_date){
//			Ext.getCmp('m_end_date').setValue(new Date(end_date.time).format("Y-m-d H:i:s"));
//		}
		
		
	},
	
	show : function() {
		modiDetailWindow.show();
		
	}
};

