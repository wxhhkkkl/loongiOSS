<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>在线监控</title>
<%@ include file="../base.jsp" %>
<style type="text/css">
		#tip{
			height:30px;
			top : 110px;
			background-color: #0D9BF2;
			padding-left:10px;
			padding-right:5px;
			position:absolute;
			font-size:12px;
			right:10px;
			bottom:20px;
			border-radius:3px;
			border:1px solid #ccc;
		}
		
		#tip input[type='button']{
			margin:0px;
			margin-bottom:0px;
			background-color: #0D9BF2;
			height:30px;
			text-align:center;
			line-height:30px;
			color:#fff;
			font-size:12px;
			border-radius:3px;
			outline: none;
			border:0;
		}
		
		//弹框样式
		#tip{
			height:30px;
			background-color:#fff;
			padding-left:10px;
			padding-right:10px;
			position:absolute;
			font-size:12px;
			right:10px;
			bottom:20px;
			border-radius:3px;
			line-height:30px;
			border:1px solid #ccc;
		}
		div.info-top {
			position: relative;
			background: none repeat scroll 0 0 #F9F9F9;
			border-bottom: 1px solid #CCC;
			border-radius:5px 5px 0 0;
		}
		div.info-top div {
			display: inline-block;
			color: #333333;
			font-size:14px;
			font-weight:bold;
			line-height:31px;
			padding:0 10px;
		}
		div.info-top img {
			position: absolute;
			top: 10px;
			right: 10px;
			transition-duration: 0.25s;
		}
		div.info-top img:hover{
			box-shadow: 0px 0px 5px #000;
		}
		div.info-middle {
			font-size:12px;
			padding:10px;
			line-height:21px;
			overflow: auto;
		}
		div.info-bottom {
			height:0px;
			width:100%;
			clear:both;
			text-align:center;
		}
		divinfo-bottom img{
			position: relative;
			z-index:104;
		}
		.amap-logo {
			display: none;
		}
		.amap-copyright {
			display: none;
		}
		.setPanelTopCls{
			top:26px !important;
		}
	</style>
</head>
<body>
 <div id="monitorpanel"></div>
 <script type="text/javascript" >
var cmd_batch_ne_no = '';
var ne_id_car = '';
var g_companyId = '';

var viewSizeObj = Ext.getBody().getViewSize();
var panelWidth = viewSizeObj.width;
var panelHeight = viewSizeObj.height;

var picpanel = new Ext.Panel({
	collapsed : false,
	collapsible : true,
	region: 'center',
	split:true,
	title : '地图',
	html : '<div id="mapDiv" style="border:solid 1px silver; width:600px; height:400px;"></div><div id="tip"><div><input type="button" value="测 距" onClick="javascript:startRuler1()"/></div></div>'
});

//全局变量：记录地图Panel下部表格Panel的高度数值
var choiceTblHeight = 0;

// 地图Panel尺寸发生改变事件
picpanel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
	document.getElementById("mapDiv").style.width = (adjWidth - 2) + "px";
	document.getElementById("mapDiv").style.height = (adjHeight - 27) + "px";
	choiceTblHeight = left_tab_panel.getHeight();
});

// 地图面板折叠事件
picpanel.addListener('collapse', function(panel) {
	left_tab_panel.addClass("setPanelTopCls");
	choiceTblHeight = left_tab_panel.getHeight();
	left_tab_panel.expand(false);
	var viewSizeObj = Ext.getBody().getViewSize();
	left_tab_panel.setHeight(viewSizeObj.height - 32);
});

// 地图面板展开事件
picpanel.addListener('expand', function(panel) {
	left_tab_panel.removeClass("setPanelTopCls");
	left_tab_panel.setHeight(choiceTblHeight);
});


function loadScript() {
	  var script = document.createElement("script");
	  script.type = "text/javascript";
	  script.src = "http://webapi.amap.com/maps?v=1.3&key=48ce446f3920058454987d475b06cbde&callback=init";
	  document.body.appendChild(script);
	}
var map,ruler1,ruler2;
function init() {
	  var d = new Date();
	   map = new AMap.Map(mapDiv, {
	  view:new AMap.View2D({
	   // center: new AMap.LngLat(116.391048,39.907564),
	   // zoom:15
		  resizeEnable: true
	   })
	  });
	  map.plugin(["AMap.ToolBar","AMap.OverView","AMap.Scale"],function(){
		  //加载工具条
		  tool = new AMap.ToolBar({
		    direction:true,//隐藏方向导航
		    ruler:true,//隐藏视野级别控制尺
		    autoPosition:false//禁止自动定位
		  });
		  map.addControl(tool);
		  //加载鹰眼
		  view = new AMap.OverView();
		  map.addControl(view);
		  //加载比例尺
		  scale = new AMap.Scale();
		  map.addControl(scale);
		});
	//地图类型切换
		map.plugin(["AMap.MapType"], function() {
			var type = new AMap.MapType({defaultType:0});//初始状态使用2D地图
			map.addControl(type);
		});
	//测距
	map.plugin(["AMap.RangingTool"],function(){ 
	         ruler1 = new AMap.RangingTool(map);
			 AMap.event.addListener(ruler1,"end",function(e){
				ruler1.turnOff();
			 });
	
			 var sMarker = {
				icon:new AMap.Icon({    //复杂图标
					size:new AMap.Size(28,37),//图标大小
					image:"http://webapi.amap.com/images/custom_a_j.png", //大图地址
					imageOffset:new AMap.Pixel(0,0)//相对于大图的取图位置
				})
			};
			var eMarker = {
				icon:new AMap.Icon({    //复杂图标
					size:new AMap.Size(28,37),//图标大小
					image:"http://webapi.amap.com/images/custom_a_j.png", //大图地址
					imageOffset:new AMap.Pixel(-28,0)//相对于大图的取图位置
				}),
				offset: new AMap.Pixel(-16,-35)
			};
			var lOptions={	
				strokeStyle:"solid",
				strokeColor:"#FF33FF",	
				strokeOpacity:1,
				strokeWeight:2	
			};
			var rulerOptions = {startMarkerOptions:sMarker,endMarkerOptions:eMarker,lineOptions:lOptions};
	        ruler2 = new AMap.RangingTool(map,rulerOptions);
		});
	//创建右键菜单
		var contextMenu = new AMap.ContextMenu();
		//右键放大
		contextMenu.addItem("放大一级",function(){
		map.zoomIn();	
		},0);
		//右键缩小
		contextMenu.addItem("缩小一级",function(){
			map.zoomOut();
		},1);
		//右键显示全国范围
		contextMenu.addItem("缩放至全国范围",function(e){
			map.setZoomAndCenter(4,new AMap.LngLat(108.946609,34.262324));
		},2);
		//右键添加Marker标记
		contextMenu.addItem("添加标记",function(e){
			var marker = new AMap.Marker({
				map:map,
				position: contextMenuPositon, //基点位置
				icon:"http://webapi.amap.com/images/marker_sprite.png", //marker图标，直接传递地址url
				offset:{x:-8,y:-34} //相对于基点的位置
			});
		},3);
		
		//地图绑定鼠标右击事件——弹出右键菜单
		AMap.event.addListener(map,'rightclick',function(e){
			contextMenu.open(map,e.lnglat);
			contextMenuPositon = e.lnglat;
			map.setDefaultCursor("url('"+webPath+"/img/closedhand.cur'),pointer");
		});
		//地图绑定鼠标双击事件——鼠标变小手
		AMap.event.addListener(map,'dblclick',function(e){
			map.setDefaultCursor("url('"+webPath+"/img/closedhand.cur'),pointer");
		});
	}
//====================defined window start===============
	//启用默认样式测距
		function startRuler1() {	
			 ruler2.turnOff();
			 ruler1.turnOn();
			 switchCursor();
		}

//自定义鼠标样式图标
function switchCursor(){
	map.setDefaultCursor("url('"+webPath+"/img/ruler.cur'),pointer");
}

//构建自定义信息窗体	
function createInfoWindow(title,content){
	var info = document.createElement("div");
	info.className = "info";

	//可以通过下面的方式修改自定义窗体的宽高
	//info.style.width = "400px";

	// 定义顶部标题
	var top = document.createElement("div");
	var titleD = document.createElement("div");
	var closeX = document.createElement("img");
	top.className = "info-top"; 
	titleD.innerHTML = title; 
	closeX.src = "http://webapi.amap.com/images/close2.gif";
	closeX.onclick = closeInfoWindow;
	  
	top.appendChild(titleD);
	top.appendChild(closeX);
	info.appendChild(top);
	
    
	// 定义中部内容
	var middle = document.createElement("div");
	middle.className = "info-middle";
	middle.style.backgroundColor='white';
	middle.innerHTML = content;
	info.appendChild(middle);
	
	// 定义底部内容
	var bottom = document.createElement("div");
	bottom.className = "info-bottom";
	bottom.style.position = 'relative';
	bottom.style.top = '0px';
	bottom.style.margin = '0 auto';
	var sharp = document.createElement("img");
	sharp.src = "http://webapi.amap.com/images/sharp.png";
	bottom.appendChild(sharp);	
	info.appendChild(bottom);
	return info;
}
//关闭信息窗体
function closeInfoWindow(){
	map.clearInfoWindow();
}



//====================defined window end===============


var s_cmd_store = new Ext.data.Store( {
	// 页面权限
	fields : [ 'resourceid', 'resourcename' ],
	proxy :new Ext.data.HttpProxy( {
		method :'POST',
		url :webPath+ 'plat/platResource_findResourceSys.action?resourceid=' + getQueryString("resourceid")
	}),
	reader :new Ext.data.JsonReader( {
		root :'data'
	}, [ 'resourceid', 'resourcename' ])
});
s_cmd_store.load({
	callback: function(records, options, success){
		if(s_cmd_store.getCount() > 0){
			Ext.getCmp('m_batch_command_button').enable();
		}
	}	
});
var cmd_tab_store = new Ext.data.Store( {
	// 页面权限
	fields : [ 'resourceid', 'resourcename' ],
	proxy :new Ext.data.HttpProxy( {
		method :'POST',
		url :webPath+ 'plat/platResource_findResourceSys.action?resourceid=72'
	}),
	reader :new Ext.data.JsonReader( {
		root :'data'
	}, [ 'resourceid', 'resourcename' ])
});
cmd_tab_store.load();
var tree_grid_store = new Ext.data.Store({
	fields : [ 'ne_id', 'car_number', 'owner', 'ne_no', 'is_used','device_status','nocommand','geographical_address','gps_lat','gps_lon' ],
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findCarCmdByCompanyId.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ 'ne_id', 'car_number', 'owner', 'ne_no', 'is_used','device_status','nocommand','geographical_address','gps_lat','gps_lon' ])
});
var pic_grid_store = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findCarByNeId.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ {
		name : 'ne_id'
	}, {
		name : 'car_number'
	}, {
		name : 'company_name'
	}, {
		name : 'ne_no'
	}, {
		name : 'geographical_address'
	}, {
		name : 'device_mode'
	}, { 
		name : 'gps_lat'
	}, {
		name : 'gps_lon'
	}, {
		name : 'locate_way'
	}, {
		name : 'device_locate_time'
	} ])
});

//===================== 树开始 ======================
var root = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技"  
});  

var loader = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgDeviceStatus.action'
});  
loader.on("beforeload", function(loader, node) {  
    loader.baseParams.companyId = node.id;  
});  

var treepanel = new Ext.tree.TreePanel({  
    root : root,
    region: 'center',
    loader : loader,  
	height : panelHeight - 180,
	split:true,
    collapsible:false,  
    border : true,//表框  
    autoScroll: true,//自动滚动条  
    animate : true,//动画效果  
    rootVisible: false, //根节点是否可见  
    tbar:[{  
        iconCls: 'icon-expand-all',  
        tooltip: '展开',  
        handler: function(){ 
        	treepanel.expandAll();
        	},  
        scope: this  
      }, '-', {  
        iconCls: 'icon-collapse-all',  
        tooltip: '收缩',  
        handler: function(){ 
        	treepanel.collapseAll(); 
        	},  
        scope: this  
      },'-',{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
          handler : function() {  
          	treepanel.getRootNode().reload();
             // window.location.reload();  
          }  
      }, new Ext.form.TextField({
          width: 120, 
          id : 'monite_search_company',
          emptyText:'快速检索'
      }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		               var searchValue =Ext.getCmp("monite_search_company").getValue().trim();
		               if(!isBlank(searchValue)){
		            	   treepanel.getLoader().baseParams.tree_search= 'search';
			               treepanel.getLoader().baseParams.company_name= searchValue;
			               treepanel.getRootNode().reload();
			               treepanel.getLoader().baseParams.tree_search= '';
	                	   treepanel.expandAll();
		               }
	              }
	        }]
});  
//root.expand();
treepanel.addListener('click',function(node, e){
			g_companyId = node.id;
		   tree_grid_store.load({
				params : {
					'companyId' : g_companyId
				}
			});
		   map.clearMap();
		   pic_grid_store.removeAll();
});

//===============树结束=======================
	

	var selectModelForChoice = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	
	var rowSelectModelForChoice = new Ext.grid.RowSelectionModel({
		singleSelect : false
	});
	
	var checkModelForChoice = new Ext.grid.ColumnModel([
			{
				header : "编号",
				dataIndex : 'ne_id',
				hidden : true
			}, {
				header : "编号",
				width : 50,
				dataIndex : 'car_number'
			}, {
				header : "所属企业",
				width : 80,
				dataIndex : 'company_name'
			}, {
				header : "终端编号",
				width : 50,
				dataIndex : 'ne_no'
			},{
				header : "地理位置",
				width : 150,
				dataIndex : 'geographical_address'
			},{
 				header : "工作模式",
				width : 40,
				dataIndex : 'device_mode',
				renderer : device_mode_render
			},{ 
				header : "经度",
				width : 40,
				dataIndex : 'gps_lon'
			},{
				header : "纬度",
				width : 40,
				dataIndex : 'gps_lat'
			},{
				header : "定位方式",
				width : 40,
				renderer : locate_wayrender,
				dataIndex : 'locate_way'
			},{
				header : "定位时间",
				width : 80,
				dataIndex : 'device_locate_time'
			} ]);
	var choiceTable = new Ext.grid.GridPanel({
		height : 150,
		cm : checkModelForChoice,
		viewConfig : {
			forceFit : true
		},
		store : pic_grid_store
	});

	choiceTable.addListener("rowclick", function(row, rowIndex, e) {
		var selArray = 	choiceTable.getSelectionModel().getSelections();
		var rowcnt = selArray.length; 
		if(rowcnt == 1){
			   var gps_lon = selArray[0].get('gps_lon');//定位中心经度
			   var gps_loc = selArray[0].get('gps_lat'); //定位中心纬度
			   if(!isBlank(gps_lon) || !isBlank(gps_loc)){
				   map.setZoomAndCenter(14, new AMap.LngLat(gps_lon, gps_loc));
			   }
				
		}/* else{
			map.clearMap();
		} */
	});

	var left_tab_panel=  new Ext.Panel({
		region : 'south',
		layout : 'fit',
		collapsible:true,
		collapsed : false,
		split:true,
		height : 150,
		items : [ choiceTable ]
	});
	
	left_tab_panel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
		
		var viewSizeObj = Ext.getBody().getViewSize();
		document.getElementById("mapDiv").style.height = (viewSizeObj.height - (adjHeight+40)) + "px";
		
	});
	
/* 	pic_grid_store.load(); */
	var leftpanel = new Ext.Panel({
		layout : 'border',
		region : 'center',
		width : 1000,
		split:true,
		autoScroll : false,
		items : [ picpanel,  left_tab_panel]
	});


	//复选框列
	var sm2 = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	//定义列
	var column2 = new Ext.grid.ColumnModel({
		columns : [ sm2,  {
			header : '终端id',
			dataIndex : 'ne_id',
			sortable : true,
			hidden : true,
			width : 40,
			menuDisabled:true
		},{
			header : '编号',
			menuDisabled:true,
			dataIndex : 'car_number',
			width : 80
		}, {
			header : '车主',
			menuDisabled:true,
			dataIndex : 'owner',
			width : 60
		}, {
			header : '终端编号',
			menuDisabled:true,
			dataIndex : 'ne_no',
			width : 60
		}, {
			header : '状态',
			menuDisabled:true,
			dataIndex : 'is_used',
			renderer : statusrender2,
			hidden : true,
			width : 50
		}, {
			header : '终端状态',
			menuDisabled:true,
			dataIndex : 'device_status',
			renderer : device_status_renderer,
			width : 60 
		}, {
			header : '定位位只',
			menuDisabled:true,
			dataIndex : 'geographical_address',
			hidden : true,
			width : 60 
		}, {
			header : '经度',
			menuDisabled:true,
			dataIndex : 'gps_lon',
			hidden : true,
			width : 60 
		}, {
			header : '纬度',
			menuDisabled:true,
			dataIndex : 'gps_lat',
			hidden : true,
			width : 60 
		}, {
			header : '命令',
			menuDisabled:true,
			dataIndex : 'nocommand',
			hidden : true,
			width : 50
		} ]
	});
	tree_grid_store.load({
		params : {
			start : 0,
			limit : page_size
		}
	});
	var grid2 = new Ext.grid.GridPanel({
		id : 'srchGrid',
		sm : sm2,
		autoSrcoll : true,
		viewConfig : {
			forceFit : true
		},
		store : tree_grid_store,
		//	bbar : pager,
		colModel : column2,
		tbar : [{
					text : '下发命令',
					type : 'button',
					iconCls :'silk-add',
					id :'m_batch_command_button',
					disabled:  true,
					handler : function(item) {
								var tab_cnt = cmd_tab_store.getCount();
								if(tab_cnt < 4){
										var postform = true;
										var serverform = true;
										var noteform = true;
										var debugform = true;
										for(var i = 0; i < tab_cnt; i++){
											if(cmd_tab_store.getAt(i).get('resourceid') == 73){
													 postform = false;
											}else if(cmd_tab_store.getAt(i).get('resourceid') == 74){
											 		serverform = false;
											}else if(cmd_tab_store.getAt(i).get('resourceid') == 75){
													 noteform = false;
											}else if(cmd_tab_store.getAt(i).get('resourceid') == 76){
													 debugform = false;
											}
										}
										if(postform){
												Ext.getCmp('batch_stat_send_command_tabs').remove('batch_postform_tab_id');
												Ext.getCmp('stat_send_command_tabs').remove('s_postform_tab_id');
										}
										if(serverform){
												Ext.getCmp('batch_stat_send_command_tabs').remove('batch_serverform_tab_id');
												Ext.getCmp('stat_send_command_tabs').remove('s_serverform_tab_id');
										}
										if(noteform){
												Ext.getCmp('batch_stat_send_command_tabs').remove('batch_noteform_tab_id');
												Ext.getCmp('stat_send_command_tabs').remove('s_noteform_tab_id');
										}
										if(debugform){
												Ext.getCmp('batch_stat_send_command_tabs').remove('batch_debugform_tab_id');
												Ext.getCmp('stat_send_command_tabs').remove('s_debugform_tab_id');
										}
								}
								
								var selArray = sm2.getSelections();
								var rowcnt = selArray.length;
								if ( rowcnt == 1) {
								    var cmd_grid = sm2.getSelected();
								    Ext.getCmp('car_number_stat').setValue(cmd_grid.get('car_number'));
									Ext.getCmp('ne_no_stat').setValue(cmd_grid.get('ne_no'));
								//	Ext.getCmp('device_status_stat').setValue(cmd_grid.get('device_status'));
									Ext.getCmp('nocommand_stat').setValue(cmd_grid.get('nocommand'));
									ne_id_car ='';
									ne_id_car = cmd_grid.get('ne_id');
									commandWindow.show();
								} else if(rowcnt>1){
									    ne_id_car = '';
									    for(var i = 0; i<rowcnt; i++){ 
									    	ne_id_car =   ne_id_car  + selArray[i].get('ne_id') + '$';
									    } 
										batch_commandWindow.show();
										batch_stat_tabs.activate(0);
										//resetTabPanel();
								}else {
									Ext.Msg.alert('警告', '请至少选择1条数据！');
								}
						}
				},'-',{  
			          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
			          tooltip: '刷新',  
			          handler : function() {  
			        	  tree_grid_store.reload();
			             // window.location.reload();  
			          }  
			      },'-',	new Ext.form.TextField({
						id : "ne_no_s",
						width : 115,
						emptyText : '终端编号'
					}),'-',{  
				          icon :  webPath + 'img/icon/search_icon.jpg',
				          tooltip: '查找',  
				          handler : function() {  
				        	  tree_grid_store.load({
				        		  params : {
				        			  'companyId' : g_companyId,
						        	  'ne_no' : Ext.getCmp("ne_no_s").getValue() 
				  				}
				        	  });
				             // window.location.reload();  
				          }  
				      }]
	});
	//单击事件  
/* 	sm2.addListener("selectionchange", function(selectionModel) {
		var selArray = 	sm2.getSelections();
		var rowcnt = selArray.length; 
		alert(rowcnt);
		if(rowcnt > 0){
			var batch_ne_no = '';
			pic_grid_store.removeAll();
			 for(var i = 0; i<rowcnt; i++){
				 batch_ne_no =   batch_ne_no  + selArray[i].get('ne_no') + '$';
			    }
			// var item = row.store.data.items[rowIndex].data;
			pic_grid_store.load({
				params : {
					'neno' : batch_ne_no
				}
			});	
		}else{
			alert(rowcnt);
			pic_grid_store.removeAll();
		}
	}); */
	grid2.addListener("rowclick", function(row, rowIndex, e) {
		var selArray = 	sm2.getSelections();
		var rowcnt = selArray.length; 
		if(rowcnt > 0){
			  var batch_ne_no = '';
              map.clearMap();
			  var l_gps_lon = null;//定位中心经度
			  var l_gps_loc = null; //定位中心纬度
				for(var i =0; i <rowcnt; i++){
					   var gps_lon = selArray[i].get('gps_lon');//经度
					   var gps_loc = selArray[i].get('gps_lat'); //纬度
					   if(!isBlank(gps_lon) || !isBlank(gps_loc)){
						   		   l_gps_lon = gps_lon;
						   		   l_gps_loc = gps_loc;
								  var geo_address = selArray[i].get('geographical_address');//地理位置
								  var marker3 = new AMap.Marker({                 
									    map:map, //将点添加到地图                 
									    position:new AMap.LngLat(gps_lon,gps_loc),                    
									    icon:" http://webapi.amap.com/images/"+ (i + 1)+".png  ",//marker图标，直接传递地址url                 
									    offset:new AMap.Pixel(-10,-35) //相对于基点的位置                 
									 }); 
								  var info3 = [];                 
								  info3.push("<b> " + geo_address + "</b>");                 
								  info3.push("  电话 :  010-84107011   邮编 : 100111");                 
								  info3.push("  地址 : " + geo_address);                 
								  /* 	          
										  var inforWindow3 = new AMap.InfoWindow({                 
											    offset:new AMap.Pixel(0,-23),                 
											    content:info3.join("<br>")                 
											  });        
											  AMap.event.addListener(marker3,"click",function(e){                 
											    inforWindow3.open(map,marker3.getPosition());                 
											 });  
								  */  
			/* 					   eval('var infoWindow_' + i +' = new AMap.InfoWindow({content:info3.join("<br>"),size:new AMap.Size(300, 0),autoMove:true,offset:new AMap.Pixel(0,-20)});');
			       				  //添加监听
			       				  eval("var infoWindow_" +i+ " = new AMap.InfoWindow({isCustom:true,content:createInfoWindow('" +geo_address+ "&nbsp;&nbsp;<span style=\"font-size:11px;color:#F00;\">价格:</span>\',\"<img src='http://tpc.googlesyndication.com/simgad/5843493769827749134' style='position:relative;float:left;margin:0 5px 5px 0;'>地址：北京市" + geo_address + "<br/><a href='http://baike.baidu.com/view/6748574.htm'>详细信息</a>\" 	offset:new AMap.Pixel(16, -45)//-113, -140});");
			     			   	   eval('var aa = function (e) {infoWindow_' + i + '.open(map, e.target.getPosition());}'); */
			     			   	   var info =createInfoWindow(geo_address+'&nbsp;&nbsp;',"<img src='http://tpc.googlesyndication.com/simgad/5843493769827749134' style='position:relative;float:left;margin:0 5px 5px 0;'>地址："+geo_address+"<br/><a href='#'>详细信息</a>");
			     				   eval("var infoWindow_" + i + " = new AMap.InfoWindow({isCustom:true, content:info,offset:new AMap.Pixel(16, -45)}); ")
			     				   eval("var aa =  function (e) {infoWindow_"+i+".open(map, e.target.getPosition());}");
			     			 	  AMap.event.addListener(marker3, "click", aa);
					   }
					 //选择的终端编号
				  	batch_ne_no =   batch_ne_no  + selArray[i].get('ne_no') + '$';
				}
				 if(!isBlank(l_gps_lon) || !isBlank(l_gps_loc)){
						map.setZoomAndCenter(14, new AMap.LngLat(l_gps_lon, l_gps_loc));
				 }
				//实例化信息窗体
/* 				var infoWindow = new AMap.InfoWindow({
						isCustom:true,  //使用自定义窗体
						content:createInfoWindow('方恒假日酒店&nbsp;&nbsp;<span style="font-size:11px;color:#F00;">价格:318</span>',"<img src='http://tpc.googlesyndication.com/simgad/5843493769827749134' style='position:relative;float:left;margin:0 5px 5px 0;'>地址：北京市朝阳区阜通东大街6号院3号楼 东北 8.3 公里<br/>电话：010 64733333<br/><a href='http://baike.baidu.com/view/6748574.htm'>详细信息</a>"),
						offset:new AMap.Pixel(16, -45)//-113, -140
					});  */
			
			// var item = row.store.data.items[rowIndex].data;
			pic_grid_store.load({
				params : {
					'neno' : batch_ne_no
				}
			});	
		}else{
			map.clearMap();
			pic_grid_store.removeAll();
		}
	});

	var rightpanel = new Ext.Panel({
		region : 'east',
		layout: 'border',
		width : 300,
		height : panelHeight,
		split:true,
		items : [ treepanel, {
			region : 'south',
			layout : 'fit',
			split:true,
			height: 300,
			items : [ grid2 ]
		} ]
	});
	
	rightpanel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
		
		var viewSizeObj = Ext.getBody().getViewSize();
		try {
			document.getElementById("mapDiv").style.width = (viewSizeObj.width - (adjWidth+17)) + "px";
		} catch(e) {
		}
		
	});

	Ext.onReady(function() {
		
		var monitorPanel = new Ext.Panel({
			layout : 'border',
			width : panelWidth,
			height : panelHeight,
			items : [ {
				xtype : 'panel',
				region : 'center',
				width : panelWidth - 315,
				height: panelHeight,
				collapsible : false,
				layout : 'fit',
				items : [ leftpanel ]
			}, {
				region : 'east',
				width : 300,
				height: panelHeight,
				collapsible : false,
				split:true,
				xtype : 'panel',
				layout : 'fit',
				items : [ rightpanel ]
			} ],
			renderTo : 'monitorpanel'
		});
		
		
		// 页面尺寸发生改变
		Ext.EventManager.onWindowResize(function() {
			
			var viewSizeObj = Ext.getBody().getViewSize();
			monitorPanel.setSize(viewSizeObj.width, viewSizeObj.height);
			
			document.getElementById("mapDiv").style.width = (viewSizeObj.width - 315) + "px";
			document.getElementById("mapDiv").style.height = (viewSizeObj.height - 190) + "px";
			
		});
		
		loadScript();
		
	});

//=====单下发命令界面开始=========
var row = {
		layout : 'column', // 从左往右布局
		autoScroll : false,
		items : [ {
			layout : 'form', // 从上往下布局
			columnWidth : .34, // 该列有整行中所占百分比
			autoScroll : false,
			items : [{
				id : 'car_number_stat',
				labelWidth : 50,
				disabled : true,
				xtype : 'textfield',
				fieldLabel : '编号',
				width : 100
			}]
		},{
			columnWidth : .33,
			layout : 'form',
			items : [{
				id : 'ne_no_stat',
				disabled : true,
			    labelWidth : 50,
				xtype : 'textfield',
				fieldLabel : '终端编号',
				width : 100
			} ]
		}]
	};
// Panel for the west
var northpanel = new Ext.Panel({
	autoScroll : false,
	region : 'north',
	split : true,
	width : 650,
	height : 35,
	collapsible : false,
	margins : '0 0 0 0',
	cmargins : '0 0 0 0',
	items : [ new Ext.form.FormPanel({
		frame : true,
		layout : 'form',
		labelAlign : 'left',
		style : 'padding:0px',
		items : [ row ]
	}) ]
});
// Panel for the west
var southpath = new Ext.FormPanel({
	region : 'south',
	split : true,
	width : 650,
	height : 140,
	collapsible : false,
	margins : '0 0 0 0',
	cmargins : '0 0 0 0',
	frame : true,
	labWidth : 80,
	items : [{
		     xtype: "fieldset",
		     bodyPadding: 5,
		     items: [{
				fieldLabel : '未下发命令',
				labelAlign : 'left',
				xtype : "textarea",
				id : "nocommand_stat",
				width : 500,
				height : 60
			}  ]
		 },{
		name :'btn02',
		xtype :'button',
		id :'setbtn',
		width :50,
		text :'设置',
		handler: function() {
				 var postform_obj = Ext.getCmp('postform_set_id');
				 var postform_checked = isBlank(postform_obj) ; //是否显示状态
				 var serverform_obj = Ext.getCmp('serverform_set_id')
				 var serverform_checked = isBlank(serverform_obj); //是否显示状态
				 var noteform_obj = Ext.getCmp('notform_set_id');
				 var notform_checked = isBlank(noteform_obj); //是否显示状态
				 var debugform_obj = Ext.getCmp('debugform_set_id');
				 var debugform_checked = isBlank(debugform_obj); //是否显示状态
				 var stat_arr = new Array();
				 stat_tabs.items.each(function(item) {  
		                    item.show();  
		                    stat_arr.push(item.items.itemAt(0).form.getValues());  
	             });
	             var formValues=stat_arr[0];
	             var stat_worktype = '';
	             var stat_timename = '';
	             var stat_interval = '';
	             if(!postform_checked){
	            	       stat_worktype = formValues.stat_worktype == 0 ? null : formValues.stat_worktype ;
	            	       stat_timename = formValues.stat_timename == '不设置'  ? null : formValues.stat_timename;
	            	       modetime_interval_time = formValues.modetime_interval_time;
	             }
	           //  alert('提示' + stat_worktype + ',' + stat_timename + ',' + stat_agps + ',' +stat_locationnum + ',' + stat_worktime + ',' + stat_intervalminute + ','  + stat_intervalsencond+',' +stat_gpstime);
	             var serverValues=stat_arr[1];
	             var stat_server_domain = '';
	             var stat_server_port = '';
	             if(!serverform_checked){
	            	      stat_server_domain = serverValues.stat_server_domain;
	            	      stat_server_port = serverValues.stat_server_port;
	             }
	         //    alert('服务器提示'+stat_server_domain + ',' + stat_server_port);
	             var noteformValues= stat_arr[2];
	             var stat_noteswitch = '';
	             var stat_noteday = '';
	             var stat_worktime = '';
	             var stat_agps = '';
	             var stat_gpstime = '';
	             var device_status = '';
	             if(!notform_checked){
	            	       stat_noteswitch = noteformValues.stat_noteswitch == -1 ? null : noteformValues.stat_noteswitch;
	            	       stat_noteday = noteformValues.stat_noteday;
	            	       stat_worktime = noteformValues.stat_worktime;
	            	       stat_agps = noteformValues.stat_agps == -1 ? null : noteformValues.stat_agps;
	            	       stat_gpstime = noteformValues.stat_gpstime;
	            	       device_status = noteformValues.device_status_id == 0 ? null :  noteformValues.device_status_id;
	             }
	          //   alert('短信提示'+stat_noteswitch + ',' + stat_noteday);
	             var debugformValues= stat_arr[3];
	             var stat_totaltime = '';
	             var stat_wakeupnum = '' ;
	             var stat_photonum = '' ;
	             var stat_timednum = '' ;
	             var stat_resetnum = '' ;
	             var stat_watchdognum = '' ;
	             var stat_outagenum = '' ;
	             var stat_resnum = '' ;
	             var stat_pinnum = '' ;
	             if(!debugform_checked){
		                   stat_totaltime = debugformValues.stat_totaltime;
			               stat_wakeupnum = debugformValues.stat_wakeupnum;
			               stat_photonum = debugformValues.stat_photonum;
			               stat_timednum = debugformValues.stat_timednum;
			               stat_resetnum = debugformValues.stat_resetnum;
			               stat_watchdognum = debugformValues.stat_watchdognum;
			               stat_outagenum = debugformValues.stat_outagenum;
			               stat_resnum = debugformValues.stat_resnum;
			               stat_pinnum = debugformValues.stat_pinnum;
	             }
	         //    alert('调试提示1'+stat_totaltime + ',' + stat_wakeupnum +',' + stat_photonum+ ',' + stat_timednum+ ',' + stat_resetnum+ ',' + stat_watchdognum+ ',' + stat_outagenum+ ',' +stat_resnum + ',' + stat_pinnum);
	         	Ext.Ajax.request({
			                    url:  webPath +  'mgr/command_sendCommand.action',  
				    		    method : 'post',
			                    params:{  
			                    	  'ne_id' : ne_id_car,
			                    	//  'worktype' : stat_worktype,
			                    	  'modetime_mode'  : stat_worktype,
			                    	  'modetime_agps' :  stat_agps,
			                    	  'timing_timing' :  stat_timename,
			                    	  'modetime_work_time ' :  stat_worktime,
			                    	  'modetime_interval_time'  : Number(modetime_interval_time),
			                    	  'gpstime' : stat_gpstime,
			                    	  'serveradd_domain'  : stat_server_domain,
			                    	  'serveradd_port'  : stat_server_port,
			                    	  'sms_switch'  : stat_noteswitch,
			                    	  'sms_interval' : stat_noteday,
			                    	  'device_status' : device_status,
			                    	  'debug_work_hours'  : stat_totaltime,
			                    	  'debug_clock'  : stat_timednum,
			                    	  'debug_light'  : stat_photonum,
			                    	  'debug_wake'  : stat_wakeupnum,
			                    	  'debug_reset'  : stat_resetnum,
			                    	  'debug_wdt'  : stat_watchdognum,
			                    	  'debug_power' : stat_outagenum,
			                    	  'debug_res'  : stat_resnum,
			                    	  'debug_external'  : stat_pinnum
			                     },  
			                     success: function(resp,opts) {   
	                                        var respText = Ext.util.JSON.decode(resp.responseText);
		              							Ext.Msg.alert('提示', respText.msg, function() {
		              								stat_tabs.items.each(function(item) {  
		              									    item.show();  
		         					                    	item.items.itemAt(0).form.reset();  
		              								 });
		              								stat_tabs.setActiveTab(0);
		              								Ext.getCmp('modetime_interval_time_id').enable();
		              								commandWindow.hide();
		              							   tree_grid_store.reload();
		              							//	Ext.getCmp('stat_send_command_tabs').doRefresh();
		              								/*stat_tabs.close();*/
		              				/*				stat_tabs.on('beforeremove', function(stat_tabs, tab) {
		              									stat_tabs.hideTabStripItem(tab.hide());
		              								    return false;
		              								  });*/
		              							});
			                       },   
	                           failure: function(resp,opts) {   
	                                   var respText = Ext.util.JSON.decode(resp.responseText);   
	                                   Ext.Msg.alert('错误', respText.error);   
	                            }     
	                });
	         }
} ]
});	
//=====单下发命令界面结束=========

	//=====================下发命令=========================
	var workmodel = [[0,"不设置"],[1,"省电模式"],[2,"精准模式"],[3,"追车模式"]];  
	//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml  
	var proxy = new Ext.data.MemoryProxy(workmodel);  
	//处理数据类型  
	//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)  
	var reader = new Ext.data.ArrayReader({},[  
	    //name：列的名称 type：列的数据类型  
	    //mapping：列值与数据元素的映射关系  
	    {name:"cid", type:"int", mapping:0},  
	    {name:"cname", type:"String", mapping:1}  
	]);  
	//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道  
	var store = new Ext.data.Store({    
	    proxy: proxy,  
	    reader:reader,  
	    autoLoad:true  
	});  
	var combobox = new Ext.form.ComboBox({  
	   triggerAction:"all",  
	    store:store,  
	    editable:false,  
	    labelWidth : 80,
	    hiddenName : 'stat_worktype',
	    fieldLabel : '工作模式',
	    width : 80,
	    displayField:"cname",  
	    valueField:"cid",  
	    value : '0',
	    mode:"local", //数据来本地local 来之远程服务器用remote  
	    emptyText:"请选工作模式",
		  listeners : {
					'select' : function (obj,  record,  index ){	
						if(index == 3){
							Ext.getCmp('modetime_interval_time_id').disable();
						}else{
							Ext.getCmp('modetime_interval_time_id').enable();
						}
					} 
				} 
	});  

	var timemodel = [[-1,"不设置"],[0,"0:00"],[1,"01:00"],[2,"02:00"],[3,"03:00"],[4,"04:00"],[5,"05:00"],[6,"06:00"],[7,"07:00"],[8,"08:00"],[9,"09:00"],[10,"10:00"],[11,"11:00"],[12,"12:00"],[13,"13:00"],
	                   [14,"14:00"],[15,"15:00"],[16,"16:00"],[17,"17:00"],[18,"18:00"],[19,"19:00"],[20,"20:00"],[21,"21:00"],[22,"22:00"],[23,"23:00"]];  
	//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml  
	var timeproxy = new Ext.data.MemoryProxy(timemodel);  
	//处理数据类型  
	//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)  
	var timereader = new Ext.data.ArrayReader({},[  
	  //name：列的名称 type：列的数据类型  
	  //mapping：列值与数据元素的映射关系  
	  {name:"timeid", type:"int", mapping:0},  
	  {name:"timename", type:"String", mapping:1}  
	]);  
	//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道  
	var timestore = new Ext.data.Store({    
	  proxy: timeproxy,  
	  reader:timereader,  
	  autoLoad:true  
	});  
	var timecombobox = new Ext.form.ComboBox({  
	  triggerAction:"all",  
	  store:timestore,  
	  editable:false,  
	  fieldLabel : '定时回传时间',
	  width : 80,
	  name : 'stat_timename',
	  displayField:"timename",  
	  valueField:"timeid",  
	  value : '-1',
	  mode:"local", //数据来本地local 来之远程服务器用remote  
	  emptyText:"定时回传时间"  
	});  
	var agpsbobox =  new Ext.form.ComboBox({  
		  triggerAction:"all",  
		  store:new Ext.data.Store({    
			  proxy: new Ext.data.MemoryProxy([[-1,'不设置'],[0,'未开启'],[1,'开启']]),  
			  reader: new Ext.data.ArrayReader({},[  
			                                       {name:"agpsid", type:"int", mapping:0},  
			                                       {name:"agpsname", type:"String", mapping:1}  
			                                     ]),  
			  autoLoad:true  
			}),  
		  editable:false,  
		  fieldLabel : 'AGPS',
		  displayField:"agpsname",  
		  hiddenName : 'stat_agps',
		  width : 80,
		  value :'-1',
		  valueField:"agpsid",  
		  mode:"local", //数据来本地local 来之远程服务器用remote  
		  emptyText:"AGPS"  
		});  


	// form
	var posform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 300,
		layout : 'form',
		style : 'padding:0px',
		items : [ {
					 id : "postform_set_id",
	                  //title: "定位设置",
	                  xtype: "fieldset",
	                  bodyPadding: 5,
	                //  checkboxToggle: true,
	                  //checkboxName: "Description",
	                  items: [
								combobox,
								 {
									xtype : "textarea",
									width : 500,
									height : 55,
									disabled  : true,
									value : '说明：省电模式，不开启GPS，电量消耗较少，可延长设备使用时长；精准模式，开启GPS定位，消耗的电量较多，定位精度更高；追车模式，固定1分钟回传间隔，设备不休眠，消耗电量较大，请谨慎使用。'
								},
								timecombobox, 
								 {
									xtype : "textarea",
									disabled  : true,
									width : 500,
									height : 25,
									value : '说明：设置定时回传时间，设备可在下次启动指定时间回传信息。'
								}, {layout : 'column',
									style : 'padding:2px',
									items : [ {
										columnWidth : .4,
										layout : 'form',
										labelWidth : 100,
										labelAlign : 'left',
										items : [{
											xtype : 'textfield',
											id : 'modetime_interval_time_id',
											name : 'modetime_interval_time',
											fieldLabel : '每日定位频率', 
											value  : 1,
											width : 80
										}]
									}, {
										layout : 'form',
										labelWidth : 60,
										items : [ {
											html : '次/天',
										} ]
									} ]
							},
								 {
									xtype : "textarea",   
									width : 500,
									height : 35,
									disabled  : true,
									value : '说明：每日最少定位1次，最多回传288次，回传频率高会缩短设备使用时间，请合理使用。'
								}
	                          ]
	              }
		         ]
	});

	//服务器
	var serverform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 270,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		style : 'padding:0px',
		items : [{
			id : "serverform_set_id",
			//title: "服务器参数",
		    xtype: "fieldset",
		    bodyPadding: 5,
/* 		    checkboxToggle: true,
		    checkboxName: "Description", */
		    items: [{
							layout : 'form',
							items : [ {
								xtype : 'textfield',
								name : 'stat_server_domain',
								fieldLabel : '服务器域名',
								width : 150
							} ]
						}, {
							layout : 'form',
							items : [ {
								xtype : 'textfield',
								name : 'stat_server_port',
								fieldLabel : '服务器端口',
								width : 150
							} ]
						}]
		}]
	});

	//短信信息
	var notebox =  new Ext.form.ComboBox({  
		  triggerAction:"all",  
		  store:new Ext.data.Store({    
			  proxy: new Ext.data.MemoryProxy([[-1,'不设置'],[0,'关闭'],[1,'打开']]),  
			  reader: new Ext.data.ArrayReader({},[  
			                                       {name:"noteid", type:"int", mapping:0},  
			                                       {name:"notename", type:"String", mapping:1}  
			                                     ]),  
			  autoLoad:true  
			}),  
		  editable:false,  
		  fieldLabel : '短信开关',
		  displayField:"notename",  
		  hiddenName : 'stat_noteswitch',
		  width : 90,
		  valueField:"noteid",  
		  value : '-1',
		  mode:"local", //数据来本地local 来之远程服务器用remote  
		  emptyText:"短信开关"  
		});  
	var noteform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 270,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		style : 'padding:0px',
		items : [{
				 id : "notform_set_id",
	            // title: "短信参数",
	             xtype: "fieldset",
	             bodyPadding: 5,
/* 	             checkboxToggle: true,
	             checkboxName: "Description", */
	             items: [notebox, {
								layout : 'form',
								items : [ {
									xtype : 'textfield',
									name : 'stat_noteday',
									fieldLabel : '单位日',
									width : 90
								} ]
							},{
								xtype : 'textfield',
								name : 'stat_worktime',
								fieldLabel : '工作时长(分)',
								width : 80
							},agpsbobox,
							{
								xtype : 'textfield',
								name : 'stat_gpstime',
								fieldLabel : 'GPS定位时间（秒）',
								width : 80
							},new Ext.form.ComboBox({  
								  triggerAction:"all", 
								  id : 'device_status_cb_id',
								  store:new Ext.data.Store({    
									  proxy: new Ext.data.MemoryProxy([['0', '不设置'],['1', '测试'],  
										                                 ['2', '待激活'],  
										                                 ['4', '已激活'],  
										                                 ['5', '已拆除']]  ),  
									  reader: new Ext.data.ArrayReader({},[  
									                                       {name:"device_status_id", type:"int", mapping:0},  
									                                       {name:"device_status_name", type:"String", mapping:1}  
									                                     ]),  
									  autoLoad:true  
									}),  
								  editable:false,  
								  fieldLabel : '终端状态',
								  displayField:"device_status_name",  
								  hiddenName : 'device_status_id',
								  width : 90,
								  valueField:"device_status_id",  
								  value : '0',
								  mode:"local", //数据来本地local 来之远程服务器用remote  
								  emptyText:"终端状态"
								}) ]
	          }]
	});
	//调试信息参数
	var drow1 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_totaltime',
					fieldLabel : '累计工时(秒)',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_wakeupnum',
					fieldLabel : '唤醒次数',
					width : 80
				} ]
			} ]
	};

	var drow2 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_photonum',
					fieldLabel : '光敏唤醒次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_timednum',
					fieldLabel : '时钟唤醒次数',
					width : 80
				} ]
			} ]
	};

	var drow3 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_resetnum',
					fieldLabel : '复位次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_watchdognum',
					fieldLabel : '看门狗复位次数',
					width : 80
				} ]
			} ]
	};

	var drow4 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_outagenum',
					fieldLabel : '断电复位次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_resnum',
					fieldLabel : 'res口复位次数',
					width : 80
				} ]
			} ]
	};

	var drow5 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_pinnum',
					fieldLabel : '引脚复位次数',
					width : 90
				}]
			} ]
	};
		

	var debugform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 270,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		style : 'padding:0px',
		items : [{
			layout : 'form',
			items : [{
				id : "debugform_set_id",
				//title: "调试信息参数",
	            xtype: "fieldset",
	            bodyPadding: 5,
	        /*     checkboxToggle: true,
	            checkboxName: "Description", */
	            items: [drow1,drow2,drow3,drow4,drow5]
	        }]
		}]
	});

	// tabs for the center
	var stat_tabs = new Ext.TabPanel({
		region : 'center',
		margins : '3 3 3 3',
		activeTab : 0,
		id : 'stat_send_command_tabs',
		defaults : {
			width : 650,
			height : 320,
			autoScroll : false
		},
		items : [ {
			title : '定位参数',
			id : 's_postform_tab_id',
			items : [ posform ]
		}, {
			title : '服务器参数',
			id : 's_serverform_tab_id',
			items : [serverform]
		}, {
			title : '系统参数',
			id : 's_noteform_tab_id',
			items : [noteform],
			closable : false
		}, {
			title : '调试信息参数',
			id : 's_debugform_tab_id',
			items : [debugform],
			closable : false
		} ]
	});

	var commandWindow = new Ext.Window({
		title : '命令下发',
		autoScroll : false,
		plain : false,
		iconCls : "addicon",
		// 不可以随意改变大小
		resizable : false,
	/*	// 是否可以拖动
		draggable:false,*/
		collapsible : false, // 允许缩放条
		closeAction : 'hide',
		closable : true,
		// 弹出模态窗体
		modal : 'true',
		buttonAlign : "center",
		bodyStyle : "padding:5px 0 0 5px",
		height : 500,
		width : 650,
		autoShow : true,
		layout : 'border',
		items : [ northpanel, stat_tabs, southpath ]
	});
	//=====================下发命令 结束==================

	//=====================批量下发命令 开始==============
/* 	var workmodel = [[1,"不设置"],[2,"省电模式"],[3,"精准模式"],[4,"追车模式"]];  
	//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml  
	var proxy = new Ext.data.MemoryProxy(workmodel);  
	//处理数据类型  
	//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)  
	var reader = new Ext.data.ArrayReader({},[  
	    //name：列的名称 type：列的数据类型  
	    //mapping：列值与数据元素的映射关系  
	    {name:"cid", type:"int", mapping:0},  
	    {name:"cname", type:"String", mapping:1}  
	]);  
	//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道  
	var store = new Ext.data.Store({    
	    proxy: proxy,  
	    reader:reader,  
	    autoLoad:true  
	});   */

	var batch_combobox = new Ext.form.ComboBox({  
	  triggerAction:"all",  
	  store:store,  
	  editable:false,  
	  labelWidth : 80,
	  hiddenName : 'stat_worktype',
	  fieldLabel : '工作模式',
	  width : 80,
	  displayField:"cname",  
	  valueField:"cid",  
	  value : '0',
	  mode:"local", //数据来本地local 来之远程服务器用remote  
	  emptyText:"请选择工作模式" ,
	  listeners : {
			'select' : function (obj,  record,  index ){	
				if(index == 3){
					Ext.getCmp('batch_modetime_interval_time_id').disable();
				}else{
					Ext.getCmp('batch_modetime_interval_time_id').enable();
				}
			} 
		} 
	});  

/* 	var timemodel = [[1,"不设置"],[2,"0:00"],[3,"01:00"],[4,"02:00"],[4,"03:00"],[5,"05:00"],[6,"06:00"],[7,"07:00"],[8,"08:00"],[9,"09:00"],[10,"09:00"],[11,"10:00"],[12,"11:00"],[13,"12:00"],[14,"13:00"],
	                 [14,"14:00"],[15,"15:00"],[16,"16:00"],[17,"17:00"],[18,"18:00"],[19,"19:00"],[20,"20:00"],[21,"21:00"],[22,"22:00"],[23,"23:00"]];  
	//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml  
	var timeproxy = new Ext.data.MemoryProxy(timemodel);  
	//处理数据类型  
	//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)  
	var timereader = new Ext.data.ArrayReader({},[  
	  //name：列的名称 type：列的数据类型  
	  //mapping：列值与数据元素的映射关系  
	  {name:"timeid", type:"int", mapping:0},  
	  {name:"timename", type:"String", mapping:1}  
	]);  
	//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道  
	var timestore = new Ext.data.Store({    
	  proxy: timeproxy,  
	  reader:timereader,  
	  autoLoad:true  
	});  */ 
	var batch_timecombobox = new Ext.form.ComboBox({  
	triggerAction:"all",  
	store:timestore,  
	editable:false,  
	fieldLabel : '定时回传时间',
	width : 80,
	name : 'stat_timename',
	displayField:"timename",  
	valueField:"timeid",  
	value : '-1',
	mode:"local", //数据来本地local 来之远程服务器用remote  
	emptyText:"定时回传时间"  
	});  
	var batch_agpsbobox =  new Ext.form.ComboBox({  
		  triggerAction:"all",  
		  store:new Ext.data.Store({    
			  proxy: new Ext.data.MemoryProxy([[-1,'不设置'],[0,'未开启'],[1,'开启']]),  
			  reader: new Ext.data.ArrayReader({},[  
			                                       {name:"agpsid", type:"int", mapping:0},  
			                                       {name:"agpsname", type:"String", mapping:1}  
			                                     ]),  
			  autoLoad:true  
			}),  
		  editable:false,  
		  fieldLabel : 'AGPS',
		  displayField:"agpsname",  
		  hiddenName : 'stat_agps',
		  width : 80,
		  valueField:"agpsid",  
		  value : '-1',
		  mode:"local", //数据来本地local 来之远程服务器用remote  
		  emptyText:"AGPS"  
		});  

	//form
	var batch_posform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 300,
		layout : 'form',
		style : 'padding:0px',
		items : [{
			id : "batch_postform_set_id",
			/* 			title: "服务器参数", */
					    xtype: "fieldset",
					    bodyPadding: 5,
			/* 		    checkboxToggle: true,
					    checkboxName: "Description", */
					    items: [batch_combobox, 
								 {
							xtype : "textarea",
							width : 500,
							height : 55,
							disabled  : true,
							value : '说明：省电模式，不开启GPS，电量消耗较少，可延长设备使用时长；精准模式，开启GPS定位，消耗的电量较多，定位精度更高；追车模式，固定1分钟回传间隔，设备不休眠，消耗电量较大，请谨慎使用。'
						},
						         batch_timecombobox , 
						    	 {
						     		xtype : "textarea",
						     		disabled  : true,
						     		width : 500,
						     		height : 25,
						     		value : '说明：设置定时回传时间，设备可在下次启动指定时间回传信息。'
						     	},	{layout : 'column',
									style : 'padding:2px',
									items : [ {
										columnWidth : .4,
										layout : 'form',
										labelWidth : 100,
										labelAlign : 'left',
										items : [{
											xtype : 'textfield',
											id : 'batch_modetime_interval_time_id',
											name : 'modetime_interval_time',
											fieldLabel : '每日回传频率',
											value : '1',
											width : 80
										}]
									}, {
										layout : 'form',
										labelWidth : 60,
										items : [ {
											html : '次/天',
										} ]
									} ]
							}, {
							xtype : "textarea",   
							width : 500,
							height : 35,
							disabled  : true,
							value : '说明：每日最少定位1次，最多回传288次，回传频率高会缩短设备使用时间，请合理使用。'
						} ]
					}]
	});

	//服务器
	var batch_serverform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 300,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		style : 'padding:0px',
		items : [{
			id : "batch_serverform_set_id",
/* 			title: "服务器参数", */
		    xtype: "fieldset",
		    bodyPadding: 5,
/* 		    checkboxToggle: true,
		    checkboxName: "Description", */
		    items: [{
							layout : 'form',
							items : [ {
								xtype : 'textfield',
								name : 'stat_server_domain',
								fieldLabel : '服务器域名',
								width : 150
							} ]
						}, {
							layout : 'form',
							items : [ {
								xtype : 'textfield',
								name : 'stat_server_port',
								fieldLabel : '服务器端口',
								width : 150
							} ]
						}]
		}]
	});

	//短信信息
	var batch_notebox =  new Ext.form.ComboBox({  
		  triggerAction:"all",  
		  store:new Ext.data.Store({    
			  proxy: new Ext.data.MemoryProxy([[-1,'不设置'],[0,'关闭'],[1,'打开']]),  
			  reader: new Ext.data.ArrayReader({},[  
			                                       {name:"noteid", type:"int", mapping:0},  
			                                       {name:"notename", type:"String", mapping:1}  
			                                     ]),  
			  autoLoad:true  
			}),  
		  editable:false,  
		  fieldLabel : '短信开关',
		  displayField:"notename",  
		  hiddenName : 'stat_noteswitch',
		  width : 90,
		  valueField:"noteid",  
		  value : '-1',
		  mode:"local", //数据来本地local 来之远程服务器用remote  
		  emptyText:"短信开关"  
		});  
	var batch_noteform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 300,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		style : 'padding:0px',
		items : [{
				 id : "batch_notform_set_id",
	       /*     title: "短信参数", */
	           xtype: "fieldset",
	           bodyPadding: 5,
	    /*        checkboxToggle: true,
	           checkboxName: "Description", */
	           items: [batch_notebox, {
								layout : 'form',
								items : [ {
									xtype : 'textfield',
									name : 'stat_noteday',
									fieldLabel : '单位日',
									width : 90
								} ]
							},{
								xtype : 'textfield',
								name : 'stat_worktime',
								fieldLabel : '工作时长(分)',
								width : 80
							} , batch_agpsbobox,
							{
								xtype : 'textfield',
								name : 'stat_gpstime',
								fieldLabel : 'GPS定位时间（秒）',
								width : 80
							},new Ext.form.ComboBox({  
								  triggerAction:"all", 
								  id : 'batch_device_status_cb_id',
								  store:new Ext.data.Store({    
									  proxy: new Ext.data.MemoryProxy([['0', '不设置'],['1', '测试'],  
										                                 ['2', '待激活'],  
										                                 ['4', '已激活'],  
										                                 ['5', '已拆除']]  ),  
									  reader: new Ext.data.ArrayReader({},[  
									                                       {name:"device_status_id", type:"int", mapping:0},  
									                                       {name:"device_status_name", type:"String", mapping:1}  
									                                     ]),  
									  autoLoad:true  
									}),  
								  editable:false,  
								  fieldLabel : '终端状态',
								  displayField:"device_status_name",  
								  hiddenName : 'device_status_id',
								  width : 90,
								  valueField:"device_status_id",  
								  value : '0',
								  mode:"local", //数据来本地local 来之远程服务器用remote  
								  emptyText:"终端状态"
								})  ]
	        }]
	});
	//调试信息参数
	var batch_drow1 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_totaltime',
					fieldLabel : '累计工时(秒)',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_wakeupnum',
					fieldLabel : '唤醒次数',
					width : 80
				} ]
			} ]
	};

	var batch_drow2 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_photonum',
					fieldLabel : '光敏唤醒次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_timednum',
					fieldLabel : '时钟唤醒次数',
					width : 80
				} ]
			} ]
	};

	var batch_drow3 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_resetnum',
					fieldLabel : '复位次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_watchdognum',
					fieldLabel : '看门狗复位次数',
					width : 80
				} ]
			} ]
	};

	var batch_drow4 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_outagenum',
					fieldLabel : '断电复位次数',
					width : 90
				}]
			}, {
				columnWidth : .4,
				layout : 'form',
				labelAlign : 'left',
				labelWidth : 120,
				items : [ {
					xtype : 'textfield',
					name : 'stat_resnum',
					fieldLabel : 'res口复位次数',
					width : 80
				} ]
			} ]
	};

	var batch_drow5 =  {
			layout : 'column',
			style : 'padding:2px',
			items : [ {
				columnWidth : .4,
				layout : 'form',
				labelWidth : 100,
				labelAlign : 'left',
				items : [{
					xtype : 'textfield',
					name : 'stat_pinnum',
					fieldLabel : '引脚复位次数',
					width : 90
				}]
			} ]
	};
		

	var batch_debugform = new Ext.form.FormPanel({
		autoScroll : false,
		frame : true,
		height : 300,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		style : 'padding:0px',
		items : [{
			layout : 'form',
			items : [{
				id : "batch_debugform_set_id",
				/* title: "调试信息参数", */
	            xtype: "fieldset",
	            bodyPadding: 5,
	          /*   checkboxToggle: true,
	            checkboxName: "Description", */
	            items: [batch_drow1,batch_drow2,batch_drow3,batch_drow4,batch_drow5]
	        }]
		}]
	});
	/**
	**重置
	**/
	function  resetTabPanel(){
		batch_posform.form.reset();
		batch_serverform.form.reset();
		batch_noteform.form.reset();
		batch_debugform.form.reset();
	}
	
	var batch_stat_tabs = new Ext.TabPanel({
		region : 'center',
		margins : '3 3 3 3',
		activeTab : 0,
		id : 'batch_stat_send_command_tabs',
		defaults : {
			width : 650,
			height : 330,
			autoScroll : false
		},
		items : [ {
			title : '定位参数',
			id : 'batch_postform_tab_id',
			items : [batch_posform ]
		}, {
			title : '服务器参数',
			id : 'batch_serverform_tab_id',
			items : [batch_serverform]
		}, {
			title : '系统参数',
			id : 'batch_noteform_tab_id',
			items : [batch_noteform],
			closable : false
		}, {
			title : '调试信息参数',
			id : 'batch_debugform_tab_id',
			items : [batch_debugform],
			closable : false
		} ]
	});

	var batch_southpanel = new Ext.Panel({
		autoScroll : false,
		region : 'south',
		height : 35,
		items : [ new Ext.form.FormPanel({
			width : 650,
			frame : true,
			layout : 'form',
			labelAlign : 'right',
			style : 'padding:0px',
			items : [{
				columnWidth : 1,
				layout : 'form',
				items : [{
						name :'btn02',
						xtype :'button',
						id :'batch_setbtn',
						width :80,
						text :'批量设置',
						handler: function() {
								 var postform_obj = Ext.getCmp('batch_postform_set_id');
								 var postform_checked = isBlank(postform_obj) ; //是否显示状态
								 var serverform_obj = Ext.getCmp('batch_serverform_set_id');
								 var serverform_checked = isBlank(serverform_obj); //是否显示状态
								 var noteform_obj = Ext.getCmp('batch_notform_set_id');
								 var notform_checked = isBlank(noteform_obj); //是否显示状态
								 var debugform_obj = Ext.getCmp('batch_debugform_set_id');
								 var debugform_checked = isBlank(debugform_obj); //是否显示状态
								 var stat_arr = new Array();
								 batch_stat_tabs.items.each(function(item) {  
						                    item.show();  
						                    stat_arr.push(item.items.itemAt(0).form.getValues());  
					             });
					             var formValues=stat_arr[0];
					             var stat_worktype = null;
					             var stat_timename = null;
					             var modetime_interval_time = null;

					             if(!postform_checked){
/* 					            	       stat_worktype = formValues.stat_worktype;
					            	       stat_timename = formValues.stat_timename;
					            	       modetime_interval_time = formValues.modetime_interval_time; */
					            	       stat_worktype = formValues.stat_worktype == 0 ? null : formValues.stat_worktype ;
					            	       stat_timename = formValues.stat_timename == '不设置'  ? null : formValues.stat_timename;
					            	       modetime_interval_time = formValues.modetime_interval_time;
					             }
					           //  alert('提示' + stat_worktype + ',' + stat_timename + ',' + stat_agps + ',' +stat_locationnum + ',' + stat_worktime + ',' + stat_intervalminute + ','  + stat_intervalsencond+',' +stat_gpstime);
					             var serverValues=stat_arr[1];
					             var stat_server_domain = null;
					             var stat_server_port = null;
					             if(!serverform_checked){
					            	      stat_server_domain = serverValues.stat_server_domain;
					            	      stat_server_port =  serverValues.stat_server_port.trim() == '' ? null : serverValues.stat_server_port.trim();
					             }
					         //    alert('服务器提示'+stat_server_domain + ',' + stat_server_port);
					             var noteformValues= stat_arr[2];
					             var stat_noteswitch = null;
					             var stat_noteday = null;
					             var stat_agps = null;
					             var stat_worktime = null;
					             var stat_gpstime = null;
					             var device_status = null;
					             if(!notform_checked){
					            	       stat_noteswitch = noteformValues.stat_noteswitch == -1 ? null : noteformValues.stat_noteswitch;
					            	       stat_noteday = noteformValues.stat_noteday;
					            	       stat_worktime = noteformValues.stat_worktime;
					            	       stat_agps = noteformValues.stat_agps == -1 ? null : noteformValues.stat_agps;
					            	      /* stat_noteswitch = noteformValues.stat_noteswitch;
					            	      stat_noteday = noteformValues.stat_noteday.trim() == '' ? null :  noteformValues.stat_noteday.trim();
					            	       stat_agps = noteformValues.stat_agps; 
					            	       stat_worktime = noteformValues.stat_worktime.trim() == '' ? null : noteformValues.stat_worktime.trim();*/
					            	       stat_gpstime =  noteformValues.stat_gpstime.trim() == '' ? null : noteformValues.stat_gpstime.trim();
					            	       device_status = noteformValues.device_status_id == 0 ? null :  noteformValues.device_status_id;
					             }
					          //   alert('短信提示'+stat_noteswitch + ',' + stat_noteday);
					             var debugformValues= stat_arr[3];
					             var stat_totaltime = null;
					             var stat_wakeupnum = null ;
					             var stat_photonum = null ;
					             var stat_timednum = null ;
					             var stat_resetnum = null ;
					             var stat_watchdognum = null ;
					             var stat_outagenum = null ;
					             var stat_resnum = null ;
					             var stat_pinnum = null ;
					             if(!debugform_checked){
						                   stat_totaltime = debugformValues.stat_totaltime.trim() == '' ? null :  debugformValues.stat_totaltime.trim();
							               stat_wakeupnum = debugformValues.stat_wakeupnum.trim() == '' ? null :  debugformValues.stat_wakeupnum.trim();
							               stat_photonum = debugformValues.stat_photonum.trim() == '' ? null :  debugformValues.stat_photonum.trim();
							               stat_timednum = debugformValues.stat_timednum.trim() == '' ? null :  debugformValues.stat_timednum.trim();
							               stat_resetnum = debugformValues.stat_resetnum.trim() == '' ? null :  debugformValues.stat_resetnum.trim();
							               stat_watchdognum = debugformValues.stat_watchdognum.trim() == '' ? null :  debugformValues.stat_watchdognum.trim();
							               stat_outagenum = debugformValues.stat_outagenum.trim() == '' ? null :  debugformValues.stat_outagenum.trim();
							               stat_resnum = debugformValues.stat_resnum.trim() == '' ? null :  debugformValues.stat_resnum.trim();
							               stat_pinnum = debugformValues.stat_pinnum.trim() == '' ? null :  debugformValues.stat_pinnum.trim();
					             }
					         //    alert('调试提示1'+stat_totaltime + ',' + stat_wakeupnum +',' + stat_photonum+ ',' + stat_timednum+ ',' + stat_resetnum+ ',' + stat_watchdognum+ ',' + stat_outagenum+ ',' +stat_resnum + ',' + stat_pinnum);
					         	Ext.Ajax.request({
							                    url:  webPath +  'mgr/command_sendCommand.action',  
								    		    method : 'post',
							                    params:{  
							                    	  'ne_id' : ne_id_car,
							                    	//  'worktype' : stat_worktype,
							                    	  'modetime_mode'  : stat_worktype,
							                    	  'modetime_agps' :  stat_agps,
							                    	  'timing_timing' :  stat_timename,
							                    	  'modetime_work_time ' :  stat_worktime,
							                    	  'modetime_interval_time'  : Number(modetime_interval_time),
							                    	  'gpstime' : stat_gpstime,
							                    	  'serveradd_domain'  : stat_server_domain,
							                    	  'serveradd_port'  : stat_server_port,
							                    	  'sms_switch'  : stat_noteswitch,
							                    	  'sms_interval' : stat_noteday,
							                    	  'debug_work_hours'  : stat_totaltime,
							                    	  'debug_clock'  : stat_timednum,
							                    	  'debug_light'  : stat_photonum,
							                    	  'debug_wake'  : stat_wakeupnum,
							                    	  'debug_reset'  : stat_resetnum,
							                    	  'debug_wdt'  : stat_watchdognum,
							                    	  'debug_power' : stat_outagenum,
							                    	  'debug_res'  : stat_resnum,
							                    	  'debug_external'  : stat_pinnum
							                     },  
							                     success: function(resp,opts) {   
					                                        var respText = Ext.util.JSON.decode(resp.responseText);
						              								Ext.Msg.alert('提示', respText.msg, function() {
						              								 batch_stat_tabs.items.each(function(item) {  
						              									    item.show();  
						         					                    	item.items.itemAt(0).form.reset();  
						              								 });
						              								 batch_stat_tabs.setActiveTab(0);
						              								Ext.getCmp('batch_modetime_interval_time_id').enable();
						              							    batch_commandWindow.hide();
						              							    tree_grid_store.reload();
						              							});
						              								
							                       },   
					                           failure: function(resp,opts) {   
					                                   var respText = Ext.util.JSON.decode(resp.responseText);   
					                                   Ext.Msg.alert('错误', respText.error);   
					                            }     
					                }); 
					         }
				} ]
			}]
		}) ]
	});
	var batch_commandWindow = new Ext.Window({
		title : '命令下发',
		autoScroll : false,
		plain : false,
		iconCls : "addicon",
		// 不可以随意改变大小
		resizable : false,
		collapsible : false, // 允许缩放条
		closeAction : 'hide',
		closable : true,
		// 弹出模态窗体
		modal : 'true',
		buttonAlign : "center",
		bodyStyle : "padding:5px 0 0 5px",
		height : 340,
		width : 650,
		autoShow : true,
		layout : 'border',
		items : [batch_stat_tabs, batch_southpanel]
	});

	//=====================批量下发命令 结束==================

</script>
</body>
</html>