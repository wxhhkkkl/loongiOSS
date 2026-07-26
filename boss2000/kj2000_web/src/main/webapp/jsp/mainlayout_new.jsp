<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">


<html>
<head>
<meta http-equiv="Content-Type" content="charset=UTF-8">
<title>管理平台</title>
<%@include file="base.jsp"%>
</head>
<style type="text/css"> 
.nav{
	height : 35px;
	display: inline;
	float:left;
	position:relative;left:20%;
	 overflow-x: visible;

}
.nav ul{
	border:0px solid #fff;
	margin:10px auto 0px auto;
}
.nav ul li{
	float:right;
}
.nav ul li a{
	width:80px;
	height:25px;
	line-height:25px;
	/*background:#f3f3f3;*/
	color:#fff;
	margin:2px 5px;
	font-size:14px;
	letter-spacing:10px;
	display:block;
	text-align:center;
	text-decoration:none; 
}
.nav ul li a:hover{ 
	width:80px;
	height:25px;
	line-height:25px;
		font-weight : bold;
	/* background:#f3fafa; */
}

.top_paner_cls{
		display: inline;
		float:right;
		color:#fff;
		text-align:right; 
		line-height: 26px;
		margin:10px auto 0px auto;
		/* background:url(../img/header.png) no-repeat 4px 5px */
}
.top_paner_cls a{
		color:#fff;
		padding-right: 5px;
}
.top_paner_cls a:hover{
		font-weight : bold;
		text-decoration:none; /*去掉下划线*/
}
.top_paner_cls span{
		color:#fff;
		padding-right: 5px;
}
.img_div .logo{width:40px;height:40px; position:absolute; left:5%; top:5px; border-radius:50%;}

.nav ul li a.mlist{position: relative;}
.nav ul li a.mlist .slist{
	border-right: #f2f2f2 solid 1px;border-left: #f2f2f2 solid 1px;
		position: absolute;top: 25px;left: 0; background: #f8f8f8; color: #333; margin: 0;
	    z-index: 9999; width: 150px; display: none;
}
.nav ul li a.mlist .slist li{ line-height: 20px; border-bottom: #E8E8E8 solid 1px; float: left; width: 100%;}
.nav ul li a.mlist .slist li p{
		padding: 2px 10px; text-align: left; font-weight: 500; color: #000;letter-spacing:0px;font-size:12px;
}
	.nav ul li a.mlist .slist li p:hover{color: #fdaf07;}

.nav ul li a.prolist{position: relative;}
.nav ul li a.prolist .plist{
	border-right: #f2f2f2 solid 1px;border-left: #f2f2f2 solid 1px;
		position: absolute;top: 25px;left: 0; background: #f8f8f8; color: #333; margin: 0;
	    z-index: 9999; width: 150px; display: none;
}
.nav ul li a.prolist .plist li{ line-height: 26px; border-bottom: #E8E8E8 solid 1px; float: left; width: 100%;}
.nav ul li a.prolist .plist li p{
		padding: 2px 10px; text-align: left; font-weight: 500; color: #000;letter-spacing:0px;font-size:12px;
}
	.nav ul li a.prolist .plist li p:hover{color: #fdaf07;}

.nav ul li a.finalist{position: relative;}
.nav ul li a.finalist .flist{
    border-right: #f2f2f2 solid 1px;border-left: #f2f2f2 solid 1px;
    position: absolute;top: 25px;left: 0; background: #f8f8f8; color: #333; margin: 0;
    z-index: 9999; width: 150px; display: none;
}
.nav ul li a.finalist .flist li{ line-height: 26px; border-bottom: #E8E8E8 solid 1px; float: left; width: 100%;}
.nav ul li a.finalist .flist li p{
    padding: 2px 10px; text-align: left; font-weight: 500; color: #000;letter-spacing:0px;font-size:12px;
}
.nav ul li a.finalist .flist li p:hover{color: #fdaf07;}
.x-panel-body,.x-panel-bwrap{overflow: visible;}

</style>
<script type="text/javascript">

function btbtest(btnid,url,resourceid){
	$(".nav ul li a div").css("font-weight", "");
	//$(".nav ul li a div").css("background","#f3f3f3"); 
	//$("#"+btnid).css("background","#f3fafa");
	$("#"+btnid).css("font-weight", "bold");
	//$("#"+btnid).parentsUntil('.slist').prev('div').css("font-weight", "bold");
	var framesrc = 	document.getElementById("mainbuttn").src;
	//if(framesrc.toString().indexOf(url) < 0){
		 document.getElementById("mainbuttn").src=url+ "?resourceid=" + resourceid;
		 console.log(document.getElementById("mainbuttn").src);
	//}

}


 function btbtest_report(btnid,pUrl,url,resourceid,resourceName){
	$(".nav ul li a div").css("font-weight", "");
	//$(".nav ul li a div").css("background","#f3f3f3"); 
	//$("#"+btnid).css("background","#f3fafa");
	$("#"+btnid).css("font-weight", "bold");
	//$("#"+btnid).parentsUntil('.slist').prev('div').css("font-weight", "bold");
	var framesrc = 	document.getElementById("mainbuttn").src;
	if(framesrc.toString().indexOf(pUrl) < 0){
		document.getElementById("mainbuttn").src=pUrl+ "?resourceid=" + resourceid;
		setTimeout(function(){
			openReport(resourceid,url,resourceName);
		},1000);
	}else{
		 openReport(resourceid,url,resourceName);
	}
}
 function openReport(resourceid,url,resourceName){
	 var statmgrwin = window.parent.document.getElementById('mainbuttn').contentWindow;
	 statmgrwin.openReport(resourceid,url,true,resourceName);
 }
function btn_a(url){
	location.href = webPath + url; 
	$("#hiddenbtn").attr("");
}

Ext.onReady(function() {
	var saas_name = Ext.util.Cookies.get('saas_name');
	if(saas_name && saas_name!=null){
		saas_name = saas_name+"管理平台";
	}
		
	 document.title=saas_name;
	
	
		Ext.QuickTips.init();	
		
		var top_banner ='<div class="img_div" style="height:53px; display: block;">'
			+'<img class="logo" src="'+Ext.util.Cookies.get('saas_logo')+'">' 
		   + '<div   class="nav">'
		   + '<ul>'
		   + '</ul>'
		   + '</div>'
		   +'<div  class="top_paner_cls" >'
			+'<span><%=session.getAttribute("realname") %></span>'
		+ '<span><a href="' +webPath+ 'jsp/authcenter/mod_password.jsp?resourceid=3" target="_blank">[修改密码]</a></span>'
			//+ '<span><a href="#"  onclick="btn_a(\'jsp/welcome.jsp\')" >[帮助]</a></span>'
			+ '<span><a href="' +webPath+ 'jsp/logout.jsp" >[退出]</a></span>'
			+ '</div>'
		  +'</div>'; 
	var footer_banner = '<div style="float:left;margin-left:5px;color:#fff;margin-top:5px;">您是第<%=session.getAttribute("logincnt")%>次登录平台，上次登录时间：<%=session.getAttribute("hislogintime")%> </div><div style="float:left;margin-left:5px;color:#fff;margin-top:5px;">&nbsp;&nbsp;系统版本V1.0</div>';	
	var toppanel = new Ext.Panel({
		    heigth : 53,
		  	bodyStyle:'background-color:#285fba',
        	html : top_banner
		});

	/* $.ajax({//不设置 add by nz
		   type: "POST",
		   url: webPath+'loadLogoImgServlet',
		   success: function(msg){
		     $(".img_div").css("background-image","url('../"+ msg.logoPath +"')");
		   },
		   fail : function(){
			  alert("load herder img fail");
		   }
		});
		 */
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var vs = Ext.getBody().getViewSize();
		vport.setSize(vs.width-60, vs.height-50);
	});
		
	var vport = new Ext.Viewport({
		enableTabScroll : true,
		layout : "border",//采用border布局
		items : [
		         {
			id : 'top_div',
			xtype : "panel",
			region : "north",  
			height : 50,
			 items : [toppanel]
								
		},
		/* {
			region : "south",
			bodyStyle:'background-color:#285fba',
			height: 30,
			title : "面板底",
			html : footer_banner
		}, */
		{
			xtype : "panel",//面板的类型
			id : "mianpanel",
			region : "center",
			html : "<iframe id='mainbuttn'   width='100%' height='100%'   frameborder=0 src=''>"
		}]
	});
	
	Ext.Ajax.request({
        url : webPath + 'plat/platResource_findResourceSys.action?resourceid=0',
        success : function(response, options) {
            var responseArray = Ext.util.JSON.decode(response.responseText);
            var jsondata = responseArray.data;
            var btnArr =  new Array();;
            var navajax = '';
           var length =  jsondata.length;
           if(length > 0){
                for (var i = length - 1;i >=0 ;i--) {
                	/* if(i==0) {
                		navajax = navajax +  '<li><a href="#"><div  id="navbutton'+ i +'" style="font-weight:bold;" onclick="javascript:btbtest(\'navbutton' +i+ '\',\''+jsondata[i].resourceurl+'\',\''+jsondata[i].resourceid+'\')">'  +  jsondata[i].resourcename +  '</div></a></li>';
    					btnArr[i] =  jsondata[i].resourceurl + "?resourceid=" + jsondata[i].resourceid ;
                	}else { */
                		var purl = jsondata[i].resourceurl;
						if( purl== 'statmgr.jsp'){
							navajax = navajax +  '<li><a class="mlist" href="#"><div  id="navbutton'+ i +'"  onclick="javascript:btbtest(\'navbutton' +i+ '\',\''+jsondata[i].resourceurl+'\',\''+jsondata[i].resourceid+'\')">'  +  jsondata[i].resourcename +  '</div><ul class="slist"></ul></a></li>';
    						btnArr[i] =  jsondata[i].resourceurl + "?resourceid=" + jsondata[i].resourceid ;
							
							//调下拉菜单
							Ext.Ajax.request({
								url : webPath + 'plat/platResource_findResourceSys.action?resourceid='+jsondata[i].resourceid,
								success : function(response, options) {
									var _responseArray = Ext.util.JSON.decode(response.responseText);
									var _jsondata = _responseArray.data;
									//var _btnArr =  new Array();;
									//var _navajax = '';
								   	var _length =  _jsondata.length;
									for(var j = 0;_length > j;j++){
										//var oliurl = _jsondata[j].resourceurl, olresourceid = _jsondata[j].resourceid;
										var oli = document.createElement('li');
										oli.id = "snavbtn" + j;
										if(_jsondata[j].resourcename!='' && _jsondata[j].resourcename.indexOf("区域")>-1 && <%=session.getAttribute("is_manage_area")%>=='0'){
											continue;
										}
										oli.innerHTML = '<p onclick = "javascript:btbtest_report(\'snavbtn' +j+ '\',\''+'statmgr.jsp'+ '\',\''+_jsondata[j].resourceurl+'\',\''+_jsondata[j].resourceid+'\',\''+_jsondata[j].resourcename+'\')">&lowast; ' + _jsondata[j].resourcename+'</p>';
										$('.slist').append(oli);
									}
								}
							}); 
							
							
						}else if( purl== 'marketing.jsp') {
                            navajax = navajax + '<li><a class="prolist" href="#"><div  id="navbutton' + i + '"  onclick="javascript:;">' + jsondata[i].resourcename + '</div><ul class="plist"></ul></a></li>';
                            btnArr[i] = jsondata[i].resourceurl + "?resourceid=" + jsondata[i].resourceid;

                            //营销下拉菜单
                            Ext.Ajax.request({
                                url: webPath + 'plat/platResource_findResourceSys.action?resourceid='+jsondata[i].resourceid,
                                success: function (response, options) {

                                    var _responseArray = Ext.util.JSON.decode(response.responseText);
                                    var _jsondata = _responseArray.data;
                                    var _length = _jsondata.length;
                                    for (var j = 0; _length > j; j++) {
                                        //var oliurl = _jsondata[j].resourceurl, olresourceid = _jsondata[j].resourceid;
                                        var oli = document.createElement('li');
                                        oli.id = "snavbtn" + j;
                                        if (_jsondata[j].resourcename != '' && _jsondata[j].resourcename.indexOf("区域") > -1 && <%=session.getAttribute("is_manage_area")%> == '0') {
                                            continue;
                                        }
                                        oli.innerHTML = '<p onclick = "javascript:btbtest(\'snavbtn' + j + '\',\'' + _jsondata[j].resourceurl + '\',\'' + _jsondata[j].resourceid + '\')">' + _jsondata[j].resourcename + '</p>';
                                        $('.plist').append(oli);
                                    }
                                }
                            });

                        }else if(purl== 'profit/profit.jsp'){
                            navajax = navajax + '<li><a class="finalist" href="#"><div  id="navbutton' + i + '"  onclick="javascript:;">' + jsondata[i].resourcename + '</div><ul class="flist"></ul></a></li>';
                            btnArr[i] = jsondata[i].resourceurl + "?resourceid=" + jsondata[i].resourceid;

                            //财务下拉菜单
                            Ext.Ajax.request({
                                url: webPath + 'plat/platResource_findResourceSys.action?resourceid='+jsondata[i].resourceid,
                                success: function (response, options) {

                                    var _responseArray = Ext.util.JSON.decode(response.responseText);
                                    var _jsondata = _responseArray.data;
                                    var _length = _jsondata.length;
                                    for (var j = 0; _length > j; j++) {
                                        //var oliurl = _jsondata[j].resourceurl, olresourceid = _jsondata[j].resourceid;
                                        var oli = document.createElement('li');
                                        oli.id = "snavbtn" + j;
                                        if (_jsondata[j].resourcename != '' && _jsondata[j].resourcename.indexOf("区域") > -1 && <%=session.getAttribute("is_manage_area")%> == '0') {
                                            continue;
                                        }
                                        oli.innerHTML = '<p onclick = "javascript:btbtest(\'snavbtn' + j + '\',\'' + _jsondata[j].resourceurl + '\',\'' + _jsondata[j].resourceid + '\')">' + _jsondata[j].resourcename + '</p>';
                                        $('.flist').append(oli);
                                    }
                                }
                            });

						}else{
							navajax = navajax +  '<li><a href="#"><div  id="navbutton'+ i +'"  onclick="javascript:btbtest(\'navbutton' +i+ '\',\''+jsondata[i].resourceurl+'\',\''+jsondata[i].resourceid+'\')">'  +  jsondata[i].resourcename +  '</div></a></li>';
							btnArr[i] =  jsondata[i].resourceurl + "?resourceid=" + jsondata[i].resourceid ;
						}
						
							
                	/* } */
                }
				$(".nav ul").html(navajax);
			   	//加hove显示下拉
			   $('.mlist').hover(
			   		function(){
						$('.slist').css("display","block");
					},
				   function(){
					   $('.slist').css("display","none");
				   }
			   );
			   $('.prolist').hover(
					   function(){
							$('.plist').css("display","block");
						},
					   function(){
						   $('.plist').css("display","none");
					   }

				   );
               $('.finalist').hover(
                   function(){
                       $('.flist').css("display","block");
                   },
                   function(){
                       $('.flist').css("display","none");
                   }

               );
			   
				 document.getElementById("mainbuttn").src=webPath + "jsp/" + btnArr[0];
           }else{
        	   alert('没有权限菜单，请联系管理员！');
        	   this.location.href=webPath+ 'jsp/logout.jsp';
           }
        }
	
    }); 

	
	
	Ext.get('top_div').setStyle({color:'red'});
	});
</script>
<body>
</body>
</html>