window.management_ping_win = {
	pingWindow_ne:null,
	online_ping_btn_fun:null,
	init : function(recode) {
		var ne_no = recode.data.ne_no;
		var ne_id = recode.data.ne_id;
		var online_status = recode.data.online_status;
	
		
		
		var layout_html = '<div class="containbox">'+
								'<div class="b-tit">'+
									'<span id="panel_ne_id" class="lab">设备：'+ne_no+'</span>'+
									'<span id="panel_online_id" class="sta off"></span>'+
								'</div>'+
								'<div class="b-con">'+
									'<p id="ping_status" class="txt1">正在连接设备(共3次连接尝试)...</p>'+
									'<p id="connect1" class="txt2">第一次尝试：'+'<a id="connect1_ing" class="ing">进行中(0)...</a>'+'<a id="connect1_result" class="result">成功</a></p>'+
									'<p id="connect2" class="txt2">第二次尝试：'+'<a id="connect2_ing" class="ing">进行中(0)...</a>'+'<a id="connect2_result" class="result">成功</a></p>'+
									'<p id="connect3" class="txt2">第三次尝试：'+'<a id="connect3_ing" class="ing">进行中(0)...</a>'+'<a id="connect3_result" class="result">成功</a></p>'+
								'</div>'+
							'</div>';
		var onlineStatusChange = function(online_status){
			var online_status_name = online_status_render(online_status);
			var online_span = document.getElementById("panel_online_id");
			if(online_span){
				online_span.innerText=online_status_name;
				if(online_status && online_status==1){
					online_span.setAttribute("class", "sta on");
				}else{
					online_span.setAttribute("class", "sta off");
				}
			}
			return online_status_name;
		};
		
		
		var ping_ne_panel=new Ext.Panel({
            id:'return_ne_formPanel',
            baseCls: 'my-panel-no-border',
            anchor:'100%',
            html: layout_html,
            listeners:{
            	afterrender:function(c){
            		onlineStatusChange(online_status);
            	}
            }
//            layout : 'fit',
//            trackResetOnLoad:true,
//            items:[
//                   returnPanel
//            ]
        });
		var timestamp = Ext.util.Format.date(new Date(),'Y-m-d H:i:s');
		var online_ping_btn_fun_index = 0;
		var connect_index=0;
		var timeid=null;
		var online_ping_btn_fun_timer=null;
		function stpoTimer(timer){
			if(timer){
				window.clearTimeout(timer);
			}
		}
		var connect = function(){
			connect_index++;
			console.log('connect',connect_index);
			var connectIng = document.getElementById("connect"+online_ping_btn_fun_index+"_ing");
			var connectResult = document.getElementById("connect"+online_ping_btn_fun_index+"_result");
			connectIng.innerText="进行中("+connect_index+")...";
			Ext.Ajax.request({
				url : webPath+'mgr/neOnline_getNeOnLineStatus.action',
				params : {
					'ne_id' : ne_id,
					'startDate':timestamp
				},
				success : function(request,options) {
					var json = Ext.util.JSON.decode(request.responseText);
					console.log('connect_index='+connect_index,json);
					if(json && json.length>0){
						var status = json.service_status;
						var online_status_name = onlineStatusChange(status);
						if(status && status==1){
							connectIng.hide();
							var text = online_status_name+"，连接耗时"+json.timediff+"秒。";
							connectResult.show();
							connectResult.innerText=text;
							stpoTimer(timeid);
							return;
						}
					}
				},
				failure : function() {
					Ext.Msg.show({
						title : '错误提示',
						msg : '销毁时发生错误!',
						buttons : Ext.Msg.OK,
						icon : Ext.Msg.ERROR
					});
				}
			});
			if(connect_index>=3){
				connect_index=0;
				connectIng.innerText=(connectIng.innerText+",超时！");
				onlineStatusChange(0);
				finishTimer();
			}else{
				timeid = window.setTimeout(connect, 10000);
			}
		};
		function finishTimer(){
			if(online_ping_btn_fun_index>=3){
				online_ping_btn_fun_index=0;
				document.getElementById("ping_status").innerText = "会话结束";
//				Ext.getCmp("online_ping_btn").setDisabled(false);
			}
		}
		
		online_ping_btn_fun = function(){
			online_ping_btn_fun_index++;
			console.log('online_ping_btn_fun',online_ping_btn_fun_index);
//			if(online_ping_btn_fun_index==1){
			var connect_p = document.getElementById("connect"+online_ping_btn_fun_index);
			if(connect_p){
				connect_p.setAttribute("class", "txt1");
			}
//			}
			
			Ext.Ajax.request({
				url : webPath+'mgr/neOnline_sendNePingCommand.action',
				params : {
					'ne_no' : ne_no,
				},
				success : function(request,options) {
					var json = Ext.util.JSON.decode(request.responseText);
					console.log('online_ping_btn_fun_index='+online_ping_btn_fun_index,json);
					var send_result=json.send_result;
					timestamp = json.ping_time;
					if(send_result){
						timeid = window.setTimeout(connect, 10000);
					}else{
						document.getElementById("connect"+online_ping_btn_fun_index+"_ing").innerText="失败，{code="+json.code+"},"+json.msg;
						finishTimer();
					}
					if(online_ping_btn_fun_index<3){
						var timer_pre = 35000;
						if(!send_result){
							timer_pre = 10000;
						}
						online_ping_btn_fun_timer = window.setTimeout(online_ping_btn_fun, timer_pre);//35秒ping一次
					}
				},
				failure : function() {
					stpoTimer(online_ping_btn_fun_timer);
					pingWindow_ne.close();
					Ext.Msg.show({
						title : '错误提示',
						msg : '未知错误!',
						buttons : Ext.Msg.OK,
						icon : Ext.Msg.ERROR
					});
				}
			});
		};
		
		//窗口
		pingWindow_ne = new Ext.Window({
				title : '设备离在线手工测试',
			closable : false,
			width : 500,
			modal : true,
			height : 350,
			closeAction : 'close',
			plain : true, 
			//layout: 'border',
			layout : "fit",
			
			buttons : [ {
				text : '离在线检测',
				id : 'online_ping_btn',
				hidden:true,
				handler : function() {
//					Ext.getCmp("online_ping_btn").setDisabled(true); 
					
				}

			}, {
				text : '关闭',
				handler : function() {
					stpoTimer(timeid);
					stpoTimer(online_ping_btn_fun_timer);
					pingWindow_ne.close();
				}
			} ]
		});
		pingWindow_ne.add(ping_ne_panel);
	},
	
	show : function() {
		pingWindow_ne.show();
		window.setTimeout(online_ping_btn_fun, 1000);//35秒ping一次
	}
};

