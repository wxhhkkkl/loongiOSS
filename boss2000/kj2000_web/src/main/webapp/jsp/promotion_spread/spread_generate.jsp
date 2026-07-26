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
<title>优惠券推广设置</title>
<script type="text/javascript" src="spread_generate.js"></script>
<script type="text/javascript" src="spread_generate_win.js"></script>
<script type="text/javascript" src="../../js/jquery-1.7.min.js"></script>
<script type="text/javascript" src="../../js/utf.js"></script>
<script type="text/javascript" src="../../js/jquery.qrcode.js"></script>
</head>
<body>

<div id='managerOrg_div1'></div>
</body>
<script type="text/javascript">


</script>





</html>