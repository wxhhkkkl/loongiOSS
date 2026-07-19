<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<!--  ************************************原来的首页*****************************    -->
<title>会员首页</title>
<%@ include file="../base.jsp" %>
<style type="text/css">
		#userinfo  table {
			color: #333333;
			font-size:14px;
			/* font-weight:bold; */
			line-height:28px;
			padding:0 10px;
		}
		.tdLeft {
			text-align: right;
		}
</style>
<!-- ext支持FusionCharts插件 -->
<script type="text/javascript" src="<%=_path %>/js/FusionCharts/FusionCharts.js"></script>
<%-- <script type="text/javascript" src="<%=_path %>/js/FusionCharts/uxmedia.js"></script>
<script type="text/javascript" src="<%=_path %>/js/FusionCharts/uxflash.js"></script>
<script type="text/javascript" src="<%=_path %>/js/FusionCharts/uxchart.js"></script>
<script type="text/javascript" src="<%=_path %>/js/FusionCharts/uxfusion.js"></script> --%>
<script type="text/javascript">
var c_width = '';
var c_height = '';
Ext.onReady( function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		var centerpane =new Ext.Panel({region: 'center',items : [ {
			title: '实时报警',
			width :  c_width - 450, height :  c_height, 
		    html: '<iframe id="timemoniter" src="alarm.jsp" width="100%" height="100%" frameborder="0" scrolling="auto"></iframe>'
		}]});
		var westpane =new Ext.Panel({
									region: 'west',
									width : 450,
									layout: 'border',
								//	split:true,
									height :  c_height -250, 
									items : [{region : 'center',
												title: '统计信息',
												collapsed : false,
												collapsible : false,
												html: '<div id="statpiechart"></div>'
											},{
												region : 'south',
												collapsed : false,
												height : 250,
											/* 	ayout: 'border',
												split:true, */
												items : [ {
													title : '用户信息',
													height : 250,
													html : '<div id="userinfo"></div>'
												} ]
											}]
									});
		new Ext.Panel({
	        layout: 'border',
	        width: c_width,
	        //split:true,
	        height : c_height,
	        items: [westpane ,centerpane],
	        renderTo : 'memberpage'
	    });
	loadAlarm();		
	loadUserInfo();
});

function loadAlarm(){
	$.ajax({
		url : webPath + 'mgr/device_findNeStatusChart.action',
		type : 'POST',
		success : function(data){
			var chart = new FusionCharts(webPath + 'js/FusionCharts/Pie2D.swf', "ChartId", "450",  c_height-280);
			//chart.setDataXML("<graph baseFont='SunSim' baseFontSize='12' caption='设备状态分布测试' subcaption='' yAxisMinValue='51650.1' yAxisMaxValue='71118.3' xaxisname='日期' yaxisname='数量' hovercapbg='FFFFFF' hovercapborder='FFFFF' formatNumberScale='0' decimalPrecision='0' showvalues='1' numdivlines='10' numVdivlines='0' shownames='1' rotateNames='1'><set name='2009-10-04' value='57653' color='AFD8F8'/><set name='2009-10-05' value='57389' color='F6BD0F'/><set name='2009-10-06' value='59256' color='8BBA00'/><set name='2009-10-07' value='62762' color='FF8E46'/></graph>");		   
			//chart.setDataURL(webPath + 'mgr/device_findNeStatusChart.action');
			chart.setDataXML(data)
			chart.render('statpiechart');		
		}
	});
}
function loadUserInfo(){
	$.ajax({
		url : webPath + 'mgr/orgUser_loadUserInfo.action',
		type : 'POST',
		success : function(data){
			$('#userinfo').append("<table><tr><td class='tdLeft'>用户名称：</td><td>"+checkValue(data.realname)+"</td></tr><tr><td class='tdLeft'>登录名：</td><td>" +checkValue(data.username)+ "</td></tr><tr><td class='tdLeft'>用户角色：</td><td>"+checkValue(data.position)+"</td></tr><tr><td class='tdLeft'>联系人：</td><td>"+checkValue(data.realname)+"</td></tr><tr><td class='tdLeft'>地址：</td><td>"+checkValue(data.address)+"</td></tr><tr><td class='tdLeft'>电话：</td><td>"+checkValue(data.usertel)+"</td></tr><tr><td class='tdLeft'>所属企业：</td><td>"+checkValue(data.orgname)+"</td></tr></table>");
		}
	});
}
</script>
</head>
<body>
<div id="memberpage" >

</div>
</body>
</html>