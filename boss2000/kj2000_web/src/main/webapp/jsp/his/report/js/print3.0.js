//var reportId = getQueryString(reportId);
//var reportId = "KJ103IS00000111181107105663992";
var reportId = getUrlParam('report_code');
$("#reportId").val(reportId);
new Vue({
	 el: '#print',
    data:function() {
		return {
			reportId:'',
			nickName:'',
			age:'',
		 	sex:'',
		 	mobile:'',
		 	totalScore:'',
		 	ranking:'',
		 	inspectDateStr:'',
		 	headimgurl:'',
			height:'',
			weight:'',
			userId:'',
		 	relatedNo: '',
		 	payNum:'',
		 	titleSex:'',
		 	birthdayStr:'',
		 	cardNo:'',
		 	reportNewThreeViems: [],
			dietList:[],
			nutritionList:[],
			motionList:[],
			recipes:'',
			options:['一','二','三','四','五','六','七','八','九','十','十一','十二','十三','十四','十五','十五','十六']
		}
	},
    created:function(){
    	var _this = this 
		$.ajax({
			type:"post",
			url:"http://wx.jiankangzhan.com/api/v1/printReport/getReportV3Print",
			dataType: 'json',
			data:{
				reportId: $("#reportId").val() 
			},
			success:function(data){
				if(data.code == 200){
					$('#print').css("visibility","visible");
					if(data.data.infoView != null){
						_this.nickName = data.data.infoView.nickName,
					 //	_this.sex = data.data.reportView.sex,
					 	_this.mobile = data.data.infoView.mobile,
					 	//_this.height = data.data.infoView.height,
					 	//_this.weight = data.data.infoView.weight,
					 	_this.birthdayStr = data.data.infoView.birthdayStr,
					 	_this.userId = data.data.infoView.userId
					 	document.title = data.data.infoView.nickName + data.data.infoView.mobile
					}
					_this.sex = data.data.reportBaseThreeData.sex,
				 	_this.inspectDateStr = data.data.reportBaseThreeData.inspectDateStr,
				 	_this.totalScore = data.data.reportBaseThreeData.totalScore,
				 	_this.ranking = data.data.reportBaseThreeData.ranking,
				 	_this.titleSex = data.data.reportBaseThreeData.titleSex,
				 	_this.age = data.data.reportBaseThreeData.age,
				 	_this.height = data.data.reportBaseThreeData.height,
				 	_this.weight = data.data.reportBaseThreeData.weight,
				 	_this.payNum = data.data.payNum,
				 	_this.cardNo = data.data.cardNo,
				 	
				 	_this.reportNewThreeViems = data.data.reportBaseThreeData.reportNewThreeViems,
				 	
				 	_this.recipes = data.data.recipes.daylist
				 	
					setTimeout(function(){
						window.print();
					},300);
				}
			},
			error:function(){}
		});
		//建议
		$.ajax({
			type:"post",
			url:"http://report-v3.jiankangzhan.com/v3/reportContent/querySuggestByReportId",
			dataType: 'json',
			data:{
				reportId: $("#reportId").val() 
			},
			success:function(data){
				if(data.code == 200){
					_this.dietList = data.data.healthAdviceVo.dietList,
					_this.nutritionList = data.data.healthAdviceVo.nutritionList,
					_this.motionList = data.data.healthAdviceVo.motionList

					setTimeout(function(){
						jump(5);
						window.print();
					},200);
				}
			},
			error:function(){}
		});
		
   },
})
//获取url中的参数
function getUrlParam (report_code) {
     var reg = new RegExp("(^|&)" + report_code + "=([^&]*)(&|$)");
     var r = window.location.search.substr(1).match(reg);
     if (r!= null) {
        return unescape(r[2]);
     }else{
        return null;
     }
}
function jump(count) {      
    window.setTimeout(function(){      
	        count--;      
	        if(count > 0) {      
	            jump(count);      
	        } else {      
	            window.opener=null;  
	            window.open('','_self');  
	            window.close();  
	        }      
	    }, 1000);      
	}

