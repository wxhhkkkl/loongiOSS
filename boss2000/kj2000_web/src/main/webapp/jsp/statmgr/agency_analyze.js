var  viewSizeObj = Ext.getBody().getViewSize();
var  c_width = viewSizeObj.width;
var  c_height = viewSizeObj.height;
var  voltage_nextPageType = '';
var his_max = 30;
var  pd = 0;
var starttime='';
var endtime ='';
var company_id = '';
var _isQueryChildren='';
var flag1='';
function GetRequest() {   
	   var url = location.search; //获取url中"?"符后的字串   
	   var theRequest = new Object();   
	   if (url.indexOf("?") != -1) {   
	      var str = url.substr(1);   
	      strs = str.split("&");   
	      for(var i = 0; i < strs.length; i ++) {   
	         theRequest[strs[i].split("=")[0]]=unescape(strs[i].split("=")[1]);   
	      }   
	   }   
	   return theRequest;   
	}   

var Request = new Object();
Request = GetRequest();
company_id = Request['company_id'];
starttime = Request['startDate'];
endtime = Request['endDate'];
_isQueryChildren = Request['_isQueryChildren'];
function zd(){
	if(company_id != null && company_id!='' ){
		pd = 1;
	}
}
var choiceStore_stat = new Ext.data.Store({
	
		proxy : new Ext.data.HttpProxy({
			method : 'POST',
			url : webPath + 'mgr/statMrg_findCompanyPaidByDay.action'
		}),
		reader : new Ext.data.JsonReader({
			root : 'data',
			totalProperty : 'totalCount'
		},  [{
			name : 'company_id'
		},{
			name : 'company_name'
		},{
			name : 'province_company_name'
		},{
			name : 'province_company_code'
		},
		{
			name : 'pay_count'
		}, {
			name : 'device_cnt'
		},{
			name : 'operation_device_cnt'
		},{
			name : 'valid_inspect_count'
		},{
			name : 'pay_count2'
		},{
			name : 'pay_count3'
		},{
			name : 'pay_count4'
		},{
			name : 'trans'
		},{
			name : 'singlePrice'
		},{
			name : 'output'
		},{
			name : 'inspect_count'
		}, {
			name : 'pay_sum'
		}, {
			name : 'pay_day'
		},{
			name : 'check_day_count'
		}
//		{
//			name : 'nowork_count'
//		}, {
//			name : 'remand_device_count'
//		}, 
//		{
//			name : 'onlineDay'
//		},

//		, {
//			name : 'total_count'
//		}
		])
	});


	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
/*	selectModelForChoice_stat,*/
			{
				header : "组织Id",
				width : 120,
				dataIndex : 'company_id',
				hidden : true
			},{
				header : "一级组织",
				width : 180,
				dataIndex : 'province_company_name'
			},{
				header : "客户编码",
				width : 80,
				dataIndex : 'province_company_code'
			},{
    			header : "组织",
    			width : 180,
    			dataIndex : 'company_name',
    		},{
    			header : "组织日收入",
    			width : 100,
    			xtype: 'numbercolumn',
                format: '0.00',
    			dataIndex : 'pay_sum',
    		},{
				header : "设备台数",
				width : 80,
				dataIndex :'device_cnt'
			},{
				header : "运营设备台数",
				width : 100,
				dataIndex : 'operation_device_cnt'
			},{
				header : "日总检测数",
				width : 100,
				dataIndex : 'inspect_count'
			}, {
				header : "净检测数",
				width : 100,
				dataIndex : 'valid_inspect_count'
			},{
				header : "日现金支付数",
				width : 160,
				dataIndex : 'pay_count',
			},{
				header : "日免费支付数",
				width : 100,
				dataIndex : 'pay_count2'
			},{
				header : "日口令支付数",
				width : 100,
				dataIndex : 'pay_count3'
			},{
				header : "日年卡支付数",
				width : 100,
				dataIndex : 'pay_count4'
			},{
				header : "转化率",
				width : 100,
				dataIndex : 'trans'
			},{
				header : "客单价",
				width : 100,
				dataIndex : 'singlePrice'
			},{
				header : "单台日产出",
				width : 100,
				dataIndex : 'output'
			},{
				header : "日活跃台数累计",
				width : 100,
				dataIndex : 'check_day_count'
			},{
    			header : "支付时间",
    			width : 100,
    			dataIndex : 'pay_day'
    		},
//    		, {
//    			header : "每天产生收入的设备数",
//    			width : 160,
//    			dataIndex : 'nowork_count',
//    		}, {
//    			header : "每天未产生收入的设备数量",
//    			width : 160,
//    			dataIndex : 'remand_device_count',
//    		}, 
//    		{
//    			header : "产生收入的设备平均在线时间",
//    			width : 160,
//    			dataIndex : 'onlineDay'
//    		}, 

    		
//    		,{
//    			header : "每日口令应用设备数量",
//    			width : 160,
//    			dataIndex : 'total_count'
//    		}
    		{
    			header: "操作",
    			dataIndex:"查看",
    			width:160,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    				/*return " <button type='button' onclick='jump("+record.get('company_id')+")'>查看</button>"*/
    				return "<a href='javascript:void(0)' color='blue' onclick='jump("+record.get('company_id')+",\""+record.get('pay_day')+"\")'>详情</a>";
    				},
				
    		}]);	
	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
//				        new Ext.form.Label({
//		      				text : '组织'
//		      			}),
//		      			new Ext.form.TextField({
//		      				id : "company_s",
//		      				width : 80,
//		      				emptyText : '组织'
//		      			}), 
						new Ext.form.Label({
						text : '层级汇总:',
						}),				
						isQueryChildrenCheckBox,
//						new Ext.form.Label({
//							text : '时间范围:'
//						}),
						new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: currentTime ,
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
//									var nps4 = nps.setDate(nps.getDate() + his_max);
//									var nps5 = new Date(nps4).format("Y-m-d");
//									Ext.getCmp("endtime").setValue(nps5);
//								}
							}
						}
						}),
						new Ext.form.DateField({
							id : "endtime",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间',
						/*	value: new Date(),*/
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
								
								
								
								
								
								
								var url =  webPath + 'mgr/statMrg_findCompanyPaidByDayDC.action?';
								for(name in param){
									url = url+'&'+name+"="+encodeURIComponent(param[name]);
								}
								window.location.href =url;
								/*var company = Ext.getCmp("company_s").getValue();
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
								 window.location.href =  webPath + 'mgr/statMrg_findCompanyPaidByDayDC.action?'
								 + '&company=' + company
								 + '&startDate=' + start_value
								 + '&endDate=' +  date_value
								 + '&nextPageType=' +  voltage_nextPageType
								 + '&company_id=' +  company_id;*/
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
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
//				'company' : Ext.getCmp("company_s").getValue(),
				'company_id' : company_id,
				'startDate' : Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d'),
				'endDate' :Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d'),
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat);
//		 choiceStore_stat.load({});
      }
	
	function jump(company_id,pay_day){
		_isQueryChildren=Ext.getCmp("isQueryChildren").getValue()?1:0;
		Ext.Ajax.request({
            url:'statmanager_EquipmentIncome.jsp',
            params:{company_id:company_id,pay_day:pay_day,_isQueryChildren:_isQueryChildren},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	 /* document.location.href="statmanager_EquipmentIncome.jsp?company_id="+company_id+"&startDate="+stime+"&endDate="+etime;*/
            	 
            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
            	  var curtab = 'docs-设备收入汇总';
            	  parenttab.remove(curtab);
            	  var url = "company_id="+company_id+"&startDate="+pay_day+"&endDate="+pay_day;
            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/statmanager_EquipmentIncome.jsp?company_id="+company_id+"&startDate="+pay_day+"&endDate="+pay_day+"&_isQueryChildren="+_isQueryChildren,"设备收入汇总");
              }
            }
		});
	}
	
	function reloadDataInit(){
		
		var iqc = 0;
		var stime = starttime;
		var etime = endtime;
		if( pd != 1){
			iqc = Ext.getCmp("isQueryChildren").getValue()?1:0;
			stime = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
			etime= Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
		}else{
			iqc = _isQueryChildren;
			Ext.getCmp("starttime").setValue(starttime);
			Ext.getCmp("endtime").setValue(endtime);
			Ext.getCmp("isQueryChildren").setValue(_isQueryChildren);
		}
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':iqc,
				'company_id' : company_id,
				'startDate' : stime,
				'endDate' : etime,
				start:0,
				limit:page_size
		 };
//		 choiceStore_stat.load({});
		limitQuery('searchbtn',choiceStore_stat);
      }
	function resetForm(){
//		Ext.getCmp("company_s").setValue();
		Ext.getCmp("starttime").setValue(currentTime);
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
			company_id = node.id;
			reloadData();
	});	
	///==============树结束================
	
Ext.onReady(function() {
	
	 zd();
	 var  stat_panel = '';
	 if( pd == 1){
		stat_panel = new Ext.Panel({
				width : 'auto',
				height : c_height,
				layout : 'border',
				items : [{
					region : 'center',
					xtype : 'container',
					layout : 'fit',
					items : [choiceTable_stat]
				} ],
				renderTo : 'agency_analyze'
			});
		reloadDataInit();
	 }else{
		  stat_panel = new Ext.Panel({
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
				renderTo : 'agency_analyze'
			});
		 
	 }
	
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'treesearch';
//	    reloadDataInit();
});
