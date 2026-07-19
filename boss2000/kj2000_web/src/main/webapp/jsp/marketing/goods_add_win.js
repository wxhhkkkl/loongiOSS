var file_btn='';
window.goods_add_win = {
	_actionType:'',//add ,modify
	_recode:null,
	addWindow_command:null,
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
	    		Ext.getCmp("a_goods_img").setValue(msg);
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
		
	    //表单_新增
	    var addForm_command = new Ext.FormPanel({
	    	id : 'addForm',
	    	frame : true,
	    	formid :'modiform',
	    	trackResetOnLoad:true,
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
	    			id :'a_ba',
	    		},
	    		new Ext.form.ComboBox({
	  			id : 'goods_type_a',
	  			lazyInit :true,
	  			store : new Ext.data.SimpleStore({
	  				fields : [ 'id', 'name' ],
	  				data : [['1','年卡'],['2','套餐次数']]
	  			}),
	  			editable : false,
	  			labelWidth : 80,
	  			hiddenName : 'goods_type',
	  			fieldLabel : '商品类型',
	  			width : 100,
	  			displayField : "name",
	  			valueField : "id",
	  			mode : "local",
	  			emptyText : "",
	  			triggerAction : "all",
	  		})
	  		
	    	,uploadFilePanel, 
	          
	    	{	
	  			fieldLabel :'图片地址',
	  			id :'a_goods_img',
	  			name :'goods_img',
	  			hidden:true,
	  			hideLabel:true,
	  		}
	          ,new Ext.form.TextArea( {
	    			height :60,
	    			fieldLabel :"商品超链接",
	    			id :'a_goods_url',
	    			name :"goods_url",
	    			labelSeparator :":",
	    			regex: /^.{0,150}$/,
	    			regexText : '不能大于150个字符',
//	    			emptyText:'不能大于150个字符'
	    		}),
	  		new Ext.form.TextArea( {
	    			height :60,
	    			fieldLabel :"商品描述",
	    			id :'a_goods_detail',
	    			name :"goods_detail",
	    			labelSeparator :":",
	    			regex: /^.{0,150}$/,
	    			regexText : '不能大于150个字符',
//	    			emptyText:'不能大于150个字符'
	    		}),
	    		{	
	    			fieldLabel :'左侧树点击的公司的id',
	    			id :'company_id',
	    			name :'left_company_id',
	    			allowBlank :false,
	    			hidden:true,
	    			hideLabel:true,
	    		},
	    		new Ext.form.RadioGroup({
	    			fieldLabel: '适用范围类型',
	    			id:'b_target_type',
	    			width: 'auto',
	    			items: [
	    				{
	    					name: 'res_type',
	    					inputValue: '1',
	    					id:'bcom',
	    					width: 30,
	    					checked:true,
	    					boxLabel: '组织',
	    					handler:function(){
	    						if(this.checked){
	    							//重置选项为空
	    							Ext.getCmp("bne").setValue();
	    							Ext.getCmp("bne").setDisabled(true);

	    							Ext.getCmp("bcompany").setValue();
	    					//		Ext.getCmp("company").setValue(car_company_name);
	    					//		Ext.getCmp("company_id").setValue(car_company_id);
	    							
	    							Ext.getCmp("b_neId").setValue();
	    					//		Ext.getCmp("b_arrNeNo").setValue(car_company_name);
	    							Ext.getCmp("b_arrNeNo").setReadOnly(true);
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
//	    							Ext.getCmp("company").setDisabled(true);	//点击设备,公司下拉可用
	    							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
	    						//	Ext.getCmp("company").setValue(l_company_name);
	    							Ext.getCmp("company_id").setValue("1");
	    							//点击设备,设备下拉可用并将显示清空
	    							Ext.getCmp("bne").setValue();
	    							Ext.getCmp("bne").setDisabled(false);
	    							
	    							Ext.getCmp("b_arrNeNo").setValue();	//清空展示框
	    							Ext.getCmp("b_arrNeNo").setReadOnly(false);
	    							//重新加载设备
	    	                	//	ne_store.baseParams.companyId=l_company_id;
	    	    					ne_store.load({});
	    						}
	    					}
	    				},
	    			]
	    		}),
	    		new Ext.form.TextArea( {
	    			fieldLabel :'适用范围',
	    			height :60,
	    			id :'b_arrNeNo',
	    			labelSeparator :":",
	    			allowBlank : false,
	    			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
	    		}),
	    		{	
	  			xtype : 'combotree',
	  			id : 'bcompany',
	  			fieldLabel : '选择组织',
	  			hiddenName : 'company_id', 
	  			valueField :'company_id',
	  			blankText : '请选择目标组织',
	  			displayField :'company_name',
	  			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
//	  			allowBlank : false,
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
	  				
	  				var a_target_type = Ext.getCmp("b_target_type").getValue().inputValue;
	  				if(a_target_type == 1){
	  					Ext.getCmp("b_arrNeNo").setValue(record.attributes.text);
	  				}else{
	  					//重新加载设备
	  					ne_store.baseParams.companyId=left_company_id;
	  					ne_store.load({});
	  				}
	            	}
	            }
	  		},  
	  		
	  		
	    		{
	    			xtype: 'combo',
	    		    fieldLabel:'选择设备',
	    		    id:'bne',
	    		    name:'look',
	    		    store:ne_store,
	    		    valueField:'ne_id',
	    		    displayField:'ne_no',
	    		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
	    		    mode:'local',
	    		    triggerAction:'all',
	    		    frame:true,
	    		    typeAhead: true,
//	    		    allowBlank : false,
	    		    selectOnFocus:true,
	    		    allowBlank : true,
	    		    onSelect : function(record, index){
//	    		    	console.log(this);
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
	    		            	Ext.getCmp("b_arrNeNo").setReadOnly(true);
	    		            }else{
	    		            	Ext.getCmp("b_arrNeNo").setReadOnly(false);
	    		            }
	    		            
	    		        	Ext.getCmp("b_neId").setValue(strvalue);	//讲选中的设备的ne_id动态的添加进b_neId框中，用以传往后台
	    		        	Ext.getCmp("b_arrNeNo").setValue(str);		//讲选中的设备的ne_no动态的添加进b_arrNeNo框中，用以给用户前台展示
	    		        }
	    		    }
	    		},
	    		{	
	    			fieldLabel :'选中的设备的id数组',
	    			id :'b_neId',
	    			name :'ne_Wid',
	    			hidden:true,
	    			hideLabel:true,
	    			readOnly : true,
	    			allowBlank : true
	    		},new Ext.form.NumberField({
	  			fieldLabel:'原价 （元）',
	  			id:"b_original_price",
	  			name:"original_price",
	  			width:90,
	  			labelWidth:80,
	  		}),new Ext.form.NumberField({
	  			fieldLabel:'现价 （元）',
	  			id:"b_price",
	  			name:"price",
	  			width:90,
	  			labelWidth:80,
	  		}),new Ext.form.NumberField({
	  			fieldLabel:'最大使用数',
	  			id:"b_max_use_count",
	  			name:"max_use_count",
	  			width:90,
	  			labelWidth:80,
	  		}),new Ext.form.NumberField({
	  			fieldLabel:'有效天数',
	  			id:"b_valid_duration",
	  			name:"valid_duration",
	  			width:90,
	  			labelWidth:80,
	  		}),
	  		new Ext.form.RadioGroup({
	    			fieldLabel: '商品状态',
	    			id:'b_enable_status',
	    			width: 'auto',
	    			items: [
	    				{
	    					name: 'enable_status',
	    					inputValue: '1',
	    					id:'bes',
	    					width: 30,
	    					checked:true,
	    					boxLabel: '上架',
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
	    					boxLabel: '下架',
	    					handler:function(){
	    						if(this.checked){
	    						}
	    					}
	    				}
	    			]
	    		}),
	    		new Ext.form.NumberField({
	  			fieldLabel:'排序',
	  			id:"b_sort",
	  			name:"sort",
	  			width:90,
	  			labelWidth:80,
	  		}),
	    		new Ext.form.TextArea( {
	    			fieldLabel :'购买须知',
	    			height :60,
	    			id :'b_purchase_instructions',
	    			name :"purchase_instructions",
	    			labelSeparator :":",
	  			regex: /^.{0,500}$/,
	  			regexText : '不能大于500个字符'
	    		}),new Ext.form.TextArea( {
	    			fieldLabel :'使用规则',
	    			height :60,
	    			id :'b_use_rules',
	    			name :"use_rules",
	    			labelSeparator :":",
	  			regex: /^.{0,500}$/,
	  			regexText : '不能大于500个字符'
	    		}),
	    		
	    		new Ext.form.TextArea( {
	  			width: 'auto',
	  			fieldLabel :"备注",
	  			id :'b_remark',
	  			name :"remark",
	  			labelSeparator :":",
	  			regex: /^.{0,200}$/,
	  			regexText : '不能大于200个字符',
//	  			emptyText:'不能大于150个字符'
	  		})
	    	]
	    });

	    
	    
	  //弹窗_新增
	 addWindow_command = new Ext.Window({
	  	id : 'addCommand_win',
	  	title : '商品新增',
	  	modal : true,
	  	closeAction : 'hide',
	  	autoScroll : true,
	  	height : 396,
	  	width : 460,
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
	  						scope: this,
	  						url : webPath + 'mgr/commandPay_addgoodsMag.action',
	  						success : function(form, action) {
	  							var msg  = action.result.msg;
	  							Ext.Msg.alert('提示',msg);
	  							addWindow_command.close();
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
	  				addForm_command.form.reset();
	  				addWindow_command.close();
	  			}
	  		}
	  	]
	  });
	  addWindow_command.add(addForm_command);
		
	},
	
	show : function() {
		addWindow_command.show();
		
	}
};

