package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatDictionary;

public interface PlatDictionaryDao {
   
	List<PlatDictionary> findAll(PlatDictionary pd,int[] row);
    Integer findTotalCount(PlatDictionary pd);
    List<PlatDictionary> findPlatDicCombo(PlatDictionary pd);
	int savePlatDic(PlatDictionary pd);
    int deletePlatDicByIds(List<String> ids);
    int updatePlatDic(PlatDictionary pd);
    PlatDictionary getFlatDicById(int id);		//通过id找到数据字典信息
    
    List<String> findParentidById(List<String> ids);
    List<String> findKeyValuesById(List<String> ids);
    
    
    //以下
	List<Map<String, Object>> getSceneList(Map<String, String> map);
	Integer getSceneTotalCount(Map<String, String> map);
	int saveScene(Map<String, String> map);
	int upPlatDic(Map<String, String> map);
	int delFather(Map<String, String> map);
	int delSon(Map<String, String> map);
	List<Map<String, Object>> findByPid(Map<String, String> map);
	Integer getMaxIdByGroupId(String group_id);
	List<Map<String, Object>> getBigScene();
	
	
	//字典
	List<Map<String, Object>> getDicList(Map<String, String> map);
	Integer getTotalCount(Map<String, String> map);
	int addDic(Map<String, String> map);
	

}
