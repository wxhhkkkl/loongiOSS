<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
	String name = request.getParameter("text");//用request得到
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta charset="utf-8" />
<meta http-equiv="Access-Control-Allow-Origin" content="*" />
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
	<div style="width:500px; margin:0 auto;padding-top:80px; text-align:center">
		<div id="qrcode"></div>
		<div id="img_list"></div>
		<!-- <a href="javascript:downQRCode(500);" type="png">下载500*500</a> -->
		<button id="downloadbtn" onclick="delLogo()" style="display:block;margin:10px auto">去除LOGO</button>
		 <button id="downloadbtn" onclick="downLoadCode()" style="display:block;margin:10px auto">下载</button>
	</div>

	<script>
		//二维码地址
		var data;
		//二维码底部文字描述
		var strFooter = "";
		//解析地址
		GetRequest();

		var saas_logo = Ext.util.Cookies.get('saas_logo');
		function GetRequest() {
			var url = location.search; //获取url中"?"符后的字串
			var str = url.split("data=")[1];
			//从地址中获取内容
			if (str.indexOf("strFooter") > -1) {//有底部描述
				var strs = str.split("&strFooter=");
				data = strs[0];
				strFooter = strs[1];
			} else {
				data = str;
			}
		}

		var qrText = data, //要生成二维码的信息,文本或URL 
		strHeader = '扫码免支付', //顶部文字描述
		//strFooter = '生成一个二维码', //底部文字描述
		qrCodeSize = [ 300, 500, 1000 ], //二维码尺寸
		picWidth = [ 20, 34, 66 ], //图片额外宽
		picHeight = [ 60, 100, 200 ], //图片额外高
		fontSize = [ 14, 24, 46 ], //描述文字大小
		logoSize = [ 80, 110, 220 ], //logo图片
		imgb64Arr = [];//图片集

		$(document).ready(function() {
			//qrCodeNext(0);
			commonLogoQrCode();
		});
		function commonLogoQrCode(){
			 jQuery('#qrcode').qrcode({
		     	 render    : "canvas",
		         text    : qrText,
		         width : "500",               //二维码的宽度
	             height : "500",              //二维码的高度
	             background : "#ffffff",       //二维码的后景色
	             foreground : "#000000",        //二维码的前景色
	             src: saas_logo//'spread_code_logo.jpg'            //二维码中间的图片
		     });  
		}
		function delLogo(){
			$("#qrcode").empty();
			 jQuery('#qrcode').qrcode({
		     	 render    : "canvas",
		         text    : qrText,
		         width : "500",               //二维码的宽度
	             height : "500",              //二维码的高度
	             background : "#ffffff",       //二维码的后景色
	             foreground : "#000000"        //二维码的前景色
		     });  
		}
		
		
		//生成二维码
		function qrCodeNext(i) {
			if (i < qrCodeSize.length) {
				var qrcode = $('#qrcode').qrcode({
					render : 'canvas',
					text : qrText,
					width : 500,
					height : 500,
					background : '#ffffff',
					foreground : '#000000',
				}).hide();
				var canvas = qrcode.find('canvas').get(i);
				//设置logo
				var logo = new Image(logoSize[i], logoSize[i]);
				logo.src = saas_logo;
				logo.onload = function() {
					//设置二维码
					var img = new Image();
					img.src = canvas.toDataURL('image/png');
					img.onload = function() {
						//重新绘制画布
						var w = img.width + picWidth[i], h = img.height
								+ picHeight[i];
						canvas.width = w;
						canvas.height = h;
						var ctx = canvas.getContext('2d');
						//设置画布背景
						ctx.fillStyle = '#ffffff';
						ctx.fillRect(0, 0, canvas.width, canvas.height);
						//设置文字样式
						ctx.fillStyle = '#000000';
						ctx.font = 'bold ' + fontSize[i] + 'px Arial';
						ctx.textAlign = 'center';
						//绘制顶部文字描述
						ctx.fillText(strHeader, w / 2, picHeight[i] / 3);
						//绘制二维码
						ctx.drawImage(img, picWidth[i] / 2, picHeight[i] / 2);
						//绘制logo
						/* ctx.drawImage(logo, (w - logo.width) / 2,
								(h - logo.height) / 2, logo.width, logo.height); */
						//绘制底部文字
						if(strFooter && strFooter!=null && strFooter!=''){
							ctx.fillText(strFooter, w / 2, h - picHeight[i] / 5);
						}
						
						var data = canvas.toDataURL('image/png', 1);
						//显示二维码,只显示一张
						if (i == 0) {
							var imgOk = new Image();
							imgOk.src = data;
							$('#img_list').append(imgOk);
						}
						imgb64Arr.push(data);
						qrCodeNext(i + 1);
					}
				}
			}
		}

		//打包下载二维码
		function downQRCode(size) {
			if (size > 0) {
				for ( var i = 0; i < qrCodeSize.length; i++) {
					if (qrCodeSize[i] == size) {
						var a = document.createElement('a');
						var event = new MouseEvent('click');
						a.download = '二维码_' + (new Date()).getTime() +  '_' + strHeader + '_'
								+ strFooter;
						a.href = imgb64Arr[i];
						a.dispatchEvent(event);
					}
				}
			} else {
				var zip = new JSZip();
				var img = zip.folder(strHeader + '_' + strFooter);
				for ( var i = 0; i < qrCodeSize.length; i++) {
					var b64 = imgb64Arr[i];
					var b64Split = b64.split(',');
					img.file(qrCodeSize[i] + '_' + qrCodeSize[i] + '_'
							+ strHeader + '_' + strFooter + '.png',
							b64Split[1], {
								base64 : true
							}); //获取图片文件
				}
				zip.generateAsync({
					type : "blob"
				}).then(function(content) {
					saveAs(content, strHeader + '_' + strFooter + '.zip');
				});
			}
		}

		function downLoadCode() {
			var type = 'png';
			var dataurl = $("canvas").get(0).toDataURL('image/png').replace(
					"image/png", "image/octet-stream");
			var filename ="" ;
			if(strHeader && strHeader!=''){
				filename =filename + strHeader + '_';
			}else{
				filename=filename+"二维码_";
			}
			if(strFooter && strFooter!=''){
				filename =filename + strFooter ;
			}else{
				filename=filename+(new Date()).getTime();
			}
			
			filename =filename + '.' + type;
			saveFile(dataurl, filename);
		}
		var userAgent = navigator.userAgent;
		var isIE = false;
		if (userAgent.indexOf("Trident") > -1) {
			isIE = true;
		}

		/**
		 * 在本地进行文件保存
		 * @param  {String} data     要保存到本地的图片数据
		 * @param  {String} filename 文件名
		 */
		var saveFile = function(data, filename) {
			if (isIE) {
				var blob = $("canvas").get(0).msToBlob();
				window.navigator.msSaveBlob(blob, filename);
			} else {
				var save_link = document.createElementNS(
						'http://www.w3.org/1999/xhtml', 'a');
				save_link.href = data;
				save_link.download = filename;
				var event = document.createEvent('MouseEvents');
				event.initMouseEvent('click', true, false, window, 0, 0, 0, 0,
						0, false, false, false, false, 0, null);
				save_link.dispatchEvent(event);
			}

		};
	</script>
</body>
</html>
