<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>在线监控</title>
<%@ include file="../base.jsp"%>
<link rel="stylesheet" href="../../css/monitor_main.css" />
<script type="text/javascript" src="../../js/initAMap.js"></script>
<script type="text/javascript" src="command_base.js"></script>
<script type="text/javascript" src="command_wx1.js"></script>
<script type="text/javascript" src="command_batch_wx1.js"></script>
<script type="text/javascript" src="info_ne.js"></script>
<script type="text/javascript" src="info_car.js"></script>
<script type="text/javascript" src="histrack.js"></script>
<!-- <script src="https://webapi.amap.com/maps?v=1.4.6&key=350921ce6d9754c1777d35f827dd1c16&plugin=AMap.MarkerClusterer&callback=initAMap"></script> -->
<!-- <script src="http://webapi.amap.com/maps?v=1.4.6&key=350921ce6d9754c1777d35f827dd1c16&plugin=AMap.MarkerClusterer"></script> -->
<!-- <script src="http://webapi.amap.com/maps?v=1.4.6&key=b4e73bb9059225b90cefcaba23ec6486&callback=initAMap"></script> -->

<script src="//a.amap.com/jsapi_demos/static/china.js"></script>
<script type="text/javascript" src="monitor_main.js"></script>
</head>
<body>
	<div id="mainpanel"></div>
	<script type="text/javascript">

var isDebugWS=true;
var WSCarMove;
if(!WSCarMove)
   WSCarMove = new WebSocketMgr(null,null,{debug: isDebugWS, serverPath : "<%=_serverAddress%>",wsName : 'carmove',userId : "<%=session.getAttribute("userId")%>",hierarchy : "<%=session.getAttribute("hierarchy")%>"});

/*
if(!(WSAlarm=$.session.get('WSAlarm'))){
	WSAlarm = new WebSocketMgr(null,null,{debug: isDebugWS, serverPath : "<%=_serverAddress%>",wsName : 'wsalarm',userId : "<%=session.getAttribute("userId")%>",hierarchy : "<%=session.getAttribute("hierarchy")%>"});
 
	$.session.set('WSAlarm', WSAlarm);
}
if(!(WSCarMove=$.session.get('WSCarMove'))){
   WSCarMove = new WebSocketMgr(null,null,{debug: isDebugWS, serverPath : "<%=_serverAddress%>",wsName : 'carmove',userId : "<%=session.getAttribute("userId")%>",hierarchy : "<%=session.getAttribute("hierarchy")%>"});
   $.session.set('WSCarMove',WSCarMove);
}
*/

WSCarMove.onmessage = function(message) {
	console.log(message.data);
};

//////////////////////////////////////////////
var showHistrack = function(){
	histrack.init(selNe.ne_id);
};

var showNeDetail = function() {
	info_ne.show(selNe.ne_id);
};
var showActivition = function() {
	info_act.show(selNe.ne_id);
};
//var showSetOnOrOffLine = function(id) {
	
//	info_car.init(id);
//info_car.show();
//};


var showCarDetail = function() {
	info_car.show(selNe.ne_id);
};
var setNeRestart = function(id) {
	Ext.Msg.confirm('确认重启', '你确定重启这台设备吗?', function(btn) {
		if (btn == 'yes') {
			Ext.Ajax.request({
				url : webPath + 'mgr/device_setNeRestart.action',
				params : {
					'ne_id' : selNe.ne_id
				},
				method : 'post',
				//async : false,
				success : function(resp, opts) {
					var jsonCar = Ext.util.JSON.decode(resp.responseText);
					Ext.Msg.alert('信息',jsonCar.msg);
					
				},
				failure : function(resp, opts) {
					var respText = Ext.util.JSON.decode(resp.responseText);
					Ext.Msg.alert('信息',jsonCar.failMesg);
				}
			});
		}
	})
};


/**var carInfo = function(carObj){
	  var info = createInfoWindow(
		'<p style="color:red;font-size:20px;padding-top:2px">' + carObj.car_number + '</p>' + '&nbsp;&nbsp;', 
		'<table border="1" id="car_tables2" >' + 
		'<tr>' + 
		'<td class="td3">车主</td>' + '<td class="td5">' + checkValue(carObj.owner) + '</td>' + 
		'<td class="td3">车架号</td>' + '<td class="td4">' + checkValue(carObj.motor_number) + '</td>' + 
		'</tr>' + '<tr>' + 
		'<td class="td3">启停时长</td>' + '<td class="td5">' + checkValue(carObj.stop_time) + '分钟' + '</td>' + 
		'<td class="td3">类型</td>' + '<td class="td4">' + carObj.car_model + '</td>' + 
		'</tr>' + '<tr>' + 
		'<td class="td3">启停状态</td>' + '<td class="td5">' + move_status_renderer(carObj.move_status) + '</td>' + 
		'<td class="td3">所属企业</td>' + '<td class="td4 ">' + carObj.company_name + '</td>' + 
		'</tr>' + '<tr>' + 
		'<td class="td3">定位方式</td>' + '<td class="td5">' + locate_wayrender(carObj.locate_way) + '</td>' + 
		'<td class="td3">定位时间</td>' + '<td class="td4">' + checkValue(carObj.device_locate_time) + '</td>' + 
		'</tr>' + 
		'</table>' + 
		"位&nbsp;置：" + checkValue(carObj.geographical_address) + '</br>' + 
		"<a style='padding:3px 5px;background:#16A085;color:#ffffff;'href='javascript:void(0)' onclick='showCarDetail()'>更多详情</a>");
	  return info;
	};
*/
var neInfo = function(neObj){
		var info = createInfoWindow(
		'<p style="color:red;font-size:20px;padding-top:2px">' + neObj.ResName + '</p>' + '&nbsp;&nbsp;', 
		'<table border="1" id="car_tables2" >' + 
		'<tr>' + 
		'<td class="td3">组织</td>' + '<td class="td5">' + neObj.Company + '</td>' + 
		'<td class="td3">设备SN</td>' + '<td class="td4 ">' +  neObj.Neno + '</td>' + 
		'</tr>' + '<tr>' + 
		'<td class="td3">联系人</td>' + '<td class="td5">' + neObj.Manager + '</td>' + 
		'<td class="td3">联系电话</td>' + '<td class="td4">' + neObj.ManagerMobile +  '</td>' + 
		
		'</tr>' + '<tr>' + 
		'<td class="td3">套餐名称</td>' + '<td class="td5">' + neObj.Package + '</td>' + 
		'<td class="td3">在线状态</td>' + '<td class="td4">' + '<img src="'+neObj.Status+'"/></td>' + 
		'</tr>'  + 
		/*'<tr>' + 
		'<td class="td3">位置</td>' + '<td class="td44"  colspan="3">' + checkValue(neObj.geographical_address) + '</td>' + 
		'</tr>' +*/
		'</table>' + 
		"位&nbsp;置：" + neObj.Position + '</br>' + 
		"<a style='color:blue'href='javascript:void(0)' onclick='showNeDetail()'>收入信息</a>" +'&nbsp;&nbsp;'+
		
		"<a style='margin:right;color:blue;'href='javascript:void(0)' onclick='setNeRestart("+neObj.ResID+")'>重启</a>"+
		"<a style='float:right' href='javascript:void(0)' onclick='unlock(\""+neObj.ResFullID+"\")' >解锁位置</a>");

	    return info;
};

var createInfoContent = function(infoObj){
	if(infoObj.ResType == 'car'){
		return carInfo(infoObj);
	}else if(infoObj.ResType == 'ne'){
		return neInfo(infoObj);
	}
};

</script>



</body>
</html>