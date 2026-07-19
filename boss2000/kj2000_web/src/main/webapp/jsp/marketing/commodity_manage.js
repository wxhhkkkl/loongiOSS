var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 

//**************所有设备数据***************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findNeByCompanyId.action'}),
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

var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/commandPay_findgoodsList.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'goods_id'
			}, 
			{
				name : 'goods_name'
			}, {
				name : 'goods_type'//商品条类型 1：商品  2：年卡入口
			}, 
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			}, 
			{
				name : 'goods_img'
			}, 
			{
				name : 'goods_url'
			}, {
				name : 'goods_detail'
			}, {
				name : 'username'	
			},{
				name : 'package_count'	
			},,{
				name : 'original_price'	
			},{
				name : 'price'	
			},{
				name : 'max_use_count'	
			},{
				name : 'valid_duration'	
			},{
				name : 'purchase_instructions'	
			},{
				name : 'use_rules'	
			},{
				name : 'sort'	
			},{
				name : 'create_time'	
			},{
				name : 'update_time'	
			},{
				name : 'update_user'	
			},{
				name : 'create_user'	
			},{
				name : 'remark'	
			}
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
	//表——单独设置最后列：详情及关联设备
	var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
		if(record.data.enable_status == 0){
			abnt = "上架";
		}else{
			abnt = "下架";
		}
		return	'<a href="javascript:void(0)" onclick="status_on_off(\'' 
					+ record.data.enable_status + '\', \'' 
					+ record.data.goods_type + '\', \''
					+ record.data.goods_id + '\')">'+abnt+'</a>'
					+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="goods_open(\'' 
					+ record.data.goods_name + '\', \''
					+ record.data.enable_status + '\', \''
					+ record.data.goods_id + '\')">适用范围</a>';
	};
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
			selectModelForChoice_org,
//			selectModelForChoice_stat,
						{ 
					  		header: "商品图片",
					  		dataIndex:"images",
					  		width:180,
					  		 renderer : function(value,record,cellmeta,rowIndex,columnIndex,store) {
					  			var goods_img = cellmeta.json.goods_img;
					  		    return "<img src='"+goods_img+"'  width='100%' height='80px' />";
					  		  },
					  		  sortable : true
				  		 },
		  		 		{
			          		header : "商品ID",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'goods_id',
			          	}, 
			          	{
			          		header : "商品名称",
			          		width : 120,
			          		dataIndex : 'goods_name',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return value;
							}
			          	}, 
			          	{
			          		header : "商品类型",
			          		width : 100,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var goods_type = cellmeta.json.goods_type;
			          			if(goods_type == 1){
			          				return '年卡';
			          			}else{
			          				return '套餐次数';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'goods_type'
			          	},
			          	{
			          		header : "状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.enable_status;
			          			if(enable_status == 0){
			          				return '已下架';
			          			}else{
			          				return '已上架';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'enable_status',
			          	}, 
			          	{
			          		header : "商品图片URL",
			          		width : 60,
			          		hidden:true,
			          		dataIndex : 'goods_img',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return "<a href=" + value + " target='_blank'>"+ value + "</a>";
							}
			          	}, 
			          	{
			          		header : "商品描述",
			          		width : 225,
			          		dataIndex : 'goods_detail',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return value;
							}
			          	}, 
			          	{
			          		header : "商品链接",
			          		width : 80,
			          		dataIndex : 'goods_url',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return "<a href=" + value + " target='_blank'>"+ value + "</a>";
							}
			          	},{
			          		header : "商品套餐数量",
			          		width : 98,
			          		dataIndex : 'package_count'
			          	},{
			          		header : "商品原价",
			          		width : 58,
			          		dataIndex : 'original_price'
			          	},{
			          		header : "商品现价 ",
			          		width : 58,
			          		dataIndex : 'price'
			          	},{
			          		header : "最大使用次数 ",
			          		width : 98,
			          		dataIndex : 'max_use_count'
			          	},{
			          		header : " 有效天数",
			          		width : 78,
			          		dataIndex : 'valid_duration'
			          	},{
			          		header : "购买须知",
			          		width : 138,
			          		dataIndex : 'purchase_instructions',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return value;
							}
			          	},{
			          		header : "使用规则",
			          		width : 138,
			          		dataIndex : 'use_rules',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return value;
							}
			          	},{
			          		header : "排序",
			          		width : 48,
			          		dataIndex : 'sort'
			          	},{
			          		header : "创建时间",
			          		width : 138,
			          		dataIndex : 'create_time',
							renderer : function(value, record, cellmeta, rowIndex,
									columnIndex, store) {
								var start_date = cellmeta.json.create_time;
								var validity_time = '';
								if (start_date) {
									validity_time = new Date(start_date.time).format("Y-m-d H:i:s");
								}
								return validity_time;
							}
			          	},{
			          		header : "备注",
			          		width : 138,
			          		dataIndex : 'remark',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								return value;
							}
			          	},{
			          		header : "创建人",
			          		width : 100,
			          		dataIndex : 'username',
							renderer : function(value, meta, record) {
								meta.attr = 'style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
								
								if(!value){
									return record.json.create_user;
								}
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
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.TextField({
					 id : "goods_name_s",
					 width : 150,
					 emptyText : '商品名称',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),'-',
				new Ext.form.ComboBox({
					id : 'enable_status_s',
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : [['1','已上架'],['0','已下架']]
					}),
					editable : false,
					labelWidth : 80,
					fieldLabel : '状态',
					width : 100,
					displayField : "name",
					valueField : "id",
					mode : "local",
					emptyText : "状态",
					triggerAction : "all",
				}),'-',
				{
					text : '查询',
					id:'search_btn',
					iconCls :'silk-add',
					handler : function() {
						voltage_nextPageType = 'search';
						reloadData();
					}
				},'-',
				{
					text : '重置',
					iconCls :'silk-add',
					handler : function() {
						resetForm();
					}
				},'-',{
							text : '新增',
							iconCls :'silk-add',
							handler : function() {
								goods_add_win.init();
								goods_add_win.show();
							}
						},'-',{
							text : '修改',
							iconCls :'silk-add',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									goods_win.init( selectModelForChoice_org.getSelected());
									Ext.getCmp("updForm").getForm().loadRecord(selectModelForChoice_org.getSelected());
									goods_win.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
							}
						},'-',{
							text : '删除',
							iconCls :'silk-add',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var goods_id = record.get("goods_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
                                    if (btn == 'yes') {
                                        Ext.Ajax.request({
                                            url: webPath + 'mgr/profit_delgoodsById.action',
                                            params: {'goods_id': goods_id},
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
								var url =  webPath + 'mgr/commandPay_findgoodsListDC.action?';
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
		var goods_name = Ext.getCmp("goods_name_s").getValue();
		var enable_status = Ext.getCmp("enable_status_s").getValue();
		choiceStore_stat.baseParams={
				'goods_name' : goods_name,
				'enable_status' : enable_status,
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      };
	
    //重置
  	function resetForm(){
  		Ext.getCmp("goods_name_s").setValue();
  		Ext.getCmp("enable_status_s").setValue();
  	}

	
  //---------------------------------以下:新增--------------------------------------
 
//---------------------------------以上:新增--------------------------------------
	
  
	

	//适用范围
	function goods_open(goods_name,enable_status,goods_id){
		goods_res_win.init(goods_id,goods_name);
		goods_res_win.show();
	}
	
	//状态开关
	function status_on_off(enable_status,goods_type,goods_id){
		var estatus;
		if(enable_status == 1){
			estatus = 0;
		}else{
			estatus = 1;
		}
		// 直接控制开关状态
		  Ext.Ajax.request({
              url: webPath + 'mgr/profit_updGoodsEnableStatus.action',
              params: {
					'enable_status':estatus,
					'goods_id':goods_id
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
			renderTo : 'commodity_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	    voltage_nextPageType = 'search';
	    reloadData();
});
