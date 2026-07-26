var file_btn='';
var delType1 = 0;
var delType2 = 0;
var delType3 = 0;
window.management_win = {
	_actionType:'',//add ,modify
	_recode:null,
	_is_bus:false,
	modiWindow_car:null,
	init : function(recode,action_type,_edit_btn_ne_info_arr) {
		this._actionType = action_type;
		this._recode = recode;
		var device_report_store = new Ext.data.Store({ 
			fields : ['reportverId', 'reportName'], 
            autoLoad: true,
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
			baseParams:{'netypeName':recode.data.kj_device_type},
			reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
		});
//		device_report_store.load();
		var device_report_combo=new Ext.form.ComboBox({
			triggerAction : "all",
//			lazyInit :false,
			mode : 'remote',
			store : device_report_store,
			labelWidth : 80,
			editable : false,
			id:'edit_device_report',
			name:'device_report',
			hiddenName : 'device_report',
			fieldLabel : '报告版本',
			anchor:'95%',
			displayField : "reportName",
			valueField : "reportverId",
			value:0,//默认值
			emptyText : "请选择",
			listeners:{
				select : function(combo, record, index) {
					//var id = record.data.roleid;
				}
			}
		});
		
		device_report_store.addListener('load', function() {
			if (recode.data.device_report){
				device_report_combo.setValue(recode.data.device_report);
			}
		});
		
		/* 数据修改 */
		var ne_base_info_panel =new Ext.Panel({
			id : 'ne_base_info_form_id',
			title : '基本信息',
			autoHeight:true,
			 border:false,
			 title:'',
			 defaults : {
				 bodyStyle:'padding-top:10px;',
				    layout:'column'
			 },
			 items : [
					{
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
					    items:[
					           {
					                items:[
										{
											xtype:'textfield',
					                        id:'ne_no',
					                        name:'ne_no',
					                        fieldLabel:'SN码',
					                        anchor:'95%',
											readOnly : true,
											allowBlank : false,
											maxLength : 50,
										    style:'background:#E6E6E6'
										}
							]},{
					            items:[
									{
										
										xtype:'textfield',
										fieldLabel : '设备ID',
										id : 'ne_id',
										name : 'ne_id',
										anchor:'95%',
										maxLength : 50,
										hideLabel:true,
										readOnly : true,
										hidden : true
									}
						]}
					]},
					{
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
                        items:[
                               {
				                    items:[
										{
											xtype:'textfield',
											fieldLabel : '所属组织',
											name : 'company_name',
											id : 'company_name',
		                                    anchor:'95%',
											readOnly : true,
											allowBlank : false,
											maxLength : 50,
										    style:'background:#E6E6E6'
										}
							]},{
			                    items:[
									{
										
										xtype:'textfield',
										fieldLabel : '所属组织ID',
										name : 'company_id',
										id : 'company_id',
										anchor:'95%',
										maxLength : 50,
										hideLabel:true,
										readOnly : true,
										hidden : true
									}
						]}
				]},
				
				{
					defaults : {
						columnWidth:.5,
		                border:false,
		                layout:'form',
		                labelWidth:80,
		                autoHeight: true,
		                labelAlign:'left',
					 },
                    items:[
                           {
			                    items:[
			                    	{
										xtype:'textfield',
										fieldLabel : '别名',
										id : 'device_name',
										allowBlank : false,
										name : 'device_name',
										anchor:'95%',
										maxLength : 50
									}
						]},{
		                    items:[
		                    	{
									xtype:'textfield',
									fieldLabel : '延迟推送(秒)',
									id : 'report_delaysecond',
									allowBlank : false,
									name : 'report_delaysecond',
									anchor:'95%',
									maxLength : 50,
									value:0,//默认值
									regex : /(^[\d]+$)/,
								}
					]}
			]},

				new Ext.Panel({
					defaults : {
						columnWidth:.5,
		                border:false,
		                layout:'form',
		                labelWidth:80,
		                autoHeight: true,
		                labelAlign:'left',
					 },
                        items:[
                               {
				                    items:[
				                    	new Ext.form.ComboBox({
				    						triggerAction : "all",
				    						lazyInit :true,
				    						store : new Ext.data.SimpleStore({
				    							fields : [ 'id', 'name' ],
				    							data : [['1','推送'],['0','不推送']]
				    						}),
				    						editable : false,
				    						labelWidth : 80,
				    						hiddenName : 'send_report_type',
				    						fieldLabel : '是否推送报告',
				    						anchor:'95%',
				    						allowBlank : false,
				    						displayField : "name",
				    						valueField : "id",
				    						mode : "local",
				    						value:1,//默认值
				    						emptyText : "请选择"
				    					})
							]},{
			                    items:[new Ext.form.ComboBox({
		    						triggerAction : "all",
		    						lazyInit :true,
		    						store : new Ext.data.SimpleStore({
		    							fields : [ 'id', 'name' ],
		    							data : [['1','可查看'],['0','不可查看']]
		    						}),
		    						editable : false,
		    						labelWidth : 80,
		    						hiddenName : 'is_report_visible',
		    						fieldLabel : '移动端可查看',
		    						anchor:'95%',
		    						allowBlank : false,
		    						displayField : "name",
		    						valueField : "id",
		    						mode : "local",
		    						value:1,//默认值
		    						emptyText : "请选择"
		    					})
						]}
				]}),
				new Ext.Panel({
					defaults : {
						columnWidth:.9,
		                border:false,
		                layout:'form',
		                labelWidth:115,
		                autoHeight: true,
		                labelAlign:'left',
					 },
                        items:[
                               {
				                    items:[
										{
											xtype:'textfield',
											fieldLabel : '每人每日可检测次数',
											id : 'daily_each_check_count_e',
											width:50,
											allowBlank : false,
											name : 'daily_each_check_count',
											anchor:'60%',
											value:0,//默认值
											regex : /(^[\d]+$)/,
											listeners: {
												render: function(obj) {
													var font=document.createElement("font");
													font.setAttribute("color","red");
													font.setAttribute("font-size","16px");
													var tips=document.createTextNode('*注：0为不限制检测次数');//这个就是后面的文字提示信息
													font.appendChild(tips);
													obj.el.dom.parentNode.appendChild(font);
												}
											}
										}	
							]}
//                               ,{
//			                    items:[
//										{
//											html:'<span style="color:red;font-size:16px">*注：0为不限制</span>'
//										}	
//							]}
				]}),
					new Ext.Panel({
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
	                        items:[
	                               {
					                    items:[
											{
												xtype:'textfield',
												id : 'manager',
												fieldLabel : '管理人',
												anchor:'95%',
												allowBlank : false,
												name : 'manager',
												maxLength : 50
											}
								]},{
				                    items:[
										{
											xtype:'textfield',
											id : 'manager_phone',
											fieldLabel : '管理人电话',
											// 校验规则：11位手机号码,7、8位固话，带3位或4位区号-7、8位号码的固话
											regex : /(^(1\d{10}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
											regexText : "请输入正确的电话号码",
											emptyText : "",
											
											name : 'manager_phone',
											anchor:'95%',
											allowBlank : false,
											listeners : {
												'blur' : function(field) {
													field.setValue(field.getValue().trim());
												}
											},
											blankText : ''
											}
							]}
					]}),
					
					new Ext.Panel({
	                        items:[
	                               {
		                                columnWidth:1,
		                                border:false,
		                                layout:'form',
		                                labelWidth:80,
		                                autoHeight: true,
		                                labelAlign:'left',
					                    items:[
											{
												xtype:'textfield',
												id : 'remark',
												fieldLabel : '备注',
												name : 'remark',
												anchor:'98%',
												maxLength : 150,
											},	{
												xtype:'textfield',
												id : 'delUrl1',
												fieldLabel : '删除图片1',
												name : 'delUrl1',
												hideLabel:true,
												readOnly : true,
												hidden : true
											},	{
												xtype:'textfield',
												id : 'delUrl2',
												fieldLabel : '删除图片2',
												name : 'delUrl2',
												hideLabel:true,
												readOnly : true,
												hidden : true
											},	{
												xtype:'textfield',
												id : 'delUrl3',
												fieldLabel : '删除图片3',
												name : 'delUrl3',
												hideLabel:true,
												readOnly : true,
												hidden : true
											}
								]}
					]})
			]

		});
		var scene2_combox_m=new Ext.form.ComboBox({
			triggerAction : "all",
			lazyInit :true,
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : getCacheScene2Data(recode.data.scene1_id)
			}),
			editable : false,
			labelWidth : 80,
			hiddenName : 'scene2_id',
			fieldLabel : '小场景',
			anchor:'95%',
			allowBlank : false,
			displayField : "name",
			valueField : "id",
			mode : "local",
			value:0,//默认值
			emptyText : "请选择"
		});
		var city_combox_m=new Ext.form.ComboBox({
			id:"c_id",
			triggerAction : "all",
			lazyInit :true,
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
			allowBlank : false,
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
			lazyInit :true,
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : getRegionData(recode.data.city_id)
			}),
			editable : false,
			hiddenName : 'region_id',
			fieldLabel : '区县',
			anchor:'95%',
//			allowBlank : false,
			displayField : "name",
			valueField : "id",
			mode : "local",
			value:0,//默认值
			emptyText : "请选择"
		});
		var ne_management_info_panel =new Ext.Panel({
			id : 'ne_management_info_form_id',
			autoHeight:true,
			 border:false,
			 title:'',
			 defaults : {
				 bodyStyle:'padding-top:10px;',
				    layout:'column'
			 },
			 items : [
					{
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
                        items:[
                               {
				                    items:[
										new Ext.form.ComboBox({
										triggerAction : "all",
										lazyInit :true,
										store : new Ext.data.SimpleStore({
											fields : [ 'id', 'name' ],
											data : getPaymentTypeData()
										}),
										mode : "local",
			
										editable : false,
										labelWidth : 80,
										hiddenName : 'payment_type',
										fieldLabel : '支付界面版本',
										anchor:'95%',
										allowBlank : false,
										displayField : "name",
										valueField : "id",
										value:0,//默认值
										emptyText : "请选择"
										
									})
							]},{
				            items:[
				                   device_report_combo
						]}
				]},
				
                {
                	defaults : {
						columnWidth:.33,
		                border:false,
		                layout:'form',
		                labelWidth:80,
		                autoHeight: true,
		                labelAlign:'left',
					 },
                    items:[
                          /* {
			                    items:[
									new Ext.form.ComboBox({
									triggerAction : "all",
									lazyInit :true,
									store : new Ext.data.SimpleStore({
										fields : [ 'id', 'name' ],
										data : getIsVipData()
									}),
									editable : false,
									labelWidth : 80,
									hiddenName : 'is_vip',
									fieldLabel : 'VIP',
									anchor:'95%',
									displayField : "name",
									valueField : "id",
									mode : "local",
									value:0,//默认值
									emptyText : "请选择"
								})
						]},*/{
		                    items:[
									new Ext.form.ComboBox({
										triggerAction : "all",
										lazyInit :true,
										store : new Ext.data.SimpleStore({
											fields : [ 'id', 'name' ],
											data : getUserRegisterVerData()
										}),
										editable : false,
										labelWidth : 80,
										hiddenName : 'user_register_ver',
										fieldLabel : '用户注册版本',
										anchor:'95%',
										displayField : "name",
										valueField : "id",
										mode : "local",
										value:0,//默认值
										emptyText : "请选择"
									})	
						]},{
		                    items:[
								new Ext.form.ComboBox({
									triggerAction : "all",
									lazyInit :true,
									store : new Ext.data.SimpleStore({
										fields : [ 'id', 'name' ],
										data : getGuideTypeData()
									}),
									editable : false,
									labelWidth : 80,
									hiddenName : 'guide_type',
									fieldLabel : '建议版本',
									anchor:'95%',
									displayField : "name",
									valueField : "id",
									mode : "local",
									value:0,//默认值
									emptyText : "请选择"
								})	
					]},{
	                    items:[
								new Ext.form.ComboBox({
								triggerAction : "all",
								lazyInit :true,
								store : new Ext.data.SimpleStore({
									fields : [ 'id', 'name' ],
									data : getIsBlackListData()
								}),
								editable : false,
								labelWidth : 80,
//								id : 'is_blacklist',
//								name:'is_blacklist',
								hiddenName:'is_blacklist',
								fieldLabel : '首次免费',
								anchor:'95%',
								displayField : "name",
								valueField : "id",
								
								mode : "local",
								value:0,//默认值
								emptyText : "请选择"
							})
					]}
			]},/*
					new Ext.Panel({
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
	                        items:[
	                               {
					                    items:[
											new Ext.form.ComboBox({
											triggerAction : "all",
											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getIsAgeData()
											}),
											editable : false,
											labelWidth : 80,
											hiddenName : 'is_age',
											fieldLabel : '计算用户年龄',
											anchor:'95%',
											displayField : "name",
											valueField : "id",
											mode : "local",
											value:0,//默认值
											emptyText : "请选择"
										})
								]},{
				                    items:[
										new Ext.form.ComboBox({
										triggerAction : "all",
										lazyInit :true,
										store : new Ext.data.SimpleStore({
											fields : [ 'id', 'name' ],
											data : getIsUserDimensionData()
										}),
										editable : false,
										labelWidth : 80,
										hiddenName : 'is_user_dimension',
										fieldLabel : '计算用户维度',
										anchor:'95%',
										displayField : "name",
										valueField : "id",
										mode : "local",
										value:0,//默认值
										emptyText : "请选择"
									})
							]}
					]}),*/new Ext.Panel({
	                	defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
	                    items:[
	                          /* {
				                    items:[
										new Ext.form.ComboBox({
											triggerAction : "all",
											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getCacheDeviceTypeData()
											}),
											editable : false,
											labelWidth : 80,
											anchor:'95%',
											hiddenName : 'device_type',
											fieldLabel : '类型',
											width : 80,
											displayField : "name",
											valueField : "id",
											mode : "local",
											value:1,//默认值
											emptyText : "请选择"
										})
							]},*/
				]}),
					new Ext.Panel({
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:80,
			                autoHeight: true,
			                labelAlign:'left',
						 },
	                        items:[
	                               {
				                    items:[

											new Ext.form.ComboBox({
											id:'tariff',
											triggerAction : "all",
//											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getCacheTariffPackageData()
											}),
											editable : false,
											labelWidth : 80,
											hiddenName : 'tariff_bus',
											fieldLabel : '运营套餐',
											anchor:'95%',
											
											displayField : "name",
											valueField : "id",
											mode : "local",
//											value:0,//默认值
											emptyText : "请选择",
											listeners : {
											     select:function(combo ,re , index  ){
											    	 open2closeField("rent_tariff",true,'');
											    	 Ext.getCmp("rent_panel").disable();
											    	 Ext.getCmp("add_rent_count").disable();
											    	 Ext.getCmp("add_rent_count").setValue();
											    	 Ext.getCmp("tariff_package_id").setValue(re.data.id);
											     }
											}
									    })
								]},{
				                    items:[
										new Ext.form.ComboBox({
											id:'device_t',
											triggerAction : "all",
//											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getCacheDeviceTypeIdData()
											}),
											editable : false,
											labelWidth : 80,
											hiddenName : 'device_type_id',
											anchor:'95%',
											fieldLabel : '运营版本',
											width : 80,
											displayField : "name",
											valueField : "id",
											mode : "local",
											value:0,//默认值
											emptyText : "请选择",
											listeners : {
											    select : function() {
											    	 var dt = Ext.getCmp("device_t");
											    	 var type_id = dt.value;
											    	 deviceTypeChange(type_id);
											     }
											}
										})	
							]}
					]}),new Ext.Panel({
						defaults : {
			                border:false,
			                layout:'form',
			                autoHeight: true,
			                labelAlign:'left',
			                labelWidth : 80
						 },
	                        items:[
	                               {
	                            	   columnWidth:.5,
				                    items:[

											new Ext.form.ComboBox({
											id:'handle_mode_e',
											triggerAction : "all",
//											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getHandleModeData()
											}),
											editable : false,
											hiddenName : 'handle_mode',
											fieldLabel : '业务模式',
											anchor:'95%',
											
											displayField : "name",
											valueField : "id",
											mode : "local",
											value:0,//默认值
											emptyText : "请选择"
									    })
								]}
					]}),
					
					new Ext.Panel({
						defaults : {
			                border:false,
			                layout:'form',
			                autoHeight: true,
			                labelAlign:'left',
			                labelWidth : 80
						 },
	                        items:[
	                               {
	                            	   columnWidth:.5,
				                    items:[

											new Ext.form.ComboBox({
											id:'report_source_e',
											triggerAction : "all",
//											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getReportSourceData()
											}),
											editable : false,
											hiddenName : 'report_source',
											fieldLabel : '报告来源',
											anchor:'95%',
											
											displayField : "name",
											valueField : "id",
											mode : "local",
											value:1,//默认值
											emptyText : "请选择"
									    })
								]}
					]})
					,
					new Ext.Panel({
						
						defaults : {
							columnWidth:.5,
			                border:true,
			                layout:'form',
			                autoHeight: true,
			                labelWidth : 80,
			                labelAlign:'left',
						 },
	                        items:[
	                               {
				                    items:[

											new Ext.form.ComboBox({
											id:'rent_tariff',
											triggerAction : "all",
											lazyInit :true,
											store : new Ext.data.SimpleStore({
												fields : [ 'id', 'name' ],
												data : getCacheRentTariffPackageData()
											}),
											editable : false,
											labelWidth : 80,
											hiddenName : 'tariff_rent',
											fieldLabel : '租赁套餐',
											anchor:'95%',
											displayField : "name",
											valueField : "id",
											mode : "local",
//											value:0,//默认值
											emptyText : "请选择",
											listeners : {
												 select:function(combo ,re , index  ){
											    	 open2closeField("tariff",true,'');
											    	 Ext.getCmp("rent_panel").enable();
											    	 Ext.getCmp("add_rent_count").enable();
											    	 Ext.getCmp("tariff_package_id").setValue(re.data.id);
											     }
											}
									    }),new Ext.Panel({
					                    	xtype:'panel',
					                    	id:"rent_panel",
					                    	html:'套餐总次数：<span id="recharge_insepect_count" style="color: #767676;">0</span><span id="add_insepect_count" style="color: #FF0000;"></span>,已用次数：<span id="inspected_count" style="color: #767676;">0</span>,剩余次数：<span id="re_inspected_count" style="color: #767676;">0</span>' 
										}),{xtype:'textfield',
												id : 'tariff_package_id',
												fieldLabel : '套餐',
												anchor:'95%',
												width : 80,
												emptyText:'',
												name : 'tariff_package_id',
												hideLabel:true,
												hidden : true,
												maxLength : 50}
								]},{
				                    items:[
										{xtype:'textfield',
											id : 'add_rent_count',
											fieldLabel : '新充值次数',
											anchor:'95%',
											width : 80,
											regex : /^(\-|\+)?[1-9]\d*$/,
											regexText : "正数为充次数，负数为扣次数",
											name : 'add_rent_count',
											maxLength : 50,
											listeners:{
												change :function(field ,newValue,oldValue){
													if(!newValue){
														return;
													}
													if(!field.isValid()){
														return;
													}
													var re_new_value=Number(recode.data.recharge_insepect_count)+Number(newValue);
													if(re_new_value<0){
														Ext.Msg.alert('提示', "套餐总次数不可小于0");
														field.markInvalid("套餐总次数不可小于0");
														return;
													}
													var sign="";
													var re = /^[1-9][0-9]*$/ ; 
													var result = re.test(newValue);
													if(result){
														sign="+";
											        };
											        var re_value=Number(recode.data.recharge_insepect_count)-Number(recode.data.inspected_count)+Number(newValue);
											        if(re_value<0){
											        	re_value=0;
											        }
													document.getElementById('add_insepect_count').innerText=sign+''+newValue;
													document.getElementById('inspected_count').innerText=recode.data.inspected_count;
													document.getElementById('re_inspected_count').innerText=re_value;
												}
											}
										}
							]}
					]}),//,hidden:true
					new Ext.Panel({
						defaults : {
			                border:false,
			                layout:'form',
			                autoHeight: true,
			                labelWidth : 80,
			                columnWidth:.5,
						 },
	                        items:[
	                               {
				                    items:[
				                           
				                           {
				                        		id: "rent_start_date",
				                        		anchor:'95%',
				                        		labelAlign: "right",
				                        		labelSeparator: "",
				                        		fieldLabel: "设备有效期:",
				                        		xtype: "textfield",
				                        		cls:'Wdate',
				                        		margin: "5, 0, 0, 5",
				                        		listeners: {
				                        			render: function (p) {
				                        				p.getEl().on('click', function () {
				                        					WdatePicker({
				                        						el: 'rent_start_date',
				                        						lang: 'zh-cn',
				                        						dateFmt: 'yyyy-MM-dd HH:mm:ss',
				                        						startDate:'%y-%M-%d 00:00:00'
				                        					});
				                        				});
				                        			}
				                        		}
				                           }
								]},{
				                    items:[
				                           {
				                        		id: "expiry_date",
				                        		anchor:'95%',
				                        		
				                        		labelAlign: "right",
				                        		labelSeparator: "",
				                        		fieldLabel: "截止到:",
				                        		xtype: "textfield",
				                        		cls:'Wdate',
				                        		margin: "5, 0, 0, 5",
				                        		listeners: {
				                        			render: function (p) {
				                        				p.getEl().on('click', function () {
				                        					WdatePicker({
				                        						el: 'expiry_date',
				                        						lang: 'zh-cn',
				                        						dateFmt: 'yyyy-MM-dd HH:mm:ss',
				                        						startDate:'%y-%M-%d 23:59:59'
				                        					});
				                        				});
				                        			}
				                        		}
				                           }
								]}
					]})
			
			]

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
                   width: 100,
                   height: 100,
                   tag: 'img',   
                   id:'scene_main_img_url',
                   type: 'image',   
                   src: getBoxSrc(1),//'images/nofoundimage.png',
                   style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:160px;height:160px;text-align:center;',                           
                   complete: 'off'
               }
        });
		var imageShow_box2=new Ext.BoxComponent({
            xtype: 'box',
            id:'imageShow_box2',
              autoEl: {   
                   width: 100,
                   height: 100,
                   tag: 'img',   
                   type: 'image',   
                   src: getBoxSrc(2),//'images/nofoundimage.png',
                   style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:160px;height:160px;text-align:center;',                           
                   complete: 'off'
               }
        });
		var imageShow_box3=new Ext.BoxComponent({
            xtype: 'box',
            id:'imageShow_box3',
              autoEl: {   
                   width: 100,
                   height: 100,
                   tag: 'img',   
                   type: 'image', 
                   id:'',
                   src: getBoxSrc(3),//'images/nofoundimage.png',
                   style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:160px;height:160px;text-align:center;',                           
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
//                var file = uploadImage.inputEl.dom.files[0];
            	 var file = uploadImage.dom.files[0];
                var imageShow_box_dom = imageShow_box.getEl().dom;
                  imageShow_box_dom.src = window.URL.createObjectURL(file);
            }
		};
		
		
		var ajaxUpload = function(id){
			var fileEl = $("#"+id)[0].files[0];//thisField.getEl().dom;
            var fd =new FormData();
            console.log(fileEl);
            fd.append('docmentFile',fileEl);
            console.log('fd',fd);
            
            $.ajax({
                type: 'POST',
//                url:webPath+'mgr/device_file1.action',
//                url : webPath+ 'plat/imgFile_execute.action',  
                url : webPath+ '/documentManage/upload_upload.action',  
                data: fd,
                processData: false, //告诉jquery要传输data对象
                contentType: false,   //告诉jquery不需要增加请求头对于contentType的设置
                success: function (data) {
	                console.log(data);
                }
            });
            
//            Ext.Ajax.request({
//                url:webPath+'mgr/device_uploadImg.action',
//                useDefaultXhrHeader:false,
//                method:'post',
//                rawData:fd,
//                headers: {
//                    "Content-Type":"multipart/form-data"   /* 最重要的部分，将Content-Type设置成null，ExtJs则会由内部的XMLHTTPRequest自动生成包含boundary的Content-Type，否则在使用rawData的情况下，ExtJs会将Content-Type设置成text/plain */
//                },
//                success:function (res,opts) {
//                	console.log(res);
//                	console.log(opts);
//                    alert('success');
//                },
//                failure:function (res,opts) {
//                	console.log(res);
//                	console.log(opts);
//                    alert('failure');
//                }
//            });

		};
		var changeFunction =  function(thisField, newObj, oldObj){
            //上传图片类型,在前台的拦截
            var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/;
            //得到选择的图片路径   
            if(newObj!=null && !Ext.isEmpty(newObj)) {
                var url = "file://" + newObj;
                 //是否是规定的图片类型   
                 if (img_reg.test(url)) {
                	 ajaxUpload(thisField.id);
                	 //setBoxValue(file_btn,url);
                } else {
                     Ext.Msg.alert('提示','请选择图片类型的文件！');
                 }
            }   
        };
		
		function fileUploadRender(file_btn){//图片预览
	        var uploadImage = Ext.get('upload_image'+file_btn);
	        uploadImage.on('change',changeFunction, this);
	    };
		var ne_up_panel =new Ext.Panel({
            id:'compPanel',
            layout:'form',
            items: [
            {
            	layout:'column',border:false,
            	items:[{
                    layout:'form',
//                    hidden:true,
                    items:[
//						new Ext.FormPanel({
//						    id:'scene_main_img_form_id',
//						    trackResetOnLoad:true,
//						    fileUpload : true,  
//						    items:[
								{
								    xtype: 'textfield',
								    id: 'upload_image1',
								    name: 'scene_main_img',
								    inputType: 'file',
								//    buttonOnly: true,
								//    hideLabel: true,
								    fieldLabel: '上传照片',    
								    listeners: {
								//        'render': function(){fileUploadRender('1');}
								    	'change':changeFunction
								    }
								}
//						    ]
//						})
                           ,{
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
                        allowBlank : false,
                        text : '场景图片1',
        				handler : function() {
        					file_btn='1';
        					Ext.get('upload_image1').dom.click(); 
        				}
                    },{
                        xtype: 'button',
                        allowBlank : false,
                        text : '删除图片',
                        id:'but1',
        				handler : function() {
        					
        						if(delType1 == 0){
        							Ext.Msg.confirm('确认', '你确定删除该图片?', function(btn) {
        							if (btn == 'yes') {//delUrl1
        								delType1 = 1;
        								Ext.getCmp("delUrl1").setValue("1");
    									Ext.getCmp("but1").setText('取消删除');
    								}	
        							});
        						}else{
        							Ext.Msg.confirm('确认', '你确定取消删除?', function(btn) {
        							delType1 = 0;
        							Ext.getCmp("delUrl1").setValue();
        							Ext.getCmp("but1").setText('删除图片');
        						});
        						}
								
        					/*var selArray = selectModelForChoice_car.getSelections();
        					if (selArray.length == 1) {
        						var record=selectModelForChoice_car.getSelections()[0];
        						if(record && record.data){
        						var scene_main_img_url =record.data.scene_main_img_url;
        						var ne_id = record.data.ne_id;
        						  Ext.Ajax.request({
        					          url: webPath + 'mgr/device_delSceneMainImgUrl.action',
        					          params: {
        									'ne_id':ne_id
        					          },
        					          success: function (request,action) {
        					              var json = Ext.util.JSON.decode(request.responseText);
        					              var msg = json.msg;
        					              Ext.Msg.alert('提示',msg);
        					              modiWindow_car.close();
        					          },
        					          failure: function () {
        					              Ext.Msg.show({
        					                  title: '错误提示',
        					                  msg: '修改时发生错误!',
        					                  buttons: Ext.Msg.OK,
        					                  icon: Ext.Msg.ERROR
        					              });
        					          }
        					      });
        						}
        					}*/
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
                        allowBlank : false,
                        text : '场景图片2',
        				handler : function() {
        					file_btn='2';
        					Ext.get('upload_image2').dom.click(); 
        				}
                    },{
                        xtype: 'button',
                        allowBlank : false,
                        text : '删除图片',
                        id:'but2',
                        handler : function() {
                        	if(delType2 == 0){
    							Ext.Msg.confirm('确认', '你确定删除该图片?', function(btn) {
    							if (btn == 'yes') {
    								delType2 = 1;
    								Ext.getCmp("delUrl2").setValue("1");
									Ext.getCmp("but2").setText('取消删除');
								}	
    							});
    						}else{
    							Ext.Msg.confirm('确认', '你确定取消删除?', function(btn) {
    								delType2 = 0;
    								Ext.getCmp("delUrl2").setValue();
    							Ext.getCmp("but2").setText('删除图片');
    							});
    						}
                        	
                        	
                        	/*	var selArray = selectModelForChoice_car.getSelections();
        					if (selArray.length == 1) {
        						var record=selectModelForChoice_car.getSelections()[0];
        						if(record && record.data){
        						var scene_main_img_url =record.data.scene_main_img_url;
        						var ne_id = record.data.ne_id;
        						  Ext.Ajax.request({
        					          url: webPath + 'mgr/device_delSceneFrontImgUrl.action',
        					          params: {
        									'ne_id':ne_id
        					          },
        					          success: function (request,action) {
        					              var json = Ext.util.JSON.decode(request.responseText);
        					              var msg = json.msg;
        					              Ext.Msg.alert('提示',msg);
        					              modiWindow_car.close();
        					          },
        					          failure: function () {
        					              Ext.Msg.show({
        					                  title: '错误提示',
        					                  msg: '修改时发生错误!',
        					                  buttons: Ext.Msg.OK,
        					                  icon: Ext.Msg.ERROR
        					              });
        					          }
        					      });
        						}
        					}*/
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
                        allowBlank : false,
                        text : '场景图片3',
        				handler : function() {
        					file_btn='3';
        					Ext.get('upload_image3').dom.click(); 
        				}
                    },{
                        xtype: 'button',
                        allowBlank : false,
                        text : '删除图片',
                        id:'but3',
                        handler : function() {
                        	if(delType3 == 0){
    							Ext.Msg.confirm('确认', '你确定删除该图片?', function(btn) {
    							if (btn == 'yes') {
    								delType3 = 1;
    								Ext.getCmp("delUrl3").setValue("1");
									Ext.getCmp("but3").setText('取消删除');
								}	
    							});
    						}else{
    							Ext.Msg.confirm('确认', '你确定取消删除?', function(btn) {
    								delType3 = 0;
    								Ext.getCmp("delUrl3").setValue();
    								Ext.getCmp("but3").setText('删除图片');
    							});
    						}
        					/*var selArray = selectModelForChoice_car.getSelections();
        					if (selArray.length == 1) {
        						var record=selectModelForChoice_car.getSelections()[0];
        						if(record && record.data){
        						var scene_main_img_url =record.data.scene_main_img_url;
        						var ne_id = record.data.ne_id;
        						  Ext.Ajax.request({
        					          url: webPath + 'mgr/device_delSceneSideImgUrl.action',
        					          params: {
        									'ne_id':ne_id
        					          },
        					          success: function (request,action) {
        					              var json = Ext.util.JSON.decode(request.responseText);
        					              var msg = json.msg;
        					              Ext.Msg.alert('提示',msg);
        					              modiWindow_car.close();
        					          },
        					          failure: function () {
        					              Ext.Msg.show({
        					                  title: '错误提示',
        					                  msg: '修改时发生错误!',
        					                  buttons: Ext.Msg.OK,
        					                  icon: Ext.Msg.ERROR
        					              });
        					          }
        					      });
        						}
        					}*/
        				}
                    }],//按钮
                    items:[ imageShow_box3
                    ]
                }
            ]}
            
        ]
    });
		
//	function updateCloudMap(gdaddress){
//		  Ext.Ajax.request({
//		    	url :encodeURI('http://restapi.amap.com/v3/geocode/geo?key=b4e73bb9059225b90cefcaba23ec6486&address='+gdaddress),
//		    	success:function(request,options){
//		    		var json = Ext.util.JSON.decode(request.responseText);
//		    		if(json!=null||json!=""){
//		    			var gdaddress = json.geocodes;
//		    			var info = json.info;
//		    			if(info == "OK" && gdaddress.length>0){
//		    				var gdlocation = gdaddress[0].location;
//				    		var locationarr = gdlocation.split(",");
//				    		var gdlon = locationarr[0];
//				    		var gdlat = locationarr[1];
//				    		
//				    		Ext.getCmp("gps_lon").setValue(gdlon);
//				    		Ext.getCmp("gps_lat").setValue(gdlat);
//		    			}
//		    		}
//		    	}
//		    });
//	}
		
		
		var ne_position_info_panel =new Ext.Panel({
			id : 'ne_position_info_form_id',
			autoHeight:true,
			 border:false,
			 title:'',
			 defaults : {
				 bodyStyle:'padding-top:10px;',
				    layout:'column'
			 },
			 items : [
					{
						defaults : {
							columnWidth:0.33,
			                border:false,
			                layout:'form',
			                labelWidth:53,
			                autoHeight: true,
			                labelAlign:'left'
						 },
					    items:[
					           {
					                items:[
										new Ext.form.ComboBox({
											id:"pro_id",
											triggerAction : "all",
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
							]},
							{
					                items:[
										city_combox_m
							]},
							{
					                items:[
										region_combox_m
							]}
					]},
					{
						defaults : {
							columnWidth:1,
			                border:false,
			                layout:'form',
			                labelWidth:53,
			                autoHeight: true,
			                labelAlign:'left',
						 },
						 items:[
	                               {
					                    items:[
											{
												xtype:'textfield',
												id : 'address',
												anchor:'95%',
												fieldLabel : '详细地址',
												allowBlank : false,
												name : 'address',
												maxLength : 50,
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
//														updateCloudMap(gdaddress);
													}
													}
											}
								]}
					]},
				
                {
                	defaults : {
						columnWidth:.5,
		                border:false,
		                layout:'form',
		                labelWidth:53,
		                autoHeight: true,
		                labelAlign:'left',
					 },
                    items:[{
			                    items:[new Ext.form.ComboBox({
										triggerAction : "all",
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
						]},{
	                    items:[
								scene2_combox_m
					]}
				]},
					new Ext.Panel({
						defaults : {
							columnWidth:.5,
			                border:false,
			                layout:'form',
			                labelWidth:53,
			                autoHeight: true,
			                labelAlign:'left',
						 },
	                        items:[
	                               {
					                    items:[{
					                    	xtype:'textfield',
											id : 'gps_lon',
											fieldLabel : '经度',
											anchor:'95%',
											name : 'gps_lon',
											allowBlank : false,
											maxLength : 50,
											regex : /^(\-|\+)?(((\d|[1-9]\d|1[0-7]\d|0{1,3})\.\d{0,6})|(\d|[1-9]\d|1[0-7]\d|0{1,3})|180\.0{0,6}|180)$/,
											regexText : "经度，整数部分为0-180小数部分为0到6位",
											emptyText : ""
										}
								]},{
				                    items:[
										{
											xtype:'textfield',
											id : 'gps_lat',
											fieldLabel : '纬度',
											allowBlank : false,
											name : 'gps_lat',
											maxLength : 50,
											anchor:'95%',
											regex : /^(\-|\+)?([0-8]?\d{1}\.\d{0,6}|90\.0{0,6}|[0-8]?\d{1}|90)$/,
											regexText : "纬度，整数部分为0-90小数部分为0到6位",
											emptyText : ""
										}
							]}
					]}),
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
	                          	ne_up_panel
					]})
			]

		});
		
		var ne_base_info_tab= new Ext.Panel({
			title : '基本信息',
			items : [ne_base_info_panel],
			id : 'ne_base_info_tab'
		});
		var ne_management_info_tab= new Ext.Panel({
			title : '维护信息',
			items : [ne_management_info_panel],//
			id : 'ne_management_info_tab'
		});
		var ne_position_info_tab = new Ext.Panel({
			title : '位置信息',
			items : [ne_position_info_panel],//，ne_up_panel
			id : 'ne_position_info_tab'
		});
		var ne_info_arr=[];
		var length = _edit_btn_ne_info_arr.length;
		for(var i=0;i<length;i++){
			if(Ext.getCmp(_edit_btn_ne_info_arr[i])){
				ne_info_arr.push(Ext.getCmp(_edit_btn_ne_info_arr[i]));
			}
		}
		var ne_tab = new Ext.TabPanel({
			id:'ne_tab',
			region : 'center',
			margins : '3 3 3 3',
			activeTab : 0,
			autoDestroy: false,
			defaults : {
				width : 650,
				height : 400,
				autoScroll : false,
				layout : 'fit',
				frame : true
			},
			deferredRender:false,//是否第一次显示就渲染所有tab（默认为true）
            layoutOnTabChange:true,
			items :ne_info_arr//[ne_base_info_tab,ne_management_info_tab,ne_position_info_tab]
			
		});

		
		
		var ne_info_formPanel=new Ext.FormPanel({//作为TabPanel的容器
            id:'ne_info_form_id',
            trackResetOnLoad:true,
            fileUpload : true,  
            items:[
                ne_tab
            ]
        });
		
		//窗口
		modiWindow_car = new Ext.Window({
			title : '修改设备信息',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			height : 500,
			width : 650,
			items:[ne_info_formPanel],
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'or_save',
				handler : function() {
					console.log('19');

					// 表单验证通过
					if (ne_info_formPanel.form.isValid() ) {
						if(!ne_info_formPanel.form.isDirty()){
							var action_type_name="";
							if(action_type=="modify"){
								action_type_name="修改数据";
							}else{
								action_type_name="新增数据";
							}
							Ext.Msg.alert('提示', "数据未改变，请"+action_type_name+"后再保存");
							return;
						}
						ne_info_formPanel.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								url : webPath+'mgr/device_updateNeInfo.action',
								params : {
									timestamp : (new Date()).valueOf()
								},
								success : function(request,options) {
									console.log(request);
									delType1 = 0;
									delType2 = 0;
									delType3 = 0;
									
									var flag  ;//action.result.msg;
									Ext.Msg.alert('提示', flag, function() {
										modiWindow_car.close();
										ne_info_formPanel.form.reset();
										this. choiceStore_car.reload();
									});
								},
								failure : function(form, action) {
									console.log('failure',action);
									Ext.Msg.alert('提示', action.result.msg);
								}
							});
					}else{
						Ext.Msg.alert('提示', "数据非法");
					}
				}

			}, {
				text : '取消',
				handler : function() {
					ne_info_formPanel.form.reset();
					delType1 = 0;
					delType2 = 0;
					delType3 = 0;
					modiWindow_car.close();
				}
			} ]
		});
		
		
		
		/**
		 * 下拉框动作
		 * @param id
		 * @param open
		 */
		function open2closeField(id,open,defaultValue){
			
			if(!id){
				return;
			}
			var ta = Ext.getCmp(id);
			
			if(open){//启用，必填
//				ta.style = '';
//				ta.readOnly = false;
//				ta.expand();
				ta.enable ();
				ta.setValue(defaultValue);
			}else{//禁用
//				ta.style='background:#E6E6E6';
//				ta.style = '';
//				ta.setValue('');
//				ta.collapse();
//				ta.readOnly = true;
				ta.setValue('');
				ta.disable ();
			}
		}
		function deviceTypeChange(id){
			var rent_value = cache_rent_tariff_package_map[recode.data.tariff_package_id];
			var t=Ext.getCmp("tariff_package_id");
			var rent_p = Ext.getCmp("rent_panel");
			var add_panel=Ext.getCmp("add_rent_count");
			if(id && id==2){//运营
				_is_bus=true;
				var rent_v = recode.data.tariff_package_id;
				var _v=recode.data.tariff_package_id;
				if(rent_value){//租赁套餐
					_v="";
					rent_p.enable();
					add_panel.enable();
				}else{
					rent_v="";
					rent_p.disable();
					add_panel.disable ();
					add_panel.setValue();
				}
				open2closeField("rent_tariff",true,rent_v);
				open2closeField("tariff",true,_v==null?"":_v);
				if(t){
					t.setValue(recode.data.tariff_package_id);
				}
			}else{
				_is_bus=false;
				rent_p.disable();
				add_panel.disable();
				add_panel.setValue();
				open2closeField("tariff",false);
				open2closeField("rent_tariff",false);
				if(t){
					t.setValue("");
				}
			}
		}
		console.log(recode);
		ne_info_formPanel.getForm().loadRecord(recode);
		
		
		
		//租赁
		var _device_type_id=recode.data.device_type_id;
		deviceTypeChange(_device_type_id);
		var exporeDate = recode.data.expiry_date;
		if(exporeDate!=null && exporeDate!=''){
			Ext.getCmp("expiry_date").setValue(new Date(exporeDate.time).format("Y-m-d H:i:s"));
		}else{
			Ext.getCmp("expiry_date").setValue('');
		}
		var rent_start_date = recode.data.rent_start_date;
		if(rent_start_date!=null && rent_start_date!=''){
			Ext.getCmp("rent_start_date").setValue(new Date(rent_start_date.time).format("Y-m-d H:i:s"));
		}else{
			Ext.getCmp("rent_start_date").setValue('');
		}
		
		
	},
	
	show : function() {
		modiWindow_car.show();
		if(_is_bus){
			document.getElementById('recharge_insepect_count').innerText=this._recode.data.recharge_insepect_count;
			document.getElementById('inspected_count').innerText=this._recode.data.inspected_count;
			document.getElementById('re_inspected_count').innerText=this._recode.data.recharge_insepect_count-this._recode.data.inspected_count;
		}
		
	}
	
};

