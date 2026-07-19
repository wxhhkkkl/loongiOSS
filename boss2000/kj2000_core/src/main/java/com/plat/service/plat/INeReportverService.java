package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface INeReportverService {
	
	public List<Map<String, Object>> getNeReportList(Map<String,Object>map);
	
	public List<Map<String,Object>> getNeReportByReportId(Integer reportId);
	
	
}
