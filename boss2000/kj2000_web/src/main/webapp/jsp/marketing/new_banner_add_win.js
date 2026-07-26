var file_btn='';
window.banner_add_win = {
	_actionType:'',//add ,modify
	addWindow_command:null,
	init : function() {
		//----------------------------图片方法
	  	//显示图片- 获取行中图片路径
	  	function getBoxSrc(){
			return 'img/nofoundimage.png';
		}
		
	  	//set图片url
	  	function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		function setBoxValue(url){
			 var uploadImage = Ext.get('upload_image1');
			 
			 var  imageShow_box = imageShow_box1;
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
	                	 var imgField = Ext.getCmp("upload_image1");
//	                	 if(imgField){
//	                		 imgField.setRawValue(url);
//	                	 }
	                	 setBoxValue(url);
	                } else {
	                     Ext.Msg.alert('提示','请选择图片类型的文件！');
	                 }
	            }
	        }, this);
	    };

	    var imageShow_box1=new Ext.BoxComponent(  {
	        xtype: 'box', //或者xtype: 'component',
	        width: '100%', //图片宽度
	        height: 100, //图片高度
	        fieldLabel: "预览图片",
	        id:'imageShow_box1',
	        autoEl: {
	        	type: 'image',   
	            tag: 'img',    //指定为img标签
	            id:'banner_img',
	          //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
	           // src: Ext.BLANK_IMAGE_URL,
	            src: getBoxSrc(),
	            complete: 'off'
	        }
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
	    	items : [{	
	  		  			fieldLabel :'选择的机构ID',
	  		  			id :'company_id',
	  		  			name :'left_company_id',
	  		  			allowBlank :false,
	  		  			hidden:true,
	  		  			hideLabel:true
	  		  		},
	  				{	
	  					xtype : 'combotree',
	  					id : 'bcompany',
	  					fieldLabel : '广告主',
	  					hiddenName : 'company_id', 
	  					valueField :'company_id',
	  					blankText : '请选择目标组织',
	  					displayField :'company_name',
	  					selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
	  					allowBlank : false,
	  					emptyText:"请选择",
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
	  					  	left_company_id = record.attributes.id;
	  						Ext.getCmp("company_id").setValue(left_company_id);
	  						
	  				  	}
	  				  }
	  				}, 
	    		 {
	    			fieldLabel :'广告名称',
	    			name :'banner_name',
	    			regex: /^.{0,30}$/,
	    			regexText : '不能大于30个字符',
	    			id :'a_ba'
	    		},
	  		{
	              xtype: 'textfield',
	              id: 'upload_image1',
	              name: 'scene_main_img',
	              inputType: 'file',
	              buttonOnly: true,
	              hideLabel: true,
	              fieldLabel: '上传照片',    
	              listeners: {
	                  'render': function(){fileUploadRender();}
	              }
	          },imageShow_box1,new Ext.form.TextArea( {
	    			height :40,
	    			fieldLabel :"广告链接",
	    			id :'a_banner_url',
	    			name :"banner_url",
	    			regex: /^.{0,200}$/,
	    			regexText : '不能大于200个字符',
	    			labelSeparator :":"
	    		}),
	  		new Ext.form.TextArea( {
	    			height :60,
	    			fieldLabel :"广告描述",
	    			id :'a_banner_detail',
	    			regex: /^.{0,500}$/,
	    			regexText : '不能大于500个字符',
	    			name :"banner_detail",
	    		}),
	    		
	  		new Ext.form.RadioGroup({
	    			fieldLabel: '广告状态',
	    			id:'b_enable_status',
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
	  		new Ext.form.DateField({
	  			fieldLabel : '有效期',
	  			id : "a_starttime",
	  			name:"start_date",
	  			format: 'Y-m-d H:i:s',
	  			width : 115,
	  			listeners: {
	  				change: function() {
	  					var nps = Ext.getCmp("a_starttime").getValue();
	  					var nps1 = new Date(nps).getTime();
	  					var npse = Ext.getCmp("a_endtime").getValue();
	  					var npse1 = new Date(npse).getTime();
	  					
	  					if(npse1 < nps1) {
	  						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
	  						var nps2 = nps.setDate(nps.getDate() + 1);
	  						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
	  						Ext.getCmp("a_endtime").setValue(nps3);
	  					}
	  				}
	  			}
	  		}),
	  		new Ext.form.DateField({
	  			id : "a_endtime",
	  			name:"end_date",
	  			format: 'Y-m-d H:i:s',
	  			width : 115,
	  			listeners: {
	  				change: function() {
	  					var nps = Ext.getCmp("a_starttime").getValue();
	  					var nps1 = new Date(nps).getTime();
	  					var npse = Ext.getCmp("a_endtime").getValue();
	  					var npse1 = new Date(npse).getTime();
	  					if(npse1 < nps1) {
	  						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
	  						var nps2 = npse.setDate(npse.getDate() - 1);
	  						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
	  						Ext.getCmp("a_starttime").setValue(nps3);
	  					}
	  				}
	  			}
	  		}),new Ext.form.TextArea( {
	  			width: 'auto',
	  			fieldLabel :"备注",
	  			id :'b_remark',
	  			name :"remark"
	  		})
	    	]
	    });

	    
	    
	  //弹窗_新增
	 addWindow_command = new Ext.Window({
	  	id : 'addCommand_win',
	  	title : '广告新增',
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
	  					console.log(addForm_command.form);
	  					addForm_command.form.submit( {
	  						waitTitle :'提示',
	  						waitMsg :'正在提交数据，请稍候...',
	  						method :'POST',
	  						url : webPath + 'mgr/banner_addBannerMag.action',
	  						success : function(form, action) {
	  							Ext.getCmp("bcompany").setValue();
	  							setBoxValue(null);
	  							addForm_command.form.reset();
	  							addWindow_command.close();
	  							var msg  = action.result.msg;
	  							Ext.Msg.alert('提示',msg);
	  							reloadData();
	  						},
	  						failure : function(form, action) {
//	  							addWindow_command.close();
	  							var flag = action.result.msg;
	  							Ext.Msg.alert('提示', flag);
//	  							addForm_command.form.reset();
	  						}
	  					});
	  				}
	  			}
	  		},
	  		{
	  			text : '重置',
	  			handler : function() {
	  				Ext.getCmp("bcompany").setValue(""); 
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
	  //---------------------------------以上:新增--------------------------------------
	},
	
	show : function() {
		addWindow_command.show();
		
	}
};

