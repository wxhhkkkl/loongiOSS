<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<%
String userId = request.getSession().getAttribute("userId").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>运营统计</title>
<%@ include file="base.jsp" %>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/extjs/voolecommontwo.js"></script>
<!-- 这里请求的是菜单数据 -->
<script type="text/javascript" src="<%=_basePath %>plat/platResource_queryMenuTree.action?userId=<%=userId%>&status=1"></script>
<script type="text/javascript">
	function openReport(rid,rurl,flag,rName){
		if(flag && rid){
			   //获得父tabpanel，tabs为父页签的 id
			  var parenttab = Ext.getCmp('doc-body'); 
			   if(parenttab){
				   var curtab = parenttab.getActiveTab().id;     //获得当前活动标签id
			     	  var curtab = 'docs-'+rName;
			     	  parenttab.remove(curtab); //关闭当前获得页签*/ 
			          parenttab.loadClass(rurl, rName);
			   }
	      
		   }
	};
	Ext.onReady( function() {
		Ext.QuickTips.init();
			var api = new ApiPanel();
			var mainPanel = new MainPanel();
			api.on('click', function(node, e) {
				if (node.isLeaf()) {
					e.stopEvent();
					mainPanel.loadClass(node.attributes.href, node.id);
				}
			});
			mainPanel.on('tabchange', function(tp, tab) {
				api.selectClass(tab.cclass);
			});
			var viewport = new Ext.Viewport( {
				layout :'border',
				items : [ {
					cls :'docs-header',
					height :0,
					region :'north',
					xtype :'box',
					el :'header',
					border :false,
					margins :'-3 0 5 0'
				}, api, mainPanel ]
			});
			api.expandPath('/root/apidocs');
			api.root.expand(true);
			// allow for link in
			var page = window.location.href.split('?')[5];
			if (page) {
				var ps = Ext.urlDecode(page);
				var cls = ps['class'];
				mainPanel.loadClass('output/' + cls + '.html', cls, ps.member);
			}
			viewport.doLayout();
			setTimeout( function() {
				Ext.get('loading').remove();
				Ext.get('loading-mask').fadeOut( {
					remove :true
				});
			}, 250);
			function voolechangemenu(obj) {
				var newobj = obj;
				var tmp = new Ext.tree.AsyncTreeNode( {
					text :'',
					id :'root',
					expanded :true,
					children : [ newobj ]
				});
				api.setRootNode(tmp);
				api.root.expand(true);
			}
		  <%
		    List topMenu =(List) request.getSession().getAttribute("topMenu");
		    int s = topMenu.size();
		    for(Object obj : topMenu) {
		    	PlatResource pr = (PlatResource) obj;
		  %>
		  var menu_btn = Ext.get('btn_<%=pr.getResourceId()%>');
		  if(menu_btn){
			  menu_btn.on('click', function() { 
					voolechangemenu(Voole.nav_<%=pr.getResourceId()%>);
			  }); 
		  }
          
		   <%}%>	
		   var btn_logininfo_view = Ext.get('btn_logininfo');
		   if(btn_logininfo_view){
			   btn_logininfo_view.on('click', function() {
					Ext.Msg.alert('提示信息', '当前用户已登录');
				});
		   }
		   
		  
		});
	
	   <%
	       if(topMenu.size()==0){
	    %>
	         alert('您当前没有任何菜单权限！\r\t如有疑问请联系管理员。');	
	    	 location='<%=_basePath %>';
	   <%}%>
	   
	  
</script>
</head>
<body scroll="no" id="docs">
<div id="loading-mask" style=""></div>
<div id="loading">
<div class="loading-indicator"><img src="<%=_basePath %>img/extjs/shared/extanim32.gif" width="32" height="32" style="margin-right:8px;" align="absmiddle"/>Loading...</div>
</div>
<div id="header" >
</div>

</body>
</html>