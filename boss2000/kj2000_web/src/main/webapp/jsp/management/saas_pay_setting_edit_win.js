window.saaspaychannel_edit_win = {
    edit_window_spc: null,
    edit_form_spc:null,
    init: function (record,saasname) {
        var edit_column_arr = [{
            fieldLabel: '租户id',
            id: 'a_saas_id',
            name: 'saas_id',
            hideLabel: true,
            hidden: true
        }, {
            fieldLabel: '主键id',
            id:'a_pay_channel_id',
            name:'pay_channel_id',
            hideLabel: true,
            hidden: true
        },{
            fieldLabel: '修改前的支付方式',
            id:'a_s_pay_channel_type',
            name:'s_pay_channel_type',
            hideLabel: true,
            hidden: true
        },new Ext.form.ComboBox({
            triggerAction: "all",
            store: new Ext.data.SimpleStore({
                fields: ['id', 'name'],
                data: [[0, '支付到自己'], [1, '支付到康加'], [2, '支付到其他']]
            }),
            editable: false,
            selectOnFocus: true,
            labelWidth: 80,
            hiddenName: 'wx_app_type',
            fieldLabel: '支付类型',
            anchor: '95%',
            displayField: "name",
            valueField: "id",
            mode: "local",
            allowBlank: false,
            blankText: '请选择支付类型',
            emptyText: "请选择支付类型",
            forceSelection: true,
            listeners: {}

        }), new Ext.form.ComboBox({
            triggerAction: "all",
            store: new Ext.data.SimpleStore({
                fields: ['id', 'name'],
                data: [[1, '微信支付'], [2, '限时免费'], [3, '口令支付'], [4, '新用户首次免费'], [5, '支付宝支付'], [6, '年卡'], [11, '微信app支付']]
            }),
            editable: false,
            labelWidth: 80,
            hiddenName: 'pay_channel_type',
            fieldLabel: '支付方式',
            anchor: '95%',
            displayField: "name",
            valueField: "id",
            mode: "local",
            emptyText: "请选择支付方式",
            allowBlank: false,
            blankText: '请选择支付方式',
            listeners: {
                select: function (combo, record, index) {
                    var name = record.data.name;
                    var id = record.data.id;
                    Ext.getCmp('a_pay_channel_name').setValue(name);
                    Ext.getCmp('a_pay_channel_aliasname').setValue(name + '_' + saasname);

                    //hosturl
                    if (id == 1 || id == 2 || id == 3 || id == 4 || id == 6 || id == 11) {
                        Ext.getCmp('a_host_url').setValue('https://api.mch.weixin.qq.com/pay/unifiedorder');
                        Ext.getCmp('a_host_url').setReadOnly(true);
                    } else if (id == 5) {
                        Ext.getCmp('a_host_url').setValue('https://openapi.alipay.com/gateway.do');
                        Ext.getCmp('a_host_url').setReadOnly(true);
                    } else {
                        Ext.getCmp('a_host_url').setValue();
                        Ext.getCmp('a_host_url').setReadOnly(false);
                    }
                    //支付方式选择控制是否可见
                    if(id==1 || id==11){
                        showField(Ext.getCmp('a_pay_secret'),edit_form_spc);
                        showField(Ext.getCmp('a_pay_account'),edit_form_spc);
                        showField(Ext.getCmp('a_pay_tenant_no'),edit_form_spc);
                        hideField(Ext.getCmp('a_access_token'),edit_form_spc);
                        hideField(Ext.getCmp('a_token_update_time'),edit_form_spc);
                    } else if(id==5){
                        showField(Ext.getCmp('a_pay_secret'),edit_form_spc);
                        showField(Ext.getCmp('a_pay_account'),edit_form_spc);
                        showField(Ext.getCmp('a_pay_tenant_no'),edit_form_spc);
                        showField(Ext.getCmp('a_access_token'),edit_form_spc);
                        showField(Ext.getCmp('a_token_update_time'),edit_form_spc);
                    } else{
                        hideField(Ext.getCmp('a_pay_secret'),edit_form_spc);
                        hideField(Ext.getCmp('a_pay_account'),edit_form_spc);
                        hideField(Ext.getCmp('a_pay_tenant_no'),edit_form_spc);
                        hideField(Ext.getCmp('a_access_token'),edit_form_spc);
                        hideField(Ext.getCmp('a_token_update_time'),edit_form_spc);
                    }
                }

            }
        }), {
            fieldLabel: '通道名称',
            id: 'a_pay_channel_name',
            name: 'pay_channel_name',
            style: {'background': 'transparent'},
            readOnly: true
        }, {
            fieldLabel: '通道别名',
            id: 'a_pay_channel_aliasname',
            name: 'pay_channel_aliasname',
            maxLength: 100,
            style: {'background': 'transparent'},
            readOnly: true
        }, {
            id: 'a_pay_secret',
            fieldLabel: '支付密钥',
            name: 'pay_secret',
            maxLength: 100,
            hideMode:'offsets'
        }, {
            fieldLabel: '支付账号',
            id: 'a_pay_account',
            name: 'pay_account',
            maxLength: 100,
            style: {'background': 'transparent'},
            readOnly: true,
            hideMode:'offsets'
        }, {
            id: 'a_pay_tenant_no',
            fieldLabel: '商户号',
            name: 'pay_tenant_no',
            maxLength: 100,
            hideMode:'offsets'
        }, {
            id: 'a_access_token',
            fieldLabel: '支付token',
            name: 'access_token',
            maxLength: 100,
            hideMode:'offsets'
        }, {
            id: 'a_token_update_time',
            fieldLabel: 'token更新时间',
            name: 'token_update_time',
            maxLength: 100,
            style: {'background': 'transparent'},
            readOnly: true,
            hideMode:'offsets'

        },{
            id: 'a_host_url',
            fieldLabel: '支付调用地址',
            name: 'host_url',
            maxLength: 100
        }, new Ext.form.RadioGroup({
            fieldLabel: '支付通道状态',
            id: 'a_enable_status',
            width: 'auto',
            items: [{
                name: 'enable_status',
                inputValue: 0,
                width: 30,
                boxLabel: '禁止',
                handler: function () {
                }
            }, {
                name: 'enable_status',
                inputValue: 1,
                width: 30,
                checked: true,
                boxLabel: '使用',
                handler: function () {
                }
            }]
        }), new Ext.form.RadioGroup({
            fieldLabel: '终端类型',
            id: 'a_terminal_type',
            width: 'auto',
            items: [{
                name: 'terminal_type',
                inputValue: 1,
                width: 30,
                checked: true,
                boxLabel: '微信',
                handler: function () {
                }
            }, {
                name: 'terminal_type',
                inputValue: 2,
                width: 30,
                boxLabel: 'app',
                handler: function () {
                }
            }]
        }), new Ext.form.RadioGroup({
            fieldLabel: '是否全局',
            id: 'a_is_gloabal',
            width: 'auto',
            items: [{
                name: 'is_gloabal',
                inputValue: 0,
                width: 30,
                boxLabel: '否',
                handler: function () {
                }
            }, {
                name: 'is_gloabal',
                inputValue: 1,
                width: 30,
                boxLabel: '是',
                checked: true,
                handler: function () {
                }
            }]
        }), {
            id: 'a_notice_url',
            fieldLabel: '支付回调地址',
            name: 'notice_url',
            maxLength: 140,
            value: 'http://pay.jiankangzhan.com/pay/v1/notify/wechat'
        }, {
            id: 'a_return_url',
            fieldLabel: '返回商户地址',
            name: 'return_url',
            maxLength: 140
        }, {
            id: 'a_remark',
            fieldLabel: '备注',
            name: 'remark',
            maxLength: 140
        }
        ];

        edit_form_spc=new Ext.FormPanel({
            id:'edit_formpanel_spc',
            labelWidth : 100,
            method:'POST',
            frame : true,
            bodyStyle : 'padding: 5px 5px 0',
            width : 'auto',
            defaults : {
                anchor : '0',
                width : 400
            },
            autowidth : true,
            buttonAlign : 'center',
            defaultType : 'textfield',
            layout : "form",
            items:edit_column_arr

        });

        edit_window_spc=new Ext.Window({
            title:'修改Saas支付',
            modal : true,
            closeAction : 'close',
            autoScroll : true,
            height : 'auto',
            width : 500,
            autoShow : true,
            shadow:false,
            buttons:[
                {
                    text : '保存',
                    id : 'spc_edit_save',
                    handler:function (){
                        if(edit_form_spc.form.isValid()){
                            edit_form_spc.form.submit({
                                waitTitle : '提示',
                                waitMsg : '正在提交数据，请稍候...',
                                method : 'POST',
                                url : webPath+ 'mgr/saasPayChannel_updateSaasPayChannelInfo.action',
                                success : function(form, action) {
                                    console.log("form:",form,action);

                                    Ext.Msg.alert('提示', '修改成功!');
                                    edit_window_spc.close();
                                    //重新加载查询
                                    reloadData(record.data.saas_id);
                                },
                                failure:function (form,action){
                                    var flag = action.result;
                                    Ext.Msg.alert('提示', flag);
                                }

                            })
                        }
                    }
                },
                {
                    text : '取消',
                    handler : function() {
                        edit_window_spc.close();
                    }
                }
            ]
        });

        edit_window_spc.add(edit_form_spc);
        edit_form_spc.form.loadRecord(record);
        Ext.getCmp('a_enable_status').setValue(record.data.enable_status);
        Ext.getCmp('a_terminal_type').setValue(record.data.terminal_type);
        Ext.getCmp('a_is_gloabal').setValue(record.data.is_gloabal);
        let time=new Date(record.data.token_update_time.time).format("Y-m-d H:i:s");
        Ext.getCmp('a_token_update_time').setValue(time);
        let id=record.data.pay_channel_type;
        Ext.getCmp('a_s_pay_channel_type').setValue(id);//记录修改前的支付方式
        //hosturl
        if (id == 1 || id == 2 || id == 3 || id == 4 || id == 6 || id == 11||id == 5) {
            Ext.getCmp('a_host_url').setReadOnly(true);
        }

    },
    show: function (record) {
        edit_window_spc.show();
        let id=record.data.pay_channel_type;
        //支付方式选择控制是否可见
        if(id==1 || id==11){
            showField(Ext.getCmp('a_pay_secret'),edit_form_spc);
            showField(Ext.getCmp('a_pay_account'),edit_form_spc);
            showField(Ext.getCmp('a_pay_tenant_no'),edit_form_spc);
            hideField(Ext.getCmp('a_access_token'),edit_form_spc);
            hideField(Ext.getCmp('a_token_update_time'),edit_form_spc);
        } else if(id==5){
            showField(Ext.getCmp('a_pay_secret'),edit_form_spc);
            showField(Ext.getCmp('a_pay_account'),edit_form_spc);
            showField(Ext.getCmp('a_pay_tenant_no'),edit_form_spc);
            showField(Ext.getCmp('a_access_token'),edit_form_spc);
            showField(Ext.getCmp('a_token_update_time'),edit_form_spc);
        } else{
            hideField(Ext.getCmp('a_pay_secret'),edit_form_spc);
            hideField(Ext.getCmp('a_pay_account'),edit_form_spc);
            hideField(Ext.getCmp('a_pay_tenant_no'),edit_form_spc);
            hideField(Ext.getCmp('a_access_token'),edit_form_spc);
            hideField(Ext.getCmp('a_token_update_time'),edit_form_spc);
        }
    }
}

function hideField(field,form) {

    // field.setVisible(false);
    // field.getEl().up('.x-form-item').setDisplayed(false);
    // form.doLayout();
    field.hide();
    field.getEl().up('.x-form-item').setDisplayed(false); // hide label
    form.doLayout();
}

function showField(field,form) {
    // field.setVisible(true);
    // field.getEl().up('.x-form-item').setDisplayed(true);
    // form.doLayout();
    field.show();
    field.getEl().up('.x-form-item').setDisplayed(true);// show label
    form.doLayout();
}