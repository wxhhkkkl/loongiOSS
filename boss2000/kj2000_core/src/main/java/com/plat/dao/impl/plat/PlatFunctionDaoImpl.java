package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatFunctionDao;
import com.plat.model.plat.PlatFunction;
import com.plat.util.DataSourceType;
@Repository
public class PlatFunctionDaoImpl extends SqlSessionDaoSupport implements
		PlatFunctionDao {

	@Override
	@DataSourceType(type="slavead")
	public List<PlatFunction> findPlatFunction(PlatFunction pr, int[] row) {
		if (null == row) {
			return getSqlSession().selectList("platFunction.findPlatFunction", pr);
		}else{
			return getSqlSession().selectList("platFunction.findPlatFunction", pr,
					new RowBounds(row[0], row[1]));
		}
		

	}

	@Override
	@DataSourceType(type="slavead")
	public Integer findTotalCount(PlatFunction pr) {

		return getSqlSession().selectOne("platFunction.findPlatFunctionCount", pr);

	}

	@Override
	public int savePlatFunction(PlatFunction pr) {

		return getSqlSession().insert("platFunction.savePlatFunction", pr);

	}

	@Override
	public int deletePlatFunctionByIds(List<String> ids) {

		return this.getSqlSession().delete("platFunction.deletePlatFunctionById", ids);

	}

	@Override
	public int updatePlatFunction(PlatFunction pr) {

		return this.getSqlSession().update("platFunction.updatePlatFunction", pr);

	}

	@Override
	@DataSourceType(type="slavead")
	public List<Map<String,Object>> findPlatFunctionByRoleId(Map<String,String> params) {
		
		return this.getSqlSession().selectList("platFunction.findPlatFunctionByRoleId" , params);
	}

}
