var winwidth = 600; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var searchValue_org='';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  nextPageType ='';
var c_width = '';
var c_height = '';
var root_id='';
var root_name='';
var reverseNeNOs = "'aaa000aaa00'";
var target_company_id = -1;
var province_id='';
var city_id='';
var region_id='';
//**************add by nz*************//
var area_id='';
var area_name='';
var area_type ='';
var grid_btn_vendor_arr=[];
var grid_btn_area_arr=[];
var edit_btn_id=109;
var edit_btn_ne_info_arr=[];
var is_have_base_info = true;
var is_have_manage_info = false;
var is_have_position_info = true;//可见
function GetRequest() {   
	   var url = location.search; //获取url中"?"符后的字串   
	   var theRequest = new Object();   
	   if (url.indexOf("?") != -1) {   
	      var str = url.substr(1); 
	      strs = str.split("&");   
	      for(var i = 0; i < strs.length; i ++) {   
	         theRequest[strs[i].split("=")[0]]=unescape(strs[i].split("=")[1]);   
	      }   
	   }   
	   return theRequest;   
	}   

var Request = new Object();
Request = GetRequest();
var company_id = Request['company_id'];
var starttime = Request['startDate'];
var endtime = Request['endDate'];

var choiceStore_car = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findAreaFacility.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_id'
		}, {
			name : 'paytype'
		}, {
			name : 'company_name'
		},{
			name : 'device_id'
		},{
			name : 'sn_num'
		},{
			name : 'province'
		},{
			name : 'city'
		},{
			name : 'region'
		}, {
			name : 'alias'
		},  {
			name : 'pay_type'
		},  {
			name : 'province_company_name'
		},  {
			name : 'province_company_code'
		},  {
			name : 'pay_day'
		},{
			name : 'pay_sum'
		}, {
			name : 'pay_count'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
  	  /*selectModelForChoice_stat,*/
  	  	{
	  			header : "组织Id",
	  			width : 200,
	  			dataIndex : 'company_id',
	  			hidden : true
  	  	},{
  			header : "时间",
  			width : 200,
  			dataIndex : 'pay_day',
  			hidden : true
	  	},{
	  			header : "支付Id",
	  			width : 200,
	  			dataIndex : 'paytype',
	  			hidden : true
  	  	},{
 			header : "省",
 			width : 80,
 			dataIndex : 'province'
 		},{
 			header : "市",
 			width : 80,
 			dataIndex : 'city'
 		},{
 			header : "区",
 			width : 80,
 			dataIndex : 'region'
 		},{
 			header : "一级组织",
 			width : 200,
 			dataIndex : 'province_company_name'
 		},{
 			header : "客户编码",
 			width : 80,
 			dataIndex : 'province_company_code'
 		},{
 			header : "组织",
 			width : 200,
 			dataIndex : 'company_name'
 		},{
	  			header : "设备Id",
	  			width : 200,
	  			dataIndex : 'device_id',
	  			hidden : true
  	  	},{
 			header : "SN码",
 			width : 150,
 			dataIndex : 'sn_num',
 			renderer : function (sn_num, cellmeta, record, rowIndex, columnIndex, store) { //拿到当前物流单号 
				var id = record.data['device_id'];//在此处你可以拿到当前store中任何数据 
				return "<a href='javascript:void(0)' color = 'blue' onclick='getLogisInfo("+id+")'>"+sn_num+"</a>" 
				//如果添加按钮可以这样 // return "<input type='button' value='跟踪物流' onclick='getLogisInfo("+trackingid+")'>" },
			}
 		}, {
 			header : "别名",
 			width : 160,
 			dataIndex : 'alias',
 		}, {
 			header : "支付方式",
 			width : 100,
 			dataIndex : 'pay_type',
			renderer :pay_type_renderer
 		}, {
 			header : "金额",
 			width : 100,
 			dataIndex : 'pay_sum'
 		}, {
 			header : "订单数量",
 			width : 100,
 			dataIndex : 'pay_count'
 		}
 		]);

	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();

	var choiceTable_stat = new Ext.grid.GridPanel(
			{   
				
					
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_car,
				tbar : [
					new Ext.form.Label({
					text : ' 包含自身:',
				}),	
						isQueryChildrenCheckBox,
//				        new Ext.form.Label({
//		      				text : 'SN/别名'
//		      			}),
						new Ext.form.TextField({
		 					id:"s1_company_id",
		 					width:120,
		 					emptyText:"一级组织"
		 				}),
		      			new Ext.form.TextField({
		      				id : "sn_num_s",
		      				width : 120,
		      				emptyText : '别名/SN'
		      			}), 
//		      			new Ext.form.Label({
//		      				text : '组织'
//		      			}),
		      			new Ext.form.TextField({
		      				id : "company_name_s",
		      				width : 150,
		      				emptyText : '组织'
		      			}), 
//		      			new Ext.form.Label({
//							text : '支付方式:'
//						}),
						new Ext.form.ComboBox({
							id : 'pay_type_s',
							width : 80,
							xtype : 'combo',
							name : 'track_time',
							anchor : '100%',
							emptyText : '支付方式',
							mode : 'local',
							value : '',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '1', '现金支付' ],[ '2', '限时免费' ], [ '3', '口令支付' ], [ '4', '首次免费' ], [ '5', '支付宝支付' ], [ '6', '康加年卡' ] ]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
							listeners : {
									'select' : function (obj,  record,  index ){	

									} 
								} 
						}),
						new Ext.form.TextField({
		      				id : "sn_num_endPrice",
		      				width : 60,
		      				emptyText : '最大金额',
		      				listeners: {
								change: function() {
									var endPrice = Ext.getCmp("sn_num_endPrice").getValue();
									var msgPrice =  /^\d+(\.\d+)?$/;
									if (!msgPrice.exec(endPrice) && endPrice != "") {
										Ext.getCmp("sn_num_endPrice").setValue();
										Ext.Msg.alert("提示", "请输入正确的数字格式");
					                }
								}
							}
		      			}),
//						new Ext.form.Label({
//							text : '支付时间:'
//						}),
						new Ext.form.DateField({
							id : "s_starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: currentTime,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("e_endtime").getValue();
								var npse1 = new Date(npse).getTime();
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("e_endtime").setValue(nps3);
								}
								
							}
						}
						}),
						new Ext.form.DateField({
							id : "e_endtime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间',
							/*value: new Date(),*/
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("e_endtime").getValue();
								var npse1 = new Date(npse).getTime();
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("s_starttime").setValue(nps3);
								}
								
							}
						}
						}),{
							text : '查询',
							id:'searchbtn',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadDataBySearch();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						} ,'-',{
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = choiceStore_car.baseParams;
								
								var url =  webPath + 'mgr/statMrg_findAreaFacilityDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
							}
						},  '-'],
				 bbar : 
				        new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_car,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录",
						
					}),
					
				     
					
					
					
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
                  t.filter.filter(t.getValue().trim());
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
	    text : "全国" ,
	    	expanded :true
	});  

	var tree_area_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'plat/area_loadAreasTree.action'//,
//	    loaded: true,
	});  
	tree_area_loader.on("beforeload", function(loader, node) {  
		tree_area_loader.baseParams.area_id = node.id;  
	});  
	tree_area_loader.on("load",function(loader,node){
		if(node.getDepth()==0){
			area_vendor_tree.fireEvent('click',node);
		}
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
	   reloadDataByNode(node);
});	
area_vendor_tree.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
	
});	
function reloadDataBySearch(){
	var company_name = Ext.getCmp("company_name_s").getValue();
	var snNum = Ext.getCmp("sn_num_s").getValue();
	var payType = Ext.getCmp("pay_type_s").getValue();
	var s1_company = Ext.getCmp("s1_company_id").getValue();
	choiceStore_car.baseParams={
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'nextPageType' : nextPageType,
			'lv1_company':s1_company,
			'company_name':company_name,
			'snNum' : snNum,
			'payType' : payType,
			'endPrice' : Ext.getCmp("sn_num_endPrice").getValue(),
			'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
			'province_id':province_id,
			'city_id':city_id,
			'region_id':region_id,
			start:0,
			limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car,true);
//	choiceStore_car.load({});
}

function reloadDataByNode(node){
	
	var nodeId = '';
	var nodeType = '';
	var isNodeChecked=false;
	if(node){
		isNodeChecked = true;
		nodeId = node.id;
		nodeType=node.getDepth ();
	}
	var s1_company = Ext.getCmp("s1_company_id").getValue();
	var company_name = Ext.getCmp("company_name_s").getValue();
	var snNum = Ext.getCmp("sn_num_s").getValue();
	var payType = Ext.getCmp("pay_type_s").getValue();
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'lv1_company':s1_company,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'company_name':company_name,
			'snNum' : snNum,
			'payType' : payType,
			'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
			start:0,
			limit:page_size
	};
	
		if(isNodeChecked){
			province_id='';
			city_id='';
			region_id='';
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
			choiceStore_car.baseParams.province_id=province_id;
			choiceStore_car.baseParams.city_id=city_id;
			choiceStore_car.baseParams.region_id=region_id;
		}

	
		limitQuery('searchbtn',choiceStore_car,true);
//	choiceStore_car.load({});
}
///==============tree_area树结束================

var bbarStore = function(){
	 var param = choiceStore_car.baseParams;
		var data = "";
			for(name in param){
				if(data == ""){
					data +=name+"="+encodeURIComponent(param[name]);
				}else{
					data += '&'+name+"="+encodeURIComponent(param[name]);
				}
				
			}
		$.ajax({
			type : 'POST',
			url : webPath+'mgr/statMrg_findAreaFacilitySum.action',
			data : data,
			   dataType : "json", // 返回的数据类型，设置为JSONP方式
	           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
	           jsonpCallback: 'handleResponse', //设置回调函数名
			success : function(data) {
				var je = '';
				var dd = '';
				if(data.data[0] == null){
					je = 0;
					dd = 0;
				}else{
					je = data.data[0].priceSum  ;
					dd = data.data[0].countSum  ;
				}
				var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询金额总计：'+'<font size="2em" color="black">'+je+'</font>元,</font><font size="2em" color="black">'+'订单总计：'+'<font size="2em" color="black">'+dd+'</font>单。</font></div>';
				/*Ext.getCmp('mylabel1').setText('本次查询的汇总结果为：金额总计'+je+'元'+',订单总计'+dd+'单');*/
				 document.getElementById('mylabel1').innerHTML =tj;
				 limitQueryFlag=true;
			},
			error : function(data){
				limitQueryFlag=true;
			}
			
		});
};
function reloadDataInit(){
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'company_name':company_name,
			'snNum' : snNum,
			'payType' : payType,
			'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
			start:0,
			limit:page_size
	 };
//	 choiceStore_car.load({});
	limitQuery('searchbtn',choiceStore_car,true);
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
			items : [{
				region : 'west',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [area_vendor_tree]
			}
			, {region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_stat  ]
			},{region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html:"查询金额订单数汇总"
				}]
		});
		
//		console.log(car_company_name+"--"+car_company_id);
		Ext.Ajax.request({
	    	url :webPath+'mgr/orgUser_loadCompanyInfo.action',
	    	success:function(request,options){
	    		var json = Ext.util.JSON.decode(request.responseText);
	    		root_id =json.orgId;
	    		root_name = json.orgName;
	    	}
	    });
		
});


function resetForm(){
			 Ext.getCmp("company_name_s").setValue();
			 Ext.getCmp("sn_num_s").setValue();
			 Ext.getCmp("pay_type_s").setValue();
			 Ext.getCmp("s_starttime").setValue(currentTime);
			 Ext.getCmp("e_endtime").setValue();
			 Ext.getCmp("sn_num_endPrice").setValue();
}
