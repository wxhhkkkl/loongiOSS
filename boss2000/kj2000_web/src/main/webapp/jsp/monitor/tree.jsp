<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>在线监控</title>
<%@ include file="../base.jsp" %>
<script type="text/javascript" >
	Ext.onReady(function() {
		 var root = new Ext.tree.AsyncTreeNode({  
             id : "root",  
             text : "树的根"  
         });  

 var loader = new Ext.tree.TreeLoader({  
             url : webPath +  'mgr/manager_loadTreeData.action'
         });  

 loader.on("beforeload", function(loader, node) {  
             loader.baseParams.nodeId = node.id;  
         });  

 var tree = new Ext.tree.TreePanel({  
             renderTo : "monitorpanel",  
             root : root,  
             loader : loader,  
             width : 200,  
             height : 300  
         });  
	});
</script>
</head>
<body>
 <div id="monitorpanel"></div>
</body>
</html>