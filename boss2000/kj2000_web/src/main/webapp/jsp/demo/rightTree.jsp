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
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
<title>管理系统</title>
<%@ include file="../base.jsp" %>
<script type="text/javascript" src="<%=basePath %>js/extjs/ux/TabCloseMenu.js"></script>
<script type="text/javascript" src="<%=basePath %>plat/platResource_queryMenuTree.action?userId=<%=userId%>&status=1"></script>
<!-- 这里请求的是菜单数据 -->
<script type="text/javascript">
   Ext.onReady(function(){  
   <%--      Ext.BLANK_IMAGE_URL = '<%=basePath%>js/extjs/resources/images/default/s.gif';   --%>
        var eventTree = new Ext.tree.TreePanel({  
            region: 'nouth',  
            xtype : 'fit',
        	height : 400,
            //True表示为面板是可收缩的，并自动渲染一个展开/收缩的轮换按钮在头部工具条  
            collapsible: true,  
            border : false,//表框  
            autoScroll: true,//自动滚动条  
            animate : true,//动画效果  
            rootVisible: false,//根节点是否可见  
            split: true,  
            loader : new Ext.tree.TreeLoader(),  
            root : new Ext.tree.AsyncTreeNode({  
                text:'我是根',  
                children:[{  
					text : '01',  
			        children : [  
			            { text : '01-01' , leaf : true },
			            { text : '01-02' , leaf : true }  
			        ]  
				},{  
			        text :'02',  
			        children : [  
			          	{ text : '02-01' , leaf : true },
			            { text : '02-02' , leaf : true }
			        ]
				}]  
            }),
            tbar:[{  
                iconCls: 'icon-expand-all',  
                tooltip: '展开',  
                handler: function(){ 
                	eventTree.expandAll();
                	},  
                scope: this  
              }, '-', {  
                iconCls: 'icon-collapse-all',  
                tooltip: '收缩',  
                handler: function(){ 
                	eventTree.collapseAll(); 
                	},  
                scope: this  
              }, new Ext.form.TextField({  
                    width: 115,  
                    emptyText:'快速检索',  
                    enableKeyEvents: true,//给输入框绑定keyup事件,需要加上enableKeyEvents:true才能让extjs的textfield代理鼠标事件  
                    listeners:{  
                        keyup:function(node, event) {  
                            findByKeyWordFiler(node, event);  
                        },  
                        scope: this  
                    }  
                })],
            listeners: {      
                afterrender: function(node) {      
                    tree.expandAll();//展开树   
                }      
            }  
        });  
        
        var hiddenPkgs = [];  
        var findByKeyWordFiler = function(node, event) {  
           // clearTimeout(timeOutId);// 清除timeOutId  
            eventTree.expandAll();// 展开树节点  
            // 为了避免重复的访问后台，给服务器造成的压力，采用timeOutId进行控制，如果采用treeFilter也可以造成重复的keyup  
            timeOutId = setTimeout(function() { 
                // 获取输入框的值  
                var text = node.getValue();  
                // 根据输入制作一个正则表达式，'i'代表不区分大小写  
                var re = new RegExp(Ext.escapeRe(text), 'i');  
                // 先要显示上次隐藏掉的节点  
                Ext.each(hiddenPkgs, function(n) {  
                    n.ui.show();  
                });  
                hiddenPkgs = [];  
                if (text != "") {  
                    treeFilter.filterBy(function(n) {  
                        // 只过滤叶子节点，这样省去枝干被过滤的时候，底下的叶子都无法显示  
                        return !n.isLeaf() || re.test(n.text);  
                    });  
                    // 如果这个节点不是叶子，而且下面没有子节点，就应该隐藏掉  
                    eventTree.root.cascade(function(n) {  
                        if(n.id!='0'){  
                            if(!n.isLeaf() &&judge(n,re)==false&& !re.test(n.text)){  
                                hiddenPkgs.push(n);  
                                n.ui.hide();  
                            }  
                        }  
                    });  
                } else {  
                    treeFilter.clear();  
                    return;  
                }  
            }, 500);  
        }  
        // 过滤不匹配的非叶子节点或者是叶子节点  
        var judge =function(n,re){  
            var str=false;  
            n.cascade(function(n1){  
                if(n1.isLeaf()){  
                    if(re.test(n1.text)){ str=true;return; }  
                } else {  
                    if(re.test(n1.text)){ str=true;return; }  
                }  
            });  
            return str;  
        };  
        
/*         new Ext.Viewport({  
            items: [eventTree,
                   {
            	region : 'center',
            	height : 200
            }]  
        });   */
    });  
</script>
</head>
</html>