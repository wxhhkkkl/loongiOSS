<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<%
String userId = request.getSession().getAttribute("userId").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>营销</title>

<!-- 这里请求的是菜单数据 -->
<%@ include file="base.jsp"%>
<%-- <script type="text/javascript" src="<%=_basePath %>plat/platResource_queryMenuTree.action?userId=<%=userId%>&status=1"></script> --%>
<script type="text/javascript">
	
Ext.onReady(function() {

	Ext.Ajax.request({
        url : webPath + 'plat/platResource_findResourceSys.action?resourceid=' + getQueryString("resourceid"),
        success : function(response, options) {
           var responseArray = Ext.util.JSON.decode(response.responseText);
           var jsondata = responseArray.data;
           var btnArr =  new Array();
           var length =  jsondata.length;
           if(length > 0){
                //默认打开第一个
                window.parent.document.getElementById("mainbuttn").src=webPath + "jsp/" +  jsondata[0].resourceurl + "?resourceid=" + jsondata[0].resourceid ;
           }
        	
        }
    }); 
	
});

</script>
</head>
<body scroll="no" id="docs">

</body>
</html>