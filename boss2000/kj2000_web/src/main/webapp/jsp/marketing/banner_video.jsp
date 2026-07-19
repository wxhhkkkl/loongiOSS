<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>视频管理</title>

<%@ include file="../base.jsp"%>
<script type="text/javascript">
	


	Ext.onReady(function() {
		var cmd_tab = new Ext.TabPanel({
			renderTo : 'promotionpanel',
			activeTab : 0,
			id:'tpanel_id',
			items : []
		});
		
		var tabNum = 0;
		var viewSizeObj = Ext.getBody().getViewSize();
		var viewHieght = viewSizeObj.height - 30;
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
		            			id:jsondata[i].resourceurl,
		            			items : [ {
		            				html :  "<iframe id='iframe_"+jsondata[i].resourceurl+"'    width='100%' height='"+viewHieght+"px'   frameborder=0 src='"+jsondata[i].resourceurl+"'></iframe>"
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
				try {
					document.getElementById("iframe_" + idx).style.height = (viewSizeObj.height - 30) + "px";
				} catch(e) {
				}
			}
			
		});
		
		
		cmd_tab.on('tabchange', function(tabPanel, newCard, oldCard) {

			/*newCard.refresh();
			var activeTabPanel = this.getActiveTab();

			activeTabPanel.getUpdater().refresh();

			if(activeTabPanel.refresh){
				activeTabPanel.refresh();
			}*/
		         // 获得iframe的window对象
		         var contentWnd=newCard.getEl().query('iframe')[0].contentWindow;
			        
		         // 如果是第一次加载，则window.Ext对象为undefined
		         if(typeof contentWnd.Ext!='undefined') {
		        	 console.log('contentWnd',contentWnd);
		        	 contentWnd.refresh();
		        	 /*
		        	 if(newCard.title == '管理' )
		        	 	contentWnd.refreshCar();
		        	 else if (newCard.title == '终端管理' )
		        		contentWnd.refreshNE();
		        	 else if (newCard.title == '组织管理' )
			        		contentWnd.refreshCompany();
		        	 else if (newCard.title == '用户管理' )
			        		contentWnd.refreshUser();*/
		        	 //contentWnd.form.refresh();
					//this.getActiveTab().refresh();
		            //contentWnd.form.reset();  // 操作标签页中的元素
		         }else{
		        	 
		        	 var activeTabPanel = this.getActiveTab();
		 			activeTabPanel.getUpdater().refresh();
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
<body>
	<div id="promotionpanel"></div>
</body>
</html>