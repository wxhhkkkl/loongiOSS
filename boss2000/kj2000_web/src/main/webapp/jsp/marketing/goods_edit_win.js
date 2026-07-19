var file_btn='';
window.goods_win = {
	_actionType:'',//add ,modify
	_recode:null,
	updWindow_command:null,
	init : function(recode) {
		this._recode = recode;
		
		
		
		//----------------------------图片方法
	  	//显示图片- 获取行中图片路径
	  	function getBoxSrc(file_btn){
	  		var selArray = selectModelForChoice_org.getSelections();
			if (selArray.length == 1) {
				var record=selectModelForChoice_org.getSelections()[0];
				if(record && record.data){
					var url1 = record.data.goods_img;
					if(url1){
						console.log('url1',url1);
						return url1;
					}
				}
			
			} 
			return '../../img/nofoundimage.png';
		}
		
	  	//set图片url
	  	function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		function setBoxValue2(file_btn,url){
			 var imageShow_box_dom = imageShow_box2.getEl().dom;
			 imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片 
			 console.log('url',url);
			 if (Ext.isIE) {//IE浏览器
                imageShow_box_dom.filters.item("DXImageTransform.Microsoft.AlphaImageLoader").src = url; 
            }else{
                imageShow_box_dom.src = url;
            }
			 console.log('imageShow_box_dom.src',imageShow_box_dom.src);
		};
	  	//预览
	  	function fileUploadRender2(file_btn){//图片预览
	        var uploadImage = Ext.get('upload_image2');
	        uploadImage.on('change', function(e, t, eOpts){
	            //上传图片类型,在前台的拦截
	            var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/;
	            //得到选择的图片路径   
	            var path = uploadImage.getValue();
	            if(path!=null && !Ext.isEmpty(path)) {
	                var url = "file://" + path;
	                 //是否是规定的图片类型   
	                 if (img_reg.test(url)) {
//	                	 var imgField = Ext.getCmp("upload_image2");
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

	    window.setValue2BannerVideo = function(msg,flag){
	    	if(flag){
	    		setBoxValue2(2,msg);
	    		Ext.getCmp("u_goods_img").setValue(msg);
	    	}else{
	    		Ext.Msg.alert('提示',msg);
	    	}
	    };
	
	    
   
	    
	    var imageShow_box2=new Ext.BoxComponent(  {
            xtype: 'box', //或者xtype: 'component',
            width: '100%', //图片宽度
            height: 100, //图片高度
            fieldLabel: "预览图片",
            id:'imageShow_box2',
            autoEl: {
            	type: 'image',   
                tag: 'img',    //指定为img标签
                id:'goods_img',
              //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
               // src: Ext.BLANK_IMAGE_URL,
                src: getBoxSrc(1),
                complete: 'off'
            }
        });
	    var uploadFilePanel = new Ext.Panel({
			layout:'column',
			style : 'margin:10px 0px 0px 0px',
	        items:[
	               {
		               	columnWidth:.75,
		                layout: 'form',
		                items: [
		                        imageShow_box2
		                ]
	               },{
		               	columnWidth:.25,
		                labelAlign:'left',
		                style : 'margin:0px 0px 0px -5px',
		                layout: 'form',
		                items: [
							{
								html:fileUploadIframe
							}
		                ]
	              }
	        ]
		});
		
		/* 数据修改 */
		
		var updForm_command = new Ext.FormPanel({
		  	id : 'updForm',
		  	frame : true,
		  	formid : 'updCommandFormOrg',
		  	trackResetOnLoad:true,
//		    fileUpload : true,  
		  	height:'auto',
		  	width : 'auto',
		  	border:false,
		  	defaultType :'textfield',
		  	defaults : {
		  		anchor : '0',
		  		width : 400
		  	},
		  	items : [
		  		 {
		  			fieldLabel :'商品名称',
		  			name :'goods_name',
		  			id :'u_goods_name',
		  		},
		  		
//				{
//		            id: 'upload_image2',
//		            name: 'u_scene_main_img',
//		            inputType: "file",
//		            fieldLabel: '上传图片',
//		            xtype: 'textfield',
//		            anchor: '100%',
//		            allowBlank: true,
//		            listeners: {
//		                'render': function(){fileUploadRender2('2');}
//		            }
//		        },
//		        imageShow_box2,
		  		uploadFilePanel,
		        {	
		  			fieldLabel :'图片地址',
		  			id :'u_goods_img',
		  			name :'goods_img',
		  			hidden:true,
		  			hideLabel:true,
		  		},
				new Ext.form.TextArea( {
		  			height :60,
		  			fieldLabel :"商品描述",
		  			id :'u_goods_detail',
		  			name :"goods_detail",
		  			labelSeparator :":",
		  			regex: /^.{0,150}$/,
		  			regexText : '不能大于150个字符',
//		  			emptyText:'不能大于150个字符'
		  		}),new Ext.form.TextArea( {
		  			height :60,
		  			fieldLabel :"商品链接",
		  			id :'u_goods_url',
		  			name :"goods_url",
		  			labelSeparator :":",
		  			regex: /^.{0,150}$/,
		  			regexText : '不能大于150个字符',
//		  			emptyText:'不能大于150个字符'
		  		}),
		  		{	
		  			fieldLabel :'id',
		  			id :'u_goods_id',
		  			name :'goods_id',
		  			allowBlank :false,
		  			hidden:true,
		  			hideLabel:true,
		  		},new Ext.form.NumberField({
					fieldLabel:'商品套餐数量',
					id:"u_package_count",
					name:"package_count",
					width:90,
					labelWidth:80,
				}),
		  		new Ext.form.NumberField({
					fieldLabel:'原价 （元）',
					id:"u_original_price",
					name:"original_price",
					width:90,
					labelWidth:80,
				}),new Ext.form.NumberField({
					fieldLabel:'现价 （元）',
					id:"u_price",
					name:"price",
					width:90,
					labelWidth:80,
				}),new Ext.form.NumberField({
					fieldLabel:'最大使用数',
					id:"u_max_use_count",
					name:"max_use_count",
					width:90,
					labelWidth:80,
				}),new Ext.form.NumberField({
					fieldLabel:'有效天数',
					id:"u_valid_duration",
					name:"valid_duration",
					width:90,
					labelWidth:80,
				}),
				new Ext.form.NumberField({
					fieldLabel:'排序',
					id:"u_sort",
					name:"sort",
					width:90,
					labelWidth:80,
				}),
		  		new Ext.form.TextArea( {
		  			fieldLabel :'购买须知',
		  			height :60,
		  			id :'u_purchase_instructions',
		  			name :"purchase_instructions",
		  			labelSeparator :":",
					regex: /^.{0,500}$/,
					regexText : '不能大于500个字符'
		  		}),new Ext.form.TextArea( {
		  			fieldLabel :'使用规则',
		  			height :60,
		  			id :'u_use_rules',
		  			name :"use_rules",
		  			labelSeparator :":",
					regex: /^.{0,500}$/,
					regexText : '不能大于500个字符'
		  		}),
				new Ext.form.TextArea( {
		  			height :60,
		  			fieldLabel :"备注",
		  			id :'u_remark',
		  			name :"remark",
		  			labelSeparator :":",
		  			regex: /^.{0,200}$/,
		  			regexText : '不能大于200个字符',
//		  			emptyText:'不能大于150个字符'
		  		}),
		  	]
		  });

		//弹窗
		 updWindow_command = new Ext.Window({
			id : 'updCommand_win',
			title : '商品修改',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 500,
			width : 500,
			autoShow : true,
			buttons : [ 
				{
					text : '保存',
					id : 'reverse_upd',
					handler : function() {
						if (updForm_command.form.isValid()) {	//表单验证\
							updForm_command.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								scope: this,
								url : webPath + 'mgr/commandPay_updgoodsMag.action',
								success : function(form,action) {
									var msg  = action.result.msg;
									Ext.Msg.alert('提示',msg);
									updWindow_command.close();
									reloadData();
								},
								failure : function(form,action) {
									var flag = action.result.msg;
//									updWindow_command.close();
//									updForm_command.form.reset();
									Ext.Msg.alert('提示', flag);
								}
							});
							
						}
					}
				},
				{
					text : '重置',
					handler : function() {
						updForm_command.form.reset();
					}
				},
				{
					text : '取消',
					handler : function() {
						updForm_command.form.reset();
						updWindow_command.close();
					}
				}
			]
		});
		updWindow_command.add(updForm_command);
		
	},
	
	show : function() {
		updWindow_command.show();
		
	}
};

