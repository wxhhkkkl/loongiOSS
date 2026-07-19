var win_width=400;
var win_height=300;
window.addWindow_win = {
    addWindow_org:null,
    company_id_t:'',
    _rule_id:'',
    _activity_id:'',
    init:function(data){

        var aform_org = new Ext.FormPanel(
            {
                id : 'add_form_org',
                formid : 'addformogr',
                labelWidth : 100, // label settings here cascade unless overridden
                method : 'POST',
                labelAlign : 'left',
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
                fileUpload : true,
                layout : "form",
                items : [
                    {
                        xtype : 'textfield',
                        width:100,
                        fieldLabel : '促销员',
                        labelWidth:80,
                        id : 'user_name_add',
                        allowBlank : false,
                        name:"user_name",
                        disabled:true

                    },{
                        xtype : 'hidden',
                        width:100,
                        fieldLabel : '促销员id',
                        labelWidth:80,
                        id : 'user_id_add',
                        name:'user_id',


                    },{
                        xtype : 'combo',
                        width:100,
                        fieldLabel : '活动',
                        labelWidth:80,
                        id : 'activity_add',
                        allowBlank : false,
                        lazyInit :false,
                        hiddenName : 'activity_id',
                        valueField :'activity_id',
                        displayField :'activity_name',
                        mode : 'remote',
                        store : activity_store,
                        selectOnFocus : true,
                        editable : false,
                        triggerAction : 'all',
                        listeners:{
                            'select': function(){

                                Ext.getCmp("org_save").show();
                                var activity_id_t = Ext.getCmp("activity_add").getValue();
                                teminal_store.removeAll();
                                Ext.getCmp("activity_rule_add").setValue();
                                teminal_store.baseParams={
                                    company_id:company_id_t,
                                    activity_id:activity_id_t
                                }
                                teminal_store.load({});

                            }
                        }

                    },
                    {
                        xtype : 'combo',
                        width:100,
                        fieldLabel : '优惠券',
                        labelWidth:80,
                        id : 'activity_rule_add',
                        allowBlank : false,
                        lazyInit :false,
                        hiddenName : 'activity_rule_id',
                        valueField :'activity_rule_id',
                        displayField :'activity_rule_name',
                        mode : 'remote',
                        store : teminal_store,
                        selectOnFocus : true,
                        editable : false,
                        triggerAction : 'all'
                    }]
            });

            addWindow_org = new Ext.Window({
            title : '生成二维码',
            modal : true,
            closeAction : 'close',
            autoScroll : true,
            height : 'auto',
            width : winwidth,
            autoShow : true,
            buttons : [ {
                text : '生成',
                id : 'org_save',
                handler : function() {
                    if (aform_org.form.isValid()) {
                        aform_org.form.submit({
                            waitTitle :'提示',
                            waitMsg :'正在提交数据，请稍候...',
                            method :'POST',
                            url : webPath+'mgr/spread_setSpreadCode.action',
                            success : function(form, action) {
                                var flag = action.result.msg;
                                Ext.Msg.alert('提示',flag);
                                choiceStore_org.reload();
                                addWindow_org.close();
                            },
                            failure : function(form, action) {
                                var flag = action.result.msg;
                                Ext.Msg.alert('提示', flag);

                            }
                        });
                    }
                }
            }, {
                text : '重置',
                handler : function() {
                    aform_org.form.reset();
                }
            }, {
                text : '取消',
                handler : function() {
                    addWindow_org.close();
                }
            } ]
        });

        addWindow_org.add(aform_org);


        company_id_t=data.company_id;
        activity_store.baseParams={
            company_id:company_id_t
        };
        activity_store.load({});

        _rule_id = data.discount_name;
        _activity_id = data.activity_name;
        if(_rule_id!=null&&_rule_id!=''){
            Ext.getCmp("activity_rule_add").setValue(_rule_id);
            Ext.getCmp("activity_add").setValue(_activity_id);
            Ext.getCmp("org_save").hide();
            teminal_store.baseParams={
                company_id:company_id_t,
                activity_id:_activity_id
            };
            teminal_store.load({});

        }
        Ext.getCmp("user_name_add").setValue(data.realName);
        Ext.getCmp("user_id_add").setValue(data.userId);

    },
    show : function() {
        addWindow_org.show();

    }
}