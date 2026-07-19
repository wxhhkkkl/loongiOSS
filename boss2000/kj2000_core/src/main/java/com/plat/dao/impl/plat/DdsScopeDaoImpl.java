package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IDdsScopeDao;

@Repository
public class DdsScopeDaoImpl extends  SqlSessionDaoSupport implements IDdsScopeDao {

	@Override
	public List<Map<String, Object>> getDdsScope(Map<String, String> map) {
		 return this.getSqlSession().selectList("ddsScope.getDdsScope",map);
	}


	@Override
	public List<Map<String, Object>> getDdsScopeDayTrend(Map<String, String> map) {
		return this.getSqlSession().selectList("ddsScope.getDdsScopeDayTrend",map);
	}

	@Override
	public List<Map<String, Object>> getDdsScopeMonthTrend(
			Map<String, String> map) {
		return this.getSqlSession().selectList("ddsScope.getDdsScopeMonthTrend",map);
	}


	@Override
	public List<Map<String, Object>> getBasicDdsScore(Map<String, String> map) {
		return this.getSqlSession().selectList("ddsScope.getBasicDdsScore",map);
	}


	@Override
	public int insertTargetReportTaskConfig(Map<String, String> map) {
		return this.getSqlSession().insert("ddsScope.insertTargetReportTaskConfig",map);
	}


	@Override
	public List<Map<String, Object>> getTargetReportTaskConfig(
			Map<String, String> map) {
		return this.getSqlSession().selectList("ddsScope.getTargetReportTaskConfig",map);
	}


	@Override
	public int updateTargetReportTaskConfig(Map<String, String> map) {
		return this.getSqlSession().update("ddsScope.updateTargetReportTaskConfig",map);
	}


	@Override
	public Integer getTargetReportTaskConfigCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("ddsScope.getTargetReportTaskConfigCnt", map);
	}

}
