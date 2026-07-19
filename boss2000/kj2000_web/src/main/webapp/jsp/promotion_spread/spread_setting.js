var winwidth = 300; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var root_org_id='';
var searchValue_org='';
var searchValue_org_1='';
var org_nextPageType = '';
var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findPromotionSpread.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [{
		name:'activity_rule_id'	
	},{
		name : 'company_name'
	},{
		name : 'spread_id'
	}, {
		name : 'user_id'
	}, {
		name : 'user_name'
	}, {
		name : 'user_mobile'
	}, {
		name : 'activity_name'
	}
	,{
		name : 'batch_no'
	}
	,{
		name : 'activity_rule_name'
	},{
		name : 'able_time'
	},{
		name: 'start_time',
	},{
		name : 'end_time',
	},{
		name:'activity_id'
	}])
});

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

	}; 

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
//	            this.node = node; 
//	      var text = node.text; 
//	      this.lastSelectionText = text; 
//	      if(this.hiddenField){ 
//	          this.hiddenField.value = node.id; 
//	      } 
//	      Ext.form.ComboBox.superclass.setValue.call(this, text); 
//	      this.value = node.id; 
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
	//================================================

var teminal_store = new Ext.data.Store({
	fields : ['activity_rule_id', 'activity_rule_name'], 
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findActivityRule.action'
	}),
	reader : new Ext.data.JsonReader(
		{root : 'data'},
		['activity_rule_id','activity_rule_name'])
	
});
// teminal_store.load({});
var user_store = new Ext.data.Store({
	fields : ['user_id', 'user_name'], 
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findUser.action'
	}),
	reader : new Ext.data.JsonReader(
		{root : 'data'},
		['user_id','user_name'])
	
});

var root_org = new Ext.tree.AsyncTreeNode({  
    id : "root",  
    text : "北京康加科技"  
});  

var loader_org = new Ext.tree.TreeLoader({  
    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
loader_org.on("beforeload", function(loader, node) {  
    loader.baseParams.companyId = node.id;  
});  
loader_org.on("load", function(loader,node,response){
	expandPath3(node,treepanel_org,'west_panel',1);
});
var treepanel_org = new Ext.tree.TreePanel({  
    root : root_org,  
    loader : loader_org,  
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
        	treepanel_org.expandAll();
        	},  
        scope: this  
      }, '-', {  
        iconCls: 'icon-collapse-all',  
        tooltip: '收缩',  
        handler: function(){ 
        	treepanel_org.collapseAll(); 
        	},  
        scope: this  
      },{  
            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
            tooltip: '刷新',  
            handler : function() {  
            	searchCompany(treepanel_org);
            	Ext.getCmp("monite_search_company").setValue('');
            }  
        }, new Ext.form.TextField({
            width: 160, 
            id : 'monite_search_company',
            emptyText:'快速检索组织',
            enableKeyEvents: true,
            listeners:{
        		render: function(f){
        			this.filter = new QM.ux.TreeFilter(treepanel_org,{
        				clearAction : 'expand',
        				ignoreFolder:false
        			});
        		},
                keyup: {//添加键盘点击监听
                	
                	fn:function(t,e){
                    	if(e.getKey()==13){
                    		searchCompany(treepanel_org);
                    	}
                      },buffer: 350
                  }
        	}
        }), '-', { 
  		          icon :  webPath + 'img/icon/search_icon.jpg',
  		          tooltip: '搜索',
  		          handler: function(){
  		        	searchCompany(treepanel_org);
  	              }
  	        }]
});  
treepanel_org.addListener('click',function(node, e){
 	orgname_org = node.text;
	orgid_org = node.id;
	org_nextPageType = 'treesearch';
    reloadData();
    resetForm();
});	
treepanel_org.addListener('beforeclick',function(node, e){
 if(!limitQueryFlag){
	 Ext.Msg.alert("提示","数据加载中,请稍后再试");
	 return false;
 }

});	
var searchtree = new Ext.util.DelayedTask(function(){
Ext.getCmp("monite_search_company").filter.filter(searchValue_org);
});
///==============树结束================


var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false,
});
	var checkModelForChoice_org = new Ext.grid.ColumnModel([ selectModelForChoice_org,
			{
				header:"优惠券id",
				width:190,
				dataIndex:"activity_rule_id",
				hidden:true
			},{
				hidder:"活动id",
				width:100,
				hidden:true,
				dataIndex:"activity_id"
			},{
				header :"组织",
				width : 140,
				dataIndex : "company_name"
			},{
				header : "优惠券批次id",
				width : 80,
				hidden : true,
				dataIndex : 'spread_id'
			}, {
				header : "促销员id",
				width : 80,
				hidden : true,
				dataIndex : 'user_id'
			}, {
				header : "促销员",
				width : 80,
				dataIndex : 'user_name'
			}, {
				header : "促销员电话",
				width : 140,
				dataIndex : 'user_mobile'
			}, {
				header : "活动",
				width : 140,
				hidden:true,
				dataIndex : 'activity_name'
			}, {
				header : "批次号",
				width : 90,
				dataIndex : 'batch_no'
			}, {
				header : "优惠券",
				width : 160,
				dataIndex : 'activity_rule_name'
			}, {
				header : "有效时间",
				width : 260,
				dataIndex : 'able_time'
			},{
				header :"开始时间",
				width:100,
				dataIndex:'start_time',
				hidden:true
			},{
				header :"结束时间",
				width:100,
				dataIndex:'end_time',
				hidden:true
			}]);
			
	var tbar_btn_org =  new Ext.Toolbar({  
	    items: [{
					text : '添加',
					type : 'button',
					id:'add_batch_btn',
					iconCls :'silk-add',
					handler : function(item) {
						aform_org.form.reset();
					   teminal_store.baseParams={
                            company_id:orgid_org
						};
                        teminal_store.load({});
                        laoduserlate.delay(700);

						addWindow_org.show();
					}
				},	{
					text : '设置促销员',
					type : 'button',
					iconCls :'silk-add',
					id : 'edit_edit',
					handler : function(item) {
						mform_org.form.reset();
						user_store.baseParams={
								company_id:orgid_org
						};
						user_store.load({});

						var selArray = selectModelForChoice_org.getSelections();
						if (selArray.length == 1) {
							data = selArray[0].data;
							Ext.getCmp("activity_modi").setValue(data.activity_name);
							Ext.getCmp("spread_id_modi").setValue(data.spread_id);
							Ext.getCmp("user_modi").setValue(data.user_name);
							Ext.getCmp("starttime_m").setValue(data.start_time);
							Ext.getCmp("endtime_m").setValue(data.end_time);
							modiWindow_org.show();
						} else {
							Ext.Msg.alert('警告', '请选择1条数据！');
						}
					}
				}, '-',	{
					text : '分发批次',
					type : 'button',
					iconCls :'silk-add',
					id : 'distribution',
					handler : function(item) {
						var selArray = selectModelForChoice_org.getSelections();
						var rowcnt = selArray.length;
						if ( rowcnt>0) {
							var batch_no='';
							var batch_company_name='';
							for(var i =0; i <rowcnt; i++){
								var user_name = selArray[i].get("user_name");
								if(user_name != null && user_name != ""){
									Ext.Msg.alert('警告', '已存在促销员，请重新选择！');
									return;
								}
								batch_no= batch_no + ","+ selArray[i].get('batch_no');//终端编号
								var _company_name = selArray[i].get('company_name');
								batch_company_name=batch_company_name+","+_company_name;
							}
								distribution_org.show();
								batch_no= batch_no.substring(1);
								batch_company_name=batch_company_name.substring(1);
								Ext.getCmp('d_company_name').setValue(batch_company_name);
								Ext.getCmp('d_batch_no').setValue(batch_no);
						} else {
							Ext.Msg.alert('警告', '请选择最少1条数据分销！');
						}
					}
				},{
					text:'导出详情',
					type:'button',
					iconCls :'silk-add',
					id:'exportDc',
					handler : function(item) {
						var selArray = selectModelForChoice_org.getSelections();
						var rowcnt = selArray.length;
						var batchs='';
						
						if(rowcnt>0){
							
							for(var i=0 ;i<selArray.length;i++){
								if(i==0){
									batchs =selArray[i].data.batch_no;
								}else{
									batchs =batchs+","+ selArray[i].data.batch_no;
								}
							}
//							console.log(batchs);
							var url = webPath + 'mgr/spread_voucherSpreadDC.action?batchs='+batchs;
//							console.log(url);
							window.location.href=url;
							
						}else{
							Ext.Msg.alert('警告','请选择批次');
						}
					}
					}]  
	});  
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_org = new Ext.grid.GridPanel(
			{
				height : c_height,
			    autoScroll: true,//自动滚动条  
				sm : selectModelForChoice_org,
				cm : checkModelForChoice_org,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_org,
				tbar : [
					new Ext.form.Label({
						id:'isQueryChildrenLabel',
	  				text : '包含下级:'
	  			}),	
	  			isQueryChildrenCheckBox,
				new Ext.form.TextField({
					 id : "user_name_s",
					 width : 115,
					 emptyText : '促销员'
				}), 
				new Ext.form.TextField({
					 id : "batch_no_s",
					 width : 115,
					 emptyText : '批次号'
				}),
				{
					text : '查询',
					iconCls :'silk-add',
					handler : function() {
						reloadData();
					}
				},{
					text : '重置',
					iconCls :'silk-add',
					handler : function() {
						resetForm();
					}
				}],
				listeners: {  
		            'render': function () {  
		            	tbar_btn_org.render(this.tbar);   
		            }  
		        },
			 bbar :new Ext.PagingToolbar( {
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_org,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
			});
	function reloadData(){
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		choiceStore_org.baseParams={
				'company_id':orgid_org,
				'isQueryChildren':_isQueryChildren,
				'user_name' : Ext.getCmp("user_name_s").getValue(),
				'batch_no' : Ext.getCmp("batch_no_s").getValue(),
				start : 0,
				limit : page_size
		};
		choiceStore_org.load({});
	
}
var laoduserlate = new Ext.util.DelayedTask(function(){
    user_store.baseParams={
        company_id:orgid_org
    };
    user_store.load({});
})
	
function resetForm(){
		 Ext.getCmp("user_name_s").setValue();
		 Ext.getCmp("batch_no_s").setValue();
}
function initButton(){
	var add_batch_btn = Ext.getCmp("add_batch_btn");
	if(add_batch_btn){add_batch_btn.hide();};
}

function checkResource(){

	Ext.Ajax.request({
		  url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=spread_setting.jsp',
		  success : function(response, options) {
	          var btnresponseArray = Ext.util.JSON.decode(response.responseText);
	          var btnjsondata = btnresponseArray.data;
		        var btnlength =  btnjsondata.length;
//		        console.log(btnjsondata);
		        if(btnlength >0){
		        	for (var j = 0;j < btnlength ;j++) {
		        		  var btn = btnjsondata[j];
//		        		  console.log(btn);
		        		  var btnUrl = btn.resourceurl;
		        		  if(!btnUrl){
		        			  continue;
		        		  };
		        		  var btn_ext =  Ext.getCmp(btnUrl);
//		        		  console.log(btn_ext);
		        		  if(btn_ext){
		        			 btn_ext.show();
		        		  }
		        	}
		        	
		        }
	      }
	}); 
}

Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();		
	var userMgrPanel_org = new Ext.Panel({
		renderTo : 'managerOrg_div',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [{
			region : 'west',
			id:'west_panel',
			width : 300,
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ treepanel_org ]
		},{
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [  choiceTable_org  ]
		} ]
	});
//	reloadData();
	initButton();
	checkResource();
});

var aform_org = new Ext.FormPanel(
		{
			id : 'add-form-org',
			formid : 'addformogr',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 400
			},
			autowidth : true,
			buttonAlign : 'center',
			defaultType : 'textfield',
			fileUpload : true,  
		    layout : "form",  
			items : [
				{
					xtype : 'combo',
					width:100,
					fieldLabel : '优惠券',
					labelWidth:80,
					id : 'activity_rule_add',
					allowBlank : false,
					hiddenName : 'activity_rule_id',
					valueField :'activity_rule_id',
					displayField :'activity_rule_name',
					mode : 'remote',
					store : teminal_store,
					selectOnFocus : true,
					editable : false,
					triggerAction : 'all'
				},{
					 xtype: "numberfield",
					 id:"batch_no_add",
				     name:"batch_no_num",
				     labelWidth:80,
				     width:90,
				     fieldLabel: "批次数量",
				     minValue: 1,
					 maxValue: 100,
                    emptyText:1

				},
				new Ext.Panel({
                	xtype:'panel',
                	labelWidth:80,
                	hideLabel:true,
                	html:'<div align="right"> <span style="color:red">*一个批次为100张优惠券&nbsp;&nbsp;&nbsp;&nbsp;</span></div>' 
				}),
				{
					xtype : 'combo',
					width:100,
					fieldLabel : '促销员',
					labelWidth:80,
					id : 'user_add',
					allowBlank : true,
					hiddenName : 'user_id',
					valueField :'user_id',
					displayField :'user_name',
					mode : 'remote',
					store : user_store,
					selectOnFocus : true,
					editable : false,
					triggerAction : 'all'
				},
				new Ext.form.DateField({
					id : "starttime_a",
					format: 'Y-m-d',
					width : 115,
					emptyText : '开始时间',
					fieldLabel : '有效期',
					name:"start_time",
					listeners: {
					change: function() {
						var nps = Ext.getCmp("starttime_a").getValue();
						var nps1 = new Date(nps).getTime();
				
						var npse = Ext.getCmp("endtime_a").getValue();
						var npse1 = new Date(npse).getTime();
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = nps.setDate(nps.getDate() + 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("endtime_a").setValue(nps3);
						}
						
					}
				}
				}),
				new Ext.form.DateField({
							id : "endtime_a",
							format: 'Y-m-d',
							width : 50,
							name:'end_time',
							emptyText : '结束时间',
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime_a").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("endtime_a").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("starttime_a").setValue(nps3);
								}
							}
						}
						}),
				]
		});


var addWindow_org = new Ext.Window({
	title : '新增批次',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : 350,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'org_save',
		handler : function() {
			if (aform_org.form.isValid()) {
				aform_org.form.submit({
					waitTitle :'提示',
					waitMsg :'正在提交数据，请稍候...',
					method :'POST',
					url : webPath+'mgr/spread_addBatch.action',
					success : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示',flag);
						choiceStore_org.reload();
						addWindow_org.hide();
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
					}
				});
			}
		}
	}, {
		text : '保存并导出',
		id : 'org_save_export',
		handler : function() {
			if (aform_org.form.isValid()) {
				addWindow_org.hide();
				aform_org.form.submit({
				url : webPath+'mgr/spread_addBatchAndDC.action',
				success : function() {
//					console.log(addWindow_org);
					addWindow_org.hide();
				},
				failure : function() {
					addWindow_org.hide();
				}
			});
			}
		}
	}, {
		text : '重置',
		handler : function() {
			aform_org.form.reset();
		}
	}, {
		text : '取消',
		handler : function() {
			addWindow_org.hide();
		}
	} ]
});

addWindow_org.add(aform_org);
var mform_org = new Ext.FormPanel(
		{
			id : 'modi-form-org',
			formid : 'modiformogr',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 400
			},
			autowidth : true,
			buttonAlign : 'center',
			defaultType : 'textfield',
			fileUpload : true,  
		    layout : "form",  
			items : [
				{
					xtype : 'combo',
					width:100,
					fieldLabel : '优惠券',
					labelWidth:80,
					id : 'activity_modi',
					allowBlank : false,
					hiddenName : 'activity_rule_id',
					valueField :'activity_rule_id',
					displayField :'activity_rule_name',
					mode : 'remote',
					disabled:true,
					store : teminal_store,
					selectOnFocus : true,
					editable : false,
					triggerAction : 'all'
				},
				{
					 xtype: "hidden",
					 id:"spread_id_modi",
				     name:"spread_id",
				     valueField:'spread_id',
				     labelWidth:80,
				     width:100,
				},
				{
					xtype : 'combo',
					width:100,
					fieldLabel : '促销员',
					labelWidth:80,
					id : 'user_modi',
					allowBlank : true,
					hiddenName : 'user_id',
					valueField :'user_id',
					displayField :'user_name',
					mode : 'remote',
					store : user_store,
					selectOnFocus : true,
					editable : false,
					triggerAction : 'all'
				},
				new Ext.form.DateField({
					id : "starttime_m",
					format: 'Y-m-d',
					width : 80,
					emptyText : '开始时间',
					fieldLabel : '有效期',
					labelWidth:80,
					disabled:true,
					name:'start_time'
					
				}),
				new Ext.form.DateField({
							id : "endtime_m",
							format: 'Y-m-d',
							width : 50,
							name:'end_time',
							disabled:true,
							emptyText : '结束时间'
						
						}),
					
					
				]
		});


var modiWindow_org = new Ext.Window({
	id : 'modi_win',
	title : '设置促销员',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : winwidth,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'org_save',
		handler : function() {
//			if (aform_org.form.isValid()) {
			var spread_id_m = Ext.getCmp("spread_id_modi").getValue();
			var user_id_m = Ext.getCmp("user_modi").getValue();
//			console.log(user_id_m);
//			console.log(spread_id_m);
				Ext.Ajax.request({
					method :'POST',
					params:{spread_id:spread_id_m,user_id:user_id_m},
					url : webPath+'mgr/spread_updateBatch.action',
					success : function(data) {
//						console.log(data);
						var msg  = data.responseText.msg;
						Ext.Msg.alert('提示',msg);
						choiceStore_org.reload();
						modiWindow_org.hide();
					},
					failure : function(form, action) {
						var flag = action.result.msg;
						Ext.Msg.alert('提示', flag);
						
					}
				});
//			}
		}
	},
//	{
//		text : '重置',
//		handler : function() {
//			aform_org.form.reset();
//		}
//	},
	{
		text : '取消',
		handler : function() {
			modiWindow_org.hide();
		}
	} ]
});

modiWindow_org.add(mform_org);

var distributionform_org = new Ext.FormPanel(
		{
			id : 'distribution_form_ogr',
			formid : 'distributionformogr',
			labelWidth : 100, // label settings here cascade unless overridden
			method : 'POST',
			labelAlign : 'left',
			frame : true,
			bodyStyle : 'padding: 5px 5px 0',
			width : 'auto',
			defaults : {
				anchor : '0',
				width : 400
			},
			autowidth : true,
			buttonAlign : 'center',
			defaultType : 'textfield',
			fileUpload : true,  
		    layout : "form", 
			items : [
		         {
			         fieldLabel : '组织',
		        	 id : 'd_company_name',
		        	 name : 'company_name',
		        	 readOnly : true,
				     style:'background:#E6E6E6',
		        	 allowBlank : true,
		        	 blankText : '组织',
		        	 listeners : {
		        		 blur : function(obj) {//校验
		        		 }
		        	 }
		         },
				{
					width:100,
					fieldLabel : '批次号',
					id : 'd_batch_no',
					name : 'batch_no',
					readOnly : true,
				    style:'background:#E6E6E6',
				    allowBlank :true,
				},
				{
					fieldLabel : '分发备注',
					name : 'remark',
					allowBlank :true,
				},
				{	
					xtype : 'combotree',
					id : 'reverse_target_company_id',
	                fieldLabel : '目标组织',
	                hiddenName : 'target_company_id', 
					valueField :'company_id',
					blankText : '请选择目标组织',
					displayField :'company_name',
	                selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
	                allowBlank : false, 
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
		            	       Ext.getCmp('monite_search_can').getRootNode().reload();
		                       }  
		                      },'-',{
		                      text:'查找',
		  		              icon :  webPath + 'img/icon/search_icon.jpg',
		  		              tooltip: '搜索',
		  		             handler: function(){
	                        //  var searchValue =Ext.getCmp("monite_search_number1").getValue().trim();
							// var treepand=Ext.getCmp('monite_search_can');
		                  	//     treepand.getLoader().baseParams.tree_search= 'search';
		                  	//     treepand.getLoader().baseParams.company_name= searchValue;
		                  	//   	treepand.getRootNode().reload();
		                  	//   	treepand.getLoader().baseParams.tree_search= '';
		                  	//   	treepand.expandAll();
                                 searchValue_org_1 =Ext.getCmp("monite_search_number1").getValue().trim();
                                 Ext.getCmp("monite_search_can").expandAll();
                                 buffer:100;
                                 searchtree1.delay(1000);
		  	                      }
		  	                   }	
					         ],
	                        listeners : {    
	                        			'beforeload' : function(node) { 
	                        				this.loader.baseParams.companyId = node.id;} 
	                         			} 
	                		}, 
	                listeners:{   
	                        'beforeselect': function(comboxtree,newNode,oldNode){//选择树结点设值之前的事件   
	                        },   
			                'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
			                    var frm = Ext.getCmp("distribution_form_ogr").getForm(); 
			                    frm.findField('target_company_id').setValue(newNode.id); 
			                },   
			                'afterchange': function(comboxtree,newNode,oldNode){//选择树结点设值之后，并当新值和旧值不相等时的事件 
			                }
	                }     				
					
			},]
		});
var searchtree1 = new Ext.util.DelayedTask(function(){
    Ext.getCmp("monite_search_number1").filter.filter(searchValue_org_1);
});
var distribution_org = new Ext.Window({
	title : '分发批次',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : 475,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'reverse_save',
		handler : function() {
			// 表单验证通过
			if (distributionform_org.form.isValid()) {
				// 提交form
            	 distributionform_org.form.submit( {
            		 waitTitle :'提示',
            		 method :'POST',
            		 url : webPath+'mgr/spread_distribution.action',
            		 success : function(data) {
// 						console.log(data);
 						/*var msg  = data.responseText.msg;
 						Ext.Msg.alert('提示',msg);*/
 						choiceStore_org.reload();
 						distribution_org.hide();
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
		text : '取消',
		handler : function() {
			distribution_org.hide();
		}
	} ]
});




distribution_org.add(distributionform_org);
