var file_btn='';
window.banner_template_res_add_win = {
//	_actionType:'',//add ,modify
//	_recode:null,
	updWindow_command:null,
	init : function() {
//		this._recode = recode;
		//===========角色store 开始============
		//加载编号
		var teminal_store = new Ext.data.Store({ 
			fields : ['template_id', 'temlate_name'], 
			proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/banner_findBannerTemplateList.action'}),
			reader: new Ext.data.JsonReader({root:'data'},['template_id','template_name','enable_status'])
		});
		teminal_store.load();
		//重新加载设备
		var reLoadNe = function (companyId) {
			ne_store.load({
				baseParams : {'companyId':companyId}
			});
//			ne_store.baseParams={'companyId':companyId}
//			ne_store.baseParams.companyId=companyId;
//			ne_store.load({});
		};
		//**************所有设备数据***************
		var ne_store = new Ext.data.Store({ 
			fields : ['ne_id', 'ne_no'], 
			baseParams:{keyvalue:'validstatus'},
			proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findNeByCompanyId.action'}),
			reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
		});
		
		function putArrNoDu(arr,value){
			var s = arr.join()+",";
			if(s.indexOf(arr[i]+",")<0) {//不包含
				arr.push(value);
		    }
		};
		function endWith(str,endStr){
		      var d=str.length-endStr.length;
		      return (d>=0&&str.lastIndexOf(endStr)==d);
		 }
		var company_id_panel=new Ext.form.TextField({
//            	xtype:'textfield',
            	fieldLabel :'组织ID',
				id :'company_id',
				name :'company_id',
				allowBlank : false,
				hidden:true,
				hideLabel:true,
				anchor:'95%',
				maxLength : 50
//				value:car_company_id
		});
		
		var textfield_panel=new Ext.form.TextArea( {
			fieldLabel :'适用范围',
			height :70,
			id :'a_arrNeNo',
			labelSeparator :":",
			allowBlank : false,
			readOnly:true,
			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
		});
		
		var addForm_command=new Ext.FormPanel({
	        frame : true,
//	        baseCls : 'my-panel-no-border',  //去掉边框
	        fileUpload : true,  
	        border:false,
	        layout : 'form',
	        defaults : {
				 bodyStyle:'padding-top:5px;',
				    layout:'column',
				    	anchor:'95%'
			 },
	        items: [company_id_panel,{
		            layout:'column',
			          items:[
			                 {
			                columnWidth:.8,
			                layout: 'form',
			                items: [new Ext.form.ComboBox({
			    				triggerAction : "all",
			    				lazyInit :true,
			    				mode : 'remote',
								store : teminal_store,
			    				editable : false,
			    				labelWidth : 50,
			    				hiddenName : 'template_id',
								valueField :'template_id',
								displayField :'template_name',
			    				fieldLabel : '投放模板',
			    				anchor:'100%',
//			    				value:0,//默认值
			    				blankText : '必填项',
//			    				style:'background:#E6E6E6',
			    				listeners:{
									select : function(combo, record, index) {
										console.log(record.json.enable_status);
										if(record.json.enable_status==0){
											document.getElementById('template_enable_status').innerText="*该模板已停用";
										}else{
											document.getElementById('template_enable_status').innerText="";
										}
										console.log(document.getElementById('template_enable_status').innerText);
									}
								}
			    			})]
			            },
			            {
			               	columnWidth:.2,
			                labelWidth:53,
			                labelAlign:'left',
			                layout: 'form',
			                items: [
								new Ext.form.Label({
									id:'tip1',
									labelWidth:80,
									hideLabel:true,
								//	hidden:true,
									html:'<span id="template_enable_status" style="color: #FF0000;"></span>' //<span id="template_enable_status" style="color: #767676;">0</span><span id="add_insepect_count" style="color: #FF0000;"></span>,已用次数：<span id="inspected_count" style="color: #767676;">0</span>,剩余次数：<span id="re_inspected_count" style="color: #767676;">0</span>
								})
			                ]
			            }
			        ]
			        },
			        new Ext.form.RadioGroup({
						fieldLabel: '适用范围类型',
						id:'a_res_type',
						width: 'auto',
						items: [
							{
								name: 'res_type',
								inputValue: '1',
								id:'k1',
								width: 30,
								checked:true,
								boxLabel: '组织',
								handler:function(){
									if(this.checked){
										//重置选项为空
										Ext.getCmp("ne").setValue();
										Ext.getCmp("ne").setDisabled(true);

										Ext.getCmp("company").setValue();
										Ext.getCmp("company").setValue(car_company_name);
										company_id_panel.setValue(car_company_id);
										
										Ext.getCmp("a_neId").setValue();
										textfield_panel.setValue(car_company_name);
										textfield_panel.setReadOnly(true);
									}
								}
							}, 
							{
								name: 'res_type',
								inputValue: '2',
								width: 30,
								boxLabel: '设备',
								handler:function(){
									if(this.checked){
//										Ext.getCmp("company").setDisabled(true);	//点击设备,公司下拉可用
										//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
										Ext.getCmp("company").setValue(car_company_name);
										company_id_panel.setValue(car_company_name);
										//点击设备,设备下拉可用并将显示清空
										Ext.getCmp("ne").setValue();
										Ext.getCmp("ne").setDisabled(false);

										textfield_panel.setValue();	//清空展示框
										textfield_panel.setReadOnly(false);
										//重新加载设备
				                		ne_store.baseParams.companyId=car_company_name;
				    					ne_store.load({});
									}
								}
							},
						]
					}),
					textfield_panel,
					{
						xtype : 'combotree',
						id : 'company',
						fieldLabel : '选择组织',
						hiddenName : 'company_id', 
						valueField :'company_id',
						blankText : '请选择目标组织',
						displayField :'company_name',
						selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
//						allowBlank : false,
						emptyText:car_company_name,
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
				                	   searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
				        	       Ext.getCmp("monite_search_number1").setValue('');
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
			          	//选择树结点设值之前的事件   
			          	'beforeselect': function(comboxtree,newNode,oldNode){},   
			          	'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
			          		var frm = Ext.getCmp("addForm").getForm(); 
			          		frm.findField('car_company_id').setValue(newNode.id);
			          	},   
			          	//选择树结点设值之后，并当新值和旧值不相等时的事件
			          	'afterchange': function(comboxtree,newNode,oldNode){},
			          	//监听下拉框展开事件
			          	/*,'expand':function(){
							Ext.getCmp('monite_search_number1').focus(true, true);
						}  */
			          	select : function(combo,record,index) {
						  	var node_id = record.attributes.id;
							var a_res_type = Ext.getCmp("a_res_type").getValue().inputValue;
							if(a_res_type == 1){
								var str = company_id_panel.getValue();
								//如果选中的是之前有的要去除
								//如果选中的是之前没有的要增加
								if(str){//之前有值
									if(str.indexOf(node_id+",")>-1 ){//包含
								  		company_id_panel.setValue(str.replace(node_id+",",""));
//								  		return;
								  	}else if(str.indexOf(","+node_id)>-1){
								  		company_id_panel.setValue(str.replace(","+node_id,""));
								  	}else if(str==node_id){
								  		company_id_panel.setValue();
								  	}else {
								  		company_id_panel.setValue(str+","+node_id);
								  	}
								}else{//之前没值
									company_id_panel.setValue(node_id);
								}
								
							  	var node_value = record.attributes.text;
							  	var strValue = textfield_panel.getValue();
							  	if(strValue){//之前有值
									if(strValue.indexOf(node_value+",")>-1 ){//包含
										textfield_panel.setValue(strValue.replace(node_value+",",""));
								  	}else if(strValue.indexOf(","+node_value)>-1){
								  		textfield_panel.setValue(strValue.replace(","+node_value,""));
								  	}else if(strValue==node_value){
								  		textfield_panel.setValue();
								  	}else {
								  		textfield_panel.setValue(strValue+","+node_value);
								  	}
								}else{//之前没值
									textfield_panel.setValue(node_value);
								}
							}else{
								company_id_panel.setValue(node_id);
								//重新加载设备
								ne_store.baseParams.companyId=node_id;
								ne_store.load({});
							}
			          	}
			          }
					},
					{
						xtype: 'combo',
					    fieldLabel:'选择设备',
					    id:'ne',
					    name:'look',
					    store:ne_store,
					    valueField:'ne_id',
					    displayField:'ne_no',
					    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
					    mode:'local',
					    triggerAction:'all',
					    frame:true,
					    typeAhead: true,
//					    allowBlank : false,
//					    selectOnFocus:true,
					    allowBlank : true,
					    onSelect : function(record, index){
//					    	console.log(this);
					        if(this.fireEvent('beforeselect', this, record, index) !== false){
					        	
					            record.set('check',!record.get('check'));
					            var str=[];//页面显示的值
					            var strvalue=[];//传入后台的值
					            this.store.each(function(rc){
					                if(rc.get('check')){
					                    str.push(rc.get('ne_no'));
					                    strvalue.push(rc.get('ne_id'));
					                }
					            });
					            this.setValue(str.join());
					            this.value=strvalue.join();
					            this.fireEvent('select', this, record, index);
					            
					            if(strvalue.length!=0){
					            	textfield_panel.setReadOnly(true);
					            }else{
					            	textfield_panel.setReadOnly(false);
					            }
					            
					        	Ext.getCmp("a_neId").setValue(strvalue);	//讲选中的设备的ne_id动态的添加进a_neId框中，用以传往后台
					        	textfield_panel.setValue(str);		//讲选中的设备的ne_no动态的添加进a_arrNeNo框中，用以给用户前台展示
					        }
					    }
					},
					new Ext.form.TextField({	
						fieldLabel :'设备的id数组',
						id :'a_neId',
//						xtype:'textfield',
						name :'ne_Wid',
						hidden:true,
						hideLabel:true,
//						readOnly : true,
						allowBlank : true
					}),
					new Ext.form.RadioGroup({
			  			fieldLabel: '广告状态',
			  			id:'a_enable_status',
			  			width: 'auto',
			  			items: [
			  				{
			  					name: 'enable_status',
			  					inputValue: '1',
			  					id:'r_e1',
			  					width: 30,
			  					checked:true,
			  					boxLabel: '开启',
			  					handler:function(){
			  						if(this.checked){
			  					
			  						}
			  					}
			  				}, 
			  				{
			  					name: 'enable_status',
			  					inputValue: '0',
			  					width: 30,
			  					boxLabel: '关闭',
			  					handler:function(){
			  						if(this.checked){
			  						}
			  					}
			  				},
			  			]
			  		}),
					new Ext.form.TextArea( {
						height :60,
						fieldLabel :"备注",
						id :'a_remark',
						name :"remark",
						labelSeparator :":",
						regex: /^.{0,150}$/,
						regexText : '不能大于150个字符',
//						emptyText:'不能大于150个字符'
					})
					
			        
			        ]

	    });
		

		//弹窗
		 addWindow_command = new Ext.Window({
					id : 'addCommand_win',
					title : '模板配置',
					modal : true,
					closeAction : 'close',
					autoScroll : true,
					height : 396,
					width : 460,
					autoShow : true,
					buttons : [
							{
								text : '保存',
								id : 'reverse_save',
								handler : function() {

									if (addForm_command.form.isValid()) { // 表单验证
										addForm_command.form
												.submit({
													waitTitle : '提示',
													waitMsg : '正在提交数据，请稍候...',
													method : 'POST',
													url : webPath+ 'mgr/banner_addBannerTemplateRes.action',
													success : function(form,action) {
														var msg = action.result.msg;
														Ext.Msg.alert('提示',msg);
														addWindow_command.close();
														reloadData();
													},
													failure : function(form,action) {
														var flag = action.result.msg;
														addWindow_command.close();
														addForm_command.form.reset();
														Ext.Msg.alert('提示',flag);
													}
												});
									}
								}
							}, {
								text : '重置',
								handler : function() {
									addForm_command.form.reset();
								}
							}, {
								text : '取消',
								handler : function() {
									addForm_command.form.reset();
									addWindow_command.close();
								}
							} ]
		});
		addWindow_command.add(addForm_command);
	},
	
	show : function() {
		addWindow_command.show();
		
	}
};

