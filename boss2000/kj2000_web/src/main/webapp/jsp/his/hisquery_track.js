var c_height = '';
var g_company_id = '';
var track_nextPageType = '';
var  g_ne_no = '';
var  g_car_number = '';
var  g_ne_model_id ='';
var g_track_time = '0';
var map,ruler1,ruler2;
var hisstack_panel = new Ext.Panel({
	collapsible : true,
	region: 'center',
	split : true,
	title : '地图',
	html : '<div id="mapDiv" style="border:solid 1px silver; width:600px; height:400px"></div><div id="tip"><div><input type="button" value="测 距" onClick="javascript:startRuler1()"/></div></div>'
});

// 全局变量：地图面板下方的数据表格面板
var choiceTable_panel = null;

// 全局变量：地图面板下方的数据表格面板高度
var choiceTblHeight = 0;

// 监听事件：地图面板尺寸改变事件
hisstack_panel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
	document.getElementById("mapDiv").style.width = (adjWidth - 2) + "px";
	document.getElementById("mapDiv").style.height = (adjHeight - 27) + "px";
	choiceTblHeight = choiceTable_panel.getHeight();
});

// 监听事件：地图面板折叠事件
hisstack_panel.addListener('collapse', function(panel) {
	choiceTable_panel.addClass("mytop0");
	choiceTblHeight = choiceTable_panel.getHeight();
	choiceTable_panel.expand(false);
	var viewSizeObj = Ext.getBody().getViewSize();
	choiceTable_panel.setHeight(viewSizeObj.height - 34);
});

// 监听事件：地图面板展开事件
hisstack_panel.addListener('expand', function(panel) {
	choiceTable_panel.removeClass("mytop0");
	choiceTable_panel.setHeight(choiceTblHeight);
});

function loadScript() {
	  var script = document.createElement("script");
	  script.type = "text/javascript";
	  script.src = "http://webapi.amap.com/maps?v=1.3&key=48ce446f3920058454987d475b06cbde&callback=initTrack";
	  document.body.appendChild(script);
	}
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
//====================defined window start===============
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
function initTrack() {
	  var d = new Date();
	   map = new AMap.Map(mapDiv, {
	  view:new AMap.View2D({
		  center: new AMap.LngLat(116.391048,39.907564),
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
		});
		//地图绑定鼠标双击事件——鼠标变小手
		AMap.event.addListener(map,'dblclick',function(e){
			map.setDefaultCursor("url('"+webPath+"/img/closedhand.cur'),pointer");
		});
	}
Ext.onReady(function() {
	 c_height = document.body.clientHeight - 65;
	//设备盲区标志
	var device_blind_mark_renderer = function(value, metaData, record, rowIndex, cloIndex,store) {
		if (value == '0') {
			return '否';
		} else if(value == '1'){
			metaData.css='x-grid-record-green'; 
			return '是';
		} 
	};
	var choiceStore_ne = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/command_findCarInfo.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data'
		}, [ {
			name : 'ne_no'
		},{
			name : 'car_number'
		},{
			name : 'ne_model_id'
		}])
	});
	var choiceStore_track = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/command_findCarStrack.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		}, [ {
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
			name : 'device_status'
		}, {	
			name : 'move_status'
		},{	
			name : 'device_blind_mark'
		}, { 
			name : 'gps_lon'
		}, {
			name : 'gps_lat'
		}, {
			name : 'locate_way'
		}, {
			name : 'device_locate_time'
		}, {
			name : 'move_time'
		}, {
			name : 'stop_time'
		}, {
			name : 'total_move_time'
		}, {
			name : 'device_batterypower'
		}   ])
	});

 

	//================树开始====================
	var root_track = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技"  
	});  

	var loader_track = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	loader_track.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  
	var treepaneltrack2 = new Ext.tree.TreePanel({  
		    root : root_track,  
		    loader : loader_track,  
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
	    tbar:[{  
	        iconCls: 'icon-expand-all',  
	        tooltip: '展开',  
	        handler: function(){ 
	        	treepaneltrack2.expandAll();
	        	},  
	        scope: this  
	      }, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepaneltrack2.collapseAll(); 
	        	},  
	        scope: this  
	      }, '-',{  
	          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	          tooltip: '刷新',  
	          handler : function() {  
	        	  treepaneltrack2.getRootNode().reload();
	          }  
	      }, new Ext.form.TextField({
	          width: 80, 
	          id : 'monite_search_company',
	          emptyText:'快速检索'
	      }), '-', { 
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '搜索',
			          handler: function(){
			               var searchValue =Ext.getCmp("monite_search_company").getValue().trim();
			               treepaneltrack2.getLoader().baseParams.tree_search= 'search';
			               treepaneltrack2.getLoader().baseParams.company_name= searchValue;
			               treepaneltrack2.getRootNode().reload();
			               treepaneltrack2.getLoader().baseParams.tree_search= '';
			               treepaneltrack2.expandAll();
		              }
		        }]
	});  
	treepaneltrack2.addListener('click',function(node, e){
			g_company_id = node.id;
		    choiceStore_ne.load({
				params : {
					'company_id' : g_company_id
					}
				});
	});	
	///==============树结束================
	//===========终端编号 开始=====================

	var checkModelForChoice_ne = new Ext.grid.ColumnModel([ 
	               {
						header : "终端编号",
						width : 150,
						dataIndex : 'ne_no'
	               },
					{
						header : "编号",
						width : 150,
						dataIndex : 'car_number'
					},
					{
						header : "终端型号",
						width : 0,
						hidden : true,
						dataIndex : 'ne_model_id'
					}]);

	var choiceTable_ne = new Ext.grid.GridPanel(
			{
				height : c_height,
				cm : checkModelForChoice_ne,
				autoSrcoll : true,
				viewConfig : {
					forceFit : false,
				},
				store : choiceStore_ne,
				tbar : ['-',new Ext.form.TextField({
						id : "ne_no_s",
						width : 115,
						emptyText : '终端编号'
					}),'-',{  
				          icon :  webPath + 'img/icon/search_icon.jpg',
				          tooltip: '查找',  
				          handler : function() {  
				        	  choiceStore_ne.load({
				  				params : {
				  					'company_id' : g_company_id,
				  					'ne_no' : Ext.getCmp("ne_no_s").getValue() 
				  					}
				  				});
				          }  
				      }]
			});
	choiceTable_ne.addListener("rowclick", function(row, rowIndex, e) {
		var selArray = 	choiceTable_ne.getSelectionModel().getSelections();
		var rowcnt = selArray.length; 
		if(rowcnt == 1){
				track_nextPageType = 'click';
				g_ne_no = selArray[0].get('ne_no');
				g_car_number = selArray[0].get('car_number');
				g_ne_model_id =selArray[0].get('ne_model_id');
				reloadData();
		}
	});
	//===========终端编号 结束=====================
	var selectModelForChoice_track = new Ext.grid.CheckboxSelectionModel({
			checkOnly : false,
			singleSelect : false
		});
		var checkModelForChoice_track = new Ext.grid.ColumnModel([ selectModelForChoice_track,
				{
					header : "编号",
					width : 120,
					dataIndex : 'car_number',
					hidden : false
				}, {
					header : "所属企业",
					width : 100,
					dataIndex : 'company_name',
					hidden : false
				}, {	
					header : "终端编号",
					width : 180,
					dataIndex : 'ne_no',
					hidden : false
				}, {
					header : "地理位置",
					width : 280,
					dataIndex : 'geographical_address'
				}, { 			
					header : "工作模式",
					width :80,
					dataIndex : 'device_mode',
					renderer : device_mode_render
				},{ 			
					header : "启停状态",
					width : 80,
					dataIndex : 'move_status',
					renderer : move_status_renderer
				}, {
					header : "运动时间(分)",
					width : 80,
					dataIndex : 'move_time'
				},{
					header : "停止时间(分)",
					width : 80,
					dataIndex : 'stop_time'
				},{
					header : "总运动时间(小时)",
					width :100,
					dataIndex : 'total_move_time',
					renderer: changeTime 
				},{ 			
					header : "设备状态",
					width : 80,
					dataIndex : 'device_status',
					renderer : device_status_renderer
				},{ 			
					header : "盲区",
					width : 60,
					dataIndex : 'device_blind_mark',
					renderer : device_blind_mark_renderer,
					hidden : true
				},{ 
					header : "经度",
					width : 80,
					hidden : false,
					dataIndex : 'gps_lon'
				}, {
					header : "纬度",
					width :80,
					hidden : false,
					dataIndex : 'gps_lat'
				}, {
					header : "定位方式",
					width : 80,
					renderer : locate_wayrender,
					dataIndex : 'locate_way'
				},{
					header : "定位时间",
					width : 120,
					dataIndex : 'device_locate_time'
				}, {
					header : "电池电量",
					width : 100,
					dataIndex : 'device_batterypower',
					renderer: change_batterypower
				}]);

		var time_combox = new Ext.form.ComboBox({
			id : 'track_time_combox_s',
			width : 115,
			xtype : 'combo',
			name : 'track_time',
			anchor : '100%',
			emptyText : '请选择时间',
			mode : 'local',
			value : '0',
			store : new Ext.data.SimpleStore({
				fields : [ 'value', 'text' ],
				data : [[ '0', '最近一天' ],[ '1', '最近三天' ], [ '2', '最近一周' ], [ '3', '最近一月' ], [ '4', '最近三月' ], [ '5', '最近一年' ] ]
			}),
			triggerAction : 'all',
			valueField : 'value',
			displayField : 'text',
			listeners : {
					'select' : function (obj,  record,  index ){	
						track_nextPageType = 'search';
						g_track_time = index;
						reloadData();
					} 
				} 
		})
		var choiceTable_track = new Ext.grid.GridPanel(
				{
					height : 200,
					sm : selectModelForChoice_track,
					cm : checkModelForChoice_track,
					viewConfig : {
						forceFit : false,
						autoSrcoll : true,
					},
					store : choiceStore_track,
					 bbar :[/*time_combox,*/new Ext.PagingToolbar( {
							id :'ptb',
							pageSize : page_size,
							store :choiceStore_track,
							displayInfo :true,
							displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
							emptyMsg :"没有记录"
						}),'-',{
							// start hjb 2015-12-31
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
								var count=choiceTable_track.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								//exportxecel
								 window.location.href =  webPath + 'mgr/command_exportxecelCarsTrack.action?'
								    + 'ne_no=' + encodeURIComponent(g_ne_no) +'&ne_model_id='+g_ne_model_id;
							}
						// end hjb 2015-12-31
						}]
				});
		
		function reloadData(){
			choiceStore_track.baseParams={
					'nextPageType' : track_nextPageType,
					'ne_no' : g_ne_no,
					'car_number' : g_car_number,
					'company_id' : g_company_id,
					'ne_model_id' : g_ne_model_id,
					'track_time' : g_track_time,
					start:0,
					limit:page_size
			};
			if(g_ne_model_id==201){
				checkModelForChoice_track.setHidden(5,false);
				checkModelForChoice_track.setHidden(6,false);
			}else if(g_ne_model_id==101||g_ne_model_id==152){
				checkModelForChoice_track.setHidden(5,true);
				checkModelForChoice_track.setHidden(6,false);
			}else{
				checkModelForChoice_track.setHidden(5,false);
				checkModelForChoice_track.setHidden(6,true);
			}
			choiceStore_track.load({});
	}
		//===============定位地图表格事件 开始======
		choiceTable_track.addListener("rowclick", function(row, rowIndex, e) {
			var selArray = 	selectModelForChoice_track.getSelections();
			var rowcnt = selArray.length; 
		//	var arr = new Array();//经纬度坐标数组                 
			if(rowcnt > 0){
	              map.clearMap();
				  var l_gps_lon = null;//定位中心经度
				  var l_gps_loc = null; //定位中心纬度
					for(var i =0; i <rowcnt; i++){
						   var gps_lon = selArray[i].get('gps_lon');//经度
						   var gps_loc = selArray[i].get('gps_lat'); //纬度
						   if(!isBlank(gps_lon) || !isBlank(gps_loc)){
							   		   l_gps_lon = gps_lon;
							   		   l_gps_loc = gps_loc;
//							   		arr.push(new AMap.LngLat(l_gps_lon,l_gps_loc));     
									  var geo_address = selArray[i].get('geographical_address');//地理位置
									  var marker3 = new AMap.Marker({                 
										    map:map, //将点添加到地图                 
										    position:new AMap.LngLat(gps_lon,gps_loc),                    
//										    icon:" http://webapi.amap.com/images/"+ (i + 1)+".png  ",//marker图标，直接传递地址url                 
										    icon: webPath + "img/icon/"+ (i + 1)+".png",//marker图标，直接传递地址url                 
										    offset:new AMap.Pixel(-10,-35) //相对于基点的位置                 
										 }); 
									  var info3 = [];                 
									  info3.push("<b> " + geo_address + "</b>");                 
									  info3.push("  电话 :  010-84107011   邮编 : 100111");                 
									  info3.push("  地址 : " + geo_address);                 
				     			   	   var info =createInfoWindow(geo_address+'&nbsp;&nbsp;',"<img src='http://tpc.googlesyndication.com/simgad/5843493769827749134' style='position:relative;float:left;margin:0 5px 5px 0;'>地址："+geo_address+"<br/><a href='#'>&nbsp;</a>");
				     				   eval("var infoWindow_" + i + " = new AMap.InfoWindow({isCustom:true, content:info,offset:new AMap.Pixel(16, -45)}); ")
				     				   eval("var aa =  function (e) {infoWindow_"+i+".open(map, e.target.getPosition());}");
				     			 	  AMap.event.addListener(marker3, "click", aa);
						   }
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
				/*	  var arr = new Array();//经纬度坐标数组                 
					  arr.push(new AMap.LngLat(116.403322,39.920255));                   
					  arr.push(new AMap.LngLat(116.410703,39.897555));                   
					  arr.push(new AMap.LngLat(116.402292,39.892353));                   
					  arr.push(new AMap.LngLat(116.389846,39.891365));        
					                 
					  var polygon=new AMap.Polygon({                 
					    map:map,//要显示覆盖物的地图对象                 
					    path:arr,  //多边形顶点经纬度数组                 
					    strokeColor:"#0000ff",//线颜色                 
					    strokeOpacity:0.2,//线透明度                 
					    strokeWeight:3,   //线宽                 
					//    fillColor: "red", //填充色                 
					    fillOpacity: 0.35 //填充透明度                 
					  });   */          
					
			}else{
				map.clearMap();
			}
		});
		//===============定位地图表格结束======
		
		choiceTable_panel = new Ext.Panel({
			region : 'south',
			layout: 'fit',
			split:true,
			collapsed : false,
			collapsible : true,
			height : 150,
			items : [ choiceTable_track ]
		});
		
		var leftpane_trackl = new Ext.Panel({
			layout : 'border',
			region : 'center',
			split:true,
			width : 1000,
			items : [{region : 'west',
						layout: 'fit',
						collapsed : false,
						collapsible : true,
						width : 220,
						split:true,
						items : [choiceTable_ne]
				},{region : 'center',
					layout : 'border',
					split:true,
					collapsed : false,
					collapsible : false,
					width : 750,
					items : [ hisstack_panel, choiceTable_panel]
			}]
		});
		
		var viewSizeObj = Ext.getBody().getViewSize();
		var panelWidth = viewSizeObj.width;
		var panelHeight = viewSizeObj.height;
		
		var trackMgrPanel = new Ext.Panel({
			renderTo : 'histrack_div',
			width : panelWidth,
			height : panelHeight,
			layout : 'border',
			items : [ {
				region : 'west',
				width : 200,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepaneltrack2 ]
			}, {
				region : 'center',
				layout : 'fit',
				width : 1000,
				height : c_height,
				items : [ 
				         leftpane_trackl
				         ]
			} ]
		});
		
		// 页面尺寸发生改变
		Ext.EventManager.onWindowResize(function() {
			
			var viewSizeObj = Ext.getBody().getViewSize();
			trackMgrPanel.setSize(viewSizeObj.width, viewSizeObj.height);
			
			//document.getElementById("mapDiv").style.width = (viewSizeObj.width - 315) + "px";
			//document.getElementById("mapDiv").style.height = (viewSizeObj.height - 190) + "px";
			
		});
		
	loadScript();
});
