package com.plat.dao.impl.plat;

import java.util.List;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatRoleDao;
import com.plat.model.plat.PlatRole;
import com.plat.util.DataSourceType;
@Repository
public class PlatRoleDaoImpl extends SqlSessionDaoSupport implements
		PlatRoleDao {

	@Override
	@DataSourceType(type="slavead")
	public List<PlatRole> findPlatRoles(PlatRole pr, int[] row) {

		return getSqlSession().selectList("platRole.findPlatRole", pr,
				new RowBounds(row[0], row[1]));

	}

	@Override
	@DataSourceType(type="slavead")
	public Integer findTotalCount(PlatRole pr) {

		return getSqlSession().selectOne("platRole.findPlatRoleCount", pr);

	}

	@Override
	public int savePlatRole(PlatRole pr) {

		return getSqlSession().insert("platRole.savePlatRole", pr);

	}

	@Override
	public int deletePlatRoleByIds(List<String> ids) {

		return this.getSqlSession().delete("platRole.deletePlatRoleById", ids);

	}

	@Override
	public int updatePlatRole(PlatRole pr) {

		return this.getSqlSession().update("platRole.updatePlatRole", pr);

	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatRole> findPlatRoles(PlatRole pr) {
		return this.getSqlSession().selectList("platRole.findPlatRole", pr);
	}

	@Override
	@DataSourceType(type="slavead")
	public PlatRole findPlatRoleById(Long roleId) {
		return this.getSqlSession().selectOne("platRole.findPlatRoleById", roleId);
	}

}
