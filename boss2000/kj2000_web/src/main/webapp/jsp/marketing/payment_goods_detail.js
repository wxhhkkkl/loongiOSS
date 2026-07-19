window.payment_goods_detail_win = {
	paymentGoodsDetailWin:null,
	init : function(goodsOrderId,orderNum) {
		
		var cpd_store = new Ext.data.Store({
			proxy : new Ext.data.HttpProxy({
				method : 'POST',
				url : platformPath+'market/paymentGoodsDetail/queryByOrderId',
			}),
			reader : new Ext.data.JsonReader(
					{
						root : 'result',
//						totalProperty : 'result.total'
					},  
					[
						{
							name : 'detailId'
						},{
							name : 'orderNum'
						},{
							name : 'goodsOrderId'
						},
						{
							name : 'goodsImg'
						},
						{
							name : 'goodsUrl'
						},
						{
							name : 'goodsDetail'
						},{
							name : 'goodsType'
						},
						{
							name : 'packageCount'
						},
						{
							name : 'maxUseCount'
						},
						{
							name : 'validDuration'
						},
						{
							name : 'purchaseInstructions'
						},
						{
							name : 'useRules'
						},
						{
							name : 'goodsId'
						},
						{
							name : 'goodsName'
						},
						{
							name : 'goodsOriginalPrice'
						},{
							name : 'goodsPrice'
						},{
							name : 'goodsCount'
						},{
							name : 'goodsCountSum'
						},{
							name : 'goodsDiscount'
						},{
							name : 'goodsTotalPrice'
						},{
							name : 'vipCards'
						},{
							name : 'batchNo'
						},{
							name : 'companyId'
						},{
							name : 'remark'
						},{
							name : 'resType'
						}
			])
		});
	
		
		//填充
		var cpd_columnMode =new Ext.grid.ColumnModel([
			new Ext.grid.RowNumberer(),
				{
					header : "订单号",
					width : 150,
					dataIndex : 'orderNum',
				},{
					header : "商品ID",
					width : 40,
					hidden:true,
					dataIndex : 'goodsId',
				},{
					header : "商品名称",
					width : 150,
					dataIndex : 'goodsName',
				},{ 
			  		header: "图片",
			  		dataIndex:"goodsImg",
			  		width:190,
			  		 renderer : function(value,record,cellmeta,rowIndex,columnIndex,store) {
			  			var banner_img = cellmeta.json.goodsImg;
			  		    return "<img src='"+banner_img+"'  width='100%' height='80px' />";
			  		  },
			  		  sortable : true
			  	},	{
	          		header : "图片URL",
	          		width : 60,
	          		hidden:true,
	          		dataIndex : 'goodsImg',
	          	}, {
					header : "商品原价",
					width : 70,
					dataIndex : 'goodsOriginalPrice',
				},{
					header : "商品现价 ",
					width : 70,
					dataIndex : 'goodsPrice',
				},{
					header : "商品数量",
					width : 70,
					dataIndex : 'goodsCount',
				},{
					header : "购买商品总数量 ",
					width : 120,
					dataIndex : 'goodsCountSum',
				},{
					header : "商品折扣 ",
					width : 70,
					dataIndex : 'goodsDiscount',
				},{
					header : "商品总价 ",
					width : 70,
					dataIndex : 'goodsTotalPrice',
				},
	          	{
	          		header : "商品描述",
	          		width : 225,
	          		dataIndex : 'goodsDetail',
	          		renderer:function(value, meta, record) {
		          	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
		          	       return value;
		          	    }
	          	}, 
	          	{
	          		header : "商品链接",
	          		width : 180,
	          		dataIndex : 'goodsUrl',
	          	    renderer:function(value, meta, record) {
	          	    	if(value){
	          	    		 meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
	  	          	       return "<a href="+value+" target='_blank'>"+value+"</a>";
	          	    	}
	          	      return '';
	          	    }
	          	},{
					header : "商品类型 ",//类型：1:年卡 2:套餐次数
					width : 70,
					renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
						if(value === 1){
						return '年卡';
					}else if(value === 2){
						return '套餐次数';
					}else{
						return value;
					};
					},
					dataIndex : 'goodsType'
				},{
					header : "vip卡批次",
					width : 100,
					dataIndex : 'batchNo',
	          		renderer:function(value, meta, record) {
		          	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
		          	       return value;
		          	    }
				},{
					header : "vip卡号",
					width : 100,
					dataIndex : 'vipCards',
	          		renderer:function(value, meta, record) {
		          	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
		          	       return value;
		          	    }
				},{
					header : "机构ID",
					width : 40,
					hidden:true,
					dataIndex : 'companyId',
				},{
					header : "商品套餐数量",
					width : 85,
					dataIndex : 'packageCount',
				},{
					header : "最大使用次数 ",
					width : 85,
					dataIndex : 'maxUseCount',
				},{
					header : "有效时间(天) ",
					width : 85,
					dataIndex : 'validDuration',
				},{
	          		header : "购买须知",
	          		width : 125,
	          		dataIndex : 'purchaseInstructions',
	          		renderer:function(value, meta, record) {
		          	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
		          	       return value;
		          	    }
	          	},	{
	          		header : "使用规则",
	          		width : 125,
	          		dataIndex : 'useRules',
	          		renderer:function(value, meta, record) {
		          	       meta.attr ='style="white-space:normal;word-break:break-all;"'; //实现自动换行功能
		          	       return value;
		          	    }
	          	}, 
				
				{
					header : "资源类型",//资源类型 1:代理商 2:设备
					width : 70,
					hidden:true,
					renderer:function(value,record,cellmeta,rowIndex,columnIndex,store){
						if(value === 1){
							return '代理商';
						}else if(value === 2){
							return '设备';
						}else{
							return value;
						};
					},
					dataIndex : 'payStatus'
				},
		
			
				{
					header : "备注",
					width : 100,
					dataIndex : 'remark',
				}
			]);
		var cpd_grid = new Ext.grid.GridPanel({
			cm : cpd_columnMode,
			viewConfig : {forceFit : false},
			store : cpd_store,
			
//			bbar :new Ext.PagingToolbar({
//				id :'ptb_cpd',
//				pageSize : page_size,
//				store :cpd_store,
//				displayInfo :true,
//				displayMsg :'显示第 {0} 条到 {1} 条记录，一共 {2} 条',
//				emptyMsg :"没有记录"
//			})
		});
		
		//窗口
		paymentGoodsDetailWin = new Ext.Window({
			title : '子订单（'+orderNum+'）',
			closable : true,
			width : 900,
			modal : true,
			height : 550,
			closeAction : 'close',
			plain : true, 
			layout : "fit",
			buttons : [ {
				text : '关闭',
				handler : function() {
					paymentGoodsDetailWin.close();
				}
			} ]
		});
		paymentGoodsDetailWin.add(cpd_grid);
		
		function reloadData(){
			cpd_store.baseParams={
				'goodsOrderId':goodsOrderId
			 };
			cpd_store.load({});
		};
		reloadData();
	
		
	},
	show : function() {
		paymentGoodsDetailWin.show();
	}
	
};



