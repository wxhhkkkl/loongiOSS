var winwidth = 600; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  nextPageType ='';
var c_width = '';
var c_height = '';
var root_id='';
var flag1='';
var root_name='';
var target_company_id = -1;
//**************add by nz*************//
var grid_btn_vendor_arr=[];
var grid_btn_area_arr=[];
var edit_btn_id=109;
var edit_btn_ne_info_arr=[];
var is_have_base_info = true;
var is_have_manage_info = false;
var is_have_position_info = true;//可见
var treeSearch = "vendor";
var provinceId='';
var cityId='';
var regionId='';

var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findRentVosNeInfo.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	},  [{
		name : 'belong_company_id'
	}, {
		name : 'ne_no'//SN码
	}, {
		name : 'belong_hierarchy'
	},{
		name : 'device_name'
	},{
		name : 'rent_status'
	},{
		name : 'rent_days'
	},{
		name : 'start_date'
	},{
		name : 'end_date'
	},{
		name : 'ne_id'
	},{
		name : 'company_name'
	},])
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


//================treepanelcar2树开始====================

var vendor_tree_tbar=[{  
    iconCls: 'icon-expand-all',  
    tooltip: '展开',  
    handler: function(){ 
    	treepanelcar2.expandAll();
    	},  
    scope: this,
  }, '-', {  
    iconCls: 'icon-collapse-all',  
    tooltip: '收缩',  
    handler: function(){ 
    	treepanelcar2.collapseAll(); 
    	},  
    scope: this,  
  },{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
        handler : function() {  
        	Ext.getCmp("monite_search_company").setValue("");
        	searchCompany(treepanelcar2);
        }  
    }, new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_company',
        emptyText:'快速检索组织/客户编码',
        enableKeyEvents: true,
        listeners:{
    		render: function(f){
    			this.filter = new QM.ux.TreeFilter(treepanelcar2,{
    				clearAction : 'expand',
    				ignoreFolder:false
    			});
    		},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                	if(e.getKey()==13){
                		searchCompany(treepanelcar2);
                	}
                  }
              }
    	}
    }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  searchCompany(treepanelcar2);
	              }
	        }];

	var tree_vendor_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	tree_vendor_loader.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  
	tree_vendor_loader.on("load", function(loader,node){ 
		expandPath3(node,treepanelcar2,'vendor_tree_sheet',2);
	});
	var vendor_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
//	    expanded :true,
	    text : "北京康加科技有限公司"
	});


//组织树
var treepanelcar2 = new Ext.tree.TreePanel({  
	    root : vendor_root,  
	  
	    loader : tree_vendor_loader,  

		height : c_height,
	    collapsible: false,  
	    border : true,//表框  
	    autoScroll: true,//自动滚动条  
	    animate : true,//动画效果  
	    rootVisible: false, //根节点是否可见  
	    tbar:vendor_tree_tbar
}); 
treepanelcar2.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
	
});	
treepanelcar2.addListener('click',function(node, e){
		car_company_name = node.text;
		car_company_id = node.id;
	   nextPageType = 'treesearch';
	   treeSearch = "vendor";
	   reloadDataByNode(node);
//	   resetForm();
});
function reloadDataByNode(node){
	var s1_company = Ext.getCmp("s1_company_id").getValue();
	var activeTabId = Ext.getCmp("vendor_tree_sheet").getActiveTab().id;
	var nodeId = '';
	var nodeType = '';
	var isNodeChecked=false;
	if(node){
		isNodeChecked = true;
		nodeId = node.id;
		nodeType=node.getDepth ();
	}
	var ne_no = Ext.getCmp("ne_no_s").getValue();
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	choiceStore_car.baseParams={
//		'company_name':company_name,
		'lv1_company':s1_company,
		'ne_no':ne_no,
		'nextPageType':nextPageType,
		'isQueryChildren':_isQueryChildren,
		'treeSearch':treeSearch,
		start:0,
		limit:page_size
	};
	if(activeTabId=='tab_area'){
		if(isNodeChecked){
			var province_id='';
			var city_id='';
			var region_id='';
			if(nodeType==1){//省
				province_id=nodeId;
			}else if(nodeType==2){
				city_id=nodeId;
				var proNode = node.parentNode;
				province_id=proNode.id;
			}else if(nodeType==3){
				region_id=nodeId;
				var cityNode = node.parentNode;
				city_id=cityNode.id;
				var proNode = cityNode.parentNode;
				province_id=proNode.id;
			}
			provinceId=province_id;
			cityId=city_id;
			regionId=region_id;
			choiceStore_car.baseParams.province_id=province_id;
			choiceStore_car.baseParams.city_id=city_id;
			choiceStore_car.baseParams.region_id=region_id;
		}
	}else if(activeTabId=='tab_vendor'){
		if(isNodeChecked){
			choiceStore_car.baseParams.company_id=nodeId;
		}
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
}

///==============treepanelcar2树结束================


var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
	selectModelForChoice_car,
		 {
 			header : "设备id",
 			width : 80,
 			dataIndex : 'ne_id',
 			hidden : true
 		},{
 			header : "hierarchy",
 			width : 80,
 			dataIndex : 'hierarchy',
 			hidden : true
 		},{
 			header : "所属组织ID",
 			width : 30,
 			hidden : true,
 			dataIndex : 'belong_company_id'
 		},{
 			header : "设备归属方",
 			width : 160,
 			dataIndex : 'company_name'
 		},{
 			header : "SN码",
 			width : 110,
 			dataIndex : 'ne_no'
 		},{
 			header : "别名",
 			width :160,
 			dataIndex : 'device_name'
 		},{
 			header : "租赁状态",
 			width : 70,
 			dataIndex : 'rent_status',
 			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
          			var rent_status = cellmeta.json.rent_status;
          			if(rent_status == 1){
          				return '待租赁';
          			}else if(rent_status == 2){
          				return '已租赁';
          			};
          			return value;
          		}
 		}, {
 			header : "租期(天)",
 			width : 100,
 			dataIndex : 'rent_days'
 		}, {
 			header : "开始时间",
 			width : 70,
 			dataIndex : 'start_date'
 		}, {
 			header : "结束时间",
 			width :130,
 			dataIndex : 'end_date'
 		}]);

var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	bodyStyle:'background:#ffc;', 
	sm : selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
//        columns: 19,   
//        floatable:true,  
        border:false,
        defaults: {  
            scale: 'small'

        }, items:[
         
 				new Ext.form.Label({
 					id:'isQueryChildrenLabel',
      				text : '包含下级:'
      			}),	
      			isQueryChildrenCheckBox,
      			new Ext.form.TextField({
 					id:"s1_company_id",
 					width:120,
 					emptyText:"一级组织"
 				}),
      			new Ext.form.TextField({
      				id : "ne_no_s",
      				width : 120,
      				emptyText : '别名/SN码'
      			}), 
      			new Ext.form.TextField({
      				id : "gps1_s",
      				width : 120,
      				emptyText : 'gps1',
      				hidden : true
      			}), 
      			new Ext.form.TextField({
      				id : "gps2_s",
      				width : 120,
      				emptyText : 'gps2',
      				hidden : true
      			}), 
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : [['1','待租赁'],['2','已租赁']]
					}),
					editable : false,
					labelWidth : 80,
					id : 'rent_status_s',
					fieldLabel : '租赁状态:',
					width : 70,
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value:1,//默认值
					emptyText : "租赁状态"
				}),
				{
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							nextPageType = 'search';
      							reloadDataBySearch();
      					   }
      			},{
      				text : '重置',
      				iconCls :'silk-add',
      				handler : function() {
      							resetForm();
      					   }
      			},{
					text : '申请取消租赁',
					iconCls :'silk-add',
					handler : function() {
					Ext.Msg.alert('提醒', '请联系康加商务');
				}
      			},{
					text : '导出',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button',
					handler : function(item) {
						var count=choiceTable_car.getStore().getCount();
						if(count<1){
							Ext.Msg.alert('提示', '无数据');
							return;
						}
						var param = choiceStore_car.baseParams;
						var url =  webPath + 'mgr/device_findRentNeInfDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				}
                  ]
		}],
	        bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});

function reloadDataBySearch(){
	var s1_company = Ext.getCmp("s1_company_id").getValue();
	var rent_status = Ext.getCmp("rent_status_s").getValue();
	var ne_no = Ext.getCmp("ne_no_s").getValue();
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	choiceStore_car.baseParams={
//		'company_name':company_name,
		'lv1_company':s1_company,
		'company_id' :  car_company_id,
		'ne_no':ne_no,
		'rent_status':rent_status,
		'nextPageType':nextPageType,
		'isQueryChildren':_isQueryChildren,
		start:0,
		limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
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
			items : [ vendor_tree_sheet
//			          {
//				region : 'west',
//				width : 300,
//				collapsible : true,
//				layout : 'fit',
//				items : [  ]//treepanelcar2
//			}
			, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
		car_company_name=treepanelcar2.getRootNode().text;
		car_company_id=treepanelcar2.getRootNode().id;
		Ext.Ajax.request({
	    	url :webPath+'mgr/orgUser_loadCompanyInfo.action',
	    	success:function(request,options){
	    		var json = Ext.util.JSON.decode(request.responseText);
	    		root_id =json.orgId;
	    		root_name = json.orgName;
	    	}
	    });
		
});
var tree_tab_change_flag = 1;
//组织tree sheet页
var tab_vendor = new Ext.Panel({
	title : '组织列表',
	layout : 'fit',
	items : [treepanelcar2],
	id : 'tab_vendor'
});
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	 margins:'3 3 3 0',
	region : 'west',
	collapsible : true,
	activeTab : 0,
	split:true,
	autoDestroy: false,
	items :  [tab_vendor],
	listeners : {
		'tabchange' : function(tabPanel, newCard, oldCard) {
			if(newCard){
				var label = Ext.getCmp("isQueryChildrenLabel");
				var lv = Ext.getCmp("s1_company_id");
				lv.show();
				if(newCard.id=='tab_vendor'){
					if(label){
						label.setText("包含下级：");
					}
					lv.hide();
					tree_tab_change_flag = 2;
					treeSearch='vendor';
				}
			}
			
		}
		
	}
	
});
function showOrHideBtn(tab,arr,showAction){
	if(tab){
		var length=arr.length;
		if(length<1){
			return;
		}
		for(var i=0;i<length;i++){
			if(showAction){
				Ext.getCmp(arr[i]).show();
			}else{
				Ext.getCmp(arr[i]).hide();
			}
		}
	}
	
};







function reloadData(){
	
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'company_id' :  car_company_id,
			'ne_id' :  car_ne_id,
//			'company_name' : Ext.getCmp("company_name_s").getValue(),
			//'min_ne_no' : Ext.getCmp("min_ne_no_car_s").getValue(),
			//'max_ne_no' : Ext.getCmp("max_ne_no_car_s").getValue(),
			'ne_no' : Ext.getCmp("ne_no_s").getValue(),
			//'owner_company' : Ext.getCmp("owner_company_car_s").getValue(),
			//'owner' : Ext.getCmp("owner_car_s").getValue(),
			//'create_user' : Ext.getCmp("create_user_car_s").getValue(),
			//'mount_user' : Ext.getCmp("mount_user_car_s").getValue(),
			//'starttime' : Ext.getCmp("car_starttime_s").getValue(),
			//'endtime' : Ext.getCmp("end_endtime_s").getValue(),
			'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s'),
			'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:i:s'),
			'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
			start:0,
			limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
}

function resetForm(){
//			 Ext.getCmp("company_name_s").setValue();
			 Ext.getCmp("s1_company_id").setValue();
			 Ext.getCmp("ne_no_s").setValue();
			 Ext.getCmp("rent_status_s").setValue();
//			 Ext.getCmp("isQueryChildren").setValue(true);不参与重置
}

