var file_btn='';
window.banner_video_add_win = {
	_actionType:'',//add ,modify
	addWindow_command:null,
	init : function(actionType,record) {
		_actionType = actionType;
		var winTitleName = "新增";
		var btnUrl =webPath + 'mgr/bannerVideo_addBannerMag.action';
		if(actionType=='modify'){
			winTitleName="修改";
			btnUrl =webPath + 'mgr/bannerVideo_updBannerMag.action';
		}
		
		//----------------------------图片方法
	    var imageShow_box1=new Ext.BoxComponent(  {
	        xtype: 'box', //或者xtype: 'component',
	        width: '100%', //图片宽度
	        height: 100, //图片高度
	        fieldLabel: "预览封面",
	        id:'imageShow_box1',
	        autoEl: {
	        	type: 'image',
	            tag: 'img',    //指定为img标签
	            id:'banner_img',
	            src: getBoxSrc(),
	            complete: 'off'
	        }
	    });
		
	  	//显示图片- 获取行中图片路径
	  	function getBoxSrc(){
	  		
	  		if(record && record.data){
	  			return record.data.banner_img;
			}
	  		return '';
		}
		
	  	//set图片url
	  	function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		function setBoxValue(url){
			var uploadImage = Ext.get('upload_image1');
			 var imageShow_box = imageShow_box1;
			 if (Ext.isIE) {//IE浏览器
            	 var imageShow_box_dom = imageShow_box.getEl().dom;
                imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
                imageShow_box_dom.filters.item("DXImageTransform.Microsoft.AlphaImageLoader").src = url; 
            }
             else if(isIE11()){
            	 var file = uploadImage.dom.files[0];
                 	var imageShow_box_dom = imageShow_box.getEl().dom;
//            	 imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
                   imageShow_box_dom.src = window.URL.createObjectURL(file);
            } 
             else {
//                var file = uploadImage.inputEl.dom.files[0];
            	 var file = uploadImage.dom.files[0];
                var imageShow_box_dom = imageShow_box.getEl().dom;
                  imageShow_box_dom.src = window.URL.createObjectURL(file);
            }
		};
	 	//预览
	  	function fileUploadRender(){//图片预览
	  		
	        var uploadImage = Ext.get('upload_image1');
	        uploadImage.on('change', function(e, t, eOpts){
	            //上传图片类型,在前台的拦截
	            var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/;
	            //得到选择的图片路径   
	            var path = uploadImage.getValue();
	            if(path!=null && !Ext.isEmpty(path)) {
	                var url = "file://" + path;
	                 //是否是规定的图片类型   
	                 if (img_reg.test(url)) {
	                	 setBoxValue(url);
	                } else {
	                     Ext.Msg.alert('提示','请选择图片类型的文件！');
	                 }
	            }
	        }, this);
	    };
	    function openFileUpload(){
	    	window.open ("test.jsp", "newwindow", "height=100, width=400, toolbar=no, menubar=no, scrollbars=no, resizable=no, location=no, status=no");
	    }
	    
	    function upFile() {
	    	var fileEl = Ext.getCmp('add_banner_video').getEl().dom;
            var formData =new FormData();
            formData.set('file',fileEl.files[0]);
            formData.set('type',"2");
			$.ajax({
				url:platformPath+ 'sys/common/uploadFile',
				type: "post",
				dataType : "json",
				data: formData,
				async: false,
				//上传文件无需缓存
				cache: false,
				//用于对data参数进行序列化处理 这里必须false
				processData: false,
				//必须
				contentType: false,
				success: function (data) {
					console.log(data);
				},
				error: function (returndata) {
			           //请求异常的回调
			           // modals.warn("网络访问失败，请稍后重试!");
			    }
			});
		};

		 //表单_新增
	    var upload_formpanel = new Ext.FormPanel({
	    	id : 'upload_formpanel',
//	    	frame : true,
//	    	trackResetOnLoad:true,
//	    	fileUpload : true,  
	    	height:'auto',
	    	width : 'auto',
//	    	border:false,
	    	defaultType :'textfield',
	    	
	    	items : [
				{
				    xtype: 'textfield',
				    id: 'import_file',
				    name: 'import_file',
				    inputType: 'file',
				    buttonOnly: true,
				    hideLabel: true,
				    labelWidth : 20,
				    hidden:true,
				    fieldLabel: '选择视频',    
				    listeners: {
				        'render':function(){}
				    }
				}
			],
			buttons: [{
				xtype: 'button',
				text : '选择视频',
				handler : function() {
					Ext.get('import_file').dom.click(); 
				}
			},{
				xtype: 'button',
				text : '点击上传',
				handler : function() {
				
				}
			}]
	    });
	
	    window.setValue2BannerVideo = function(msg,flag){
	    	if(flag){
	    		Ext.getCmp("a_banner_video").setValue(msg);
	    	}else{
	    		Ext.Msg.alert('提示',msg);
	    	}
	    };
		
	    var uploadFilePanel = new Ext.Panel({
			layout:'column',
			style : 'margin:10px 0px 0px 0px',
	        items:[{
               	columnWidth:.75,
                layout: 'form',
                items: [
					new Ext.form.TextArea( {
						height:60,
		    			fieldLabel :"视频资源链接",
		    			id :'a_banner_video',
		    			name :"banner_video",
		    			regex: /^.{0,400}$/,
		    			anchor : '100%',
		    			regexText : '不能大于400个字符',
		    			labelSeparator :":"
					})
                ]
            },{
               	columnWidth:.25,
                labelAlign:'left',
                style : 'margin:0px 0px 0px -5px',
                layout: 'form',
                items: [
//                  {
//					xtype: 'button',
//					style : 'margin:10px 0px 0px 0px',
//					text : '点击上传',
//					handler : function() {
//						banner_video_import_win.init();
//						banner_video_import_win.show();
//					}
//				},
					{
						html:fileUploadIframe
					}
                  
                  
                  ]
						
            }
            
	        ]
		});
	    
	    
		
	  //---------------------------------以下:新增--------------------------------------
	    //表单_新增
	    var addForm_command = new Ext.FormPanel({
	    	id : 'addForm',
	    	frame : true,
	    	formid :'modiform',
	    	trackResetOnLoad:true,
	      fileUpload : true,  
	    	height:'auto',
	    	width : 'auto',
	    	border:false,
	    	defaultType :'textfield',
	    	defaults : {
	    		anchor : '0',
	    		width : 400
	    	},
	    	items : [
				new Ext.form.ComboBox({
					name : 'banner_type',
					hiddenName : 'banner_type',
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : [['1','心功仪视频']]
					}),
					editable : false,
					labelWidth : 80,
					fieldLabel : '类型',
					width : 100,
					displayField : "name",
					valueField : "id",
					mode : "local",
					value:'1',
					emptyText : "类型",
					triggerAction : "all",
				}),{
	    			fieldLabel :'主键',
	    			name :'banner_id',
	    			id :'a_banner_id',
	    			hidden:true,
	    			hideLabel:true
	    		},
	    		 {
	    			fieldLabel :'视频名称',
	    			name :'banner_name',
	    			regex: /^.{0,30}$/,
	    			regexText : '不能大于30个字符',
	    			id :'a_ba'
	    		},{
	    			fieldLabel :'视频标题',
	    			name :'banner_title',
	    			regex: /^.{0,100}$/,
	    			regexText : '不能大于100个字',
	    			id :'a_banner_title'
	    		},
	    		{
		              xtype: 'textfield',
		              id: 'upload_image1',
		              name: 'scene_main_img',
		              inputType: 'file',
		              buttonOnly: true,
//		              hideLabel: true,
		              fieldLabel: '上传视频封面',    
		              listeners: {
		                  'render': function(){fileUploadRender();}
		              }
		          }
	    		  ,imageShow_box1
	    		  ,uploadFilePanel
		          ,new Ext.form.TextArea({
		    			height :40,
		    			fieldLabel :"点击跳转链接",
		    			id :'a_banner_url',
		    			name :"banner_url",
		    			regex: /^.{0,200}$/,
		    			regexText : '不能大于200个字符',
		    			labelSeparator :":"
		    	}),
		  		new Ext.form.TextArea( {
		    			height :40,
		    			fieldLabel :"描述",
		    			id :'a_banner_detail',
		    			regex: /^.{0,500}$/,
		    			regexText : '不能大于500个字符',
		    			name :"banner_detail",
		    		}),
		    		
		  		new Ext.form.RadioGroup({
		    			fieldLabel: '状态',
		    			id:'a_enable_status',
		    			width: 'auto',
		    			items: [
		    				{
		    					name: 'enable_status',
		    					inputValue: '1',
		    					id:'bes',
		    					width: 30,
		    					checked:true,
		    					boxLabel: '开启',
		    					handler:function(){
		    						if(this.checked){
		    							//重置选项为空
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
		    				}
		    			]
		    	}),
		  		new Ext.form.TextArea( {
		  			width: 'auto',
		  			height :40,
		  			fieldLabel :"备注",
		  			id :'a_remark',
		  			name :"remark"
		  		})
	    	]
	    });

	    
	    
	  //弹窗_新增
	 addWindow_command = new Ext.Window({
	  	id : 'addCommand_win',
	  	title : winTitleName,
	  	modal : true,
	  	closeAction : 'close',
	  	autoScroll : true,
	  	height : 520,
	  	width : 465,
	  	autoShow : true,
	  	buttons : [ 
	  		{
	  			text : '保存',
	  			id : 'reverse_save',
	  			handler : function() {
	  				if (addForm_command.form.isValid()) {	//表单验证
	  					addForm_command.form.submit( {
	  						waitTitle :'提示',
	  						waitMsg :'正在提交数据，请稍候...',
	  						method :'POST',
	  						url : btnUrl,
	  						success : function(form, action) {
	  							setBoxValue(null);
	  							addForm_command.form.reset();
	  							addWindow_command.close();
	  							var msg  = action.result.msg;
	  							Ext.Msg.alert('提示',msg);
	  							reloadData();
	  						},
	  						failure : function(form, action) {
	  							var flag = action.result.msg;
	  							Ext.Msg.alert('提示', flag);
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
	  				addWindow_command.close();
	  				addForm_command.form.reset();
	  			}
	  		}
	  	]
	  });
	  addWindow_command.add(addForm_command);
	  if(_actionType=='modify'){
			 addForm_command.getForm().loadRecord(record);
	  }
	},
	
	show : function() {
		 
		addWindow_command.show();
		
	}
};

