var winwidth = 350; // 增加或修改窗体宽度
var ne_no_car = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  car_nextPageType ='';
var c_width = '';
var c_height = '';
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findCarNeInfo.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'ne_id'
	}, {
		name : 'ne_no'
	}, {
		name : 'ne_simcard_no'
	}, {
		name : 'car_id'
	}, {
		name : 'car_model'
	}, {
		name : 'car_number'
	}, {
		name : 'motor_type'
	}, {
		name : 'motor_number'
	}, {
		name : 'company_name'
	}, {
		name : 'owner'
	}, {
		name : 'remark'
	}, {
		name : 'create_user'
	}, {
		name : 'owner_tel'
	}, {
		name : 'owner'
	}, {
		name : 'owner_address'
	}, {
		name : 'create_time'
	}, {
		name : 'device_status'
	}, {
		name : 'nocommand'
	} ])
});

//加载编号
var teminal_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},   //加载终端编号
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/device_findNeByCmpId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});
//公司store
var company_store = new Ext.data.Store({ 
	fields : ['company_id', 'company_name'], 
	baseParams:{keyvalue:'validstatus'},   //加载终端编号                                   
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/orgUser_loadOrgHierarchyCmpId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['company_id','company_name'])
});
company_store.load();



//=======================================================
Ext.ux.ComboBoxTree = function(){ 
  this.treeId = Ext.id()+'-tree'; 
  this.maxHeight = arguments[0].maxHeight || arguments[0].height || this.maxHeight; 
  this.tpl = new Ext.Template('<tpl for="."><div style="height:'+this.maxHeight+'px"><div id="'+this.treeId+'"></div></div></tpl>'); 
  this.store = new Ext.data.SimpleStore({fields:[],data:[[]]}); 
  this.selectedClass = ''; 
  this.mode = 'local'; 
  this.triggerAction = 'all'; 
  this.onSelect = Ext.emptyFn; 
  this.editable = false; 
   
  //all:所有结点都可选中 
  //exceptRoot：除根结点，其它结点都可选（默认） 
  //folder:只有目录（非叶子和非根结点）可选 
  //leaf：只有叶子结点可选 
  this.selectNodeModel = arguments[0].selectNodeModel || 'exceptRoot'; 
   
  this.addEvents('afterchange'); 

  Ext.ux.ComboBoxTree.superclass.constructor.apply(this, arguments); 

} 

Ext.extend(Ext.ux.ComboBoxTree,Ext.form.ComboBox, { 
  expand : function(){ 
          Ext.ux.ComboBoxTree.superclass.expand.call(this); 
          if(this.tree.rendered){ 
                  return; 
          } 

          Ext.apply(this.tree,{height:this.maxHeight, border:false, autoScroll:true}); 
          if(this.tree.xtype){ 
                  this.tree = Ext.ComponentMgr.create(this.tree, this.tree.xtype); 
          } 
          this.tree.render(this.treeId); 
           
          var root = this.tree.getRootNode(); 
          if(!root.isLoaded()) 
                  root.reload(); 

          this.tree.on('click',function(node){ 
                  var selModel = this.selectNodeModel; 
                  var isLeaf = node.isLeaf(); 
                   
                  if((node == root) && selModel != 'all'){ 
                          return; 
                  }else if(selModel=='folder' && isLeaf){ 
                          return; 
                  }else if(selModel=='leaf' && !isLeaf){ 
                          return; 
                  } 
                   
                  var oldNode = this.getNode(); 
                  if(this.fireEvent('beforeselect', this, node, oldNode) !== false) { 
                          this.setValue(node.id); 
                          this.collapse(); 

                          this.fireEvent('select', this, node, oldNode); 
                          (oldNode !== node) ? this.fireEvent('afterchange', this, node, oldNode) : ''; 
                  } 
          }, this); 
	}, 
		
	// 重写onViewClick，使展开树结点是不关闭下拉框      
	onViewClick : function(doFocus) {     
		    var index = this.view.getSelectedIndexes()[0], s = this.store, r = s.getAt(index);     
		    if (r) {     
		        this.onSelect(r, index);     
		    }     
		    if (doFocus !== false) {     
		        this.el.focus();     
		    }     
	},     
		
  setValue : function(id) { 
          try { 
                  if(!Ext.isEmpty(id)){ 
                          var node; 
                          if(this.tree.getNodeById){ 
                                  node = this.tree.getNodeById(id); 
                          } 
                          if (node) { 
                                  this.node = node; 
                                  var text = node.text; 
                                  this.lastSelectionText = text; 
                                  if (this.hiddenField) { 
                                          this.hiddenField.value = node.id; 
                                  } 
                                  Ext.form.ComboBox.superclass.setValue.call(this, node.id); 
                                  Ext.form.ComboBox.superclass.setRawValue.call(this, text); 
                          } else { 
                                  Ext.form.ComboBox.superclass.setValue.call(this, id); 
                          } 
                  } 
          } catch (e) { 

          } 
          this.value = id; 
  }, 

//  setNode : function(node){ 
//            this.node = node; 
//      var text = node.text; 
//      this.lastSelectionText = text; 
//      if(this.hiddenField){ 
//          this.hiddenField.value = node.id; 
//      } 
//      Ext.form.ComboBox.superclass.setValue.call(this, text); 
//      this.value = node.id; 
//  }, 

	getValue : function(){ 
	    return typeof this.value != 'undefined' ? this.value : ''; 
	}, 

  getNode : function(){ 
          return this.node; 
  }, 

  clearValue : function(){ 
          Ext.ux.ComboBoxTree.superclass.clearValue.call(this); 
          this.node = null; 
  }, 
   
  // private 
	destroy: function() { 
	            Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
	            Ext.destroy([this.node,this.tree]); 
	            delete this.node; 
	} 
}); 

Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//============================================================





//================树开始====================
var root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技"  
	});  

	var loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	loader.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  
	
var treepanelcar2 = new Ext.tree.TreePanel({  
	    root : root,  
	    loader : loader,  
		height : c_height,
	    collapsible: false,  
	    border : true,//表框  
	    autoScroll: true,//自动滚动条  
	    animate : true,//动画效果  
	    rootVisible: false, //根节点是否可见  
	    tbar:[{  
	        iconCls: 'icon-expand-all',  
	        tooltip: '展开',  
	        handler: function(){ 
	        	treepanelcar2.expandAll();
	        	},  
	        scope: this  
	      }, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepanelcar2.collapseAll(); 
	        	},  
	        scope: this  
	      },{  
		          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
		          tooltip: '刷新',  
	            handler : function() {  
	            	treepanelcar2.getRootNode().reload();
	               // window.location.reload();  
	            }  
	        }, new Ext.form.TextField({
	            width: 80, 
	            id : 'monite_search_company',
	            emptyText:'快速检索'
	        }), '-', { 
	  		          icon :  webPath + 'img/icon/search_icon.jpg',
	  		          tooltip: '搜索',
	  		          handler: function(){
	  		               var searchValue =Ext.getCmp("monite_search_company").getValue().trim();
	                  	    treepanelcar2.getLoader().baseParams.tree_search= 'search';
	                  	    treepanelcar2.getLoader().baseParams.company_name= searchValue;
	                  	  	treepanelcar2.getRootNode().reload();
	                  	  	treepanelcar2.getLoader().baseParams.tree_search= '';
	                  	  	treepanelcar2.expandAll();
	  	              }
	  	        }]
});  
treepanelcar2.addListener('click',function(node, e){
/*	   if(node.leaf){//叶子节点，取父节点
		   car_company_name = node.parentNode.text;
		   car_company_id = node.parentNode.id;
		   car_ne_id =  node.id;
	   }else{
		   car_company_name = node.text;
		   car_company_id = node.id;
		   car_ne_id = '';
	   }*/
 
		car_company_name = node.text;
		car_company_id = node.id;
	   car_nextPageType = 'treesearch';
	   reloadData();
	   resetForm();
});	
//root.expand();
///==============树结束================


var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		selectModelForChoice_car, {
			header : "终端id",
			width : 80,
			dataIndex : 'ne_id',
			hidden : true
		}, {
			header : "终端编号",
			width : 80,
			dataIndex : 'ne_no'
		}, {
			header : "SIM卡号",
			width : 80,
			dataIndex : 'ne_simcard_no',
		}, {
			header : "车id",
			width : 80,
			dataIndex : 'car_id',
			hidden : true
		}, {
			header : "车类型",
			width : 80,
			dataIndex : 'car_model',
		}, {
			header : "车编号",
			width : 80,
			dataIndex : 'car_number'
		}, {
			header : "发动机型号",
			width : 80,
			dataIndex : 'motor_type'
		}, {
			header : "系列号",
			width : 80,
			dataIndex : 'motor_number'
		}, {
			header : "所属企业",
			width : 80,
			dataIndex : 'company_name'
		}, {
			header : "机主",
			width : 80,
			dataIndex : 'owner'
		}, {
			header : "备注",
			width : 80,
			dataIndex : 'remark'
		}, {
			header : "创建人",
			width : 80,
			dataIndex : 'create_user'
		}, {
			header : "创建时间",
			width : 80,
			dataIndex : 'create_time'
		}, {
			header : "机主",
			width : 80,
			dataIndex : 'owner',
			hidden : true
		}, {
			header : "机主电话",
			width : 80,
			dataIndex : 'owner_tel',
			hidden : true
		}, {
			header : "机主地址",
			width : 80,
			dataIndex : 'owner_address',
			hidden : true
		}, {
			header : "终端状态",
			width : 80,
			dataIndex : 'device_status',
			hidden : true
		}, {
			header : "未下发命令",
			width : 80,
			dataIndex : 'nocommand',
			hidden : true
		} ]);

var tbar_btn =  new Ext.Toolbar({  
    items: [{
				text : '修改',
				type : 'button',
				iconCls :'silk-add',
				id : 'edit_car',
				handler : function(item) {
						var selArray = selectModelForChoice_car.getSelections();
						if (selArray.length == 1) {
									Ext.getCmp("modi-form-car").getForm().loadRecord(selectModelForChoice_car.getSelected());
									modiWindow_car.show();
						} else {
							Ext.Msg.alert('警告', '请选择1条数据！');
						}
				}
			} , '-', {
				buttonAlign : 'right',
				text : '拆装',
				iconCls :'silk-add',
				handler : function() {
							var selArray = selectModelForChoice_car.getSelections();
					//		var record = selectModelForChoice_car.getSelectionModel().getSelected();
							if (selArray.length == 1) {
								var record = choiceTable_car.getSelectionModel().getSelected();
								Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
									if (btn == 'yes') {
										Ext.Ajax.request({
											url : webPath+'mgr/car_dismount.action',
											params : {'ne_id' : record.data.ne_id},
											success : function(request,options) {
												var json = Ext.util.JSON.decode(request.responseText);
												if(json.failure == true){
													Ext.Msg.alert("失败",json.msg);
												}
												if(json.success == true){
													choiceTable_car.getStore().remove(record);
//												   tree_refresh();
												   Ext.Msg.alert("成功",json.msg);
												}
												else{
													Ext.Msg.alert("失败",json.msg);
												}								
											},
											failure : function() {
												Ext.Msg.show({
													title : '错误提示',
													msg : '删除时发生错误!',
													buttons : Ext.Msg.OK,
													icon : Ext.Msg.ERROR
												});
											}
										});
									}
								});
							}else{
								Ext.Msg.alert('警告', '请选择1条数据！');
							}
				}
			} , '-',{
				text : '流转',
				type : 'button',
				iconCls :'silk-add',
				id : 'reverse_button',
				handler : function(item) {
					var selArray = selectModelForChoice_car.getSelections();
					var rowcnt = selArray.length;
					if ( rowcnt > 0) {
						var ne_no_batch = selArray[0].get('ne_no') ;
						var ne_id_batch = selArray[0].get('ne_id') ;
						for(var i =1; i <rowcnt; i++){
							   ne_no_batch = ne_no_batch + ","+ selArray[i].get('ne_no');//终端编号
							   ne_id_batch = ne_id_batch + ','+ selArray[i].get('ne_id') ;//终端id
						}
//								company_store.load();
								//Ext.getCmp("reverse-form-teminal").getForm().loadRecord(selectModelForChoice_teminal.getSelected());
								Ext.getCmp('reverse_source_company_id').setValue(car_company_id);
								Ext.getCmp('reverse_company_name').setValue(car_company_name);
								Ext.getCmp('reverse_ne_no').setValue(ne_no_batch);
								Ext.getCmp('reverse_ne_id').setValue(ne_id_batch);
								reverse_window_teminal.show();
					} else {
						Ext.Msg.alert('警告', '请选择至少1条数据！');
					}
				}
			}, '-',{
				// start pyt 2015-12-31
				text : '导出',
				type : 'button',
				iconCls :'exporticon',
				id : 'export_button',
				handler : function(item) {
					//exportxecel
					var count=choiceTable_car.getStore().getCount();
					if(count<1){
						Ext.Msg.alert('提示', '无数据');
						return;
					}
					 window.location.href =  webPath + 'mgr/device_exportxecelCar.action?'
					    + 'isQueryChildren=1'
					    + '&nextPageType=' + encodeURIComponent(car_nextPageType)
						+ '&company_id=' +  encodeURIComponent(car_company_id)
						+ '&ne_id=' +  encodeURIComponent(car_ne_id)
						+ '&company_name=' + encodeURIComponent(Ext.getCmp("company_name_car_s").getValue())
						+ '&min_ne_no=' + encodeURIComponent(Ext.getCmp("min_ne_no_car_s").getValue())
						+ '&max_ne_no=' + encodeURIComponent(Ext.getCmp("max_ne_no_car_s").getValue())
						//+ '&owner_company=' + encodeURIComponent(Ext.getCmp("owner_company_car_s").getValue())
						+ '&owner=' + encodeURIComponent(Ext.getCmp("owner_car_s").getValue())
						+ '&create_user=' + encodeURIComponent(Ext.getCmp("create_user_car_s").getValue())
						+ '&mount_user=' + encodeURIComponent(Ext.getCmp("mount_user_car_s").getValue())
					 	+ '&starttime=' + encodeURIComponent(Ext.util.Format.date(Ext.getCmp("car_starttime_s").getValue(),"Y-m-d H:i:s"))
						+ '&endtime=' + encodeURIComponent(Ext.util.Format.date(Ext.getCmp("end_endtime_s").getValue(),"Y-m-d H:i:s"));
				}
			// end pyt 2015-12-31
			}, '-']  
});  

var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : true
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
        columns: 16,   
        floatable:true,  
        defaults: {  
            scale: 'small'  
        }, items:[
         
                  new Ext.form.Label({
      				text : '企业名称 :'
      			}),
      			new Ext.form.TextField({
      				id : "company_name_car_s",
      				width : 115,
      				emptyText : '企业名称'
      			}),
      	        new Ext.form.Label({
      				text : ' 终端编号范围 :'
      			}),
      			new Ext.form.TextField({
      				id : "min_ne_no_car_s",
      				width : 80,
      				emptyText : '最小终端编号'
      			}),
      			new Ext.form.TextField({
      				id : "max_ne_no_car_s",
      				width : 80,
      				emptyText : '最大终端编号'
      			}),
      			new Ext.form.Label({
      				text : ' 创建时间:'
      			}),
      			new Ext.form.DateField({
      				id : "car_starttime_s",
      				format: 'Y-m-d',
      				width : 95,
      				emptyText : '开始时间'
      			}),
      			new Ext.form.DateField({
      				id : "end_endtime_s",
      				format: 'Y-m-d',
      				width : 95,
      				emptyText : '结束时间'
      			}),
      			new Ext.form.Label({
      				text : ' 机主 :'
      			}),
      			new Ext.form.TextField({
      				id : "owner_car_s",
      				width : 60,
      				emptyText : '机主'
      			}),
      			new Ext.form.Label({
      				text : ' 录入人 :'
      			}),
      			new Ext.form.TextField({
      				id : "create_user_car_s",
      				width : 60,
      				emptyText : '录入人'
      			}),
      	        new Ext.form.Label({
      				text : ' 安装人 :'
      			}),
      			new Ext.form.TextField({
      				id : "mount_user_car_s",
      				width : 60,
      				emptyText : '安装人'
      			}),/*
      			new Ext.form.Checkbox({ 
					id : "isQueryChildren", 
					name : "isQueryChildren",
					inputValue: '1',
					autoScroll : false,  
                    width : 90,  
                    boxLabel : "包含下属组织" 
				}), 
      			new Ext.form.Label({
      				text : ' 机主单位 :',
      				hidden : true
      			}),
      			new Ext.form.TextField({
      				id : "owner_company_car_s",
      				width : 115,
      				hidden : true,
      				emptyText : '机主单位'
      			}),*/
      			{
      				text : '查询',
      				iconCls :'silk-add',
      				handler : function() {
      							car_nextPageType = 'search';
      							reloadData();
      					   }
      			},{
      				text : '重置',
      				iconCls :'silk-add',
      				handler : function() {
      							resetForm();
      					   }
      			}
                  ]
		
		}],
	      
	        listeners: {  
	            'render': function () {  
	            	tbar_btn.render(this.tbar);   
	            }  
	        },
	        bbar :new Ext.PagingToolbar( {
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});

/*choiceStore_car.load({
	params : {
		start : 0,
		limit : page_size
	}
});*/

function refresh(){
	treepanelcar2.getRootNode().reload();
	reloadData();
	resetForm();
}

function refreshCar(){
	treepanelcar2.getRootNode().reload();
	reloadData();
	resetForm();
}



Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'managerCar_div',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ {
				region : 'west',
				width : 200,
				collapsible : true,
				layout : 'fit',
				items : [ treepanelcar2 ]
			}, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
		//car_company_name=treepanelcar2.getRootNode().text;
		//car_company_id=treepanelcar2.getRootNode().id;
		
});

function reloadData(){
			choiceStore_car.baseParams={
					'nextPageType' : car_nextPageType,
					'company_id' :  car_company_id,
					'ne_id' :  car_ne_id,
					'company_name' : Ext.getCmp("company_name_car_s").getValue(),
					'min_ne_no' : Ext.getCmp("min_ne_no_car_s").getValue(),
					'max_ne_no' : Ext.getCmp("max_ne_no_car_s").getValue(),
					//'owner_company' : Ext.getCmp("owner_company_car_s").getValue(),
					'owner' : Ext.getCmp("owner_car_s").getValue(),
					'create_user' : Ext.getCmp("create_user_car_s").getValue(),
					'mount_user' : Ext.getCmp("mount_user_car_s").getValue(),
					'starttime' : Ext.getCmp("car_starttime_s").getValue(),
					'endtime' : Ext.getCmp("end_endtime_s").getValue(),
					'isQueryChildren':0,//Ext.getCmp("isQueryChildren").getValue()?1:0,
					start:0,
					limit:page_size
			};
			choiceStore_car.load({});
}

function resetForm(){
			 Ext.getCmp("company_name_car_s").setValue();
			 Ext.getCmp("min_ne_no_car_s").setValue();
			 Ext.getCmp("max_ne_no_car_s").setValue();
			 //Ext.getCmp("owner_company_car_s").setValue();
			 Ext.getCmp("owner_car_s").setValue();
			 Ext.getCmp("create_user_car_s").setValue();
			 Ext.getCmp("mount_user_car_s").setValue();
			 Ext.getCmp("car_starttime_s").setValue();
			 Ext.getCmp("end_endtime_s").setValue();
}






//================扭转界面开始================
var reverse_form__teminal = new Ext.FormPanel(
		{
			id : 'reverse-form-teminal',
			formid : 'reverseformteminal',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			// autowidth: 'true',
			buttonAlign : 'left',
			defaultType : 'textfield',
			items : [  {
	        	 id : 'reverse_source_company_id',
	        	 name : 'company_id',
	        	 hidden : true
	         },
	         {
	        	 fieldLabel : '所属企业',
	        	 id : 'reverse_company_name',
	        	 name : 'company_name',
	        	 readOnly : true,
			     style:'background:#E6E6E6',
	        	 allowBlank : true,
	        	 blankText : '所属企业',
	        	 listeners : {
	        		 blur : function(obj) {//校验
	        		 }
	        	 }
	         },{
				fieldLabel : '终端编号',
				id : 'reverse_ne_no',
				name : 'ne_no',
				readOnly : true,
			    style:'background:#E6E6E6',
				allowBlank : false,
				blankText : '终端不许为空'
			},{
				id : 'reverse_ne_id',
				name : 'ne_id_batch',
				hidden : true
			},{	
			/*	
			xtype : 'combo',
			width:200,
			fieldLabel : '目标企业',
			id : 'reverse_target_company_id',
			allowBlank : false,
			blankText : '企业不许为空',
			hiddenName : 'target_company_id',
			valueField :'company_id',
			displayField :'company_name',
			mode : 'remote',
			store : company_store,
			selectOnFocus : true,
			editable : true,
			triggerAction : 'all'
			*/
				
				xtype : 'combotree',
                id : 'reverse_target_company_id',
                fieldLabel : '目标企业',
                hiddenName : 'target_company_id', 
				valueField :'company_id',
				//value : tml_company_id,
				blankText : '请选择目标企业',
				displayField :'company_name',
                selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
                allowBlank : false, 
                height : 120, 
                width :  200,
                tree : { 
                        xtype:'treepanel', 
                        rootVisible : false, 
                        autoScroll : true, 
                        firstLoad : true, 
                        loadingText : '加载中...', 
                        loader : new Ext.tree.TreeLoader({
                        	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
                        root : new Ext.tree.AsyncTreeNode({ 
                		    id : "root",  
                		    text : "北京康加科技",
                		    expanded:true}), 
                        listeners : {    
                        			'beforeload' : function(node) { 
                        				this.loader.baseParams.companyId = node.id;} 
                         			} 
                		}, 
                listeners:{   
                        'beforeselect': function(comboxtree,newNode,oldNode){//选择树结点设值之前的事件   
                        },   
		                'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
		                    var frm = Ext.getCmp("reverse_form__teminal").getForm(); 
		                    frm.findField('target_company_id').setValue(newNode.id); 
		                },   
		                'afterchange': function(comboxtree,newNode,oldNode){//选择树结点设值之后，并当新值和旧值不相等时的事件 
		                }   
                }     				
				
		}]

		});
var reverse_window_teminal = new Ext.Window({
	title : '扭转终端',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'reverse_save',
		handler : function() {
			// 表单验证通过
			if (reverse_form__teminal.form.isValid()) {
				// 提交form
				reverse_form__teminal.form.submit( {
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath+'mgr/device_reverseNeToCmp.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag, function() {
						//	Ext.getCmp('ptb').doRefresh();
							reverse_window_teminal.hide();
							reverse_form__teminal.form.reset();
							this.choiceStore_car.reload();
						});
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}
				});
			}
		}

	}, {
		text : '取消',
		handler : function() {
			reverse_form__teminal.form.reset();
			reverse_window_teminal.hide();
		}
	} ]
});
reverse_window_teminal.add(reverse_form__teminal);
//================扭转界面结束================

/* 增加新数据 */
var aform_car = new Ext.FormPanel(
		{
			id : 'add-form-car',
			formid : 'addformogr',
			labelWidth : 70, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 100
			},
			autowidth : true,
			buttonAlign : 'center',
			defaultType : 'textfield',
			items : [
					{
						xtype : 'combo',
						width:200,
						fieldLabel : '终端编号',
						id : 'a_car_ne_no',
						allowBlank : false,
						blankText : '终端不许为空',
						hiddenName : 'ne_id',
						valueField :'ne_id',
						displayField :'ne_no',
						mode : 'remote',
						store : teminal_store,
						selectOnFocus : true,
						editable : true,
						triggerAction : 'all'
					},
					{
						fieldLabel : '车类型',
						id : 'a_carmodel',
						name : 'car_model',
						allowBlank : true,
						enableKeyEvents : true,
						maxLength : 50
					},
					{
						id : 'a_car_number',
						fieldLabel : '车编号',
						name : 'car_number',
						maxLength : 50
					},
					{
						id : 'a_motor_type',
						fieldLabel : '发动机型号',
						name : 'motor_type',
						maxLength : 50
					},
					{
						id : 'a_motor_number',
						fieldLabel : '系列号',
						name : 'motor_number',
						maxLength : 50
					},
					{
						id : 'a_owner_company',
						fieldLabel : '机主单位',
						name : 'owner_company',
						maxLength : 50
					},
					{
						id : 'a_owner_company_id',
						name : 'owner_company_id',
						maxLength : 50,
						hidden : true
					},
					{
						id : 'a_car_owner',
						fieldLabel : '机主',
						name : 'owner',
						maxLength : 50
					},
					{
						id : 'a_owner_tel',
						fieldLabel : '机主联系电话',
						// 校验规则：11位手机号码,7、8位固话，带3位或4位区号-7、8位号码的固话
						regex : /(^(1(3|5|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
						regexText : "请输入正确的电话号码",
						emptyText : "电话号码中带区号请用'-'分隔",
						name : 'owner_tel',
						allowBlank : false,
						listeners : {
							'blur' : function(field) {
								field.setValue(field.getValue().trim());
							}
						},
						blankText : '联系人电话不允许为空'
					},{
						id : 'a_owner_address',
						fieldLabel : '机主地址',
						name : 'owner_address',
						maxLength : 50
					},{
						id : 'a_mgr_mount_time',
						fieldLabel : '装机时间',
						name : 'mount_time',
						xtype :'datetimefield',
						format: 'Y-m-d H:i:s',
						maxLength : 50
					},{
						id : 'a_omgr_mount_user',
						fieldLabel : '安装人',
						name : 'mount_user',
						maxLength : 50
					},{
						id : 'a_mount_address',
						fieldLabel : '安装地址',
						name : 'mount_address',
						maxLength : 50
					},{
						id : 'a_mount_location',
						fieldLabel : '安装位置',
						name : 'mount_location',
						maxLength : 50
					},{
						id : 'a_mount_address',
						fieldLabel : '备注',
						name : 'mount_remark',
						maxLength : 50
					}]
		});

var addWindow_car = new Ext.Window({
	title : '新增装车',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'car_save',
		handler : function() {
			alert(aform_car.form.isValid());
				// 表单验证通过
				if (aform_car.form.isValid()) {
					alert(1);
				// 提交form
					aform_car.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath+'mgr/device_addCarInfo.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
							//	Ext.getCmp('ptb').doRefresh();
								addWindow_car.hide();
								aform_car.form.reset();
								this. choiceStore_car.load();
							});
						},
						failure : function(form, action) {
							Ext.Msg.alert('提示1', action.result.msg);
						}
					});
			}
		}
	}, {
		text : '重置',
		handler : function() {
			aform_car.form.reset();
		}
	}, {
		text : '取消',
		handler : function() {
			addWindow_car.hide();
		}
	} ]
});
addWindow_car.add(aform_car);

/* 数据修改 */
var modiform_car = new Ext.FormPanel(
		{
			id : 'modi-form-car',
			formid : 'modiformcar',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 90
			},
			// autowidth: 'true',
			buttonAlign : 'left',
			defaultType : 'textfield',
			items : [
						{
							fieldLabel : '终端编号',
							id : 'm_ne_no',
							name : 'ne_no',
							readOnly : true,
						    style:'background:#E6E6E6',
							allowBlank : true
						},
						{
							fieldLabel : '终端id',
							id : 'm_ne_id',
							name : 'ne_id',
							readOnly : true,
						    style:'background:#E6E6E6',
							allowBlank : true
						},
						{
							fieldLabel : '车类型',
							name : 'car_model',
							id : 'car_model',
							allowBlank : true,
							enableKeyEvents : true,
							maxLength : 50
						},
						{
							name : 'car_id',
							id : 'car_car_id_m',
							allowBlank : true,
							enableKeyEvents : true,
							maxLength : 50,
							hidden : true
						},
						{
							id : 'm_car_number',
							fieldLabel : '车编号',
							name : 'car_number',
							maxLength : 50
						},
						{
							id : 'm_motor_type',
							fieldLabel : '发动机型号',
							name : 'motor_type',
							maxLength : 50
						},
						{
							id : 'm_motor_number',
							fieldLabel : '系列号',
							name : 'motor_number',
							maxLength : 50
						},
						{
							id : 'm_owner_company',
							fieldLabel : '机主单位',
							name : 'owner_company',
							maxLength : 50
						},
						{
							id : 'm_car_owner',
							fieldLabel : '机主',
							name : 'owner',
							maxLength : 50
						},
						{
							id : 'm_owner_tel',
							fieldLabel : '机主联系电话',
							// 校验规则：11位手机号码,7、8位固话，带3位或4位区号-7、8位号码的固话
							regex : /(^(1(3|5|8)\d{9}$)|^((\d{7,8})|(^0\d{3}|^0\d{2})-(\d{7,8}))$)/,
							regexText : "请输入正确的电话号码",
							emptyText : "电话号码中带区号请用'-'分隔",
							name : 'owner_tel',
							allowBlank : false,
							listeners : {
								'blur' : function(field) {
									field.setValue(field.getValue().trim());
								}
							},
							blankText : '联系人电话不允许为空'
						},{
							id : 'm_owner_address',
							fieldLabel : '机主地址',
							name : 'owner_address',
							maxLength : 50
						},{
							id : 'm_mount_remark',
							fieldLabel : '备注',
							name : 'remark',
							maxLength : 50
						}]

		});
var modiWindow_car = new Ext.Window({
	title : '修改信息',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'or_save',
		handler : function() {
			// 表单验证通过
			if (modiform_car.form.isValid()) {
			// 提交form
				modiform_car.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath+'mgr/device_updateCarInfo.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
							//	Ext.getCmp('ptb').doRefresh();
								modiWindow_car.hide();
								modiform_car.form.reset();
								this. choiceStore_car.load();
							});
						},
						failure : function(form, action) {
							Ext.Msg.alert('提示', action.result.flag);
						}
					});
			}
		}

	}, {
		text : '取消',
		handler : function() {
			modiform_car.form.reset();
			modiWindow_car.hide();
		}
	} ]
});
modiWindow_car.add(modiform_car);


var row = {
		layout : 'column', // 从左往右布局
		autoScroll : false,
		items : [ {
			layout : 'form', // 从上往下布局
			columnWidth : .34, // 该列有整行中所占百分比
			autoScroll : false,
			items : [{
				id : 'car_number_stat',
				labelWidth : 50,
				disabled : true,
				xtype : 'textfield',
				fieldLabel : '编号',
				width : 100
			}]
		},{
			columnWidth : .33,
			layout : 'form',
			items : [{
				id : 'ne_no_stat',
				disabled : true,
			    labelWidth : 50,
				xtype : 'textfield',
				fieldLabel : '终端编号',
				width : 100
			} ]
		},{
			columnWidth : .26,
			layout : 'form',
			items : [{
					id : 'device_status_stat',
		            xtype : 'combo',  
		    	    labelWidth : 30,
					fieldLabel : '状态',
		            name : 'device_status',  
		            anchor : '100%',  
		            emptyText : '请选择',  
		            mode : 'local',  
		            store : new Ext.data.SimpleStore({  
		                        fields : ['value', 'text'],  
		                        data : [['1', '测试'],  
		                                 ['2', '待激活'],  
		                                 ['3', '激活中'],  
		                                 ['4', '已激活'],  
		                                 ['5', '已拆除']]  
		                    }),  
		            editable : false,  
		            disabled : true,
		            triggerAction:'all',  
		            valueField : 'value',  
		            displayField : 'text' 
			} ]
		},{
		columnWidth : .07,
		layout : 'form',
		items : [{
				name :'btn02',
				xtype :'button',
				id :'setbtn',
				width :50,
				text :'设置',
				handler: function() {
						 var postform_checked = Ext.getCmp('postform_set_id').collapsed; //是否处于收缩状态
						 var serverform_checked = Ext.getCmp('serverform_set_id').collapsed; //是否处于收缩状态
						 var notform_checked = Ext.getCmp('notform_set_id').collapsed; //是否处于收缩状态
						 var ebugform_checked = Ext.getCmp('debugform_set_id').collapsed; //是否处于收缩状态
						 var stat_arr = new Array();
						 stat_tabs.items.each(function(item) {  
				                    item.show();  
				                    stat_arr.push(item.items.itemAt(0).form.getValues());  
			             });
			             var formValues=stat_arr[0];
			             var stat_worktype = '';
			             var stat_timename = '';
			             var stat_agps = '';
			             var stat_locationnum = '';
			             var stat_worktime = '';
			             var stat_intervalminute = '';
			             var stat_intervalsencond = '';
			             var stat_gpstime = '';
			             if(!postform_checked){
			            	       stat_worktype = formValues.stat_worktype;
			            	       stat_timename = formValues.stat_timename;
			            	       stat_agps = formValues.stat_agps;
			            	       stat_locationnum = formValues.stat_locationnum;
			            	       stat_worktime = formValues.stat_worktime;
			            	       stat_intervalminute = formValues.stat_intervalminute;
			            	       stat_intervalsencond = formValues.stat_intervalsencond;
			            	       stat_gpstime = formValues.stat_gpstime;
			            	 
			             }
			           //  alert('提示' + stat_worktype + ',' + stat_timename + ',' + stat_agps + ',' +stat_locationnum + ',' + stat_worktime + ',' + stat_intervalminute + ','  + stat_intervalsencond+',' +stat_gpstime);
			             var serverValues=stat_arr[1];
			             var stat_server_domain = '';
			             var stat_server_port = '';
			             if(!serverform_checked){
			            	      stat_server_domain = serverValues.stat_server_domain;
			            	      stat_server_port = serverValues.stat_server_port;
			             }
			         //    alert('服务器提示'+stat_server_domain + ',' + stat_server_port);
			             var noteformValues= stat_arr[2];
			             var stat_noteswitch = '';
			             var stat_noteday = '';
			             if(!notform_checked){
			            	      stat_noteswitch = noteformValues.stat_noteswitch;
			            	      stat_noteday = noteformValues.stat_noteday;
			             }
			          //   alert('短信提示'+stat_noteswitch + ',' + stat_noteday);
			             var debugformValues= stat_arr[3];
			             var stat_totaltime = '';
			             var stat_wakeupnum = '' ;
			             var stat_photonum = '' ;
			             var stat_timednum = '' ;
			             var stat_resetnum = '' ;
			             var stat_watchdognum = '' ;
			             var stat_outagenum = '' ;
			             var stat_resnum = '' ;
			             var stat_pinnum = '' ;
			             if(!ebugform_checked){
				                   stat_totaltime = debugformValues.stat_totaltime;
					               stat_wakeupnum = debugformValues.stat_wakeupnum;
					               stat_photonum = debugformValues.stat_photonum;
					               stat_timednum = debugformValues.stat_timednum;
					               stat_resetnum = debugformValues.stat_resetnum;
					               stat_watchdognum = debugformValues.stat_watchdognum;
					               stat_outagenum = debugformValues.stat_outagenum;
					               stat_resnum = debugformValues.stat_resnum;
					               stat_pinnum = debugformValues.stat_pinnum;
			             }
			         //    alert('调试提示1'+stat_totaltime + ',' + stat_wakeupnum +',' + stat_photonum+ ',' + stat_timednum+ ',' + stat_resetnum+ ',' + stat_watchdognum+ ',' + stat_outagenum+ ',' +stat_resnum + ',' + stat_pinnum);
			         	Ext.Ajax.request({
					                    url:  webPath +  'mgr/command_sendCommand.action',  
						    		    method : 'post',
					                    params:{  
					                    	  'ne_id' : ne_no_car,
					                    	  'worktype' : stat_worktype,
					                    	  'modetime_mode'  : stat_locationnum,
					                    	  'modetime_agps' :  stat_agps,
					                    	  'timing_timing' :  stat_timename,
					                    	  'modetime_work_time ' :  stat_worktime,
					                    	  'modetime_interval_time'  : Number(stat_intervalminute)*60 + Number(stat_intervalsencond),
					                    	  'gpstime' : stat_gpstime,
					                    	  'serveradd_domain'  : stat_server_domain,
					                    	  'serveradd_port'  : stat_server_port,
					                    	  'sms_switch'  : stat_noteswitch,
					                    	  'sms_interval' : stat_noteday,
					                    	  'debug_work_hours'  : stat_totaltime,
					                    	  'debug_clock'  : stat_wakeupnum,
					                    	  'debug_light'  : stat_photonum,
					                    	  'debug_wake'  : stat_timednum,
					                    	  'debug_reset'  : stat_resetnum,
					                    	  'debug_wdt'  : stat_watchdognum,
					                    	  'debug_power' : stat_outagenum,
					                    	  'debug_res'  : stat_resnum,
					                    	  'debug_external'  : stat_pinnum
					                     },  
					                     success: function(resp,opts) {   
			                                        var respText = Ext.util.JSON.decode(resp.responseText);
				              							Ext.Msg.alert('提示', respText.msg, function() {
				              								stat_tabs.items.each(function(item) {  
				              									    item.show();  
				         					                    	item.items.itemAt(0).form.reset();  
				              								 });
				              								stat_tabs.setActiveTab(0);
				              								commandWindow.hide();
				              							//	Ext.getCmp('stat_send_command_tabs').doRefresh();
				              								/*stat_tabs.close();*/
				              				/*				stat_tabs.on('beforeremove', function(stat_tabs, tab) {
				              									stat_tabs.hideTabStripItem(tab.hide());
				              								    return false;
				              								  });*/
				              							});
					                       },   
			                           failure: function(resp,opts) {   
			                                   var respText = Ext.util.JSON.decode(resp.responseText);   
			                                   Ext.Msg.alert('错误', respText.error);   
			                            }     
			                });
			         }
		} ]
	}]
	};
// Panel for the west
var northpanel = new Ext.Panel({
	autoScroll : false,
	region : 'north',
	split : true,
	width : 650,
	collapsible : false,
	margins : '0 0 0 0',
	cmargins : '0 0 0 0',
	items : [ new Ext.form.FormPanel({
		width : 650,
		height : 50,
		frame : true,
		layout : 'form',
		labelAlign : 'left',
		style : 'padding:0px',
		items : [ row ]
	}) ]
});
// Panel for the west
var southpath = new Ext.FormPanel({
	region : 'south',
	split : true,
	width : 500,
	height : 90,
	collapsible : false,
	margins : '0 0 0 0',
	cmargins : '0 0 0 0',
	frame : true,
	labWidth : 80,
	items : [ {
		fieldLabel : '未下发命令',
		labelAlign : 'left',
		xtype : "textarea",
		id : "nocommand_stat",
		width : 500,
		height : 100
	} ]
});

//=====================下发命令=========================
var workmodel = [[1,"不设置"],[2,"标准模式"],[3,"精准模式"],[4,"追车模式"]];  
//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml  
var proxy = new Ext.data.MemoryProxy(workmodel);  
//处理数据类型  
//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)  
var reader = new Ext.data.ArrayReader({},[  
    //name：列的名称 type：列的数据类型  
    //mapping：列值与数据元素的映射关系  
    {name:"cid", type:"int", mapping:0},  
    {name:"cname", type:"String", mapping:1}  
]);  
//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道  
var store = new Ext.data.Store({    
    proxy: proxy,  
    reader:reader,  
    autoLoad:true  
});  
var combobox = new Ext.form.ComboBox({  
   triggerAction:"all",  
    store:store,  
    editable:false,  
    labelWidth : 80,
    hiddenName : 'stat_worktype',
    fieldLabel : '工作模式',
    width : 80,
    displayField:"cname",  
    valueField:"cid",  
    mode:"local", //数据来本地local 来之远程服务器用remote  
    emptyText:"请选工作模式"  
});  

var timemodel = [[1,"不设置"],[2,"0:00"],[3,"01:00"],[4,"02:00"],[4,"03:00"],[5,"05:00"],[6,"06:00"],[7,"07:00"],[8,"08:00"],[9,"09:00"],[10,"09:00"],[11,"10:00"],[12,"11:00"],[13,"12:00"],[14,"13:00"],
                 [14,"14:00"],[15,"15:00"],[16,"16:00"],[17,"17:00"],[18,"18:00"],[19,"19:00"],[20,"20:00"],[21,"21:00"],[22,"22:00"],[23,"23:00"]];  
//MemoryProxy:获取来自内存的数据，可以是数组、json和Xml  
var timeproxy = new Ext.data.MemoryProxy(timemodel);  
//处理数据类型  
//ArrayReader(数组)、JsonReader(json)、XmlReader(Xml)  
var timereader = new Ext.data.ArrayReader({},[  
  //name：列的名称 type：列的数据类型  
  //mapping：列值与数据元素的映射关系  
  {name:"timeid", type:"int", mapping:0},  
  {name:"timename", type:"String", mapping:1}  
]);  
//Store 存储器，用来整合Proxy和Reader，控件索取数据时通常和它打交道  
var timestore = new Ext.data.Store({    
  proxy: timeproxy,  
  reader:timereader,  
  autoLoad:true  
});  
var timecombobox = new Ext.form.ComboBox({  
  triggerAction:"all",  
  store:timestore,  
  editable:false,  
  fieldLabel : '时间设置',
  width : 80,
  name : 'stat_timename',
  displayField:"timename",  
  valueField:"timeid",  
  mode:"local", //数据来本地local 来之远程服务器用remote  
  emptyText:"时间设置"  
});  
var agpsbobox =  new Ext.form.ComboBox({  
	  triggerAction:"all",  
	  store:new Ext.data.Store({    
		  proxy: new Ext.data.MemoryProxy([[1,'开启'],[2,'未开启']]),  
		  reader: new Ext.data.ArrayReader({},[  
		                                       {name:"agpsid", type:"int", mapping:0},  
		                                       {name:"agpsname", type:"String", mapping:1}  
		                                     ]),  
		  autoLoad:true  
		}),  
	  editable:false,  
	  fieldLabel : 'AGPS',
	  displayField:"agpsname",  
	  hiddenName : 'stat_agps',
	  width : 80,
	  valueField:"agpsid",  
	  mode:"local", //数据来本地local 来之远程服务器用remote  
	  emptyText:"AGPS"  
	});  


// 行2
var row2 = {
	layout : 'column',
	style : 'padding:5px',
	items : [ {
		columnWidth : .3,
		labelWidth : 80,
		layout : 'form',
		width : 60,
		items : [ combobox]
	}, {
		columnWidth : .4,
		layout : 'form',
		labelWidth : 110,
		labelAlign : 'left',
		width : 80,
		items : [ timecombobox ]
	}, {
		columnWidth : .3,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'right',
		items : [  {
			xtype : 'textfield',
			name : 'stat_locationnum',
			fieldLabel : '定位次数',
			width : 80
		} ]
	}  ]
};
// 行3
var row3 = {
	layout : 'column',
	style : 'padding:5px',
	items : [{
		columnWidth : .3,
		layout : 'form',
		labelWidth : 80,
		items : [{
			xtype : 'textfield',
			name : 'stat_worktime',
			fieldLabel : '工作时长(分)',
			width : 80
		} ]
	} ,{
		columnWidth : .4,
		layout : 'form',
		labelWidth : 110,
		labelAlign : 'left',
		items : [  {
			xtype : 'textfield',
			name : 'stat_intervalminute',
			fieldLabel : '间隔时间(分:秒)',
			width : 80
		} ]
	} ,{
		labelWidth : 20,
		labelAlign : 'center',
		columnWidth : .3,
		layout : 'form',
		items : [ {
			xtype : 'textfield',
			name : 'stat_intervalsencond',
			fieldLabel : ' &nbsp;&nbsp;',
			width : 80
		} ]
	}  ]
};
// 行4
var row4 = {
	layout : 'column',
	style : 'padding:5px',
	items : [ {
		columnWidth : .3,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		items : [agpsbobox]
	}, {
		columnWidth : .4,
		layout : 'form',
		labelAlign : 'left',
		labelWidth : 110,
		items : [ {
			xtype : 'textfield',
			name : 'stat_gpstime',
			fieldLabel : 'GPS定位时间（秒）',
			width : 80
		} ]
	}]
};
// form
var posform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 270,
	layout : 'form',
	style : 'padding:0px',
	items : [ {
				 id : "postform_set_id",
                  title: "定位设置",
                  xtype: "fieldset",
                  bodyPadding: 5,
                  checkboxToggle: true,
                  checkboxName: "Description",
                  items: [
                          row2, row3, row4 
                          ]
              }
	         ]
});

//服务器
var serverform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 270,
	layout : 'form',
	labelWidth : 80,
	labelAlign : 'left',
	style : 'padding:0px',
	items : [{
		id : "serverform_set_id",
		title: "服务器参数",
	    xtype: "fieldset",
	    bodyPadding: 5,
	    checkboxToggle: true,
	    checkboxName: "Description",
	    items: [{
						layout : 'form',
						items : [ {
							xtype : 'textfield',
							name : 'stat_server_domain',
							fieldLabel : '服务器域名',
							width : 150
						} ]
					}, {
						layout : 'form',
						items : [ {
							xtype : 'textfield',
							name : 'stat_server_port',
							fieldLabel : '服务器端口',
							width : 150
						} ]
					}]
	}]
});

//短信信息
var notebox =  new Ext.form.ComboBox({  
	  triggerAction:"all",  
	  store:new Ext.data.Store({    
		  proxy: new Ext.data.MemoryProxy([[1,'关闭'],[2,'打开']]),  
		  reader: new Ext.data.ArrayReader({},[  
		                                       {name:"noteid", type:"int", mapping:0},  
		                                       {name:"notename", type:"String", mapping:1}  
		                                     ]),  
		  autoLoad:true  
		}),  
	  editable:false,  
	  fieldLabel : '短信开关',
	  displayField:"notename",  
	  hiddenName : 'stat_noteswitch',
	  width : 90,
	  valueField:"noteid",  
	  value : '关闭',
	  mode:"local", //数据来本地local 来之远程服务器用remote  
	  emptyText:"短信开关"  
	});  

var noteform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 270,
	layout : 'form',
	labelWidth : 80,
	labelAlign : 'left',
	style : 'padding:0px',
	items : [{
			 id : "notform_set_id",
             title: "短信参数",
             xtype: "fieldset",
             bodyPadding: 5,
             checkboxToggle: true,
             checkboxName: "Description",
             items: [notebox, {
							layout : 'form',
							items : [ {
								xtype : 'textfield',
								name : 'stat_noteday',
								fieldLabel : '单位日',
								value : '0',
								width : 90
							} ]
						} ]
          }]
});
//调试信息参数
var drow1 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_totaltime',
				fieldLabel : '累计工时(秒)',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_wakeupnum',
				fieldLabel : '唤醒次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var drow2 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_photonum',
				fieldLabel : '光敏唤醒次数',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_timednum',
				fieldLabel : '时钟唤醒次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var drow3 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_resetnum',
				fieldLabel : '复位次数',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_watchdognum',
				fieldLabel : '看门狗复位次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var drow4 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_outagenum',
				fieldLabel : '断电复位次数',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_resnum',
				fieldLabel : 'res口复位次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var drow5 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_pinnum',
				fieldLabel : '引脚复位次数',
				value : '0',
				width : 90
			}]
		} ]
};
	

var debugform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 270,
	layout : 'form',
	labelWidth : 80,
	labelAlign : 'left',
	style : 'padding:0px',
	items : [{
		layout : 'form',
		items : [{
			id : "debugform_set_id",
			title: "调试信息参数",
            xtype: "fieldset",
            bodyPadding: 5,
            checkboxToggle: true,
            checkboxName: "Description",
            items: [drow1,drow2,drow3,drow4,drow5]
        }]
	}]
});

// tabs for the center
var stat_tabs = new Ext.TabPanel({
	region : 'center',
	margins : '3 3 3 3',
	activeTab : 0,
	id : 'stat_send_command_tabs',
	defaults : {
		width : 650,
		height : 270,
		autoScroll : false
	},
	items : [ {
		title : '定位参数',
		items : [ posform ]
	}, {
		title : '服务器参数',
		items : [serverform]
	}, {
		title : '短信参数',
		items : [noteform],
		closable : false
	}, {
		title : '调试信息参数',
		items : [debugform],
		closable : false
	} ]
});

var commandWindow = new Ext.Window({
	title : '命令下发',
	autoScroll : false,
	plain : false,
	iconCls : "addicon",
	// 不可以随意改变大小
	resizable : false,
/*	// 是否可以拖动
	draggable:false,*/
	collapsible : false, // 允许缩放条
	closeAction : 'hide',
	closable : true,
	// 弹出模态窗体
	modal : 'true',
	buttonAlign : "center",
	bodyStyle : "padding:5px 0 0 5px",
	height : 420,
	width : 650,
	autoShow : true,
	layout : 'border',
	items : [ northpanel, stat_tabs, southpath ]
});
//=====================下发命令 结束==================

//=====================批量下发命令 开始==============
var batch_combobox = new Ext.form.ComboBox({  
 triggerAction:"all",  
  store:store,  
  editable:false,  
  labelWidth : 80,
  hiddenName : 'stat_worktype',
  fieldLabel : '工作模式',
  width : 80,
  displayField:"cname",  
  valueField:"cid",  
  mode:"local", //数据来本地local 来之远程服务器用remote  
  emptyText:"请选工作模式"  
});  
var batch_timecombobox = new Ext.form.ComboBox({  
triggerAction:"all",  
store:timestore,  
editable:false,  
fieldLabel : '时间设置',
width : 80,
name : 'stat_timename',
displayField:"timename",  
valueField:"timeid",  
mode:"local", //数据来本地local 来之远程服务器用remote  
emptyText:"时间设置"  
});  
var batch_agpsbobox =  new Ext.form.ComboBox({  
	  triggerAction:"all",  
	  store:new Ext.data.Store({    
		  proxy: new Ext.data.MemoryProxy([[1,'开启'],[2,'未开启']]),  
		  reader: new Ext.data.ArrayReader({},[  
		                                       {name:"agpsid", type:"int", mapping:0},  
		                                       {name:"agpsname", type:"String", mapping:1}  
		                                     ]),  
		  autoLoad:true  
		}),  
	  editable:false,  
	  fieldLabel : 'AGPS',
	  displayField:"agpsname",  
	  hiddenName : 'stat_agps',
	  width : 80,
	  valueField:"agpsid",  
	  mode:"local", //数据来本地local 来之远程服务器用remote  
	  emptyText:"AGPS"  
	});  

//行2
var batch_row2 = {
	layout : 'column',
	style : 'padding:5px',
	items : [ {
		columnWidth : .3,
		labelWidth : 80,
		layout : 'form',
		width : 60,
		items : [ batch_combobox]
	}, {
		columnWidth : .4,
		layout : 'form',
		labelWidth : 110,
		labelAlign : 'left',
		width : 80,
		items : [ batch_timecombobox ]
	}, {
		columnWidth : .3,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'right',
		items : [  {
			xtype : 'textfield',
			name : 'stat_locationnum',
			fieldLabel : '定位次数',
			width : 80
		} ]
	}  ]
};
//行3
var batch_row3 = {
	layout : 'column',
	style : 'padding:5px',
	items : [{
		columnWidth : .3,
		layout : 'form',
		labelWidth : 80,
		items : [{
			xtype : 'textfield',
			name : 'stat_worktime',
			fieldLabel : '工作时长(分)',
			width : 80
		} ]
	} ,{
		columnWidth : .4,
		layout : 'form',
		labelWidth : 110,
		labelAlign : 'left',
		items : [  {
			xtype : 'textfield',
			name : 'stat_intervalminute',
			fieldLabel : '间隔时间(分:秒)',
			width : 80
		} ]
	} ,{
		labelWidth : 20,
		labelAlign : 'center',
		columnWidth : .3,
		layout : 'form',
		items : [ {
			xtype : 'textfield',
			name : 'stat_intervalsencond',
			fieldLabel : ' &nbsp;&nbsp;',
			width : 80
		} ]
	}  ]
};
//行4
var batch_row4 = {
	layout : 'column',
	style : 'padding:5px',
	items : [ {
		columnWidth : .3,
		layout : 'form',
		labelWidth : 80,
		labelAlign : 'left',
		items : [batch_agpsbobox]
	}, {
		columnWidth : .4,
		layout : 'form',
		labelAlign : 'left',
		labelWidth : 110,
		items : [ {
			xtype : 'textfield',
			name : 'stat_gpstime',
			fieldLabel : 'GPS定位时间（秒）',
			width : 80
		} ]
	}]
};
//form
var batch_posform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 270,
	layout : 'form',
	style : 'padding:0px',
	items : [ {
				 id : "batch_postform_set_id",
                title: "定位设置",
                xtype: "fieldset",
                bodyPadding: 5,
                checkboxToggle: true,
                checkboxName: "Description",
                items: [
                        batch_row2, batch_row3, batch_row4 
                        ]
            }
	         ]
});

//服务器
var batch_serverform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 300,
	layout : 'form',
	labelWidth : 80,
	labelAlign : 'left',
	style : 'padding:0px',
	items : [{
		id : "batch_serverform_set_id",
		title: "服务器参数",
	    xtype: "fieldset",
	    bodyPadding: 5,
	    checkboxToggle: true,
	    checkboxName: "Description",
	    items: [{
						layout : 'form',
						items : [ {
							xtype : 'textfield',
							name : 'stat_server_domain',
							fieldLabel : '服务器域名',
							width : 150
						} ]
					}, {
						layout : 'form',
						items : [ {
							xtype : 'textfield',
							name : 'stat_server_port',
							fieldLabel : '服务器端口',
							width : 150
						} ]
					}]
	}]
});

//短信信息
var batch_notebox =  new Ext.form.ComboBox({  
	  triggerAction:"all",  
	  store:new Ext.data.Store({    
		  proxy: new Ext.data.MemoryProxy([[1,'关闭'],[2,'打开']]),  
		  reader: new Ext.data.ArrayReader({},[  
		                                       {name:"noteid", type:"int", mapping:0},  
		                                       {name:"notename", type:"String", mapping:1}  
		                                     ]),  
		  autoLoad:true  
		}),  
	  editable:false,  
	  fieldLabel : '短信开关',
	  displayField:"notename",  
	  hiddenName : 'stat_noteswitch',
	  width : 90,
	  valueField:"noteid",  
	  value : '关闭',
	  mode:"local", //数据来本地local 来之远程服务器用remote  
	  emptyText:"短信开关"  
	});  

var batch_noteform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 300,
	layout : 'form',
	labelWidth : 80,
	labelAlign : 'left',
	style : 'padding:0px',
	items : [{
			 id : "batch_notform_set_id",
           title: "短信参数",
           xtype: "fieldset",
           bodyPadding: 5,
           checkboxToggle: true,
           checkboxName: "Description",
           items: [batch_notebox, {
							layout : 'form',
							items : [ {
								xtype : 'textfield',
								name : 'stat_noteday',
								fieldLabel : '单位日',
								value : '0',
								width : 90
							} ]
						} ]
        }]
});
//调试信息参数
var batch_drow1 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_totaltime',
				fieldLabel : '累计工时(秒)',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_wakeupnum',
				fieldLabel : '唤醒次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var batch_drow2 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_photonum',
				fieldLabel : '光敏唤醒次数',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_timednum',
				fieldLabel : '时钟唤醒次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var batch_drow3 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_resetnum',
				fieldLabel : '复位次数',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_watchdognum',
				fieldLabel : '看门狗复位次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var batch_drow4 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_outagenum',
				fieldLabel : '断电复位次数',
				value : '0',
				width : 90
			}]
		}, {
			columnWidth : .4,
			layout : 'form',
			labelAlign : 'left',
			labelWidth : 120,
			items : [ {
				xtype : 'textfield',
				name : 'stat_resnum',
				fieldLabel : 'res口复位次数',
				value : '0',
				width : 80
			} ]
		} ]
};

var batch_drow5 =  {
		layout : 'column',
		style : 'padding:2px',
		items : [ {
			columnWidth : .4,
			layout : 'form',
			labelWidth : 100,
			labelAlign : 'left',
			items : [{
				xtype : 'textfield',
				name : 'stat_pinnum',
				fieldLabel : '引脚复位次数',
				value : '0',
				width : 90
			}]
		} ]
};
	

var batch_debugform = new Ext.form.FormPanel({
	autoScroll : false,
	frame : true,
	height : 300,
	layout : 'form',
	labelWidth : 80,
	labelAlign : 'left',
	style : 'padding:0px',
	items : [{
		layout : 'form',
		items : [{
			id : "batch_debugform_set_id",
			title: "调试信息参数",
            xtype: "fieldset",
            bodyPadding: 5,
            checkboxToggle: true,
            checkboxName: "Description",
            items: [batch_drow1,batch_drow2,batch_drow3,batch_drow4,batch_drow5]
        }]
	}]
});
var batch_stat_tabs = new Ext.TabPanel({
	region : 'center',
	margins : '3 3 3 3',
	activeTab : 0,
	id : 'batch_stat_send_command_tabs',
	defaults : {
		width : 650,
		height : 300,
		autoScroll : false
	},
	items : [ {
		title : '定位参数',
		items : [batch_posform ]
	}, {
		title : '服务器参数',
		items : [batch_serverform]
	}, {
		title : '短信参数',
		items : [batch_noteform],
		closable : false
	}, {
		title : '调试信息参数',
		items : [batch_debugform],
		closable : false
	} ]
});

var batch_southpanel = new Ext.Panel({
	autoScroll : false,
	region : 'south',
	height : 35,
	items : [ new Ext.form.FormPanel({
		width : 650,
		frame : true,
		layout : 'form',
		labelAlign : 'right',
		style : 'padding:0px',
		items : [{
			columnWidth : 1,
			layout : 'form',
			items : [{
					name :'btn02',
					xtype :'button',
					id :'batch_setbtn',
					width :80,
					text :'批量设置',
					handler: function() {
							 var postform_checked = Ext.getCmp('batch_postform_set_id').collapsed; //是否处于收缩状态
							 var serverform_checked = Ext.getCmp('batch_serverform_set_id').collapsed; //是否处于收缩状态
							 var notform_checked = Ext.getCmp('batch_notform_set_id').collapsed; //是否处于收缩状态
							 var debugform_checked = Ext.getCmp('batch_debugform_set_id').collapsed; //是否处于收缩状态
							 var stat_arr = new Array();
							 batch_stat_tabs.items.each(function(item) {  
					                    item.show();  
					                    stat_arr.push(item.items.itemAt(0).form.getValues());  
				             });
				             var formValues=stat_arr[0];
				             var stat_worktype = '';
				             var stat_timename = '';
				             var stat_agps = '';
				             var stat_locationnum = '';
				             var stat_worktime = '';
				             var stat_intervalminute = '';
				             var stat_intervalsencond = '';
				             var stat_gpstime = '';
				             if(!postform_checked){
				            	       stat_worktype = formValues.stat_worktype;
				            	       stat_timename = formValues.stat_timename;
				            	       stat_agps = formValues.stat_agps;
				            	       stat_locationnum = formValues.stat_locationnum;
				            	       stat_worktime = formValues.stat_worktime;
				            	       stat_intervalminute = formValues.stat_intervalminute;
				            	       stat_intervalsencond = formValues.stat_intervalsencond;
				            	       stat_gpstime = formValues.stat_gpstime;
				            	 
				             }
				           //  alert('提示' + stat_worktype + ',' + stat_timename + ',' + stat_agps + ',' +stat_locationnum + ',' + stat_worktime + ',' + stat_intervalminute + ','  + stat_intervalsencond+',' +stat_gpstime);
				             var serverValues=stat_arr[1];
				             var stat_server_domain = '';
				             var stat_server_port = '';
				             if(!serverform_checked){
				            	      stat_server_domain = serverValues.stat_server_domain;
				            	      stat_server_port = serverValues.stat_server_port;
				             }
				         //    alert('服务器提示'+stat_server_domain + ',' + stat_server_port);
				             var noteformValues= stat_arr[2];
				             var stat_noteswitch = '';
				             var stat_noteday = '';
				             if(!notform_checked){
				            	      stat_noteswitch = noteformValues.stat_noteswitch;
				            	      stat_noteday = noteformValues.stat_noteday;
				             }
				          //   alert('短信提示'+stat_noteswitch + ',' + stat_noteday);
				             var debugformValues= stat_arr[3];
				             var stat_totaltime = '';
				             var stat_wakeupnum = '' ;
				             var stat_photonum = '' ;
				             var stat_timednum = '' ;
				             var stat_resetnum = '' ;
				             var stat_watchdognum = '' ;
				             var stat_outagenum = '' ;
				             var stat_resnum = '' ;
				             var stat_pinnum = '' ;
				             if(!debugform_checked){
					                   stat_totaltime = debugformValues.stat_totaltime;
						               stat_wakeupnum = debugformValues.stat_wakeupnum;
						               stat_photonum = debugformValues.stat_photonum;
						               stat_timednum = debugformValues.stat_timednum;
						               stat_resetnum = debugformValues.stat_resetnum;
						               stat_watchdognum = debugformValues.stat_watchdognum;
						               stat_outagenum = debugformValues.stat_outagenum;
						               stat_resnum = debugformValues.stat_resnum;
						               stat_pinnum = debugformValues.stat_pinnum;
				             }
				         //    alert('调试提示1'+stat_totaltime + ',' + stat_wakeupnum +',' + stat_photonum+ ',' + stat_timednum+ ',' + stat_resetnum+ ',' + stat_watchdognum+ ',' + stat_outagenum+ ',' +stat_resnum + ',' + stat_pinnum);
				         	Ext.Ajax.request({
						                    url:  webPath +  'mgr/command_batchSendCommand.action',  
							    		    method : 'post',
						                    params:{  
						                    	  'batch_ne_id' : batch_ne_id,
						                    	  'worktype' : stat_worktype,
						                    	  'modetime_mode'  : stat_locationnum,
						                    	  'modetime_agps' :  stat_agps,
						                    	  'timing_timing' :  stat_timename,
						                    	  'modetime_work_time ' :  stat_worktime,
						                    	  'modetime_interval_time'  : Number(stat_intervalminute)*60 + Number(stat_intervalsencond),
						                    	  'gpstime' : stat_gpstime,
						                    	  'serveradd_domain'  : stat_server_domain,
						                    	  'serveradd_port'  : stat_server_port,
						                    	  'sms_switch'  : stat_noteswitch,
						                    	  'sms_interval' : stat_noteday,
						                    	  'debug_work_hours'  : stat_totaltime,
						                    	  'debug_clock'  : stat_wakeupnum,
						                    	  'debug_light'  : stat_photonum,
						                    	  'debug_wake'  : stat_timednum,
						                    	  'debug_reset'  : stat_resetnum,
						                    	  'debug_wdt'  : stat_watchdognum,
						                    	  'debug_power' : stat_outagenum,
						                    	  'debug_res'  : stat_resnum,
						                    	  'debug_external'  : stat_pinnum
						                     },  
						                     success: function(resp,opts) {   
				                                        var respText = Ext.util.JSON.decode(resp.responseText);
					              								Ext.Msg.alert('提示', respText.msg, function() {
					              								 batch_stat_tabs.items.each(function(item) {  
					              									 item.show();  
					         					                    	item.items.itemAt(0).form.reset();  
					              								 });
					              								 batch_stat_tabs.setActiveTab(0);
					              							    batch_commandWindow.hide();
					              							});
						                       },   
				                           failure: function(resp,opts) {   
				                                   var respText = Ext.util.JSON.decode(resp.responseText);   
				                                   Ext.Msg.alert('错误', respText.error);   
				                            }     
				                });
				         }
			} ]
		}]
	}) ]
});
var batch_commandWindow = new Ext.Window({
	title : '命令下发',
	autoScroll : false,
	plain : false,
	iconCls : "addicon",
	// 不可以随意改变大小
	resizable : false,
	collapsible : false, // 允许缩放条
	closeAction : 'hide',
	closable : true,
	// 弹出模态窗体
	modal : 'true',
	buttonAlign : "center",
	bodyStyle : "padding:5px 0 0 5px",
	height : 300,
	width : 650,
	autoShow : true,
	layout : 'border',
	items : [batch_stat_tabs, batch_southpanel]
});

//=====================批量下发命令 结束==================
