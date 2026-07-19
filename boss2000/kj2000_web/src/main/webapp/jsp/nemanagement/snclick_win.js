function getLogisInfo(neid) {
	var province_id_c = '';
	var ne_no = '';
	var device_name = '';
	var company_name = '';
	var manager = '';
	var manager_phone = '';
	var tariff_package_id = '';
	var device_type_id = '';
	var address = '';
	var province_id = '';
	var city_id = '';
	var region_id = '';
	var scene1_id = '';
	var scene2_id = '';
	var url1 = '';
	var url2 = '';
	var url3 = '';
	var city_id_r = '';
	var scene1_id_s = '';
	var titlename = '';
	var win=null;
	
	
	
	 $.ajax({
			type : 'post',
			url : webPath+'mgr/device_selectSnMessage.action?neid='+neid,
			   dataType : "json", // 返回的数据类型，设置为JSONP方式
	           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
	           jsonpCallback: 'handleResponse', //设置回调函数名
			success : function(data) {
				if(data==null || data.data==null || data.data.length==0){
					Ext.Msg.alert("提示","设备已变更归属，无权限查看此设备");
					return;
				}
				 win.show();
				ne_no = data.data[0].ne_no  ;
				device_name = data.data[0].device_name  ;
				company_name = data.data[0].company_name  ;
				manager = data.data[0].manager  ;
				manager_phone = data.data[0].manager_phone  ;
				tariff_package_id = data.data[0].tariff_package_id  ;
				device_type_id = data.data[0].device_type_id  ;
				address = data.data[0].address  ;
				province_id = data.data[0].province_id  ;
				//console.log(cache_city_map(data.data[0].city_id));
				city_id = data.data[0].city_id  ;
				region_id = data.data[0].region_id  ;
				scene1_id = data.data[0].scene1_id  ;
				scene2_id  = data.data[0].scene2_id  ;
				url1 = data.data[0].scene_main_img_url  ;
				url2 = data.data[0].scene_front_img_url  ;
				url3 = data.data[0].scene_side_img_url  ;
				province_id_c = data.data[0].province_id  ;
				city_id_r =data.data[0].city_id  ;
				scene1_id_s =data.data[0].scene1_id  ;
				if(device_name==null||device_name==''){
					titlename = ne_no;
				}else{
					titlename = device_name;
				}

			   	Ext.getCmp("ne_no").setValue(ne_no); 
				 Ext.getCmp("company_name").setValue(company_name); 
				 Ext.getCmp("manager").setValue(manager); 
				 Ext.getCmp("manager_phone").setValue(manager_phone); 
				 Ext.getCmp("tariff").setValue(tariff_package_id); 
				 Ext.getCmp("device_t").setValue(device_type_id); 
				 Ext.getCmp("address").setValue(address); 
				
				 Ext.getCmp("province_i").setValue(province_id); 
				 city_arr=getCityData(province_id_c);
				 Ext.getCmp("city_i").setValue(getRender_area(city_id,cache_city_map)); 
				 Ext.getCmp("region_i").setValue(getRender_area(region_id,cache_region_map)); 
				 Ext.getCmp("scene1_i").setValue(scene1_id); 
				 Ext.getCmp("scene2_i").setValue(scene2_id_render(scene2_id)); 
				 Ext.getCmp("title_id").setTitle(titlename); 
				 Ext.getCmp('id_detail').update("<img src='"+url1+"' height='200' width='200' ></img>"+"&nbsp"+"&nbsp"+"&nbsp"+"<img src='"+url2+"' height='200' width='200' ></img>"+"&nbsp"+"&nbsp"+"&nbsp"+"<img src='"+url3+"' height='200' width='200' ></img>"); 
				
			}
		});
	 var city_store=new Ext.data.SimpleStore({
			fields : [ 'id', 'name' ],
			data :[] //getCityData(province_id_c)
		});
	 var region_store = new Ext.data.SimpleStore({
			fields : [ 'id', 'name' ],
			data : []
		});
	 var scene2_store = new Ext.data.SimpleStore({
			fields : [ 'id', 'name' ],
			data : []
		});
		var ne_base_info_panel =new Ext.Panel({
			id : 'ne_base_info_form_id',
			title : '基本信息',
			autoHeight:true,
			 border:false,
			 title:'',
			 defaults : {
				 border:false,
				 split: false,    
				 bodyStyle:'padding-top:10px;background-color:#dae7f6',
				    layout:'column'
			 },
			 items : [
					{
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                split: false,    
			                labelWidth:70,
			                bodyStyle:"background-color:#dae7f6",
			                autoHeight: true,
			                labelAlign:'left',
						 },
					    items:[{
					                items:[{
											xtype:'textfield',
					                        id:'ne_no',
					                        name:'ne_no',
					                        fieldLabel:'SN码',
					                        anchor:'95%',
											readOnly : true,
											maxLength : 50,
										    style:'background:#E6E6E6'
										}
							]},{
						items:[{
							xtype:'textfield',
	                        id:'company_name',
	                        name:'company_name',
	                        fieldLabel:'所属组织',
	                        anchor:'95%',
							readOnly : true,
							maxLength : 50,
						    style:'background:#E6E6E6'
						}
			]},{
				items:[	new Ext.form.ComboBox({
					id:'tariff',
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheTariffPackageData()
					}),
					editable : false,
					labelWidth : 80,
					hiddenName : 'tariff_package_id',
					fieldLabel : '套餐',
					anchor:'95%',
					readOnly:true,
					 style:'background:#E6E6E6',
					displayField : "name",
					valueField : "id",
					mode : "local",
			    })
			]},{
				items:[new Ext.form.ComboBox({
					id:'device_t',
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheDeviceTypeIdData()
					}),
					editable : false,
					labelWidth : 80,
					hiddenName : 'device_type_id',
					anchor:'95%',
					fieldLabel : '版本',
					width : 80,
					displayField : "name",
					valueField : "id",
					mode : "local",
					readOnly:true,
					 style:'background:#E6E6E6',
				})
	]},{
		items:[{
			xtype:'textfield',
            id:'manager',
            name:'manager',
            fieldLabel:'管理人',
            anchor:'95%',
			readOnly : true,
			maxLength : 50,
		    style:'background:#E6E6E6'
		}
]},{
	items:[{
		xtype:'textfield',
        id:'manager_phone',
        name:'manager_phone',
        fieldLabel:'管理人电话',
        anchor:'95%',
		readOnly : true,
		maxLength : 50,
	    style:'background:#E6E6E6'
	}
	
]},
					]},
					{
						defaults : {
							columnWidth:.3,
			                border:false,
			                layout:'form',
			                split: false,    
			                labelWidth:70,
			                autoHeight: true,
			                bodyStyle:"background-color:#dae7f6",
			                labelAlign:'left',
						 },
                        items:[
                               {
                            	   items:[
										new Ext.form.ComboBox({
											triggerAction : "all",
											id:'province_i',
//											lazyInit :true,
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
											readOnly:true,
											 style:'background:#E6E6E6',
										})
							]},{
                            		items:[new Ext.form.ComboBox({
                            			id:'city_i',
                            			triggerAction : "all",
                            			lazyInit :true,
                            			store : city_store,
                            			editable : false,
                            			hiddenName : 'city_id',
                            			fieldLabel : '市',
                            			anchor:'95%',
                            			displayField : "name",
                            			valueField : "id",
                            			mode : "local",
                            			readOnly:true,
										style:'background:#E6E6E6',
                            		}),
                            	]},{
                            		items:[new Ext.form.ComboBox({
                            			triggerAction : "all",
                            			id:'region_i',
                            			lazyInit :true,
                            			store :region_store,
                            			editable : false,
                            			hiddenName : 'region_id',
                            			fieldLabel : '区县',
                            			anchor:'95%',
                            			displayField : "name",
                            			valueField : "id",
                            			mode : "local",
                            			readOnly:true,
    									style:'background:#E6E6E6',
                            		}),
                            	]}
				]},{defaults : {
					columnWidth:1,
	                border:false,
	                layout:'form',
	                split: false,    
	                labelWidth:70,
	                autoHeight: true,
	                bodyStyle:"background-color:#dae7f6",
	                labelAlign:'left',
				 },
                    items:[{
                    	items:[{
                    		xtype:'textfield',
                            id:'address',
                            name:'address',
                            fieldLabel:'地址',
                            anchor:'95%',
                    		readOnly : true,
                    		maxLength : 50,
                    	    style:'background:#E6E6E6'
                    	}
                    ]
                		}
                ]},
				{defaults : {
					columnWidth:.5,
	                border:false,
	                layout:'form',
	                split: false,    
	                labelWidth:70,
	                bodyStyle:"background-color:#dae7f6",
	                autoHeight: true,
	                labelAlign:'left',
				 },
                    items:[{
                		items:[
                    	new Ext.form.ComboBox({
							triggerAction : "all",
							id:'scene1_i',
							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheScene1Data()
							}),
							editable : false,
							labelWidth : 80,
							hiddenName : 'scene1_id',
							fieldLabel : '大场景',
							anchor:'95%',
							displayField : "name",
							valueField : "id",
							mode : "local",
							readOnly:true,
							style:'background:#E6E6E6',
							}
						)
                    	]},{
                    		items:[
                    			new Ext.form.ComboBox({
                    				triggerAction : "all",
                    				lazyInit :true,
                    				id:'scene2_i',
                    				store : scene2_store,
                    				editable : false,
                    				labelWidth : 80,
                    				hiddenName : 'scene2_id',
                    				fieldLabel : '小场景',
                    				anchor:'95%',
                    				displayField : "name",
                    				valueField : "id",
                    				mode : "local",
                    				readOnly:true,
									style:'background:#E6E6E6',
                    			})
                    	]}
                ]},	
                new Ext.Panel({
                	xtype:'panel',
                	html:'场景照片：<span style="color: #767676;"></span>' 
				}),
                new Ext.Panel({
                /*	plain: true,  
                    header: false,  
                        border: false,  
                        closable: false,  
                        draggable: false,  
                    frame:false,  
                    resizable :false,  */
                	id:'id_detail',
                	width: 650,
                    height: 250,
                	html:'',
					defaults : {
						columnWidth:.3,
						split: false,    
						bodyStyle:"background-color:#dae7f6",
		                border:true,
		                layout:'form',
					 },
					 }),
			
					 
					 
					 
					 ]});
	
	win = new Ext.Window({
				  title:'设备信息',
			      layout:'fit',       //弹出窗口内布局会充满整个窗口;
			      width: 650, 
			      id: 'title_id',
			      //设置窗口大小;
			      height: 500,
			      closeAction:'hide', //点击右上角关闭按钮后会执行的操作;
			      closable:true,     //隐藏关闭按钮;
			      draggable:true,     //窗口可拖动;
			      maximizable:false,    //窗口最大化按钮;
			      modal:true,             //设置弹窗之后屏蔽掉页面上所有的其他组件;
			      plain:true,
			      constrain:true,//保证整个窗口不会越过浏览器的边界;
			      constrainHeader:true,//值保证窗口的顶部不会越过浏览器的边界;
			     items:[ne_base_info_panel], //默认会生成Ext.Panel类型的对象;并且随窗口大小改变而改变;
			 	listeners   : {'hide':{fn: makesure}},
			     buttons:[{
			    	 text:'关闭',
			    	 handler:function(){ //点击后隐藏窗口;
			    		 win.close();
			    	  }
			    	  }]
			  });
		  function makesure(){
			  win.close();
		 }
		   
		   //------------------------------
		  
			
}
