package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatRoleResourceDao;
import com.plat.model.plat.PlatRoleResource;
import com.plat.util.DataSourceType;
@Repository
public class PlatRoleResourceDaoImpl extends SqlSessionDaoSupport implements PlatRoleResourceDao {

	@Override
	public int addRoleResource(Map<String, List<PlatRoleResource>> platRoleResourceMap) {
		return this.getSqlSession().insert("platRoleResource.insertRoleResource", platRoleResourceMap);
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatRoleResource> findRoleResource(PlatRoleResource platRoleResource) {
		return this.getSqlSession().selectList("platRoleResource.queryRoleResource", platRoleResource);
	}

	@Override
	public void delRoleResource(List<String> ids) {
		this.getSqlSession().delete("platRoleResource.delRoleResource", ids);
	}

}
