<%-- <%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>欢迎页面</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<style type="text/css">
	  .welcome{
	    margin: 50px 10px 0px 50px;   
	    font-size: 14px; 
	    font-weight: bold;
	  }
	  .updateinfo{
	    margin:50px;
	    font-size: 12px; 
	    font-weight: bold; 
	    color:blue;
	  }
	  h1{
	  	font-size : 60px;
	  }
	  h2{
	  	font-size: 90px;
	  }
	</style>
	   <script type="text/javascript">
        window.onload = function(){
            var i = 10;
            var timer = setInterval(function(){
                if(i== -1){
                    i = 10;
                }else{
                    document.body.innerHTML = "<h1>欢迎进入销售统计管理系统~</h1><h2>系统还有"+i+"秒更新数据</h2>";
                    --i;
                }
            },1000);
 
        } 
   
    </script>

  </head>
  
  <body>
      <div class="welcome">
      
      </div>
      
      
   
  </body>
</html> --%>
<!DOCTYPE html>

 <%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
 <meta http-equiv="X-UA-Compatible"content="IE=9; IE=8; IE=7; IE=11; IE=EDGE">
<html>
<head>
<title>Cool Under Construction Page Flat Responsive Web Template</title>
<%@ include file="base.jsp" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="keywords" content="Cool Under Construction Page Flat Responsive, Login form web template,Flat Pricing tables,Flat Drop downs  Sign up Web Templates, Flat Web Templates, Login signup Responsive web template, Smartphone Compatible web template, free webdesigns for Nokia, Samsung, LG, SonyEricsson, Motorola web design" />
<script type="application/x-javascript"> addEventListener("load", function() { setTimeout(hideURLbar, 0); }, false); function hideURLbar(){ window.scrollTo(0,1); } </script>
<script type="applijewelleryion/x-javascript"> addEventListener("load", function() { setTimeout(hideURLbar, 0); }, false); function hideURLbar(){ window.scrollTo(0,1); } </script>
<link href="countdown/css/style.css" rel="stylesheet" type="text/css" media="all" />
<link rel="stylesheet" href="countdown/css/jquery.countdown.css" />
<!--js-->
<script src="countdown/js/jquery.min.js"></script>
<script src="countdown/js/jquery.countdown.js"></script>
<script type="text/javascript">
$(document).ready(function(){
	   Ext.Ajax.request({
		url : webPath+'mgr/suggest_findcountdown.action',
		success : function(request,options) {
			var json = Ext.util.JSON.decode(request.responseText);	
			var tJson = JSON.stringify(json);
			var arr = json.data;
			$.each(arr,function(i,json){
			   var jtim = json.LAST_EXECUTED;   //依次弹出ID为1，2,3,4等
				var timeOutDate = new Date(jtim);
				var curttTime = Ext.util.Format.date(jtim,'Y-m-d');
				var bb = timeOutDate.getTime();
				var dq = new Date();
				var timeODate = new Date(dq);
				var aa = timeODate.getTime();
				var cc = Math.ceil(aa-bb);
				var dd1 = 1800000-cc;	
				if(dd1 == 0){
					window.location.reload();
				}
				$('#counter').countdown({
					timestamp : (new Date()).getTime() + dd1
				});
				
				var html = document.getElementById("tj").innerHTML;
				//再跟你想追加的代码加到一起插入div中
				document.getElementById("tj").innerHTML = html + jtim;
				/* ---- Animations ---- */

				$('#links a').hover(
					function(){ $(this).animate({ left: 3 }, 'fast'); },
					function(){ $(this).animate({ left: 0 }, 'fast'); }
				);
				
				$('footer a').hover(
					function(){ $(this).animate({ top: 3 }, 'fast'); },
					function(){ $(this).animate({ top: 0 }, 'fast'); }
				);
			});
		
			
		}
	});  
/* 	var data = {"Table":[{"Id":1,"BuMenName":"管理层","BuMenHit":1},{"Id":2,"BuMenName":"预订部","BuMenHit":2},{"Id":3,"BuMenName":"销售部","BuMenHit":3},{"Id":4,"BuMenName":"财务部","BuMenHit":4},{"Id":8,"BuMenName":"test3","BuMenHit":1000},{"Id":10,"BuMenName":"test23","BuMenHit":123},{"Id":11,"BuMenName":"teststest修改","BuMenHit":23}]};
	//如果想要取得Table中的值，因为Table值是数组，那就在用取数组的方法取，如下
	var arr = data.Table;
	$.each(arr,function(i,json){
	    alert(json.Id);   //依次弹出ID为1，2,3,4等
	}); */
	/* ---- Countdown timer ---- */
	
});

</script>
<!--js-->
</head>
<body>
	<div class="header">
		<h1>欢迎进入运营统计系统!</h1>
	</div>
	<div class="content">
		<div class="content1"> 
		</div>
		<div class="content2">
			<div class="timer_wrap">
			<h1 style="font-size: 35px">
			<div id="tj">
				<!-- <div id="counter"> </div>       -->
				
				<br>
				<br>
				<br>
				    汇总周期：30分	 <br>
				    上次汇总时间	
			</div>
			</h1>
			</div>
		</div>
	</div>
</body>
</html> 