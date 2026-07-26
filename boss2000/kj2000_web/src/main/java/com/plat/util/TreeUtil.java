package com.plat.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.plat.model.plat.PlatResource;

public class TreeUtil {

	public static String getMenuTree(List<PlatResource> data) {

		List<Object> treeData = getMenuTreeChildren(data, 0);
		String jsonStr = JSONArray.fromObject(treeData).toString();
		return jsonStr;

	}
	
	// 得到菜单树子节点
	public static List<Object> getMenuTreeChildren(List<PlatResource> data,
			long pid) {
		List<Object> list = new ArrayList<Object>();
		for (PlatResource pr : data) {
			if (pr.getResourcePid() == pid) {
				JSONObject child = new JSONObject();
				child.put("id", pr.getResourceId());
				child.put("parentId", pr.getResourcePid());
				child.put("resourceUrl", pr.getResourceUrl());
				child.put("resourceName", pr.getResourceName());
				child.put("sort", pr.getSort());
				child.put("status", pr.getStatus());
				child.put("createtime", DateUtil.getDateString(
						pr.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
				child.put("memo", pr.getMemo());
				child.put("expanded", true); // 展开节点
				child.put("checked", false);
				if (pr.getIsLeaf() == 1) {
					child.put("leaf", true);
				} else {
					child.put("children",
							getMenuTreeChildren(data, pr.getResourceId()));
				}
				list.add(child);
			}
		}
		return list;
	}
	
    /**
     * 将系统菜单转换成可用于下拉框的树形结构
     * @author juqifei
     * @param data 菜单数据
     * @param pid  父节点id
     * @return 
     */
	public static List<Object> getMenuTree4Select(List<PlatResource> data,
			long pid) {
		List<Object> list = new ArrayList<Object>();
		for (PlatResource pr : data) {
			if (pr.getResourcePid() == pid) {
				HashMap<String,Object> treeNode  = new HashMap<String,Object>();
				treeNode.put("id", pr.getResourceId());
				treeNode.put("text", pr.getResourceName());
		//		treeNode.put("expanded", true); // 展开节点
				if (pr.getIsLeaf() == 1) {
					treeNode.put("leaf", true);
				} else {
					treeNode.put("leaf",false);
					treeNode.put("children",
							getMenuTree4Select(data, pr.getResourceId()));
				}
				list.add(treeNode);
			}
		}
		return list;
	}


	/**
	 * 获取用户动态菜单，主页展示用
	 * 
	 * @param menuData
	 *            菜单对象List
	 * @param pid
	 *            父节点id
	 * @param webPath
	 *            工程完整路径，加在菜单url前面
	 * @return
	 */
	public static List<JSONObject> getUserMenu(List<PlatResource> menuData,
			long pid, String webPath) {
		List<JSONObject> list = new ArrayList<JSONObject>();
		for (PlatResource pr : menuData) {
			JSONObject child = new JSONObject();
			if (pr.getResourcePid() == pid) {
				child.put("text", pr.getResourceName());
				if (pr.getIsLeaf() == 1) {
					child.put("id", pr.getResourceName());
					child.put("leaf", true);
					child.put("href", webPath + pr.getResourceUrl()
							+ "?resourceid=" + pr.getResourceId());
					child.put("isClass", true);
					child.put("iconCls", "icon-cls");
					child.put("cls", "cls");
				} else {
					child.put("id", "nav_" + pr.getResourceId());
					child.put("iconCls", "icon-pkg");
					child.put("cls", "package");
					child.put("singleClickExpand", true);
					child.put("children",
							getUserMenu(menuData, pr.getResourceId(), webPath));
				}
				list.add(child);
			}
		}
		return list;
	}

	/**
	 * 
	 * @param menuData
	 * @param webPath
	 * @return 
	 *         类似于Voole.nav_1={"id":"nav_1","text":"一级菜单A","cls":"package","children"
	 *         :[{"id":"nav_2","text":"二级菜单AA","cls":"package","children":[{"id"
	 *         :"nav_4","text":"三级菜单AAA","cls":"package","children":[{"id":
	 *         "四级菜单AAAA"
	 *         ,"text":"四级菜单AAAA","cls":"cls","isClass":true,"leaf":true
	 *         ,"href":"http://localhost:8080/FrameWork/null&resourceid=5"
	 *         ,"iconCls"
	 *         :"icon-cls"}],"singleClickExpand":true,"iconCls":"icon-pkg"
	 *         }],"singleClickExpand"
	 *         :true,"iconCls":"icon-pkg"},{"id":"二级菜单AB","text"
	 *         :"二级菜单AB","cls":"cls","isClass":true,"leaf":true,"href":
	 *         "http://localhost:8080/FrameWork/null&resourceid=3"
	 *         ,"iconCls":"icon-cls"
	 *         }],"singleClickExpand":true,"iconCls":"icon-pkg"};
	 */
	public static String getMenuJs(List<PlatResource> menuData, String webPath) {
		String jsStr = "";
		if (menuData.size() != 0) {
			List<JSONObject> menuList = getUserMenu(menuData, 0, webPath);
			for (JSONObject menu : menuList) {
				jsStr += "Voole." + menu.get("id").toString() + "="
						+ menu.toString() + ";\n\r";
			}
			return jsStr;
		} else {
			return "" ;
		}
	}

	/**
	 * 将单条菜单数据(json形式)转为菜单对象
	 * 
	 * @param menuJson
	 * @return
	 */
	public static PlatResource menuJsonToBean(String menuJson) {

		PlatResource pr = new PlatResource();
		JSONObject jsonObj = JSONObject.fromObject(menuJson);
		String id = jsonObj.getString("id");
		String pid = jsonObj.getString("parentId");
		Object obj = jsonObj.get("resourceUrl");
		if (obj != null)
			pr.setResourceUrl(obj.toString());
		pr.setResourceName(jsonObj.getString("resourceName"));
		pr.setSort(jsonObj.getInt("sort"));
		pr.setStatus(jsonObj.getInt("status"));
		if (id.matches("\\d+")) {
			pr.setResourceId(Integer.parseInt(id));
		}
		if (pid.matches("\\d+")) {
			pr.setResourcePid(Integer.parseInt(pid));
		} else {
			pr.setResourcePid(0);
		}
		return pr;
	}
}
