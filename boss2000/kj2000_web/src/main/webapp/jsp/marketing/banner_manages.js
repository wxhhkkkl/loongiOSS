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

//表——单独设置最后列：详情及关联设备
var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
	if(record.data.enable_status == 0){
		abnt = "开启";
	}else{
		abnt = "关闭";
	}
	return	'<a href="javascript:void(0)" onclick="status_on_off(\'' 
				+ record.data.enable_status + '\', \'' 
				+ record.data.banner_type + '\', \''
				+ record.data.banner_id + '\')">'+abnt+'</a>'
				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:void(0)" onclick="banner_open(\'' 
				+ record.data.banner_name + '\', \''
				+ record.data.enable_status + '\', \''
				+ record.data.banner_id + '\')">适用范围</a>';
};


var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/commandPay_findBannerList.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
			{
				name : 'banner_id'
			}, 
			{
				name : 'banner_name'
			}, {
				name : 'banner_type'//广告条类型 1：广告  2：年卡入口
			}, 
			{
				name : 'enable_status'//使能状态  0:禁止 1:使能
			}, 
			{
				name : 'banner_img'
			}, 
			{
				name : 'banner_url'
			}, {
				name : 'banner_detail'
			}, {
				name : 'username'	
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
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
			selectModelForChoice_org,
//			selectModelForChoice_stat,
				{ 
		  		header: "广告图片",
		  		dataIndex:"images",
		  		width:300,
		  		 renderer : function(value,record,cellmeta,rowIndex,columnIndex,store) {
		  			var banner_img = cellmeta.json.banner_img;
		  		    return "<img src='"+banner_img+"'  width='100%' height='80px' />";
		  		  },
		  		  sortable : true
		  		 },
		  		 {
			          		header : "广告ID",
			          		width : 80,
			          		hidden:true,
			          		dataIndex : 'banner_id',
			          	}, 
			          	{
			          		header : "广告名称",
			          		width : 120,
			          		dataIndex : 'banner_name',
			          	}, 
			          	{
			          		header : "广告类型",
			          		width : 100,
			          		renderer:banner_type_renderer,
			          		dataIndex : 'banner_type'
			          	},
			          	{
			          		header : "状态",
			          		width : 120,
			          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
			          			var enable_status = cellmeta.json.enable_status;
			          			if(enable_status == 0){
			          				return '作废';
			          			}else{
			          				return '可用';
			          			};
			          			return value;
			          		},
			          		dataIndex : 'enable_status',
			          	}, 
			          	{
			          		header : "广告图片URL",
			          		width : 60,
			          		hidden:true,
			          		dataIndex : 'banner_img',
			          	}, 
			          	{
			          		header : "广告描述",
			          		width : 225,
			          		dataIndex : 'banner_detail'
			          	}, 
			          	{
			          		header : "广告链接",
			          		width : 180,
			          		dataIndex : 'banner_url',

			          	    renderer:function(value, meta, record) {

			          	       meta.attr ='style="white-space:normal;"'; //实现自动换行功能

			          	       return value;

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

			          	       meta.attr ='style="white-space:normal;"'; //实现自动换行功能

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
					 id : "banner_name_s",
					 width : 150,
					 emptyText : '广告名称',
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
					 emptyText : 'SN精准定位广告',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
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
								addForm_command.form.reset();
								addWindow_command.show();
							}
						},'-',{
							text : '修改',
							iconCls :'silk-add',
							handler : function(item) {
								var selArray = selectModelForChoice_org.getSelections();
								if (selArray.length == 1) {
									var record=selectModelForChoice_org.getSelections()[0];
									var data = record.data;
									var banner_name= data.banner_name;
									var banner_type= data.banner_type;
									var banner_url= data.banner_url;
									var banner_detail= data.banner_detail;
									var remark= data.remark;
									var banner_id= data.banner_id;
									banner_win.init(selectModelForChoice_org.getSelected());
									Ext.getCmp("updForm").getForm().loadRecord(selectModelForChoice_org.getSelected());
									/*Ext.getCmp("u_banner_name").setValue(banner_name);
									Ext.getCmp("u_banner_type").setValue(banner_type);
									Ext.getCmp("u_banner_detail").setValue(banner_detail);
									Ext.getCmp("u_banner_url").setValue(banner_url);
									Ext.getCmp("u_remark").setValue(remark);*/
									Ext.getCmp("U_u_banner_type").setValue(banner_type);
									Ext.getCmp("u_banner_id").setValue(banner_id);
									banner_win.show();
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
									var banner_id = record.get("banner_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
	                                    if (btn == 'yes') {
	                                        Ext.Ajax.request({
	                                            url: webPath + 'mgr/profit_delBannerById.action',
	                                            params: {'banner_id': banner_id},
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
								var url =  webPath + 'mgr/commandPay_findBannerListDC.action?';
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
		var banner_name = Ext.getCmp("banner_name_s").getValue();
//		var enable_status = Ext.getCmp("enable_status_s").getValue();
		console.log(Ext.getCmp("ne_no_s").getValue());
		choiceStore_stat.baseParams={
				'banner_name' : banner_name,
//				'enable_status' : enable_status,
				'ne_no':Ext.getCmp("ne_no_s").getValue(),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      };
	
    //重置
  	function resetForm(){
  		Ext.getCmp("banner_name_s").setValue();
  		Ext.getCmp("enable_status_s").setValue();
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
  	items : [
  		 {
  			fieldLabel :'广告名称',
  			name :'banner_name',
  			id :'a_ba',
  		},
  		new Ext.form.ComboBox({
			id : 'banner_type_a',
			lazyInit :true,
//			store : new Ext.data.SimpleStore({
//				fields : [ 'id', 'name' ],
//				data : getBannerTypeData()
//			}),
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : [[ '2', '年卡入口' ],[ '3', '康浩云APP弹窗' ] ]
			}),
			editable : false,
			labelWidth : 80,
			hiddenName : 'banner_type',
			fieldLabel : '广告类型',
			width : 100,
			displayField : "name",
			valueField : "id",
			mode : "local",
			emptyText : "",
			triggerAction : "all",
		}),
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
  			fieldLabel :"广告超链接",
  			id :'a_banner_url',
  			name :"banner_url",
  			labelSeparator :":"
  		}),
		new Ext.form.TextArea( {
  			height :60,
  			fieldLabel :"广告描述",
  			id :'a_banner_detail',
  			name :"banner_detail",
  		}),
  		{	
  			fieldLabel :'左侧树点击的公司的id',
  			id :'company_id',
  			name :'left_company_id',
  			allowBlank :false,
  			hidden:true,
  			hideLabel:true
  		},
  		new Ext.form.RadioGroup({
  			fieldLabel: '适用范围类型',
  			id:'b_target_type',
  			width: 'auto',
  			items: [
  				{
  					name: 'res_type',
  					inputValue: '1',
  					id:'bcom',
  					width: 30,
  					checked:true,
  					boxLabel: '组织',
  					handler:function(){
  						if(this.checked){
  							//重置选项为空
  							Ext.getCmp("bne").setValue();
  							Ext.getCmp("bne").setDisabled(true);

  							Ext.getCmp("bcompany").setValue();
  					//		Ext.getCmp("company").setValue(car_company_name);
  							
  							
  							Ext.getCmp("b_neId").setValue();
  					//		Ext.getCmp("b_arrNeNo").setValue(car_company_name);
  							Ext.getCmp("b_arrNeNo").setReadOnly(true);
  						}
  					}
  				}, 
  				{
  					name: 'res_type',
  					inputValue: '2',
  					width: 30,
  					boxLabel: '设备',
  					handler:function(){
  						if(this.checked){
//  							Ext.getCmp("company").setDisabled(true);	//点击设备,公司下拉可用
  							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
  						//	Ext.getCmp("company").setValue(l_company_name);
  					//		Ext.getCmp("company_id").setValue(l_company_id);
  							//点击设备,设备下拉可用并将显示清空
  							Ext.getCmp("bne").setValue();
  							Ext.getCmp("bne").setDisabled(false);
  							Ext.getCmp("company_id").setValue("1");
  							Ext.getCmp("b_arrNeNo").setValue();	//清空展示框
  							Ext.getCmp("b_arrNeNo").setReadOnly(false);
  							//重新加载设备
  	                	//	ne_store.baseParams.companyId=l_company_id;
  	    					ne_store.load({});
  						}
  					}
  				},
  			]
  		}),
  		new Ext.form.TextArea( {
  			fieldLabel :'适用范围',
  			height :60,
  			id :'b_arrNeNo',
  			labelSeparator :":",
  			allowBlank : false,
  			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
  		}),
  		{	
			xtype : 'combotree',
			id : 'bcompany',
			fieldLabel : '选择组织',
			hiddenName : 'company_id', 
			valueField :'company_id',
			blankText : '请选择目标组织',
			displayField :'company_name',
			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
//			allowBlank : false,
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
				
				var a_target_type = Ext.getCmp("b_target_type").getValue().inputValue;
				if(a_target_type == 1){
					Ext.getCmp("b_arrNeNo").setValue(record.attributes.text);
				}else{
					//重新加载设备
					ne_store.baseParams.companyId=left_company_id;
					ne_store.load({});
				}
          	}
          }
		},  
		
		
  		{
  			xtype: 'combo',
  		    fieldLabel:'选择设备',
  		    id:'bne',
  		    name:'look',
  		    store:ne_store,
  		    valueField:'ne_id',
  		    displayField:'ne_no',
  		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
  		    mode:'local',
  		    triggerAction:'all',
  		    frame:true,
  		    typeAhead: true,
//  		    allowBlank : false,
  		    selectOnFocus:true,
  		    allowBlank : true,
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
  		            	Ext.getCmp("b_arrNeNo").setReadOnly(true);
  		            }else{
  		            	Ext.getCmp("b_arrNeNo").setReadOnly(false);
  		            }
  		            
  		        	Ext.getCmp("b_neId").setValue(strvalue);	//讲选中的设备的ne_id动态的添加进b_neId框中，用以传往后台
  		        	Ext.getCmp("b_arrNeNo").setValue(str);		//讲选中的设备的ne_no动态的添加进b_arrNeNo框中，用以给用户前台展示
  		        }
  		    }
  		},
  		{	
  			fieldLabel :'选中的设备的id数组',
  			id :'b_neId',
  			name :'ne_Wid',
  			hidden:true,
  			hideLabel:true,
  			readOnly : true,
  			allowBlank : true
  		},new Ext.form.CheckboxGroup({
  			fieldLabel: '投放页面',
  			id:'b_banner_page',
  			name:"banner_page",
  			width: 'auto',
  			items: [
  			       {boxLabel: '报告首页', name: 'banner_page1', checked: true},
			    		        {boxLabel: '膳食建议', name: 'banner_page101'},
			    		        {boxLabel: '营养建议', name: 'banner_page102'},
			    		      {boxLabel: '运动建议', name: 'banner_page103'}
  			]
  		}),
  		new Ext.form.NumberField({
			fieldLabel:'投放页面位置',
			id:"b_banner_index",
			name:"banner_index",
			width:90,
			allowBlank:false,
			labelWidth:80,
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
	height : 396,
	width : 460,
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
						url : webPath + 'mgr/commandPay_addBannerMag.action',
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
//---------------------------------以上:新增--------------------------------------
	
  
	

	//适用范围
	function banner_open(banner_name,enable_status,banner_id){
		banner_res_win.init(banner_id,banner_name);
		banner_res_win.show();
	}
	
	//状态开关
	function status_on_off(enable_status,banner_type,banner_id){
		var estatus;
		if(enable_status == 1){
			estatus = 0;
		}else if(enable_status == 0){
			estatus = 1;
		}
		// 直接控制开关状态
		  Ext.Ajax.request({
              url: webPath + 'mgr/banner_updEnableStatus.action',
              params: {
					'enable_status':estatus,
					'id':banner_id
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
			renderTo : 'banner_manage'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
//	    voltage_nextPageType = 'search';
	    reloadData();
});
