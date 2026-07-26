
		function hideField(field) {
			field.disable();// for validation
			field.hide();
			field.getEl().up('.x-form-item').setDisplayed(false); // hide label
		}
		
		function showField(field) {
			field.enable();
			field.show();
			field.getEl().up('.x-form-item').setDisplayed(true);// show label
		}

//----------------------------图片方法
			//显示图片- 获取行中图片路径
		function getBoxSrc(file_btn){
			if(file_btn==1){
				return "http://image.jiankangzhan.com/kangjia/1/20190613/d4439b5e-6728-4015-ae1b-2bdaee37ecf3.tmp";
			}
			return '';
		}


		//set图片url
		function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		
		//修改图片
		function setBoxValue2(file_btn, url) {
			var imageShow_box;
			if (file_btn == 1) {
				imageShow_box = addImageShow_box1;
			} else if (file_btn == 2) {
				imageShow_box = addImageShow_box2;
			} else if (file_btn == 3) {
				imageShow_box = imageShow_box3;
			} else {
				return;
			}
			var imageShow_box_dom = imageShow_box.getEl().dom;
			if (Ext.isIE) {// IE浏览器
				imageShow_box_dom.filters
						.item("DXImageTransform.Microsoft.AlphaImageLoader").src = url;
			} else {
				var file = Ext.get("add_image" + file_btn).dom.files[0];
				var imageShow_box_dom = imageShow_box.getEl().dom;
				imageShow_box_dom.src = window.URL.createObjectURL(file);
			}
		};
		// 加载图片
		function setBoxValue1(file_btn, url) {
			var imageShow_box;
			if (file_btn == 1) {
				imageShow_box = addImageShow_box1;
			} else if (file_btn == 2) {
				imageShow_box = addImageShow_box2;
			} else if (file_btn == 3) {
				imageShow_box = imageShow_box3;
			} else {
				return;
			}
			var imageShow_box_dom = imageShow_box.getEl().dom;
			if(url){
				if (Ext.isIE) {// IE浏览器
					imageShow_box_dom.filters.item("DXImageTransform.Microsoft.AlphaImageLoader").src = url;
				} else {
					imageShow_box_dom.src = url;// window.URL.createObjectURL(file);
				}
			}else{
				if (Ext.isIE) {// IE浏览器
					imageShow_box_dom.filters.item("DXImageTransform.Microsoft.AlphaImageLoader").src = getBoxSrc(file_btn);
				} else {
					imageShow_box_dom.src = getBoxSrc(file_btn);// window.URL.createObjectURL(file);
				}
			}
			
		};
			// 预览
			function fileUploadRender1(file_btn) {// 图片预览

				var uploadImage = Ext.get('add_image' + file_btn);
				uploadImage.on('change',
								function(e, t, eOpts) {
									// 上传图片类型,在前台的拦截
									var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/;
									// 得到选择的图片路径
									var path = uploadImage.getValue();
									if (path != null && !Ext.isEmpty(path)) {
										var url = "file://" + path;
										// 是否是规定的图片类型
										if (img_reg.test(url)) {
											setBoxValue2(file_btn, url);
										} else {
											Ext.Msg.alert('提示', '请选择图片类型的文件！');
										}
									}
								}, this);
			};
		var addImageShow_box1=new Ext.BoxComponent(  {
		  xtype: 'box', //或者xtype: 'component',
		  width: 100, //图片宽度
		  height: 74, //图片高度
//		  fieldLabel: "预览",
		  style : 'margin:0px 0px 0px 50px',
		  id:'addImageShow_box1',
		  autoEl: {
		  	type: 'image',   
		      tag: 'img',    //指定为img标签
		      id:'saas_logo_add',
		      src: getBoxSrc(1),
		      complete: 'off'
		  }
		});
		var addImageShow_box2=new Ext.BoxComponent(  {
		  xtype: 'box', //或者xtype: 'component',
		  width: '98%', //图片宽度
		  height: 78, //图片高度
//		  fieldLabel: "预览",
		  style : 'margin:0px 0px 0px 5px',
		  id:'addImageShow_box2',
		  autoEl: {
		  	type: 'image',   
		      tag: 'img',    //指定为img标签
		      id:'welcome_img_add',
		      src: getBoxSrc(2),
		      complete: 'off'
		  }
		});

		var fileContext = new Ext.form.TextArea( {
			height :60,
			fieldLabel :"文件内容",
			id :'a_file_context',
			hideMode:'offsets',
			style : 'margin:0px 0px 15px 0px',
			name :"file_context"
//			regex: /^.{0,100}$/,
//			regexText : '不能大于100个字符',
//			allowBlank : false,
//			emptyText:'不能大于150个字符'
		});
		
		
		
		var fileName = new Ext.form.TextField({
			fieldLabel :"文件名",
			id :'a_file_name',
			hideMode:'offsets',
			name :"file_name"
		});
		
		
		function comHide(comp,isShow,value){
			if(isShow){
//				comp.enable();
				showField(comp);
				
//				comp.hideLabel=false;
				if(value){
					comp.setValue(value);
				}else{
					comp.setValue();
				}
			}else{
//				comp.disable();
				hideField(comp);
//				comp.hideLabel=true;
				if(value){
					comp.setValue(value);
				}else{
					comp.setValue();
				}
			}
			addForm_command.doLayout();
		}

		function changeFileText(value){
			var statusCombo = Ext.getCmp("status_a");
			if(value==1){
				comHide(fileName,true,false);
				comHide(fileContext,true,false);
				comHide(statusCombo,false,false);
			}else if(value==2){
				comHide(fileName,false,false);
				comHide(fileContext,false,false);
				comHide(statusCombo,false,false);
			}else if(value==3){
				comHide(fileName,false,false);
				comHide(fileContext,false,false);
				comHide(statusCombo,true,'0');
			}
		}
		
		function setImgValue(data){
			
			setBoxValue1('1',data.saas_logo);
			setBoxValue1('2',data.welcome_img);
		}
		
		
		 // 提交按钮处理方法
		var btnsubmitclick = function() {
			// 表单验证通过
			if (addForm_command.form.isValid()) {
				// 提交form
				addForm_command.form.submit({
					waitTitle : '提示',
					waitMsg : '正在提交数据，请稍候...',
					method : 'POST',
					submitEmptyText:true,
					url : webPath + 'mgr/orgUser_updSaasTenant.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
							loadForm(car_company_id);
						});
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}
				});
			} else {
				Ext.Msg.alert('提示', "参数不可为空");
			}
		};
		// 重置按钮"点击时"处理方法
		var btnresetclick = function() {
			Ext.Msg.confirm('确认','刷新会丢失已修改而未保存的数据！',function(button) {
				if (button == 'yes') {
					loadForm(car_company_id);
				}
			});
			
		};
		
		// 变更机构
		var btnchangeclick = function() {
			var saas_id = Ext.getCmp("add_saas_id").getValue();
			var source_company_name = Ext.getCmp("add_company_name").getValue();
			var source_company_id=Ext.getCmp("add_company_id").getValue();
			if(saas_id){
				saas_change_win.init(source_company_name,source_company_id,saas_id);
				saas_change_win.show();
			}else{
				Ext.Msg.alert('警告', "机构");
			}
			
			
		};
		
		function loadForm(id,openAlert) {
			 addForm_command.getForm().getEl().dom.reset();//清空
			addForm_command.getForm().load({
				waitMsg: '正在加载数据',
		         waitTitle: '提示',
		         params:{'company_id':id},
		         url: webPath + 'mgr/orgUser_findSaaSByCompanyId.action',
		         method: 'POST',
		         success: function(form, action) {
		        	 
		        	 if(action.result.data==null ||  (JSON.stringify(action.result.data) == "{}")){
		        		 if(!openAlert){
		        			 Ext.Msg.alert('提示', '该机构未配置SaaS');
		        		 }
		        		 
//		        		 addForm_command.getForm().getEl().dom.reset();//清空
		        	 }
		        	 if(action.result.data!=null){
		        		 addForm_command.getForm().loadRecord(action.result.data);
		        		 setImgValue(action.result.data);
		        	 }
		        	 Ext.getCmp("add_company_id").setValue(id);
		        	 Ext.getCmp("add_company_name").setValue(car_company_name);
		         },
		         failure:function(form, action) {
		        	 console.log(action);
	        		 Ext.Msg.alert('警告', '加载异常');
	        		 Ext.getCmp("add_company_id").setValue(id);
		        	 Ext.getCmp("add_company_name").setValue(car_company_name);
		       },
		    });
			
		};

		
		// 提交按钮
		var btnsubmit = new Ext.Button({
			text : '保存',
			iconCls :'silk-application-edit',
			handler : btnsubmitclick
		});
		// 变更归属
		var btnchange = new Ext.Button({
			text : '变更机构',
			iconCls :'editicon',
			handler : btnchangeclick
		});
		// 重置按钮
		var btnreset = new Ext.Button({
			text : '刷新',
			iconCls :'reloadicon',
			listeners : {
				'click' : btnresetclick
			}
		});
		
		
		var btndel = new Ext.Button({
			text : '删除',
			id:'command_invalid',
			iconCls :'silk-delete',
			handler : function(item) {
				var saas_id = Ext.getCmp("add_saas_id").getValue();
				if(saas_id){
					Ext.Msg.confirm('确认','是否删除该配置，删除后不可恢复？',function(button) {
						if (button == 'yes') {
							Ext.Ajax.request({
								url : webPath + 'mgr/orgUser_deleteSaaSById.action',
								params : {'saas_id':saas_id},
								success : function(request,options) {
									loadForm(car_company_id,true);
									var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
									Ext.Msg.alert('提示',json.msg);
									
								}
							});
						}
					});
				}else{
					Ext.Msg.alert('警告', '请选择一条数据！');
				}
			}
		});
		// 表单_新增
		var addForm_command = new Ext.FormPanel({
			id : 'addForm',
// title:"SaaS配置",
			frame : true,
			collapsible: false,  
		    border : true,		// 表框
		    autoScroll: true,	// 自动滚动条
			formid : 'addCommandFormOrg',
// margins:'30,30,30,30',
// style : 'margin:20px 60px 20px 60px',
// style : 'text-align:center',
// bodyStyle:"text-align:center",
// style:"width:500px; margin:auto;",
			 bodyStyle: 'padding:10px;',
			width : 400,
			trackResetOnLoad:true,
		    fileUpload : true,  
			border:false,
			labelWidth:110,
			defaultType :'textfield',
			defaults : {
				anchor : '99%',
//				width : 400
			},
			buttonAlign :'center',
			buttons: [btnsubmit,btnchange, btnreset,btndel],
			items : [
				
				
				new Ext.Panel({
					layout:'column',
//					style : 'margin:0px 0px 10px 0px',
			        items:[{
			        	columnWidth:.5,
						layout: 'form',
						
						items: [
							new Ext.form.TextField({	
								fieldLabel :'机构ID',
								id :'add_company_id',
								name :'company_id',
								anchor : '50%',
//								allowBlank :false,
								style:'background:#E6E6E6',
								readOnly:true
							//	hidden:true,
							//	hideLabel:true,
							}),
							new Ext.form.TextField({
								id:'add_company_name',
//								text:'来源',
								name:'company_name',
								style:'background:#E6E6E6',
								readOnly:true,
								anchor : '100%',
								fieldLabel:'机构名称'
							}),  new Ext.form.TextField({	
								fieldLabel :'SaaSID',
								id :'add_saas_id',
								name :'saas_id',
								hidden:true,
								hideLabel:true,
							}),
							new Ext.form.TextField({
								fieldLabel :"租户名称",
								id :'a_saas_name',
								name :"saas_name",
								anchor : '100%',
								allowBlank : false
							}),new Ext.form.TextField({
								fieldLabel :"域名",
								id :'a_domain_name',
								anchor : '100%',
								emptyText:'dm.jiankangzhan.com',
								emptyClass :'',
								name :"domain_name",
							}),new Ext.form.TextField({
								fieldLabel :"ICP",
								id :'a_icp_no',
								anchor : '100%',
								name :"icp_no"
							}),new Ext.form.TextField({
								fieldLabel :"版号",
								anchor : '100%',
								id :'a_copyright',
								name :"copyright",
							}),new Ext.form.TextField({
								fieldLabel :"开放平台访问路径",
								id :'a_host_url',
								anchor : '100%',
								emptyText:'http://saas.jiankangzhan.com/',
								
								emptyClass :'',
								name :"host_url",
							})]
			        },{
			        	columnWidth:.5,
						layout: 'form',
						items: [{
	                        xtype: 'button',
//	                        allowBlank : false,
	                        text : '上传LOGO',
	                        style : 'margin:0px 0px 0px 60px',
	                        buttonAlign: 'center',//居中
	        				handler : function() {
	        					file_btn='1';
	        					Ext.get('add_image1').dom.click(); 
	        				}
	                    },{
						    xtype: 'textfield',
						    id: 'add_image1',
						    name: 'add_saas_logo',
						    inputType: 'file',
						    buttonOnly: true,
						    labelAlign:'right',
						    labelStyle: 'float:right;',
						    hideLabel: true,
						    hidden:true,
						    fieldLabel: '上传LOGO',    
						    listeners: {
						        'render': function(){fileUploadRender1('1');}
						    }
						},addImageShow_box1	]
			        }
			        
			        ]}),
				
				
				
				new Ext.Panel({
					layout:'column',
			        items:[{
			        	columnWidth:.5,
						layout: 'form',
						items: [new Ext.form.TextField({
							fieldLabel :"微信ID",
							anchor : '100%',
							id :'a_wx_app_id',
							name :"wx_app_id",
						})]
			        },{
		               	columnWidth:.5,
		                labelWidth:53,
		                layout: 'form',
		                items: [
							new Ext.form.TextField({
								fieldLabel :"微信密钥",
								id :'a_wx_app_secret',
								anchor : '100%',
								name :"wx_app_secret",
							})
		                ]
		            }
			        ]
				}),new Ext.Panel({
					layout:'column',
					style : 'margin:10px 0px 0px 0px',
			        items:[{
		               	columnWidth:.7,
//		                labelWidth:33,
//		                labelAlign:'left',
		                layout: 'form',
		                items: [
							new Ext.form.TextArea( {
								height :105,
								fieldLabel :"关注欢迎语",
								id :'a_welcome_msg',
								anchor : '100%',
								name :"welcome_msg",
								labelSeparator :":"//
							}),
		                ]
		            },{
		               	columnWidth:.3,
//		                labelWidth:33,
		               
		                labelAlign:'right',
		                
		                layout: 'form',
		                items: [{
							    xtype: 'button',
//							    allowBlank : false,
							    text : '关注欢迎图片',
	//						    buttonAlign: 'center',//居中
							    
							    style : 'margin:0px 0px 0px 60px',
								handler : function() {
									file_btn='1';
									Ext.get('add_image2').dom.click(); 
								}
							},
							
							{
							    xtype: 'textfield',
							    id: 'add_image2',
							    name: 'add_welcome_img',
							    inputType: 'file',
							    buttonOnly: true,
							    hideLabel: true,
							    hidden:true,
							    
							    fieldLabel: '关注欢迎图片',    
							    listeners: {
							        'render': function(){fileUploadRender1('2');}
							    }
							},addImageShow_box2
		                ]
		            }
			        ]
				})
				
				
				,{	
					fieldLabel :'默认logo图片',
					id :'a_saas_logo',
					name :'saas_logo',
					hidden:true,
					hideLabel:true,
				},
				new Ext.Panel({
					layout:'column',
//					style : 'margin:10px 0px 0px 0px',
			        items:[{
		               	columnWidth:.2,
		                layout: 'form',
		                items: [new Ext.form.RadioGroup({
							fieldLabel: '定时获取Token',
							id:'a_enable_status',
							width: 'auto',
							name:'enable_status',
							items: [
								{
									name: 'enable_status',
									inputValue: '1',
									id:'k1',
									width: 30,
									checked:true,
									boxLabel: '开启',
									handler:function(){
										if(this.checked){
											showField(Ext.getCmp('a_access_token'));
											addForm_command.doLayout();
				  						}
									}
								}, 
								{
									name: 'enable_status',
									inputValue: '2',
									width: 30,
									boxLabel: '关闭',
									handler:function(){
										if(this.checked){
											hideField(Ext.getCmp('a_access_token'));
											addForm_command.doLayout();
				  						}
									}
								},
							]
						})]
			        }]
				}),
				new Ext.form.TextArea( {
					height :35,
					id :'a_access_token',
					name :"access_token",
//					hideLabel:true,
					fieldLabel:'Token值',
//					hideMode:'visibility',
					style:'background:#E6E6E6',
					readOnly:true
//					hidden:true,
//					emptyText:'不能大于150个字符'
				}),
				
				new Ext.Panel({
					layout:'column',
//					style : 'margin:10px 0px 0px 0px',
					style : 'margin:10px 0px 0px 0px',
					labelStyle :'margin:10px 0px 0px 0px',
			        items:[{
		               	columnWidth:.6,
		                layout: 'form',
		                items: [
							new Ext.form.RadioGroup({
								fieldLabel: 'SaaS类型',
								id:'a_saas_type',
								name:'saas_type',
								anchor : '70%',
								items: [
									{
										name: 'saas_type',
										inputValue: '1',
										id:'k2',
										width: 30,
										boxLabel: '普通',
										handler:function(){
											if(this.checked){
												changeFileText(1);
					  						}
										}
									}, 
									{
										name: 'saas_type',
										inputValue: '2',
										width: 30,
										boxLabel: '接口定制',
										handler:function(){
											if(this.checked){
												changeFileText(2);
					  						}
										}
									},{
										name: 'saas_type',
										inputValue: '3',
										width: 30,
										checked:true,
										boxLabel: '开放平台',
										handler:function(){
											if(this.checked){
												changeFileText(3);
												
					  						}
										}
									}
								]
							}),new Ext.form.RadioGroup({
								fieldLabel: '开放平台是否生效',
								id:'status_a',
								width: 'auto',
								anchor : '40%',
								name:'status',
								items: [
									{
										name: 'status',
										inputValue: '1',
										width: 30,
										boxLabel: '已确认'
									}, 
									{
										name: 'status',
										inputValue: '0',
										width: 30,
										checked:true,
										boxLabel: '未确认'
									},
								]
							})
//							,new Ext.form.ComboBox({
//								triggerAction : "all",
//								lazyInit : true,
//								store : new Ext.data.SimpleStore({
//									fields : [ 'id', 'name' ],
//									data :[['0', '未确认'],  
//							               ['1', '已确认'] 
//							        ]
//								}),
//								editable : false,
//								labelWidth : 80,
//								hiddenName : 'status',
//								id : 'status_a',
//			//					hidden:true,
//								hideMode:'offsets',
//								fieldLabel : '开放平台是否生效',
////								anchor : '30%',
//								displayField : "name",
//								valueField : "id",
//								mode : "local",
//								value:'0'
//			//					emptyText : "请选择"
//							}),
		                ]
		            }
			        ]
				}),
				fileName,fileContext
				,
				new Ext.form.TextField({
					fieldLabel :"关注二维码URL",
					style : 'margin:10px 0px 0px 0px',
					labelStyle :'margin:10px 0px 0px 0px',
					id :'a_wx_qr_url',
					name :"wx_qr_url",
				}),
				new Ext.form.TextField( {
//					height :60,
					fieldLabel :"状态接口回调URL",
					id :'a_if_status_url',
					name :"if_status_url",
					labelSeparator :":"//,
//					regex: /^.{0,150}$/,
//					regexText : '不能大于150个字符',
//					emptyText:'不能大于150个字符'
				}),
				new Ext.form.TextField( {
//					height :60,
					fieldLabel :"二维码接口回调URL",
					id :'a_if_qr_url',
					name :"if_qr_url",
					labelSeparator :":"//,
//					regex: /^.{0,150}$/,
//					regexText : '不能大于150个字符',
//					emptyText:'不能大于150个字符'
				}),
				new Ext.form.TextField( {
//					height :60,
					fieldLabel :"报告接口回调URL",
					id :'a_if_report_url',
					name :"if_report_url",
					labelSeparator :":"
						
				}),
				
				new Ext.form.TextField( {
//					height :60,
					style : 'margin:10px 0px 0px 0px',
					labelStyle :'margin:10px 0px 0px 0px',
					fieldLabel :"报告接口推送RUL",
					id :'a_if_report_send_url',
					name :"if_report_send_url",
					labelSeparator :":"//,
				}),
				new Ext.form.TextField( {
//					height :60,
					fieldLabel :"推送模板ID",
					id :'a_wx_msg_temp_id',
					name :"wx_msg_temp_id",
					labelSeparator :":"//,
				}),
				new Ext.Panel({
					
					layout:'column',
			        items:[{
			        	columnWidth:.7,
						layout: 'form',
						items: [new Ext.form.TextField({
							fieldLabel :"用户信息推送URL",
							anchor : '100%',
							id :'a_if_user_add_url',
							name :"if_user_add_url",
						})]
			        },{
		               	columnWidth:.3,
		                labelWidth:80,
		                layout: 'form',
		                items: [
							new Ext.form.ComboBox({
								triggerAction : "all",
	    						lazyInit :true,
	    						store : new Ext.data.SimpleStore({//1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送
	    							fields : [ 'id', 'name' ],
	    							data : [['5','智慧药师'],['1','普通'],['2','需要秘钥'],['3','报告数据']]
	    						}),
	    						editable : false,
	    						labelWidth : 80,
	    						hiddenName : 'if_report_type',
	    						fieldLabel : '报告推送类型',
	    						anchor:'100%',
//	    						allowBlank : false,
	    						displayField : "name",
	    						valueField : "id",
	    						mode : "local",
	    						value:1,//默认值
	    						emptyText : "请选择",
	    						listeners:{
	    						     'select': function(combo ,record ,index  ) {
	    						    	 if(record.data.id=='5'){
//	    						    		 Ext.getCmp("a_if_user_add_url").allowBlank=false;
//	    						    		 Ext.getCmp("a_wx_msg_temp_id").allowBlank=false;
	    						    		 
	    						    	 }else{
//	    						    		 Ext.getCmp("a_if_user_add_url").allowBlank=true;
//	    						    		 Ext.getCmp("a_wx_msg_temp_id").allowBlank=true;
	    						    	 }
	    						     }
	    						}
				    		})
		                ]
		            }
			        ]
				}),
				
				new Ext.Panel({
					
					layout:'column',
			        items:[{
			        	columnWidth:.7,
						layout: 'form',
						items: [new Ext.form.TextField({
							fieldLabel :"订单推送URL",
							anchor : '100%',
							id :'a_if_send_order_url',
							name :"if_send_order_url",
						})]
			        },{
		               	columnWidth:.3,
		                labelWidth:80,
		                layout: 'form',
		                items: [
							new Ext.form.ComboBox({
								triggerAction : "all",
	    						lazyInit :true,
	    						store : new Ext.data.SimpleStore({//1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送
	    							fields : [ 'id', 'name' ],
	    							data : [['1','mqtt'],['2','http']]
	    						}),
	    						editable : false,
	    						labelWidth : 80,
	    						hiddenName : 'if_send_order_type',
	    						fieldLabel : '订单推送类型',
	    						anchor:'100%',
//	    						allowBlank : false,
	    						displayField : "name",
	    						valueField : "id",
	    						mode : "local",
	    						emptyText : "请选择",
	    						listeners:{
	    						     
	    						}
				    		})
		                ]
		            }
			        ]
				}),
				new Ext.Panel({
					style : 'margin:10px 0px 0px 0px',
					labelStyle :'margin:10px 0px 0px 0px',
					layout:'column',
			        items:[{
			        	columnWidth:.7,
						layout: 'form',
						items: [new Ext.form.TextField({
							fieldLabel :"支付URL",
							anchor : '100%',
							id :'a_if_pay_url',
							name :"if_pay_url",
						})]
			        },{
		               	columnWidth:.3,
		                labelWidth:80,
		                layout: 'form',
		                items: [
							new Ext.form.ComboBox({
								triggerAction : "all",
	    						lazyInit :true,
	    						store : new Ext.data.SimpleStore({//1:普通  2:需要秘钥 3:报告数据推送 4：权品两接口推送 5：权品一接口推送
	    							fields : [ 'id', 'name' ],
	    							data : [['1','康加'],['2','第三方']]
	    						}),
	    						editable : false,
	    						labelWidth : 80,
	    						hiddenName : 'if_pay_type',
	    						fieldLabel : '支付类型',
	    						anchor:'100%',
//	    						allowBlank : false,
	    						displayField : "name",
	    						valueField : "id",
	    						mode : "local",
	    						value:1,//默认值
	    						emptyText : "请选择",
	    						listeners:{
	    						     
	    						}
				    		})
		                ]
		            }
			        ]
				}),
				{
					fieldLabel :"支付h5页面",
					id :'a_if_pay_web_url',
					name :"if_pay_web_url",
				},
				new Ext.form.TextField({
					style : 'margin:10px 0px 0px 0px',
					labelStyle :'margin:10px 0px 0px 0px',
					fieldLabel :"解锁页面URL",
					id :'a_if_unlock_url',
					name :"if_unlock_url",
				}),
				new Ext.Panel({
					layout:'column',
			        items:[{
		               	columnWidth:.2,
		                layout: 'form',
		                items: [new Ext.form.RadioGroup({
							fieldLabel: '是否支持邀约',
							id:'a_is_support_invite',
//							width: 'auto',
							name:'is_support_invite',
							items: [
								{
									name: 'is_support_invite',
									inputValue: '0',
//									id:'i1',
									width: 30,
									checked:true,
									boxLabel: '否',
									handler:function(){
									}
								}, 
								{
									name: 'is_support_invite',
									inputValue: '1',
									width: 30,
									boxLabel: '是',
									handler:function(){
									}
								},
							]
						})]
			        }]
				}),
				{
					fieldLabel :"公众号权限",
					id :'a_func_info',
					name :"func_info",
				},
				{
					fieldLabel :"用户电话",
					style : 'margin:10px 0px 0px 0px',
					labelStyle :'margin:10px 0px 0px 0px',
					id :'a_saas_tel',
					name :"saas_tel",
				},
				new Ext.form.TextArea( {
					height :60,
					fieldLabel :"用户须知",
					id :'a_user_notice',
					name :"user_notice",
					labelSeparator :":"
				}),
				new Ext.form.TextArea( {
					height :60,
					fieldLabel :"用户帮助",
					id :'a_user_help',
					name :"user_help",
					style : 'margin:0px 0px 15px 0px',
					labelSeparator :":"//,
				}),
				
				
				new Ext.form.TextField( {
					fieldLabel :"备注",
					id :'a_remark',
					name :"remark",
					labelSeparator :":"//,
//					regex: /^.{0,150}$/,
//					regexText : '不能大于150个字符',
//					emptyText:'不能大于150个字符'
				}),
			],
			listeners : {
				'afterrender' : function(com) {
//					changeFileText(3);
//					right_sheet.doLayout();
				},
			}
		});



