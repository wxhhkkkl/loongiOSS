<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title></title>


<script type="text/javascript">

</script>
<script type="text/javascript" src="../../js/jquery-1.12.4.min.js"></script>

<script type="text/javascript" src="../../js/jquery.form.js"></script>

</head>
<body>
	<form name='htmlForm1' method='post' enctype='multipart/form-data'
		style="width: 100px; height: 40px;">
		<input type="file" id="import_file" name="import_file"
			style="position: relative; z-index: 1000px; filter: alpha(opacity = 0); -moz-opacity: 0; opacity: 0; left: -155px;"/> 
		<input type="button" value="选择文件" style="margin-left: -223px;font-size:12px;" /> 
		<input class="button" type="hidden" type="button" id='abdbtn' value="点击上传" style="margin-left: 30px;font-size:12px;"  onclick='uploadFile();'/>
	</form>
	<script type="text/javascript">
		var parentplatform = window.parent.platformPath;
		if(!parentplatform){
			parentplatform = "http://localhost:9199";
		}
		
		//监听
		$('#import_file').bind('input propertychange', function() {
			var  val = $( '#import_file' ).val();
			
			if(val){
				uploadFile();
			}
		});
	
		
		//document.forms["htmlForm1"].action = parentplatform + '/sys/common/uploadFile';
		//document.getElementById('stopIframe').src= parentplatform + '/sys/common/uploadFile';
		function uploadFile() {
			console.log('addd');
		    var crowd_file = $('#import_file')[0].files[0];
			console.log(crowd_file);
		    var formData = new FormData();
		
		    formData.append("import_file",crowd_file);
		    $.ajax({
		        url: parentplatform + '/sys/common/uploadFile',
		        dataType:'json',
		        type:'POST',
		        async: false,
		        data: formData,
		        processData : false, // 使数据不做处理
		        contentType : false, // 不要设置Content-Type请求头
		        success: function(data){
		            if (data.code && data.code===200) {
		                window.parent.setValue2BannerVideo(data.message,true);
		            }else{
		            	window.parent.setValue2BannerVideo(data.message,false);
		            }
		
		        },
		        error:function(response,textStatus, errorThrown){
		        	console.log(response);
		        	window.parent.setValue2BannerVideo("上传异常",false);
		        }
		    });

		};
	</script>
</body>  
</html>  