package com.plat.service;

import java.util.List;
import java.util.Map;

/**
 * @author jack_huang
 *
 */
public interface IResOperateService {

	public Integer findResCnt(Map<String, String> map);

	public List<Map<String, Object>> findRes(Map<String, String> map);

	public Integer findResBySearchCnt(Map<String, String> map);

	public List<Map<String, Object>> findResBySearch(Map<String, String> map);
	
	public List<Map<String, Object>> exportExcel(Map<String, String> map);

	public Map<String, String> addRes(Map<String, String> map);
 
	public Map<String, String> updateRes(Map<String, String> map);
 
	public String deleteRes(Map<String, String> map);

}
