package com.plat.action.plat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.dao.SuggestDao;
import com.plat.model.plat.IndexEntity;
import com.plat.service.SuggestService;
import com.plat.util.Common;
import com.plat.util.TreeInUtil;
@Controller
public class SuggestAction extends BaseAction implements ModelDriven<IndexEntity> {

	@Resource
	private SuggestService suggestService;
	@Resource
	private SuggestDao suggestDao;

	private IndexEntity indexEntity;

	
	/**
	 * lb Suggest
	 * cl 
	 */
	public void findSuggestMain(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();	
		String firstIndex = request.getParameter("start");
		String indexType = request.getParameter("index_type");
		String indexCode = request.getParameter("index_code");
		String indexName = request.getParameter("index_name");
		String proposal = request.getParameter("proposal");
		String personality = request.getParameter("personality");
		String simpleDescription = request.getParameter("simple_description");
		String pageSize = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String nextPageType = request.getParameter("nextPageType");
		Map<String, String> map = new HashMap<String, String>();
		map.put("indexType", indexType);
		map.put("indexCode", indexCode);
		map.put("indexName", indexName);
		map.put("proposal", proposal);
		map.put("personality", personality);
		map.put("simpleDescription", simpleDescription);
		map.put("firstIndex", firstIndex);
		map.put("pageSize", pageSize);
		List<Map<String, Object>> mapList = suggestService.findSuggestList(map);
		Integer cnt = suggestService.findSuggestCount(map);
		
		this.returnJsonData(mapList, cnt);
	}
	/**
	 * lb Suggest
	 * cl
	 */
	public void findcountdown(){
		Map<String, String> map = new HashMap<String, String>();
		List<Map<String, Object>> mapList = suggestDao.findcountdown(map);
		this.returnJsonDataNoCount(mapList);
		
	}
		/**
		 * lb Index
		 * cl
		 */
		public void findIndexMain(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			String firstIndex = request.getParameter("start");
			String target_id = request.getParameter("target_id");
			String another_name = request.getParameter("another_name");
			String parent_id = request.getParameter("parent_id");
			String inspect_explain = request.getParameter("inspect_explain");
			String inspect_level = request.getParameter("inspect_level");
			String inspect_guide_id = request.getParameter("inspect_guide_id");
			String guide_content = request.getParameter("guide_content");
			String suggest_content = request.getParameter("suggest_content");
			String improvement_program = request.getParameter("improvement_program");
			String pageSize = request.getParameter("limit");
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			String nextPageType = request.getParameter("nextPageType");
			Map<String, String> map = new HashMap<String, String>();
			map.put("target_id", target_id);
			map.put("another_name", another_name);
			map.put("parent_id", parent_id);
			map.put("inspect_explain", inspect_explain);
			map.put("inspect_level", inspect_level);
			map.put("inspect_guide_id", inspect_guide_id);
			map.put("firstIndex", firstIndex);
			map.put("pageSize", pageSize);
			List<Map<String, Object>> mapList = suggestService.findIndexSList(map);
			Integer cnt = suggestService.findIndexCount(map);
			
			this.returnJsonData(mapList, cnt);	
	}
		/**
		 * lb Index+sug + 关联
		 * cl
		 */
		public void findIndexsugMain(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			String firstIndex = request.getParameter("start");
			String classify = request.getParameter("classify");
			String inspect_standard = request.getParameter("inspect_standard");
			String indexCode = request.getParameter("index_code");
			String indexName = request.getParameter("index_name");
			String proposal = request.getParameter("proposal");
			String personality = request.getParameter("personality");
			String simpleDescription = request.getParameter("simple_description");
			String targetId = request.getParameter("targetId");
			String pageSize = request.getParameter("limit");
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			String nextPageType = request.getParameter("nextPageType");
			Map<String, String> map = new HashMap<String, String>();
			map.put("classify", classify);
			map.put("indexCode", indexCode);
			map.put("inspect_standard", inspect_standard);
			map.put("indexName", indexName);
			map.put("proposal", proposal);
			map.put("personality", personality);
			map.put("simpleDescription", simpleDescription);
			map.put("inspect_standard", inspect_standard);
			map.put("targetId", targetId);
			map.put("firstIndex", firstIndex);
			map.put("pageSize", pageSize);
			List<Map<String, Object>> mapList = suggestService.findIndexsugMain(map);
			Integer cnt = suggestService.findIndexsugMainCut(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("classify") != null) {
					mapList.get(i).put("classify", mapList.get(i).get("classify").toString());
				}
				if(mapList.get(i).get("classify") != null){
					if (mapList.get(i).get("classify").toString().equals("1")) {
						mapList.get(i).put("classify", "膳食建议");
					}if (mapList.get(i).get("classify").toString().equals("2")) {
						mapList.get(i).put("classify", "营养建议");
					}if (mapList.get(i).get("classify").toString().equals("3")) {
						mapList.get(i).put("classify", "运动生活方式建议");
					}
				}
			};
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("inspect_standard") != null) {
					mapList.get(i).put("inspect_standard", mapList.get(i).get("inspect_standard").toString());
				}
				if(mapList.get(i).get("inspect_standard") != null){
					if (mapList.get(i).get("inspect_standard").toString().equals("2")) {
						mapList.get(i).put("inspect_standard", "偏高");
					}if (mapList.get(i).get("inspect_standard").toString().equals("3")) {
						mapList.get(i).put("inspect_standard", "偏低");
					}
				}
			}
			this.returnJsonData(mapList, cnt);	
	}
		
		/**
		 * 获取指标菜单列表
		 * cl
		 */
		public void findIndexTree() {
			try {
				List<IndexEntity> prs = suggestService.findIndexTree(indexEntity);
				String jsonTree = TreeInUtil.getInMenuTree(prs);
				super.returnDirect(jsonTree);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}		
		}
		
		
	/*public void findIndexMain(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		String firstIndex = request.getParameter("start");
		String indexType = request.getParameter("index_type");
		String indexCode = request.getParameter("index_code");
		String indexName = request.getParameter("index_name");
		String proposal = request.getParameter("proposal");
		String personality = request.getParameter("personality");
		String simpleDescription = request.getParameter("simple_description");
		String pageSize = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String nextPageType = request.getParameter("nextPageType");
		Map<String, String> map = new HashMap<String, String>();
		map.put("indexType", indexType);
		map.put("indexCode", indexCode);
		map.put("indexName", indexName);
		map.put("proposal", proposal);
		map.put("personality", personality);
		map.put("simpleDescription", simpleDescription);
		List<IndexEntity> IndexList = suggestService.findIndexList();
		Integer cnt = suggestService.findSuggestCount(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("index_type") != null) {
				mapList.get(i).put("index_type", mapList.get(i).get("index_type").toString());
			}
			if(mapList.get(i).get("index_type") != null){
				if (mapList.get(i).get("index_type").toString().equals("1")) {
					mapList.get(i).put("index_type", "膳食建议");
				}if (mapList.get(i).get("index_type").toString().equals("2")) {
					mapList.get(i).put("index_type", "营养建议");
				}if (mapList.get(i).get("index_type").toString().equals("3")) {
					mapList.get(i).put("index_type", "运动生活方式建议");
				}
			}
		}
		this.returnJsonDataNoCount(IndexList);;
		
	}*/
	/**
	 * 添加组织信息
	 */
	public void addSugInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String index_type  = request.getParameter("index_type");
		String index_code  = request.getParameter("index_code");
		String  index_name = request.getParameter("index_name");
		String  proposal = request.getParameter("proposal");
		String  personality = request.getParameter("personality");
		String simple_description  = request.getParameter("simple_description");
		Map<String, String> sugmap = new HashMap<String, String>();
		sugmap.put("index_type", index_type );
		sugmap.put("index_code", index_code );
		sugmap.put("index_name", index_name );
		sugmap.put("proposal", proposal );
		sugmap.put("personality",  personality);
		sugmap.put("simple_description", simple_description );
		String msg = suggestService.addSuggestInfo(sugmap);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
		
	}
	/**
	 * 添加组织信息
	 */
	public void addSugIndfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String index_type  = request.getParameter("index_type");
		String index_code  = request.getParameter("index_code");
		String  index_name = request.getParameter("index_name");
		String  proposal = request.getParameter("proposal");
		String  personality = request.getParameter("personality");
		String simple_description  = request.getParameter("simple_description");
		Map<String, String> sugmap = new HashMap<String, String>();
		sugmap.put("index_type", index_type );
		sugmap.put("index_code", index_code );
		sugmap.put("index_name", index_name );
		sugmap.put("proposal", proposal );
		sugmap.put("personality",  personality);
		sugmap.put("simple_description", simple_description );
		String msg = suggestService.addSuggestInfo(sugmap);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
		
	}
	/**
	 * 删除组织
	 */
	public void deleteSugInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String index_type_id  = request.getParameter("index_type_id");
		String msg = suggestService.delSugById(index_type_id);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}  
	}
	/**
	 * 修改组织信息
	 */
	public void updateSugInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String index_type_id  = request.getParameter("index_type_id");
		String index_type  = request.getParameter("index_type");
		String index_code  = request.getParameter("index_code");
		String  index_name = request.getParameter("index_name");
		String  expression = request.getParameter("expression");
		String  proposal = request.getParameter("proposal");
		String  personality = request.getParameter("personality");
		String simple_description  = request.getParameter("simple_description");
		Map<String, String> sugmap = new HashMap<String, String>();
		sugmap.put("index_type_id", index_type_id );
		sugmap.put("index_type", index_type );
		sugmap.put("index_code", index_code );
		sugmap.put("index_name", index_name );
		sugmap.put("expression", expression );
		sugmap.put("proposal",  proposal);
		sugmap.put("personality",  personality );
		sugmap.put("simple_description",  simple_description );
		String msg = suggestService.updateSugInfo(sugmap);	
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
	}
	/**
	 * 修改指标建议信息
	 */
	public void updIndex(){
		HttpServletRequest request = this.getHttpServletRequest();
		String target_id  = request.getParameter("target_id");
		String another_name  = request.getParameter("another_name");
		String inspect_explain  = request.getParameter("inspect_explain");
		String  improvement_program = request.getParameter("improvement_program");
		String  suggest_content = request.getParameter("suggest_content");
		String  guide_content = request.getParameter("guide_content");
		Map<String, String> sugmap = new HashMap<String, String>();
		sugmap.put("target_id", target_id );
		sugmap.put("another_name", another_name );
		sugmap.put("inspect_explain", inspect_explain );
		Map<String, String> indexmap = new HashMap<String,String>();
		indexmap.put("target_id", target_id );
		indexmap.put("improvement_program", improvement_program );
		indexmap.put("suggest_content",  suggest_content);
		indexmap.put("guide_content",  guide_content );
		String msg = suggestService.updateIndex(sugmap,indexmap);	
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
	}
	@Override
	public IndexEntity getModel() {
		if (indexEntity == null) {
			indexEntity = new IndexEntity();
		}
		return indexEntity;
	}
	
}
