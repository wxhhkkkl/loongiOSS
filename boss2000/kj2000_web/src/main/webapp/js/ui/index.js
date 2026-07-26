Ext.onReady(function(){
	userLogin.init();
	Ext.getCmp('loginname').focus(true, 500);
});

//换验证码图片
function reloadimage(obj) {
    obj.src="jsp/randImage.jsp?"+Math.random();	
}

userLogin = function(){
	var thisClass = this;
	var ajax_click_A = 0;
	var addPanel = false;
	
	return {
		init:function(){
			thisClass = this;
			Ext.QuickTips.init();
			addPanel = new Ext.Window({
				title:"管理员登录",
				renderTo:Ext.getBody(),
				frame:true,
				plain:true,
				resizable:false,
				buttonAlign:"right",
				closeAction:"hide",
				maximizable:true,
				closable:true,
				bodyStyle:"padding:4px;",
				width:330,
				height:205,
				layout:"form",
				lableWidth:45,
				defaults:{xtype:"textfield",width:180},
				items:thisClass.addFormPanel()
			});
			addPanel.show();
			
		},
		/**
		* 增加数据，显示面板
		*/
		addFormPanel:function(){
			var panel = new Ext.FormPanel({
				autoWidth:true,
				height:160,
				bodyStyle:"padding:20px;",
				frame:true,
				labelWidth:75,
				hideLabel:true,
				keys: [{
					key: 13,       //即为回车
					fn: submitfn   //触发的函数
				}],
				defaultType:"textfield",
				items:[
					{
						fieldLabel:"用户名",
						id: 'loginname',
						name:"username",
						allowBlank:false,
						blankText:"用户名不能为空",
						value:'admin',
						labelSeparator:":",
						msgTarget: 'side'
					},
					{
						fieldLabel:"密码",
						id:'loginpw',
						name:"password",
						inputType: 'password',
						value : 'admin123',
						allowBlank:false,
						blankText:"密码不能为空",
						labelSeparator:":",
						msgTarget: 'side'
					},
					{
				
						xtype :'compositefield',
						hideLabel :true,
						items:[ 
						{
							xtype :'displayfield',
							value :'验证码:',
							width :75
						},
						{
							name :'captcha',
							xtype :'textfield',
							width :70,
			    			maxLength:4,
							allowBlank :false,
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
							blankText:"请输入右边验证码"
						},
						{
							xtype:'',
							html:'<img src="jsp/randImage.jsp" title="看不清？点击换一张" onclick="reloadimage(this)" />',
							width:60
						}
					  ]
					}
				],
				buttons:
				[
				{
					text:'登录',
					handler: submitfn
				},
				{
					text:'清空',
					handler:function(){panel.form.reset();}
				}
				]
			});
			
			function submitfn(){
				
				if(!panel.form.isValid()){Ext.MessageBox.alert("提示", "请输入正确数据。");ajax_click_A = 0;return false;}
				
				//this.setDisabled(true);	// 当前按钮功能失效
				panel.getForm().submit({
					clientValidation: true,
					waitMsg: '正在登录,请稍后...',
					waitTitle: '提示信息',
					url:webPath+'plat/platlogin!login1.action',
					method:'POST',
					params:'',
					success:function(form,action) {
						ajax_click_A = 0;
						addPanel.close();
						Ext.MessageBox.alert('提示',"登录成功!");
						window.location.href="jsp/mainlayout_new.jsp";
					},
					failure:function(form,action){
						ajax_click_A = 0;
						Ext.MessageBox.alert('提示',action.result.msg);
					}
				});
				//this.setDisabled(false);	// 当前按钮功能生效
			};
			return panel;
		},
		tmp:function(){}
	}
}();