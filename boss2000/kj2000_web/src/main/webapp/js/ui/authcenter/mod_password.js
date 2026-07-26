
Ext.onReady(function(){
        var items = [];
    
        Ext.QuickTips.init();
    
        
        // Tabs
        //=============================================================
        
        var msg = function(title, msg){
                Ext.Msg.show({
                        title: title,
                        msg: msg,
                        minWidth: 200,
                        modal: true,
                        icon: Ext.Msg.INFO,
                        buttons: Ext.Msg.OK
                });
        };
    
//        var fibasic = new Ext.ux.form.FileUploadField({
//                width: 400
//        });

        
        Ext.apply(Ext.form.VTypes, {
        	password : function(val, field) {
        		if (field.initialPassField) {
        			var pwd = Ext.getCmp(field.initialPassField);
        			return (val == pwd.getValue());
        		}
        		return true;
        	},
        	passwordText :"两次密码不一致，请确认"
        });
        
        
        //用户基本信息
        var fp_import_movieinfo=null;
        fp_import_movieinfo = new Ext.FormPanel({
                fileUpload: false,
                width: 500,
                frame: true,
                autoHeight: true,
                bodyStyle: 'padding: 10px 10px 0 10px;',
                labelWidth: 110,
                defaults: {
                        anchor: '90%',
                        allowBlank: false,
                        msgTarget: 'side'
                },
                items: [{
                        xtype: 'textfield',
                        id: 'oldpasswd',
//                        emptyText: '请输入旧密码',
                        fieldLabel: '请输入旧密码',
                        name: 'oldpasswd',
                        buttonText: '',
                        inputType: 'password',
                        buttonCfg: {
                                iconCls: 'upload-icon'
                        }
                },
                new Ext.ux.PasswordMeter({
		            fieldLabel: '请输入新密码',
		            id : 'newpassword',
					name : 'newpasswd',
		            inputType : 'password',
		            minLength : 6,
					allowBlank : false,
			        blankText : '新密码不能为空'
		         }),

                {
                        xtype: 'textfield',
                        id: 'renewpasswd',
                        fieldLabel: '请确认新密码',
                        name: 'renewpasswd',
                        buttonText: '',
                        inputType: 'password',
                        buttonCfg: {
                                iconCls: 'upload-icon'
                        },
                        minLength: 6,
                        vtype :'password',
                    	initialPassField :'newpassword',
                        allowBlank: false
                }],
                buttons: [{
                	    id:'modifypassword',
                        text: '修改密码',
                        handler: function(){
                	        var opw = Ext.getCmp('oldpasswd').getValue();
                        	var pw = Ext.getCmp('newpassword').getValue();
                        	var prw = Ext.getCmp('renewpasswd').getValue();
                        	if(opw == pw ) {
                        		Ext.Msg.alert('警告','新密码和旧密码不能相同！！');
							    return;
							}
                        	if(prw != pw ) {
                        		Ext.Msg.alert('警告','确认密码不相同！！');
							    return;
							}
							if(pwCheck(pw)) {   //判断密码设置是否过于简单
								Ext.Msg.alert('警告','为了保护帐户安全，请您不要设置过于简单的密码！！',function () {
									   return;
								});
						     } else {
                                if(fp_import_movieinfo.getForm().isValid()){
                                        fp_import_movieinfo.getForm().submit({
                                                url: webPath+'plat/platUser_modPassword.action',
                                                method: 'POST',
                                                waitMsg: '正在处理请稍等...',
                                                success: function(form, o){
                                                        msg('操作结果', o.result.msg);
                                                        fp_import_movieinfo.getForm().reset();
                                                },
                                                failure: function(form, o){
		                    		               var flag=o.result.msg;
		                    		               Ext.Msg.alert('操作结果', flag);
                                                }
                                     });
                                }
							}   
                        }
                },{
                        text: '重置',
                        handler: function(){
                                fp_import_movieinfo.getForm().reset();
                        }
                }]
        });

	     function pwCheck(password) {
				
			var regx = /^[a-z]{6,}$|^\d{6,}$|^[A-Z]{6,}$/; // 校验密码是否简单，判断依据：非纯数字或字母
			if (regx.exec(password)) {
				return true;
			} else {
				return false;
			}
         }

        var tabCfg = {
                xtype: 'tabpanel',
                activeTab: 0,
                //width: 310,
                //height: 150,
                height:document.body.clientHeight,
                defaults: {
                        bodyStyle: 'padding:10px;'
                },
                items: [{
                        title: '修改个人密码',
                        items :[
                        fp_import_movieinfo
                        ],
                        html: '<br/><font color=blue>提示：请输入旧密码后再输入您要修改的新密码,请不要设置纯数字或字母的新密码</font>'
                      
                }
//                ,{
//                        title: '设置页面记录显示数量',
//                        items :[
//                        set_pagesize
//                        ],
//                        html: ''
//                }
                ]
        };
    
        items.push(Ext.apply({
                plain: true,
                x: 0, 
                y: 0
        }, tabCfg));
    
    
        //=============================================================
        // Render everything!
        //=============================================================
        new Ext.Viewport({
                layout: 'absolute',
                //cls: 'x-layout-grid',
                autoScroll: true,
                items: items
        });
});