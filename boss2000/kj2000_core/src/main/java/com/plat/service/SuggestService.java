package com.plat.service;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.IndexEntity;

public interface SuggestService {

	List<Map<String, Object>> findSuggestList(Map<String, String> map);

	Integer findSuggestCount(Map<String, String> map);

	String addSuggestInfo(Map<String, String> sugmap);

	String delSugById(String index_type_id);

	String updateSugInfo(Map<String, String> sugmap);



	Integer findIndexCount(Map<String, String> map);

	List<Map<String, Object>> findIndexSList(Map<String, String> map);

	List<IndexEntity> findIndexTree(IndexEntity indexEntity);

	String updateIndex(Map<String, String> sugmap, Map<String, String> indexmap);

	List<Map<String, Object>> findIndexsugMain(Map<String, String> map);

	Integer findIndexsugMainCut(Map<String, String> map);



//	String addSuggestInfo(Map<String, String> sugmap);


}
