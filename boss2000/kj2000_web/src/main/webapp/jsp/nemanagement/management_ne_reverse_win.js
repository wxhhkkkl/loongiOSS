var win_width=600;
var win_height=500;
window.management_reverse_win = {
	returnWindow_ne:null,
	init : function(ne_no_batch,ne_id_batch,company_name_batch,company_id_batch) {
		function getHidenOrder(){
			return !(_globleIsKJUser && _globleIsKJUser == 'true');
		}
		//================流转界面开始================
		var reverse_form__teminal = new Ext.FormPanel(
				{
					id : 'reverse-form-teminal',
					formid : 'reverseformteminal',
					labelWidth : 100, // label settings here cascade unless overridden
					method : 'POST',
					labelAlign : 'left',
					frame : true,
					 border:false,
					 
					 baseCls: 'my-panel-no-border',
					allowBlank : false,
					bodyStyle : 'padding: 10px 15px 0',
//					width : 'auto',
//					height:'auto',
					height : winwidth-100,//'auto',
					defaults : {
//						anchor : '50',
						width : winwidth-150
					},
					 autowidth: 'true',
					 autoHeight:'true',
					buttonAlign : 'left',
					defaultType : 'textfield',
					items : [  {
			        	 id : 'reverse_source_company_id',
			        	 name : 'company_id',
			        	 hidden : true
			         },
			         {
			        	 fieldLabel : '源组织',
			        	 id : 'reverse_company_name',
			        	 name : 'company_name',
			        	 readOnly : true,
					     style:'background:#E6E6E6',
			        	 allowBlank : true,
			        	 blankText : '设备所属组织',
			        	 listeners : {
			        		 blur : function(obj) {//校验
			        		 }
			        	 }
			         },
			         {
						fieldLabel : 'SN码',
						id : 'reverse_ne_no',
						name : 'ne_no_batch',
						readOnly : true,
					    style:'background:#E6E6E6',
						allowBlank : false,
						blankText : 'SN码不许为空'
					},{
						id : 'reverse_ne_id',
						name : 'ne_id_batch',
						hidden : true
					},{
						fieldLabel : '关联确认单号',
						id : 'ack_order_no',
						name : 'ack_order_no',
						hidden:getHidenOrder(),
						hideLabel:getHidenOrder(),
						allowBlank :true
					},
					{
						fieldLabel : '分销备注',
						id : 'reverse_reason',
						name : 'reason',
						allowBlank :true,
					},{

						id : 'reverse_oper_type',
						name : 'oper_type',
						hidden : true
					},
					{	
						xtype : 'combotree',
		                id : 'reverse_target_company_id',
		                fieldLabel : '目标组织',
		                hiddenName : 'target_company_id', 
						valueField :'company_id',
						//value : tml_company_id,
						blankText : '请选择目标组织',
						displayField :'company_name',
		                selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
		                allowBlank : false, 
//		                height : 300, 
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
//			                    	   anchor : '160',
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
				                		 var frm = Ext.getCmp("reverse-form-teminal").getForm(); 
						                 frm.findField('target_company_id').setValue(newNode.id); 
				                },   
				                'afterchange': function(comboxtree,newNode,oldNode){//选择树结点设值之后，并当新值和旧值不相等时的事件 
				                }
				                /*,'expand':function(){
									Ext.getCmp('monite_search_number1').focus(true, true);
								}  *///监听下拉框展开事件
		                }     				
						
				}
				  
				]

		});

		var reserver_tell = new Ext.Panel({
//			title : '分销说明',
//			labelWidth : 100, // label settings here cascade unless overridden
//			labelAlign : 'left',
			border:false,
			height : winwidth-100,//'auto',
			defaults : {
//				anchor : '50',
				width : winwidth-150
			},
			frame : true,
			 baseCls: 'my-panel-no-border',
			autowidth: 'true',
			autoHeight:'true',
//			buttonAlign : 'left',
			 style:'font-size:13px',    
			bodyStyle: 'padding: 20px 15px 0;',//background:#E6E6E6
			html:'<h2><b><font color="red">说明:</font></b></h2>'+
			'<span><font color="red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;1、分销前需结清财务事项。</font></span></br>'+
			'<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;2、本操作支持将本级和本级向下任意级别客户的设备分销转到本级以下的任意客户。</span></br>'+
			'<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;3、选择分销后，客户"A"名下的设备"X"归属变更到新客户"B"名下，设备"X"的历史报告和历史收入还将保留在原客户“A”名下。</span></br>'+
			'<span><font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;4、设备"X"在新客户"B"名下需要重新激活设备才可投入使用，设备"X"新产生的报告和收入会记录在新客户"B"名下，和原客户"A"无关。</span></br>'+
			'</br>'+
			'<span><font>注：分销操作无法将设备转移到您自己的名下。分销后套餐不会改变,但需重新激活才可再次投入使用</span>'
		});
		//窗口
		returnWindow_ne = new Ext.Window({
			title : '分销操作',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : winwidth-150,//'auto',
			width : winwidth,
			autoShow : true,
			border:false,
			items:[reverse_form__teminal,reserver_tell],
			buttons : [ {
				text : '保存',
				id : 'reverse_save',
				handler : function() {
					// 表单验证通过
					if (reverse_form__teminal.form.isValid()) {
						// 提交form
						var target_id= Ext.getCmp('monite_search_can').selModel.selNode.attributes.id;
						var source_id = Ext.getCmp('reverse_source_company_id').getValue();
						if(source_id>10 && target_id < 10){
							Ext.Msg.alert('提示',"不允许分销向此节点");
						}else
		                 if(target_id!=root_id&&target_id!=source_id){
		                	 reverse_form__teminal.form.submit( {
		                		 waitTitle :'提示',
		                		 waitMsg :'正在提交数据，请稍候...',
		                		 method :'POST',
		                		 url : webPath+'mgr/device_reverseNeToCmp.action',
		                		 success : function(form, action) {
		                			 var flag = action.result.msg;
		                			 Ext.Msg.alert('提示', flag, function() {
		                				 //	Ext.getCmp('ptb').doRefresh();
		                				 returnWindow_ne.close();
		                				 choiceStore_car.reload();
		                			 });
		                		 },
		                		 failure : function(form, action) {
//		                			 var flag = action.result.msg;
		                			 console.log(form);
		                			 Ext.Msg.alert('提示', '分销失败');
		                		 }
		                	 });
		                 }else{
		                	 Ext.Msg.alert('提示',"不允许分销向自身组织");
		                 }
					}
				}

			}, {
				text : '取消',
				handler : function() {
					reverse_form__teminal.form.reset();
					returnWindow_ne.close();
				}
			} ]
		});

		Ext.getCmp('reverse_source_company_id').setValue(company_id_batch);
		Ext.getCmp('reverse_company_name').setValue(company_name_batch);
		Ext.getCmp('reverse_ne_no').setValue(ne_no_batch);
		Ext.getCmp('reverse_ne_id').setValue(ne_id_batch);
		Ext.getCmp('reverse_oper_type').setValue(2);
		Ext.getCmp('reverse_target_company_id').clearValue();
		
	},
	
	show : function() {
		returnWindow_ne.show();
	}
};

