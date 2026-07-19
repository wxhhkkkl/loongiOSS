package com.plat.service.plat;

import java.util.List;
import java.util.Map;


public interface InspectDdsScoreService {

	public List<Map<String, Object>> getInspectTarget(Map<String, String> selectMap);

	public List<Map<String, Object>> getInspectScore(Map<String, String> map);

	public Map<String, Object> getInspectScoreById(String report_code);
	
	
}
