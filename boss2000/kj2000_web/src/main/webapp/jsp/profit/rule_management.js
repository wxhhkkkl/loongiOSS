var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/profit_findFeeSplitRule.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
		      {
			name : 'rule_id'
		},
		{
			name : 'rule_name'
		}, {
			name : 'rule_type'
		},{
			name : 'create_name'
		},{
			name : 'rule_value'
		},{
		    name : 'rule_para1'
        },{
		    name : 'rule_para2'
		},{
		    name : 'enable_status'
            }])
	});

	Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
		renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
			if(store.lastOptions.params!=null){
				var pageindex=store.lastOptions.params.start;  
				return pageindex + rowIndex + 1;  
			} else {  
				 return rowIndex + 1;  
			}  

		}
	});
	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : true
	});
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([selectModelForChoice_org,
//	selectModelForChoice_stat,
		  new Ext.grid.PageRowNumberer({
	           header:'序号',
	           width : 30
	              }),
	              {
			  	header:"ruleid",
			  	width:60,
			  	dataIndex:"rule_id",
			  	hidden:true
	              },
			{
    			header : "规则名称",
    			width : 150,
    			dataIndex : 'rule_name'
    		},{
    			header : "规则类型",
    			width : 100,
    			dataIndex : 'rule_type',
    		},{
    			header : "规则详情",
    			width : 280,
    			dataIndex : '详情',
                renderer:
                function(value, cellmeta, record, rowIndex, columnIndex, store){
                    var type = record.get("rule_type");
                    var rule_value = record.get("rule_value");
                    var para = record.get("rule_para1");
                    if(type==1){
                        return "本级分润"+rule_value+"%";
                    }else if(type==2){
                        return "本级分润"+rule_value+"元/条";
                    }else if(type==3){
                        return  para+"元以内本级分润"+rule_value+"%,超出"+para+"元的部分不参与分润";
                    }
    			    return ;
                },
    		},{
    			header : "创建人",
    			width : 200,
    			dataIndex : 'create_name',
    		},{
	            header : "启用状态",
                width : 150,
                dataIndex : 'enable_status',
                renderer :activity_type_renderer
            }
    		]);
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm:selectModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [{
							text : '新增',
							iconCls :'silk-add',
							handler : function() {
								aform_rule.form.reset();
								addWindow_rule.show();
								
							}
						},{
							text : '修改',
							iconCls :'silk-add',
							handler : function(item) {
								mform_rule.form.reset();
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record=selectModelForChoice_org.getSelections()[0];
									var data = record.data;
									var rule_id= data.rule_id;
									var flag='';
									Ext.Ajax.request({
										url : webPath+'mgr/profit_checkRuleUserOrNot.action',
										params : {'rule_id':rule_id},
										success : function(request,action) {
											var json = Ext.util.JSON.decode(request.responseText);
											if(json.msg==='0'){
												flag=true;
											}else{
												flag=false;
											}
                                            if(flag){
                                                var type = record.get("rule_type");
                                                var rule_value = record.get("rule_value");
                                                var rule_para = record.get("rule_para1");
                                                var rule_name = record.get("rule_name");
                                                Ext.getCmp("rule_name_m").setValue(rule_name);
                                                Ext.getCmp("rule_id_m").setValue(record.get("rule_id"))
												if(type==1){
													Ext.getCmp("ruleType_m1").setValue(true);
                                                    Ext.getCmp("rule1_m").setValue(rule_value);
                                                }else if(type==2){
                                                    Ext.getCmp("ruleType_m2").setValue(true);
                                                    Ext.getCmp("rule2_m").setValue(rule_value);
                                                }else if(type==3){
                                                    Ext.getCmp("ruleType_m3").setValue(true);
                                                    Ext.getCmp("rule3_m").setValue(rule_para);
                                                    Ext.getCmp("rule4_m").setValue(rule_value);
                                                }
                                                modiWindow_rule.show();
                                            }else{
                                                Ext.Msg.alert('提示','已经应用的规则不可修改');
                                            }

										}
									});

								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
                                reloadData();
								
							}
						},{
							text : '删除',
							iconCls :'silk-add',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var rule_id = record.get("rule_id");
									var flag = '';
									Ext.Ajax.request({
										url: webPath + 'mgr/profit_checkRuleUserOrNot.action',
										params: {'rule_id': rule_id},
										success: function (request, options) {
											var json = Ext.util.JSON.decode(request.responseText);
											if (json.msg === '0') {
												flag = true;
											} else {
												flag = false;
											}
											if (flag) {
                                                Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
                                                    if (btn == 'yes') {
                                                        Ext.Ajax.request({
                                                            url: webPath + 'mgr/profit_delRuleById.action',
                                                            params: {'rule_id': rule_id},
                                                            success: function (request, action) {
                                                                var json = Ext.util.JSON.decode(request.responseText);

                                                                var msg = json.msg;
                                                                Ext.Msg.alert('提示', msg);
                                                                reloadData();
                                                            }
                                                        })
                                                    }
                                                })
											} else {
												Ext.Msg.alert('提示', '已经应用的规则不可删除');
											}
										}
									});

								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}

							}
						},{
							text : '启用/禁止',
							iconCls :'silk-add',
							handler : function() {
                                var record=selectModelForChoice_org.getSelections()[0];
                                var data = record.data;
                                var rule_id = data.rule_id;
								var enable_status = data.enable_status;
								if(enable_status==1){
                                    Ext.Ajax.request({
                                        url: webPath + 'mgr/profit_checkRuleUserOrNot.action',
                                        params: {'rule_id': rule_id},
                                        success: function (request, options) {
                                            var json = Ext.util.JSON.decode(request.responseText);
                                            if (json.msg === '0') {
                                                Ext.Ajax.request({
                                                    url:webPath+'mgr/profit_switchStatus.action',
                                                    params:{'rule_id':rule_id,'enable_status':enable_status},
                                                    success:function(request,action){
                                                        var json = Ext.util.JSON.decode(request.responseText);;
                                                        var msg = json.msg;
                                                        Ext.Msg.alert('提示',msg);
                                                        reloadData();
                                                    }
                                                });
                                            } else {
                                                Ext.Msg.alert("提示","已经应用的规则不可禁用");
                                            }

                                        }
                                    });
								}else{
                                    Ext.Ajax.request({
                                        url:webPath+'mgr/profit_switchStatus.action',
                                        params:{'rule_id':rule_id,'enable_status':enable_status},
                                        success:function(request,action){
                                            var json = Ext.util.JSON.decode(request.responseText);;
                                            var msg = json.msg;
                                            Ext.Msg.alert('提示',msg);
                                            reloadData();
                                        }
                                    });
								}

							}
						}],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      };
	
  	
	var aform_rule = new Ext.FormPanel(
			{
				id : 'add-form',
				frame:true,
				width:450,
				height:200,
				 border:false,
				 title:'',
				items : [{
							layout:'column',
							items:[{
								columnWidth: .95,
								layout: 'form',
								items: [
									{
										xtype: "textfield",
										name: "rule_name",
										id: "rule_name_a",
										labelWidth: 170,
										fieldLabel: '分润规则名称',
										width: 180,
										allowBlank: false

									}]
							},{
                                columnWidth:.1,
                                layout:'form',
                                items:[
                                    {
                                        xtype:"hidden",
                                        name:"rule_id",
                                        id:"rule_id_a",
                                        fieldLabel:"分润规则id",
                                        labelWidth: 1
                                    }
                                ]
                            }
							]
						},{
						layout:'column',
						items:[{
							columnWidth:.2,
							layout:'form',
							items:[{
								xtype:"radio",
								id : "ruleType", 
								name : "ruleType", 
								inputValue: '1',
								labelWidth:1,
								autoScroll : false, 
								hideLabel:true,
								boxLabel : "类型一",
								listeners : {
									'check':function (group,checked){
										if(checked){
                                            resetAformValue();
                                            Ext.getCmp("rule1_a").setReadOnly(false);
											Ext.getCmp("rule2_a").setReadOnly(true);
                                            Ext.getCmp("rule3_a").setReadOnly(true);
                                            Ext.getCmp("rule4_a").setReadOnly(true);

                                        }
                                    }
								}
							}]
						},
						{columnWidth:.5,
							layout:'form',
							items:[{
								 xtype: "numberfield",
								 id:"rule1_a",
							     name:"rule1",
							     labelWidth:9,
							     width:90,
							     fieldLabel: "分润方式",
							     minValue: 0,
							     maxValue: 100
							}]
							
						},
						new Ext.Panel({
	                    	xtype:'panel',
	                    	html:'%' 
						})]	
						},
						{
							layout:'column',
							items:[{
								columnWidth:.2,
								layout:'form',
								items:[{
									xtype:"radio",
									name:"ruleType",
									inputValue:2,
									labelWidth:1,
									hideLabel:true,
									boxLabel:"类型二",
                                    listeners : {
                                        'check':function (group,checked){
                                            if(checked){
                                                resetAformValue();
                                                Ext.getCmp("rule1_a").setReadOnly(true);
                                                Ext.getCmp("rule2_a").setReadOnly(false);
                                                Ext.getCmp("rule3_a").setReadOnly(true);
                                                Ext.getCmp("rule4_a").setReadOnly(true);

                                            }
                                        }
                                    }
								}]
							},{
								columnWidth:.5,
								layout:'form',
								items:[{
									xtype: 'numberfield',
									 id:"rule2_a",
								     name: 'rule2',
								     labelWidth:1,
								     width:90,
								     fieldLabel: '分润方式',
								     minValue: 0,
								     maxValue: 100
								}]
							},new Ext.Panel({
		                    	xtype:'panel',
		                    	html:'元/条' 
							})]
							}
						,{
							layout:'column',
							items:[
								{columnWidth:.20,
									layout:'form',
									items:[{
										xtype:"radio",
										name:"ruleType",
										inputValue:3,
										hideLabel:true,
										labelWidth:1,
										boxLabel:"类型三",
                                        listeners : {
                                            'check':function (group,checked){
                                                if(checked){
                                                    resetAformValue();
                                                    Ext.getCmp("rule1_a").setReadOnly(true);
                                                    Ext.getCmp("rule2_a").setReadOnly(true);
                                                    Ext.getCmp("rule3_a").setReadOnly(false);
                                                    Ext.getCmp("rule4_a").setReadOnly(false);

                                                }
                                            }
                                        }
									}]
								},{
									columnWidth:.50,
									layout:'form',
									items:[{
										 xtype: 'numberfield',
										 id:"rule3_a",
									     name: 'rule3',
									     labelWidth:1,
									     width:90,
									     fieldLabel: '分润方式',
									     minValue: 0,
									     maxValue: 100
									}]
								
								},new Ext.Panel({
			                    	xtype:'panel',
			                    	html:' 元,' 
								}),{
									columnWidth:.20,
									layout:'form',
									items:[{
										 xtype: 'numberfield',
										 id:"rule4_a",
									     name: 'rule4',
									     hideLabel:true,
									     width:80,
									     minValue: 0,
									     maxValue: 100
									}]
								
								},new Ext.Panel({
			                    	xtype:'panel',
			                    	html:'% ' 
								})
								]
						}]
			});
	
	function resetAformValue() {
        Ext.getCmp("rule1_a").setValue();
        Ext.getCmp("rule2_a").setValue();
        Ext.getCmp("rule3_a").setValue();
        Ext.getCmp("rule4_a").setValue();
    }
    function resetMformValue(){
        Ext.getCmp("rule1_m").setValue();
        Ext.getCmp("rule2_m").setValue();
        Ext.getCmp("rule3_m").setValue();
        Ext.getCmp("rule4_m").setValue();
	}

	var addWindow_rule = new Ext.Window({
		title : '新增分润规则',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 200,
		width : 450,
		layout:'fit',
		autoShow : true,
		buttons : [ {
			text : '保存',
			id : 'rule_save',
			handler : function() {
				var type= Ext.getCmp('ruleType').getGroupValue();
				var rule_name = Ext.getCmp("rule_name_a").getValue();
				if(type!=null&&type!=''){
					var rule_value ='';
					var rule_para='';
					if(type==1){
                        rule_value = Ext.getCmp("rule1_a").getValue();
                        rule_para=0;
					}else if(type==2){
                        rule_value = Ext.getCmp("rule2_a").getValue();
                        rule_para=0;
					}else if(type==3){
                        rule_value = Ext.getCmp("rule4_a").getValue();
                        rule_para = Ext.getCmp("rule3_a").getValue();
					}
					Ext.Ajax.request({
						url : webPath+'mgr/profit_addFeeSplitRule.action',
						params : {'rule_type' : type,'rule_value':rule_value,'rule_para':rule_para,'rule_name':rule_name},
						success : function(request,action) {
                            var json = Ext.util.JSON.decode(request.responseText);;
                            var msg = json.msg;
                            Ext.Msg.alert('提示',msg);
                            addWindow_rule.hide();
                            reloadData();
						},
						failure : function() {
							Ext.Msg.show({
								title : '错误提示',
								msg : '新增时发生错误!',
								buttons : Ext.Msg.OK,
								icon : Ext.Msg.ERROR
							});
						}
					});

				}else{
					Ext.Msg.alert('提示',"请选择一个分润规则类型");
					return;
				}
		
			}
		}, {
			text : '重置',
			handler : function() {
				aform_rule.form.reset();
			}
		}, {
			text : '取消',
			handler : function() {
				aform_rule.form.reset();
				addWindow_rule.hide();
			}
		} ]
	});
	
	addWindow_rule.add(aform_rule);//ne_info_formPanel
	var mform_rule = new Ext.FormPanel(
			{
				id : 'modify-form',
				frame:true,
				width:450,
				height:200,
				 border:false,
				 title:'',
				items : [{
							layout:'column',
							items:[{
                                columnWidth: .85,
                                layout: 'form',
                                items: [
                                    {
                                        xtype: "textfield",
                                        name: "rule_name",
                                        id: "rule_name_m",
                                        labelWidth: 170,
                                        fieldLabel: '分润规则名称',
                                        width: 180,
                                        allowBlank: false

                                    }]
                            },{
								columnWidth:.1,
								layout:'form',
								items:[
									{
										xtype:"hidden",
										name:"rule_id",
										id:"rule_id_m",
										fieldLabel:"分润规则id",
                                        labelWidth: 1
									}
								]
							}]
						},{
						layout:'column',
						items:[{
							columnWidth:.2,
							layout:'form',
							items:[{
								xtype:"radio",
								id : "ruleType_m1",
								name : "ruleType_m", 
								inputValue: '1',
                                labelWidth:1,
								autoScroll : false, 
								hideLabel:true,
								boxLabel : "类型一",
                                listeners : {
                                    'check':function (group,checked){
                                        if(checked){
                                            resetMformValue();
                                            Ext.getCmp("rule1_m").setReadOnly(false);
                                            Ext.getCmp("rule2_m").setReadOnly(true);
                                            Ext.getCmp("rule3_m").setReadOnly(true);
                                            Ext.getCmp("rule4_m").setReadOnly(true);

                                        }
                                    }
                                }
							}]
						},
						{columnWidth:.5,
							layout:'form',
							items:[{
								 xtype: "numberfield",
								 id:"rule1_m",
							     name:"rule1",
							     labelWidth:9,
							     width:90,
							     fieldLabel: "分润方式",
							     minValue: 0,
							     maxValue: 100
							}]
							
						},
						new Ext.Panel({
	                    	xtype:'panel',
	                    	html:'%' 
						})]	
						},
						{
							layout:'column',
							items:[{
								columnWidth:.2,
								layout:'form',
								items:[{
									xtype:"radio",
                                    id : "ruleType_m2",
									name:"ruleType_m",
									inputValue:2,
                                    labelWidth:1,
									hideLabel:true,
									boxLabel:"类型二",
                                    listeners : {
                                        'check':function (group,checked){
                                            if(checked){
                                                resetMformValue();
                                                Ext.getCmp("rule1_m").setReadOnly(true);
                                                Ext.getCmp("rule2_m").setReadOnly(false);
                                                Ext.getCmp("rule3_m").setReadOnly(true);
                                                Ext.getCmp("rule4_m").setReadOnly(true);

                                            }
                                        }
                                    }
								}]
							},{
								columnWidth:.5,
								layout:'form',
								items:[{
									xtype: 'numberfield',
									 id:"rule2_m",
								     name: 'rule2',
								     width:90,
								     labelWidth:1,
								     fieldLabel: '分润方式',
								     minValue: 0,
								     maxValue: 100
								}]
							},new Ext.Panel({
		                    	xtype:'panel',
		                    	html:'元/条' 
							})]
							}
						,{
							layout:'column',
							items:[
								{columnWidth:.20,
									layout:'form',
									items:[{
										xtype:"radio",
                                        id : "ruleType_m3",
										name:"ruleType_m",
										inputValue:3,
										hideLabel:true,
                                        labelWidth:1,
										boxLabel:"类型三",
                                        listeners : {
                                            'check':function (group,checked){
                                                if(checked){
                                                    resetMformValue();
                                                    Ext.getCmp("rule1_m").setReadOnly(true);
                                                    Ext.getCmp("rule2_m").setReadOnly(true);
                                                    Ext.getCmp("rule3_m").setReadOnly(false);
                                                    Ext.getCmp("rule4_m").setReadOnly(false);

                                                }
                                            }
                                        }
									}]
								},{
									columnWidth:.50,
									layout:'form',
									items:[{
										 xtype: 'numberfield',
										 id:"rule3_m",
									     name: 'rule3',
									     fieldLabel: '分润方式',
									     minValue: 0,
                                         labelWidth:1,
									     width:90,
									     maxValue: 100
									}]
								
								},new Ext.Panel({
			                    	xtype:'panel',
			                    	html:'元,' 
								}),{
									columnWidth:.20,
									layout:'form',
									items:[{
										 xtype: 'numberfield',
										 id:"rule4_m",
									     name: 'rule4',
									     hideLabel:true,
									     width:80,
									     minValue: 0,
									     maxValue: 100
									}]
								
								},new Ext.Panel({
			                    	xtype:'panel',
			                    	html:'%' 
								})
								]
						}]
			});
	var modiWindow_rule = new Ext.Window({
		title : '修改组织信息',
		modal : true,
		closeAction : 'hide',
		autoScroll : false,
		height : 200,
		width : 450,
		autoShow : true,
		buttons : [ {
			text : '保存',
			id : 'or_save',
			handler : function() {
                var type= Ext.getCmp('ruleType_m1').getGroupValue();
                var rule_name = Ext.getCmp("rule_name_m").getValue();
                var rule_id = Ext.getCmp("rule_id_m").getValue();
                console.log(type);
                if(type!=null&&type!='') {
                    var rule_value = '';
                    var rule_para = '';
                    if (type == 1) {
                        rule_value = Ext.getCmp("rule1_m").getValue();
                        rule_para = 0;
                    } else if (type == 2) {
                        rule_value = Ext.getCmp("rule2_m").getValue();
                        rule_para = 0;
                    } else if (type == 3) {
                        rule_value = Ext.getCmp("rule4_m").getValue();
                        rule_para = Ext.getCmp("rule3_m").getValue();
                    }

                    Ext.Ajax.request({
                        url: webPath + 'mgr/profit_updateFeeSplitRule.action',
                        params: {
                            'rule_type': type,
                            'rule_value': rule_value,
                            'rule_para': rule_para,
                            'rule_name': rule_name,
							'rule_id':rule_id
                        },
                        success: function (request,action) {
                            var json = Ext.util.JSON.decode(request.responseText);;
                            var msg = json.msg;
                            Ext.Msg.alert('提示',msg);
                            modiWindow_rule.hide();
                            reloadData();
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
			}
		}, {
			text : '取消',
			handler : function() {
				mform_rule.form.reset();
				modiWindow_rule.hide();
			}
		} ]
	});
	modiWindow_rule.add(mform_rule);	
	

	

Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} ],
			renderTo : 'command_pay'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	    voltage_nextPageType = 'search';
	    reloadData();
});
