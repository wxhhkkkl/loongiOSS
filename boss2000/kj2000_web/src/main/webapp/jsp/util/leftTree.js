/**
 * 左侧树，不符合可复写
 */
var car_company_name = '';
var car_company_id = '';
var treepanelcomponent;
var scriptArgs;



var lefttree_component_dom=document.getElementById('lefttree_component');
if(lefttree_component_dom){
	scriptArgs = lefttree_component_dom.getAttribute('data');
}
console.log('scriptArgs',scriptArgs);



function initParam(){
	car_company_id = '-1';
	car_company_name = '';
}

//================树开始====================
	var root_track = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技"  
	});  

	var loader_track = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	loader_track.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	}); 
	loader_track.on("load", function(loader,node){ 
//		if(pd===1){
//			initParam();
//			reloadData();
//		}else{
		if(scriptArgs){
			expandPath3(node,treepanelcomponent,'west_panel',scriptArgs);
		}else{
			expandPath3(node,treepanelcomponent,'west_panel',1);
		}
			
//		}
	});
	treepanelcomponent = new Ext.tree.TreePanel({  
		    root : root_track,  
		    loader : loader_track,  
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
	    tbar:[{  
	        iconCls: 'icon-expand-all',  
	        tooltip: '展开',  
	        handler: function(){ 
	        	treepanelcomponent.expandAll();
	        	},  
	        scope: this  
	      }, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepanelcomponent.collapseAll(); 
	        	},  
	        scope: this  
	      }, '-',{  
	          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	          tooltip: '刷新',  
	          handler : function() {  
	        	  Ext.getCmp("monite_search_company").setValue('');
	        	  searchCompany(treepanelcomponent);
	          }  
	      }, new Ext.form.TextField({
	          width: 160, 
	          id : 'monite_search_company',
	          emptyText:'快速检索组织',
	          enableKeyEvents: true,
	          listeners:{
	      		render: function(f){
	      			this.filter = new QM.ux.TreeFilter(treepanelcomponent,{
	      				clearAction : 'expand',
	      				ignoreFolder:false
	      			});
	      		},
	              keyup: {//添加键盘点击监听
	              	
	                  fn:function(t,e){
	                	  if(e.getKey()==13){
	                		  searchCompany(treepanelcomponent);
	                    	}
	                    }
	                }
	      	}
	      }), '-', { 
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '搜索',
			          handler: function(){
			        	  searchCompany(treepanelcomponent);
		              }
		        }]
	});  
	
	treepanelcomponent.addListener('beforeclick',function(node, e){
			 if(!limitQueryFlag){
				 Ext.Msg.alert("提示","数据加载中,请稍后再试");
				 return false;
			 }
	});	
	treepanelcomponent.addListener('click',function(node, e){
		car_company_id = node.id;
		car_company_name = node.text;
		reloadData();
	});	

	///==============树结束================