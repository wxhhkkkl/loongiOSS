<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>优惠券推广</title>
<%@ include file="../base.jsp"%>
<script type="text/javascript">
	Ext.onReady(function() {
		var cmd_tab = new Ext.TabPanel({
			renderTo : 'promotionpanel',
			activeTab : 0,
			items : []
		});
		
		var tabNum = 0;
		var viewSizeObj = Ext.getBody().getViewSize();
		var viewHieght = viewSizeObj.height - 30;
		console.log(getQueryString("resourceid"));
		Ext.Ajax.request({
            url : webPath + 'plat/platResource_findResourceSys.action?resourceid=' + getQueryString("resourceid"),
            success : function(response, options) {
               var responseArray = Ext.util.JSON.decode(response.responseText);
               var jsondata = responseArray.data;
               var btnArr =  new Array();
               var navajax = '';
               var length =  jsondata.length;
               tabNum = length;
               if(length > 0){
	                for (var i = 0;i < length ;i++) {
	                	cmd_tab.add({
		            			title : jsondata[i].resourcename,
		            			items : [ {
		            				html :  "<iframe id='cmd_iframe"+i+"'   width='100%' height='"+viewHieght+"px'   frameborder=0 src='"+jsondata[i].resourceurl+"'></iframe>"
		            			}]
		            		});
		                }
               }else{
            	  cmd_tab.add({
	            			title : '提示页面',
	            			items : [ {
	            				html :  "<iframe id='tooltips_iframe'   width='100%' height='600px'   frameborder=0 src='../toolTipsPage.jsp'></iframe>"
	            			}]
	            		});
               }
               cmd_tab.activate(0);
            }
        }); 
		
		// 页面尺寸发生改变
		Ext.EventManager.onWindowResize(function() {
			var viewSizeObj = Ext.getBody().getViewSize();
			for(var idx = 0; idx < tabNum; idx++) {
				var iframe=document.getElementById("cmd_iframe" + idx);
				if(iframe){
					iframe.style.height = (viewSizeObj.height - 30) + "px";
				}
			}
			
		});
		
	});
</script>
</head>
<body>
	<div id="promotionpanel"></div>
</body>
</html>