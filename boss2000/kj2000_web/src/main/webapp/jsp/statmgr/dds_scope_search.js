var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var   orderBy = '' ;
var  his_max = 30;
var  company_id = '';
var flag1='';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findCompanyRanking.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [  {
			name : 'rownumber'
		},{
			name : 'company_id'
		},
		{
			name : 'inspect_count'
		},{
			name : 'valid_inspect_count'
		},
		{
			name : 'province_company_name'
		},{
			name : 'province_company_code'
		},
		{
			name : 'wxpay_count'
		},
		{
			name : 'pay_sum'
		}, {
			name : 'device_cnt'
		}, {
			name : 'trans'
		}, {
			name : 'onlineTime'
		}, {
			name : 'company_name'
		}, {
			name : 'workTime'
		}, {
			name : 'aveOnlineTime'
		}]),
     remoteSort: true
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	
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
	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
/*	selectModelForChoice_stat,*/
          new Ext.grid.PageRowNumberer({
           header:'序号',
           width : 35
              }),{
    			header : "一级组织",
    			width : 180,
    			dataIndex : 'province_company_name'
    		},{
    			header : "客户编码",
    			width : 80,
    			dataIndex : 'province_company_code'
    		},{
    			header : "组织名称",
    			width : 180,
    			dataIndex : 'company_name'
    		},
			{
				header : "组织Id",
				width : 150,
				dataIndex : 'company_id',
				hidden : true
			},
			{
    			header : "总检测数",
    			width : 100,
    			sortable: true,
    			remoteSort: true,
    			dataIndex : 'inspect_count',
    		}, {
    			header : "净检测数",
    			width : 100,
    			sortable: true,
    			remoteSort: true,
    			dataIndex : 'valid_inspect_count',
    		}, {
    			header : "现金支付数",
    			width : 100,
    			sortable: true,
    			remoteSort: true,
    			dataIndex : 'wxpay_count',
    		},
    		{
    			header : "支付金额",
    			width : 100,
    			sortable: true,
    			remoteSort: true,
    			dataIndex : 'pay_sum',
    		}, {
    			header : "设备数",
    			width : 100,
    			sortable: true,
    			remoteSort: true,
    			dataIndex : 'device_cnt',
    		}, {
    			header : "转化率",
    			width : 100,
    			sortable: true,
    			remoteSort: true,
    			dataIndex : 'trans'
    		}, {
    			header : "在线时长",
    			width : 100,
    			hidden:true,
    			dataIndex : 'onlineTime',
    				hidden : true
    		}, {
    			header : "设备运营时间",
    			width : 100,
    			hidden:true,
    			dataIndex : 'workTime'
    		},
    		{
    			header : "组织平均运营时间",
    			width : 100,
    			hidden:true,
    			dataIndex : 'aveOnlineTime'
    		},
    		
    		{
    			header: "详情",
    			dataIndex:"查看",
    			width:200,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    				/*return " <button type='button' onclick='jump("+record.get('company_id')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('company_id')+")'>详情</a>";
    				},
    		}]);
	

	
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
      			
//				new Ext.form.Label({
//					text : '时间查询:'
//				}),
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
					/*value: new Date(),*/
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
								var url =  webPath + 'mgr/statMrg_findCompanyRankingDC.action?';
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
					})
			});
	function reloadData(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'company_id':company_id,
				'startDate' : Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
 				'endDate' : Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		 limitQuery('searchbtn',choiceStore_stat);
      }
	
	function jump(company_id){
		var stime = Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d');
		var etime = Ext.util.Format.date(Ext.getCmp("e_endtime").getValue(),'Y-m-d');
		Ext.Ajax.request({
            url:'agency_analyze.jsp',
            params:{company_id:company_id},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	/*  document.location.href="agency_analyze.jsp?company_id="+company_id+"&startDate="+stime+"&endDate="+etime;*/
            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
            	  var curtab = 'docs-组织收入日分析';
            	  parenttab.remove(curtab);
            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/agency_analyze.jsp?company_id="+company_id+"&startDate="+stime+"&endDate="+etime, "组织收入日分析");
              }
            }
		});
	}
	
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'startDate' :Ext.util.Format.date(Ext.getCmp("s_starttime").getValue(),'Y-m-d'),
				'company_id':company_id,
				'endDate' : '',
				'sort' :'pay_sum',
				'dir' :'DESC',
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		 limitQuery('searchbtn',choiceStore_stat);
      }
	function resetForm(){
		Ext.getCmp("s_starttime").setValue(currentTime);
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
		expandPath3(node,treepaneltrack2,'west_panel');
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
	var stat_panel = new Ext.Panel({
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
			} ],
			renderTo : '"dds_scope_search_div"'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'search';
//	    reloadDataInit();
	    
});
