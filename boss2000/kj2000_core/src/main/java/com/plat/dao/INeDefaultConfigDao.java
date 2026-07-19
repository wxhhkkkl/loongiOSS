package com.plat.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface INeDefaultConfigDao {
	/**
	 * 根据公司下的
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>> getNeDefaultConfig(Map<String,String> map);
	
}
