var winwidth = 300; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var root_org_id='';
var org_nextPageType = '';
var company_id_t='';
var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findPromotionUser.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [{
		name : 'company_name'
	}, {
		name : 'userId'
	}, {
		name : 'realName'
	}, {
		name : 'userTel'
	}, {
		name : 'spread_code'
	},{
		name : 'company_id'
	},{
		name : 'status'
	},{
		name : 'discount_name'
	},{
		name: 'activity_name'
	},{
		name:'send_count'
	},{
		name:'use_count'
	},{
		name:'activity_id'
	}])
});


var teminal_store = new Ext.data.Store({
	fields : ['activity_rule_id', 'activity_rule_name'],
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findActivityRuleByActivity.action'
	}),
	reader : new Ext.data.JsonReader(
		{root : 'data'},
		['activity_rule_id','activity_rule_name'])

});

var activity_store = new Ext.data.Store({
    fields : ['activity_id', 'activity_name'],
    proxy : new Ext.data.HttpProxy({
        method : 'POST',
        url : webPath + 'mgr/spread_findActivityByCompany.action'
    }),
    reader : new Ext.data.JsonReader(
        {root : 'data'},
        ['activity_id','activity_name'])
});

var root_org = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技"  
});  

var loader_org = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
loader_org.on("beforeload", function(loader, node) {  
    loader.baseParams.companyId = node.id;  
});  
loader_org.on("load", function(loader,node,response){
	expandPath3(node,treepanel_org,"west_panel",1);
});
var treepanel_org = new Ext.tree.TreePanel({  
    root : root_org,  
    loader : loader_org,  
	height : c_height,
    collapsible: false,  
    border : true,//表框  
    autoScroll: true,//自动滚动条  
    animate : true,//动画效果  
    rootVisible: false, //根节点是否可见  
    tbar:[{  
        iconCls: 'icon-expand-all',  
        tooltip: '展开',  
        handler: function(){ 
        	treepanel_org.expandAll();
        	},  
        scope: this  
      }, '-', {  
        iconCls: 'icon-collapse-all',  
        tooltip: '收缩',  
        handler: function(){ 
        	treepanel_org.collapseAll(); 
        	},  
        scope: this  
      },{  
            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
            tooltip: '刷新',  
            handler : function() {  
            	searchCompany(treepanel_org);
            	Ext.getCmp("monite_search_company").setValue('');
            }  
        }, new Ext.form.TextField({
            width: 160, 
            id : 'monite_search_company',
            emptyText:'快速检索组织',
            enableKeyEvents: true,
            listeners:{
        		render: function(f){
        			this.filter = new QM.ux.TreeFilter(treepanel_org,{
        				clearAction : 'expand',
        				ignoreFolder:false
        			});
        		},
                keyup: {//添加键盘点击监听
                	
                	fn:function(t,e){
                    	if(e.getKey()==13){
                    		searchCompany(treepanel_org);
                    	}
                      }
                  }
        	}
        }), '-', { 
  		          icon :  webPath + 'img/icon/search_icon.jpg',
  		          tooltip: '搜索',
  		          handler: function(){
  		        	searchCompany(treepanel_org);
  	              }
  	        }]
});  
treepanel_org.addListener('click',function(node, e){
 	orgname_org = node.text;
	orgid_org = node.id;
    reloadData();
    resetForm();
});	
treepanel_org.addListener('beforeclick',function(node, e){
 if(!limitQueryFlag){
	 Ext.Msg.alert("提示","数据加载中,请稍后再试");
	 return false;
 }

});	

///==============树结束================


var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false,
});
	var checkModelForChoice_org = new Ext.grid.ColumnModel([ selectModelForChoice_org,
			{
                header:"组织id",
				width:100,
                hidden:true,
                dataIndex:"company_id",

			},{
				header :"组织",
				width : 160,
				dataIndex : "company_name"
			}, {
				header : "促销员id",
				width : 80,
				hidden : true,
				dataIndex : 'userId'
			}, {
				header : "促销员",
				width : 110,
				dataIndex : 'realName'
			}, {
				header : "促销员电话",
				width : 180,
				dataIndex : 'userTel'
			},{
				header:"活动名称",
				width:100,
				dataIndex:"activity_name"
			},{
				header:"优惠券id",
				width:200,
				hidden:true,
				dataIndex:"spread_code"
			},{
				header:"优惠券名称",
				width:200,
				dataIndex:"discount_name"
			},{
				header:"发放个数",
				width:100,
				dataIndex:"send_count"
			},{
				header:"使用个数",
				width:100,
				dataIndex:"use_count"
			},{
				header:"用户状态",
				width:180,
				dataIndex:'status',
				renderer:user_status_renderer
			},{
				header:"活动id",
				width:100,
				dataIndex:'activity_id',
				hidden:true
			},{
				header:"二维码地址",
				width:100,
				dataIndex:'code_url',
				hidden:true,
				renderer:function(value, cellmeta, record, rowIndex, columnIndex, store){
					return 'http://wx.jiankangzhan.com/wxUser/wxUserReport?jumpUrl=uiSendCoupon&reportId='+record.get('userId')+","+record.get('spread_code');
				}
			},{
				header :"二维码",
				width: 550,
				dataIndex :"查看",
          		renderer:
                function(value, cellmeta, record, rowIndex, columnIndex, store){
                    return "<a href='javascript:void(0)' color='blue' onclick='show2(\""+record.get('userId')+","+record.get('spread_code')+"\")'>查看</a>";
                },
			}]);
	var tbar_btn_org =  new Ext.Toolbar({  
	    items: [{
					text : '生成二维码',
					type : 'button',
					id:'ger_add',
					iconCls :'silk-add',
					handler : function(item) {
                        var selArray = selectModelForChoice_org.getSelections();
                        if (selArray.length == 1) {

                            data = selArray[0].data;
                            addWindow_win.init(data);
                            addWindow_win.show();
                        } else {
                            Ext.Msg.alert('警告', '请选择1条数据！');
                        }

					}
				},{
					text : '作废二维码',
					type : 'button',
					id:'ger_del',
					iconCls :'silk-delete',
					handler : function(item) {
						var selArray = selectModelForChoice_org.getSelections();
						if (selArray.length == 1) {

							data = selArray[0].data;
							var user_id = data.userId;
							Ext.Msg.confirm("确认删除","确认要作废该促销员的二维码吗？",function (btn) {
								if(btn){
									Ext.Ajax.request({
										url: webPath+"mgr/spread_clearSpreadCode.action",
										params:{'user_id':user_id},
										success : function (request, action) {
											var result = Ext.util.JSON.decode(request.responseText);
											var msg = result.msg;
											Ext.Msg.alert("提示",msg);
                                            reloadData();
                                        }
									})
								}
                            })
						} else {
							Ext.Msg.alert('警告', '请选择1条数据！');
						}

					}
        		}]
	});  
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_org = new Ext.grid.GridPanel(
			{
				height : c_height,
			    autoScroll: true,//自动滚动条  
				sm : selectModelForChoice_org,
				cm : checkModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_org,
				tbar : [
					new Ext.form.Label({
						id:'isQueryChildrenLabel',
	  				text : '包含下级:'
	  			}),	
	  			isQueryChildrenCheckBox,
				new Ext.form.TextField({
					 id : "user_name_s",
					 width : 115,
					 emptyText : '促销员'
				}),
				{
					text : '查询',
					iconCls :'silk-add',
					handler : function() {
						reloadData();
					}
				},{
					text : '重置',
					iconCls :'silk-add',
					handler : function() {
						resetForm();
					}
				},{
                        text : '导出',
                        iconCls :'silk-add',
                        handler : function() {
                            var param = choiceStore_org.baseParams;
                            var url =  webPath + 'mgr/spread_findPromotionUserDC.action?';
                            for(name in param){
                                url = url+'&'+name+"="+encodeURIComponent(param[name]);
                            }
                            window.location.href = url;
                        }
                    }],
				listeners: {  
		            'render': function () {  
		            	tbar_btn_org.render(this.tbar);   
		            }  
		        },
			 bbar :new Ext.PagingToolbar( {
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_org,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
			});
	function reloadData(){
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		choiceStore_org.baseParams={
				'company_id':orgid_org,
				'isQueryChildren':_isQueryChildren,
				'user_name' : Ext.getCmp("user_name_s").getValue(),
				start : 0,
				limit : page_size
		};
		choiceStore_org.load({});
	
}
	
function resetForm(){
	Ext.getCmp("user_name_s").setValue();
}

////隐藏按钮
//function initButton(){
//	var add_batch_btn = Ext.getCmp("add_batch_btn");
//	var dell_batch_btn = Ext.getCmp("dell_batch_btn");
//	
// 	if(add_batch_btn){add_batch_btn.hide();};
// 	if(dell_batch_btn){dell_batch_btn.hide();};
//}
////检查权限
//function checkResource(){
//	Ext.Ajax.request({
//		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=spread_gererate.jsp',
//		success : function(response, options) {
//			var btnresponseArray = Ext.util.JSON.decode(response.responseText);
//			var btnjsondata = btnresponseArray.data;
//			var btnlength =  btnjsondata.length;
//			console.log(btnjsondata);
//			if(btnlength >0){
//				for (var j = 0;j < btnlength ;j++) {
//					var btn = btnjsondata[j];
//					console.log(btn);
//					var btnUrl = btn.resourceurl;
//					if(!btnUrl){
//						continue;
//					};
//					var btn_ext =  Ext.getCmp(btnUrl);
//					console.log(btn_ext);
//					if(btn_ext){
//						if(btn_ext){
//							btn_ext.show();
//						}else{
//							btn_ext.hide();
//						}
//					}
//				}
//			}
//		}
//	});
//}

Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();		
	var userMgrPanel_org = new Ext.Panel({
		renderTo : 'managerOrg_div1',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [{
			region : 'west',
			id:'west_panel',
			width : 300,
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ treepanel_org ]
		},{
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [  choiceTable_org  ]
		} ]
	});
//	reloadData();
	initButton();
	checkResource();
});




var show2 =function(userId){
//    console.log(userId);
	var arr=userId.split(",");
	var spread_code=arr[1];
	if(spread_code!=null&&spread_code!=''){
        window.open("code.jsp?text="+userId);
	}else{
		Ext.Msg.alert("提示","请生成二维码");
	}


}

//按钮权限
function initButton(){
	var ger_add = Ext.getCmp("ger_add");
	var ger_del = Ext.getCmp("ger_del");
	
	if(ger_add){ger_add.hide();};
	if(ger_del){ger_del.hide();};
}
//判断权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=spread_generate.jsp',
		success : function(response, options) {
			var btnresponseArray = Ext.util.JSON.decode(response.responseText);
			var btnjsondata = btnresponseArray.data;
	        var btnlength =  btnjsondata.length;
//	        console.log(btnjsondata);
	        if(btnlength >0){
	        	for (var j = 0;j < btnlength ;j++) {
	        		var btn = btnjsondata[j];
//	        		console.log(btn);
	        		var btnUrl = btn.resourceurl;
	        		if(!btnUrl){
	        			continue;
	        		};
	        		var btn_ext =  Ext.getCmp(btnUrl);
//	        		console.log(btn_ext);
	        		if(btn_ext){
	        			btn_ext.show();
	        		}
	        	}
	        }
		}
	});
}