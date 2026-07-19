<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link rel="stylesheet" rev="stylesheet" href="../css/style.css">
<title>缓存清除</title>

</head>
<body>

<table border=1 cellSpacing="0">
	<tr>
		<td>缓存名</td>
		<td>缓存个数</td>
		<td>缓存的key值</td>
		<td colspan="2" align="center">操作</td>
	</tr>
	
	<s:iterator value="caches" var="c">
	<tr>
		<td><s:property value="#c.cacheName" /></td>
		<td align="center"><s:property value="#c.size" /></td>
		<td>
			<a href="Cache_getAllKeys.action?cacheName=<s:property value="#c.cacheName" />">显示key值</a>
		</td>
		<td>
			<a href="Cache_delCacheByCacheName.action?cacheName=<s:property value="#c.cacheName" />">清除整个Cache</a>
		</td>
		<td>	
			<a href="Cache_getAllKeys.action?cacheName=<s:property value="#c.cacheName" />">根据缓存的key值清除Cache</a>
		</td>
	</tr>
	
	</s:iterator>
		
	
</table>
<br/>
<a href="" onclick="reload()">刷新</a>
<script>
	function reload(){
		window.location.reload(true);
	}
</script>
</body>
</html>

