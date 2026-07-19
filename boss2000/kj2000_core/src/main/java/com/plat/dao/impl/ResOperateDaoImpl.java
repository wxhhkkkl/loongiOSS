package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IResOperateDao;
@Repository
public class ResOperateDaoImpl extends SqlSessionDaoSupport implements IResOperateDao {

	@Override
	public Integer findResCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne(map.get("res.findResCnt"), map);
	}

	@Override
	public List<Map<String, Object>> findRes(Map<String, String> map) {
		
		return this.getSqlSession().selectList(map.get("res.findRes"), map);
	}

	@Override
	public Integer findResBySearchCnt(Map<String, String> map) {
		 
		return this.getSqlSession().selectOne(map.get("res.findResBySearchCnt"), map);
	}

	@Override
	public List<Map<String, Object>> findResBySearch(Map<String, String> map) {
		 
		return this.getSqlSession().selectList(map.get("res.findResBySearch"), map);
	}
	
	@Override
	public List<Map<String, Object>> exportExcel(Map<String, String> map) {
		 
		return this.getSqlSession().selectList(map.get("res.exportExcel"), map);
	}
	
	@Override
	public Map<String,Object> addRes(Map<String, String> map) {
		 return this.getSqlSession().selectOne(map.get("res.addRes"), map);
		 /*
		 Map<String,Object> map;
		 try {
			 map = this.getSqlSession().selectOne("res.addRes", map);
		} catch (Exception e) {
			logger.error("===========ResDaoImpl addRes  is exception," + map, e);
		}
		return map;*/
	}

	@Override
	public Map<String,Object> updateRes(Map<String, String> map) {
		 return this.getSqlSession().selectOne(map.get("res.updateRes"), map);
	}

	@Override
	public int deleteRes(Map<String, String> map) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete(map.get("res.deleteRes"), map);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========ResDaoImpl deleteRes  is exception," + map, e);
		}
		return rows;  
	}





}
