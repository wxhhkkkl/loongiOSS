window.info_ne = {
	nePanel : null,
	neWindow : null,

	init : function() {
		nePanel = new Ext.Panel({
			collapsible : false,
			id : 'nePanel',
			region : 'content',
			//bodyStyle:"background-color: #00ff00",
			width : 400,
			height : 230,
		});

		neWindow = new Ext.Window({
			title : '收入详情',
			closable : true,
			width : 450,
			modal : true,
			height : 238,
			closeAction : 'close',
			plain : true,
			//layout: 'border',
			layout : "fit",
			items : [nePanel]
		});
	},

	show : function(ne_id) {
		this.init();
		Ext.Ajax.request({
			url : webPath + 'mgr/device_findReportPay.action',
			params : {
				'ne_id' : ne_id
			},
			method : 'post',
			//async : false,
			success : function(resp, opts) {
				var jsonNe = Ext.util.JSON.decode(resp.responseText);
				var respText = Ext.util.JSON.decode(resp.responseText);
//				var ne = sumswitch(jsonNe);
				if(respText.failure){
//					Ext.Msg.alert('错误信息',respText.msg);
					nePanel.body.update('<p id="p1"'+'<h3> 无相关的数据信息 <h3>'+'</p>');
				}else{
					nePanel.body.update('<p id="p1">' + '<span>' + jsonNe.device_name + '&nbsp;&nbsp;' + jsonNe.ne_no + '&nbsp;&nbsp;' + '</span>' + '</p>' + 
					'<table border="1" id="car_table" >' + 
					'<tr>' + 
					'<td class="td1">今日收入</td>' + '<td class="td2">' + jsonNe.sum_day + '</td>' + 
					'</tr>' + 
					'<tr>' + 
					'<td class="td1">月收入</td>' + '<td class="td2">' + jsonNe.sum_month + '</td>' + 
					'</tr>' + 
					'<tr>' + 
					'<td class="td1">总收入</td>' + '<td class="td2">' + jsonNe.sum_all + '</td>' + 
					'</tr>'
					/* +  '<tr>'
					 +'<td class="td1">安装位置:</td>'
					 +'<td class="td2">'+checkValue(jsonNe.mount_location)+'</td>'
					 +'<td class="td1">备注信息:</td>'
					 +'<td class="td2">'+checkValue(jsonNe.remark)+'</td>'
					 +'</tr>'*/
					+'</table>');
				}
			},
			failure : function(resp, opts) {
				consol.log(msg);
				var respText = Ext.util.JSON.decode(resp.responseText);
				Ext.Msg.alert('错误', respText.msg);
				neWindow.close();
			}
		});
		neWindow.show();
	},
//	sumswitch :functon(jsonNe){
//		consol.log(jsonNe.ne_no)
//		jsonNe.Name = (jsonNe.device_name==null)? '无':jsonNe.device_name;
//		jsonNe.Neno = (jsonNe.ne_no==null)? '无':jsonNe.ne_no;
//		jsonNe.Day = (jsonNe.sum_day==null)? '无':jsonNe.sum_day;
//		jsonNe.Month = (jsonNe.sum_month==null)? '无':jsonNe.sum_month;
//		jsonNe.All = (jsonNe.sum_all==null)? '无':jsonNe.sum_all;
//		return jsonNe;
//		
//	}
};
