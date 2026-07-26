window.banner_video_template_edit_win = {
	addWindow_yearcard:null,
	init : function(record) {
		var device_report_store1 = new Ext.data.Store({ 
			fields : ['reportverId', 'reportName'], 
            autoLoad: true,
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'neReportver/queryList'}),
//			baseParams:{'netypeName':null},
			reader: new Ext.data.JsonReader({root:'result'},['reportverId','reportName'])
		});
		var device_report_combo=new Ext.form.ComboBox({
			triggerAction : "all",
			lazyInit :false,
			mode : 'remote',
			store : device_report_store1,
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
					fieldLabel :'ID',
					id :'template_id',
					name :'template_id',
					allowBlank :false,
					hidden:true,
					hideLabel:true,
				},
	    		{
	    			fieldLabel :'模板名称',
	    			name :'template_name',
	    			allowBlank :false
	    		},device_report_combo
	    		,new Ext.form.RadioGroup({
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
	  addWindow_yearcard = new Ext.Window({
	  	id : 'add_win',
	  	title : '修改模板',
	  	closeAction : 'close',
	  	width : 465,
	  	height : 200,
	  	modal : true,
	  	autoShow : true,
	  	autoScroll : true,
	  	buttons : [ 
	  		{
	  			text : '保存',
	  			id : 'add_save',
	  			handler : function() {
	  				if (addForm_yearcard.form.isValid()) {
	  					addForm_yearcard.form.submit( {
	  						waitTitle :'提示',
	  						waitMsg :'正在提交数据，请稍候...',
	  						method :'POST',
	  						url : webPath + 'mgr/bannerVideo_editBannerVideoTemplate.action',
	  						success : function(form, action) {
	  							var msg  = action.result.msg;
	  							Ext.Msg.alert('提示',msg);
	  							addWindow_yearcard.close();
	  							reloadData();
	  						},
	  						failure : function(form, action) {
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
	  addForm_yearcard.getForm().loadRecord(record);
	  device_report_store1.addListener('load', function() {
			if (record.data.reportver_id){
				device_report_combo.setValue(record.data.reportver_id);
			}
	  });
	},
	
	show : function() {
		addWindow_yearcard.show();
		
	}
};

