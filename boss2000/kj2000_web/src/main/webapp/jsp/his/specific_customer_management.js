var  viewSizeObj = Ext.getBody().getViewSize();
var winwidth = 450; // 增加或修改窗体宽度
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var company_id = '';
var his_max = 30;
var flag1='';
var winheight = 280; // 增加或修改窗体高度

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
	expandPath3(node,treepaneltrack2,'west_panel',2);
});
var treepaneltrack2 = new Ext.tree.TreePanel({  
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
        	treepaneltrack2.expandAll();
        	},  
        scope: this  
      }, '-', {  
        iconCls: 'icon-collapse-all',  
        tooltip: '收缩',  
        handler: function(){ 
        	treepaneltrack2.collapseAll(); 
        	},  
        scope: this  
      }, '-',{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
          handler : function() {  
        	  Ext.getCmp("monite_search_company").setValue('');
        	  searchCompany(treepaneltrack2);
          }  
      }, new Ext.form.TextField({
          width: 160, 
          id : 'monite_search_company',
          emptyText:'快速检索组织',
          enableKeyEvents: true,
          listeners:{
      		render: function(f){
      			this.filter = new QM.ux.TreeFilter(treepaneltrack2,{
      				clearAction : 'expand',
      				ignoreFolder:false
      			});
      		},
              keyup: {//添加键盘点击监听
              	
                  fn:function(t,e){
                	  if(e.getKey()==13){
                		  searchCompany(treepaneltrack2);
                    	}
                    }
                }
      	}
      }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  searchCompany(treepaneltrack2);
	              }
	        }]
});  
treepaneltrack2.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
});
treepaneltrack2.addListener('click',function(node, e){
		company_id = node.id;
		reloadData();
});	

///==============树结束================


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/command_findSpecificReport.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [
			{
				name : 'customer_id'
			},{
			name : 'company_name'
		},{
			name : 'number'
		},
		{
			name : 'sex'
		},{
			name : 'age'
		},
		{
			name : 'height'
		},
		{
			name : 'weight'
		}, {
			name : 'remark'
		}, {
			name : 'hierarchy'
		}, {
			name : 'company_id'
		}, {
			name : 'create_date'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var tbar_btn_org =  new Ext.Toolbar({  
	    items: [ '-',{
			text : '新增',
			type : 'button',
			iconCls :'silk-add',
			id : 'user_add',
			handler : function(item) {
				aform.form.reset();
				Ext.getCmp('a_companyid').setValue(company_id);
				addWindow.show();
			}
		},'-',{
			text : '修改',
			type : 'button',
			iconCls :'silk-add',
			id : 'user_upd',
			handler : function(item) {
				var selArray = selectModelForChoice_stat.getSelections();
				if (selArray.length == 1) {
					Ext.getCmp("modi-form-org").getForm().loadRecord(selectModelForChoice_stat.getSelected());
							modiWindow_org.show();	
				} else {
					Ext.Msg.alert('警告', '请选择一条信息！');
				}
			}
		}]  
	});  
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({columns:[
	selectModelForChoice_stat,
			{
				header : "ID",
				width : 30,
				dataIndex : 'customer_id',
				hidden : true
			},
			 {
				header : "所属企业",
				width : 120,
				dataIndex : 'company_name',
			},
			{
    			header : "用户编号",
    			width : 120,
    			dataIndex : 'number',
    		},  {
    			header : "hierarchy",
    			width : 120,
    			dataIndex : 'hierarchy',
    			hidden : true
    		}, {
    				header : "性别",
    				width : 80,
    				dataIndex : 'sex',
    				renderer:function(value){
    					if(value===null || value===''){
    						return '--';
    					}
    					if(value === 1){
    						return '男';
    					}else if(value === 0|| value==2){
    						return '女';
    					}else{
    						return '未知';
    					}
    				},
    		},{
    			header : "年龄",
    			width : 150,
    			dataIndex : 'age'
    		}, {
    			header : "身高(cm)",
    			width : 120,
    			dataIndex : 'height',
    		}, {
    			header : "体重(kg)",
    			width : 120,
    			dataIndex : 'weight',
    		}, {
    			header : "备注",
    			width : 115,
    			dataIndex : 'remark',
    		}, {
    			header : "组织ID",
    			width : 115,
    			dataIndex : 'company_id',
    			hidden : true
    		}, {
    			header : "创建时间",
    			width : 115,
    			dataIndex : 'create_date',
    		}]});	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm : selectModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.Label({
						id:'isQueryChildrenLabel',
						text : '包含下级:'
					}),	
					isQueryChildrenCheckBox,
      			new Ext.form.TextField({
      				id : "sn_num_s",
      				width : 120,
      				emptyText : '编号'
      			}),
						{
							text : '查询',
							id:'searchbtn',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						},'-',{
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = choiceStore_stat.baseParams;
								var url =  webPath + 'mgr/command_findSpecificReportDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;

							}
						},'-'],listeners: {
				            'render': function () {
				            	tbar_btn_org.render(this.tbar);   
				            }
				        },
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id' : company_id,
				'number' : Ext.getCmp("sn_num_s").getValue(),
				start:0,
				limit:page_size,
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,false);
      }
	function resetForm(){
		Ext.getCmp("sn_num_s").setValue();
	}

Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				width : 300,
				id:'west_panel',
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepaneltrack2 ]
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} 
				],
			renderTo : 'specific_customer_management'
		}
	);
	//设置按钮隐现状态
	initButton();
	checkResource();
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    
});
/* 增加新数据 */
var aform = new Ext.FormPanel( {
	id :'add-form',
	formid :'addform',
	labelWidth :100, // label settings here cascade unless overridden
	method :'POST',
	labelAlign :'left',
	frame :true,
	bodyStyle :'padding: 5px 5px 0',
	width :'auto',
	defaults : {
		anchor :'0',
		width :90
	},
	autowidth: true,
	buttonAlign :'center',
	defaultType :'textfield',
	items : [  
	{
		fieldLabel :'编号*',
		name :'number',
		id :'a_number',
		allowBlank :false
	},
	{
		                xtype: 'fieldset',
		               id: 'sex',
		                title: '性别',
		                autoHeight: true,
		                defaultType: 'radio',  
		                layout: 'hbox',
		                defaults: {
		                    flex: 1
		                },
		               items: [
		                     { boxLabel: '男', name: 'sex', inputValue: '1',checked  : true },
		                    { boxLabel: '女', name: 'sex', inputValue: '2' },
		                 ]
		 },
	 {
		fieldLabel :'年龄',
		name :'age',
		id :'a_age',
	},{
		fieldLabel : '所属组织名称id',
		id : 'a_companyid',
		name : 'company_id',
		hideLabel : true,
		hidden : true
	},
	 {
		fieldLabel :'身高(cm)',
		name :'height',
		id :'a_height',
	},
	 {
		fieldLabel :'体重(kg)',
		name :'weight',
		id :'a_weight',
	},
	 {
		fieldLabel :'备注',
		name :'remark',
		id :'a_remark',
	}
	]
});
var addWindow = new Ext.Window( {
	title :'添加信息(带*号必填)',
	modal :true,
	closeAction :'hide',
	autoScroll :true,
	height :winheight,
	width :winwidth,
	autoShow :true,
	buttons : [ {
		text :'保存',
		handler : function() {
			// 表单验证通过
			if (aform.form.isValid()) {
				// 提交form
				aform.form.submit({
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath+'mgr/command_addSpecificCus.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							addWindow.hide();
							var node= treepanel_org.getNodeById("root");
                            node.reload();
							aform.form.reset();
						});
						choiceStore_stat.reload();
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
						addWindow.hide();
					}
					
				});
			}
}
	}, {
		text :'重置',
		handler : function() {
			aform.form.reset();
		}
	}, {
		text :'取消',
		handler : function() {
			addWindow.hide();
		}
	} ]
});
addWindow.add(aform);



/* 数据修改 */
var modiform_org = new Ext.FormPanel(
		{
			id : 'modi-form-org',
			formid : 'modiformorg',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			buttonAlign : 'left',
			defaultType : 'textfield',
			fileUpload : true,  
		    layout : "form",
			items : [
						{
							fieldLabel : '编号',
							id : 'm_number',
							name : 'number',
							readOnly:true
						},{
			                xtype: 'fieldset',
				               id: 'sex',
				                title: '性别',
				                autoHeight: true,
				                defaultType: 'radio',  
			             layout: 'hbox',
				                defaults: {
				                    flex: 1
				                },
				               items: [
				                     { boxLabel: '男', name: 'sex', inputValue: '1' },
				                    { boxLabel: '女', name: 'sex', inputValue: '2' },
				                 ]
				 },{
							fieldLabel : '年龄',
							id : 'm_age',
							name : 'age',
						},{
							fieldLabel : '身高',
							id : 'm_height',
							name : 'height',
						},{
							fieldLabel : '体重',
							id : 'm_weight',
							name : 'weight',
						},{
							fieldLabel : '备注',
							id : 'm_remark',
							name : 'remark',
						}
						 ]

		});


var modiWindow_org = new Ext.Window({
	title : '修改组织信息',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'or_save',
		handler : function() {
			// 表单验证通过
			if (modiform_org.form.isValid()) {
				// 提交form
				console.log(modiform_org.form);
				modiform_org.form.submit( {
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath+'mgr/command_updSpecificCus.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							modiWindow_org.hide();
							modiform_org.form.reset();
							choiceStore_stat.reload();
						});
						choiceStore_stat.reload();
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}
				});
			}
		}

	}, {
		text : '取消',
		handler : function() {
			modiform_org.form.reset();
			modiWindow_org.hide();
		}
	} ]
});
modiWindow_org.add(modiform_org);
//按钮权限
function initButton(){
	var user_add = Ext.getCmp("user_add");
	var user_upd = Ext.getCmp("user_upd");
	
	if(user_add){user_add.hide();};
	if(user_upd){user_upd.hide();};
}
//检测所具有权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=specific_customer_management.jsp',
		  success : function(response, options) {
	          var btnresponseArray = Ext.util.JSON.decode(response.responseText);
	          var btnjsondata = btnresponseArray.data;
	          var btnlength =  btnjsondata.length;
	          if(btnlength >0){
	        	  for (var j = 0;j < btnlength ;j++) {
	        		  var btn = btnjsondata[j];
//	        		  console.log(btn);
	        		  var btnUrl = btn.resourceurl;
	        		  if(!btnUrl){
	        			  continue;
	        		  };
	        		  var btn_ext =  Ext.getCmp(btnUrl);
//	        		  console.log(btn_ext);
	        		  if(btn_ext){
	        			  if(btn_ext){
	        				  btn_ext.show();
	        			  }else{
	        				  btn_ext.hide();
	        			  }
	        		  }
	        	  }
	          }
	      }
	})
	}