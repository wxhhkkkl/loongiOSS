<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>历史查询</title>
<%@ include file="base.jsp"%>
<script type="text/javascript">
//uploadFile.js  

Ext.onReady(function() {  

 var fileForm = new Ext.form.FormPanel({  
     title : "",  
     renderTo : "fileUpload",  
     fileUpload : true,  
     layout : "form",  
     id : "fileUploadForm",  
     items : [{  
                 id : 'upload',  
                 name : 'upload',  
                 inputType : "file",  
                 fieldLabel : '上传图片',  
                 xtype : 'textfield',  
                 anchor : '40%'  

             }],  
     buttons : [{  
                 text : "提交",  
                 name : "submit",  
                 handler : submit  
             }]  
 });  

 // 上传图片类型  
 var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/  

});  

//上傳圖片到服务器，  
function submit() {  
 Ext.getCmp("fileUploadForm").getForm().submit({  
             url : webPath+ 'plat/imgFile_execute.action',  
             method : "POST",  
             success : function(form, action) {  
                 alert("success");  
             },  
             failure : function(form, action) {  
                 alert("failure");  
             }  
         });  
} 
</script>
</head>
<body>
	<div id="fileUpload"></div>
</body>
</html>