<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>内部对账</title>

<%@ include file="../base.jsp"%>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/extjs/voolecommontwo.js"></script>
<script type="text/javascript">

	Ext.onReady(function() {
		var c_width = document.body.clientWidth;
		var c_height = document.body.clientHeight - 30;
		var tpanel = new Ext.TabPanel({
			renderTo : 'profit_panel',
			activeTab : 0,
			items : []
		});
		
		Ext.Ajax.request({
            url : webPath + 'plat/platResource_findResourceSys.action?resourceid=' + getQueryString("resourceid"),
            success : function(response, options) {
                var responseArray = Ext.util.JSON.decode(response.responseText);
                var jsondata = responseArray.data;
                var btnArr =  new Array();;
                var navajax = '';
               var length =  jsondata.length;
               if(length > 0){
	                for (var i = 0;i < length ;i++) {
		            		tpanel.add({
		            			title : jsondata[i].resourcename,
		            			items : [ {
		            				html :  "<iframe id='car_iframe'   width='100%' height='"+c_height+"px'   frameborder=0 src='"+jsondata[i].resourceurl+"'></iframe>"
		            			}]
		            		});
		                }
               }else{
	            		tpanel.add({
	            			title : '提示页面',
	            			items : [ {
	            				html :  "<iframe id='tooltips_iframe'   width='100%' height='"+c_height+"px'   frameborder=0 src='../toolTipsPage.jsp'></iframe>",
	            			    listeners:{
	                                activate:function(tpanel){
	                                	tpanel.getUpdater().refresh();
	                                                      }
	                                 }
	            			}]
	            		});
               }
               tpanel.activate(0);
            }
        }); 
		
		
		tpanel.on('tabchange', function(tabPanel, newCard, oldCard) {
		         // 获得iframe的window对象
		         var contentWnd=newCard.getEl().query('iframe')[0].contentWindow;
		         // 如果是第一次加载，则window.Ext对象为undefined
		         if(typeof contentWnd.Ext!='undefined') {
		        	 contentWnd.refresh();
		         }
		     });
	});
	

	
	this.refreshTabDate = function(id){
		 //把规则模块的id赋给unitRuleTabPanel的属性
		unitRuleTabPanel.selectBrUnitRuleId = id;
		 //获得活动中的Tab页
		var activeTabPanel = unitRuleTabPanel.getActiveTab();
		 //刷新数据
		activeTabPanel.selectBrUnitRuleId = id;
		 //如果在活动中的tab页中有refreshDate方法
		if(activeTabPanel.refreshDate){
		 //执行refreshDate()方法，方法一般写刷刷新的store
		 activeTabPanel.refreshDate();
		 }
	};
	
</script>
</head>
<body scroll="no" id="docs">
	<div id="profit_panel"></div>
</body>
</html>