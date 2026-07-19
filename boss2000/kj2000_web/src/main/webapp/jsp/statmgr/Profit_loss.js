var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',      
			url : webPath + 'mgr/statMrg_findDevicePayLossDetailByDay.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'ne_id'
		},{
			name : 'sn_num'
		}, {
			name : 'alias'
		}, {
			name : 'scene_name'
		}, {
			name : 'output'
		}, {
			name : 'singleDayCost'
		}, {
			name : 'dayloss'
		}, {
			name : 'dayTotalGet'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
     	/*  selectModelForChoice_stat,*/{
	  			header : "设备Id",
				width : 200,
				dataIndex : 'ne_id',
				hidden : true
     	  	},{
    			header : "SN码",
    			width : 200,
    			dataIndex : 'sn_num',
    		}, {
    			header : "别名",
    			width : 200,
    			dataIndex : 'alias',
    		}, {
    			header : "场景",
    			width : 200,
    			dataIndex : 'scene_name',
    		}, {
    			header : "日平均收入",
    			width : 200,
    			dataIndex : 'output'
    		}, {
    			header : "日平均成本",
    			width : 200,
    			dataIndex : 'singleDayCost'
    		},{
    			header : "日平均亏损",
    			width : 200,
    			dataIndex : 'dayloss'
    		},{
    			header : "总亏损额",
    			width : 200,
    			dataIndex : 'dayTotalGet'
    		},{
    			header: "详情",
    			dataIndex:"查看",
    			width:160,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    				/*return " <button type='button' onclick='jump("+record.get('ne_id')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('ne_id')+")'>详情</a>&nbsp;&nbsp;&nbsp;&nbsp;";
    				},
				
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel(
			{
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				        new Ext.form.Label({
		      				text : '盈亏金额'
		      			}),
		      			new Ext.form.TextField({
		      				id : "dayloss_s",
		      				width : 80,
		      				emptyText : '盈亏金额'
		      			}),
						new Ext.form.Label({
							text : '支付时间:'
						}),
						new Ext.form.DateField({
							id : "s_starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: currentTime,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("e_endtime").getValue();
								var npse1 = new Date(npse).getTime();
//								var chashu = (npse1 - nps1) / 86400000;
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
							emptyText : '结束时间',
							value: new Date(),
							listeners: {
							change: function() {
								var nps = Ext.getCmp("s_starttime").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("e_endtime").getValue();
								var npse1 = new Date(npse).getTime();
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("s_starttime").setValue(nps3);
								}
								
							}
						}
						}),{
							text : '查询',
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
						} ],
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
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'dayloss' :Ext.getCmp('dayloss_s').getValue(),
				'starttime' : Ext.getCmp("s_starttime").getValue(),
				'endtime' : Ext.getCmp("e_endtime").getValue(),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	
	function jump(ne_id){
		var stime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
		var etime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
		Ext.Ajax.request({
            url:'income_Analysis.jsp',
            params:{ne_id:ne_id},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	  document.location.href="income_Analysis.jsp?deviceId="+ne_id+"&startDate="+stime+"&endDate="+etime;
              }
            }
		});
	}
	
	
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'dayloss' :'',
				'starttime' : '',
				'endtime' : '',
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function resetForm(){
		Ext.getCmp("dayloss_s").setValue();
		Ext.getCmp("s_starttime").setValue();
		Ext.getCmp("e_endtime").setValue();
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
		expandPath2(node,treepaneltrack2,'west_panel');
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
	        	  treepaneltrack2.getRootNode().reload();
	          }  
	      }, new Ext.form.TextField({
	          width: 80, 
	          id : 'monite_search_company',
	          emptyText:'快速检索'
	      }), '-', { 
			          icon :  webPath + 'img/icon/search_icon.jpg',
			          tooltip: '搜索',
			          handler: function(){
			               var searchValue =Ext.getCmp("monite_search_company").getValue().trim();
			               treepaneltrack2.getLoader().baseParams.tree_search= 'search';
			               treepaneltrack2.getLoader().baseParams.company_name= searchValue;
			               treepaneltrack2.getRootNode().reload();
			               treepaneltrack2.getLoader().baseParams.tree_search= '';
			               treepaneltrack2.expandAll();
		              }
		        }]
	});  
	treepaneltrack2.addListener('click',function(node, e){
			g_company_id = node.id;
			company_id = node.id;
			voltage_nextPageType = 'treesearch';
			choiceStore_stat.baseParams={
					'nextPageType' :voltage_nextPageType,
					'company_id' : company_id,
					start:0,
					limit:page_size
			};
			choiceStore_stat.load({});
	});	
	///==============树结束================
Ext.onReady(function() {
	var stat_panel = new Ext.Panel({
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [{
				region : 'west',
				width : 200,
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
			} ],
			renderTo : 'Profit_loss'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
	    reloadDataInit();
});
