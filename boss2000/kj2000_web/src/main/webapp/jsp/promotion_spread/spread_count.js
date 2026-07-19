var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var  org_id = '';
var searchValue_org='';
var flag1='';

var teminal_store = new Ext.data.Store({
	fields : ['activity_rule_id', 'activity_rule_name'], 
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/spread_findActivityRule.action'
	}),
	reader : new Ext.data.JsonReader(
		{root : 'data'},
		['activity_rule_id','activity_rule_name'])
	
});
//teminal_store.load({});

//	teminal_store.load({
//        scope: this,
//        callback: function (records, operation, success) {
//            if (records.length > 0) {
//                Ext.getCmp("promotion_activity_s").setValue(teminal_store.getAt(0).data.activity_id);
//            }
//        }
//    });
//var user_store = new Ext.data.Store({
//	fields : ['user_id', 'user_name'], 
//	proxy : new Ext.data.HttpProxy({
//		method : 'POST',
//		url : webPath + 'mgr/spread_findUser.action'
//	}),
//	reader : new Ext.data.JsonReader(
//		{root : 'data'},
//		['user_id','user_name'])
//	
//});
//user_store.load({});
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/spread_findSpreadByDay.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [ 
		{
			name : 'company_name'
		}, 
		{
			name : 'realName'
		},{
			name : 'batch_no'
		}, 
		{
			name : 'discount_name'
		}, {
			name : 'date'
		}, {
			name : 'send_count'
		}, {
			name : 'use_count'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     	 /* selectModelForChoice_stat,*/
		{
			header : "组织",
			width :140,
			dataIndex : 'company_name'
		}, {
			header:"促销员",
			width:100,
			dataIndex:'realName'
		},{
			header:"批次号",
			width:80,
			dataIndex:'batch_no'
		},
    		 {
    			header : "优惠券名称",
    			width : 160,
    			dataIndex : 'discount_name',
    		}, {
    			header : "时间",
    			width : 150,
    			dataIndex : 'date'
    		}, {
    			header : "发放数",
    			width : 100,
    			dataIndex : 'send_count',
    		}, {
    			header : "使用数",
    			width :100,
    			dataIndex : 'use_count'
    		}
    		]);	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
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
						 id : "realName_s",
						 width : 115,
						 emptyText : '促销员'
					}),

					new Ext.form.ComboBox({
						width:150,
						fieldLabel : '优惠券名称',
						id : 'activity_rule_s',
						allowBlank : true,
						emptyText:'优惠券名称',
						hiddenName : 'activity_rule_id',
						valueField :'activity_rule_id',
						displayField :'activity_rule_name',
						mode : 'remote',
						store : teminal_store,
						selectOnFocus : true,
						triggerAction : 'all'
					}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
						value: currentTime,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();

								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("endtime").setValue(nps3);
								}
								
							}
						}
						}),
						new Ext.form.DateField({
							id : "endtime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间',
							/*value: new Date(),*/
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();

								var chashu = (npse1 - nps1) / 86400000;
								

								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("starttime").setValue(nps3);
								}
								
							}
						}
						}),{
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

								
								var url =  webPath + 'mgr/spread_findSpreadCountByDayDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;

							}
						},  '-'],
				 bbar :new Ext.PagingToolbar({
						id :'ptb',
						pageSize : page_size,
						store :choiceStore_stat,
						displayInfo :true,
						displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
						emptyMsg :"没有记录"
					}),
				
			});
	function reloadData(){
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		choiceStore_stat.baseParams={
				'searchType':searchType,
				'company_id' : org_id,
				'isQueryChildren':_isQueryChildren,
				'activity_rule_id' :Ext.getCmp("activity_rule_s").getValue(),
				'user_name' :Ext.getCmp("realName_s").getValue(),
				'starttime' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endtime' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function resetForm(){
		
		Ext.getCmp("starttime").setValue(currentTime);
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("activity_rule_s").setValue();
		Ext.getCmp("realName_s").setValue();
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
	          emptyText:'快速检索组织',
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
//			resetForm();
			org_id = node.id;
			
			reloadData();
	});	

	

	///==============树结束================
	var bbarStore =function(){
//		console.log("1");
		var param = choiceStore_stat.baseParams;
			var data = "";
				for(name in param){
					if(data == ""){
						data +=name+"="+encodeURIComponent(param[name]);
					}else{
						data += '&'+name+"="+encodeURIComponent(param[name]);
					}
					
				}
			$.ajax({
				type : 'POST',
				url : webPath+'mgr/spread_findSpreadByDayCount.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					if(data!=null && data.data!=null){
						var je = '';
						var dd = '';
						if(data.data[0] == null){
							je = 0;
							dd = 0;
						}else{
//							console.log(data);
							je = data.data[0].priceSum  ;
							dd = data.data[0].countSum  ;
						}
						var  tj = '<div align="center"><font size="2em" color="black">'+'发放数总计：'+'<font size="2em" color="black">'+je+'</font>个,</font><font size="2em" color="black">'+'使用数总计：'+'<font size="2em" color="black">'+dd+'</font>个。</font></div>';
						 document.getElementById('mylabel1').innerHTML =tj;
					}
					limitQueryFlag=true;
					
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
  };

 var left_panel = new Ext.Panel({
		region : 'west',
		width : 300,
		id:'west_panel',
		collapsible : true,
		layout : 'fit',
		split:true,
		items : [ treepaneltrack2 ]
	});  

var right_panel = new Ext.Panel({
		region : 'center',
		xtype : 'container',
		layout : 'fit',
		items : [choiceTable_stat]
	
});  
var sounth_panel = new Ext.Panel({
	region: "south",
	   xtype :'label',
   id :'mylabel1',
   html : "查询推广情况汇总",
	});
  
Ext.onReady(function() {
	var stat_panel = '';
	Ext.Ajax.request({
		url: webPath+'mgr/orgUser_findUserRole.action',
		success:function(request,options){
			var json = Ext.util.JSON.decode(request.responseText);
			if(json.roleId==44){
				stat_panel = new Ext.Panel({
					width : 'auto',
					height : c_height,
					layout : 'border',
					 border:false,
					 baseCls: 'my-panel-no-border',
					items : [right_panel,sounth_panel],
					renderTo : 'spread_count_div'
				});
				searchType="2";
				reloadData();
				
			}else{
				stat_panel = new Ext.Panel({
					width : 'auto',
					height : c_height,
					layout : 'border',
					 border:false,
					 baseCls: 'my-panel-no-border',
					items : [left_panel,right_panel,sounth_panel],
					renderTo : 'spread_count_div'
				});
				searchType="1";
			}
		}
	});
	
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	
});
