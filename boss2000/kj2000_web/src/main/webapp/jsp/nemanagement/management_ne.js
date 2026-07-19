var winwidth = 600; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  nextPageType ='';
var c_width = '';
var c_height = '';
var root_id='';
var flag1='';
var root_name='';
var target_company_id = -1;
//**************add by nz*************//
var grid_btn_vendor_arr=[];
//var grid_btn_area_arr=[];
var edit_btn_id=109;
var treeSearch = "vendor";


var arr_b = [{
	name : 'ne_id'
}, {
	name : 'ne_no'//SN码
}, {
	name : 'company_id'//所属组织province_company_name
},{
	name : 'province_company_name'//所属组织
},{
	name : 'province_company_code'//一级组织编码
}, {
	name : 'company_name'//所属组织
}, {
	name : 'device_name'
},{
	name : 'manager'
}, {
	name : 'manager_phone'
}, {
	name : 'online_status'
}, {
	name : 'tariff_package_id'
},
{
	name : 'device_status'
}, {
	name : 'device_report'
}, {
	name : 'report_name'
}, {
	name : 'payment_type'
},{
	name:'on_time'
},{
	name:'off_time'
},{
	name : 'mac_address'
},{
	name : 'ne_simcard_no'//2G卡号
}, {
	name : 'device_iccid'
}, {
	name : 'ne_imei'
},{
	name : 'province_id'
}, {
	name : 'city_id'
}, {
	name : 'region_id'
}, 
{
	name : 'address'
}, {
	name : 'scene1_id'
}, {
	name : 'scene2_id'
}, {
	name : 'scene_main_img_url'
}, {
	name : 'scene_front_img_url'
}, {
	name : 'scene_side_img_url'
}, 
{
	name : 'gps_lon'
},{
	name:'gps_lat'
},{
	name:'expiry_date'
},{
	name:'rent_status'
},{
	name:'recharge_insepect_count'
},{
	name:'inspected_count'
},{
	name : 'kj_device_type'
}, {
	name : 'device_type'
}, {
	name : 'device_type_id'// 版本：1:基础版；2租赁版
}, {
	name : 'is_blacklist'
}, {
	name : 'is_vip'
}, {
	name : 'guide_type'
}, {
	name : 'is_age'
}, {
	name : 'is_user_dimension'
} , {
	name : 'system_ver'//Bootloader 版本号
}, {
	name : 'software_ver'//软件版本，机器人版本
}, {
	name : 'hardware_ver'//硬件版本，主板
}, {
	name : 'firmware_ver'//固件版本，测量球
}, {
	name : 'resource_ver'//res 版本号
},{
	name:'ne_upload_version',
}, {
	name : 'keepalive_ver'//长链接版本
}, {
	name : 'address'//长链接版本
}, {
	name : 'geographical_address'//长链接版本
}, {
	name : 'ne_lte_isp'//长链接版本
}, {
	name : 'ne_lte_supplier'//长链接版本
}, {
	name : 'qr_url'
}, {
	name : 'code'
},
{
	name : 'remark'//备注
}];

var info_arr = function(){
	return arr_b;
};


var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findManagementNeInfo.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, info_arr())
});


//================tree_area树开始====================

var area_vendor_tree_tbar=[{  
    iconCls: 'icon-expand-all',  
    tooltip: '展开',  
    handler: function(){ 
    	area_vendor_tree.expandAll();
    	},  
    scope: this,
  }, '-', {  
    iconCls: 'icon-collapse-all',  
    tooltip: '收缩',  
    handler: function(){ 
    	area_vendor_tree.collapseAll(); 
    	},  
    scope: this,  
  },{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
        handler : function() {  
        	area_vendor_tree.getRootNode().reload();
        	Ext.getCmp("monite_search_area").setValue('');
           // window.location.reload();  
        }  
    }, new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_area',
        emptyText:'快速检索区域',
        enableKeyEvents: true,
	    listeners:{
			render: function(f){

                this.filter = new QM.ux.TreeFilter(area_vendor_tree,{
					clearAction : 'expand',
					ignoreFolder:false
				});//初始化TreeFilter 
			},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                	if(e.getKey()==13){
                        var searchValue =Ext.getCmp("monite_search_area").getValue().trim();

                        Ext.getCmp("monite_search_area").filter.filter(searchValue);
					}

                },
                buffer: 350
            }
		}
    }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  var searchValue =Ext.getCmp("monite_search_area").getValue().trim();

		        	  Ext.getCmp("monite_search_area").filter.filter(searchValue);
	              }
	        }];

var area_root = new Ext.tree.AsyncTreeNode({
	    id : "root",  
	    text : "全国",
    	expanded :true
	});  

	var tree_area_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'plat/area_loadAreasTree.action'//,
//	    loaded: true,
	});  
	tree_area_loader.on("beforeload", function(loader, node) {  
		tree_area_loader.baseParams.area_id = node.id;  
	});  
	
//区域组织树
var area_vendor_tree = new Ext.tree.TreePanel({  
		    root : area_root,  
		    id:'area_vendor_tree',
		    loader : tree_area_loader,
			height : c_height,
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: true, //根节点是否可见  
		    tbar:area_vendor_tree_tbar

	});  
area_vendor_tree.addListener('click',function(node, e){
		nextPageType = 'treesearch';
		treeSearch = "area";
	   reloadDataByNode(node);
//	   resetForm();//重置右侧查询条件
	   
});

area_vendor_tree.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
	
});

function reloadDataByNode(node){
	var s1_company = Ext.getCmp("s1_company_id").getValue();
	var device_type_id=Ext.getCmp("device_type_id_s").getValue();
	var activeTabId = Ext.getCmp("vendor_tree_sheet").getActiveTab().id;
	var nodeId = '';
	var nodeType = '';
	var isNodeChecked=false;
	if(node){
		isNodeChecked = true;
		nodeId = node.id;
		nodeType=node.getDepth ();
	}
	var ne_no = Ext.getCmp("ne_no_s").getValue();
	var device_status = Ext.getCmp("device_status_s").getValue();
	var online_status = Ext.getCmp("online_status_s").getValue();
	if(online_status=='-1'){
		online_status='';
	}
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	var tariff_package_id = Ext.getCmp("tariff_package_s").getValue();
	if(tariff_package_id=='0'){
		tariff_package_id='';
	}
	choiceStore_car.baseParams={
//		'company_name':company_name,
		'lv1_company':s1_company,
		'ne_no':ne_no,
		'device_type_id':device_type_id,
		'device_status':device_status,
		'online_status':online_status,
		'tariff_package_id':tariff_package_id,
		'nextPageType':nextPageType,
		'isQueryChildren':_isQueryChildren,
		'treeSearch':treeSearch,
		start:0,
		limit:page_size
	};
	if(activeTabId=='tab_vendor'){
		if(isNodeChecked){
			choiceStore_car.baseParams.company_id=nodeId;
		}
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
}
///==============tree_area树结束================
//================treepanelcar2树开始====================

var vendor_tree_tbar=[{  
    iconCls: 'icon-expand-all',  
    tooltip: '展开',  
    handler: function(){ 
    	treepanelcar2.expandAll();
    	},  
    scope: this,
  }, '-', {  
    iconCls: 'icon-collapse-all',  
    tooltip: '收缩',  
    handler: function(){ 
    	treepanelcar2.collapseAll(); 
    	},  
    scope: this,  
  },{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
        handler : function() {  
        	Ext.getCmp("monite_search_company").setValue("");
        	searchCompany(treepanelcar2);
        }  
    }, new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_company',
        emptyText:'快速检索组织/客户编码',
        enableKeyEvents: true,
        listeners:{
    		render: function(f){
    			this.filter = new QM.ux.TreeFilter(treepanelcar2,{
    				clearAction : 'expand',
    				ignoreFolder:false
    			});
    		},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                	if(e.getKey()==13){
                		searchCompany(treepanelcar2);
                	}
                  }
              }
    	}
    }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  searchCompany(treepanelcar2);
	              }
	        }];

	var tree_vendor_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	tree_vendor_loader.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  
	tree_vendor_loader.on("load", function(loader,node){ 
		expandPath3(node,treepanelcar2,'vendor_tree_sheet',2);
	});
	var vendor_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
//	    expanded :true,
	    text : "北京康加科技有限公司"
	});


//组织树
var treepanelcar2 = new Ext.tree.TreePanel({  
	    root : vendor_root,  
	  
	    loader : tree_vendor_loader,  

		height : c_height,
	    collapsible: false,  
	    border : true,//表框  
	    autoScroll: true,//自动滚动条  
	    animate : true,//动画效果  
	    rootVisible: false, //根节点是否可见  
	    tbar:vendor_tree_tbar
}); 
treepanelcar2.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
	
});	
treepanelcar2.addListener('click',function(node, e){
		car_company_name = node.text;
		car_company_id = node.id;
	   nextPageType = 'treesearch';
	   treeSearch = "vendor";
	   reloadDataByNode(node);
//	   resetForm();
});


///==============treepanelcar2树结束================


var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});

var columnMode_b=[
          		 {
        			header : "设备id",
        			width : 80,
        			dataIndex : 'ne_id',
        			hidden : true
        		},{
        			header : "所属组织ID",
        			width : 30,
        			hidden : true,
        			dataIndex : 'company_id'
        		},{
        			header : "一级组织",
        			width : 160,
        			dataIndex : 'province_company_name'
        		},{
        			header : "所属组织",
        			width : 160,
        			dataIndex : 'company_name'
        		},  {
        			header : "SN码",
        			width : 110,
        			dataIndex : 'ne_no'
        		}, {
        			header : "MAC地址",
        			width : 120,
        			dataIndex : 'mac_address'//
        		}, {
        			header : "型号",
        			width : 50,
//        			renderer:device_type_render,
        			dataIndex : 'kj_device_type'
        			
        		}/*, {
        			header : "计算用户年龄",
        			width :80,
        			hideLabel :true,
        			hidden :true,
        			renderer:is_age_render,
        			dataIndex : 'is_age'
        		}*//*, {
        			header : "计算用户维度",
        			width :80,
        			hideLabel :true,
        			hidden :true,
        			renderer:is_user_dimension_render,
        			dataIndex : 'is_user_dimension'
        		}*/,{
        			header : "Bootloader 版本号",
        			width : 120,
        			dataIndex : 'system_ver'
        			
        		},{
        			header : "kangjia版本",
        			width : 80,
        			dataIndex : 'software_ver'
        			
        		},{
        			header : "res 版本号",
        			width : 80,
        			dataIndex : 'resource_ver'
        			
        		},{
        			header : "硬件版本",
        			width : 80,
        			dataIndex : 'hardware_ver'
        			
        		},{
        			header : "固件版本",
        			width : 120,
        			dataIndex : 'firmware_ver'
        			
        		},{
        			header : "版本配置信息",
        			width : 100,
        			dataIndex : 'ne_upload_version',
        			renderer:function (value, cellmeta, record, rowIndex, columnIndex, store) { 
        				return'<a href="javascript:void(0)" onclick="openNeUploadConfigWin(\'' 
        				+ record.data.ne_id + '\', \'' + record.data.ne_no + '\')">查看</a>';
        			}
        			
        		},{
        			header : "长链接类型",
        			width : 80,
        			dataIndex : 'keepalive_ver'
        			
        		}, {
        			header : "在线状态",
        			width : 70,
        			renderer:online_status_render,
        			dataIndex : 'online_status'
        		}, {
        			header : "类型",
        			width : 60,
        			renderer:device_type_render,
        			dataIndex : 'device_type'//1 大机器 2 桌面机 10:长连接
        			
        		}, {
        			header : "版本",
        			width : 60,
        			renderer:device_type_id_render,
        			dataIndex : 'device_type_id',//1:基础版；2租赁版
        		}, {
        			header : "首次免费",
        			width :60,
        			hideLabel :true,
        			hidden :true,
        			renderer:is_blacklist_render,
        			dataIndex : 'is_blacklist'//1 白名单 2 黑名单
        		}/*, {
        			header : "VIP",
        			width :40,
        			hideLabel :true,
        			hidden :true,
        			renderer:is_vip_render,
        			dataIndex : 'is_vip'//是否VIP 1 是 2 否
        		}*/, {
        			header : "建议版本",
        			width :60,
        			hideLabel :true,
        			hidden :true,
        			renderer:guide_type_render,
        			dataIndex : 'guide_type'
        		},{
        			header : "2G卡号",
        			width : 80,
//        			hidden : true,
        			dataIndex : 'ne_simcard_no'
        		}, {
        			header : "4G卡号",
        			width : 120,
//        			hidden : true,
        			dataIndex : 'device_iccid'
        		}, {
        			header : "4G-IMEI",
        			width : 120,
//        			hidden : true,
        			dataIndex : 'ne_imei',//4G-IMEI
        		
        		},{
        			header : "4g模块供应商",
        			width : 80,
//        			hidden : true,
        			dataIndex : 'ne_lte_supplier',//4G-IMEI
        		
        		},{
        			header : "4G运营商",
        			width : 80,
//        			hidden : true,
        			dataIndex : 'ne_lte_isp'//4G-IMEI
        		
        		},{
        			header : "激活状态",
        			width : 60,
        			renderer : device_status_render,
        			dataIndex : 'device_status'//0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货
        		},{
        			header : "套餐",
        			width :130,
        			renderer:tariff_package_render,
        			dataIndex : 'tariff_package_id'
        		}, {
        			header : "报告版本",
        			width : 120,
        			hideLabel :true,
        			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
            			var report_name = cellmeta.json.report_name;
            			if(!isBlank(report_name)){
              				return report_name;
              			}
              			return value;
            		},
        			dataIndex : 'device_report'//设备报告类型 1 正常版 （页面显示普通版）2 简版（页面无） 5 改善分析版
        		}, {
        			header : "支付界面版本",
        			width :120,
        			hideLabel :true,
        			renderer:payment_type_render,
        			dataIndex : 'payment_type'//支付页面类型1 无报告信息版 2 有报告信息版  界面对应：无指标版，有指标版
        		},{
        			header : "开机时间",
        			width :70,
        			hideLabel :true,
//        			hidden :true,
        			dataIndex : 'on_time'
        		}, {
        			header : "关机时间",
        			width :70,
        			hideLabel :true,
//        			hidden :true,
        			dataIndex : 'off_time'
        		}, {
        			header : "维护地址",
        			width :200,
        			dataIndex : 'address'
        		}, {
        			header : "定位位置",
        			width :200,
        			dataIndex : 'geographical_address'
        		},{
        			header : "设备二维码URL",
        			width : 300,
        			dataIndex : 'qr_url'
        			
        		},{
        			header : "查看设备二维码",
        			width : 120,
        			dataIndex : 'qr_url',
        			renderer:function (value, cellmeta, record, rowIndex, columnIndex, store) { 
        				return'<a href="javascript:void(0)" onclick="showQRcode(\'' 
        				+ record.data.ne_id + '\')">查看二维码</a>';
        			}
        		}, {
        			header : "备注",
        			width :150,
        			dataIndex : 'remark'//备注
        		}];


var showQRcode = function(ne_id){
	if(ne_id!=null&&ne_id!=''){
		Ext.Ajax.request({
			url : webPath+'mgr/device_getNeQRCode.action',
			params : {'ne_id' : ne_id},
			success : function(request,options) {
				var json = Ext.util.JSON.decode(request.responseText);
				if(json.msg && 'no qr_url'!=json.msg){
					  window.open(webPath +"jsp/nemanagement/ne_code.jsp?text="+json.msg);
				}else{
					Ext.Msg.alert("提示","设备未配置二维码，请在设备开机后重试");
				}
			},
			failure : function() {
				Ext.Msg.show({
					title : '错误提示',
					msg : '未知错误!',
					buttons : Ext.Msg.OK,
					icon : Ext.Msg.ERROR
				});
			}
		});
	}else{
		Ext.Msg.alert("提示","请选中设备");
	}
};


var getColumnMode = function(){
	var arr = [selectModelForChoice_car];
	Array.prototype.push.apply(arr,columnMode_b);
	
	return arr;
};
var checkModelForChoice_car = new Ext.grid.ColumnModel(getColumnMode());





var export_button1= new Ext.Button({
	text : '导出',
	type : 'button',
//	hidden:true,
	iconCls :'exporticon',
	id : 'export_button1',
	handler : function(item) {
		var count=choiceTable_car.getStore().getCount();
		if(count<1){
			Ext.Msg.alert('提示', '无数据');
			return;
		}
		var param = choiceStore_car.baseParams;
		var url =  webPath + 'mgr/device_exportExcelManagementNe.action?';
		for(name in param){
			url = url+'&'+name+"="+encodeURIComponent(param[name]);
		}
		window.location.href = url;
	}
});


var active_ne_btn = new Ext.Button({
	text : '设备维护',
	type : 'button',
//	hidden:true,
	iconCls :'silk-add',
	id : 'active_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				management_ne_win.init( selectModelForChoice_car.getSelected());
				management_ne_win.show();
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});



var openNeUploadConfigWin = function(ne_id,ne_no){
	Ext.Ajax.request({
		url : webPath+'mgr/device_getNeUploadConfigInfo.action',
		params : {'ne_id' : ne_id},
		success : function(request,options) {
			
			var json = request.responseText;
			console.log('json',json);
			var json = Ext.util.JSON.decode(request.responseText);
			if(json.failure == true){
				Ext.Msg.alert("失败",json.msg);
			}
			if(json.success == true){
				var data = json.data;
				ne_upload_config_info_win.init(data,ne_no);
				ne_upload_config_info_win.show();
				

			}
										
		},
		failure : function() {
			Ext.Msg.show({
				title : '错误提示',
				msg : '重启时发生错误!',
				buttons : Ext.Msg.OK,
				icon : Ext.Msg.ERROR
			});
		}
	});
};


var control_ne_btn= new Ext.Button({
	text : '定时开关机',
	type : 'button',
//	hidden:true,
	iconCls :'silk-add',
	id : 'control_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				if(selArray[0].data.online_status==1){//在线设备可以下发命令
					management_control_win.init( selectModelForChoice_car.getSelected(),'control');
					management_control_win.show();
				}else{
					Ext.Msg.alert('警告', '只有在线设备支持命令下发！');
				}
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});
var restart_ne_btn = new Ext.Button({
	text : '重启',
	type : 'button',
//	hidden:true,
	iconCls :'silk-add',
	id : 'restart_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				if(selArray[0].data.online_status==1){//在线设备可以下发命令
					Ext.Msg.confirm('确认重启', '请确认是否重启?', function(btn) {
						if (btn == 'yes') {
							var record = choiceTable_car.getSelectionModel().getSelected();
							Ext.Ajax.request({
								url : webPath+'mgr/device_setNeRestart.action',
								params : {'ne_id' : record.data.ne_id},
								success : function(request,options) {
									var json = Ext.util.JSON.decode(request.responseText);
									if(json.failure == true){
										Ext.Msg.alert("失败",json.msg);
									}
									if(json.success == true){
									   Ext.Msg.alert("成功",json.msg);
									}
									else{
										Ext.Msg.alert("失败",json.msg);
									}								
								},
								failure : function() {
									Ext.Msg.show({
										title : '错误提示',
										msg : '重启时发生错误!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
						}
					});
				}else{
					Ext.Msg.alert('警告', '只有在线设备支持命令下发！');
				}
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});
var return_company_id='';
var return_company_name='';

function getReturnPosition(){
	Ext.Ajax.request({
    	url :webPath+'mgr/device_getReturnPosition.action',
    	success:function(request,options){
    		var json = Ext.util.JSON.decode(request.responseText);
    		return_company_id =json.returnPositionId;
    		return_company_name = json.returnPositionName;
    	}
    });
}

var destroy_btn =new Ext.Button({
	text : '销毁',
	type : 'button',
//	hidden:true,
	iconCls :'silk-add',
	id : 'destroy_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
						Ext.Msg.confirm('注意', "确认将该设备销毁", function(btn) {
							if(btn!="yes"){
								return;
							}
							var record = choiceTable_car.getSelectionModel().getSelected();
							Ext.Ajax.request({
								url : webPath+'mgr/device_destoryNe.action',
								params : {'ne_id' : record.data.ne_id},
								success : function(request,options) {
									var json = Ext.util.JSON.decode(request.responseText);
									
									Ext.Msg.alert('提示', json.msg);	
									reloadDataBySearch();
								},
								failure : function() {
									Ext.Msg.show({
										title : '错误提示',
										msg : '销毁时发生错误!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
						});
		
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});
var log_btn =new Ext.Button({
	text : '日志',
	type : 'button',
//	hidden:true,
	iconCls :'silk-add',
	id : 'log_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
						Ext.Msg.confirm('注意', "请确认设备", function(btn) {
							if(btn!="yes"){
								return;
							}
							var record = choiceTable_car.getSelectionModel().getSelected();
							Ext.Ajax.request({
								url : webPath+'mgr/device_setNeLog.action',
								params : {'ne_id' : record.data.ne_id},
								success : function(request,options) {
									var json = Ext.util.JSON.decode(request.responseText);
									Ext.Msg.alert('提示', json.msg);	
									reloadDataBySearch();
								},
								failure : function() {
									Ext.Msg.show({
										title : '错误提示',
										msg : '日志发生错误!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
						});
		
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
    items: ['-',
            export_button1,
            active_ne_btn,
            control_ne_btn,
            restart_ne_btn,
            destroy_btn,
            log_btn]  
});  


var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	bodyStyle:'background:#ffc;', 
	sm : selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
//        columns: 19,   
//        floatable:true,  
        border:false,
        defaults: {  
            scale: 'small'

        }, items:[
         
 				new Ext.form.Label({
 					id:'isQueryChildrenLabel',
      				text : '包含下级:'
      			}),	
      			isQueryChildrenCheckBox,
      			new Ext.form.TextField({
 					id:"s1_company_id",
 					width:120,
 					emptyText:"一级组织"
 				}),
      			new Ext.form.TextField({
      				id : "ne_no_s",
      				width : 120,
      				emptyText : '别名/SN码'
      			}),
      			new Ext.form.TextField({
      				id : "mac_address_s",
      				width : 120,
      				emptyText : 'MAC地址'
      			}),
      			new Ext.form.TextField({
      				id : "ne_imei_s",
      				width : 120,
      				emptyText : '4G卡/模块号'
      			}),
				new Ext.form.ComboBox({
					id : 'device_status_s',
					width : 70,
					xtype : 'combo',
					editable : false,
					name : 'device_status',
					anchor : '100%',
					emptyText : '激活状态',
					mode : 'local',
					store : new Ext.data.SimpleStore({
						fields : ['value', 'text'],
						data : [['', '激活状态'],['0', '初始化'], ['1', '待激活'],['2', '已激活']]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
					value : ''
				}), 
      		
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheTariffPackageData()
					}),
					editable : false,
					labelWidth : 80,
					id : 'tariff_package_s',
					fieldLabel : '套餐:',
					width : 130,
					displayField : "name",
					valueField : "id",
					mode : "local",
					value:'',//默认值
					emptyText : "套餐"
				}), 
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheOnlineStatusData()//[["1" ,"在线"],["0","离线"]]
					}),
					editable : false,
					labelWidth : 80,
					id : 'online_status_s',
					fieldLabel : '在线状态:',
					width : 70,
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value:1,//默认值
					emptyText : "在线状态"
				}),
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheDeviceTypeIdData()
					}),
					editable : false,
					labelWidth : 40,
					id : 'device_type_id_s',
					fieldLabel : '版本:',
					width : 80,
					displayField : "name",
					valueField : "id",
					mode : "local",
					value:'',//默认值
					emptyText : "版本"
				}),
				{
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							nextPageType = 'search';
      							reloadDataBySearch();
      					   }
      			},{
      				text : '重置',
      				iconCls :'silk-add',
      				handler : function() {
      							resetForm();
      					   }
      			}
                  ]
		}],
	        listeners: {  
	            'render': function () {  
	            	tbar_btn.render(this.tbar);   
	            	
	            }  
	        },
	        bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});

function reloadDataBySearch(){
//	var company_name = Ext.getCmp("company_name_s").getValue();
	var s1_company = Ext.getCmp("s1_company_id").getValue();
	var device_type_id = Ext.getCmp("device_type_id_s").getValue();
	var ne_no = Ext.getCmp("ne_no_s").getValue();
	var device_status = Ext.getCmp("device_status_s").getValue();
	var online_status = Ext.getCmp("online_status_s").getValue();
	if(online_status=='-1'){
		online_status='';
	}
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	var tariff_package_id = Ext.getCmp("tariff_package_s").getValue();
	if(tariff_package_id=='0'){
		tariff_package_id='';
	}
	var ne_imei = Ext.getCmp("ne_imei_s").getValue();
	choiceStore_car.baseParams={
//		'company_name':company_name,
		'lv1_company':s1_company,
		'company_id' :  car_company_id,
		'ne_no':ne_no,
		'mac_address':Ext.getCmp("mac_address_s").getValue(),
		'device_type_id':device_type_id,
		'device_status':device_status,
		'online_status':online_status,
		'ne_imei':ne_imei,
		'tariff_package_id':tariff_package_id,
		'nextPageType':nextPageType,
		'isQueryChildren':_isQueryChildren,
		'treeSearch':treeSearch,
		start:0,
		limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
}


Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'manager1_div',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ vendor_tree_sheet
//			          {
//				region : 'west',
//				width : 300,
//				collapsible : true,
//				layout : 'fit',
//				items : [  ]//treepanelcar2
//			}
			, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
		car_company_name=treepanelcar2.getRootNode().text;
		car_company_id=treepanelcar2.getRootNode().id;
		getReturnPosition();
		Ext.Ajax.request({
	    	url :webPath+'mgr/orgUser_loadCompanyInfo.action',
	    	success:function(request,options){
	    		var json = Ext.util.JSON.decode(request.responseText);
	    		root_id =json.orgId;
	    		root_name = json.orgName;
	    	}
	    });
		
});
var tree_tab_change_flag = 1;
//组织tree sheet页
var tab_vendor = new Ext.Panel({
	title : '组织列表',
	layout : 'fit',
	items : [treepanelcar2],
	id : 'tab_vendor'
});

var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	 margins:'3 3 3 0',
	region : 'west',
	collapsible : true,
	activeTab : 0,
	split:true,
	autoDestroy: false,
	items :  [tab_vendor],//,tab_area
	listeners : {
		'tabchange' : function(tabPanel, newCard, oldCard) {
			if(newCard){
				var label = Ext.getCmp("isQueryChildrenLabel");
				var lv = Ext.getCmp("s1_company_id");
				lv.show();
				if(label){
					label.setText("包含下级：");
				}
				lv.hide();
				tree_tab_change_flag = 2;
				treeSearch='vendor';
				initParam();
//				initButton(true);
			}
			
		}
		
	}
	
});
/*function showOrHideBtn(tab,arr,showAction){
	if(tab){
		var length=arr.length;
		if(length<1){
			return;
		}
		for(var i=0;i<length;i++){
			if(showAction){
				Ext.getCmp(arr[i]).show();
			}else{
				Ext.getCmp(arr[i]).hide();
			}
		}
	}
	
};*/


//function initButton(tab){
//	if(tab){
//		showOrHideBtn(tab_vendor,grid_btn_area_arr,false);
//	}else{
//		showOrHideBtn(tab_vendor,grid_btn_area_arr,true);
//	}
//};

function initParam(){
	car_company_id = '-1';
	car_company_name = '';
}

function changeBar(tabPanel,change_flag) {
	var tbItem = tabPanel.getTopToolbar();
	tbItem.removeAll();
	tbItem.add();
	panel.doLayout();
}  



function reloadData(){
	
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'company_id' :  car_company_id,
			'ne_id' :  car_ne_id,
//			'company_name' : Ext.getCmp("company_name_s").getValue(),
			//'min_ne_no' : Ext.getCmp("min_ne_no_car_s").getValue(),
			'mac_address' : Ext.getCmp("mac_address_s").getValue(),
			'ne_no' : Ext.getCmp("ne_no_s").getValue(),
			'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
			'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			start:0,
			limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
}

function resetForm(){
//			 Ext.getCmp("company_name_s").setValue();
	 		 Ext.getCmp("device_type_id_s").setValue();
			 Ext.getCmp("s1_company_id").setValue();
			 Ext.getCmp("ne_no_s").setValue();		 
			 Ext.getCmp("tariff_package_s").setValue();
			 Ext.getCmp("online_status_s").setValue();
			 Ext.getCmp("device_status_s").setValue();
//			 Ext.getCmp("isQueryChildren").setValue(true);不参与重置
}
