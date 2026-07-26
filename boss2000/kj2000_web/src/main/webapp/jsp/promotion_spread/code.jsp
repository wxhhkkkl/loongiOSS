<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<% 
        String path = request.getContextPath(); 
        String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/"; 
        String name = request.getParameter("text");//用request得到 
%> 
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta charset="utf-8" />
<title></title>
<style type="text/css"> 


</style>
</head>

<body>
	<jsp:include page="../base.jsp"></jsp:include>
<script type="text/javascript" src="../../js/jquery-1.7.min.js"></script>

	<script type="text/javascript" src="../../js/jquery.qrcode.js"></script>
	<script type="text/javascript" src="../../js/qrcode.js"></script>
	<script type="text/javascript" src="../../js/utf.js"></script>
	<div style="width:500px; margin:0 auto;padding-top:80px; text-align:tencer">
	    <div id="qrcodeTable"> </div>
	    <button id="downloadbtn" onclick="downLoadCode()" style="display:block;margin:20px auto">下载</button>
	</div>
	<script>
		var Request = new Object();
		Request = GetRequest();
		var saas_logo = Ext.util.Cookies.get('saas_logo');
		var text = Request['text'];
		 jQuery('#qrcodeTable').qrcode({
	     	 render    : "canvas",
	         text  : 'http://wx.jiankangzhan.com/wxUser/wxUserReport?jumpUrl=uiSendCoupon&reportId='+text,
	         width : "500",               //二维码的宽度
             height : "500",              //二维码的高度
             background : "#ffffff",       //二维码的后景色
             foreground : "#000000",        //二维码的前景色
             src: saas_logo//'spread_code_logo.jpg'            //二维码中间的图片
	     });    

		function GetRequest() {
			var url = location.search; //获取url中"?"符后的字串
			var theRequest = new Object();
			if (url.indexOf("?") != -1) {
				var str = url.substr(1);
				strs = str.split("&");
				for ( var i = 0; i < strs.length; i++) {
					var value = unescape(strs[i].split("=")[1]);
					theRequest[strs[i].split("=")[0]] = isBlank(value) ? '' : value;
				}
			}
			return theRequest;
		}

		
		function downLoadCode() {
			var type = 'png';
			var dataurl = $("canvas").get(0).toDataURL('image/png').replace("image/png", "image/octet-stream");
			console.log(dataurl);
			var filename = '二维码_' + (new Date()).getTime() + '.' + type;
			console.log(filename);
			saveFile(dataurl, filename);
		}
		 var userAgent = navigator.userAgent;
		 var isIE = false;
		 if (userAgent.indexOf("Trident") > -1) { isIE=true; } 

		/**
		 * 在本地进行文件保存
		 * @param  {String} data     要保存到本地的图片数据
		 * @param  {String} filename 文件名
		 */
		var saveFile = function(data, filename) {
			 if(isIE){
				 var blob =$("canvas").get(0).msToBlob();
				 window.navigator.msSaveBlob(blob, filename);
			 }else{
				 var save_link = document.createElementNS('http://www.w3.org/1999/xhtml', 'a');
					save_link.href = data;
					save_link.download = filename;
					console.log(save_link);
					var event = document.createEvent('MouseEvents');
					event.initMouseEvent('click', true, false, window, 0, 0, 0, 0, 0,false, false, false, false, 0, null);
					save_link.dispatchEvent(event);
			 }
			
		};

	</script>
</body>
</html>
