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
		style="width: 200px; height: 60px;">
		<input type="file" id="import_file" name="import_file" style="font-size:12px;padding: 0px 0px 20px 0px;"
			/>
		<!-- <input type="button" value="选择文件" style="margin-left: -223px;font-size:12px;" />  -->
		<input class="button" type="button" id='abdbtn' value="点击上传" style="font-size:12px;;"  onclick='uploadFile();'/>
	</form>
	<script type="text/javascript">
		var parentplatform = window.parent.platformPath;
		if(!parentplatform){
			parentplatform = "http://localhost:9199";
		}
		function uploadFile() {
			
			var parentForm=window.parent.document.querySelector("#batch_import_ne_panel").querySelector("form");
		    var crowd_file = $('#import_file')[0].files[0];
		    var formData = new FormData(parentForm);
		    formData.append("userId",window.parent._globleUserId);
		    formData.append("import_file",crowd_file);
		    console.log('formData',formData);
		    $.ajax({
		        url: parentplatform+ '/suggest/upload/importSuggestInfo',
		        dataType:'json',
		        type:'POST',
		        async: false,
		        data: formData,
		        processData : false, // 使数据不做处理
		        contentType : false, // 不要设置Content-Type请求头
		        success: function(data){
		            if (data.code && data.code===200) {
		            	window.parent.batch_import_win.extAlert('信息',data.message);
		            }else{
		            	window.parent.batch_import_win.extAlert('信息',data.message?data.message:"上传失败");
		            }
		
		        },
		        error:function(response,textStatus, errorThrown){
		        	window.parent.batch_import_win.extAlert('信息',"上传异常");
		        }
		    });

		};
	</script>
</body>  
</html>  