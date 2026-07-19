package com.plat.dao.plat;

import java.util.List;
import java.util.Map;


public interface InspectDdsScoreDao {

	public List<Map<String,Object>> getInspectTarget(Map<String, String> map);

	public List<Map<String, Object>> getInspectScore(Map<String, String> map);

	public Map<String, Object> getInspectScoreById(String report_code);
}
