package com.plat.service.plat;

import java.util.Map;

/**
 * 通用功能Service
 */
public interface CommonService {
	/**
	 * 查询给定表中给定列包含给定值得条数
	 * 
	 * @param map
	 * @return
	 */
	public Integer findRowCountByParam(Map<String, String> map);
}
