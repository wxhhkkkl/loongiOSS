package com.plat.dao.impl.plat;

import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.CommonDao;
import com.plat.util.DataSourceType;

/**
 * 通用功能dao实现
 */
@Repository
public class CommonDaoImpl extends SqlSessionDaoSupport implements CommonDao {
	/**
	 * 查询给定表中给定列包含给定值得条数
	 * 
	 * @param map
	 * @return
	 */
	@DataSourceType(type="slavead")
	public Integer findRowCountByParam(Map<String, String> map) {
		return this.getSqlSession().selectOne("common.findRowCountByParam", map);
	}

}
