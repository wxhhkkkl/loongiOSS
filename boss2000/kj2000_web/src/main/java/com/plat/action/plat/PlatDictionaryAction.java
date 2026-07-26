package com.plat.action.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ModelDriven;
import com.plat.action.BaseAction;
import com.plat.model.plat.PlatDictionary;
import com.plat.service.plat.PlatDictionaryService;
import com.plat.util.annotation.Log;
@Controller
@Scope("prototype")
public class PlatDictionaryAction extends BaseAction implements ModelDriven<PlatDictionary> {

	private Logger log = Logger.getLogger(getClass());

	private PlatDictionary platDictionary;
	@Resource
	private PlatDictionaryService platDictionaryService;

	@Override
	public PlatDictionary getModel() {
		if (platDictionary == null) {
			platDictionary = new PlatDictionary();
		}
		return platDictionary;
	}


	public void queryPlatDic() {
		int counts = this.platDictionaryService.findTotalCount(platDictionary);
		List<PlatDictionary> pds = this.platDictionaryService.findAll(platDictionary, getRowArr());
		super.returnJsonData(pds, counts);
	}

	public void getPlatDicCombo() {
		List<PlatDictionary>  pds = this.platDictionaryService.findPlatDicCombo(platDictionary);
		super.returnJsonDataNoCount(pds);
	}
	
	@Log(described="新增字典项")
	public void addPlatDic() {
		try {
			int affected = this.platDictionaryService.savePlatDic(platDictionary);
			if (affected == 1) {
				super.returnSuccess("添加成功！");
				} 
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			super.returnFailur("添加失败异常！");
		}
	}
	
	@Log(described="更新字典项")
	public void updatePlatDic() {
		try {
			int affected = this.platDictionaryService.updatePlatDic(platDictionary);
			if (affected == 1) {
				super.returnSuccess("更新成功！");
			}	
		} catch (Exception e) {
			log.error(e.getMessage());
		    e.printStackTrace();
			super.returnFailur("更新失败异常！");
		}
	}
	
	@Log(described="删除字典项")
	public void deletePlatDic() {
		try {
			String delIds = this.getHttpServletRequest().getParameter("delIds");
			int affected = this.platDictionaryService.deletePlatDicByIds(delIds);
			returnSuccess("已成功删除" + affected + "条数据！");	
		} catch (Exception e) {
			log.error(e.getMessage());
			e.printStackTrace();
			returnFailur("删除失败异常！");
		}
	}

	
	
	//以下
	//场景
	/**
	 * 场景列表list
	 */
	public void getSceneList() {
		HttpServletRequest request = this.getHttpServletRequest();
		String name = request.getParameter("s_name");
		String xtbm_id = request.getParameter("s_xtbm_id");
		String isvalid = request.getParameter("s_isvalid");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("name", name);
		map.put("xtbm_id", xtbm_id);
		map.put("isvalid", isvalid);
		map.put("start", start);
		map.put("limit", limit);
		
		List<Map<String, Object>> dicList = this.platDictionaryService.getSceneList(map);
		Integer counts = this.platDictionaryService.getSceneTotalCount(map);
		super.returnJsonData(dicList, counts);
	}
	/**
	 * 获得所有一级场景
	 */
	public void getBigScene() {
		try {
			List<Map<String, Object>> dicList = this.platDictionaryService.getBigScene();
			super.returnJsonDataNoCount(dicList);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * 场景添加save
	 */
	public void saveScene() {
		HttpServletRequest request = this.getHttpServletRequest();
		String idFather = request.getParameter("id");
		String name = request.getParameter("name");
		String order_no = request.getParameter("order_no");
		String isvalid = request.getParameter("isvalid");
		String remark = request.getParameter("remark");
		
		String pid="";
		String group_id="";
		//判断新增：增加大场景？小场景
		if(null == idFather) {	//如果是空，新增的就是大场景
			group_id = "SCENE1";
			pid = "-1";
		}else{
			group_id = "SCENE2";
			pid = idFather;
		}
		
		//获得当前以及场景下，最大子场景id 然后+1，作为新增自场景id
		Integer max_id = platDictionaryService.getMaxIdByGroupId(group_id);
		Integer str = max_id+1;
		String idSon = str.toString();
		String xtbm_id =group_id+"-"+idSon;
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("xtbm_id", xtbm_id);
		map.put("start", "0");
		map.put("limit", "50");
		//需要判断以下xtbm_id是不是在数据库中已存在
//		List<Map<String, Object>> dicList = platDictionaryService.getDicList(map);
//		if(null != dicList && dicList.size()>0) {
//			super.returnFailur("添加失败！xtbm_id重复！");
//			return;
//		}
		map.put("name", name);
		map.put("id", idSon);
		map.put("pid", pid);//如果是添加大场景，这个pid是默认的”-1“，如果是小场景，那就是前台传来的idfather
		map.put("group_id", group_id);
		map.put("order_no", order_no);
		map.put("isvalid", isvalid);
		map.put("remark", remark);
		
		Integer rows = platDictionaryService.saveScene(map);
		if(rows>0) {
			super.returnSuccess("添加成功！");
		}else {
			super.returnFailur("添加失败！");
		}
	}
	/**
	 * 场景修改/字典修改update
	 */
	public void upPlatDic() {
		HttpServletRequest request = this.getHttpServletRequest();
		String xtbm_id = request.getParameter("xtbm_id");
		String name = request.getParameter("name");
		String order_no = request.getParameter("order_no");
		String isvalid = request.getParameter("isvalid");
		String remark = request.getParameter("remark");
		String pid = request.getParameter("pid");
		
		if(null == pid) {
			pid = "-1";
		}
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("xtbm_id", xtbm_id);
//		map.put("start", "0");
//		map.put("limit", "50");
//		//需要判断以下xtbm_id是不是在数据库中已存在
//		List<Map<String, Object>> dicList = platDictionaryService.getDicList(map);
//		if(null != dicList && dicList.size()>0) {
//			super.returnFailur("修改失败！xtbm_id重复！");
//			return;
//		}
		
		map.put("name", name);
		map.put("pid", pid);
		map.put("order_no", order_no);
		map.put("isvalid", isvalid);
		map.put("remark", remark);
		Integer rows = platDictionaryService.upPlatDic(map);
		if(rows>0) {
			super.returnSuccess("修改成功！");
		}else {
			super.returnFailur("修改失败！");
		}
	}
	/**
	 * 场景删除/字典删除delete
	 */
	public void delPlatDic() {
		HttpServletRequest request = this.getHttpServletRequest();
		String xtbm_id = request.getParameter("xtbm_id");
		String id = request.getParameter("id");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("xtbm_id", xtbm_id);
		map.put("id", id);
		
		Integer flage = platDictionaryService.delPlatDic(map);
		if(flage == 0) {
			returnFailur("删除失败,系统异常！");
		}else if(flage == 1){
			returnSuccess("删除成功");	
		}else if(flage == 2){
			returnFailur("删除父级失败！");
		}else {
			returnFailur("删除子级失败！");
		}
	}
	
	//字典
	/**
	 * 字典列表list
	 */
	public void getDicList() {
		HttpServletRequest request = this.getHttpServletRequest();
		String name = request.getParameter("s_name");
		String group_id = request.getParameter("s_group_id");
		String isvalid = request.getParameter("s_isvalid");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("name", name);
		map.put("group_id", group_id);
		map.put("isvalid", isvalid);
		map.put("start", start);
		map.put("limit", limit);
		
		List<Map<String, Object>> dicList = this.platDictionaryService.getDicList(map);
		Integer counts = this.platDictionaryService.getTotalCount(map);
		super.returnJsonData(dicList, counts);
	}
	/**
	 * 字典保存save
	 */
	public void saveDic() {
		HttpServletRequest request = this.getHttpServletRequest();
		String group_id = request.getParameter("group_id");
		String name = request.getParameter("name");
		String order_no = request.getParameter("order_no");
		String isvalid = request.getParameter("isvalid");
		String remark = request.getParameter("remark");
		String pid="-1";
		
		String id = "";
		//根据groupid 查，取得当前最大id 如果没有，那就从0开始
		Integer max_id = platDictionaryService.getMaxIdByGroupId(group_id);
		if(null == max_id) {
			id = "0";
		}else {
			Integer str = max_id+1;
			id = str.toString();
		}
		String xtbm_id =group_id+"-"+id;
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("xtbm_id", xtbm_id);
		map.put("start", "0");
		map.put("limit", "50");
		//需要判断以下xtbm_id是不是在数据库中已存在
		List<Map<String, Object>> dicList = platDictionaryService.getDicList(map);
		if(null != dicList && dicList.size()>0) {
			super.returnFailur("添加失败！xtbm_id重复！");
			return;
		}
		
		map.put("name", name);
		map.put("id", id);
		map.put("pid", pid);
		map.put("group_id", group_id);
		map.put("order_no", order_no);
		map.put("isvalid", isvalid);
		map.put("remark", remark);
		
		Integer rows = platDictionaryService.addDic(map);
		if(rows>0) {
			super.returnSuccess("添加成功！");
		}else {
			super.returnFailur("添加失败！");
		}
	}
	
	
}
