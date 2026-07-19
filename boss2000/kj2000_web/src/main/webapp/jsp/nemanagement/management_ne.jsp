<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	String userId = request.getSession().getAttribute("userId").toString();
	
	String is_manage_area = request.getSession().getAttribute("is_manage_area")==null?"0":request.getSession().getAttribute("is_manage_area").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="../base.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>设备维护</title>
<script type="text/javascript" src="../../js/extjs/ux/ComboBoxTree-min.js"></script>
<script type="text/javascript" src="management_ne.js"></script>
<script type="text/javascript" src="management_ne_edit_win.js"></script>
<script type="text/javascript" src="management_ne_win.js"></script>
<script type="text/javascript" src="management_ne_control_win.js"></script>
<script type="text/javascript" src="management_ne_replace_win.js"></script>
<script type="text/javascript" src="management_ne_return_win.js"></script>
<script type="text/javascript" src="ne_upload_config_info_win.js"></script>
<script type="text/javascript">
Ext.onReady(function() {
	
	
   
});

</script>
</head>
<body>
<div id='manager1_div'></div>
</body>


</html>