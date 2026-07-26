package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.ILoginRecordDao;

/**
 * 登录记录
 * @author Administrator
 *
 */
@Repository
public class LoginRecordDaoImpl extends SqlSessionDaoSupport implements ILoginRecordDao {

	private Logger logger = LoggerFactory.getLogger(LoginRecordDaoImpl.class);
	
	
	/* (non-Javadoc)
	 * @see com.plat.dao.plat.ILoginRecord#findLoginRecord(java.lang.String)
	 */
	@Override
	public Map<String, Object> findLoginRecord(String userid) {
		return this.getSqlSession().selectOne("loginRecord.findLoginRecord", userid);
	}

	/* (non-Javadoc)
	 * @see com.plat.dao.plat.ILoginRecordDao#insertLoginRecord(java.util.Map)
	 */
	@Override
	public int insertLoginRecord(Map<String, String> recordmap) {
		int rows = 0;
		try {
				rows = this.getSqlSession().insert("loginRecord.insertLoginRecord", recordmap);
		} catch (Exception e) {
				logger.error("LoginRecordDaoImpl  insertLoginRecord is exception,recordmap=" + recordmap, e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> findAllReacord(String userid) {
		return this.getSqlSession().selectList("loginRecord.findAllReacord", userid);
	}

	@Override
	public Map<String, Object> findLoginRecordByUserIdAndCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("loginRecord.findLoginRecordByUserIdAndCnt", map);
	}

	@Override
	public int updateLoginRecord(Map<String, String> map) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("loginRecord.updateLoginRecord", map);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========LoginRecordDaoImpl updateLoginRecord  is exception," + map, e);
		}
		return rows;
	}

}
