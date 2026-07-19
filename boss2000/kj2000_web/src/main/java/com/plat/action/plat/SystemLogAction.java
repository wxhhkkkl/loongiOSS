package com.plat.action.plat;

import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.plat.SystemLog;
import com.plat.service.plat.LogService;
import com.plat.util.Common;

/**
 * 系统日志action
 */
@Controller
@Scope("prototype")
public class SystemLogAction extends BaseAction implements ModelDriven<Object> {

	@Resource
	private LogService logService;

	Logger log = Logger.getLogger(getClass());

	private SystemLog systemLog;

	@Override
	public Object getModel() {
		if (null == systemLog) {
			systemLog = new SystemLog();
		}
		return systemLog;
	}

	/**
	 * 查询所有系统日志
	 */
	public void findPageSystemLog() {
		systemLog.setOperator(this.getSession().get(Common.USER_ID) + "");
		int counts = this.logService.findPageSystemLogCount(systemLog);
		List<SystemLog> systemLogList = this.logService.findPageSystemLog(systemLog, getRowArr());
		super.returnJsonData(systemLogList, counts);
	}
	
	
}
