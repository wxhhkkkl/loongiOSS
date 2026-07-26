<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
String userId = request.getSession().getAttribute("userId").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
<title>管理系统</title>
<%@ include file="../base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/voolecommon.js"></script>
<!-- 这里请求的是菜单数据 -->
<script type="text/javascript" src="<%=basePath %>plat/platResource_queryMenuTree.action?userId=<%=userId%>&status=1"></script>
<script type="text/javascript">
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
					height :70,
					region :'north',
					xtype :'box',
					el :'header',
					border :false,
					margins :'0 0 5 0'
				}, api, mainPanel ]
			});
			api.expandPath('/root/apidocs');
			api.root.expand(true);
			// allow for link in
			var page = window.location.href.split('?')[1];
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
		    for(Object obj : topMenu) {
		    	PlatResource pr = (PlatResource) obj;
		  %>
            Ext.get('btn_<%=pr.getResourceId()%>').on('click', function() {
				voolechangemenu(Voole.nav_<%=pr.getResourceId()%>);
			});
		   <%}%>	
	
			Ext.get('btn_logininfo').on('click', function() {
				Ext.Msg.alert('提示信息', '当前用户已登录');
			});
		});
	   <%
	       if(topMenu.size()==0){
	    %>
	         alert('您当前没有任何菜单权限！\r\t如有疑问请联系管理员。');	
	    	 location='<%=basePath %>';
	   <%}%>
	
</script>
</head>
<body scroll="no" id="docs">
<div id="loading-mask" style=""></div>
<div id="loading">
<div class="loading-indicator"><img src="<%=basePath %>img/extjs/shared/extanim32.gif" width="32" height="32" style="margin-right:8px;" align="absmiddle"/>Loading...</div>
</div>
<div id="header" >
<div class="api-title">管理系统</div>
<div style="display:none;" id="btn_logout"></div>
<div >
<a href="javascript:;" id="btn_logininfo" style="float:right;margin-right:93px;margin-top:-33px;color:#fff">欢迎您:<%=session.getAttribute("username") %> 所属组:<%=session.getAttribute("orgName") %></a>
<a href="<%=basePath %>jsp/logout.jsp" style="float:right;margin-top:-33px;margin-right:40px;color:#fff">退出</a>
</div>
<div style="padding:0px 0px 0px 530px;height:27px;color:#000000;top:20px;">
   <%   for(Object obj : topMenu) {
		    	PlatResource pr = (PlatResource) obj;
	%>
   <a style="float:left;margin-left:10px;" id="btn_<%=pr.getResourceId() %>" href="<%=pr.getResourceUrl()%>"><%=pr.getResourceName() %></a>
   <%} %>

</div> 
</div>

</body>
</html>