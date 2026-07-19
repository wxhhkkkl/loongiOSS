<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
<%@ include file="base.jsp"%>
</head>
<script type="text/javascript">
<!--
	Ext.onReady(function() {
	
	var toppanel = new Ext.Panel({
		/* title: '容器面板',
		     renderTo: 'div10', */
		     heigth : 80,
		  	bodyStyle:'background-color:#285fba',
		    layout: {
		        type: 'hbox',
		        pack: 'end',
		        padding : '30',
		        align: 'bottom'             //对齐方式 top、middle、bottom：顶对齐、居中、底对齐；stretch：延伸；stretchmax：以最大的元素为标准延伸
		    },
		    defaults: {
		        xtype: 'button',
		        margins : '0 0 10 10'
		    },
		    items: [{
		    	id : 'memberbutton',
		        text: '首页',
		        scale : 'medium'
		    },{
		    	id :'moniterbutton',
		        text: '在线监控',
		        scale: 'medium'
		    }, {
		    	id : 'managementbutter',
		        text: '运营管理',
		        scale: 'medium'
		    }, {
		    	id : 'hisquerybutter',
		        text: '历史查询',
		        scale: 'medium'
		    }, {
		    	id : 'statbutter',
		        text: '统计管理',
		        scale: 'medium'
		    }, {
		    	id : 'sysbutter',
		        text: '系统管理',
		        scale: 'medium'
		    }]
		});
		
	var mainpanel = 	new Ext.Panel({
            title:'面板头部（header）',
            tbar : ['顶端工具栏(top toolbars)'],
            bbar : ['底端工具栏(bottom toolbars)'],
            bodyStyle:'background-color:#FFFFFF',
            html:'<div>面板体（body）</div>',
            tools : [
                {id:'toggle'},
                {id:'close'},
                {id:'maximize'}
            ],
            buttons:[
                new Ext.Button({
                    text:'面板底部（footer）'
                })
            ]
        });
		
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var vs = Ext.getBody().getViewSize();
		vport.setSize(vs.width-60, vs.height-50);
	});
	
		var vport = new Ext.Viewport({
			enableTabScroll : true,
			layout : "border",//采用border布局
			items : [{
				id : 'top_div',
				xtype : "panel",
				region : "north",  
				height : 80,
				/*  html : "<h1>后台管理系统</h1>", */ 
				 items : [toppanel]
									
			},
			{
				region : "south",
				bodyStyle:'background-color:#285fba',
				height: 30,
				/* title : "面板底", */
				html : "<h1>登录平台</h1>"
			},
			{
				xtype : "panel",//面板的类型
				id : "mianpanel",
				region : "center",
 				html : "<iframe id='mainbuttn'   width='100%' height='100%'   frameborder=0 src='member/memberpage.jsp'>" 
				/* items : [borderLayout] */
			}]
		});
		
		Ext.get('memberbutton').on('click', function(){
					var framesrc = 	document.getElementById("mainbuttn").src;
					if(framesrc.toString().indexOf('memberpage.jsp') < 0){
					 		 document.getElementById("mainbuttn").src="member/memberpage.jsp";
					}
			});
		Ext.get('moniterbutton').on('click', function(){
					var framesrc = 	document.getElementById("mainbuttn").src;
					if(framesrc.toString().indexOf('monitor_main.jsp') < 0){
						 document.getElementById("mainbuttn").src="monitor/monitor_main.jsp";
					}
			});
		Ext.get('managementbutter').on('click', function(){
				var framesrc = 	document.getElementById("mainbuttn").src;
				if(framesrc.toString().indexOf('management.jsp') < 0){
		 			 document.getElementById("mainbuttn").src="management/management.jsp";
				}
		});
		Ext.get('hisquerybutter').on('click', function(){
				var framesrc = 	document.getElementById("mainbuttn").src;
				if(framesrc.toString().indexOf('hisquery.jsp') < 0){
		 			 document.getElementById("mainbuttn").src="his/hisquery.jsp";
				}
		});
		Ext.get('statbutter').on('click', function(){
				var framesrc = 	document.getElementById("mainbuttn").src;
				if(framesrc.toString().indexOf('statmanager.jsp') < 0){
		 			 document.getElementById("mainbuttn").src="statmgr/statmanager.jsp";
				}
		});
		Ext.get('sysbutter').on('click', function(){
				var framesrc = 	document.getElementById("mainbuttn").src;
				if(framesrc.toString().indexOf('sysmgr.jsp') < 0){
			 		 document.getElementById("mainbuttn").src="sysmgr.jsp";
				}
		});
			
			Ext.get('top_div').setStyle({color:'red'});
	});
	
//-->
</script>
<body>

</body>
</html>