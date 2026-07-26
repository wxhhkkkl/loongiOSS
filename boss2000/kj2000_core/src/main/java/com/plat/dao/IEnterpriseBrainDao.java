package com.plat.dao;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.EnterpriseBrainRequest;

public interface IEnterpriseBrainDao {

	int insertEnterpriseBrainRequest(List<EnterpriseBrainRequest> ebList);

	List<Map<String, Object>> getEnterpriseBrainConfig(Map<String, String> map);

	Integer getEnterpriseBrainConfigCnt(Map<String, String> map);

	EnterpriseBrainRequest getEbByParam(Map<String, String> map);

	Map<String, Object> getInspectCntWithPopulationDate(
			Map<String, Object> map);

	List<Map<String, Object>> getScoreWithPopulationDate(Map<String, Object> map);

	List<Map<String, Object>> getScoreWithAgeDate(Map<String, Object> map);

	List<Map<String, Object>> getInspectCntWithMetricDate(
			Map<String, Object> map);

	List<Map<String, Object>> getTargetDate(Map<String, Object> map);

	List<Map<String, Object>> getFocusPopulationDate(Map<String, Object> map);

	Map<String, Object> getInspectGuide(Map<String, Object> map);

	int delEnterpriseBrainConfig(String ebq_ids);

}
