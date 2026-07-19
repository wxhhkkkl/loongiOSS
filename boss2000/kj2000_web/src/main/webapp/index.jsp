<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
session.setAttribute("cxt", basePath);

Cookie killMyCookie = new Cookie("mycookie", null); 
killMyCookie.setMaxAge(0); 
killMyCookie.setPath("/"); 
response.addCookie(killMyCookie); 

%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8" />
<META HTTP-EQUIV="pragma" CONTENT="no-cache"> 
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache, must-revalidate"> 
<META HTTP-EQUIV="expires" CONTENT="0">
<title>管理平台</title>
<base href="<%=basePath%>">
<%@include file="jsp/base.jsp"%>
<link rel="stylesheet" href="css/login3.css?template="<%=new java.util.Date().getTime()%> />
<script type="text/javascript">
console.log(<%=System.currentTimeMillis()%> );
			function remAutoLogin_click(){
			    var remAutoLogin = $("#remAutoLogin").attr('checked');
			    CP.set('remAutoLogin',remAutoLogin);
				
			}
			
		$(document).ready(function(){ 
				var saasName =  Ext.util.Cookies.get('saas_name');
				var saasLogo =  Ext.util.Cookies.get('saas_logo');
				var icp = Ext.util.Cookies.get('icp');
				if(saasName==null || saasName=='' ||saasName=='null'){
					 $.ajax({
					   type: "POST",
					   async:false,
					   url: webPath+'loadLogoImgServlet',
					   success: function(msg){
					     //$(".header").css("background","rgba(0, 0, 0, 0) url('"+ msg.logoPath +"') no-repeat scroll 4px 0");
					     // $("#header").css("background-size","100% 100%");
						  
						  
						   saasName = msg.saas_name;
						   saasLogo = msg.saas_logo;
						 Ext.util.Cookies.set('saas_name',msg.saas_name);
						 Ext.util.Cookies.set('saas_logo',msg.saas_logo);
						   if(msg.icp_no && msg.icp_no!=''){
							   icp = msg.icp_no;
						   }
						   if(msg.copyright && msg.copyright!=''){
							   icp = icp+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;©"+msg.copyright;
						   }
						   
						   Ext.util.Cookies.set('icp',icp);
					   },
					   fail : function(){
						  console.log("load logo img fail");
					   }
					});
				}
				if(saasName && saasName!='' && saasName!='null'){
					 document.title=saasName+"管理平台";
					$("#saas_name").text(saasName+"管理平台");
				}
				console.log(icp,saasLogo,saasName);
				if(icp && icp!='' && icp!='null'){
					$("#icp").html(icp);
				}
				if(saasLogo && saasLogo!='' && saasLogo!='null'){
					$("#saas_logo").attr('src',saasLogo);
				}
				
				
			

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
			 var loginname = CP.get('login');
			 var loginpw = CP.get('loginpw');
			 var remAutoLogin = CP.get('remAutoLogin');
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
		    CP.set('remAutoLogin',remAutoLogin);
		    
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
					console.log('json',json);
					if(json.status == 0){
						 CP.set('login',loginname);  //保存登录名
						 CP.set('loginpw',loginpw);
						 CP.set('remAutoLogin',remAutoLogin);
						init_enum_cache();
						 
						window.location.href="jsp/mainlayout_new.jsp";
					}else{
						Ext.MessageBox.alert("提示", json.msg);
						return false;
					}
				},
				error : function(){
					Ext.MessageBox.alert("提示", "连接中断，请刷新后重试!");
					
					Ext.Msg.confirm('提示', '连接中断，请刷新后重试!', function(
							button) {
						if (button == 'yes') {
							this.location.href=webPath+ 'jsp/logout.jsp';
						}
					});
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
	<div class="container" >
		<div class="header" >
			<div style="width:75%;margin:0 auto;">
				<div class="logo" ><img id="saas_logo" src=""></div>
				<div class="name" id="saas_name"></div>
			</div>
		</div>
		<div id="main">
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
							id="remAutoLogin" onclick="remAutoLogin_click()" />记住用户名和密码</label>
					</div>
				</div>
				<div class="nrsApp">
				<br>
				<!-- <span>支持谷歌、IE11浏览器</span><br> -->
				<span><a style=" color:#F00; font-size:12px;">2020-11-26系统更新，请清除浏览器缓存后使用</br> 建议使用IE/Chrome浏览器</a></span><!-- 建议使用电脑登录，移动端仅推荐查看实时运营情况< -->
				</div>
			</div>
		</div>
		<div id="footer">
			<div style="text-align:center;line-height:26px; color:#999;padding:30px 0 0">
				<p id="icp" ></p>
			</div>
		</div>
	</div>
</body>
</html>

