var winwidth = 350; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  car_nextPageType ='';
var c_width = '';
var c_height = '';
var reverseNeNOs = "'aaa000aaa00'";
var target_company_id = -1;
var flag1='';

var searchValue_org='';
//填充数据？
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findLogCirculationInfo.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'ne_no'
	}, {
		name : 'device_name'
	}, {
		name : 'company_name'
	}, {
		name : 'oper_type'
	}, {
		name : 'o_company_name'
	}, {
		name : 'remark'
	}, {
		name : 'create_user'
	}, {
		name : 'create_date'
	}])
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
        	Ext.getCmp("monite_search_company").setValue('');
        	searchCompany(treepanelcar2);
        }  
    }, new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_company',
        emptyText:'快速检索组织',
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
    }),'-', { 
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
		expandPath3(node,treepanelcar2,'west_panel',1);
	
	});
	var vendor_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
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
		reloadDataBySearch();
//	   resetForm();
});	
//vendor_root.expandAll();
///==============treepanelcar2树结束================


var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
//数据填充
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		/*selectModelForChoice_car,*/ 
		{
			header : "组织名称",
			width : 180,
			dataIndex : 'company_name',
		}, {
			header : "sn码",
			width : 180,
			dataIndex : 'ne_no'
		},  {
			header : "设备别名",
			width : 180,
			dataIndex : 'device_name'
		},{
			header : "操作类型",
			width : 60,
			renderer :oper_type_renderer,
			dataIndex : 'oper_type'
		}, {
			header : "新组织",
			width : 180,
			dataIndex : 'company_name'
		}, {
			header : "旧组织",
			width : 180,
			dataIndex : 'o_company_name',
		},{
			header : "备注",
			width : 100,
			dataIndex : 'remark'
		},{
			header : "创建人",
			width : 100,
			dataIndex : 'create_user'
		},{
			header : "日志时间",
			width : 160,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
			dataIndex : 'create_date',
		}]);

var selectModelForReverse_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});

var isQueryChildrenCheckBox = isQueryChildrenCheckBox();


var tbar_btn =  new Ext.Toolbar({  
    /*items: [{
				// start pyt 2015-12-31
				text : '导出',
				type : 'button',
				iconCls :'exporticon',
				id : 'export_button',
				handler : function(item) {
					//exportxecel
					
					 window.location.href =  webPath + 'mgr/device_exportxecelCar.action?'
					    + 'isQueryChildren=1'
					    + '&nextPageType=' + encodeURIComponent(car_nextPageType)
						+ '&company_id=' +  encodeURIComponent(car_company_id)
						+ '&ne_id=' +  encodeURIComponent(car_ne_id)
						+ '&company_name=' + encodeURIComponent(Ext.getCmp("company_name_s").getValue())
						//+ '&min_ne_no=' + encodeURIComponent(Ext.getCmp("min_ne_no_car_s").getValue())
						//+ '&max_ne_no=' + encodeURIComponent(Ext.getCmp("max_ne_no_car_s").getValue())
						+ '&ne_no=' + encodeURIComponent(Ext.getCmp("ne_no_s").getValue());
						//+ '&owner_company=' + encodeURIComponent(Ext.getCmp("owner_company_car_s").getValue())
						//+ '&owner=' + encodeURIComponent(Ext.getCmp("owner_car_s").getValue())
						//+ '&create_user=' + encodeURIComponent(Ext.getCmp("create_user_car_s").getValue())
						//+ '&mount_user=' + encodeURIComponent(Ext.getCmp("mount_user_car_s").getValue())
					 	//+ '&starttime=' + encodeURIComponent(Ext.util.Format.date(Ext.getCmp("car_starttime_s").getValue(),"Y-m-d H:i:s"))
						//+ '&endtime=' + encodeURIComponent(Ext.util.Format.date(Ext.getCmp("end_endtime_s").getValue(),"Y-m-d H:i:s"));
				}
			// end pyt 2015-12-31
			}, '-']*/  
});  

var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,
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
        defaults: {  
            scale: 'small'  
        }, items:[
        	new Ext.form.Label({
				id:'isQueryChildrenLabel',
				text : '包含下级:'
			}),	
			isQueryChildrenCheckBox,
//      			new Ext.form.Label({
//       				text : 'sn码 ',
//       			}),
       			new Ext.form.TextField({
       				id : "ne_no_s",
       				width : 80,
       				emptyText : 'SN/别名'
       			}), 
//      	        new Ext.form.Label({
//      				text : '设备别名',
//      			}),
//      			new Ext.form.TextField({
//      				id : "device_name_s",
//      				width : 80,
//      				emptyText : '设备别名'
//      			}), 
       		
				new Ext.form.DateField({
					id : "s_starttime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '开始时间',
					value: currentTime,
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
				
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						var chashu = (npse1 - nps1) / 86400000;
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = nps.setDate(nps.getDate() + 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("e_endtime").setValue(nps3);
						}
						
					}
				}
				}),
				new Ext.form.DateField({
					id : "e_endtime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '结束时间',
				/*	value: new Date(),*/
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						var chashu = (npse1 - nps1) / 86400000;
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = npse.setDate(npse.getDate() - 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("s_starttime").setValue(nps3);
						}
						
					}
				}
				}),{
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							car_nextPageType = 'search';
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
						var url =  webPath + 'mgr/device_findLogCirculationInfoDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
						/*var company_name = Ext.getCmp("company_name_s").getValue();
						var ne_no = Ext.getCmp("ne_no_s").getValue();
						var device_name = Ext.getCmp("device_name_s").getValue();
						var starttime = Ext.getCmp("s_starttime").getValue();
						var endtime = Ext.getCmp("e_endtime").getValue();
						start_value = '' ;
					    date_value = '';
						if(starttime != null && starttime != ''){
							var datetwo = new Date(starttime);  
							start_value=datetwo.getFullYear() + '-' + (datetwo.getMonth() + 1) + '-' + datetwo.getDate() + ' ' + datetwo.getHours() + ':' + datetwo.getMinutes() + ':' + datetwo.getSeconds(); 
						}
						if(endtime != null && endtime != ''){
							var date = new Date(endtime);  
						    date_value=date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + date.getMinutes() + ':' + date.getSeconds();  
						}
						 window.location.href =  webPath + 'mgr/device_findLogCirculationInfoDC.action?'
						 + '&company_name=' + company_name
						 + '&ne_no=' + ne_no
						 + '&device_name=' +  device_name
						 + '&starttime=' + start_value
						 + '&endtime=' +  date_value
						 + '&nextPageType=' +  car_nextPageType
						 + '&company_id=' +  car_company_id;*/
					}
				}, 
                  ]
		}],
	        listeners: {  
	            'render': function () {  
	            	tbar_btn.render(this.tbar);   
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


function reloadDataBySearch(){
	var ne_no = Ext.getCmp("ne_no_s").getValue();
	var starttime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
	var endtime =  Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	choiceStore_car.baseParams={
		'company_id':car_company_id,
		'ne_no':ne_no,
		'starttime':starttime,
		'isQueryChildren':_isQueryChildren,
		'endtime':endtime,
		'nextPageType':car_nextPageType,
		start:0,
		limit:page_size
	};
	limitQuery('searchbtn',choiceStore_car);
//	choiceStore_car.load({});
}



//方法没被调用，废弃
/*function refresh(){
	treepanelcar2.getRootNode().reload();
	reloadData();
	resetForm();
}*/
/*方法没被调用，废弃
function refreshCar(){
	treepanelcar2.getRootNode().reload();
	reloadData();
	resetForm();
}*/

Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'loggingcirculation_div',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 
			          {
				region : 'west',
				width : 300,
				id:'west_panel',
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ vendor_tree_sheet ]//treepanelcar2
			}
			, {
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

//组织tree sheet页
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织列表',
		layout : 'fit',
		items : [treepanelcar2],
		id : 'tab_vendor'
	}/*,{
		title : '区域列表',
		layout : 'fit',
		items : [area_vendor_tree],
		id : 'tab_area'
	}*/]

	
});



function reloadData(){
	
	choiceStore_car.baseParams={
			'nextPageType' : car_nextPageType,
			'company_id' :  car_company_id,
			'ne_id' :  car_ne_id,
			'company_name' : Ext.getCmp("company_name_s").getValue(),
			//'min_ne_no' : Ext.getCmp("min_ne_no_car_s").getValue(),
			//'max_ne_no' : Ext.getCmp("max_ne_no_car_s").getValue(),
			'ne_no' : Ext.getCmp("ne_no_s").getValue(),
			//'owner_company' : Ext.getCmp("owner_company_car_s").getValue(),
			//'owner' : Ext.getCmp("owner_car_s").getValue(),
			//'create_user' : Ext.getCmp("create_user_car_s").getValue(),
			//'mount_user' : Ext.getCmp("mount_user_car_s").getValue(),
			//'starttime' : Ext.getCmp("car_starttime_s").getValue(),
			//'endtime' : Ext.getCmp("end_endtime_s").getValue(),
			'isQueryChildren':0,//Ext.getCmp("isQueryChildren").getValue()?1:0,
			start:0,
			limit:page_size
	};
//	choiceStore_car.load({});
	limitQuery('searchbtn',choiceStore_car);
}





function resetForm(){
	

	
	 Ext.getCmp("ne_no_s").setValue();
	 Ext.getCmp("s_starttime").setValue();
	 Ext.getCmp("e_endtime").setValue();
			// Ext.getCmp("min_ne_no_car_s").setValue();
			// Ext.getCmp("max_ne_no_car_s").setValue();
			
			 //Ext.getCmp("owner_company_car_s").setValue();
			 //Ext.getCmp("owner_car_s").setValue();
			// Ext.getCmp("create_user_car_s").setValue();
			 //Ext.getCmp("mount_user_car_s").setValue();
			// Ext.getCmp("car_starttime_s").setValue();
			// Ext.getCmp("end_endtime_s").setValue();
}




