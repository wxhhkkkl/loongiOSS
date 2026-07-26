<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>实时报警</title>
</head>
<!-- 引入公共文件 -->
<%@ include file="../base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/ComboBoxTree-min.js"></script>
<script type="text/javascript" src="alarm.js"></script> 
<body>
	<div id="realetimealerm"></div>
	<div id="topic-grid"></div>
	<script type="text/javascript">
		// var isDebugWS=true;
		// var WSAlarm = new WebSocketMgr(null,null,{debug: isDebugWS, serverPath : "<%=_serverAddress%>",wsName : 'wsalarm',userId : "<%=session.getAttribute("userId")%>",hierarchy : "<%=session.getAttribute("hierarchy")%>"});
	</script>
</body>
</html>