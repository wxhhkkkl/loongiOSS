package com.plat.service.impl.plat;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.plat.InspectDdsScoreDao;
import com.plat.service.plat.InspectDdsScoreService;
@Service
public class InspectDdsScoreServiceImpl implements InspectDdsScoreService {
	@Resource
	private InspectDdsScoreDao dao;
	
	@Override
	public List<Map<String, Object>> getInspectTarget(Map<String, String> selectMap) {
		return dao.getInspectTarget(selectMap);
	}

	@Override
	public List<Map<String, Object>> getInspectScore(Map<String, String> map) {
		return dao.getInspectScore(map);
	}

	@Override
	public Map<String, Object> getInspectScoreById(String report_code) {
		return dao.getInspectScoreById(report_code);
	}

}
