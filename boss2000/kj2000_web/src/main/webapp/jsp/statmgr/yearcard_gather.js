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
		url : webPath + 'mgr/statMrg_findYearCardReportform.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	},  [ 
		{
			name : 'company_id'
		},{
			name : 'yearcard_detail_id'
		},{
			name : 'company_name'
		},{
			name : 'passwd_val'
		},{
			name : 'yearcard_type'
		},{
			name : 'yearcard_times'
		},{
			name : 'left_times'
		},{
			name : 'used_count'
		},{
			name : 'remark'
		},{
			name : 'enable_status'
		},{
			name : 'batch_no'
		},{
			name : 'create_date'
		}
	])
});
	var selectModelForChoice_stat = new Ext.grid.CheckboxSelectionModel({
		checkOnly : false,
		singleSelect : false
	});
	//表——填充	
	var checkModelForChoice_stat = new Ext.grid.ColumnModel({
		columns:[
		//组件2：序号
		new Ext.grid.RowNumberer({width :23}),
							{ 
					      		header : "ID",
					      		hidden:true,
					      		dataIndex : 'yearcard_detail_id',
					      	}, 
					      	{
					      		header : "买家",
					      		width : 180,
					      		dataIndex : 'company_name',
					      	}, 
					      	{
					      		header : "年卡",
					      		width : 110,
					      		dataIndex : 'passwd_val',
					      	}, 
					      	{
					      		header : "批次号",
					      		width : 110,
					      		dataIndex : 'batch_no',
					      	}, {
					      		header : "年卡备注",
					      		width : 120,
					      		dataIndex : 'remark',
					      		renderer:function(value, meta, record) {

			          				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能

				          	       return value;

				          	    }
					      	}, {
					    		header : "状态",
					    		width : 52,
					    		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
					    			var enable_status = cellmeta.json.enable_status;
					    			if(enable_status == 1){
					    				return '可用';
					    			}else{
					    				return '不可用';
					    			};
					    		},
					    		dataIndex : 'enable_status'
					    	},
					      	{
					      		header : "年卡次数",
					      		width : 80,
					      		dataIndex : 'yearcard_times',
					      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
					      			var left_times = cellmeta.json.left_times;
					      			if(left_times<0 &&  cellmeta.json.yearcard_type==3){
					      				return '--';
					      			}
					      			return value;
					      		}
					      	}, 
					      	{
					      		header : "剩余次数",
					      		width : 80,
					      		dataIndex : 'left_times',
					      		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
					      			var left_times = cellmeta.json.left_times;
					      			if(left_times<0 &&  cellmeta.json.yearcard_type==3){
					      				return '--';
					      			}
					      			return value;
					      		}
					      	}, 
					      	{
					      		header : "已用次数",
					      		width : 80,
					      		dataIndex : 'used_count'
					      	}, 
					      	{
					      		header : "年卡类型",
					      		width : 90,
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
				          		header : "创建时间",
				          		width : 125,
				          		dataIndex : 'create_date',
				          		renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
				          			var create_date = cellmeta.json.create_date;
				        			var validity_time = '';
				        			if(create_date){
				        				validity_time = new Date(create_date.time).format("Y-m-d H:i:s");
				        			}
				        			return validity_time;
				          		}
				          	}, 
					      	{
				    			header: "详情",
				    			dataIndex:"查看",
				    			width:120,
				    			renderer: 
				    			function(value, cellmeta, record, rowIndex, columnIndex, store){
									return	"<span style='white-space:pre;'>"
											+'<a href="javascript:void(0)" onclick="openInfo(\'' 
											+ record.data.passwd_val + '\', \'' 
											+ record.data.company_id + '\')">明细</a>'
											+
											'   <a href="javascript:void(0)" onclick="jump(\'' 
											+ record.data.yearcard_detail_id + '\', \'' 
											+ record.data.company_id + '\')">日分析</a>'
											+"</span>";
				    				},
								
				    		}
				    		],
				defaults:{ 
					align:'center',
					height:80
					},
					
				});
	function openInfo(passwd_val,cid){
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		Ext.Ajax.request({
            url:'income_detail.jsp',
            params:{company_id:company_id,pay_num:passwd_val,_isQueryChildren:_isQueryChildren},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
            	  var curtab = 'docs-支付明细';
            	  parenttab.remove(curtab);
            	  var url = "company_id="+company_id+"&pay_num="+passwd_val+"&_isQueryChildren="+_isQueryChildren;
            	console.log(url);
            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/income_detail.jsp?"+url, "支付明细");
              }
            }
		});
	}
	
	function jump(yearcard_detail_id,company_id){
		var start = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d');
		var endtime = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d');
		var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
		Ext.Ajax.request({
            url:'yearcard_analyze.jsp',
            params:{company_id:company_id,yearcard_detail_id:yearcard_detail_id,startDate:start,endtime:endtime,_isQueryChildren:_isQueryChildren},//参数列表
            callback:function(options,success,response){//回调函数
              if(success){
            	  var parenttab = parent.Ext.getCmp('doc-body');   //获得父tabpanel，tabs为父页签的id
            	  var curtab = 'docs-年卡使用日分析';
            	  parenttab.remove(curtab);
            	  var url = "company_id="+company_id+"&yearcard_detail_id="+yearcard_detail_id+"&startDate="+start+"&endDate="+endtime+"&_isQueryChildren="+_isQueryChildren;
            	
            	  parenttab.loadClass($("#URLH").val()+"jsp/statmgr/yearcard_analyze.jsp?company_id="+company_id+"&yearcard_detail_id="+yearcard_detail_id+"&startDate="+start+"&endDate="+endtime+"&_isQueryChildren="+_isQueryChildren, "年卡使用日分析");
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
				        }),
				        new Ext.form.ComboBox({
				            id : 'enable_status_s',
				            width : 60,
				            editable : false,
				            name : 'yearcard_type',
				            mode : "local",
				            emptyText : '状态',
				            store : new Ext.data.SimpleStore({
				                fields : [ 'id', 'name' ],
				                data : [['-1','全部'],['1','可用'],['0','不可用']]
				            }),
				            triggerAction:'all',
				            valueField : 'id',
				            value:'1',
				            displayField : 'name'
				        }),
				        new Ext.form.TextField({
							id : "remark_s",
							width : 100,
							emptyText : '年卡备注',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),
						new Ext.form.TextField({
							id : "passwd_val_s",
							width : 110,
							emptyText : '年卡密钥',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),
						new Ext.form.TextField({
							id : "batch_no_s",
							width : 110,
							emptyText : '批次号',
							listeners : {
								'blur' : function(field){
									field.setValue(field.getValue().trim());
								}
							},
						}),
				        new Ext.form.DateField({
							id : "starttime",
							format: 'Y-m-d',
							width : 110,
							emptyText : '生成时间-开始',
//							value :currentTime,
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
							width : 110,
							emptyText : '生成时间-结束',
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
							id:'searchbtn',
							iconCls :'silk-add',
							handler : function() {
								voltage_nextPageType = 'search';
								reloadData();
							}
						},'-',{
							text : '重置',
							iconCls :'silk-add',
							handler : function() {
								resetForm();
							}
						} ,'-',{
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
								var url =  webPath + 'mgr/statMrg_findYearCardReportformDC.action?';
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
		var start = Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:i:s');
		var end = Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d 23:59:59');
		choiceStore_stat.baseParams={
				'nextPageType' : voltage_nextPageType,
				'isQueryChildren':Ext.getCmp("isQueryChildren").getValue()?1:0,
				'company_id':company_id,
				'yearcard_type' : Ext.getCmp("yearcard_type_s").getValue(),
				'remark': Ext.getCmp("remark_s").getValue(),
				'passwd_val': Ext.getCmp("passwd_val_s").getValue(),
				'batch_no': Ext.getCmp("batch_no_s").getValue(),
				'enable_status': Ext.getCmp("enable_status_s").getValue(),
				'starttime' : start ,
				'endtime' : end,
				start:0,
				limit:page_size
		 };
		limitQuery('searchbtn',choiceStore_stat,true);
      }
	
	
	
	function resetForm(){
		Ext.getCmp("starttime").setValue();
		Ext.getCmp("endtime").setValue();
		Ext.getCmp("remark_s").setValue();
		Ext.getCmp("enable_status_s").setValue('1');
		Ext.getCmp("batch_no_s").setValue();
		Ext.getCmp("passwd_val_s").setValue();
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
	
	 var bbarStore = function(){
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
				url : webPath+'mgr/statMrg_findYearcardDetailSum.action',
				data : data,
				   dataType : "json", // 返回的数据类型，设置为JSONP方式
		           jsonp : 'callback', //指定一个查询参数名称来覆盖默认的 jsonp 回调参数名 callback
		           jsonpCallback: 'handleResponse', //设置回调函数名
				success : function(data) {
					var je = '';
					var dd = '';
					if(data==null ||data.data[0] == null){
						je = 0;
						dd = 0;
					}else{
						je = data.data[0].yearcardSum  ;
						dd = data.data[0].useCountSum  ;
					}
					var  tj = '<div align="center"><font size="2em" color="black">'+'本次查询总卡数：'+'<font size="2em" color="black">'+je+'</font>,</font><font size="2em" color="black">'+'总使用次数：'+'<font size="2em" color="black">'+dd+'</font>次。</font></div>';
					 document.getElementById('mylabel1').innerHTML =tj;
					 limitQueryFlag=true;
				},
				error : function(data){
					limitQueryFlag=true;
				}
				
			});
	 };
  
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
			},{
			region: "south",
			   xtype : 'label',
		        id : 'mylabel1',
		        html : "年卡汇总",
			}],
			renderTo : 'yearcard_gather'
		});
	// 页面尺寸发生改变
	Ext.EventManager.onWindowResize(function() {
		var viewSizeObj = Ext.getBody().getViewSize();
		stat_panel.setSize(viewSizeObj.width, viewSizeObj.height);
	});
	  
});
