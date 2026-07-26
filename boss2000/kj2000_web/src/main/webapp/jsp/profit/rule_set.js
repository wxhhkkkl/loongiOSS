var winwidth = 450; // 增加或修改窗体宽度
var orgid_org = '';//组织id
var orgname_org = '';//组织名称
var c_width = '';
var c_height = '';
var root_org_id='';
var org_nextPageType = '';
var check_flag=0;
var collection_check = new Ext.util.MixedCollection();
var collection_uncheck = new Ext.util.MixedCollection();
var choiceStore_org = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/profit_findNeAndRule.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'first_company_name'
	},{
		name : 'company_name'
	},{
		name : 'ne_id'
	}, {
		name : 'ne_no'
	}, {
		name : 'device_name'
	}, {
		name : 'rule_id'
	}, {
		name : 'rule_type'
	},{
		name : 'rule_value'
	},{
		name : 'rule_para1'
	},{
		name : 'profit'
	},{
		name : 'price'
	},{
		name : 'income'
	}])
});

var rule_store = new Ext.data.Store({
    fields : ['rule_id', 'rule_detail'],
    proxy : new Ext.data.HttpProxy({
        method : 'POST',
        url : webPath + 'mgr/profit_findRuleByCompany.action'
    }),
    reader :new Ext.data.JsonReader(
		{root : 'data'},
		['rule_id','rule_detail'])

})
rule_store.load({});

var rule_select = new Ext.data.Store({
    fields : ['rule_id', 'rule_detail'],
    proxy : new Ext.data.HttpProxy({
        method : 'POST',
        url : webPath + 'mgr/profit_findRuleSelectByCompany.action'
    }),
    reader :new Ext.data.JsonReader(
        {root : 'data'},
        ['rule_id','rule_detail'])

})
rule_select.load({});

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

   function checkChange(node, checked){
	   if(!node){
		   return;
	   }
	   var parentNode = node.parentNode;
       if(parentNode !== null) {
            parentCheck(parentNode,checked);  
       }
       node.expand();
	   node.attributes.checked = checked;    
	   node.eachChild(function(child){    
	        child.ui.toggleCheck(checked);   
	        child.attributes.checked = checked;    
	        child.fireEvent('checkchange', child, checked);
	   });    
   }
	   function childCheck(node,checked) 
      { 
                var a = node.attributes; 
               if(!a.leaf) 
              { 
                   var cs = node.childNodes; 
                   var csui; 
                  for(var i = 0; i < cs.length; i++) 
                  { 
                        csui = cs[i].getUI(); 
                        csui.checkbox.checked=checked; 
                        this.childCheck(cs[i],checked); 
                } 
             } 
       };

//private 
 function parentCheck(node ,checked) 
{ 
        var checkbox = node.getUI().checkbox; 
        if(typeof checkbox == 'undefined')return ; 
        var state=this.childHasChecked(node,checked); 
 
       //if(!(checked ^ checkbox.checked))return;  
        //if(!checked && childhaschecked) return; 
        if (state==0)//全否 
        { 
                checkbox.checked=false; 
                checkbox.indeterminate=false; 
        } 
      else   if (state==1) //半选中 
       { 
                checkbox.checked=true; 
                checkbox.indeterminate=true; 
        } 
      else 
        { 
                checkbox.checked=true; 
                checkbox.indeterminate=false; 
        } 
       // checkbox.checked = checked;  
        node.attributes.checked = checkbox.checked; 
        node.getOwnerTree().fireEvent('check', node, checked); 
 
        var parentNode = node.parentNode; 
        if( parentNode !== null) 
       { 
                this.parentCheck(parentNode,checked); 
        } 
   };

  // 检查是否存在被勾选的 并且状态不为灰化的 
function childHasChecked(node,checked) { 
        var childNodes = node.childNodes; 
         var retValue=0; 
         if(childNodes || childNodes.length>0){ 
                for(var i=0;i<childNodes.length;i++){ 
                   var checkbox=childNodes[i].getUI().checkbox; 
           // 本身是全选中状态  即 checked=true,  indeterminate=false  , 并且此次进来取消选中状态(参数checked=false) 则只需要找出子节点是否存在被选中如果存在某个子节点为半选中状态，则为半选中，否则不选中 
                   if(!checked)  
                  { 
                            if (checkbox.checked )  //存在选中 则直接退出 
                            { 
                                     return 1;//半选中状态 
                            } 
                 } 
                 else 
               { 
                           retValue=2; 
                            if (!checkbox.checked || (checkbox.checked && checkbox.indeterminate)) 
                            { 
                                      return 1; 
                            } 
                } 
    
          } 
 } 
 return retValue; 
};


	//================树开始====================
		var root_org = new Ext.tree.AsyncTreeNode({  
		    id : "root",  
		    text : "北京康加科技"  
		});  

		var loader_org = new Ext.tree.TreeLoader({  
		    url : webPath +  'mgr/orgUser_loadRuleOrgTree.action'
		});  
		loader_org.on("beforeload", function(loader, node) {  
		    loader.baseParams.companyId = node.id;  
		});  
		loader_org.on("load", function(loader, node) {  
			treepanel_org.expandAll();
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
                        Ext.getCmp("monite_search_company").setValue('');
                        searchCompany(treepanel_org);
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
		                      }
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

		if(!node.leaf){
				treepanel_org.expandAll();
				return;
			}
       	// 	check_flag=0;
		// console.log(check_flag);

		 	orgname_org = node.text;
			orgid_org = node.id;
			org_nextPageType = 'treesearch';
		    reloadData();

		    resetForm();
	});	
	///==============树结束================


	var selectModelForChoice_org = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false,
        onHdMouseDown: function(e, t)
        {
            Ext.grid.CheckboxSelectionModel.prototype.onHdMouseDown.call(this, e, t);
			if(check_flag==0){
				check_flag=1;
			}else{
                check_flag=0;
			}
			console.log(check_flag);
        }

	});
	var checkModelForChoice_org = new Ext.grid.ColumnModel([ selectModelForChoice_org,
			{
				header :"一级组织",
				width :160,
				dataIndex : 'first_company_name'
			},{
				header : "所属组织",
				width : 160,
				dataIndex : 'company_name'
			},{
				header : "设备id",
				width : 80,
				hidden : true,
				dataIndex : 'ne_id'
			}, {
				header : "设备sn",
				width : 140,
				dataIndex : 'ne_no'
			}, {
				header : "别名",
				width : 150,
				dataIndex : 'device_name'
			}, {
				header : "分润规则id",
				width : 160,
				dataIndex : 'rule_id',
				hidden: true
			}, {
				header :"分润规则类型",
				width :100,
				dataIndex:'rule_type',
				hidden:true
			},{
				header :"分润参数1",
				width:100,
				dataIndex:'rule_value',
				hidden:true
			},{
				header:"分润参数2",
				widthL:100,
				dataIndex:'rule_para1',
				hidden:true
			},{
				header:"分润",
				width:280,
				dataIndex:'profit'
			},{
				header : "单价",
				width : 80,
				dataIndex : 'price'
			}, {
				header : "应收",
				width : 100,
				dataIndex : 'income',
            	// renderer:
                // function(value, cellmeta, record, rowIndex, columnIndex, store){
                //     console.log(value);
                //     return value;
                // },
			},{
				header : "规则配置详情",
				width : 100,
				dataIndex: "detail",
				renderer:function(value, cellmeta, record, rowIndex, columnIndex, store){
					return "<a href='javascript:void(0)' color='blue' onclick='showDetail("+record.get('ne_id')+")'>规则配置详情</a>&nbsp;";
				}
			}]);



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
                    new Ext.form.TextField({
                        id : "company_s",
                        width : 160,
                        emptyText : '所属组织'
                    }),

                    new Ext.form.TextField({
					 id : "name_s",
					 width : 160,
					 emptyText : 'SN/别名'
				}), 
				
				new Ext.form.ComboBox({
					triggerAction : "all",
					store : rule_select,
					editable : false,
					labelWidth : 100,
					id : 'rule_s',
					fieldLabel : '分润',
					width : 250,
					displayField : "rule_detail",
					valueField : "rule_id",
					mode : "local",
					emptyText : "分润规则"
				}),
				{
					text : '查询',
					iconCls :'silk-add',
					handler : function() {
						org_nextPageType = 'search';
						reloadData();
					}
				},{
					text : '重置',
					iconCls :'silk-add',
					handler : function() {
						resetForm();
					}
				},{
					text : '配置',
					iconCls :'silk-add',
					handler : function() {
						set_form.form.reset();
                        var ne_ids='';
                        var ne_nos='';
                        console.log(check_flag);
						if(check_flag==0){
                            var length =collection_check.length;
                            if (length >0) {
								var count=0;
                                for (var i=0;i<length;i++){
                                    var data = collection_check.items[i];
                                    // var data = record.data;
                                    if(i==0){
                                        ne_ids+=""+data.ne_id;
                                        ne_nos+=""+data.ne_no;
                                        count++;
                                    }else{
                                        ne_ids+=","+data.ne_id;
                                        ne_nos+=","+data.ne_no;
                                        count++;
                                    }
                                }
                                console.log(count);
                                Ext.getCmp("ne_select_id").setValue(ne_ids);
                                Ext.getCmp("ne_select").setValue(ne_nos);
                                set_rule.show();
                            } else {
                                Ext.Msg.alert('警告', '请选择至少1条数据！');
                            }

                        }else{
                            var name=Ext.getCmp("name_s").getValue().trim();
                            var rule_id=Ext.getCmp("rule_s").getValue();
							Ext.Ajax.request({
								url:webPath+'mgr/profit_findAllCheckData.action',
								params:{'company_id':orgid_org,'name':name,'rule_id':rule_id},
								success:function(request,action){
									var data = Ext.util.JSON.decode(request.responseText).data;
									var array=[];
									console.log(data);
									console.log(collection_uncheck);
									for(var i=0;i<collection_uncheck.length;i++){
										var seleid = collection_uncheck.keys[i];
										console.log(seleid);
										for (var j=0;j<data.length;j++){
											if(data[j].ne_id==seleid){
												console.log(data[j]);
												array.push(j)
											}
										}
									}
									for (var i=0;i<array.length;i++){
										data.splice(i,1);
									}
									for(var i=0;i<data.length;i++){
										if(i==0){
                                            ne_ids+=""+data[i].ne_id;
                                            ne_nos+=""+data[i].ne_no;
										}else{
                                            ne_ids+=","+data[i].ne_id;
                                            ne_nos+=","+data[i].ne_no;
										}

									}
									console.log(data.length);

                                    Ext.getCmp("ne_select_id").setValue(ne_ids);
                                    Ext.getCmp("ne_select").setValue(ne_nos);
                                    set_rule.show();
								}

							})
						}

					}
				},{
					text : '导出',
					iconCls :'silk-add',
					handler : function() {
                        if(orgid_org!=null&&orgid_org!='') {
                            var param = choiceStore_org.baseParams;


                            var url = webPath + 'mgr/profit_findNeAndRuleDC.action?';
                            for (name in param) {
                                url = url + '&' + name + "=" + encodeURIComponent(param[name]);
                            }

                            window.location.href = url;
                        }else{
                        	Ext.Msg.alert("信息","请选择组织后加载数据");
						}
					}
				}],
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
		choiceStore_org.baseParams={
				'nextPageType' : org_nextPageType,
				'companyId' : orgid_org,
				'company_name' : Ext.getCmp("company_s").getValue().trim(),
				'ne_no' : Ext.getCmp("name_s").getValue().trim(),
				'rule_id' : Ext.getCmp("rule_s").getValue(),
				start:0,
				limit:page_size
		};
		choiceStore_org.load({});
        collection_check.clear();
        collection_uncheck.clear();
	}


function resetForm(){
		Ext.getCmp("company_s").setValue();
		 Ext.getCmp("name_s").setValue();
		 Ext.getCmp("rule_s").setValue();
}
choiceTable_org.getSelectionModel().on('rowselect',function(sm,rowIdx,r){

    var record=choiceTable_org.getStore().getAt(rowIdx);
	if(check_flag==1){
        collection_uncheck.remove(record.get('ne_id'),record.data);
	}else{
        collection_check.add(record.get('ne_id'),record.data);
	}

});
choiceTable_org.getSelectionModel().on('rowdeselect',function(sm,rowIdx,r){
    var record=choiceTable_org.getStore().getAt(rowIdx);
	if(check_flag==1){
        collection_uncheck.add(record.get('ne_id'),record.data);
	}else{
        collection_check.remove(collection_check.get(record.get('ne_id')))
	}

});
choiceStore_org.on('load',function(store,options){
    var total=store.getCount();
    var array=new Array();
	if(check_flag==0){
		for(var i=0;i<total;i++){
			var rec=store.getAt(i);
			if(collection_check.containsKey(rec.get('ne_id'))){
				array.push(i);
			}
		}
	}else{
        for(var i=0;i<total;i++){
            var rec=store.getAt(i);
            if(!collection_uncheck.containsKey(rec.get('ne_id'))){
                array.push(i);
            }
        }
	}
    selectModelForChoice_org.selectRows(array);
});
// var selectedNewsTag =function(){
//
//     if(collection_check.getCount() == 0){
//         // showMsg('', '<fmt:message key="track.keyword.noSelected"/>');
//         return;
//     }
//     <!-- 解决分页保持选中功能，从collect里面拿数据，不要从sm里面拿 -->
//
//     var tags='';
//     for(var i=0;i < collection_check.getCount();i++){
//         if(i>0){
//             tags = tags + ','+collection_check.get(i).tag;
//         }else{
//
//             tags = collection_check.get(i).tag;
//         }
//     }
//  if(choiceTable_org.selModel.getSelections().length == 0){
//         showMsg('', '<fmt:message key="track.keyword.noSelected"/>');
//         return;
//     }
//
//     var dataLength = choiceTable_org.selModel.getSelections().length;
//     var index=0;
//     var tags='';
//     for(var i=0;i < dataLength;i++){
//         if(i>0){
//             tags = tags + ','+ choiceTable_org.selModel.getSelections()[i].data.tag;
//         }else{
//             tags = choiceTable_org.selModel.getSelections()[i].data.tag;
//         }
//     }
//     Ext.getCmp(this.columnName + this.contentId).setValue(tags);
//     this.close();
// }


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
		items : [ {
			region : 'west',
			width : 300,
			collapsible : true,
			layout : 'fit',
			split:true,
			items : [ treepanel_org ]
		}, {
			region : 'center',
			xtype : 'container',
			layout : 'fit',
			height : c_height,
			items : [  choiceTable_org  ]
		} ]
	});
	Ext.Ajax.request({
		url : webPath+'mgr/orgUser_loadCompanyInfo.action',
		success : function(request,options) {
			var json = Ext.util.JSON.decode(request.responseText);	
			root_org_id=json.orgId;
		}
	});
});

var set_form = new Ext.FormPanel({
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
		width : 300
	},
	autowidth : true,
	buttonAlign : 'center',
	defaultType : 'textfield',
	items : [{
		xtype:'hidden',
        fieldLabel : '已选设备',
        id : 'ne_select_id',
        name : 'ne_ids',

	},{

	   	 fieldLabel : '已选设备',
	   	 id : 'ne_select',
	   	 name : 'ne_nos',
	   	 allowBlank : false,
	        disabled : true,
	   	 blankText : '设备不许为空',
	   	 listeners : {
	   		 blur : function(obj) {//校验
	   		 }
	   	 }
	},
	new Ext.form.ComboBox({  
		id : 'rule_select',
		width : 115,
        xtype : 'combo',
		fieldLabel : '分润规则',
		name : 'rule_id',
		emptyText : '未配置',
		mode : 'local',  
		store : rule_store,
		triggerAction:'all',
        valueField : 'rule_id',
        displayField : 'rule_detail',
        allowBlank : false

}),
	]
})

var set_rule = new Ext.Window({
	title : '配置分润规则',
	modal : true,
	closeAction : 'hide',
	autoScroll : true,
	height : 'auto',
	width : 450,
	autoShow : true,
	buttons : [ {
		text : '保存',
		id : 'or_save',
		handler : function() {
			Ext.getCmp("or_save").setDisabled(true);
			if(set_form.form.isValid()){
				var rule_id=Ext.getCmp("rule_select").getValue();
				set_form.form.submit({
                    waitTitle:'提交中',
					waitMsg:"请稍后",
					method :'POST',
					url :webPath+'mgr/profit_setRuleForNe.action',
					params:{'company_id':orgid_org,'rule_id_s':rule_id},
					success :function(request,action){
                        Ext.getCmp("or_save").setDisabled(false);
                        var msg = action.result.msg;
                        Ext.Msg.alert("提示",msg);
                        set_rule.hide();
                        reloadData();
					},
					failure:function (form,aciton) {
                        Ext.getCmp("or_save").setDisabled(false);
                    	var flag = action.result.msg;
                        Ext.Msg.alert('提示', flag);
                    }
				})
			}

		}

	}, {
		text : '取消',
		handler : function() {
            set_form.form.reset();
            set_rule.hide();
		}
	} ]
});
set_rule.add(set_form);

var rule_detail_store = new Ext.data.Store({
    proxy : new Ext.data.HttpProxy({
        method : 'POST',
        url : webPath + 'mgr/profit_findNeRuleDetail.action'
    }),
    reader : new Ext.data.JsonReader({
        root : 'data',
        totalProperty : 'totalCount'
    }, [ {
        name : 'ne_id'
    }, {
        name : 'ne_no'
    }, {
        name : 'device_name'
    },{
        name : 'company_name'
    },{
        name : 'profit'
    },{
        name : 'price'
    },{
        name : 'income'
    },{
        name : 'addrealName'
    },{
        name : 'updrealName'
    },{
        name : 'create_date'
    },{
        name : 'update_date'
    }])
});
var rule_detail_cm = new Ext.grid.ColumnModel([
	{
		header : "组织",
		width : 180,
		dataIndex : "company_name"
	},{
        header : "设备id",
        width : 80,
        hidden : true,
        dataIndex : 'ne_id'
    }, {
        header : "设备sn",
        width : 140,
        dataIndex : 'ne_no'
    }, {
        header : "设备别名",
        width : 150,
        dataIndex : 'device_name'
    },{
        header :"分润规则类型",
        width :100,
        dataIndex:'rule_type',
        hidden:true
    },{
        header:"分润",
        width:280,
        dataIndex:'profit'
    },{
        header : "单价",
        width : 80,
        dataIndex : 'price'
    }, {
        header : "应收",
        width : 100,
        dataIndex : 'income',
    }, {
        header : "创建人",
        width : 100,
        dataIndex : 'addrealName',
    }, {
        header : "创建时间",
        width : 100,
        dataIndex : 'create_date',
    }, {
        header : "更新人",
        width : 100,
        dataIndex : 'updrealName',
    }, {
        header : "更新时间",
        width : 100,
        dataIndex : 'update_date',
    }]);

var detial_rule = new Ext.grid.GridPanel(
    {
        height : 450,
        autoScroll: true,//自动滚动条
        cm : rule_detail_cm,
        viewConfig : {
            forceFit : false
        },
        store : rule_detail_store,
        tbar : [	
        	{
                text : '导出',
                iconCls :'silk-add',
                handler : function() {
                    var param = rule_detail_store.baseParams;
                    var url =  webPath + 'mgr/profit_findNeRuleDetailDC.action?';
                    for(name in param){
                        url = url+'&'+name+"="+encodeURIComponent(param[name]);
                    }
                    window.location.href = url;
                }
            }],
        bbar :new Ext.PagingToolbar( {
            id :'ptbs',
            pageSize : page_size,
            store :rule_detail_store,
            displayInfo :true,
            displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
            emptyMsg :"没有记录"
        })
    });
var detail_win = new Ext.Window({
    title : '规则配置详情',
    modal : true,
    closeAction : 'hide',
    autoScroll : true,
    height : 'auto',
    width : 600,
    autoShow : true,
});
detail_win.add(detial_rule);
function showDetail(ne_id) {
    rule_detail_store.baseParams={
		ne_id:ne_id
    };
    rule_detail_store.load({});
	detail_win.show();
}


