<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>统计管理</title>
<%@ include file="../base.jsp"%>
<script type="text/javascript">
var  viewSizeObj = Ext.getBody().getViewSize();
var 	c_width = viewSizeObj.width;
var 	c_height = viewSizeObj.height;
var treepanelstat2 = new Ext.tree.TreePanel({
		height : 305,
		collapsible : false,
		border : false,//表框  
		autoScroll : true,//自动滚动条  
		animate : true,//动画效果  
		rootVisible : false,//根节点是否可见  
		split : true,
		loader : new Ext.tree.TreeLoader(),
		root : new Ext.tree.AsyncTreeNode({
			text : '销售统计',
			children : [ {
				text : '销售统计',
				children : [{
					id : 'car_tat',
					text : '停车超时统计',
					leaf : true
				}, {
					id : 'equipmentIncome',
					text : '设备收入汇总',
					leaf : true
				},{
					id : 'scene_tat',
					text : '设备场景汇总',
					leaf : true
				},{
					id : 'agent_tat',
					text : '组织场景汇总',
					leaf : true
				} ,{
					id : 'agency_tat',
					text : '运营汇总',
					leaf : true
				} ,{
					id : 'income_tat',
					text : '收入明细（每日明细查询）',
					leaf : true
				} ,{
					id : 'car_tat',
					text : '组织排名 （组织汇总增强版）',
					leaf : true
				},{
					id : 'car_tat',
					text : '平均收入分析',
					leaf : true
				} ,{
					id : 'car_tat',
					text : '盈亏分析',
					leaf : true
				} ,{
					id : 'car_tat',
					text : '设备收入日分析',
					leaf : true
				} ,{
					id : 'car_tat',
					text : '口令日分析',
					leaf : true
				} ]
			}],
		}),
		listeners : {
				afterrender : function(node) {
					treepanelstat2.expandAll();//展开树   
				}
			}
});



treepanelstat2.on('click',function(node,event){
		if(node.id == 'devicestat'){
			document.getElementById("statmgrmain").src="statmanager_device.jsp";
		}else if(node.id == 'voltagestat'){
			document.getElementById("statmgrmain").src="statmanager_voltage.jsp";
		}else if(node.id=='car_tat'){
		    document.getElementById('statmgrmain').src='statmanager_car.jsp';
		}else if(node.id=='agent_tat'){
		    document.getElementById('statmgrmain').src='agent_collect.jsp';
		}else if(node.id=='equipmentIncome'){
		    document.getElementById('statmgrmain').src='statmanager_EquipmentIncome.jsp';
		}else if(node.id=='scene_tat'){
		    document.getElementById('statmgrmain').src='agent_scene.jsp';
		}else if(node.id=='agency_tat'){
		    document.getElementById('statmgrmain').src='agency_gather.jsp';
		}else if(node.id=='income_tat'){
		    document.getElementById('statmgrmain').src='income_detail.jsp';
		}
})

Ext.onReady(function() {
		var statPanel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ {
				region : 'west',
				width : 250,
				collapsible : true,
				layout : 'fit',
				items : [ treepanelstat2 ]
			}, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				html : '<iframe  id="statmgrmain" width="100%" height="100%" frameborder="0" src="statmanager_car.jsp"> </iframe>',
			} ],
			renderTo : 'statmgrpane'
		});
		// 页面尺寸发生改变
		Ext.EventManager.onWindowResize(function() {
			var viewSizeObj = Ext.getBody().getViewSize();
			statPanel.setSize(viewSizeObj.width, viewSizeObj.height);
		});
});
</script>
</head>
<body> 
	<div id="statmgrpane"></div>
</body>
</html>