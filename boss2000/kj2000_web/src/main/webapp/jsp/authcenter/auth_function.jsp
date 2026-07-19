<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<!-- 引入公共文件 -->
<%@ include file="../base.jsp" %>


<script type="text/javascript" src="<%=basePath %>js/ui/authcenter/auth_function.js"></script> 
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/ComboBoxTree-min.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/comboTree/TreeFilter.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/comboTree/TreeCombo.js"></script>
</head>
<body>
<!-- 下面两个div是给查询区域和数据显示区域用的 -->
<div id="formpanel"></div>
<div id="topic-grid"></div>
</body>
</html>
 