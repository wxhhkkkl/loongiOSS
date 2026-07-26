<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<link rel="stylesheet" rev="stylesheet" href="../css/style.css">
</head>
<body >

<table border=1 cellSpacing="0">
	<tr>
		<td>缓存的key值</td>
		<td>操作（按key）</td>
	</tr>
	<s:iterator value="keys">
	 <tr>
		<td><s:property /></td>
		<td><a href="Cache_delCacheByCacheNameAndKey.action?cacheName=<%=session.getAttribute("cacheName")%>&key=<s:property />">清除缓存</a></td>
	</tr> 
	</s:iterator>
	
</table>
<br/>
<a href="Cache_getListCache.action" >返回缓存管理</a> 
<a href="" onclick="reload()">刷新</a>
<script>
	function reload(){
		window.location.reload(true);
	}
</script>
</body>
</html>

