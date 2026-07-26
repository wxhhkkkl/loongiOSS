package com.plat.action.plat;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jodd.util.StringUtil;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.model.plat.Banner;
import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;
import com.plat.model.plat.BannerPageRow;
import com.plat.model.plat.PlatXTBM;
import com.plat.service.IBannerService;
import com.plat.service.IDeviceService;
import com.plat.service.IOrgUserService;
import com.plat.service.IProfitService;
import com.plat.service.plat.PlatXTBMService;
import com.plat.util.DateUtil;
import com.plat.util.FileUtil;
import com.plat.util.export.ExcelUtil;

@Controller
public class BannerAction extends BaseAction{

	@Resource
	private IBannerService bannerService; 
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private IOrgUserService orgUserService;
	
	@Resource
	private ExcelUtil excelUtil;
	@Resource
	private IProfitService profitserviceImpl;
	@Resource
	private PlatXTBMService platXTBMService;
	@Resource
	private IDeviceService deviceService;
	
	private String scene_main_imgFileName;
	private String scene_main_imgContentType;
	private File scene_main_img;
	
	
	private String u_scene_main_imgFileName;
	private String u_scene_main_imgContentType;
	private File u_scene_main_img;
	
	
	
	//日志
	Logger log = Logger.getLogger(getClass());
	
	public File getScene_main_img() {
		if(StringUtils.isNotBlank(scene_main_imgFileName)){
			File file = new File(scene_main_imgFileName);
			try {
				FileUtils.copyFile(scene_main_img, file);
			} catch (IOException e) {
				log.error(e);
			}
			if(file.exists()){
				return file;
			}
		}
		return scene_main_img;
	}

	public void setScene_main_img(File scene_main_img) {
		this.scene_main_img = scene_main_img;
	}
	public File getU_scene_main_img() {
		if(StringUtils.isNotBlank(u_scene_main_imgFileName)){
			File file = new File(u_scene_main_imgFileName);
			try {
				FileUtils.copyFile(u_scene_main_img, file);
			} catch (IOException e) {
				log.error(e);
			}
			if(file.exists()){
				return file;
			}
		}
		return u_scene_main_img;
	}

	public void setU_scene_main_img(File u_scene_main_img) {
		this.u_scene_main_img = u_scene_main_img;
	}
	
	
	public String getScene_main_imgFileName() {
		return scene_main_imgFileName;
	}

	public void setScene_main_imgFileName(String scene_main_imgFileName) {
		this.scene_main_imgFileName = scene_main_imgFileName;
	}

	

	public String getScene_main_imgContentType() {
		return scene_main_imgContentType;
	}

	public void setScene_main_imgContentType(String scene_main_imgContentType) {
		this.scene_main_imgContentType = scene_main_imgContentType;
	}

	
	
	
	public String getU_scene_main_imgFileName() {
		return u_scene_main_imgFileName;
	}

	public void setU_scene_main_imgFileName(String u_scene_main_imgFileName) {
		this.u_scene_main_imgFileName = u_scene_main_imgFileName;
	}

	public String getU_scene_main_imgContentType() {
		return u_scene_main_imgContentType;
	}

	public void setU_scene_main_imgContentType(String u_scene_main_imgContentType) {
		this.u_scene_main_imgContentType = u_scene_main_imgContentType;
	}

	/**
	 * 导出
	 */
	public void findDeviceCommendDetailByDayDC(){
			Map<String, String> map = getFindCommandPay();
		    map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = bannerService.findCommandPay(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("use_status") != null) {
					mapList.get(i).put("use_status", mapList.get(i).get("use_status").toString());
				}
				if (mapList.get(i).get("enable_status") != null) {
					mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
				}
				if(mapList.get(i).get("enable_status") != null){
					if (mapList.get(i).get("enable_status").toString().equals("0")) {
						mapList.get(i).put("status", "作废");
					}if (mapList.get(i).get("enable_status").toString().equals("1")) {
						mapList.get(i).put("status", "可用");
					}
				}
			}
			String[] columnNames = {"买家名称","组织名称","批次号","口令个数",
					"有效期","创建时间","状态","备注"};

			String[] columnFields = {"buyer_company_name","company_name","batch_no","batch_cnt","validity_period",
					"create_date","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "口令支付统计", "列表", "信息");
	}
	/** <pre>getFindCommandPay(这里用一句话描述这个方法的作用)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月6日 上午3:38:04     
	 * @return</pre>    
	 */
	private Map<String, String> getFindCommandPay() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		String passwd_val = request.getParameter("passwd_val");
		String company_id = request.getParameter("company_id");
		String batch_no = request.getParameter("batch_no");
		String enable_status = request.getParameter("enable_status");
		String use_status = request.getParameter("use_status");
		String userTel = request.getParameter("userTel");
		Map<String, String> map = new HashMap<String, String>();
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if ( StringUtils.isNotBlank(passwd_val)) {
			batch_no = bannerService.findBatchNoByPasswdVal(passwd_val);
			map.put("batch_no", batch_no);
		 }
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
			 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("company_id", company_id);
			}
		map.put("userTel", userTel);
		map.put("batch_no", batch_no);
		map.put("use_status", use_status);
		map.put("enable_status", enable_status);
		map.put("hierarchy", hierarchy);
		return map;
	}
	/**
	 * 导出详情
	 * cl  findCommandPayDetail
	 */
	public void findDetailCommendDetailByDayDC(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			String batch_no = 	request.getParameter("batch_no");
			String passwd_val = 	request.getParameter("passwd_val");
			String enable_status = request.getParameter("enable_status");
			String use_status = request.getParameter("use_status");
			String user_name = 	request.getParameter("user_name");
			String ne_no = 	request.getParameter("ne_no");
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			Map<String, String> map = new HashMap<String, String>();	
			map.put("batch_no", batch_no);
			map.put("passwd_val", passwd_val);
			map.put("use_status", use_status);
			map.put("enable_status", enable_status);
			map.put("user_name", user_name);
			map.put("ne_no", ne_no);
			map.put("hierarchy", hierarchy);
		    map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = bannerService.findCommandPayDetail(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("use_status") != null) {
					mapList.get(i).put("use_status", mapList.get(i).get("use_status").toString());
				}
				if(mapList.get(i).get("use_status") != null){
					if (mapList.get(i).get("use_status").toString().equals("0")) {
						mapList.get(i).put("status", "未用");
					}if (mapList.get(i).get("use_status").toString().equals("1")) {
						mapList.get(i).put("status", "已用");
					}
				}
			}
			String[] columnNames = {"批次号","口令码","状态",
					"使用人名称","使用人手机号","使用设备","使用时间"};

			String[] columnFields = {"batch_no","passwd_val","status","nick_name",
					"userTel","ne_no","use_date"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "口令支付详情", "列表", "信息");
	}
	/**
	 * 导出关联设备
	 * cl  findCommandPayNeRelation
	 */
	public void findNeRelationCommendDetailByDayDC(){
			HttpServletRequest request = this.getHttpServletRequest();
			String passwd_id = 	request.getParameter("passwd_id");
			String ne_no = 	request.getParameter("ne_no");
			String device_name = 	request.getParameter("device_name");
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			Map<String, String> map = new HashMap<String, String>();	
			map.put("passwd_id", passwd_id);
			map.put("ne_no", ne_no);
			map.put("device_name", device_name);
			map.put("hierarchy", hierarchy);
		    map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = bannerService.findCommandPayNeRelation(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("target_type") != null) {
					mapList.get(i).put("target_type", mapList.get(i).get("target_type").toString());
				}
				if (mapList.get(i).get("necompany_name") != null) {
					mapList.get(i).put("company_name", mapList.get(i).get("necompany_name").toString());
				}
				if(mapList.get(i).get("target_type") != null){
					if (mapList.get(i).get("target_type").toString().equals("1")) {
						mapList.get(i).put("target_type", "组织");
					}if (mapList.get(i).get("target_type").toString().equals("2")) {
						mapList.get(i).put("target_type", "设备");
					}
				}
			}
			String[] columnNames = {"适用范围","组织","设备SN","设备别名",};

			String[] columnFields = {"target_type","company_name","ne_no","device_name"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "适用范围", "列表", "信息");
	}
	
	/**
	 * 口令查询
	 */
	public void findCommandPay(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String passwd_val = request.getParameter("passwd_val");
		String company_id = request.getParameter("company_id");
		String batch_no = request.getParameter("batch_no");
		String enable_status = request.getParameter("enable_status");
		String use_status = request.getParameter("use_status");
		String userTel = request.getParameter("userTel");
		Map<String, String> map = new HashMap<String, String>();
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if ( StringUtils.isNotBlank(passwd_val)) {
			batch_no = bannerService.findBatchNoByPasswdVal(passwd_val);
			if(StringUtils.isBlank(batch_no)){
				this.returnJsonDataNoCount(thelogin);
				return;
			}
			map.put("batch_no", batch_no);
		 }
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
			 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("company_id", company_id);
			}
		map.put("userTel", userTel);
		map.put("batch_no", batch_no);
		map.put("use_status", use_status);
		map.put("enable_status", enable_status);
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findCommandPay(map);
		for (Map<String, Object> map2 : thelogin) {
			map2.put("check", true);
		}
		Integer count = bannerService.findCommandPayCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * 根据批次号查询批次详情
	 */
	public void findCommandPayDetail(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String enable_status = request.getParameter("enable_status");
		String batch_no = request.getParameter("batch_no");
		String use_status = request.getParameter("use_status");
		String passwd_val = request.getParameter("passwd_val");
		String user_name = request.getParameter("user_name");
		String ne_no = request.getParameter("ne_no");
		String userTel = request.getParameter("userTel");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("start", start);
		map.put("limit", limit);
		map.put("enable_status", enable_status);
		map.put("use_status", use_status);
		map.put("batch_no", batch_no);
		map.put("passwd_val", passwd_val);
		map.put("user_name", user_name);
		map.put("ne_no", ne_no);
		map.put("userTel", userTel);
		map.put("hierarchy", hierarchy);
		thelogin = bannerService.findCommandPayDetail(map);
		Integer count = bannerService.findCommandPayDetailCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * 根据批次号查询关联设备
	 */
	public void findCommandPayNeRelation(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String passwd_id = request.getParameter("passwd_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("ne_no", ne_no);
		map.put("passwd_id", passwd_id);
		map.put("device_name", device_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findCommandPayNeRelation(map);
		Integer count = bannerService.findCommandPayNeRelationCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * 根据批次号查询关联代理商
	 */
	public void findCommandPayCompanyRelation(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String passwd_id = request.getParameter("passwd_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("passwd_id", passwd_id);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findCommandPayCompanyRelation(map);
		Integer count = bannerService.findCommandPayCompanyRelationCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * <pre>addPromotionPasswd(创建口令批次)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月14日 下午2:50:00    
	 */
	public void addPromotionPasswd(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			String buyer_id = request.getParameter("buyer_id");
			Map<String, Object> buyerMap = orgmgrDao.loadOrginfo(buyer_id);
			String buyer_hierarchy = "";
			if(buyerMap != null){
				 Object selecthierarchyobj = buyerMap.get("hierarchy");
				 buyer_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 }
			String target_type = MapUtils.getString(map, "target_type");
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "left_company_id");
			if(!StringUtils.isNotBlank(ne_id)) {//如果前台没有选择任何设备
				if(target_type.equals("2")) {//如果新增的是设备
					StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
					String a_arrNeNo = request.getParameter("a_arrNeNo");
					String select_hierarchy="";
					Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
					 if(companymap != null){
						 Object selecthierarchyobj = companymap.get("hierarchy");
						 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
					 }
					Map<String, String> map2 = new HashMap<String, String>();
					map2.put("select_hierarchy", select_hierarchy);
					List<Map<String, Object>> neList = bannerService.findNeByCompanyHierarchy(map2);  //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
					
					List<Object> noList = new ArrayList<>();//把当前组织下的所有设备no放在集合内
					List<Object> idList = new ArrayList<>();//把当前组织下的所有设备id放在集合内
					
					for (Map<String, Object> neListmap : neList) {
						String no = MapUtils.getString(neListmap, "ne_no");
						String lm = MapUtils.getString(neListmap, "ne_id");
						noList.add(no);
						idList.add(lm);
					}
					String ids = "";
					String[] nos = replaceSpecialStr(a_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
					if(nos.length == 0) {
						super.returnFailur("添加失败,未选择设备。");
						return;
					}
					for(int i=0;i<nos.length;i++) {//前台传来的no集合跟arraylist做比较，判断是否存在，如果不存在放在buffer中，准备返回前台
						if(!noList.contains(nos[i])) {
							returnNos.append(nos[i]+',');
						}else {
							int indexOf = noList.indexOf(nos[i]);
							ids+=idList.get(indexOf)+",";
						}
					}
					String m = returnNos.toString();
					if(StringUtils.isNotBlank(m)) {
						super.returnFailur("添加失败,"+m.substring(0,m.length() - 1)+"不是当前组织下设备。");
						return;
					}else {
						ne_id = ids.substring(0,ids.length() - 1);
					}
				}
			}
			map.put("buyer_id", buyer_id);
			map.put("buyer_hierarchy", buyer_hierarchy);
			map.put("enable_status","1");
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("passwd_type","1");
			map.put("create_by", create_by);
			map.put("create_date", DateUtil.getCurrentTime());
			map.put("ne_id",ne_id);
			map.put("remark",remark);
			String msg = bannerService.addPromotionPasswd(map);
			if (msg.equals("success")) {
				super.returnSuccess("添加成功！");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>updatePromotionPasswd(修改口令)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月19日 下午3:17:18    
	 */
	public void updatePromotionPasswd(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		try {	
			map = getParameterMap(request);
			Object userIdobj = session.getAttribute("userId");
			String update_by = userIdobj != null ? userIdobj.toString() : "-1";
			String remark = request.getParameter("remark");
			map.put("remark", remark);
			map.put("update_by", update_by);
			map.put("update_date", DateUtil.getCurrentTime());
			String buyer_id = request.getParameter("buyer_id");
			String u_buyer_id = request.getParameter("u_buyer_id");
			if (StringUtils.isBlank(buyer_id)) {
				buyer_id = u_buyer_id;
			}
			Map<String, Object> buyerMap = orgmgrDao.loadOrginfo(buyer_id);
			String buyer_hierarchy = "";
			if(buyerMap != null){
				 Object selecthierarchyobj = buyerMap.get("hierarchy");
				 buyer_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 }
			String target_type = MapUtils.getString(map, "target_type");
			String ne_id = MapUtils.getString(map, "m_neId");
			String company_id = MapUtils.getString(map, "left_company_id");
			if(!StringUtils.isNotBlank(ne_id)) {//如果前台没有选择任何设备
				if(target_type.equals("2")) {//如果新增的是设备
					StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
					String a_arrNeNo = request.getParameter("m_arrNeNo");
					String select_hierarchy="";
					Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
					 if(companymap != null){
						 Object selecthierarchyobj = companymap.get("hierarchy");
						 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
					 }
					Map<String, String> map2 = new HashMap<String, String>();
					map2.put("select_hierarchy", select_hierarchy);
					List<Map<String, Object>> neList = bannerService.findNeByCompanyHierarchy(map2);  //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
					List<Object> noList = new ArrayList<>();//把当前组织下的所有设备no放在集合内
					List<Object> idList = new ArrayList<>();//把当前组织下的所有设备id放在集合内
					for (Map<String, Object> neListmap : neList) {
						String no = MapUtils.getString(neListmap, "ne_no");
						String lm = MapUtils.getString(neListmap, "ne_id");
						noList.add(no);
						idList.add(lm);
					}
					String ids = "";
					String[] nos = replaceSpecialStr(a_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
					if(nos.length == 0) {
						super.returnFailur("添加失败,未选择设备。");
						return;
					}
					for(int i=0;i<nos.length;i++) {//前台传来的no集合跟arraylist做比较，判断是否存在，如果不存在放在buffer中，准备返回前台
						if(!noList.contains(nos[i])) {
							returnNos.append(nos[i]+',');
						}else {
							int indexOf = noList.indexOf(nos[i]);
							ids+=idList.get(indexOf)+",";
						}
					}
					String m = returnNos.toString();
					if(StringUtils.isNotBlank(m)) {
						super.returnFailur("添加失败,"+m.substring(0,m.length() - 1)+"不是当前组织下设备。");
						return;
					}else {
						ne_id = ids.substring(0,ids.length() - 1);
					}
				}
			}
			map.put("buyer_id", buyer_id);
			map.put("buyer_hierarchy", buyer_hierarchy);
			map.put("ne_id",ne_id);
			String msg = bannerService.updatePromotionPasswd(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>cancellationPromotionPasswd(作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 下午1:45:18    
	 *</pre>
	 */
	public void cancellationPromotionPasswd(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		try {	
			map = getParameterMap(request);
			Object userIdobj = session.getAttribute("userId");
			String update_by = userIdobj != null ? userIdobj.toString() : "-1";
			map.put("update_by", update_by);
			map.put("update_date", DateUtil.getCurrentTime());
			String msg = bannerService.cancellationPromotionPasswd(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>distributionYearCardId(分销)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月23日 下午2:35:53     </pre>
	 */
	public void distributionPromotionPasswd(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		try {	
			map = getParameterMap(request);
			Object userIdobj = session.getAttribute("userId");
			String update_by = userIdobj != null ? userIdobj.toString() : "-1";
			map.put("update_by", update_by);
			map.put("update_date", DateUtil.getCurrentTime());
			map.put("ne_id",MapUtils.getString(map, "ne_Wid"));
			String msg = bannerService.distributionPromotionPasswd(map);
			if (msg.equals("success")) {
				super.returnSuccess("成功！");
			}else {
				super.returnFailur("失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	

    
    
    /**
	 * 查询goods列表   cl
	 */
	public void findgoodsList(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String goods_name = request.getParameter("goods_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("goods_name", goods_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findGoodsList(map);
		Integer count = bannerService.findGoodsListCut(map);
		this.returnJsonData(thelogin,count);
	}
	
	
	

	/**
	 * 查询banner列表
	 */
	public void findBannerTemplateList(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String template_name = request.getParameter("template_name");
		String enable_status = request.getParameter("enable_status");
		String ne_no = request.getParameter("ne_no");
		String company_id = request.getParameter("company_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",hierarchy);
		if (StringUtils.isNotBlank(company_id)) {
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if (companymap != null) {
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}
		}
		
		Integer count = 0;
		if(StringUtils.isNotBlank(ne_no)){//精准查询
			map.put("ne_no", ne_no);
			thelogin = bannerService.findBannerListByNe(map);
			count =thelogin.size();
			this.returnJsonData(thelogin,count);
			return;
		}
		
		map.put("enable_status", enable_status);
		map.put("template_name", template_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findBannerTemplateList(map);
		count = bannerService.findBannerTemplateListCut(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * 查询banner列表DC   cl
	 */
	public void findBannerTemplateListDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String template_name = request.getParameter("template_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("template_name", template_name);
		map.put("start", "0");
		map.put("limit", "65535"); 
		mapList = bannerService.findBannerList(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "作废");
				}if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "可用");
				}
			}
		}
		String[] columnNames = {"所属组织","模板名称","状态","备注","创建时间","创建人"};

		String[] columnFields = {"company_name","template_name","enable_status","remark","create_time","username"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "模板管理", "列表", "信息");
		
	}
	
	
	
	
	
	
	
	
    
	/**
	 * 查询banner列表
	 */
	public void findBannerList(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String banner_name = request.getParameter("banner_name");
		String enable_status = request.getParameter("enable_status");
		String ne_no = request.getParameter("ne_no");
		String company_id = request.getParameter("company_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",hierarchy);
		if (StringUtils.isNotBlank(company_id)) {
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if (companymap != null) {
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}
		}
		
		Integer count = 0;
		if(StringUtils.isNotBlank(ne_no)){//精准查询
			map.put("ne_no", ne_no);
			thelogin = bannerService.findBannerListByNe(map);
			count =thelogin.size();
			this.returnJsonData(thelogin,count);
			return;
		}
		
		map.put("enable_status", enable_status);
		map.put("banner_name", banner_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findBannerList(map);
		count = bannerService.findBannerListCut(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * 查询banner列表DC   cl
	 */
	public void findBannerListDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String banner_name = request.getParameter("banner_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("banner_name", banner_name);
		map.put("start", "0");
		map.put("limit", "65535"); 
		mapList = bannerService.findBannerList(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("banner_type") != null) {
				mapList.get(i).put("banner_type", mapList.get(i).get("banner_type").toString());
			}
			if(mapList.get(i).get("banner_type") != null){
				if (mapList.get(i).get("banner_type").toString().equals("2")) {
					mapList.get(i).put("banner_type", "年卡入口");
				}if (mapList.get(i).get("banner_type").toString().equals("1")) {
					mapList.get(i).put("banner_type", "广告");
				}
			}
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "作废");
				}if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "可用");
				}
			}
		}
		String[] columnNames = {"广告主","开始时间","结束时间","广告名称","广告类型","状态","图片路径",
				"广告链接","广告详情","创建时间","创建人"};

		String[] columnFields = {"company_name","start_date","end_date","banner_name","banner_type","enable_status","banner_img","banner_url",
				"banner_detail","create_time","username"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "素材管理", "列表", "信息");
		
	}
    
	/**
	 * 查询banner列表DC   cl
	 */
	public void findgoodsListDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String goods_name = request.getParameter("goods_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("goods_name", goods_name);
		map.put("start", "0");
		map.put("limit", "65535"); 
		mapList = bannerService.findGoodsList(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("goods_type") != null) {
				mapList.get(i).put("goods_type", mapList.get(i).get("goods_type").toString());
			}
			if(mapList.get(i).get("goods_type") != null){
				if (mapList.get(i).get("goods_type").toString().equals("2")) {
					mapList.get(i).put("goods_type", "套餐次数");
				}if (mapList.get(i).get("goods_type").toString().equals("1")) {
					mapList.get(i).put("goods_type", "年卡");
				}
			}
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "作废");
				}if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "可用");
				}
			}
		}
		String[] columnNames = {"商品名称","商品类型","状态","图片路径",
				"商品链接","商品详情","创建时间","创建人"};

		String[] columnFields = {"goods_name","goods_type","enable_status","goods_img","goods_url",
				"goods_detail","create_time","username"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "广告管理", "列表", "信息");
		
	}
    
	/**
	 * res cl
	 */
	public void findBannerRelation(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String banner_id = request.getParameter("banner_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("banner_id", banner_id);
		map.put("device_name", device_name);
		map.put("ne_no", ne_no);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findBannerRelation(map);
		Integer count = bannerService.findBannerRelationCut(map);
		this.returnJsonData(thelogin,count);
	}
    
	/**
	 * res cl
	 */
	public void findgoodsRelation(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String goods_id = request.getParameter("goods_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("goods_id", goods_id);
		map.put("device_name", device_name);
		map.put("ne_no", ne_no);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findGoodsRelation(map);
		Integer count = bannerService.findGoodsRelationCut(map);
		this.returnJsonData(thelogin,count);
	}
    
	
	/**
	 * 查询banner res列表DC   cl
	 */
	public void findBannerRelationDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String banner_id = request.getParameter("banner_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("banner_id", banner_id);
		map.put("ne_no", ne_no);
		map.put("device_name", device_name);
		map.put("start", "0");
		map.put("limit", "65535"); 
		mapList = bannerService.findBannerRelation(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("res_type") != null) {
				mapList.get(i).put("res_type", mapList.get(i).get("res_type").toString());
			}
			if(mapList.get(i).get("res_type") != null){
				if (mapList.get(i).get("res_type").toString().equals("2")) {
					mapList.get(i).put("res_type", "设备");
				}if (mapList.get(i).get("res_type").toString().equals("1")) {
					mapList.get(i).put("res_type", "组织");
				}
			}
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if (mapList.get(i).get("necompany_name") != null) {
				mapList.get(i).put("company_name", mapList.get(i).get("necompany_name").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "作废");
				}if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "可用");
				}
			}
		}
		String[] columnNames = {"适用范围类型","组织","设备SN","设备别名",
				"广告位置","状态","创建时间","创建人"};

		String[] columnFields = {"res_type","company_name","ne_no","device_name","banner_index",
				"enable_status","create_time","username"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "广告适用范围", "列表", "信息");
		
	}

	/**
	 * 查询goods res列表DC   cl
	 */
	public void findgoodsRelationDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String goods_id = request.getParameter("goods_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("goods_id", goods_id);
		map.put("ne_no", ne_no);
		map.put("device_name", device_name);
		map.put("start", "0");
		map.put("limit", "65535"); 
		mapList = bannerService.findGoodsRelation(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("res_type") != null) {
				mapList.get(i).put("res_type", mapList.get(i).get("res_type").toString());
			}
			if(mapList.get(i).get("res_type") != null){
				if (mapList.get(i).get("res_type").toString().equals("2")) {
					mapList.get(i).put("res_type", "设备");
				}if (mapList.get(i).get("res_type").toString().equals("1")) {
					mapList.get(i).put("res_type", "组织");
				}
			}
			if (mapList.get(i).get("necompany_name") != null) {
				mapList.get(i).put("company_name", mapList.get(i).get("necompany_name").toString());
			}
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "作废");
				}if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "可用");
				}
			}
		}
		String[] columnNames = {"适用范围类型","组织","设备SN","设备别名","原价","现价","最大使用数","有效天数",
				"状态","创建时间","创建人"};

		String[] columnFields = {"res_type","company_name","ne_no","device_name","original_price","price","max_use_count","valid_duration",
				"enable_status","create_time","username"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "广告适用范围", "列表", "信息");
		
	}
	
	
	
	/**
	 * addBannerMag 
	 */
	public void addBannerMag(){
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banner_name = request.getParameter("banner_name");
		String banner_url = request.getParameter("banner_url");
		String banner_detail =request.getParameter("banner_detail"); //广告描述
		String enable_status =  request.getParameter("enable_status"); //广告状态
		try {	
			
			//图片处理
			String scene_main_img_url="";
			try {
				scene_main_img_url = FileUtil.savePic(getScene_main_img());
			} catch (Exception e) {
				this.returnFailur(e.getMessage());
				log.error(e);
				return;
			}
			
			Object hierarchyobj = session.getAttribute("hierarchy"); 
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			map.put("company_id",u_company_id);
			map.put("hierarchy",hierarchy);
			String company_id = request.getParameter("left_company_id");
			Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
			if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 map.put("banner_hierarchy",selecthierarchyobj!= null ? selecthierarchyobj.toString() : "");
			}else{
				log.error("未找到机构id="+company_id);
				super.returnFailur("未找到机构id="+company_id);
			}
			map.put("banner_company_id",company_id);
			
			//开始时间
			String start_time = request.getParameter("start_date");
			//结束时间
			String end_time = request.getParameter("end_date");
			map.put("start_date", start_time);
			map.put("end_date", end_time);
			
			map.put("banner_img", scene_main_img_url);
			map.put("banner_name", banner_name);
			map.put("banner_url", banner_url);
			map.put("banner_detail", banner_detail);
			map.put("enable_status", enable_status); 
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map.put("create_user", create_by);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("remark",remark);
			map.put("banner_type","1");
			String msg = bannerService.addBannerMag(map);
			if (msg.equals("success")) {
				super.returnSuccess("添加成功！");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			log.error(e);
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * addgoodsMag  商品添加
	 */
	public void addgoodsMag(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String goods_name = request.getParameter("goods_name");
		String goods_url = request.getParameter("goods_url");
		String a_arrNeId = request.getParameter("ne_Wid");
		String original_price = request.getParameter("original_price");
		String price = request.getParameter("price");
		String goods_detail =request.getParameter("goods_detail");//广告描述
		String max_use_count = request.getParameter("max_use_count");
		String valid_duration = request.getParameter("valid_duration");
		String goods_type = request.getParameter("goods_type"); //广告类型
		String res_type = request.getParameter("res_type"); //设备&组织
		//String goods_index = request.getParameter("goods_index"); //广告位置描述
		String enable_status = request.getParameter("enable_status"); //广告状态
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			
			map = getParameterMap(request);
			//图片处理
			String scene_main_img_url="";
			try {
				scene_main_img_url = FileUtil.savePic(getScene_main_img());
			} catch (Exception e) {
				this.returnFailur(e.getMessage());
				return;
			}
			//getString map
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "left_company_id");
			map.put("goods_img", scene_main_img_url);
			map.put("goods_name", goods_name);
			map.put("goods_url", goods_url);
			map.put("goods_type", goods_type);
			map.put("goods_detail", goods_detail);
		//	map.put("goods_index", goods_index);
			map.put("enable_status", enable_status); 
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("create_user", create_by);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("ne_id",ne_id);
			map.put("remark",remark);
			map.put("res_type",res_type);
			map.put("valid_duration",valid_duration);
			map.put("max_use_count",max_use_count);
			map.put("price",price);
			map.put("original_price",original_price);
			String goodsId = bannerService.findByGoodsNextId(map);
			map.put("goods_id",goodsId);
			String msg = bannerService.addGoodsMag(map);
			String b_arrNeNo = request.getParameter("b_arrNeNo");
			String[] noids = replaceSpecialStr(b_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if (res_type.equals("2")) {
				for(int i=0; i<noids.length; i++){
					String neno = noids[i];
					String idss = bannerService.selNeId(neno);
					if (idss == null) {
					 Map<String,String> map1 = new HashMap<>();
					 map1.put("goods_id",goodsId);
					 String msg1 = profitserviceImpl.delGoodsById(map1);
						super.returnFailur("设备SN有误");
						return;
					}
					map.put("res_id", idss);
					String neHierarchy = bannerService.selNeHierarchy(idss);
					map.put("hierarchy", neHierarchy);
					Integer mss = bannerService.addGoodsRes(map);
					if (mss<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
			}else{
				String coHierarchy = bannerService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				Integer mss = bannerService.addGoodsRes(map);
				if (mss<0) {
					super.returnFailur("添加失败");
					return;
				}
			}
			if (msg.equals("success")) {
				super.returnSuccess("添加成功！");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	
	/**
	 * updBannerMag  修改
	 * 
	 */
	public void updBannerMag(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banner_name = request.getParameter("banner_name");
		String banner_url = request.getParameter("banner_url");
		String banner_id = request.getParameter("banner_id");
		
		String banner_detail = request.getParameter("banner_detail"); //广告描述
		String enable_status = request.getParameter("enable_status"); //广告状态
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			
			
			//图片处理
			String scene_main_img_url="";
			try {
				scene_main_img_url = FileUtil.savePic(getU_scene_main_img());
			} catch (Exception e) {
				this.returnFailur(e.getMessage());
				return;
			}
			
			//**
			map.put("banner_img", scene_main_img_url);
			map.put("banner_name", banner_name);
			map.put("banner_url", banner_url);
			map.put("banner_detail", banner_detail);
			map.put("enable_status", enable_status); 
			String banner_company_id = request.getParameter("banner_company_id");
			if(StringUtils.isNotBlank(banner_company_id)){
				Map<String, Object> companymap = orgmgrDao.loadOrginfo(banner_company_id);
				if(companymap != null){
					 Object selecthierarchyobj = companymap.get("hierarchy");
					 map.put("banner_hierarchy",selecthierarchyobj!= null ? selecthierarchyobj.toString() : "");
				}else{
					log.error("未找到机构id="+banner_company_id);
					super.returnFailur("未找到机构id="+banner_company_id);
					return;
				}
				map.put("banner_company_id",banner_company_id);
			}
			map.put("update_user", create_by);
			map.put("update_time", DateUtil.getCurrentTime());
			map.put("remark",remark);
			map.put("start_date", request.getParameter("start_date"));
			map.put("end_date", request.getParameter("end_date"));
			map.put("banner_id",banner_id);
			String msg = bannerService.updBannerMag(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e);
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * updgoodsMag  修改商品
	 * 
	 */
	public void updgoodsMag(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String goods_name = request.getParameter("goods_name");
		String goods_url = request.getParameter("goods_url");
		String goods_id = request.getParameter("goods_id");
		String goods_type = request.getParameter("goods_type"); //广告类型
		String res_type =  request.getParameter("res_type"); //设备&组织
		String goods_detail =  request.getParameter("goods_detail"); //广告描述
		//String goods_index =  request.getParameter("goods_index"); //广告位置描述
		String enable_status =  request.getParameter("enable_status"); //广告状态
		if (goods_type.startsWith("套餐")) {
			goods_type = "2";
		}
		if (goods_type.startsWith("年卡")) {
			goods_type = "1";
		}
		if (goods_type == null || goods_type == "") {
			goods_type =request.getParameter("U_u_goods_type"); //广告类型
		}
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			
			map = getParameterMap(request);
			//图片处理
			String scene_main_img_url="";
			try {
				scene_main_img_url = FileUtil.savePic(getU_scene_main_img());
			} catch (Exception e) {
				this.returnFailur(e.getMessage());
				return;
			}
			
			//**
			String ne_id = MapUtils.getString(map, "ne_id");
			if (scene_main_img_url != "") {
				map.put("goods_img", scene_main_img_url);
			}
			map.put("goods_name", goods_name);
			map.put("goods_url", goods_url);
			map.put("goods_type", goods_type);
			map.put("goods_detail", goods_detail);
		//	map.put("goods_index", goods_index);
			map.put("enable_status", enable_status); 
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("update_user", create_by);
			map.put("update_time", DateUtil.getCurrentTime());
			map.put("ne_id",ne_id);
			map.put("remark",remark);
			map.put("res_type",res_type);
			map.put("goods_id",goods_id);
			String msg = bannerService.updGoodsMag(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	/**
	 *  
	 * 创建人：CL 
	 * updBannerRes addBannerRes  
	 */
	public void addBannerRes(){
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banner_id = request.getParameter("banner_id");
		String banner_index = request.getParameter("banner_index");
	
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
//			map = getParameterMap(request);
			String res_type = request.getParameter("res_type");
			String enable_status = request.getParameter("enable_status");
			String ne_id = request.getParameter("ne_id");
			String company_id = request.getParameter("left_company_id");
			String r_arrNeNo = request.getParameter("r_arrNeNo");
			map.put("r_arrNeNo", r_arrNeNo);
			map.put("company_id",company_id);
			map.put("create_user", create_by);
			map.put("res_type", res_type);
			map.put("banner_id", banner_id);
			map.put("banner_index", banner_index);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("remark",remark);
			String banner_page1 = request.getParameter("banner_page1");
			String banner_page101 = request.getParameter("banner_page101");
			String banner_page102 = request.getParameter("banner_page102");
			String banner_page103 = request.getParameter("banner_page103");
			if(addBannerRes(banner_page1, map, "1") && addBannerRes(banner_page101, map, "101") && addBannerRes(banner_page102, map, "102")&& addBannerRes(banner_page103, map, "103")){
				super.returnSuccess("添加成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	private boolean addBannerRes(String banner_page,Map<String,String> map,String pageValue){
		if("on".equals(banner_page)){
			map.put("banner_page", pageValue);
			String msg = bannerService.addBannerRes(map);
			if(StringUtils.isNotBlank(msg)){
				super.returnFailur("添加失败:"+msg);
				return false;
			}
		}
		return true;
	}
	
	/**
	 *  
	 * 创建人：CL 
	 * updBannerRes addBannerRes  
	 */
	public void addgoodsRes(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String goods_id = request.getParameter("goods_id");
	//	String goods_index = request.getParameter("goods_index");
		String original_price = request.getParameter("original_price");
		String price = request.getParameter("price");
		String max_use_count = request.getParameter("max_use_count");
		String valid_duration = request.getParameter("valid_duration");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			String res_type = MapUtils.getString(map, "res_type");
			String enable_status = MapUtils.getString(map, "enable_status");
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "left_company_id");
			String a_arrNeId = request.getParameter("ne_Wid");
			String[] noids = replaceSpecialStr(a_arrNeId).trim().replace("。",",").replace("，",",").split(",");
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("create_user", create_by);
			map.put("res_type", res_type);
			map.put("goods_id", goods_id);
			map.put("original_price", original_price);
			map.put("price", price);
			map.put("max_use_count", max_use_count);
			map.put("valid_duration", valid_duration);
		//	map.put("goods_index", goods_index);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("remark",remark);
			Integer msg = 0 ;
		//	String[] ne_ids = replaceSpecialStr(ne_id).trim().replace("。",",").replace("，",",").split(",");
			String r_arrNeNo = request.getParameter("r_arrNeNo");
			String[] nenoids = replaceSpecialStr(r_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if (res_type.equals("2")) {
				for(int i=0; i<nenoids.length; i++){
					String neno = nenoids[i];
					String idss = bannerService.selNeId(neno);
					if (idss == null) {
						super.returnFailur("设备SN有误");
						return;
					}
					map.put("res_id", idss);
					String neHierarchy = bannerService.selNeHierarchy(idss);
					map.put("hierarchy", neHierarchy);
					msg = bannerService.addGoodsRes(map);
					if (msg<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
			}else{
				String coHierarchy = bannerService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				msg = bannerService.addGoodsRes(map);
				if (msg<0) {
					super.returnFailur("添加失败");
					return;
				}
			}
			if (msg > 0) {
				super.returnSuccess("添加成功！");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 *  
	 * 创建人：CL 
	 * updBannerRes   
	 */
	public void updBannerRes(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banner_id = request.getParameter("banner_id");
		String banner_res_id = request.getParameter("banner_res_id");
		String banner_index = request.getParameter("banner_index");
		String res_type =request.getParameter("res_type");
		String enable_status = request.getParameter("enable_status");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "left_company_id");
			String a_arrNeId = request.getParameter("ne_Wid");
			String[] noids = replaceSpecialStr(a_arrNeId).trim().replace("。",",").replace("，",",").split(",");
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("update_user", create_by);
			map.put("banner_id", banner_id);
			map.put("banner_res_id", banner_res_id);
			map.put("banner_index", banner_index);
			map.put("update_time", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("remark",remark);
			Integer msg = 0 ;
			msg = bannerService.updBannerRes(map);
			if (msg > 0) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	
	/**
	 *  
	 * 创建人：CL 
	 * updBannerRes   
	 */
	public void updgoodsRes(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String goods_id = request.getParameter("goods_id");
		String goods_res_id = request.getParameter("goods_res_id");
//		String goods_index = request.getParameter("goods_index");
		String original_price = request.getParameter("original_price");
		String price = request.getParameter("price");
		String max_use_count = request.getParameter("max_use_count");
		String valid_duration = request.getParameter("valid_duration");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			String res_type = MapUtils.getString(map, "res_type");
			String enable_status = MapUtils.getString(map, "enable_status");
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "left_company_id");
			String a_arrNeId = request.getParameter("ne_Wid");
			String[] noids = replaceSpecialStr(a_arrNeId).trim().replace("。",",").replace("，",",").split(",");
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("update_user", create_by);
			map.put("res_type", res_type);
			map.put("goods_id", goods_id);
			map.put("goods_res_id", goods_res_id);
		//	map.put("goods_index", goods_index);
			map.put("update_time", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("price",price);
			map.put("original_price",original_price);
			map.put("max_use_count",max_use_count);
			map.put("valid_duration",valid_duration);
			map.put("remark",remark);
			Integer msg = 0 ;
			msg = bannerService.updGoodsRes(map);
			if (msg > 0) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
    
	public void findNeByCompanyId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id  = request.getParameter("companyId");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		Map<String, String> map = new HashMap<String, String>();
		map.put("select_hierarchy", select_hierarchy);
		
		List<Map<String, Object>> snList=null;
		try {
			snList = this.bannerService.findNeByCompanyHierarchy(map);
			if(snList.size()<=0) {
				List<Map<String , Object>> list = new ArrayList<>();
				Map<String, Object> m = new HashMap<>();
				m.put("ne_id"," ");
				m.put("ne_no", "当前组织无设备");
				list.add(m);
				this.returnJsonDataNoCount(list);
			}else {
				this.returnJsonDataNoCount(snList);
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
	}
	
	
	
	
	/**
	 * <pre>findTargerTypeByPasswd(根据批次id查询target_type)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月11日 上午9:39:35     </pre>
	 */
	public void findTargerTypeByPasswd(){
		HttpServletRequest request = this.getHttpServletRequest();
		String passwd_id  = request.getParameter("passwd_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("passwd_id", passwd_id);
		try {
			String target_type = this.bannerService.findTargerTypeByPasswd(map);
			super.returnSuccess(target_type);
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	
	public static String replaceSpecialStr(String str) {
        String repl = "";
        if (str!=null) {
            Pattern p = Pattern.compile("\\s*|\t|\r|\n");
            Matcher m = p.matcher(str);
            repl = m.replaceAll("");
        }
        return repl;
    }
	
	public void findGoodsList(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String goods_name = request.getParameter("goods_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("goods_name", goods_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findGoodsList(map);
		Integer count = bannerService.findGoodsListCut(map);
		this.returnJsonData(thelogin,count);
	}
	public void findGoodsListDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  mapList = new ArrayList<>();
		String goods_name = request.getParameter("goods_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("goods_name", goods_name);
		map.put("start", "0");
		map.put("limit", "65535"); 
		mapList = bannerService.findGoodsList(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("goods_type") != null) {
				mapList.get(i).put("goods_type", mapList.get(i).get("goods_type").toString());
			}
			if(mapList.get(i).get("goods_type") != null){
				if (mapList.get(i).get("goods_type").toString().equals("0")) {
					mapList.get(i).put("goods_type", "广告");
				}if (mapList.get(i).get("goods_type").toString().equals("1")) {
					mapList.get(i).put("goods_type", "年卡");
				}
			}
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "下架");
				}if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "上架");
				}
			}
		}
		String[] columnNames = {"商品名称","商品类型","状态","图片路径",
				"商品描述","商品链接","创建人"};

		String[] columnFields = {"goods_name","goods_type","enable_status","goods_img","remark",
				"goods_url","create_user"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "商品管理详情", "列表", "信息");
	}
	
	
	public void updGoodsEnableStatus(){
		HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String goods_id = request.getParameter("goods_id");
        String enable_status = request.getParameter("enable_status");
        Map<String,String> map = new HashMap<>();
        map.put("goods_id",goods_id);
        map.put("enable_status",enable_status);
        map.put("update_user",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_time",time);
        String msg = bannerService.updGoodsEnableStatus(map);
        this.returnSuccess(msg);
	}
	
	
	public void findLeaseNeByCompanyId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id  = request.getParameter("companyId");
		String order_type  = request.getParameter("order_type");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		Map<String, String> map = new HashMap<String, String>();
		map.put("select_hierarchy", select_hierarchy);
		map.put("rent_status", "1,2");
		List<Map<String, Object>> snList=null;
		try {
			snList = this.bannerService.findLeaseNeByCompanyId(map);
			if(snList.size()<=0) {
				List<Map<String , Object>> list = new ArrayList<>();
				Map<String, Object> m = new HashMap<>();
				m.put("ne_id"," ");
				m.put("ne_no", "当前组织无待租赁设备");
				list.add(m);
				this.returnJsonDataNoCount(list);
			}else {
				this.returnJsonDataNoCount(snList);
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
	}
	/**
     *   广告 -
     *   状态开关 cl
     */
    public void updEnableStatus(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String id = request.getParameter("id");
        String enable_status = request.getParameter("enable_status");
        Map<String,String> map = new HashMap<>();
        String table = StringUtils.isBlank(request.getParameter("table"))?"banner":request.getParameter("table");
        String idName = "banner_id";
        if("banner_template".equals(table)){
        	idName = "template_id";
        }else if("banner_template_res".equals(table)){
        	idName = "template_res_id";
        }
        map.put(idName,id);
        map.put("table_name",table);
        map.put("enable_status",enable_status);
        map.put("update_user",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_time",time);
        String msg = bannerService.updEnableStatus(map);
        this.returnSuccess(msg);
    }
    
    /**
     *   广告 -
     *   状态开关 cl
     */
    public void updCommonEnableStatus(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String id = request.getParameter("id");
        String enable_status = request.getParameter("enable_status");
        Map<String,String> map = new HashMap<>();
        String table = request.getParameter("table");
        String idName = "banner_id";
        if("banner_template".equals(table)){
        	idName = "template_id";
        }else if("banner_template_res".equals(table)){
        	idName = "template_res_id";
        }
        map.put(idName,id);
        map.put("table_name",table);
        map.put("enable_status",enable_status);
        map.put("update_by",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_date",time);
        String msg = bannerService.updCommonEnableStatus(map);
        this.returnSuccess(msg);
    }
    
    /**
     *   状态开关 cl
     */
    public void updTemplateEnableStatus(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String template_id = request.getParameter("template_id");
        String enable_status = request.getParameter("enable_status");
        Map<String,String> map = new HashMap<>();
        map.put("template_id",template_id);
        map.put("enable_status",enable_status);
        map.put("update_by",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_date",time);
        String msg = bannerService.updTemplateEnableStatus(map);
        this.returnSuccess(msg);
    }
    /**
     *   广告 -
     *   删除广告及策略 cl
     */
    public void delBannerById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String banner_id = request.getParameter("banner_id");
        Map<String,String> map = new HashMap<>();
        map.put("banner_id",banner_id);
        map.put("update_user",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_time",time);
        String msg = bannerService.delBannerById(map);
        this.returnSuccess(msg);
    }
    /**
     *   广告 -
     *   删除广告及策略 cl
     */
    public void delBannerTemplateResById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String template_res_id = request.getParameter("template_res_id");
        Map<String,String> map = new HashMap<>();
        map.put("template_res_id",template_res_id);
        map.put("update_by",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_date",time);
        String msg = bannerService.delBannerTemplateResById(map);
        this.returnSuccess(msg);
    }
    /**
     *   广告 -
     *   删除广告及策略 cl
     */
    public void delBannerTemplateById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String template_id = request.getParameter("template_id");
        Map<String,String> map = new HashMap<>();
        map.put("template_id",template_id);
        map.put("update_by",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_date",time);
        String msg = bannerService.delBannerTemplateById(map);
        this.returnSuccess(msg);
    }
    /**
     * 获取所有指标
     * @return
     */
    private Map<Integer,List<Map<String,Object>>> dealTargets(){
    	String keyStr = "banner_page";
    	try {
			List<Map<String,Object>> targetList = bannerService.findAllTargets();
			return list2Map(targetList,keyStr);
		} catch (Exception e) {
			log.error(e);
		}
    	return null;
    }

	private Map<Integer,List<Map<String,Object>>> list2Map(List<Map<String, Object>> list,String keyStr) {
		Map<Integer,List<Map<String,Object>>> map = new HashMap<Integer,List<Map<String,Object>>>();
		if(list!=null && list.size()>0){
			for(Map<String,Object> one:list){
				Integer key = Integer.valueOf(one.get(keyStr).toString());
				List<Map<String,Object>> value = map.get(key);
				if(value==null){
					value = new ArrayList<Map<String,Object>>();
					map.put(key, value);
				}
				value.add(one);
			}
		}
		return map;
	}
    
    public void initTemplatePage() {
		HttpServletRequest request = this.getHttpServletRequest();
//		String company_id  = request.getParameter("companyId");
		List<PlatXTBM> platXtbmList = getAllXtbmPages();
		List<Map<String, Object>> list= new ArrayList<Map<String,Object>>();
		if(platXtbmList==null||platXtbmList.size()==0){
			this.returnJsonDataNoCount(list);
			return;
		}
		Map<Integer,List<Map<String,Object>>> targetsMap = dealTargets();
		for(int i=0;i<platXtbmList.size();i++){
			PlatXTBM one = platXtbmList.get(i);
			Integer oneId = one.getId();
			Map<String,Object> map = new HashMap<String,Object>();
			map.put("page_id", oneId);
			map.put("page_name", one.getName());
			List<Map<String,Object>> targetList = targetsMap.get(oneId);
			map.put("target_list", targetList);
			list.add(map);
		}
		this.returnJsonDataNoCount(list);
	}

	private List<PlatXTBM> getAllXtbmPages() {
		PlatXTBM param = new PlatXTBM();
		param.setGroupId("BANNER_PAGE");
		param.setValid(1);
		List<PlatXTBM> platXtbmList = platXTBMService.findPlatXTBM(param);
		return platXtbmList;
	}
    
    public void addBannerTemplatePage(){
    	HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userId = session.getAttribute("userId");
		String user_id = userId != null ? userId.toString() : "";
		
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
//		String template_id = request.getParameter("template_id");
		String company_id = request.getParameter("company_id");
		if(StringUtil.isNotBlank(company_id)){
			Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
			if(companymap != null){
				Object selecthierarchyobj = companymap.get("hierarchy");
				hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			}
		}else{
			company_id = u_company_id;
		}
		Map<String, Object> requestMap = super.getParameterMap(request);
		
		requestMap.put("res_type", 1);
		requestMap.put("res_id", company_id);
		requestMap.put("hierarchy", hierarchy);
		requestMap.put("create_by", user_id);
		requestMap.put("create_date", DateUtil.getCurrentTime());
		
		 String msg="";
		try {
			msg = bannerService.addBannerTemplatePage(requestMap);
			if(StringUtils.isNotBlank(msg)){
				 this.returnFailur(msg);
				 return;
			}
			  this.returnSuccess("成功");
		} catch (Exception e) {
			log.error(e);
			 this.returnFailur(e.getMessage());
		}
    }
    
    
    public void initTemplateReview(){
    	HttpServletRequest request = this.getHttpServletRequest();
		String template_id  = request.getParameter("template_id");
		List<BannerPage> list= new ArrayList<BannerPage>();
		Map<String,String> tmap = new HashMap<String,String>();
		tmap.put("template_id", template_id);
		List<Map<String, Object>>  btPageList = bannerService.getBannerTemplatePage(tmap);
		if(btPageList==null || btPageList.size()==0){
			this.returnJsonDataNoCount(list);
			return;
		}
		list = bannerService.getBannerPage(tmap);
		//初始化
		Map<Integer, BannerPage> pageTypeMap = dealBannerPage(list);
		
		Map<Integer,List<Map<String,Object>>> targetsMap = dealTargets();
		
		Map<Integer, BannerPageCell> bannerMap = getAllBannerList();
		Map<String,BannerPageRow> btRowMap = new HashMap<String,BannerPageRow>();
		for(int i=0;i<btPageList.size();i++){
			Map<String, Object> btPage = btPageList.get(i);
			String template_page_idStr = btPage.get("template_page_id").toString();
			Integer template_page_id = Integer.valueOf(template_page_idStr);
			Integer banner_page =  Integer.valueOf(btPage.get("banner_page").toString());
			
			BannerPage page = pageTypeMap.get(banner_page);
			if(page==null){
				continue;
			}
			List<BannerPageRow> pageRowList = page.getRowList();
			if(banner_page<300){//页面
				if(btPage.get("banner_id")==null){
					continue;
				}
				String banner_id =  btPage.get("banner_id").toString();
				if(StringUtils.isBlank(banner_id)){
					continue;
				}
				BannerPageCell banner = bannerMap.get(Integer.valueOf(banner_id));
				if(banner==null){
					continue;
				}
				String id = "page-"+banner_page;
				BannerPageRow bpRow = btRowMap.get(id);
				if(bpRow==null){
					bpRow = new BannerPageRow();
					bpRow.setId(id);
					bpRow.setName("");
					btRowMap.put(id, bpRow);
					pageRowList.add(bpRow);
				}
				List<BannerPageCell> cellList = bpRow.getCellList();
				BannerPageCell cell = banner.clone();
				if(btPage.get("banner_index")!=null){
					Integer banner_index =  Integer.valueOf(btPage.get("banner_index").toString());
					cell.setBanner_index(banner_index);
				}
				cellList.add(cell);
			}else{
				Map<String,String> mmap = new HashMap<String,String>();
				mmap.put("template_page_id", template_page_idStr);
				List<Map<String, Object>> metricList = bannerService.getBannerTemplateMetric(mmap);
				if(metricList==null || metricList.size()==0){
					continue;
				}
				for(Map<String, Object> metric:metricList){
					String metric_banner_id =  metric.get("banner_id").toString();
					if(StringUtils.isBlank(metric_banner_id)){
						continue;
					}
					BannerPageCell bannerObj = bannerMap.get(Integer.valueOf(metric_banner_id));
					if(bannerObj==null){
						continue;
					}
					
					
					String metric_id = metric.get("metric_id").toString();
					String metric_name = metric.get("metric_name").toString();
					
					String id = "page-"+template_page_id+"-"+metric_id;
					BannerPageRow bpRow = btRowMap.get(id);
					if(bpRow==null){
						bpRow = new BannerPageRow();
						bpRow.setId(id);
						bpRow.setName(metric_name);
						btRowMap.put(id, bpRow);
						pageRowList.add(bpRow);
					}
					BannerPageCell cell = bannerObj.clone();
					if(metric.get("banner_index")!=null){
						String metric_banner_index = metric.get("banner_index").toString();
						cell.setBanner_index(Integer.valueOf(metric_banner_index));
					}
					bpRow.getCellList().add(cell);
				}
			}
		}
		
		this.returnJsonDataNoCount(list);
    }

	private Map<Integer, BannerPageCell> getAllBannerList() {
		List<BannerPageCell> bannerList = bannerService.findBanners(new HashMap<String,String>());
		
		Map<Integer, BannerPageCell> bannerMap = new HashMap<Integer, BannerPageCell>();
		for (BannerPageCell oneMap : bannerList) {
			bannerMap.put(oneMap.getBanner_id(),oneMap);
		}
		return bannerMap;
	}

	private Map<String, Map<String,Object>> getPageType() {
		List<PlatXTBM> platXtbmList = getAllXtbmPages();
		Map<String,Map<String,Object>> pageTypeMap = new HashMap<String,Map<String,Object>>();
		if(platXtbmList==null||platXtbmList.size()==0){
			return pageTypeMap;
		}
		for(int i=0;i<platXtbmList.size();i++){
			PlatXTBM one = platXtbmList.get(i);
			Integer oneId = one.getId();
			Map<String,Object> map = new HashMap<String,Object>();
			map.put("page_id", oneId);
			map.put("page_name", one.getName());
			pageTypeMap.put(String.valueOf(oneId), map);
		}
		return pageTypeMap;
	}
	
	private Map<Integer,BannerPage> dealBannerPage(List<BannerPage> pagelist) {
		Map<Integer,BannerPage> pageTypeMap = new HashMap<Integer,BannerPage>();
		if(pagelist==null||pagelist.size()==0){
			return pageTypeMap;
		}
		for(int i=0;i<pagelist.size();i++){
			BannerPage one = pagelist.get(i);
			pageTypeMap.put(one.getPageId(), one);
		}
		return pageTypeMap;
	}
    
    public void getTemplatePageInfo(){
    	HttpServletRequest request = this.getHttpServletRequest();
		String template_id  = request.getParameter("template_id");
		List<Map<String, Object>> list= new ArrayList<Map<String,Object>>();
		Map<String,String> tmap = new HashMap<String,String>();
		tmap.put("template_id", template_id);
		List<Map<String, Object>>  btPageList = bannerService.getBannerTemplatePage(tmap);
		if(btPageList==null || btPageList.size()==0){
			this.returnJsonDataNoCount(list);
			return;
		}
		for(int i=0;i<btPageList.size();i++){
			Map<String, Object> btPage = btPageList.get(i);
			String template_page_idStr = btPage.get("template_page_id").toString();
			Integer template_page_id = Integer.valueOf(template_page_idStr);
			String banner_page =  btPage.get("banner_page").toString();
			String banner_index =  btPage.get("banner_index").toString();
			String banner_id =  btPage.get("banner_id").toString();
			if(template_page_id<300){//页面
			}
		}
		
		this.returnJsonDataNoCount(list);
    }
 
	public void findBannerTemplateRes(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String banner_id = request.getParameter("banner_id");
		String ne_no = request.getParameter("ne_no");
		String company_id = request.getParameter("company_id");
		Map<String, String> map = new HashMap<String, String>();
		String isQueryChildren = request.getParameter("isQueryChildren")==null?"1":request.getParameter("isQueryChildren");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		} else {
			map.put("company_id", company_id);
		}
		String template_name = request.getParameter("template_name");
		map.put("hierarchy", hierarchy);
		map.put("banner_id", banner_id);
		map.put("template_name", template_name);
		map.put("ne_no", ne_no);
		Integer count = 0;
		if(StringUtils.isNotBlank(ne_no)){//精准查询
			map.put("ne_no", ne_no);
			Map<String, Object> neMap = deviceService.findNeByNeNo(map);
			if(neMap==null){
				log.info("未找到设备，ne_no="+ne_no);
				this.returnJsonData(thelogin,count);
				return;
			}
			String ne_hierarchy = neMap.get("hierarchy").toString();
			map.put("ne_hierarchy", ne_hierarchy);
		}
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerService.findBannerTemplateRes(map);
		count = bannerService.findBannerTemplateResCut(map);
		this.returnJsonData(thelogin,count);
	}	
    
	public void addBannerTemplateRes(){
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String template_id = request.getParameter("template_id");
	
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
//			map = getParameterMap(request);
			String res_type = request.getParameter("res_type");
			String enable_status = request.getParameter("enable_status");
			String ne_id = request.getParameter("ne_id");
			String company_id = request.getParameter("company_id");
			String a_arrNeNo = request.getParameter("a_arrNeNo");
			map.put("a_arrNeNo", a_arrNeNo);
			map.put("company_id",company_id);
			map.put("create_by", create_by);
			map.put("res_type", res_type);
			map.put("template_id", template_id);
			map.put("create_date", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("remark",remark);
			String msg = bannerService.addBannerTemplateRes(map);
			if(StringUtils.isNotBlank(msg)){
				super.returnFailur("添加失败:"+msg);
			}else{
				super.returnSuccess("添加成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	 public void initTemplateEdit(){
	    	HttpServletRequest request = this.getHttpServletRequest();
			String template_id  = request.getParameter("template_id");
			List<BannerPage> retList= new ArrayList<BannerPage>();
			Map<String,String> tmap = new HashMap<String,String>();
			tmap.put("template_id", template_id);
			//根据模板id查询已有的page
			List<Map<String, Object>>  btPageList = bannerService.getBannerTemplatePage(tmap);
			if(btPageList==null || btPageList.size()==0){
				this.returnJsonDataNoCount(retList);
				return;
			}
			//全量指标
			Map<Integer,List<Map<String,Object>>> targetsMap = dealTargets();
			//已有的distinct
			List<BannerPage> list = bannerService.getBannerPage(tmap);
			//初始化
			Map<Integer, BannerPage> pageTypeMap = dealBannerPage(list);
			//全量page
			List<PlatXTBM> platXtbmList = getAllXtbmPages();
			//所有单元格集合
			Map<String, BannerPageCell> allCellMap = new HashMap<String,BannerPageCell>();
			for(PlatXTBM px:platXtbmList){
				Integer id = px.getId();//page的类型id
				String name = px.getName();
				BannerPage bp = pageTypeMap.get(id);
				if(bp==null){
					bp = new BannerPage(id,name);
				}
				List<BannerPageRow> rowList = bp.getRowList();//行集合
				//有没有指标
				List<Map<String,Object>> targetList = targetsMap.get(id);
				BannerPageRow bpr = null;
				if(targetList==null){//页面
					String bprowName = "";
					String bprowId = "page-"+id;
					bpr = initBannerPageRow(id,allCellMap, bprowName, bprowId);
					rowList.add(bpr);
				}else{//指标
					for(int rowIndex =0;rowIndex<targetList.size();rowIndex++){
						Map<String,Object> oneTarget = targetList.get(rowIndex);//一个指标
						String metric_idStr = oneTarget.get("metric_id").toString();
						String bprowName = oneTarget.get("metric_name").toString();//指标名
						String bprowId = "page-"+id+"-"+metric_idStr;
						bpr = initBannerPageRow(id,allCellMap, bprowName, bprowId);
						rowList.add(bpr);
					}
				}
				retList.add(bp);
			}
			
			//全量 banner
			Map<Integer, BannerPageCell> bannerMap = getAllBannerList();
			Map<String,BannerPageRow> btRowMap = new HashMap<String,BannerPageRow>();
			//遍历已有page
			for(int i=0;i<btPageList.size();i++){
				Map<String, Object> btPage = btPageList.get(i);
				String template_page_idStr = btPage.get("template_page_id").toString();
				Integer template_page_id = Integer.valueOf(template_page_idStr);//主键
				Integer banner_page =  Integer.valueOf(btPage.get("banner_page").toString());//页面类型
				BannerPage page = pageTypeMap.get(banner_page);
				if(page==null){
					continue;
				}
				List<BannerPageRow> pageRowList = page.getRowList();//空的rowList，一行
				if(banner_page<300){//页面
					String banner_index = "";
					if(btPage.get("banner_index")!=null){
						banner_index = btPage.get("banner_index").toString();
					}else{
						log.error("banner_template_page垃圾数据[无banner_index]：template_page_id="+template_page_idStr);
						continue;
					}
					String id = "page-"+banner_page;
					BannerPageCell bpc=allCellMap.get(id+"-"+banner_index);
					if(bpc==null){
						continue;
					}
					bpc.setTable_id(template_page_id+"");//主键
					
					
					if(btPage.get("banner_id")==null){//就没有吧
						continue;
					}
					String banner_id =  btPage.get("banner_id").toString();
					Banner banner = bannerMap.get(Integer.valueOf(banner_id));
					if(banner==null){
						continue;
					}
					bpc.cloneBanner(banner);
				}else{
					Map<String,String> mmap = new HashMap<String,String>();
					mmap.put("template_page_id", template_page_idStr);
					List<Map<String, Object>> metricList = bannerService.getBannerTemplateMetric(mmap);
					if(metricList==null || metricList.size()==0){
						continue;
					}
					for(Map<String, Object> metric:metricList){
						Integer template_metric_id=Integer.valueOf(metric.get("template_metric_id").toString());
						String metric_id = metric.get("metric_id").toString();
						String metric_banner_index = "";
						String id = "page-"+banner_page+"-"+metric_id;
						if(metric.get("banner_index")!=null){
							metric_banner_index = metric.get("banner_index").toString();
						}
						BannerPageCell bpc=allCellMap.get(id+"-"+metric_banner_index);
						if(bpc==null){
							continue;
						}
						bpc.setTable_id(template_metric_id+"");//主键
						String metric_banner_id =  metric.get("banner_id").toString();
						if(StringUtils.isBlank(metric_banner_id)){
							continue;
						}
						Banner banner = bannerMap.get(Integer.valueOf(metric_banner_id));
						if(banner==null){
							continue;
						}
						bpc.cloneBanner(banner);
					}
				}
			}
			this.returnJsonDataNoCount(retList);
	    }
	 /**
	  * 初始化单元格
	  * @param allCellMap
	  * @param bprowName
	  * @param bprowId
	  */
	private BannerPageRow initBannerPageRow(Integer banner_page,Map<String, BannerPageCell> allCellMap,
			String bprowName, String bprowId) {
		BannerPageRow bprow = new BannerPageRow(bprowId,bprowName);//一行
		List<BannerPageCell> bpCellList = bprow.getCellList();//单元格集合
		for(int cellIndex = 1;cellIndex<=3;cellIndex++){//三个广告位
			BannerPageCell bpCell = new BannerPageCell();//单元格
			bpCell.setBanner_index(cellIndex);
			bpCell.setBanner_page(banner_page);
			bpCellList.add(bpCell);
			allCellMap.put(bprowId+"-"+cellIndex, bpCell);
		}
		return bprow;
	}
	
}
