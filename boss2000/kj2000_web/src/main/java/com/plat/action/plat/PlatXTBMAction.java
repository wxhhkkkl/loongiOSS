package com.plat.action.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.model.plat.PlatXTBM;
import com.plat.service.plat.PlatXTBMService;

/**
 * 枚举action
 */
@Controller
@Scope("prototype")
public class PlatXTBMAction extends BaseAction {
	private Logger logger = Logger.getLogger(PlatXTBMAction.class);
	@Resource
	private PlatXTBMService platXTBNService;

	
	public void findDeviceStatus(){
//		findPlatXTBMByGroupId("DEVICE_STATUS");
	}

	public void findPlatXTBM() {
		PlatXTBM platXTBM = new PlatXTBM();
		List<PlatXTBM> platXTBMList = platXTBNService.findPlatXTBM(platXTBM);
//		Map<String, List<PlatXTBM>> xtbnListByGroupId = new HashMap<String, List<PlatXTBM>>();
//		for(PlatXTBM onePx:platXTBMList){
//			String groupId = onePx.getGroupId();
//			List<PlatXTBM> list = xtbnListByGroupId.get(groupId);
//			if(list==null){
//				list = new ArrayList<PlatXTBM>();
//				xtbnListByGroupId.put(groupId, list);
//			}
//			list.add(onePx);
//		}
		this.returnJsonDataNoCount(platXTBMList);
	}
	
	
	
	//以下
	/**
	 * 获得所有一级场景
	 */
	public void getBigScene() {
		try {
			List<Map<String, Object>> dicList = this.platXTBNService.getBigScene();
			super.returnJsonDataNoCount(dicList);
		}catch(Exception e) {
			logger.error(e.getMessage());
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
		
		
		PlatXTBM platXTBM = new PlatXTBM();
		platXTBM.setName(name);
		platXTBM.setGroupId(group_id);
		
		
		List<Map<String, Object>> dicList = this.platXTBNService.getDicList(platXTBM);
		Integer counts = this.platXTBNService.getTotalCount(platXTBM);
		super.returnJsonData(dicList, counts);
	}
	/**
	 * 字典保存save
	 */
	public void saveDic() {
		HttpServletRequest request = this.getHttpServletRequest();
		String group_id = request.getParameter("group_id");
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String order_no = request.getParameter("order_no");
		String isvalid = request.getParameter("isvalid");
		String remark = request.getParameter("remark");
		String pid="-1";
		
		//改需求，id不再自动增加，改为前台手动输入；新加查询拼接的xtbm_id是否存在方法，如果存在，则直接返回错误信息
//		String id = "";
		//根据groupid 查，取得当前最大id 如果没有，那就从0开始
//		Integer max_id = platXTBNService.getMaxIdByGroupId(group_id);
//		if(null == max_id) {
//			id = "0";
//		}else {
//			Integer str = max_id+1;
//			id = str.toString();
//		}
		String xtbm_id =group_id+"-"+id;
		
		//改需求，id不再自动增加，改为前台手动输入；新加查询拼接的xtbm_id是否存在方法，如果存在，则直接返回错误信息
		PlatXTBM xtbm = platXTBNService.find(xtbm_id);
		if(null != xtbm) {
			super.returnFailur("添加失败！ID:【" + id + "】已存在！");
			return;
		}
		
		PlatXTBM platXTBM = new PlatXTBM();
		platXTBM.setXtbmId(xtbm_id);
		
		int Id = Integer.parseInt(id);
		int orderNo = Integer.parseInt(order_no);
		int valid = Integer.parseInt(isvalid);
		int Pid = Integer.parseInt(pid);
		
		platXTBM.setGroupId(group_id);
		platXTBM.setName(name);
//		//需要判断以下xtbm_id是不是在数据库中已存在
//		List<Map<String, Object>> dicList = platXTBNService.getDicList(platXTBM);
//		if(null != dicList && dicList.size()>0) {
//			super.returnFailur("添加失败！xtbm_id重复！");
//			return;
//		}
		platXTBM.setId(Id);
		platXTBM.setPid(Pid);
		platXTBM.setOrderNo(orderNo);
		platXTBM.setValid(valid);
		platXTBM.setRemark(remark);
		
		try {
			platXTBNService.insert(platXTBM);
			super.returnSuccess("添加成功！");
		} catch (Exception e) {
			logger.error(e.getMessage());
			super.returnFailur("添加失败！");
		}
	}

		
	//场景
	/**
	 * 场景列表list
	 */
	public void getSceneList() {
		HttpServletRequest request = this.getHttpServletRequest();
		String name = request.getParameter("s_name");
		String xtbm_id = request.getParameter("s_xtbm_id");
		
		PlatXTBM platXTBM = new PlatXTBM();
		platXTBM.setName(name);
		platXTBM.setXtbmId(xtbm_id);
		
		List<Map<String, String>> dicList = this.platXTBNService.getSceneList(platXTBM);
		Integer counts = this.platXTBNService.getSceneTotalCount(platXTBM);
		super.returnJsonData(dicList, counts);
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
		
		int pid;
		String group_id="";
		//判断新增：增加大场景？小场景
		if(null == idFather) {	//如果是空，新增的就是大场景
			group_id = "SCENE1";
			pid = -1;
		}else{
			group_id = "SCENE2";
			pid = Integer.parseInt(idFather);
		}
		
		//获得当前以及场景下，最大子场景id 然后+1，作为新增自场景id
		Integer max_id = platXTBNService.getMaxIdByGroupId(group_id);
		Integer str = max_id+1;
		String idSon = str.toString();
		String xtbm_id =group_id+"-"+idSon;
		
		int orderNo = Integer.parseInt(order_no);
		int valid = Integer.parseInt(isvalid);
		
		PlatXTBM platXTBM = new PlatXTBM();
		platXTBM.setXtbmId(xtbm_id);
		platXTBM.setId(str);
		platXTBM.setName(name);
		platXTBM.setPid(pid);
		platXTBM.setGroupId(group_id);
		platXTBM.setOrderNo(orderNo);
		platXTBM.setValid(valid);
		platXTBM.setRemark(remark);
		
		try {
			platXTBNService.insert(platXTBM);
			super.returnSuccess("添加成功！");
		} catch (Exception e) {
			logger.error(e.getMessage());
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
		String sign = request.getParameter("sign");
		String group_id = request.getParameter("group_id");
		
		if(null == pid) {
			pid = "-1";
		}
		
		int Pid = Integer.parseInt(pid);
		int orderNo = Integer.parseInt(order_no);
		int valid = Integer.parseInt(isvalid);
		int id = Integer.parseInt(sign);
		
		PlatXTBM platXTBM = new PlatXTBM();
		platXTBM.setXtbmId(xtbm_id);
		platXTBM.setName(name);
		platXTBM.setOrderNo(orderNo);
		platXTBM.setPid(Pid);
		platXTBM.setValid(valid);
		platXTBM.setRemark(remark);
		platXTBM.setId(id);
		platXTBM.setGroupId(group_id);
		
		try {
			platXTBNService.upDic(platXTBM);
			super.returnSuccess("修改成功！");
		} catch (Exception e) {
			logger.error(e.getMessage());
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
		String pid = request.getParameter("pid");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("xtbm_id", xtbm_id);
		map.put("id", id);
		map.put("pid", pid);
		
		//删除子级
		if(!(pid.equals("-1"))) {
			List<String> scene2List = platXTBNService.getNeScene2List();
			//判断子级有没有人再用
			boolean fs2 = scene2List.contains(id);
			if(fs2) {
				returnFailur("某台设备正在使用这个场景或子场景枚举。");//ne表中，某台设备正在使用这个小场景枚举
				return;
			}
			try {
				platXTBNService.delete(xtbm_id);
				returnSuccess("删除成功!");	
				return;
			}catch(Exception e) {
				logger.error(e.getMessage());
				returnFailur("删除失败！");
				return;
			}
		}
		
		//判断是否存在子级
		List<PlatXTBM> sonIdList = platXTBNService.findByPid(pid);
		if(!sonIdList.isEmpty()) {//有子级
			//设备表中所有应用到得场景id
			List<String> scene1List = platXTBNService.getNeScene1List();
			List<String> scene2List = platXTBNService.getNeScene2List();
			
			//判断父级有没有人再用
			boolean fs1 = scene1List.contains(id);
			if(fs1) {
				returnFailur("某台设备正在使用这个场景或子场景枚举。");//ne表中，某台设备正在使用这个大场景枚举
				return;
			}
			//判断子级有没有人再用
			for(int i =0 ;i<sonIdList.size();i++) {
				boolean fs2 = scene2List.contains(sonIdList.get(i).getId());
				if(fs2) {
					returnFailur("某台设备正在使用这个场景或子场景枚举。");//ne表中，某台设备正在使用这个小场景枚举
					return;
				}
			}
			try {
				//删父级
				platXTBNService.delete(xtbm_id);
				//删子级
				platXTBNService.delSon(id);
				returnSuccess("删除成功!");	
				return;
			}catch(Exception e) {
				logger.error(e.getMessage());
				returnFailur("删除失败！");
				return;
			}
			
		}
		//如果没有子级，直接删除
		try {
			platXTBNService.delete(xtbm_id);
			returnSuccess("删除成功!");	
		}catch(Exception e) {
			logger.error(e.getMessage());
			returnFailur("删除失败！");
		}
	}


}
