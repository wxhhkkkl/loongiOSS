package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatRoleUserDao;
import com.plat.model.plat.PlatRoleUser;
@Repository
public class PlatRoleUserDaoImpl extends SqlSessionDaoSupport implements PlatRoleUserDao {

	@Override
//	@DataSourceType(type="slavead")
	public List<PlatRoleUser> findRoleUser(PlatRoleUser pru) {
		return this.getSqlSession().selectList("platRoleUser.queryRoleUser", pru);
	}

	@Override
	public int addRoleUser(Map<String, List<PlatRoleUser>> map) {
		return this.getSqlSession().insert("platRoleUser.insertRoleUser", map);
	}

	@Override
	public void delRoleUser(List<String> ids) {
		  this.getSqlSession().delete("platRoleUser.delRoleUser", ids);
	}

}
