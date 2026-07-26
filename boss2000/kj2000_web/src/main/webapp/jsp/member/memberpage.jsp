<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>首页</title>
<%@ include file="../base.jsp" %>
<!-- ext支持FusionCharts插件 -->
<script type="text/javascript" src="<%=_path %>/js/FusionCharts/FusionCharts.js"></script>

<%-- 地图经纬度 --%>
<script src="<%=_path %>/css/homepage/china_xg.js" type="text/javascript" charset="utf-8"></script>
<%-- 统计图echarts.js  包含所有图表组件的源码，常见的警告和错误提示 --%>
<%-- <script src="<%=_path %>/js/ECharts/echarts.js" type="text/javascript" charset="utf-8"></script>  --%>
<%-- 统计图echarts.js  包含所有图表组件--%>
<script src="<%=_path %>/js/ECharts/echarts.min.js" type="text/javascript" charset="utf-8"></script>
<script src="<%=_path %>/js/jquery-1.12.4.min.js" type="text/javascript" charset="utf-8"></script>
<%-- 地图加载  --%>
<script src="<%=_path %>/css/homepage/homePage.js" type="text/javascript" charset="utf-8"></script>
<%-- 数字滚动效果 --%>
<script src="<%=_path %>/css/homepage/countUp.js" type="text/javascript" charset="utf-8"></script>
<%-- 定时刷新 --%>
<script src="<%=_path %>/css/homepage/timeToRefresh.js" type="text/javascript" charset="utf-8"></script>

<link rel="stylesheet" type="text/css" href="<%=_path %>/css/homepage/base.css" />
<link rel="stylesheet" type="text/css" href="<%=_path %>/css/homepage/chart.css" />

<script type="text/javascript">

	$(function(){
		$("#DayYa").show();
		$("#monthYa").hide();
		$("#mapYa").hide();
		
		$(".wrapTobTit1 li").click(function() {
			$(this).addClass("active").siblings().removeClass("active");
			var index = $(this).index(); 
			if(index==0){
				$("#DayYa").show();
				$("#monthYa").hide();
				$("#mapYa").hide();
				everyDayIncome();
				everyDayTest();//每天检测数据
				everyDayOutput();//单台日产出
				everyDayTrend();//日主要场景走势对比
				
				//停止定时刷新（每月监测数据对比   和   热力图展示）
				everyMonthIncomeTimeOut();
				everyMonthTestTimeOut();//每月检测数据
				everyMonthOutputTimeOut();//活跃单台月产出
				everyMonthTrendTimeOut();//月主要场景走势对比
				mapNumTime();//数量
				
				//开始加载定时刷新（每天监测数据对比）
				everyDayIncomeTime();
				everyDayTestTime();//每天检测数据
				everyDayOutputTime();//单台日产出
				everyDayTrendTime();//日主要场景走势对比
				
			}else if(index==1){
				$("#DayYa").hide();
				$("#monthYa").show();
				$("#mapYa").hide();
				everyMonthIncome();
				everyMonthTest();//每月检测数据
				everyMonthOutput();//活跃单台月产出
				everyMonthTrend();//月主要场景走势对比
				
				//停止定时刷新（每天监测数据对比   和   热力图展示）
				everyDayIncomeTimeOut();
				everyDayTestTimeOut();//每天检测数据
				everyDayOutputTimeOut();//单台日产出
				everyDayTrendTimeOut();//日主要场景走势对比
				mapNumTime();//数量
				
				//开始加载定时刷新
				everyMonthIncomeTime();
				everyMonthTestTime();//每月检测数据
				everyMonthOutputTime();//活跃单台月产出
				everyMonthTrendTime();//月主要场景走势对比
				
			}else if(index==2){
				$("#DayYa").hide();
				$("#monthYa").hide();
				$("#mapYa").show();
				mapNum();//热力地图数量
				
				//停止定时刷新（每天监测数据对比   和   每月监测数据对比）
				everyDayIncomeTimeOut();
				everyDayTestTimeOut();//每天检测数据
				everyDayOutputTimeOut();//单台日产出
				everyDayTrendTimeOut();//日主要场景走势对比
				everyMonthIncomeTimeOut();
				everyMonthTestTimeOut();//每月检测数据
				everyMonthOutputTimeOut();//活跃设备单台月产出
				everyMonthTrendTimeOut();//月主要场景走势对比
				
				//开始加载定时刷新
				mapNumTime();//数量
			}
			
			/*//原来的显示和隐藏
			$(".dropBtn").click(function(){
				$(".dropDown").slideToggle();
			})
			$(".wrapTobTit1 li").click(function() {
				$(this).addClass("active").siblings().removeClass("active");
				var index = $(this).index(); 
				$(".wrapTabCon1 .divCont").eq(index).show().siblings().hide();
			})
			$(".wrapTobTit2 li").click(function() {
				$(this).addClass("active").siblings().removeClass("active");
				var index = $(this).index(); 
				$(".wrapTobCon2 div").eq(index).show().siblings().hide();
			 })
			 */
			 
		})
		
		//控制top10的切换
		$(".dropBtn").click(function(){
			$(".dropDown").slideToggle();
		})
		$(".wrapTobTit2 li").click(function() {
			$(this).addClass("active").siblings().removeClass("active");
			var index = $(this).index(); 
			$(".wrapTobCon2 div").eq(index).show().siblings().hide();
			if(0 == index){
				//加载定时刷新
				jinRiTop10Time();//今日Top10定时刷新
				//停止定时刷新（本月Top10）
				benYueTop10TimeOut();
			}else if(1 == index){
				 //加载定时刷新
				 benYueTop10Time();//本月Top10定时刷新
				 //停止定时刷新（今日Top10）
				 jinRiTop10TimeOut();
			}
		 })
		everyDayIncome();//每天收入
		everyDayTest();//每天检测数据
		everyDayOutput();//单台日产出
		everyDayTrend();//日主要场景走势对比
		
		//开始加载定时刷新
		everyDayIncomeTime();//每天收入
		everyDayTestTime();//每天检测数据
		everyDayOutputTime();//单台日产出
		everyDayTrendTime();//日主要场景走势对比
		
		homePageLeft();
		ringRight(); 	
        jinRiTop10();
        benYueTop10();
        
        //开始加载定时刷新
		ringRightTime();//环形图定时刷新
		jinRiTop10Time();//今日Top10定时刷新
	   
	})
	
	function everyDayIncome(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyDayIncome'));
        var colors = ['#d14a61'];
        var option = {
            color: colors,
            tooltip: {
            	//show: false,
                trigger: 'axis',
                axisPointer: {
                	show:true,
                    type: 'cross'
                }
            },
            grid: {
                //right: '20%'
            },
            toolbox: {
            	show: false,
                feature: {
                    dataView: {show: true, readOnly: false},
                    restore: {show: true},
                    saveAsImage: {show: true}
                }
            },
            legend: {
                data:['日收入'],
                textStyle:{//图例文字的样式
                    color:'#ccc',
                    //fontSize:16
                }
            },
            xAxis: [
                {
                    type: 'category',
                    axisTick: {
                        alignWithLabel: true,
                    },
                    axisLine:{
                        lineStyle:{
                            color:'#3ab9e4'
                        }
                    },
                    
                    //data: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月','10月','11月','12月']
                    data: []
                }
            ],
            yAxis: [
                {
                    //show: false,//控制y轴是否显示
                    type: 'value',
                    //name: '单台日产出',
                    min: 0,
                    max: 100,
                    position: 'left',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[0]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                }
            ],
            series: [
                {
                    barGap: '0',
                    name:'日收入',
                    type:'bar',
                    barWidth : 6,//柱图宽度

                    //data:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 2.0, 4.9, 7.0, 23.2, 25.6],
                    data: [],
                    label : {normal: {
                    	show: false, position: 'top'
                    }}
                   // itemStyle: { normal: {label : {show: false, position: 'top'}}}
                }
            ]
        };
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getCompanyIncomeByDay.action',
			type : 'POST',
			success : function(data){
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y1y2 = [];//获取最大值用
				     if(datas.length >= 30){
				    	 for(var i=0;i<30;i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 y1[i] = data.data[i].pay_sum;//.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 y1y2.push(y1[i]);
						 }
				     }else{
				    	 for(var i=0; i<datas.length; i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 y1[i] = data.data[i].pay_sum;//.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 y1y2.push(y1[i]);
						 }
				     }
				     //js数组获取最大值
				     var yMax = Math.max.apply(null,y1y2);
				     if(yMax<100){
				    	 yMax=100;
				     }
				     else{
				    	 yMax = Math.ceil(yMax);
				     } 
				     
				     //加载柱状图
					 myChart.setOption({
						    xAxis: [
				                {
				                    data: x1
				                }
					         ],
					         yAxis: [
				                 {
				                     min: 0,
				                     max: yMax,
				                     
				                 }
				             ],
							 series: [
				                {
				                    name:'日收入',
				                    data:y1
				                }
				            ]
					});
				     
			}
		});
        
	}
	function everyMonthIncome(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyMonthIncome'));
        var colors = ['#d14a61'];
        var option = {
            color: colors,
            tooltip: {
            	//show: false,
                trigger: 'axis',
                axisPointer: {
                	show:true,
                    type: 'cross'
                }
            },
            grid: {
                //right: '20%'
            },
            toolbox: {
            	show: false,
                feature: {
                    dataView: {show: true, readOnly: false},
                    restore: {show: true},
                    saveAsImage: {show: true}
                }
            },
            legend: {
                data:['月收入'],
                textStyle:{//图例文字的样式
                    color:'#ccc',
                    //fontSize:16
                }
            },
            xAxis: [
                {
                    type: 'category',
                    axisTick: {
                        alignWithLabel: true,
                    },
                    axisLine:{
                        lineStyle:{
                            color:'#3ab9e4'
                        }
                    },
                    //data: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月','10月','11月','12月']
                    data: []
                }
            ],
            yAxis: [
                {
                    //show: false,//控制y轴是否显示
                    type: 'value',
                    //name: '单台日产出',
                    min: 0,
                    max: 100,
                    position: 'left',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[0]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                }
            ],
            series: [
                {
                    barGap: '0',
                    name:'月收入',
                    type:'bar',
                    barWidth : 15,//柱图宽度

                    //data:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 2.0, 4.9, 7.0, 23.2, 25.6],
                    data: [],
                    itemStyle: { normal: {label : {show: true, position: 'top'}}}
                }
            ]
        };
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getCompanyIncomeByMonth.action',
			type : 'POST',
			success : function(data){
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y1y2 = [];//获取最大值用
				     if(datas.length >= 30){
				    	 for(var i=0;i<30;i++){
				    		 x1[i] = data.data[i].pay_month.substr(data.data[i].pay_month.length - 5);//只要后2位
							// x1[i] = data.data[i].pay_month.substr(data.data[i].pay_day.length - 2);//只要后2位
							 y1[i] = data.data[i].pay_sum;//.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 y1y2.push(y1[i]);
						 }
				     }else{
				    	 for(var i=0; i<datas.length; i++){
							// x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 x1[i] = data.data[i].pay_month.substr(data.data[i].pay_month.length - 5); 
							y1[i] = data.data[i].pay_sum;//.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 y1y2.push(y1[i]);
						 }
				     }
				     //js数组获取最大值
				     var yMax = Math.max.apply(null,y1y2);
				     if(yMax<100){
				    	 yMax=100;
				     }else{
				    	 yMax = Math.ceil(yMax);
				     } 
				     
				     //加载柱状图
					 myChart.setOption({
						    xAxis: [
				                {
				                    data: x1
				                }
					         ],
					         yAxis: [
				                 {
				                     min: 0,
				                     max: yMax,
				                     
				                 }
				             ],
							 series: [
				                {
				                    name:'月收入',
				                    data:y1
				                }
				            ]
					});
				     
			}
		});
        
	}
	function everyDayTest(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyDayTest'));
        var colors = ['#5793f3', '#d14a61', '#89a942'];
        var option = {
            color: colors,
            tooltip: {
            	//show: false,
                trigger: 'axis',
                axisPointer: {
                    type: 'cross'
                }
            },
            grid: {
                //right: '20%'
            },
            toolbox: {
            	show: false,
                feature: {
                    dataView: {show: true, readOnly: false},
                    restore: {show: true},
                    saveAsImage: {show: true}
                }
            },
            legend: {
                data:['现金支付数','净检测数','支付转化率'],
                textStyle:{//图例文字的样式
                    color:'#ccc',
                    //fontSize:16
                }
            },
            xAxis: [
                {
                    type: 'category',
                    axisTick: {
                        alignWithLabel: true,
                    },
                    axisLine:{
                        lineStyle:{
                            color:'#3ab9e4'
                        }
                    },
                    //data: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月','10月','11月','12月']
                    data: []
                }
            ],
            yAxis: [
                {
                    //show: false,//控制y轴是否显示
                    type: 'value',
                    //name: '现金支付数',
                    min: 0,
                    max: 12000,
                    position: 'left',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[0]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                },
                {
                    show : false,
                    type: 'value',
                    name: '净检测数',
                    min: 0,
                    max: 12000,
                    position: 'left',
                    //offset: 80,
                    axisLine: {
                        lineStyle: {
                            color: colors[1]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}'
                    }
                },
                {
                    //show : false,
                    type: 'value',
                    //name: '支付转化率',
                    min: 0,
                    max: 100,
                    position: 'right',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[2]
                        }
                    },
                    axisLabel: {
                        formatter: '{value} %'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                }
            ],
            series: [
                {
                    barGap: '0',
                    name:'现金支付数',
                    type:'bar',
                    //data:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 2.0, 4.9, 7.0, 23.2, 25.6],
                    data: [],
                    label : {normal: {
                    	show: false, position: 'top'
                    }}
                  /*   itemStyle: { 
                    	normal: { */
                    		//显示的数
                    		//label : {show: true, position: 'top'},
                    		//颜色渐变
                    		/* color: new echarts.graphic.LinearGradient(
    		                        0, 0, 0, 1,
    		                        [
    		                            {offset: 0, color: '#83bff6'},
    		                            {offset: 0.5, color: '#188df0'},
    		                            {offset: 1, color: '#188df0'}
    		                        ]
    		                 ) */
                		//},
                		//鼠标放在上面的颜色
		                /* emphasis: {
		                    color: new echarts.graphic.LinearGradient(
		                        0, 0, 0, 1,
		                        [
		                            {offset: 0, color: '#2FDE80'},
		                            {offset: 0.7, color: '#2FDE80'},
		                            {offset: 1, color: '#2FDE80'}
		                        ]
		                    )
		                } */
                	//}
                },
                {
                    name:'净检测数',
                    barGap: '0',
                    type:'bar',
                    yAxisIndex: 1,
                    //data:[2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3, 18.8, 6.0, 2.3],
                    data: [],
                    //itemStyle: { normal: {label : {show: true, position: 'top'}}}
                    label : {normal: {
                    	show: false, position: 'top'
                    }}
                },
                {
                    name:'支付转化率',
                    type:'line',
                    yAxisIndex: 2,
                    //data:[2.0, 2.2, 3.3, 4.5, 6.3, 10.2, 20.3, 3.4, 23.0, 16.5, 12.0, 6.2, 18.8, 6.0, 2.3]
                    data: [],
                }
            ]
        };
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getCompanyInspectDataByDay.action',
			type : 'POST',
			success : function(data){
				     //console.log(data);
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y2 = [];
				     var y3 = [];
				     var y1y2 = [];//获取最大值用
				     if(datas.length >= 30){
				    	 for(var i=0;i<30;i++){
					    	 //data.data[i].pay_day
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 //data.data[i].pay_count
							 y1[i] = data.data[i].pay_count;
							 y2[i] = data.data[i].inspect_count;
							 y1y2.push(y1[i]);
							 y1y2.push(y2[i]);
							 if(null == data.data[i].trans){
								 y3[i] = 0;
							 }else{
								 //y3[i] = data.data[i].trans * 100;
								 y3[i] = parseFloat((data.data[i].trans * 100).toPrecision(12));//js小数*100方法
							 }
						 }
				     }else{
				    	 for(var i=0 ;i<datas.length; i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 y1[i] = data.data[i].pay_count;
							 y2[i] = data.data[i].inspect_count;
							 y1y2.push(y1[i]);
							 y1y2.push(y2[i]);
							 if(null == data.data[i].trans){
								 y3[i] = 0;
							 }else{
								 //y3[i] = data.data[i].trans * 100;
								 y3[i] = parseFloat((data.data[i].trans * 100).toPrecision(12));//js小数*100方法
							 }
						 }
				     }
				     //js数组获取最大值
				     var yMax = Math.max.apply(null,y1y2);
				     
				     //加载柱状图
					 myChart.setOption({
						    xAxis: [
				                {
				                    data: x1
				                }
					         ],
					         yAxis: [
					                 {
					                     min: 0,
					                     max: yMax,
					                     
					                 },
					                 {
					                     min: 0,
					                     max: yMax,
					                 },
					                 {
					                     min: 0,
					                     max: 100,
					                 }
					             ],
							 series: [
				                {
				                    name:'现金支付数',
				                    data:y1
				                },
				                {
				                    name:'净检测数',
				                    data:y2
				                },
				                {
				                    name:'支付转化率',
				                    data:y3
				                }
				            ]
					});
				     
			}
		});
        
	}
	
	
	
	function everyDayOutput(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyDayOutput'));
        var colors = ['#5793f3', '#d14a61'];
        var option = {
            color: colors,
            tooltip: {
            	//show: false,
                trigger: 'axis',
                axisPointer: {
                    type: 'cross'
                }
            },
            grid: {
                //right: '20%'
            },
            toolbox: {
            	show: false,
                feature: {
                    dataView: {show: true, readOnly: false},
                    restore: {show: true},
                    saveAsImage: {show: true}
                }
            },
            legend: {
                data:['活跃设备单台日产出','运营设备单台日产出'],
                textStyle:{//图例文字的样式
                    color:'#ccc',
                    //fontSize:16
                }
            },
            xAxis: [
                {
                    type: 'category',
                    axisTick: {
                        alignWithLabel: true,
                    },
                    axisLine:{
                        lineStyle:{
                            color:'#3ab9e4'
                        }
                    },
                    //data: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月','10月','11月','12月']
                    data: []
                }
            ],
            yAxis: [
                {
                    //show: false,//控制y轴是否显示
                    type: 'value',
                    //name: '活跃设备单台日产出',
                    min: 0,
                    max: 100,
                    position: 'left',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[0]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}.0'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                },
                {
                    show : false,
                    type: 'value',
                    //name: '运营设备单台日产出',
                    min: 0,
                    max: 100,
                    position: 'left',
                    //offset: 80,
                    axisLine: {
                    	show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[1]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}.0'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                }
            ],
            series: [
                {
                    barGap: '0',
                    name:'活跃设备单台日产出',
                    type:'bar',
                    //data:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 2.0, 4.9, 7.0, 23.2, 25.6],
                    data: [],
                    //itemStyle: { normal: {label : {show: true, position: 'top'}}}
                    label : {normal: {
                    	show: false, position: 'top'
                    }}
                },
                {
                    name:'运营设备单台日产出',
                    barGap: '0',
                    type:'bar',
                    yAxisIndex: 1,
                    //data:[2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3, 18.8, 6.0, 2.3],
                    data: [],
                    //itemStyle: { normal: {label : {show: true, position: 'top'}}}
                    label : {normal: {
                    	show: false, position: 'top'
                    }}
                }
            ]
        };
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getDevicePayedByDay.action',
			type : 'POST',
			success : function(data){
				     //console.log(data);
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y2 = [];
				     var y1y2 = [];
				     if(datas.length >= 30){
				    	 for(var i=0;i<30;i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 y1[i] = data.data[i].pay_sum1.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 if(null == data.data[i].pay_sum2){
								 y2[i] = 0;
							 }else{
								 y2[i] = data.data[i].pay_sum2.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 }
							 y1y2.push(y1[i]);
							 y1y2.push(y2[i]);
						 }
				     }else{
				    	 for(var i=0; i<datas.length; i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 2);//只要后2位
							 y1[i] = data.data[i].pay_sum1.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 if(null == data.data[i].pay_sum2){
								 y2[i] = 0;
							 }else{
								 y2[i] = data.data[i].pay_sum2.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 }
							 y1y2.push(y1[i]);
							 y1y2.push(y2[i]);
						 }
				     }
				     //js数组获取最大值
				     var yMax = Math.max.apply(null,y1y2);
				     if(yMax<100){
				    	 yMax=100;
				     }else{
				    	 yMax = Math.ceil(yMax);
				     } 
				     
				     //加载柱状图
					 myChart.setOption({
						    xAxis: [
				                {
				                    data: x1
				                }
					         ],
					         yAxis: [
				                 {
				                     min: 0,
				                     max: yMax,
				                     
				                 },
				                 {
				                     min: 0,
				                     max: yMax,
				                 }
				             ],
							 series: [
				                {
				                    name:'活跃设备单台日产出',
				                    data:y1
				                },
				                {
				                    name:'运营设备单台日产出',
				                    data:y2
				                }
				            ]
					});
				     
			}
		});
        
	}
	
	
	function everyDayTrend(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyDayTrend'));
        var colors = ['#5793f3', '#d14a61'];
        var option = {
       	    title: {
       	        //text: '折线图'
       	    },
       	    tooltip: {
       	        trigger: 'axis'
       	    },
       	    legend: {
       	    	textStyle:{//图例文字的样式
	                 color:'#ccc',
	                 //fontSize:16
	            },
       	        //data:['邮件营销','联盟广告','视频广告','直接访问','搜索引擎'] 
	            data:[] 
       	    },
       	    grid: {
       	        left: '3%',
       	        right: '4%',//控制图表宽度
       	        bottom: '3%',
       	        containLabel: true
       	    },
	       	toolbox: {
	         	show: false,
	             feature: {
	                 dataView: {show: true, readOnly: false},
	                 restore: {show: true},
	                 saveAsImage: {show: true}
	             }
	        },
       	    xAxis: {
       	        type: 'category',
       	        boundaryGap: false,
	            axisLine:{
	                 lineStyle:{
	                     color:'#3ab9e4'
	                 }
	            },
       	        //data: ['周一','周二','周三','周四','周五','周六','周日']
	            data: []
       	    },
       	    yAxis: {
	       	     type: 'value',
	       	     axisLine: {
	                 show: true,//控制y轴线是否显示
	                 lineStyle: {
	                     color: '#5793f3',
	                     width:0 //这里是坐标轴的宽度,为0就是不显示
	                 }
	             },
	             //是否去掉刻度
	             axisTick: {
	                 show: false
	             },
	             //控制网格线是否显示
	             splitLine: {
	                 show: false
	             }
       	    },
       	    series: [
       	        /* {
       	            name:'邮件营销',
       	            type:'line',
       	            stack: '总量1',
       	            data:[120, 234, 101, 134, 90, 230, 210]
       	        },
       	        {
       	            name:'联盟广告',
       	            type:'line',
       	            stack: '总量2',
       	            data:[120, 182, 191, 234, 290, 330, 310]
       	        },
       	        {
       	            name:'视频广告',
       	            type:'line',
       	            stack: '总量3',
       	            data:[120, 232, 201, 154, 190, 330, 410]
       	        },
       	        {
       	            name:'直接访问',
       	            type:'line',
       	            stack: '总量4',
       	            data:[120, 332, 301, 334, 390, 330, 320]
       	        },
       	        {
       	            name:'搜索引擎',
       	            type:'line',
       	            stack: '总量5',
       	            data:[120, 3, 901, 934, 1290, 1330, 1320]
       	        } */
       	    ]
       	};
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getScencePayedByDay.action',
			type : 'POST',
			success : function(data){
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     
				     //场景名称    去重复（start）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     var changJingList = [];
				     for(var i=0; i< datas.length; i++){
				    	 changJingList[i] = datas[i].scene1_name;
				     }
				     var obj = {};//用于标记字符串
				     var changJing = [];//去掉重复后的数组
				     for (var i = 0, len = changJingList.length; i < len; i++) {
				         var s = changJingList[i];
				         if (obj[s]) continue;//如果字符串已经存在就跳过
				         else {
				             obj[s] = s;//加入标记对象中
				             changJing.push(s);//结果放入新数组中
				         }
				     }
				     //场景名称    去重复（end）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     
				     //日期   去重复（start）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     var riQiList = [];
				     for(var i=0; i< datas.length; i++){
				    	 riQiList[i] = datas[i].pay_day;
				     }
				     var obj = {};//用于标记字符串
				     var riQi = [];//去掉重复后的数组
				     for (var i = 0, len = riQiList.length; i < len; i++) {
				         var s = riQiList[i];
				         if (obj[s]) continue;//如果字符串已经存在就跳过
				         else {
				             obj[s] = s;//加入标记对象中
				             riQi.push(s);//结果放入新数组中
				         }
				     }
				     var riQi_ri = [];//只有号的(列如：2018-09-01，只有01)   x轴用
				     if(riQi.length > 30){
				    	 for(var i=0; i< 30; i++){  //日期只有30天的
					    	 riQi_ri[i] = riQi[i].substr(riQi[i].length - 2);//只要后2位
					     }
				     }else{
				    	 for(var i=0; i< riQi.length; i++){  //日期如果<=30天，则有多少天，显示多少天
					    	 riQi_ri[i] = riQi[i].substr(riQi[i].length - 2);//只要后2位
					     }
				     }
				     //日期   去重复（end）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     
				     //场景的值----------------------------------------------------------------------
				     var changJing_val0 = [];
				     var changJing_val1 = [];
				     var changJing_val2 = [];
				     var changJing_val3 = [];
				     var changJing_val4 = [];
				     var changJing_val5 = [];
				     if(riQi.length >= 30){   
				    	 for(var i=0; i< 30; i++){  //日期只有30天的      //1.先循环日期
				    		 changJing_val0[i] = 0.00;  //一共6个场景，先给当前日期的场景赋值为0
				    		 changJing_val1[i] = 0.00;
				    		 changJing_val2[i] = 0.00;
				    		 changJing_val3[i] = 0.00;
				    		 changJing_val4[i] = 0.00;
				    		 changJing_val5[i] = 0.00;
				    		 for(var j=0; j< datas.length; j++){  
						    	 if(datas[j].pay_day == riQi[i]){   //2.在查找当前这个日期的
						    		 if(datas[j].scene1_name == changJing[0]){   //3.判断这个日期的场景
						    			 changJing_val0[i] = datas[j].pay_sum;   //4.给当前日期的场景赋值
						    		 }
						    		 if(datas[j].scene1_name == changJing[1]){
						    			 changJing_val1[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[2]){
						    			 changJing_val2[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[3]){
						    			 changJing_val3[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[4]){
						    			 changJing_val4[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[5]){
						    			 changJing_val5[i] = datas[j].pay_sum;
						    		 }
						    	 }
				    		 }
					     }
				     }else{
				    	 for(var i=0; i< riQi.length; i++){  //日期如果<=30天，则有多少天，显示多少天
				    		 changJing_val0[i] = 0;
				    		 changJing_val1[i] = 0;
				    		 changJing_val2[i] = 0;
				    		 changJing_val3[i] = 0;
				    		 changJing_val4[i] = 0;
				    		 changJing_val5[i] = 0;
				    		 for(var j=0; j< datas.length; j++){  //在查找当前这个日期的
						    	 if(datas[j].pay_day == riQi[i]){
						    		 if(datas[j].scene1_name == changJing[0]){
						    			 changJing_val0[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[1]){
						    			 changJing_val1[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[2]){
						    			 changJing_val2[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[3]){
						    			 changJing_val3[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[4]){
						    			 changJing_val4[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[5]){
						    			 changJing_val5[i] = datas[j].pay_sum;
						    		 }
						    	 }
				    		 }
					     }
				     }
				     
				     //加载柱状图
					 myChart.setOption({
						 	legend: {
					            data:changJing 
				       	    },
						    xAxis: [
				                {
				                    data: riQi_ri
				                }
					         ],
							 series: [
				       	        {
				       	            name:changJing[0],
				       	            type:'line',
				       	            stack: '总量1',
					       	         itemStyle: {
					                     normal: {
					                         color: "#4f81bd",
					                         lineStyle: {
					                             color: "#4f81bd"
					                         }
					                     }
					                },
				       	            data:changJing_val0
				       	        },
				       	        {
				       	            name:changJing[1],
				       	            type:'line',
				       	            stack: '总量2',
					       	         itemStyle: {
					                     normal: {
					                         color: "#c0504d",
					                         lineStyle: {
					                             color: "#c0504d"
					                         }
					                     }
					                },
				       	            data:changJing_val1
				       	        },
				       	        {
				       	            name:changJing[2],
				       	            type:'line',
				       	            stack: '总量3',
					       	         itemStyle: {
					                     normal: {
					                         color: "#a0c05b",
					                         lineStyle: {
					                             color: "#a0c05b"
					                         }
					                     }
					                },
				       	            data:changJing_val2
				       	        },
				       	        {
				       	            name:changJing[3],
				       	            type:'line',
				       	            stack: '总量4',
					       	         itemStyle: {
					                     normal: {
					                         color: "#8165a3",
					                         lineStyle: {
					                             color: "#8165a3"
					                         }
					                     }
					                },
				       	            data:changJing_val3
				       	        },
				       	        {
				       	            name:changJing[4],
				       	            type:'line',
				       	            stack: '总量5',
					       	         itemStyle: {
					                     normal: {
					                         color: "#4bacc5",
					                         lineStyle: {
					                             color: "#4bacc5"
					                         }
					                     }
					                },
				       	            data:changJing_val4
				       	        },
				       	        {
				       	            name:changJing[5],
				       	            type:'line',
				       	            stack: '总量6',
					       	         itemStyle: {
					                     normal: {
					                         color: "#f69646",
					                         lineStyle: {
					                             color: "#f69646"
					                         }
					                     }
					                },
				       	            data:changJing_val5
				       	        }
				       	    ]
					});
				     
			}
		});
      
	}
	
	
	
	
	
	
	
	
	function everyMonthTest(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyMonthTest'));
        var colors = ['#5793f3', '#d14a61', '#89a942'];
        var option = {
            color: colors,
            tooltip: {
            	//show: false,
                trigger: 'axis',
                axisPointer: {
                    type: 'cross'
                }
            },
            grid: {
                //right: '20%'
            },
            toolbox: {
            	show: false,
                feature: {
                    dataView: {show: true, readOnly: false},
                    restore: {show: true},
                    saveAsImage: {show: true}
                }
            },
            legend: {
                data:['现金支付数','净检测数','支付转化率'],
                textStyle:{//图例文字的样式
                    color:'#ccc',
                    //fontSize:16
                }
            },
            xAxis: [
                {
                    type: 'category',
                    axisTick: {
                        alignWithLabel: true,
                    },
                    axisLine:{
                        lineStyle:{
                            color:'#3ab9e4'
                        }
                    },
                    //data: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月','10月','11月','12月']
                    data: []
                }
            ],
            yAxis: [
                {
                    //show: false,//控制y轴是否显示
                    type: 'value',
                    //name: '支付数',
                    min: 0,
                    max: 300000,
                    position: 'left',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[0]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                },
                {
                    show : false,
                    type: 'value',
                    name: '净检测数',
                    min: 0,
                    max: 300000,
                    position: 'left',
                    //offset: 80,
                    axisLine: {
                        lineStyle: {
                            color: colors[1]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}'
                    }
                },
                {
                    //show : false,
                    type: 'value',
                    //name: '支付转化率',
                    min: 0,
                    max: 100,
                    position: 'right',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[2]
                        }
                    },
                    axisLabel: {
                        formatter: '{value} %'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                }
            ],
            series: [
                {
                    barGap: '0',
                    name:'现金支付数',
                    type:'bar',
                    //data:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 2.0, 4.9, 7.0, 23.2, 25.6],
                    data: [],
                    itemStyle: { normal: {label : {show: true, position: 'top'}}}
                },
                {
                    name:'净检测数',
                    barGap: '0',
                    type:'bar',
                    yAxisIndex: 1,
                    //data:[2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3, 18.8, 6.0, 2.3],
                    data: [],
                    itemStyle: { normal: {label : {show: true, position: 'top'}}}
                },
                {
                    name:'支付转化率',
                    type:'line',
                    yAxisIndex: 2,
                    //data:[2.0, 2.2, 3.3, 4.5, 6.3, 10.2, 20.3, 3.4, 23.0, 16.5, 12.0, 6.2, 18.8, 6.0, 2.3]
                    data: [],
                }
            ]
        };
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getCompanyInspectDataByMonth.action',
			type : 'POST',
			success : function(data){
				     //console.log(data);
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y2 = [];
				     var y3 = [];
				     var y1y2 = [];//获取y轴最大值用
				     for(var i=0;i<data.data.length;i++){
				    	 //x1[i] = data.data[i].pay_month
						 x1[i] = data.data[i].pay_month.substr(data.data[i].pay_month.length - 5);//只要后2位
						 //data.data[i].pay_count
						 y1[i] = data.data[i].pay_count;
						 y2[i] = data.data[i].inspect_count;
						 y1y2.push(y1[i]);
						 y1y2.push(y2[i]);
						 if(null == data.data[i].trans){
							 y3[i] = 0;
						 }else{
							 //y3[i] = data.data[i].trans * 100;
							 y3[i] = parseFloat((data.data[i].trans * 100).toPrecision(12));//js小数*100方法
						 }
					 }
				     
				     //Y轴最大值
				     var yMax = Math.max.apply(null,y1y2);
				     
				     //加载柱状图
					 myChart.setOption({
						    xAxis: [
				                {
				                    data: x1
				                }
					         ],
					         yAxis: [
				                 {
				                     min: 0,
				                     max: yMax,
				                 },
				                 {
				                     min: 0,
				                     max: yMax,
				                     
				                 }
				             ],
							 series: [
				                {
				                    name:'现金支付数',
				                    data:y1
				                },
				                {
				                    name:'净检测数',
				                    data:y2
				                },
				                {
				                    name:'支付转化率',
				                    data:y3
				                }
				            ]
					});
			}
		});
        
	}
	
	
	function everyMonthOutput(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyMonthOutput'));
        var colors = ['#5793f3', '#d14a61'];
        var option = {
            color: colors,
            tooltip: {
            	//show: false,
                trigger: 'axis',
                axisPointer: {
                    type: 'cross'
                }
            },
            grid: {
                //right: '20%'
            },
            toolbox: {
            	show: false,
                feature: {
                    dataView: {show: true, readOnly: false},
                    restore: {show: true},
                    saveAsImage: {show: true}
                }
            },
            legend: {
                data:['活跃单台月产出','运营设备单台月产出'],
                textStyle:{//图例文字的样式
                    color:'#ccc',
                    //fontSize:16
                }
            },
            xAxis: [
                {
                    type: 'category',
                    axisTick: {
                        alignWithLabel: true,
                    },
                    axisLine:{
                        lineStyle:{
                            color:'#3ab9e4'
                        }
                    },
                    //data: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月','10月','11月','12月']
                    data: []
                }
            ],
            yAxis: [
                {
                    //show: false,//控制y轴是否显示
                    type: 'value',
                    //name: '活跃单台月产出',
                    min: 0,
                    max: 2000,
                    position: 'left',
                    axisLine: {
                        show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[0]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}.0'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                },
                {
                    show : false,
                    type: 'value',
                    //name: '运营设备单台月产出',
                    min: 0,
                    max: 2000,
                    position: 'left',
                    //offset: 80,
                    axisLine: {
                    	show: false,//控制y轴线是否显示
                        lineStyle: {
                            color: colors[1]
                        }
                    },
                    axisLabel: {
                        formatter: '{value}.0'
                    },
                    //是否去掉刻度
                    axisTick: {
                        show: false
                    },
                    //控制网格线是否显示
                    splitLine: {
                        show: false
                    }
                }
            ],
            series: [
                {
                    barGap: '0',
                    name:'活跃单台月产出',
                    type:'bar',
                    //data:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 2.0, 4.9, 7.0, 23.2, 25.6],
                    data: [],
                    itemStyle: { normal: {label : {show: true, position: 'top'}}}
                },
                {
                    name:'运营设备单台月产出',
                    barGap: '0',
                    type:'bar',
                    yAxisIndex: 1,
                    //data:[2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3, 18.8, 6.0, 2.3],
                    data: [],
                    itemStyle: { normal: {label : {show: true, position: 'top'}}}
                }
            ]
        };
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        
        
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getDevicePayedByMonth.action',
			type : 'POST',
			success : function(data){
					 //console.log("-=-=-=-=-=-");
				     //console.log(data);
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y2 = [];
				     var y1y2 = [];//获取y轴最大值用
				     
				     var lengths;//判断是否有12个月
				     if(datas.length>=12){
				    	 lengths = 12;
				     }else if(datas.length<12){
				    	 lengths = datas.length;
				     }
				     for(var i=0; i<lengths; i++){
				    	 //data.data[i].pay_month
				    	 if(null!=data.data[i] || ""!=data.data[i]){
				    		 x1[i] = data.data[i].pay_month.substr(data.data[i].pay_month.length - 5);//只要后5位
							 y1[i] = data.data[i].pay_sum1.replace(/,/g,'');//.replace(/,/g,'');去除逗号
							 if(null == data.data[i].pay_sum2){
								 y2[i] = 0;
							 }else{
								 y2[i] = data.data[i].pay_sum2.replace(/,/g,'');//.replace(/,/g,'');去除逗号
							 }
							 y1y2.push(y1[i]);
							 y1y2.push(y2[i]);
				    	 }
					 }
				     
				     //Y轴最大值
				     var yMax = Math.max.apply(null,y1y2);
				     
				     //加载柱状图
					 myChart.setOption({
						    xAxis: [
				                {
				                    data: x1
				                }
					         ],
					         yAxis: [
				                 {
				                     min: 0,
				                     max: yMax,
				                 },
				                 {
				                     min: 0,
				                     max: yMax,
				                 }
				             ],
							 series: [
				                {
				                    name:'活跃单台月产出',
				                    data:y1
				                },
				                {
				                    name:'运营设备单台月产出',
				                    data:y2
				                }
				            ]
					});
				     
			}
		});
        
	}
	
	
	function everyMonthTrend(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('everyMonthTrend'));
        //var colors = ['#e3c0ad', '#dff156','#d14a61','#d14a61','#d14a61','#d14a61'];
        var option = {
       	    title: {
       	        //text: '折线图'
       	    },
       	    tooltip: {
       	        trigger: 'axis'
       	    },
       	    legend: {
       	    	textStyle:{//图例文字的样式
	                 color:'#ccc',
	                 //fontSize:16
	            },
       	        //data:['邮件营销','联盟广告','视频广告','直接访问','搜索引擎'] 
	            data:[] 
       	    },
       	    grid: {
       	        left: '3%',
       	        right: '4%',//控制图表宽度
       	        bottom: '3%',
       	        containLabel: true
       	    },
	       	toolbox: {
	         	show: false,
	             feature: {
	                 dataView: {show: true, readOnly: false},
	                 restore: {show: true},
	                 saveAsImage: {show: true}
	             }
	        },
       	    xAxis: {
       	        type: 'category',
       	        boundaryGap: false,
	            axisLine:{
	                 lineStyle:{
	                     color:'#3ab9e4'
	                 }
	            },
       	        //data: ['周一','周二','周三','周四','周五','周六','周日']
	            data: []
       	    },
       	    yAxis: {
       	         type: 'value',
	       	     axisLine: {
	                 show: true,//控制y轴线是否显示
	                 lineStyle: {
	                     color: '#5793f3',
	                     width:0 //这里是坐标轴的宽度,为0就是不显示
	                 }
	             },
	             //是否去掉刻度
                 axisTick: {
                     show: false
                 },
                 //控制网格线是否显示
                 splitLine: {
                     show: false
                 }
       	    },
       	    series: [
       	        /* {
       	            name:'邮件营销',
       	            type:'line',
       	            stack: '总量1',
       	            //data:[120, 234, 101, 134, 90, 230, 210]
       	             data:[]
       	        },
       	        {
       	            name:'联盟广告',
       	            type:'line',
       	            stack: '总量2',
       	            //data:[120, 182, 191, 234, 290, 330, 310]
       	         	data:[]
       	        },
       	        {
       	            name:'视频广告',
       	            type:'line',
       	            stack: '总量3',
       	            //data:[120, 232, 201, 154, 190, 330, 410]
       	         	data:[]
       	        },
       	        {
       	            name:'直接访问',
       	            type:'line',
       	            stack: '总量4',
       	            //data:[120, 332, 301, 334, 390, 330, 320]
       	     		data:[]
       	        },
       	        {
       	            name:'搜索引擎',
       	            type:'line',
       	            stack: '总量5',
       	            //data:[120, 3, 901, 934, 1290, 1330, 1320]
       	         	data:[]
       	        }  */
       	    ]
       	};
        // 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
        //异步加载数据
        $.ajax({
			url : webPath + 'mgr/device_getScencePayedByMonth.action',
			type : 'POST',
			success : function(data){
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     
				     //场景名称    去重复（start）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     var changJingList = [];
				     for(var i=0; i< datas.length; i++){
				    	 changJingList[i] = datas[i].scene1_name;
				     }
				     var obj = {};//用于标记字符串
				     var changJing = [];//去掉重复后的数组
				     for (var i = 0, len = changJingList.length; i < len; i++) {
				         var s = changJingList[i];
				         if (obj[s]) continue;//如果字符串已经存在就跳过
				         else {
				             obj[s] = s;//加入标记对象中
				             changJing.push(s);//结果放入新数组中
				         }
				     }
				     //场景名称    去重复（end）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     
				     //日期   去重复（start）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     var riQiList = [];
				     for(var i=0; i< datas.length; i++){
				    	 riQiList[i] = datas[i].pay_month;
				     }
				     var obj = {};//用于标记字符串
				     var riQi = [];//去掉重复后的数组
				     for (var i = 0, len = riQiList.length; i < len; i++) {
				         var s = riQiList[i];
				         if (obj[s]) continue;//如果字符串已经存在就跳过
				         else {
				             obj[s] = s;//加入标记对象中
				             riQi.push(s);//结果放入新数组中
				         }
				     }
				     var riQi_ri = [];//只有号的(列如：2018-09-01，只有01)   x轴用
				     if(riQi.length > 12){
				    	 for(var i=0; i< 12; i++){  //日期只有30天的
					    	 riQi_ri[i] = riQi[i].substr(riQi[i].length - 5);//只要后5位
					     }
				     }else{
				    	 for(var i=0; i< riQi.length; i++){  //日期如果<=30天，则有多少天，显示多少天
					    	 riQi_ri[i] = riQi[i].substr(riQi[i].length - 5);//只要后2位
					     }
				     }
				     //日期   去重复（end）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-
				     
				     //场景的值----------------------------------------------------------------------
				     var changJing_val0 = [];
				     var changJing_val1 = [];
				     var changJing_val2 = [];
				     var changJing_val3 = [];
				     var changJing_val4 = [];
				     var changJing_val5 = [];
				     if(riQi.length > 12){   
				    	 for(var i=0; i< 12; i++){  //日期只有30天的      //1.先循环日期
				    		 changJing_val0[i] = 0.00;  //一共6个场景，先给当前日期的场景赋值为0
				    		 changJing_val1[i] = 0.00;
				    		 changJing_val2[i] = 0.00;
				    		 changJing_val3[i] = 0.00;
				    		 changJing_val4[i] = 0.00;
				    		 changJing_val5[i] = 0.00;
				    		 for(var j=0; j< datas.length; j++){  
						    	 if(datas[j].pay_month == riQi[i]){   //2.在查找当前这个日期的
						    		 if(datas[j].scene1_name == changJing[0]){   //3.判断这个日期的场景
						    			 changJing_val0[i] = datas[j].pay_sum;   //4.给当前日期的场景赋值
						    		 }
						    		 if(datas[j].scene1_name == changJing[1]){
						    			 changJing_val1[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[2]){
						    			 changJing_val2[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[3]){
						    			 changJing_val3[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[4]){
						    			 changJing_val4[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[5]){
						    			 changJing_val5[i] = datas[j].pay_sum;
						    		 }
						    	 }
				    		 }
					     }
				     }else{
				    	 for(var i=0; i< riQi.length; i++){  //日期如果<=30天，则有多少天，显示多少天
				    		 changJing_val0[i] = 0;
				    		 changJing_val1[i] = 0;
				    		 changJing_val2[i] = 0;
				    		 changJing_val3[i] = 0;
				    		 changJing_val4[i] = 0;
				    		 changJing_val5[i] = 0;
				    		 for(var j=0; j< datas.length; j++){  //在查找当前这个日期的
						    	 if(datas[j].pay_month == riQi[i]){
						    		 if(datas[j].scene1_name == changJing[0]){
						    			 changJing_val0[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[1]){
						    			 changJing_val1[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[2]){
						    			 changJing_val2[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[3]){
						    			 changJing_val3[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[4]){
						    			 changJing_val4[i] = datas[j].pay_sum;
						    		 }
						    		 if(datas[j].scene1_name == changJing[5]){
						    			 changJing_val5[i] = datas[j].pay_sum;
						    		 }
						    	 }
				    		 }
					     }
				     }
				     
				     //加载柱状图
					 myChart.setOption({
						 	legend: {
					            data:changJing 
				       	    },
						    xAxis: [
				                {
				                    data: riQi_ri
				                }
					         ],
							 series: [
				       	        {
				       	            name:changJing[0],
				       	            type:'line',
				       	            stack: '总量1',
					       	         itemStyle: {
					                     normal: {
					                         color: "#4f81bd",
					                         lineStyle: {
					                             color: "#4f81bd"
					                         }
					                     }
					                },
				       	            data:changJing_val0
				       	        },
				       	        {
				       	            name:changJing[1],
				       	            type:'line',
				       	            stack: '总量2',
					       	         itemStyle: {
					                     normal: {
					                         color: "#c0504d",
					                         lineStyle: {
					                             color: "#c0504d"
					                         }
					                     }
					                },
				       	            data:changJing_val1
				       	        },
				       	        {
				       	            name:changJing[2],
				       	            type:'line',
				       	            stack: '总量3',
					       	         itemStyle: {
					                     normal: {
					                         color: "#a0c05b",
					                         lineStyle: {
					                             color: "#a0c05b"
					                         }
					                     }
					                },
				       	            data:changJing_val2
				       	        },
				       	        {
				       	            name:changJing[3],
				       	            type:'line',
				       	            stack: '总量4',
					       	         itemStyle: {
					                     normal: {
					                         color: "#8165a3",
					                         lineStyle: {
					                             color: "#8165a3"
					                         }
					                     }
					                },
				       	            data:changJing_val3
				       	        },
				       	        {
				       	            name:changJing[4],
				       	            type:'line',
				       	            stack: '总量5',
					       	         itemStyle: {
					                     normal: {
					                         color: "#4bacc5",
					                         lineStyle: {
					                             color: "#4bacc5"
					                         }
					                     }
					                },
				       	            data:changJing_val4
				       	        },
				       	        {
				       	            name:changJing[5],
				       	            type:'line',
				       	            stack: '总量6',
					       	         itemStyle: {
					                     normal: {
					                         color: "#f69646",
					                         lineStyle: {
					                             color: "#f69646"
					                         }
					                     }
					                },
				       	            data:changJing_val5
				       	        }
				       	    ]
					});
				     
			}
		});
      
	}
	
	
	
	
	function ringRight(){
		//设备状态占比--环形图（start）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('ring'));
		// 指定图表的配置项和数据
        option = {
		    tooltip: {
		        trigger: 'item',
		        formatter: "{b} : ({d}%)"
		    },
		    color: ['#f2f2f2'],
		    series: [
		    	
		        { 
		        	
		        
		            //name:'访问来源',
		            type:'pie',
		            radius: ['30%', '60%'],
		            center: ['45%', '50%'], //显示位置 
		            avoidLabelOverlap: true,
		            minAngle: 5,
		            labelLine: {
		                normal: {
		                    show: true
		                }
		            },
		            data:[
		                /* {value:90, name:'在线   90台'},
		                {value:310, name:'离线   310台'} */
		            ]
		        }
		    ]
		};
		// 使用刚指定的配置项和数据显示图表。
        myChart.setOption(option);
		//异步加载环形图
        $.ajax({
			url : webPath + 'mgr/device_getCompanyNeOfflineCount.action',
			type : 'POST',
			success : function(data){
			     //console.log(data.data[0]);
			     //总台数
			  var total = 0;
			 	var hierarchy_uer = "";
			    var device_type = "";
			    var online_count = 0;
			    var offline_count = 0;
			    
			   	var kj_device_online_count=0;
			    var kj_device_offline_count=0;
			   	var kj_nodevice_online_count=0;
			    var kj_nodevice_offline_count=0;
			    
			   	var Saas_device_online_count=0;
			    var Saas_device_offline_count=0;
			   	var Saas_nodevice_online_count=0;
			    var Saas_nodevice_offline_count=0;
			    
			   	var API_device_online_count=0;
			    var API_device_offline_count=0;
			   	var API_nodevice_online_count=0;
			    var API_nodevice_offline_count=0;
			    var API_onLine_cnt=0;
				var API_offLine_cnt=0;
				 var Saas_onLine_cnt = 0;
				 var Saas_offLine_cnt = 0;
			    var arr = [];
			    if(data.data){
			    	 var le=data.data.length;
			    	 for(var i=0;i<le;i++){
			    		 var d = data.data[i];
			    		 if(d){
			    			 if(d.online_status && d.online_status==1){//在线
			    				 online_count = d.cnt;
			    			 }else{//离线
			    				 offline_count=d.cnt;
			    			 }
			    			 if (d.hierarchy_uer == ",0,1") {
			    				 hierarchy_uer = "康加科技";
			    				 if(d.device_type_id == 2){
			    					 device_type = "运营"; 
			    					 if(d.online_status && d.online_status==1){//在线
			    						 kj_device_online_count += d.cnt;
			    						/*  if(d.cnt > 0){
					    		   			arr.push({value:kj_device_online_count, name:'康加运营在线'+ kj_device_online_count +'台',itemStyle: {color: '#3ab9e4'}});
					    		   			 } */
			    		   			 }else{//离线
			    		   				 kj_device_offline_count+=d.cnt;
			    		   			 /* if(d.cnt > 0){
			    		   				arr.push({value:kj_device_offline_count, name:'康加运营离线'+kj_device_offline_count+'台'});
			    		   			 } */
			    		   			 }
			    				 }else{
			    					 device_type = "非运营";
			    					 if(d.online_status && d.online_status==1){//在线
			    						 kj_nodevice_online_count = d.cnt;
			    						/*  if(d.cnt > 0){
					    		   				arr.push({value:kj_nodevice_online_count, name:'康加非运营在线'+ kj_nodevice_online_count +'台',itemStyle: {color: '#20B2AA'}});
					    		   			 } */
			    		   			 }else{//离线
			    		   				kj_nodevice_offline_count=d.cnt;
			    		   			/*  if(d.cnt > 0){
				    		   				arr.push({value:kj_nodevice_offline_count, name:'康加非运营离线'+kj_nodevice_offline_count+'台'});
				    		   			 } */
			    		   			 }
			    				 }
							}else if(d.hierarchy_uer == ",0,2"){
								 hierarchy_uer = "Saas";
								 if(d.device_type_id == 2){
			    					 device_type = "运营";
			    					 if(d.online_status && d.online_status==1){//在线
			    						 Saas_device_online_count = d.cnt;
			    						 Saas_onLine_cnt += d.cnt;
			    						
			    		   			 }else{//离线
			    		   				Saas_device_offline_count=d.cnt;
			    		   				Saas_offLine_cnt += d.cnt;
			    		   			 }
			    				 }else{
			    					 device_type = "非运营";
			    					 if(d.online_status && d.online_status==1){//在线
			    						 Saas_nodevice_online_count = d.cnt;
			    						 Saas_onLine_cnt += d.cnt;
			    						 
			    		   			 }else{//离线
			    		   				Saas_nodevice_offline_count=d.cnt;
			    		   				Saas_offLine_cnt += d.cnt;
			    		   			 }
			    				 }
							}else if(d.hierarchy_uer == ",0,3"){
								
								 hierarchy_uer = "API";
								 if(d.device_type_id == 2){
			    					 device_type = "运营"; 
			    					 if(d.online_status && d.online_status==1){//在线
			    						 API_device_online_count = d.cnt;
			    						 API_onLine_cnt+=d.cnt;
			    						
			    		   			 }else{//离线
			    		   				API_device_offline_count=d.cnt;
			    		   				API_offLine_cnt+=d.cnt;
			    		   			 }
			    				 }else{
			    					 device_type = "非运营";
			    					 if(d.online_status && d.online_status==1){//在线
			    						 API_nodevice_online_count = d.cnt;
			    						 API_onLine_cnt+=d.cnt;
			    		   			 }else{//离线
			    		   				API_nodevice_offline_count = d.cnt;
			    		   				API_offLine_cnt+=d.cnt;
			    		   			 }
			    				 }
							}else  if(d.hierarchy_uer == ",0,4"){//库房不计算
								
							}else  if(d.hierarchy_uer == ",0,6"){//租赁计算到康加
			    				 if(d.device_type_id == 2){
			    					 if(d.online_status && d.online_status==1){//在线
			    						 kj_device_online_count += d.cnt;
			    		   			 }else{//离线
			    		   				 kj_device_offline_count+=d.cnt;
			    		   			 }
			    				 }else{
			    					 if(d.online_status && d.online_status==1){//在线
			    						 kj_nodevice_online_count += d.cnt;
			    		   			 }else{//离线
			    		   				kj_nodevice_offline_count+=d.cnt;
			    		   			 }
			    				 }
							}
			    			
			    		 }
			    	 }
			    	 //前后顺序不能变，否则影响展示效果
			    	 arr.push({value:kj_nodevice_offline_count, name:'康加非运营离线'+kj_nodevice_offline_count+'台'});
			    	 arr.push({value:kj_nodevice_online_count, name:'康加非运营在线'+ kj_nodevice_online_count +'台',itemStyle: {color: '#20B2AA'}});
			    	 arr.push({value:kj_device_offline_count, name:'康加运营离线'+kj_device_offline_count+'台'});
			    	 arr.push({value:kj_device_online_count, name:'康加运营在线'+ kj_device_online_count +'台',itemStyle: {color: '#3ab9e4'}});
			    	 
			    	 if(Saas_offLine_cnt > 0){
	 		   				arr.push({value:Saas_offLine_cnt, name:'Saas离线'+Saas_offLine_cnt+'台'});
	 		   			 }
			    	 if(Saas_onLine_cnt > 0){
 		   				arr.push({value:Saas_onLine_cnt, name:'Saas在线'+Saas_onLine_cnt+'台',itemStyle: {color: '#EEDD82'}});
 		   			}
			    	 if(API_offLine_cnt> 0){
	 		   				arr.push({value:API_offLine_cnt, name:'API离线'+API_offLine_cnt+'台'});
	 		   			 }
			    	 if(API_onLine_cnt > 0){
 		   				arr.push({value:API_onLine_cnt, name:'API在线'+ API_onLine_cnt +'台',itemStyle: {color: '#7171C6'}});
 		   			 }
			    	 if(kj_device_online_count > 0){
			    		 total = kj_device_online_count + kj_device_offline_count+
		    	 			kj_nodevice_online_count + kj_nodevice_offline_count+ 
		    	 			Saas_device_online_count+ Saas_device_offline_count+
		    	 			Saas_nodevice_online_count+ Saas_nodevice_offline_count+                    
		    	 			API_device_online_count+ API_device_offline_count+
		    	 			API_nodevice_online_count+API_nodevice_offline_count;
			    	 }else{
			    		 total = online_count+offline_count;
			    	 }
			    	 
			     }
			     $("#totalNeCount").html(total);
			     //加载环形图
			     if(API_nodevice_offline_count>0){
			    	 myChart.setOption({
						 series: [
					        {
					        		data:arr					        	
					            
					        }
					    ]
				});
			     }else{
			    	 myChart.setOption({
						 series: [
					        {
					            data:[
					            		 {value:online_count, name:'在线'+ online_count +'台',itemStyle: {color: '#3ab9e4'}},
						                {value:offline_count, name:'离线'+offline_count+'台',itemStyle: {color: '#f2f2f2'}}
					            ]
					        }
					    ]
				});
			     }
		}
	});
        //设备状态占比--环形图（end）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
	}
	
	//首页左侧
	function homePageLeft(){
		$.ajax({
			url : webPath + 'mgr/device_getCompanyStaticInfo.action',
			type : 'POST',
			success : function(data){
				 //console.log(data.data[0]);
				 var list = data.data[0];
				 //今日支付金额（保留2位小数）
				 $("#today_pay_sum").html(fmoney(list.today_pay_sum,2));
				 //总支付金额（保留2位小数）
				 $("#total_pay_sum").html(fmoney(list.total_pay_sum,2));
				 //今日支付数
				 $("#today_pay_count").html(fmoneyInteger(list.today_pay_count,2));
				 //今日检测数
				 $("#today_inspect_count").html(fmoneyInteger(list.today_inspect_count,2));
				 //产出设备台数</h3>
				 $("#payedNeCnt").html(fmoneyInteger(list.payedNeCnt,2));
				 //总支付数
				 $("#total_pay_count").html(fmoneyInteger(list.total_pay_count,2));
				 //总报告检测数
				 $("#total_inspect_count").html(fmoneyInteger(list.total_inspect_count,2));
				 homePageLeftTime();
			}
		});
	}
	
	//加载今日top10
	function jinRiTop10(){
        $.ajax({
			url : webPath + 'mgr/device_getCompanyTodayTop10.action',
			type : 'POST',
			success : function(data){
				 //console.log(data.data);
				 var jinRiTop = '<tr> <th>排名</th> <th>别名</th> <th>场景</th> <th>总金额</th> <th title="检测数" style="cursor:pointer;">检测数</th> </tr>';
				 for(var i=0;i<data.data.length;i++){
					 var  scene1_name = data.data[i].scene1_name;
					 if(typeof(scene1_name) == 'undefined'){
						 scene1_name = '';
					 }
					 jinRiTop += '<tr>'
						 		+'	<td>'+(i+1)+'</td>'
					 			+'	<td title="'+data.data[i].device_name+'" style="cursor:pointer;">'+stringEllipsis(data.data[i].device_name)+'</td>'
					 			+'	<td title="'+scene1_name+'" style="cursor:pointer;">'+scene1_name+'</td>'
					 			+'	<td title="'+data.data[i].pay_sum.toFixed(1)+'0'+'" style="cursor:pointer;">'+data.data[i].pay_sum.toFixed(2)+'</td>'
					 			+'	<td title="'+data.data[i].inspect_count+'" style="cursor:pointer;">'+data.data[i].inspect_count+'</td>'
					 			+'</tr>';
				 }
				 $("#jinRiTop").html(jinRiTop);
			}
		});
	}
	
	//加载本月top10
	function benYueTop10(){
        $.ajax({
			url : webPath + 'mgr/device_getCompanyTomonthTop10.action',
			type : 'POST',
			success : function(data){
				 //console.log(data.data);
				 var benYueTop = '<tr> <th>排名</th> <th>别名</th> <th>场景</th> <th>总金额</th> <th title="检测数" style="cursor:pointer;">检测数</th> </tr>';
				 var lengths = data.data.length;
				 if(lengths >= 10){
					 lengths = 10;
				 }
				 for(var i=0; i<lengths; i++){
					 var  scene1_name = data.data[i].scene1_name;
					 if(typeof(scene1_name) == 'undefined'){
						 scene1_name = '';
					 }
					 benYueTop += '<tr>'
						 		+'	<td>'+(i+1)+'</td>'
					 			+'	<td title="'+data.data[i].device_name+'" style="cursor:pointer;">'+stringEllipsis(data.data[i].device_name)+'</td>'
					 			+'	<td title="'+scene1_name+'" style="cursor:pointer;">'+scene1_name+'</td>'
					 			+'	<td title="'+data.data[i].pay_sum.toFixed(1)+'0'+'" style="cursor:pointer;">'+data.data[i].pay_sum.toFixed(2)+'</td>'
					 			+'	<td title="'+data.data[i].inspect_count+'" style="cursor:pointer;">'+data.data[i].inspect_count+'</td>'
					 			+'</tr>';
				 }
				 $("#benYueTop").html(benYueTop);
			}
		});
	}
	
	//字符串省略
	function stringEllipsis(s){
		var num = charStatisticsNumber(s);
		if(num > 8){
			s = s.substring(0,8) + '···';
		}
		return s;
	}
	
	//JS格式化数字金额用逗号隔开保留两位小数
	function fmoney(s, n) { 
		n = n > 0 && n <= 20 ? n : 2; 
		s = parseFloat((s + "").replace(/[^\d\.-]/g, "")).toFixed(n) + ""; 
		var l = s.split(".")[0].split("").reverse(), r = s.split(".")[1]; 
		t = ""; 
		for (i = 0; i < l.length; i++) { 
		t += l[i] + ((i + 1) % 3 == 0 && (i + 1) != l.length ? "," : ""); 
		} 
		return t.split("").reverse().join("") + "." + r; 
	} 
	
	//JS格式化数字金额用逗号隔开，不保留两位小数（不四舍5入）
	function fmoneyInteger(s, n) { 
		n = n > 0 && n <= 20 ? n : 2; 
		s = parseFloat((s + "").replace(/[^\d\.-]/g, "")).toFixed(n) + ""; 
		var l = s.split(".")[0].split("").reverse(), r = s.split(".")[1]; 
		t = ""; 
		for (i = 0; i < l.length; i++) { 
		t += l[i] + ((i + 1) % 3 == 0 && (i + 1) != l.length ? "," : ""); 
		} 
		//return t.split("").reverse().join("") + "." + r; 
		return t.split("").reverse().join(""); 
	} 
	
	
	
	
	
</script>

</head>
<body style="overflow-y:scroll;">
	<div class="content">
		<div class="artboard">
			<div class="wrap clearfix">
				<div class="fl wrapLeft">
					<div class="numList list">
						<h3 class="numTit" title="零点开始累计">今日支付金额</h3>
						<div class="number" id="today_pay_sum"><!-- 217,650 --></div>
					</div>
					<div class="numList list">
						<h3 class="numTit">总支付金额</h3>
						<div class="number" id="total_pay_sum"></div>
					</div>
					<div class="priList list">
						<h3 class="priTit" title="零点开始累计">今日支付数</h3>
						<div class="number" id="today_pay_count"></div>
					</div> 
					<div class="todList list">
						<h3 class="priTit" title="零点开始累计">今日检测数</h3>
						<div class="number" id="today_inspect_count"></div>
					</div>
					<div class="totalList list">
						<h3 class="numTit">产出设备台数</h3>
						<div class="number" id="payedNeCnt"></div>
					</div>
					<div class="blueList list">
						<h3 class="priTit">总支付数</h3>
						<div class="number" id="total_pay_count"></div>
					</div>
					<div class="blueList list">
						<h3 class="numTit">总报告检测数</h3>
						<div class="number" id="total_inspect_count"></div>
					</div>
				</div>
				<div class="wrapMid fl">
					<div>
						<div class="clearfix">
							<ul class="wrapTobTit wrapTobTit1 clearfix fl">
								<li class="active">日监测</li>
								<li>月监测</li>
								<li class="showBtn" style="float: right;margin-right:0px;">热力图</li>
							</ul>
						</div>
						<div class="wrapTabCon1">
							<div class="divCont" id="DayYa" >
								<%-- <img src="<%=_path %>/img/homepage/pic01.png" alt=""> --%>
								<div id="everyDayIncome" style="height:300px;"></div><%-- 每日收入数据 --%>
								<div id="everyDayTest" style="height:300px;"></div><%-- 每日检测数据 --%>
								<div id="everyDayOutput" style="height:300px;"></div><%-- 每日检测数据 --%>
								<div id="everyDayTrend" style="height:300px;"></div><%-- 日主要场景走势对比 --%>
							</div>
							<div class="divCont" id="monthYa"><!-- style="display: none;" -->
								<%-- <img src="<%=_path %>/img/homepage/pic01.png" alt=""> --%>
								<div id="everyMonthIncome" style="height:300px;"></div><%-- 每月收入数据 --%>
								<div id="everyMonthTest" style="height:300px;"></div><%-- 每月检测数据 --%>
								<div id="everyMonthOutput" style="height:300px;"></div><%-- 每月检测数据 --%>
								<div id="everyMonthTrend" style="height:300px;"></div><%-- 月主要场景走势对比 --%>
							</div>
							<div class="divCont" class="hotMap" id="mapYa"><!-- style="display: none;" -->
								<%-- <img src="<%=_path %>/img/homepage/pic02.png" alt=""> --%>
								<div id="mapNum" class="mapHeight"></div> <%-- 省市：热力地图数量  --%>
							</div>
						</div>
					</div>
				</div>
				<div class="wrapRight fr">
					<div style="position:relative">
						<a style="font-size:16px;
		            		display:inline-block; 
		            		color:#ffffff; 
		            		height:24px;line-height:24px;
		            		text-align:center;position:absolute;
		            		top:7px; right:-12px;
		            		background:linear-gradient(#99ffff,#3399ff);
		            		border-radius:3px;padding:0 12px;"
		            	href="<%=_path %>/jsp/memberpage/Insurancepage.jsp"
		            	>使用量</a>
						<h3 class="wrapRightTit">激活设备状态</h3>
						<div class="proportion">
						    <div  id="ring" style="width: 400px;height:230px;margin:0 auto;"></div>
							<%-- <img src="<%=_path %>/img/homepage/ipic03.png" alt=""> --%>
							<div class="proportionNum">总：<span id="totalNeCount"></span>台</div>
						</div>
					</div>
					<div class="topCon">
						<ul class="wrapTobTit wrapTobTit2 clearfix">
							<li class="active">当日Top10</li>
							<li>当月Top10</li>
						</ul>
						<div class="wrapTobCon2">
							<div>
								<table class="topTable" id="jinRiTop">
								    <tr>
										<th>排名</th>
									    <th>别名</th>
									    <th>场景</th>
									    <th>总金额</th>
									    <th>检测数</th>
								    </tr>
								    <!-- <tr>
									   <td>1</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>
								    <tr>
									   <td>1</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>
								    <tr>
									   <td>1</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>
								    <tr>
									   <td>1</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>-->
								</table>
							</div>
							<div style="display: none;">
								<table class="topTable" id="benYueTop">
								    <tr>
										<th>排名</th>
									    <th>别名</th>
									    <th>场景</th>
									    <th>总金额</th>
									    <th>检测数</th>
								    </tr>
								    <!-- <tr>
									   <td>2</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>
								    <tr>
									   <td>2</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>
								    <tr>
									   <td>2</td>
									   <td>SYTX82登机口</td>
									   <td>机场</td>
									   <td>365.00</td>
									   <td>33</td>
								    </tr>-->
								</table>
							</div>
						</div>
					</div>
				</div>
				
			</div>
		</div>
	</div>
	</body>
</html>