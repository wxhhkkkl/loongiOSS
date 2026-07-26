package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IEnterpriseBrainDao;
import com.plat.model.plat.EnterpriseBrainRequest;

@Repository
public class EnterpriseBrainDaoImpl extends  SqlSessionDaoSupport implements IEnterpriseBrainDao {

	@Override
	public int insertEnterpriseBrainRequest(List<EnterpriseBrainRequest> ebList) {
		return this.getSqlSession().insert("enterpriseBrain.insertEnterpriseBrainRequest", ebList);
	}

	@Override
	public List<Map<String, Object>> getEnterpriseBrainConfig(
			Map<String, String> map) {
		return this.getSqlSession().selectList("enterpriseBrain.getEnterpriseBrainConfig",map);
	}

	@Override
	public Integer getEnterpriseBrainConfigCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("enterpriseBrain.getEnterpriseBrainConfigCnt", map);
	}

	@Override
	public EnterpriseBrainRequest getEbByParam(Map<String, String> map) {
		return this.getSqlSession().selectOne("enterpriseBrain.getEbByParam", map);
	}

	@Override
	public Map<String, Object> getInspectCntWithPopulationDate(
			Map<String, Object> map) {
		return this.getSqlSession().selectOne("enterpriseBrain.getInspectCntWithPopulationDate", map);
	}

	@Override
	public List<Map<String, Object>> getScoreWithPopulationDate(
			Map<String, Object> map) {
		return this.getSqlSession().selectList("enterpriseBrain.getScoreWithPopulationDate",map);
	}

	@Override
	public List<Map<String, Object>> getScoreWithAgeDate(Map<String, Object> map) {
		return this.getSqlSession().selectList("enterpriseBrain.getScoreWithAgeDate",map);
	}
	@Override
	public List<Map<String, Object>> getFocusPopulationDate(Map<String, Object> map) {
		return this.getSqlSession().selectList("enterpriseBrain.getFocusPopulationDate",map);
	}
	
	@Override
	public List<Map<String, Object>> getInspectCntWithMetricDate(
			Map<String, Object> map) {
		return this.getSqlSession().selectList("enterpriseBrain.getInspectCntWithMetricDate",map);
	}

	@Override
	public List<Map<String, Object>> getTargetDate(Map<String, Object> map) {
		return this.getSqlSession().selectList("enterpriseBrain.getTargetDate",map);
	}

	@Override
	public Map<String, Object> getInspectGuide(Map<String, Object> map) {
		return this.getSqlSession().selectOne("enterpriseBrain.getInspectGuide", map);
	}

	@Override
	public int delEnterpriseBrainConfig(String ebq_ids) {
		return this.getSqlSession().delete("enterpriseBrain.delEnterpriseBrainConfig", ebq_ids);
	}

}
