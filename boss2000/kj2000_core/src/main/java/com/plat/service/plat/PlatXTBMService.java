package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatXTBM;

public interface PlatXTBMService {
	public Integer findTotalCount (PlatXTBM platXTBM);
	public PlatXTBM find(String xtbmId);
	public PlatXTBM find(PlatXTBM platXTBM);
	public List<PlatXTBM> findPlatXTBM(PlatXTBM platXTBM);
	int insert(PlatXTBM platXTBM) throws Exception;
	int update(PlatXTBM platXTBM) throws Exception;
	int delete(String delIds) throws Exception;
	public void reload();
	
	
	//以下
	public List<Map<String, Object>> getBigScene();
	public Integer getMaxIdByGroupId(String group_id);
	public List<PlatXTBM> findByPid(String xtbmId);
	public List<String> getNeScene1List();
	public List<String> getNeScene2List();
	//字典
	public List<Map<String, Object>> getDicList(PlatXTBM platXTBM);
	public Integer getTotalCount(PlatXTBM platXTBM);
	//场景
	public List<Map<String, String>> getSceneList(PlatXTBM platXTBM);
	public Integer getSceneTotalCount(PlatXTBM platXTBM);
	public void delSon(String id);
	
	public int upDic(PlatXTBM platXTBM) throws Exception;
	public List<PlatXTBM> findByPid(PlatXTBM platXTBM);
	
	
}
