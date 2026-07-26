<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>欢迎页面</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<style type="text/css">
	  .welcome{
	    margin: 50px 10px 0px 50px;   
	    font-size: 14px; 
	    font-weight: bold;
	  }
	  .updateinfo{
	    margin:50px;
	    font-size: 12px; 
	    font-weight: bold; 
	    color:blue;
	  }
	</style>
	

  </head>
  
  <body>
      <div class="welcome"><h2>欢迎进入管理系统</h2>
      <a href="../helpWord/kj.docx" download="kj.docx">点击下载帮助文档</a>
      </div>
  </body>
</html>
