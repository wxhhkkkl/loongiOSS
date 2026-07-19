<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<meta name="viewport" content="width=device-width,initial-scale=0.5" />
<META HTTP-EQUIV="pragma" CONTENT="no-cache"> 
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache, must-revalidate"> 
<META HTTP-EQUIV="expires" CONTENT="0">
<%
String _path = request.getContextPath();
String _serverName = request.getServerName();
String _serverPort = request.getServerPort()==80?"":":"+request.getServerPort();
String _serverAddress = "://"+_serverName+_serverPort+_path+"/";
String _basePath = request.getScheme()+_serverAddress;
String _platformPath = null;
if(_basePath.indexOf("localhost:")>-1){
	_platformPath = "http://localhost:9199/";
	//_platformPath = "http://kj2000-ysc.jiankangzhan.com/"+"platboot/";
}else{
	_platformPath = _basePath+"platboot/";
	if(_basePath.indexOf("-ysc")>-1){
		_platformPath = _platformPath+"platboot/";
	}
}

String resourceId = request.getParameter("resourceid");
%>

<!-- 定义全局工程路径供js使用 -->
<script type="text/javascript">
   var serverAddress = "<%=_serverAddress%>";
   var webPath = "<%=_basePath %>";
   var platformPath ="<%=_platformPath %>";;
   var _resourceId = "<%=resourceId %>";
   var _globleUserName = "<%=session.getAttribute("username") %>";
   var _globleUserId = "<%=session.getAttribute("userId") %>";
   var _globleUserType = "<%=session.getAttribute("userType") %>";
   var _globleHierarchy = "<%=session.getAttribute("hierarchy") %>";
   var _globleCompanyId = "<%=session.getAttribute("u_companyId") %>";
   var _globleIsKJUser = "<%=session.getAttribute("isKJUser") %>";
   var _globleRoleCode = "<%=session.getAttribute("roleCode") %>";
   var _globleToken = "<%=session.getAttribute("X-Access-Token") %>";
</script>

<!-- LIBS -->
<script type="text/javascript" src="<%=_basePath %>js/extjs/ext-base.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ext-all.js"></script>

<!-- ext ux -->
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/ext-basex.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/Spinner.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/SpinnerField.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/DateTimeField.js"></script>
	<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreeGridSorter.js"></script>
	<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreeGridNodeUI.js"></script>
	<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreeGridLoader.js"></script>
	<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreeGridColumns.js"></script>
	<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreeGrid.js"></script>
	<script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreeGridColumnResizer.js"></script>
    <script type="text/javascript" src="<%=_basePath %>js/extjs/ux/treegrid/TreePagingToolBar.js"></script>
    
    <!-- ENDLIBS -->
<link rel="stylesheet" type="text/css" href="<%=_basePath %>css/extjs/Spinner.css" />
<link rel="stylesheet" type="text/css" href="<%=_basePath %>css/extjs/ext-all.css" />
<link rel="stylesheet" type="text/css" href="<%=_basePath %>css/extjs/common.css" />
<link rel="stylesheet" type="text/css" href="<%=_basePath %>css/extjs/style.css" />
<link rel="stylesheet" type="text/css" href="<%=_basePath %>css/extjs/silk.css" />
<link rel="stylesheet" type="text/css" href="<%=_basePath %>css/ui/icon/icons.css" />

    
<!-- JQUERY LIBS -->
<script type="text/javascript" src="<%=_basePath %>js/jquery-1.4.2.min.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/treeFilter/PinyinFilter.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/treeFilter/TreeFilter.js"></script>
<!-- 解决在一些情况下退格键会退出系统问题 -->
<script type="text/javascript">
Ext.getDoc().on('keydown',function(e){if(e.getKey() == 8 && e.getTarget().type !='text' && e.getTarget().type !='textarea' && e.getTarget().type !='password'){ e.preventDefault(); }});

/* 允许复制grid中内容 ，配合css生效*/

	 if (!Ext.grid.GridView.prototype.templates) {
		Ext.grid.GridView.prototype.templates = {};
	}
	Ext.grid.GridView.prototype.templates.cell = new Ext.Template(
			'<td class="x-grid3-col x-grid3-cell x-grid3-td-{id} x-selectable {css}"  style="{style}" tabIndex="0" {cellAttr}>',
			'<div class="x-grid3-cell-inner x-grid3-col-{id}" {attr}>{value}</div>',
			'</td>'); 

	/**
	 * 全局Ajax请求异常监听，如果session过期会返回到登录页面, 'beforerequest'，每次请求之前的动作.类似'requestcomplete'
	 */
	Ext.Ajax.on('requestexception', function(conn, response, options) {
		if (response.status == 401) {
			Ext.Msg.confirm('提示', '会话超时，请重新登录！<br>确认离开此页面转向登录页面吗？', function(
					button) {
				if (button == 'yes') {
					top.location = webPath + 'index.jsp';
				}
			});
		} else if (response.status == 500) {
			Ext.Msg.alert('提示', '系统内部发生错误！');
		}
	});
	Ext.onReady(function() {
		Ext.QuickTips.init();
	});
</script>


<!--加载语言文件-->
<script type="text/javascript" src="<%=_basePath %>js/extjs/locale/ext-lang-zh_CN.js"></script>
<!-- 公用的js函数 -->
<script type="text/javascript" src="<%=_basePath %>js/jquerysession.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/hashmap.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/v_common.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/p_common.js"></script>
<script type="text/javascript" src="<%=_basePath %>js/enum/common_enum.js")></script>

<script type="text/javascript" src="<%=_basePath %>js/websocketmgr.js"></script>
<!-- js配置 -->
<script type="text/javascript" src="<%=_basePath %>js/global_config.js"></script>


<script type="text/javascript">
	var CP;
	if(!(CP=Ext.state.Manager.getProvider())){
		CP = new Ext.state.CookieProvider();
		Ext.state.Manager.setProvider(CP);
	}
	//$.session.set('aaa',123456);
	//var sss=$.session.get('aaa');
</script>
