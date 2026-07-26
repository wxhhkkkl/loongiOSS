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
<title>管理系统</title>
<%@ include file="base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/voolecommon.js"></script>
<!-- 这里请求的是菜单数据 -->
<script type="text/javascript" src="<%=basePath %>plat/platResource_queryMenuTree.action?userId=<%=userId%>&status=1"></script>
<script type="text/javascript">
String contextPath = request.getContextPath();  
String headerReferer  =request.getHeader("Referer");  
String basePath = headerReferer.substring(0,headerReferer.indexOf(contextPath)+contextPath.length()+1);  
console.log(basePath);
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
			var viewport = new Ext.Viewport({
			    layout: 'border',
			    margins :'0 0 0 0',
			    items: [{
			        	cls :'docs-header',
						height :0,
						region :'north',
						xtype :'box',
						el :'header',
						border :false,
						margins :'0 0 5 0'
			    }, {
			        region: 'west',
			        collapsible: false,
			        xtype: 'tabpanel',
			        width: '30%',
			        split: true,
			        enableTabScroll: true,
	                activeTab: 0,
			        items: {
			            title: ' 统计信息',
			            html: '<iframe id="iframe_welcome" src="member/statinfopie.jsp" width="100%" height="100%" frameborder="-1" scrolling="no"></iframe>'
			        }
			      /*   xtype: 'treepanel',
			        width: '50%',
			        autoScroll: false,
			        split: true,
			        loader: new Ext.tree.TreeLoader(),
			        root: new Ext.tree.AsyncTreeNode({
			            expanded: true,
			            children: [{
			                text: 'Menu Option 1',
			                leaf: true
			            }, {
			                text: 'Menu Option 2',
			                leaf: true
			            }, {
			                text: 'Menu Option 3',
			                leaf: true
			            }]
			        }),
			        rootVisible: false,
			        listeners: {
			            click: function(n) {
			                Ext.Msg.alert('Navigation Tree Click', 'You clicked: "' + n.attributes.text + '"');
			            }
			        } */
			    }, {
			        region: 'center',
			        xtype: 'tabpanel',
			        enableTabScroll: true,
	                activeTab: 0,
			        items: {
			            title: '实时报警',
			            html: '<iframe id="iframe_welcome" src="member/alarm.jsp?resourceid=17" width="100%" height="100%" frameborder="0" scrolling="auto"></iframe>'
			        }
			    }]
			});
		/* 	api.expandPath('/root/apidocs');
			api.root.expand(true); */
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
	
			Ext.get('btn_logininfo').on('click', function() {
				Ext.Msg.alert('提示信息', '当前用户已登录');
			});
		});
</script>
</head>
<body scroll="no" id="docs">
<div id="loading-mask" style=""></div>
<div id="loading">
<div class="loading-indicator"><img src="<%=basePath %>img/extjs/shared/extanim32.gif" width="32" height="32" style="margin-right:8px;" align="absmiddle"/>Loading...</div>
</div>
<div id="header" >
<div class="api-title">管理系统</div>
<div style="padding:0px 0px 0px 530px;height:27px;color:#000000;top:20px;">
</div> 
</div>

</body>
</html>