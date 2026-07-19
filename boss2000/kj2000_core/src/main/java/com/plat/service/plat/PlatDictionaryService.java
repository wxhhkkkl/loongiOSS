package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatDictionary;


public interface PlatDictionaryService {
	public Integer findTotalCount (PlatDictionary pd);
	public List<PlatDictionary> findAll(PlatDictionary pd, int[] row);
	public List<PlatDictionary> findPlatDicCombo(PlatDictionary pd);
	int savePlatDic(PlatDictionary pd) throws Exception;
	int updatePlatDic(PlatDictionary pd) throws Exception;
	int deletePlatDicByIds(String delIds) throws Exception;
	
	//以下
	//场景
	public List<Map<String, Object>> getSceneList(Map<String, String> map);
	public Integer getSceneTotalCount(Map<String, String> map);
	public Integer saveScene(Map<String, String> map);
	public Integer upPlatDic(Map<String, String> map);
	public Integer delPlatDic(Map<String, String> map);
	public Integer getMaxIdByGroupId(String group_id);
	List<Map<String, Object>> getBigScene();
	
	//字典
	public List<Map<String, Object>> getDicList(Map<String, String> map);
	public Integer getTotalCount(Map<String, String> map);
	public Integer addDic(Map<String, String> map);
	

}
