<%@page import="java.util.Date"%> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<% String rootPath=request.getContextPath(); %>
<%@ taglib uri="/WEB-INF/wx.tld" prefix="wx"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="zh-cn">
<head>
<meta charset="UTF-8">
<meta content="initial-scale=1.0,user-scalable=no,maximum-scale=1,width=device-width" name="viewport" />
<meta content="yes" name="apple-mobile-web-app-capable" />
<meta content="black" name="apple-mobile-web-app-status-bar-style" /> 
<meta content="telephone=no" name="format-detection" />
<title>连接WiFi</title>
<link rel="stylesheet" type="text/css" href="<%=rootPath %>/jsp/desktop/css/wifi_style.css" />
</head>
<body class="bck-col-fff">
    <header class="header">
        <p class="tit">连接WiFi</p>
    </header>
    <div class="myview">
        <div class="wf-m">
            <img src="<%=rootPath %>/jsp/desktop/img/wifi.png">
            <p class="m-txt">连接Wi-Fi</p>
        </div>
        <div class="wf-cn">
            <p class="cn-li">
                <i class="ico01"></i>
                <span class="sint">
                	<input id="uname" type="text" placeholder="Wi-Fi账号">
                </span>
            </p>
            <p class="cn-li">
                <i class="ico02"></i>
                <span class="sint">
					<input id="password" type="password" placeholder="Wi-Fi密码">
                </span>
            </p>
            <div class="sub-b">
                <button class="btn">确定</button>
            </div>
        </div>
    </div>
    
    <div class="tc-qx" id="alert">
    <p class="pc1"></p>
    <p class="psub">
    	<a class="subBtn">确定</a>
    </p>
</div>
<div class="modal-overlay"></div>
        
</body>
<script type="text/javascript">
	(function (doc, win) {
	    var docEl = doc.documentElement,
	        resizeEvt = 'orientationchange' in window ? 'orientationchange' : 'resize',
	        recalc = function () {
	            var clientWidth = docEl.clientWidth;
	            if (!clientWidth) return;
	            if(clientWidth>=750){
	                docEl.style.fontSize = '100px';
	            }else{
	                docEl.style.fontSize = 100 * (clientWidth / 750) + 'px';
	            }
	        };
	
	    if (!doc.addEventListener) return;
	    win.addEventListener(resizeEvt, recalc, false);
	    doc.addEventListener('DOMContentLoaded', recalc, false);
	})(document, window);
</script>
<script type="text/javascript" src="<%=rootPath%>/js/jquery-1.7.min.js"></script>
<script type="text/javascript">
	$(function(){
	    function showMask(msg){
	        $('.modal-overlay').css({"visibility":"visible","opacity":"1"});
	        $('#alert').css({"visibility":"visible","opacity":"1"});
	        $('#alert .pc1').empty().text(msg);
	        $('#alert .subBtn').click(function(){
	        	closeMask();
	            window.close();
	        });
	    };
	    function closeMask(){
	        $('.modal-overlay').css({"visibility":"hidden","opacity":"0"});
	        $('.tc-qx').css({"visibility":"hidden","opacity":"0"});
	    };
	    $(".btn").click(function(){
	    	
	    	//获取后台传来的session中的sn
	    	var sn="<%=session.getAttribute("sn")%>"; 
	    	
	    	var wifiName = $("#uname").val();
	    	var wifiPassword = $("#password").val();
	    	if (wifiName.trim() == '') {
	    		showMask('请输入Wi-Fi账号');
	    		return;
			}
	    	$.ajax({
 		   		url: "<%=rootPath %>/mgr/desktopSettiong_findDeviceByUser.action",
	            data: {"wifiName" : wifiName, "wifiPassword" : wifiPassword ,"sn":sn},
	            type: "post",
	            dataType: "text",
	            success: function(data){
	            	showMask(data);
	            }
	      });
	    });
	    
	})
</script>
</html>