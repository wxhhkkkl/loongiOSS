package com.plat.action.plat;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.controller.DeviceControlUtils;
import com.plat.service.INeOnlineService;
import com.plat.util.DateUtil;

@Controller
@Scope("prototype")
public class NeOnlineAction  extends BaseAction{
	@Resource
	private INeOnlineService neOnlineService;
	@Resource
	private DeviceControlUtils deviceControlUtils;
	
	
	private Logger logger = Logger.getLogger(NeOnlineAction.class);
	
	
	
	public void getNeOnLineStatus() {
		HttpServletRequest request = this.getHttpServletRequest();
		//当前登录人（创建人ID）
		Map<String, String> map = new HashMap<String, String>();
		String ne_id = request.getParameter("ne_id");
		String startDate = request.getParameter("startDate");
		map.put("ne_id", ne_id);
		map.put("starttime", startDate);
		Map<String,Object> retMap = neOnlineService.getNeOnLineStatus(map);
		this.returnObjectToJSON(retMap);
	}
	
	
	public void sendNePingCommand(){
		HttpServletRequest request = this.getHttpServletRequest();
		//当前登录人（创建人ID）
		Map<String, Object> map = new HashMap<String, Object>();
		String ne_no = request.getParameter("ne_no");
		map.put("ne_no", ne_no);
		Date time = new Date();
		String reqTime = time.getTime()+"";
		map.put("ping_time", DateUtil.format(time));
		Map retMap = deviceControlUtils.pingNe(ne_no, reqTime);
		if(retMap!=null){
			map.putAll(retMap);
			if(retMap.get("code")!=null && "0".equals(retMap.get("code").toString())){
				map.put("send_result", true);
				this.returnObjectToJSON(map);
				return;
			}
		}
		map.put("send_result", false);
		this.returnObjectToJSON(map);
		return;
	}
}
