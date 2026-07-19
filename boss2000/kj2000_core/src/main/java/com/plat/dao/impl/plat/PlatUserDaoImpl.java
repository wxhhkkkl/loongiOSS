package com.plat.dao.impl.plat;

import java.util.List;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatUserDao;
import com.plat.model.plat.PlatUser;
import com.plat.util.DataSourceType;

@Repository
public class PlatUserDaoImpl extends SqlSessionDaoSupport implements PlatUserDao {

	@Override
	@DataSourceType(type="slavead")
	public List<PlatUser> findPlatUsers(PlatUser pu,int [] row) {
	    
		if(null == row){
			return  getSqlSession().selectList("platUser.findPlatUser", pu);  
		}
		return  getSqlSession().selectList("platUser.findPlatUser", pu, new RowBounds(row[0],row[1]));  
	
	}

	
	@Override
	public int savePlatUser(PlatUser user) {
	    
		return  getSqlSession().insert("platUser.savePlatUser", user);
	
	}

	@Override
	@DataSourceType(type="slavead")
	public Integer findTotalCount(PlatUser pu) {
		
		return getSqlSession().selectOne("platUser.findPlatUserCount",pu);
	}

	@Override
	public int deletePlatUserByIds(List<String> ids) {
	
		return this.getSqlSession().delete("platUser.deletePlatUserById", ids);
	}

	@Override
	public int updatePlatUser(PlatUser pu) {
		
		return this.getSqlSession().update("platUser.updatePlatUser", pu);
	
	}


	@Override
	@DataSourceType(type="slavead")
	public PlatUser findByUserName(String userName) {
		
		return this.getSqlSession().selectOne("platUser.findByUserName", userName);
		
	}


	@Override
	@DataSourceType(type="slavead")
	public List<PlatUser> findPlatUsers(PlatUser pu) {
		return this.getSqlSession().selectList("platUser.findPlatUser" , pu);
	}


	@Override
	public PlatUser findPlatUserById(String userid) {
		return this.getSqlSession().selectOne("platUser.findPlatUserById", userid);
	}

}
