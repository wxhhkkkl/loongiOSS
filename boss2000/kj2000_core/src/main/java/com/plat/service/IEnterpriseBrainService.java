package com.plat.service;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.EnterpriseBrainRequest;


public interface IEnterpriseBrainService {

	public int insertEnterpriseBrainRequest(List<EnterpriseBrainRequest> ebList);

	public List<Map<String, Object>> getEnterpriseBrainConfig(
			Map<String, String> map);

	public Integer getEnterpriseBrainConfigCnt(Map<String, String> map);

	EnterpriseBrainRequest getEbByParam(Map<String, String> map);

	
	public Map<String, Object> getInspectCntWithPopulationDate(
			Map<String, Object> searchMap);

	public List<Map<String, Object>> getScoreWithPopulationDate(
			Map<String, Object> searchMap);

	public List<Map<String, Object>> getScoreWithAgeDate(
			Map<String, Object> searchMap);

	public List<Map<String, Object>> getInspectCntWithMetricDate(
			Map<String, Object> searchMap);

	public List<Map<String, Object>> getTargetDate(Map<String, Object> searchMap);

	List<Map<String, Object>> getFocusPopulationDate(Map<String, Object> map);

	public Map<String, Object> getInspectGuide(Map<String, Object> map);

	public int delEnterpriseBrainConfig(String ebq_ids);
	
	
}
