var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
 var g_company_id = '';  
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findDeviceAveGet.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'ne_id'
		},{
			name : 'sn_num'
		}, {
			name : 'device_name'
		}, {
			name : 'scene_name'
		}, {
			name : 'avePaid'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	/*selectModelForChoice_stat,*/
			{
				header : "设备Id",
				width : 150,
				dataIndex : 'ne_id',
				hidden : true
			},{
    			header : "SN",
    			width : 150,
    			dataIndex : 'sn_num',
    		}, {
    			header : "别名",
    			width : 150,
    			dataIndex : 'device_name'
    		}, {
    			header : "场景",
    			width : 150,
    			dataIndex : 'scene_name',
    		}, {
    			header : "平均收入",
    			width : 150,
    			dataIndex : 'avePaid',
    		},{
    			header: "详情",
    			dataIndex:"查看",
    			width:160,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    			/*	return " <button type='button' onclick='jump("+record.get('ne_id')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('ne_id')+")'>详情</a>&nbsp;&nbsp;&nbsp;&nbsp;";
    				},
				
    		}]);	
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
				        new Ext.form.Label({
						text : '平均收入 :'
				        }),
				        new Ext.form.TextField({
						id : "avePaid",
						width : 115,
						emptyText : '平均收入'
				        }),
						new Ext.form.Label({
							text : '时间范围:'
						}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: new Date().add(Date.DAY, -1),
							listeners: {
							change: function() {
								var nps = Ext.getCmp("starttime").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("endtime").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								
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
							value: new Date(),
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
						}),
						{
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
								start_value = '' ;
							    date_value = '';
							    if(param['endDate'] != null && param['endDate'] != ''){
									var date = new Date(param['endDate']);  
								    date_value=date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + date.getMinutes() + ':' + date.getSeconds();  
								}
								if(param['startDate'] != null && param['startDate'] != ''){
									var datetwo = new Date(param['startDate']);  
									start_value=datetwo.getFullYear() + '-' + (datetwo.getMonth() + 1) + '-' + datetwo.getDate() + ' ' + datetwo.getHours() + ':' + datetwo.getMinutes() + ':' + datetwo.getSeconds(); 
								}
								param['startDate'] = start_value;
								param['endDate'] =  date_value ;
								var url =  webPath + 'mgr/statMrg_findDeviceAveGetDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								
							/*	var avePaid = Ext.getCmp('avePaid').getValue();
								var starttime = Ext.getCmp("starttime").getValue();
								var endtime = Ext.getCmp("endtime").getValue();
								start_value = '' ;
							    date_value = '';
								if(starttime != null && starttime != ''){
									var datetwo = new Date(starttime);  
									start_value=datetwo.getFullYear() + '-' + (datetwo.getMonth() + 1) + '-' + datetwo.getDate() + ' ' + datetwo.getHours() + ':' + datetwo.getMinutes() + ':' + datetwo.getSeconds(); 
								}
								if(endtime != null && endtime != ''){
									var date = new Date(endtime);  
								    date_value=date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + date.getMinutes() + ':' + date.getSeconds();  
								}
								 window.location.href =  webPath + 'mgr/statMrg_findDeviceAveGetDC.action?'
								 + '&avePaid=' + avePaid
								 + '&startDate=' + start_value
								 + '&endDate=' +  date_value
								 + '&nextPageType=' +  voltage_nextPageType
								 + '&company_id=' +  g_company_id;*/
							}
						},  '-'],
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
				'avePaid' : Ext.getCmp("avePaid").getValue(),
				'startDate' : Ext.getCmp("starttime").getValue(),
				'endDate' : Ext.getCmp("endtime").getValue(),
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	
	function jump(ne_id){
		var stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
		var etime = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
		Ext.Ajax.request({
            url:'income_Analysis.jsp',
            params:{ne_id:ne_id},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	  document.location.href="income_Analysis.jsp?deviceId="+ne_id+"&startDate="+stime+"&endDate="+etime;
              }
            }
		})
	}
	
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'avePaid' : '',
				'company_id' : '',
				'startDate' : '',
				'endDate' : '',
				start:0,
				limit:page_size
		 };
		 choiceStore_stat.load({});
      }
	function resetForm(){
		Ext.getCmp("avePaid").setValue();
		Ext.getCmp("starttime").setValue();
		Ext.getCmp("endtime").setValue();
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
		        		'nextPageType' : voltage_nextPageType,
		        		'company_id':company_id,
		        		'avePaid' : Ext.getCmp("avePaid").getValue(),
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
			renderTo : 'average_income'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	   voltage_nextPageType = 'treesearch';
	    reloadDataInit();
});

