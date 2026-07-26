//js中获取地址栏中参数
function getQueryString(name) {
	var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)", "i");
	var r = window.location.search.substr(1).match(reg);
	if (r != null)
		return unescape(r[2]);
	return null;
}

//判空函数
var isBlank = function(a) {
	if (a == undefined || a == null || a.length == 0) {
		return true;
	} else {
		return false;
	}
};

//返回本值或者空串
var checkValue = function(a) {
	return isBlank(a) ? '' : a;
};

//渲染状态
var statusrender2 = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '0') {
		metaData.attr = 'style="color: red;"';
		return '无效';
	} else {
		return '有效';
	}
};
var refund_status = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == 'SUCCESS') {
		return '退款成功';
	} else if(value=='PROCESSING'){
		return '退款中';
	}
};
var oper_type_renderer=function(value, metaData, record, rowIndex, cloIndex, store){
	if (isBlank(value)) {
		return '--';
	} else if (value == '1') {
		return '新增';
	} else if(value=='2'){
		return '删除';
	}else if(value=='3'){
		return '分销';
	}else if(value=='4'){
		return '退货';
	}
};
var opre_log_renderer=function(value, metaData, record, rowIndex, cloIndex, store){
	if (isBlank(value)) {
		return '--';
	} else if (value == 'ne') {
		return '设备';
	} else if(value=='ne_c'){
		return '设备';
	}else if(value=='company'){
		return '组织';
	}else if(value=='plat_user'){
		return '用户';
	}
}
var pay_stats_s=function(value, metaData, record, rowIndex, cloIndex, store){
	if (isBlank(value)) {
		return '--';
	} else if (value == "1") {
		return '未支付';
	} else if(value=="2"){
		return '已支付';
	}
}

var wx_pay_status=function(value){
	if (isBlank(value)) {
		return '--';
	} else if (value == 'SUCCESS') {
		return '支付成功';
	} else if(value=='REFUND'){
		return '转入退款';
	}else if(value=='NOTPAY'){
		return '未支付';
	}else if(value=='CLOSED'){
		return '已关闭';
	}else if(value=='REVOKED'){
		return '已撤销';
	}else if(value=='USERPAYING'){
		return '用户支付中';
	}else if(value=='PAYERROR'){
		return '支付失败';
	}else{
		return value;
	}
}

var car_status_renderer = function(value) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '0') {
		return '未设置';
	} else if (value == '1') {
		return '测试';
	} else if (value == '2') {
		return '待激活';
	} else if (value == '3') {
		return '激活中';
	} else if (value == '4') {
		return '已激活';
	} else if (value == '5') {
		return '已拆除';
	} else if (value == '6') {
		return '断电';
	} else if (value == '7') {
		return '离线';
	} else if (value == '99') {
		return '正常';
	} else if (value == '100') {
		return '静止';
	} else if (value == '101') {
		return '行驶中';
	} else {
		return value;
	}
};

//设备状态
var device_status_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	try {
		if ((metaData != null && metaData.ne_no != null) || (record != null && record.data.ne_no != null)) {
			if (value == '5') {
				if (record.get('ack_status') == 1) {
					metaData.css = 'x-grid-record-green';
				} else {
					metaData.css = 'x-grid-record-red';
				}
			} else if (value == '6') {
				if (record.get('ack_status') == 1) {
					metaData.css = 'x-grid-record-green';
				} else {
					metaData.css = 'x-grid-record-red';
				}
			}
			return car_status_renderer(value);
		} else {
			return '';
		}
	} catch(e) {
		return car_status_renderer(value);
	}
};

//运动状态
var move_status_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '0') {
		return '静止';
	} else if (value == '1') {
		return '行驶中';
	} else {
		return value;
	}
};
var move_status_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '0') {
		return '静止';
	} else if (value == '1') {
		return '行驶中';
	} else {
		return value;
	}
};
var pays_type_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '1') {
		return '现金支付';
	} else if (value == '2') {
		return '限时免费';
	} else if (value == '3') {
		return '口令支付';
	}else if (value == '4') {
		return '新用户首次免费';
	}else if (value == '5') {
		return '支付宝支付';
	}else {
		return value;
	}
};


//电量显示
var device_batterypower_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else {
		return parseInt(value*100)+'%';
	}
};


var time_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else {
		var minute = 1;
		var hour = minute * 60;
		var day = hour * 24;
		var month = day * 30;
		
		var monthC =value/month;
		var weekC =value/(7*day);
		var dayC =value/day;
		var hourC =value/hour;
		var minC =value/minute;
		if(monthC>=1){
			result="" + parseInt(monthC) + "月前";
		}
		else if(weekC>=1){
			result="" + parseInt(weekC) + "周前";
		}
		else if(dayC>=1){
			result=""+ parseInt(dayC) +"天前";
		}
		else if(hourC>=1){
			result=""+ parseInt(hourC) +"小时前";
		}
		else if(minC>=1){
			result=""+ parseInt(minC) +"分钟前";
		}else
			result="刚刚";

		return parseFloat(value/60).toFixed(1);
	}
};


var changeTime=function(value){
	        if(value==''||value==undefined){
	        	return 0;
	        }else{
	        	return parseFloat(value/60).toFixed(1);
	        }	
		};
		
var change_batterypower=function(value){
	    if(value==''||value==undefined){
	        	return '';
	        }else{
	        	return parseInt(value*100)+'%';
	        }  
    };
    
//终端类型
var ne_no_render = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (record.get('ne_model_id') > 99) {
		metaData.css = 'x-grid-record-gray';
	}
	return value;
};

//渲染定位方式
var locate_wayrender = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '1') {
		return 'GPS';
	} else if (value == '2') {
		return '混合定位';
	} else if (value == '3') {
		return '基站';
	} else {
		return value;
	}
};
//设备模式
var device_mode_render = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '1') {
		return '省电模式';
	} else if (value == '2') {
		return '精准模式';
	} else if (value == '3') {
		return '追车模式';
	} else if (value == '4') {
		return '智能模式';
	} else if (value == '5') {
		return '安全模式';
	} else {
		return value;
	}
};

//服务期限
var max_locat_count_render = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (value == '1') {
		return '一年型';
	} else if (value == '2') {
		return '二年型';
	} else if (value == '3') {
		return '三年型';
	}
};
//设备型号
var ne_model_id_render = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '1') {
		return '无线';
	} else if (value == '2') {
		return '无线';
	} else if (value == '101') {
		return '有线';
	} else if (value == '152') {
		return '有线';
	} else if (value == '201') {
		return '无线';
	} else {
		return value;
	}
};


var device_status_render = function(value, metaData, record, rowIndex, cloIndex, store) {
	
	if (isBlank(value)) {
		return '';
	} else if (value == '0') {
		return '初始化';
	} else if (value == '1') {
		return '待激活';
	} else if (value == '2') {
		return '已激活';
	} else if (value == '3') {
		return '销毁';
	} else {
		return value;
	}
};

var ne_model_id_render2 = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '1') {
		return 'i5';
	} else if (value == '2') {
		return 'i3';
	} else if (value == '152') {
		return 'a1';
	} else if (value == '101') {
		return 'c3';
	} else if (value == '201') {
		return 'i7';
	} else {
		return value;
	}
};

///////=====历史命令详情/////
var execute_status_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '0') {
		return '未执行';
	} else if (value == '1') {
		return '已执行';
	} else if (value == '2') {
		return '已失效';
	} else {
		return value;
	}
};

var device_blind_mark_renderer = function(value, metaData, record, rowIndex, cloIndex, store) {
	if (isBlank(value)) {
		return '--';
	} else if (value == '0') {
		return '否';
	} else if (value == '1') {
		metaData.css = 'x-grid-record-green';
		return '是';
	}
};

var neFullName = function(neObj) {
	return neObj.ne_no+(isBlank(neObj.device_name) ? '' : (' 【'+neObj.device_name+'】'));
};

var isYX = function(nemodelid) {
	return nemodelid>100;
};

var getProtocolVer = function(nemodelid) {
	if(nemodelid < 100){
		return 1;
	}else if(nemodelid >=100 && nemodelid<150){
		return 2;
	}else if(nemodelid >=150 && nemodelid<200){
		return 99;
	}else if(nemodelid >=200){
		return 3;
	}
};

var UserFavoriteRes = function(resObj){
	resObj.ResType='userfavorite';
	resObj.ResID=resObj.favorite_id;
	resObj.ResFullID=resObj.ResType+':'+resObj.ResID;
	resObj.ResName=resObj.favorite_name;
	resObj.ResFullName=resObj.favorite_name;
	return resObj;
};

var NeRes = function(resObj){
	resObj.ResType='ne';
	resObj.ResID=resObj.ne_id;
	resObj.ResFullID=resObj.ResType+':'+resObj.ResID;
	resObj.ResName=isBlank(resObj.device_name) ? resObj.ne_no : resObj.device_name;//resObj.ne_no;
	//resObj.ResName=isBlank(neObj.device_name) ? resObj.ne_no : neObj.device_name;//resObj.ne_no;
	resObj.ResFullName=neFullName(resObj);
	resObj.Neno=resObj.ne_no;
	resObj.Company=isBlank(resObj.company_name)?'无':resObj.company_name;
	resObj.Manager=isBlank(resObj.manager)? '无':resObj.manager;
	resObj.ManagerMobile=isBlank(resObj.manager_phone)? '无':resObj.manager_phone;
	resObj.Package=isBlank(resObj.package_name)? '无':resObj.package_name;
	if(resObj.online_status==0){
		resObj.Status=webPath+"img/extjs/access/tree/drop-no.gif";
	}
	if(resObj.online_status==1){
		resObj.Status=webPath+"img/extjs/access/tree/drop-yes.gif";
	}
	resObj.Position=resObj.geographical_address;
	resObj.isLocate=resObj.gps_lon && resObj.gps_lat;
	if(isBlank(resObj.iconIndex)){
		resObj.icon="http://webapi.amap.com/images/marker_sprite.png";
	}else{
		resObj.icon=webPath+"img/icon/"+(resObj.iconIndex+1)+".png";
	}
	return resObj;
};

var getSelectNeNos = function(nesMap) {
	var keyset = nesMap.keySet();
    var nenos='';
	for(var i=0;i<keyset.length;i++){
		var neres = nesMap.get(keyset[i]);
		nenos=nenos+neres.ne_no+'$';
	}
	return nenos;
};

var getSelectNeIDs = function(nesMap) {
	var keyset = nesMap.keySet();
    var neids=',';
	for(var i=0;i<keyset.length;i++){
		var neres = nesMap.get(keyset[i]);
		neids=neids+neres.ne_id+',';
	}
	return neids;
};



//获取当前时间 并转换为Y-m-d格式
var curDate = new Date();
var currentTime = Ext.util.Format.date(curDate,'Y-m-d');
