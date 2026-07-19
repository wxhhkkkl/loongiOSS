<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>年卡使用报表</title>
<%@ include file="../base.jsp"%>
<script type="text/javascript" src="yearcard_gather.js"></script>
</head>
<body>
<input type="hidden" value="<%=_basePath %>" id="URLH" />
	<div id="yearcard_gather"></div>
</body>
</html>