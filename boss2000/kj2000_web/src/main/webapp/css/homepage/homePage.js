//地图的js==========================
var cq = '';
var bj = '';
var sh = '';
var tj = '';
//省市：数量
function mapNum(){
	
	//获取省的数量
	var shengNum = "[";
	$.ajax({
		url : webPath + 'mgr/device_getAreaStatic1.action',
		type : 'POST',
		async : false,
		success : function(data){
			 var datas = data.data;
			 var lengths = datas.length;
			 for(var i=0; i<lengths; i++){
				 
				 if(i == lengths-1){//最后一位去掉，号     并  加上]
					 if("黑龙江省"==datas[i].province_name){
						 shengNum += "{name:'"+datas[i].province_name.substring(0, 3)+"',value:"+datas[i].ne_cnt+"}]";
					 }else if("内蒙古自治区"==datas[i].province_name){
						 shengNum += "{name:'"+datas[i].province_name.substring(0, 3)+"',value:"+datas[i].ne_cnt+"}]";
					 }else{
						 shengNum += "{name:'"+datas[i].province_name.substring(0, 2)+"',value:"+datas[i].ne_cnt+"}]";
					 }
				 }else{
					 if("黑龙江省"==datas[i].province_name){
						 shengNum += "{name:'"+datas[i].province_name.substring(0, 3)+"',value:"+datas[i].ne_cnt+"},";
					 }else if("内蒙古自治区"==datas[i].province_name){
						 shengNum += "{name:'"+datas[i].province_name.substring(0, 3)+"',value:"+datas[i].ne_cnt+"},";
					 }else{
						 shengNum += "{name:'"+datas[i].province_name.substring(0, 2)+"',value:"+datas[i].ne_cnt+"},";
					 }
				 }
				 
				 if("重庆市" == datas[i].province_name ){
					 cq = datas[i].ne_cnt;
				 }
				 if("北京市" == datas[i].province_name ){
					 bj = datas[i].ne_cnt;
				 }
				 if("上海市" == datas[i].province_name ){
					 sh = datas[i].ne_cnt;
				 }
				 if("天津市" == datas[i].province_name ){
					 tj = datas[i].ne_cnt;
				 }

			 }
			 //字符串转json
			 shengNum = eval('(' + shengNum + ')');
		}
	});
	//获取市的数量
	var shiNum = "[";
	$.ajax({
		url : webPath + 'mgr/device_getAreaStatic2.action',
		type : 'POST',
		async : false,
		success : function(data){
			//console.log(data)
			 var datas = data.data;
			 var lengths = datas.length;
			 //console.log(datas)
			 for(var i=0; i<lengths; i++){
				 if(charStatisticsNumber(datas[i].city_name) < 2){
					 continue;
				 }
				 //console.log(datas[i].city_name);
				 if(i == lengths-1){//最后一位去掉，号     并  加上]
					 shiNum += "{name:'"+datas[i].city_name.substring(0, 2)+"',value:"+datas[i].ne_cnt+"}]";
				 }else{
					 if(i==0){
						 if(bj){
							 shiNum += "{name:'北京市',value:"+bj+"},";
						 };
						 if (cq) {
							shiNum += "{name:'重庆市',value:" + cq + "},";
						 };
						 if(sh){
							 shiNum += "{name:'上海市',value:"+sh+"},";
						 };
						 if(tj){
							 shiNum += "{name:'天津市',value:"+tj+"},";
						 };
						 
					 }
					 shiNum += "{name:'"+datas[i].city_name.substring(0, 2)+"',value:"+datas[i].ne_cnt+"},";
				 }
			 }
			 //console.log("-=-=-=-=-=")
			 //console.log(shiNum)
			 //字符串转json
			 shiNum = eval('(' + shiNum + ')');
		}
	});
    var jieQuYa = [];
	//
	$.get('../../js/jsonMap/json/china.json',function(chinaJson){
        echarts.registerMap('china', chinaJson);
        
        var myChart = echarts.init(document.getElementById('mapNum'));
	    var geoCoordMap = geoCoordMapChina;//省市经纬度，css/homepage/china_xg.js，如果没有的在这个文件里添加
	    
		var data = shengNum;
		//console.log(data);
		
		var convertData = function (data) {
		    var res = [];
		    for (var i = 0; i < data.length; i++) {
		        var geoCoord = geoCoordMap[data[i].name];
		        if (geoCoord) {
		            res.push({
		                name: data[i].name,
		                value: geoCoord.concat(data[i].value)
		            });
		        }
		    }
		    return res;
		};
		
		option = {
		    backgroundColor:"#062161",//地图背景颜色
		    color:['','#ff60c5','#f4fc6c','#e68b55','#9a68ff','#ff60c5'],/*地图上面的五大项颜色*/
		    tooltip: {
		        trigger: 'item',
		        formatter: function(params) {
		        	if(params.name){
		        		if (params.seriesType) {
			            	//判断 params.data.value 是否是数字
			            	if(isRealNum(params.data.value)){
			            		return params.name + ': ' + params.data.value;
			            	}else{
			            		return params.name + ': ' + params.data.value[2];
			            	}
			            } else {
			                return params.name;
			            }
		        	}
		        	return "";
		        },
		    },
		    legend: {
		        show: false,
		        orient: 'horizontal',
		        left: '50',
		        top:'10',
		        data: ['中国市'],
		        textStyle:{
		                color:'#ffffff'
		        },
		        icon:'circle',
		    },
		    geo: {
		        map: 'china',
		        zoom:1.2,
		        layoutCenter : ['50%','50%'],
				layoutSize : '100%',

		    },
		    series: [
		        {
		            type: 'map',
		            mapType: 'china',
		            showLegendSymbol: false,
		            zoom:1.2,
		            layoutCenter : ['50%','50%'],
				    layoutSize : '100%',
		            label: {
		                normal: {
		                    show: true,/*是否城市名字*/
		                    textStyle:{
		                        color:'#ffffff' //城市颜色
		                    }
		                },
		                emphasis: {
		                   /* show: false,*/
		                    show: true,
		                    textStyle:{color:"#ffffff"},
		                }
		            },
		             itemStyle: {
		                    normal:{
		                        borderColor: '#000000',//区域边框颜色
		                        // borderWidth :1.5
		                        // shadowBlur: 6,
		                        //shadowColor: 'rgba(39,64,110,0.6)',/*地图内的阴影*/
		                        // shadowOffsetY: 10,
		                        // shadowOffsetx: 10
		                        areaColor:"#0f47a3",//区域颜色
		                    },
		                    emphasis: {// 也是选中样式
		                        borderWidth:1,
		                        borderColor:'#fff',
		                        areaColor: '#3fcbfa',
		                        label: {
		                            show: true,
		                            textStyle: {
		                                color: '#fff'
		                            }
		                        }
		                 }    
		            },
		            data: data
		        },
		        {
		            name: '中国市',
		            type: 'scatter',
		            coordinateSystem: 'geo',
		            data: convertData(shiNum/*[
		                {name: "章丘", value: 45},
		                {name: "肇庆", value: 46}
		            ]*/),
		            symbolSize: 5,
		            label: {
		                normal: {
		                    show: false
		                },
		                emphasis: {
		                    show: false
		                }
		            }
		        }
		    ]
		}
		
		myChart.setOption(option);

	});
	
		
}

/* 统计字符串长度  */
function charStatisticsNumber(str){
	if(null!=str && ""!=str){
		var number = str.replace(/\s+/g,"").length;
	}else{
		number = 0;
	}
    return number;
}

function isRealNum(val){
    // isNaN()函数 把空串 空格 以及NUll 按照0来处理 所以先去除
    if(val === "" || val ==null){
        return false;
    }
    if(!isNaN(val)){
        return true;
    }else{
        return false;
    }
} 

















//省：热力地图数量
function mapProvinceNum(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('mapProvinceNum'));
        
        myChart.showLoading();

        $.get('../../js/jsonMap/json/china.json', function (geoJson) {

            myChart.hideLoading();

            echarts.registerMap('china', geoJson);
            
            var option = {
                    title: {
                        text: '香港18区人口密度 （2011）',
                        //subtext: '人口密度数据来自Wikipedia',
                        //sublink: 'http://zh.wikipedia.org/wiki/%E9%A6%99%E6%B8%AF%E8%A1%8C%E6%94%BF%E5%8D%80%E5%8A%83#cite_note-12'
                    },
                    tooltip: {
                        trigger: 'item',
                        formatter: '{b}<br/>{c} (p / km2)'
                    },
                    /*toolbox: {
                        show: true,
                        orient: 'vertical',
                        left: 'right',
                        top: 'center',
                        feature: {
                            dataView: {readOnly: false},
                            restore: {},
                            saveAsImage: {}
                        }
                    },*/
                    visualMap: {
                        min: 800,
                        max: 50000,
                        text:['High','Low'],
                        realtime: false,
                        calculable: true,
                        inRange: {
                            color: ['lightskyblue','yellow', 'orangered']
                        }
                    },
                    series: [
                        {
                            name: '香港18区人口密度',
                            type: 'map',
                            mapType: 'china', // 自定义扩展图表类型
                            itemStyle:{
                                normal:{label:{show:true}},
                                emphasis:{label:{show:true}}
                            },
                            data:[
                                {name: '河北', value: 20057.34},
                                /*{name: '湾仔', value: 15477.48},
                                {name: '东区', value: 31686.1},
                                {name: '南区', value: 6992.6},
                                {name: '油尖旺', value: 44045.49},
                                {name: '深水埗', value: 40689.64},
                                {name: '九龙城', value: 37659.78},
                                {name: '黄大仙', value: 45180.97},
                                {name: '观塘', value: 55204.26},
                                {name: '葵青', value: 21900.9},
                                {name: '荃湾', value: 4918.26},
                                {name: '屯门', value: 5881.84},
                                {name: '元朗', value: 4178.01},
                                {name: '北区', value: 2227.92},
                                {name: '大埔', value: 2180.98},
                                {name: '沙田', value: 9172.94},
                                {name: '西贡', value: 3368},
                                {name: '离岛', value: 806.98}*/
                            ],
                            // 自定义名称映射
                            /*nameMap: {
                                'Central and Western': '中西区',
                                'Eastern': '东区',
                                'Islands': '离岛',
                                'Kowloon City': '九龙城',
                                'Kwai Tsing': '葵青',
                                'Kwun Tong': '观塘',
                                'North': '北区',
                                'Sai Kung': '西贡',
                                'Sha Tin': '沙田',
                                'Sham Shui Po': '深水埗',
                                'Southern': '南区',
                                'Tai Po': '大埔',
                                'Tsuen Wan': '荃湾',
                                'Tuen Mun': '屯门',
                                'Wan Chai': '湾仔',
                                'Wong Tai Sin': '黄大仙',
                                'Yau Tsim Mong': '油尖旺',
                                'Yuen Long': '元朗'
                            }*/
                        }
                    ]
                }

               myChart.setOption(option);
        });
        
        
	}


//市：热力地图数量
function mapCityNum(){
		// 基于准备好的dom，初始化echarts实例
        var myChart = echarts.init(document.getElementById('mapCityNum'));
        
        myChart.showLoading();

        $.get('../../js/jsonMap/json/province/beijing.json', function (geoJson) {

            myChart.hideLoading();

            echarts.registerMap('beijing', geoJson);
            
            var option = {
                    title: {
                        text: '香港18区人口密度 （2011）',
                        //subtext: '人口密度数据来自Wikipedia',
                        //sublink: 'http://zh.wikipedia.org/wiki/%E9%A6%99%E6%B8%AF%E8%A1%8C%E6%94%BF%E5%8D%80%E5%8A%83#cite_note-12'
                    },
                    tooltip: {
                        trigger: 'item',
                        formatter: '{b}<br/>{c} (p / km2)'
                    },
                    /*toolbox: {
                        show: true,
                        orient: 'vertical',
                        left: 'right',
                        top: 'center',
                        feature: {
                            dataView: {readOnly: false},
                            restore: {},
                            saveAsImage: {}
                        }
                    },*/
                    visualMap: {
                        min: 800,
                        max: 50000,
                        text:['High','Low'],
                        realtime: false,
                        calculable: true,
                        inRange: {
                            color: ['lightskyblue','yellow', 'orangered']
                        }
                    },
                    series: [
                        {
                            name: '香港18区人口密度',
                            type: 'map',
                            mapType: 'beijing', // 自定义扩展图表类型
                            itemStyle:{
                                normal:{label:{show:true}},
                                emphasis:{label:{show:true}}
                            },
                            data:[
                                /*{name: '河北', value: 20057.34},*/
                                /*{name: '湾仔', value: 15477.48},
                                {name: '东区', value: 31686.1},
                                {name: '南区', value: 6992.6},
                                {name: '油尖旺', value: 44045.49},
                                {name: '深水埗', value: 40689.64},
                                {name: '九龙城', value: 37659.78},
                                {name: '黄大仙', value: 45180.97},
                                {name: '观塘', value: 55204.26},
                                {name: '葵青', value: 21900.9},
                                {name: '荃湾', value: 4918.26},
                                {name: '屯门', value: 5881.84},
                                {name: '元朗', value: 4178.01},
                                {name: '北区', value: 2227.92},
                                {name: '大埔', value: 2180.98},
                                {name: '沙田', value: 9172.94},
                                {name: '西贡', value: 3368},
                                {name: '离岛', value: 806.98}*/
                            ],
                            // 自定义名称映射
                            /*nameMap: {
                                'Central and Western': '中西区',
                                'Eastern': '东区',
                                'Islands': '离岛',
                                'Kowloon City': '九龙城',
                                'Kwai Tsing': '葵青',
                                'Kwun Tong': '观塘',
                                'North': '北区',
                                'Sai Kung': '西贡',
                                'Sha Tin': '沙田',
                                'Sham Shui Po': '深水埗',
                                'Southern': '南区',
                                'Tai Po': '大埔',
                                'Tsuen Wan': '荃湾',
                                'Tuen Mun': '屯门',
                                'Wan Chai': '湾仔',
                                'Wong Tai Sin': '黄大仙',
                                'Yau Tsim Mong': '油尖旺',
                                'Yuen Long': '元朗'
                            }*/
                        }
                    ]
                }

               myChart.setOption(option);
        });
        
        
	}