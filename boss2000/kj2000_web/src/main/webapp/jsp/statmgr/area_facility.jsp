<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
	String userId = request.getSession().getAttribute("userId").toString();
	
	String is_manage_area = request.getSession().getAttribute("is_manage_area")==null?"":request.getSession().getAttribute("is_manage_area").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="../base.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<script type="text/javascript" src="area_facility.js"></script>
<script type="text/javascript" src="<%=_basePath %>jsp/nemanagement/snclick_win.js"></script>
<title>区域设备收入汇总</title>
</head>
<body>
<div id='managerCar_div'></div>
</body>
</html>