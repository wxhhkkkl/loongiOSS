var win_width_e=400;
var win_height_e=330;

window.ncac_win = {
	_actionType:'',//add ,modify
	returnWindow_ne:null,
	init : function(recode,action_type,neNos) {
		this._actionType = action_type;
		
		var return_from_panel = new Ext.Panel({
			id:'return_from_panel_id',
			columnWidth:1,
            layout:'form',
            border:false,
            labelWidth:150,
            labelAlign:'left',
			bodyStyle : 'padding: 5px 5px 5px',
		    items:[
				{
					fieldLabel :'结算代理商id（隐藏）',
					xtype:'textfield',
					id :'accountCompanyId',
					hiddenName :'accountCompanyId',
					anchor : '100%',
					hidden:true,
					hideLabel:true
				},{	
					xtype : 'combotree',
					id : 'm_aCompanyName',
					fieldLabel : '结算代理商',
					hiddenName : 'accountCompanyName', 
					anchor:'100%',
					valueField :'m_company_id',
					blankText : '请选择目标组织',
					displayField :'m_company_name',
					selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
					allowBlank : true, 
					emptyText:"请选择",
					autoHeight:'true',
					tree : {
						xtype:'treepanel', 
						rootVisible : false, 
						autoScroll : true,
						id:"m_monite_search_can",
						firstLoad : true, 
						loadingText : '加载中...', 
						expanded:true,//没起作用
						loader : new Ext.tree.TreeLoader({
							url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
							root : new Ext.tree.AsyncTreeNode({ 
			        		    id : "root",  
			        		    text : "北京康加科技",
			        		    expanded:true//没起作用
							}), 
			        		tbar:[
			        			{  
				                	iconCls: 'icon-expand-all',  
				                 	tooltip: '展开',  
				                 	handler: function(){ 
				                 		Ext.getCmp('m_monite_search_can').expandAll();
				                 	},  
				                 	scope: this  
			                  	}, 
			                  	'-', 
			                  	{  
									iconCls: 'icon-collapse-all',  
									tooltip: '收缩',  
									handler: function(){ 
										Ext.getCmp('m_monite_search_can').collapseAll(); 
									},  
									scope: this  
			                  	},
			                  	new Ext.form.TextField({
			                  		anchor:'100%',
			                  		id : 'm_monite_search_number1',
			                  		allowBlank : true,
			                  		emptyText:'快速检索',
			                  		listeners : {
			                  			render:function(f){
			                  				this.filter = new QM.ux.TreeFilter(Ext.getCmp("m_monite_search_can"),{
			                  					clearAction : 'expand',
			                  					ignoreFolder: false
			                  				});
			                  			},
			                  			blur : function() {
			                  				Ext.getCmp('m_monite_search_number1').focus(true, true); //第一个textfield获得焦点
			                  			}
			                  		},
			                  	}),
			                  	'-',
			                  	{  
			                  		icon :  webPath + 'img/extjs/default/grid/refresh.gif',
			                  		tooltip: '刷新',  
			                  		handler : function() {  
			                  			Ext.getCmp("m_monite_search_number1").setValue('');
			                  			searchCompany(Ext.getCmp('m_monite_search_can'),'m_monite_search_number1');
			                  		} 	 
			                  	},
			                  	'-',
			                  	{
			                  		text:'查找',
			                  		icon :  webPath + 'img/icon/search_icon.jpg',
			                  		tooltip: '搜索',
			                  		handler: function(){
			                  			searchCompany(Ext.getCmp('m_monite_search_can'),'m_monite_search_number1');
			                  		}
			                  	}	
			                ],
		              listeners : {    
		            	  'beforeload' : function(node) { 
		            		  this.loader.baseParams.companyId = node.id;
		            	  } 
		              } 
					},
					listeners:{
			            select : function(combo,record,index) {
			          		Ext.getCmp("accountCompanyId").setValue(record.attributes.id);
			            }
					}
				},
	    			new Ext.form.Checkbox({ 
					id : "orgGlobalUsed", 
					hiddenName : "orgGlobalUsed", 
					inputValue: '1', 
					anchor:'100%',
					autoScroll : false, 
					boxLabel : "是否配置到代理商下的所有设备",
					listeners:{
						'check' : function(field) {
							var checked = field.getValue();
							if(checked == true){
							
							}else{
								
							}
							
						}
					}
				}),new Ext.form.TextArea( {
	    			fieldLabel :'设备',
	    			anchor : '100%',
	    			id :'neNos',
	    			hiddenName:'neNos',
	    			labelSeparator :":",
	    			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
	    		}),
				new Ext.form.ComboBox({
					id : 'm_accountPeriod',
					xtype : 'combo',
					hiddenName : 'accountPeriod',
					anchor : '100%',
					fieldLabel :'结算周期',
					editable : false,// 是否允许输入
					mode : 'local',
					value : '',
					store : new Ext.data.SimpleStore({
						fields : [ 'value', 'text' ],
						data : [[ '1', '自然年-每年1月1日产生当年结算单' ],[ '2', '自然月-每月1日产生当月结算单' ]]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
					listeners : {
							'select' : function (obj,  record,  index ){	

							} 
						} 
				}),{
					
				   	 fieldLabel : '结算金额',
				   	 xtype:'textfield',
				   	anchor:'100%',
				   	 id : 'accountPrice',
				   	hiddenName : 'accountPrice',
				   	 allowBlank : false,
				   	 listeners : {
				   		 blur : function(obj) {//校验
				   		 }
				   	 }
				},{
					 bodyStyle:'padding-top:10px;',
					   layout:'column',
					defaults : {
						columnWidth:.5,
		                border:false,
		                layout:'form',
//		                labelWidth:80,
		                autoHeight: true,
//		                labelAlign:'left',
//		                readOnly : true,
					 },
				    items:[
				           {
				                items:[
									 new Ext.form.DateField({
		                        	   fieldLabel : '有效期',
//										emptyText : '开始时间',
										id : "startDate",
										hiddenName:"startDate",
										format: 'Y-m-d',
										anchor : '100%',
										value: currentTime,
										allowBlank : false,
										listeners: {
											change: function() {
											}
										}
									 })
								]
							},{
								defaults : {
					                labelWidth:20
								 },
								
								items:[
									new Ext.form.DateField({
										fieldLabel : '至',
										labelStyle: 'width:0px;padding:0px 0px 0px 20px;',
//						    			emptyText : '结束时间',
						    			id : "endDate",
						    			hiddenName:'endDate',
						    			anchor : '100%',
						    			format: 'Y-m-d',
						    			listeners: {
						    				change: function() {
						    				}
						    			}
						    		})
								]
							}
						]
				}
		]});
		
		var returnPanel = new Ext.Panel({
			id : 'ne_return_panel_id',
			 frame : true,
			 anchor:'100%',
			 border:false,
			 border:0,
			 height:'auto',// win_height_e-70,
			 defaults : {
				 layout:'column'
			 },
			 items : [
					{
						defaults : {
			                layout:'form',
			                labelWidth:85,
			                labelAlign:'left',
			                border:false,
			                border:0,
						 },
                        items:[//左右
                               return_from_panel
                        ]
					}
			]

		});
		var return_ne_formPanel=new Ext.FormPanel({
            id:'return_ne_formPanel',
//            baseCls: 'my-panel-no-border',
            anchor:'100%',
//            layout : 'fit',
            border:false,
            trackResetOnLoad:true,
            items:[
                   returnPanel
            ]
        });
		
		
		
		var ajaxSubmit = function(){
            Ext.Ajax.request({
            	url :  platformPath + 'finance/account/neCardAccountConfig/saveOrUpdate',
                cors:true,
                method:'post',
                jsonData: return_ne_formPanel.getForm().getValues(),//Ext.encode(data)
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
                			returnWindow_ne.close();
							return_ne_formPanel.form.reset();
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
                	choiceStore_org.reload();
                },
                failure:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	var msg = "异常错误";
                	if(retJson && retJson.code==200){
                		msg = retJson.message;
                	}
                	Ext.Msg.alert('警告',msg);
                }
            });

		};
		
		
		//窗口
		returnWindow_ne = new Ext.Window({
			title : '结算配置',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			autoHeight:true,
//			 baseCls: 'my-panel-no-border',
			width : win_width_e,
			items:[return_ne_formPanel],
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'save_btn',
				handler : function() {
					// 表单验证通过
					if (!return_ne_formPanel.form.isValid() ) {
						return;
					}
					if(!return_ne_formPanel.form.isDirty()){
						Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
						return;
					}
					ajaxSubmit();
				}

			},{
				text : '关闭',
				handler : function() {
					return_ne_formPanel.form.reset();
					returnWindow_ne.close();
				}
			}]
		});
		Ext.getCmp("neNos").setValue(neNos);
		Ext.getCmp("accountCompanyId").setValue(orgid_org);
		Ext.getCmp("m_aCompanyName").setValue(orgname_org);
	},
	
	show : function() {
		returnWindow_ne.show();
	}
};
