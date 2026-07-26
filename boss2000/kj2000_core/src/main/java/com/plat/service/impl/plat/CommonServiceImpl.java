package com.plat.service.impl.plat;

import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Repository;

import com.plat.dao.plat.CommonDao;
import com.plat.service.plat.CommonService;

/**
 * 通用功能Service实现
 */
@Repository
public class CommonServiceImpl implements CommonService {
	@Resource
	private CommonDao CommonDao;

	/**
	 * 查询给定表中给定列包含给定值得条数
	 * 
	 * @param map
	 * @return
	 */
	public Integer findRowCountByParam(Map<String, String> map) {
		return CommonDao.findRowCountByParam(map);
	}

}
