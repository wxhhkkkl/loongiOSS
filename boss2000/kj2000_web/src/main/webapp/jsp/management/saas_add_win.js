window.addSaas_win = {
	addWindow_command:null,
	init : function() {

		//----------------------------图片方法
			//显示图片- 获取行中图片路径
			function getBoxSrc(file_btn){
				var selArray = selectModelForChoice_stat.getSelections();
			if (selArray.length == 1) {
				var record=selectModelForChoice_stat.getSelections()[0];
				if(record && record.data){
					if(file_btn==1){
						var url1 = record.data.saas_logo;
						if(url1){
							return url1;
						}
					}else if(file_btn==2){
						var url2 = record.data.welcome_img;
						if(url2){
							return url2;
						}
					}else if(file_btn==3){
						var url3 = record.data.saas_logo;
						if(url3){
							return url3;
						}
					}
				}
			
			} 
			if(file_btn==1){
					return "http://image.jiankangzhan.com/kangjia/1/20190613/d4439b5e-6728-4015-ae1b-2bdaee37ecf3.tmp";
			}
			return '';
		}


			//set图片url
			function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		function setBoxValue2(file_btn,url){
			 var uploadImage = Ext.get('add_image'+file_btn);
			 
			 var imageShow_box;
			 if(file_btn==1){
				 imageShow_box = addImageShow_box1;
			 }else  if(file_btn==2){
				 imageShow_box = addImageShow_box2;
			 }else if(file_btn==3){
				 imageShow_box = imageShow_box3;
			 }else{
				 return;
			 }
		   if (Ext.isIE) {//IE浏览器
		  	 var imageShow_box_dom = imageShow_box.getEl().dom;
		      imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
		      imageShow_box_dom.filters.item("DXImageTransform.Microsoft.AlphaImageLoader").src = url; 
		  }
		   else if(isIE11()){
		  	 var file = uploadImage.dom.files[0];
		       	var imageShow_box_dom = imageShow_box.getEl().dom;
//		  	 imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
		         imageShow_box_dom.src = window.URL.createObjectURL(file);
		  } 
		   else {
		      var file = uploadImage.dom.files[0];
		      var imageShow_box_dom = imageShow_box.getEl().dom;
		      imageShow_box_dom.src = window.URL.createObjectURL(file);
		  }
		};
			//预览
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
											// var imgField =
											// Ext.getCmp("add_image"+file_btn);
											// if(imgField){
											// imgField.setValue(url);
											// }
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
		    //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
		     // src: Ext.BLANK_IMAGE_URL,
		      src: getBoxSrc(1),
		      complete: 'off'
		  }
		});
		var addImageShow_box2=new Ext.BoxComponent(  {
		  xtype: 'box', //或者xtype: 'component',
		  width: '98%', //图片宽度
		  height: 80, //图片高度
//		  fieldLabel: "预览",
		  style : 'margin:0px 0px 0px 5px',
		  id:'addImageShow_box2',
		  autoEl: {
		  	type: 'image',   
		      tag: 'img',    //指定为img标签
		      id:'welcome_img_add',
		    //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
		     // src: Ext.BLANK_IMAGE_URL,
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
		
		
		var statusCombo=new Ext.form.ComboBox({
			triggerAction : "all",
			lazyInit : true,
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data :[['0', '未开通'],  
		               ['1', '已开通'] 
		        ]
			}),
			editable : false,
			labelWidth : 80,
			hiddenName : 'status',
			id : 'status_a',
//			hidden:true,
			hideMode:'offsets',
			fieldLabel : '开放平台服务状态',
			anchor : '30%',
			displayField : "name",
			valueField : "id",
			mode : "local",
			value:'0'
//			emptyText : "请选择"
		});
		function comHide(comp,isShow,value){
			if(isShow){
				comp.enable();
//				comp.hideLabel=false;
				if(value){
					comp.setValue(value);
				}else{
					comp.setValue();
				}
			}else{
				comp.disable();
//				comp.hideLabel=true;
				if(value){
					comp.setValue(value);
				}else{
					comp.setValue();
				}
			}
			
		}

		function changeFileText(value){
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
		
		var columnCom = {
	            layout:'column',
		          items:[
		                 {
		                columnWidth:.5,
		                layout: 'form',
		                items: []
		            },
		            {
		               	columnWidth:.5,
		                labelWidth:53,
		                labelAlign:'left',
		                layout: 'form',
		                items: [
							
		                ]
		            }
		        ]
		};


		//表单_新增
		var addForm_command = new Ext.FormPanel({
			id : 'addForm',
			frame : true,
			formid : 'addCommandFormOrg',
			trackResetOnLoad:true,
		    fileUpload : true,  
			border:false,
			labelWidth:110,
			defaultType :'textfield',
			defaults : {
				anchor : '99%',
//				width : 400
			},
			items : [
				
			     
				{	
					fieldLabel :'左侧树点击的公司的id',
					id :'add_company_id',
					name :'left_company_id',
					allowBlank :false,
					hidden:true,
					hideLabel:true,
				},new Ext.Panel({
					layout:'column',
			        items:[{
			        	columnWidth:.5,
						layout: 'form',
						
						items: [
							new Ext.form.TextField({
								fieldLabel :"租户名称",
								id :'a_saas_name',
								name :"saas_name",
								anchor : '100%',
								allowBlank : false,
							}),new Ext.form.TextField({
								fieldLabel :"域名",
								id :'a_domain_name',
								anchor : '100%',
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
							})]
			        },{
			        	columnWidth:.4,
						layout: 'form',
						items: [{
	                        xtype: 'button',
	                        allowBlank : false,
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
				
				
				{
					fieldLabel :"开放平台访问路径",
					id :'a_host_url',
					anchor : '60%',
					name :"host_url",
				},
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
		               
		                labelAlign:'left',
		                
		                layout: 'form',
		                items: [{
							    xtype: 'button',
							    allowBlank : false,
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
				new Ext.form.TextArea( {
					height :60,
					id :'a_access_token',
					name :"access_token",
					labelSeparator :":",
					hidden:true,
//					emptyText:'不能大于150个字符'
				}),
				new Ext.form.RadioGroup({
					fieldLabel: '状态',
					id:'a_saas_type',
					labelWidth : 180,
//					width: 'auto',
					items: [
						{
							name: 'saas_type',
							inputValue: '1',
							id:'k2',
							width: 30,
							
							boxLabel: '普通SAAS',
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
							boxLabel: '接口定制saas',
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
				}),
				statusCombo,
				fileName,fileContext
				,
				 {
					fieldLabel :"关注二维码URL",
					
					id :'a_wx_qr_url',
					name :"wx_qr_url",
				},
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
					style : 'margin:0px 0px 15px 0px',
					labelSeparator :":"
						
				}),
				
				new Ext.form.TextField( {
//					height :60,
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
	    						allowBlank : false,
	    						displayField : "name",
	    						valueField : "id",
	    						mode : "local",
	    						value:1,//默认值
	    						emptyText : "请选择",
	    						listeners:{
	    						     'select': function(combo ,record ,index  ) {
	    						    	 if(record.data.id=='5'){
	    						    		 Ext.getCmp("a_if_user_add_url").allowBlank=false;
	    						    		 Ext.getCmp("a_wx_msg_temp_id").allowBlank=false;
	    						    		 
	    						    	 }else{
	    						    		 Ext.getCmp("a_if_user_add_url").allowBlank=true;
	    						    		 Ext.getCmp("a_wx_msg_temp_id").allowBlank=true;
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
	    						allowBlank : false,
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
	    						allowBlank : false,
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
				{
					fieldLabel :"解锁页面URL",
					id :'a_if_unlock_url',
					name :"if_unlock_url",
				},
				new Ext.form.RadioGroup({
					fieldLabel: '是否支持邀约',
					id:'a_is_support_invite',
					width: 'auto',
					items: [
						{
							name: 'is_support_invite',
							inputValue: '0',
//							id:'i1',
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
				}),
				{
					fieldLabel :"用户电话",
					style : 'margin:10px 0px 0px 0px',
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
				new Ext.form.RadioGroup({
					fieldLabel: '状态',
					id:'a_enable_status',
					width: 'auto',
					items: [
						{
							name: 'enable_status',
							inputValue: '1',
							id:'k1',
							width: 30,
							checked:true,
							boxLabel: '可用',
							handler:function(){
							}
						}, 
						{
							name: 'enable_status',
							inputValue: '2',
							width: 30,
							boxLabel: '禁止',
							handler:function(){
							}
						},
					]
				}),
				new Ext.form.TextArea( {
					height :60,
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
					changeFileText(3);
//					right_sheet.doLayout();
				},
			}
		});
		//弹窗_新增
		addWindow_command = new Ext.Window({
			id : 'addCommand_win',
			title : 'SaaS配置',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 550,
			width : 600,
			autoShow : true,
			buttons : [ 
				{
					text : '保存',
					id : 'reverse_save',
					handler : function() {
						
						if (addForm_command.form.isValid()) {	//表单验证
							this.disable ();
							addForm_command.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								url : webPath + 'mgr/orgUser_addSaasTenant.action',
								success : function(form, action) {
									var msg  = action.result.msg;
									Ext.Msg.alert('提示',msg);
									addWindow_command.close();
									reloadData();
								},
								failure : function(form, action) {
									var result = action.result;
//									addWindow_command.form.reset();
									if(result){
										var flag = result.msg;
										Ext.Msg.alert('提示', flag);
										addWindow_command.close();
										reloadData();
									}
//									addWindow_command.hide();
								
								}
							});
							
						}
					}
				},
				{
					text : '重置',
					handler : function() {
						addForm_command.form.reset();
					}
				},
				{
					text : '取消',
					handler : function() {
						addForm_command.form.reset();
						addWindow_command.close();
						var save_win_btn=Ext.getCmp("reverse_save");
						if(save_win_btn && save_win_btn.disabled ){
							save_win_btn.enable();
						}
					}
				}
			]
		});
		addWindow_command.add();
		Ext.getCmp("add_company_id").setValue(car_company_id);
		Ext.getCmp("a_domain_name").setValue("dm.jiankangzhan.com");
		Ext.getCmp("a_host_url").setValue("http://saas.jiankangzhan.com/");
		Ext.getCmp("a_saas_logo").setValue("http://image.jiankangzhan.com/kangjia/1/20190613/d4439b5e-6728-4015-ae1b-2bdaee37ecf3.tmp");
		
	},
	
	show : function() {
		addWindow_command.show();
		
	}
};

