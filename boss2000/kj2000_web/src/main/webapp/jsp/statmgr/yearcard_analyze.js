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
var enable_status='';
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
yearcard_detail_id = Request['yearcard_detail_id'];
starttime = Request['startDate'];
endtime = Request['endDate'];
enable_status=Request['enable_status'];
_isQueryChildren = Request['_isQueryChildren'];
function zd(){
	if(yearcard_detail_id != null && yearcard_detail_id!='' ){
		pd = 1;
	}
}
var choiceStore_stat = new Ext.data.Store({
	
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/statMrg_findYearcrdByDay.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	},  [{
		name : 'yearcard_detail_id'
	},{
		name : 'yearcard_type'
	},{
		name : 'passwd_val'
	},{
		name : 'buyer_id'
	},
	{
		name : 'buyer_name'
	}, {
		name : 'company_id'
	},{
		name : 'company_name'
	},{
		name : 'use_date'
	},{
		name : 'used_count'
	},{
		name : 'remark'
	}
	])
});

	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	var checkModelForChoice_stat = new Ext.grid.ColumnModel([
 			//组件2：序号
 		new Ext.grid.RowNumberer({width:25}),
 			{
 				header : "Id",
 				width : 50,
 				dataIndex : 'yearcard_detail_id',
 				hidden : true
 			},{
 				header : "年卡",
 				width : 120,
 				dataIndex : 'passwd_val'
 			},{
 				header : "年卡备注",
 				width : 140,
 				dataIndex : 'remark',
 				renderer:function(value, meta, record) {

      				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

          	       return value;

          	    }
 			},{
 				header : "买家",
 				width : 180,
 				dataIndex : 'buyer_name'
 			},
// 			{
//     			header : "组织",
//     			width : 180,
//     			dataIndex : 'company_name',
// 			},
 			{
 				header : "使用次数",
 				width : 70,
 				dataIndex : 'used_count',
 			},{
 	      		header : "年卡类型",
 	      		width : 80,
 	      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
 	      			var yearcard_type = cellmeta.json.yearcard_type;
 	      			if(yearcard_type == 1){
	      				return '记名计次卡';
	      			}else if(yearcard_type == 2){
	      				return '不记名计次卡';
	      			}else if(yearcard_type == 3){
	      				return '无限卡';
	      			}
	      			return value;
 	      		},
 	      		dataIndex : 'yearcard_type',
 	      	},{
     			header : "日期",
     			width : 80,
//     			renderer: function(val) {
//     				if(val){
//     					 return new Date(val.time).format("Y-m-d");
//     				}
//     				return '';
//     			},
     			dataIndex : 'use_date'
     		}, 
	      	{
    			header: "详情",
    			dataIndex:"查看",
    			width:80,
    			renderer: 
    			function(value, cellmeta, record, rowIndex, columnIndex, store){
    				console.log(record);
					return	'<a href="javascript:void(0)" onclick="openInfo(\'' 
							+ record.data.passwd_val + '\', \'' 
							+ record.data.use_date + '\')">明细</a>';
    				},
				
    		}]);
	
	
	function openInfo(passwd_val,use_date){
		console.log(use_date);
		var start = use_date;
		var endtime = use_date;
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		Ext.Ajax.request({
            url:'income_detail.jsp',
            params:{pay_num:passwd_val,startDate:start,endDate:endtime,_isQueryChildren:_isQueryChildren},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
            	  var curtab = 'docs-支付明细';
            	  parenttab.remove(curtab);
            	  var url = "company_id="+company_id+"&pay_num="+passwd_val+"&startDate="+start+"&endDate="+endtime+"&_isQueryChildren="+_isQueryChildren;
            	console.log(url);
            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/income_detail.jsp?"+url, "支付明细");
              }
            }
		});
	}
	
	var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
	var choiceTable_stat = new Ext.grid.GridPanel({
				cm : checkModelForChoice_stat,
				viewConfig : {
					forceFit : false
				},
				store : choiceStore_stat,
				tbar : [
						new Ext.form.Label({
						text : '层级汇总:',
						}),				
						isQueryChildrenCheckBox,
						new Ext.form.ComboBox({
				            id : 'yearcard_type_s',
				            width : 100,
				            editable : false,
				            name : 'yearcard_type',
				            mode : "local",
				            emptyText : '年卡类型',
				            store : new Ext.data.SimpleStore({
				                fields : [ 'id', 'name' ],
				                data : [['1','记名计次卡'],['2','不记名计次卡'],['3','无限卡']]
				            }),
				            triggerAction:'all',
				            valueField : 'id',
				            displayField : 'name'
				        }),new Ext.form.TextField({
							id : "remark_s",
							width : 120,
							emptyText : '年卡备注',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),
						new Ext.form.DateField({
							id : "start_time_s",
							format: 'Y-m-d',
							width : 115,
							emptyText : '开始时间',
							value: currentTime ,
							listeners: {
							change: function() {
								var nps = Ext.getCmp("start_time_s").getValue();
								var nps1 = new Date(nps).getTime();
						
								var npse = Ext.getCmp("end_time_s").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = nps.setDate(nps.getDate() + 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("end_time_s").setValue(nps3);
								}
							}
						}
						}),
						new Ext.form.DateField({
							id : "end_time_s",
							format: 'Y-m-d',
							width : 115,
							emptyText : '结束时间',
							listeners: {
							change: function() {
								var nps = Ext.getCmp("start_time_s").getValue();
								var nps1 = new Date(nps).getTime();
								var npse = Ext.getCmp("end_time_s").getValue();
								var npse1 = new Date(npse).getTime();
								var chashu = (npse1 - nps1) / 86400000;
								
								if(npse1 < nps1) {
									Ext.Msg.alert("提示", "开始时间不能大于结束时间");
									var nps2 = npse.setDate(npse.getDate() - 1);
									var nps3 = new Date(nps2).format("Y-m-d");
									Ext.getCmp("start_time_s").setValue(nps3);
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
								var url =  webPath + 'mgr/statMrg_findYearcrdByDayDC.action?';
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
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id' : company_id,
				'yearcard_detail_id' : yearcard_detail_id,
				'yearcard_type' : Ext.getCmp("yearcard_type_s").getValue(),
				'remark' : Ext.getCmp("remark_s").getValue(),
				'starttime' : Ext.util.Format.date(Ext.getCmp("start_time_s").getValue(),'Y-m-d H:i:s'),
				'endtime' :Ext.util.Format.date(Ext.getCmp("end_time_s").getValue(),'Y-m-d 23:59:59'),
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat);
      }
	
	function reloadDataInit(){
		var iqc = 0;
		var stime = starttime;
		var etime = endtime;
		if( pd != 1){
			iqc = Ext.getCmp("isQueryChildren").getValue()?1:0;
			stime = Ext.util.Format.date(Ext.getCmp("start_time_s").getValue(),'Y-m-d');
			etime= Ext.util.Format.date(Ext.getCmp("end_time_s").getValue(),'Y-m-d');
		}else{
			iqc = _isQueryChildren;
			Ext.getCmp("start_time_s").setValue(stime);
			Ext.getCmp("end_time_s").setValue(etime);
			Ext.getCmp("isQueryChildren").setValue(_isQueryChildren);
		}
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':iqc,
				'company_id' : company_id,
				'yearcard_detail_id' : yearcard_detail_id,
				'starttime' : stime,
				'endtime' : etime,
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat);
      }
	function resetForm(){
		Ext.getCmp("start_time_s").setValue(currentTime);
		Ext.getCmp("end_time_s").setValue();
		Ext.getCmp("remark_s").setValue();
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
				renderTo : 'yearcard_analyze'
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
				renderTo : 'yearcard_analyze'
			});
		 
	 }
	
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	    voltage_nextPageType = 'treesearch';
});
