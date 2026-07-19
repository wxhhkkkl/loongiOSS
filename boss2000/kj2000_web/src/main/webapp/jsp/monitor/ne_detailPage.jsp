<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>在线监控</title>
</head>
 <script type="text/javascript" >
</script>
<body>
 <div id="monitorpanel"></div>
	 <table style="background-color: #b9d8f3;border-collapse:   separate;   border-spacing:   10px;">
		<tr style="font-size: x-large;"><td>终端信息</td><td></td><td>&nbsp;</td><td>信息</td></tr>
		<tr><td>所属企业：</td><td>${map.company_name}</td><td>&nbsp;</td><td>车型号：</td><td>${map.car_model}</td></tr>
		<tr><td>终端编号：</td><td>${map.ne_no}</td><td>&nbsp;</td><td>车编号：</td><td>${map.car_number}</td></tr>
		<tr><td>SIM卡编号：</td><td>${map.ne_simcard_no}</td><td>&nbsp;</td><td>发动机型号：</td><td>${map.motor_type}</td></tr>
		<tr><td>终端型号：</td><td>
									<c:choose>
						           <c:when test="${'1' eq map.ne_model_id}">一代无线</c:when>
						           <c:when test="${'2' eq map.ne_model_id}">二代无线</c:when>
						           <c:when test="${'3' eq map.ne_model_id}">三代无线</c:when>
						        </c:choose>
								<td>&nbsp;</td></td><td>系列号：</td><td>${map.motor_number}</td></tr>
		<tr><td>服务期限：</td><td>
								<c:choose>
						           <c:when test="${'1' eq map.max_locat_count}">一年型</c:when>
						           <c:when test="${'2' eq map.max_locat_count}">两年型</c:when>
						           <c:when test="${'3' eq map.max_locat_count}">三年型</c:when>
						        </c:choose>
							  </td><td>&nbsp;</td><td>机主单位：</td><td>${map.owner_company}</td></tr>
		<tr><td>显示：</td><td><c:choose>
						           <c:when test="${'1' eq map.is_visible}">显示</c:when>
						           <c:otherwise>不显示</c:otherwise>
						        </c:choose>
						    </td><td>&nbsp;</td><td>机主：</td><td>${map.owner}</td></tr>
		<tr><td>备注：</td><td>${map.remark}</td><td>&nbsp;</td><td>机主联系电话：</td><td>${map.owner_tel}</td></tr>
		<tr><td></td><td></td><td>&nbsp;</td><td>机主地址：</td><td>${map.owner_address}</td></tr>
	</table>
</body>
</html>