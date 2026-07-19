    //首页左侧，动态加载==========（30秒刷一次）============================
	function homePageLeftTime() {
	     var tim = setInterval(function() {
		    	$.ajax({
					url : webPath + 'mgr/device_getCompanyStaticInfo.action',
					type : 'POST',
					success : function(data){
						 //console.log("-=-=-=-=-=-=-=");
						 //console.log(data.data[0]);
						 var list = data.data[0];
						 
						 //今日支付金额（保留2位小数）
						 numGuoDong('today_pay_sum', clear($("#today_pay_sum").html()), clear(fmoney(list.today_pay_sum,2)), 2);
						 //总支付金额（保留2位小数）
						 numGuoDong('total_pay_sum', clear($("#total_pay_sum").html()), clear(fmoney(list.total_pay_sum,2)), 2);
						 //今日支付数
						 numGuoDong('today_pay_count', clear($("#today_pay_count").html()), clear(fmoneyInteger(list.today_pay_count,2)), 0);
						 //今日检测数
						 numGuoDong('today_inspect_count', clear($("#today_inspect_count").html()), clear(fmoneyInteger(list.today_inspect_count,2)), 0);
						 //产出设备台数
						 numGuoDong('payedNeCnt', clear($("#payedNeCnt").html()), clear(fmoneyInteger(list.payedNeCnt,2)), 0);
						 //总支付数
						 numGuoDong('total_pay_count', clear($("#total_pay_count").html()), clear(fmoneyInteger(list.total_pay_count,2)), 0);
						 //总报告检测数
						 numGuoDong('total_inspect_count', clear($("#total_inspect_count").html()), clear(fmoneyInteger(list.total_inspect_count,2)), 0);
						 /*//没有调用公共方法的例子
						 var total_inspect_count_demo = new CountUp('total_inspect_count', clear($("#total_inspect_count").html()), clear(fmoneyInteger(list.total_inspect_count,2)), 0, 30.5, options);
						 if (!total_inspect_count_demo.error) {
							 total_inspect_count_demo.start();
					     } else {
					        console.error(total_inspect_count_demo.error);
					     }  */
					}
				});
	    }, 30000) //每1000毫秒执行一次
	}
	//数字滚动效果--公共方法 （id = 目标元素的 ID； startVal = 开始值； endVal = 结束值;  decimals = 小数位数）
	function numGuoDong(id,startVal,endVal,decimals){
		 var options = {
	        useEasing: true, 
	        useGrouping: true, 
	        separator: ',', 
	        decimal: '.', 
	     };
		 //target = 目标元素的 ID； startVal = 开始值； endVal = 结束值； decimals = 小数位数，默认值是0； duration = 动画延迟秒数，默认值是2；
		 var demo = new CountUp(id, startVal, endVal, decimals, 60.5, options);
		 if (!demo.error) {
			 demo.start();
	     } else {
	        console.error(demo.error);
	     }
	}
	//去掉字符串中出现的所有逗号 
	function clear(str) { 
		str = str.replace(/,/g, "");
		return str; 
	} 
	
	
	//每天监测数据对比********************每天检测数据（第一个图）************************
	var time1_4;
	function everyDayIncomeTime(){//开始--定时
		time1_4 = setInterval("everyDayIncome()",60000*3);//每180秒刷新一次
	}
	function everyDayIncomeTimeOut(){//结束--定时
		clearTimeout(time1_4);
	}
	//每天监测数据对比********************每天检测数据（第一个图）************************
	var time1_1;
	function everyDayTestTime(){//开始--定时
		time1_1 = setInterval("everyDayTest()",60000*3);//每180秒刷新一次
	}
	function everyDayTestTimeOut(){//结束--定时
		clearTimeout(time1_1);
	}
	//每天监测数据对比********************单台日产出（第二个图）************************
	var time1_2;
	function everyDayOutputTime(){
		time1_2 = setInterval("everyDayOutput()",60000*3);//每180秒刷新一次
	}
	function everyDayOutputTimeOut(){
		clearTimeout(time1_2);
	}
	//每天监测数据对比********************日主要场景走势对比（第三个图）************************
	var time1_3;
	function everyDayTrendTime(){
		time1_3 = setInterval("everyDayTrend()",60000*3);//每180秒刷新一次
	}
	function everyDayTrendTimeOut(){
		clearTimeout(time1_3);
	}
	
	
	var time2_4;
	function everyMonthIncomeTime(){//开始--定时
		time2_4 = setInterval("everyMonthIncome()",60000*3);//每180秒刷新一次
	}
	function everyMonthIncomeTimeOut(){//结束--定时
		clearTimeout(time2_4);
	}
	//每月监测数据对比********************每月检测数据（第一个图）************************
	var time2_1;
	function everyMonthTestTime(){//开始--定时
		time2_1 = setInterval("everyMonthTest()",60000*3);//每180秒刷新一次
	}
	function everyMonthTestTimeOut(){//结束--定时
		clearTimeout(time2_1);
	}
	//每月监测数据对比********************单台月产出（第二个图）************************
	var time2_2;
	function everyMonthOutputTime(){//开始--定时
		time2_2 = setInterval("everyMonthOutput()",60000*3);//每180秒刷新一次
	}
	function everyMonthOutputTimeOut(){//结束--定时
		clearTimeout(time2_2);
	}
	//每月监测数据对比********************月主要场景走势对比（第三个图）************************
	var time2_3;
	function everyMonthTrendTime(){//开始--定时
		time2_3 = setInterval("everyMonthTrend()",60000*3);//每180秒刷新一次
	}
	function everyMonthTrendTimeOut(){//结束--定时
		clearTimeout(time2_3);
	}
	
	
	//热力图展示********************数量（第一个图）************************
	var time3_1;
	function mapNumTime(){//开始--定时
		time3_1 = setInterval("mapNum()",60000*3);//每180秒刷新一次
	}
	function mapNumTimeOut(){//结束--定时
		clearTimeout(time3_1);
	}
	
	
	//右侧环形图****************************************************************
	var time4_1;
	function ringRightTime(){//开始--定时
		time4_1 = setInterval("ringRight()",60000*3);//每180秒刷新一次
	}
	function ringRightTimeOut(){//结束--定时
		clearTimeout(time4_1);
	}
	
	
	//今日Top10****************************************************************
	var time5_1;
	function jinRiTop10Time(){//开始--定时
		time5_1 = setInterval("jinRiTop10()",60000*3);//每180秒刷新一次
	}
	function jinRiTop10TimeOut(){//结束--定时
		clearTimeout(time5_1);
	}
	//本月Top10****************************************************************
	var time5_2;
	function benYueTop10Time(){//开始--定时
		time5_2 = setInterval("benYueTop10()",60000*3);//每180秒刷新一次
	}
	function benYueTop10TimeOut(){//结束--定时
		clearTimeout(time5_2);
	}
	
	
	
	
	
	
	
	
	
	