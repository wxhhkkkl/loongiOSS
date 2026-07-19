package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.InspectDdsScoreDao;
@Repository
public class InspectDdsScoreDaoImpl extends SqlSessionDaoSupport  implements InspectDdsScoreDao {

	@Override
	public List<Map<String, Object>> getInspectTarget(Map<String, String> map) {
		return this.getSqlSession().selectList("inspect.getInspectTarget",map);
	}

	@Override
	public List<Map<String, Object>> getInspectScore(Map<String, String> map) {
		return this.getSqlSession().selectList("inspect.getInspectScore",map);
	}

	@Override
	public Map<String, Object> getInspectScoreById(String report_code) {
		return this.getSqlSession().selectOne("inspect.getInspectScoreById",report_code);
	}

}
