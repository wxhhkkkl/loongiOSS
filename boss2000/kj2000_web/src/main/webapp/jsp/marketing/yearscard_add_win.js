window.addYearcard_win = {
	addWindow_yearcard:null,
	init : function() {

		function checkChange(type){
			if(type==3){
//				Ext.getCmp("a_yearcard_times").hide();
				Ext.getCmp("a_yearcard_times").disable();
				Ext.getCmp("a_yearcard_times").allowBlank=true;
				Ext.getCmp("a_yearcard_times").setValue();
			}else{
				Ext.getCmp("a_yearcard_times").enable();
				Ext.getCmp("a_yearcard_times").allowBlank=false;
			}
		}
		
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
	    		{//起始是左侧树点击得公司得id，后面替换成新增表单中，树点击的公司的id，并将传往后台
	    			fieldLabel :'将传往后台得公司得id（隐藏）',
	    			id :'a_companyIdTop',
	    			name :'company_id',
	    			allowBlank :false,
	    			hidden:true,
	    			hideLabel:true,
	    		},
	    		new Ext.form.RadioGroup({
	    			fieldLabel: '年卡类型',
	    			id:'a_yearcard_type',
	    			width: 'auto',
	    			items: [
	    				{
	    					boxLabel: '记名计次卡',
	    					name: 'yearcard_type',
	    					inputValue: '1',
	    					width: 20,
	    					handler:function(){if(this.checked){
	    						console.log('无限卡');
	    						checkChange(1);
	    					}}
	    				}, 
	    				{
	    					boxLabel: '不记名计次卡',
	    					name: 'yearcard_type',
	    					inputValue: '2',
	    					width: 20,
	    					checked:true,
	    					handler:function(){if(this.checked){
	    						console.log('无限卡');
	    						checkChange(2);
	    					}}
	    				}, 
	    				{
	    					boxLabel: '无限卡',
	    					name: 'yearcard_type',
	    					inputValue: '3',
	    					width: 20,
	    					handler:function(){if(this.checked){
	    						console.log('无限卡');
	    						checkChange(3);
	    					}}
	    				}
	    			]
	    		}),
	    		new Ext.form.Label({
	    			id:'tip1',
	    			labelWidth:80,
	    			hideLabel:true,
	    			html:'<div aliggn="right"><span style="color:red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;*创建年卡操作前，请确认年卡类型。</span></div>'
	    		}),	
	    		{	
	    			fieldLabel : '选择买家',
	    			id : 'a_companyBuyer',
	    			xtype : 'combotree',
	    			hiddenName : 'buyer_id', 
	    			valueField : 'buyer_id',
	    			displayField :'companyBuyer_name',
	    			blankText : '选择买家',
	    			emptyText:"请选择",
	    			autoHeight:'true',
	    			allowBlank : false,
	    			selectNodeModel:'exceptRoot', //leaf 只有选叶子时，才设置值   
	    			 tree : { 
	    	                xtype:'treepanel', 
	    	                rootVisible : false, 
	    	                autoScroll : true,
	    	                id:"monite_search_canBuyer",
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
	    	    	           Ext.getCmp('monite_search_canBuyer').expandAll();
	    	    	               },  
	    	                      scope: this  
	    	                        }, '-', {  
	    	                      iconCls: 'icon-collapse-all',  
	    	                      tooltip: '收缩',  
	    	                      handler: function(){ 
	    	    	         Ext.getCmp('monite_search_canBuyer').collapseAll(); 
	    	    	             },  
	    	                      scope: this  
	    	                   },new Ext.form.TextField({
	    	                	   anchor : '60',
	    	                     id : 'monite_search_numberBuyer',
	    						 allowBlank : true,
	    	                     emptyText:'快速检索',
	    						 listeners : {
	    	                         render: function(f){

	    	                             this.filter = new QM.ux.TreeFilter(Ext.getCmp("monite_search_canBuyer"),{
	    	                                 clearAction : 'expand',
	    	                                 ignoreFolder:false
	    	                             });
	    	                         },
	    	                       blur : function() {
	    	                    Ext.getCmp('monite_search_numberBuyer').focus(true, true); //第一个textfield获得焦点
	    	                              }
	    	                      },
	    	                  }), '-',{  
	    	                   icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	    	                   tooltip: '刷新',  
	    	                   handler : function() {  
	    		        	       Ext.getCmp("monite_search_numberBuyer").setValue('');
	    		        	       searchCompany(Ext.getCmp("monite_search_canBuyer"),"monite_search_numberBuyer");
	    	                   }  
	    	                  },'-',{
	    	                	  text:'查找',
	    			              icon :  webPath + 'img/icon/search_icon.jpg',
	    			              tooltip: '搜索',
	    			              handler: function(){
	    			            	  searchCompany(Ext.getCmp("monite_search_canBuyer"),"monite_search_numberBuyer");
	    			              }
	    	                  }
	    			         ],
	    	                listeners : {
	    	                			'beforeload' : function(node) {
	    	                				this.loader.baseParams.companyId = node.id;}
	    	                 			}
	    	        		},
	    			},
	    	
	    		new Ext.form.RadioGroup({
	    			fieldLabel: '适用范围类型',
	    			id:'a_target_type',
	    			width: 'auto',
	    			items: [
	    				{
	    					boxLabel: '组织',
	    					name: 'target_type',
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
	    					name: 'target_type',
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
	    	        		var a_target_type = Ext.getCmp("a_target_type").getValue().inputValue;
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
	    		},
	    		{	
	    			fieldLabel :'选中的设备的id数组（隐藏）',
	    			id :'a_neId',
	    			name :'ne_id',
	    			hidden:true,
	    			hideLabel:true,
	    			readOnly : true,
	    			allowBlank : true,
	    		},
	    		new Ext.form.NumberField({
	    			fieldLabel:'有效天数',
	    			id:"a_validDuration",
	    			name:"valid_duration",
//	    			allowBlank : false,
	    			width:90,
	    			labelWidth:80,
//	    			minValue:1,
	    			//maxValue:365,	//最大值  
//	    			minText:'不能少于1天',
	    			//maxText:'不能超过365天',
//	    			emptyText:'不能少于1天'
	    		}),
	    		new Ext.form.Label({
	    			id:'tip',
	    			labelWidth:80,
	    			hideLabel:true,
	    			html:'<div aliggn="right"><span style="color:red">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;*若已绑定，则自绑定日起计算有效期</span></div>'
	    		}),	
	    		new Ext.form.NumberField({
	    			fieldLabel:'有效次数',
	    			id:"a_yearcard_times",
	    			name:"yearcard_times",
	    			allowBlank : true,
	    			width:90,
	    			labelWidth:80
//	    			minValue:1	//最小值  
	    //    		maxValue:365,	//最大值
//	    			minText:'不能少于1次',
	    //           	maxText:'不能超过365次',
//	    			emptyText:'不能少于1次'
	    		}),
	    		new Ext.form.NumberField({
	    			fieldLabel:'批次数量',
	    			id:"a_batch_count",
	    			name:"batch_count",
	    			allowBlank : false,
	    			width:90,
	    			labelWidth:80,
	    			minValue:1,
	    			maxValue:100,
	    			minText:'不能少于1',
	    			maxText:'不能大于100',
	    			emptyText:'不能少于1'
	    		}),
	    		new Ext.form.NumberField({
	    			fieldLabel:'每批<a style="color:red">卡数</a>',
	    			id:"a_batch_cnt",
	    			name:"batch_cnt",
	    			allowBlank : false,
	    			width:90,
	    			labelWidth:80,
	    			minValue:1,
	    			//maxValue:100,
	    			minText:'不能少于1',
	    			//maxText:'不能大于100',
	    			emptyText:'不能少于1'
	    		}),
	    		new Ext.form.DateField({
	    			fieldLabel : '有效期',
	    			emptyText : '开始时间',
	    			id : "starttime_a",
	    			name:"start_time",
	    			format: 'Y-m-d H:i:s',
	    			value: currentTime,
	    			editable : false,
	    			allowBlank : false,
	    			listeners: {
	    				change: function() {
	    					var nps = Ext.getCmp("starttime_a").getValue();
	    					var nps1 = new Date(nps).getTime();
	    					var npse = Ext.getCmp("endtime_a").getValue();
	    					console.log(npse);
	    					console.log(npse && npse!='' && npse!=null);
	    					if(npse!='' && npse!=null){
	    						var npse1 = new Date(npse).getTime();
	    						if(npse1 <= nps1) {
	    							Ext.Msg.alert("提示", "结束时间必须大于开始时间");
	    							var nps2 = nps.setDate(nps.getDate() + 1);
	    							var nps3 = new Date(nps2).format("Y-m-d H:i:s");
	    							Ext.getCmp("endtime_a").setValue(nps3);
	    						}
	    					}else{
	    						var dateCount = Ext.getCmp("a_validDuration").getValue();
	    						var dateTime = dateCount * 86400000;
	    						var nps = Ext.getCmp("starttime_a").getValue();
	    						var nps1 = new Date(nps).getTime();
	    						Ext.getCmp("endtime_a").setValue(new Date(dateTime+nps1).format("Y-m-d H:i:s"));
	    					}
	    				}
	    			}
	    		}),
	    		new Ext.form.DateField({
	    			emptyText : '结束时间',
	    			id : "endtime_a",
	    			name:'end_time',
	    			format: 'Y-m-d H:i:s',
	    			editable : false,
	    			allowBlank : false,
	    			listeners: {
	    				change: function() {
	    					var nps = Ext.getCmp("starttime_a").getValue();
	    					var nps1 = new Date(nps).getTime();
	    					var npse = Ext.getCmp("endtime_a").getValue();
	    					var npse1 = new Date(npse).getTime();
	    					if(npse1 <= nps1) {
	    						Ext.Msg.alert("提示", "结束时间必须大于开始时间");
	    						var nps2 = npse.setDate(npse.getDate() - 1);
	    						var nps3 = new Date(nps2).format("Y-m-d H:i:s");
	    						Ext.getCmp("starttime_a").setValue(nps3);
	    					}
	    				}
	    			}
	    		}),
	    		new Ext.form.TextArea( {
	    			fieldLabel :'适用范围',
	    			height :60,
	    			fieldLabel :"备注",
	    			id :'a_remark',
	    			name :"remark",
	    			labelSeparator :":",
	    			regex: /^.{0,60}$/,
	    			regexText : '不能超过60个字',
//	    			emptyText:'不能超过150个字符'
	    		})
	    	]
	    });

	  //新增——弹窗
	  addWindow_yearcard = new Ext.Window({
	  	id : 'add_win',
	  	title : '添加年卡',
	  	closeAction : 'close',
	  	width : 465,
	  	height : 530,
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
	  						url : webPath + 'mgr/statMrg_addYearCard.action',
	  						success : function(form, action) {
	  							var msg  = action.result.msg;
	  							Ext.Msg.alert('提示',msg);
	  							addWindow_yearcard.close();
	  							reloadDataByNode();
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

