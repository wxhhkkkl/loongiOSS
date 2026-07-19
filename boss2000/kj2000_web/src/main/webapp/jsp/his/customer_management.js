var winwidth = 350; // 增加或修改窗体宽度
var ne_no_s = '';
var car_number_car = '';
var send_command_car = '';
var car_ne_id = '';
var car_company_id = '-1';
var car_company_name = '';
var batch_ne_id = '';
var  car_nextPageType ='';
var c_width = '';
var c_height = '';
var reverseNeNOs = "'aaa000aaa00'";
var target_company_id = -1;
var his_max = 30;
//**************add by nz*************//
var searchValue_org='';

//填充数据？
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/command_findCustomerManagement.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ 
		{
		name : 'customer_id'
	}, {
		name : 'age'
	}, 	{
		name : 'headimgurl'
	}, 	{
		name : 'height'
	},	{
		name : 'weight'
	},	{
		name : 'birthday'
	},	{
		name : 'client_type'
	},	{
		name : 'last_inspect_date'
	},	{
		name : 'report_code'
	}, {
		name : 'sex'
	}, {
		name : 'userTel'
	}, {
		name : 'nick_name'
	}, {
		name : 'create_date'
	}, {
		name : 'province'
	}, {
		name : 'city'
	}, {
		name : 'lb_user_id'
	}])
});




var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});


//数据填充
var checkModelForChoice_car = new Ext.grid.ColumnModel([
//		/*selectModelForChoice_car,*/ {
//			header : "组织名称",
//			width : 180,
//			dataIndex : 'company_name'
//		},
		{
			header : "用户编号",
			width : 100,
			dataIndex : 'customer_id'
		},{
			header : "昵称",
			width : 160,
			dataIndex : 'nick_name',
		},{
			header : "性别",
			width : 60,
			dataIndex : 'sex',
		},{
			header : "年龄",
			width : 60,
			dataIndex : 'age',
		},  {
			header : "手机号码",
			width : 120,
			dataIndex : 'userTel'
		}, {
			header : "身高",
			width : 100,
			dataIndex : 'height',
		}, {
			header : "体重",
			width : 100,
			dataIndex : 'weight',
		}, {
			header : "生日",
			width : 100,
			dataIndex : 'birthday'
		},{
			header : "注册时间",
			width : 160,
			dataIndex : 'create_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
		},  {
			header : "省",
			width : 130,
			dataIndex : 'province'
		},  {
			header : "市",
			width : 130,
			dataIndex : 'city'
		},{
			header : "最近检测日期",
			width : 150,
			dataIndex : 'last_inspect_date',
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
		},  {
			header : "最近一份报告",
			width : 230,
			dataIndex : 'report_code'
		},  {
			header : "人脸ID",
			width : 200,
			hidden:true,
			dataIndex : 'lb_user_id'
		},  {
			header : "用户来源",
			width : 100,
			dataIndex : 'client_type'
		}]);

var selectModelForReverse_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});


var tbar_btn =  new Ext.Toolbar({  
});  

var choiceTable_car = new Ext.grid.GridPanel({
	height : c_height,
	sm : selectModelForChoice_car,
	cm : checkModelForChoice_car,
	viewConfig : {
		forceFit : false,
		autoSrcoll: true,
	},
	store : choiceStore_car,
	tbar : [{
		xtype: 'buttongroup',  
        columns: 19,   
        floatable:true,  
        defaults: {  
            scale: 'small'  
        }, items:[
//                new Ext.form.Label({
//      				text : '组织名称'
//      			}),
//      			new Ext.form.TextField({
//      				id : "company_name_s",
//      				width : 80,
//      				emptyText : '组织名称'
//      			}),
      			

      			new Ext.form.TextField({
      				id : "userTel_s",
      				width : 150,
      				emptyText : '用户手机号'
      			}), 
      			new Ext.form.TextField({
      				id : "nick_name_s",
      				width : 150,
      				emptyText : '昵称'
      			}), 
      			new Ext.form.ComboBox({
					id : 'sex_s',
					width : 70,
					xtype : 'combo',
					editable : false,
					name : 'expire_preiod',
					anchor : '100%',
//					emptyText : '全部',
					fieldLabel : '性别',
					mode : 'local',
					store : new Ext.data.SimpleStore({
						fields : ['value', 'text'],
						data : [['', '男'],['0', '女'],['2', '未知']]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
					value : '',
					listeners:{
						select : function(combo, record, index) {
							_expire_preiod = record.data.value;
						}
					}
				}),
  	        new Ext.form.Label({
				text : '年龄',
			}),
			new Ext.form.TextField({
  				id : "ageBegin_s",
  				width : 80,
  				emptyText : '最小值'
  			}), new Ext.form.TextField({
  				id : "ageEnd_s",
  				width : 80,
  				emptyText : '最大值'
  			}), 
			

				new Ext.form.DateField({
					id : "s_starttime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '注册开始时间',
//					value: currentTime,
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
				
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						var chashu = (npse1 - nps1) / 86400000;
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = nps.setDate(nps.getDate() + 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("e_endtime").setValue(nps3);
						}
						
					}
				}
				}),
				new Ext.form.DateField({
					id : "e_endtime",
					format: 'Y-m-d',
					width : 115,
					emptyText : '注册结束时间',
				/*	value: new Date(),*/
					listeners: {
					change: function() {
						var nps = Ext.getCmp("s_starttime").getValue();
						var nps1 = new Date(nps).getTime();
						var npse = Ext.getCmp("e_endtime").getValue();
						var npse1 = new Date(npse).getTime();
						var chashu = (npse1 - nps1) / 86400000;
						
						if(npse1 < nps1) {
							Ext.Msg.alert("提示", "开始时间不能大于结束时间");
							var nps2 = npse.setDate(npse.getDate() - 1);
							var nps3 = new Date(nps2).format("Y-m-d");
							Ext.getCmp("s_starttime").setValue(nps3);
							}
						
						}
					}
				}),new Ext.form.TextField({
	  				id : "province_s",
	  				width : 100,
	  				emptyText : '所在省'
	  			}), new Ext.form.TextField({
	  				id : "city_s",
	  				width : 100,
	  				emptyText : '所在市'
	  			}), 
       			{
      				text : '查询',
      				id:'search_btn',
      				iconCls :'silk-add',
      				handler : function() {
      							reloadDataBySearch();
      					   }
      			},{
      				text : '重置',
      				iconCls :'silk-add',
      				handler : function() {
      							resetForm();
      					   }
      			},{
					text : '导出',
					type : 'button',
					iconCls :'exporticon',
					id : 'export_button',
					handler : function(item) {
						var count=choiceTable_car.getStore().getCount();
						if(count<1){
							Ext.Msg.alert('提示', '无数据');
							return;
						}
						var param = choiceStore_car.baseParams;
						var url =  webPath + 'mgr/command_findCustomerManagementDC.action?';
						for(name in param){
							url = url+'&'+name+"="+encodeURIComponent(param[name]);
						}
						window.location.href =url;
					}
				}, 
                  ]
		}],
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


function reloadDataBySearch(){
	var userTel = Ext.getCmp("userTel_s").getValue();
//	var company_name = Ext.getCmp("company_name_s").getValue();
	var starttime = Ext.getCmp("s_starttime").getValue();
	var endtime = Ext.getCmp("e_endtime").getValue();
	choiceStore_car.baseParams={
		'userTel':userTel,
		'nick_name':Ext.getCmp("nick_name_s").getValue(),
		'ageBegin':Ext.getCmp("ageBegin_s").getValue(),
		'ageEnd':Ext.getCmp("ageEnd_s").getValue(),
		'sex':Ext.getCmp("sex_s").getValue(),
		'province':Ext.getCmp("province_s").getValue(),
		'city':Ext.getCmp("city_s").getValue(),
		'starttime':starttime,
		'endtime':endtime,
		start:0,
		limit:page_size
	};
	limitQuery('search_btn',choiceStore_car);
	//choiceStore_car.load({});
}

Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();	
		var carMgrPanel = new Ext.Panel({
			renderTo : 'customer_management',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 

			 {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		reloadDataBySearch();
		
});
var tree_tab_change_flag = 1;


function resetForm(){
	
			 Ext.getCmp("userTel_s").setValue();
			 Ext.getCmp("nick_name_s").setValue();
			 Ext.getCmp("sex_s").setValue();
			 Ext.getCmp("s_starttime").setValue();
			 Ext.getCmp("e_endtime").setValue();
			 Ext.getCmp("ageBegin_s").setValue();
			 Ext.getCmp("ageEnd_s").setValue();
			 Ext.getCmp("province_s").setValue();
			 Ext.getCmp("city_s").setValue();
			 //Ext.getCmp("owner_car_s").setValue();
			// Ext.getCmp("create_user_car_s").setValue();
			 //Ext.getCmp("mount_user_car_s").setValue();
}






