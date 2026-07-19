window.banner_video_template_page_edit_win = {
	addWindow_yearcard:null,
	init : function(record) {
		var template_name_store = new Ext.data.Store({ 
			fields : ['templateId', 'templateName'], 
            autoLoad: true,
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'banner/bannerVideoTemplate/queryList'}),
//			baseParams:{'netypeName':null},
			reader: new Ext.data.JsonReader({root:'result'},['templateId','templateName'])
		});
		var template_name_combo=new Ext.form.ComboBox({
			triggerAction : "all",
//			lazyInit :false,
			mode : 'remote',
			store : template_name_store,
			labelWidth : 80,
			editable : false,
			name:'template_id',
			hiddenName : 'template_id',
			fieldLabel : '模板名称',
			anchor:'95%',
			displayField : "templateName",
			valueField : "templateId",
			emptyText : "请选择",
			listeners:{
				select : function(combo, record, index) {
					//var id = record.data.roleid;
				}
			}
		});
		var banner_store = new Ext.data.Store({ 
			fields : ['bannerId', 'bannerName'], 
            autoLoad: true,
			proxy: new Ext.data.HttpProxy({method:'post',url : platformPath + 'banner/bannerVideo/queryList'}),
//			baseParams:{'netypeName':null},
			reader: new Ext.data.JsonReader({root:'result'},['bannerId','bannerName'])
		});
		var banner_combo=new Ext.form.ComboBox({
			triggerAction : "all",
//			lazyInit :false,
			mode : 'remote',
			store : banner_store,
			labelWidth : 80,
			editable : false,
			name:'banner_id',
			hiddenName : 'banner_id',
			fieldLabel : '视频名称',
			anchor:'95%',
			displayField : "bannerName",
			valueField : "bannerId",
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
					id :'template_page_id',
					name :'template_page_id',
					allowBlank :false,
					hidden:true,
					hideLabel:true,
				},
	    		template_name_combo,banner_combo,
	    		{
	    			fieldLabel :'楼层',
	    			name :'banner_floor',
	    			allowBlank :false
	    		},
	    		{
	    			fieldLabel :'视频索引位',
	    			name :'banner_index',
	    			allowBlank :false
	    		},
	    		new Ext.form.RadioGroup({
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
	  	title : '修改',
	  	closeAction : 'close',
	  	width : 400,
	  	height : 280,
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
	  						url : webPath + 'mgr/bannerVideo_editBannerVideoTemplatePage.action',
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
	  template_name_store.addListener('load', function() {
			if (record.data.template_id){
				template_name_combo.setValue(record.data.template_id);
			}
	  });
	  banner_store.addListener('load', function() {
			if (record.data.banner_id){
				banner_combo.setValue(record.data.banner_id);
			}
	  });
	},
	
	show : function() {
		addWindow_yearcard.show();
		
	}
};

