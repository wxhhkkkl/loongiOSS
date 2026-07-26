var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 
var car_company_id;
var car_company_name;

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
	
	var cn = Ext.getCmp("a_left_company_name");
	if(cn){
		cn.setValue(car_company_name);
	}
	var ci = Ext.getCmp("a_left_company_id");
	if(ci){
		ci.setValue(car_company_id);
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
				+ record.data.template_id + '\')">'+abnt+'</a>'
				;
};


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/banner_findBannerTemplateList.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'template_id'
			}, 
			{
				name : 'template_name'
			}, 
			{
				name : 'company_id'
			}, 
			{
				name : 'company_name'
			},{
				name : 'hierarchy'
			},  
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			},
			{
				name : 'username'
			}, {
				name : 'create_date'
			}, {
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
			          		header : "模板ID",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'template_id',
			          	}, {
			          		header : "所属组织ID",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'company_id',
			          	},
			          	{
			          		header : "所属组织",
			          		width : 120,
			          		dataIndex : 'company_name'
			          	}, 
			          	{
			          		header : "模板名称",
			          		width : 200,
			          		dataIndex : 'template_name',
			          	}, 
			          	
			          	{
			          		header : "状态",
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
			          	}, {
			          		header : "预览",
			          		width : 120,
			          		renderer:function(value,record1,cellmeta,rowIndex,columnIndex,store){
			          			return 	'<a href="javascript:void(0)" onclick="preview(\'' 
//			    				+ record.data.enable_status + '\', \'' 
			    				+ cellmeta.data.template_id + '\')">预览</a>';
			          		},
			          		dataIndex : 'enable_status'
			          	}, 
			          {
			          		header : "创建时间",
			          		width : 180,
			          		hidden:true,
			          		dataIndex : 'create_date',
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var start_date = cellmeta.json.start_date;
			        			var validity_time = '';
			        			if(start_date){
			        				validity_time = new Date(start_date.time).format("Y-m-d H:i:s")+"</br>";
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
					 emptyText : 'SN精准定位',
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
//								addForm_command.form.reset();
//								addWindow_command.show();
//								right_sheet.add(template_list_panel).show();
								openAddTemplatePanel();
								console.log(car_company_id,car_company_name);
								
							}
						},'-',{
							text : '修改',
							iconCls :'editicon',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
//									banner_win.init(selectModelForChoice_org.getSelected());
//									banner_win.show();
									edit_template(selectModelForChoice_org.getSelected().data,right_sheet);
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
//                                reloadData();
								
							}
						},'-',{
							text : '删除',
							iconCls :'silk-delete',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var template_id = record.get("template_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
	                                    if (btn == 'yes') {
	                                        Ext.Ajax.request({
	                                            url: webPath + 'mgr/banner_delBannerTemplateById.action',
	                                            params: {'template_id': template_id},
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
						},'-',{
							text : '导出',
							type : 'button',
							iconCls :'exporticon',
							id : 'export_button',
							handler : function(item) {
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = choiceStore_stat.baseParams;
								var url =  webPath + 'mgr/banner_findBannerTemplateListDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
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
	
	//查询
	function reloadData(){
		var banner_name = Ext.getCmp("template_name_s").getValue();
//		var enable_status = Ext.getCmp("enable_status_s").getValue();
		choiceStore_stat.baseParams={
				'template_name' : banner_name,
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
  		Ext.getCmp("enable_status_s").setValue();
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
  //表单_新增
  var addForm_command = new Ext.FormPanel({
  	id : 'addForm',
  	frame : true,
  	formid :'modiform',
  	trackResetOnLoad:true,
    fileUpload : true,  
  	height:'auto',
  	width : 'auto',
  	border:false,
  	defaultType :'textfield',
  	defaults : {
  		anchor : '0',
  		width : 400
  	},
  	items : [{	
		  			fieldLabel :'选择的机构ID',
		  			id :'company_id',
		  			name :'left_company_id',
		  			allowBlank :false,
		  			hidden:true,
		  			hideLabel:true
		  		},
				{	
					xtype : 'combotree',
					id : 'bcompany',
					fieldLabel : '广告主',
					hiddenName : 'company_id', 
					valueField :'company_id',
					blankText : '请选择目标组织',
					displayField :'company_name',
					selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
					allowBlank : false,
					emptyText:"请选择",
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
				            	   searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
				    	       Ext.getCmp("monite_search_number1").setValue('');
				               }  
				              },'-',{
				              text:'查找',
					              icon :  webPath + 'img/icon/search_icon.jpg',
					              tooltip: '搜索',
					              handler: function(){
					            	 searchCompany(Ext.getCmp('monite_search_can'),'monite_search_number1');
				                  }
				               }	
					         ],
				            listeners : {
				            			'beforeload' : function(node) {
				            				this.loader.baseParams.companyId = node.id;}
				             			}
				    		},
				
				  listeners:{
				  	//选择树结点设值之前的事件   
				  	'beforeselect': function(comboxtree,newNode,oldNode){},   
				  	'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
				  		var frm = Ext.getCmp("addForm").getForm(); 
				  		frm.findField('car_company_id').setValue(newNode.id);
				  	},   
				  	//选择树结点设值之后，并当新值和旧值不相等时的事件
				  	'afterchange': function(comboxtree,newNode,oldNode){},
				  	//监听下拉框展开事件
				  	/*,'expand':function(){
						Ext.getCmp('monite_search_number1').focus(true, true);
					}  */
				  	select : function(combo,record,index) {
					  	left_company_id = record.attributes.id;
						Ext.getCmp("company_id").setValue(left_company_id);
						
				  	}
				  }
				}, 
  		 {
  			fieldLabel :'模板名称',
  			name :'template_name',
  			regex: /^.{0,30}$/,
  			regexText : '不能大于30个字符',
  			id :'a_ba_t'
  		},
		{
            xtype: 'textfield',
            id: 'upload_image1',
            name: 'scene_main_img',
            inputType: 'file',
            buttonOnly: true,
            hideLabel: true,
            fieldLabel: '上传照片',    
            listeners: {
                'render': function(){fileUploadRender();}
            }
        },imageShow_box1,new Ext.form.TextArea( {
  			height :40,
  			fieldLabel :"广告链接",
  			id :'a_banner_url',
  			name :"banner_url",
  			regex: /^.{0,200}$/,
  			regexText : '不能大于200个字符',
  			labelSeparator :":"
  		}),
		new Ext.form.TextArea( {
  			height :60,
  			fieldLabel :"广告描述",
  			id :'a_banner_detail',
  			regex: /^.{0,500}$/,
  			regexText : '不能大于500个字符',
  			name :"banner_detail",
  		}),
  		
		new Ext.form.RadioGroup({
  			fieldLabel: '广告状态',
  			id:'b_enable_status',
  			width: 'auto',
  			items: [
  				{
  					name: 'enable_status',
  					inputValue: '1',
  					id:'bes',
  					width: 30,
  					checked:true,
  					boxLabel: '开启',
  					handler:function(){
  						if(this.checked){
  							//重置选项为空
  					
  						}
  					}
  				}, 
  				{
  					name: 'enable_status',
  					inputValue: '0',
  					width: 30,
  					boxLabel: '关闭',
  					handler:function(){
  						if(this.checked){
  						}
  					}
  				}
  			]
  		}),
		new Ext.form.DateField({
			fieldLabel : '有效期',
			id : "a_starttime",
			name:"start_date",
			format: 'Y-m-d H:i:s',
			width : 115,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("a_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("a_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
						var nps2 = nps.setDate(nps.getDate() + 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("a_endtime").setValue(nps3);
					}
				}
			}
		}),
		new Ext.form.DateField({
			id : "a_endtime",
			name:"end_date",
			format: 'Y-m-d H:i:s',
			width : 115,
			listeners: {
				change: function() {
					var nps = Ext.getCmp("a_starttime").getValue();
					var nps1 = new Date(nps).getTime();
					var npse = Ext.getCmp("a_endtime").getValue();
					var npse1 = new Date(npse).getTime();
					if(npse1 < nps1) {
						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
						var nps2 = npse.setDate(npse.getDate() - 1);
						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
						Ext.getCmp("a_starttime").setValue(nps3);
					}
				}
			}
		}),new Ext.form.TextArea( {
			width: 'auto',
			fieldLabel :"备注",
			id :'b_remark',
			name :"remark"
		})
  	]
  });

  
  
//弹窗_新增
var addWindow_command = new Ext.Window({
	id : 'addCommand_win',
	title : '广告新增',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 520,
	width : 465,
	autoShow : true,
	buttons : [ 
		{
			text : '保存',
			id : 'reverse_save',
			handler : function() {
				if (addForm_command.form.isValid()) {	//表单验证
					console.log(addForm_command.form);
					addForm_command.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/banner_addBannerMag.action',
						success : function(form, action) {
							addWindow_command.hide();
							var msg  = action.result.msg;
							Ext.Msg.alert('提示',msg);
							addForm_command.form.reset();
							Ext.getCmp("bcompany").setValue();
							reloadData();
						},
						failure : function(form, action) {
							addWindow_command.hide();
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag);
							addForm_command.form.reset();
						}
					});
				}
			}
		},
		{
			text : '重置',
			handler : function() {
				Ext.getCmp("bcompany").setValue(""); 
				addForm_command.form.reset();
			}
		},
		{
			text : '取消',
			handler : function() {
				addWindow_command.hide();
				addForm_command.form.reset();
			}
		}
	]
});
addWindow_command.add(addForm_command);
//---------------------------------以下:新增--------------------------------------
	

function preview(template_id){
	review(template_id, right_sheet);
}
  
	

	//适用范围
	function banner_open(template_name,enable_status,template_id){
		banner_res_win.init(template_id,template_name);
		banner_res_win.show();
	}
	
	//状态开关
	function status_on_off(enable_status,template_id){
		var estatus=0;
		if(enable_status == 1){
			estatus = 0;
		}else if(enable_status == 0){
			estatus = 1;
		}
		// 直接控制开关状态
		  Ext.Ajax.request({
              url: webPath + 'mgr/banner_updCommonEnableStatus.action',
              params: {
            	  'table':'banner_template',
					'enable_status':estatus,
					'id':template_id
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
	
	var templateStatus = new Ext.form.RadioGroup({
		fieldLabel: '开启状态',
		id:'enable_status',
		width: 'auto',
		items: [
			{
				name: 'enable_status',
				inputValue: '1',
				id:'bes',
//				width: 30,
				checked:true,
				boxLabel: '开启',
				handler:function(){
					if(this.checked){
						//重置选项为空
					}
				}
			}, 
			{
				name: 'enable_status',
				inputValue: '0',
//				width: 30,
				boxLabel: '关闭',
				handler:function(){
					if(this.checked){
					}
				}
			}
		]
	});
	var templateStatusPanel = new Ext.Panel({
	 	 columnWidth:.2,
	   labelWidth:53,
	   labelAlign:'left',
	   layout: 'form',
	   items: [templateStatus]
	});

	
	var template_add_btns=new Ext.Button({
		text : '保存',
		id : 'sava_template_btn',
		iconCls:'Groupadd',
		handler : function() {
			// 表单验证通过
			if (template_add_panel.form.isValid()) {
			// 提交form
				template_add_panel.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath+'mgr/banner_addBannerTemplatePage.action',
						success : function(form, action) {
							console.log('form',form);
							console.log('action',action);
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
	});
//	Ext.getCmp('active_btn').btnEl.setStyle('background-color',"yellow");
	var templateButtonPanel = new Ext.Panel({
	 	 columnWidth:.3,
	   layout: 'form',
	   items: [template_add_btns]
	});
	
	var template_add_panel;
	function openAddTemplatePanel(){
		template_add_panel = new Ext.FormPanel({
	        frame : true,
//	        baseCls : 'my-panel-no-border',  //去掉边框
	        fileUpload : true,  
	        border:false,
	        height : c_height-60,
			autoscroll:true,
	        layout : 'form',
	        defaults : {
				 bodyStyle:'padding-top:6px',
				 style : 'margin:5px 30px 5px 20px',
				    layout:'column'
			 },
	        items: template_add_panel_items
	    });
		template_add_panel.setAutoScroll(true);
		console.log(c_height);
		var template_list_panel = new Ext.Panel({
			title : '模板添加',
			layout : 'fit',
			items : [template_add_panel],
			height : c_height-20,
			autoscroll:true,
			closable:true,
			id : 'template_add'
		});
		
		
		 var panel = right_sheet.getItem('template_add');
		if (panel == null) {
			template_list_panel.doLayout();
			right_sheet.add(template_list_panel).show();
		} else {
			panel.doLayout();
			right_sheet.unhideTabStripItem(panel.show());
		}
		
	}
	
	var columnLength = 4;
	var firstCellLength=150;
	var otherCellLength=53;
	
	function getOneCell(field,idName,allowBlank){
		var panel = {
         	xtype:'textfield',
			fieldLabel : field,
			id : idName,
			name : idName,
			anchor:'95%',
		};
		if(allowBlank ){
			panel.allowBlank=allowBlank;
			panel.blankText="此必填项不可为空";
		}
		return panel;
	}
	
	function getOneColumn(items,cellLength){
		var panel = new Ext.Panel({
	       	 columnWidth:.3333,
	         labelWidth:cellLength,
	         labelAlign:'left',
	         layout: 'form',
	         items: items
		});
		return panel;
	}
	
	function setTemplateInfoRow(){
		var templateInfo = [];//基础信息
//		templateInfo.push(getOneColumn(getOneCell("","info"),firstCellLength));
		templateInfo.push(getOneColumn(getOneCell("模板名称","template_name",true),firstCellLength));
		templateInfo.push(getOneColumn(getOneCell("备注","remark"),otherCellLength));
		templateInfo.push(templateStatusPanel);
//		templateInfo.push(templateButtonPanel);
		return templateInfo;
	}
	
	function setCompanyInfoRow(){
		var companyInfo = [];//组织信息
		companyInfo.push(getOneColumn([new Ext.form.TextField({
     		 id : "a_left_company_name",
      		 width : 200,
      		 fieldLabel :'组织名称',
      		 name :'company_name',
      		 readOnly : true,
      		 anchor:'95%',
      	     style : 'background:#E6E6E6',
      		 listeners : {
                  render: function(f){
                    f.setValue(car_company_name);
                  }
               }
      	})],firstCellLength));
		
		companyInfo.push(getOneColumn([new Ext.form.TextField({	
      		fieldLabel :'组织ID',
      		id :'a_left_company_id',
      		name :'company_id',
      		anchor:'5%',
      		value:car_company_id,
      		hidden:true,
      		hideLabel:true,
      		allowBlank :false,
      		 listeners : {
                  render: function(f){
                    f.setValue(car_company_id);
                  }
               }
      	})],firstCellLength));
		companyInfo.push(templateButtonPanel);
		return companyInfo;
	}
	

	var companyInfo = setCompanyInfoRow();//初始化
	var templateInfo =setTemplateInfoRow();//初始化
	var template_add_panel_items =[];
	function getPageRow(title,items){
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
	template_add_panel_items.push(getPageRow("",companyInfo));//初始化
	template_add_panel_items.push(getPageRow("",templateInfo));//初始化
	function getTemplateAddPanel(){
		 Ext.Ajax.request({
             url: webPath + 'mgr/banner_initTemplatePage.action',
//             async:true,
             success: function (request, action) {
                 var json = Ext.util.JSON.decode(request.responseText);
                 if(json && json.data && json.data.length){
                	 var data = json.data;
                	 for(var i=0;i<data.length;i++){
                		 var onePage = data[i];
                		 var list = onePage.target_list;//是否包含指标
                		 var columnArr2=[];
                		 var columnArr3=[];
                		 var columnArr4=[];
                		 if(list && list.length>0){
                			 for(var j=0;j<list.length;j++){
                				 var cellData = list[j];
                				 var idName="page-"+onePage.page_id+"-"+cellData.metric_id;
                				 columnArr2.push(getOneCell(cellData.metric_name+":广告位1",idName+"-1"));
                				 columnArr3.push(getOneCell("广告位2",idName+"-2"));
                				 columnArr4.push(getOneCell("广告位3",idName+"-3"));
                			 }
                		 }else{//不包含指标
                			 var idName="page-"+onePage.page_id;
            				 columnArr2.push(getOneCell("广告位1",idName+"-1"));
            				 columnArr3.push(getOneCell("广告位2",idName+"-2"));
            				 columnArr4.push(getOneCell("广告位3",idName+"-3"));
                		 }
                		 var columnPanel2=getOneColumn(columnArr2,firstCellLength);//一列
                		 var columnPanel3=getOneColumn(columnArr3,otherCellLength);//一列
                		 var columnPanel4=getOneColumn(columnArr4,otherCellLength);//一列
                		 var onePageArr = [];
                		 onePageArr.push(columnPanel2);
                		 onePageArr.push(columnPanel3);
                		 onePageArr.push(columnPanel4);
                		 template_add_panel_items.push(getPageRow(onePage.page_name,onePageArr));
                	 }
                 }
             }
         });
	};
	
	getTemplateAddPanel();
	
	
	//左侧树——框架
	var right_sheet = new Ext.TabPanel({
		id:'right_sheet',
		width : 300,
		activeTab : 0,
		border:false,
		activeItem: 'template_list' ,
		items :  [{
			title : '模板列表',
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
//			width : 'auto',
			id:'stat_panel',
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
				items : [ treepanel ]//vendor_tree_sheet
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [right_sheet]
			}],
			renderTo : 'new_banner_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
//	    voltage_nextPageType = 'search';
//	    reloadData();
});
