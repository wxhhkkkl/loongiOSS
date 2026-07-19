<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<!-- 引入公共文件 -->
<%@ include file="../base.jsp" %>
<!-- 菜单树形结构需要用到的js css -->
<link type="text/css" href="<%=basePath %>js/extjs/ux/treegrid/treegrid.css" rel="stylesheet" />
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrid/TreeGridSorter.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrid/TreeGridColumnResizer.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrid/TreeGridNodeUI.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrid/TreeGridLoader.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrid/TreeGridColumns.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrid/TreeGrid.js"></script>

<link type="text/css" href="<%=basePath %>js/extjs/ux/treegrideditor/treegrideditor.css" rel="stylesheet" />
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditor.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorEventModel.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorNode.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorNodeUI.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorNodeReader.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorNodeWriter.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorLoader.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorDragZone.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/TreeGridEditorSelectionModel.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/treegrideditor/plugins/TreeNodeChecked.js"></script>
<title>指标管理</title>
<script type="text/javascript" src="index_sug.js"></script> 
</head>
<body>
<!-- 下面两个div是给查询区域和数据显示区域用的 -->
<input type="hidden" value="<%=_basePath %>" id="URLH" />
<div id="formpanel"></div>
<div id="topic-grid"></div>
</body>
</html>
 