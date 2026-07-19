		

function getTemplateedit(template_id,template_edit_formPanel) {
	
	Ext.Ajax.request({
				url : webPath + 'mgr/banner_initTemplateEdit.action',
				 async:true,
				 params: {'template_id': template_id},
				success : function(request, action) {
					var json = Ext.util.JSON.decode(request.responseText);
					var template_edit_panel_items=[];
					if (json && json.data && json.data.length) {
						var data = json.data;
						console.log('data',data);
						for ( var i = 0; i < data.length; i++) {
							var onePage = data[i];//一个page
							var rowList = onePage.rowList;//列集合
							var rowItems = [ ];//列集合
							if(rowList && rowList.length>0){
								for(var j=0;j<rowList.length;j++){
									var oneRow = rowList[j];//一排
									var cellItems=[];//单元格集合
									var rowName = oneRow.name;//横排名称
									var rowId = oneRow.id;//横排id
									cellItems.push({
					                	 columnWidth:.1,
							                labelWidth:100,
							                labelAlign:'left',
							                layout: 'form',
							                items: [{
							                	xtype:'textfield',
							    				fieldLabel : rowName,
//							    				id : oneRow.id,
//							    				name : oneRow.id,
							    				labelStyle: 'font-weight:bold;',
							    				readOnly : true,
							    				hidden:true
//							    				anchor:'95%',
//							    			    style:'background:#E6E6E6'
							    			}
							                ]
							            });
									var cellList = oneRow.cellList;//单元格集合
									if(cellList && cellList.length>0){
										for(var k=0;k<3;k++){
											var hiddenFlag =true;
											var label="";
											var img="";
											var fieldId="";
											var value="";
											var enable_status=true;
											var oneCell = cellList[k];//一个单元格
											if(!oneCell){
												continue;
											}
											label+=("广告位"+oneCell.banner_index);
											img = oneCell.banner_img;
											fieldId=rowId+"-"+oneCell.banner_index;
											value=oneCell.banner_name;
											enable_status = oneCell.enable_status!="1";
											if(value){//没有banner
												hiddenFlag = false;
											}
											cellItems.push({
							                	 columnWidth:.3,
									                labelWidth:53,
									                labelAlign:'left',
									                bodyBorder:true,
									                layout: 'form',
									                items: [{
									                 	xtype:'textfield',
									        			id : fieldId,
//									        			 style : 'margin:0px 30px 0px 0px',
									        			fieldLabel:label,
									        			name : fieldId,
									        			width:'85%',
//									        			autoWidth:true,
									        			value:value
//									        			anchor:'95%'
									        		}
									                ,new Ext.BoxComponent({
									                    xtype: 'box',
									                    hidden:hiddenFlag,
									                    style : 'margin:0px 0px 0px 58px',//;background:#808080
									                    disabled:enable_status,
//									                    tip:new Ext.ToolTip({
//									                        target: view.el,
//									                        delegate : '.x-grid-cell-inner',
//									                        trackMouse: true, 
//									                        renderTo: Ext.getBody(),  
//									                        listeners: {  
//									                            beforeshow: function updateTipBody(tip) {
//									                                //取cell的值
//									                                //fireFox  tip.triggerElement.textContent
//									                                //IE  tip.triggerElement.innerText 
//									                                var tipText = (tip.triggerElement.innerText || tip.triggerElement.textContent);
//									                                if (Ext.isEmpty(tipText) || Ext.isEmpty(tipText.trim()) ) {
//									                                    return false;
//									                                }
//									                                
//									                                tip.update(tipText);
//									                            }
//									                        }
//									                    }),
//									                    fieldLabel : label,
									                      autoEl: {
//									                           width: 50,
//									                           height: 20,
									                           anchor:'100%',
									                           tag: 'img',   
									                           type: 'image',   
									                           src: img,//'images/nofoundimage.png',
									                           style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);height:100px;width:250px;text-align:center;',                           
//									                           complete: 'off'
									                       }
									                })
									                ]
									            });
											
										}
									}
									
									
									var oneRowPanel = {
							            layout:'column',
							            width:'100%',
							            style : 'margin:5px 30px 5px 20px',
							            items:cellItems
							        };
									rowItems.push(oneRowPanel);
								}
							}
							var pagePanel =getPageRow1(onePage.pageName, rowItems);
							template_edit_panel_items.push(pagePanel);
							
						}
					}
					template_edit_formPanel.add(template_edit_panel_items);
					template_edit_formPanel.doLayout();
				}
			});
};

function edit_template(data,_sheet) {
	var template_edit_formPanel = new Ext.FormPanel({
		frame : true,
		// baseCls : 'my-panel-no-border', //去掉边框
		fileUpload : true,
		border : false,
		height : c_height - 60,
		autoscroll : true,
		layout : 'form',
		defaults : {
			bodyStyle : 'padding-top:6px',
			style : 'margin:5px 30px 5px 20px',
			layout : 'column'
		},
		items : [new Ext.Panel({
			autoScroll:true,
	        layout:'column',
	        items:[
				new Ext.Panel({
				  	 columnWidth:.3333,
				    labelWidth:53,
				    labelAlign:'left',
				    layout: 'form',
				    items: [{
			         	xtype:'textfield',
						fieldLabel : "模板名称",
						id : "m_template_name",
						name : "template_name",
						anchor:'95%',
						value:data.template_name,
						allowBlank:true,
						blankText:"此必填项不可为空"
					}]
				}),
				new Ext.Panel({
			       	 columnWidth:.3333,
			         labelWidth:53,
			         labelAlign:'left',
			         layout: 'form',
			         items: [{
				         	xtype:'textfield',
							fieldLabel : "备注",
							id : "m_remark",
							name : "remark",
							value:data.remark,
							anchor:'95%'
						}]
				}), new Ext.Panel({
				 	 columnWidth:.3333,
				 	 labelAlign:'rigth',
					   layout: 'form',
					   items: [new Ext.Button({
							text : '保存',
							id : 'saveOrUpd_template_btn',
//							iconCls:'Groupadd',
							handler : function() {
								// 表单验证通过
								if (template_edit_formPanel.form.isValid()) {
								// 提交form
									template_edit_formPanel.form.submit( {
											waitTitle :'提示',
											waitMsg :'正在提交数据，请稍候...',
											method :'POST',
											params:{"template_id":data.template_id},
											url : webPath+'mgr/banner_addBannerTemplatePage.action',
											success : function(form, action) {
												var flag = action.result.msg;
												console.log('action.result',action.result);
												Ext.Msg.alert('提示', flag, function() {
													if(action.result.success){
														var card = right_sheet.getItem('template_add');
														right_sheet.hideTabStripItem(card);
														right_sheet.activate(right_sheet.getItem('template_list'));
														reloadData();
													}
												});

											},
											failure : function(form, action) {
												
												var flag = "!";
												if(action && action.result){
													flag = ":"+action.result.msg;
												}
												
												Ext.Msg.show({
													title : '错误提示',
													msg : '保存时发生错误'+flag,
													buttons : Ext.Msg.OK,
													icon : Ext.Msg.ERROR
												});
											}
										});
								}
							}
						})]
					})
	               
	               ]
	    })]//
	});
	getTemplateedit(data.template_id,template_edit_formPanel);
	template_edit_formPanel.setAutoScroll(true);
	var template_edit_panel = new Ext.Panel({
		title : '模板修改',
		layout : 'fit',
		items : [ template_edit_formPanel ],
		height : c_height - 20,
		autoscroll : true,
		closable : true,
		id : 'template_edit'
	});
	var panel = _sheet.getItem('template_edit');
	if (panel == null) {
		_sheet.add(template_edit_panel).show();
		template_edit_panel.doLayout();
	} else {
//		panel.doLayout();
		_sheet.unhideTabStripItem(panel.show());
		panel.doLayout();
	}
}