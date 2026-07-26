var win_width_e=400;
var win_height_e=330;

window.edit_package_and_report_win = {
	_actionType:'',//add ,modify
	returnWindow_ne:null,
	init : function(recode,action_type) {
		var kdt=null;
		if(recode.length==1){
			kdt = {'netypeName':recode[0].data.kj_device_type};
		}else{
			kdt = {'netypeName':null};
		}
		var device_report_store = new Ext.data.Store({ 
			fields : ['reportverId', 'reportName'], 
//            autoLoad: true,
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
			baseParams:kdt,
			reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
		});
		device_report_store.load();
		var device_report_combo=new Ext.form.ComboBox({
			mode : 'remote',
			lazyInit:false,
			
//			labelWidth : 80,
//			editable : false,
			id:'device_report_a',
			name:'device_report',
			hiddenName : 'device_report',
			fieldLabel : '报告版本',
			anchor:'100%',
			displayField : "reportName",
			valueField : "reportverId",
			selectOnFocus : true,
			triggerAction : 'all',
			store : device_report_store,
//			value:0,//默认值
			emptyText : "请选择"
		});
		
		device_report_store.addListener('load', function() {
			if (recode.length==1 && recode[0].data.device_report){
				//这个管用
				device_report_combo.setValue(recode[0].data.device_report);
			}
		});
		this._actionType = action_type;
		var edit_tell = new Ext.Panel({
			border:false,
			id:'edit_tell',
			frame : true,
			 baseCls: 'my-panel-no-border',
			autowidth: 'true',
			autoHeight:'true',
			 style:'font-size:13px',    
			bodyStyle: 'padding: 20px 15px 0;',//background:#E6E6E6
			html:'<h2><b><font color="red"></font></b></h2>'
		});
		function edit_tell_change(reportId,kjDeviceType){
			
			if(reportId == "6" || reportId == "100" || reportId == "250"){
				Ext.getCmp("edit_tell").body.update('<h4><b><font color="red">当前报告版本有专属支付界面,所选支付界面版本不起作用</font></b></h4>');
			}else if(reportId == "500"){
				Ext.getCmp("edit_tell").body.update('<h4><b><font color="red">5.0报告只适用于KJ501设备，请谨慎选择</font></b></h4>');
			}else{
				Ext.getCmp("edit_tell").body.update('<h2><b><font color="red"></font></b></h2>');
			}
		}
		var _payment_type_a='';
		var _orgNameL='';
		var _orgIdL='';
		var _device_type_id_a='';
		var _is_blacklist_a='';
		var _tariff_package_id_a='';
		var _device_report_a='';
		var _report_source_a='';
		var _kj_device_type_a = '';
		if(recode.length==1){
			Ext.Ajax.request({
		    	url :webPath+'mgr/device_findNeByNeId.action',
		    	params : {'neId' : recode[0].data.ne_id},
		    	success:function(request,options){
		    		var json = Ext.util.JSON.decode(request.responseText);
		    		if(json){
		    			_payment_type_a=json.payment_type;
		    			var _orgNameL=json.company_name;
		    			_orgIdL = json.company_id;
		    			 _device_type_id_a=json.device_type_id;
		    			 _is_blacklist_a=json.is_blacklist;
		    			 _tariff_package_id_a=json.tariff_package_id;
		    			 _device_report_a=json.device_report;
		    			 _report_source_a=json.report_source;
		    			 _kj_device_type_a = json.kj_device_type;
		    			Ext.getCmp("payment_type_a").setValue(_payment_type_a);
		    			Ext.getCmp('m_company').readOnly=true;
		    			Ext.getCmp('orgNameL').setValue(_orgNameL);
		    			Ext.getCmp('orgIdL').setValue(_orgIdL);
			    		Ext.getCmp("device_type_id_a").setValue(_device_type_id_a);
			    		Ext.getCmp("is_blacklist_a").setValue(_is_blacklist_a);
			    		Ext.getCmp("tariff_package_id_a").setValue(_tariff_package_id_a);
			    		Ext.getCmp("device_report_a").setValue(_device_report_a);
			    		Ext.getCmp("report_source_a").setValue(_report_source_a);
			    		
			    		edit_tell_change(json.device_report);
			    	   	 var ta = Ext.getCmp("tariff_package_id_a");
			    	   	 if(_device_type_id_a==1){//非运营
			    	   		 ta.collapse();
			    	   		 ta.allowBlank=true;
			    	   		 ta.readOnly=true;
			    	   		 ta.style='background:#E6E6E6';
			    	   	 }
		    		}
		    		
		    		
		    	}
		    });
		}
		
		
		
		
		var return_from_panel = new Ext.Panel({
			id:'return_from_panel_id',
			columnWidth:1,
            layout:'form',
            border:false,
            labelWidth:150,
            labelAlign:'left',
			bodyStyle : 'padding: 5px 5px 5px',
		    items:[
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit : true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getPaymentTypeData()
					}),
					editable : false,
					labelWidth : 80,
					hiddenName : 'payment_type',
					id:  'payment_type_a',
//					name:  'payment_type',
					fieldLabel : '支付界面版本',
					anchor:'100%',
//					allowBlank : false,
//					style:'background:#E6E6E6',
//					readOnly:true,
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value : 0,// 默认值
					emptyText : "请选择"
				}), 
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getUserRegisterVerData()
					}),
					editable : false,
					labelWidth : 80,
					anchor:'100%',
					hiddenName : 'user_register_ver',
					fieldLabel : '用户注册版本',
					displayField : "name",
					valueField : "id",
					mode : "local",
					value:0,//默认值
					emptyText : "请选择"
				}),
			    new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheDeviceTypeIdData()
					}),
//					editable : false,
					labelWidth : 80,
					hiddenName : 'device_type_id',
					id:'device_type_id_a',
					anchor:'100%',
					fieldLabel : '版本',
//					style:'background:#E6E6E6',
					width : 80,
					displayField : "name",
					valueField : "id",
					mode : "local",
//					readOnly:true,
//					value:0,//默认值
					emptyText : "请选择",
					listeners : {
					    select : function() {
					    	 var dt = Ext.getCmp("device_type_id_a");
					    	 var type_id = dt.value;
					    	 var ta = Ext.getCmp("tariff_package_id_a");
					    	 if(type_id==1){
					    		 ta.value=1;
					    		 ta.setValue('');
					    		 ta.allowBlank=true;
					    		 ta.readOnly=true;
					    	 }else{
					    		 ta.readOnly=false;
					    		 ta.allowBlank=false;
					    	 }
					     
					     }
					}
				}),
				new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getIsBlackListData()
					}),
					editable : false,
					labelWidth : 80,
//					id : 'is_blacklist',
//					name:'is_blacklist',
					readOnly:true,
					hiddenName:'is_blacklist',
					id:'is_blacklist_a',
					fieldLabel : '首次免费',
					anchor:'100%',
					style:'background:#E6E6E6',
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value:0,//默认值
					emptyText : "请选择"
				}),new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getCacheTariffPackageData().concat(getCacheRentTariffPackageData())
					}),
					editable : false,
					labelWidth : 80,
					hiddenName : 'tariff_package_id',
					id:'tariff_package_id_a',
					fieldLabel : '套餐',
					anchor:'100%',
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value:0,//默认值
					emptyText : "请选择",
					listeners : {
					     expand : function() {
					    	 var dt = Ext.getCmp("device_type_id_a");
					    	 var type_id = dt.value;
					    	 var ta = Ext.getCmp("tariff_package_id_a");
					    	 if(type_id==1){
					    		 ta.value=1;
					    		 ta.setValue('');
					    		 ta.collapse();
//					    		 ta.allowBlank=true;
//					    		 ta.readOnly=true;
					    	 }else{
					    		 ta.expand();
//					    		 ta.allowBlank=false;
//					    		 ta.readOnly=false;
					    	 }
					     
					     }
					}
			    })
				,device_report_combo
				,new Ext.form.ComboBox({
					triggerAction : "all",
					lazyInit :true,
					store : new Ext.data.SimpleStore({
						fields : [ 'id', 'name' ],
						data : getReportSourceData()
					}),
					editable : false,
					labelWidth : 80,
					hiddenName : 'report_source',
					id:'report_source_a',
					fieldLabel : '报告来源',
					anchor:'100%',
					displayField : "name",
					valueField : "id",
					mode : "local",
//					value:1,//默认值
					emptyText : "请选择"
				})
				,{
					fieldLabel :'公司名字（隐藏）',
					xtype:'textfield',
					id :'orgNameL',
					name :'org_name',
					readOnly  : true,
					hidden:true,
					hideLabel:true
				},
				new Ext.form.Checkbox({ 
					id : "a_all_device", 
					name : "all_device", 
					inputValue: '1', 
					autoScroll : false, 
					width :250,
					boxLabel : "是否配置到组织下的所有设备",
					listeners:{
						'check' : function(field) {
							var checked = field.getValue();
							if(checked == true){
								Ext.getCmp('m_company').readOnly=false;
				    			var orgName = Ext.getCmp('orgNameL').getValue();
				    			Ext.getCmp('m_company').setValue(orgName);
							}else{
								Ext.getCmp('m_company').readOnly=true;
							}
							
						}
					}
				}),
				{	
					xtype : 'combotree',
					id : 'm_company',
					fieldLabel : '',
					hiddenName : 'look', 
					anchor:'100%',
					valueField :'m_company_id',
					blankText : '请选择目标组织',
					displayField :'m_company_name',
					selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
					allowBlank : true, 
					emptyText:"请选择",
					autoHeight:'true',
					tree : {
						xtype:'treepanel', 
						rootVisible : false, 
						autoScroll : true,
						id:"m_monite_search_can",
						firstLoad : true, 
						loadingText : '加载中...', 
						expanded:true,//没起作用
						loader : new Ext.tree.TreeLoader({
							url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'}), 
							root : new Ext.tree.AsyncTreeNode({ 
			        		    id : "root",  
			        		    text : "北京康加科技",
			        		    expanded:true//没起作用
							}), 
			        		tbar:[
			        			{  
				                	iconCls: 'icon-expand-all',  
				                 	tooltip: '展开',  
				                 	handler: function(){ 
				                 		Ext.getCmp('m_monite_search_can').expandAll();
				                 	},  
				                 	scope: this  
			                  	}, 
			                  	'-', 
			                  	{  
									iconCls: 'icon-collapse-all',  
									tooltip: '收缩',  
									handler: function(){ 
										Ext.getCmp('m_monite_search_can').collapseAll(); 
									},  
									scope: this  
			                  	},
			                  	new Ext.form.TextField({
			                  		anchor:'100%',
			                  		id : 'm_monite_search_number1',
			                  		allowBlank : true,
			                  		emptyText:'快速检索',
			                  		listeners : {
			                  			render:function(f){
			                  				this.filter = new QM.ux.TreeFilter(Ext.getCmp("m_monite_search_can"),{
			                  					clearAction : 'expand',
			                  					ignoreFolder: false
			                  				})
			                  			},
			                  			blur : function() {
			                  				Ext.getCmp('m_monite_search_number1').focus(true, true); //第一个textfield获得焦点
			                  			}
			                  		},
			                  	}),
			                  	'-',
			                  	{  
			                  		icon :  webPath + 'img/extjs/default/grid/refresh.gif',
			                  		tooltip: '刷新',  
			                  		handler : function() {  
			                  			Ext.getCmp("m_monite_search_number1").setValue('');
			                  			searchCompany(Ext.getCmp('m_monite_search_can'),'m_monite_search_number1');
			                  		} 	 
			                  	},
			                  	'-',
			                  	{
			                  		text:'查找',
			                  		icon :  webPath + 'img/icon/search_icon.jpg',
			                  		tooltip: '搜索',
			                  		handler: function(){
			                  			searchCompany(Ext.getCmp('m_monite_search_can'),'m_monite_search_number1');
			                  		}
			                  	}	
			                ],
		              listeners : {    
		            	  'beforeload' : function(node) { 
		            		  this.loader.baseParams.companyId = node.id;
		            	  } 
		              } 
					},
					listeners:{
						/*'blur' : function(field){
							var ss = field.getValue();
							Ext.getCmp("LLLL ").setValue(ss);
							alert(ss);
							
						},*/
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
						},  */
			            select : function(combo,record,index) {
			        		m_companyId = record.attributes.id;
			            	m_companyName = record.attributes.text;
			            	//先清空
			          		Ext.getCmp("orgIdL").setValue(m_companyId);
			            }
					}
				},{
					fieldLabel :'传往后台得公司id（隐藏）',
					xtype:'textfield',
					id :'orgIdL',
					name :'org_id',
					readOnly  : true,
					hidden:true,
					hideLabel:true
				},edit_tell
		]});
		
		var returnPanel = new Ext.Panel({
			id : 'ne_return_panel_id',
			 frame : true,
			 anchor:'100%',
			 border:false,
			 border:0,
			 height:'auto',// win_height_e-70,
			 defaults : {
				 layout:'column'
			 },
			 items : [
					{
						defaults : {
			                layout:'form',
			                labelWidth:85,
			                labelAlign:'left',
			                border:false,
			                border:0,
						 },
                        items:[//左右
                               return_from_panel
                        ]
					}
			]

		});
		var return_ne_formPanel=new Ext.FormPanel({
            id:'return_ne_formPanel',
//            baseCls: 'my-panel-no-border',
            anchor:'100%',
//            layout : 'fit',
            border:false,
            trackResetOnLoad:true,
            items:[
                   returnPanel
            ]
        });
		
		//窗口
		returnWindow_ne = new Ext.Window({
			title : '设备信息',
			modal : true,
			closeAction : 'close',
			autoScroll : true,
			autoHeight:true,
//			 baseCls: 'my-panel-no-border',
			width : win_width_e,
			items:[return_ne_formPanel],
			autoShow : true,
			buttons : [ {
				text : '保存',
				id : 'save_btn',
				handler : function() {
					// 表单验证通过
					if (!return_ne_formPanel.form.isValid() ) {
						return;
					}
					if(!return_ne_formPanel.form.isDirty()){
						Ext.Msg.alert('提示', "数据未改变，请修改后再保存");
						return;
					}
					var ne_ids = [];
					for(var i=0;i<recode.length;i++){
						var da = recode[i];
						var neId = da.data.ne_id;
						if(neId){
							ne_ids.push(neId);
						}
					}
					console.log(ne_ids.join());
					return_ne_formPanel.form.submit( {
						waitTitle :'提示',
						waitMsg :'正在提交数据，请稍候...',
						method :'POST',
						params : {
							'ne_ids' : ne_ids.join()
						},
						url : webPath+'mgr/device_updateNePackageAndReportInfo.action',
						success : function(request,options) {
							var json = options.result;
							console.log(json);
							if(json.failure && json.failure == true){
								Ext.Msg.alert("失败",json.msg);
							}
							if(json.success && json.success == true){
								Ext.Msg.alert('提示', json.msg, function() {
									returnWindow_ne.close();
									return_ne_formPanel.form.reset();
									this. choiceStore_car.reload();
								});
							}
						},
						 failure : function(form, rs) {
							 console.log(rs);
                             //form.reset();
                             if(rs.result!= undefined && rs.result.msg != undefined){
                                     Ext.Msg.alert('警告信息', rs.result.msg);
                             }else{
                                     Ext.Msg.alert('警告信息', '未知错误');
                             }
                             
						 }
					});
				}

			},{
				text : '关闭',
				handler : function() {
					return_ne_formPanel.form.reset();
					returnWindow_ne.close();
				}
			} ,{
				text : '重置',
				handler : function() {
					Ext.getCmp("payment_type_a").setValue(_payment_type_a);
					Ext.getCmp("m_company").setValue('');
	    			Ext.getCmp('orgNameL').setValue(_orgNameL);
	    			Ext.getCmp('orgIdL').setValue(_orgIdL);
		    		Ext.getCmp("device_type_id_a").setValue(_device_type_id_a);
		    		Ext.getCmp("is_blacklist_a").setValue(_is_blacklist_a);
		    		Ext.getCmp("tariff_package_id_a").setValue(_tariff_package_id_a);
		    		Ext.getCmp("device_report_a").setValue(_device_report_a);
		    		Ext.getCmp("report_source_a").setValue(_report_source_a);
		    		
				}
			}]
		});

	
		
		
		
	},
	
	show : function() {
		returnWindow_ne.show();
	}
};

//修改树的快速检索
var searchtree2 = new Ext.util.DelayedTask(function(){
	Ext.getCmp("m_monite_search_number1").filter.filter(searchValue_org);
});