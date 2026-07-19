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
<title>卡片优惠券</title>
<script type="text/javascript" src="spread_setting.js"></script>
</head>
<body>

<div id='managerOrg_div'></div>
</body>
<script type="text/javascript">


</script>





</html>