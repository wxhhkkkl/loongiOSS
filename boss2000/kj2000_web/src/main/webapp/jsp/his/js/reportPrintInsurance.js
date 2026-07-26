//var reportId = getQueryString(reportId)
var reportId = getUrlParam('report_code');
//alert(reportId);
$("#reportId").val(reportId);
new Vue({
	 el: '#print',
   data:function() {
		return {
			nickName:'',
		 	sex:'',
		 	mobile:'',
		 	inspectDateStr:'',
		 	relatedNo: '',
		 	payNum:'',
			list:{},
			
		}
	},
	mounted:function() {
		//this.reverseMessage()
   },
   created:function(){
   	var _this = this 
		$.ajax({
			type:"post",
			url:"http://wx.jiankangzhan.com/api/v1/printReport/getReportPrint",
			dataType: 'json',
			data:{
				//reportId:  reportId 
				//reportId:  'KJ103IS00000111181022170095084'
				reportId: $("#reportId").val()
				
			},
			success:function(data){
				if(data.code == 200){
					$('#print').css("visibility","visible");
					if(data.data.infoView != null){
						_this.nickName = data.data.infoView.nickName,
					 	_this.sex = data.data.reportView.sex,
					 	_this.mobile = data.data.infoView.mobile,
					 	_this.relatedNo = data.data.infoView.relatedNo,
					 	document.title = data.data.infoView.nickName + data.data.infoView.mobile
					}
				 	_this.inspectDateStr = data.data.reportView.inspectDateStr,
				 	_this.payNum = data.data.payNum,
				 	_this.list = data.data.reportView.firsts
					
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

