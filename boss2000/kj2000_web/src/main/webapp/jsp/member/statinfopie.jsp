<%@ page language="java" contentType="text/html; charset=UTF-8"   pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>统计图表</title>
<%@include file="../base.jsp"%>
</head>
<script type="text/javascript" src="../../js/FusionCharts/FusionCharts.js"></script>
<script type="text/javascript" charset="UTF-8">
	Ext.onReady( function() {
/* 		var chart = new FusionCharts(webPath + '/js/FusionCharts/Column2D.swf', "chartId", "800", "400", "0", "1");  
		chart.setDataURL(webPath + 'mgr/statMrg_devicetimestat.action?abc=4563');  
		chart.render("feeStatisticGraphDiv");  */
		$.ajax({
			url : webPath + 'mgr/device_findNeStatusChart.action',
			type : 'POST',
			success : function(data){
				alert(data.toString());
				var chart = new FusionCharts(webPath + 'js/FusionCharts/Pie2D.swf', "ChartId", "420", "550");
				//chart.setDataXML("<graph baseFont='SunSim' baseFontSize='12' caption='设备状态分布测试' subcaption='' yAxisMinValue='51650.1' yAxisMaxValue='71118.3' xaxisname='日期' yaxisname='数量' hovercapbg='FFFFFF' hovercapborder='FFFFF' formatNumberScale='0' decimalPrecision='0' showvalues='1' numdivlines='10' numVdivlines='0' shownames='1' rotateNames='1'><set name='2009-10-04' value='57653' color='AFD8F8'/><set name='2009-10-05' value='57389' color='F6BD0F'/><set name='2009-10-06' value='59256' color='8BBA00'/><set name='2009-10-07' value='62762' color='FF8E46'/></graph>");		   
				//chart.setDataURL(webPath + 'mgr/device_findNeStatusChart.action');
				chart.setDataXML(data)
				chart.render('statpiechart');		
			}
		});

	});
</script>
<body>
	<div id="statpiechart"></div>
</body>
</html>