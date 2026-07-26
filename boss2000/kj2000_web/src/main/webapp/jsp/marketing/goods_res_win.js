window.goods_res_win = {
	commandPayNeWin:null,
	init : function(goods_id,goods_name) {
		var cpd_store = new Ext.data.Store({
				proxy : new Ext.data.HttpProxy({
					method : 'POST',
					url : webPath + 'mgr/commandPay_findgoodsRelation.action'
				}),
				reader : new Ext.data.JsonReader({
					root : 'data',
					totalProperty : 'totalCount'
				},  [
				{
					name : 'goods_res_id'
				}, 
				{
					name : 'res_type'
				}, 
				{
					name : 'ne_no'
				}, {
					name : 'company_name'
				}, {
					name : 'necompany_name'
				}, {
					name : 'device_name'
				}, {
					name : 'original_price'
				}, {
					name : 'price'
				}, {
					name : 'max_use_count'
				}, {
					name : 'valid_duration'
				}, {
					name : 'enable_status'
				}, {
					name : 'username'
				}, {
					name : 'remark'
				}, {
					name : 'goods_id'
				}
				])
			});
//			Ext.grid.PageRowNumberer = Ext.extend(Ext.grid.RowNumberer, {
//				renderer : function(value, cellmeta, record, rowIndex, columnIndex, store) {
//					if(store.lastOptions.params!=null){
//						var pageindex=store.lastOptions.params.start;  
//						return pageindex + rowIndex + 1;  
//					} else {  
//						 return rowIndex + 1;  
//					}  
//				}
//			});
		var selectModelForChoice_goods = new Ext.grid.CheckboxSelectionModel({
			checkOnly : false,
			singleSelect : true
		});
			var cpd_columnMode = new Ext.grid.ColumnModel([
			selectModelForChoice_goods,
					 new Ext.grid.PageRowNumberer({
					    header:'序号',
					    width : 35
					 }),
					 {
		    			header : "适用范围类型",
		    			width : 120,
		    			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
		    				var res_type = cellmeta.json.res_type;
		    				if(res_type == 1){
		    					return '组织';
		    				}else{
		    					return '设备';
		    				};
		    			},
		    			dataIndex : 'res_type',
		    		},
		    		{
		    			header : "组织",
		    			width : 120,
		    			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
		    				var show = '';
		    				var ne_no = cellmeta.json.ne_no;
		    				if(ne_no == null){
		    					show = cellmeta.json.company_name;
		    				}else{
		    					show = cellmeta.json.necompany_name;
		    				}
		    				return show;
		    			},
		    			dataIndex : 'show',
		    		},
		    		{
		    			header : "goods_res_id",
		    			width : 120,
		    			dataIndex : 'goods_res_id',
		    			hidden : true
		    		},
					{
		    			header : "company_name",
		    			width : 120,
		    			dataIndex : 'company_name',
		    			hidden : true
		    		},
					{
		    			header : "necompany_name",
		    			width : 120,
		    			dataIndex : 'necompany_name',
		    			hidden : true
		    		},
					{
		    			header : "设备SN",
		    			width : 120,
		    			dataIndex : 'ne_no',
		    		},{
		    			header : "设备别名",
		    			width : 120,
		    			dataIndex : 'device_name',
		    		},{
		    			header : "原价",
		    			width : 70,
		    			dataIndex : 'original_price',
		    		},{
		    			header : "现价",
		    			width : 70,
		    			dataIndex : 'price',
		    		},{
		    			header : "最大使用数",
		    			width : 70,
		    			dataIndex : 'max_use_count',
		    		},{
		    			header : "有效天数",
		    			width : 70,
		    			dataIndex : 'valid_duration',
		    		},	{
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
		          	}, {
		    			header : "创建人",
		    			width : 120,
		    			dataIndex : 'username',
		    		},{
		    			header : "备注",
		    			width : 120,
		    			dataIndex : 'remark',
		    		},
		    		
		    		]);
			var cpd_grid = new Ext.grid.GridPanel({
						cm : cpd_columnMode,
						sm:selectModelForChoice_goods,
						viewConfig : {
							forceFit : false
						},
						store : cpd_store,
						tbar : [
						new Ext.form.TextField({
							 id : "ne_no_s",
							 width : 100,
							 emptyText : 'SN码',
							 listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),'-',
						new Ext.form.TextField({
							 id : "device_name_s",
							 width : 120,
							 emptyText : '别名',
							 listeners : {
									'blur' : function(field){
										field.setValue(field.getValue().trim());
									}
							},
						}),{
							text : '查询',
							id:'searchbtn1',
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
							text : '导出',
							id : 'command_export_relation',
							type : 'button',
							iconCls :'exporticon',
							handler : function(item) {
								var count=cpd_grid.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								var param = cpd_store.baseParams;
								param.goods_id = goods_id;
								var url =  webPath + 'mgr/commandPay_findgoodsRelationDC.action?';
								
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								
								
//								batch_no :batch_no;
//								var ne_no_s =  Ext.getCmp("ne_no_s").getValue();
//								var device_name_s =Ext.getCmp('device_name_s').getValue();
//								window.location.href =  webPath + 'mgr/commandPay_findNeRelationCommendDetailByDayDC.action?'
//								 + '&batch_no=' + batch_no
//								 + '&ne_no=' + ne_no_s
//								 + '&device_name=' + device_name_s;
							}
						},'-',{
							text : '新增',
							iconCls :'silk-add',
							handler : function() {
								addForm_res.form.reset();
								Ext.getCmp("r_goods_id").setValue(goods_id);
								addWindow_res.show();
							}
						},'-',{
							text : '修改',
							iconCls :'silk-add',
							handler : function(item) {
								var selArray = selectModelForChoice_goods.getSelections();
								if (selArray.length == 1) {
									var record=selectModelForChoice_goods.getSelections()[0];
									var data = record.data;
									var ne_no= data.ne_no;
									var company_name= data.company_name;
									var company_name= data.company_name;
									var flag='';
									updForm_res.form.reset();
									Ext.getCmp("updFormres").getForm().loadRecord(selectModelForChoice_goods.getSelected());
									Ext.getCmp("ucompany").setValue(company_name);
							//		Ext.getCmp("u_goods_id").setValue(goods_id);
						//			Ext.getCmp("r_u_target_type").setValue(res_type);
									Ext.getCmp("u_arrNeNo").setValue(ne_no);
									if(ne_no == null || ne_no == ""){
										Ext.getCmp("u_arrNeNo").setValue(company_name);
										Ext.getCmp("ucompany").setValue(company_name);
									}
								/*	Ext.getCmp("u_goods_index").setValue(goods_index);
									Ext.getCmp("ru_enable_status").setValue(enable_status);
									Ext.getCmp("ru_remark").setValue(remark);
									Ext.getCmp("br_original_price").setValue(original_price);
									Ext.getCmp("br_price").setValue(price);
									Ext.getCmp("br_valid_duration").setValue(valid_duration);
									Ext.getCmp("br_max_use_count").setValue(max_use_count);*/
									updWindow_res.show();
								} else {
									Ext.Msg.alert('警告', '请选择1条规则！');
								}
                                reloadData();
								
							}
						},'-',{
							text : '删除',
							iconCls :'silk-add',
							handler : function() {
								var selArray = selectModelForChoice_goods.getSelections();
								if (selArray.length == 1) {
									var record = selectModelForChoice_goods.getSelections()[0];
									var goods_res_id = record.get("goods_res_id");
                                    Ext.Msg.confirm('确认删除', '你确定删除该条记录?', function(btn) {
                                    if (btn == 'yes') {
                                        Ext.Ajax.request({
                                            url: webPath + 'mgr/profit_delgoodsResById.action',
                                            params: {'goods_res_id': goods_res_id},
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
						}],
						 bbar :new Ext.PagingToolbar({
								id :'ptb_cpd',
								pageSize : page_size,
								store :cpd_store,
								displayInfo :true,
								displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
								emptyMsg :"没有记录"
							})
					});

			function resetForm(){
				Ext.getCmp("ne_no_s").setValue();
				Ext.getCmp("device_name_s").setValue();
			}

			//---------------------------------以下:新增--------------------------------------
			  //表单_新增
			  var addForm_res = new Ext.FormPanel({
			  	id : 'addFormres',
			  	frame : true,
			  	formid : 'addresForm',
			  	height:'auto',
			  	width : 'auto',
			  	border:false,
			  	defaultType :'textfield',
			  	defaults : {
			  		anchor : '0',
			  		width : 400
			  	},
			  	items : [
			  		new Ext.form.RadioGroup({
			  			fieldLabel: '适用范围类型',
			  			id:'r_target_type',
			  			width: 'auto',
			  			items: [
			  				{
			  					name: 'res_type',
			  					inputValue: '1',
			  					id:'k1',
			  					width: 30,
			  					checked:true,
			  					boxLabel: '组织',
			  					handler:function(){
			  						if(this.checked){
			  							//重置选项为空
			  							Ext.getCmp("ne").setValue();
			  							Ext.getCmp("ne").setDisabled(true);
			  							Ext.getCmp("company").setValue();
			  					//		Ext.getCmp("company").setValue(car_company_name);
			  					//		Ext.getCmp("company_id").setValue(car_company_id);
			  							
			  							Ext.getCmp("r_neId").setValue();
			  					//		Ext.getCmp("r_arrNeNo").setValue(car_company_name);
			  							Ext.getCmp("r_arrNeNo").setReadOnly(true);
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
//			  							Ext.getCmp("company").setDisabled(true);	//点击设备,公司下拉可用
			  							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
			  						//	Ext.getCmp("company").setValue(l_company_name);
			  							Ext.getCmp("company_id").setValue("1");
			  							//点击设备,设备下拉可用并将显示清空
			  							Ext.getCmp("res_ne").setValue();
			  							Ext.getCmp("res_ne").setDisabled(false);

			  							Ext.getCmp("r_arrNeNo").setValue();	//清空展示框
			  							Ext.getCmp("r_arrNeNo").setReadOnly(false);
			  							//重新加载设备
			  	                	//	ne_store.baseParams.companyId=l_company_id;
			  	    					ne_store.load({});
			  						}
			  					}
			  				},
			  			]
			  		}),
			  		{	
			  			fieldLabel :'左侧树点击的公司的id',
			  			id :'company_id',
			  			name :'left_company_id',
			  			allowBlank :false,
			  			hidden:true,
			  			hideLabel:true,
			  		},
			  		new Ext.form.TextArea( {
			  			fieldLabel :'适用范围',
			  			height :60,
			  			id :'r_arrNeNo',
			  			labelSeparator :":",
			  			allowBlank : false,
			  			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
			  		}),
			  		{	
						xtype : 'combotree',
						id : 'company',
						fieldLabel : '选择组织',
						hiddenName : 'company_id', 
						valueField :'company_id',
						blankText : '请选择目标组织',
						displayField :'company_name',
						selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
//						allowBlank : false,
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
			          		var frm = Ext.getCmp("addFormres").getForm(); 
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
							
							var r_target_type = Ext.getCmp("r_target_type").getValue().inputValue;
							if(r_target_type == 1){
								Ext.getCmp("r_arrNeNo").setValue(record.attributes.text);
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
			  		    id:'res_ne',
			  		    name:'look',
			  		    store:ne_store,
			  		    valueField:'ne_id',
			  		    displayField:'ne_no',
			  		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
			  		    mode:'local',
			  		    triggerAction:'all',
			  		    frame:true,
			  		    typeAhead: true,
//			  		    allowBlank : false,
			  		    selectOnFocus:true,
			  		    allowBlank : true,
			  		    onSelect : function(record, index){
//			  		    	console.log(this);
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
			  		            	Ext.getCmp("r_arrNeNo").setReadOnly(true);
			  		            }else{
			  		            	Ext.getCmp("r_arrNeNo").setReadOnly(false);
			  		            }
			  		            
			  		        	Ext.getCmp("r_neId").setValue(strvalue);	//讲选中的设备的ne_id动态的添加进r_neId框中，用以传往后台
			  		        	Ext.getCmp("r_arrNeNo").setValue(str);		//讲选中的设备的ne_no动态的添加进r_arrNeNo框中，用以给用户前台展示
			  		        }
			  		    }
			  		},
			  		{	
			  			fieldLabel :'选中的设备的id数组',
			  			id :'r_neId',
			  			name :'ne_Wid',
			  			hidden:true,
			  			hideLabel:true,
			  			readOnly : true,
			  			allowBlank : true
			  		},new Ext.form.NumberField({
						fieldLabel:'原价 （元）',
						id:"r_original_price",
						name:"original_price",
						width:90,
						labelWidth:80,
					}),new Ext.form.NumberField({
						fieldLabel:'现价 （元）',
						id:"r_price",
						name:"price",
						width:90,
						labelWidth:80,
					}),new Ext.form.NumberField({
						fieldLabel:'最大使用数',
						id:"r_max_use_count",
						name:"max_use_count",
						width:90,
						labelWidth:80,
					}),new Ext.form.NumberField({
						fieldLabel:'有效天数',
						id:"r_valid_duration",
						name:"valid_duration",
						width:90,
						labelWidth:80,
					}),
					{
						fieldLabel:'ID',
						id:"r_goods_id",
						name:"goods_id",
						hidden:true,
			  			hideLabel:true,
			  			readOnly : true,
			  			allowBlank : true
					},
					new Ext.form.RadioGroup({
			  			fieldLabel: '商品状态',
			  			id:'r_enable_status',
			  			width: 'auto',
			  			items: [
			  				{
			  					name: 'enable_status',
			  					inputValue: '1',
			  					id:'r_e1',
			  					width: 30,
			  					checked:true,
			  					boxLabel: '开启',
			  					handler:function(){
			  						if(this.checked){
			  					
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
			  				},
			  			]
			  		}),	new Ext.form.TextArea( {
						height :60,
						fieldLabel :"备注",
						id :'a_remark',
						name :"remark",
						labelSeparator :":",
						regex: /^.{0,150}$/,
						regexText : '不能大于150个字符',
//						emptyText:'不能大于150个字符'
					})
			  	]
			  });

			//弹窗_新增
			var addWindow_res = new Ext.Window({
				id : 'addres_win',
				title : '适用范围新增',
				modal : true,
				closeAction : 'hide',
				autoScroll : true,
				height : 430,
				width : 550,
				autoShow : true,
				buttons : [ 
					{
						text : '保存',
						id : 'reverse_save',
						handler : function() {
							
							if (addForm_res.form.isValid()) {	//表单验证
								addForm_res.form.submit( {
									waitTitle :'提示',
									waitMsg :'正在提交数据，请稍候...',
									method :'POST',
									url : webPath + 'mgr/commandPay_addgoodsRes.action',
									success : function(form, action) {
										var msg  = action.result.msg;
										Ext.Msg.alert('提示',msg);
										addWindow_res.hide();
										reloadData();
									},
									failure : function(form, action) {
										var flag = action.result.msg;
										modiWindow.hide();
										modiform.form.reset();
										Ext.Msg.alert('提示', flag);
									}
								});
							}
						}
					},
					{
						text : '重置',
						handler : function() {
							addForm_res.form.reset();
						}
					},
					{
						text : '取消',
						handler : function() {
							addForm_res.form.reset();
							addWindow_res.hide();
						}
					}
				]
			});
			addWindow_res.add(addForm_res);
			//---------------------------------以上:新增--------------------------------------
				
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			//---------------------------------以下:修改--------------------------------------
			  //表单_修改
			  var updForm_res = new Ext.FormPanel({
			  	id : 'updFormres',
			  	frame : true,
			  	formid : 'updresForm',
			  	height:'auto',
			  	width : 'auto',
			  	border:false,
			  	defaultType :'textfield',
			  	defaults : {
			  		anchor : '0',
			  		width : 400
			  	},
			  	items : [
			  		new Ext.form.RadioGroup({
			  			fieldLabel: '适用范围类型',
			  			id:'r_u_target_type',
			  			name: 'res_type',
			  			disabled : true,
			  			width: 'auto',
			  			items: [
			  				{
			  					name: 'res_type',
			  					inputValue: '1',
			  					id:'ku',
			  					width: 30,
			  					checked:true,
			  					boxLabel: '组织',
			  					handler:function(){
			  						if(this.checked){
			  							//重置选项为空
			  					//		Ext.getCmp("ne").setValue();
			  					//		Ext.getCmp("ne").setDisabled(true);
			  					//		Ext.getCmp("company").setValue();
			  					//		Ext.getCmp("company").setValue(car_company_name);
			  					//		Ext.getCmp("company_id").setValue(car_company_id);
			  							
			  					//		Ext.getCmp("r_neId").setValue();
			  					//		Ext.getCmp("r_arrNeNo").setValue(car_company_name);
			  						//	Ext.getCmp("r_arrNeNo").setReadOnly(true);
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
//			  							Ext.getCmp("company").setDisabled(true);	//点击设备,公司下拉可用
			  							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,company_id也重置为左侧树选中的公司的id
			  						//	Ext.getCmp("company").setValue(l_company_name);
			  					//		Ext.getCmp("company_id").setValue(l_company_id);
			  					//		//点击设备,设备下拉可用并将显示清空
			  					//		Ext.getCmp("res_ne").setValue();
			  					//		Ext.getCmp("res_ne").setDisabled(false);

			  						//	Ext.getCmp("r_arrNeNo").setValue();	//清空展示框
			  						//	Ext.getCmp("r_arrNeNo").setReadOnly(false);
			  							//重新加载设备
			  	                	//	ne_store.baseParams.companyId=l_company_id;
			  	    				//	ne_store.load({});
			  						}
			  					}
			  				},
			  			]
			  		}),
			  		{	
			  			fieldLabel :'左侧树点击的公司的id',
			  			id :'ucompany_id',
			 			name :'left_company_id',
			  			hidden:true,
			  			hideLabel:true,
			  		},
			  		new Ext.form.TextArea( {
			  			fieldLabel :'适用范围',
			  			height :60,
			  			id :'u_arrNeNo',
			  			readOnly:true,
			  			labelSeparator :":",
			  			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
			  		}),
			  		{	
						xtype : 'combotree',
						id : 'ucompany',
						fieldLabel : '选择组织',
						hiddenName : 'company_id', 
						valueField :'company_id',
						blankText : '请选择目标组织',
						displayField :'company_name',
						selectNodeModel:'exceptRoot',  //leaf 只有选叶子时，才设置值   
//						allowBlank : false,
						emptyText:"请选择",
						readOnly:true,
						allowBlank : true,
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
			          		var frm = Ext.getCmp("updFormres").getForm(); 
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
							Ext.getCmp("ucompany_id").setValue(left_company_id);
							
							var r_target_type = Ext.getCmp("r_u_target_type").getValue().inputValue;
							if(r_target_type == 1){
								Ext.getCmp("u_arrNeNo").setValue(record.attributes.text);
							}else{
								//重新加载设备
					//			ne_store.baseParams.companyId=left_company_id;
						//		ne_store.load({});
							}
			          	}
			          }
					},  
			  		{
			  			xtype: 'combo',
			  		    fieldLabel:'选择设备',
			  		    id:'ures_ne',
			  //		    name:'look',
			  		   readOnly:true,
			  		    store:ne_store,
			  		    valueField:'ne_id',
			  		    displayField:'ne_no',
			  		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
			  		    mode:'local',
			  		    triggerAction:'all',
			  		    frame:true,
			  		    typeAhead: true,
//			  		    allowBlank : false,
			  		    selectOnFocus:true,
			  		    allowBlank : true,
			  		    onSelect : function(record, index){
//			  		    	console.log(this);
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
			  		            	Ext.getCmp("u_arrNeNo").setReadOnly(true);
			  		            }else{
			  		            	Ext.getCmp("u_arrNeNo").setReadOnly(false);
			  		            }
			  		            
			  		        	Ext.getCmp("u_neId").setValue(strvalue);	//讲选中的设备的ne_id动态的添加进r_neId框中，用以传往后台
			  		        	Ext.getCmp("u_arrNeNo").setValue(str);		//讲选中的设备的ne_no动态的添加进r_arrNeNo框中，用以给用户前台展示
			  		        }
			  		    }
			  		},
			  		{	
			  			fieldLabel :'选中的设备的id数组',
			  			id :'u_neId',
			  	//		name :'ne_Wid',
			  			hidden:true,
			  			hideLabel:true,
			  			readOnly : true,
			  			allowBlank : true
			  		},new Ext.form.NumberField({
						fieldLabel:'原价 （元）',
						id:"br_original_price",
						name:"original_price",
						width:90,
						labelWidth:80,
					}),new Ext.form.NumberField({
						fieldLabel:'现价 （元）',
						id:"br_price",
						name:"price",
						width:90,
						labelWidth:80,
					}),new Ext.form.NumberField({
						fieldLabel:'最大使用数',
						id:"br_max_use_count",
						name:"max_use_count",
						width:90,
						labelWidth:80,
					}),new Ext.form.NumberField({
						fieldLabel:'有效天数',
						id:"br_valid_duration",
						name:"valid_duration",
						width:90,
						labelWidth:80,
					}),
					{
						fieldLabel:'ID',
						id:"r_goods_res_id",
						name:"goods_res_id",
						hidden:true,
			  			hideLabel:true,
			  			readOnly : true,
			  			allowBlank : true
					},
					new Ext.form.RadioGroup({
			  			fieldLabel: '商品状态',
			  			id:'ru_enable_status',
			  			name:"enable_status",
			  			width: 'auto',
			  			items: [
			  				{
			  					name: 'enable_status',
			  					inputValue: '1',
			  					id:'u_e1',
			  					width: 30,
			  					checked:true,
			  					boxLabel: '开启',
			  					handler:function(){
			  						if(this.checked){
			  					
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
			  				},
			  			]
			  		}),	new Ext.form.TextArea( {
						height :60,
						fieldLabel :"备注",
						id :'ru_remark',
						name :"remark",
						labelSeparator :":",
						regex: /^.{0,150}$/,
						regexText : '不能大于150个字符',
//						emptyText:'不能大于150个字符'
					})
			  	]
			  });

			//弹窗xg
			var updWindow_res = new Ext.Window({
				id : 'updres_win',
				title : '适用范围修改',
				modal : true,
				closeAction : 'hide',
				autoScroll : true,
				height : 430,
				width : 550,
				autoShow : true,
				buttons : [ 
					{
						text : '保存',
						id : 'reverse_upd',
						handler : function() {
							if (updForm_res.form.isValid()) {	//表单验证
								updForm_res.form.submit( {
									waitTitle :'提示',
									waitMsg :'正在提交数据，请稍候...',
									method :'POST',
									url : webPath + 'mgr/commandPay_updgoodsRes.action',
									success : function(form, action) {
										var msg  = action.result.msg;
										Ext.Msg.alert('提示',msg);
										updWindow_res.hide();
										reloadData();
									},
									failure : function(form, action) {
										var flag = action.result.msg;
										Ext.Msg.alert('提示', flag);
										updWindow_res.hide();
										updForm_res.form.reset();
										
									}
								});
							}
						}
					},
					{
						text : '重置',
						handler : function() {
							updForm_res.form.reset();
						}
					},
					{
						text : '取消',
						handler : function() {
							updWindow_res.hide();
							updForm_res.form.reset();
							
						}
					}
				]
			});
			updWindow_res.add(updForm_res);
			//---------------------------------以上:修改--------------------------------------
				
			
			
			
			
			
		//窗口
		commandPayNeWin = new Ext.Window({
			title : goods_name+'-适用范围',
			width : 653,
			height : 400,
			modal : true,
			plain : true, 
			closable : true,
			//layout: 'border',
			layout : "fit",
			closeAction : 'hide',
			buttons : [ {
				text : '关闭',
				handler : function() {
					commandPayNeWin.hide();
					updWindow_res.close();
					updForm_res.form.reset();
					addForm_res.form.reset();
					addWindow_res.close();
				}
			} ]
		});
		commandPayNeWin.add(cpd_grid);
		function reloadData(){
			var ne_no ='';
			var device_name ='';
			if(Ext.getCmp("ne_no_s").getValue() != null && Ext.getCmp("ne_no_s").getValue() != undefined){
				ne_no = Ext.getCmp("ne_no_s").getValue();
			};
			if(Ext.getCmp("device_name_s").getValue() != null && Ext.getCmp("device_name_s").getValue() != undefined){
				device_name = Ext.getCmp("device_name_s").getValue();
			};

			cpd_store.baseParams={
					goods_id:goods_id,
					ne_no:ne_no,
					device_name:device_name,
					start:0,
					limit:page_size
			 };
//			cpd_store.load({});
			limitQuery('searchbtn1',cpd_store);
	    };
	   reloadData();
		
	},
	show : function() {
		commandPayNeWin.show();
	}
};

