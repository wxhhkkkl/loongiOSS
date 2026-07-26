/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:PasswdYearCardJob.java 
 * 包名:com.plat.action.quantz 
 * 创建日期:2018年12月10日上午10:48:00 
 * Copyright (c) 2018, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.action.quantz;

import java.util.Date;

import javax.annotation.Resource;

import org.apache.log4j.Logger;

import com.plat.service.ICommandPayService;
import com.plat.service.IStatMgrService;
import com.plat.util.DateUtil;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：PasswdYearCardJob    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2018年12月10日 上午10:48:00           
 * @version </pre>    
 */
public class PasswdYearCardJob {
	
	Logger logger = Logger.getLogger(PasswdYearCardJob.class);
	
	/**
	 * 定时任务清理过期口令年卡进行作废
	 */
	
	@Resource
	private ICommandPayService commandPayService; 
	@Resource
	private IStatMgrService statService; 
	
	public synchronized void passwdYearCardTimeoutInvalid(Date date){
		try {	
			Integer msg = commandPayService.passwdTimeoutInvalid();
			Integer ymsg = statService.yearCardTimeoutInvalid();
			if (msg >= 0) {
				logger.info(date+"本次口令过期作废更新："+msg+"条数据");
			}
			if(ymsg >= 0){
				logger.info(date+"本次年卡过期作废更新："+ymsg+"条数据");
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
	}
	
	public void passwdYearCardTimeoutInvalid(){
		Date now = new Date();
		long ni = now.getTime();
		ni=(ni-(2* 1000 * 60 * 60 * 24));
		logger.info(DateUtil.format(new Date(ni)));
		Date findDate = new Date(ni);
		passwdYearCardTimeoutInvalid(findDate);	
	}

}
