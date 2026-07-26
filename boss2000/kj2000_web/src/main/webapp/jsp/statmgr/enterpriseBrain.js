var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var  company_id = _globleCompanyId;
var  company_name = '';
var org_company_id;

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
// private 
	destroy: function() { 
      Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
      Ext.destroy([this.node,this.tree]); 
      delete this.node; 
	} 
}); 
Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//==========================ComboBoxTree==================================


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/enterpriseBrain_getEnterpriseBrainConfig.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'ebq_id'
		},{
			name : 'hierarchy'
		}, {
			name : 'company_name'
		},
		{
			name : 'realName'
		}, 
		{
			name : 'create_by'
		}, {
			name : 'granularity_scope'
		}, {
			name : 'start_time'
		}, {
			name : 'end_time'
		},
		{
			name : 'search_key'
		},
		{
			name : 'search_url'
		},
		{
			name : 'res'
		}, {
			name : 'create_date'
		}, {
			name : 'update_date'
		}, {
			name : 'remark'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var download_excel_model = new Ext.grid.ColumnModel([selectModelForChoice_stat,
			{
				header : "ebq_id",
				width : 30,
				dataIndex : 'ebq_id',
				hidden : true
			},{
				header : "hierarchy",
				width : 30,
				dataIndex : 'hierarchy',
				hidden : true
			}, {
				header : "用户所属组织",
				width : 140,
				hidden : true,
				dataIndex : 'company_name'
			}, {
				header : "用户",
				width : 100,
				hidden : true,
				dataIndex : 'realName'
			}, {
				header : "用户ID",
				width : 30,
				dataIndex : 'create_by',
				hidden : true
			}, {
				header : "组织",
				width : 250,
				dataIndex : 'res',
          		renderer:function(value, meta, record) {

	          	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

	          	       return value;

	          	    }
			}, {
				header : "粒度",
				width : 70,
				dataIndex : 'granularity_scope',
				renderer : function(value) {
					if (value) {
						if (value == "1") {
							return "日";
						} else if (value == "2") {
							return "月度";
						} else if (value == "3") {
							return "季度";
						} else if (value == "4") {
							return "年度";
						}
					}
					return "--";
				}
			}, {
				header : "开始时间",
				width : 120,
				dataIndex : 'start_time'
			}, {
				header : "结束时间",
				width : 120,
				dataIndex : 'end_time'
			}, {
				header : "查询码",
				width : 100,
				hidden : true,
				dataIndex : 'search_key'
			}, {
				header : "提交时间",
				width : 120,
				hidden : true,
				dataIndex : 'create_date',
				renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d H:i:s");
    				}
    			   return '';
    			}
			}, {
				header : "备注",
				width : 160,
				hidden : true,
				dataIndex : 'remark'
			}, {
				header : "操作",
				width : 80,
				dataIndex : 'search_url',
				renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
					if(value){
						
						return "<a href='" + value + "&viewType=2' color = 'blue'  target='_blank'>查看</a>&nbsp;&nbsp;&nbsp;&nbsp<a href='" + value + "&viewType=1' color = 'blue' target='_blank'>打印</a>";
					}
					return "";
				}
			}
    		
    		]);	
			
	
	var lastDate = new Date().getFullYear()+ "-01";
//	var lastDate = Ext.util.Format.date(new Date(curDate - 1000 * 60 * 60 * 24 * 30),'Y-m-d');
//	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : download_excel_model,
				sm:selectModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
// new Ext.form.Label({
//							text : '包含下级:',
//						}),				
//						isQueryChildrenCheckBox,
//				        new Ext.form.Label({
//		      				text : 'SN/别名'
//		      			}),
//		      			new Ext.form.TextField({
//		      				id : "ne_no_s",
//		      				width : 120,
//		      				emptyText : 'SN/别名'
//		      			}), 
		      			
//		      			new Ext.form.Label({
//		      				text : '组织'
//		      			}),
//		      			new Ext.form.TextField({
//		      				id : "company_s",
//		      				width : 80,
//		      				emptyText : '组织'
//		      			}), 
//		      			new Ext.form.Label({
//							text : '场景:'
//						}),
//						new Ext.form.Label({
//							text : '时间查询:'
//						}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m',
							width : 115,
							emptyText : '开始时间',
						value: lastDate,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();

								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
//									var nps2 = nps.setDate(nps.getDate() + 1);
//									var nps3 = new Date(nps2).format("Y-m");
									Ext.getCmp("endtime").setValue(nps1);
								}
								
							}
						}
						}),
						new Ext.form.DateField({
							id : "endtime",
							format: 'Y-m',
							width : 115,
							emptyText : '结束时间',
							/*value: new Date(),*/
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									Ext.getCmp("starttime").setValue(npse1);
								}
								
							}
						}
						}),new Ext.form.ComboBox({
							triggerAction : "all",
							lazyInit :true,
							store : new Ext.data.SimpleStore({
								fields : [ 'id', 'name' ],
								data : [['0','请选择'],['2','月度'],['3','季度'],['4','年度']]
							}),
							editable : false,
							labelWidth : 80,
							id : 'granularity_scope_s',
							fieldLabel : '粒度:',
							width : 70,
							displayField : "name",
							valueField : "id",
							mode : "local",
//							value:1,//默认值
							emptyText : "粒度"
						}),{
							text : '查询',
							id:'searchbtn',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},'-',{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						},'-',{
							text : '删除',
							iconCls :'silk-delete',
							handler : function() {
								var selArray = selectModelForChoice_stat.getSelections();
								console.log(selArray);
								if (selArray.length == 0) {
									return;
								}
								var ebq_ids = [];
								for(var i=0;i<selArray.length;i++){
									ebq_ids.push(selArray[i].data.ebq_id);
								}
								console.log(ebq_ids);
                                Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
                                    if (btn == 'yes') {
                                        Ext.Ajax.request({
                                            url: webPath + 'mgr/enterpriseBrain_delEnterpriseBrainConfig.action',
                                            params: {'ebq_ids': ebq_ids.join()},
                                            success: function (request, action) {
                                                var json = Ext.util.JSON.decode(request.responseText);
                                                var msg = json.msg;
                                                Ext.Msg.alert('提示', msg);
                                                reloadData();
                                            }
                                        })
                                    }
                                })
							}
						}  ,'-'],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : 15,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					}),
				
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'company_id' : org_company_id,
				'isQueryChildren':'1',
				'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m'),
				'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m'),
				'granularity_scope':Ext.getCmp("granularity_scope_s").getValue(),
				start:0,
				limit:20
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,false);
      }
	function resetForm(){
		
		Ext.getCmp("starttime").setValue(lastDate);
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("granularity_scope_s").setValue();
	}	

	//================树开始====================
	var root_track = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技"  
	});  

	var loader_track = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadEbOrgTree.action'
	});  
	loader_track.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  
	loader_track.on("load", function(loader,node){ 
		expandPath3(node,treepaneltrack2,'west_panel',1);
	});
	var treepaneltrack2 = new Ext.tree.TreePanel({  
		    root : root_track,  
		    loader : loader_track,  
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
	    tbar:[{  
	        iconCls: 'icon-expand-all',  
	        tooltip: '展开',  
	        handler: function(){ 
	        	treepaneltrack2.expandAll();
	        	},  
	        scope: this  
	      }, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepaneltrack2.collapseAll(); 
	        	},  
	        scope: this  
	      }, '-',{  
	          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	          tooltip: '刷新',  
	          handler : function() {  
	        	  searchCompany(treepaneltrack2);
	        	  Ext.getCmp("monite_search_company").setValue('');
	          }  
	      }, new Ext.form.TextField({
	          width: 160, 
	          id : 'monite_search_company',
	          emptyText:'快速检索组织',
	          enableKeyEvents: true,
	          listeners:{
	      		render: function(f){
	      			this.filter = new QM.ux.TreeFilter(treepaneltrack2,{
	      				clearAction : 'expand',
	      				ignoreFolder:false
	      			});
	      		},
	              keyup: {//添加键盘点击监听
	              	
	                  fn:function(t,e){
	                		if(e.getKey()==13){
	                			searchCompany(treepaneltrack2);
	                    	}
	                    }
	                }
	      	}
	      }), '-', { 
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '搜索',
			          handler: function(){
			               searchCompany(treepaneltrack2);
		              }
		        }]
	});  
	treepaneltrack2.addListener('click',function(node, e){
//			resetForm();
		company_id = node.id;
		company_name=node.text;
		org_company_id = node.id;
		reloadData();
		Ext.getCmp("a_company").setValue(company_name);
		Ext.getCmp("a_companyIdTop").setValue(company_id);
//		if(Ext.getCmp("ne_scope_type_id")){
//			console.log(Ext.getCmp("ne_scope_type_id"));
//			var val = Ext.getCmp("ne_scope_type_id").getValue ().inputValue;
//			if(val==1){
//				Ext.getCmp("a_arrNeNo").setValue(company_name);
//			}
//		}
	});	
	treepaneltrack2.addListener('beforeclick',function(node, e){
		 if(!limitQueryFlag){
			 Ext.Msg.alert("提示","数据加载中,请稍后再试");
			 return false;
		 }
	});	
	

	var day_start_panel={
			columnWidth : .2,
			layout : 'form',
			labelWidth : 70,
			id:'day_start_panle_id',
			labelAlign : 'left',
			items : [ 
					    new Ext.form.DateField({
					    	fieldLabel : '时间范围',
					    	emptyText : '开始时间',
					    	id : "start_time_day",
					    	name:"start_time_day",
					    	width:110,
					    	format: 'Y-m-d',
					    	value: currentTime,
					    	allowBlank : false,
					    	listeners: {
					    		change: function() {
					    			var nps = Ext.getCmp("start_time_day").getValue();
					    			var nps1 = new Date(nps).getTime();
					    			var npse = Ext.getCmp("end_time_day").getValue();
					    			if(npse!='' && npse!=null){
					    				var npse1 = new Date(npse).getTime();
					    				if(npse1 < nps1) {
					    					Ext.Msg.alert("提示", "结束时间必须大于开始时间");
					    					var nps2 = nps.setDate(nps.getDate() + 1);
					    					var nps3 = new Date(nps2).format("Y-m-d");
					    					Ext.getCmp("end_time_day").setValue(nps3);
					    				}
					    			}else{
//					    				var dateCount = Ext.getCmp("a_validDuration").getValue();
					    				var dateTime = dateCount * 86400000;
					    				var nps = Ext.getCmp("start_time_day").getValue();
					    				var nps1 = new Date(nps).getTime();
					    				Ext.getCmp("end_time_day").setValue(new Date(dateTime+nps1).format("Y-m-d"));
					    			}
					    		}
					    	}
					    }) ]
		};
	
	var day_end_panel = {
			columnWidth : .2,
			layout : 'form',
			id:'day_end_panle_id',
			labelWidth : 70,
			labelAlign : 'left',
			items : [ new Ext.form.DateField({
		    	fieldLabel : '至',
		    	emptyText : '结束时间',
		    	id : "end_time_day",
		    	name:'end_time_day',
		    	width:110,
		    	format: 'Y-m-d',
//		    	allowBlank : false,
		    	listeners: {
		    		change: function() {
		    			var nps = Ext.getCmp("start_time_day").getValue();
		    			var nps1 = new Date(nps).getTime();
		    			var npse = Ext.getCmp("end_time_day").getValue();
		    			var npse1 = new Date(npse).getTime();
		    			if(npse1 <= nps1) {
		    				Ext.Msg.alert("提示", "结束时间必须大于开始时间");
		    				var nps2 = npse.setDate(npse.getDate() - 1);
		    				var nps3 = new Date(nps2).format("Y-m-d");
		    				Ext.getCmp("start_time_day").setValue(nps3);
		    			}
		    		}
		    	}
		    }) ]
		};
	
	var month_start_panel={
			columnWidth : .2,
			layout : 'form',
			labelWidth : 70,
			id:'month_start_panle_id',
			labelAlign : 'left',
			items : [ 
					    new Ext.form.DateField({
					    	fieldLabel : '时间范围',
					    	emptyText : '开始时间',
					    	id : "start_time_month",
					    	name:"start_time_month",
					    	width:110,
					    	plugins:'monthPickerPlugin',
					    	format: 'Y-m',
					    	value: currentTime,
					    	allowBlank : false,
					    	listeners: {
					    		change: function() {
					    			var nps = Ext.getCmp("start_time_month").getValue();
					    			var nps1 = new Date(nps).getTime();
					    			var npse = Ext.getCmp("end_time_month").getValue();
					    			if(npse!='' && npse!=null){
					    				var npse1 = new Date(npse).getTime();
					    				if(npse1 <= nps1) {
					    					Ext.Msg.alert("提示", "结束时间必须大于开始时间");
					    					var nps2 = nps.setDate(nps.getDate() + 1);
					    					var nps3 = new Date(nps2).format("Y-m-d");
					    					Ext.getCmp("end_time_month").setValue(nps3);
					    				}
					    			}else{
//					    				var dateCount = Ext.getCmp("a_validDuration").getValue();
					    				var dateTime = dateCount * 86400000;
					    				var nps = Ext.getCmp("start_time_month").getValue();
					    				var nps1 = new Date(nps).getTime();
					    				Ext.getCmp("end_time_month").setValue(new Date(dateTime+nps1).format("Y-m"));
					    			}
					    		}
					    	}
					    }) ]
		};
	
	var month_end_panel = {
			columnWidth : .2,
			layout : 'form',
			id:'month_end_panle_id',
			labelWidth : 70,
			labelAlign : 'left',
			items : [ new Ext.form.DateField({
		    	fieldLabel : '至',
		    	emptyText : '结束时间',
		    	id : "end_time_month",
		    	hiddenName:'end_time_month',
		    	plugins:'monthPickerPlugin',
		    	width:110,
		    	format: 'Y-m',
		    	listeners: {
		    		change: function() {
		    			var nps = Ext.getCmp("start_time_month").getValue();
		    			var nps1 = new Date(nps).getTime();
		    			var npse = Ext.getCmp("end_time_month").getValue();
		    			if(npse&&npse!=''){
		    				var npse1 = new Date(npse).getTime();
			    			if(npse1 < nps1) {
			    				Ext.Msg.alert("提示", "结束时间必须大于开始时间");
			    				var nps2 = npse.setDate(npse.getDate() - 1);
			    				var nps3 = new Date(nps2).format("Y-m");
			    				Ext.getCmp("start_time_month").setValue(nps3);
			    			}
		    			}
		    			
		    		}
		    	}
		    }) ]
		};
//	
	var newyear = new Date().getFullYear();;// 这是为了取现在的年份数
	var quarter_start_panel={
			columnWidth : .2,
			layout : 'form',
			id:'quarter_start_panle_id',
			labelAlign : 'right',
			items : [new Ext.form.ComboBox({
				mode : 'local',
				editable : false,
				fieldLabel :'年度',
				store : new Ext.data.ArrayStore({
					fields : ['id','name'],
					data : []
				}),
				valueField : 'id',
				hiddenName:"start_time_quarter",
				width:110,
				value:newyear,
				displayField : 'name',
				triggerAction : 'all',
				autoSelect : true,
				listeners : {
					beforerender : function(){
						
						var yearlist = [];
						for(var i = 2016;i<=newyear;i++){
							yearlist.push([i,i]);
						}
						this.store.loadData(yearlist);
					}
				}
			})
			]
		};
	var quarter_end_panel={
			columnWidth : .2,
			layout : 'form',
			labelWidth : 30,
			id:'quarter_end_panle_id',
			labelAlign : 'left',
			items : [new Ext.form.ComboBox({
				editable : false,
				mode : 'local',
				fieldLabel :'季度',
				hiddenName:"end_time_quarter",
				width:110,
				value:'1',
				store : new Ext.data.SimpleStore({
					fields : [ 'value', 'text' ],
					data : [[ '1', '1季度' ],[ '2', '2季度' ], [ '3', '3季度' ], [ '4', '4季度' ]]
				}),
				triggerAction : 'all',
				valueField : 'value',
				displayField : 'text',
				autoSelect : true
			})]
		};
//	var quarter_end_panel = {
//			columnWidth : .2,
//			layout : 'form',
//			id:'year_end_panle_id',
//			labelWidth : 70,
//			labelAlign : 'left',
//			items : [ new Ext.form.DateField({
//		    	fieldLabel : '至',
//		    	emptyText : '结束时间',
//		    	id : "end_time_year",
//		    	hiddenName:'end_time_year',
//		    	width:110,
//		    	format: 'Y',
//		    	listeners: {
//		    		change: function() {
//		    			var nps = Ext.getCmp("start_time_year").getValue();
//		    			var nps1 = new Date(nps).getTime();
//		    			var npse = Ext.getCmp("end_time_year").getValue();
//		    			if(npse&&npse!=''){
//		    				var npse1 = new Date(npse).getTime();
//			    			if(npse1 < nps1) {
//			    				Ext.Msg.alert("提示", "结束时间必须大于开始时间");
//			    				var nps3 = new Date(nps).format("Y");
//			    				Ext.getCmp("start_time_month").setValue(nps3);
//			    			}
//		    			}
//		    			
//		    		}
//		    	}
//		    }) ]
//		};
//	
	
	var year_start_panel={
			columnWidth : .2,
			layout : 'form',
			labelWidth : 70,
			id:'year_start_panle_id',
			labelAlign : 'left',
			items : [ 
					    new Ext.form.DateField({
					    	fieldLabel : '时间范围',
					    	emptyText : '开始时间',
					    	id : "start_time_year",
					    	name:"start_time_year",
					    	
					    	width:110,
					    	format: 'Y',
					    	plugins:'monthPickerPlugin',
					    	value: currentTime,
					    	allowBlank : false,
					    	listeners: {
					    		change: function() {
					    			var nps = Ext.getCmp("start_time_year").getValue();
					    			var nps1 = new Date(nps).getTime();
					    			var npse = Ext.getCmp("end_time_year").getValue();
					    			if(npse!='' && npse!=null){
					    				var npse1 = new Date(npse).getTime();
					    				if(npse1 < nps1) {
					    					Ext.Msg.alert("提示", "结束时间必须大于开始时间");
					    					var nps3 = new Date(nps).format("Y");
					    					Ext.getCmp("end_time_year").setValue(nps3);
					    				}
					    			}else{
					    				var nps = Ext.getCmp("start_time_year").getValue();
					    				var nps1 = new Date(nps).getTime();
					    				Ext.getCmp("end_time_year").setValue(new Date(dateTime+nps1).format("Y"));
					    			}
					    		}
					    	}
					    }) ]
		};
//	var year_end_panel = {
//			columnWidth : .2,
//			layout : 'form',
//			id:'year_end_panle_id',
//			labelWidth : 70,
//			labelAlign : 'left',
//			items : [ new Ext.form.DateField({
//		    	fieldLabel : '至',
//		    	emptyText : '结束时间',
//		    	id : "end_time_year",
//		    	hiddenName:'end_time_year',
//		    	width:110,
//		    	plugins:'monthPickerPlugin',
//		    	format: 'Y',
//		    	listeners: {
//		    		change: function() {
//		    			var nps = Ext.getCmp("start_time_year").getValue();
//		    			var nps1 = new Date(nps).getTime();
//		    			var npse = Ext.getCmp("end_time_year").getValue();
//		    			if(npse&&npse!=''){
//		    				var npse1 = new Date(npse).getTime();
//			    			if(npse1 < nps1) {
//			    				Ext.Msg.alert("提示", "结束时间必须大于开始时间");
//			    				var nps3 = new Date(nps).format("Y");
//			    				Ext.getCmp("start_time_month").setValue(nps3);
//			    			}
//		    			}
//		    			
//		    		}
//		    	}
//		    }) ]
//		};
//	
	var first_row ={
			layout : 'column',
			items : [ {
				columnWidth : .2,
				labelWidth : 53,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
				    new Ext.form.RadioGroup({
						fieldLabel: '粒度',
						id:'granularity',
						width: 'auto',
						items: [
//							{
//								boxLabel: '日',
//								name: 'granularity_scope',
//								id:"granularity_scope_day",
//								inputValue: '1',
//								width: 1,
//								hidden:true,
//								checked:true,
//								
//							}, 
							{
								boxLabel: '月度',
								name: 'granularity_scope',
								id:"granularity_scope_month",
								inputValue: '2',
								checked:true
//								width: 30
							},{
								boxLabel: '季度',
								name: 'granularity_scope',
								id:"granularity_scope_quarter",
								inputValue: '3'
//								width: 30
							},{
								boxLabel: '年度',
								name: 'granularity_scope',
								id:"granularity_scope_year",
								inputValue: '4'
//								width: 30
							}
						],
						listeners:{
							change :function(rg,cr){
								if(!cr){
									return;
								}
								var value = cr.inputValue;
								if(value==2){//月
									Ext.getCmp("month_start_panle_id").show();
									Ext.getCmp("month_end_panle_id").show();
									Ext.getCmp("year_start_panle_id").hide();
//									Ext.getCmp("year_end_panle_id").hide();
									Ext.getCmp("quarter_start_panle_id").hide();
									Ext.getCmp("quarter_end_panle_id").hide();
								}else if(value==3){//季度
									Ext.getCmp("month_start_panle_id").hide();
									Ext.getCmp("month_end_panle_id").hide();
									Ext.getCmp("year_start_panle_id").hide();
//									Ext.getCmp("year_end_panle_id").hide();
									Ext.getCmp("quarter_start_panle_id").show();
									Ext.getCmp("quarter_end_panle_id").show();
								}else{
									Ext.getCmp("month_start_panle_id").hide();
									Ext.getCmp("month_end_panle_id").hide();
									Ext.getCmp("year_start_panle_id").show();
//									Ext.getCmp("year_end_panle_id").show();
									Ext.getCmp("quarter_start_panle_id").hide();
									Ext.getCmp("quarter_end_panle_id").hide();
								}
							},
							afterrender:function(c){
								Ext.getCmp("year_start_panle_id").hide();
//								Ext.getCmp("year_end_panle_id").hide();
								Ext.getCmp("quarter_start_panle_id").hide();
								Ext.getCmp("quarter_end_panle_id").hide();
							}
						}
				    })
				     ]
			}, month_start_panel ,  month_end_panel, year_start_panel,quarter_start_panel,quarter_end_panel]//, day_start_panel ,  day_end_panel
	    };
	
	var second_row ={
			layout : 'column',
			items : [ {
				columnWidth : .2,
				labelWidth : 53,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
				    new Ext.form.RadioGroup({
						fieldLabel: '性别',
						id:'gender',
						width: 'auto',
						items: [
							{
								boxLabel: '不限',
								name: 'gender',
								id:'gender_any',
								inputValue: '-1',
//								width: 30,
								checked:true
							}, 
							{
								boxLabel: '男',
								name: 'gender',
								id:'gender_man',
								inputValue: '1'
//								width: 30
							}, 
							{
								boxLabel: '女',
								name: 'gender',
								id:'gender_woman',
								inputValue: '0'
//								width: 30
							}
						]
				    })
				     ]
			} ]
	    };
	
	//**************所有设备数据*********************
	var ne_store = new Ext.data.Store({ 
		fields : ['ne_id', 'ne_no'], 
		baseParams:{keyvalue:'validstatus'},
		proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findNeByCompanyId.action'}),
		reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no'])
	});
//	//重新加载设备
	var reLoadNe = function (id) {
		ne_store.load({
			params : {companyId:id}
		});
	};
	var hidden_companyId_panel= new Ext.form.TextField({//起始是左侧树点击得公司得id，后面替换成新增表单中，树点击的公司的id，并将传往后台
		fieldLabel :'将传往后台得公司得id（隐藏）',
		id :'a_companyIdTop',
		name :'company_id',
		hideLabel:true,
		hidden:true
	});
	var hidden_neId_panel=new Ext.form.TextField({
		fieldLabel :'选中的设备的id数组（隐藏）',
		id :'a_neId',
		name :'ne_id',
		hidden:true,
		hideLabel:true,
		readOnly : true
	});
	
	var select_company_panel={
//			fieldLabel : '选择组织',
			id : 'a_company',
			xtype : 'combotree',
			hiddenName : 'look', 
			hidden:true,
			bodyStyle:'padding-top:15px;',
			valueField : 'company_id',
			displayField :'company_name',
			blankText : '请选择目标组织',
			emptyText:"请选择",
			autoHeight:'true',
			//allowBlank : false,
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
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
		        	       Ext.getCmp("monite_search_number1").setValue('');
		        	       searchCompany(Ext.getCmp("monite_search_can"),"monite_search_number1");
		               }  
		              },'-',{
		            	  text:'查找',
			              icon :  webPath + 'img/icon/search_icon.jpg',
			              tooltip: '搜索',
			              handler: function(){
			            	  searchCompany(Ext.getCmp("monite_search_can"),"monite_search_number1");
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
		    	//选择树结点设值之后，并当新值和旧值不相等时的事件
		    	'afterchange': function(comboxtree,newNode,oldNode){},
		    	'select' : function(combo,record,index) {
		    		company_id=record.attributes.id;
		    		company_name = record.attributes.text;
		    		Ext.getCmp("a_companyIdTop").setValue(company_id);
		    		var ne_scope_type_id = Ext.getCmp("ne_scope_type_id").getValue().inputValue;
		    		if(ne_scope_type_id == 1){
		    			Ext.getCmp("a_arrNeNo").setValue(company_name);
		    		}else{
		    			//重新加载设备
						reLoadNe(company_id);
		    		}
		    	}
		    }
		};
	
	var select_ne_panel={
			xtype: 'combo',
		    fieldLabel:'选择设备',
		    id:'a_ne',
		    name:'multiselect',
		    store:ne_store,
		    bodyStyle:'padding-top:15px;',
		    valueField:'ne_id',
		    displayField:'ne_no',
		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
		    mode:'local',
		    triggerAction:'all',
		    frame:true,
		    typeAhead: true,
		    //allowBlank : true,
		    disabled:true,
		    selectOnFocus:true,
		    onSelect : function(record, index){
		    	console.log(record);
		        if(this.fireEvent('beforeselect', this, record, index) !== false){
		        	
		            record.set('check',!record.get('check'));
		            var str=[];//页面显示的值
		            var strvalue=[];//传入后台的值
		            
		            var neIdvalues = Ext.getCmp("a_neId").getValue();	
		        	if(neIdvalues != ""){
		        		strvalue = neIdvalues.split(",");
		        	}
		        	var neNovalues = Ext.getCmp("a_arrNeNo").getValue();	
		        	if(neNovalues != ""){
		        		str = neNovalues.split(",");
		        	}
		            
		//            this.store.each(function(rc){
		                if(record.get('check')){
		                	if(str.indexOf(record.get('ne_no'))<0){
		                		 str.push(record.get('ne_no'));
		                	}
		                	if(!strvalue.includes(record.get('ne_id')+"")){
		                		 strvalue.push(record.get('ne_id')+"");
		                	}
		                }else{
		                	if(str.indexOf(record.get('ne_no'))>-1){
		                		 str.remove(record.get('ne_no'));
		                	}
		                	if(strvalue.includes(record.get('ne_id')+"")){
		                		 strvalue.remove(record.get('ne_id')+"");
		                	}
		                }
		//            });
		            this.setValue(str.join());
		            this.value=strvalue.join();
		            this.fireEvent('select', this, record, index);
		        	Ext.getCmp("a_neId").setValue(strvalue);//讲选中的设备的ne_id动态的添加进a_neId框中，用以传往后台
		        	Ext.getCmp("a_arrNeNo").setValue(str);	//讲选中的设备的ne_no动态的添加进a_arrNeNo框中，用以给用户前台展示
		        }
		    },
		    listeners:{
		        expand:function(combo) {
		        	//原所有选中的数据的设备id
		        	var values = Ext.getCmp("a_neId").getValue();	
		        	if(values != ""){
			        	//回显勾选
			        	var selected_id = values.split(",");
			        	for(var i=0;i<selected_id.length;i++){
			        		if(document.getElementById(selected_id[i])){
			        			document.getElementById(selected_id[i]).checked = true;
			        		}
			        	}
		        	}
		        }
		    }
		};
	
	var ne_scope_radio_panel= new Ext.form.RadioGroup({
		fieldLabel: '设备范围',
		id:'ne_scope_type_id',
		bodyStyle:'padding-top:15px;',
		items: [
			{
				boxLabel: '组织下所有设备',
				name: 'ne_scope_type',
				inputValue: '1',
				width: 30,
				checked:true,
				handler:function(){
					if(this.checked){
						//重置设备下拉选项为空，且不可用
						
						Ext.getCmp("a_ne").setDisabled(true);
						Ext.getCmp("a_ne").clearValue();
						Ext.getCmp("a_neId").setValue();	//清空传往后台的选中设备的id显示框
						//重置组织显示为左侧树选中的
//						Ext.getCmp("a_company").setValue(company_name);
//						Ext.getCmp("a_companyIdTop").setValue(company_id);
						Ext.getCmp("a_company").setDisabled(false);
//						Ext.getCmp("a_arrNeNo").setValue(company_name);
						Ext.getCmp("a_arrNeNo").setReadOnly(true);
					}
				}

			}, 
			{
				boxLabel: '指定具体设备',
				name: 'ne_scope_type',
				inputValue: '2',
				width: 30,
				handler:function(){
					if(this.checked){
						//点击设备,公司下拉可用
//						Ext.getCmp("a_company").setDisabled(false);
						//点击设备,重置组织下拉的显示名字为左侧树选中的公司,a_companyIdTop文本近况也重置为左侧树选中的公司的car_company_id
//						Ext.getCmp("a_company").setValue(company_name);
//						Ext.getCmp("a_companyIdTop").setValue(company_id);
						//点击设备,设备下拉可用并将显示清空
//						Ext.getCmp("a_ne").clearValue();
						Ext.getCmp("a_ne").setDisabled(false);
						//Ext.getCmp("a_ne").setValue();
						//Ext.getCmp("a_neId").setValue();
						Ext.getCmp("a_arrNeNo").setValue();
						Ext.getCmp("a_arrNeNo").setReadOnly(false);
						//重新加载设备
//						console.log(company_id);
						reLoadNe(company_id);
					}
				}
			},
		]
	});
	
	function getInfo(key1){
		 Ext.Ajax.request({
             url: webPath + 'mgr/enterpriseBrain_findCompanyEbInfo.action',
             params: {'ebq_ids': ebq_ids.join()},
             success: function (request, action) {
                 var json = Ext.util.JSON.decode(request.responseText);
                 
             }
         })
		
		
		var info_msg="企业大脑";
		if(key1){
			info_msg+="已开启";
		}else{
			info_msg+="未开启";
		}
		info_msg+=",</br>";
		if(key2){
			info_msg+="不存在历史数据";
		}else{
			info_msg+="存在历史数据";
		}
		
	}
	
	var select_ne_scope_panel ={
			layout : 'column',
			hidden:true,
			items : [ {
				columnWidth : .3,
				labelWidth : 53,
				hidden:true,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					anchor : '90%',
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
//				    ne_scope_radio_panel,
					select_company_panel,
//					select_ne_panel,
					hidden_companyId_panel,
					hidden_neId_panel
				]
			},{
				columnWidth : .5,
				labelWidth : 100,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					anchor : '90%',
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
					new Ext.form.TextArea( {
						fieldLabel :'所选组织',///设备
						height :80,
						bodyStyle:'padding-top:15px;',
						id :'a_arrNeNo',
						labelSeparator :":",
						readOnly:true,
						
						emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
					})
				     ]
			},{
				columnWidth : .1,
				labelWidth : 100,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					anchor : '90%',
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
					{
						id:'info',
						html:'当前组织的企业大脑未开启'
					}
				]
			} ]
	    };
	
	
	
	var hidden_targetId_panel=new Ext.form.TextField({
		fieldLabel :'选中的指标的id数组（隐藏）',
		id :'a_targetId',
		hiddenName :'a_targetId',
		hidden:true,
		hideLabel:true,
		readOnly : true
	});
	

	var target_scope_panel = new Ext.form.ComboBox({
		id : 'target_scope_panel_id',
		width : 53,
		xtype : 'combo',
		hiddenName : 'target_scope',
		fieldLabel :'指定排名',
//		readOnly : true,
		anchor : '40%',
		emptyText : '请选择',
		mode : 'local',
		value : '1',
		store : new Ext.data.SimpleStore({
			fields : [ 'value', 'text' ],
			data : [[ '1', '前5个指标' ],[ '2', '前10个指标' ], [ '3', '前20个指标' ], [ '4', '前50个指标' ],[ '5', '全部指标' ]]
		}),
		triggerAction : 'all',
		valueField : 'value',
		displayField : 'text',
		listeners : {
				'select' : function (obj,  record,  index ){	

				} 
			} 
	});
	
	var target_store = new Ext.data.Store({ 
		fields : ['id', 'name'], 
		baseParams:{keyvalue:'validstatus'},
		proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/ddsScope_getInspectTarget.action'}),
		reader: new Ext.data.JsonReader({root:'data'},['id','name'])
	});
	target_store.load();
	var select_target_panel={
			xtype: 'combo',
		    fieldLabel:'指定指标',
		    id:'a_target',
		    name:'multi_target_select',
		    store:target_store,
		    bodyStyle:'padding-top:15px;',
		    valueField:'id',
		    displayField:'name',
		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.id]}" /></span><span >{name}</span></div></tpl>',
		    mode:'local',
		    triggerAction:'all',
		    frame:true,
		    typeAhead: true,
		    //allowBlank : true,
		    disabled:true,
		    selectOnFocus:true,
		    onSelect : function(record, index){
		        if(this.fireEvent('beforeselect', this, record, index) !== false){
		        	
		            record.set('check',!record.get('check'));
		            var str=[];//页面显示的值
		            var strvalue=[];//传入后台的值
		            
		            var neIdvalues = Ext.getCmp("a_targetId").getValue();	
		        	if(neIdvalues != ""){
		        		strvalue = neIdvalues.split(",");
		        	}
		        	var neNovalues = Ext.getCmp("a_arrTarget").getValue();	
		        	if(neNovalues != ""){
		        		str = neNovalues.split(",");
		        	}
		            
		//            this.store.each(function(rc){
		                if(record.get('check')){
		                	if(str.indexOf(record.get('name'))<0){
		                		 str.push(record.get('name'));
		                	}
		                	if(!strvalue.includes(record.get('id')+"")){
		                		 strvalue.push(record.get('id')+"");
		                	}
		                }else{
		                	if(str.indexOf(record.get('name'))>-1){
		                		 str.remove(record.get('name'));
		                	}
		                	if(strvalue.includes(record.get('id')+"")){
		                		 strvalue.remove(record.get('id')+"");
		                	}
		                }
		//            });
		            if(record.get('check')){
		            	this.setValue(record.get('name'));
		            	 this.fireEvent('select', this, record, index);
		            }else{
		            	this.setValue();
		            }
		            
		            this.value=strvalue.join();
		           
		        	Ext.getCmp("a_targetId").setValue(strvalue);//讲选中的设备的ne_id动态的添加进a_neId框中，用以传往后台
		        	Ext.getCmp("a_arrTarget").setValue(str);	//讲选中的设备的ne_no动态的添加进a_arrNeNo框中，用以给用户前台展示
		        }
		    },
		    listeners:{
		        expand:function(combo) {
		        	//原所有选中的数据的设备id
		        	var values = Ext.getCmp("a_arrTarget").getValue();	
		        	if(values != ""){
			        	//回显勾选
			        	var selected_id = values.split(",");
			        	for(var i=0;i<selected_id.length;i++){
			        		if(document.getElementById(selected_id[i])){
			        			document.getElementById(selected_id[i]).checked = true;
			        		}
			        	}
		        	}
		        }
		    }
		};
	
	
	var target_scope_radio_panel= new Ext.form.RadioGroup({
		fieldLabel: '指标范围',
		id:'target_scope_type_id',
		bodyStyle:'padding-top:15px;',
		items: [
			{
				boxLabel: '按指标排名',
				name: 'target_scope_type',
				inputValue: '1',
				width: 30,
				checked:true,
				handler:function(){
					if(this.checked){
						Ext.getCmp("target_scope_panel_id").setDisabled(false);
						Ext.getCmp("target_scope_panel_id").setValue(1);
						Ext.getCmp("a_target").setDisabled(true);
						Ext.getCmp("a_target").clearValue();
						Ext.getCmp("a_targetId").setValue();	//清空传往后台的选中设备的id显示框
						//重置组织显示为左侧树选中的
						Ext.getCmp("a_arrTarget").setValue();
//						Ext.getCmp("a_arrTarget").setReadOnly(true);
					}
				}
			}, 
			{
				boxLabel: '指定具体指标',
				name: 'target_scope_type',
				inputValue: '2',
				width: 30,
				handler:function(){
					if(this.checked){
						Ext.getCmp("target_scope_panel_id").setDisabled(true);
						Ext.getCmp("target_scope_panel_id").setValue();
						Ext.getCmp("a_target").setDisabled(false);
//						Ext.getCmp("a_arrTarget").setReadOnly(false);
					}
				}
			},
		]
	});
	
	
	
	
	var select_target_scope_panel ={
			layout : 'column',
			items : [ {
				columnWidth : .3,
				labelWidth : 53,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					anchor : '90%',
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
				    target_scope_radio_panel,
				    
				    target_scope_panel,
				    select_target_panel,
				    hidden_targetId_panel
				]
			},{
				columnWidth : .1
			},{
				columnWidth : .5,
				labelWidth : 100,
				labelAlign : 'left',
				layout : 'form',
				defaults : {
					anchor : '90%',
					 bodyStyle:'margin-bottom:35px;'
				},
				items : [
					new Ext.form.TextArea( {
						fieldLabel :'所选指定指标',
						height :80,
						bodyStyle:'padding-top:15px;',
						id :'a_arrTarget',
						labelSeparator :":",
						readOnly:true,
						emptyText:"在此处展示选择的指定指标项"
					})
				     ]
			} ]
	    };
	
	
	var search_panel_inner=new Ext.FormPanel({
        frame : true,
        border:false,
        layout : 'form',
//        bodyStyle:'padding-left:15px;',
        buttonAlign: 'center',//居中
       
        defaults : {
			 bodyStyle:'padding-top:15px;',
			    layout:'column'
		},
		buttons:[
			{
				text : '提交',
				id : 'or_save',
				handler : function() {
					
					// 表单验证通过
					if (search_panel_inner.form.isValid() ) {
						if(!search_panel_inner.form.isDirty()){
							Ext.Msg.alert('提示', "数据未改变，请"+action_type_name+"后再保存");
							return;
						}
						search_panel_inner.form.submit( {
								waitTitle :'提示',
								waitMsg :'正在提交数据，请稍候...',
								method :'POST',
								submitEmptyText:false,
								url : webPath+'mgr/enterpriseBrain_getEbSearchKey.action',
								success : function(form, action) {
									var flag = action.result.msg;
									Ext.Msg.alert('提示', flag, function() {
										reloadData();
									});
								},
								failure : function(form, action) {
									console.log(action);
									Ext.Msg.alert('提示', action.data.msg);
								}
							});
					}else{
						Ext.Msg.alert('提示', "数据非法");
					}
				}
			
			}, {
				text : '取消',
				handler : function() {
					ne_info_formPanel.form.reset();
					delType1 = 0;
					delType2 = 0;
					delType3 = 0;
					modiWindow_car.close();
				}
			}     
		    
		],
		
	    items : [
	         first_row,
	        
				select_ne_scope_panel
				
				
				
		]

    });
  
  var search_panel = new Ext.Panel({
		region : 'north',
		layout : 'fit',
		collapsed : false,
		collapsible : true,
		split : true,
//		bodyStyle:"text-align:center",
		height : 160,
		title : '筛选条件',
		items : [search_panel_inner]
	});
  var data_panel = new Ext.Panel({
		region : 'center',
		layout : 'fit',
//		collapsed : false,
//		collapsible : true,
//		split : true,

//		height : 300,
//		title : '历史分析数据列表',
		items : [choiceTable_stat]
	});

  var right_panel = new Ext.Panel({
  	layout : 'border',
  	region : 'center',
  	width : 'auto',
  	split : true,
  	autoScroll : false,
  	items : [data_panel]
  });
	
	
Ext.onReady(function() {
	 voltage_nextPageType = 'treesearch';
	 var  stat_panel;
	 stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			 border:false,
			 baseCls: 'my-panel-no-border',
			items : [
			         {
				region : 'west',
				width : 300,
				id:'west_panel',
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepaneltrack2 ]
			},
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [right_panel]
			}
//			,{
//				region: "south",
//				   xtype :'label',
//			        id :'mylabel1',
//			        html : "检测数汇总",
//				},
			],
			renderTo : 'enterpriseBrain_div'
		});
	
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
});
