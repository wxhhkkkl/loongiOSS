var  viewSizeObj = Ext.getBody().getViewSize();
var winwidth = 450; // 增加或修改窗体宽度
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;

var  voltage_nextPageType = '';
var company_id = '';
var searchValue_org='';

function GetRequest() {   
	   var url = location.search; //获取url中"?"符后的字串   
	   var theRequest = new Object();   
	   if (url.indexOf("?") != -1) {   
	      var str = url.substr(1);   
	      strs = str.split("&");   
	      for(var i = 0; i < strs.length; i ++) {   
	    	  var value = unescape(strs[i].split("=")[1]);
	         theRequest[strs[i].split("=")[0]]=isBlank(value)?'':value;   
	      }   
	   } 
	   return theRequest;   
	   
	}   

var Request = new Object();
Request = GetRequest();
var _expire_preiod = checkValue(Request['expire_preiod']);
var _surplus_inspected_count;


var choiceStore_column=[{
	name : 'ne_id'
},
{
	name : 'company_id'
},{
	name : 'company1_id'
},{
	name : 'hierarchy'
},
{
	name : 'province_company_name'
},{
	name : 'province_company_code'
},
{
	name : 'company_name'
}, {
	name : 'ne_no'
}, {
	name : 'device_name'
}, {
	name : 'rent_start_date'
}, {
	name : 'expiry_date'
}, {
	name : 'rent_status'
}, {
	name : 'recharge_insepect_count'
}, {
	name : 'inspected_count'
}];

var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/device_getDeviceExpire.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		}, choiceStore_column )
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({columns:[
	selectModelForChoice_stat,
     		 {
    			header : "设备Id",
    			width : 120,
    			dataIndex : 'ne_id',
    			hidden : true
    		}, {
    			header : "一级组织Id",
    			width : 120,
    			dataIndex : 'company1_id',
    			hidden : true
    		},  {
    			header : "设备hierarchy",
    			width : 120,
    			dataIndex : 'hierarchy',
    			hidden : true
    		}, {
    			header : "组织Id",
    			width : 120,
    			dataIndex : 'company_id',
    			hidden : true
    		}, {
    			header : "一级组织",
    			width : 150,
    			dataIndex : 'province_company_name'
    		},{
    			header : "客户编码",
    			width : 80,
    			dataIndex : 'province_company_code'
    		},{
    			header : "组织",
    			width : 150,
    			dataIndex : 'company_name'
    		}, {
    			header : "sn码",
    			width : 120,
    			dataIndex : 'ne_no',
    		}, {
    			header : "别名",
    			width : 120,
    			dataIndex : 'device_name',
    		}, {
    			header : "设备开始期",
    			width :120,
    			renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d H:i:s");
    				}
    			   return '';
    			},
    			dataIndex : 'rent_start_date'
    		}, {
    			header : "设备截止期",
    			width :120,
    			renderer: function(val) {
    				if(val){
    					 return new Date(val.time).format("Y-m-d H:i:s");
    				}
    			   return '';
    			},
    			dataIndex : 'expiry_date'//纬度
    		}, {
    			header : "租赁状态",
    			width :80,
    			renderer:rent_status_renderer,
    			dataIndex : 'rent_status'
    		}, {
    			header : "套餐次数",
    			width :100,
    			hidden : true,
    			dataIndex : 'recharge_insepect_count'//纬度
    		}, {
    			header : "已用次数",
    			width :100,
    			hidden : true,
    			dataIndex : 'inspected_count'//纬度
    		}, {
    			header : "套餐剩余次数",
    			width :100,
    			dataIndex : 'validity_inspected_count',
    			renderer: function(value,record,cellmeta,rowIndex,columnIndex,store){
          			var recharge_insepect_count = cellmeta.json.recharge_insepect_count;
          			var inspected_count = cellmeta.json.inspected_count;
          			if(!isBlank(inspected_count)&&!isBlank(recharge_insepect_count)){
          				return recharge_insepect_count-inspected_count;
          			}else if(!isBlank(recharge_insepect_count)){
          				return recharge_insepect_count;
          			}else if(!isBlank(inspected_count)){
          				return '0';
          			};
          			return '';
          		}
    		}]});	

	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				sm : selectModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				new Ext.form.Label({
						id:'isQueryChildrenLabel',
						text : '包含下级:'
					}),	
					isQueryChildrenCheckBox,
      			new Ext.form.TextField({
      				id : "sn_num_s",
      				width : 120,
      				emptyText : '别名/SN'
      			}),
				new Ext.form.ComboBox({
					id : 'expiry_date_s',
					width : 140,
					xtype : 'combo',
					editable : false,
					name : 'expire_preiod',
					anchor : '100%',
					emptyText : '全部',
					fieldLabel : '租期',
					mode : 'local',
					store : new Ext.data.SimpleStore({
						fields : ['value', 'text'],
						data : [['', '全部'],['0', '已过期'], ['1', '一周内过期'],['2', '两周内过期']]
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
				}),new Ext.form.ComboBox({
					id : 'surplus_inspected_count_s',
					width : 140,
					xtype : 'combo',
					editable : false,
					name : 'surplus_inspected_count',
//					anchor : '100%',
					emptyText : '全部',
					fieldLabel : '剩余检测次数',
					mode : 'local',
					store : new Ext.data.SimpleStore({
						fields : ['value', 'text'],
						data : [['', '全部'],['0', '0次'], ['1', '1~100次'],['2', '101~300次'],['3', '301~500次'],['4', '大于500次']]
					}),
					triggerAction : 'all',
					valueField : 'value',
					displayField : 'text',
					value : '',
					listeners:{
						select : function(combo, record, index) {
							_surplus_inspected_count = record.data.value;
						}
					}
				}),
						
						{
							text : '查询',
							id:'searchbtn',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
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
								var url =  webPath + 'mgr/device_getDeviceExpireDC.action?';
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
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id' : company_id,
				'ne_no' : Ext.getCmp("sn_num_s").getValue(),
				'expire_preiod':_expire_preiod,
				'surplus_inspected_count':_surplus_inspected_count,
				start:0,
				limit:page_size,
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,false);
      }
	function resetForm(){
		Ext.getCmp("sn_num_s").setValue();
		 Ext.getCmp("expiry_date_s").setValue();
		 Ext.getCmp("surplus_inspected_count_s").setValue();
	}
	//================树开始====================
	var root_track = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技"  
	});  

	var loader_track = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	loader_track.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});
	loader_track.on("load", function(loader,node){ 
		expandPath3(node,treepaneltrack2,'west_panel',1);
	});
	var treepaneltrack2 = new Ext.tree.TreePanel({  
		    root : root_track,  
		    loader : loader_track,  
		    collapsible: false,  
		    border : true,//表框  
		    autoScroll: true,//自动滚动条  
		    animate : true,//动画效果  
		    rootVisible: false, //根节点是否可见  
	    tbar:[{  
	        iconCls: 'icon-expand-all',  
	        tooltip: '展开',  
	        handler: function(){ 
	        	treepaneltrack2.expandAll();
	        	},  
	        scope: this  
	      }, '-', {  
	        iconCls: 'icon-collapse-all',  
	        tooltip: '收缩',  
	        handler: function(){ 
	        	treepaneltrack2.collapseAll(); 
	        	},  
	        scope: this  
	      }, '-',{  
	          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
	          tooltip: '刷新',  
	          handler : function() {  
	        	  Ext.getCmp("monite_search_company").setValue('');
	        	  searchCompany(treepaneltrack2);
	          }  
	      }, new Ext.form.TextField({
	          width: 160, 
	          id : 'monite_search_company',
	          emptyText:'快速检索组织/客户编码',
	          enableKeyEvents: true,
	          listeners:{
	      		render: function(f){
	      			this.filter = new QM.ux.TreeFilter(treepaneltrack2,{
	      				clearAction : 'expand',
	      				ignoreFolder:false
	      			});
	      		},
	              keyup: {//添加键盘点击监听
	              	
	                  fn:function(t,e){
	                	  if(e.getKey()==13){
	                		  searchCompany(treepaneltrack2);
	                    	}
	                    }
	                }
	      	}
	      }), '-', { 
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '搜索',
			          handler: function(){
			        	  searchCompany(treepaneltrack2);
		              }
		        }]
	});  
	treepaneltrack2.addListener('beforeclick',function(node, e){
		 if(!limitQueryFlag){
			 Ext.Msg.alert("提示","数据加载中,请稍后再试");
			 return false;
		 }
	});
	treepaneltrack2.addListener('click',function(node, e){
			company_id = node.id;
			reloadData();
	});	
	///==============树结束================
Ext.onReady(function() {
	var insurance_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				width : 300,
				id:'west_panel',
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ treepaneltrack2 ]
			},{
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				items : [choiceTable_stat]
			} 
				],
			renderTo : 'a_vendor_ne'
		}
	);
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		insurance_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    
});


