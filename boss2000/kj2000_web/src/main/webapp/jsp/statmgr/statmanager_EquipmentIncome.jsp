<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>设备收入汇总</title>
<%@ include file="../base.jsp"%>
<%-- <script type="text/javascript" src="<%=_basePath %>js/extjs/voolecommontwo.js"></script>
 --%><script type="text/javascript" src="statmanager_EquipmentIncome.js"></script>
<script type="text/javascript" src="<%=_basePath %>jsp/nemanagement/snclick_win.js"></script>
 <script type="text/javascript">
	 function detail(company_id,deviceId,stime,etime,pay_type,_isQueryChildren){
			
		  document.getElementById("mainbuttn").src="statmgr/income_detail.jsp?company_id="+company_id+"&deviceId="+deviceId+"&startDate="+stime+"&endDate="+etime+"&paytype="+pay_type+"&_isQueryChildren="+_isQueryChildren;
	}
	Ext.onReady( function() {
		
	});
</script>
</head>

<body>
<input type="hidden" value="<%=_basePath %>" id="URLH" />
	<div id="statmanager_EquipmentIncome"></div>
</body>
</html>