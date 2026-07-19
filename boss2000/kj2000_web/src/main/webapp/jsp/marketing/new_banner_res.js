var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 

//**************所有设备数据***************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/banner_findNeByCompanyId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
});



//========================ComboBoxTree===============================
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
//private 
	destroy: function() { 
    Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
    Ext.destroy([this.node,this.tree]); 
    delete this.node; 
	} 
}); 
Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//==========================ComboBoxTree==================================


//*************************************************以下：左侧树*****************************************************
//左侧树——数据源
var tree_vendor_loader = new Ext.tree.TreeLoader({  
  url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
});  
tree_vendor_loader.on("beforeload", function(loader, node) {  
  loader.baseParams.companyId = node.id;  
});
//默认选中，如果只有一个，就选中第一个，如果有多级 ，就选中第二个
tree_vendor_loader.on("load", function(loader,node){ 
	expandPath3(node,treepanel,'west_panel',1);
});
//--------------------以下：左侧树工具-------------------
//左侧树——动态加载根节点
var vendor_root = new Ext.tree.AsyncTreeNode({  
  id : "root",  
  text : "北京康加科技有限公司"  
});
//左侧树——上部按钮
var vendor_tree_tbar=[
	{  
	    iconCls: 'icon-expand-all',  
	    tooltip: '展开',  
	    handler: function(){ 
	    	treepanel.expandAll();
	    	},  
	    scope: this,
	},'-',
	{  
	    iconCls: 'icon-collapse-all',  
	    tooltip: '收缩',  
	    handler: function(){ 
	    	treepanel.collapseAll(); 
	    	},  
	    scope: this,  
	},
	{  
		icon :  webPath + 'img/extjs/default/grid/refresh.gif',
   	tooltip: '刷新',  
      handler : function() {  
      	Ext.getCmp("monite_search_company").setValue('');
      	searchCompany(treepanel);
      }  
  }, 
  new Ext.form.TextField({
      width: 160, 
      id : 'monite_search_company',
      emptyText:'快速检索组织',
      enableKeyEvents: true,
      listeners:{
  		render: function(f){
  			this.filter = new QM.ux.TreeFilter(treepanel,{
  				clearAction : 'expand',
  				ignoreFolder:false
  			});
  		},
          keyup: {//添加键盘点击监听
          	fn:function(t,e){
              	if(e.getKey()==13){
              		searchCompany(treepanel);
              	}
          	}
          }
  	}
  }),
  '-', 
  { 
  	icon :  webPath + 'img/icon/search_icon.jpg',
  	tooltip: '搜索',
  	handler: function(){
  		searchCompany(treepanel);
  	}
  }
];
//--------------------以上：树工具-------------------
//左侧树——填充
var treepanel = new Ext.tree.TreePanel({  
	root : vendor_root,  
  loader : tree_vendor_loader,
	height : c_height,
	
  border : true,		//表框  
  animate : true,		//动画效果  
  autoScroll: true,	//自动滚动条  
  collapsible: false, 
  rootVisible: false, //根节点是否可见  
  tbar:vendor_tree_tbar//按钮
}); 
//左侧树——点击事件提示
treepanel.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
});
//左侧树——点击事件
treepanel.addListener('click',function(node, e){
	car_company_name = node.text;
	car_company_id = node.id;
	car_nextPageType = 'treesearch';
	reloadData(node);
});	

//左侧树——框架
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织列表',
		layout : 'fit',
		items : [treepanel],
		id : 'tab_vendor'
	}],
	listeners : {
		'tabchange' : function(tabPanel, newCard, oldCard) {
			if (newCard.id == 'tab_area') {
				tree_tab_change_flag = 1;
				initParam();
			}else if(newCard.id=='tab_vendor'){
				tree_tab_change_flag = 2;
				initParam();
			}
		},
	}
});



//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	if(record.data.enable_status == 0){
		abnt = "开启";
	}else{
		abnt = "关闭";
	}
	return	'<a href="javascript:void(0)" onclick="status_on_off(\'' 
				+ record.data.enable_status + '\', \'' 
				+ record.data.res_type + '\', \''
				+ record.data.template_res_id + '\')">'+abnt+'</a>';
//				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="banner_open(\'' 
//				+ record.data.banner_name + '\', \''
//				+ record.data.enable_status + '\', \''
//				+ record.data.template_res_id + '\')">适用范围</a>';
};


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/banner_findBannerTemplateRes.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'template_res_id'
			}, 
			{
				name : 'template_id'
			}, 
			{
				name : 'template_name'
			}, 
			{
				name : 'res_id'
			}, 
			{
				name : 'res_type'
			}, 
			{
				name : 'company_name'
			}, 
			{
				name : 'company_id'
			}, 
			{
				name : 'ne_no'
			}, 
			{
				name : 'device_name'
			}, 
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			}, 
			{
				name : 'template_status'//使能状态  0:禁止 1:使能
			}, {
				name : 'create_date'
			}, {
				name : 'username'	
			},{
				name : 'remark'	
			},
		])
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
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
//			selectModelForChoice_org,
//			selectModelForChoice_stat,
				
		  		 {
			          		header : "template_res_id",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'template_res_id',
			          	}, {
			          		header : "res_id",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'res_id',
			          	}, 
			          	{
			          		header : "适用类型",
			          		width : 100,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			    				var res_type = cellmeta.json.res_type;
			    				if(res_type == 1){
			    					return '组织';
			    				}else{
			    					return '设备';
			    				};
			    			},
			          		dataIndex : 'res_type'
			          	},
			          	{
			          		header : "投放组织",
			          		width : 120,
			          		dataIndex : 'company_name'
			          	}, 
			          	{
			          		header : "投放SN",
			          		width : 120,
			          		dataIndex : 'ne_no',
			          	}, 
			          	{
			          		header : "投放设备",
			          		width : 120,
			          		dataIndex : 'device_name',
			          	}, 
			          	{
			          		header : "模板名称",
			          		width : 120,
			          		dataIndex : 'template_name',
			          		renderer:function(value,record1,cellmeta,rowIndex,columnIndex,store){
			          			return 	'<a href="javascript:void(0)" onclick="preview(\'' 
//			    				+ record.data.enable_status + '\', \'' 
			    				+ cellmeta.data.template_id + '\')">'+value+'</a>';
			          		}
			          	},
			          	{
			          		header : "投放状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.enable_status;
			          			if(enable_status == 0){
			          				return '禁用';
			          			}else{
			          				return '可用';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'enable_status',
			          	},
			          	{
			          		header : "模板状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.template_status;
			          			if(enable_status == 0){
			          				return '不可用';
			          			}else{
			          				return '可用';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'template_status',
			          	},{
			          		header : "创建时间",
			          		width : 180,
			          		dataIndex : 'create_date',
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var create_date = cellmeta.json.create_date;
			        			var validity_time = '';
			        			if(create_date){
			        				validity_time = new Date(create_date.time).format("Y-m-d H:i:s")+"</br>";
			        			}
			        			return validity_time;
			          		}
			          	},
			          	{
			          		header : "创建人",
			          		width : 138,
			          		dataIndex : 'username'
			          	},{
			          		header : "备注",
			          		width : 138,
			          		dataIndex : 'remark',

			          		renderer:function(value, meta, record) {

			          				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

				          	       return value;

				          	    }
			          	},
			          	{
			          		header: "操作",
			          		dataIndex:"detail",
			          		width:150,
			          		renderer:columnRender
			          	}
		    		],
		defaults:{ 
			align:'center',
			height:80
			},
		
	}
			
			);
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm:selectModelForChoice_org,
				viewConfig : {
					forceFit : false,
					enableTextSelection:true
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.TextField({
					 id : "template_name_s",
					 width : 150,
					 emptyText : '模板名称',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',
//				new Ext.form.ComboBox({
//					id : 'enable_status_s',
//					lazyInit :true,
//					store : new Ext.data.SimpleStore({
//						fields : [ 'id', 'name' ],
//						data : [['1','可用'],['0','作废']]
//					}),
//					editable : false,
//					labelWidth : 80,
//					fieldLabel : '状态',
//					width : 100,
//					displayField : "name",
//					valueField : "id",
//					mode : "local",
//					emptyText : "状态",
//					triggerAction : "all",
//				}),'-',
				new Ext.form.TextField({
					 id : "ne_no_s",
					 width : 150,
					 emptyText : 'SN精准定位广告',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',
				{
					text : '查询',
					id:'searchbtn',
					iconCls :'searchicon',
					handler : function() {
						voltage_nextPageType = 'search';
						reloadData();
					}
				},'-',
				{
					text : '重置',
					iconCls :'reloadicon',
					handler : function() {
						resetForm();
					}
				},'-',{
							text : '新增',
							iconCls :'silk-add',
							handler : function() {
								banner_template_res_add_win.init();
								banner_template_res_add_win.show();
							}
						},
//						'-',{
//							text : '修改',
//							iconCls :'editicon',
//							handler : function(item) {
//								var selArray = selectModelForChoice_org.getSelections();
//								if (selArray.length == 1) {
//									banner_win.init(selectModelForChoice_org.getSelected());
//									banner_win.show();
//								} else {
//									Ext.Msg.alert('警告', '请选择1条规则！');
//								}
//                                reloadData();
//								
//							}
//						},
						'-',{
							text : '删除',
							iconCls :'silk-delete',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var template_res_id = record.get("template_res_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
	                                    if (btn == 'yes') {
	                                        Ext.Ajax.request({
	                                            url: webPath + 'mgr/banner_delBannerTemplateResById.action',
	                                            params: {'template_res_id': template_res_id},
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
									Ext.Msg.alert('警告', '请选择1条！');
								}

							}
						}
//						,'-',{
//							text : '导出',
//							type : 'button',
//							iconCls :'exporticon',
//							id : 'export_button',
//							handler : function(item) {
//								var count=choiceTable_stat.getStore().getCount();
//								if(count<1){
//									Ext.Msg.alert('提示', '无数据');
//									return;
//								}
//								var param = choiceStore_stat.baseParams;
//								var url =  webPath + 'mgr/banner_findBannerListDC.action?';
//								for(name in param){
//									url = url+'&'+name+"="+encodeURIComponent(param[name]);
//								}
//								window.location.href =url;
//							}
//						}
						],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	
	//查询
	function reloadData(){
		var template_name = Ext.getCmp("template_name_s").getValue();
//		var enable_status = Ext.getCmp("enable_status_s").getValue();
//		console.log(Ext.getCmp("ne_no_s").getValue());
		choiceStore_stat.baseParams={
				'template_name' : template_name,
				'company_id':car_company_id,
//				'enable_status' : enable_status,
				'ne_no':Ext.getCmp("ne_no_s").getValue(),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat);
      };
	
    //重置
  	function resetForm(){
  		Ext.getCmp("template_name_s").setValue();
//  		Ext.getCmp("enable_status_s").setValue();
  	}
  	function initParam(){
  		car_company_id = '-1';
  		car_company_name = '';
  	}

	//----------------------------图片方法
  	//显示图片- 获取行中图片路径
  	function getBoxSrc(){
  		var selArray = selectModelForChoice_org.getSelections();
		if (selArray.length == 1) {
			var record=selectModelForChoice_org.getSelections()[0];
			var data = record.data;
			if(record && record.data){
				var url1 = record.data.banner_img;
				if(url1){
					return url1;
				}
			}
		
		} 
		return 'img/nofoundimage.png';
	}
	
  	//set图片url
  	function isIE() { if(!!window.ActiveXObject || "ActiveXObject" in window) return true; else return false;};
	function isIE11(){ if((/Trident\/7\./).test(navigator.userAgent))return true; else return false;};
	function setBoxValue(url){
		 var uploadImage = Ext.get('upload_image1');
		 
		 var  imageShow_box = imageShow_box1;
         if (Ext.isIE) {//IE浏览器
        	 var imageShow_box_dom = imageShow_box.getEl().dom;
            imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
            imageShow_box_dom.filters.item("DXImageTransform.Microsoft.AlphaImageLoader").src = url; 
        }
         else if(isIE11()){
        	 var file = uploadImage.dom.files[0];
             	var imageShow_box_dom = imageShow_box.getEl().dom;
//        	 imageShow_box_dom.src = Ext.BLANK_IMAGE_URL;// 覆盖原来的图片   
               imageShow_box_dom.src = window.URL.createObjectURL(file);
        } 
         else {
            var file = uploadImage.dom.files[0];
            var imageShow_box_dom = imageShow_box.getEl().dom;
            imageShow_box_dom.src = window.URL.createObjectURL(file);
        }
	};
 	//预览
  	function fileUploadRender(){//图片预览
  		
        var uploadImage = Ext.get('upload_image1');
        uploadImage.on('change', function(e, t, eOpts){
            //上传图片类型,在前台的拦截
            var img_reg = /\.([jJ][pP][gG]){1}$|\.([jJ][pP][eE][gG]){1}$|\.([gG][iI][fF]){1}$|\.([pP][nN][gG]){1}$|\.([bB][mM][pP]){1}$/;
            //得到选择的图片路径   
            var path = uploadImage.getValue();
            if(path!=null && !Ext.isEmpty(path)) {
                var url = "file://" + path;
                 //是否是规定的图片类型   
                 if (img_reg.test(url)) {
                	 var imgField = Ext.getCmp("upload_image1");
//                	 if(imgField){
//                		 imgField.setRawValue(url);
//                	 }
                	 setBoxValue(url);
                } else {
                     Ext.Msg.alert('提示','请选择图片类型的文件！');
                 }
            }
        }, this);
    };

    var imageShow_box1=new Ext.BoxComponent(  {
        xtype: 'box', //或者xtype: 'component',
        width: '100%', //图片宽度
        height: 100, //图片高度
        fieldLabel: "预览图片",
        id:'imageShow_box1',
        autoEl: {
        	type: 'image',   
            tag: 'img',    //指定为img标签
            id:'banner_img',
          //  src: 'file:///C:/fakepath/u=2866699682,3415079202&fm=27&gp=0.jpg',  //Ext.BLANK_IMAGE_URL,//指定url路径
           // src: Ext.BLANK_IMAGE_URL,
            src: getBoxSrc(),
            complete: 'off'
        }
    });
	
  //---------------------------------以下:新增--------------------------------------
  
	
  
	

	//适用范围
	function banner_open(banner_name,enable_status,banner_id){
		banner_res_win.init(banner_id,banner_name);
		banner_res_win.show();
	}
	
	//状态开关
	function status_on_off(enable_status,banner_type,id){
		var estatus=0;
		if(enable_status == 1){
			estatus = 0;
		}else{
			estatus = 1;
		}
		// 直接控制开关状态
		  Ext.Ajax.request({
              url: webPath + 'mgr/banner_updCommonEnableStatus.action',
              params: {
            	  	'table':'banner_template_res',
					'enable_status':estatus,
					'id':id
              },
              success: function (request,action) {
                  var json = Ext.util.JSON.decode(request.responseText);;
                  var msg = json.msg;
                  Ext.Msg.alert('提示',msg);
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

	function preview(template_id){
		review(template_id, right_sheet);
	}
	
	//左侧树——框架
	var right_sheet = new Ext.TabPanel({
		id:'right_sheet',
		width : 300,
		activeTab : 0,
		border:false,
		activeItem: 'template_list' ,
		items :  [{
			title : '投放列表',
			layout : 'fit',
			items : [choiceTable_stat],
			hidden: true,
			id : 'template_list'
		
		}],
		listeners : {
			'tabchange' : function(tabPanel, newCard, oldCard) {
				if (newCard.id == 'template_list') {
					right_sheet.hideTabStripItem(oldCard);
				}
				right_sheet.doLayout();
			},
		}
	});
	right_sheet.items.items[0].show();
	
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				id:'west_panel',
				region : 'west',
				width : 300,
				collapsible : true,
				layout : 'fit',
				split:true,
//			    collapsed :true,//默认加载时，左侧布局为折叠状态,用于树
				items : [ vendor_tree_sheet ]//treepanel
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [right_sheet]
			} ],
			renderTo : 'new_banner_res'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	    voltage_nextPageType = 'search';
//	    reloadData();
});
