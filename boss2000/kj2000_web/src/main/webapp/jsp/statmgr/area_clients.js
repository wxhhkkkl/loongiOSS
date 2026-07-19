var winwidth = 600; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var searchValue_org='';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  nextPageType ='';
var c_width = '';
var c_height = '';
var root_id='';
var root_name='';
var reverseNeNOs = "'aaa000aaa00'";
var target_company_id = -1;
var province_id='';
var city_id='';
var region_id='';
//**************add by nz*************//
var area_id='';
var area_name='';
var area_type ='';
var grid_btn_vendor_arr=[];
var grid_btn_area_arr=[];
var edit_btn_id=109;
var edit_btn_ne_info_arr=[];
var is_have_base_info = true;
var is_have_manage_info = false;
var is_have_position_info = true;//可见

var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/statMrg_findAreaClientSum.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [
		{
			name : 'province'
		},
		{
			name : 'city'
		},
		{
			name : 'region'
		},
		{
			name : 'company_name'
		},{
			name : 'device_cnt'
		},{
			name : 'inspect_count'
		},{
			name : 'wxpay_count'
		},{
			name : 'pay_sum'
		},{
			name : 'translate'
		},{
			name : 'singlePrice'
		},{
			name : 'output'
		}
	])
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
{
		header : "省",
		width : 100,
		dataIndex : 'province'
	},
	{
		header : "市",
		width : 100,
		dataIndex : 'city'
	},{
		header : "区",
		width : 100,
		dataIndex : 'region',
	}, {
		header : "组织",
		width : 180,
		dataIndex : 'company_name',
		renderer:pays_type_renderer
	}, {
		header : "投放设备台数",
		width : 100,
		dataIndex : 'device_cnt'
	}
	]);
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




//================tree_area树开始====================

var area_vendor_tree_tbar=[{  
    iconCls: 'icon-expand-all',  
    tooltip: '展开',  
    handler: function(){ 
    	area_vendor_tree.expandAll();
    	},  
    scope: this,
  }, '-', {  
    iconCls: 'icon-collapse-all',  
    tooltip: '收缩',  
    handler: function(){ 
    	area_vendor_tree.collapseAll(); 
    	},  
    scope: this,  
  },{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
        handler : function() {  
        	area_vendor_tree.getRootNode().reload();
        	Ext.getCmp("monite_search_area").setValue('');
           // window.location.reload();  
        }  
    }, new Ext.form.TextField({
        width: 80, 
        id : 'monite_search_area',
        emptyText:'快速检索',
        enableKeyEvents: true,
	    listeners:{
			render: function(f){
                this.filter = new QM.ux.TreeFilter(area_vendor_tree,{
					clearAction : 'expand',
					ignoreFolder:false
				});//初始化TreeFilter 
			},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                  t.filter.filter(t.getValue().trim());
                },
                buffer: 350
            }
		}
    }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  var searchValue =Ext.getCmp("monite_search_area").getValue().trim();
		        	  Ext.getCmp("monite_search_area").filter.filter(searchValue);
	              }
	        }];

var area_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "全国" ,
	    	expanded :true
	});  

	var tree_area_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'plat/area_loadAreasTree.action'//,
//	    loaded: true,
	});  
	tree_area_loader.on("beforeload", function(loader, node) {  
		tree_area_loader.baseParams.area_id = node.id;  
	});  
//区域组织树
var area_vendor_tree = new Ext.tree.TreePanel({  
		    root : area_root,  
		    id:'area_vendor_tree',
		    loader : tree_area_loader,  
			height : c_height,
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: true, //根节点是否可见  
		    tbar:area_vendor_tree_tbar
	});  
area_vendor_tree.addListener('click',function(node, e){
		nextPageType = 'treesearch';
		
	   reloadDataByNode(node);
//	   resetForm();//重置右侧查询条件
	   
});	
function reloadDataBySearch(){
	var company_name = Ext.getCmp("company_name_s").getValue();
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'company_name':company_name,
			'province_id':province_id,
			'city_id':city_id,
			'region_id':region_id,
			start:0,
			limit:page_size
	};

	choiceStore_car.load({});
}

function reloadDataByNode(node){
	
	var nodeId = '';
	var nodeType = '';
	var isNodeChecked=false;
	if(node){
		isNodeChecked = true;
		nodeId = node.id;
		nodeType=node.getDepth ();
	}
	var company_name = Ext.getCmp("company_name_s").getValue();
	choiceStore_car.baseParams={
			'nextPageType' : nextPageType,
			'company_name':company_name,
			start:0,
			limit:page_size
	};
	
		if(isNodeChecked){
			province_id='';
			city_id='';
			region_id='';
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
			choiceStore_car.baseParams.province_id=province_id;
			choiceStore_car.baseParams.city_id=city_id;
			choiceStore_car.baseParams.region_id=region_id;
		}

	
	
	choiceStore_car.load({});
}
///==============tree_area树结束================
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
        columns: 19,   
        floatable:true,  
        border:false,
        defaults: {  
            scale: 'small'

        }, items:[
         
                  new Ext.form.Label({
      				text : '组织名称 :'
      			}),
      			new Ext.form.TextField({
      				id : "company_name_s",
      				width : 100,
      				emptyText : '组织名称'
      			}), 
      			{
      				text : '查询',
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
						var url =  webPath + 'mgr/statMrg_findAreaSumDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href = url;
					}
				}
                  ]
		}],
	        listeners: {  
	            'render': function () {  
	            	
	            }  
	        },
	        bbar :new Ext.PagingToolbar({
				id :'ptb',
				pageSize : page_size,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});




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
			items : [ 
			          {
				region : 'west',
				width : 250,
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [area_vendor_tree]
			}
			, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
//		console.log(car_company_name+"--"+car_company_id);
		Ext.Ajax.request({
	    	url :webPath+'mgr/orgUser_loadCompanyInfo.action',
	    	success:function(request,options){
	    		var json = Ext.util.JSON.decode(request.responseText);
	    		root_id =json.orgId;
	    		root_name = json.orgName;
	    	}
	    });
		
});


function initParam(){
	area_id='';
	area_name='';
	area_type='';
	
	//
	car_company_name = '';
}


function resetForm(){
			 Ext.getCmp("company_name_s").setValue();
}
