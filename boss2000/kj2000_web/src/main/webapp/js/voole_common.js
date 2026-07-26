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

/**
 * 获取当前窗口并关闭
 */
function closeCurrentWindow() {
	var win = Ext.WindowMgr.getActive();
	if (win) {
		win.close();
	}
}


