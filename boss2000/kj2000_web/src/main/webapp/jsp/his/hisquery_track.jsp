<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="../base.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>car</title>
<style type="text/css">
		#tip{
			height:30px;
			top : 110px;
			background-color: #0D9BF2;
			padding-left:10px;
			padding-right:5px;
			position:absolute;
			font-size:12px;
			right:10px;
			bottom:20px;
			border-radius:3px;
			border:1px solid #ccc;
		}
		
		#tip input[type='button']{
			margin:0px;
			margin-bottom:0px;
			background-color: #0D9BF2;
			height:30px;
			text-align:center;
			line-height:30px;
			color:#fff;
			font-size:12px;
			border-radius:3px;
			outline: none;
			border:0;
		}
		
		//弹框样式
		#tip{
			height:30px;
			background-color:#fff;
			padding-left:10px;
			padding-right:10px;
			position:absolute;
			font-size:12px;
			right:10px;
			bottom:20px;
			border-radius:3px;
			line-height:30px;
			border:1px solid #ccc;
		}
		div.info-top {
			position: relative;
			background: none repeat scroll 0 0 #F9F9F9;
			border-bottom: 1px solid #CCC;
			border-radius:5px 5px 0 0;
		}
		div.info-top div {
			display: inline-block;
			color: #333333;
			font-size:14px;
			font-weight:bold;
			line-height:31px;
			padding:0 10px;
		}
		div.info-top img {
			position: absolute;
			top: 10px;
			right: 10px;
			transition-duration: 0.25s;
		}
		div.info-top img:hover{
			box-shadow: 0px 0px 5px #000;
		}
		div.info-middle {
			font-size:12px;
			padding:10px;
			line-height:21px;
		}
		div.info-bottom {
			height:0px;
			width:100%;
			clear:both;
			text-align:center;
			overflow: auto;
		}
		div.info-bottom img{
			position: relative;
			z-index:104;
		}
		.amap-logo {
			display: none;
		}
		.amap-copyright {
			display: none;
		}
		.mytop0{
			top:26px !important;
		}
		.x-grid-record-red{
    		background-color:red !important;
		}
		.x-grid-record-green{
    		background-color:green !important;
		}
		.x-grid-record-yellow{
    		background-color:yellow !important;
		}
		
	</style>
<script type="text/javascript" src="hisquery_track.js"></script>
</head>
<body>
<div id='histrack_div'></div>
</body>
</html>