package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatDictionaryDao;
import com.plat.model.plat.PlatDictionary;
import com.plat.util.DataSourceType;

@Repository
public class PlatDictionaryDaoImpl extends SqlSessionDaoSupport implements PlatDictionaryDao {
	
	@Override
	@DataSourceType(type="slavead")
	public List<PlatDictionary> findAll(PlatDictionary pd, int[] row) {
		
		return  getSqlSession().selectList("platDic.findPlatDic", pd, new RowBounds(row[0],row[1])); 
	}
	
	@Override
	@DataSourceType(type="slavead")
	public Integer findTotalCount(PlatDictionary pd) {
		return getSqlSession().selectOne("platDic.findPlatDicCount",pd);
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatDictionary> findPlatDicCombo(PlatDictionary pd) {
		return getSqlSession().selectList("platDic.findPlatDicCombo",pd);
	}

	@Override
	public int deletePlatDicByIds(List<String> ids) {
		
		return getSqlSession().delete("platDic.deletePlatDicById", ids);
	}

	@Override
	public int savePlatDic(PlatDictionary pd) {
		
		return getSqlSession().insert("platDic.savePlatDic", pd);
	}

	@Override
	//清除动态指定key的缓存
	public int updatePlatDic(PlatDictionary pd) {
		
		return getSqlSession().update("platDic.updatePlatDic", pd);
	}

	//通过id查找到数据字典信息
	@Override
	@DataSourceType(type="slavead")
	public PlatDictionary getFlatDicById(int id) {
		
		return getSqlSession().selectOne("platDic.getFlatDicById", id);
	}

	@Override
	@DataSourceType(type="slavead")
	public List<String> findParentidById(List<String> ids) {
		
		return getSqlSession().selectList("platDic.findParentidById", ids);
	}

	@Override
	@DataSourceType(type="slavead")
	public List<String> findKeyValuesById(List<String> parentids) {
		
		return getSqlSession().selectList("platDic.findKeyValuesById", parentids);
	}

	
	
	//以下
	//场景
	@Override
	public List<Map<String, Object>> getSceneList(Map<String, String> map) {
		return getSqlSession().selectList("platDic.getSceneList", map);
	}

	@Override
	public Integer getSceneTotalCount(Map<String, String> map) {
		return getSqlSession().selectOne("platDic.getSceneTotalCount",map);
	}

	@Override
	public int saveScene(Map<String, String> map) {
		return getSqlSession().insert("platDic.saveScene", map);
	}

	@Override
	public int upPlatDic(Map<String, String> map) {
		return getSqlSession().update("platDic.upPlatDic", map);
	}

	@Override
	public int delFather(Map<String, String> map) {
		return getSqlSession().delete("platDic.delFather", map);
	}

	@Override
	public int delSon(Map<String, String> map) {
		return getSqlSession().delete("platDic.delSon", map);
	}

	@Override
	public List<Map<String, Object>> findByPid(Map<String, String> map) {
		return getSqlSession().selectList("platDic.findByPid",map);
	}

	@Override
	public Integer getMaxIdByGroupId(String group_id) {
		return this.getSqlSession().selectOne("platDic.getMaxIdByGroupId",group_id);
	}
	@Override
	public List<Map<String, Object>> getBigScene() {
		return this.getSqlSession().selectList("platDic.getBigScene");
	}

	
	
	
	//字典
	@Override
	public List<Map<String, Object>> getDicList(Map<String, String> map) {
		return getSqlSession().selectList("platDic.getDicList", map);
	}
	@Override
	public Integer getTotalCount(Map<String, String> map) {
		return getSqlSession().selectOne("platDic.getTotalCount",map);
	}
	@Override
	public int addDic(Map<String, String> map) {
		return getSqlSession().insert("platDic.addDic", map);
	}

}
