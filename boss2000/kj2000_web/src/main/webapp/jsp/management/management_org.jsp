<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
	String is_manage_area = request.getSession().getAttribute("is_manage_area")==null?"":request.getSession().getAttribute("is_manage_area").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="../base.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>car</title>
<script type="text/javascript" src="../util/device_report_renderer.js"></script>
<script type="text/javascript" src="../../js/extjs/ux/ComboBoxTree-min.js"></script>
<script type="text/javascript" src="management_org_add_win.js"></script>
<script type="text/javascript" src="management_org_edit_win.js"></script>
<script type="text/javascript" src="management_org.js"></script>
</head>
<body>

<div id='managerOrg_div'></div>
</body>
<script type="text/javascript">
Ext.onReady(function() {
	var area_add = Ext.getCmp("a_is_manage_area");
	if(area_add){
		if(<%=is_manage_area%>=="0"){
			area_add.disabled=true;
		}
	}
	var area_modify = Ext.getCmp("m_is_manage_area");
	if(area_modify){
		if(<%=is_manage_area%>=="0"){
			area_modify.disabled=true;
		}
	}
	if(!_globleIsKJUser){//非总部
		if(aform_org!=null){
			var a_company_code_panel=aform_org.get("a_company_code");
			if(a_company_code_panel){
				a_company_code_panel.destroy () ;
			}
			
			
		}
		if(aform_company){
			var p_company_code_panel=aform_company.get("p_company_code");
			if(p_company_code_panel){
				p_company_code_panel.destroy () ;
			}
		}
		if(modiform_org){
			var m_org_companycode_panel=modiform_org.get("m_org_companycode");
			if(m_org_companycode_panel){
				m_org_companycode_panel.destroy () ;
			}
		}
	
	}
	
});
</script>
</html>