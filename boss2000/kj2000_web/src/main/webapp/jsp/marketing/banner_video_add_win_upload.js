function fileChange(){
	console.log(Ext.getCmp("upload_panel_id").body.dom.innerHTML);
	console.log(fileUploadHtml);
}

var fileUploadHtml="<form id='htmlForm1' name='htmlForm1' action='"+platformPath+"sys/common/uploadFile' method='post' enctype='multipart/form-data'>" +
		//"<input name='fileName1'  style='width:80%' style='margin-left: 30px'/>" +
		//"<input type='file'  name='file123'  style='position:relative; z-index:1000px; filter:alpha(opacity=0);-moz-opacity:0; opacity:0; left:-155px;'/>" +
		"<input type='file'  name='file12' />" +
		" <input type='button' value='选择视频' style='margin-left:-250px' />" +
		"<input  type ='button' value='点击上传' style='margin-left: 30px' onclick='fileChange();'/>" +
		"</form>";

var fileUploadIframe="<iframe scrolling='false' frameborder='0' width='150px' height='60px' src='upload_common_util.jsp'></iframe>";
