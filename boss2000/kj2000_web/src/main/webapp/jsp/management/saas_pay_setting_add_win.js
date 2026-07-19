window.saaspaychannel_add_win={
    addWindow_spc:null,
    init:function (saasid,saasname,wxapp_id){

        var add_column_arr=[{
            fieldLabel : '租户id',
            id : 'a_saas_id',
            name : 'saas_id',
            hideLabel : true,
            hidden : true
        }, new Ext.form.ComboBox({
            triggerAction : "all",
            store:new Ext.data.SimpleStore({
                fields:['id','name'],
                data:[[0,'支付到自己'],[1,'支付到康加'],[2,'支付到其他']]
            }),
            editable : false,
            selectOnFocus:true,
            labelWidth : 80,
            hiddenName : 'wx_app_type',
            fieldLabel : '支付类型',
            anchor : '95%',
            displayField : "name",
            valueField : "id",
            mode : "local",
            allowBlank : false,
            blankText : '请选择支付类型',
            emptyText : "请选择支付类型",
            forceSelection:true,
            listeners:{
            }

        }), new Ext.form.ComboBox({
            triggerAction : "all",
            store:new Ext.data.SimpleStore({
                fields:['id','name'],
                data:[[1,'微信支付'],[2,'限时免费'],[3,'口令支付'],[4,'新用户首次免费'],[5,'支付宝支付'],[6,'年卡'],[11,'微信app支付']]
            }),
            editable : false,
            labelWidth : 80,
            hiddenName : 'pay_channel_type',
            fieldLabel : '支付方式',
            anchor : '95%',
            displayField : "name",
            valueField : "id",
            mode : "local",
            emptyText : "请选择支付方式",
            allowBlank : false,
            blankText : '请选择支付方式',
            listeners:{
                select:function (combo, record, index) {
                    var name = record.data.name;
                    var id = record.data.id;
                    Ext.getCmp('a_pay_channel_name').setValue(name);
                    Ext.getCmp('a_pay_channel_aliasname').setValue(name+'_'+saasname);

                    //hosturl
                    if(id==1 ||id==2||id==3||id==4||id==6||id==11){
                        Ext.getCmp('a_host_url').setValue('https://api.mch.weixin.qq.com/pay/unifiedorder');
                        Ext.getCmp('a_host_url').setReadOnly(true);
                    } else if(id==5){
                        Ext.getCmp('a_host_url').setValue('https://openapi.alipay.com/gateway.do');
                        Ext.getCmp('a_host_url').setReadOnly(true);
                    }else{
                        Ext.getCmp('a_host_url').setValue();
                        Ext.getCmp('a_host_url').setReadOnly(false);
                    }
                    //支付方式选择控制是否可见
                    if(id==1 || id==11){
                        showField(Ext.getCmp('a_pay_secret'),aform_spc);
                        showField(Ext.getCmp('a_pay_account'),aform_spc);
                        showField(Ext.getCmp('a_pay_tenant_no'),aform_spc);
                        hideField(Ext.getCmp('a_access_token'),aform_spc);
                    } else if(id==5){
                        showField(Ext.getCmp('a_pay_secret'),aform_spc);
                        showField(Ext.getCmp('a_pay_account'),aform_spc);
                        showField(Ext.getCmp('a_pay_tenant_no'),aform_spc);
                        showField(Ext.getCmp('a_access_token'),aform_spc);
                    } else{
                        hideField(Ext.getCmp('a_pay_secret'),aform_spc);
                        hideField(Ext.getCmp('a_pay_account'),aform_spc);
                        hideField(Ext.getCmp('a_pay_tenant_no'),aform_spc);
                        hideField(Ext.getCmp('a_access_token'),aform_spc);
                    }
                }
            }
        }),{
            fieldLabel : '通道名称',
            id : 'a_pay_channel_name',
            name : 'pay_channel_name',
            style:{'background': 'transparent'},
            readOnly:true
        },{
            fieldLabel : '通道别名',
            id : 'a_pay_channel_aliasname',
            name : 'pay_channel_aliasname',
            maxLength : 100,
            style:{'background': 'transparent'},
            readOnly:true
        },{
            id : 'a_pay_secret',
            fieldLabel : '支付密钥',
            name : 'pay_secret',
            maxLength : 100
        },{
            fieldLabel : '支付账号',
            id : 'a_pay_account',
            name : 'pay_account',
            maxLength : 100,
            style:{'background': 'transparent'},
            readOnly:true
        },{
            id : 'a_pay_tenant_no',
            fieldLabel : '商户号',
            name : 'pay_tenant_no',
            maxLength : 100
        },{
            id : 'a_access_token',
            fieldLabel : '支付token',
            name : 'access_token',
            maxLength : 100
        },{
            id : 'a_host_url',
            fieldLabel : '支付调用地址',
            name : 'host_url',
            maxLength : 100
        },new Ext.form.RadioGroup({
            fieldLabel: '支付通道状态',
            id:'a_enable_status',
            width: 'auto',
            items:[{
                name: 'enable_status',
                inputValue: '0',
                width: 30,
                boxLabel: '禁止',
                handler:function(){
                }
            },{
                name: 'enable_status',
                inputValue: '1',
                width: 30,
                checked:true,
                boxLabel: '使用',
                handler:function(){
                }
            }]
        }),new Ext.form.RadioGroup({
            fieldLabel: '终端类型',
            id:'a_terminal_type',
            width: 'auto',
            items:[{
                name: 'terminal_type',
                inputValue: '1',
                width: 30,
                checked:true,
                boxLabel: '微信',
                handler:function(){
                }
            },{
                name: 'terminal_type',
                inputValue: '2',
                width: 30,
                boxLabel: 'app',
                handler:function(){
                }
            }]
        }),new Ext.form.RadioGroup({
            fieldLabel: '是否全局',
            id:'a_is_gloabal',
            width: 'auto',
            items:[{
                name: 'is_gloabal',
                inputValue: '0',
                width: 30,
                boxLabel: '否',
                handler:function(){
                }
            },{
                name: 'is_gloabal',
                inputValue: '1',
                width: 30,
                boxLabel: '是',
                checked:true,
                handler:function(){
                }
            }]
        }),{
            id : 'a_notice_url',
            fieldLabel : '支付回调地址',
            name : 'notice_url',
            maxLength : 140,
            value: 'http://pay.jiankangzhan.com/pay/v1/notify/wechat'
        },{
            id : 'a_return_url',
            fieldLabel : '返回商户地址',
            name : 'return_url',
            maxLength : 140
        },{
            id : 'a_remark',
            fieldLabel : '备注',
            name : 'remark',
            maxLength : 140
        }
        ];


        var aform_spc=new Ext.FormPanel({
            id:'add_formpanel_spc',
            labelWidth : 100,
            method:'POST',
            frame : true,
            bodyStyle : 'padding: 5px 5px 0',
            width : 'auto',
            defaults : {
                anchor : '0',
                width : 400
            },

            height: 'auto',
            autoHeight:true,
            autowidth : true,
            buttonAlign : 'center',
            defaultType : 'textfield',
            layout : "form",
            items:add_column_arr

        });

        addWindow_spc=new Ext.Window({
            title:'新增Saas支付',
            modal : true,
            closeAction : 'close',
            autoScroll : true,
            height : 'auto',
            autoHeight: true,
            shadow:false,
            width : 500,
            autoShow : true,
            buttons:[
                {
                    text : '保存',
                    id : 'spc_save',
                    handler:function (){
                        if(aform_spc.form.isValid()){
                            aform_spc.form.submit({
                                waitTitle : '提示',
                                waitMsg : '正在提交数据，请稍候...',
                                method : 'POST',
                                url : webPath+ 'mgr/saasPayChannel_addSaasPayChannelInfo.action',
                                success : function(form, action) {
                                    console.log("form:",form,action);

                                    Ext.Msg.alert('提示', '添加成功!');
                                    addWindow_spc.close();
                                    //重新加载查询
                                    reloadData(saasid);
                                },
                                failure:function (form,action){
                                    var flag = action.result.msg;
                                    Ext.Msg.alert('提示', flag);
                                }

                            })
                        }
                    }
                },
                {
                    text : '重置',
                    handler : function() {
                        aform_spc.form.reset();
                    }
                },
                {
                    text : '取消',
                    handler : function() {
                        addWindow_spc.close();
                    }
                }
            ]
        });
        addWindow_spc.add(aform_spc);

        Ext.getCmp("a_saas_id").setValue(saasid);
        Ext.getCmp("a_pay_account").setValue(wxapp_id);

    },
    show:function (){
        addWindow_spc.show();
    }
}

function hideField(field,form) {
    field.disable();// for validation
    field.hide();
    field.getEl().up('.x-form-item').setDisplayed(false); // hide label
    form.doLayout();
}

function showField(field,form) {
    field.enable();
    field.show();
    field.getEl().up('.x-form-item').setDisplayed(true);// show label
    form.doLayout();
}