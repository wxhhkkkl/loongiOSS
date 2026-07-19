/**
 * 基于v_common.js
 */

//获取当前日期+时间
var currentTimeValue = Ext.util.Format.date(curDate,'Y-m-d 00:00:00');
//获取 是否包含下级

var isQueryChildrenCheckBox = isQueryChildrenCheckBox();

//页面跳转
var pd = 0;
function GetRequest() {
	var url = location.search; //获取url中"?"符后的字串   
	console.log('url',location.search);
	var theRequest = new Object();
	if (url.indexOf("?") != -1) {
		var str = url.substr(1);
		strs = str.split("&");
		for ( var i = 0; i < strs.length; i++) {
			var value = unescape(strs[i].split("=")[1]);
			theRequest[strs[i].split("=")[0]] = isBlank(value) ? '' : value;
		}
	}
	return theRequest;
}

var Request = new Object();
Request = GetRequest();
function zd(flag){
	if(flag != null ||flag != null   ){
		pd = 1;
	}
}


var starttimecomponent = {
	id : "starttime",
	anchor : '95%',
	labelAlign : "right",
	labelSeparator : "",
	emptyText : '开始时间',
	xtype : "textfield",
	cls : 'Wdate',
	value : currentTimeValue,
	margin : "5, 0, 0, 5",
	listeners : {
		render : function(p) {
			p.getEl().on('click', function() {
				WdatePicker({
					el : 'starttime',
					lang : 'zh-cn',
					dateFmt : 'yyyy-MM-dd HH:mm:ss',
					startDate : '%y-%M-%d 00:00:00'
				});
			});
		}
	}
};
var endtimecomponent={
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
   };

