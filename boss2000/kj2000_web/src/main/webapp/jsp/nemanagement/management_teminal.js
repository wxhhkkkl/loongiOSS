var winwidth = 350; // 增加或修改窗体宽度
var tml_company_id = '';
var tml_commany_name = '';
var user_id_rs='';
var nextPageType = '';
var c_width = '';
var c_height = '';
var searchValue_org='';
var root_id='';
var root_name='';

//add by ry
var temp_ID = []; 		//获取已经选中得设备id	
var temp_NO = []; 		//获取已经选中得设备名字

//公司store
var company_store = new Ext.data.Store({ 
	fields : ['company_id', 'company_name'], 
	baseParams:{keyvalue:'validstatus'},   //加载终端编号                                   
	proxy: new Ext.data.HttpProxy({method:'post',url:webPath+'mgr/orgUser_loadOrgHierarchyCmpId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['company_id','company_name'])
});
company_store.load();

var choiceStore_ur = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/orgUser_findAllUserByOrgId.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ {
		name : 'userid'
	},{
		name : 'realname'
	},{
		name : 'username'
	}])
});
var device_store = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findDevicesByhierachy.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ {
		name : 'ne_id'
	},{
		name : 'ne_no'
	}])
});
var choiceStore_teminal = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/device_findNeByUserId.action'
			//url : webPath + 'mgr/device_findCarNeInfo.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		}, [ {
			name : 'ne_id'
		}, {
			name : 'company_id'
		}, {
			name : 'company_name'
		}, {
			name : 'ne_no'
		}, {
			name : 'device_name'
		}, {
			name : 'manager'
		}, {
			name : 'manager_phone'
		}, {
			name : 'online_status'
		}, {
			name : 'tariff_package_id'
		}, {
			name : 'device_status'
		}, {
			name : 'remark'
		}, {
			name : 'province_id'
		}, {
			name : 'city_id'
		},{
			name : 'region_id'
		},{
			name : 'address'
		},{
			name : 'scene1_id'
		},{
			name : 'scene2_id'
		} ])
	});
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
//    setNode : function(node){ 
//              this.node = node; 
//        var text = node.text; 
//        this.lastSelectionText = text; 
//        if(this.hiddenField){ 
//            this.hiddenField.value = node.id; 
//        } 
//        Ext.form.ComboBox.superclass.setValue.call(this, text); 
//        this.value = node.id; 
//    }, 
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
var root_teminal = new Ext.tree.AsyncTreeNode({  
		    id : "root",  
		    text : "北京康加科技"  
	});  
		var loader_teminal = new Ext.tree.TreeLoader({  
		    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
		});  
		loader_teminal.on("beforeload", function(loader, node) {  
		    loader.baseParams.companyId = node.id; 
		    Ext.Ajax.request({
		    	url :webPath+'mgr/orgUser_loadCompanyInfo.action',
		    	success:function(request,options){
		    		var json = Ext.util.JSON.decode(request.responseText);
		    		root_id =json.orgId;
		    		root_name = json.orgName;
		    	}
		    });
		}); 
		loader_teminal.on("load", function(loader,node){ 
			if(node.isRoot || node.getDepth()==1){
				expandPath3(node,tree_teminal,'west_panel',1);
			}
		});
	var tree_teminal = new Ext.tree.TreePanel({  
		    root : root_teminal,  
		    loader : loader_teminal,  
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
		        	tree_teminal.expandAll();
		        	},  
		        scope: this  
		      }, '-', {  
		        iconCls: 'icon-collapse-all',  
		        tooltip: '收缩',  
		        handler: function(){ 
		        	tree_teminal.collapseAll(); 
		        	},  
		        scope: this  
		      },{  
		            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
		            tooltip: '刷新',   
		            handler : function() {  
		            	Ext.getCmp("monite_search_company").setValue('');
		            	searchCompany(tree_teminal);
		            }  
		        }, new Ext.form.TextField({
		            width: 160, 
		            id : 'monite_search_company',
		            emptyText:'快速检索组织/客户编码',
		            enableKeyEvents: true,
		            listeners:{
		        		render: function(f){
		        			this.filter = new QM.ux.TreeFilter(tree_teminal,{
		        				clearAction : 'expand',
		        				ignoreFolder:false
		        			});
		        		},
		                keyup: {//添加键盘点击监听
		                	
		                    fn:function(t,e){
		                    	if(e.getKey()==13){
		                    		searchCompany(tree_teminal);
		                    	}
		                      }
		                  }
		        	}
		        }), '-', { 
		  		          icon :  webPath + 'img/icon/search_icon.jpg',
		  		          tooltip: '搜索',
		  		          handler: function(){
		  		        	searchCompany(tree_teminal);
		  	              }
		  	        }]
	});  
	tree_teminal.addListener('click',function(node, e){
/*		   if(node.leaf){//叶子节点，取父节点
			   tml_commany_name = node.parentNode.text;
			   tml_company_id = node.parentNode.id;
		   }else{
			   tml_commany_name = node.text;
			   tml_company_id = node.id;
		   }*/
		 tml_commany_name = node.text;
		 tml_company_id = node.id;
		 nextPageType = 'treeSearch';
		 choiceStore_ur.load({
			 params : {
				 'nextPageType':nextPageType,
				'company_id' :tml_company_id,
				'type' : 2
			 }
		 });
		 choiceStore_teminal.removeAll();
		 if(tml_company_id==root_id){
			 Ext.getCmp("del_teminal").show();
				Ext.getCmp("add_teminal").show();
//			 tbar_btn_teminal.show();
		   }else{
			   Ext.getCmp("del_teminal").hide();
				Ext.getCmp("add_teminal").hide();
//			   tbar_btn_teminal.hide();
//			   console.log(user_panel.lastSize.height);
			 document.getElementById('panel1').style.height=console.log(user_panel.lastSize.height);
//			   data_panel.lastSize.height.setValue(c_height);
		   }
	});	
	
//	root_teminal.expand();
///==============树结束================
// ==============资源方列表开始===============
var checkModelForChoice_us = new Ext.grid.ColumnModel([
               {
						header : "资源方id",	
						width : 150,
						hidden : true,
						dataIndex : 'userid'
               },
               {
            	   header : "资源方名称",
            	   width : 180,
            	   dataIndex : 'realname'
               },
				{
					header : "登录名",
					width : 180,
					dataIndex : 'username'
				}]);

var choiceTable_us = new Ext.grid.GridPanel(
		{
			height : c_height,
			cm : checkModelForChoice_us,
			autoSrcoll : true,
			viewConfig : {
				forceFit : true
			},
			store : choiceStore_ur,
			tbar : ['-',{  
	            icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	            tooltip: '刷新',   
	            handler : function() {  
	            	choiceStore_ur.load({
		  				params : {
		  					'nextPageType':'treeSearch',
		  					'company_id' : tml_company_id,
							 'type' : 2
		  					}
		  				});
	            	Ext.getCmp("realName_s").setValue('');
	            }  
	        },new Ext.form.TextField({
					id : "realName_s",
					width : 115,
					emptyText : '资源方名称',
					enableKeyEvents: true,
					listeners:{
						
		                keyup: {//添加键盘点击监听
		                	
		                    fn:function(t,e){
		                    	if(e.getKey()==13){
		                    		var searchValue_org =Ext.getCmp("realName_s").getValue().trim();
		                    		Ext.getCmp("realName_s").filter.filter(searchValue_org);
		                    	}
		                      },buffer: 350
		                  }
					}
				}),'-',{  
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '查找',  
			          handler : function() {  
			        	  choiceStore_ur.load({
			  				params : {
			  					nextPageType:'search',
			  					'company_id' : tml_company_id,
								  'realName' : Ext.getCmp("realName_s").getValue(),
								  'type' : 2
			  					}
			  				});
			          }  
			      }]
		});
choiceTable_us.addListener("rowclick", function(row, rowIndex, e) {
	var selArray = 	choiceTable_us.getSelectionModel().getSelections();
	var rowcnt = selArray.length; 
	if(rowcnt == 1){
/*			choiceStore_cmd.load({
				params : {
					'ne_id' : selArray[0].get('ne_id') ,
					'company_id' : g_company_id,
						start : 0,
						limit : page_size
					}
				});*/
			nextPageType = 'cmdsearch';
			user_id_rs =  selArray[0].get('userid');
			reloadData();
			resetForm();
	}
});
//=================资源方列表结束====================

	var selectModelForChoice_teminal = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_teminal = new Ext.grid.ColumnModel([ selectModelForChoice_teminal,
		 {
		header : "设备id",
		width : 80,
		dataIndex : 'ne_id',
		hidden : true
	}, {
		header : "SN码",
		width : 110,
		dataIndex : 'ne_no'
	},{
		header : "所属组织ID",
		width : 30,
		hidden : true,
		dataIndex : 'company_id'
	},{
		header : "所属组织",
		width : 160,
		dataIndex : 'company_name'
	}, {
		header : "别名",
		width :160,
		dataIndex : 'device_name'
	},{
		header : "管理人",
		width : 70,
		dataIndex : 'manager'
	}, {
		header : "管理人联系方式",
		width : 100,
		dataIndex : 'manager_phone'
	}, {
		header : "在线状态",
		width : 70,
		renderer:online_status_render,
		dataIndex : 'online_status'
	}, {
		header : "套餐",
		width :100,
		renderer:tariff_package_render,
		dataIndex : 'tariff_package_id'
	},{
		header : "激活状态",
		width : 60,
		renderer : device_status_render,
		dataIndex : 'device_status'//0:初始，1：待激活，2：激活，3：销毁，4、退货，5、换货
	}, {
		header : "备注",
		width :150,
		dataIndex : 'remark'//备注
	}, {
		header : "省",
		width :80,
		renderer:province_render,
		dataIndex : 'province_id'
	}, {
		header : "市",
		width :80,
		renderer:city_render,
		dataIndex : 'city_id'
	}, {
		header : "区",
		width :80,
		renderer:region_render,
		dataIndex : 'region_id'
	},{
		header : "设备所在地",
		width : 130,
		dataIndex : 'address'
	}, {
		header : "大场景",
		width :100,
		renderer:scene1_id_render,
		dataIndex : 'scene1_id'
	}, {
		header : "小场景",
		width :100,
		renderer:scene2_id_render,
		dataIndex : 'scene2_id'
	}]);


	var tbar_btn_teminal =  new Ext.Toolbar({  
	    items: [ '-',{
					text : '添加',
					type : 'button',
					iconCls :'silk-add',
					id : 'add_teminal',
					handler : function(item) {
						if(user_id_rs == ''){
							Ext.Msg.alert('警告', '请选择一个资源方用户！');
						}else{
							aform_teminal.form.reset();
							Ext.getCmp('a_teminal_company_name').setValue(tml_commany_name);
							Ext.getCmp('a_teminal_company_id').setValue(tml_company_id);
							Ext.getCmp('a_teminal_user_id').setValue(user_id_rs);
							reloadDeviceData();
							addWindow_teminal.show();
						}
					}
				}, '-', {
					buttonAlign : 'right',
					text : '删除',
					iconCls :'silk-add',
					id : 'del_teminal',
					handler : function() {
						var selArray = selectModelForChoice_teminal.getSelections();
						if (selArray.length == 1) {
							var record = choiceTable_teminal.getSelectionModel().getSelected();
							Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
								if (btn == 'yes') {
									Ext.Ajax.request({
										url : webPath+'mgr/device_deleRelationNeAndUser.action',
										params : {'ne_id' : record.data.ne_id,'user_id':user_id_rs},
										success : function(request,options) {
											var json = Ext.util.JSON.decode(request.responseText);
											if(json.failure == true){
												Ext.Msg.alert("失败",json.msg);
											}
											if(json.success == true){
												choiceTable_teminal.getStore().remove(record);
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
				},'-',{
					text : '导出',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button',
					handler : function(item){
						var count=choiceTable_teminal.getStore().getCount();
						if(count<1){
							Ext.Msg.alert('提示', '无数据');
							return;
						}
						var param = choiceStore_teminal.baseParams;
						var url =  webPath + 'mgr/device_findNeByUserIdDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				}]
	});  
	
	function reloadData(){
		choiceStore_teminal.baseParams = {
				'nextPageType' : nextPageType,
				'userid' : user_id_rs,
				'ne_no' : Ext.getCmp("teminal_ne_no_s").getValue(),
				'device_status' : Ext.getCmp("teminal_device_status_s").getValue(),
				'online_status' : Ext.getCmp("online_status_s").getValue(),
				'company_id' : tml_company_id,
				'comany_name' : Ext.getCmp("teminal_comany_name_s").getValue(),
				//'isQueryChildren':0,
				start:0,
				limit:page_size
			};
		choiceStore_teminal.load({
			params : {
			}
		});
	}
	function reloadDeviceData(){
		device_store.baseParams={
			'company_id':tml_company_id
		};
		device_store.load({
			params : {
			}
		});
	}
	
	function resetForm(){
			Ext.getCmp("teminal_ne_no_s").setValue();
			//Ext.getCmp("teminal_ne_model_s").setValue();
			Ext.getCmp("teminal_device_status_s").setValue();
			Ext.getCmp("online_status_s").setValue();
			Ext.getCmp("teminal_comany_name_s").setValue();
	}
	
	function refresh(){
//		tree_teminal.getRootNode().reload();
//		reloadData();
//		resetForm();
	}	
	
	
	function refreshNE(){
//		tree_teminal.getRootNode().reload();
//		reloadData();
//		resetForm();
	}
	
	
	var choiceTable_teminal = new Ext.grid.GridPanel(
			{
				height : c_height,
				sm : selectModelForChoice_teminal,
				cm : checkModelForChoice_teminal,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_teminal,
				tbar : [{
					xtype: 'buttongroup',  
			        columns: 13,   
			        floatable:true,  
			        defaults: {  
			            scale: 'small'  
			        }, 
			        items:[ 
//			                new Ext.form.Label({
//								text : '设备SN/别名 :'
//							}),
						new Ext.form.TextField({
							id : "teminal_ne_no_s",
							width : 115,
							emptyText : '别名/SN'
						}),
//						new Ext.form.Label({
//							text : '状态 :'
//						}),
						new Ext.form.ComboBox({
							id : 'teminal_device_status_s',
							width : 115,
				            xtype : 'combo',  
				            name : 'device_status',  
				            anchor : '100%',  
				            emptyText : '激活状态',  
				            mode : 'local',  
				            store : new Ext.data.SimpleStore({  
				                        fields : ['value', 'text'],  
				                        data : [['0', '初始化'],  
				                                 ['1', '待激活'],  
				                                 ['2', '已激活']]
				                    }),  
				            triggerAction:'all',  
				            valueField : 'value',  
				            displayField : 'text' 
						}),
						new Ext.form.ComboBox({
							triggerAction : "all",
							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : getCacheOnlineStatusData()//[["1" ,"在线"],["0","离线"]]
							}),
							editable : false,
							labelWidth : 80,
							id : 'online_status_s',
							fieldLabel : '在线状态:',
							width : 70,
							displayField : "name",
							valueField : "id",
							mode : "local",
//							value:1,//默认值
							emptyText : "在线状态"
						}),
//						new Ext.form.Label({
//							text : '所属组织 :'
//						}),
						new Ext.form.TextField({
							id : "teminal_comany_name_s",
							width : 150,
							emptyText : '所属组织'
						}),
						
						{
							text : '查询',
							iconCls :'silk-add',
							handler : function() {
								nextPageType = 'search';
								reloadData();
							}
						},
//						{
//							text : '测试',
//							iconCls :'silk-add',
//							handler : function() {
//								Ext.Ajax.request({
//									url :webPath+'mgr/report_checkPrintReport.action',
//									params:{'reportId':'13532'},
//									success:function(){
//										alert("11");
//									}
//								})
//							}
//						},
						{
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
				            	tbar_btn_teminal.render(this.tbar);   
				            }  
				        },
				        bbar :new Ext.PagingToolbar( {
							id :'ptb',
							pageSize : page_size,
							store :choiceStore_teminal,
							displayInfo :true,
							displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
							emptyMsg :"没有记录"
						})
			});

var user_panel = new Ext.Panel({
					id:'panel2',
					region : 'west',
					collapsed : false,
					collapsible : true,
					split:true,
					width : 220,
					layout : 'fit',
					items : [choiceTable_us]
});
var data_panel = new Ext.Panel({
		id:'panel1',
		region : 'center',
		collapsed : false,
		collapsible : false,
		layout : 'fit',
		width : 'auto',
		items : [ choiceTable_teminal ]
});
	var leftpane_cmd = new Ext.Panel({
		layout : 'border',
		region : 'center',
		width : 'auto',
		items : [user_panel,data_panel]
	});


// Ext.onReady(function() {
// 	Ext.QuickTips.init();		
// 	var viewSizeObj = new Ext.Panel({
// 		renderTo : 'managerTeminal_div',
// 		width : 'auto',
// 		height : c_height,
// 		layout : 'border',
// 		items : [ {
// 			region : 'west',
// 			width : 200,
// 			collapsible : true,
// 			split:true,
// 			layout : 'fit',
// 			items : [ tree_teminal]
// 		}, {
// 			region : 'center',
// 			xtype : 'container',
// 			layout : 'fit',
// 			height : c_height,
// 			items : [leftpane_cmd]
// 		}]
// 	});
// 	// 页面尺寸发生改变
// 	Ext.EventManager.onWindowResize(function() {
		
// 		var viewSizeObj = Ext.getBody().getViewSize();
// 		cmdMgrPanel.setSize(viewSizeObj.width, viewSizeObj.height);
		
// 		//document.getElementById("mapDiv").style.width = (viewSizeObj.width - 315) + "px";
// 		//document.getElementById("mapDiv").style.height = (viewSizeObj.height - 190) + "px";
		
// 	});
// });

var company_panel = new Ext.Panel({
			region : 'west',
			id:'west_panel',
			width : 300,
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ tree_teminal ]
});
	
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init(); 
	

	Ext.Ajax.request({
		url: webPath+'mgr/orgUser_checkUserRole.action',
		success:function(request,options){
			var json = Ext.util.JSON.decode(request.responseText);
			if(json.type==2){
				var teminalMgrPanel = new Ext.Panel({
					renderTo : 'managerTeminal_div',
					width : 'auto',
					height : c_height,
					layout : 'border',
					items : [data_panel]
				});
				Ext.getCmp("del_teminal").hide();
				Ext.getCmp("add_teminal").hide();
//				tbar_btn_teminal.hide();
				user_id_rs = json.userId;
				tml_company_id=json.orgId;
				reloadData();
			}else{
				var teminalMgrPanel = new Ext.Panel({
					renderTo : 'managerTeminal_div',
					width : 'auto',
					height : c_height,
					layout : 'border',
					items : [ company_panel,leftpane_cmd]
				});
			}
		}
	});
Ext.EventManager.onWindowResize(function() {
		
		var viewSizeObj = Ext.getBody().getViewSize();
		// cmdMgrPanel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
});
//==================增加开始===================
	/* 增加新数据 */
	var aform_teminal = new Ext.FormPanel(
			{
				id : 'add-form-teminal',
				formid : 'addformogr',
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
				autowidth : true,
				buttonAlign : 'center',
				defaultType : 'textfield',
				items : [
				         {
				        	 id : 'a_teminal_user_id',
				        	 name : 'user_id',
				        	 hidden : true
				         },
				         {
				        	 id : 'a_teminal_company_id',
				        	 name : 'company_id',
				        	 hidden : true
				         },
				         new Ext.form.TextArea( {
				 			fieldLabel :'适用范围',
				 			height :60,
				 			id :'a_arrNeNo',
				 			labelSeparator :":",
				 			allowBlank : false,
				 			emptyText:"批量添加时，可手动输入设备号，以逗号隔开（区分大小写）"
				 		}),
				         {
				        	 fieldLabel : '所属组织',
				        	 id : 'a_teminal_company_name',
				        	 name : 'company_id',
				        	 allowBlank : false,
				        	 readOnly:true,
				        	 blankText : '企业不许为空',
				        	 listeners : {
				        		 blur : function(obj) {//校验
				        		 }
				        	 }
						 },
//					 	new Ext.form.Label({
//						text : '关联设备 :'
//						}),
						 {	
								fieldLabel :'选中的设备的id数组（隐藏）',
								id :'a_neId',
								name :'ne_id',
								hidden:true,
								hideLabel:true,
								readOnly : true,
								allowBlank : true,
							},
						 {
								xtype: 'combo',
							    fieldLabel:'选择设备',
							    id:'checkbox_device_id',
							    name:'multiselect',
							    store:device_store,
							    valueField:'ne_id',
							    displayField:'ne_no',
							    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input name="{[values.ne_id]}" id="{[values.ne_id]}"   type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
							    mode:'local',
							    triggerAction:'all',
							    frame:true,
							    typeAhead: true,
							    selectOnFocus:true,
							    onSelect : function(record, index){
							        if(this.fireEvent('beforeselect', this, record, index) !== false){
							        	Ext.getCmp("a_arrNeNo").setReadOnly(true);
							        	//当前选中的设备的id和no
							        	var ne_id = record.data.ne_id;
							        	var ne_no = record.data.ne_no;
							        	//当前选中数据的原选中状态
							        	var check = record.data.check;
							        	
							        	
							            record.set('check',!check);	//反转选中状态
							            if(record.get('check')){	//选中状态是否是true
						                	temp_ID.push(ne_id);
						 		            temp_NO.push(ne_no);
						                }else{
						                	temp_ID.remove(ne_id);
						                	temp_NO.remove(ne_no);
						                };
						                
						                this.setValue(temp_NO.join());
							            this.value=temp_ID.join();
							            this.fireEvent('select', this, record, index);
						                
							            if(temp_ID.length!=0){
							            	Ext.getCmp("a_arrNeNo").setReadOnly(true);
							            }else{
							            	Ext.getCmp("a_arrNeNo").setReadOnly(false);
							            }
							            
							            
							            //将选中的设备ne_id，存入设备展示框中
							            Ext.getCmp("a_neId").setValue(temp_ID);
							            Ext.getCmp("a_arrNeNo").setValue(); 
							            Ext.getCmp("a_arrNeNo").setValue(temp_NO);
							        }
							    },
							},
						]
			});

	var addWindow_teminal = new Ext.Window({
		title : '新增终端',
		modal : true,
		closeAction : 'hide',
		autoScroll : true,
		height : 'auto',
		width : 535,
		autoShow : true,
		buttons : [ {
			text : '保存',
			id : 'teminal_save',
			handler : function() {
				// 表单验证通过
				if (aform_teminal.form.isValid()) {
					// 提交form
					aform_teminal.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath+'mgr/device_addNeAndUserReRelation.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
//								addWindow_teminal.hide();
								aform_teminal.form.reset();
								this.choiceStore_teminal.reload();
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
			text : '重置',
			handler : function() {
				aform_teminal.form.reset();
				Ext.getCmp('a_teminal_company_name').setValue(tml_commany_name);
				Ext.getCmp('a_teminal_company_id').setValue(tml_company_id);
							Ext.getCmp('a_teminal_user_id').setValue(user_id_rs);
							reloadDeviceData();
			}
		}, {
			text : '取消',   
			handler : function() {
				addWindow_teminal.hide();
			}
		} ]
	});
	addWindow_teminal.add(aform_teminal);

//==================增加结束===================


