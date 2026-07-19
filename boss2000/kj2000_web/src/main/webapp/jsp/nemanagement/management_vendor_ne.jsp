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
<META HTTP-EQUIV="pragma" CONTENT="no-cache"> 
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache, must-revalidate"> 
<META HTTP-EQUIV="expires" CONTENT="0">
<title>设备</title>
<!-- js配置 -->
<script type="text/javascript" src="<%=_basePath %>js/My97DatePicker/WdatePicker.js"></script>
<script type="text/javascript" src="../../js/extjs/ux/ComboBoxTree-min.js"></script>
<script type="text/javascript" src="management_vendor_ne.js"></script>
<script type="text/javascript" src="management_ne_edit_win.js"></script>
<script type="text/javascript" src="edit_package_and_report_win.js"></script>
<script type="text/javascript" src="management_ne_active_win.js"></script>
<script type="text/javascript" src="management_ne_control_win.js"></script>
<script type="text/javascript" src="management_ne_model_win.js"></script>
<script type="text/javascript" src="management_ne_batch_import_win.js"></script>
<script type="text/javascript" src="management_ne_info_win.js"></script>
<script type="text/javascript" src="management_ne_replace_win.js"></script>
<script type="text/javascript" src="management_ne_return_win.js"></script>
<script type="text/javascript" src="management_ne_reverse_win.js"></script>
<link rel="stylesheet" type="text/css" href="<%=_path %>/css/ne_ping_win/ne_ping_win.css" />
<script type="text/javascript" src="management_ne_ping_win.js"></script>

<script type="text/javascript">
Ext.onReady(function() {
	Ext.Ajax.request({
        url : webPath + 'plat/platResource_findResourceSys.action?resourceid=66',
        success : function(response, options) {
            var responseArray = Ext.util.JSON.decode(response.responseText);
            var jsondata = responseArray.data;
	        var length =  jsondata.length;
	       
	        if (vendor_tree_sheet) {
	        	vendor_tree_sheet.removeAll();
  		  	}else{
  		  		return;
  		  	}
	        if(length<1){
	        	return;
	        }
	        for (var i = 0;i < length ;i++) {
      		  var oneData = jsondata[i];
      		  var rid=oneData.resourceid;
      		  var resourceurl = oneData.resourceurl;
      		  if(!resourceurl){
  				 continue;
  			  }
      		  if(resourceurl=='tab_area'){
      			  if(<%=is_manage_area%>=="0"){
		    		   continue;
		      	  }
      		  }
			  var panel = Ext.getCmp(resourceurl);
			  if(!panel){
				 continue;
			  }
			  vendor_tree_sheet.add(resourceurl);
			  if(!tbar_btn){
					continue;
			  }
			  Ext.Ajax.request({
				  async: false,
				  url : webPath + 'plat/platResource_findResourceSys.action?resourceid='+rid,
				  success : function(response, options) {
			            var btnresponseArray = Ext.util.JSON.decode(response.responseText);
			            var btnjsondata = btnresponseArray.data;
				        var btnlength =  btnjsondata.length;
				        if(btnlength >0 && tbar_btn){
				        	var hasEditBtn = false;
				        	for (var j = 0;j < btnlength ;j++) {
				        		  var btn = btnjsondata[j];
				        		  var btnUrl = btn.resourceurl;
				        		  if(!btnUrl){
				        			  continue;
				        		  };
				        		  if(resourceurl=='tab_area'){
				        			  grid_btn_area_arr.push(btnUrl);
				        		  }else{
				        			  grid_btn_vendor_arr.push(btnUrl);
				        		  };
				        		  var btn_ext =  Ext.getCmp(btnUrl);
				        		  if(btn_ext){
				        			  btn_ext.show();
				        			  if(btnUrl=='edit_ne_btn'){
				        				  hasEditBtn = true;
				        				  var btnId = btn.resourceid;
				        				  edit_btn_id = btnId;
				        			  }
				        		  }
				        	}
				        	if(!hasEditBtn){
				        		edit_ne_btn.hide();
				        	}
				        	
				        }
			        }
			}); 
      	  }
	        vendor_tree_sheet.setActiveTab(0);  
        }
    }); 
	
   
});

</script>
</head>
<body>
<div id='managerCar_div'></div>
</body>


</html>