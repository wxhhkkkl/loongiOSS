var win_width_e = 400;
var win_height_e = 330;
window.batch_import_win = {
	_actionType : '',// add ,modify
	modelWindow_ne : null,
	init : function() {
		
		
		var model_from_panel = new Ext.Panel(
				{
					id : 'model_from_panel_id',
					columnWidth : 1,
					layout : 'form',
					border : false,
					defaults : {
						labelWidth : 60,
						labelAlign : 'left',
						border : false,
						anchor : '100%',
						border : 0
					},
					labelWidth : 70,
					labelAlign : 'left',
					bodyStyle : 'padding: 10px 5px 5px 10px',
					items : [{
						html :  "<a href='../../static/suggest_import_template.xlsx'>下载模板</a>",
						style : 'margin:0px 0px 20px 0px',
		    			listeners:{
		                     activate:function(tpanel){
		                    
		                     }
		                }
						
					},new Ext.form.TextField({
		    			fieldLabel :'ID',
		    			id :'a_companyIdTop',
		    			name :'resId',
		    			allowBlank :false,
		    			hidden:true,
		    			hideLabel:true,
		    		}),new Ext.form.RadioGroup({
		    			fieldLabel: '配置源类型',
		    			id:'a_resType',
		    			width: 'auto',
		    			items: [
		    				{
		    					boxLabel: '组织',
		    					name: 'resType',
		    					inputValue: '1',
		    					width: 30,
		    					checked:true,
		    					handler:function(){if(this.checked){
		    						//重置组织显示为左侧树选中的
		    						Ext.getCmp("a_company").setValue();
		    						Ext.getCmp("a_companyIdTop").setValue();
		    						Ext.getCmp("a_company").setDisabled(false);
		    						Ext.getCmp("a_arrNeNo").setValue();
		    						Ext.getCmp("a_arrNeNo").setReadOnly(true);
		    					}}
		    				}, 
		    				{
		    					boxLabel: '设备',
		    					name: 'resType',
		    					inputValue: '2',
		    					width: 30,
		    					handler:function(){
		    						if(this.checked){
		    							//点击设备,公司下拉可用
		    							Ext.getCmp("a_company").setDisabled(false);
		    							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,a_companyIdTop文本近况也重置为左侧树选中的公司的car_company_id
		    							Ext.getCmp("a_company").setValue();
		    							Ext.getCmp("a_companyIdTop").setValue();
		    							//点击设备,设备下拉可用并将显示清空
		    							
		    							Ext.getCmp("a_arrNeNo").setValue();
		    							Ext.getCmp("a_arrNeNo").setReadOnly(false);
		    						}
		    					}
		    				},
		    			]
		    		}),
		    		new Ext.form.TextArea( {
		    			fieldLabel :'配置源名称',
		    			height :60,
		    			id :'a_arrNeNo',
		    			name:'resName',
		    			labelSeparator :":",
		    			emptyText:"配置源类型时，可手动输入设备SN（区分大小写），以逗号隔开"
		    		}),
		    		{	
		    			fieldLabel : '选择机构',
		    			id : 'a_company',
		    			xtype : 'combotree',
		    			hiddenName : 'look', 
		    			valueField : 'company_id',
		    			displayField :'company_name',
		    			emptyText:"请选择",
		    			autoHeight:'true',
		    			//allowBlank : false,
		    			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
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
		    	                	   anchor : '60',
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
		    	                       blur : function() {
		    	                    Ext.getCmp('monite_search_number1').focus(true, true); //第一个textfield获得焦点
		    	                              }
		    	                      },
		    	                  }), '-',{  
		    	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
		    	                   tooltip: '刷新',  
		    	                   handler : function() {  
		    		        	       Ext.getCmp("monite_search_number1").setValue('');
		    		        	       searchCompany(Ext.getCmp("monite_search_can"),"monite_search_number1");
		    	                   }  
		    	                  },'-',{
		    	                	  text:'查找',
		    			              icon :  webPath + 'img/icon/search_icon.jpg',
		    			              tooltip: '搜索',
		    			              handler: function(){
		    			            	  searchCompany(Ext.getCmp("monite_search_can"),"monite_search_number1");
		    			              }
		    	                  }
		    			         ],
		    	                listeners : {
		    	                			'beforeload' : function(node) {
		    	                				this.loader.baseParams.companyId = node.id;}
		    	                 			}
		    	        		},
		    	        listeners:{
		    	        	//选择树结点设值之前的事件   
		    	        	'beforeselect': function(comboxtree,newNode,oldNode){},   
		    	        	//选择树结点设值之后，并当新值和旧值不相等时的事件
		    	        	'afterchange': function(comboxtree,newNode,oldNode){},
		    	        	'select' : function(combo,record,index) {
		    	        		console.log(Ext.getCmp("a_companyIdTop"));
		    	        		Ext.getCmp("a_companyIdTop").setValue(record.attributes.id);
		    	        		var a_resType = Ext.getCmp("a_resType").getValue().inputValue;
		    	        		if(a_resType == 1){
		    	        			Ext.getCmp("a_arrNeNo").setValue(record.attributes.text);
		    	        		}
		    	        	}
		    	        }
		    		},
		    		new Ext.form.TextArea( {
		    			height :60,
//		    			hidden:true,
//		    			hiddenLabel:true,
		    			fieldLabel :"描述",
		    			id :'a_remark',
		    			name :"templateDescribe",
		    			labelSeparator :":",
		    			regex: /^.{0,100}$/,
		    			regexText : '不能超过100个字'
		    		}),
		    		
					{
						html:"<iframe scrolling='false' frameborder='0' width='300px' height='100px' src='upload_common_util.jsp'></iframe>"
					}
				]
		});
		
		
		
		var modelPanel = new Ext.Panel({
			id : 'ne_model_panel_id',
			frame : true,
			anchor : '100%',
			border : false,
			border : 0,
			height : 'auto',// win_height_e-70,
			defaults : {
				layout : 'column'
			},
			items : [ {
				defaults : {
					layout : 'form',
					labelWidth : 70,
					labelAlign : 'left',
					border : false,
					anchor : '100%',
					border : 0,
				},
				items : [// 左右
				model_from_panel ]
			} ]

		});
		var model_ne_formPanel = new Ext.FormPanel({
			id : 'batch_import_ne_panel',
			// baseCls: 'my-panel-no-border',
			anchor : '100%',
			// layout : 'fit',
			fileUpload : true,
			border : false,
			trackResetOnLoad : true,
			items : [modelPanel ]
		});
		
		
		
		// 窗口
		modelWindow_ne = new Ext.Window(
				{
					title : '批量导入',
					modal : true,
					closeAction : 'close',
					autoScroll : true,
					autoHeight : true,
					// baseCls: 'my-panel-no-border',
					width : win_width_e,
					items : [ model_ne_formPanel ],
					autoShow : true,
					buttons : [
							{
								text:'关闭',
								handler:function(){
									modelWindow_ne.close();
									choiceTable_res_store.reload();
								}
							}
							]
				});

	},

	show : function() {
		modelWindow_ne.show();
	},
	close : function() {
		modelWindow_ne.close();
	},
	extAlert:function(title,msg){
		Ext.Msg.alert(title,msg);
	}
};


