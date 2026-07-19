<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
	String userId = request.getSession().getAttribute("userId").toString();
	
	String is_manage_area = request.getSession().getAttribute("is_manage_area")==null?"":request.getSession().getAttribute("is_manage_area").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="../base.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>4G卡结算配置</title>
<script type="text/javascript" src="../../js/extjs/ux/ComboBoxTree-min.js"></script>
<script type="text/javascript" src="ne_card_account_config_win.js"></script>
<script type="text/javascript" src="ne_card_account_config.js"></script>
</head>
<body>

<div id='ne_card_account_config_div'></div>
</body>
<script type="text/javascript">



</script>





</html>