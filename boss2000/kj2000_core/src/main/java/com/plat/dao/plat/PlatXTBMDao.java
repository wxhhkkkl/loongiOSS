package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatXTBM;
 

public interface PlatXTBMDao {
	
	PlatXTBM findById(String xtbmId);
	PlatXTBM findById(PlatXTBM platXTBM);
	List<PlatXTBM> find(PlatXTBM platXTBM,int[] row);
	List<PlatXTBM> find(PlatXTBM platXTBM);
	Integer findTotalCount(PlatXTBM platXTBM);
	int save(PlatXTBM platXTBM);
	int deleteByIds(List<String> ids);
	int update(PlatXTBM platXTBM);
     
	//以下
	List<Map<String, Object>> getBigScene();
	Integer getMaxIdByGroupId(String group_id);
	//字典
	List<Map<String, Object>> getDicList(PlatXTBM platXTBM);
	int getTotalCount(PlatXTBM platXTBM);
	//场景
	List<Map<String, String>> getSceneList(PlatXTBM platXTBM);
	Integer getSceneTotalCount(PlatXTBM platXTBM);
	int delFather(Map<String, String> map);
	int delSon(String id);
	//获得Ne表中所有得一级场景
	List<String> getNeScene1List();
	//获得Ne表中所有得二级场景
	List<String> getNeScene2List();
	List<PlatXTBM> findByPid(String pid);
     
	int upDic(PlatXTBM platXTBM);
}
