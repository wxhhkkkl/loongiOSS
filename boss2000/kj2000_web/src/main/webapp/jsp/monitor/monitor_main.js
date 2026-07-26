
var selCompany = new Object();
var selCar = new Object();
var selNe = new Object();
var deSelNe = new Object();
var selCarsMap = new Map();
var selNesMap = new Map();
var markerMap = new Map();
var searchValue_org='';
var selNeIds = '';
var selDeviceStatus = '';

var gps_lon_bj = 116.397428;
var gps_lat_bj = 39.90923;
var displayStatus = 'none';
var isAutoRefreshNe = false;
 
var monitor_nextPageType = '';
var cluster, markers = [];
var search_type=1;
var flag1='';
var southPanelHeight=150;
var rightPanelWidth=320;

function startRuler1() {
	ruler1.turnOn();
	switchCursor();
};
function getLngLat() {
	ruler1.turnOn();
	switchCursor();
};

var picpanel = new Ext.Panel({
	collapsed : false,
	collapsible : true,
	region : 'center',
	split : true,
	title : '地图',
	html : '<div >经纬度：<input style="width:200px;" id="txtCoordinate" type="text"></div>'+
		'<div id="mapDiv" style="border:solid 1px silver; width:600px; height:400px;"></div>'+
		'<div id="tip"><div><input type="button" value="测 距" onClick="javascript:startRuler1()"/></div></div>'
	
});

var choiceTblHeight = 0;
picpanel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
	document.getElementById("mapDiv").style.width = (adjWidth - 2) + "px";
	document.getElementById("mapDiv").style.height = (adjHeight - 27) + "px";
	choiceTblHeight = left_tab_panel.getHeight();
});
picpanel.addListener('collapse', function(panel) {
	left_tab_panel.addClass("setPanelTopCls");
	choiceTblHeight = left_tab_panel.getHeight();
	left_tab_panel.expand(false);
	var viewSizeObj = Ext.getBody().getViewSize();
	left_tab_panel.setHeight(viewSizeObj.height - 32);
});
picpanel.addListener('expand', function(panel) {
	left_tab_panel.removeClass("setPanelTopCls");
	left_tab_panel.setHeight(choiceTblHeight);
});
var sinit =function(){
	if(search_type==1){
		search_type=2;
	};
	if(search_type==2){
		search_type=1;
	};
};
//====================defined window start===============
function switchCursor() {
	map.setDefaultCursor("url('" + webPath + "/img/ruler.cur'),pointer");
};

//构建自定义信息窗体
function createInfoWindow(title, content) {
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
	middle.style.backgroundColor = 'white';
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
};

//关闭信息窗体
function closeInfoWindow() {
	map.clearInfoWindow();
};
//====================defined window end===============

//===================== south Ne GridPanel begin ======================
var southNeStore = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findCarByCompanyIdOffline.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [{
		name : 'ne_id'
	}, {
		name : 'device_name'
	},{
		name : 'company_name'
	}, {
		name : 'ne_no'
	}, {
		name : 'geographical_address'
	}, {
		name : 'gps_lat'
	}, {
		name : 'gps_lon'
	}, {
		name : 'manager'
	}, {
		name : 'manager_phone'
	}, {
		name : 'province_id'
	}, {
		name : 'city_id'
	}, {
		name : 'region_id'
	}, {
		name : 'geographical_address'
	}, {
		name : 'scene1_id'
	}, {
		name : 'scene2_id'
	}, {
		name : 'tariff_package_id'
	}, {
		name : 'device_status'
	}, {
		name : 'stop_time'
	}, {
		name : 'move_time'
	},{
		name : 'package_name'
	},{
		name : 'online_status'
	}, {
		name : 'offline_time'
	}])
});

var cmSouthNeGrid = new Ext.grid.ColumnModel([{
	header : "所属组织",
	width : 60,
	hidden : false,
	dataIndex : 'company_name'
}, {
	header : "编号",
	dataIndex : 'ne_id',
	hidden : true,
	width : 80
},{
	header : "SN码",
	width : 100,
	dataIndex : 'ne_no'
},{
	header : "别名",
	width : 100,
	dataIndex : 'device_name'
},{
	header : "位置",
	width : 250,
	dataIndex : 'geographical_address'
},{
	header : "管理人",
	width : 70,
	dataIndex : 'manager'
}, {
	header : "管理人联系方式",
	width : 100,
	dataIndex : 'manager_phone'
},{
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
	header : "套餐",
	width :80,
	renderer:tariff_package_render,
	dataIndex : 'tariff_package_id'
}, {
	header : "离线时间(天)",
	width : 100,
	dataIndex : 'offline_time',
	hidden : true
}]);

var southNeGridPanel = new Ext.grid.GridPanel({
	height : 150,
	cm : cmSouthNeGrid,
	viewConfig : {
		forceFit : true
	},
	store : southNeStore
});

southNeGridPanel.addListener("rowclick", function(grid, rowIndex, e) {
	var record = grid.getStore().getAt(rowIndex).data;
//	console.log(record);
	var neres = NeRes(record);
	
	//console.log(neres);
	
	showInfoWindowByRes(neres);
});

southNeStore.on('load', function(store, records, options) {
	//map.setFitView();
	autoCheckGridHead(neGridPanel);
});

var reloadSouthNeStore = function() {
	southNeStore.removeAll();
	//console.log('reloadSouthNeStore----------------------------'+ne_nos);
	if (!isBlank(selCompany)) {
		southNeStore.load({
			params : {
				'company_id' : selCompany.company_id,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			}
		});
	}
};

var tmrLoadGridStore;
var reloadSouthNeStoreDefer = function() {
	//buffer: 3000,
	//reloadSouthNeStore(ne_nos);
	if (tmrLoadGridStore) {
		window.clearTimeout(tmrLoadGridStore);
	}
	tmrLoadGridStore = window.setTimeout(function() {
		reloadSouthNeStore();
	}, 600);
};
//===================== south Ne GridPanel end ======================
//=======================================================
	Ext.ux.ComboBoxTree = function(){ 
	  this.treeId = Ext.id()+'-tree'; 
	  this.maxHeight = arguments[0].maxHeight || arguments[0].height || this.maxHeight; 
	  this.tpl = new Ext.Template('<tpl for="."><div style="height:'+this.maxHeight+'px"><div id="'+this.treeId+'"></div></div></tpl>'); 
	  this.store = new Ext.data.SimpleStore({fields:[],data:[[]]}); 
	  this.selectedClass = ''; 
	  this.mode = 'local'; 
	  this.triggerAction = 'all'; 
	  this.onSelect = Ext.emptyFn; 
	  this.editable = false; 
	  //all:所有结点都可选中 
	  //exceptRoot：除根结点，其它结点都可选（默认） 
	  //folder:只有目录（非叶子和非根结点）可选 
	  //leaf：只有叶子结点可选 
	  this.selectNodeModel = arguments[0].selectNodeModel || 'exceptRoot'; 
	   
	  this.addEvents('afterchange'); 

	  Ext.ux.ComboBoxTree.superclass.constructor.apply(this, arguments); 

	}; 

	Ext.extend(Ext.ux.ComboBoxTree,Ext.form.ComboBox, { 
	  expand : function(){ 
	          Ext.ux.ComboBoxTree.superclass.expand.call(this); 
	          if(this.tree.rendered){ 
	                  return; 
	          } 

	          Ext.apply(this.tree,{height:this.maxHeight, border:false, autoScroll:true}); 
	          if(this.tree.xtype){ 
	                  this.tree = Ext.ComponentMgr.create(this.tree, this.tree.xtype); 
	          } 
	          this.tree.render(this.treeId); 
	           
	          var root = this.tree.getRootNode(); 
	          if(!root.isLoaded()) 
	                  root.reload(); 

	          this.tree.on('click',function(node){ 
	                  var selModel = this.selectNodeModel; 
	                  var isLeaf = node.isLeaf(); 
	                   
	                  if((node == root) && selModel != 'all'){ 
	                          return; 
	                  }else if(selModel=='folder' && isLeaf){ 
	                          return; 
	                  }else if(selModel=='leaf' && !isLeaf){ 
	                          return; 
	                  } 
	                   
	                  var oldNode = this.getNode(); 
	                  if(this.fireEvent('beforeselect', this, node, oldNode) !== false) { 
	                          this.setValue(node.id); 
	                          this.collapse(); 

	                          this.fireEvent('select', this, node, oldNode); 
	                          (oldNode !== node) ? this.fireEvent('afterchange', this, node, oldNode) : ''; 
	                  } 
	          }, this); 
		}, 
			
		// 重写onViewClick，使展开树结点是不关闭下拉框      
		onViewClick : function(doFocus) {     
			    var index = this.view.getSelectedIndexes()[0], s = this.store, r = s.getAt(index);     
			    if (r) {     
			        this.onSelect(r, index);     
			    }     
			    if (doFocus !== false) {     
			        this.el.focus();     
			    }     
		},     
			
	  setValue : function(id) { 
	          try { 
	                  if(!Ext.isEmpty(id)){
	                          var node; 
	                          if(this.tree.getNodeById){ 
	                                  node = this.tree.getNodeById(id); 
	                          } 
	                          if (node) { 
	                                  this.node = node; 
	                                  var text = node.text; 
	                                  this.lastSelectionText = text; 
	                                  if (this.hiddenField) { 
	                                          this.hiddenField.value = node.id; 
	                                  } 
	                                  Ext.form.ComboBox.superclass.setValue.call(this, node.id); 
	                                  Ext.form.ComboBox.superclass.setRawValue.call(this, text); 
	                          } else { 
	                                  Ext.form.ComboBox.superclass.setValue.call(this, id); 
	                          } 
	                  } 
	          } catch (e) { 

	          } 
	          this.value = id; 
	  }, 

	//  setNode : function(node){ 
//	            this.node = node; 
//	      var text = node.text; 
//	      this.lastSelectionText = text; 
//	      if(this.hiddenField){ 
//	          this.hiddenField.value = node.id; 
//	      } 
//	      Ext.form.ComboBox.superclass.setValue.call(this, text); 
//	      this.value = node.id; 
	//  }, 

		getValue : function(){ 
		    return typeof this.value != 'undefined' ? this.value : ''; 
		}, 

	  getNode : function(){ 
	          return this.node; 
	  }, 

	  clearValue : function(){ 
	          Ext.ux.ComboBoxTree.superclass.clearValue.call(this); 
	          this.node = null; 
	  }, 
	   
	  // private 
		destroy: function() { 
		            Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
		            Ext.destroy([this.node,this.tree]); 
		            delete this.node; 
		} 
	}); 

	Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//===================== company tree begin ======================
var companyRoot = new Ext.tree.AsyncTreeNode({
	id : "root",
	text : "北京康加科技有限公司"
});

var companyLoader = new Ext.tree.TreeLoader({
	url : webPath + 'mgr/orgUser_loadOrgDeviceStatus.action'
});

companyLoader.on("beforeload", function(loader, node) {
	loader.baseParams.companyId = node.id;
});
companyLoader.on("load", function(loader,node){ 
	expandPath2(node,companyTreePanel);
});
/*
 companyRoot.expand(false, false);
 companyRoot.on('load',function(){
 companyRoot.expandChildNodes(false);
 });
 */
var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var companyTreePanel = new Ext.tree.TreePanel({
	root : companyRoot,
	region : 'center',
	loader : companyLoader,
	height : Ext.getBody().getViewSize().height - 180,
	split : true,
	collapsible : false,
	border : true, //表框
	autoScroll : true, //自动滚动条
	animate : true, //动画效果
	rootVisible : false, //根节点是否可见
	expanded : true,
	tbar : [{
		iconCls : 'icon-expand-all',
		tooltip : '展开',
		handler : function() {
			companyTreePanel.expandAll();
		},
		scope : this
	}, '-', {
		iconCls : 'icon-collapse-all',
		tooltip : '收缩',
		handler : function() {
			companyTreePanel.collapseAll();
		},
		scope : this
	}, '-', {
		icon : webPath + 'img/extjs/default/grid/refresh.gif',
		tooltip : '刷新',
		handler : function() {
			companyTreePanel.getRootNode().reload();
			Ext.getCmp("monite_search_company").setValue('');
			// window.location.reload();
		}
	},
	new Ext.form.TextField({
		width : 110,
		id : 'monite_search_company',
		emptyText : '快速检索组织',
		 enableKeyEvents: true,
		listeners:{
    		render: function(f){
    			this.filter = new QM.ux.TreeFilter(companyTreePanel,{
    				clearAction : 'expand',
    				ignoreFolder:false
    			});
    		},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                	if(e.getKey()==13){
                		searchValue_org =Ext.getCmp("monite_search_company").getValue().trim();
                		companyTreePanel.expandAll();
                		buffer:100;
                		searchtree.delay(1000);
                	}
                  },buffer: 350
              }
    	}
	}), '-', 
	new Ext.form.Label({
		text : '包含下级:',
	}),				
	isQueryChildrenCheckBox, 
	{
		icon : webPath + 'img/icon/search_icon.jpg',
		tooltip : '搜索',
		handler : function() {
			searchValue_org = Ext.getCmp("monite_search_company").getValue().trim();
			if (!isBlank(searchValue_org)) {
				companyTreePanel.expandAll();
       		  buffer:100;
	        	  searchtree.delay(1000);
//				companyTreePanel.getLoader().baseParams.tree_search = 'search';
//				companyTreePanel.getLoader().baseParams.company_name = searchValue;
//				companyTreePanel.getRootNode().reload();
//				companyTreePanel.getLoader().baseParams.tree_search = '';
//				companyTreePanel.expandAll();
			}
		}
	}]
});
var searchtree = new Ext.util.DelayedTask(function(){
	Ext.getCmp("monite_search_company").filter.filter(searchValue_org);
});
companyTreePanel.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
});	
companyTreePanel.addListener('click', function(node, e) {
	selCompany.company_name = node.text;
	selCompany.company_id = node.id;

	monitor_nextPageType = "treeSearch";
 
	resetSelectNes();
	reloadNeData();
	reloadSouthNeStore();
	
	loadMap();
		
});

//===================== company tree end ======================

 
//===================== ne Grid begin ======================
var neGridStore = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findCarCmdByCompanyId.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, ['ne_id', 'device_name', 'ne_no', 'device_locate_time', 'device_mode', 'device_status', 'ack_status', 'geographical_address', 'gps_lat', 'gps_lon', 'ne_model_id', 'stop_time','manager','manager_phone','package_name','online_status','company_name'])
});


var smNeGrid = new Ext.grid.RowSelectionModel({
	checkOnly : false,
	singleSelect : true,
	handleMouseDown : Ext.emptyFn,
	listeners : {
		'rowselect' : function(sm, rowIndex, record) {
			var pageIndex = Ext.getCmp('ptb').getPageData().activePage;
			var selObj = record.data;
			selObj.iconIndex = rowIndex + (pageIndex - 1) * page_size;
			var neRes = NeRes(selObj);
			
			if (!selNesMap.exists(neRes.ResID)) {
				selNesMap.put(neRes.ResID, neRes);
				createGDMarker(neRes);
				map.setFitView();
				//reloadSouthNeStoreDefer(getSelectNeNos(selNesMap));
			}
		},
		'rowdeselect' : function(sm, rowIndex, record) {
			var selObj = record.data;
			selObj.iconIndex = '';
			var neRes = NeRes(selObj);
			deSelNe = neRes;
//			if (selNesMap.exists(neRes.ResID)) {
//				selNesMap.remove(neRes.ResID);
//				//removeGDMarkerByRes(neRes);
//				// reloadSouthNeStoreDefer(getSelectNeNos(selNesMap));
//			}
		},
		'selectionchange' : function(sm) {
			//console.log("selectionchange--"+ sm.getSelections().length);
		},
		'beforerowselect' : function(sm, rowIndex, keepExisting, record) {
			//console.log("beforerowselect--" + rowIndex + '--' + record.get('ne_no'));
			//return false;//取消选择
		}
	}
});

var cmNeGrid = new Ext.grid.ColumnModel({
	columns : [ {
		header : 'id',
		dataIndex : 'ne_id',
		sortable : true,
		hidden : true,
		width : 40,
		menuDisabled : true
	}, {
		header : '别名',
		menuDisabled : true,
		dataIndex : 'device_name',
		width : 60
	}, {
		header : 'SN码',
		menuDisabled : true,
		dataIndex : 'ne_no',
		width : 90
	}, {
		header : '状态',
		menuDisabled : true,
		dataIndex : 'device_status',
		renderer : device_status_render,
		width : 50
	}]
});

var neGridPanel = new Ext.grid.GridPanel({
	id : 'neGridPanel',
	sm : smNeGrid,
	height : 200,

	stripeRows : true,
	autoSrcoll : true,
	viewConfig : {
		forceFit : true
	},
	store : neGridStore,
	//	bbar : pager,
	colModel : cmNeGrid,
	tbar : [{
		icon : webPath + 'img/extjs/default/grid/refresh.gif',
		tooltip : '刷新',
		handler : function() {
			reloadNeData();
		}
	}, 
//	new Ext.form.Checkbox({
//		name : 'autoRefreshChk',
//		id : 'autoRefreshChk',
//		tooltip : '开启自动刷新',
//		checked : false,
//		inputValue : 'on',
//		disabled : false,
//		boxLabel : '',
//		listeners : {
//			"check" : function(obj, ischecked) {
//				isAutoRefreshNe = ischecked;
//			}
//		}
//	}),
	 '-', new Ext.form.TextField({
		id : "ne_no_nepanel",
		width : 120,
		emptyText : '设备SN或别名'
	}),  '-', new Ext.form.ComboBox({
		id : 'teminal_device_status',
		width : 60,
		xtype : 'combo',
		name : 'device_status',
		anchor : '100%',
		emptyText : '请选择状态',
		mode : 'local',
		store : new Ext.data.SimpleStore({
			fields : ['value', 'text'],
			data : [['', '全部'],['0', '初始化'], ['1', '待激活'],['2', '已激活']]
		}),
		triggerAction : 'all',
		valueField : 'value',
		displayField : 'text',
		value : '',
		listeners : {
			'select' : function(obj, record, index) {
				selDeviceStatus = record.get('value');

				if (index == 0) {
					neGridStore.clearFilter();
				} else {
					neGridStore.filterBy(function(record) {
						return record.get('device_status') == selDeviceStatus;
					});
				};
				reloadNeData();
			}
		}
	}),{
		icon : webPath + 'img/icon/search_icon.jpg',
		tooltip : '查找',
		handler : function() {
			//WSCarMove.send('afdasfasdf');
			//WSCarMove.send('{"action":"SUBSCRIBE","msgRes":{"resType":"ne","resID":"123","ne_nos":"03947374778,20411981947"}}');
			monitor_nextPageType = "Search";
			resetSelectNes();
			reloadNeData();
		}
	}],
	bbar : [new Ext.PagingToolbar({
		id : 'ptb',
		pageSize : page_size,
		store : neGridStore,
		displayInfo : true,
		displayMsg : '共 {2}条',
		emptyMsg : "无数据"
	})]
});

neGridPanel.addListener("rowclick", function(grid, rowIndex, e) {
	var record = grid.getStore().getAt(rowIndex).data;
//	console.log(record);
	var neres = NeRes(record);
	if (smNeGrid.isSelected(rowIndex)) {
		showInfoWindowByRes(neres);
	} else {
		if (isBlank(deSelNe) || deSelNe.ResID != neres.ResID) {
			showInfoWindowByRes(neres);
		}
		deSelNe = null;
	}
});

neGridPanel.addListener('cellclick', function(grid, rowIndex, colIndex, event) {
	smNeGrid.selectRow(rowIndex);
	var record = grid.getStore().getAt(rowIndex).data;
	var neres = NeRes(record);
		showInfoWindowByRes(neres);
});

neGridPanel.store.on('load', function(store, records, options) {
	var selRecords = [];
	for (var i = 0; i < records.length; i++) {
		var record = records[i];
		var selObj = record.data;
		if (selNesMap.exists(selObj.ne_id)) {
			selRecords.push(record);
			selObj.iconIndex = i;
			var neRes = NeRes(selObj);
			selNesMap.put(neRes.ResID, neRes);
		}
	}
	// if (selRecords.length > 0) {
	// 	smNeGrid.selectRecords(selRecords);
	// }
	autoCheckGridHead(neGridPanel);
}, this, {
	delay : 100
});
//===================== ne Grid end ======================



//===================== functionDefine begin ======================

var unlock =function(ResFullID){
	var marker =markerMap.get(ResFullID);
	
	var newObj = marker.extData;
	cluster.removeMarker(marker);
	marker = new AMap.Marker({
		//map : map,
		autoRotation : false,
		animation : 'AMAP_ANIMATION_NONE',
		draggable : true,
		title : newObj.ResFullName,
		position : [newObj.gps_lon || gps_lon_bj, newObj.gps_lat || gps_lat_bj],
		icon : newObj.icon,
		content : newObj.iconIndex ? '<div class="marker" >' + (newObj.iconIndex + 1 || '') + '</div>' : '',
		offset : new AMap.Pixel(-10, -35)
	});
	marker.setLabel({
		offset : new AMap.Pixel(-40, -20),
		content : newObj.ResName
	});
	
	marker.extData = newObj;
	//marker.content = createInfoContent(infoObj);
	marker.on('click', markerClick);
	marker.on('dragend',markerOver);
	markerMap.put(newObj.ResFullID, marker);
	cluster.addMarker(marker);
};
 
var markerOver = function(e){
	var lnglat = e.lnglat;
	var newObj = e.target.extData;
	var marker = markerMap.get(newObj.ResFullID);
	cluster.removeMarker(marker);
	Ext.Ajax.request({
		url:webPath+'mgr/device_updateNeInfo.action',
		params:{'ne_id':newObj.ResID,'gps_lon':lnglat.getLng(),'gps_lat':lnglat.getLat()},
		success:function(request,options){
			var json = Ext.util.JSON.decode(request.responseText);
			if(json.msg!="success"){
				Ext.Msg.alert("信息","更新设备信息出错,请重新操作");
			}else{
				newObj.isLocate=lnglat.getLng() && lnglat.getLat();
				newObj.gps_lon=lnglat.getLng();
				newObj.gps_lat=lnglat.getLat();
				marker = createGDMarker(newObj);
				selNesMap.put(newObj.ResID, newObj);
				cluster.addMarker(marker);
			}
			
		}
	});
	
};
var reloadNeData = function() {
	neGridStore.baseParams = {
		'nextPageType' : monitor_nextPageType,
		'companyId' : selCompany.company_id,
		'ne_no' : Ext.getCmp("ne_no_nepanel").getValue(),
		'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		'device_status' : selDeviceStatus,
		start : 0,
		limit : page_size
	};
//	limitQuery('',neGridStore);
	neGridStore.load({});
};

var clearGDMarker = function() {
	markerMap.clear();
	if (!isBlank(map)) {
		map.clearMap();
	}
};

var resetSelectNes = function() {
	clearGDMarker();
	selNesMap.clear();
	selNe = new Object();
};

var createAllGDMarker = function() {
	var keyset = selNesMap.keySet();

	for (var i = 0; i < keyset.length; i++) {
		var key = keyset[i];
		var neres = selNesMap.get(keyset[i]);
		createGDMarker(neres);
	}
	map.setFitView();
};

var createGDMarker = function(infoObj) {
	var marker = new AMap.Marker({
		//map : map,
		autoRotation : false,
		animation : 'AMAP_ANIMATION_NONE',
		
		title : infoObj.ResFullName,
		position : [infoObj.gps_lon || gps_lon_bj, infoObj.gps_lat || gps_lat_bj],
		icon : infoObj.icon,
		content : infoObj.iconIndex ? '<div class="marker" >' + (infoObj.iconIndex + 1 || '') + '</div>' : '',
		offset : new AMap.Pixel(-10, -35)
	});
	marker.setLabel({
		offset : new AMap.Pixel(-40, -20),
		content : infoObj.ResName
	});
	
	marker.extData = infoObj;
	//marker.content = createInfoContent(infoObj);
	marker.on('click', markerClick);
	markerMap.put(infoObj.ResFullID, marker);
	//closeGDMarkerCarton(marker);
	return marker;
};

var updateAllGDMarker = function() {
	var keyset = markerMap.keySet();
	for (var i = 0; i < keyset.length; i++) {
		var key = keyset[i];
		var marker = markerMap.get(keyset[i]);
		var resobj = marker.extData;
		if (resobj.ResType == 'ne') {
			if (selNesMap.exists(resobj.ResID)) {
				var infoObj = selNesMap.get(resobj.ResID);
				updateGDMarker(marker, infoObj);
			} else {
				updateGDMarker(marker, selNe);
			}
		} else if (resobj.ResType == 'car') {
			if (selCarsMap.exists(resobj.ResID)) {
				var infoObj = selCarsMap.get(resobj.ResID);
				updateGDMarker(marker, infoObj);
			}
		}
	}
	//marker.getPosition();
};

var updateGDMarker = function(marker, infoObj) {
	marker.setPosition([infoObj.gps_lon, infoObj.gps_lat]);
	marker.setAnimation("AMAP_ANIMATION_NONE");
	marker.setTitle(infoObj.ResFullName);
	marker.setLabel({
		offset : new AMap.Pixel(-40, -20),
		content : infoObj.ResName
	});
	marker.extData = infoObj;
	marker.content = createInfoContent(infoObj);
	closeGDMarkerCarton(marker);
};

var removeGDMarker = function(marker) {
	//map.remove([marker]);
	try {
		var infoObj = marker.extData;
		if (infoObj && markerMap.exists(infoObj.ResFullID)) {
			markerMap.remove(infoObj.ResFullID);
		}
	} catch(e) {
	}
	marker.setMap(null);
	closeInfoWindow();
};

var removeGDMarkerDefer = function(marker) {
	window.setTimeout(function() {
		removeGDMarker(marker);
	}, 8000);
};

var removeGDMarkerByRes = function(infoObj) {
	if (markerMap.exists(infoObj.ResFullID)) {
		var marker = markerMap.get(infoObj.ResFullID);
		removeGDMarker(marker);
	}
};

var removeGDMarkerByResDefer = function(infoObj) {
	window.setTimeout(function() {
		removeGDMarkerByRes(infoObj);
	}, 8000);
};

var closeGDMarkerCarton = function(marker) {
	window.setTimeout(function() {
		marker.setAnimation("AMAP_ANIMATION_NONE");
	}, 2000);
};

var showInfoWindow = function(marker) {

	marker.emit('click', {
		target : marker
	});
	
	closeInfoWindowDefer();
};

var showInfoWindowByRes = function(infoObj) {

	if (markerMap.exists(infoObj.ResFullID)) {
		var marker = markerMap.get(infoObj.ResFullID);
		showInfoWindow(marker);
	} else {
		var marker = createGDMarker(infoObj);
		showInfoWindow(marker);
		removeGDMarkerDefer(marker);
	}
};

var tmrCloseInfoWindow;
var closeInfoWindowDefer = function() {
	if (tmrCloseInfoWindow) {
		window.clearTimeout(tmrCloseInfoWindow);
	}
	tmrCloseInfoWindow = setTimeout('closeInfoWindow()', 8000);
};

var markerClick = function(e) {
	var selObj = e.target.extData;
	var content = createInfoContent(selObj);
	
	var infoWindow = new AMap.InfoWindow({
		isCustom : true,
		content : content,
		offset : new AMap.Pixel(16, -45)
	});
	
	if(map.getZoom()<9){
		map.setZoom(9);
	}

	if (selObj.ResType == 'ne') {
		selNe = selObj;
	}
	infoWindow.open(map, e.target.getPosition());
	closeInfoWindowDefer();
	map.setCenter(e.target.getPosition());
	if(map.getZoom()<9){
		map.setZoom(9);
	}
};


var car_set = function() {
	cars_set([selNe]);
};


//===================== map start ======================

var neMapStore = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		url : webPath + 'mgr/device_findCarCmdByCompanyId.action',
		method : 'post',
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, ['ne_id', 'device_name', 'ne_no', 'device_locate_time', 'device_mode', 'device_status', 'ack_status', 'geographical_address', 'gps_lat', 'gps_lon', 'ne_model_id', 'stop_time','manager','manager_phone','package_name','online_status','company_name'])
});




var loadMap = function() {
	showWaiting();
	markers=[];
	selNesMap.clear();
	clearGDMarker();
	if(cluster!=null){
		cluster.clearMarkers();
	}
	
	neMapStore.baseParams={
			'nextPageType' : monitor_nextPageType,
			'ne_no' : Ext.getCmp("ne_no_nepanel").getValue(),
			'device_status' : selDeviceStatus,
			'companyId' : selCompany.company_id,
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
		    'start' : 0,
		    'limit' : 99999
	 
		};
	
	neMapStore.load({
		callback : function(records, options, success) {
			
			for (var i = 0; i < records.length; i++) {
				var selObj = records[i].data;
				//selObj.iconIndex = rowIndex + (pageIndex - 1) * page_size;
				var neRes = NeRes(selObj);
				if (!selNesMap.exists(neRes.ResID)) {
					selNesMap.put(neRes.ResID, neRes);
					var marker = createGDMarker(neRes);
					markers.push(marker);
					
					//reloadSouthNeStoreDefer(getSelectNeNos(selNesMap));
				}
				
	 
			}
//			console.log(cluster.size);
			cluster = new AMap.MarkerClusterer(map, markers,{gridSize:80,minClusterSize:5});
	        map.setFitView();
			//setTimeout('map.setFitView()', 3000);
			closeWaiting();
			
			
		}
	});
};

 
/*
for(var i=0;i<points.length;i+=1){
    markers.push(new AMap.Marker({
      position:points[i]['lnglat'],
      content: '<div style="background-color: hsla(180, 100%, 50%, 0.7); height: 24px; width: 24px; border: 1px solid hsl(180, 100%, 40%); border-radius: 12px; box-shadow: hsl(180, 100%, 50%) 0px 0px 1px;"></div>',
        offset: new AMap.Pixel(-15,-15)
    }));
}
*/
var count  = markers.length;
var _renderCluserMarker = function (context) {
    var factor = Math.pow(context.count/count,1/18);
    var div = document.createElement('div');
    var Hue = 180 - factor* 180;
    var bgColor = 'hsla('+Hue+',100%,50%,0.7)';
    var fontColor = 'hsla('+Hue+',100%,20%,1)';
    var borderColor = 'hsla('+Hue+',100%,40%,1)';
    var shadowColor = 'hsla('+Hue+',100%,50%,1)';
    div.style.backgroundColor = bgColor;
    var size = Math.round(30 + Math.pow(context.count/count,1/5) * 20);
    div.style.width = div.style.height = size+'px';
    div.style.border = 'solid 1px '+ borderColor;
    div.style.borderRadius = size/2 + 'px';
    div.style.boxShadow = '0 0 1px '+ shadowColor;
    div.innerHTML = context.count;
    div.style.lineHeight = size+'px';
    div.style.color = fontColor;
    div.style.fontSize = '14px';
    div.style.textAlign = 'center';
    context.marker.setOffset(new AMap.Pixel(-size/2,-size/2));
    context.marker.setContent(div);
 };


	//cluster = new AMap.MarkerClusterer(map, markers,{gridSize:80});



 /*
addCluster(2);

function addCluster(tag) {
    if (cluster) {
        cluster.setMap(null);
    }
    if (tag == 2) {//完全自定义
        cluster = new AMap.MarkerClusterer(map,markers,{
            gridSize:80,
            renderCluserMarker:_renderCluserMarker
        });
    } else if (tag == 1) {//自定义图标
        var sts = [{
            url: "http://a.amap.com/jsapi_demos/static/images/blue.png",
            size: new AMap.Size(32, 32),
            offset: new AMap.Pixel(-16, -16)
        }, {
            url: "http://a.amap.com/jsapi_demos/static/images/green.png",
            size: new AMap.Size(32, 32),
            offset: new AMap.Pixel(-16, -16)
        }, {
            url: "http://a.amap.com/jsapi_demos/static/images/orange.png",
            size: new AMap.Size(36, 36),
            offset: new AMap.Pixel(-18, -18)
        },{
            url: "http://a.amap.com/jsapi_demos/static/images/red.png",
            size: new AMap.Size(48, 48),
            offset: new AMap.Pixel(-24, -24)
        },{
            url: "http://a.amap.com/jsapi_demos/static/images/darkRed.png",
            size: new AMap.Size(48, 48),
            offset: new AMap.Pixel(-24, -24)
        }];
        cluster = new AMap.MarkerClusterer(map, markers, {
            styles: sts,
            gridSize:80
        });
    } else {//默认样式
        cluster = new AMap.MarkerClusterer(map, markers,{gridSize:80});
    }
};
*/





//===================== functionDefine end ======================

var autoRefresh = function() {
 
		reloadNeData();
		updateAllGDMarker();
 
};

autoRefreshTask = {
	run : autoRefresh,
	interval : 30000
};
//Ext.TaskMgr.start(autoRefreshTask);

//===================== page privelege begin ======================
var s_cmd_store = new Ext.data.Store({
	fields : ['resourceid', 'resourcename'],
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'plat/platResource_findResourceSys.action?resourceid=' + getQueryString("resourceid")
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, ['resourceid', 'resourcename'])
});

s_cmd_store.load({
	callback : function(records, options, success) {
		if (s_cmd_store.getCount() > 0) {
 
 
			displayStatus = '';
 
		}
	}
});
//===================== page privelege end ======================

//===================== window panel begin ======================
var left_tab_panel = new Ext.Panel({
	region : 'south',
	layout : 'fit',
	collapsed : false,
	collapsible : true,
	split : true,
	height : southPanelHeight,
	title : '离线列表',
	items : [southNeGridPanel]
});

left_tab_panel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
	var viewSizeObj = Ext.getBody().getViewSize();
	var mapDivDoc = document.getElementById("mapDiv");
	if(mapDivDoc){
		mapDivDoc.style.height = (viewSizeObj.height - (adjHeight + 40)) + "px";
	}
});

var leftpanel = new Ext.Panel({
	layout : 'border',
	region : 'center',
	width : 1000,
	split : true,
	autoScroll : false,
	items : [picpanel, left_tab_panel]
});

 
var rightpanel = new Ext.Panel({
	region : 'east',
	layout : 'border',
	width : 600,
	height : Ext.getBody().getViewSize().height,
	split : true,
	items : [companyTreePanel, {
		region : 'south',
		layout : 'fit',
		split : true,
		height : 300,
		items : [neGridPanel]
	}]
});

rightpanel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
	var viewSizeObj = Ext.getBody().getViewSize();
	try {
		var mapDivDoc = document.getElementById("mapDiv");
		if(mapDivDoc){
			mapDivDoc.style.width = (viewSizeObj.width - (adjWidth + 17)) + "px";
		}
		
	} catch(e) {
	}
});

companyTreePanel.addListener('resize', function(obj, adjWidth, adjHeight, rawWidth, rawHeight) {
	try {
		var gridHeight = rightpanel.height - adjHeight - 40;
		neGridPanel.setSize(neGridPanel.width, gridHeight);
//		carTreeGridPanel.setSize(neGridPanel.width, gridHeight);
	} catch(e) {
	}
});

//关闭等待窗口
function closeWaiting() {
    var bgDiv = document.getElementById("bgDiv");
    var msgDiv = document.getElementById("msgDiv");
    //移除背景遮罩层div
    if(bgDiv != null){
        document.body.removeChild(bgDiv);
    }
    //移除中间信息提示层div    
    if(msgDiv != null){
        document.body.removeChild(msgDiv);
    }
}
//显示等待窗口
function showWaiting() {
    var msgw, msgh, bordercolor;
    msgw = 140; //提示窗口的宽度 
    msgh = 100; //提示窗口的高度 
    bordercolor = "#336699"; //提示窗口的边框颜色 
    titlecolor = "#99CCFF"; //提示窗口的标题颜色 

    var sWidth, sHeight;
    sWidth = document.body.clientWidth-rightPanelWidth;
    sHeight = document.body.clientHeight-southPanelHeight;

    //背景遮罩层div
//    var bgObj = document.createElement("div");
//    bgObj.setAttribute('id', 'bgDiv');
//    bgObj.style.position = "absolute";
//    bgObj.style.top = "0px";
//    bgObj.style.background = "#888";
//    bgObj.style.filter = "progid:DXImageTransform.Microsoft.Alpha(style=3,opacity=25,finishOpacity=75);";
//    bgObj.style.opacity = "0.6";
//    bgObj.style.left = "0px";
//    bgObj.style.width = sWidth + "px";
//    bgObj.style.height = sHeight + "px";
//    document.body.appendChild(bgObj);
    
    //信息提示层div
    var msgObj = document.createElement("div");
    msgObj.setAttribute("id", "msgDiv");
    msgObj.setAttribute("align", "center");
    msgObj.style.position = "absolute";
    msgObj.style.background = "white";
    msgObj.style.font = "12px/1.6em Verdana, Geneva, Arial, Helvetica, sans-serif";
    msgObj.style.border = "1px solid " + bordercolor;
    msgObj.style.width = msgw + "px";
    msgObj.style.height = msgh + "px";
    msgObj.style.top = (document.documentElement.scrollTop + (sHeight - msgh) / 2) + "px";
    msgObj.style.left = (sWidth - msgw) / 2 + "px";
    document.body.appendChild(msgObj);
    
    //标题栏
    var title = document.createElement("h4");
    title.setAttribute("id", "msgTitle");
    title.setAttribute("align", "left");
    title.style.margin = "0px";
    title.style.padding = "3px";
    title.style.background = bordercolor;
    title.style.filter = "progid:DXImageTransform.Microsoft.Alpha(startX=20, startY=20, finishX=100, finishY=100,style=1,opacity=75,finishOpacity=100);";
    title.style.opacity = "0.75";
    title.style.border = "1px solid " + bordercolor;
    title.style.height = "14px";
    title.style.font = "12px Verdana, Geneva, Arial, Helvetica, sans-serif";
    title.style.color = "white";
    title.innerHTML = "数据加载中......";
    document.getElementById("msgDiv").appendChild(title);
    
    //中间等待图标
    var img = document.createElement("img");
    img.style.margin = "10px 0px 10px 0px";
    img.style.width = "48px";
    img.style.height = "48px";
    img.setAttribute("src", webPath + 'img/waiting.gif');
    document.getElementById("msgDiv").appendChild(img);
}


Ext.onReady(function() {

	var viewSizeObj = Ext.getBody().getViewSize();
	var panelWidth = viewSizeObj.width;
	var panelHeight = viewSizeObj.height;
	console.log(panelWidth);
	console.log(panelHeight);
	var monitorPanel = new Ext.Panel({
		layout : 'border',
		width : panelWidth,
		height : panelHeight,
		items : [{
			xtype : 'panel',
			region : 'center',
			width : panelWidth - 315,
			height : panelHeight,
			collapsible : false,
			layout : 'fit',
			items : [leftpanel]
		}, {
			xtype : 'panel',
			region : 'east',
			width : rightPanelWidth,
			height : panelHeight,
			collapsible : false,
			split : true,
			layout : 'fit',
			items : [rightpanel]
		}]
	});

	monitorPanel.render('mainpanel');

	/*
	var oDiv = document.createElement('div');
	document.body.appendChild(oDiv);

	monitorPanel.render(oDiv);
	*/

	//页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		monitorPanel.setSize(viewSizeObj.width, viewSizeObj.height);
		document.getElementById("mapDiv").style.width = (viewSizeObj.width - 315) + "px";
		document.getElementById("mapDiv").style.height = (viewSizeObj.height - 190) + "px";
	});
});

window.onload = function() {
	companyTreePanel.getRootNode().expand(false);
	monitor_nextPageType = 'treesearch';
	reloadNeData();
};
//===================== window panel end ======================
