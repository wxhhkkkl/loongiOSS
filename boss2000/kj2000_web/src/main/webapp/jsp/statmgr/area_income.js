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
		url : webPath + 'mgr/statMrg_findAreaSum.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [
		{
			name : 'province'
		},
		{
			name : 'city'
		},
		{
			name : 'region'
		},
		{
			name : 'company_id'
		}, {
			name : 'company_name'
		},{
			name : 'company_name_lv1'
		},{
			name : 'province_company_code'
		},
		{
			name : 'device_cnt'
		}, 
		{
			name : 'inspect_count'
		},{
			name : 'valid_inspect_count'
		}, {
			name : 'wxpay_count'
		}, {
			name : 'pay_count2'//首次免费
		}, {
			name : 'pay_count3'//口令次数
		}, {
			name : 'pay_count4'//年卡次数
		}, {
			name : 'pay_sum'
		}, {
			name : 'output'
		}, {
			name : 'trans'
		}, {
			name : 'singlePrice'
		}, {
			name : 'check_day_count'
		}
	])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
		{
			header : "省",
			width : 80,
			dataIndex : 'province'
		},
		{
			header : "市",
			width : 80,
			dataIndex : 'city'
		},{
			header : "组织Id",
			width : 120,
			dataIndex : 'company_id',
			hidden : true
		}, {
			header : "一级组织",
			width : 180,
			dataIndex : 'company_name_lv1'
		}, {
			header : "客户编码",
			width : 80,
			dataIndex : 'province_company_code'
		},{
			header : "组织",
			width : 180,
			dataIndex : 'company_name'
		}, {
			header : "设备台数",
			width : 100,
			dataIndex : 'device_cnt',
		}, {
			header : "总检测数",
			width : 100,
			dataIndex : 'inspect_count',
		}, {
			header : "净检测数",
			width : 100,
			dataIndex : 'valid_inspect_count',
		}, {
			header : "现金支付数",
			width : 100,
			dataIndex : 'wxpay_count',
		}, {
			header : "免费支付数",
			width : 100,
			dataIndex : 'pay_count2',
		}, {
			header : "口令支付数",
			width : 100,
			dataIndex : 'pay_count3',
		}, {
			header : "年卡支付数",
			width : 100,
			dataIndex : 'pay_count4',
		}, {
			header : "支付金额",
			width : 100,
			dataIndex : 'pay_sum'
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
						new Ext.form.TextField({
		      				id : "company_name_s",
		      				width : 150,
		      				emptyText : '组织'
		      			}), 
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
								
								var url =  webPath + 'mgr/statMrg_findAreaSumDC.action?';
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
        emptyText:'快速检索区域/客户编码',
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
	choiceStore_car.baseParams={
			'nextPageType' : voltage_nextPageType,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'nextPageType' : nextPageType,
			'company_name':company_name,
			'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
			'province_id':province_id,
			'city_id':city_id,
			'region_id':region_id,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
			start:0,
			limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car,true);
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
	var company_name = Ext.getCmp("company_name_s").getValue();
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'company_name':company_name,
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
}
///==============tree_area树结束================
var bbarStore=function(){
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
        url : webPath+'mgr/statMrg_findAreaSumSummary.action',
        data : data,
        dataType : "json", // 返回的数据类型，设置为JSONP方式
        jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
        jsonpCallback: 'handleResponse', //设置回调函数名
        success : function(data) {
            var pc = '';
            var pn = '';
            if(data.data[0]==null){
                pn = 0;
                pc = 0;
            }else{
                pn = data.data[0].neCount;
                pc = data.data[0].paySum;
            }
            var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询设备总计：'+'<font size="2em" color="black">'+pn+'</font>台,</font><font size="2em" color="black">'+'支付金额总计：'+'<font size="2em" color="black">'+pc+'</font>元。</font></div>';
            /*Ext.getCmp('mylabel1').setText('本次查询的汇总结果为：金额总计'+je+'元'+',订单总计'+dd+'单');*/
            document.getElementById('mylabel1').innerHTML =tj;
            limitQueryFlag=true;
        },
        error : function(data){
            limitQueryFlag=true;
        }
    });

}

function reloadDataInit(){
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			'company_name':company_name,
			'starttime' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
			'endtime' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
			start:0,
			limit:page_size
	 };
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
			},{ region: "south",
                    xtype : 'label',
                    id : 'mylabel1',
                    html : "查询设备收入汇总",
                }
			]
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
			 Ext.getCmp("s_starttime").setValue(currentTime);
			 Ext.getCmp("e_endtime").setValue();
}
