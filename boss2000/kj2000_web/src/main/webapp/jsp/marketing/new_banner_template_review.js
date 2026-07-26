		

function getBox(url){
	var imageShow_box1=new Ext.BoxComponent({
        xtype: 'box',
        id:'imageShow_box1',
          autoEl: {   
               width: 100,
               height: 100,
               tag: 'img',   
               id:'scene_main_img_url',
               type: 'image',   
               src: url,//'images/nofoundimage.png',
               style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:160px;height:160px;text-align:center;',                           
               complete: 'off'
           }
    });
	return imageShow_box1;
}

function getTemplateReview(template_id,template_review_formPanel) {
	
	Ext.Ajax.request({
				url : webPath + 'mgr/banner_initTemplateReview.action',
				 async:true,
				 params: {'template_id': template_id},
				success : function(request, action) {
					var json = Ext.util.JSON.decode(request.responseText);
					console.log(json);
					var template_review_panel_items=[];
					if (json && json.data && json.data.length) {
						var data = json.data;
						for ( var i = 0; i < data.length; i++) {
							var onePage = data[i];//一个page
							var rowList = onePage.rowList;//列集合
							var rowItems = [ ];//列集合
							if(rowList && rowList.length>0){
								for(var j=0;j<rowList.length;j++){
									var oneRow = rowList[j];//一排
									var cellItems=[];//单元格集合
									var label = oneRow.name;//横排名称
									cellItems.push({
					                	 columnWidth:.1,
							                labelWidth:100,
							                labelAlign:'left',
							                layout: 'form',
							                items: [{
							                	xtype:'textfield',
							    				fieldLabel : label,
							    				id : oneRow.id,
							    				name : oneRow.id,
							    				readOnly : true,
							    				hidden:true,
							    				anchor:'95%',
							    			    style:'background:#E6E6E6'
							    			}
							                ]
							            });
									var cellList = oneRow.cellList;//单元格集合
									if(cellList && cellList.length>0){
										for(var k=0;k<3;k++){
											var hiddenFlag = (k<cellList.length);
											var label="";
											var img="";
											if(hiddenFlag){
												var oneCell = cellList[k];//一个单元格
//												label="广告位"+oneCell.banner_index;
												img = oneCell.banner_img;
											}
											cellItems.push({
							                	 columnWidth:.3,
									                labelWidth:53,
									                labelAlign:'left',
									               
									                layout: 'form',
									                items: [new Ext.BoxComponent({
									                    xtype: 'box',
									                    style : 'margin:0px 10px 0px 0px',
									                    fieldLabel : label,
									                      autoEl: {  
									                           width: 50,
									                           height: 20,
									                           anchor:'95%',
									                           
									                           tag: 'img',   
									                           type: 'image',   
									                           src: img,//'images/nofoundimage.png',
									                           style: 'filter:progid:DXImageTransform.Microsoft.AlphaImageLoader(sizingMethod=scale);width:250px;height:100px;text-align:center;',                           
									                           complete: 'off'
									                       }
									                })
									                ]
									            });
										}
									}
									
									
									var oneRowPanel = {
							            layout:'column',
							            items:cellItems
							        };
									rowItems.push(oneRowPanel);
								}
							}
							var pagePanel =getPageRow1(onePage.pageName, rowItems);
							template_review_panel_items.push(pagePanel);
							
						}
						console.log('template_review_panel_items2',template_review_panel_items);
					}
					template_review_formPanel.add(template_review_panel_items);
					template_review_formPanel.doLayout();
				}
			});
};

function getPageRow1(title,items){
	var panel = new Ext.Panel({
		autoScroll:true,
        layout:'column',
        items:items
    });
	if(title){
		panel.title=title;
		panel.collapsible=true;
	}
	return panel;
}
function review(template_id,_sheet) {
	
	var template_review_formPanel = new Ext.FormPanel({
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
		items : []//
	});
	getTemplateReview(template_id,template_review_formPanel);
	template_review_formPanel.setAutoScroll(true);
	var template_review_panel = new Ext.Panel({
		title : '模板预览',
		layout : 'fit',
		items : [ template_review_formPanel ],
		height : c_height - 20,
		autoscroll : true,
		closable : true,
		id : 'template_review'
	});
	var panel = _sheet.getItem('template_review');
	if (panel == null) {
		_sheet.add(template_review_panel).show();
		template_review_panel.doLayout();
	} else {
//		panel.doLayout();
		_sheet.unhideTabStripItem(panel.show());
		panel.doLayout();
	}
}