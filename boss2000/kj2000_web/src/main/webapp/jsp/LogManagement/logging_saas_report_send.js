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

var searchValue_org='';
var flag1='';
var choiceStore_car = new Ext.data.Store({
	proxy : new Ext.data.HttpProxy({
		method : 'POST',
		url : webPath + 'mgr/device_findLoggingSaasReportSendHistory.action'
	}),
	reader : new Ext.data.JsonReader({
		root : 'data',
		totalProperty : 'totalCount'
	}, [ {
		name : 'id'//SN码
	}, {
		name : 'report_code'//SN码
	}, {
		name : 'company_id'
	}, {
		name : 'company_name'
	}, {
		name : 'handle_mode'
	}, {
		name : 'req_url'
	}, {
		name : 'req_parameters'
	}, {
		name : 'hierarchy'
	} , {
		name : 'res_data'
	}, {
		name : 'send_status'
	},{
		name : 'send_time'
	}, {
		name : 'create_time',
	}])
});

//=======================================================
Ext.ux.ComboBoxTree = function(){ 
  this.treeId = Ext.id()+'-tree'; 
  this.maxHeight = arguments[0].maxHeight || arguments[0].height || this.maxHeight; 
  this.tpl = new Ext.Template('<tpl for="."><div style="height:'+this.maxHeight+'px"><div id="'+this.treeId+'"></div></div></tpl>'); 
  this.store = new Ext.data.SimpleStore({fields:[],data:[[]]}); 
  this.selectedClass = ''; 
  this.mode = 'local'; 
  this.triggerAction = 'all'; 
  this.onSelect = Ext.emptyFn; 
  this.editable = false; 
  //all:所有结点都可选中 
  //exceptRoot：除根结点，其它结点都可选（默认） 
  //folder:只有目录（非叶子和非根结点）可选 
  //leaf：只有叶子结点可选 
  this.selectNodeModel = arguments[0].selectNodeModel || 'exceptRoot'; 
   
  this.addEvents('afterchange'); 

  Ext.ux.ComboBoxTree.superclass.constructor.apply(this, arguments); 

}; 

Ext.extend(Ext.ux.ComboBoxTree,Ext.form.ComboBox, { 
  expand : function(){ 
          Ext.ux.ComboBoxTree.superclass.expand.call(this); 
          if(this.tree.rendered){ 
                  return; 
          } 

          Ext.apply(this.tree,{height:this.maxHeight, border:false, autoScroll:true}); 
          if(this.tree.xtype){ 
                  this.tree = Ext.ComponentMgr.create(this.tree, this.tree.xtype); 
          } 
          this.tree.render(this.treeId); 
           
          var root = this.tree.getRootNode(); 
          if(!root.isLoaded()) 
                  root.reload(); 

          this.tree.on('click',function(node){ 
                  var selModel = this.selectNodeModel; 
                  var isLeaf = node.isLeaf(); 
                   
                  if((node == root) && selModel != 'all'){ 
                          return; 
                  }else if(selModel=='folder' && isLeaf){ 
                          return; 
                  }else if(selModel=='leaf' && !isLeaf){ 
                          return; 
                  } 
                   
                  var oldNode = this.getNode(); 
                  if(this.fireEvent('beforeselect', this, node, oldNode) !== false) { 
                          this.setValue(node.id); 
                          this.collapse(); 

                          this.fireEvent('select', this, node, oldNode); 
                          (oldNode !== node) ? this.fireEvent('afterchange', this, node, oldNode) : ''; 
                  } 
          }, this); 
	}, 
		
	// 重写onViewClick，使展开树结点是不关闭下拉框      
	onViewClick : function(doFocus) {     
		    var index = this.view.getSelectedIndexes()[0], s = this.store, r = s.getAt(index);     
		    if (r) {     
		        this.onSelect(r, index);     
		    }     
		    if (doFocus !== false) {     
		        this.el.focus();     
		    }     
	},     
		
  setValue : function(id) { 
          try { 
                  if(!Ext.isEmpty(id)){
                          var node; 
                          if(this.tree.getNodeById){ 
                                  node = this.tree.getNodeById(id); 
                          } 
                          if (node) { 
                                  this.node = node; 
                                  var text = node.text; 
                                  this.lastSelectionText = text; 
                                  if (this.hiddenField) { 
                                          this.hiddenField.value = node.id; 
                                  } 
                                  Ext.form.ComboBox.superclass.setValue.call(this, node.id); 
                                  Ext.form.ComboBox.superclass.setRawValue.call(this, text); 
                          } else { 
                                  Ext.form.ComboBox.superclass.setValue.call(this, id); 
                          } 
                  } 
          } catch (e) { 

          } 
          this.value = id; 
  }, 


	getValue : function(){ 
	    return typeof this.value != 'undefined' ? this.value : ''; 
	}, 

  getNode : function(){ 
          return this.node; 
  }, 

  clearValue : function(){ 
          Ext.ux.ComboBoxTree.superclass.clearValue.call(this); 
          this.node = null; 
  }, 
   
  // private 
	destroy: function() { 
	            Ext.ux.ComboBoxTree.superclass.destroy.call(this); 
	            Ext.destroy([this.node,this.tree]); 
	            delete this.node; 
	} 
}); 

Ext.reg('combotree', Ext.ux.ComboBoxTree); 
//============================================================






//================treepanelcar2树开始====================

var vendor_tree_tbar=[{  
    iconCls: 'icon-expand-all',  
    tooltip: '展开',  
    handler: function(){ 
    	treepanelcar2.expandAll();
    	},  
    scope: this,
  }, '-', {  
    iconCls: 'icon-collapse-all',  
    tooltip: '收缩',  
    handler: function(){ 
    	treepanelcar2.collapseAll(); 
    	},  
    scope: this,  
  },{  
          icon :  webPath + 'img/extjs/default/grid/refresh.gif',
          tooltip: '刷新',  
        handler : function() {  
        	Ext.getCmp("monite_search_company").setValue('');
        	searchCompany(treepanelcar2);
        }  
    }, new Ext.form.TextField({
        width: 160, 
        id : 'monite_search_company',
        emptyText:'快速检索组织',
        enableKeyEvents: true,
        listeners:{
    		render: function(f){
    			this.filter = new QM.ux.TreeFilter(treepanelcar2,{
    				clearAction : 'expand',
    				ignoreFolder:false
    			});
    		},
            keyup: {//添加键盘点击监听
            	
                fn:function(t,e){
                	if(e.getKey()==13){
                		searchCompany(treepanelcar2);
                	}
                  }
              }
    	}
    }), '-', { 
		          icon :  webPath + 'img/icon/search_icon.jpg',
		          tooltip: '搜索',
		          handler: function(){
		        	  searchCompany(treepanelcar2);
	              }
	        }];

	
	
	var vendor_root = new Ext.tree.AsyncTreeNode({  
	    id : "root",  
	    text : "北京康加科技有限公司"  
	});
	var tree_vendor_loader = new Ext.tree.TreeLoader({  
	    url : webPath +  'mgr/orgUser_loadOrgAndNeTree.action'
	});  
	tree_vendor_loader.on("beforeload", function(loader, node) {  
	    loader.baseParams.companyId = node.id;  
	});  

	tree_vendor_loader.on("load", function(loader,node){ 
		expandPath3(node,treepanelcar2,'west_panel',1);
	});


//组织树
var treepanelcar2 = new Ext.tree.TreePanel({  
	    root : vendor_root,  
	  
	    loader : tree_vendor_loader,  

		height : c_height,
	    collapsible: false,  
	    border : true,//表框  
	    autoScroll: true,//自动滚动条  
	    animate : true,//动画效果  
	    rootVisible: false, //根节点是否可见  
	    tbar:vendor_tree_tbar
}); 
treepanelcar2.addListener('beforeclick',function(node, e){
	 if(!limitQueryFlag){
		 Ext.Msg.alert("提示","数据加载中,请稍后再试");
		 return false;
	 }
});	
treepanelcar2.addListener('click',function(node, e){
		car_company_name = node.text;
		car_company_id = node.id;
		car_nextPageType = 'treesearch';
		reloadDataBySearch();
});	
//vendor_root.expandAll();
///==============treepanelcar2树结束================

var isQueryChildrenCheckBox = isQueryChildrenCheckBox();
var selectModelForChoice_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});
var checkModelForChoice_car = new Ext.grid.ColumnModel([
		/*selectModelForChoice_car,*/ {
			header : "组织名称",
			width : 180,
			dataIndex : 'company_name',
		} , {
			header : "报告ID",
			width : 230,
			dataIndex : 'report_code',	
		}, {
			header : "模式",
			width : 100,
			dataIndex : 'handle_mode'
		}, {
			header : "接口地址",
			width : 180,
			dataIndex : 'req_url',
			renderer:function(value, meta, record) {
  				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
      	       return value;
      	    }
		},{
			header : "接口入参",
			width : 300,
			dataIndex : 'req_parameters',
			renderer:function(value, meta, record) {
  				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
      	       return value;
      	    }
		}, {
			header : "接口出参",
			width : 130,
			dataIndex : 'res_data',
			renderer:function(value, meta, record) {
  				meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
      	       return value;
      	    }
		}, {
			header : "状态",
			width : 60,
			renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
      			var send_status = cellmeta.json.send_status;
      			if(send_status == 1){
      				return '成功';
      			}else{
      				return '失败';
      			};
      			return value;
      		},
			dataIndex : 'send_status',
		},{
			header : "接口时间",
			width : 160,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
			dataIndex : 'send_time',
		},{
			header : "日志记录时间",
			width : 160,
			renderer: function(val) {
				if(val){
					 return new Date(val.time).format("Y-m-d H:i:s");
				}
			   return '';
			},
			dataIndex : 'create_time',
		},{
	  		header : "操作",
	  		width : 80,
	  		renderer:function(value,cellmeta,record,rowIndex,columnIndex,store){
	  			var data = record.data;
	  			var report_code=data.report_code;
	  			var company_id=data.company_id;
	  			var handle_mode = data.handle_mode;
	  			var req_parameters = data.req_parameters;
	  			var qrData=null;
	  			if(req_parameters && req_parameters.qrData){
	  				qrData = req_parameters.qrData;
	  			}
	  			return	'<a href="javascript:void(0)" onclick="reSend(\'' 
	  			+ report_code + '\', \'' 
				+ company_id + '\', \''
				+ handle_mode + '\', \''
				+ qrData + '\', \''
				+ '\')">重发</a>';
			}
	  	}]);

var selectModelForReverse_car = new Ext.grid.CheckboxSelectionModel({
	checkOnly : false,
	singleSelect : false
});

function reSend(report_code,company_id,handle_mode,qrData){
	if(handle_mode==100){//杏林报告推送
		sendXLReport(report_code);
	}else if(handle_mode==1002){//订单推送
		sendPayOrder(report_code,qrData);
	}else{//默认SaaS报告推送推送
		sendSaasReport(report_code,company_id,handle_mode);
	}
}

var sendJsonPostWithBody=function(url,data){
	$.ajax({
	    type:"post",
	    url: url,
	    dataType:'json',
	    contentType : 'application/json',
	    data : JSON.stringify(data),
	    success: function(res){
	    	console.log(res);
	     if(res.code == "200"){
	    	 Ext.Msg.alert('提示', res.msg);	
	     }else{
	    	 Ext.Msg.alert('提示', res.msg+","+res.code);	
	     }
	    },
		error : function() {
			Ext.Msg.show({
				title : '错误提示',
				msg : '未知错误!',
				buttons : Ext.Msg.OK,
				icon : Ext.Msg.ERROR
			});
		}
	});
};

var sendPost=function(url,data){
	$.ajax({
	    type:"post",
	    url: url,
	    dataType:'Json',
	    data : data,
		success : function(res) {
			var json = Ext.util.JSON.decode(res);
			console.log(json);
			
			if (json.code == "200") {
				var msg=json.msg;
				if(!msg){
					msg="发送成功";
				}
				Ext.Msg.alert('提示:'+json.code, msg);
			} else {
				Ext.Msg.alert('提示', json.msg + "," + json.code);
			}
		},
		error : function() {
			Ext.Msg.show({
				title : '错误提示',
				msg : '未知错误!',
				buttons : Ext.Msg.OK,
				icon : Ext.Msg.ERROR
			});
		}
	});
};


var sendSaasReport = function(reportCode,saasId,handleMode){
	var url='http://wx-ysc.jiankangzhan.com/weiXin/azySendReportSaas';
	var data={
			reportId:reportCode,
			saasId:saasId,
			companyId:saasId,
			handleMode:handleMode,
			clientType:"KJ2000"
		};
	sendPost(url,data);
	
};

var sendPayOrder = function(reportCode,reqParams){
	var url='http://wx-ysc.jiankangzhan.com/api/send/sendPayOrderToSaas?reportId='+reportCode+"&reqParams="+reqParams+"&reqType=4";//1 定时任务 2 支付平台 3 h5 4 2000后台
	var data={};
	sendJsonPostWithBody(url,data);
};


var sendXLReport = function(reportCode,reqParams	){
	var url= 'http://analysisreport-ysc.jiankangzhan.com/v1/send/sendByDateAndSn';
	var data={
			reportId:reportCode
		};
	sendPost(url,data);
};



var tbar_btn =  new Ext.Toolbar({  
 
});  
var currentTimeValue = Ext.util.Format.date(curDate,'Y-m-d 00:00:00');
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
        	new Ext.form.Label({
				id:'isQueryChildrenLabel',
				text : '包含下级:'
			}),	
			isQueryChildrenCheckBox,
//      			new Ext.form.Label({
//       				text : '设备别名 ',
//       			}),
//       			new Ext.form.TextField({
//       				id : "device_name",
//       				width : 120,
//       				emptyText : 'SN/别名'
//       			}), 
       			new Ext.form.TextField({
       				id : "report_code",
       				width : 120,
       				emptyText : '报告ID'
       			}), 
      			new Ext.form.TextField({
      				id : "req_url",
      				emptyText : '接口地址 ',
       				width : 120,
       			}),
       			new Ext.form.TextField({
       				id : "req_parameters",
       				width : 150,
       				emptyText : '接口参数关键词'
       			}),  new Ext.form.ComboBox({
    				id : 'send_status',
    				width : 115,
    	            xtype : 'combo', 
    	            name : 'send_status',  
    	            anchor : '100%',  
    	            emptyText : '状态',  
    	            mode : 'local',  
    	            store : new Ext.data.SimpleStore({  
    	                        fields : ['value', 'text'],  
    	                        data : [['2', '失败'],  
    	                                 ['1', '成功'] 
    	                                 ]
    	                    }),  
    	            triggerAction:'all',  
    	            valueField : 'value',  
    	            displayField : 'text' 
    			}),
       			new Ext.form.Label({
					text : '  日志记录时间从:'
				}),
       			{
            		id: "starttime",
            		anchor:'95%',
            		labelAlign: "right",
            		labelSeparator: "",
            		emptyText : '开始时间',
            		xtype: "textfield",
            		cls:'Wdate',
            		value: currentTimeValue,
            		margin: "5, 0, 0, 5",
            		listeners: {
            			render: function (p) {
            				p.getEl().on('click', function () {
            					WdatePicker({
            						el: 'starttime',
            						lang: 'zh-cn',
            						dateFmt: 'yyyy-MM-dd HH:mm:ss',
            						startDate:'%y-%M-%d 00:00:00'
            					});
            				});
            			}
            		}
               },
               new Ext.form.Label({
					text : '  到:'
               }),{
           		id: "endtime",
        		anchor:'95%',
        		labelAlign: "right",
        		labelSeparator: "",
//        		emptyText : '结束时间',
        		xtype: "textfield",
        		cls:'Wdate',
        		margin: "5, 0, 0, 5",
        		listeners: {
        			render: function (p) {
        				p.getEl().on('click', function () {
        					WdatePicker({
        						el: 'endtime',
        						lang: 'zh-cn',
        						dateFmt: 'yyyy-MM-dd HH:mm:ss',
        						startDate:'%y-%M-%d 00:00:00'
        					});
        				});
        			}
        			
        		}
           },
           {
      				text : '查询',
      				id:'searchbtn',
      				iconCls :'silk-add',
      				handler : function() {
      							car_nextPageType = 'search';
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
						var url =  webPath + 'mgr/device_findLoggingSaasReportSendHistoryDC.action?';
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
				pageSize : 10,
				store :choiceStore_car,
				displayInfo :true,
				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
				emptyMsg :"没有记录"
			})
});



function reloadDataBySearch(){
//	var device_name = Ext.getCmp("device_name").getValue();
	var starttime =Ext.getCmp("starttime").getValue();// Ext.util.Format.date(Ext.getCmp("starttime").getValue(),'Y-m-d H:m:s');
	var endtime = Ext.getCmp("endtime").getValue();// Ext.util.Format.date(Ext.getCmp("endtime").getValue(),'Y-m-d H:m:s');
	var _isQueryChildren = Ext.getCmp("isQueryChildren").getValue()?1:0;
	
	choiceStore_car.baseParams={
		'company_id':car_company_id,
//		'device_name':device_name,
		'report_code':Ext.getCmp("report_code").getValue(),
		'req_url':Ext.getCmp("req_url").getValue(),
		'req_parameters':Ext.getCmp("req_parameters").getValue(),
		'isQueryChildren':_isQueryChildren,
		'starttime':starttime,
		'endtime':endtime,
		'nextPageType':car_nextPageType,
		'send_status':Ext.getCmp("send_status").getValue(),
		start:0,
		limit:10
	};
//	choiceStore_car.load({});
	limitQuery('searchbtn',choiceStore_car);
}


//方法没被调用，废弃
/*function refresh(){
	treepanelcar2.getRootNode().reload();
	reloadData();
	resetForm();
}*/
/*方法没被调用，废弃
function refreshCar(){
	treepanelcar2.getRootNode().reload();
	reloadData();
	resetForm();
}*/

Ext.onReady(function() {
	 	var viewSizeObj = Ext.getBody().getViewSize();
	 	c_width = viewSizeObj.width;
	 	c_height = viewSizeObj.height;
		Ext.QuickTips.init();		
		var carMgrPanel = new Ext.Panel({
			renderTo : 'logging_history',
			width : 'auto',
			height : c_height,
			layout : 'border',
			items : [ 
			          {
				region : 'west',
				width : 300,
				id:'west_panel',
				collapsible : true,
				layout : 'fit',
				split:true,
				items : [ vendor_tree_sheet ]//treepanelcar2
			}
			, {
				region : 'center',
				xtype : 'container',
				layout : 'fit',
				height : c_height,
				items : [ choiceTable_car  ]
			} ]
		});
		
		//car_company_name=treepanelcar2.getRootNode().text;
		//car_company_id=treepanelcar2.getRootNode().id;
		
});
//组织tree sheet页
var vendor_tree_sheet = new Ext.TabPanel({
	id:'vendor_tree_sheet',
	width : 300,
	activeTab : 0,
	items :  [{
		title : '组织列表',
		layout : 'fit',
		items : [treepanelcar2],
		id : 'tab_vendor'
	}/*,{
		title : '区域列表',
		layout : 'fit',
		items : [area_vendor_tree],
		id : 'tab_area'
	}*/]
	
	
});



function resetForm(){
//			Ext.getCmp("device_name").setValue();
			Ext.getCmp("starttime").setValue(currentTimeValue);
			Ext.getCmp("endtime").setValue();
			Ext.getCmp("report_code").setValue();
			Ext.getCmp("req_url").setValue();
			Ext.getCmp("req_parameters").setValue();
			Ext.getCmp("send_status").setValue();
			
}

