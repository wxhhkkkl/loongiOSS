package com.plat.util.log;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Service;

import com.plat.action.BaseAction;
import com.plat.common.filter.PrintWriterWrap;
import com.plat.common.filter.ResponseWrap;
import com.plat.util.Common;
import com.plat.util.annotation.Log;

import net.sf.json.JSONObject;

/**
 * 日志记录切面，可以在action里定义需要记录的各种日志
 * @author juqifei
 * @date 2013-04-07 11:46:13
 *
 */
@Aspect
@Service
public class LogAspect {

//	@Resource
//	private ICacheService cacheService;
	
//	@Resource
//	private LogService logService;

	
	
//	ThreadLocal<Long> timeLocal = new ThreadLocal<Long>();
//
//	@Before("within(com.plat.action.biz..*) && @annotation(log)")
//	public void beforeAddLog(JoinPoint jp, Log log) throws Exception {
//		timeLocal.set(System.currentTimeMillis());
//	}
//	
	/**
	 * 强制mybatis使用log4j输出日志
	 * @param jp
	 * @throws Exception
	 */
//	@Before("within(com.plat.dao.impl..*) ")
//	public void changeLog(JoinPoint jp) throws Exception {
//		org.apache.ibatis.logging.LogFactory.useLog4JLogging();
//	}
	
	@Around("execution (public * com.plat.action..*.*(..)) && @annotation(log)")
	public void aroundActionLog(ProceedingJoinPoint jp, Log log) throws Throwable {
		Map<String, Object> logMap = new HashMap<String, Object>();
		logMap.put("actionname", log.described());
		if (log.type() == 1)
			addOperationLog(jp, logMap);
	}
	
	
	/**
	 * 添加系统操作日志
	 * 
	 * @param jp
	 * @param mapLog
	 * @throws IOException
	 * @throws Throwable
	 */
	private void addOperationLog(ProceedingJoinPoint jp, Map<String, Object> mapLog)
			throws IOException, Throwable {
		mapLog.put("stamp", new Date());
		mapLog.put("action", jp.getTarget().getClass().getName());
		mapLog.put("method", jp.getSignature().getName());
		// 参数信息
		addParamInfo(jp, mapLog);
        
		long preTimeMillis = System.currentTimeMillis();
		try {
			jp.proceed();

			// 操作人
			if (jp.getTarget() instanceof BaseAction) {
				BaseAction baseAction = (BaseAction) jp.getTarget();
				if (baseAction.getSession() != null) {
					mapLog.put("operator", baseAction.getSession().get(Common.USER_NAME));
				}
			}

			// 结果
			if (jp.getTarget() instanceof BaseAction) {
				BaseAction baseAction = (BaseAction) jp.getTarget();
				if (baseAction.getHttpServletResponse() != null) {
					mapLog.put("result", ((PrintWriterWrap) ((ResponseWrap) baseAction
							.getHttpServletResponse()).getWriter()).getContent());
				}
			}
			mapLog.put("timelength", System.currentTimeMillis() - preTimeMillis);
			mapLog.put("isexception", "0");
		} catch (Throwable e) {
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(new BufferedWriter(sw));
			try {
				e.printStackTrace();
				e.printStackTrace(pw);
				// 异常
				mapLog.put("exception", sw.getBuffer().toString());
				mapLog.put("isexception", "1");
				mapLog.put("timelength", System.currentTimeMillis() - preTimeMillis);
			} finally {
				pw.close();
				sw.close();
			}
			throw e;
		} finally {
//			logService.saveSystemLog(mapLog);
		}
	}
	
	
	/**
	 * 添加参数信息
	 * 
	 * @param jp
	 * @param mapLog
	 */
	private void addParamInfo(ProceedingJoinPoint jp, Map<String, Object> mapLog) {
		if (jp.getTarget() instanceof BaseAction) {
			BaseAction baseAction = (BaseAction) jp.getTarget();
			// 增加request参数信息
			if (baseAction.getHttpServletRequest() != null) {
				Enumeration<String> parameterNames = baseAction.getHttpServletRequest()
						.getParameterNames();
				JSONObject jsonObject = new JSONObject();
				while (parameterNames.hasMoreElements()) {
					String nextElement = parameterNames.nextElement();
					jsonObject.put(nextElement,
							baseAction.getHttpServletRequest().getParameter(nextElement));
				}
				mapLog.put("params", jsonObject.toString());
			}
		}
	}
	
	
   

	
    
//	//Spring在初始化的时候会调用该方法，启动Log线程
//	@PostConstruct
//	public void saveLog() throws Exception {
//	//	System.out.println("111111111111");
//		logThread = new LogThread();
//		logThread.start();
//	}
//
//	public class LogThread extends Thread {
//
//		public synchronized void notifyLogThread() {
//			notify();
//		}
//
//		@Override
//		public void run() {
//			this.execute();
//		}
//
//		@SuppressWarnings("unchecked")
//		private synchronized void execute() {
//			while (true) {
//				List<String> keys = null;
//				try {
//					keys = cacheService.getKeys("logCache");
//				} catch (Exception e1) {
//					e1.printStackTrace();
//				}
//				for (String key : keys) {
//					try {
//						Map<String,Object> map = (Map<String,Object>)cacheService.get("logCache", key);
//						//存数据
//						logService.saveInterfaceLog(map);
//						cacheService.remove("logCache", key);
//					} catch (Exception e) {
//						e.printStackTrace();
//					}
//				}
//				try {
//					wait();
//				} catch (InterruptedException e) {
//					e.printStackTrace();
//				}
//			}
//		}
//
//	}
}
