<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
String userId = request.getSession().getAttribute("userId").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="charset=utf-8">
<title>管理系统</title>
<%@ include file="../base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/voolecommon.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/rightTree.js"></script>
<!-- 这里请求的是菜单数据 -->
<script type="text/javascript">
Ext.onReady(function(){
	var accordion = new Ext.Panel({
		title: "功能分组",
		layout: "accordion",
		layoutConfig: {
			animate: true
		},
		width: 1100,
		height: 400,
		region: "north",
		split: false,
		collapsible: true,
		items: [
			{title:"嵌套面板一", html:"嵌套面板一", iconCls:"save"},
			{title:"嵌套面板二", html:"嵌套面板二", iconCls:"search"},
			{title:"嵌套面板三", html:"嵌套面板三", iconCls:"back"}
		]
	});
	
	new Ext.Viewport({
		title: "Viewport",
		layout: "border",
		defaults: {
			bodyStyle: "background-color: #FFFFFF;",
			frame: true
		},
		items: [
			accordion,
			{region:"center"}
		]
	});
});
</script>
</head>
<body scroll="no" >

 <div id="BorderLayout"></div>
</body>
</html>