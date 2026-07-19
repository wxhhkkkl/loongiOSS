var win_width_e = 350;
var win_height_e = 100;
window.batch_relation_win = {
	_actionType : '',// add ,modify
	modelWindow_ne : null,
	init : function(recode) {
		var targetNameU=[];
		var targetNameL=[];
		
		var model_from_panel = new Ext.Panel(
				{
					id : 'suggest_from_panel_id',
					columnWidth : 1,
					layout : 'form',
					border : false,
					defaults : {
						labelWidth : 60,
						labelAlign : 'left',
						border : false,
						anchor : '100%',
						border : 0
					},
					labelWidth : 70,
					labelAlign : 'left',
					bodyStyle : 'padding: 10px 5px 5px 10px',
					items : [new Ext.form.TextField({
		    			fieldLabel :'ID',
		    			id :'e_saasResId',
		    			name :'saasResId',
		    			allowBlank :false,
		    			hidden:true,
		    			hideLabel:true,
		    		}),new Ext.form.TextField({
		    			fieldLabel :'indexTypeId',
		    			id :'e_indexTypeId',
		    			name :'indexTypeId',
		    			allowBlank :false,
		    			hidden:true,
		    			hideLabel:true
		    		}),new Ext.form.TextField({
		    			fieldLabel :'编号',
		    			id :'e_indexCode',
		    			readOnly:true,
		    			style:'background:#E6E6E6',
		    			name :'indexCode',
		    			allowBlank :false
		    		}),new Ext.form.TextField({
		    			fieldLabel :'建议名称',
		    			id :'e_indexName',
		    			readOnly:true,
		    			style:'background:#E6E6E6',
		    			name :'indexName',
		    			allowBlank :false
		    		}),new Ext.form.ComboBox({
						id : 'e_indexType',
						xtype : 'combo',
						hiddenName : 'indexType',
						anchor : '100%',
						fieldLabel :'建议类型',
						mode : 'local',
						readOnly:true,
		    			style:'background:#E6E6E6',
						value : '',
						store : new Ext.data.SimpleStore({
							fields : [ 'value', 'text' ],
							data : [[ '1', '膳食' ],[ '2', '营养' ], [ '3', '运动' ]]
						}),
						triggerAction : 'all',
						valueField : 'value',
						displayField : 'text'
					}),
		    		new Ext.form.TextArea( {
		    			height :60,
//		    			hidden:true,
//		    			hiddenLabel:true,
		    			fieldLabel :"偏高指标",
		    			id :'e_targetNameU',
		    			name :"targetNameU",
		    			labelSeparator :":"
		    		}),
		    		{
		    			fieldLabel : '偏高选项',
		    			id : 'x_targetIdU',
		    			xtype : 'combotree',
		    			hiddenName : 'look', 
		    			valueField : 'id',
		    			displayField :'name',
		    			emptyText:"请选择",
		    			autoHeight:'true',
		    			//allowBlank : false,
		    			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
		    			 tree : { 
		    	                xtype:'treepanel', 
		    	                rootVisible : false, 
		    	                autoScroll : true,
		    	                id:"monite_search_can_u",
		    	                firstLoad : true, 
		    	                loadingText : '加载中...', 
		    	                loader : new Ext.tree.TreeLoader({
		    	                	url : webPath +  'mgr/suggest_findIndexTree.action'}
		    	                	
		    	                ), 
		    	                root : new Ext.tree.AsyncTreeNode({ 
		    	        		    id : "root",  
		    	        		    text : "北京康加科技",
		    	        		    expanded:true//没起作用？
		    	        		    }), 
		    	        		
		    	                listeners : {
		    	                			'beforeload' : function(node) {
		    	                				this.loader.baseParams.companyId = node.id;}
		    	                 			}
		    	        		},
		    	        listeners:{
		    	        	//选择树结点设值之前的事件   
		    	        	'beforeselect': function(comboxtree,newNode,oldNode){},   
		    	        	//选择树结点设值之后，并当新值和旧值不相等时的事件
		    	        	'afterchange': function(comboxtree,newNode,oldNode){},
		    	        	'select' : function(combo,record,index) {
		    	        		if(record.leaf){
		    	        			targetNameU.push(record.attributes.id+'-'+record.attributes.text);
			                		Ext.getCmp("e_targetNameU").setValue(targetNameU.join(','));
		    	        		}else{
		    	        			Ext.Msg.alert('提示',"请选择三级指标（叶子节点）");
		    	        		}
		    	        		
		    	        	}
		    	        }
		    		},
		    		new Ext.form.TextArea( {
		    			height :60,
//		    			hidden:true,
//		    			hiddenLabel:true,
		    			fieldLabel :"偏低指标",
		    			id :'e_targetNameL',
		    			name :"targetNameL",
		    			labelSeparator :":"
		    		}),
		    		{
		    			fieldLabel : '偏低选项',
		    			id : 'x_targetIdL',
		    			xtype : 'combotree',
		    			hiddenName : 'look', 
		    			valueField : 'id',
		    			displayField :'name',
		    			emptyText:"请选择",
		    			autoHeight:'true',
		    			//allowBlank : false,
		    			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
		    			 tree : { 
		    	                xtype:'treepanel', 
		    	                rootVisible : false, 
		    	                autoScroll : true,
		    	                id:"monite_search_can_l",
		    	                firstLoad : true, 
		    	                loadingText : '加载中...', 
		    	                loader : new Ext.tree.TreeLoader({
		    	                	url : webPath +  'mgr/suggest_findIndexTree.action'}), 
		    	                root : new Ext.tree.AsyncTreeNode({ 
		    	        		    id : "root",  
		    	        		    text : "北京康加科技",
		    	        		    expanded:true//没起作用？
		    	        		    }), 
		    	                listeners : {
		    	                			'beforeload' : function(node) {
		    	                				this.loader.baseParams.companyId = node.id;}
		    	                 			}
		    	        		},
		    	        listeners:{
		    	        	//选择树结点设值之前的事件   
		    	        	'beforeselect': function(comboxtree,newNode,oldNode){},   
		    	        	//选择树结点设值之后，并当新值和旧值不相等时的事件
		    	        	'afterchange': function(comboxtree,newNode,oldNode){},
		    	        	'select' : function(combo,record,index) {
		    	        		if(record.leaf){
		    	        			targetNameL.push(record.attributes.id+'-'+record.attributes.text);
			                		Ext.getCmp("e_targetNameL").setValue(targetNameL.join(','));
		    	        		}else{
		    	        			Ext.Msg.alert('提示',"请选择三级指标（叶子节点）");
		    	        		}
		    	        		
		    	        	}
		    	        }
		    		}
				]
		});
		
		
		
		var modelPanel = new Ext.Panel({
			id : 'suggest_edit_panel_id',
			frame : true,
			anchor : '100%',
			border : false,
			border : 0,
			height : 'auto',// win_height_e-70,
			defaults : {
				layout : 'column'
			},
			items : [ {
				defaults : {
					layout : 'form',
					labelWidth : 70,
					labelAlign : 'left',
					border : false,
					anchor : '100%',
					border : 0,
				},
				items : [// 左右
				model_from_panel ]
			} ]

		});
		var model_ne_formPanel = new Ext.FormPanel({
			id : 'batch_edit_ne_panel',
			// baseCls: 'my-panel-no-border',
			anchor : '100%',
			// layout : 'fit',
			fileUpload : true,
			border : false,
			trackResetOnLoad : true,
			items : [modelPanel ]
		});
		var ajaxSubmit = function(){
			var url1 = platformPath+'suggest/tsRelationSaas/edit';
			if(recode.data.saasResId===1){
				url1 = platformPath+'suggest/tsRelation/edit';
			}
            Ext.Ajax.request({
            	url :  url1,
                cors:true,
                method:'post',
                jsonData: model_ne_formPanel.getForm().getValues(),
                success:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	if(retJson && retJson.code==200){
                		Ext.Msg.alert('提示', retJson.message, function() {
                			modelWindow_ne.close();
    					});
                	}else if(retJson){
                		Ext.Msg.alert('警告', retJson.message);
                	}else{
                		Ext.Msg.alert('警告', "失败");
                	}
                	reloadBySearch();
                },
                failure:function (res,opts) {
                	var retJson = Ext.util.JSON.decode(res.responseText);
                	var msg = "异常错误";
                	if(retJson && retJson.code==200){
                		msg = retJson.message;
                	}
                	Ext.Msg.alert('警告',msg);
                }
            });

		};
			
		// 窗口
		modelWindow_ne = new Ext.Window(
				{
					title : '批量导入',
					modal : true,
					closeAction : 'close',
					autoScroll : true,
					autoHeight : true,
					// baseCls: 'my-panel-no-border',
					width : win_width_e,
					items : [ model_ne_formPanel ],
					autoShow : true,
					buttons : [
						{
							text:'保存',
							handler:function(){
								
								// 表单验证通过
								if (!model_ne_formPanel.form.isValid() ) {
									return;
								}
								if(!model_ne_formPanel.form.isDirty()){
									Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
									return;
								}
								ajaxSubmit();
							}
						},
							{
								text:'关闭',
								handler:function(){
									modelWindow_ne.close();
									choiceTable_res_store.reload();
								}
							}
							]
				});
		console.log(recode);
		model_ne_formPanel.getForm().loadRecord(recode);
		var url = platformPath+'suggest/tsRelationSaas/query';
		if(recode.data.saasResId===1){
			url = platformPath+'suggest/tsRelation/query';
		}
		
		Ext.Ajax.request({
        	url: url,
            cors:true,
            method:'post',
            jsonData: {'indexTypeId':recode.data.indexTypeId,'classify':recode.data.indexType,'saasResId':recode.data.saasResId},//Ext.encode(data)
            success:function (res,opts) {
            	var retJson = Ext.util.JSON.decode(res.responseText);
            	console.log('retJson',retJson);
            	if(retJson && retJson.code==200){
            		
            		if(retJson.result){
            			var dataArr = retJson.result;
            			for(var i = 0; i < dataArr.length; i++) {
            				if(dataArr[i].inspectStandard==2){//偏高
            					targetNameU.push(dataArr[i].targetId+"-"+dataArr[i].targetName);
            				}else{
            					targetNameL.push(dataArr[i].targetId+"-"+dataArr[i].targetName);
            				}
            			}
            		}
            		Ext.getCmp("e_targetNameU").setValue(targetNameU.join(','));
            		Ext.getCmp("e_targetNameL").setValue(targetNameL.join(','));
            	}else{
            		Ext.Msg.alert('警告', "获取失败");
            	}
            },
            failure:function (res,opts) {
            	var retJson = Ext.util.JSON.decode(res.responseText);
            	var msg = "异常错误";
            	if(retJson && retJson.code==200){
            		msg = retJson.message;
            	}
            	Ext.Msg.alert('警告',msg);
            }
        });
		
		

	},

	show : function() {
		modelWindow_ne.show();
	}
};


