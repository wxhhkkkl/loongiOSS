<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>历史查询</title>
<%@ include file="base.jsp"%>
<script type="text/javascript" src="hisquery_hiscmd.js"></script>
<script type="text/javascript" src="hisquery_track.js"></script>
<script type="text/javascript">
	Ext.onReady(function() {
		var store_hislogin = new Ext.data.Store({
			proxy : new Ext.data.HttpProxy({
				method : 'POST',
				url : webPath + 'plat/login_findAllReacord.action'
			}),
			reader : new Ext.data.JsonReader({
				root : 'data'
			}, [ {
				name : 'id'
			}, {
				name : 'username'
			}, {
				name : 'realname'
			}, {
				name : 'createtime'
			}, {
				name : 'logincnt'
			}])
		});
		store_hislogin.load();
		var selectModelFor_hislogin = new Ext.grid.CheckboxSelectionModel({
			checkOnly : false,
			singleSelect : false
		});
		var checkModelFor_hislogin = new Ext.grid.ColumnModel([
				{
					header : "id",
					width : 80,
					dataIndex : 'id',
					hidden : true
				}, {
					header : "用户登录名",
					width : 80,
					dataIndex : 'username'
				},  {
					header : "用户名",
					width : 80,
					dataIndex : 'realname'
				},  {
					header : "登录时间",
					width : 80,
					dataIndex : 'createtime',
					renderer:function(value){   
					       if(value instanceof Date){   
					           return new Date(value).format("Y-m-d");   
					       }else{   
					           return value;   
					       }  
					}
				}, {
					header : "第n次登录",
					width : 80,
					dataIndex : 'logincnt'
				} ]);

		var choiceTable_hislogin = new Ext.grid.GridPanel({
					renderTo : 'hisloginrecord',
					height : 630,
					cm : checkModelFor_hislogin,
					viewConfig : {
						forceFit : true
					},
					store : store_hislogin
				});
		
	});
</script>
</head>
<body>
	<div id="hisloginrecord"></div>
</body>
</html>