package com.plat.dao;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.IndexEntity;

public interface SuggestDao {

	List<Map<String, Object>> findSuggestList(Map<String, String> map);

	Integer findSuggestCount(Map<String, String> map);


	int addOrgInfo(Map<String, String> sugmap);
	/**
	 * 生成唯一序列
	 * @param seqmap
	 * @return
	 */
	public Map<String, Object> callprcGetSequence(Map<String, String> nextmap);

	int delSugById(String index_type_id);

	int updateSugInfo(Map<String, String> sugmap);


	List<Map<String, Object>> findIndexList(Map<String, String> map);

	Integer findIndexCount(Map<String, String> map);

	List<Map<String, Object>> findcountdown(Map<String, String> map);

	List<IndexEntity> findIndexTree(IndexEntity indexEntity);

	int updateIndex(Map<String, String> sugmap, Map<String, String> indexmap);

	List<Map<String, Object>> findIndexsugMain(Map<String, String> map);

	Integer findIndexsugMainCut(Map<String, String> map);

//	String addSuggestInfo(Map<String, String> sugmap);

}
