<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	String userId = request.getSession().getAttribute("userId").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="../base.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>资源方设备</title>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/fileuploadfield/FileUploadField.js" charset="utf-8"></script>
<script language="javascript" src="LodopFuncs.js"></script>
<script src='http://Localhost:8000/CLodopfuncs.js? priority=1'></script>
<script type="text/javascript" src="management_teminal.js"></script>
<script>
var userid = <%=userId%>;
</script>
</head>
<body>
<div id='managerTeminal_div'></div>
</body>
</html>
<!-- http://www.open-open.com/lib/view/open1403432916843.html -->