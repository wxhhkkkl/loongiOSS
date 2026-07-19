package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.IDdsScopeDao;
import com.plat.service.IDdsScopeService;

@Service
public class DdsScopeServiceImpl  implements IDdsScopeService{
	
	@Resource
	private IDdsScopeDao ddsScopeDao;
	
	@Override
	public List<Map<String, Object>> getDdsScope(Map<String, String> map) {
		return ddsScopeDao.getDdsScope(map);
	}


	@Override
	public List<Map<String, Object>> getDdsScopeDayTrend(Map<String, String> map) {
		return ddsScopeDao.getDdsScopeDayTrend(map);
	}

	@Override
	public List<Map<String, Object>> getDdsScopeMonthTrend(
			Map<String, String> map) {
		return ddsScopeDao.getDdsScopeMonthTrend(map);
	}


	@Override
	public List<Map<String, Object>> getBasicDdsScore(Map<String, String> map) {
		return ddsScopeDao.getBasicDdsScore(map);
	}


	@Override
	public int insertTargetReportTaskConfig(Map<String, String> map) {
		return ddsScopeDao.insertTargetReportTaskConfig(map);
	}


	@Override
	public List<Map<String, Object>> getTargetReportTaskConfig(
			Map<String, String> configMap) {
		return ddsScopeDao.getTargetReportTaskConfig(configMap);
	}


	@Override
	public int updateTargetReportTaskConfig(Map<String, String> configMap) {
		return ddsScopeDao.updateTargetReportTaskConfig(configMap);
	}


	@Override
	public Integer getTargetReportTaskConfigCnt(Map<String, String> map) {
		return ddsScopeDao.getTargetReportTaskConfigCnt(map);
	}

}
