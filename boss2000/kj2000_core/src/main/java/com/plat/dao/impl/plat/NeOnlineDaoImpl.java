package com.plat.dao.impl.plat;

import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.INeOnlineDao;

@Repository
public class NeOnlineDaoImpl extends  SqlSessionDaoSupport implements INeOnlineDao {


	@Override
	public Map<String, Object> getNeOnLineStatus(Map<String, String> map) {
		return this.getSqlSession().selectOne("neOnline.getNeOnLineStatus",map);
	}


}
