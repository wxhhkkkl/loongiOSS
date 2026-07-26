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
<%@ include file="../base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/voolecommon.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/rightTree.js"></script>
<script type="text/javascript" src="<%=basePath %>plat/platResource_queryMenuTree.action?userId=<%=userId%>&status=1"></script>
<!-- 这里请求的是菜单数据 -->
<script type="text/javascript">
Ext.onReady(function(){
	var api = new ApiRightPanel();
	var mainPanel = new MainPanel();
	
	var grid = new Ext.grid.GridPanel({
	    store: new Ext.data.Store({
	        reader: reader,
	        data: xg.dummyData
	    }),
	    columns: [
	        {id:'company', header: "Company", width: 200, sortable: true, dataIndex: 'company'},
	        {header: "Price", width: 120, sortable: true, renderer: Ext.util.Format.usMoney, dataIndex: 'price'},
	        {header: "Change", width: 120, sortable: true, dataIndex: 'change'},
	        {header: "% Change", width: 120, sortable: true, dataIndex: 'pctChange'}
	    ],
	    viewConfig: {
	        forceFit: true,

//	      Return CSS class to apply to rows depending upon data values
	        getRowClass: function(record, index) {
	            var c = record.get('change');
	            if (c < 0) {
	                return 'price-fall';
	            } else if (c > 0) {
	                return 'price-rise';
	            }
	        }
	    },
	    sm: new Ext.grid.RowSelectionModel({singleSelect:true}),
	    width:60,
	    height:100,
	    frame:true,
	    title:'Framed with Checkbox Selection and Horizontal Scrolling',
	    iconCls:'icon-grid'
	});
	new Ext.Viewport({
		title: "Viewport",
		layout: "border",
		defaults: {
			bodyStyle: "background-color: #FFFFFF;",
			frame: true
		},
		items: [
			api,
			{   xtype:"grid",
				region:"south",
				 height:160,
				html:"<h1>显示操作部分</h1>",  
				 items:[grid]
				},
		]
	});
	api.expandPath('/root/apidocs');
	api.root.expand(true); 
});
</script>
</head>
<body>

</body>
</html>