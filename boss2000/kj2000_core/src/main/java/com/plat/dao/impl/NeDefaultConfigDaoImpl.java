package com.plat.dao.impl;
import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.INeDefaultConfigDao;

/**
 * @author Administrator
 *
 */
@Repository
public class NeDefaultConfigDaoImpl extends SqlSessionDaoSupport implements INeDefaultConfigDao {
	private Logger logger = LoggerFactory.getLogger(NeDefaultConfigDaoImpl.class);
	@Override
	public List<Map<String, Object>> getNeDefaultConfig(Map<String, String> map) {
		return this.getSqlSession().selectList("neConfig.getNeDefaultConfig", map);
	}
}
