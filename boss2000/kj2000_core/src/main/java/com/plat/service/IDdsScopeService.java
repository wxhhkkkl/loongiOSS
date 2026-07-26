package com.plat.service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IDdsScopeService {

	public List<Map<String, Object>> getDdsScope(Map<String, String> map);

	public List<Map<String, Object>> getDdsScopeDayTrend(Map<String, String> map);
	
	public List<Map<String, Object>> getDdsScopeMonthTrend(Map<String, String> map);

	public List<Map<String, Object>> getBasicDdsScore(Map<String, String> map);

	public int insertTargetReportTaskConfig(Map<String, String> map);

	public List<Map<String, Object>> getTargetReportTaskConfig(Map<String, String> configMap);

	public int updateTargetReportTaskConfig(Map<String, String> configMap);

	public Integer getTargetReportTaskConfigCnt(Map<String, String> map);
	
	
}
