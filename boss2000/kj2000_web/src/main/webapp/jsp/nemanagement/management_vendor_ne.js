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
var grid_btn_area_arr=[];
var edit_btn_id=109;
var edit_btn_ne_info_arr=[];
var is_have_base_info = true;
var is_have_manage_info = false;
var is_have_position_info = true;//可见
var treeSearch = "vendor";
var provinceId='';
var cityId='';
var regionId='';

var getEditBtnNeInfoArr = function(){
	if(edit_btn_ne_info_arr.length<1){
		Ext.Ajax.request({
			async: false,
			  url : webPath + 'plat/platResource_findResourceSys.action?resourceid='+edit_btn_id,
			  success : function(response, options) {
		            var editbtnresponseArray = Ext.util.JSON.decode(response.responseText);
		            var editbtnjsondata = editbtnresponseArray.data;
			        var editbtnlength =  editbtnjsondata.length;
			        if(editbtnlength >0){
			        	for (var k = 0;k < editbtnlength ;k++) {
			        		  var editbtn = editbtnjsondata[k];
			        		  var editbtnUrl = editbtn.resourceurl;
			        		  if(!editbtnUrl){
			        			  continue;
			        		  };
			        		  edit_btn_ne_info_arr.push(editbtnUrl);
//			        		  if(editbtnUrl=='ne_base_info_tab'){
//			        			 is_have_base_info = true;
//			        		  }else  
			        		  if(editbtnUrl=='ne_management_info_tab'){
			        			  is_have_manage_info = true;
			        		  }
//			        		  else  if(editbtnUrl=='ne_position_info_tab'){
//			        			  is_have_position_info = true;
//			        		  }  
			        	}
			        }
		      }
		
		});
		
	}
};


var arr_b = [ {
		name : 'ne_id'
	}, {
		name : 'ne_no'// SN码
	}, {
		name : 'company_id'// 所属组织province_company_name
	}, {
		name : 'province_company_name'// 所属组织
	}, {
		name : 'province_company_code'// 一级组织编码
	}, {
		name : 'company_name'// 所属组织
	}, {
		name : 'device_name'
	}, {
		name : 'manager'
	}, {
		name : 'manager_phone'
	}, {
		name : 'online_status'
	}, {
		name : 'tariff_package_id'
	}, {
		name : 'device_status'
	}, {
		name : 'device_report'
	}, {
		name : 'report_name'
	}, {
		name : 'payment_type'
	},{
		name : 'send_report_type'
	}, {
		name : 'is_report_visible'
	}, {
		name : 'report_delaysecond'
	}, {
		name : 'on_time'
	}, {
		name : 'off_time'
	}, {
		name : 'mac_address'
	}, {
		name : 'ne_simcard_no'// 2G卡号
	}, {
		name : 'device_iccid'
	}, {
		name : 'ne_imei'
	}, {
		name : 'remark'//备注
	} ];
var arr_p = [
	{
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
		name:'handle_mode'
	},{
		name:'expiry_date'
	},{
		name:'rent_start_date'
	},{
		name:'validity_period'
	},{
		name:'rent_status'
	},{
		name:'recharge_insepect_count'
	},{
		name:'inspected_count'
	},{
		name:'validity_inspected_count'
	}];
var arr_m = [
    {
    	name:'netype_group'
    },
    {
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
	},{
		name : 'report_source'
	},{
		name : 'daily_each_check_count'
	},  {
		name : 'user_register_ver'
	} ];
var info_arr = function(){
	getEditBtnNeInfoArr();
	var arr=[];
	if(is_have_base_info){
		Array.prototype.push.apply(arr,arr_b);
	}
	if(is_have_manage_info){
		Array.prototype.push.apply(arr,arr_m);
	}
	if(is_have_position_info){
		Array.prototype.push.apply(arr,arr_p);
	}
	return arr;
};


var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findCarNeInfo.action'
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
	var scene1_id=Ext.getCmp("scene1_id_s").getValue();
	var netype_group=Ext.getCmp("netype_group_s").getValue();
	var device_status = Ext.getCmp("device_status_s").getValue();
	var online_status = Ext.getCmp("online_status_s").getValue();
	if(online_status=='-1'){
		online_status='';
	}
	if(scene1_id=='0'){
		scene1_id='';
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
		'netype_group':netype_group,
		'scene1_id':scene1_id,
		'device_type_id':device_type_id,
		'device_status':device_status,
		'online_status':online_status,
		'tariff_package_id':tariff_package_id,
		'nextPageType':nextPageType,
		'isQueryChildren':_isQueryChildren,
		'treeSearch':treeSearch,
		'startDate' :  Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
		'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
		start:0,
		limit:page_size
	};
	if(activeTabId=='tab_area'){
		if(isNodeChecked){
			var province_id='';
			var city_id='';
			var region_id='';
			if(nodeType==1){//省
				province_id=nodeId;
			}else if(nodeType==2){
				city_id=nodeId;
				var proNode = node.parentNode;
				province_id=proNode.id;
			}else if(nodeType==3){
				region_id=nodeId;
				var cityNode = node.parentNode;
				city_id=cityNode.id;
				var proNode = cityNode.parentNode;
				province_id=proNode.id;
			}
			provinceId=province_id;
			cityId=city_id;
			regionId=region_id;
			choiceStore_car.baseParams.province_id=province_id;
			choiceStore_car.baseParams.city_id=city_id;
			choiceStore_car.baseParams.region_id=region_id;
		}
	}else if(activeTabId=='tab_vendor'){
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
        			header : "客户编码",
        			width : 80,
        			dataIndex : 'province_company_code'
        		},{
        			header : "所属组织",
        			width : 160,
        			dataIndex : 'company_name'
        		},  {
        			header : "SN码",
        			width : 110,
        			dataIndex : 'ne_no'
        		},{
        			header : "别名",
        			width :160,
        			dataIndex : 'device_name'
        		},{
        			header : "管理人",
        			width : 70,
        			dataIndex : 'manager'
        		}, {
        			header : "管理人联系方式",
        			width : 100,
        			dataIndex : 'manager_phone'
        		}, {
        			header : "在线状态",
        			width : 70,
        			renderer:online_status_render,
        			dataIndex : 'online_status'
        		}, {
        			header : "套餐",
        			width :130,
        			renderer:tariff_package_render,
        			dataIndex : 'tariff_package_id'
        		},{
        			header : "激活状态",
        			width : 60,
        			renderer : device_status_render,
        			dataIndex : 'device_status'//0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货
        		}, {
        			header : "报告版本",
        			width : 100,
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
        			header : "延迟推送(秒)",
        			width : 80,
        			hidden : true,
        			dataIndex : 'report_delaysecond'
        		},{
        			header : "是否推送报告",
        			width : 80,
        			hidden : true,
        			dataIndex : 'send_report_type'
        		},{
        			header : "移动端可查看",
        			width : 80,
        			hidden : true,
        			dataIndex : 'is_report_visible'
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
        			header : "MAC地址",
        			width : 120,
        			dataIndex : 'mac_address'//
        		},{
        			header : "2G卡号",
        			width : 80,
        			hidden : true,
        			dataIndex : 'ne_simcard_no'
        		}, {
        			header : "4G卡号",
        			width : 80,
//        			hidden : true,
        			dataIndex : 'device_iccid'
        		}, {
        			header : "4G-IMEI",
        			width : 120,
//        			hidden : true,
        			dataIndex : 'ne_imei',//4G-IMEI
        		
        		}, {
        			header : "备注",
        			width :150,
        			dataIndex : 'remark'//备注
        		}];
var columnMode_m=[
                  
				{
					header : "设备大类",
					width : 90,
//					hidden:true,
					dataIndex : 'netype_group',
					renderer:netype_group_renderer
				},{
        			header : "型号",
        			width : 50,
//        			renderer:device_type_render,
        			dataIndex : 'kj_device_type'
        			
        		}, {
        			header : "类型",
        			width : 50,
        			renderer:device_type_render,
        			dataIndex : 'device_type'//1 大机器 2 桌面机 10:长连接
        			
        		}, {
        			header : "版本",
        			width : 50,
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
        			header : "报告来源",
        			width : 80,
        			hidden : true,
        			renderer:report_source_renderer,
        			dataIndex : 'report_source'
        		},{
        			header : "每天每人容许检测次数",
        			width : 130,
        			hidden : true,
        			dataIndex : 'daily_each_check_count'
        		},{
        			header : "用户注册版本",
        			width : 130,
        			hidden : true,
        			dataIndex : 'user_register_ver',
        			renderer:user_register_ver_renderer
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
        		}*/];
var columnMode_p=[
        		{
        			header : "省",
        			width :50,
        			renderer:province_render,
        			dataIndex : 'province_id'
        		}, {
        			header : "市",
        			width :80,
        			renderer:city_render,
        			dataIndex : 'city_id'
        		}, {
        			header : "区",
        			width :70,
        			renderer:region_render,
        			dataIndex : 'region_id'
        		},{
        			header : "设备所在地",
        			width : 100,
        			dataIndex : 'address'
        		}, {
        			header : "大场景",
        			width :80,
        			renderer:scene1_id_render,
        			dataIndex : 'scene1_id'
        		}, {
        			header : "小场景",
        			width :80,
        			renderer:scene2_id_render,
        			dataIndex : 'scene2_id'
        		}, {
        			header : "场景照片1",
        			width :80,
        			hideLabel :true,
        			hidden :true,
        			renderer:function(v) { 
                        return "<span style='margin-right:10px'><a target='_blank' href='"+v+"'>查看</a></span>"; 
                    },
        			dataIndex : 'scene_main_img_url'
        		}, {
        			header : "场景照片2",
        			width :80,
        			hideLabel :true,
        			hidden :true,
        			renderer:function(v) { 
                        return "<span style='margin-right:10px'><a target='_blank' href='"+v+"'>查看</a></span>"; 
                    },
        			dataIndex : 'scene_front_img_url'
        		}, {
        			header : "场景照片3",
        			width :80,
        			hideLabel :true,
        			hidden :true,
        			renderer:function(v) { 
                        return "<span style='margin-right:10px'><a target='_blank' href='"+v+"'>查看</a></span>"; 
                    },
        			dataIndex : 'scene_side_img_url'
        		}  ,  {
        			header : "经度",
        			width :100,
        			hideLabel :true,
        			hidden :true,
        			dataIndex : 'gps_lon'//经度
        		}, {
        			header : "纬度",
        			width :100,
        			hideLabel :true,
        			hidden :true,
        			dataIndex : 'gps_lat'//纬度
        		},{
        			header : "业务模式",
        			width :80,
        			renderer:handle_mode_renderer,
        			dataIndex : 'handle_mode'
        		},{
        			header : "设备开始期",
        			width :120,
        			hidden :true,
        			renderer: function(val) {
        				if(val){
        					 return new Date(val.time).format("Y-m-d H:i:s");
        				}
        			   return '';
        			},
        			dataIndex : 'rent_start_date'//纬度
        		} ,{
        			header : "设备截止期",
        			width :120,
        			hidden :true,
        			renderer: function(val) {
        				if(val){
        					 return new Date(val.time).format("Y-m-d H:i:s");
        				}
        			   return '';
        			},
        			dataIndex : 'expiry_date'//纬度
        		},{
	          		header : "有效期",
	          		dataIndex : 'validity_period',
	          		width : 230,
	          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
	        			var start_date = cellmeta.json.rent_start_date;
	        			var end_date = cellmeta.json.expiry_date;
	        			var validity_time = '';
	        			if(start_date){
	        				validity_time = new Date(start_date.time).format("Y-m-d H:i:s");
	        			}
	        			
	        			if(end_date){
	        				validity_time= (validity_time+'至');
	        				validity_time = validity_time+ new Date(end_date.time).format("Y-m-d H:i:s");
	        			}
	        			return validity_time;
	        		}
	          	}, {
        			header : "租赁状态",
        			width :80,
        			renderer:rent_status_renderer,
        			dataIndex : 'rent_status'
        		}, {
        			header : "套餐次数",
        			width :100,
        			hidden :true,
        			dataIndex : 'recharge_insepect_count'//纬度
        		}, {
        			header : "已用次数",
        			width :100,
        			hidden :true,
        			dataIndex : 'inspected_count'//纬度
        		}, {
        			header : "套餐剩余次数",
        			width :100,
        			dataIndex : 'validity_inspected_count',
        			renderer: function(value,record,cellmeta,rowIndex,columnIndex,store){
	          			var recharge_insepect_count = cellmeta.json.recharge_insepect_count;
	          			var inspected_count = cellmeta.json.inspected_count;
	          			if(!isBlank(inspected_count)&&!isBlank(recharge_insepect_count)){
	          				return recharge_insepect_count-inspected_count;
	          			}else if(!isBlank(recharge_insepect_count)){
	          				return recharge_insepect_count;
	          			}else if(!isBlank(inspected_count)){
	          				return '0';
	          			};
	          			return '';
	          		}
        		}];

var getColumnMode = function(){
	var arr = [selectModelForChoice_car];
	if(is_have_base_info){
		Array.prototype.push.apply(arr,columnMode_b);
	}
	
	if(is_have_manage_info){
		Array.prototype.push.apply(arr,columnMode_m);
	}
	if(is_have_position_info){
		Array.prototype.push.apply(arr,columnMode_p);
	}
	return arr;
};
var checkModelForChoice_car = new Ext.grid.ColumnModel(getColumnMode());


var edit_package_and_report_btn=new Ext.Button(
		{
			text : '套餐和报告',
//			type : 'button',
			iconCls :'silk-application-edit',
			hidden:true,
			id : 'edit_package_and_report_btn',
			handler : function(item) {
					var selArray = selectModelForChoice_car.getSelections();
					if (selArray.length>0 ) {
						edit_package_and_report_win.init(selArray,'return');
						edit_package_and_report_win.show();
					} else {
						Ext.Msg.alert('警告', '请选择最少1条数据！');
					}
			}
		});


var edit_ne_btn=new Ext.Button(
		{
			text : '修改',
//			type : 'button',
			iconCls :'editicon',
			hidden:true,
			id : 'edit_ne_btn',
			handler : function(item) {
					var selArray = selectModelForChoice_car.getSelections();
					if (selArray.length == 1) {
						if(edit_btn_id==''){
							Ext.Msg.alert('警告', '无此权限');
							return;
						}		
//						getEditBtnNeInfoArr();
						console.log(selectModelForChoice_car.getSelected());
						management_win.init( selectModelForChoice_car.getSelected(),'modify',edit_btn_ne_info_arr);
						management_win.show();
					} else {
						Ext.Msg.alert('警告', '请选择1条数据！');
					}
			}
		});
var export_button1= new Ext.Button({
	text : '导出',
	type : 'button',
	hidden:true,
	iconCls :'exporticon',
	id : 'export_button1',
	handler : function(item) {
		var count=choiceTable_car.getStore().getCount();
		if(count<1){
			Ext.Msg.alert('提示', '无数据');
			return;
		}
		var param = choiceStore_car.baseParams;
		var url =  webPath + 'mgr/device_exportExcelNe.action?';
		for(name in param){
			url = url+'&'+name+"="+encodeURIComponent(param[name]);
		}
		window.location.href = url;
	}
});
var export_button2= new Ext.Button({
	text : '导出',
	type : 'button',
	hidden:true,
	iconCls :'exporticon',
	id : 'export_button2',
	handler : function(item) {
		var count=choiceTable_car.getStore().getCount();
		if(count<1){
			Ext.Msg.alert('提示', '无数据');
			return;
		}
		var param = choiceStore_car.baseParams;
		var url =  webPath + 'mgr/device_exportExcelNe.action?';
		for(name in param){
			url = url+'&'+name+"="+encodeURIComponent(param[name]);
		}
		window.location.href = url;
	}
});
var reverse_button= new Ext.Button({
	text : '分销',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'reverse_button',
	handler : function(item) {
		Ext.Msg.confirm("注意：","设备分销前需结清财务事项,分销后套餐不会改变", function(btn) {
			if(btn!="yes"){
				return;
			}
			var selArray = selectModelForChoice_car.getSelections();
			var rowcnt = selArray.length;
			if ( rowcnt>0) {
				var ne_no_batch='';//= selArray[0].get('ne_no') ;
				var ne_id_batch='';// = selArray[0].get('ne_id') ;
				var _company_name_batch='';
				var _company_id_batch='';
				for(var i =0; i <rowcnt; i++){
					ne_no_batch= ne_no_batch + ","+ selArray[i].get('ne_no');//终端编号
					ne_id_batch= ne_id_batch + ','+ selArray[i].get('ne_id') ;//终端id
					var _company_name = selArray[i].get('company_name');
					var _company_id = selArray[i].get('company_id');
					_company_name_batch=_company_name;
					_company_id_batch=_company_id_batch+","+_company_id;
				}
				
				if(ne_no_batch==''){
					Ext.Msg.alert('错误', '未选择设备，无法分销！');
					return;
				}else
				{
					ne_no_batch= ne_no_batch.substring(1);
					ne_id_batch= ne_id_batch.substring(1);
					_company_name_batch=_company_name_batch.substring(1);
					_company_id_batch=_company_id_batch.substring(1);
					
//					Ext.getCmp('attention').setValue("支持将本级和本级向下任意级别客户的设备分销转到本级以下的任意客户。分销前需结清财务事项。选择分销后，客户“A”名下的设备“X”归属变更到新客户“B”名下，设备“X”的历史报告和历史收入还将保留在原客户“A”名下。设备“X”在新客户“B”名下需要重新激活设备才可投入使用，设备“X”新产生的报告和收入会记录在新客户“B”名下，和原客户“A”无关。分销操作无法将设备转移到您自己的名下。");
					
				}
				management_reverse_win.init(ne_no_batch,ne_id_batch,_company_name_batch,_company_id_batch);
				management_reverse_win.show();
			} else {
				Ext.Msg.alert('警告', '请选择最少1条数据分销！');
			}
		});
	}
});
var return_ne_btn = new Ext.Button({
	text : '退货',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'return_ne_btn',
	handler : function(item) {
		Ext.Msg.confirm("注意：","设备退货前需结清财务事项,退货后套餐不会改变", function(btn) {
			if(btn!="yes"){
				return;
			}
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length>0 ) {
				var ne_ids='';
				var ne_nos='';
				var name = '';
				var cid='';
				var cname=selArray[0].data.company_name;
				cid=selArray[0].data.company_id;
				if(selArray.length>1){
					
					for(var i=0;i<selArray.length;i++){
						if(i==0){
							ne_ids =ne_ids+selArray[i].data.ne_id;
							ne_nos = ne_nos+selArray[i].data.ne_no;
							name = selArray[i].data.device_name;
						}else{
							ne_ids =ne_ids+','+selArray[i].data.ne_id;
							ne_nos = ne_nos+','+selArray[i].data.ne_no;
							name =name+','+ selArray[i].data.device_name;
						}
					}
				}else{
					ne_nos=selArray[0].data.ne_no;
					ne_ids=selArray[0].data.ne_id;
					name=selArray[0].data.device_name;
				}
				
				management_return_win.init(ne_ids,ne_nos,name,cname,cid,'return');
				management_return_win.show();
			} else {
				Ext.Msg.alert('警告', '请选择最少1条数据！');
			}
		});
	}
});

var reactive_ne_btn = new Ext.Button({
	text : '取消激活',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'reactive_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				if(selArray[0].data.device_status=2){
					
						Ext.Msg.confirm('注意', "该设备仅修改激活状态", function(btn) {
							if(btn!="yes"){
								return;
							}
							var record = choiceTable_car.getSelectionModel().getSelected();
							Ext.Ajax.request({
								url : webPath+'mgr/device_setNeActiveStatus.action',
								params : {'ne_id' : record.data.ne_id},
								success : function(request,options) {
									var json = Ext.util.JSON.decode(request.responseText);
									Ext.Msg.alert('提示', json.msg);	
									reloadDataBySearch();
								},
								failure : function() {
									Ext.Msg.show({
										title : '错误提示',
										msg : '去激活时发生错误!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
						});
					
					
				}else{
					Ext.Msg.alert('警告', '该设备未激活！');
				}
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});


var active_ne_btn = new Ext.Button({
	text : '激活',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'active_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				if(selArray[0].data.device_status!=2){
					if(isBlank(selArray[0].data.tariff_package_id)){
						Ext.Msg.alert('注意', "该设备无套餐，激活时设置默认套餐为19.9元,如需更改套餐，请联系康加商务", function(btn) {
							if(btn!="ok"){
								return;
							}
							management_active_win.init( selectModelForChoice_car.getSelected(),'active');
							management_active_win.show();
						});
					}else{
						management_active_win.init( selectModelForChoice_car.getSelected(),'active');
						management_active_win.show();
					}
					
				}else{
					Ext.Msg.alert('警告', '该设备已激活！');
				}
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});
var control_ne_btn= new Ext.Button({
	text : '定时开关机',
	type : 'button',
	hidden:true,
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

//###################批量业务########################//
var model_ne_btn= new Ext.Button({
	text : '批量业务',
	type : 'button',
	hidden:true,
	iconCls :'exporticon',
	id : 'model_ne_btn',
	handler : function(item) {
//		var selArray = selectModelForChoice_car.getSelections();
		management_model_win.init([],'mode');
		management_model_win.show();
	}
});

//###################批量导入########################//
var batch_import_btn= new Ext.Button({
	text : '批量导入',
	type : 'button',
	hidden:true,
	iconCls :'exporticon',
	id : 'batch_import_btn',
	handler : function(item) {
//		var selArray = selectModelForChoice_car.getSelections();
		management_batch_import_win.init([],'mode');
		management_batch_import_win.show();
	}
});

//###########################################//

//###################设备信息########################//
var info_ne_btn= new Ext.Button({
	text : '设备详情',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'info_ne_btn',
	handler : function(item) {
		var selArray = selectModelForChoice_car.getSelections();
		if (selArray.length == 1) {
			management_info_win.init( selectModelForChoice_car.getSelected(),'info',edit_btn_ne_info_arr);
			management_info_win.show();
		} else {
			Ext.Msg.alert('警告', '请选择1条数据！');
		}
	}
});
//###########################################//


var restart_ne_btn = new Ext.Button({
	text : '重启',
	type : 'button',
	hidden:true,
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


var ping_ne_btn= new Ext.Button({
	text : '在线检测',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'ping_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				management_ping_win.init( selectModelForChoice_car.getSelected());
				management_ping_win.show();
//				openWindowResizable(500,350);
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});
/** 
 * 打开一个居中的窗口，可变大小 
 * @param pageUrl url链接 
 * @param innerWidth 长度，不带px 
 * @param innerHeight 宽度，不带px 
 */  
function openWindowResizable( innerWidth, innerHeight){  
    var screenWidth = (screen.availWidth - innerWidth)/2;  
    var screenHeight = (screen.availHeight - innerHeight)/2;
    window.open('management_ne_ping_panel.html', "设备离在线检测", "left=" + screenWidth + ",top=" + screenHeight +",width=" + innerWidth + ",height=" + innerHeight + ",resizable=yes,scrollbars=no,status=no,toolbar=no,menubar=no,location=no");  
};

var replace_ne_btn = new Ext.Button({
	text : '换货',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'replace_ne_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				management_replace_win.init( selectModelForChoice_car.getSelected(),'replace');
				management_replace_win.show();
			} else {
				Ext.Msg.alert('警告', '请选择1条数据！');
			}
	}
});

var destroy_btn =new Ext.Button({
	text : '销毁',
	type : 'button',
	hidden:true,
	iconCls :'silk-delete',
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
	hidden:true,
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
var entrust_lease_btn = new Ext.Button({
	text : '委托租赁',
	type : 'button',
	hidden:true,
	iconCls :'silk-add',
	id : 'entrust_lease_btn',
	handler : function(item) {
			var selArray = selectModelForChoice_car.getSelections();
			if (selArray.length == 1 ) {
				var record = selArray[0];
				var _rent_status = record.data.rent_status;
				if(_rent_status && "0"!=_rent_status){
					Ext.Msg.alert('警告', '处于租赁状态的设备无法二次委托租赁！');
					return;
				}
				Ext.Msg.confirm('注意', "委托租赁后，该设备会转移到租赁列表之中，产生的运营数据无法在名下查看", function(btn) {
					if(btn!="yes"){
						return;
					}
					Ext.Ajax.request({
						url : webPath+'mgr/device_entrustLease.action',
						params : {'ne_id' : record.data.ne_id},
						success : function(request,options) {
							var json = Ext.util.JSON.decode(request.responseText);
							Ext.Msg.alert('提示', json.msg);	
							reloadDataBySearch();
						},
						failure : function() {
							Ext.Msg.show({
								title : '错误提示',
								msg : '操作发生错误!',
								buttons : Ext.Msg.OK,
								icon : Ext.Msg.ERROR
							});
							reloadDataBySearch();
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
    items: ['-',edit_ne_btn,edit_package_and_report_btn,
            export_button1,
            export_button2,
            reverse_button,
            return_ne_btn,
            active_ne_btn,
            control_ne_btn,
            restart_ne_btn,
            replace_ne_btn,
            reactive_ne_btn,
            destroy_btn,
            log_btn,
            entrust_lease_btn,
            ping_ne_btn,
            model_ne_btn,
            info_ne_btn,
            batch_import_btn
            ]  
});  


var scene2_combo = new Ext.form.ComboBox({
	triggerAction : "all",
	lazyRender :true,
	store : new Ext.data.SimpleStore({
		fields : [ 'id', 'name' ],
		data : []
	}),
	editable : false,
	
	labelWidth : 80,
	id : 'scene2_id_s',
	fieldLabel : '小场景',
	width : 100,
	displayField : "name",
	valueField : "id",
	mode : "local",
	emptyText : "请选择",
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
        columns: 19,   
        collapsible : true,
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
      			new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getNetypeGroupData()
					}),
					editable : false,
					labelWidth : 80,
					id : 'netype_group_s',
					width : 90,
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value:'',//默认值
					emptyText : "设备大类"
				}), 
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheScene1Data()
					}),
					editable : false,
					labelWidth : 80,
					
					id : 'scene1_id_s',
					fieldLabel : '场景',
					width : 80,
					displayField : "name",
					valueField : "id",
					mode : "local",
					value:'',//默认值
					emptyText : "大场景",
					listeners : {
					     select : function(combo, record, index) {
					    	 scene2_combo.clearValue();
					    	 var arr = getCacheScene2Data(record.data.id);
					    	 scene2_combo.store.loadData(arr);
					     }
					}
				}),
				new Ext.form.ComboBox({
					id : 'device_status_s',
					width : 75,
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
//					value:'',//默认值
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
					labelWidth : 70,
					id : 'online_status_s',
					fieldLabel : '在线状态:',
					width : 85,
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
					emptyText : "运营模式"
				}),
				new Ext.form.DateField({
					id : "starttime",
					hidden:true,
					format: 'Y-m-d H:i:s',
					emptyText : '激活开始时间',
					listeners: {
					change: function() {
						var nps = Ext.getCmp("starttime").getValue();
						var nps1 = new Date(nps).getTime();
				
						var npse = Ext.getCmp("endtime").getValue();
						var npse1 = new Date(npse).getTime();
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = nps.setDate(nps.getDate() + 1);
							var nps3 = new Date(nps2).format("Y-m-d H:i:s");
							Ext.getCmp("endtime").setValue(nps3);
						}
					}
				}
				}),
				new Ext.form.DateField({
					id : "endtime",
					format: 'Y-m-d H:i:s',
					hidden:true,
					emptyText : '激活结束时间',
					listeners: {
					change: function() {
						var nps = Ext.getCmp("starttime").getValue();
						var nps1 = new Date(nps).getTime();
						var npse = Ext.getCmp("endtime").getValue();
						var npse1 = new Date(npse).getTime();
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = npse.setDate(npse.getDate() - 1);
							var nps3 = new Date(nps2).format("Y-m-d H:i:s");
							Ext.getCmp("starttime").setValue(nps3);
						}
					}
				}
				}),{
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'searchicon',
      				handler : function() {
      							nextPageType = 'search';
      							reloadDataBySearch();
      					   }
      			},{
      				text : '重置',
      				iconCls :'reloadicon',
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
	var scene1_id=Ext.getCmp("scene1_id_s").getValue();
	var netype_group=Ext.getCmp("netype_group_s").getValue();
	var device_status = Ext.getCmp("device_status_s").getValue();
	var online_status = Ext.getCmp("online_status_s").getValue();
	if(online_status=='-1'){
		online_status='';
	}
	
	if(scene1_id=='0'){
		scene1_id='';
	}
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
//	var scene2_id=Ext.getCmp("scene2_id_s").getValue();
//	if(scene2_id=='0'){
//		scene2_id='';
//	}
	var tariff_package_id = Ext.getCmp("tariff_package_s").getValue();
	if(tariff_package_id=='0'){
		tariff_package_id='';
	}
	choiceStore_car.baseParams={
//		'company_name':company_name,
		'lv1_company':s1_company,
		'company_id' :  car_company_id,
		'ne_no':ne_no,
		'device_type_id':device_type_id,
		'scene1_id':scene1_id,
		'device_status':device_status,
		'online_status':online_status,
		'tariff_package_id':tariff_package_id,
		'nextPageType':nextPageType,
		'isQueryChildren':_isQueryChildren,
		'treeSearch':treeSearch,
		'province_id':provinceId,
		'city_id':cityId,
		'netype_group':netype_group,
		'region_id': regionId,
		'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
		'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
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
			renderTo : 'managerCar_div',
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
var tab_area = new Ext.Panel({
	title : '区域列表',
	layout : 'fit',
	items : [area_vendor_tree],
	id : 'tab_area'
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
	items :  [tab_vendor,tab_area],
	listeners : {
		'tabchange' : function(tabPanel, newCard, oldCard) {
			if(newCard){
				var label = Ext.getCmp("isQueryChildrenLabel");
				var lv = Ext.getCmp("s1_company_id");
				lv.show();
				if (newCard.id == 'tab_area') {
					if(label){
						label.setText("包含自身：");
					}
					lv.show();
					choiceTable_car.doLayout();
					tree_tab_change_flag = 1;
					treeSearch='area';
					initParam();
					initButton(false);
				}else if(newCard.id=='tab_vendor'){
					if(label){
						label.setText("包含下级：");
					}
					lv.hide();
					tree_tab_change_flag = 2;
					treeSearch='vendor';
					initParam();
					initButton(true);
				}
			}
			
		}
		
	}
	
});
function showOrHideBtn(tab,arr,showAction){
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
	
};


function initButton(tab){
	if(tab){
		showOrHideBtn(tab_area,grid_btn_vendor_arr,true);
		showOrHideBtn(tab_vendor,grid_btn_area_arr,false);
	}else{
		showOrHideBtn(tab_area,grid_btn_vendor_arr,false);
		showOrHideBtn(tab_vendor,grid_btn_area_arr,true);
	}
};

function initParam(){
	provinceId='';
	cityId='';
	regionId='';
	//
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
			//'max_ne_no' : Ext.getCmp("max_ne_no_car_s").getValue(),
			'ne_no' : Ext.getCmp("ne_no_s").getValue(),
			//'owner_company' : Ext.getCmp("owner_company_car_s").getValue(),
			//'owner' : Ext.getCmp("owner_car_s").getValue(),
			//'create_user' : Ext.getCmp("create_user_car_s").getValue(),
			//'mount_user' : Ext.getCmp("mount_user_car_s").getValue(),
			//'starttime' : Ext.getCmp("car_starttime_s").getValue(),
			//'endtime' : Ext.getCmp("end_endtime_s").getValue(),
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
			 Ext.getCmp("scene1_id_s").setValue();
			 Ext.getCmp("netype_group_s").setValue();
//			 Ext.getCmp("scene2_id_s").setValue();
			 Ext.getCmp("tariff_package_s").setValue();
			 Ext.getCmp("online_status_s").setValue();
			 Ext.getCmp("device_status_s").setValue();
			 Ext.getCmp("starttime").setValue();
			 Ext.getCmp("endtime").setValue();
//			 Ext.getCmp("isQueryChildren").setValue(true);不参与重置
}




//================流转界面结束================
