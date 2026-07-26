var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var his_max = 30;
var company_id = '';
var flag1='';
var choiceStore_stat = new Ext.data.Store({
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findSalesmanSummay.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_id'
		}, {
			name : 'company_name'
		},
		{
			name : 'salesman_code'
		}, 
		{
			name : 'username'
		}, {
			name : 'realName'
		},
		{
			name : 'inspect_count'
		},{
			name : 'customer_count'
		}])
	});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
	/*selectModelForChoice_stat,*/
     		 {
    			header : "组织Id",
    			width : 120,
    			dataIndex : 'company_id',
    			hidden : true
    		}, {
    			header : "机构名称",
    			width : 180,
    			dataIndex : 'company_name'
    		}, {
    			header : "业务经理编码",
    			width : 120,
    			dataIndex : 'salesman_code',
    		}, {
    			header : "业务经理登陆名",
    			width : 120,
    			dataIndex : 'username',
    		}, {
    			header : "业务经理名称",
    			width : 120,
    			dataIndex : 'realName',
    		}, {
    			header : "检测总数",
    			width : 120,
    			dataIndex : 'inspect_count',
    		},  {
    			header : "用户总数",
    			width : 120,
    			dataIndex : 'customer_count',
    		}]);
	//
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
					new Ext.form.Label({
	      				text : '包含下级:',
	      			}),				
	      			isQueryChildrenCheckBox,
//		        new Ext.form.Label({
//      				text : '组织名称 :'
//      			}),
//      			new Ext.form.TextField({
//      				id : "company_name",
//      				width : 115,
//      				emptyText : '组织名称'
//      			}),
//						new Ext.form.Label({
//							text : '时间范围:'
//						}),
	      			new Ext.form.TextField({
	      				id : "salesman_code_c",
	      				width : 100,
	      				emptyText : '业务经理号'
	      			}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value:currentTime ,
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
//								if(chashu > his_max) {
//									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//									var nps4 = npse.setDate(npse.getDate() - his_max);
//									var nps5 = new Date(nps4).format("Y-m-d");
//									Ext.getCmp("starttime").setValue(nps5);
//								}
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
//								if(chashu > his_max) {
//									Ext.Msg.alert("提示", "请查看" + his_max + "天之内的数据");
//									var nps4 = npse.setDate(npse.getDate() - his_max);
//									var nps5 = new Date(nps4).format("Y-m-d");
//									Ext.getCmp("starttime").setValue(nps5);
//								}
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
								var param = choiceStore_stat.baseParams;
								var count=choiceTable_stat.getStore().getCount();
								if(count<1){
									Ext.Msg.alert('提示', '无数据');
									return;
								}
								
								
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
								var url =  webPath + 'mgr/statMrg_findSalesmanSummayDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								/*var company =  Ext.getCmp("company_name").getValue();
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
								 window.location.href =  webPath + 'mgr/statMrg_findSummayCompanyDC.action?'
								 + '&company=' + company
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
//				'company' : Ext.getCmp("company_name").getValue(),
				'company_id':company_id,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'salesman_code' : Ext.getCmp("salesman_code_c").getValue(),
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
 				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function reloadDataInit(){
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
//				'company_name' : '',
				'company_id' : company_id,
				'startDate' :  Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' : Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	function resetForm(){
//		Ext.getCmp("company_name").setValue();
		Ext.getCmp("salesman_code_c").setValue();
		Ext.getCmp("starttime").setValue(currentTime);
		Ext.getCmp("endtime").setValue();
	}
	
	 // 底部汇总
	 var bbarStore =  function(){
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
				url : webPath+'mgr/statMrg_findSalesmanSummaySum.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					var pc = '';
					var pd = '';
					if(data.data[0]==null){
						pc = 0;
						pd = 0;
					}else{
						pc = data.data[0].inspect_count ;
						pd = data.data[0].customer_count ;
					}
					var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询总检测：'+'<font size="2em" color="black">'+pc+'</font>单,用户总数<font size="2em" color="black">'+pd+'</font>条</font></div>';
					/*Ext.getCmp('mylabel1').setText('本次查询的汇总结果为：金额总计'+je+'元'+',订单总计'+dd+'单');*/
					 document.getElementById('mylabel1').innerHTML =tj;
					 limitQueryFlag=true;
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
 };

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
	          emptyText:'快速检索',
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
//	    reloadDataInit();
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
			} , { region: "south",
				   xtype : 'label',
			        id : 'mylabel1',
			        html : "查询金额订单数汇总",
				}

			 ],
			renderTo : 'agency_gather'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	  
});
