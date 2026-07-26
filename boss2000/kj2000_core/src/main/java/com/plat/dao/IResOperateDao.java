package com.plat.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IResOperateDao {

	public Integer findResCnt(Map<String, String> map);
 
	public List<Map<String, Object>> findRes(Map<String, String> map);
 
	public Integer findResBySearchCnt(Map<String, String> map);
 
	public List<Map<String, Object>> findResBySearch(Map<String, String> map);
	
	public List<Map<String, Object>> exportExcel(Map<String, String> map);
	 
	public Map<String,Object> addRes(Map<String, String> carmap);
 
	public Map<String,Object> updateRes(Map<String, String> carmap);
 
	public int deleteRes(Map<String, String> carmap);
 
}
