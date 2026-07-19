var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var org_nextPageType = '';

var choiceStore_org = new Ext.data.Store({
    proxy: new Ext.data.HttpProxy({
        method: 'POST',
        url: webPath + 'mgr/saasPayChannel_findSaasPayChannelInfo.action'
    }),
    reader: new Ext.data.JsonReader({
        root: 'data',
        totalProperty: 'totalCount'
    }, [{
        name: 'pay_channel_id'
    }, {
        name: 'saas_id'
    }, {
        name: 'wx_app_id'
    }, {
        name: 'wx_app_secret'
    }, {
        name: 'wx_app_type'
    },{
        name: 'pay_channel_type'
    }, {
        name: 'pay_channel_name'
    }, {
        name: 'pay_channel_aliasname'
    }, {
        name: 'pay_secret'
    }, {
        name: 'pay_account'
    }, {
        name: 'pay_tenant_no'
    }, {
        name: 'access_token'
    }, {
        name: 'token_update_time'
    }, {
        name: 'host_url'
    }, {
        name: 'enable_status'
    }, {
        name: 'terminal_type'
    }, {
        name: 'is_gloabal'
    }, {
        name: 'fee_rate'
    }, {
        name: 'remark'
    }, {
        name: 'create_by'
    },{
        name:'creatUser'
    }, {
        name: 'create_date'
    }, {
        name: 'update_by'
    }, {
        name: 'update_date'
    }, {
        name: 'notice_url'
    }, {
        name: 'return_url'
    }])
});




//================树开始====================
var root_org = new Ext.tree.AsyncTreeNode({
    id: "root",
    text: "北京康加科技",
    expanded: true
});
var loader_org = new Ext.tree.TreeLoader({
    url: webPath + 'mgr/orgUser_loadOrgAndNeTree.action'
});
loader_org.on("beforeload", function (loader, node) {
    loader.baseParams.companyId = node.id;
});
loader_org.on("load", function (loader, node, response) {
    expandPath3(node, treepanel_org);
});
var treepanel_org = new Ext.tree.TreePanel({
    root: root_org,
    loader: loader_org,
    height: c_height,
    collapsible: false,
    border: true,//表框
    autoScroll: true,//自动滚动条
    animate: true,//动画效果
    rootVisible: false, //根节点是否可见
    tbar: [{
        iconCls: 'icon-expand-all',
        tooltip: '展开',
        handler: function () {
            treepanel_org.expandAll();
        },
        scope: this
    }, '-', {
        iconCls: 'icon-collapse-all',
        tooltip: '收缩',
        handler: function () {
            treepanel_org.collapseAll();
        },
        scope: this
    }, {
        icon: webPath + 'img/extjs/default/grid/refresh.gif',
        tooltip: '刷新',
        handler: function () {
            //重置
            Ext.getCmp("monite_search_company").setValue("");
            searchCompany(treepanel_org);
        }
    }, new Ext.form.TextField({
        width: 160,
        id: 'monite_search_company',
        emptyText: '快速检索组织/客户编码',
        enableKeyEvents: true,
        listeners: {
            render: function (f) {
                this.filter = new QM.ux.TreeFilter(treepanel_org, {
                    clearAction: 'expand',
                    ignoreFolder: false
                });
            },
            keyup: {//添加键盘点击监听

                fn: function (t, e) {
                    if (e.getKey() == 13) {
                        searchCompany(treepanel_org);
                    }
                }
            }
        }
    }), '-', {
        icon: webPath + 'img/icon/search_icon.jpg',
        tooltip: '搜索',
        handler: function () {
            searchCompany(treepanel_org);
        }
    }]
});
treepanel_org.addListener('click', function (node, e) {
    orgname_org = node.text;
    orgid_org = node.id;
    org_nextPageType = 'treesearch';

    loadSaasByCompanyId(orgid_org);
    resetForm();
});
treepanel_org.addListener('beforeclick', function (node, e) {
    if (!limitQueryFlag) {
        Ext.Msg.alert("提示", "数据加载中,请稍后再试");
        return false;
    }

});
///==============树结束================

Ext.onReady(function () {
    var viewSizeObj = Ext.getBody().getViewSize();
    c_width = viewSizeObj.width;
    c_height = viewSizeObj.height;
    Ext.QuickTips.init();
    var userMgrPanel_org = new Ext.Panel({
        renderTo: 'saasPaySetting_div',
        width: 'auto',
        height: c_height,
        layout: 'border',
        items: [{
            region: 'west',
            id: 'west_panel',
            width: 300,
            collapsible: true,
            layout: 'fit',
            split: true,
            items: [treepanel_org]
        }, {
            region: 'center',
            xtype: 'container',
            layout: 'fit',
            height: c_height,
            items: [choiceTable_org]
        }]
    });
    //设置按钮隐现状态
    // initButton();
    checkResource();
});


var tbar_btn_org = new Ext.Toolbar(
    {
        data:{saasid:'',saasname:'',wxappid:''},
        items: [
            '-',
            {
                text: '添加',
                type: 'button',
                iconCls: 'silk-add',
                id: 'add_SaasPaySetting',
                handler: function (item) {
                    console.log(orgid_org);
                    if (orgid_org == '') {
                        Ext.Msg.alert('警告', '请选择一个组织！');
                        return;
                    } else if (orgid_org == 0) {
                        Ext.Msg.alert('警告', '不可在此添加组织！');
                        return;
                    } else {
                        let saasid=tbar_btn_org.data.saasid;
                        let saasname=tbar_btn_org.data.saasname;
                        let wxappid=tbar_btn_org.data.wxappid;
                        //获取saasTent信息
                        if(saasid==''){
                            Ext.Msg.alert('警告', '未点击有效的saas！');
                            return;
                        }
                        saaspaychannel_add_win.init(saasid,saasname,wxappid);
                        saaspaychannel_add_win.show();

                        // Ext.Ajax.request({
                        //     url: webPath + 'mgr/orgUser_defaultCompany.action',
                        //     params: {
                        //         'company_id': orgid_org
                        //     },
                        //     success: function (request, options) {
                        //         var default_tariff_package_id = 2;
                        //         var default_device_report = 5;
                        //         var json = Ext.util.JSON.decode(request.responseText);
                        //         if (json != null) {
                        //             if (json.default_tariff_package_id != null) {
                        //                 default_tariff_package_id = json.default_tariff_package_id;
                        //             }
                        //             if (json.default_device_report != null) {
                        //                 default_device_report = json.default_device_report;
                        //             }
                        //         }
                        //         org_add_win.init(orgid_org, orgname_org, default_device_report, default_tariff_package_id);
                        //         org_add_win.show();
                        //     }
                        // });
                    }

                }
            },
            '-',
            {
                text: '修改',
                type: 'button',
                iconCls: 'editicon',
                id: 'edit_SaasPaySetting',
                handler: function (item) {
                    var selArray = selectModelForChoice_org.getSelections();
                    let saasname=tbar_btn_org.data.saasname;
                    if (selArray.length == 1) {
                        var record = selectModelForChoice_org.getSelections()[0];
                        saaspaychannel_edit_win.init(selectModelForChoice_org.getSelected(),saasname);
                        saaspaychannel_edit_win.show(selectModelForChoice_org.getSelected());
                    } else {
                        Ext.Msg.alert('警告', '请选择1条数据！');
                    }
                }
            },
            '-',
            {
                buttonAlign: 'right',
                text: '删除',
                iconCls: 'silk-delete',
                id: 'del_SaasPaySetting',
                handler: function () {
                    var selArray = selectModelForChoice_org.getSelections();
                    if (selArray.length == 1) {
                        let saasid=tbar_btn_org.data.saasid;
                        var record = selectModelForChoice_org.getSelections()[0];
                        Ext.Msg.confirm(
                            '确认删除',
                            '你确定删除该条记录?',
                            function (btn) {
                                if (btn == 'yes') {
                                    Ext.Ajax
                                        .request({
                                            url: webPath + 'mgr/saasPayChannel_delSaasPayChannel.action',
                                            params: {
                                                'pay_channel_id': record.data.pay_channel_id
                                            },
                                            success: function (request,options) {
                                                var json = Ext.util.JSON.decode(request.responseText);
                                                if (json.failure == true) {
                                                    Ext.Msg.alert("失败",json.msg);
                                                }
                                                if (json.success == true) {
                                                    reloadData(saasid);
                                                    Ext.Msg.alert("成功",json.msg);
                                                } else {
                                                    Ext.Msg.alert("失败",json.msg);
                                                }
                                            },
                                            failure: function () {
                                                Ext.Msg
                                                    .show({
                                                        title: '错误提示',
                                                        msg: '删除时发生错误!',
                                                        buttons: Ext.Msg.OK,
                                                        icon: Ext.Msg.ERROR
                                                    });
                                            }
                                        });
                                }
                            });
                    } else {
                        Ext.Msg.alert('警告', '请选择1条数据！');
                    }
                }
            }]
    });

var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
    checkOnly: false,
    singleSelect: true,
    listeners: {}
});
var checkModelForChoice_org = new Ext.grid.ColumnModel([selectModelForChoice_org, {
    header: "支付通道id",
    width: 80,
    hidden: true,
    dataIndex: 'pay_channel_id'
},
    {
        header: "租户id",
        width: 80,
        hidden: true,
        dataIndex: 'saas_id'
    },
    {
        header: "租户名称",
        align:'center',
        width: 80,
        renderer:function (value) {
            return tbar_btn_org.data.saasname;
        }
    },
    {
        header: "支付类型",
        width: 80,
        dataIndex: 'wx_app_type',
        renderer:function (value){

            if(value==0){
                return "支付到自己";
            } else if(value==1){
                return '支付到康加';
            }
            else if(value==2){
                return '支付到其他';
            } else{
                return '--';
            }
        }
    },
    {
        header: "通道名称",
        width: 80,
        dataIndex: 'pay_channel_name'
    },
    {
        header: "支付方式",
        width: 80,
        dataIndex: 'pay_channel_type',
        renderer:function (value){
            if(value==1){
                return "微信支付";
            } else if(value==2){
                return '限时免费';
            } else if(value==3){
                return '口令支付';
            } else if(value==4){
                return "新用户首次免费";
            } else if(value==5){
                return "支付宝支付";
            } else if(value==6){
                return "年卡";
            } else if(value==11){
                return "微信app支付";
            } else{
                return '--';
            }
        }
    },{
        header: "通道别名",
        width: 130,
        dataIndex: 'pay_channel_aliasname'
    },{
        header: "支付账号",
        width: 130,
        dataIndex: 'pay_account'
    },{
        header: "商户号",
        width: 130,
        dataIndex: 'pay_tenant_no'
    },{
        header: "支付调用地址",
        width: 260,
        dataIndex: 'host_url'
    },{
        header: "支付通道状态",
        width: 80,
        dataIndex: 'enable_status',
        renderer:function (value) {
            if(value==0){
                return '禁止';
            } else if(value==1){
                return '使用';
            }
        }
    },{
        header: "终端类型",
        width: 80,
        dataIndex: 'terminal_type',
        renderer:function (value) {
            if(value==1){
                return '微信';
            } else if(value==2){
                return 'app';
            }
        }
    },{
        header: "是否全局",
        width: 80,
        dataIndex: 'is_gloabal',
        renderer:function (value) {
            if(value==0){
                return '否';
            } else if(value==1){
                return '是';
            }
        }
    },{
        header: "备注",
        width: 140,
        dataIndex: 'remark',
        align: 'center'
    },{
        header: "支付回调地址",
        width: 260,
        dataIndex: 'notice_url',
        align: 'center'
    },{
        header: "返回商户地址",
        width: 140,
        dataIndex: 'return_url',
        align: 'center'
    },{
        header: "创建人",
        width: 100,
        dataIndex: 'creatUser',
        align: 'center'
    },{
        header: "创建时间",
        width: 120,
        dataIndex: 'create_date',
        align: 'center',
        sortable: true,
        renderer:parseDate
    }]);
var choiceTable_org = new Ext.grid.GridPanel({
    height: c_height,
    autoScroll: true,//自动滚动条
    sm: selectModelForChoice_org,
    cm: checkModelForChoice_org,
    viewConfig: {
        forceFit: false
    },
    store: choiceStore_org,
    tbar: [
        new Ext.form.TextField({
            id: "org_name_s",
            width: 115,
            emptyText: '组织名称',
            hidden:true
        }),

        new Ext.form.TextField({
            id: "p_org_name_s",
            width: 115,
            emptyText: '所属组织名称',
            hidden:true
        }),
        new Ext.form.TextField({
            id: "org_connect_user_s",
            width: 115,
            emptyText: '组织联系人',
            hidden:true
        }), {
            text: '查询',
            id: 'searchbtn',
            iconCls: 'silk-add',
            hidden:true,
            handler: function () {
                // org_nextPageType = 'search';
                // reloadData();
            },
        }
        // , {
        //     text: '重置',
        //     iconCls: 'silk-add',
        //     handler: function () {
        //         resetForm();
        //     }
        // }
    ],
    listeners: {
        'render': function () {
            tbar_btn_org.render(this.tbar);
        }
    },
    bbar: new Ext.PagingToolbar({
        id: 'ptb',
        pageSize: page_size,
        store: choiceStore_org,
        displayInfo: true,
        displayMsg: '显示第 {0} 条到 {1} 条记录，一共 {2} 条',
        emptyMsg: "没有记录"
    })
});


//---------------私有方法-----------------
function addColumn(arr, column, index) {
    if (_globleIsKJUser && _globleIsKJUser == 'true') {
        arr.splice(index, 0, column);
    }
    return arr;
}

function resetForm() {
    // Ext.getCmp("org_name_s").setValue();
    // Ext.getCmp("p_org_name_s").setValue();
    // Ext.getCmp("org_connect_user_s").setValue();
}

//设置按钮是否能够操作
function setButtonEnable(isEnable){
    if(!isEnable){

        Ext.getCmp("add_SaasPaySetting").disable();
        Ext.getCmp("edit_SaasPaySetting").disable();
        Ext.getCmp("del_SaasPaySetting").disable();
    } else{

        Ext.getCmp("add_SaasPaySetting").enable();
        Ext.getCmp("edit_SaasPaySetting").enable();
        Ext.getCmp("del_SaasPaySetting").enable();
    }
}
//清空GRID数据
function clearGridInfo(){
    choiceStore_org.removeAll();
}
//根据组织id查询是否配置saas
function loadSaasByCompanyId(id){

    Ext.Ajax.request({
        async:false,
        url:webPath + 'mgr/orgUser_findSaaSByCompanyId.action',
        method:'POST',
        params: {'company_id':id},
        success:function (request,options){
            var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
            var jsondata = json.data;
            this.clearGridInfo();
            if(JSON.stringify(jsondata)=="{}"){
                Ext.Msg.alert('提示', '该机构未配置SaaS');
                this.setButtonEnable(false);
            }
            if(jsondata.saas_id!=null && jsondata.saas_id!=''){
                //加载saas支付配置信息
                this.setButtonEnable(true);
                console.log('saasid:',jsondata.saas_id);
                reloadData(jsondata.saas_id);
                //设置操作的当前选中的saasid相关信息
                tbar_btn_org.data.saasid=jsondata.saas_id;
                tbar_btn_org.data.saasname=jsondata.saas_name;
                tbar_btn_org.data.wxappid=jsondata.wx_app_id;
                console.log('tbar_btn_org:',tbar_btn_org);
            }
        },
        failure:function (request,options){
            console.log(request);
            Ext.Msg.alert('警告', '加载异常');
        }

    });
}

function reloadData(saasid) {
    choiceStore_org.baseParams = {
        'nextPageType': org_nextPageType,
        // 'companyId': orgid_org,
        // 'company_name' : Ext.getCmp("org_name_s").getValue(),
        // 'p_company_name' : Ext.getCmp("p_org_name_s").getValue(),
        // 'connect_user' : Ext.getCmp("org_connect_user_s").getValue(),
        saasId:saasid,
        start: 0,
        limit: page_size
    };
    limitQuery('searchbtn', choiceStore_org);
}

//检测所具有权限
function checkResource() {
    Ext.Ajax
        .request({
            url: webPath
                + 'plat/platResource_findResourceSys.action?resourcePUrl=saas_pay_setting.jsp',
            success: function (response, options) {
                var btnresponseArray = Ext.util.JSON
                    .decode(response.responseText);
                var btnjsondata = btnresponseArray.data;
                var btnlength = btnjsondata.length;
                if (btnlength > 0) {
                    for (var j = 0; j < btnlength; j++) {
                        var btn = btnjsondata[j];
                        var btnUrl = btn.resourceurl;
                        if (!btnUrl) {
                            continue;
                        }
                        ;
                        var btn_ext = Ext.getCmp(btnUrl);
                        if (btn_ext) {
                            if (btn_ext) {
                                btn_ext.show();
                            } else {
                                btn_ext.hide();
                            }
                        }
                    }
                }
            }
        });
}

