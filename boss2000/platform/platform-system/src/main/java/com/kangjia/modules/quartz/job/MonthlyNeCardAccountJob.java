package com.kangjia.modules.quartz.job;

import java.util.Date;

import org.apache.poi.ss.formula.functions.T;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;

import com.kangjia.common.api.vo.Result;
import com.kangjia.common.util.DateUtils;
import com.kangjia.modules.service.finance.account.neCard.service.INeCardAccountAckService;

import lombok.extern.slf4j.Slf4j;

/**
 * 定时执行4G卡结算单
 */

@Slf4j
public class MonthlyNeCardAccountJob implements Job {

	@Autowired
	private INeCardAccountAckService neCardAccountAckService;
	
	
	@Override
	public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
		Date date=new Date();
		long startTime = date.getTime();
		log.info("处理月度4G卡结算单任务 CallbackSmsJob 开始， 时间:" + DateUtils.date2Str(date, DateUtils.datetimeFormat));
		Result<T> result = neCardAccountAckService.addNeCardAccountAck(2,date);
		long endTime = new Date().getTime();
		log.info("处理月度4G卡结算单任务 CallbackSmsJob 结束，结果："+result.getMessage()+"。 耗时:" +(endTime-startTime)+"ms");
	}


	

	

}
