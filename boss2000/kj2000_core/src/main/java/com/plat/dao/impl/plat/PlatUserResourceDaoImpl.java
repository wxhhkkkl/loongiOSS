package com.plat.dao.impl.plat;

import java.util.List;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatUserResourceDao;
import com.plat.model.plat.PlatUserResource;
@Repository
public class PlatUserResourceDaoImpl extends SqlSessionDaoSupport implements PlatUserResourceDao {

	@Override
	public List<PlatUserResource> findResourceByUserId(String user_id) {
		return this.getSqlSession().selectList("platUserResource.findResourceByUserId", user_id);
	}

	@Override
	public int addUserResourcesBatch(List<PlatUserResource> platlist) {
		return this.getSqlSession().insert("platUserResource.addUserResourcesBatch", platlist);
	}

	@Override
	public int delUserResourceByUserId(String userId) {
		return this.getSqlSession().delete("platUserResource.delUserResourceByUserId", userId);
		
	}

	@Override
	public int delUserResourceByResourceId(String resourceId) {
		return this.getSqlSession().delete("platUserResource.delUserResourceByResourceId", resourceId);
	}

	@Override
	public void delSalesmanCustomerByUserId(String user_id) {
		// TODO Auto-generated method stub
		this.getSqlSession().delete("platUserResource.delSalesmanCustomerByUserId", user_id);
	}

	

}
