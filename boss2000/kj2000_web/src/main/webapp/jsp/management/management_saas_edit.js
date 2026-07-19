var file_btn='';
window.saas_edit_win = {
	_actionType:'',//add ,modify
	_recode:null,
	modiWindow:null,
	init : function(recode) {
		this._recode = recode;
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
			return 'img/nofoundimage.png';
		}
		

	  	//set图片url
	  	function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		function setBoxValue2(file_btn,url){
			 var uploadImage = Ext.get('upload_image'+file_btn);
			 
			 var imageShow_box;
			 if(file_btn==1){
				 imageShow_box = imageShow_box1;
			 }else  if(file_btn==2){
				 imageShow_box = imageShow_box2;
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
//	        	 imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
	               imageShow_box_dom.src = window.URL.createObjectURL(file);
	        } 
	         else {
//	            var file = uploadImage.inputEl.dom.files[0];
	        	 var file = uploadImage.dom.files[0];
	            var imageShow_box_dom = imageShow_box.getEl().dom;
	            imageShow_box_dom.src = window.URL.createObjectURL(file);
	        }
		};
	 	//预览
	  	function fileUploadRender2(file_btn){//图片预览
	  		
	        var uploadImage = Ext.get('upload_image'+file_btn);
	        var path = uploadImage.getValue();
	        uploadImage.on('change', function(e, t, eOpts){
	            //上传图片类型,在前台的拦截
	            var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/;
	            //得到选择的图片路径   
	            var path = uploadImage.getValue();
	            if(path!=null && !Ext.isEmpty(path)) {
	                var url = "file://" + path;
	                 //是否是规定的图片类型   
	                 if (img_reg.test(url)) {
//	                	 var imgField = Ext.getCmp("upload_image"+file_btn);
//	                	 if(imgField){
//	                		 imgField.setValue(url);
//	                	 }
	                	 setBoxValue2(file_btn,url);
	                } else {
	                     Ext.Msg.alert('提示','请选择图片类型的文件！');
	                 }
	            }   
	        }, this);
	    };
	    var imageShow_box1=new Ext.BoxComponent(  {
            xtype: 'box', //或者xtype: 'component',
            width: '100%', //图片宽度
            height: 200, //图片高度
            fieldLabel: "公司logo图片",
            id:'imageShow_box1',
            autoEl: {
            	type: 'image',   
                tag: 'img',    //指定为img标签
                id:'saas_logo',
              //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
               // src: Ext.BLANK_IMAGE_URL,
                src: getBoxSrc(1),
                complete: 'off'
            }
        });
	    var imageShow_box2=new Ext.BoxComponent(  {
            xtype: 'box', //或者xtype: 'component',
            width: '100%', //图片宽度
            height: 200, //图片高度
            fieldLabel: "关注欢迎图片",
            id:'imageShow_box2',
            autoEl: {
            	type: 'image',   
                tag: 'img',    //指定为img标签
                id:'welcome_img',
              //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
               // src: Ext.BLANK_IMAGE_URL,
                src: getBoxSrc(2),
                complete: 'off'
            }
        });
		

	  //----------------------------以下是修改-------------------------
	  //表单——修改
	  var modiform = new Ext.FormPanel({
	  	id :'modi_form',
	  	formid :'modiform',
	  	frame :true,
	  	method :'POST',
	  	trackResetOnLoad:true,
	    fileUpload : true,  
	  	labelAlign :'left',
	  	width :'auto',
	  	height :'auto',
	  	labelWidth :100,
//	  	bodyStyle :'padding: 5px 5px 0',
	  	defaults : {
	  		anchor : '0',
	  		width : 400
	  	},
	  	buttonAlign :'left',
	  	defaultType :'textfield',
	  	items : [
			{
				xtype : 'combotree',
				id : 'm_company',
				fieldLabel : '修改组织',
				hiddenName : 'company_name',
				anchor : '100%',
				valueField : 'm_company_id',
				blankText : '请选择目标组织',
				displayField : 'm_company_name',
				selectNodeModel : 'exceptRoot', // leaf
												// 只有选叶子时，才设置值
				allowBlank : false,
				emptyText : "请选择",
				autoHeight : 'true',
				tree : {
					xtype : 'treepanel',
					rootVisible : false,
					autoScroll : true,
					id : "m_monite_search_can",
					firstLoad : true,
					loadingText : '加载中...',
					expanded : true,// 没起作用
					loader : new Ext.tree.TreeLoader(
							{
								url : webPath
										+ 'mgr/orgUser_loadOrgAndNeTree.action'
							}),
					root : new Ext.tree.AsyncTreeNode({
						id : "root",
						text : "北京康加科技",
						expanded : true
					// 没起作用
					}),
					tbar : [
							{
								iconCls : 'icon-expand-all',
								tooltip : '展开',
								handler : function() {
									Ext
											.getCmp(
													'm_monite_search_can')
											.expandAll();
								},
								scope : this
							},
							'-',
							{
								iconCls : 'icon-collapse-all',
								tooltip : '收缩',
								handler : function() {
									Ext
											.getCmp(
													'm_monite_search_can')
											.collapseAll();
								},
								scope : this
							},
							new Ext.form.TextField(
									{
										anchor : '100%',
										id : 'm_monite_search_number1',
										allowBlank : true,
										emptyText : '快速检索',
										listeners : {
											render : function(f) {
												this.filter = new QM.ux.TreeFilter(
														Ext
																.getCmp("m_monite_search_can"),
														{
															clearAction : 'expand',
															ignoreFolder : false
														})
											},
											blur : function() {
												Ext
														.getCmp(
																'm_monite_search_number1')
														.focus(
																true,
																true); // 第一个textfield获得焦点
											}
										},
									}),
							'-',
							{
								icon : webPath
										+ 'img/extjs/default/grid/refresh.gif',
								tooltip : '刷新',
								handler : function() {
									Ext
											.getCmp(
													"m_monite_search_number1")
											.setValue('');
									searchCompany(
											Ext
													.getCmp('m_monite_search_can'),
											'm_monite_search_number1');
								}
							},
							'-',
							{
								text : '查找',
								icon : webPath
										+ 'img/icon/search_icon.jpg',
								tooltip : '搜索',
								handler : function() {
									searchCompany(
											Ext
													.getCmp('m_monite_search_can'),
											'm_monite_search_number1');
								}
							} ],
					listeners : {
						'beforeload' : function(node) {
							this.loader.baseParams.companyId = node.id;
						}
					}
				},
				listeners : {
					/*
					 * 'blur' : function(field){ var ss =
					 * field.getValue(); Ext.getCmp("LLLL
					 * ").setValue(ss); alert(ss);
					 *  },
					 */
					// 选择树结点设值之前的事件
					'beforeselect' : function(comboxtree,newNode, oldNode) {
					},
					'select' : function(comboxtree, newNode,
							oldNode) {// 选择树结点设值之后的事件
						var frm = Ext.getCmp("addForm").getForm();
						frm.findField('car_company_id')
								.setValue(newNode.id);
					},
					// 选择树结点设值之后，并当新值和旧值不相等时的事件
					'afterchange' : function(comboxtree,
							newNode, oldNode) {
					},
					// 监听下拉框展开事件
					/*
					 * ,'expand':function(){
					 * Ext.getCmp('monite_search_number1').focus(true,
					 * true); },
					 */
					select : function(combo, record, index) {
						m_companyId = record.attributes.id;
						m_companyName = record.attributes.text;
						// 先清空
						Ext.getCmp("m_company_id").setValue(
								m_companyId);
					}
				}
			},
			{
	  			fieldLabel :'待修改company_id（隐藏）',
	  			id :'m_company_id',
	  			name :'company_id',
//	  			hidden:true,
//	  			hideLabel:true
	  		},
	  		{
	  			fieldLabel :'待修改saas_id（隐藏）',
	  			id :'u_saas_id',
	  			name :'saas_id',
	  			hidden:true,
	  			hideLabel:true
	  		},
	  		{
	  			fieldLabel :"租户名称",
	  			id :'u_saas_name',
	  			name :"saas_name",
	  		},
	  		{
	  			fieldLabel :"微信ID",
	  			id :'u_wx_app_id',
	  			name :"wx_app_id",
	  		},
	  		 {
	  			fieldLabel :"微信密钥",
	  			id :'u_wx_app_secret',
	  			name :"wx_app_secret",
	  		},
	  		 {
	  			fieldLabel :"域名",
	  			id :'u_domain_name',
	  			name :"domain_name",
	  		},
	  		 {
	  			fieldLabel :"ICP",
	  			id :'u_icp_no',
	  			name :"icp_no",
	  		},
	  		{
	  			fieldLabel :"版号",
	  			id :'u_copyright',
	  			name :"copyright",
	  		},
	  		 {
	  			fieldLabel :"访问路径",
	  			id :'u_host_url',
	  			name :"host_url",
	  		},
	  		new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"关注欢迎消息",
	  			id :'u_welcome_msg',
	  			name :"welcome_msg",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		/*new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"关注欢迎图片",
	  			id :'u_welcome_img',
	  			name :"welcome_img",
	  			labelSeparator :":",
	  			regex: /^.{0,150}$/,
	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),*/{
	              xtype: 'textfield',
	              id: 'upload_image2',
	              name: 'upload_welcome_img',
	              inputType: 'file',
	              buttonOnly: true,
	              hideLabel: true,
	              fieldLabel: '欢迎图片',    
	              listeners: {
	                  'render': function(){fileUploadRender2('2');}
	              }
	          },imageShow_box2,
	  		{
	              xtype: 'textfield',
	              id: 'upload_image1',
	              name: 'upload_saas_logo',
	              inputType: 'file',
	              buttonOnly: true,
	              hideLabel: true,
	              fieldLabel: '公司logo图片',    
	              listeners: {
	                  'render': function(){fileUploadRender2('1');}
	              }
	          },imageShow_box1,
	  		new Ext.form.TextArea( {
	  			height :60,
	  			id :'u_access_token',
	  			name :"access_token",
	  			labelSeparator :":",
	  			hidden:true,
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		new Ext.form.RadioGroup({
	  			fieldLabel: 'SaaS类型',
	  			id:'u_saas_type',
	  			width: 'auto',
	  			items: [
	  				{
	  					name: 'saas_type',
	  					inputValue: '1',
	  					id:'k3',
	  					width: 30,
	  					checked:true,
	  					boxLabel: '普通SAAS',
	  					handler:function(){
							if(this.checked){
								Ext.getCmp("u_file_name").setReadOnly(false);
								Ext.getCmp("u_file_context").setReadOnly(false);
								Ext.getCmp("u_file_name").setValue();
								Ext.getCmp("u_file_context").setValue();
								Ext.getCmp("u_file_name").setDisabled(false);
								Ext.getCmp("u_file_context").setDisabled(false);
								Ext.getCmp("status_u").setValue();
								Ext.getCmp("status_u").allowBlank = false;
								Ext.getCmp("status_u").setDisabled(true);
								Ext.getCmp("status_u").allowBlank = false;
	  						}
						}
	  				}, 
	  				{
	  					name: 'saas_type',
	  					inputValue: '2',
	  					width: 30,
	  					id:'type2',
	  					boxLabel: '接口定制saas',
	  					handler:function(){
							if(this.checked){
								Ext.getCmp("u_file_name").setReadOnly(true);
								Ext.getCmp("u_file_name").setDisabled(true);
								Ext.getCmp("u_file_name").allowBlank = true;
								Ext.getCmp("u_file_context").setReadOnly(true);
								Ext.getCmp("u_file_context").setDisabled(true);
								Ext.getCmp("u_file_context").allowBlank = true;
								Ext.getCmp("u_file_name").setValue();
								Ext.getCmp("u_file_context").setValue();
								Ext.getCmp("status_u").setValue();
								Ext.getCmp("status_u").allowBlank = false;
								Ext.getCmp("status_u").setDisabled(true);
								
	  						}
						}
	  				},{
						name: 'saas_type',
						inputValue: '3',
						width: 30,
						boxLabel: '微信开放平台',
						handler:function(){
							if(this.checked){
								Ext.getCmp("u_file_name").setReadOnly(true);
								Ext.getCmp("u_file_name").setDisabled(true);
								Ext.getCmp("u_file_name").allowBlank = true;
								Ext.getCmp("u_file_context").setReadOnly(true);
								Ext.getCmp("u_file_context").setDisabled(true);
								Ext.getCmp("u_file_context").allowBlank = true;
								Ext.getCmp("u_file_name").setValue();
								Ext.getCmp("u_file_context").setValue();
//								Ext.getCmp("status_u").setValue(1);
								Ext.getCmp("status_u").setReadOnly(false);
								Ext.getCmp("status_u").setDisabled(false);
								Ext.getCmp("status_u").allowBlank = true;
	  						}
						}
					}
	  			]
	  		}),
	  		new Ext.form.ComboBox({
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
				name:'status',
				hiddenName : 'status',
				id : 'status_u',
				fieldLabel : '微信开放平台服务状态',
				anchor : '100%',
				displayField : "name",
				valueField : "id",
				mode : "local",
				// value:1,//默认值
				emptyText : "请选择"
			}),
	  		{
				fieldLabel :"文件名",
				id :'u_file_name',
				name :"file_name",
				allowBlank : false,
			},
			new Ext.form.TextArea( {
				height :60,
				fieldLabel :"文件内容",
				id :'u_file_context',
				name :"file_context",
				labelSeparator :":"//,
//				regex: /^.{0,100}$/,
//				regexText : '不能大于100个字符',
//				allowBlank : false,
//				emptyText:'不能大于150个字符'
			}),
	  		{
	  			fieldLabel :"saas微信关注二维码",
	  			id :'u_wx_qr_url',
	  			name :"wx_qr_url",
	  		},
	  		new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"状态接口回调地址",
	  			id :'u_if_status_url',
	  			name :"if_status_url",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"二维码接口回调地址",
	  			id :'u_if_qr_url',
	  			name :"if_qr_url",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"报告接口回调地址",
	  			id :'u_if_report_url',
	  			name :"if_report_url",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		{
	  			fieldLabel :"用户电话",
	  			id :'u_saas_tel',
	  			name :"saas_tel",
	  		},
	  		new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"用户须知",
	  			id :'u_user_notice',
	  			name :"user_notice",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		new Ext.form.TextArea( {
	  			height :60,
	  			fieldLabel :"用户帮助",
	  			id :'u_user_help',
	  			name :"user_help",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  		new Ext.form.RadioGroup({
	  			fieldLabel: '状态',
	  			id:'u_enable_status',
	  			width: 'auto',
	  			items: [
	  				{
	  					name: 'enable_status',
	  					inputValue: '1',
	  					id:'k4',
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
	  			id :'u_remark',
	  			name :"remark",
	  			labelSeparator :":"//,
//	  			regex: /^.{0,150}$/,
//	  			regexText : '不能大于150个字符',
//	  			emptyText:'不能大于150个字符'
	  		}),
	  	]
	  });
	  //弹窗——修改
	   modiWindow = new Ext.Window( {
	  	title :'修改',
	  	modal :true,
	  	autoShow :true,
	  	autoScroll :true,
	  	closeAction :'close',
	  	width :550,
	  	height :550,
	  	buttons : [ 
	  		{
	  			text :'保存',
	  			handler : function() {
	  				// 表单验证通过
	  				if (modiform.form.isValid()) {
	  					// 提交form
	  					modiform.form.submit( {
	  						waitTitle :'提示',
	  						waitMsg :'正在提交数据，请稍候...',
	  						method :'POST',
	  						url : webPath + 'mgr/orgUser_updSaasTenant.action',
	  						success : function(form, action) {
	  							var flag = action.result.msg;
	  							Ext.Msg.alert('提示', flag, function() {
	  								modiWindow.close();
	  								modiform.form.reset();
	  								reloadData();
	  							});
	  						},
	  						failure : function(form, action) {
	  							var flag = action.result.msg;
	  							Ext.Msg.alert('提示', flag);
	  						}
	  					});
	  				}else{
	  					
	  				}
	  			}
	  		}, 
	  		{
	  			text :'取消',
	  			handler : function() {
	  				modiform.form.reset();
	  				modiWindow.close();
	  			}
	  		}
	  	]
	  });
	  modiWindow.add(modiform);//将修改表单，存入修改弹窗中
	  //----------------------------以上是修改--------------------------
	},
	
	show : function() {
		modiWindow.show();
		
	}
};

