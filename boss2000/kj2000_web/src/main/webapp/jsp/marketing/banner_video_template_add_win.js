window.banner_video_template_add_win = {
	addWindow_yearcard:null,
	init : function() {
		var device_report_store = new Ext.data.Store({ 
			fields : ['reportverId', 'reportName'], 
            autoLoad: true,
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
//			baseParams:{'netypeName':null},
			reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
		});
		var device_report_combo=new Ext.form.ComboBox({
			triggerAction : "all",
//			lazyInit :false,
			mode : 'remote',
			store : device_report_store,
			labelWidth : 80,
			editable : false,
			id:'edit_device_report',
			name:'reportver_id',
			hiddenName : 'reportver_id',
			fieldLabel : '报告版本',
			anchor:'95%',
			displayField : "reportName",
			valueField : "reportverId",
			value:0,//默认值
			emptyText : "请选择",
			listeners:{
				select : function(combo, record, index) {
					//var id = record.data.roleid;
				}
			}
		});
		
	  //新增——表单
	    var addForm_yearcard = new Ext.FormPanel({
	    	id : 'addForm',
	    	width : 'auto',
	    	height : 'auto',
	    	border:false,
	    	frame : true,
	    	defaultType :'textfield',
	    	formid : 'addYearcardFormOrg',
	    	defaults : {
	    		anchor : '0',
	    		width : 400
	    	},
	    	items : [
	    		{
	    			fieldLabel :'将传往后台得公司得id（隐藏）',
	    			id :'a_companyIdTop',
	    			name :'company_id',
	    			allowBlank :false,
	    			hidden:true,
	    			hideLabel:true,
	    		},{
	    			fieldLabel :'模板名称',
	    			name :'template_name',
	    			allowBlank :false
	    		},device_report_combo,
	    		{	
	    			fieldLabel :'选中的设备的id数组（隐藏）',
	    			id :'a_neId',
	    			name :'ne_id',
	    			hidden:true,
	    			hideLabel:true,
	    			readOnly : true,
	    			allowBlank : true,
	    		},
	    		new Ext.form.RadioGroup({
	    			fieldLabel: '适用范围类型',
	    			id:'a_res_type',
	    			width: 'auto',
	    			items: [
	    				{
	    					boxLabel: '组织',
	    					name: 'res_type',
	    					inputValue: '1',
	    					width: 30,
	    					checked:true,
	    					handler:function(){if(this.checked){
	    						//重置设备下拉选项为空，且不可用
	    						Ext.getCmp("a_ne").setValue();
	    						Ext.getCmp("a_ne").clearValue();
	    						Ext.getCmp("a_ne").setDisabled(true);
	    						Ext.getCmp("a_neId").setValue();	//清空传往后台的选中设备的id显示框
	    						//重置组织显示为左侧树选中的
	    						Ext.getCmp("a_company").setValue(car_company_name);
	    						Ext.getCmp("a_companyIdTop").setValue(car_company_id);
	    						Ext.getCmp("a_company").setDisabled(false);
	    						Ext.getCmp("a_arrNeNo").setValue(car_company_name);
	    						Ext.getCmp("a_arrNeNo").setReadOnly(true);
	    					}}
	    				}, 
	    				{
	    					boxLabel: '设备',
	    					name: 'res_type',
	    					inputValue: '2',
	    					width: 30,
	    					handler:function(){
	    						if(this.checked){
	    							//点击设备,公司下拉可用
	    							Ext.getCmp("a_company").setDisabled(false);
	    							//点击设备,重置组织下拉的显示名字为左侧树选中的公司,a_companyIdTop文本近况也重置为左侧树选中的公司的car_company_id
	    							Ext.getCmp("a_company").setValue(car_company_name);
	    							Ext.getCmp("a_companyIdTop").setValue(car_company_id);
	    							//点击设备,设备下拉可用并将显示清空
	    							Ext.getCmp("a_ne").setDisabled(false);
	    							Ext.getCmp("a_ne").clearValue();
	    							//Ext.getCmp("a_ne").setValue();
	    							//Ext.getCmp("a_neId").setValue();
	    							Ext.getCmp("a_arrNeNo").setValue();
	    							Ext.getCmp("a_arrNeNo").setReadOnly(false);
	    							//重新加载设备
	    							reLoadNe(car_company_id);
	    						}
	    					}
	    				},
	    			]
	    		}),
	    		new Ext.form.TextArea( {
	    			fieldLabel :'适用范围',
	    			height :60,
	    			id :'a_arrNeNo',
	    			labelSeparator :":",
	    			allowBlank : false,
	    			emptyText:"批量编辑设备时，可手动输入设备号（区分大小写），以逗号隔开"
	    		}),
	    		{	
	    			fieldLabel : '选择组织',
	    			id : 'a_company',
	    			xtype : 'combotree',
	    			hiddenName : 'look', 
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
	    	        		Ext.getCmp("a_companyIdTop").setValue(record.attributes.id);
	    	        		var a_target_type = Ext.getCmp("a_res_type").getValue().inputValue;
	    	        		console.log(a_target_type);
	    	        		if(a_target_type == 1){
	    	        			Ext.getCmp("a_arrNeNo").setValue(record.attributes.text);
	    	        		}else{
	    	        			//重新加载设备
	    						reLoadNe(record.attributes.id);
	    	        		}
	    	        	}
	    	        }
	    		},
	    		{
	    			xtype: 'combo',
	    		    fieldLabel:'选择设备',
	    		    id:'a_ne',
	    		    name:'multiselect',
	    		    store:ne_store,
	    		    valueField:'ne_id',
	    		    displayField:'ne_no',
	    		    tpl:'<tpl for="."><div class="x-combo-list-item"><span><input type="checkbox" {[values.check?"checked":""]} value="{[values.ne_id]}" /></span><span >{ne_no}</span></div></tpl>',
	    		    mode:'local',
	    		    triggerAction:'all',
	    		    frame:true,
	    		    typeAhead: true,
	    		    //allowBlank : true,
	    		    selectOnFocus:true,
	    		    onSelect : function(record, index){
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
	    		            
	    		            this.store.each(function(rc){
	    		                if(rc.get('check')){
	    		                	if(str.indexOf(rc.get('ne_no'))<0){
	    		                		 str.push(rc.get('ne_no'));
	    		                	}
	    		                	if(!strvalue.includes(rc.get('ne_id')+"")){
	    		                		 strvalue.push(rc.get('ne_id'));
	    		                	}
	    		                }
	    		            });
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
	    		},new Ext.form.RadioGroup({
	    			fieldLabel: '开关',
	    			id:'a_enable_status',
	    			name:'enable_status',
	    			hiddenName:'enable_status',
	    			width: 'auto',
	    			items: [
	    				{
	    					boxLabel: '关闭',
	    					name: 'enable_status',
	    					inputValue: '0',
	    					width: 30,
	    					
	    				}, 
	    				{
	    					boxLabel: '启用',
	    					name: 'enable_status',
	    					inputValue: '1',
	    					width: 30,
	    					checked:true
	    				},
	    			]
	    		}),
	    		new Ext.form.TextArea( {
	    			height :60,
	    			fieldLabel :"备注",
	    			id :'a_remark',
	    			name :"remark",
	    			labelSeparator :":",
	    			regex: /^.{0,200}$/,
	    			regexText : '不能超过100个字',
	    		})
	    	]
	    });
	  //新增——弹窗
	  addWindow_yearcard = new Ext.Window({
	  	id : 'add_win',
	  	title : '添加模板',
	  	closeAction : 'close',
	  	width : 465,
	  	height : 350,
	  	modal : true,
	  	autoShow : true,
	  	autoScroll : true,
	  	buttons : [ 
	  		{
	  			text : '保存',
	  			id : 'add_save',
	  			handler : function() {
	  				var neno = Ext.getCmp("a_arrNeNo").getValue();
	  				Ext.getCmp("a_ne").setValue(neno);
	  				if (addForm_yearcard.form.isValid()) {
	  					addForm_yearcard.form.submit( {
	  						waitTitle :'提示',
	  						waitMsg :'正在提交数据，请稍候...',
	  						method :'POST',
	  						url : webPath + 'mgr/bannerVideo_addBannerVideoTemplate.action',
	  						success : function(form, action) {
	  							var msg  = action.result.msg;
	  							Ext.Msg.alert('提示',msg);
	  							addWindow_yearcard.close();
	  							reloadData();
	  						},
	  						failure : function(form, action) {
	  							Ext.getCmp("a_ne").setValue();
	  							var flag = action.result.msg;
	  							Ext.Msg.alert('提示', flag);
	  							
	  						}
	  					});
	  				}
	  			}
	  		},
	  		{
	  			text : '重置',
	  			handler : function() {
	  				addForm_yearcard.form.reset();
	  			}
	  		},
	  		{
	  			text : '取消',
	  			handler : function() {
	  				addForm_yearcard.form.reset();
	  				addWindow_yearcard.close();
	  			}
	  		}
	  	]
	  });
	  addWindow_yearcard.add(addForm_yearcard);
	  Ext.getCmp("a_company").setValue(car_company_name);
		Ext.getCmp("a_companyIdTop").setValue(car_company_id);
		Ext.getCmp("a_arrNeNo").setValue(car_company_name);
		Ext.getCmp("a_arrNeNo").setReadOnly(true);
		//重置设备下拉选项为空，且不可用
		Ext.getCmp("a_ne").setValue();
		Ext.getCmp("a_ne").setDisabled(true);

	},
	
	show : function() {
		addWindow_yearcard.show();
		
	}
};

