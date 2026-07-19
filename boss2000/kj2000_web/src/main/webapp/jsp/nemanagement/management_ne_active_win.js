var file_btn='';
window.management_active_win = {
	_actionType:'',//add ,modify
	activeWindow_ne:null,
	init : function(recode,action_type) {
		this._actionType = action_type;
		var scene2_combox_m=new Ext.form.ComboBox({
			triggerAction : "all",
			lazyInit :true,
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : getCacheScene2Data(recode.data.scene1_id)
			}),
			editable : false,
			anchor:'95%',
			hiddenName : 'scene2_id',
			fieldLabel : '小场景',
			displayField : "name",
			valueField : "id",
			mode : "local",
			value:0,//默认值
			allowBlank : false,
			emptyText : "请选择"
		});
		var city_combox_m=new Ext.form.ComboBox({
			id:'c_id',
			triggerAction : "all",
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : getCityData(recode.data.province_id)
			}),
			editable : false,
			hiddenName : 'city_id',
			fieldLabel : '市',
			anchor:'95%',
			displayField : "name",
			valueField : "id",
			mode : "local",
			value:0,//默认值
			emptyText : "请选择",
			listeners : {
			     select : function(combo, city_record, index) {
			    	 region_combox_m.clearValue();
			    	 var arr = getRegionData(city_record.data.id);
			    	 region_combox_m.store.loadData(arr);
			     }
			}
		});
		var region_combox_m=new Ext.form.ComboBox({
			id:'reg_id',
			triggerAction : "all",
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : getRegionData(recode.data.city_id)
			}),
			editable : false,
			hiddenName : 'region_id',
			fieldLabel : '区县',
			anchor:'95%',
			displayField : "name",
			valueField : "id",
			mode : "local",
			value:0,//默认值
			emptyText : "请选择"
		});
		
		function getBoxSrc(file_btn){
			if(recode && recode.data){
				if(file_btn==1){
					var url1 = recode.data.scene_main_img_url;
					if(url1){
						return url1;
					}
				}else if(file_btn==2){
					var url2 = recode.data.scene_front_img_url;
					if(url2){
						return url2;
					}
				}else if(file_btn==3){
					var url3 = recode.data.scene_side_img_url;
					if(url3){
						return url3;
					}
				}
			}
			return 'img/nofoundimage.png';
		}
		
		
		var imageShow_box1=new Ext.BoxComponent({
            xtype: 'box',
            id:'imageShow_box1',
              autoEl: {   
                   width: 90,
                   height: 85,
                   tag: 'img',   
                   id:'scene_main_img_url',
                   type: 'image',   
                   src: getBoxSrc(1),//'images/nofoundimage.png',
                   style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:140px;height:140px;text-align:center;',                           
                   complete: 'off'
               }
        });
		var imageShow_box2=new Ext.BoxComponent({
            xtype: 'box',
            id:'imageShow_box2',
              autoEl: {   
                   width: 90,
                   height: 85,
                   tag: 'img',   
                   type: 'image',   
                   src: getBoxSrc(2),//'images/nofoundimage.png',
                   style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:140px;height:140px;text-align:center;',                           
                   complete: 'off'
               }
        });
		var imageShow_box3=new Ext.BoxComponent({
            xtype: 'box',
            id:'imageShow_box3',
              autoEl: {   
                   width: 90,
                   height: 85,
                   tag: 'img',   
                   type: 'image', 
                   id:'',
                   src: getBoxSrc(3),//'images/nofoundimage.png',
                   style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:140px;height:140px;text-align:center;',                           
                   complete: 'off'
               }
        });
		
		function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
		function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
		function setBoxValue(file_btn,url){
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
//            	 imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
                   imageShow_box_dom.src = window.URL.createObjectURL(file);
            } 
             else {
                var file = uploadImage.dom.files[0];
                var imageShow_box_dom = imageShow_box.getEl().dom;
                  imageShow_box_dom.src = window.URL.createObjectURL(file);
            }
		};
		function fileUploadRender(file_btn){//图片预览
	        var uploadImage = Ext.get('upload_image'+file_btn);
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
	                	 setBoxValue(file_btn,url);
	                } else {
	                     Ext.Msg.alert('提示','请选择图片类型的文件！');
	                 }
	            }   
	        }, this);
	    }; 
	    var ne_up_panel1 =new Ext.Panel({
            id:'compPanel1',
            layout:'form',
            items: [
            {
            	layout:'column',border:false,
            	items:[{
                    layout:'form',
                    hidden:true,
                    items:[{
                        xtype: 'textfield',
                        id: 'upload_image1',
                        name: 'scene_main_img',
                        inputType: 'file',
                        buttonOnly: true,
                        hideLabel: true,
                        fieldLabel: '上传照片',    
                        listeners: {
                            'render': function(){fileUploadRender('1');}
                        }
                    },{
                        xtype: 'textfield',
                        id: 'upload_image2',
                        name: 'scene_front_img',
                        inputType: 'file',
                        buttonOnly: true,
                        hideLabel: true,
                        fieldLabel: '上传照片',    
                        listeners: {
                            'render':function(){fileUploadRender('2');}
                        }
                    },{
                        xtype: 'textfield',
                        id: 'upload_image3',
                        name: 'scene_side_img',
                        inputType: 'file',
                        buttonOnly: true,
                        hideLabel: true,
                        fieldLabel: '上传照片',    
                        listeners: {
                            'render': function(){fileUploadRender('3');}
                        }
                    }]
                }                                              
            ]},
            {layout:'column',border:true,
            	items:[
                {
                    columnWidth:0.33,
                    layout:'form',
                    buttonAlign: 'center',//居中
                    buttons: [{
                        xtype: 'button',
                        text : '场景图片1',
        				handler : function() {
        					file_btn='1';
        					Ext.get('upload_image1').dom.click(); 
        				}
                    }],//按钮
                    items:[ imageShow_box1
                    ]
                },{
                    columnWidth:0.33,
                    layout:'form',
                    buttonAlign: 'center',//居中
                    buttons: [{
                        xtype: 'button',
                        text : '场景图片2',
        				handler : function() {
        					file_btn='2';
        					Ext.get('upload_image2').dom.click(); 
        				}
                    }],//按钮
                    items:[ imageShow_box2
                    ]
                },{
                    columnWidth:0.33,
                    layout:'form',
                    buttonAlign: 'center',//居中
                    buttons: [{
                        xtype: 'button',
                        text : '场景图片3',
        				handler : function() {
        					file_btn='3';
        					Ext.get('upload_image3').dom.click(); 
        				}
                    }],//按钮
                    items:[ imageShow_box3
                    ]
                }
            ]}
            
        ]
    });
		
//	    function updateCloudMap(gdaddress){
//			  Ext.Ajax.request({
//			    	url :encodeURI('http://restapi.amap.com/v3/geocode/geo?key=b4e73bb9059225b90cefcaba23ec6486&address='+gdaddress),
//			    	success:function(request,options){
//			    		var json = Ext.util.JSON.decode(request.responseText);
//			    		if(json!=null||json!=""){
//			    			console.log(json);
//			    			var gdaddress = json.geocodes;
//			    			var info = json.info;
//			    			if(info == "OK" && gdaddress.length>0){
//			    				var gdlocation = gdaddress[0].location;
//					    		var locationarr = gdlocation.split(",");
//					    		var gdlon = locationarr[0];
//					    		var gdlat = locationarr[1];
//					    		
//					    		Ext.getCmp("gps_lon").setValue(gdlon);
//					    		Ext.getCmp("gps_lat").setValue(gdlat);
//			    			}
//			    		}
//			    	}
//			    });
//		}
			
		
		var ne_active_info_panel=new Ext.FormPanel({
	        frame : true,
//	        baseCls : 'my-panel-no-border',  //去掉边框
	        fileUpload : true,  
	        border:false,
	        layout : 'form',
	        defaults : {
				 bodyStyle:'padding-top:5px;',
				    layout:'column'
			 },
	        items: [{
	            layout:'column',
	          items:[
	                 {
	                	 columnWidth:.5,
	                labelWidth:53,
	                labelAlign:'left',
	                layout: 'form',
	                items: [{
	                	xtype:'textfield',
	    				fieldLabel : 'SN码',
	    				id : 'ne_no',
	    				name : 'ne_no',
	    				readOnly : true,
	    				anchor:'95%',
	    				maxLength : 50,
	    			    style:'background:#E6E6E6'
	    			}
	                ]
	            },{
	                columnWidth:.5,
	                layout: 'form',
	                labelWidth:70,
	                labelAlign:'left',
	                items: [{
	                	xtype:'textfield',
	    				fieldLabel : '所属组织',
	    				name : 'company_name',
	    				id : 'company_name',
	    				anchor:'95%',
	    				maxLength : 50,
	    				readOnly : true,
	    				style:'background:#E6E6E6'
	    			}]
	            }
	        ]
	        },{
	            layout:'column',
	            bodyStyle:'padding-top:0px;',
		          items:[
		                 {
		                	 columnWidth:.5,
		                labelWidth:53,
		                labelAlign:'left',
		                layout: 'form',
		                items: [{
		                	xtype:'textfield',
		                	fieldLabel : '设备ID',
		    				id : 'ne_id',
		    				name : 'ne_id',
		    				maxLength : 50,
		    				anchor:'95%',
		    				hideLabel:true,
		    				readOnly : true,
		    				hidden : true
		    			}
		                ]
		            },{
		                columnWidth:.5,
		                layout: 'form',
		                labelWidth:53,
		                labelAlign:'left',
		                items: [{
		                	xtype:'textfield',
		    				fieldLabel : '所属组织ID',
		    				name : 'company_id',
		    				id : 'company_id',
		    				maxLength : 50,
		    				anchor:'95%',
		    				readOnly : true,
		    				hideLabel:true,
		    				readOnly : true,
		    				hidden : true
		    			}]
		            }
		        ]
		        },{
		            layout:'column',
			          items:[
			                 {
			               	columnWidth:.5,
			                labelWidth:53,
			                labelAlign:'left',
			                layout: 'form',
			                items: [{
			                	xtype:'textfield',
			                	fieldLabel : '别名',
			    				id : 'device_name',
			    				allowBlank : false,
			    				anchor:'95%',
			    				name : 'device_name',
			    				maxLength : 50
			    			}
			                ]
			            },{
			                columnWidth:.5,
			                layout: 'form',
			                items: [new Ext.form.ComboBox({
			    				triggerAction : "all",
			    				lazyInit :true,
			    				store : new Ext.data.SimpleStore({
			    					fields : [ 'id', 'name' ],
			    					data : getCacheTariffPackageData()
			    				}),
			    				editable : false,
			    				labelWidth : 50,
			    				hiddenName : 'tariff_package_id',
			    				fieldLabel : '套餐',
			    				anchor:'95%',
			    				displayField : "name",
			    				valueField : "id",
			    				mode : "local",
			    				readOnly : true,
			    				value:0,//默认值
			    				emptyText : "未指定",
			    				readOnly : true,
			    				style:'background:#E6E6E6'
			    			})]
			            }
			        ]
			        },{
			            layout:'column',
				          items:[
				                 {
				                	 columnWidth:.5,
				                labelWidth:53,
				                labelAlign:'left',
				                layout: 'form',
				                items: [{
				                	xtype:'textfield',
				                	fieldLabel : '管理人',
				                	id:'manager',
				    				name : 'manager',
				    				anchor:'95%',
				    				allowBlank : false,
				    				maxLength : 50
				    			}
				                ]
				            },{
				                columnWidth:.5,
				                layout: 'form',
				                labelWidth:90,
				                labelAlign:'left',
				                items: [{
				                	xtype:'textfield',
				                	id: 'manager_phone',
				                	name : 'manager_phone',
				                	anchor:'95%',
				    				fieldLabel : '管理人联系电话',
				    				// 校验规则：11位手机号码,7、8位固话，带3位或4位区号-7、8位号码的固话
				    				regex : /(^(1\d{10}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
				    				regexText : "请输入正确的电话号码",
				    				emptyText : "",
				    				allowBlank : false,
				    				listeners : {
				    					'blur' : function(field) {
				    						field.setValue(field.getValue().trim());
				    					}
				    				},
				    				blankText : ''
				    			}]
				            }
				        ]
				        } ,{
			            layout:'column',
				          items:[
				                 {
				                	 columnWidth:.3,
				                labelWidth:53,
				                labelAlign:'left',
				                layout: 'form',
				                items: [new Ext.form.ComboBox({
				                	id:'pro_id',
				    				triggerAction : "all",
				    				lazyInit :true,
				    				store : new Ext.data.SimpleStore({
				    					fields : [ 'id', 'name' ],
				    					data : getProvinceData()
				    				}),
				    				editable : false,
				    				hiddenName : 'province_id',
				    				fieldLabel : '省',
				    				anchor:'95%',
				    				displayField : "name",
				    				valueField : "id",
				    				mode : "local",
				    				value:0,//默认值
				    				allowBlank : false,
				    				emptyText : "请选择",
				    				listeners : {
				    				     select : function(combo, province_record, index) {
				    				    	 city_combox_m.clearValue();
				    				    	 region_combox_m.clearValue();
				    				    	 var arr = getCityData(province_record.data.id);
				    				    	 city_combox_m.store.loadData(arr);
				    				     }
				    				}
				    			})
				                ]
				            } ,{
				                columnWidth:.3,
				                layout: 'form',
				                labelWidth:30,
				                labelAlign:'left',
				                items: [city_combox_m]
				            },{
				                columnWidth:.4,
				                layout: 'form',
				                labelWidth:40,
				                labelAlign:'left',
				                items: [region_combox_m]
				            }
				        ]
				        } ,{
				            layout:'column',
					          items:[
					                 {
					                	 columnWidth:1,
					                labelWidth:53,
					                labelAlign:'left',
					                layout: 'form',
					                items: [{
					                	fieldLabel : '详细地址',
										xtype:'textfield',
					    				id : 'address',
					    				name : 'address',
					    				anchor:'97.5%',
					    				maxLength :100,
					    				allowBlank : false,
					    				listeners:{
					    					'change' : function(field){
												var gdaddress = field.getValue();
												if(!gdaddress){
													return;
												}
												
												var _region=Ext.getCmp("reg_id").getRawValue();
												if(_region){
													if(gdaddress.indexOf(_region)<0){
														gdaddress=_region+gdaddress;
													}
												}
												
												
												var _province=Ext.getCmp("pro_id").getRawValue();
												var _city=Ext.getCmp("c_id").getRawValue();
												if(_city && _city.indexOf("市辖")<0&& _city.indexOf("县")<0){
													if(gdaddress.indexOf(_city)<0){
														gdaddress=_city+gdaddress;
													}
												}
												if(_province){
													if(gdaddress.indexOf(_province)<0){
														gdaddress=_province+gdaddress;
													}
												}
//												updateCloudMap(gdaddress);
											}
											}
					    			}
					                ]
					            }
					        ]
					 },{
				            layout:'column',
					          items:[
					                 {
					               	columnWidth:.5,
					                labelWidth:53,
					                labelAlign:'left',
					                layout: 'form',
					                items: [new Ext.form.ComboBox({
					    				triggerAction : "all",
					    				lazyInit :true,
					    				store : new Ext.data.SimpleStore({
					    					fields : [ 'id', 'name' ],
					    					data : getCacheScene1Data()
					    				}),
					    				editable : false,
					    				hiddenName : 'scene1_id',
					    				fieldLabel : '大场景',
					    				displayField : "name",
					    				valueField : "id",
					    				mode : "local",
					    				anchor:'95%',
					    				allowBlank : false,
					    				value:0,//默认值
					    				emptyText : "请选择",
					    				listeners : {
					    				     select : function(combo, scene1_record, index) {
					    				    	 scene2_combox_m.clearValue();
					    				    	 var arr = getCacheScene2Data(scene1_record.data.id);
					    				    	 scene2_combox_m.store.loadData(arr);
					    				     }
					    				}
					    			})
					                ]
					            },{
					                columnWidth:.5,
					                layout: 'form',
					                labelWidth:53,
					                labelAlign:'left',
					                items: [scene2_combox_m]
					            }
					        ]
					 },{
				            layout:'column',
					          items:[
					                 {
					                	 columnWidth:.5,
					                labelWidth:53,
					                labelAlign:'left',
					                layout: 'form',
					                items: [{
					                	xtype:'textfield',
					                	id : 'gps_lon',
					    				fieldLabel : '经度',
					    				name : 'gps_lon',
					    				maxLength : 50,
					    				anchor:'95%',
					    				regex : /^(\-|\+)?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,
					    				regexText : "经度，整数部分为0-180小数部分为0到6位",
					    				emptyText : "",
					    				allowBlank : false
					    			}
					                ]
					            },{
					                columnWidth:.5,
					                layout: 'form',
					                labelWidth:70,
					                labelAlign:'left',
					                items: [{
					                	xtype:'textfield',
					                	id : 'gps_lat',
					    				fieldLabel : '纬度',
					    				name : 'gps_lat',
					    				maxLength : 50,
					    				anchor:'95%',
					    				regex : /^(\-|\+)?([0-8]?\d{1}\.\d{0,6}|90\.0{0,6}|[0-8]?\d{1}|90)$/,
					    				regexText : "纬度，整数部分为0-90小数部分为0到6位",
					    				emptyText : "",
					    				allowBlank : false
					    			}]
					            }
					        ]
					},
					new Ext.Panel({
                    	xtype:'panel',
                    	html:'场景照片：<span style="color: #767676;">上传图片大小最大2M</span>' 
					}),
					new Ext.Panel({
						defaults : {
							columnWidth:1,
			                border:true,
			                layout:'form',
						 },
	                        items:[
	                          	ne_up_panel1
					]})
			        
			        ]

	    });
		
		
		//窗口
		activeWindow_ne = new Ext.Window({
			title : '激活设备',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 500,
			width : 650,
			autoShow : true,
			buttons : [ {
				text : '激活',
				id : 'active_btn',
				handler : function() {
					// 表单验证通过
					if (ne_active_info_panel.form.isValid()) {
					// 提交form
						ne_active_info_panel.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								url : webPath+'mgr/device_updateNeActiveInfo.action',
								
								params:{
									'main_img_fileName':Ext.getCmp("upload_image1").getValue(),
									'front_img_fileName':Ext.getCmp("upload_image2").getValue(),
									'side_img_fileName':Ext.getCmp("upload_image3").getValue()
								},
								success : function(form, action) {
									var flag = action.result.msg;
									if(flag=="outofprice"){
										Ext.Msg.alert("提示","激活时套餐不符合分润需求");
									}else{
                                        Ext.Msg.alert('提示', flag, function() {
                                            activeWindow_ne.close();
                                            ne_active_info_panel.form.reset();
                                            this. choiceStore_car.reload();
                                        });
									}

								},
								failure : function(form, action) {
									Ext.Msg.show({
										title : '错误提示',
										msg : '激活时发生错误!',
										buttons : Ext.Msg.OK,
										icon : Ext.Msg.ERROR
									});
								}
							});
					}
				}

			}, {
				text : '取消',
				handler : function() {
					ne_active_info_panel.form.reset();
					activeWindow_ne.close();
				}
			} ]
		});
		activeWindow_ne.add(ne_active_info_panel);
		ne_active_info_panel.getForm().loadRecord(recode);
	},
	
	show : function() {
		activeWindow_ne.show();
	}
};

