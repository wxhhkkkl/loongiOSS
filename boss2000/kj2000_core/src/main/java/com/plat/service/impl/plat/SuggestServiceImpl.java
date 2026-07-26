package com.plat.service.impl.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.SuggestDao;
import com.plat.model.plat.IndexEntity;
import com.plat.service.SuggestService;
import com.plat.util.Common;
@Service
public class SuggestServiceImpl implements SuggestService {

	@Resource
	private SuggestDao suggestDao;
	
	@Override
	public List<Map<String, Object>> findSuggestList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return suggestDao.findSuggestList(map);
	}

	@Override
	public Integer findSuggestCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return suggestDao.findSuggestCount(map);
	}

	@Override
	public String addSuggestInfo(Map<String, String> sugmap) {
		String nextid = "";
		HashMap<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		suggestDao.callprcGetSequence(nextmap);
		sugmap.put("index_type_id", nextmap.get("nextid"));
		int rowcpy = suggestDao.addOrgInfo(sugmap);
	/*	Suggest sug = new Suggest();
		sug.setIndexTypeId(Long.valueOf(nextmap.get("nextid")));
		sug.setIndexType(Integer.valueOf(sugmap.get("index_type")));
		sug.setIndexName(sugmap.get("index_name"));
		sug.setProposal(nextmap.get("proposal"));
		sug.setIndexCode(sugmap.get("index_code"));
		sug.setPersonality(sugmap.get("personality"));
		sug.setSimpleDescription(sugmap.get("simpleDescription"));
		suggestDao.addNewPlatOrg(sug);*/
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public String delSugById(String index_type_id) {
		String msg = Common.FAILURE;
		//1是否存在下属组织  2是否有设备终端
					int delRows = suggestDao.delSugById(index_type_id);
					if(delRows > 0){
						msg = Common.SUCCESS;
					}
			
		
		return msg;
	}

	@Override
	public String updateSugInfo(Map<String, String> sugmap) {
		int rows = suggestDao.updateSugInfo(sugmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}


	@Override
	public List<Map<String, Object>> findIndexSList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return suggestDao.findIndexList(map);
	}

	@Override
	public Integer findIndexCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return suggestDao.findIndexCount(map);
	}

	@Override
	public List<IndexEntity> findIndexTree(IndexEntity indexEntity) {
		// TODO Auto-generated method stub
		return suggestDao.findIndexTree(indexEntity);
	}

	@Override
	public String updateIndex(Map<String, String> sugmap, Map<String, String> indexmap) {
		int rows = suggestDao.updateIndex(sugmap,indexmap);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}

	@Override
	public List<Map<String, Object>> findIndexsugMain(Map<String, String> map) {
		// TODO Auto-generated method stub
		return suggestDao.findIndexsugMain(map);
	}

	@Override
	public Integer findIndexsugMainCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return suggestDao.findIndexsugMainCut(map);
	}

	
	



/*	@Override
	public String addSuggestInfo(Map<String, String> sugmap) {
		String nextid = "";
		HashMap<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		suggestDao.callprcGetSequence(nextmap);
		sugmap.put("index_type_id", nextmap.get("nextid"));
		int rowcpy = suggestDao.addOrgInfo(sugmap);
		PlatOrg org = new PlatOrg();
		org.setOrgId(Long.valueOf(nextmap.get("nextid")));
		org.setOrgPid(Long.valueOf(sugmap.get("p_company_id")));
		org.setOrgName(sugmap.get("company_name"));
		org.setOrgCode(nextmap.get("nextid"));
		org.setOrgAddr(orgmap.get("company_address"));
		org.setStatus(1);
		org.setCreateTime(new Date());
		org.setCreator(orgmap.get("create_user"));
		platorgDao.addNewPlatOrg(org );
		return rowcpy > 0 ? Common.SUCCESS : Common.FAILURE;
	}*/



}
