<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
session.setAttribute("cxt", basePath);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8" />
<title></title>
<base href="<%=basePath%>">
<%@include file="jsp/base.jsp"%>
<link rel="stylesheet" href="css/login.css" />
<script type="text/javascript">
		//enter click
	/* 	function butOnClick() {
				if (event.keyCode == 13) {
					var button = document.getElementById("submitbutton"); //submitbutton 为botton按钮的id
					button.click();
					return false;
				}
			} */
		    var cp2 = new Ext.state.CookieProvider();
		    Ext.state.Manager.setProvider(cp2);
		   
		    
		$(document).ready(function(){ 
				$.ajax({
				   type: "POST",
				   url: webPath+'loadLogoImgServlet',
				   success: function(msg){
				     $(".header_bg").css("background-image","url('"+ msg.logoPath +"')")
				   },
				   fail : function(){
					  alert("load herder img fail");
				   }
				})
			

				//$("#loginname").setValue(hhh);
				//Ext.getCmp("loginname").setValue(hhh);
 
				$("#loginname").keydown(function(e){ 
					var curKey = e.which; 
					if(curKey == 13){ 
					$("#submitbutton").click(); 
						return false; 
					} 
				}); 
				$("#loginpw").keydown(function(e){ 
					var curKey = e.which; 
					if(curKey == 13){ 
					$("#submitbutton").click(); 
						return false; 
					} 
				}); 
				$("#captcha").keydown(function(e){ 
					var curKey = e.which; 
					if(curKey == 13){ 
					$("#submitbutton").click(); 
						return false; 
					} 
				}); 
				
				
			});
		
		
		Ext.onReady(function() {
			 var loginname = cp2.get('login');
			 var loginpw = cp2.get('loginpw');
			 var remAutoLogin = cp2.get('remAutoLogin');
			 if(remAutoLogin){
			  $("#remAutoLogin").attr("checked",'checked');
			  $("#loginname").val(loginname);
			  $("#loginpw").val(loginpw);
			 }
				//Ext.MessageBox.alert("提示", hhh);
				
			//Ext.getCmp('loginname').setValue(hhh);
		});
		
		
		//换验证码图片
		function reloadimage(obj) {
		    obj.src="jsp/randImage.jsp?"+Math.random();	
		}
		
		function submitfn(){
			var ajax_click_A = 0;
		    var loginname =	$("#loginname").val();
		    var loginpw = $("#loginpw").val();
		    var captcha = $("#captcha").val();
		    var remAutoLogin = $("#remAutoLogin").attr('checked');
		    cp2.set('remAutoLogin',remAutoLogin);
		    
			if(isBlank(loginname) || isBlank(loginpw) || isBlank(captcha)){
				Ext.MessageBox.alert("提示", "用户名、密码或验证码为空！");
				return false;
			}
			$.ajax({
				type : 'POST',
				url : webPath+'plat/platlogin!login.action',
				data : 'username=' + loginname + '&password='+loginpw + '&captcha='+ captcha,
				success : function(data){
					var json = eval("("+data+")");
					
					if(json.status == 0){
						 cp2.set('login',loginname);  //保存登录名
						 cp2.set('loginpw',loginpw);
						 //cp2.set('remAutoLogin',remAutoLogin);
						window.location.href="jsp/mainlayout_new.jsp";
					}else{
						Ext.MessageBox.alert("提示", json.msg);
						return false;
					}
				},
				error : function(){
					Ext.MessageBox.alert("提示", "连接中断，请刷新后重试！");
				}
				
			});
			/* if(!panel.form.isValid()){Ext.MessageBox.alert("提示", "请输入正确数据。");ajax_click_A = 0;return false;}
			//this.setDisabled(true);	// 当前按钮功能失效
			panel.getForm().submit({
				clientValidation: true,
				waitMsg: '正在登录,请稍后...',
				waitTitle: '提示信息',
				url:webPath+'plat/platlogin!login.action',
				method:'POST',
				params:'',
				success:function(form,action) {
					ajax_click_A = 0;
					addPanel.close();
					Ext.MessageBox.alert('提示',"登录成功!");
					window.location.href="jsp/mainlayout_new.jsp";
				},
				failure:function(form,action){
					ajax_click_A = 0;
					Ext.MessageBox.alert('提示',action.result.msg);
				}
			}); */
			//this.setDisabled(false);	// 当前按钮功能生效
		};
		</script>
</head>
<body>
	<div class="container" style="height: 54px">
		<div id="header">
			<!-- 				<div class="header_bg" style='height:53px;width:960px; background-image:url("img/header.png"); background-repeat: no-repeat;display: block;margin:0 auto;'> -->
			<div class="header_bg"
				style='height: 53px; width: 960px; background-repeat: no-repeat; display: block; margin: 0 auto;'>
			</div>

		</div>
		<div id="main">
			<div class="main-bg"></div>
			<div id="login-wraper">
				<div class="form login-form">
					<div class="body">
						<div class="error" id="loginnull"
							style="height: 20px; color: #C0392B;"></div>
						<div class="input-group">
							<span class="input-group-addon"> <span
								class="glyphicon glyphicon-user"></span>
							</span> <input class="form-control" name="username" id="loginname"
								placeholder="用户名" type="text" />
						</div>
						<div class="error" id="pwdnull"
							style="height: 20px; color: #C0392B;"></div>
						<div class="input-group">
							<span class="input-group-addon"> <span
								class="glyphicon glyphicon-lock"></span>
							</span> <input class="form-control" name="password" id="loginpw"
								type="password" placeholder="密码" />
						</div>
						<div class="input-group yanzhengma">
							<input class="form-control" name="captcha" id="captcha"
								type="text" placeholder="验证码" />
							<div class="ma">
								<img src="jsp/randImage.jsp" title="看不清？点击换一张"
									onclick="reloadimage(this)">
							</div>
						</div>

					</div>
					<button id="submitbutton" class="btn btn-primary btn-block"
						onclick="submitfn()">
						<b>登 录</b>
					</button>
					<div class="error" style="height: 20px; color: #C0392B;"></div>

					<div id="lfAutoLogin" class="loginFormCheckInner">
						<label id="remAutoLoginTxt" for="remAutoLogin"><input
							title="十天内免登录" class="loginFormCbx" type="checkbox"
							id="remAutoLogin" />记住用户名和密码</label>
					</div>
				</div>
				<div class="nrsApp"></div>
			</div>
		</div>
		<div id="footer">
			<div class="copyright">
				<span>Copyright©2015 All rights reserved. <br>版权所有
				</span>
			</div>
		</div>
	</div>


</body>
</html>

