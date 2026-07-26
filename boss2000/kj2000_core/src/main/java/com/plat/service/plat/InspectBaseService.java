package com.plat.service.plat;

import java.util.Map;

import com.plat.model.plat.PlatInspectBase;

public interface InspectBaseService {
	
	PlatInspectBase findInspectBaseById(String id);
	
	Map<String,Object> findReportByCodeFull(String reportId);

	Integer find_Pay_statusByReport_code(String report_code);
}
