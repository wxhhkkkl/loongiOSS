<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<!DOCTYPE html >
<html lang="en" style="overflow:auto;overflow-x:hidden;">
<head>
<%@ include file="../base.jsp" %>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>保险首页</title>
    <link rel="stylesheet" href="./css/base.css">
    <link rel="stylesheet" href="./css/text.css">
    <link href="./css/jquery.mCustomScrollbar.css" rel="stylesheet" type="text/css" />
    <link rel="stylesheet" href="./css/qtip.css">
    <link rel="stylesheet" type="text/css" href="<%=_path %>/css/homepage/base.css" />
	<link rel="stylesheet" type="text/css" href="<%=_path %>/css/homepage/chart.css" />
    
    <!-- ext支持FusionCharts插件 -->
	<script type="text/javascript" src="<%=_path %>/js/FusionCharts/FusionCharts.js"></script>
    
    <%-- 地图经纬度 --%>
	<script src="<%=_path %>/css/homepage/china_xg.js" type="text/javascript" charset="utf-8"></script>
	<%-- 地图加载  --%>
	<script src="./js/homePage.js" type="text/javascript" charset="utf-8"></script>
	<%-- 统计图echarts.js  包含所有图表组件--%>
	<script src="<%=_path %>/js/ECharts/echarts.min.js" type="text/javascript" charset="utf-8"></script>
    <script src="./js/jquery.js"></script>
    <script src="./js/jquery-ui-1.10.4.min.js"></script>
    <script src="./js/jquery.mousewheel-3.0.6.min.js"></script>
    <script src="./js/jquery.mCustomScrollbar.min.js"></script>
    <script src="./js/qtip.js"></script>
    <!-- 定义全局工程路径供js使用 -->
</head>
<body style="overflow-y:scroll;overflow-x:hidden;'">
    <div class="box">
        <div class="header">
            <h2 class="h2"      data-type="task">数据看板</h2>
            <p><span class="month" id = "mymonth">2019-3-21</span><span class="time" id = "mytime">16:32:45</span><span class="week" id = "myweek" >星期三</span>
            	<a style="font-size:16px;
            		display:inline-block; 
            		color:#ffffff; 
            		height:24px;line-height:24px;
            		text-align:center;float:right;
            		background:linear-gradient(#99ffff,#3399ff);
            		border-radius:3px;padding:0 12px;
            		margin:-10px 30px 0 0"
            		href="<%=_path %>/jsp/member/memberpage.jsp"
            	>运营数据</a>
            </p>
        </div>
        <div class="content">
            <div class="left">
                <div class="top">
                    
                        <span id="triangle-topright" class="sss" data-target=".show2"></span>
                        <div class="tab">
                            <a class="active showt1 sss" data-target=".show1"    data-type="task">子组织排名(日）</a>
                            <a class="showt2 sss" data-target=".show2"   data-type="task" id="checkTop">子组织排名(累计）</a>
                        </div>
                    <div class="show1">
                        <div class="body">
                            <p class="th">
                                <span class="paiming"  data-type="task">排名</span>
                                <span class="name"  data-type="task">组织名称</span>
                                <span class="renshu"  data-type="task">检测数</span>
                            </p>
                            <div class="table " id= "companytopDay">
                            	<div id="mCSB_1_container"></div>
                               
                            </div>
                        </div>
                    </div>
                    <div class="show2">
                        <div class="body">
                            <p class="th">
                                <span class="paiming" data-type="task">排名</span>
                                <span class="name" data-type="task">组织名称</span>
                                <span class="renshu" data-type="task">检测数</span>
                            </p>
                            <div class="table" id= "companytop">
                            	<div id="mCSB_2_container"></div>
                                
                            </div>
                        </div>
                    </div>
                </div>
                <div class="bottom">
                    <div class="title" data-type="task"  data-type="task">设备排名TOP10</div>
                    <div class="zhuang">
                    <p class="th">
                            <span class="pai" data-type="task"  data-type="task">排名</span>
                            <span class="bie" data-type="task"  data-type="task">别名</span>
                            <span class="shumu" data-type="task"  data-type="task">检测数</span>
                        </p>
                        <div class="table" id = neTop>
                        	<div id="mCSB_3_container"></div>
                               
                        </div>
                    </div>
                </div>
            </div>
            <div class="zhongjian">
                <div class="float1">
                    <span class="name">检测总数</span>
                    <p class="num" id = "totalnum" >
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                    </p>
                </div>
                <div class="float2">
                    <span class="name">今日检测数</span>
                    <p class="num" id = "todaynum" style="text-align:center;">
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                        <span>5</span>
                    </p>
                </div>
                <!-- 热力图 -->
                <div class="con" >
                    <div id="mapNum" class="mapHeight" style="width: 100%;height:600px;margin:0 auto;"></div> <%-- 省市：热力地图数量  --%>
                </div>
            </div>
            <div class="right">
                <div class="right_1">
                    <div class="top">
                        <a  data-type="task" href="<%=_path %>/jsp/nemanagement/management_vendor_ne.jsp">设备状态占比</a>
                    </div>
                    <div  id="ring" style="width: 100%;height:230px;margin:0 auto;"></div>
                    <span class="zong">
                        总：<em  data-type="task"><span id="totalNeCount"></span>台</em>
                    </span>
                </div>
                <div class="right_2">
                    <div class="name">
                        <a  data-type="task" href="<%=_path %>/jsp/nemanagement/insurance_vendor_ne.jsp">临期设备数</a>
                    </div>
                    <div class="list">
                        <p><span class="span1"  data-type="task">已到期</span><span class="span2"  data-type="task" ><a id="expired" style="color:#FFFFFF"  href="<%=_path %>/jsp/nemanagement/insurance_vendor_ne.jsp?expire_preiod=0">0台</a></span></p>
                        <p><span class="span1"  data-type="task">一周内到期</span><span class="span2"  data-type="task" ><a id="weekexpire"  style="color:#FFFFFF" href="<%=_path %>/jsp/nemanagement/insurance_vendor_ne.jsp?expire_preiod=1">0台</a></span></p>
                        <p><span class="span1"  data-type="task">两周内到期</span><span class="span2"  data-type="task" ><a id="twoweekexpire" style="color:#FFFFFF" href="<%=_path %>/jsp/nemanagement/insurance_vendor_ne.jsp?expire_preiod=2">0台</a></span></p>
                    </div>
                </div>
            </div>
        </div>
        <div class="foot">
           <!--  <div class="head">
                <a>近期检测数数柱状图</a>
            </div> -->
            <div class="b_b">
            <div id="everyDayIncome" style="width: 100%;height:260px;" ></div><%-- 每日收入数据 --%>
            </div>
        </div>
    </div>
    <script>
        (function($){
        $(window).load(function(){
            $(".table").mCustomScrollbar({
                scrollButtons:{
                    enable:false,//是否添加 滚动条两端按钮支持 值:true,false
                    scrollType:"continuous",//滚动按钮滚动类型 值:”continuous”(当你点击滚动控制按钮时断断续续滚动) “pixels”(根据每次点击的像素数来滚动) 
                    scrollSpeed:100,//设置点击滚动按钮时候的滚动速度(默认 20)
                    scrollAmount:100//设置点击滚动按钮时候每次滚动的数值 像素单位 默认 40像素
                },
                horizontalScroll:false,//是否创建一个水平滚动条 默认是垂直滚动条
                set_width:false,//：设置你内容的宽度 值可以是像素或者百分比
                set_height:false,//：设置你内容的高度 值可以是像素或者百分比
                mouseWheel:true,//鼠标滚动的支持 值为:true.false
                //mouseWheelPixels:10,//：鼠标滚动中滚动的像素数目(step) 值为以像素为单位的数值
                callbacks:{
                     onScrollStart:function(){//使用自定义的回调函数在滚动时间开始的时候执行
                     
                     },
                     onScroll:function(){//自定义回调函数在滚动中执行 
                     
                     },
                     onTotalScroll:function(){//当滚动到底部的时候调用这个自定义回调函数
                     
                     },
                     onTotalScrollBack:function(){//当滚动到顶部的时候调用这个自定义回调函数
                     
                     },
                     onTotalScrollOffset:10,//设置到达顶部或者底部的偏移量 像素单位                     
                     
                     whileScrolling:function(){//当用户正在滚动的时候执行这个自定义回调函数
                     
                     },
                     whileScrollingInterval:10,//设置调用 whileScrolling 回调函数的时间间隔 毫秒单位
                }
            });
        });
    })(jQuery);
    </script>
        
    <script>
        $(function(){
        	jinRiComDayTop10();
           $('.sss').on('click',function(){
               $('.active').removeClass('active');
               $('.show1').hide();
               $('.show2').hide();
               $($(this).attr('data-target')).show()   ; 
               if($(this).attr('data-target') == '.show2'){
                   $('.left .top').addClass('ddd');
                   $('#triangle-topright').hide();
                   $('.showt2').addClass('active');
                   jinRiComTop10();
               }else{
                $('.left .top').removeClass('ddd');
                   $('#triangle-topright').show();
                   $('.showt1').addClass('active');
					
               }
           });
        });
    </script>
    <script>
    	$(function(){
    		//展示时间
    		 myDate();
    		//检测数
    		 statistic();
    		//环形图
    		mychartos();
    		//热力地图数量
    		mapNum();
    		//设备top10
    		jinRiNeTop10();
    		//柱状图
    		everyDayIncome();
    	//	jinRiComDayTop10();
    		//组织排名
    	//	jinRiComTop10();
    		expired();
    	});
    	
    </script>
    
    <script type="text/javascript">
    function myDate(){
    	//时间
		Date.prototype.Format = function (fmt) { //author: meizz 
		    var o = {
		        "M+": this.getMonth() + 1, //月份 
		        "d+": this.getDate(), //日 
		        "H+": this.getHours(), //小时 
		        "m+": this.getMinutes(), //分 
		        "s+": this.getSeconds(), //秒 
		        "q+": Math.floor((this.getMonth() + 3) / 3), //季度 
		        "S": this.getMilliseconds() //毫秒 
		    };
		    if (/(y+)/.test(fmt)) fmt = fmt.replace(RegExp.$1, (this.getFullYear() + "").substr(4 - RegExp.$1.length));
		    for (var k in o)
		    if (new RegExp("(" + k + ")").test(fmt)) fmt = fmt.replace(RegExp.$1, (RegExp.$1.length == 1) ? (o[k]) : (("00" + o[k]).substr(("" + o[k]).length)));
		    return fmt;
		};
		var time1 = new Date().Format("yyyy-MM-dd");
		var time2 = new Date().Format("HH:mm:ss");
		var mydate=new Date();
	    var myddy=mydate.getDay();//获取存储当前日期
		var weekday=["星期日","星期一","星期二","星期三","星期四","星期五","星期六"];
		var myweek = weekday[myddy];
		 $("#mymonth").html(time1);
		 $("#mytime").html(time2);
		 $("#myweek").html(myweek);
		 setTimeout(myDate,1000); 
    }
   
    function statistic(){
   	 $.ajax({
			url : webPath +  'mgr/device_getCompanyStaticInfo.action',
			type : 'POST',
			success : function(data){
				 //console.log(data.data[0]);
				 var list = data.data[0];
				 //今近期检测数数
				 $("#todaynum").html(fmoneyInteger(list.today_inspect_count,2));
				 //总报告检测数
				 $("#totalnum").html(fmoneyInteger(list.total_inspect_count,2));
			}
		});
    };
   
    
    function expired(){
    	
      	 $.ajax({
   			url : webPath +  'mgr/device_getDeviceExpireCount.action',
   			type : 'POST',
   			data : {'endDate' :currentTime},
   			success : function(data){
   				 //console.log(data.data[0]);
   				 //一周
   				 $("#expired").html(fmoneyInteger(data.data[0].weekcut,2)+"台");
   				 $("#weekexpire").html(fmoneyInteger(data.data[1].weekcut,2)+"台");
   			 	$("#twoweekexpire").html(fmoneyInteger(data.data[2].weekcut,2)+"台");
   			}
   		});
       }
    function mychartos(){
    	//环形图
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
		            center: ['50%', '40%'], //显示位置 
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
			url : webPath + 'mgr/device_getRentCompanyNeOfflineCount.action',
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
			    		 total = online_count+offline_count;  //总数
			  											  	 
			     }
			     $("#totalNeCount").html(total);
			     //加载环形图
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
	});
        //设备状态占比--环形图（end）-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
    }
    
  //JS格式化数字金额用逗号隔开，不保留两位小数（不四舍5入）
	function fmoneyInteger(s, n) { 
		n = n > 0 && n <= 20 ? n : 2; 
		s = parseFloat((s + "").replace(/[^\d\.-]/g, "")).toFixed(n) + ""; 
		var l = s.split(".")[0].split("").reverse();
		//var r = s.split(".")[1]; 
		t = ""; 
		for (var i = 0; i < l.length; i++) { 
		t += l[i] + ((i + 1) % 3 == 0 && (i + 1) != l.length ? " " : " "); 
		} 
		//return t.split("").reverse().join("") + "." + r; 
		return t.split("").reverse().join(""); 
		
	} 
	
	//加载今近期检测数top10
	function jinRiNeTop10(){
		$.ajax({
			url : webPath + 'mgr/device_getRentCompanyTodayTop10.action',
			type : 'POST',
			success : function(data){
				 var jinRiNeTop = '' ;
				 for(var i=0;i<data.data.length;i++){
					 if(i < 3){
						 jinRiNeTop += '<p>'
						 		+' <span class="pai" data-type="task"><img src="./img/jp'+(i+1)+'.png" alt=""></span>'
					 			+' <span class="bie" data-type="task" title='+data.data[i].device_name+'>'+data.data[i].device_name+'</span>'
					 			+' <span class="shumu" data-type="task" title='+data.data[i].inspect_count+'>'+data.data[i].inspect_count+'</span>'
					 			+' </p>';
					 }else{
						 jinRiNeTop += '<p>'
					 			+' <span class="pai" data-type="task"  data-type="task">'+(i+1)+'</span>'
					 			+' <span class="bie" data-type="task" title='+data.data[i].device_name+'>'+data.data[i].device_name+'</span>'
					 			+' <span class="shumu" data-type="task"  title='+data.data[i].inspect_count+'>'+data.data[i].inspect_count+'</span>'
					 			+' </p>';
					 }
				 }
				 $("#neTop #mCSB_3_container").html(jinRiNeTop);
			}
		});
	};
	//加载子组织总top10
	function jinRiComTop10(){
		
        $.ajax({
			url : webPath + 'mgr/statMrg_findCompanyTopRanking.action',
			type : 'POST',
			 success : function(data){
				 var jinRiComTop = '';
				 if(data != ""){
				 for(var i=0;i<data.data.length;i++){
					 if(i < 3){
						 jinRiComTop += '<p>'
						 		+' <span class="img"><img src="./img/jp'+(i+1)+'.png" alt=""></span>'
					 			+' <span class="name"  data-type="task" title='+data.data[i].company_name+'>'+data.data[i].company_name+'</span>'
					 			+' <span class="renshu"  data-type="task" title='+data.data[i].inspect_count+'>'+data.data[i].inspect_count+'</span>'
					 			+' </p>';
					 }else{
						 jinRiComTop += '<p>'
					 			+' <span class="img" data-type="task">'+(i+1)+'</span>'
					 			+' <span class="name" data-type="task" title='+data.data[i].company_name+'>'+data.data[i].company_name+'</span>'
					 			+' <span class="renshu"  data-type="task" title='+data.data[i].inspect_count+'>'+data.data[i].inspect_count+'</span>'
					 			+' </p>';
					 }
				 }
				 }
				 $("#companytop #mCSB_2_container").html(jinRiComTop);
			} 
		});
	};
	//加载子组织日top10
	function jinRiComDayTop10(){
        $.ajax({
			url : webPath + 'mgr/statMrg_findCompanyToDayRanking.action',
			type : 'POST',
		 	success : function(value){
				 var jinRiComTopDay = '';
				 if(value != ''){
					 for(var i=0;i<value.data.length;i++){
						 if(i < 3){
							 jinRiComTopDay += '<p>'
							 		+' <span class="img"><img src="./img/jp'+(i+1)+'.png" alt=""></span>'
						 			+' <span class="name"  data-type="task" title='+value.data[i].company_name+'>'+value.data[i].company_name+'</span>'
						 			+' <span class="renshu"  data-type="task" title='+value.data[i].inspect_count+'>'+value.data[i].inspect_count+'</span>'
						 			+' </p>';
						 }else{
							 jinRiComTopDay += '<p>'
						 			+' <span class="img" data-type="task">'+(i+1)+'</span>'
						 			+' <span class="name" data-type="task" title='+value.data[i].company_name+'>'+value.data[i].company_name+'</span>'
						 			+' <span class="renshu"  data-type="task" title='+value.data[i].inspect_count+'>'+value.data[i].inspect_count+'</span>'
						 			+' </p>';
						 }
					 }
				 }
				 
				 $("#companytopDay #mCSB_1_container").html(jinRiComTopDay);//companytopDay
				 
				        		
				        	
				  
			} 
		});
	};
	

	var myChart;
    //柱状图
	function everyDayIncome(){
		// 基于准备好的dom，初始化echarts实例
        myChart = echarts.init(document.getElementById('everyDayIncome'));
        var colors = ['#00e0ff'];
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
            	 left: '5%',
                 right: '5%'
                // bottom: '20%'

              //  right: '80%'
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
                data:['近期检测数'],
                textStyle:{//图例文字的样式
                    color:'#3ab9e4',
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
                   // name: '近期检测数数柱状图',
                    min: 0,
                    max: 300,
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
                    name:'近期检测数',
                    type:'bar',
                    barWidth : 10,//柱图宽度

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
			url : webPath + 'mgr/device_getDeviceChart.action',
			type : 'POST',
			success : function(data){
				     var datas = data.data;
				     var x1 = [];
				     var y1 = [];
				     var y1y2 = [];//获取最大值用
				     if(datas.length >= 30){
				    	 for(var i=0;i<30;i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 10);//只要后2位
							 y1[i] = data.data[i].inspect_count;//.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 y1y2.push(y1[i]);
						 }
				     }else{
				    	 for(var i=0; i<datas.length; i++){
							 x1[i] = data.data[i].pay_day.substr(data.data[i].pay_day.length - 10);//只要后2位
							 y1[i] = data.data[i].inspect_count;//.replace(/,/g,'');//.replace(/,/g,'');去除逗号;
							 y1y2.push(y1[i]);
						 }
				     }
				     //js数组获取最大值
				     var yMax = Math.max.apply(null,y1y2);
				     if(yMax<10){
				    	 yMax=10;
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
				                    name:'近期检测数',
				                    data:y1
				                }
				            ]
					});
				     
			}
		});
        
	};
	
    
    </script>
   
</body>
</html>
