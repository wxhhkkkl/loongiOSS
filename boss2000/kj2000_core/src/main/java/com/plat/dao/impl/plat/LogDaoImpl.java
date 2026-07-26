package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.LogDao;
import com.plat.model.plat.SystemLog;
import com.plat.util.DataSourceType;

@Repository
public class LogDaoImpl extends SqlSessionDaoSupport implements LogDao {

	/**
	 * 默认返回的是插入条数 这里返回的自增主键的值
	 */
	@Override
	public Long saveInterfaceLog(Map<String, Object> log) {

		getSqlSession().insert("logs.insertInterfaceLog", log);
		Long id = Long.valueOf(log.get("primaryId").toString());
		return id;

	}

	@Override
	public Integer saveInterfaceLogLink(Map<String, Object> logLink) {

		return getSqlSession().insert("logs.insertInterfaceLogLink", logLink);
	}

	@Override
	public Integer saveSystemLog(Map<String, Object> log) {
		return getSqlSession().insert("logs.insertSystemLog", log);
	}

	/**
	 * 查询所有系统日志总数
	 * 
	 * @param systemLog
	 * @return
	 */
	@Override
	@DataSourceType(type="slavead")
	public Integer findPageSystemLogCount(SystemLog systemLog) {
		return this.getSqlSession().selectOne("logs.findPageSystemLogCount", systemLog);
	}

	/**
	 * 查询所有系统日志
	 * 
	 * @param systemLog
	 * @param row
	 * @return
	 */
	@Override
	@DataSourceType(type="slavead")
	public List<SystemLog> findPageSystemLog(SystemLog systemLog, int[] row) {
		if (null == row) {
			return this.getSqlSession().selectList("logs.findPageSystemLog", systemLog);
		} else {
			return this.getSqlSession().selectList("logs.findPageSystemLog", systemLog,
					new RowBounds(row[0], row[1]));
		}
	}

}
