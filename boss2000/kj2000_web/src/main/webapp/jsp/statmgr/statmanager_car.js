var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var his_max = 30;
//============//下拉树===========================================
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
	destroy: function() { 
	            Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
	            Ext.destroy([this.node,this.tree]); 
	            delete this.node; 
	} 
}); 
Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//============//下拉树结束===========================================
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_deviceStatStopime.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'car_id'
		}, {
			name : 'car_number'
		}, {
			name : 'ne_no'
		}, {
			name : 'company_name'
		}, {
			name : 'geographical_address'
		}, {
			name : 'device_locate_time'
		}, {
			name : 'stop_time'
		}, {
			name : 'ne_model_id'
		}, {
			name : 'car_model'
		}, {
			name : 'motor_type'
		}, {
			name : 'motor_number'
		}, {
			name : 'owner'
		}, {
			name : 'owner_company'
		}, {
			name : 'owner_tel'
		}, {
			name : 'owner_address'
		}, {
			name : 'ndevice_locate_time'
		}, {
			name : 'ndevice_status'
		}, {
			name : 'nmove_status'
		}, {
			name : 'nstop_time'
		}, {
			name : 'ngeographical_address'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     		 {
    			header : "车ID",
    			width : 80,
    			dataIndex : 'car_id',
    			hidden : true
    		}, {
    			header : "编号",
    			width : 80,
    			dataIndex : 'car_number'
    		}, {
    			header : "终端编号",
    			width : 80,
    			dataIndex : 'ne_no',
    		}, {
    			header : "所属企业",
    			width : 80,
    			dataIndex : 'company_name',
    			hidden : true
    		}, {
    			header : "地理位置",
    			width : 80,
    			dataIndex : 'geographical_address',
    		}, {
    			header : "定位时间",
    			width : 80,
    			dataIndex : 'device_locate_time'
    		}, {
    			header : "停车时间(分)",
    			width : 80,
    			dataIndex : 'stop_time'
    		},{
    			header : "终端型号",
    			width : 80,
    			renderer : ne_model_id_render,
    			dataIndex : 'ne_model_id'
    		}, {
    			header : "车类型",
    			width : 80,
    			dataIndex : 'car_model'
    		}, {
    			header : "发动机编号",
    			width : 80,
    			dataIndex : 'motor_type'
    		}, {
    			header : "车架号",
    			width : 80,
    			dataIndex : 'motor_number'
    		}, {
    			header : "机主",
    			width : 80,
    			dataIndex : 'owner'
    		}, {
    			header : "机主单位",
    			width : 80,
    			dataIndex : 'owner_company'
    		},   {
    			header : "机主电话",
    			width : 80,
    			dataIndex : 'owner_tel',
    			hidden : true
    		}, {
    			header : "机主地址",
    			width : 80,
    			dataIndex : 'owner_address',
    			hidden : true
    		},{
    			header : "最新定位时间",
    			width : 80,
    			dataIndex : 'ndevice_locate_time',
    			hidden : false
    		}, {
    			header : "最新设备状态",
    			width : 80,
    			dataIndex : 'ndevice_status',
    			renderer : device_status_renderer
    		},{
    			header : "最新运动状态",
    			width : 80,
    			renderer : move_status_renderer,
    			dataIndex : 'nmove_status'
    		} , {
    			header : "最新停车时间(分)",
    			width : 80,
    			dataIndex : 'nstop_time'
    		} , {
    			header : "最新位置",
    			width : 80,
    			dataIndex : 'ngeographical_address'
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.Label({
							text : '所属企业 :'
						}),
				        {
				xtype : 'combotree',
                id : 'company_name',
                fieldLabel : '目标企业',
                hiddenName : 'target_company_id', 
				valueField :'company_id',
				//value : tml_company_id,
				//blankText : '请选择目标企业',
				emptyText : '选择企业',
				displayField :'company_name',
                selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
                allowBlank : false, 
                height : 120, 
                width :  180,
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
                		    expanded:true}), 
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
	                         width: 65,
	                         id : 'monite_search_number1',
							 allowBlank : true,
	                         emptyText:'快速检索',
							 listeners : {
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
	  		              icon :  webPath + 'img/icon/search_icon.jpg',
	  		              tooltip: '搜索',
	  		             handler: function(){
                         var searchValue =Ext.getCmp("monite_search_number1").getValue().trim();
						var treepand=Ext.getCmp('monite_search_can')
	                  	    treepand.getLoader().baseParams.tree_search= 'search';
	                  	    treepand.getLoader().baseParams.company_name= searchValue;
	                  	  	treepand.getRootNode().reload();
	                  	  	treepand.getLoader().baseParams.tree_search= '';
	                  	  	treepand.expandAll();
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
		                   // var frm = Ext.getCmp("reverse-form-teminal").getForm(); 
		                   // frm.findField('target_company_id').setValue(newNode.id); 
		                },   
		                'afterchange': function(comboxtree,newNode,oldNode){//选择树结点设值之后，并当新值和旧值不相等时的事件 
		                }
		                /*,'expand':function(){
							Ext.getCmp('monite_search_number1').focus(true, true);
						}  *///监听下拉框展开事件
                  }     				
		        }, 
						new Ext.form.Label({
							text : '时间范围:'
						}),
						new Ext.form.DateField({
							id : "s_starttime_car",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: currentTime,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime_car").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("e_endtime_car").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								if((npse1 - nps1) == 0) {
									Ext.Msg.alert("提示", "时间段不能设置成同一时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("e_endtime_car").setValue(nps3);
								}
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("e_endtime_car").setValue(nps3);
								}
								if(chashu > his_max) {
									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据")
									var nps4 = nps.setDate(nps.getDate() + his_max);
									var nps5 = new Date(nps4).format("Y-m-d");
									Ext.getCmp("e_endtime_car").setValue(nps5);
								}
							}
						}
						}),
						new Ext.form.DateField({
							id : "e_endtime_car",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间',
							value: new Date(),
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime_car").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("e_endtime_car").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								if((npse1 - nps1) == 0) {
									Ext.Msg.alert("提示", "时间段不能设置成同一时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("s_starttime_car").setValue(nps3);
								}
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("s_starttime_car").setValue(nps3);
								}
								if(chashu > his_max) {
									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据")
									var nps4 = npse.setDate(npse.getDate() - his_max);
									var nps5 = new Date(nps4).format("Y-m-d");
									Ext.getCmp("s_starttime_car").setValue(nps5);
								}
							}
						}
						}),
						new Ext.form.Label({
							text : '停车时间:'
						}),
						new Ext.form.ComboBox({
							id : 'track_time_combox_s',
							width : 80,
							xtype : 'combo',
							name : 'track_time',
							anchor : '100%',
							emptyText : '请选择时间',
							mode : 'local',
							value : '1440',
							store : new Ext.data.SimpleStore({
								fields : [ 'value', 'text' ],
								data : [[ '1440', '一天' ],[ '2880', '二天' ], [ '4320', '三天' ], [ '5760', '四天' ], [ '7200', '五天' ], [ '8640', '六天' ], [ '10080', '七天' ]  ]
							}),
							triggerAction : 'all',
							valueField : 'value',
							displayField : 'text',
							listeners : {
									'select' : function (obj,  record,  index ){	

									} 
								} 
						}),
						{
							text : '查询',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						} ,'-',{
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
								 selectTime=Ext.getCmp('track_time_combox_s').getValue();
								 window.location.href =  webPath + 'mgr/statMrg_exportExcelNe.action?&start=0&limit=65535'
								 + '&company_name=' +  encodeURIComponent(Ext.getCmp("company_name").getValue())
								 + '&stop_time=' +  encodeURIComponent(selectTime)
								 + '&starttime=' +  encodeURIComponent(Ext.getCmp("s_starttime_car").getValue())
								 + '&starttime=' +  encodeURIComponent(Ext.getCmp("e_endtime_car").getValue());
							}
						// end hjb 2015-12-31
						}, '-'],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'company_name' : Ext.getCmp("company_name").getValue(),
				'stop_time' :Ext.getCmp('track_time_combox_s').getValue(),
				'starttime' : Ext.getCmp("s_starttime_car").getValue(),
				'endtime' : Ext.getCmp("e_endtime_car").getValue(),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function resetForm(){
		Ext.getCmp("company_name").setValue();
		Ext.getCmp("s_starttime_car").setValue();
		Ext.getCmp("e_endtime_car").setValue();
	}	
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} ],
			renderTo : 'car_tage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    reloadData();
});
