/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:PropertiesUtil.java 
 * 包名:com.plat.util 
 * 创建日期:2018年12月3日下午1:50:19 
 * Copyright (c) 2018, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.util;

import org.springframework.beans.factory.annotation.Value;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：PropertiesUtil    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2018年12月3日 下午1:50:19           
 * @version </pre>    
 */
public class PropertiesUtil {
	private @Value("${timertask.switch.email}")
	String timerTaskSwitchEmail;

	private @Value("${timertask.switch.message}")
	String timerTaskSwitchMessage;
	
	private @Value("${timertask.switch.video}")
	String timerTaskSwitchVideo;

	private @Value("${timertask.switch.face}")
	String timerTaskSwitchFace;
	
	private @Value("${timertask.switch.live}")
	String timerTaskSwitchLive;
	
	private @Value("${timertask.switch.zsurl}")
	String timerTaskSwitchZsurl;
	
	private @Value("${timertask.switch.crm}")
	String timerTaskSwitchCrm;
	
	
	/*==================== 短信相关配置 ====================*/

	private @Value("${dx.baseUrl}")
	String dxBaseUrl;
	
	private @Value("${dx.userId}")
	String dxUserId;
	
	private @Value("${dx.password}")
	String dxPassword;
	
	private @Value("${wx.dx.baseUrl}")
	String wxDxBaseUrl;
	
	
	//项目根路径
	private @Value("${hostUrl}")
	String hostUrl;
	
	private @Value("${timertask.switch.service}") 
	String companyServiceMsg;
	
	//excle文件存放路径
	private @Value("${server.excle.tempPath}")
	String exclePath;
	
	//短信口令模板
	private @Value("${ali_sms.duanXinCode}")
	String duanXinCode;
	
	public String getDxBaseUrl() {
		return dxBaseUrl;
	}

	public void setDxBaseUrl(String dxBaseUrl) {
		this.dxBaseUrl = dxBaseUrl;
	}

	public String getDxUserId() {
		return dxUserId;
	}

	public void setDxUserId(String dxUserId) {
		this.dxUserId = dxUserId;
	}

	public String getDxPassword() {
		return dxPassword;
	}

	public void setDxPassword(String dxPassword) {
		this.dxPassword = dxPassword;
	}
	
	public String getWxDxBaseUrl() {
		return wxDxBaseUrl;
	}

	public void setWxDxBaseUrl(String wxDxBaseUrl) {
		this.wxDxBaseUrl = wxDxBaseUrl;
	}
	
	
	public String getDuanXinCode() {
		return duanXinCode;
	}

	public void setDuanXinCode(String duanXinCode) {
		this.duanXinCode = duanXinCode;
	}


	public String getHostUrl() {
		return hostUrl;
	}

	public void setHostUrl(String hostUrl) {
		this.hostUrl = hostUrl;
	}

	public String getTimerTaskSwitchEmail() {
		return timerTaskSwitchEmail;
	}

	public void setTimerTaskSwitchEmail(String timerTaskSwitchEmail) {
		this.timerTaskSwitchEmail = timerTaskSwitchEmail;
	}

	public String getTimerTaskSwitchMessage() {
		return timerTaskSwitchMessage;
	}

	public void setTimerTaskSwitchMessage(String timerTaskSwitchMessage) {
		this.timerTaskSwitchMessage = timerTaskSwitchMessage;
	}

	public String getTimerTaskSwitchVideo() {
		return timerTaskSwitchVideo;
	}

	public void setTimerTaskSwitchVideo(String timerTaskSwitchVideo) {
		this.timerTaskSwitchVideo = timerTaskSwitchVideo;
	}

	public String getTimerTaskSwitchFace() {
		return timerTaskSwitchFace;
	}

	public void setTimerTaskSwitchFace(String timerTaskSwitchFace) {
		this.timerTaskSwitchFace = timerTaskSwitchFace;
	}

	public String getTimerTaskSwitchLive() {
		return timerTaskSwitchLive;
	}

	public void setTimerTaskSwitchLive(String timerTaskSwitchLive) {
		this.timerTaskSwitchLive = timerTaskSwitchLive;
	}

	public String getCompanyServiceMsg() {
		return companyServiceMsg;
	}

	public void setCompanyServiceMsg(String companyServiceMsg) {
		this.companyServiceMsg = companyServiceMsg;
	}

	public String getTimerTaskSwitchCrm() {
		return timerTaskSwitchCrm;
	}

	public void setTimerTaskSwitchCrm(String timerTaskSwitchCrm) {
		this.timerTaskSwitchCrm = timerTaskSwitchCrm;
	}

	public String getExclePath() {
		return exclePath;
	}

	public void setExclePath(String exclePath) {
		this.exclePath = exclePath;
	}

	public String getTimerTaskSwitchZsurl() {
		return timerTaskSwitchZsurl;
	}

	public void setTimerTaskSwitchZsurl(String timerTaskSwitchZsurl) {
		this.timerTaskSwitchZsurl = timerTaskSwitchZsurl;
	}

}
