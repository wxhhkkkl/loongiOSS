package com.plat.dao.impl.plat;

import java.util.List;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatNeModelDao;
import com.plat.model.plat.PlatNeModel;

@Repository
public class PlatNeModelDaoImpl extends SqlSessionDaoSupport implements PlatNeModelDao {

	@Override
	public PlatNeModel findById(String neModelId) {
		return getSqlSession().selectOne("platDic.findNeModelById",neModelId);
	}
	
	@Override
	public PlatNeModel findById(PlatNeModel platNeModel) {
		return getSqlSession().selectOne("platDic.findNeModelById",platNeModel);
	}

	@Override
	public List<PlatNeModel> find(PlatNeModel platNeModel) {
		return  getSqlSession().selectList("platDic.findNeModel",platNeModel); 
	}





}
