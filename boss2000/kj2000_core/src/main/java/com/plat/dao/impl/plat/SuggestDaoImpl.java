package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.SuggestDao;
import com.plat.model.plat.IndexEntity;
@Repository
public class SuggestDaoImpl extends SqlSessionDaoSupport implements SuggestDao {
/*
 * 查询指标
 * */
	@Override
	public List<Map<String, Object>> findSuggestList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("suggest.findSuggestList", map);
	}
	/*
	 * 指标cnt
	 * */
	@Override
	public Integer findSuggestCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("suggest.findSuggestCount", map);
	}
/*	@Override
	public String addSuggestInfo(Map<String, String> sugmap) {
		int rows = 0;
		try {
			rows = this.getSqlSession().insert("orguser.addUserInfo", sugmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addUserInfo  is exception," + smap, e);
		}
		return rows;
	}*/
	@Override
	public int addOrgInfo(Map<String, String> sugmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("suggest.addSugInfo", sugmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========SuggestDaoImpl addaddSugInfo  is exception," + sugmap, e);
		}
		return rows;
	}
	@Override
	public Map<String, Object> callprcGetSequence(Map<String, String> nextmap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("suggest.callprcGetSequence", nextmap);
	}
	@Override
	public int delSugById(String index_type_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().delete("suggest.delSugById", index_type_id);
	}
	@Override
	public int updateSugInfo(Map<String, String> sugmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("suggest.updateSugInfo", sugmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========SuggestDaoImpl updateSugInfo  is exception," + sugmap, e);
		}
		return rows;	}
	@Override
	public List<Map<String, Object>> findIndexList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("suggest.findIndexSList", map);
	}
	@Override
	public Integer findIndexCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("suggest.findIndexCount", map);
	}
	@Override
	public List<Map<String, Object>> findcountdown(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("suggest.findcountdown", map);
	}
	@Override
	public List<IndexEntity> findIndexTree(IndexEntity ine) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("suggest.findIndexTree", ine);
	}
	@Override
	public int updateIndex(Map<String, String> sugmap, Map<String, String> indexmap) {
		 int rows = 0;
		 try {
			 int rows1;
			 int rows2;
			  rows1 = this.getSqlSession().update("suggest.updateIndex", sugmap);
			  rows2 = this.getSqlSession().update("suggest.updateIndexs", indexmap);
			  rows = rows1+rows2;
		} catch (Exception e) {
			rows = 0;
			logger.error("===========SuggestDaoImpl updateIndex  is exception," + sugmap, e);
		}
		return rows;
	}
	@Override
	public List<Map<String, Object>> findIndexsugMain(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("suggest.findIndexsugMain", map);
	}
	@Override
	public Integer findIndexsugMainCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("suggest.findIndexsugMainCut", map);
	}



}
