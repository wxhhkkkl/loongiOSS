Ext.onReady( function() {
	Ext.QuickTips.init();
		var statusflag = 0,permissionflag = 0,t;
	    function reloadData() {
        	if(statusflag==1 &&permissionflag==1) {
        		loaddata(simple.form.getValues());
        		//t=setInterval(reloadData(),30000);
        	}
	    }	   
	    //权限控制
	    var permission_store = getPermission();
	    permission_store.load({
			callback: function(records, options, success){
				permissionflag = 1;
				reloadData();
			}	
	    });
		var status_store = new Ext.data.Store({ 
			//	autoLoad: true,
				fields : ['keyvalue', 'keyname'], 
				baseParams:{keyvalue:'validstatus'},   //要请求的字典项编码
				proxy: new Ext.data.HttpProxy({method:'POST',url:webPath+'plat/platDictionary_getPlatDicCombo.action'}),
				reader: new Ext.data.JsonReader({root:'data'},['keyvalue','keyname'])
			});
		status_store.load({
			callback: function(records, options, success){
				statusflag = 1;
				reloadData();
			}
		}); 
		
	  task_AutoRefreshAlarm = {
	            run: reloadData,//执行任务时执行的函数
	            interval: 30000//任务间隔，毫秒为单位，这里是10秒
	        }
	        Ext.TaskMgr.start(task_AutoRefreshAlarm);//初始化时就启动任务
		
		function timedCount()
		 {
			status_store.reload();	
		    t=setInterval(timedCount(),30000);
		 } 
		
		function statusRender(value) {
			var index = status_store.find('keyvalue', value);
		    var name = status_store.getAt(index)?status_store.getAt(index).get('keyname'):'';
		    if(value == '1'){
		    	return '<span style="color:green;">' + name + '</span>';
		    }else if(value == '0'){
		    	return '<span style="color:red;">' + name + '</span>';
		    }else{
		    	return name;
		    }
		}	
		function deviceRender(value) {
			if(value == '5'){
				return '拆除';
			}else if(value == '6'){
				return '断电';
			}else if(value == '7'){
				return '离线';
			}else{
				return '拆除';
			}
		}	

// -------------------------------------------查询面板定义----------------------start-----------------------------//

var simple = new Ext.FormPanel(
		{
			labelWidth :75, // label settings here cascade unless
			// overridden
			labelAlign :'center',
			frame :true,
		/*	title :'查询',*/
			bodyStyle :'padding: 1px',
			defaults : {
				width :140,
				anchor :'0'
			},
			keys: ({//添加键盘监听，按enter键响应查询按钮
			    key: Ext.EventObject.ENTER,
			    fn: function() {
			        loaddata(simple.form.getValues());
			    },
			    scope: this
			}),
			autowidth :'true',
			buttonAlign :'left',
			items : [ {
                xtype :'panel',
			    layout:'column',
				items : [
					{
					    columnWidth: .33,
					    layout: 'form',
					    border: false,
					    items: [{
							name :'ne_no',
							xtype :'textfield',
							fieldLabel: '设备编号',
							allowBlank :true
						}]
					},
					{
						columnWidth: .33,
						layout: 'form',
						border: false,
						items: [{
							name :'car_number',
							xtype :'textfield',
							fieldLabel: '编号',
							allowBlank :true
						}]
					},
					{
						name :'btn01',
						xtype :'button',
						width :70,
						id :'cpmoviesearch',
						// disabled:
						// renderPermission('cpmoviesearch',permission_store),
						text :'查询',
						handler : function() {
								loaddata(simple.form.getValues());
						}
					},
					{
						xtype :'displayfield',
						width:20,
						value :' '
					},
					{
						name :'rst01',
						xtype :'button',
						width :70,
						text :'重置',
						handler : function() {
							simple.form.reset();
						}
					}]
			} ]
		});
simple.render('realetimealerm');

// -------------------------------------------查询面板定义----------------------end-----------------------------//

		var sm = new Ext.grid.CheckboxSelectionModel( {
			checkOnly :false,
			singleSelect :false
		});
		var cm = new Ext.grid.ColumnModel( [ new Ext.grid.RowNumberer(), sm, {
			header :"设备编号",
			width :120,
			dataIndex :'ne_no'
		}, {
			header :"编号",
			width :150,
			dataIndex :'car_number'
		}, {
			header :"所属企业",
			width :250,
			dataIndex :'company_name'
		}, {
			header :"报警类型",
			width :150,
			dataIndex :'device_status',
			renderer :deviceRender
		}, {
			header :"报警时间",
			width :150,
			dataIndex :'reply_time'
		}]);
		cm.defaultSortable = true;
		
		function loaddata(obj) {
			var ne_no = '' ;
			var car_number = '' ;
			if (obj != null) {
				ne_no = obj['ne_no'];
				car_number = obj['car_number'];
			}
			var ds = new Ext.data.Store( {
				baseParams : {
					ne_no : ne_no,
					car_number : car_number
				},
				proxy :new Ext.data.HttpProxy( {
					method :'POST',
					url :webPath+'mgr/device_findAlarmNe.action'
				}),
				reader :new Ext.data.JsonReader( {
					root :'data',
					totalProperty :'totalCount'
				}, 
				[ 'ne_no','car_number','company_name','device_status','reply_time'])
			});
		var grid = new Ext.grid.GridPanel({
					el :'topic-grid',
					ds :ds,
					sm :sm,
					cm :cm,
					autowidth :'true',
					height :document.body.clientHeight - 40,
					title :'数据显示',
					tbar : ['-',{
						buttonAlign : 'right',
						text : '确认报警',
						iconCls :'silk-add',
						handler : function() {
									var selArray = sm.getSelections();
									var rowcnt = selArray.length; 
									var batch_ne_no = '';
									if (rowcnt > 0) {
										 for(var i = 0; i<rowcnt; i++){
										    	batch_ne_no =   batch_ne_no  + selArray[i].get('ne_no') + '$';
										    }
										var record = grid.getSelectionModel().getSelected();
										Ext.Msg.confirm('确认报警', '你确定要修改' + rowcnt + '条报警?', function(btn) {
											if (btn == 'yes') {
												Ext.Ajax.request({
													url : webPath+'mgr/device_confirmAlarm.action',
													params : {'batch_ne_no' :  batch_ne_no},
													success : function(request,options) {
														var json = Ext.util.JSON.decode(request.responseText);
														if(json.failure == true){
															Ext.Msg.alert("失败",json.msg);
														}
														if(json.success == true){
															ds.load( {
																	params : {start :0,limit :page_size}
															});
															//grid.getStore().remove(record);
//														   tree_refresh();
														   Ext.Msg.alert("成功",json.msg);
														}
														else{
															Ext.Msg.alert("失败",json.msg);
														}								
													},
													failure : function() {
														Ext.Msg.show({
															title : '错误提示',
															msg : '删除时发生错误!',
															buttons : Ext.Msg.OK,
															icon : Ext.Msg.ERROR
														});
													}
												});
											}
										});
									}else{
										Ext.Msg.alert('警告', '请选择1条数据！');
									}
						}
					} ,'-',{
						// start hjb 2015-12-31
						text : '导出',
						type : 'button',
						iconCls :'exporticon',
						id : 'export_button',
						handler : function(item) {
							 window.location.href =  webPath + 'mgr/device_exportxecelAlarm.action?start=0&limit=65535';
						}
					// end hjb 2015-12-31
					}, '-'],
					bbar :new Ext.PagingToolbar( {
						id :'ptb',
						pageSize :page_size,
						store :ds,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					})
				});
			document.getElementById('topic-grid').innerHTML = '';
			grid.render();
			ds.load( {
					params : {start :0,limit :page_size}
			});
		}

});
