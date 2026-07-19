package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatRoleFunctionDao;
import com.plat.model.plat.PlatRoleFunction;
import com.plat.util.DataSourceType;
@Repository
public class PlatRoleFunctionDaoImpl extends SqlSessionDaoSupport implements PlatRoleFunctionDao {

	@Override
	@DataSourceType(type="slavead")
	public List<PlatRoleFunction> findPlatResourceFunction(PlatRoleFunction prf) {
		return this.getSqlSession().selectList("platRoleFunction.queryRoleFunction",prf);
	}

	@Override
	public int addResourceFunction(Map<String, List<PlatRoleFunction>> map) {
		return this.getSqlSession().insert("platRoleFunction.insertRoleFunction", map);
	}

	@Override
	public int releaseResourceFunction(Map<String, String> params) {

		return this.getSqlSession().delete(
				"platRoleFunction.releaseRoleFunction", params);
	}

	@Override
	@DataSourceType(type="slavead")
	public List<Map<String, Object>> findUserFunctionPermission(
			Map<String, String> params) {
		
		return this.getSqlSession().selectList("platRoleFunction.queryFunctionPermission", params);
	}

	@Override
	@DataSourceType(type="slavead")
	public List<Map<String, Object>> findUserRole(Map<String, String> params) {
		
		return this.getSqlSession().selectList("platRoleFunction.queryUserRole", params);
	}

	@Override
	public List<Map<String, Object>> findUserFunction(Map<String, String> params) {
		
		return this.getSqlSession().selectList("platRoleFunction.queryFunction", params);
	}

}
