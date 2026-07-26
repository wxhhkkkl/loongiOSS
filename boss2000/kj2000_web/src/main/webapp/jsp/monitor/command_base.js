//处理数据类型
//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)
var xtbmreader = new Ext.data.ArrayReader({}, [{
	name : "cid",
	type : "int",
	mapping : 0
}, {
	name : "cname",
	type : "String",
	mapping : 1
}]);

var workmodel = [[0, "不设置"], [1, "省电模式"], [2, "精准模式"], [3, "追车模式"], [4, "智能模式"], [5, "安全模式"]];

//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml
//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道
var workmodelstore = new Ext.data.Store({
	proxy : new Ext.data.MemoryProxy(workmodel),
	reader : xtbmreader,
	autoLoad : true,
	filterOnLoad : true
});
///新设备批量下发设备
var newMoreModelstore = new Ext.data.Store({
	proxy : new Ext.data.MemoryProxy(workmodel),
	reader : xtbmreader,
	autoLoad : true,
	filterOnLoad : true
});
/*
 workmodelstore.on('load', function(store, record, opts) {
 var firstValue = record[0].data.cid;
 combobox.setValue(firstValue);
 batch_combobox.setValue(firstValue);
 });*/

var timemodelnew = [[-1, "不设置"], [0, "0:00"], [1, "01:00"], [2, "02:00"], [3, "03:00"], [4, "04:00"], [5, "05:00"], [6, "06:00"], [7, "07:00"], [8, "08:00"], [9, "09:00"], [10, "10:00"], [11, "11:00"], [12, "12:00"], [13, "13:00"], [14, "14:00"], [15, "15:00"], [16, "16:00"], [17, "17:00"], [18, "18:00"], [19, "19:00"], [20, "20:00"], [21, "21:00"], [22, "22:00"], [23, "23:00"]];
var timestorenew = new Ext.data.Store({
	proxy : new Ext.data.MemoryProxy(timemodelnew),
	reader : xtbmreader,
	autoLoad : true,
	filterOnLoad : true
});
//批量下发命令
var moreNewTimestore = new Ext.data.Store({
	proxy : new Ext.data.MemoryProxy(timemodelnew),
	reader : xtbmreader,
	autoLoad : true,
	filterOnLoad : true
});
var onoffstore = new Ext.data.Store({
	proxy : new Ext.data.MemoryProxy([[-1, '不设置'], [0, '关闭'], [1, '打开']]),
	reader : xtbmreader,
	autoLoad : true
});

var devicestatusstore = new Ext.data.Store({
	proxy : new Ext.data.MemoryProxy([[0, '不设置'], [1, '测试'], [2, '待激活'], [4, '已激活'], [5, '已拆除']]),
	reader : xtbmreader,
	autoLoad : true
});

////////////====历史命令store///////////
var choiceStore_command = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/command_findCommandHis.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [{
		name : 'ne_no'
	}, {
		name : 'ne_simcard_no'
	}, {
		name : 'car_model'
	}, {
		name : 'car_number'
	}, {
		name : 'command_info'
	}, {
		name : 'execute_status'
	}, {
		name : 'execute_time'
	}, {
		name : 'owner'
	}, {
		name : 'company_id'
	}, {
		name : 'company_name'
	}, {
		name : 'remark'
	}, {
		name : 'create_user'
	}, {
		name : 'create_time'
	}])
});

function reloadData_hisCommand(neid) {
	choiceStore_command.baseParams = {
		'nextPageType' : 'cmdsearch',
		'ne_id' : neid,
		start : 0,
		limit : page_size
	};
	choiceStore_command.load({});
}

var Privelege = new Object();
var Privelege_store = new Ext.data.Store({
	// 页面权限
	fields : ['resourceid', 'resourcename'],
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'plat/platResource_findResourceSys.action?resourceid=72'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, ['resourceid', 'resourcename'])
});
Privelege_store.load({
	callback : function(records, options, success) {
		for (var i = 0; i < records.length; i++) {
			if (Privelege_store.getAt(i).get('resourceid') == 73) {
				Privelege.postform = true;
			} else if (Privelege_store.getAt(i).get('resourceid') == 74) {
				Privelege.serverform = true;
			} else if (Privelege_store.getAt(i).get('resourceid') == 75) {
				Privelege.noteform = true;
			} else if (Privelege_store.getAt(i).get('resourceid') == 76) {
				Privelege.debugform = true;
			}
		}
	}
});

var cars_set = function(nes) {
    var protocolVer = 0;
	//Ext.getCmp('yxcommandWindow').setTitle('下发命令'+'&nbsp;&nbsp;&nbsp;&nbsp;'+'编号'+x_car_number);
	if (nes.length == 1) {
		var neobj = nes[0];
		protocolVer = getProtocolVer(neobj.ne_model_id);
		if (neobj.ResType =='ne' && neobj.ResID != null){
			if(protocolVer==1) {
				command_wx1.init(neobj, Privelege);
				command_wx1.show();
			} else if (protocolVer==2){
				command_yx1.init(neobj, Privelege);
				command_yx1.show();
			} else if (protocolVer==3){
				command_wx2.init(neobj, Privelege);
				command_wx2.show();
			}
		}else {
			Ext.Msg.alert('提示', '请至少选择1个设备！');
		}
	} else if (nes.length > 1) {
		for (var i = 0; i < nes.length; i++) {
			if(protocolVer == 0){
				protocolVer = getProtocolVer(nes[i].ne_model_id);
			}else{
				if(protocolVer != getProtocolVer(nes[i].ne_model_id)){
					Ext.Msg.alert('错误', '不能同时设置不同类型的设备！');
					return;
				}
			}
		}
		if (protocolVer==1) {
			command_batch_wx1.init(nes, Privelege);
			command_batch_wx1.show();
		} else if (protocolVer==2) {
			command_batch_yx1.init(nes, Privelege);
			command_batch_yx1.show();
		} else {
			Ext.Msg.alert('提示', '批量设置稍后提供，敬请期待！');
		}
	} else {
		Ext.Msg.alert('提示', '请至少选择1个设备！');
	}
};
