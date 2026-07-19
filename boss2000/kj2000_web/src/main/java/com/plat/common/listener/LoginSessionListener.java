package com.plat.common.listener;

import java.util.Map;

import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;

import com.plat.service.plat.ILoginRecordService;

public class LoginSessionListener implements HttpSessionBindingListener {

	private Long userId;
	private Map<String, String> recordmap;
	private ILoginRecordService loginRecordService;
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Map<String, String> getRecordmap() {
		return recordmap;
	}
	public void setRecordmap(Map<String, String> recordmap) {
		this.recordmap = recordmap;
	}
	public LoginSessionListener(){};
	public LoginSessionListener(Long userId,ILoginRecordService loginRecordService){
		this.userId = userId;
		this.loginRecordService=loginRecordService;
	};
	
	@Override
	public void valueBound(HttpSessionBindingEvent event) {
		//更新登陆记录
		recordmap = loginRecordService.LoginRecord(userId+"");
	}
	@Override
	public void valueUnbound(HttpSessionBindingEvent event) {
		if(loginRecordService!=null){
			loginRecordService.LoginOutRecord(recordmap);
		}
	}
}