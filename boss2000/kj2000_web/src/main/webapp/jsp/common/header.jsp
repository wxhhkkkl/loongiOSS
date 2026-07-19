<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
String userId = request.getSession().getAttribute("userId").toString();
%>
<script type="text/javascript">
<!--
$(document).ready(function(){
	  	$.ajax({
	  		url : "plat/platResource_queryMenuTree.action?userId=${userId}&status=1",
	  		type :  "get",
	  		success : function(data){

	  		}
	  	});
	});
//-->
</script>
<div id="header" >
<div class="api-title">管理系统</div>
<div style="display:none;" id="btn_logout"></div>
<div >
<a href="javascript:;" id="btn_logininfo" style="float:right;margin-right:93px;margin-top:-33px;color:#fff">欢迎您:<%=session.getAttribute("username") %> 所属组:<%=session.getAttribute("orgName") %></a>
<a href="<%=basePath %>jsp/logout.jsp" style="float:right;margin-top:-33px;margin-right:40px;color:#fff">退出</a>
</div>
<div style="padding:0px 0px 0px 530px;height:27px;color:#000000;top:20px;">
   <%   
   List topMenu =(List) request.getSession().getAttribute("topMenu");
   		for(Object obj : topMenu) {
		    	PlatResource pr = (PlatResource) obj;
	%>
   <a style="float:left;margin-left:10px;" id="btn_<%=pr.getResourceId() %>" href="javascript:;"><%=pr.getResourceName() %></a>
   <%} %>
</div> 
</div>