var EARTH_RADIUS = 6378137.0;
//单位M
var PI = Math.PI;

function getRad(d) {
	return d * PI / 180.0;
}

//定义全局公用的客户端函数
function getkeyname(status_arr, value) {
	for (var k = 0; k < status_arr.length; k++) {
		if (status_arr.items[k]['data']['keyvalue'] == value) {
			return status_arr.items[k]['data']['keyname'];
		}
	}
	return '';
}

//指定要获取的key->value
function getkeyname2(status_arr, value, keyname, keyvalue) {
	for (var k = 0; k < status_arr.length; k++) {
		if (status_arr.items[k]['data'][keyname] == value) {
			return status_arr.items[k]['data'][keyvalue];
		}
	}
	return '';
}

function getkeyname3(status_arr, funcode, keyname, keyvalue) {
	for (var k = 0; k < status_arr.length; k++) {
		if (status_arr.items[k]['data'][keyname] == funcode) {
			//alert(status_arr.items[k]['data'][keyvalue]);
			return true;
		}
	}
	return false;
}

function getcheckbox(obj, store, tagname) {
	for (var k = 0; k < store.data.length; k++) {
		var gobj = new Ext.form.Checkbox({
			boxLabel : store.data.items[k]['data']['keyname'],
			name : tagname + '[]',
			inputValue : store.data.items[k]['data']['keyname'],
			checked : true
		});
		obj.items[k] = gobj;
	}
	return obj;
}

/**
 * 根据字典类别value获得子项列表,返回ds
 */
function getDicData(keyvalue) {
	var ds = new Ext.data.Store({
		fields : ['keyvalue', 'keyname'],
		baseParams : {
			keyvalue : keyvalue
		},
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'plat/platDictionary_getPlatDicCombo.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data'
		}, ['keyvalue', 'keyname'])
	});
	return ds;
}

/**
 * 菜单按钮权限
 */
function getPermission() {
	var permission_store = new Ext.data.Store({
		// 页面权限
		fields : ['funcode', 'status'],
		baseParams : {
			resourceId : _resourceId
		},
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'plat/platRoleFunction_findResourceFunctionPermission.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data'
		}, ['funcode', 'status'])
	});
	return permission_store;
}

function renderPermission(funcode, store) {

	var index = store.find('funcode', funcode);
	var status = store.getAt(index) ? store.getAt(index).get('status') : true;
	return status;
}

/**
 * 得到有效状态
 * @returns
 */
function getStatus() {
	return getDicData('validstatus');
}

function getlinktype() {
	return getDicData('viewtype');
}

//将日期对象正确显示出来
function parseDate(value) {
	if (value != null && value.time != null) {
		return new Date(value.time).format("Y-m-d H:i:s");
	} else {
		return value;
	}
}

//将json对象以字符串形式展现
function parseJsonObj(jsonStr) {
	return Ext.util.JSON.encode(jsonStr) == '""' ? '' : Ext.util.JSON.encode(jsonStr);
}

//将时间后加s
function timeRenderer(value) {
	if (value != null && (value + '') != '') {
		return value + 's';
	} else {
		return '';
	}
}

function getGreatCircleDistance(lat1, lng1, lat2, lng2) {
	var radLat1 = getRad(lat1);
	var radLat2 = getRad(lat2);

	var a = radLat1 - radLat2;
	var b = getRad(lng1) - getRad(lng2);

	var s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2) + Math.cos(radLat1) * Math.cos(radLat2) * Math.pow(Math.sin(b / 2), 2)));
	s = s * EARTH_RADIUS;
	s = Math.round(s * 10000) / 10000.0;

	return s / 1000.0;
}

function getFlatternDistance(lat1, lng1, lat2, lng2) {
	var f = getRad((lat1 + lat2) / 2);
	var g = getRad((lat1 - lat2) / 2);
	var l = getRad((lng1 - lng2) / 2);

	var sg = Math.sin(g);
	var sl = Math.sin(l);
	var sf = Math.sin(f);

	var s, c, w, r, d, h1, h2;
	var a = EARTH_RADIUS;
	var fl = 1 / 298.257;

	sg = sg * sg;
	sl = sl * sl;
	sf = sf * sf;

	s = sg * (1 - sl) + (1 - sf) * sl;
	c = (1 - sg) * (1 - sl) + sf * sl;

	w = Math.atan(Math.sqrt(s / c));
	r = Math.sqrt(s * c) / w;
	d = 2 * w * a;
	h1 = (3 * r - 1) / 2 / c;
	h2 = (3 * r + 1) / 2 / s;

	return d * (1 + fl * (h1 * sf * (1 - sg) - h2 * (1 - sf) * sg)) / 1000.0;
}

function timeDistance(startTime, endTime) {
	var end = new Date(endTime);
	var start = new Date(startTime);

	return elapsed = Math.round((end.getTime() - start.getTime()) / 1000);
}

/**
 * 从grid中获取选中行的ID号
 * @param _grid
 * @param primaryid
 * @return
 */
function getselectedid(_grid, primaryid) {
	var selectedID = "";
	var key = 'id';
	if (primaryid != '' && primaryid != undefined)
		key = primaryid;

	if (_grid != undefined) {
		for (var i = 0; i < _grid.getSelectionModel().getSelections().length; i++) {
			var obj = _grid.getSelectionModel().getSelections()[i];
			if (selectedID == "")
				selectedID = obj.data[key];
			else
				selectedID += "," + obj.data[key];
		}
	}
	return selectedID;
}

//根据登录身份的页面按钮控制
function renderAuthcpsp(type) {
	if (Ext.authrole == 'admin') {
		return false;
	}
	if (Ext.authrole == type) {
		return false;
	} else {
		return true;
	}
}

//货币单位
function rmbMoney(v) {
	v = (Math.round((v - 0) * 100)) / 100;
	v = (v == Math.floor(v)) ? v + ".00" : ((v * 10 == Math.floor(v * 10)) ? v + "0" : v);
	v = String(v);
	var ps = v.split('.'), whole = ps[0], sub = ps[1] ? '.' + ps[1] : '.00', r = /(\d+)(\d{3})/;
	while (r.test(whole)) {
		whole = whole.replace(r, '$1' + ',' + '$2');
	}
	v = whole + sub;
	if (v.charAt(0) == '-') {
		return '-￥' + v.substr(1);
	}
	return "￥" + v;
}

function setMask(type, msg) {
	var myMask = new Ext.LoadMask(Ext.getBody(), {
		msg : msg
	});
	//蒙版进度
	if (type == 'show') {
		myMask.show();
	}
	if (type == 'hide') {
		myMask.hide();
	}
}

function autoCheckGridHead(grid) {
	if (grid == null || isBlank(grid.getEl())) return;
	var hd_checker = grid.getEl().select('div.x-grid3-hd-checker');
	var hd = hd_checker.first();
	if (hd != null) {
		if (grid.getSelectionModel().getSelections().length != grid.getStore().getCount()) {//没有全选的话
			if (hd.hasClass('x-grid3-hd-checker-on')) {
				hd.removeClass('x-grid3-hd-checker-on');
				//grid.getSelectionModel().clearSelections();
			}
		} else {
			if (grid.getStore().getCount() == 0) {return;}
			hd.addClass('x-grid3-hd-checker-on');
			grid.getSelectionModel().selectAll();
		}
	}
}

/**
 * 获取当前窗口并关闭
 */
function closeCurrentWindow() {
	var win = Ext.WindowMgr.getActive();
	if (win) {
		win.close();
	}
}


/**
 * 菜单按钮权限
 */
function isQueryChildrenCheckBox() {
	var isQueryChildrenCheckBox = new Ext.form.Checkbox({
		id : "isQueryChildren",
		name : "isQueryChildren",
		inputValue : '1',
		autoScroll : false,
//		width : '80',
		checked:'true',
		labelWidth:50,
		height:'24',
//		fieldLabel:'汇总下级',
//		boxLabel : label
	});
	
	
	return isQueryChildrenCheckBox;
}

function refresh(){};

/**
 * 菜单默认展开，根据需要默认展开第一级还是第二级
 * @param node
 * @param treepanel
 * @param collapseId
 */
function expandPath1(node,treepanel,collapseId,isExpand){
	if(node.isRoot){
		node.expand();
		node.eachChild(function(node1) {
			var firstNodeId = node.firstChild.id;
			if(firstNodeId==node1.id){//判断是第一个
				if( node.childNodes.length==1 && node1.leaf){
					treepanel.fireEvent('click',node1);
					if(collapseId ){
						var panel = Ext.getCmp(collapseId);
						if(panel){
							panel.collapse(false);
						}
					}
					
				}else{
					node1.expand();
				}
			}
			 
		 });
	}
	else if(node.id==0){//KJ2000
		node.eachChild(function(node2) {
			var firstNodeId = node.firstChild.id;
			if(firstNodeId==node2.id){//判断是第一个
				node2.expand();
				if(!isExpand){
					if(node2.id==1){
						treepanel.fireEvent('click',node2);
					}
				}else{
					treepanel.fireEvent('click',node);
				}
			}
		});
		
	}else if(node.id!=0 && node.getDepth ()==1){//组织，大区等
		var firstNodeId = node.parentNode.firstChild.id;
		if(firstNodeId==node.id){//判断是第一个
			treepanel.fireEvent('click',node);
		}

	}
}


/**
 * 菜单默认展开，全加载
 * @param node
 * @param treepanel
 * @param collapseId
 */
function expandPath3(node,treepanel,collapseId,level){
	if(node.isRoot){//root
		node.expand();
		node.eachChild(function(node1) {
			if(node1.isFirst()){//第一个节点
				if(node1.leaf){
					treepanel.fireEvent('click',node1);
					if( node.childNodes.length==1){//只有一个节点
						if(collapseId ){
							var panel = Ext.getCmp(collapseId);
							if(panel){
								panel.collapse(false);
							}
						}
					}
					return;
				}
				node1.expand();//第一个节点要被展开
				//如果是总部，则选中第二级节点
				if(node1.id==0){
					node1.eachChild(function(node2) {
						console.log(level);
						if(level && level.toString().indexOf("/root")>-1){//指定
							if( level==node2.getPath()){
								node2.expand();
								treepanel.fireEvent('click',node2);
							}
						}else{
							if(node2.isFirst()){//第一个二级节点被选中
								node2.expand();
								if(level && level==1){
									treepanel.fireEvent('click',node1);
								}else{
									treepanel.fireEvent('click',node2);
								}
								
							}
						}
					});
				}else{//如果是组织，大区，则选中第一个节点
					treepanel.fireEvent('click',node1);
				}
			}//其他节点不需要被展开
		});
	}else if(node.id==0){//KJ2000
		node.eachChild(function(node2) {
			var firstNodeId = node.firstChild.id;
			if(firstNodeId==node2.id){//判断是第一个
				node2.expand();
				if(node2.id==1){
					treepanel.fireEvent('click',node2);
				}
			}
		});
		
	}else if(node.id!=0 && node.getDepth ()==1){//组织，大区等
		var firstNodeId = node.parentNode.firstChild.id;
		if(firstNodeId==node.id){//判断是第一个
			treepanel.fireEvent('click',node);
		}

	}
}

/**
 * 菜单默认展开
 * @param node
 * @param treepanel
 * @param collapseId
 */
function expandPath2(node,treepanel,collapseId){
	if(node.isRoot){
		node.expand();
		node.eachChild(function(node1) {//KJ2000
			if(node1.isFirst()){//判断是第一个
				if( node.childNodes.length==1 && node1.leaf){
					treepanel.fireEvent('click',node1);
					if(collapseId ){
						var panel = Ext.getCmp(collapseId);
						if(panel){
							panel.collapse(false);
						}
					}
					
				}else{
					node1.expand();
				}
			}
			 
		 });
	}
	else if(node.id==0){//KJ2000
		node.eachChild(function(node2) {
			var firstNodeId = node.firstChild.id;
			if(firstNodeId==node2.id){//判断是第一个
				node2.expand();
				if(node2.id==1){
					treepanel.fireEvent('click',node2);
				}
			}
		});
		
	}else if(node.id!=0 && node.getDepth ()==1){//组织，大区等
		var firstNodeId = node.parentNode.firstChild.id;
		if(firstNodeId==node.id){//判断是第一个
			treepanel.fireEvent('click',node);
		}

	}
}

//限制查询变量
var limitQueryFlag=true;

function limitQuery(btnId,store_s,callbackFlag){
	//数据加载完成之前，禁止再次操作
	if(limitQueryFlag){
		limitQueryFlag=false;
		var searchbtn_s=null;
		if(btnId){
			searchbtn_s = Ext.getCmp(btnId);
			if(searchbtn_s){
				searchbtn_s.setDisabled(true);
			}
		}
		store_s.load({
			callback :function(record,options,success){
				if(success){
					if(callbackFlag){
						bbarStore();
					}else{
						limitQueryFlag=true;
					}
					if(searchbtn_s){
						searchbtn_s.setDisabled(false);
					}
					
				}
			}
		});
	}else{
		Ext.Msg.alert("提示","数据加载中,请稍后再试");
	};

}
//判断正整数
function checkRate(input){
	var re = /^[1-9]+[0-9]*]*$/;
	if (!re.test(input.rate.value)){
		return false;
	}
}
//7位数字
var length7_int_reg = /^[1-9][0-9]{6}]*$/;
var length5_int_reg = /^[1-9][0-9]{4}]*$/;
//1-7位数字
var length17_int_reg = /^\d{1,7}$/;
/**
 * 左侧树查询逻辑
 */
function searchCompany(treepanel_org,searchId){
	if(!searchId){
		searchId = 'monite_search_company';
	}
	var searchtext=Ext.getCmp(searchId);
	if(searchtext){
		var search_context =searchtext.getValue().trim();
		if(!search_context || search_context==''){//重置
			if(treepanel_org.getRootNode().hidden){
				treepanel_org.getRootNode().ui.show();
				treepanel_org.getRootNode().reload();
			}else{
				treepanel_org.getRootNode().reload();
			}
			return;
		}
		//判断是数字还是中文。如果是数字调取后台查询编码
		if(length7_int_reg.test(search_context)){
			treepanel_org.loader.baseParams.company_name = search_context; 
			treepanel_org.getRootNode().reload();
		}else{
			treepanel_org.loader.baseParams.company_name = '';//重置
			searchtext.filter.filter(search_context);
		}
	}
	
}
/**
 * 屏蔽 textField
 * @param id
 * @param isEnable
 */
function disableOrEnableTextField(id,isEnable){
	var asa=Ext.getCmp(id);
	if(asa){
		if(isEnable){//业务经理
			asa.enable();
		}else{
			asa.setValue('');
			asa.disable();
		}
	}
}



function disableButton(id){
	console.log(id);
	var button_ie = Ext.getCmp(id);
	if(button_ie){
		button_ie.setDisabled(true); 
	}
	 setTimeout(function(){
		 if(button_ie){
			 button_ie.setDisabled(false); 
		 }
	},10000);
}



