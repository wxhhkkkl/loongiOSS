package com.plat.dao.impl.plat;

import java.util.List;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatOrgDao;
import com.plat.model.plat.PlatOrg;
import com.plat.util.DataSourceType;
@Repository
public class PlatOrgDaoImpl extends SqlSessionDaoSupport implements PlatOrgDao {

	@Override
	@DataSourceType(type="slavead")
	public List<PlatOrg> findAll() {
		List<PlatOrg> orgs = getSqlSession().selectList("platOrg.queryPlatOrg");
		return orgs;
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatOrg> getPlatOrgChildrenByPid(PlatOrg po,int[] row) {
		List<PlatOrg> orgs = null;
		if(null == row){
			orgs = getSqlSession().selectList("platOrg.getChildrenFlatOrgs",po);
		}else{
			orgs = getSqlSession().selectList("platOrg.getChildrenFlatOrgs",po,new RowBounds(row[0], row[1]));
		}
		return orgs;
	}
	
	@DataSourceType(type="slavead")
	public List<PlatOrg> getAllChildrenById(PlatOrg po ,int [] row){
		List<PlatOrg> orgs = getSqlSession().selectList("platOrg.getAllChildrenById",po);
		return orgs;
	}
	
	@DataSourceType(type="slavead")
	public PlatOrg getPlatOrgById(PlatOrg po) {
		return (PlatOrg)getSqlSession().selectOne("platOrg.getFlatOrgById",po);
	}

	@Override
	@DataSourceType(type="slavead")
	public Integer findTotalCount(PlatOrg platOrg) {
	
		return getSqlSession().selectOne("platOrg.findPlatOrgCount",platOrg);
	}

	@Override
	/**
	 * 
	 */
	@DataSourceType(type="slavead")
	public List<PlatOrg> getPlatOrgByTreeId(PlatOrg po, int[] row) {
		List<PlatOrg> orgs = getSqlSession().selectList("platOrg.queryPlatOrg",po);
		return orgs;
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatOrg> queryAllPlatOrg(PlatOrg po) {
		List<PlatOrg> orgs = getSqlSession().selectList("platOrg.queryAllPlatOrg",po);
		return orgs;
	}

	@Override
	public int updatePlatOrg(PlatOrg po) {
		return getSqlSession().update("platOrg.updatePlatOrg", po);
	}

	@Override
	public int addPlatOrg(PlatOrg platOrg) {
		return getSqlSession().insert("platOrg.insertPlatOrg", platOrg);
	}
	@Override
	public int addNewPlatOrg(PlatOrg platOrg) {
		return getSqlSession().insert("platOrg.insertNewPlatOrg", platOrg);
	}

	@Override
	public int deletePlatOrg(PlatOrg platOrg) {
		return getSqlSession().insert("platOrg.deletePlatOrgById", platOrg);
	}

}
