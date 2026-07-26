package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.IEnterpriseBrainDao;
import com.plat.model.plat.EnterpriseBrainRequest;
import com.plat.service.IEnterpriseBrainService;

@Service
public class EnterpriseBrainServiceImpl  implements IEnterpriseBrainService{
	
	@Resource
	private IEnterpriseBrainDao enterpriseBrainDao;
	

	@Override
	public int insertEnterpriseBrainRequest(List<EnterpriseBrainRequest> ebList) {
		return enterpriseBrainDao.insertEnterpriseBrainRequest(ebList);
	}


	@Override
	public List<Map<String, Object>> getEnterpriseBrainConfig(
			Map<String, String> map) {
		return enterpriseBrainDao.getEnterpriseBrainConfig(map);
	}


	@Override
	public Integer getEnterpriseBrainConfigCnt(Map<String, String> map) {
		return enterpriseBrainDao.getEnterpriseBrainConfigCnt(map);
	}
	
	@Override
	public EnterpriseBrainRequest getEbByParam(Map<String, String> map){
		return enterpriseBrainDao.getEbByParam(map);
	}


	@Override
	public Map<String, Object> getInspectCntWithPopulationDate(
			Map<String, Object> map) {
		return enterpriseBrainDao.getInspectCntWithPopulationDate(map);
	}


	@Override
	public List<Map<String, Object>> getScoreWithPopulationDate(
			Map<String, Object> map) {
		return enterpriseBrainDao.getScoreWithPopulationDate(map);
	}


	@Override
	public List<Map<String, Object>> getScoreWithAgeDate(
			Map<String, Object> map) {
		return enterpriseBrainDao.getScoreWithAgeDate(map);
	}
	@Override
	public List<Map<String, Object>> getFocusPopulationDate(
			Map<String, Object> map) {
		return enterpriseBrainDao.getFocusPopulationDate(map);
	}
	

	@Override
	public List<Map<String, Object>> getInspectCntWithMetricDate(
			Map<String, Object> map) {
		return enterpriseBrainDao.getInspectCntWithMetricDate(map);
	}


	@Override
	public List<Map<String, Object>> getTargetDate(Map<String, Object> map) {
		return enterpriseBrainDao.getTargetDate(map);
	}


	@Override
	public Map<String, Object> getInspectGuide(Map<String, Object> map) {
		return enterpriseBrainDao.getInspectGuide(map);
	}


	@Override
	public int delEnterpriseBrainConfig(String ebq_ids) {
		return enterpriseBrainDao.delEnterpriseBrainConfig(ebq_ids);
	}
	

}
