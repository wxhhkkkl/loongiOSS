package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.RowBounds;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatXTBMDao;
import com.plat.model.plat.PlatXTBM;

@Repository
public class PlatXTBMDaoImpl extends SqlSessionDaoSupport implements PlatXTBMDao {

	@Override
	public PlatXTBM findById(String xtbmId) {
		return getSqlSession().selectOne("platXTBM.findById",xtbmId);
	}
	
	@Override
	public PlatXTBM findById(PlatXTBM platXTBM) {
		return getSqlSession().selectOne("platXTBM.findById",platXTBM);
	}
	
	@Override
	public List<PlatXTBM> find(PlatXTBM platXTBM, int[] row) {
		if(null == row){
			return  getSqlSession().selectList("platXTBM.find", platXTBM);  
		}
		return  getSqlSession().selectList("platXTBM.find", platXTBM, new RowBounds(row[0],row[1])); 
	}
	

	
	@Override
	public List<PlatXTBM> find(PlatXTBM platXTBM) {
		return  getSqlSession().selectList("platXTBM.find", platXTBM); 
	}

	@Override
	public Integer findTotalCount(PlatXTBM platXTBM) {
		return getSqlSession().selectOne("platXTBM.findCnt",platXTBM);
	}

	@Override
	public int save(PlatXTBM platXTBM) {
		return  getSqlSession().insert("platXTBM.save", platXTBM);
	}

	@Override
	public int deleteByIds(List<String> ids) {
		return this.getSqlSession().delete("platXTBM.delete", ids);
	}

	@Override
	public int update(PlatXTBM platXTBM) {
		return this.getSqlSession().update("platXTBM.update", platXTBM);
	}



	//以下
	@Override
	public List<Map<String, Object>> getBigScene() {
		return this.getSqlSession().selectList("platXTBM.getBigScene");
	}
	@Override
	public Integer getMaxIdByGroupId(String group_id) {
		return this.getSqlSession().selectOne("platXTBM.getMaxIdByGroupId",group_id);
	}
	//字典
	@Override
	public List<Map<String, Object>> getDicList(PlatXTBM platXTBM) {
		return getSqlSession().selectList("platXTBM.getDicList", platXTBM);
	}
	@Override
	public int getTotalCount(PlatXTBM platXTBM) {
		return getSqlSession().selectOne("platXTBM.getTotalCount",platXTBM);
	}

	//场景
	@Override
	public List<Map<String, String>> getSceneList(PlatXTBM platXTBM) {
		return getSqlSession().selectList("platXTBM.getSceneList", platXTBM);
	}
	@Override
	public Integer getSceneTotalCount(PlatXTBM platXTBM) {
		return getSqlSession().selectOne("platXTBM.getSceneTotalCount",platXTBM);
	}
	@Override
	public int delFather(Map<String, String> map) {
		return getSqlSession().delete("platXTBM.delFather", map);
	}
	@Override
	public int delSon(String id) {
		return getSqlSession().delete("platXTBM.delSon", id);
	}
	@Override
	public List<PlatXTBM> findByPid(String pid) {
		return getSqlSession().selectList("platXTBM.findByPid",pid);
	}

	@Override
	public List<String> getNeScene1List() {
		return getSqlSession().selectList("platXTBM.getNeScene1List");
	}

	@Override
	public List<String> getNeScene2List() {
		return getSqlSession().selectList("platXTBM.getNeScene2List");
	}

	@Override
	public int upDic(PlatXTBM platXTBM) {
		return this.getSqlSession().update("platXTBM.upDic", platXTBM);
	}
}
