window.yearcard_detail_win = {
	yearcardDetailWin:null,
	init : function(batch_no,passwd,yearcard_type) {
		
		
		
		var cpd_store = new Ext.data.Store({
			proxy : new Ext.data.HttpProxy({
				method : 'POST',
				url : webPath + 'mgr/statMrg_findYearCardDetail.action'
			}),
			reader : new Ext.data.JsonReader(
				{
					root : 'data',
					totalProperty : 'totalCount'
				},  [ 
				{
					name : 'yearcard_id'
				}, {
					name : 'yearcard_detail_id'
				},
				{
					name : 'batch_no'
				},
				{
					name : 'passwd_val'	//年卡密钥
				},
				{
					name : 'end_time'
				},
				{
					name : 'yearcard_times'
				},
				{
					name : 'left_times'
				},
				{
					name : 'use_status'
				},
				{
					name : 'userTel'
				},
				{
					name : 'use_date'
				},
				{
					name : 'nick_name'
				},
				{
					name : 'yearcard_type'
				},
				{
					name : 'qrcode_url'
				},{
					name : 'remark'
				},{
					name : 'udpate_by'
				},{
					name : 'update_time'
				},{
					name : 'enable_status'
				},{
					name : 'usedCount'
				}
			])
		});
		//使用记录&查看二维码
		var columnRender =  function (value, cellmeta, record, rowIndex, columnIndex, store) { 
			var yearcard_type = record.data.yearcard_type;
			
			if (yearcard_type != 1) {
				return'<a href="javascript:void(0)" onclick="showQRcode(\'' 
				+ record.data.qrcode_url + '\', \''
				+ record.data.yearcard_type + '\', \''
				+ record.data.passwd_val + '\')">查看二维码</a>'
				+ '&nbsp;&nbsp;&nbsp;&nbsp;<a href="javascript:yearcardUse(\'' 
				+ record.data.batch_no + '\', \''
				+ record.data.passwd_val + '\', \''
				+ record.data.use_status + '\', \''
				+ record.data.yearcard_detail_id + '\')">使用记录</a>	';
			}else {
				return '<a href="javascript:yearcardUse(\'' 
				+ record.data.batch_no + '\', \''
				+ record.data.passwd_val + '\', \''
				+ record.data.use_status + '\', \''
				+ record.data.yearcard_detail_id + '\')">使用记录</a>	';
			}
		};
		//序号列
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
		var selectModel = new Ext.grid.CheckboxSelectionModel({
			checkOnly : false,
			singleSelect : true
		});
		
		var columnMode_1=[{
			header : "绑定状态",
			width : 60,
			renderer:function(value){
				if(value==1){
					return '已绑定';
				}else if(value==0){
					return '未绑定';
				}
				return value;
			},
			dataIndex : 'use_status'
		},
		{
			header : "绑定人姓名",
			width : 100,
			dataIndex : 'nick_name',
		},
		{
			header : "绑定人手机号",
			width : 100,
			dataIndex : 'userTel',
		},
		{
			header : "绑定时间",
			width : 126,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
				return '';
			},
			dataIndex : 'use_date'
		}];
		
		
		var columnMode_base=[
//			selectModelForChoice_stat,
			new Ext.grid.PageRowNumberer({
				header:'序号',
				width : 35
			}),
			{
				header : "年卡id(隐藏)",
				width : 100,
				hidden:true,
				dataIndex : 'yearcard_id',
			},
			{
    			header : "年卡批次号",
    			width : 120,
    			hidden:true,
    			dataIndex : 'batch_no',
    		},
    		{
    			header : "年卡密钥",
    			width : 120,
    			dataIndex : 'passwd_val',
    		},{
    			header : "可用状态",
    			width : 60,
    			renderer:function(value){
    				if(value=='0'){
    					return '不可用';
    				}else if(value=='1'){
    					return '可用';
    				}
    				return value;
    			},
    			dataIndex : 'enable_status'
    		},{
    			header : "已用次数",
    			width : 100,
    			dataIndex : 'usedCount'
    		}
		];
		var columnMode_2=[
			{
				header : "卡总次数",
				width : 100,
				dataIndex : 'yearcard_times',
			},
			{
				header : "卡剩余次数",
				width : 100,
				dataIndex : 'left_times',
		}];
		
		var columnMode_e=[
		          		{
			header : "截止日期",
			width : 120,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
				return '';
			},
			dataIndex : 'end_time',
		},{
			header : "备注",
			width : 100,
			dataIndex : 'remark',
			renderer:function(value, meta, record) {

  				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

      	       return value;

      	    }
		},
		{
			header: "操作",
			dataIndex:"detail",
			width:150,
			renderer:columnRender
		}];
		
		var userTel_s = new Ext.form.TextField({
			id : "userTel_s",
			width : 140,
			emptyText : '绑定人手机号',
			listeners : {
				'blur' : function(field){
					field.setValue(field.getValue().trim());
				}
			},
		});
		var detail_status_s = new Ext.form.ComboBox({
			fieldLabel : '状态',
			id : 'detail_status_s',
			displayField : "name",
			valueField : "id",
			store : new Ext.data.SimpleStore({
				fields : [ 'id', 'name' ],
				data : [['1','已绑定'],['0','未绑定']]
			}),
			lazyInit :true,
			editable : false,
			width : 80,
			labelWidth : 80,
			mode : "local",
			triggerAction : "all",
			emptyText : "绑定状态"
		});
		
		
		var getColumnMode = function(){
			if(yearcard_type==1){
				detail_status_s.show();
				userTel_s.show();
				return columnMode_base.concat(columnMode_1).concat(columnMode_2).concat(columnMode_e);
			}
			if(yearcard_type==2){
				detail_status_s.hide();
				userTel_s.hide();
				return columnMode_base.concat(columnMode_2).concat(columnMode_e);
			}
			if(yearcard_type==3){
				detail_status_s.hide();
				userTel_s.hide();
				return columnMode_base.concat(columnMode_e);
			}
		};
		var arr = getColumnMode();
		//填充
		var cpd_columnMode = new Ext.grid.ColumnModel(arr);
		var cpd_grid = new Ext.grid.GridPanel({
			cm : cpd_columnMode,
			sm:selectModel,
			viewConfig : {forceFit : false},
			store : cpd_store,
			tbar : [
				new Ext.form.TextField({
					 id : "password_s",
					 width : 140,
					 emptyText : '年卡密钥',
					 listeners : {
							'blur' : function(field){
								field.setValue(field.getValue().trim());
							}
						},
				}),
				detail_status_s,userTel_s,'-',
				new Ext.form.TextField({
					id : "remark_s",
					width : 120,
					emptyText : '备注信息',
					listeners : {
						'blur' : function(field){
							field.setValue(field.getValue().trim());
						}
					},
				}),'-',
				
				{
					text : '查询',
					id:'detsearch',
					iconCls :'searchicon',
					handler : function() {
						voltage_nextPageType = 'search';
						reloadData();
					}
				},'-',{
					text : '重置',
					id:'detrest',
					iconCls :'reloadicon',
					handler : function() {
						resetForm();
					}
				},'-',
				{
					text : '导出',
					id:'yearcard_export_detail',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button',
					handler : function(item) {
						var count=cpd_grid.getStore().getCount();
						if(count<1){
							Ext.Msg.alert('提示', '无数据');
							return;
						}
						var param = choiceStore_stat.baseParams;
						param.batch_no = batch_no;
						var url =  webPath + 'mgr/statMrg_exportYearCardDetail.action?';
						
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
						
//						batch_no :batch_no;
//						var passwd_val =  Ext.getCmp("password_s").getValue();
//						var detail_status_s =Ext.getCmp('detail_status_s').getValue();
//						window.location.href =  webPath + 'mgr/statMrg_exportYearCardDetail.action?'
//						+ '&batch_no=' + batch_no
//						+ '&passwd_val=' + passwd_val
//						+ '&use_status=' + detail_status_s
						;
					}
				},'-',{
					text : '修改',
					id:'detedit',
					iconCls :'editicon',
					handler : function() {
						detedit();
					}
				}
			],
			bbar :new Ext.PagingToolbar({
				id :'ptb_cpd',
				pageSize : page_size,
				store :cpd_store,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
		});
		
		if(passwd.trim() != ""){
			Ext.getCmp("password_s").setValue(passwd);
		};
		
		function resetForm(){
			Ext.getCmp("password_s").setValue();
			Ext.getCmp("userTel_s").setValue();
			Ext.getCmp("detail_status_s").setValue();
			Ext.getCmp("remark_s").setValue();
			
		};
		
		
		
		//窗口
		yearcardDetailWin = new Ext.Window({
			title : '年卡详情（批次号：'+batch_no+'）',
			closable : true,
			width : 900,
			modal : true,
			height : 550,
			closeAction : 'close',
			plain : true, 
			layout : "fit",
			buttons : [ {
				text : '关闭',
				handler : function() {
					yearcardDetailWin.close();
				}
			} ]
		});
		yearcardDetailWin.add(cpd_grid);
		
		function reloadData(){
			batch_no :batch_no;
			cpd_store.baseParams={
				//[['1','已绑定'],['0','未绑定']]
				'use_status':Ext.getCmp("detail_status_s").getValue(),
				'batch_no':batch_no,
				'passwd_val':Ext.getCmp("password_s").getValue(),
				'userTel':Ext.getCmp("userTel_s").getValue(),
				'remark':Ext.getCmp("remark_s").getValue(),
				start:0,
				limit:page_size
			 };
			cpd_store.load({});
		};
		reloadData();
	
		function detedit(){
			var selArray = selectModel.getSelections();
			console.log(selArray);
			if (selArray.length == 1) {
				modify_yearscard_detail_win.init(selArray[0]);
				modify_yearscard_detail_win.show();
			} else {
				Ext.Msg.alert('警告', '请选择1条！');
			}
		};
		
		
		
	},
	show : function() {
		yearcardDetailWin.show();
	}
	
};

var showQRcode = function(QRcode,type,id){
	var param = "&type="+type+"&passwd_val=";
	if(QRcode!=null&&QRcode!=''){
	    var data = encodeURI("data="+param+QRcode);
        window.open(webPath +"jsp/marketing/yearscard_code3.jsp?"+data+"&strFooter="+id);
	}else{
		Ext.Msg.alert("提示","passwd_val 为空");
	}
};

