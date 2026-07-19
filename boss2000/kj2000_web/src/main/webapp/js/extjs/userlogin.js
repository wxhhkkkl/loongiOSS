/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

Ext.QuickTips.init();
LoginWindow=Ext.extend(Ext.Window,{
        title : '&nbsp;登陆系统',
        width : 325,
        height : 165,
        collapsible : true,
        defaults : {
                border : false
        },

        buttonAlign : 'center',

        createFormPanel :function() {

                //表单重置函数
                function reset(){
                        myform.form.reset();
                };

                //表单提交函数
                function surely() {
                        if(myform.getForm().isValid())
                        {
                                myform.form.submit({
                                        waitMsg : '正在登录......',
                                        url : 'auth_users/login',
                                        method:'POST',
                                        timeout: 10000,
                                        success : function(form, rs) {
                                                //默认rs.result.success返回ture进入此方法，其他任何类型错误进入failure处理
                                                //Ext.Msg.alert('提示信息', rs.result.success);
                                                //Ext.Msg.alert('消息2', rs.result.voole);
                                                //Ext.Msg.alert('认证码消息', rs.result.safecode);
                                                if(rs.result.errmsgs != undefined){
                                                        //Ext.Msg.alert('警告信息', rs.result.errmsgs);
                                                }
                                                window.location.href = 'main';
                                        },
                                        failure : function(form, rs) {
                                                //form.reset();
                                                if(rs.result.errmsgs != undefined){
                                                        Ext.Msg.alert('警告信息', rs.result.errmsgs);
                                                }else{
                                                        Ext.Msg.alert('警告信息', '登陆失败，未知错误');
                                                }
                                                
                                        }
                                });
                        }
                };

                var myform = new Ext.form.FormPanel( {
                        bodyStyle : 'padding-top:6px',
                        defaultType : 'textfield',
                        labelAlign : 'right',
                        labelWidth : 55,
                        labelPad : 2,
                        //frame : true,
                        method:'POST',
                        //增加表单键盘事件
                        keys:[
                        {
                                key: [10,13],
                                fn:surely
                        } ],
                        defaults : {
                                allowBlank : false,
                                width : 158
                        },
                        items : [{
                                cls : 'user',
                                name : 'username',
                                fieldLabel : '帐 号',
                                blankText : '帐号不能为空'
                        }, {
                                cls : 'key',
                                name : 'password',
                                fieldLabel : '密 码',
                                blankText : '密码不能为空',
                                inputType : 'password'
                        }, {
                                cls : 'key',
                                name:'randCode',
                                id:'randCode',
                                fieldLabel:'验证码',
                                width:70,
                                blankText : '验证码不能为空'
                        }],
                        buttons:[
                        {
                                text:'确定',
                                id:'sure',
                                handler:surely
                        },
                        {
                                text:'重置',
                                id:'clear',
                                handler:reset
                        }]
                });
                return myform;
        },

        initComponent : function(){

                LoginWindow.superclass.initComponent.call(this);
                this.fp=this.createFormPanel();
                this.add(this.fp);

        }
});


Ext.onReady(function()
{
        var win=new LoginWindow();

        win.show();
        var bd = Ext.getDom('randCode');
        var bd2 = Ext.get(bd.parentNode);
        bd2.createChild({
                tag: 'img',
                src: '/captchas',
                align:'absbottom',
                height:22
        });

}
);
