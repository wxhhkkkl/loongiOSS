var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var winwidth = 450; 
var group = 'por.order_num';
//var initial_status = '10,30';
//**************待租赁设备数据*********************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no'], 
	baseParams:{keyvalue:'company_id'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findLeaseNeByCompanyId.action'}),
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
			url : webPath + 'mgr/lease_selectLeaseOrderBusinessAffairs.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'order_id'
			},{
				name : 'order_num'
			},{
				name : 'order_type'
			},{
				name : 'contract_code'
			}, {
				name : 'tenant_company_id'
			},{
				name : 'tenant_company_code'
			},{
				name : 'tenant_company_hierarchy'
			},{
				name : 'tenant_company_name'
			},{
				name : 'order_time'
			},{
				name : 'original_price'
			},{
				name : 'favorable_price'
			},{
				name : 'rent_days'
			},{
				name : 'start_date'	
			},{
				name : 'end_date'
			},{
				name : 'pay_num'
			},{
				name : 'pay_time'	
			},{
				name : 'pay_count'	
			},{
				name : 'freight'
			},{
				name : 'partner_company_name'
			},{
				name : 'partner_company_code'	
			},{
				name : 'partner_company_hierarchy'	
			},{
				name : 'partner_company_id'
			},{
				name : 'pay_price'	
			},{
				name : 'audit_status'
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
	
	//操作栏
	var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
		var audit_status = 0;
		var abnt = '';
		if(record.data.audit_status == 10){
			abnt = "订单提交审核";
			audit_status = 20;
		}
		return	'<a href="javascript:void(0)" onclick="submit_to_examine(\'' 
					+ audit_status + '\', \'' 
					+ record.data.order_id + '\')">'+abnt+'</a>'
					+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="leaseOrder_range(\'' 
					+ record.data.order_id + '\')">设备明细</a>';
	};
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
			selectModelForChoice_org,
				{ 
	          		header : "订单ID",
	          		width : 80,
	          		hidden:true,
	          		dataIndex : 'order_id',
	          	}, 
	          	{
	          		header : "订单号",
	          		width : 120,
	          		dataIndex : 'order_num',
	          	}, 
	          	{
	          		header : "合同号",
	          		width : 120,
	          		dataIndex : 'contract_code',
	          	}, 
	          	{
	          		header : "承租方",
	          		width : 120,
	          		dataIndex : 'tenant_company_name',
	          	}, 
	          	{
	          		header : "承租方编码",
	          		width : 120,
	          		dataIndex : 'tenant_company_code',
	          	}, 
	          	{
	          		header : "租期:天",
	          		width : 120,
	          		dataIndex : 'rent_days',
	          	}, 
	          	{
		          	header : '合同生效日期',
	          		width : 120,
		          	renderer: function(val) {
	    				if(val){
	    					 return new Date(val.time).format("Y-m-d");
	    				}
	    			   return '';
	    			},
	    			dataIndex : 'start_date'
	          	}, 
	          	{
	          		header : '合同截止日期',
	          		width : 120,
		          	renderer: function(val) {
	    				if(val){
	    					 return new Date(val.time).format("Y-m-d");
	    				}
	    			   return '';
	    			},
	    			dataIndex : 'end_date'
	          	}, 
	          	{
	          		header : "合作方",
	          		width : 120,
	          		dataIndex : 'partner_company_name',
	          	}, 
	          	{
	          		header : "合作方编码",
	          		width : 120,
	          		dataIndex : 'partner_company_code',
	          	}, 
	          	{
	          		header : "总支付价格",
	          		width : 120,
	          		dataIndex : 'pay_price',
	          	}, 
	          	{
	          		header : "租赁数量",
	          		width : 120,
	          		dataIndex : 'pay_count',
	          	}, 
	          	{
	          		header : "订单类型",
	          		width : 120,
	          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
	          			var order_type = cellmeta.json.order_type;
	          			if(order_type == 1){
	          				return '租赁';
	          			}else{
	          				return '续租';
	          			}
	          			return value;
	          		},
	          		dataIndex : 'order_type',
	          	}, 
	          	{
	          		header : "状态",
	          		width : 120,
	          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
	          			var audit_status = cellmeta.json.audit_status;
	          			if(audit_status == 10){
	          				return '商务审核';
	          			}else if(audit_status == 20){
	          				return '财务审核';
	          			}else if(audit_status == 30){
	          				return '待发货';
	          			}else if(audit_status == 40){
	          				return '已完成';
	          			}else{
	          				return '已取消';
	          			};
	          			return value;
	          		},
	          		dataIndex : 'audit_status',
	          	}, 
	        	{
	          		header : "备注",
	          		width : 120,
	          		dataIndex : 'remark',
	          	}, 
	          	{
	          		header: "操作",
	          		dataIndex:"detail",
	          		width:180,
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
							id : "s_contract_code",
							width : 120,
							emptyText : '合同号',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							id : "s_orderNum",
							width : 120,
							emptyText : '订单号',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							id : "tenant_company",
							width : 120,
							emptyText : '承租方',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',{
							text : '查询',
							id:'search_btn',
							iconCls :'silk-add',
							handler : function() {
								group = group;
								reloadData();
							}
						},'-',{
							text : '重置',
							id:'reset',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						},'-',{
							text : '创建订单',
							iconCls :'silk-add',
							handler : function() {
								Ext.getCmp("tenant_company_id_s").setValue(" ");
								Ext.getCmp("partner_company_id_s").setValue(" ");
								addForm_lease_order.form.reset();
								addWindow_lease_order.show();
							}
						},'-',{
							text : '添加设备',
							iconCls :'silk-add',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									Ext.getCmp("a_company").setValue(" ");
									modiform.form.reset();
									var record=selectModelForChoice_org.getSelections()[0];
									var data = record.data;
									Ext.getCmp("order_num_d").setValue(data.order_num);
									Ext.getCmp("order_type_d").setValue(data.order_type);
									Ext.getCmp("tenant_company_id_d").setValue(data.tenant_company_id);
									Ext.getCmp("order_id_d").setValue(data.order_id);
									Ext.getCmp("start_date_d").setValue(new Date(data.start_date.time).format("Y-m-d"));
									Ext.getCmp("rent_days_d").setValue(data.rent_days);
									Ext.getCmp("end_date_d").setValue(new Date(data.end_date.time).format("Y-m-d"));
									modiform_lease_order.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条订单！');
								}
                                reloadData();
								
							}
						},'-',{
							text : '修改',
							iconCls :'silk-add',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record=selectModelForChoice_org.getSelections()[0];
									var data = record.data;
									var order_id= data.order_id;
									var contract_code= data.contract_code;
									var order_type= data.order_type;
									var tenant_company_id= data.tenant_company_id;
									var tenant_company_code= data.tenant_company_code;
									var tenant_company_name= data.tenant_company_name;
									var tenant_company_hierarchy= data.tenant_company_hierarchy;
									var start_date= data.start_date;
									var rent_days= data.rent_days;
									var end_date= data.end_date;
									var partner_id= data.partner_company_id;
									var partner_company_code= data.partner_company_code;
									var partner_company_name= data.partner_company_name;
									var partner_company_hierarchy= data.partner_company_hierarchy;
									var pay_count= data.pay_count;
									var pay_num= data.pay_num;
									var pay_time= data.pay_time;
									var original_price= data.original_price;
									var favorable_price= data.favorable_price;
									var pay_price= data.pay_price;
									var freight= data.freight;
									var remark= data.remark;
									Ext.getCmp("up_order_id").setValue(order_id);
									Ext.getCmp("up_contract_code").setValue(contract_code);
									Ext.getCmp("up_order_type").setValue(order_type);
									Ext.getCmp("up_tenant_company_code").setValue(tenant_company_code);
									Ext.getCmp("up_tenant_company_id").setValue(tenant_company_id);
									Ext.getCmp("up_tenant_company_name").setValue(tenant_company_name);
									Ext.getCmp("up_tenant_company_hierarchy").setValue(tenant_company_hierarchy);
									Ext.getCmp("up_start_date").setValue(new Date(start_date.time).format("Y-m-d"));
									Ext.getCmp("up_rent_days").setValue(rent_days);
									Ext.getCmp("up_end_date").setValue(new Date(end_date.time).format("Y-m-d"));
									Ext.getCmp("up_partner_company_code").setValue(partner_company_code);
									Ext.getCmp("up_partner_company_name").setValue(partner_company_name);
									Ext.getCmp("up_partner_company_id").setValue(partner_id);
									Ext.getCmp("up_partner_company_hierarchy").setValue(partner_company_hierarchy);
									Ext.getCmp("up_original_price").setValue(original_price);
									Ext.getCmp("up_favorable_price").setValue(favorable_price);
									Ext.getCmp("up_freight").setValue(freight);
									Ext.getCmp("up_remark").setValue(remark);
									
									updateform_lease_order.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
                                reloadData();
								
							}
						},'-',{
							text : '删除',
							iconCls :'silk-add',
							handler : function() {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_org.getSelections()[0];
									var order_id = record.get("order_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
                                    if (btn == 'yes') {
                                        Ext.Ajax.request({
                                            url: webPath + 'mgr/lease_delLeaseOrder.action',
                                            params: {'order_id': order_id},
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
								var url =  webPath + 'mgr/lease_selectLeaseOrderBusinessAffairsDC.action?';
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
    		var contract_code = Ext.getCmp("s_contract_code").getValue();
    		var order_num = Ext.getCmp("s_orderNum").getValue();
    		var tenant_company = Ext.getCmp("tenant_company").getValue();
    		choiceStore_stat.baseParams={
    			'contract_code' : contract_code,
    			'order_num' : order_num,
    			'tenant_company' : tenant_company,
    			start:0,
    			limit:page_size
    		};
    		limitQuery('search_btn',choiceStore_stat);
    	}
      function resetForm(){
  		Ext.getCmp("s_contract_code").setValue();
  		Ext.getCmp("s_orderNum").setValue();
  		Ext.getCmp("tenant_company").setValue();
  	}
      
    //表单——添加订单详情
    var modiform = new Ext.FormPanel({
        	id : 'modi_form',
        	frame : true,
        	formid :'modiform',
        	trackResetOnLoad:true,
          fileUpload : true,  
        	height:'auto',
        	width : 'auto',
        	border:false,
        	defaultType :'textfield',
        	defaults : {
        		anchor: '0',
        		width : 400
        	},
        	items : [
        		 {
        			fieldLabel :'订单id（隐藏）',
        			name :'order_id',
        			id :'order_id_d',
        			allowBlank : false,
        			hidden:true,
        			hideLabel:true,
        		},
        		{
        			fieldLabel :'承租方id（隐藏）',
        			id :'tenant_company_id_d',
        			allowBlank : false,
        			hidden:true,
        			hideLabel:true,
        		},
        		{
        			fieldLabel :'订单类型（隐藏）',
        			id :'order_type_d',
        			allowBlank : false,
        			hidden:true,
        			hideLabel:true,
        		},
        		{
        			fieldLabel :'订单号',
        			id :'order_num_d',
        			readOnly:true
        		},
	    		{
	    			fieldLabel :'供应方编码',
	    			name :'supplier_company_code',
	    			id :'supplier_company_code',
	    			readOnly:true
	    		},
	    		{
	    			header :'供应方层级',
	    			name :'supplier_company_hierarchy',
	    			id :'supplier_company_hierarchy',
	    			hidden:true,
	    		},
	    		{	
	    			fieldLabel : '供应方',
	    			id : 'a_company',
	    			xtype : 'combotree',
	    			hiddenName : 'supplier_company_id', 
	    			valueField : 'supplier_company_id',
	    			displayField :'supplier_company_name',
	    			blankText : '请选择供应方',
	    			emptyText:"请选择...",
	    			autoHeight:'true',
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
	    	        		    expanded:true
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
	    	        	select : function(combo,record,index) {
	    	        		if (Ext.getCmp("tenant_company_id_d").getValue()==record.attributes.id) {
	    	        			Ext.Msg.alert('提示',"供应方不可与承租方一致，可选择下级组织！");
	    	        			Ext.getCmp("a_company").setValue(" ");
	    	        			Ext.getCmp("supplier_company_code").setValue();
								return
							}
	    	        		var flag = 2;
	    	        		//加载编码
	    	        		find_company_num(record.attributes.id,flag);
	    	        		var type = Ext.getCmp("order_type_d").getValue();
		        			//重新加载设备
							reLoadNe(record.attributes.id);
	    	        	},
	    	        }
	    		},
        		{
        			xtype: 'combo',
        		    fieldLabel:'选择SN',
        		    id:'a_ne',
        		    name:'ne_sn',
        		    store:ne_store,
        		    valueField:'ne_id',
        		    displayField:'ne_no',
        		    mode:'local',
        		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
        		    triggerAction:'all',
        		    frame:true,
        		    typeAhead: true,
        		    allowBlank : false,
        		    selectOnFocus:true,
        		    onSelect : function(record, index){
        		        if(this.fireEvent('beforeselect', this, record, index) !== false){
        		            record.set('check',!record.get('check'));
        		            var str=[];//页面显示的值
        		            var strvalue=[];//传入后台的值
        		            this.store.each(function(rc){
        		                if(rc.get('check')){
        		                    str.push(rc.get('ne_no'));
        		                    strvalue.push(rc.get('ne_id'));
        		                }
        		            });
        		            this.setValue(str.join());
        		            this.value=strvalue.join();
        		            this.fireEvent('select', this, record, index);
        		        	Ext.getCmp("a_neId").setValue(strvalue);//讲选中的设备的ne_id动态的添加进a_neId框中，用以传往后台
        		        	Ext.getCmp("a_arrNeNo").setValue(str);//讲选中的设备的ne_no动态的添加进a_arrNeNo框中，用以前台展示
        		        }
        		    },
        		},
        		new Ext.form.TextArea( {
	    			fieldLabel :'设备SN：',
	    			height :60,
	    			id :'a_arrNeNo',
	    			labelSeparator :":",
	    			allowBlank : false,
	    			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
	    		}),
        		{	
        			header :'选中的设备的id数组（隐藏）',
        			id :'a_neId',
        			name :'ne_id',
        			hidden:true,
        			hideLabel:true,
        			readOnly : true,
        			allowBlank : true,
        		},
        		new Ext.form.DateField({
        			fieldLabel : '合同生效日期',
        			emptyText : '开始日期',
        			id : "start_date_d",
        			name:"start_date",
        			format: 'Y-m-d',
        			editable : false,
        			allowBlank : false,
        		}),
        		{
        			fieldLabel :'租期（天）',
        			name :'rent_days',
        			id :'rent_days_d',
        			allowBlank : false,
        			listeners: {
        				change: function() {
        					var day = Ext.getCmp("rent_days").getValue();
        					var nps = Ext.getCmp("start_date_a").getValue();
        					var nps1 = new Date(nps).getTime();
        					var nps2 = day * 86400000;
        					var nps3 = new Date(nps1+nps2).format("Y-m-d");
    						Ext.getCmp("end_date_a").setValue(nps3);
        				}
        			},
        		},
        		new Ext.form.DateField({
        			fieldLabel : '截至日期',
        			emptyText : '合同截至日期',
        			id : "end_date_d",
        			name:"end_date",
        			format: 'Y-m-d',
        			readOnly:true
        		}),
        		{
        			fieldLabel :'设备租金',
        			name :'order_price',
        			id :'order_price',
        			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
        			allowBlank : false,
        		},
        		{
        			fieldLabel :'供应商应付',
        			name :'supplier_pay_price',
        			id :'supplier_pay_price_d',
        			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
        			allowBlank : false,
        			listeners: {
        				change: function() {
        					var supplier = Ext.getCmp("supplier_pay_price_d").getValue();
        					var partner = Ext.getCmp("partner_pay_price").getValue();
        					var sum = parseInt(supplier)+parseInt(partner);
        					var order = Ext.getCmp("order_price").getValue();
        					if (sum > parseInt(order)) {
        						Ext.Msg.alert('提示',"合作方应付与供应商应付之和不可大于设备租金！");
        						Ext.getCmp("supplier_pay_price_d").setValue();
        						Ext.getCmp("partner_pay_price").setValue();
							}
        				}
        			},
        		},
        		{
        			fieldLabel :'合作方应付',
        			name :'partner_pay_price',
        			id :'partner_pay_price',
        			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
        			listeners: {
    				change: function() {
    					var supplier = Ext.getCmp("supplier_pay_price_d").getValue();
    					var partner = Ext.getCmp("partner_pay_price").getValue();
    					var sum = parseInt(supplier)+parseInt(partner);
    					var order = Ext.getCmp("order_price").getValue();
    					if (sum > parseInt(order)) {
    						Ext.Msg.alert('提示',"合作方应付与供应商应付之和不可大于设备租金！");
    						Ext.getCmp("supplier_pay_price_d").setValue();
    						Ext.getCmp("partner_pay_price").setValue();
						}
    				}
    			},
        		},
        		{
	    			fieldLabel :'承租方联系方式',
	    			name :'tenant_mobile',
	    			id :'tenant_mobile',
	    			regex: /^1\d{10}$/,
	    			allowBlank : false,
	    		},
	    		{
	    			fieldLabel :'承租方联系人',
	    			name :'tenant_username',
	    			id :'tenant_username',
	    			allowBlank : false,
	    		},
	    		{
	    			fieldLabel :'订单收货地址',
	    			name :'receipt_address',
	    			id :'receipt_address',
	    			allowBlank : false,
	    		},
	    		{
	    			fieldLabel :'收货联系人',
	    			name :'receipt_username',
	    			id :'receipt_username',
	    			allowBlank : false,
	    		},
	    		{
	    			fieldLabel :'收货人电话',
	    			name :'receipt_mobile',
	    			id :'receipt_mobile',
	    			regex: /^1\d{10}$/,
	    			allowBlank : false,
	    		},
        		new Ext.form.TextArea( {
        			fieldLabel :"备注",
        			id :'remark_d',
        			name :"remark",
        			labelSeparator :":",
        			regex: /^.{0,150}$/,
        			emptyText:'不能超过150个字符'
        		})
        	]
        });
    
    //弹窗_添加订单详情
    var modiform_lease_order = new Ext.Window({
    	id : 'modiform_win',
    	title : '订单添加设备',
    	modal : true,
    	closeAction : 'hide',
    	autoScroll : true,
    	height : 396,
    	width : 460,
    	autoShow : true,
    	buttons : [ 
    		{
    			text : '保存',
    			id : 'lease_order_save',
    			handler : function() {
    				if (modiform.form.isValid()) {	//表单验证
    					modiform.form.submit( {
    						waitTitle :'提示',
    						waitMsg :'正在提交数据，请稍候...',
    						method :'POST',
    						url : webPath + 'mgr/lease_addLeaseOrderDetail.action',
    						success : function(form, action) {
    							modiform_lease_order.hide();
    							reloadData();
    						},
    						failure : function(form, action) {
    							modiform_lease_order.hide();
    							modiform.form.reset();
    						}
    					});
    				}
    			}
    		},
    		{
    			text : '重置',
    			handler : function() {
    				modiform.form.reset();
    			}
    		},
    		{
    			text : '取消',
    			handler : function() {
    				modiform.form.reset();
    				modiform_lease_order.hide();
    			}
    		}
    	]
    });
    modiform_lease_order.add(modiform);
    
    
  //---------------------------------以下:新增--------------------------------------
    //表单_新增
    var addForm_lease_order = new Ext.FormPanel({
    	id : 'addForm',
    	frame : true,
    	formid :'addform',
    	trackResetOnLoad:true,
      fileUpload : true,  
    	height:'auto',
    	width : 'auto',
    	border:false,
    	defaultType :'textfield',
    	defaults : {
    		anchor: '0',
    		width : 400
    	},
    	items : [
	    		{
	    			fieldLabel :'合同号',
	    			name :'contract_code',
	    			id :'contract_code',
	    			allowBlank : false,
	    		},new Ext.form.RadioGroup({
	    			fieldLabel: '订单类型',
	    			id:'a_order_type',
	    			width: 'auto',
	    			items: [
	    				{
	    					name: 'order_type',
	    					inputValue: '1',
	    					width: 30,
	    					checked:true,
	    					boxLabel: '租赁',
	    				}, 
	    				{
	    					name: 'order_type',
	    					inputValue: '2',
	    					width: 30,
	    					boxLabel: '续租',
	    				},
	    			]
	    		}),{
	    			fieldLabel :'承租方编码',
	    			name :'tenant_company_code',
	    			id :'tenant_company_code',
	    			allowBlank : false,
	    			readOnly:true
	    		},
	    		{	
	    			fieldLabel : '承租方',
	    			id : 'tenant_company_id_s',
	    			xtype : 'combotree',
	    			hiddenName : 'tenant_company_id', 
	    			valueField : 'tenant_company_id',
	    			displayField :'tenant_company_code',
	    			blankText : '请选择目标组织',
	    			emptyText:"请选择",
	    			autoHeight:'true',
	    			allowBlank : false,
	    			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
	    			 tree : { 
	    	                xtype:'treepanel', 
	    	                rootVisible : false, 
	    	                autoScroll : true,
	    	                id:"monite_search_can1",
	    	                firstLoad : true, 
	    	                loadingText : '加载中...', 
	    	                loader : new Ext.tree.TreeLoader({
	    	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	    	                root : new Ext.tree.AsyncTreeNode({ 
	    	        		    id : "root",  
	    	        		    text : "北京康加科技",
	    	        		    expanded:true
	    	        		    }), 
	    	        		tbar:[{  
	    	                      iconCls: 'icon-expand-all',  
	    	                      tooltip: '展开',  
	    	                      handler: function(){ 
	    	    	           Ext.getCmp('monite_search_can1').expandAll();
	    	    	               },  
	    	                      scope: this  
	    	                        }, '-', {  
	    	                      iconCls: 'icon-collapse-all',  
	    	                      tooltip: '收缩',  
	    	                      handler: function(){ 
	    	    	         Ext.getCmp('monite_search_can1').collapseAll(); 
	    	    	             },  
	    	                      scope: this  
	    	                   },new Ext.form.TextField({
	    	                	   anchor : '60',
	    	                     id : 'monite_search_number2',
	    						 allowBlank : true,
	    	                     emptyText:'快速检索',
	    						 listeners : {
	    	                         render: function(f){
	
	    	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_can1"),{
	    	                                 clearAction : 'expand',
	    	                                 ignoreFolder:false
	    	                             });
	    	                         },
	    	                       blur : function() {
	    	                    Ext.getCmp('monite_search_number2').focus(true, true); //第一个textfield获得焦点
	    	                              }
	    	                      },
	    	                  }), '-',{  
	    	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	    	                   tooltip: '刷新',  
	    	                   handler : function() {  
	    		        	       Ext.getCmp("monite_search_number2").setValue('');
	    		        	       searchCompany(Ext.getCmp("monite_search_can1"),"monite_search_number2");
	    	                   }  
	    	                  },'-',{
	    	                	  text:'查找',
	    			              icon :  webPath + 'img/icon/search_icon.jpg',
	    			              tooltip: '搜索',
	    			              handler: function(){
	    			            	  searchCompany(Ext.getCmp("monite_search_can1"),"monite_search_number2");
	    			              }
	    	                  }
	    			         ],
	    	                listeners : {
	    	                			'beforeload' : function(node) {
	    	                				this.loader.baseParams.companyId = node.id;}
	    	                 			}
	    	        		},
	    	        		listeners:{
	    	    	        	select : function(combo,record,index) {
	    	    	        		var flag = 1;
	    	    	        		//加载编码
	    	    	        		find_company_num(record.attributes.id,flag);
	    	    	        	},
	    	    	        }
	    		},
	    		{
	    			header :'承租方层级',
	    			name :'tenant_company_hierarchy',
	    			id :'tenant_company_hierarchy',
	    			hidden:true,
	    		},
	    		new Ext.form.DateField({
	    			fieldLabel : '合同生效日期',
	    			emptyText : '开始日期',
	    			id : "start_date_a",
	    			name:"start_date",
	    			format: 'Y-m-d',
	    			editable : false,
	    			allowBlank : false,
	    		}),
	    		{
	    			fieldLabel :'租期（天）',
	    			name :'rent_days',
	    			id :'rent_days',
	    			regex:/^[-+]?[\d]+$/,
	    			regexText:'请输入正确的整数',
	    			allowBlank : false,
	    			listeners: {
	    				change: function() {
	    					var day = Ext.getCmp("rent_days").getValue();
	    					var nps = Ext.getCmp("start_date_a").getValue();
	    					var nps1 = new Date(nps).getTime();
	    					var nps2 = day * 86400000;
	    					var nps3 = new Date(nps1+nps2).format("Y-m-d");
							Ext.getCmp("end_date_a").setValue(nps3);
	    				}
	    			},
	    		},
	    		new Ext.form.DateField({
	    			fieldLabel : '截至日期',
	    			emptyText : '合同截至日期',
	    			id : "end_date_a",
	    			name:"end_date",
	    			format: 'Y-m-d',
	    			readOnly:true
	    		}),
	    		{
	    			fieldLabel :'合作方编码',
	    			name :'partner_company_code',
	    			id :'partner_company_code',
	    			readOnly:true
	    		},
	    		{	
	    			fieldLabel : '合作方',
	    			id : 'partner_company_id_s',
	    			xtype : 'combotree',
	    			hiddenName : 'partner_company_id', 
	    			valueField : 'partner_company_id',
	    			displayField :'partner_company_name',
	    			blankText : '请选择目标组织',
	    			emptyText:"合作方可为空",
	    			autoHeight:'true',
	    			selectNodeModel:'exceptRoot', 
	    			 tree : { 
	    	                xtype:'treepanel', 
	    	                rootVisible : false, 
	    	                autoScroll : true,
	    	                id:"monite_search_can2",
	    	                firstLoad : true, 
	    	                loadingText : '加载中...', 
	    	                loader : new Ext.tree.TreeLoader({
	    	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	    	                root : new Ext.tree.AsyncTreeNode({ 
	    	        		    id : "root",  
	    	        		    text : "北京康加科技",
	    	        		    expanded:true
	    	        		    }), 
	    	        		tbar:[{  
	    	                      iconCls: 'icon-expand-all',  
	    	                      tooltip: '展开',  
	    	                      handler: function(){ 
	    	    	           Ext.getCmp('monite_search_can2').expandAll();
	    	    	               },  
	    	                      scope: this  
	    	                        }, '-', {  
	    	                      iconCls: 'icon-collapse-all',  
	    	                      tooltip: '收缩',  
	    	                      handler: function(){ 
	    	    	         Ext.getCmp('monite_search_can2').collapseAll(); 
	    	    	             },  
	    	                      scope: this  
	    	                   },new Ext.form.TextField({
	    	                	   anchor : '60',
	    	                     id : 'monite_search_number3',
	    						 allowBlank : true,
	    	                     emptyText:'快速检索',
	    						 listeners : {
	    	                         render: function(f){
	
	    	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_can2"),{
	    	                                 clearAction : 'expand',
	    	                                 ignoreFolder:false
	    	                             });
	    	                         },
	    	                       blur : function() {
	    	                    Ext.getCmp('monite_search_number3').focus(true, true); //第一个textfield获得焦点
	    	                              }
	    	                      },
	    	                  }), '-',{  
	    	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	    	                   tooltip: '刷新',  
	    	                   handler : function() {  
	    		        	       Ext.getCmp("monite_search_number3").setValue('');
	    		        	       searchCompany(Ext.getCmp("monite_search_can2"),"monite_search_number3");
	    	                   }  
	    	                  },'-',{
	    	                	  text:'查找',
	    			              icon :  webPath + 'img/icon/search_icon.jpg',
	    			              tooltip: '搜索',
	    			              handler: function(){
	    			            	  searchCompany(Ext.getCmp("monite_search_can2"),"monite_search_number3");
	    			              }
	    	                  }
	    			         ],
	    	                listeners : {
	    	                			'beforeload' : function(node) {
	    	                				this.loader.baseParams.companyId = node.id;}
	    	                 			}
	    	        		},
	    	        		listeners:{
	    	    	        	select : function(combo,record,index) {
	    	    	        		var flag = 3;
	    	    	        		//加载编码
	    	    	        		find_company_num(record.attributes.id,flag);
	    	    	        	},
	    	    	        }
	    		},
	    		{
	    			header :'合作方层级',
	    			name :'partner_company_hierarchy',
	    			id :'partner_company_hierarchy',
	    			hidden:true,
	    		},
	    		{
	    			fieldLabel :'原始价格',
	    			name :'original_price',
	    			id :'original_price',
	    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
	    		},
	    		{
	    			fieldLabel :'优惠价格',
	    			name :'favorable_price',
	    			id :'favorable_price',
	    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
	    		},
	    		{
	    			fieldLabel :'运费',
	    			name :'freight',
	    			id :'freight',
	    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
	    		},
	    		new Ext.form.TextArea( {
	    			fieldLabel :"备注",
	    			id :'a_remark',
	    			name :"remark",
	    			labelSeparator :":",
	    			regex: /^.{0,150}$/,
	    			emptyText:'不能超过150个字符'
	    		})
	    	]
	    });

    
    
  //弹窗_新增
  var addWindow_lease_order = new Ext.Window({
  	id : 'addCommand_win',
  	title : '创建租赁订单',
  	modal : true,
  	closeAction : 'hide',
  	autoScroll : true,
  	height : 396,
  	width : 460,
  	autoShow : true,
  	buttons : [ 
  		{
  			text : '保存',
  			id : 'reverse_save',
  			handler : function() {
  				if (addForm_lease_order.form.isValid()) {	//表单验证
  					addForm_lease_order.form.submit( {
  						waitTitle :'提示',
  						waitMsg :'正在提交数据，请稍候...',
  						method :'POST',
  						url : webPath + 'mgr/lease_addLeaseOrder.action',
  						success : function(form, action) {
  							addWindow_lease_order.hide();
  							reloadData();
  						},
  						failure : function(form, action) {
  							addWindow_lease_order.hide();
  							addForm_lease_order.form.reset();
  						}
  					});
  				}
  			}
  		},
  		{
  			text : '重置',
  			handler : function() {
  				addForm_lease_order.form.reset();
  			}
  		},
  		{
  			text : '取消',
  			handler : function() {
  				addForm_lease_order.form.reset();
  				addWindow_lease_order.hide();
  			}
  		}
  	]
  });
  addWindow_lease_order.add(addForm_lease_order);	
  //重新加载设备
  var reLoadNe = function (company_id) {
  	ne_store.load({
  		params : {companyId:company_id}
  	});
  }	
  
  function leaseOrder_range(order_id){
	  leaseOrder_win.init(order_id);
	  leaseOrder_win.show();
  }
  
  function find_company_num(companyId,flag){
	  Ext.Ajax.request({
		   method:'POST',
		   url:webPath+'mgr/lease_findCompanyCodeByCompanyId.action',
		    params:{
		    	companyId:companyId
		    },
		    success: function(response){
		    	var data = Ext.util.JSON.decode(response.responseText);
		    	if(data.company_code == "" || data.company_code == null || data.company_code == undefined){ 
		    		Ext.Msg.alert('提示',"编码为空，请联系财务配置客户编码！");
		    		if(flag == 1){
		    			Ext.getCmp('tenant_company_id_s').setValue(" ");
			    		Ext.getCmp('tenant_company_code').setValue();
			    		Ext.getCmp('tenant_company_hierarchy').setValue();
			    	}
			    	if(flag == 2){
			    		Ext.getCmp('a_company').setValue(" ");
			    		Ext.getCmp('supplier_company_code').setValue();
			    		Ext.getCmp('supplier_company_hierarchy').setValue();
			    	}
			    	if(flag == 3){
			    		Ext.getCmp('partner_company_id_s').setValue(" ");
			    		Ext.getCmp('partner_company_code').setValue();
			    		Ext.getCmp('partner_company_hierarchy').setValue();
			    	}
			    	if(flag == 4){
			    		Ext.getCmp('up_tenant_company_id').setValue(" ");
			    		Ext.getCmp('up_tenant_company_code').setValue();
			    		Ext.getCmp('up_tenant_company_hierarchy').setValue();
			    	}
		    		return;
		        }
		    	if(flag == 1){
		    		Ext.getCmp('tenant_company_code').setValue(data.company_code);
		    		Ext.getCmp('tenant_company_hierarchy').setValue(data.hierarchy);
		    	}
		    	if(flag == 2){
		    		Ext.getCmp('supplier_company_code').setValue(data.company_code);
		    		Ext.getCmp('supplier_company_hierarchy').setValue(data.hierarchy);
		    	}
		    	if(flag == 3){
		    		Ext.getCmp('partner_company_code').setValue(data.company_code);
		    		Ext.getCmp('partner_company_hierarchy').setValue(data.hierarchy);
		    	}
		    	if(flag == 4){
		    		Ext.getCmp('up_tenant_company_code').setValue(data.company_code);
		    		Ext.getCmp('up_tenant_company_hierarchy').setValue(data.hierarchy);
		    	}
		    }
		}); 
  }

	
	function submit_to_examine(audit_status,order_id){
		Ext.Ajax.request({
            url: webPath + 'mgr/lease_selectDetailCountById.action',
            params: {
					'order_id':order_id
            },
            success: function (request,action) {
                var json = Ext.util.JSON.decode(request.responseText);
                var msg = json.msg;
                if(msg > 0){
                	Ext.Ajax.request({
                        url: webPath + 'mgr/lease_leaseOrderToexamine.action',
                        params: {
            					'audit_status':audit_status,
            					'order_id':order_id
                        },
                        success: function (request,action) {
                            var json = Ext.util.JSON.decode(request.responseText);
                            var msg = json.msg;
                            Ext.Msg.alert('提示',msg);
                            if(msg == "success"){
                            	reloadData();
                            }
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
                }else{
                	Ext.Msg.alert('提示','请添加设备进行提交！');
                }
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
	
	//--------------------- ↓ 修改---------------------
	
	
	var updateform = new Ext.FormPanel({
    	id : 'updateForm',
    	frame : true,
    	formid :'updateform',
    	trackResetOnLoad:true,
      fileUpload : true,  
    	height:'auto',
    	width : 'auto',
    	border:false,
    	defaultType :'textfield',
    	defaults : {
    		anchor: '0',
    		width : 400
    	},
    	items : [
	    		{
	    			fieldLabel :'id（隐藏）',
	    			name :'order_id',
	    			id :'up_order_id',
	    			allowBlank : false,
	    			hidden:true,
	    			hideLabel:true,
	    		},{
	    			fieldLabel :'合同号',
	    			name :'contract_code',
	    			id :'up_contract_code',
	    			allowBlank : false,
	    		},new Ext.form.RadioGroup({
	    			fieldLabel: '订单类型',
	    			id:'up_order_type',
	    			width: 'auto',
	    			disabled :true,
	    			items: [
	    		        {
							name: 'order_type',
							inputValue: '1',
							id:'order_k1',
							width: 30,
							boxLabel: '租赁',
							handler:function(){
								if(this.checked){
								}
							}
						}, 
						{
							name: 'order_type',
							inputValue: '2',
							width: 30,
							boxLabel: '续租',
							handler:function(){
								if(this.checked){
								}
							}
						},
	    			]
	    		}),{
	    			fieldLabel :'承租方编码',
	    			name :'tenant_company_code',
	    			id :'up_tenant_company_code',
	    			allowBlank : false,
	    			readOnly:true
	    		},
	    		{
	    			fieldLabel :'承租方id（隐藏）',
	    			name :'up_tenant_company_id',
	    			id :'up_tenant_company_id',
	    			hidden:true,
	    			hideLabel:true,
	    		},
	    		{	
	    			fieldLabel : '承租方',
	    			id : 'up_tenant_company_name',
	    			xtype : 'combotree',
	    			hiddenName : 'look', 
	    			valueField : 'tenant_company_id',
	    			displayField :'tenant_company_code',
	    			blankText : '请选择目标组织',
	    			emptyText:"请选择",
	    			autoHeight:'true',
	    			allowBlank : false,
	    			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
	    			 tree : { 
	    	                xtype:'treepanel', 
	    	                rootVisible : false, 
	    	                autoScroll : true,
	    	                id:"monite_search_can3",
	    	                firstLoad : true, 
	    	                loadingText : '加载中...', 
	    	                loader : new Ext.tree.TreeLoader({
	    	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	    	                root : new Ext.tree.AsyncTreeNode({ 
	    	        		    id : "root",  
	    	        		    text : "北京康加科技",
	    	        		    expanded:true
	    	        		    }), 
	    	        		tbar:[{  
	    	                      iconCls: 'icon-expand-all',  
	    	                      tooltip: '展开',  
	    	                      handler: function(){ 
	    	    	           Ext.getCmp('monite_search_can3').expandAll();
	    	    	               },  
	    	                      scope: this  
	    	                        }, '-', {  
	    	                      iconCls: 'icon-collapse-all',  
	    	                      tooltip: '收缩',  
	    	                      handler: function(){ 
	    	    	         Ext.getCmp('monite_search_can3').collapseAll(); 
	    	    	             },  
	    	                      scope: this  
	    	                   },new Ext.form.TextField({
	    	                	   anchor : '60',
	    	                     id : 'monite_search_number4',
	    						 allowBlank : true,
	    	                     emptyText:'快速检索',
	    						 listeners : {
	    	                         render: function(f){
	
	    	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_can3"),{
	    	                                 clearAction : 'expand',
	    	                                 ignoreFolder:false
	    	                             });
	    	                         },
	    	                       blur : function() {
	    	                    Ext.getCmp('monite_search_number4').focus(true, true); //第一个textfield获得焦点
	    	                              }
	    	                      },
	    	                  }), '-',{  
	    	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	    	                   tooltip: '刷新',  
	    	                   handler : function() {  
	    		        	       Ext.getCmp("monite_search_number4").setValue('');
	    		        	       searchCompany(Ext.getCmp("monite_search_can3"),"monite_search_number4");
	    	                   }  
	    	                  },'-',{
	    	                	  text:'查找',
	    			              icon :  webPath + 'img/icon/search_icon.jpg',
	    			              tooltip: '搜索',
	    			              handler: function(){
	    			            	  searchCompany(Ext.getCmp("monite_search_can3"),"monite_search_number4");
	    			              }
	    	                  }
	    			         ],
	    	                listeners : {
	    	                			'beforeload' : function(node) {
	    	                				this.loader.baseParams.companyId = node.id;}
	    	                 			}
	    	        		},
	    	        		listeners:{
	    	    	        	select : function(combo,record,index) {
	    	    	        		Ext.getCmp("up_tenant_company_id").setValue();
	    	    	          		Ext.getCmp("up_tenant_company_id").setValue(record.attributes.id);
	    	    	        		var flag = 4;
	    	    	        		//加载编码
	    	    	        		find_company_num(record.attributes.id,flag);
	    	    	        	},
	    	    	        }
	    		},
	    		{
	    			header :'承租方层级',
	    			name :'tenant_company_hierarchy',
	    			id :'up_tenant_company_hierarchy',
	    			hidden:true,
	    		},
	    		new Ext.form.DateField({
	    			fieldLabel : '合同生效日期',
	    			emptyText : '开始日期',
	    			id : "up_start_date",
	    			name:"start_date",
	    			format: 'Y-m-d',
	    			editable : false,
	    			allowBlank : false,
	    		}),
	    		{
	    			fieldLabel :'租期（天）',
	    			name :'rent_days',
	    			id :'up_rent_days',
	    			regex:/^[-+]?[\d]+$/,
	    			regexText:'请输入正确的整数',
	    			allowBlank : false,
	    			listeners: {
	    				change: function() {
	    					var day = Ext.getCmp("up_rent_days").getValue();
	    					var nps = Ext.getCmp("up_start_date").getValue();
	    					var nps1 = new Date(nps).getTime();
	    					var nps2 = day * 86400000;
	    					var nps3 = new Date(nps1+nps2).format("Y-m-d");
							Ext.getCmp("up_end_date").setValue(nps3);
	    				}
	    			},
	    		},
	    		new Ext.form.DateField({
	    			fieldLabel : '截至日期',
	    			emptyText : '合同截至日期',
	    			id : "up_end_date",
	    			name:"end_date",
	    			format: 'Y-m-d',
	    			readOnly:true
	    		}),
	    		{
	    			fieldLabel :'合作方编码',
	    			name :'partner_company_code',
	    			id :'up_partner_company_code',
	    			readOnly:true
	    		},
	    		{
	    			fieldLabel :'合作方id（隐藏）',
	    			name :'up_partner_company_id',
	    			id :'up_partner_company_id',
	    			hidden:true,
	    			hideLabel:true,
	    		},
	    		{	
	    			fieldLabel : '合作方',
	    			id : 'up_partner_company_name',
	    			xtype : 'combotree',
	    			hiddenName : 'look', 
	    			valueField : 'partner_company_id',
	    			displayField :'partner_company_name',
	    			blankText : '请选择目标组织',
	    			emptyText:"合作方可为空",
	    			autoHeight:'true',
	    			selectNodeModel:'exceptRoot', 
	    			 tree : { 
	    	                xtype:'treepanel', 
	    	                rootVisible : false, 
	    	                autoScroll : true,
	    	                id:"monite_search_can4",
	    	                firstLoad : true, 
	    	                loadingText : '加载中...', 
	    	                loader : new Ext.tree.TreeLoader({
	    	                	url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
	    	                root : new Ext.tree.AsyncTreeNode({ 
	    	        		    id : "root",  
	    	        		    text : "北京康加科技",
	    	        		    expanded:true
	    	        		    }), 
	    	        		tbar:[{  
	    	                      iconCls: 'icon-expand-all',  
	    	                      tooltip: '展开',  
	    	                      handler: function(){ 
	    	    	           Ext.getCmp('monite_search_can4').expandAll();
	    	    	               },  
	    	                      scope: this  
	    	                        }, '-', {  
	    	                      iconCls: 'icon-collapse-all',  
	    	                      tooltip: '收缩',  
	    	                      handler: function(){ 
	    	    	         Ext.getCmp('monite_search_can4').collapseAll(); 
	    	    	             },  
	    	                      scope: this  
	    	                   },new Ext.form.TextField({
	    	                	   anchor : '60',
	    	                     id : 'monite_search_number5',
	    						 allowBlank : true,
	    	                     emptyText:'快速检索',
	    						 listeners : {
	    	                         render: function(f){
	
	    	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_can4"),{
	    	                                 clearAction : 'expand',
	    	                                 ignoreFolder:false
	    	                             });
	    	                         },
	    	                       blur : function() {
	    	                    Ext.getCmp('monite_search_number5').focus(true, true); //第一个textfield获得焦点
	    	                              }
	    	                      },
	    	                  }), '-',{  
	    	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	    	                   tooltip: '刷新',  
	    	                   handler : function() {  
	    		        	       Ext.getCmp("monite_search_number1").setValue('');
	    		        	       searchCompany(Ext.getCmp("monite_search_can4"),"monite_search_number5");
	    	                   }  
	    	                  },'-',{
	    	                	  text:'查找',
	    			              icon :  webPath + 'img/icon/search_icon.jpg',
	    			              tooltip: '搜索',
	    			              handler: function(){
	    			            	  searchCompany(Ext.getCmp("monite_search_can4"),"monite_search_number5");
	    			              }
	    	                  }
	    			         ],
	    	                listeners : {
	    	                			'beforeload' : function(node) {
	    	                				this.loader.baseParams.companyId = node.id;}
	    	                 			}
	    	        		},
	    	        		listeners:{
	    	    	        	select : function(combo,record,index) {
	    	    	        		Ext.getCmp("up_partner_company_id").setValue();
	    	    	          		Ext.getCmp("up_partner_company_id").setValue(record.attributes.id);
	    	    	        		var flag = 3;
	    	    	        		//加载编码
	    	    	        		find_company_num(record.attributes.id,flag);
	    	    	        	},
	    	    	        }
	    		},
	    		{
	    			header :'合作方层级',
	    			name :'partner_company_hierarchy',
	    			id :'up_partner_company_hierarchy',
	    			hidden:true,
	    		},
	    		{
	    			fieldLabel :'原始价格',
	    			name :'original_price',
	    			id :'up_original_price',
	    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
	    		},
	    		{
	    			fieldLabel :'优惠价格',
	    			name :'favorable_price',
	    			id :'up_favorable_price',
	    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
	    		},
	    		{
	    			fieldLabel :'运费',
	    			name :'freight',
	    			id :'up_freight',
	    			regex: /^([1-9]\d{0,9}|0)([.]?|(\.\d{1,2})?)$/,
        			emptyText:'0.00',
	    		},
	    		new Ext.form.TextArea( {
	    			fieldLabel :"备注",
	    			id :'up_remark',
	    			name :"remark",
	    			labelSeparator :":",
	    			regex: /^.{0,150}$/,
	    			emptyText:'不能超过150个字符'
	    		})
	    	]
	    });
	
	//弹窗_修改订单
    var updateform_lease_order = new Ext.Window({
    	id : 'updateform_win',
    	title : '修改订单',
    	modal : true,
    	closeAction : 'hide',
    	autoScroll : true,
    	height : 396,
    	width : 460,
    	autoShow : true,
    	buttons : [ 
    		{
    			text : '保存',
    			id : 'lease_order_update',
    			handler : function() {
    				if (updateform.form.isValid()) {	//表单验证
    					updateform.form.submit( {
    						waitTitle :'提示',
    						waitMsg :'正在提交数据，请稍候...',
    						method :'POST',
    						url : webPath + 'mgr/lease_addLeaseOrder.action',
    						success : function(form, action) {
    							updateform_lease_order.hide();
    							reloadData();
    						},
    						failure : function(form, action) {
    							updateform_lease_order.hide();
    							updateform.form.reset();
    						}
    					});
    				}
    			}
    		},
    		{
    			text : '重置',
    			handler : function() {
    				updateform.form.reset();
    			}
    		},
    		{
    			text : '取消',
    			handler : function() {
    				updateform.form.reset();
    				updateform_lease_order.hide();
    			}
    		}
    	]
    });
    updateform_lease_order.add(updateform);
    
    //----------------↑修改--------------------------------
	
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
			renderTo : 'lease_order_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    reloadData();
});
