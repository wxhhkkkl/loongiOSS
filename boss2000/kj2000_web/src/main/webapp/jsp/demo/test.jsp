<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="com.plat.model.plat.PlatResource"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
String userId = request.getSession().getAttribute("userId").toString();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>管理系统</title>
<%@ include file="../base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=basePath %>js/extjs/voolecommon.js"></script>
<!-- 这里请求的是菜单数据 -->
        <script type="text/javascript">  
            Ext.onReady(function(){  
            Ext.QuickTips.init();  
                //Ext.form.FormPanel  
                            var dateField = new Ext.form.DateField(  
                {  
                    fieldLabel:'生日',  
                    emptyText:'请选择',//输入为空时提示的默认信息  
                    format:'Y-m-d H:i:s',//用以覆盖本地化的默认日期格式化字串  
                    disableDays:[0,12]//一个以字串形式表示的禁用的日期数组  
                }  
            ); 
                var form = new Ext.form.FormPanel(  
                    {  
                        title:'表单控件',  
                        frame:true,  
                        items:[  
                               {
                                   xtype:'fieldset',  
                                   title:'选择',  
                                   autoHeight:true,  
                                   hideLabels:true,  
                            	   items :[{boxLabel:'足球',inputValue:'1'}]
                               },
                            {  
                                xtype:'fieldset',  
                                autoHeight:true,  
                                hideLabels:true,  
                                items:[  
dateField
                               /*      {boxLabel:'足球',inputValue:'1'},  
                                    {boxLabel:'篮球',inputValue:'2'},  
                                    {boxLabel:'乒乓球',inputValue:'3'},  
                                    {boxLabel:'羽毛球',inputValue:'4'}   */
                                ]  
                            } ,
                            {
                                title: "商品描述",
                                xtype: "fieldset",
                                bodyPadding: 5,
                                checkboxToggle: true,
                                checkboxName: "Description",
                                defaultType: "textfield",
                                items: [{
                                    fieldLabel: "简介",
                                    labelSeparator: "：",
                                    labelWidth: 65,
                                    width: 175,
                                    xtype: "textarea"
                                }]
                            }
                        ],  
                        renderTo:'form'  
                    }  
                );  
            }  
        );  
        </script>  
    </head>  
    <body>  
        <div id = "form" style = "width:700px;">  
        </div>  
    </body>  
    </html>  