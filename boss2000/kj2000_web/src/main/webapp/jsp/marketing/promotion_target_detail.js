var winwidth = 450; // 增加或修改窗体宽度
var target_id = '';
var activity_name = '';
var target_name = '';
var c_width = '';
var c_height = '';
var addName = '';

var button_width = 150;
var page_size ='99';

var rowcnt  = 0;		//是否选择了活动

var c_hierarchy = '';	//公司的阶级码hierarchy
var ne_hierarchy= '';	//设备的阶级码hierarchy
var companyId = '';		//选中的公司id
var companyName = '';	//选中的公司name
var sd = [['1', '1'], ['2', '2']];
var ne_store_arr = [];
var searchValue_org='';

//**************所有设备数据***************
var ne_store = new Ext.data.Store({ 
	fields : ['ne_id', 'ne_no','hierarchy'], 
	baseParams:{keyvalue:'validstatus'},
	proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'mgr/commandPay_findNeByCompanyId.action'}),
	reader: new Ext.data.JsonReader({root:'data'},['ne_id','ne_no','hierarchy'])
});

//ne_store.load({
//	params : {start :0,limit :page_size}
//}); 
//**************所有设备数据***************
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

//**************布局中间：开始***************rule_type, res_id, name, target_type，sn
//布局中间：列表数据源
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findTargetDetailByTargetId.action'
	}),
	reader : new Ext.data.JsonReader(
		{
			root : 'data',
			totalProperty : 'totalCount'
		}, 
		[
			{
				name : 'name'
			},
			{
				name : 'sn'
			},
			{
				name : 'target_type'
			},
			{
				name : 'res_id'
			},
			{
				name : 'rule_type'
			},
			{
				name : 'enable_status'
			}
		]
	)
});

//多选框
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : true
});
//布局中间：展示结构
var checkModelForChoice_car = new Ext.grid.ColumnModel([
	selectModelForChoice_car, 
	{ 
		header : "对象id（隐藏）",
		width : 150,
		hidden:true,
		dataIndex : 'res_id'
	},
	{
		header : "组织名称",
		width : 200,
		dataIndex : 'name'
	}, 
	{
		header : "设备sn码",
		width : 140,
		dataIndex : 'sn'
	}, 
	{
		header : "对象类型",
		width : 100,
		dataIndex : 'target_type',
		renderer:target_type_renderer
	},
	{
		header : "开启/关闭",
		width : 100,
		dataIndex : 'enable_status',
		renderer:activity_type_renderer		// 0禁用：1使能
	},
//	{
//		header : "创建时间",
//		width : 160,
//		dataIndex : 'create_date',
//		renderer: function(val) {
//			if(val){
//				 return new Date(val.time).format("Y-m-d H:i:s");
//			}
//		   return '';
//		},
//	},
]);

//布局中间：框架
var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm:selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	store : choiceStore_car,
	tbar : [
		{
		xtype: 'buttongroup',  
        columns: 19,   
        floatable:true,  
        defaults: {  
            scale: 'small'  
        }, 
        items:[
//            new Ext.form.Label({
//  				text : '组织名称 :'
//  			}),
  			new Ext.form.TextField({
  				id : "company_name_s",
  				width : 140,
  				emptyText : '组织名称'
  			}), 
//  	        new Ext.form.Label({
//  				text : ' 别名/SN码:',
//  			}),
  			new Ext.form.TextField({
  				id : "ne_no_s",
  				width : 140,
  				emptyText : 'SN码'
  			}), 
			{
  				text : '查询',	
  				iconCls :'silk-add',
  				handler : function() {
					var company_name = Ext.getCmp("company_name_s").getValue();
					var ne_no = Ext.getCmp("ne_no_s").getValue();
					choiceStore_car.baseParams={
						'target_id' : target_id,
						'company_name':company_name,
						'ne_no':ne_no
					};
					choiceStore_car.load({});
			   }
  			},
  			{
  				text : '重置',
  				iconCls :'silk-add',
  				handler : function() {
  					resetForm();
//  					choiceStore_car.baseParams={
//  							target_id : target_id
//  						};
//					choiceStore_car.load({});
  				}
  			}
            ]
		}],
		//附加按钮区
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
//…………………………………………………………………………………以下为附加按钮区……………………………………………………………id还没改………………………………………………
//设为默认按钮
var def_btn=new Ext.Button({
	text : '设为默认',
	id:'tar_def',
	iconCls :'silk-application-edit',
	id : 'make_default',
	handler : function(item) {
		if (target_id != null && target_id != "") {
			Ext.Ajax.request({
				url : webPath + 'mgr/promotion_setTgDefaultDetailFromTgDetail.action',
				params : {'target_id':target_id},
				success : function(request,options) {
					var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
					Ext.Msg.alert('提示',json.msg,function(){
						//重新加载页面
						choiceStore_car.baseParams={
							target_id : target_id,
							start : 0,
							limit : page_size
						};
						choiceStore_car.load({});
					});
				}
			});
		} else {
			Ext.Msg.alert('警告', '请选择活动！');
		}
	}
});
//删除按钮
var del_btn=new Ext.Button({
	text : '删除',
	id:'tar_del',
	iconCls :'silk-delete',
	handler : function(item) {
		 if(selectModelForChoice_car.hasSelection()){
			 var record = selectModelForChoice_car.getSelections()[0];
			 var target_detail_id = record.json.target_detail_id;
			 Ext.Msg.confirm('删除确认','是否删除所选？',function(button) {
				 if (button == 'yes') {
					 Ext.Ajax.request({
						 url : webPath + 'mgr/promotion_delTarDetByTarDetId.action',
						 params : {'target_detail_id':target_detail_id},
						 success : function(request,options) {
							 var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
							 Ext.Msg.alert('提示',json.msg,function(){
								//重新加载页面
								choiceStore_car.baseParams={
									target_id : target_id,
									start : 0,
									limit : page_size
								};
								choiceStore_car.load({});
							});
						}
					});
				}
			})
		}else{
			Ext.Msg.alert('警告', '请先选择数据！');
		}
	}
});
//新增按钮
var add_btn=new Ext.Button({
	text : '新增',
	id:'tar_add',
	iconCls :'silk-add',
	handler : function(item) {
		reverse_form_teminal.form.reset();
		Ext.getCmp("ne").clearValue();
		if(rowcnt == 0){
			Ext.MessageBox.alert("提示","未选择活动.");
		}else{
			if(target_id == ''){
				Ext.MessageBox.alert("提示","请先给活动分配规则.");
			}else{
				//重置表单
				reverse_form_teminal.form.reset();
				
				Ext.getCmp("ne").clearValue();
				Ext.getCmp("ne").setValue("");
				Ext.getCmp("company").setValue(' ');
				
				//起始，设置两个下拉框为不可用状态
				Ext.getCmp("ne").setDisabled(true);
				Ext.getCmp("company").setDisabled(false);
				
				//起始，将数据 设置进新增表单内
				Ext.getCmp("a_target_id").setValue(target_id);
				Ext.getCmp("a_target_name").setValue(target_name);
				
				Ext.getCmp("a_arrNeNo").setReadOnly(true);
				
				reverse_window_teminal.show();
			}
		}
	}
});
//开启/关闭
var cha_btn=new Ext.Button({
	text : '开启/关闭',
	id:'tar_cha',
	iconCls :'silk-application-edit',
	handler : function(item) {
		if(selectModelForChoice_car.hasSelection()){
			var record = selectModelForChoice_car.getSelections()[0];
			var target_detail_id = record.json.target_detail_id;
			var enable_status = record.get("enable_status");
			if(enable_status == 1){
				Ext.Msg.confirm('禁止确认','是否禁止所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/promotion_updateTgDetailStatusById.action',
							params : {'target_detail_id':target_detail_id,"enable_status":0},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								choiceStore_car.baseParams={
										target_id : target_id,
										start : 0,
										limit : page_size
									};
								choiceStore_car.load({});
							}
						});
					}
				})
			}else{
				Ext.Msg.confirm('激活确认','是否激活所选？',function(button) {
					if (button == 'yes') {
						Ext.Ajax.request({
							url : webPath + 'mgr/promotion_updateTgDetailStatusById.action',
							params : {'target_detail_id':target_detail_id,"enable_status":1},
							success : function(request,options) {
								var json = Ext.util.JSON.decode(request.responseText);//取出数据中的json数据
								Ext.Msg.alert('提示',json.msg);
								choiceStore_car.baseParams={
										target_id : target_id,
										start : 0,
										limit : page_size
									};
								choiceStore_car.load({});
							}
						});
					}
				})
			}
		}else{
			Ext.Msg.alert('警告', '请先选择数据！');
		}
	}
});
//附加按钮总调度
var tbar_btn =  new Ext.Toolbar({  
	autoDestroy :false,
	enableOverflow:true,
	items: [
		'-',
		add_btn,
		del_btn,
		def_btn,
		cha_btn
	]  
}); 
//…………………………………………………………………………………以上为附加按钮区……………………………………………………………id还没改………………………………………………
//**************布局中间：结束***************

//==============布局左侧：开始===============
//布局左侧：活动数据源
var choiceStore_ac = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/promotion_findAcNameAndTaId.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data'
	}, [ {
		name : 'target_id'
	},{
		name : 'target_name'
	},{
		name : 'activity_name'
	}]),
});
//执行加载
choiceStore_ac.load({});
//布局左侧：展示结构
var checkModelForChoice_ac = new Ext.grid.ColumnModel([
	//序号
	new Ext.grid.RowNumberer(),
	{
		header : "规则模板target_id",	
		width : 150,
		hidden : true,
		dataIndex : 'target_id'
	},
	{
		header : "规则模板名称",	
		width : 150,
		hidden : true,
		dataIndex : 'target_name'
	},
	{
	   	header : "活动名称",
	   	width : 420,
	   	dataIndex : 'activity_name'
	}
]);
//布局左侧：框架
var choiceTable_ac = new Ext.grid.GridPanel({
	id : 'choiceTable',
	height : c_height,
	cm : checkModelForChoice_ac,
	autoSrcoll : true,
	viewConfig : {
		forceFit : true
	},
	store : choiceStore_ac,
	tbar : [
		'-',
		new Ext.form.TextField({
			id : "s_activity_name",
			width : 140,
			emptyText : '活动名称'
		}),
		'-',
		{  
			icon :  webPath + 'img/icon/search_icon.jpg',
			tooltip: '查找',  
			handler : function() {  
				choiceStore_ac.baseParams={
						activity_name : Ext.getCmp("s_activity_name").getValue()
				};
				choiceStore_ac.load({});
			}  
		},
		{  
			icon :  webPath + 'img/icon/reload.png',
			tooltip: '重置',  
			handler : function() {  
				Ext.getCmp("s_activity_name").setValue("")
				choiceStore_ac.baseParams={
						activity_name : Ext.getCmp("s_activity_name").getValue()
				};
				choiceStore_ac.load({});
			}  
		}]
});
//设置默认选中，并展示
choiceTable_ac.store.on({
	load:function(){ 
		setTimeout(
			function(){
				//设置默认选中，但是不触发点击
				choiceTable_ac.getSelectionModel().selectRow(0);
				//设置假装是否选中
				rowcnt = 1;
				//获得默认选中项的target_id
				target_id = choiceTable_ac.getSelectionModel().selections.items[0].data.target_id;
				target_name = choiceTable_ac.getSelectionModel().selections.items[0].data.target_name;
				//根据target_id，查询并展示默认选中
				choiceStore_car.baseParams={
						target_id : target_id,
						start : 0,
						limit : page_size
					};
				choiceStore_car.load({});
			},
			500
		);
	}
});

//布局左侧：数据的点击事件
choiceTable_ac.addListener("rowclick", function(row, rowIndex, e) {
	var selArray = 	choiceTable_ac.getSelectionModel().getSelections();
	rowcnt = selArray.length; 
	//获得选中的那条活动>>活动名+target_id
	target_id = selArray[0].get('target_id');
	target_name = selArray[0].get('target_name');
	//target_id用于<增加表单>
	//..
	if(rowcnt == 1){
		//跳往：布局中间
		choiceStore_car.baseParams={
			target_id : target_id,
			start : 0,
			limit : page_size
		};
		choiceStore_car.load({});
	}
});
//=================布局左侧：结束====================

//调度者
Ext.onReady(function() {
 	var viewSizeObj = Ext.getBody().getViewSize();
 	c_width = viewSizeObj.width;
 	c_height = viewSizeObj.height;
	Ext.QuickTips.init();	
	var carMgrPanel = new Ext.Panel({
		renderTo : 'promotion_target_detail',
		width : 'auto',
		height : c_height,
		layout : 'border',
		items : [ 
			{region : 'west',
				collapsed : false,
				collapsible : true,
				split:true,
				width : 220,
				layout : 'fit',
				items : [choiceTable_ac]
			}, 
			{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ,
		]
	});
	initButton();
	checkResource();
});
//----------------------------以下是新增测试-------------------------
//表单——新增
var reverse_form_teminal = new Ext.FormPanel({
	id : 'reverse-form-teminal',
	formid : 'reverseformteminal',
	labelWidth : 100,
	method : 'POST',
	labelAlign : 'left',
	allowBlank : false,
	bodyStyle : 'padding: 5px 5px 0',
	frame:true,
	width:'auto',
	height:'auto',
	border:false,
	defaults : {
		anchor :'0',
		width :90
	},
	autowidth: 'true',
	autoHeight:'true',
	defaultType :'textfield',
	buttonAlign : 'left',
	items : [
		{
//			fieldLabel :'target_id',
			id :'a_target_id',
			name :'target_id',
			hidden:true,
			allowBlank :false
		},
		{
			fieldLabel :'参与规则',
			id :'a_target_name',
			name :'target_name',
			readOnly:true,
			allowBlank :false,
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		},
		new Ext.form.TextArea( {
			fieldLabel :'适用范围',
			id :'a_arrNeNo',
			height :60,
			labelSeparator :":",
			allowBlank : false,
			emptyText:"批量添加时，可手动输入设备号，以逗号隔开（区分大小写）"
		}),
		new Ext.form.RadioGroup({
			id:'a_target_type',
			fieldLabel: '参与类型',
			width: 'auto',
			items: [
				{
					name: 'target_type',
					inputValue: '1',
					id:'k1',
					width: 30,
//					width: 'auto',
					checked:true,
					boxLabel: '组织',
					handler:function(){
						if(this.checked){
							Ext.getCmp("a_arrNeNo").setReadOnly(true);
							Ext.getCmp("a_arrNeNo").setValue();
							//重置选项为空
							Ext.getCmp("ne").setValue('');
							Ext.getCmp("ne").setDisabled(true);
							Ext.getCmp("ne_hierarchy").setDisabled(true);
							
							Ext.getCmp("company").setValue(' ');
							Ext.getCmp("company").setDisabled(false);
							Ext.getCmp("c_hierarchy").setDisabled(false);
						}
					}
				}, 
				{
					name: 'target_type',
					inputValue: '2',
					width: 30,
//					width: 'auto',
					boxLabel: '设备',
					handler:function(){
						if(this.checked){
							Ext.getCmp("ne").clearValue();
							Ext.getCmp("ne").setValue();
							Ext.getCmp("a_arrNeNo").setReadOnly(false);
							Ext.getCmp("a_arrNeNo").setValue();
							//重置选项为空
							Ext.getCmp("company").setValue(' ');
							Ext.getCmp("company").setDisabled(false);
							
							Ext.getCmp("ne").clearValue();
							Ext.getCmp("ne").setValue();
							Ext.getCmp("ne").setDisabled(false);
							Ext.getCmp("c_hierarchy").setDisabled(true);
							
							ne_store.removeAll();
						}
					}
				},
				
				]
		}),
		{	
			xtype : 'combotree',
            id : 'company',
            fieldLabel : '目标组织',
            hiddenName : 'c_res_id', 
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
        	       Ext.getCmp('monite_search_can').getRootNode().reload();
                   }  
                  },'-',{
                  text:'查找',
		              icon :  webPath + 'img/icon/search_icon.jpg',
		              tooltip: '搜索',
		             handler: function(){
                //  var searchValue =Ext.getCmp("monite_search_number1").getValue().trim();
				// var treepand=Ext.getCmp('monite_search_can');
              	//     treepand.getLoader().baseParams.tree_search= 'search';
              	//     treepand.getLoader().baseParams.company_name= searchValue;
              	//   	treepand.getRootNode().reload();
              	//   	treepand.getLoader().baseParams.tree_search= '';
              	//   	treepand.expandAll();
                     searchValue_org_1 =Ext.getCmp("monite_search_number1").getValue().trim();

                     var searTreePanel = Ext.getCmp("monite_search_can");

                     searTreePanel.expandAll();
                     buffer:100;
                     searchtree1.delay(2700);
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
            	'beforeselect': function(comboxtree,newNode,oldNode){
            		
            	},   
            	'select': function(comboxtree,newNode,oldNode){//选择树结点设值之后的事件   
            		var frm = Ext.getCmp("reverse-form-teminal").getForm(); 
                    frm.findField('c_res_id').setValue(newNode.id);
                },   
                //选择树结点设值之后，并当新值和旧值不相等时的事件
                'afterchange': function(comboxtree,newNode,oldNode){},
                //监听下拉框展开事件
                /*,'expand':function(){
					Ext.getCmp('monite_search_number1').focus(true, true);
				}  */
                select : function(combo,record,index) {
                	//将设备的下拉显示，设置为空
                	Ext.getCmp("ne").clearValue();
//                	console.log(ne_store);
                	//活动公司id
					companyId = record.attributes.id;
					companyName = record.attributes.text;
					//获得选中的公司阶级id：c_hierarchy，并将其加入到新增表格中，作为参数传往后台
    				Ext.getCmp("c_hierarchy").setValue(record.attributes.c_hierarchy);
    				ne_store.load({
    					params : {companyId:companyId}
    				});
    				
    				var a_target_type = Ext.getCmp("a_target_type").getValue().inputValue;
    				if(a_target_type == 1){
    					Ext.getCmp("a_arrNeNo").setValue(companyName);
    				}
                }
            }
		},
//		new Ext.form.ComboBox( {
//			id :'ne',
//			width :150,
//			fieldLabel :'目标设备',
////			xtype:'combo',
//			hiddenName :'n_res_id',
////			anchor:'100%',
//			emptyText:"请选择",
//			mode :'local',
//			store :ne_store,
//			triggerAction :'all',
//			valueField :'ne_id',
//			displayField :'ne_no',
//			allowBlank :true,
//			editable :true,
//			listeners: {
//				select : function(combo,record,index) {
////					console.log(record);
////					console.log(combo);
////					console.log(index);
////					将store数据回显到targform表单中
////					targform.getForm().loadRecord(record);
//					
//					//获得选中设备的阶级码，并将其加入到新增表格中，作为参数传往后台
//					Ext.getCmp("ne_hierarchy").setValue(record.data.hierarchy);
//				}
//			}
//		}),
		{
			id :'res_id',
			name :'n_res_id',
			hidden:true,
			allowBlank :true
		},
		{
			xtype: 'combo',
		    fieldLabel:'选择设备',
		    id:'ne',
		    name:'multiselect',
		    store:ne_store,
		    valueField:'ne_id',
		    displayField:'ne_no',
		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
		    mode:'local',
		    triggerAction:'all',
		    frame:true,
		    typeAhead: true,
		    allowBlank : true,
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
		           
		            if(strvalue.length!=0){
		            	Ext.getCmp("a_arrNeNo").setReadOnly(true);
		            }else{
		            	Ext.getCmp("a_arrNeNo").setReadOnly(false);
		            }
		            
		        	Ext.getCmp("res_id").setValue(strvalue);//讲选中的设备的ne_id动态的添加进a_neId框中，用以传往后台
		        	Ext.getCmp("a_arrNeNo").setValue(str);	//讲选中的设备的ne_no动态的添加进a_arrNeNo框中，用以给用户前台展示
		        }
		    },
		},
		new Ext.form.RadioGroup({
			fieldLabel: '开启状态',
			width: 100,
			items: [
				{
					name: 'enable_status',
					inputValue: '0',
					id:'es1',
					boxLabel: '禁止',
				}, 
				{
					name: 'enable_status',
					inputValue: '1',
					boxLabel: '使能',
					checked: true  
				}
			]
		}),
		{
//			fieldLabel :'c_hierarchy',
			id :'c_hierarchy',
			name :'c_hierarchy',
			hidden:true,
			allowBlank :true
		},
		{
//			fieldLabel :'ne_hierarchy',
			id :'ne_hierarchy',
			name :'ne_hierarchy',
			hidden:true,
			allowBlank :true
		}
	]
});
//弹窗——新增
var reverse_window_teminal = new Ext.Window({
	title : '新增',
	modal : true,
	closeAction : 'hide',
	autoScroll :true,
	height : 320,
	width : 465,
	layout:'fit',
	autoShow : true,
	buttons : [{
		text : '保存',
		id : 'addAcRule',
		handler : function() {
			var kk = Ext.getCmp('company').getValue();
			if(kk != null && kk != " "){
				//表单验证通过
				if (reverse_form_teminal.form.isValid()) {
					reverse_form_teminal.form.submit({
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						url : webPath + 'mgr/promotion_addTargetDetail.action',
						success : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag, function() {
								Ext.getCmp('ptb').doRefresh();
								reverse_window_teminal.hide();
								reverse_form_teminal.form.reset();
							});
						},
						failure : function(form, action) {
							var flag = action.result.msg;
							Ext.Msg.alert('提示', flag);
						}
					});
				}
			}else{
				Ext.Msg.alert('提示', "目标组织为必选项");
			}
		}
	},
	{
		text : '重置',
		handler : function() {
			reverse_form_teminal.form.reset();
		}
	},
	{
		text : '取消',
		handler : function() {
			reverse_form_teminal.form.reset();
			reverse_window_teminal.hide();
		}
	}]
});
//将表单内容添加进弹窗中
reverse_window_teminal.add(reverse_form_teminal);
//----------------------------以上新增-------------------------
var searchtree1 = new Ext.util.DelayedTask(function(){
    Ext.getCmp("monite_search_number1").filter.filter(searchValue_org_1);
});
//重置查询条件
function resetForm(){
	Ext.getCmp("company_name_s").setValue();
	Ext.getCmp("ne_no_s").setValue();
}
//按钮权限
function initButton(){
	var tar_add = Ext.getCmp("tar_add");
	var tar_del = Ext.getCmp("tar_del");
	var tar_def = Ext.getCmp("tar_def");
	var tar_cha = Ext.getCmp("tar_cha");
	
	if(tar_add){tar_add.hide();};
	if(tar_del){tar_del.hide();};
	if(tar_def){tar_def.hide();};
	if(tar_cha){tar_cha.hide();};
}
//判断权限
function checkResource(){
	Ext.Ajax.request({
		url : webPath + 'plat/platResource_findResourceSys.action?resourcePUrl=promotion_target_detail.jsp',
		success : function(response, options) {
			var btnresponseArray = Ext.util.JSON.decode(response.responseText);
			var btnjsondata = btnresponseArray.data;
	        var btnlength =  btnjsondata.length;
//	        console.log(btnjsondata);
	        if(btnlength >0){
	        	for (var j = 0;j < btnlength ;j++) {
	        		var btn = btnjsondata[j];
//	        		console.log(btn);
	        		var btnUrl = btn.resourceurl;
	        		if(!btnUrl){
	        			continue;
	        		};
	        		var btn_ext =  Ext.getCmp(btnUrl);
//	        		console.log(btn_ext);
	        		if(btn_ext){
	        			btn_ext.show();
	        		}
	        	}
	        }
		}
	});
}