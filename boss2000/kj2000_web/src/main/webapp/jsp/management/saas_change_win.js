window.saas_change_win = {
	modiform_win:null,
		
	init : function(source_company_name,source_company_id,saas_id) {
		
		var detail_info = new Ext.Panel({
			border:false,
			frame : true,
			 baseCls: 'my-panel-no-border',
			autowidth: 'true',
			autoHeight:'true',
			 style:'font-size:13px',    
			bodyStyle: 'padding: 20px 15px 0;',//background:#E6E6E6
			html:'<h2><b><font color="red">谨慎操作:</font></b></h2>'+
			'<span><font color="red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;新机构无SaaS配置时可变更，若有原配置则不能变更。</font></span></br>'
		});
		
		
		var modiform_panel = new Ext.FormPanel(
				{
					id : 'eb-form-org',
					formid : 'modiformorg',
					labelWidth : 60, // label settings here cascade unless overridden
					method : 'POST',
					labelAlign : 'left',
					frame : true,
					bodyStyle : 'padding: 5px 5px 0',
//					width : 'auto',
					defaults : {
						anchor : '0',
//						width : 90
					},
					buttonAlign : 'left',
					defaultType : 'textfield',
					fileUpload : true,  
				    layout : "form",
					items : [{
			        	 id : 'm_saas_id',
			        	 name : 'saas_id',
			        	 hidden : true
			         },{
			        	 id : 'source_company_id',
			        	 name : 'company_id',
			        	 hidden : true
			         },
			         {
			        	 fieldLabel : '原机构',
			        	 id : 'source_company_name',
			        	 name : 'company_name',
			        	 readOnly : true,
					     style:'background:#E6E6E6',
			        	 allowBlank : true,
			        	 listeners : {
			        		 blur : function(obj) {//校验
			        		 }
			        	 }
			         },{
							xtype : 'combotree',
			                id : 'reverse_target_company_id',
			                fieldLabel : '新机构',
			                hiddenName : 'target_company_id', 
							valueField :'company_id',
							//value : tml_company_id,
							blankText : '请选择新机构',
							displayField :'company_name',
			                selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
			                allowBlank : false, 
//			                height : 300, 
			                autoHeight:'true',
			                tree : { 
			                        xtype:'treepanel', 
			                        rootVisible : false, 
			                        autoScroll : true,
			                        id:"monite_search_can",
			                        firstLoad : true, 
			                        loadingText : '加载中...', 
			                        loader : new Ext.tree.TreeLoader({
			                        	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
			                        root : new Ext.tree.AsyncTreeNode({ 
			                		    id : "root",  
			                		    text : "北京康加科技",
			                		    expanded:true//没起作用？
			                		    }), 
			                		tbar:[{  
				                          iconCls: 'icon-expand-all',  
				                          tooltip: '展开',  
				                          handler: function(){ 
				        	           Ext.getCmp('monite_search_can').expandAll();
				        	               },  
				                          scope: this  
				                            }, '-', {  
				                          iconCls: 'icon-collapse-all',  
				                          tooltip: '收缩',  
				                          handler: function(){ 
				        	         Ext.getCmp('monite_search_can').collapseAll(); 
				        	             },  
				                          scope: this  
				                       },new Ext.form.TextField({
//				                    	   anchor : '160',
				                         id : 'monite_search_number1',
										 allowBlank : true,
				                         emptyText:'快速检索',
										 listeners : {
			                                 render: function(f){

			                                     this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_can"),{
			                                         clearAction : 'expand',
			                                         ignoreFolder:false
			                                     });
			                                 },
			                                 keyup: {//添加键盘点击监听
			         		                	fn:function(t,e){
			         		                    	if(e.getKey()==13){
			         		                    		searchCompany(Ext.getCmp('monite_search_can'));
			         		                    	}
			         		                      }
			         		                  },
			                                  blur : function() {
			                               	   Ext.getCmp('monite_search_number1').focus(true, true); //第一个textfield获得焦点
			                                  }
			                              }
				                      }), '-',{  
					                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
					                   tooltip: '刷新',  
				                       handler : function() {  
					                    	 //重置
					   		            	Ext.getCmp("monite_search_number1").setValue("");
					   		            	searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
				                       }  
				                      },'-',{
				                      text:'查找',
				  		              icon :  webPath + 'img/icon/search_icon.jpg',
				  		              tooltip: '搜索',
				  		             handler: function(){
				  		            	searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
				  	                      }
				  	                   }	
							         ],
			                        listeners : {
			                        			'beforeload' : function(node) {
			                        				this.loader.baseParams.companyId = node.id;}
			                         			}
			                		}, 
			                listeners:{   
			                        'beforeselect': function(comboxtree,newNode,oldNode){//选择树结点设值之前的事件   
			                        },   
					                'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
					                	var frm = Ext.getCmp("eb-form-org").getForm(); 
						                 frm.findField('target_company_id').setValue(newNode.id); 
					                },   
					                'afterchange': function(comboxtree,newNode,oldNode){//选择树结点设值之后，并当新值和旧值不相等时的事件 
					                }
			                }     				
							
					}
					
					]

				});
		
		modiform_win = new Ext.Window({
			title : '变更机构',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 'auto',
			width : 400,
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'eb_save',
				handler : function() {
					// 表单验证通过
					if (modiform_panel.form.isValid()) {
						// 提交form
						modiform_panel.form.submit( {
							waitTitle :'提示',
							waitMsg :'正在提交数据，请稍候...',
							method :'POST',
							url : webPath+'mgr/orgUser_updateSaaSCompanyId.action',
							success : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag, function() {
									var frm = Ext.getCmp("eb-form-org").getForm(); 
									loadForm(frm.findField('target_company_id').getValue());
									modiform_win.close();
								});
							},
							failure : function(form, action) {
								var flag = action.result.msg;
								Ext.Msg.alert('提示', flag);
								loadForm(car_company_id);
							}
						});
					}
				}

			}, {
				text : '取消',
				handler : function() {
					modiform_panel.form.reset();
					modiform_win.close();
				}
			} ]
		});
		modiform_win.add(modiform_panel);
		modiform_win.add(detail_info);
		Ext.getCmp("source_company_name").setValue(source_company_name);
		Ext.getCmp("source_company_id").setValue(source_company_id);
		Ext.getCmp("m_saas_id").setValue(saas_id);
	},
	
	show : function() {
		modiform_win.show();
	}
};

