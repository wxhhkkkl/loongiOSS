/**
 *配置
 */
function print(report_code,viewType,userCode,reportType) {
	var url = "?reportId="+report_code+"&viewType="+viewType;
	if(userCode && userCode!='null'){
		url=url+"&userCode="+userCode;
	}
	if(reportType&&reportType!='null'){
		url=url+"&reportType="+reportType;
	}
	console.log(url);
	Ext.Ajax.request({
		url : webPath + "mgr/report_checkPrintReport.action",
		type : "POST",
		params : {'report_code' : report_code},
		success : function(request,options) {
			var json = Ext.util.JSON.decode(request.responseText);
			console.log(json);
			if(json.failure == true){
				Ext.Msg.alert("操作失败",json.msg);
			}else if(json.success == true){
				var msgJson = json.msg;
				if(!msgJson || msgJson=='' ||  msgJson=='{}' ){
					Ext.Msg.alert("提示","报告不支持打印");
					return;
				}
				var msg = JSON.parse(json.msg);
				var size = msg["totalCount"];
				if(size==0){
					Ext.Msg.alert("提示","报告版本未配置");
					return;
				}
				var data = msg["data"];
				if(size==1){
					var b =data[0].print_url;
					if(b){//配置了打印版本
						var urlArr = b.split(';');
						if(urlArr.length==1){
							url = b+url;
							window.open(url);
						}else{
							specifPrint(urlArr,url);
						}
					}else{
						Ext.Msg.alert("提示","报告不支持打印");
						return;
					}
				}else{
					Ext.Msg.alert("提示","报告打印配置错误");
					return;
				}
				
			}else{
				Ext.Msg.alert("失败",json.msg);
			};
		},
		failure : function() {
			Ext.Msg.show({
				title : '错误提示',
				msg : '系统超时，请刷新重试!',
				buttons : Ext.Msg.OK,
				icon : Ext.Msg.ERROR
			});
		}
	});
	
};

function specifPrint(urlArr,url){
	var radioArr = getRadioGroup(urlArr,url);
	hisPrint(radioArr);
};

function getRadioGroup(urlArr,url){
	var radioArr = [];
	for(var i=1;i<=urlArr.length;i++){
		var px = urlArr[i-1];
		console.log(i,px);
		if(i==1 && !isBlank(px)){
			rowName = "结果版";
		}else if(i==2 && !isBlank(px)){
			rowName = "标准版";
		}else if(i==3 && !isBlank(px)){
			rowName = "价值版";
		}else{
			continue;
		}
		radioArr.push({ boxLabel: rowName, name:"printRadio", inputValue: getUrl(url,px,i), checked: (i==urlArr.length)});
	}
	return radioArr;
};

function getUrl(url,name,printReportType){
	url=name+url;
	if(printReportType &&printReportType!='null'){
		url = url+"&printReportType="+printReportType;
	}
	return url;
}



function hisPrint(radioArr) {
	var his_from = new Ext.FormPanel({
		id : 'his_report_print_form',
		frame : true,
		formid : 'aCoForm',
		height : 'auto',
		width : 'auto',
		border : false,
		defaultType : 'textfield',
		defaults : {
			anchor : '0'
		},
		items : [ {
			xtype : 'radiogroup',
			id : 'radio_check_group',
			fieldLabel : '',
			hideLabel : true,
			columns: 1,
			vertical : true,
			items : radioArr
		} ]
	});
	var his_fromWindow = new Ext.Window({
		id : 'his_report_print_win',
		title : '报告选择',
		modal : true,
		closeAction : 'close',
		autoScroll : true,
		autoHeight : true,
		height:'auto',
		width : 230,
		autoShow : true,
		buttons : [ {
			text : '确定',
			handler : function(){
				hisPrintBtn();
				his_fromWindow.close();
			}
		}, {
			text : '取消',
			handler : function() {
				his_fromWindow.close();
			}
		} ]
	});
	his_fromWindow.add(his_from);
	his_fromWindow.show();
};

function hisPrintBtn(){
	console.log(Ext.getCmp('radio_check_group').getValue());
	var value= Ext.getCmp('radio_check_group').getValue().inputValue;
	window.open(value);
};

/**
 * 导出PDF
 */
function exportPdf() {
	var inspect_base_ids=[];
	var selArray = selectModelForChoice_car.getSelections();
	var rowcnt = selArray.length;
	if(rowcnt>100){
		Ext.Msg.alert('提示', '超出100条报告无法导出PDF');
		return;
	}else if(rowcnt<1){
		rowcnt=choiceTable_car.getStore().getCount();
		if(rowcnt<1){
			Ext.Msg.alert('提示', '无数据');
			return;
		}else if(rowcnt>100){
			Ext.Msg.alert('提示', '超出100条报告无法导出PDF');
			return;
		}
	}else{
		for(var i=0;i<rowcnt;i++){
			var oneDate = selArray[i];
			inspect_base_ids.push(oneDate.get("report_id"));
		}
	}
	Ext.Msg.confirm('确认导出'+rowcnt+'条报告', '一条报告生成pdf需耗时8秒，请耐心等待', function(btn) {
		if (btn == 'yes') {
			var param = choiceStore_car.baseParams;
			var url =  webPath + 'mgr/command_pdfsInspectDC.action?';
			for(name in param){
				url = url+'&'+name+"="+encodeURIComponent(param[name]);
			}
			if(inspect_base_ids.length>0){
				url = url+'&inspect_base_ids='+encodeURIComponent(inspect_base_ids);
			}
			window.location.href =url;
		}
	});
};

