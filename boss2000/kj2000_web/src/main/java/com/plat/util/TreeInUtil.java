package com.plat.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.log4j.Logger;

import com.plat.model.plat.IndexEntity;

public class TreeInUtil {
	private static Logger logger = Logger.getLogger(TreeInUtil.class);
	public static String getInMenuTree(List<IndexEntity> data) {
		Map<Integer,Map<String,Object>> treeMap = list2Map(data);
		//List<Object> treeData = getMenuTreeChildren(data, 0);
		List<Object> treeData = getTreeChildren(data,treeMap);
		String jsonStr = JSONArray.fromObject(treeData).toString();
		return jsonStr;

	}
	
	private static List<Object> getTreeChildren(List<IndexEntity> data,
			Map<Integer, Map<String, Object>> treeMap) {
		List<Object> list = new ArrayList<Object>();
		for (int i=0;i<data.size();i++) {
			IndexEntity pr = data.get(i);
			Integer id = pr.getTarget_id();
			Map<String,Object> map = treeMap.get(id);//当前
			if(pr.getInspect_level()>1 && pr.getParent_id()!=null){
				Object pListObj = treeMap.get(pr.getParent_id()).get("children");//父
				if(pListObj!=null){
					List pList = (ArrayList)pListObj;
					pList.add(map);
				}else{
					logger.error("未找到父级："+pr.getParent_id());
				}
			}else{
				list.add(map);
			}
		}
		return list;
	}

	private static Map<Integer, Map<String, Object>> list2Map(
			List<IndexEntity> treeData) {
		
		Map<Integer,Map<String,Object>> treeMap = new HashMap<Integer,Map<String,Object>>();
		for (int i=0;i<treeData.size();i++) {
			IndexEntity pr = treeData.get(i);
			Map<String,Object> map = new  HashMap<String,Object>();
			map.put("id", pr.getTarget_id());
			map.put("text", pr.getAnother_name());
			map.put("parentId", pr.getInspect_level());
			map.put("target_id", pr.getTarget_id());
			map.put("another_name", pr.getAnother_name());
			map.put("inspect_explain", pr.getInspect_explain());
			map.put("improvement_program",
					pr.getImprovement_program());
			map.put("suggest_content", pr.getSuggest_content());
			map.put("guide_content", pr.getGuide_content());
			map.put("expanded", false); // 展开节点
//			map.put("checked", false);
			if (pr.getInspect_level() == 3) {
				map.put("leaf", true);
			}else{
				map.put("children", new ArrayList());
			}
			treeMap.put(pr.getTarget_id(), map);
			
		}
		return treeMap;
	}
	
	
	

	// 得到菜单树子节点
	public static List<Object> getMenuTreeChildren(List<IndexEntity> data,
			long pid) {
		List<Object> list = new ArrayList<Object>();
			try {
				for (int i=0;i<data.size();i++) {
					IndexEntity pr = data.get(i);
					logger.info("第"+i+"个，pr="+pr.getTarget_id()+","+pr.getInspect_level()+","+pr.getParent_id()+","+pr.getAnother_name());
					if (pr.getParent_id()==null || pr.getParent_id() == pid) {
						JSONObject child = new JSONObject();
						child.put("id", pr.getTarget_id());
						child.put("parentId", pr.getInspect_level());
						child.put("target_id", pr.getTarget_id());
						child.put("another_name", pr.getAnother_name());
						child.put("inspect_explain", pr.getInspect_explain());
						child.put("improvement_program",
								pr.getImprovement_program());
						child.put("suggest_content", pr.getSuggest_content());
						child.put("guide_content", pr.getGuide_content());
						child.put("expanded", false); // 展开节点
						child.put("checked", false);
						if (pr.getInspect_level() == 3) {
							child.put("leaf", true);
						} else {
							child.put(
									"children",
									getMenuTreeChildren(data, pr.getTarget_id()));
						}
						list.add(child);
					}
				}
			} catch (Exception e) {
				logger.error(e);
			}
		return list;
	}
	
}
