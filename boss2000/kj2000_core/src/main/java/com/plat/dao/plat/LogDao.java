package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.SystemLog;

public interface LogDao {

	Long saveInterfaceLog(Map<String, Object> log);

	Integer saveInterfaceLogLink(Map<String, Object> logLink);

	Integer saveSystemLog(Map<String, Object> log);

	/**
	 * 查询所有系统日志总数
	 * 
	 * @param systemLog
	 * @return
	 */
	Integer findPageSystemLogCount(SystemLog systemLog);

	/**
	 * 查询所有系统日志
	 * 
	 * @param systemLog
	 * @param row
	 * @return
	 */
	List<SystemLog> findPageSystemLog(SystemLog systemLog, int[] row);


}
