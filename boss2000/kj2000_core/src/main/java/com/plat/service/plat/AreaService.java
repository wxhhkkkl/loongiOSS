package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatArea;

public interface AreaService {


	public List<Map<String, Object>> loadAreaTreeRoot(String u_company_id);


	public List<PlatArea> findAllAreas();
	
	public PlatArea findAreaById(String area_id);


	List<Map<String, Object>> loadAreasTreeWithCheck(String u_company_id,
			String company_id);


	String updateCompanyArea(List<Map<String, String>> companyAreaList,
			String company_id);


	List<Map<String, Object>> loadAreasTreeWithoutRegionWithCheck(
			String u_company_id, String company_id);


}
