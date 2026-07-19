package com.plat.action.plat;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.IDeviceService;
import com.plat.service.IProfitService;
import com.plat.service.InsureCommandPayService;
import com.plat.util.DateUtil;
import com.plat.util.FileUtil;
import com.plat.util.export.ExcelUtil;

@Controller
public class InsureCommandPayAction extends BaseAction{

	@Resource
	private InsureCommandPayService commandPayService; 
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private IDeviceService deviceservice;
	@Resource
	private ExcelUtil excelUtil;
	  @Resource
	    IProfitService profitserviceImpl;
	
	private File scene_main_img;
	private File u_scene_main_img;
	//日志
	Logger log = Logger.getLogger(getClass());
	
	public File getScene_main_img() {
		return scene_main_img;
	}

	public void setScene_main_img(File scene_main_img) {
		this.scene_main_img = scene_main_img;
	}
	public File getU_scene_main_img() {
		return u_scene_main_img;
	}

	public void setU_scene_main_img(File u_scene_main_img) {
		this.u_scene_main_img = u_scene_main_img;
	}
	
	
	/**
	 * 导出
	 */
	public void findDeviceCommendDetailByDayDC(){
			Map<String, String> map = getFindCommandPay();
		    map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = commandPayService.findCommandPay(map);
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
			String[] columnNames = {"买家名称","组织名称","批次号","检测码个数",
					"有效期","创建时间","状态","备注"};

			String[] columnFields = {"buyer_company_name","company_name","batch_no","batch_cnt","validity_period",
					"create_date","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "检测码支付统计", "列表", "信息");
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
			batch_no = commandPayService.findBatchNoByPasswdVal(passwd_val);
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
			String card_number = request.getParameter("card_number");
			String enable_status = request.getParameter("enable_status");
			String use_status = request.getParameter("use_status");
			String user_name = 	request.getParameter("user_name");
			String ne_no = 	request.getParameter("ne_no");
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			Map<String, String> map = new HashMap<String, String>();	
			map.put("batch_no", batch_no);
			map.put("passwd_val", passwd_val);
			map.put("card_number", card_number);
			map.put("use_status", use_status);
			map.put("enable_status", enable_status);
			map.put("user_name", user_name);
			map.put("ne_no", ne_no);
			map.put("hierarchy", hierarchy);
		    map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = commandPayService.findCommandPayDetail(map);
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
			String[] columnNames = {"批次号","账号","密码","状态",
					"使用人名称","使用人手机号","使用设备","使用时间"};

			String[] columnFields = {"batch_no","card_number","passwd_val","status","nick_name",
					"userTel","ne_no","use_date"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "检测码支付详情", "列表", "信息");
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
			List<Map<String, Object>> mapList = commandPayService.findCommandPayNeRelation(map);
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
	 * 检测码查询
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
			batch_no = commandPayService.findBatchNoByPasswdVal(passwd_val);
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
		thelogin = commandPayService.findCommandPay(map);
		for (Map<String, Object> map2 : thelogin) {
			map2.put("check", true);
		}
		Integer count = commandPayService.findCommandPayCount(map);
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
		String card_number = request.getParameter("card_number");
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
		map.put("card_number", card_number);
		map.put("passwd_val", passwd_val);
		map.put("user_name", user_name);
		map.put("ne_no", ne_no);
		map.put("userTel", userTel);
		map.put("hierarchy", hierarchy);
		thelogin = commandPayService.findCommandPayDetail(map);
		Integer count = commandPayService.findCommandPayDetailCount(map);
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
		thelogin = commandPayService.findCommandPayNeRelation(map);
		Integer count = commandPayService.findCommandPayNeRelationCount(map);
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
		thelogin = commandPayService.findCommandPayCompanyRelation(map);
		Integer count = commandPayService.findCommandPayCompanyRelationCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * <pre>addPromotionPasswd(创建检测码批次)   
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
					List<Map<String, Object>> neList = commandPayService.findNeByCompanyHierarchy(map2);  //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
					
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
			String msg = commandPayService.addPromotionPasswd(map);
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
	 * <pre>updatePromotionPasswd(修改检测码)   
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
					List<Map<String, Object>> neList = commandPayService.findNeByCompanyHierarchy(map2);  //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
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
			String msg = commandPayService.updatePromotionPasswd(map);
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
			String msg = commandPayService.cancellationPromotionPasswd(map);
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
			String msg = commandPayService.distributionPromotionPasswd(map);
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
		thelogin = commandPayService.findGoodsList(map);
		Integer count = commandPayService.findGoodsListCut(map);
		this.returnJsonData(thelogin,count);
	}
    
	/**
	 * 查询banner列表   cl
	 */
	public void findBannerList(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String banner_name = request.getParameter("banner_name");
		String enable_status = request.getParameter("enable_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("enable_status", enable_status);
		map.put("banner_name", banner_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = commandPayService.findBannerList(map);
		Integer count = commandPayService.findBannerListCut(map);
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
		mapList = commandPayService.findBannerList(map);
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
		String[] columnNames = {"广告名称","广告类型","状态","图片路径",
				"广告链接","广告详情","创建时间","创建人"};

		String[] columnFields = {"banner_name","banner_type","enable_status","banner_img","banner_url",
				"banner_detail","create_time","username"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "广告管理", "列表", "信息");
		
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
		mapList = commandPayService.findGoodsList(map);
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
		thelogin = commandPayService.findBannerRelation(map);
		Integer count = commandPayService.findBannerRelationCut(map);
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
		thelogin = commandPayService.findGoodsRelation(map);
		Integer count = commandPayService.findGoodsRelationCut(map);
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
		mapList = commandPayService.findBannerRelation(map);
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
		mapList = commandPayService.findGoodsRelation(map);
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
	 * 创建人：CL 
	 * 添加banner
	 * updBannerRes addBannerRes  
	 *//*
	public void addBannerMag(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banne_name = request.getParameter("banne_name");
		String banner_type = request.getParameter("banner_type");
		String banner_detail = request.getParameter("banner_detail");
		String scene_main_img_url="";
		try {
			scene_main_img_url = FileUtil.savePic(scene_main_img);
			
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		String banner_index = request.getParameter("banner_index");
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
			map.put("banner_index", banner_index);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("remark",remark);
			Integer msg = 0 ;
			if (res_type.equals("2")) {
				for(int i=0; i<noids.length; i++) {
					String idss = noids[i];
					String neHierarchy = commandPayService.selNeHierarchy(idss);
					map.put("res_id", idss);
					map.put("hierarchy", neHierarchy);
					msg = commandPayService.addBannerRes(map);
					if (msg<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
			}else{
				String coHierarchy = commandPayService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				msg = commandPayService.addBannerRes(map);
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
	*/
	
	/**
	 * addBannerMag 
	 */
	public void addBannerMag(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banner_name = request.getParameter("banner_name");
		String banner_url = request.getParameter("banner_url");
		String banner_detail =request.getParameter("banner_detail"); //广告描述
		String banner_index = request.getParameter("banner_index");
		String a_arrNeId = request.getParameter("ne_Wid");
		String banner_type =  request.getParameter("banner_type"); //广告类型
		String res_type =  request.getParameter("res_type");//设备&组织
		String enable_status =  request.getParameter("enable_status"); //广告状态
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			
			map = getParameterMap(request);
			
			//图片处理
			String scene_main_img_url="";
			try {
				scene_main_img_url = FileUtil.savePic(scene_main_img);
			} catch (Exception e) {
				this.returnFailur(e.getMessage());
				return;
			}
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "left_company_id");
			map.put("banner_img", scene_main_img_url);
			map.put("banner_name", banner_name);
			map.put("banner_url", banner_url);
			map.put("banner_type", banner_type);
			map.put("banner_detail", banner_detail);
			map.put("banner_index", banner_index);
			map.put("enable_status", enable_status); 
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("create_user", create_by);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("ne_id",ne_id);
			map.put("remark",remark);
			map.put("res_type",res_type);
			String bannerId = commandPayService.findByNextId(map);
			map.put("banner_id",bannerId);
			String msg = commandPayService.addBannerMag(map);
			String b_arrNeNo = request.getParameter("b_arrNeNo");
			String[] noids = replaceSpecialStr(b_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
//			String[] ne_ids = replaceSpecialStr(ne_id).trim().replace("。",",").replace("，",",").split(",");
			if (res_type.equals("2")) {
				for(int i=0; i<noids.length; i++){
					String neno = noids[i];
					String idss = commandPayService.selNeId(neno);
					if (idss == null) {
					 Map<String,String> map1 = new HashMap<>();
					 map1.put("banner_id",bannerId);
					 String msg1 = profitserviceImpl.delBannerById(map1);
						super.returnFailur("设备SN有误");
						return;
					}
					map.put("res_id", idss);
					String neHierarchy = commandPayService.selNeHierarchy(idss);
					map.put("hierarchy", neHierarchy);
					Integer mss = commandPayService.addBannerRes(map);
					if (mss<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
			}else{
				String coHierarchy = commandPayService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				Integer mss = commandPayService.addBannerRes(map);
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
				scene_main_img_url = FileUtil.savePic(scene_main_img);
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
			String goodsId = commandPayService.findByGoodsNextId(map);
			map.put("goods_id",goodsId);
			String msg = commandPayService.addGoodsMag(map);
			String b_arrNeNo = request.getParameter("b_arrNeNo");
			String[] noids = replaceSpecialStr(b_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if (res_type.equals("2")) {
				for(int i=0; i<noids.length; i++){
					String neno = noids[i];
					String idss = commandPayService.selNeId(neno);
					if (idss == null) {
					 Map<String,String> map1 = new HashMap<>();
					 map1.put("goods_id",goodsId);
					 String msg1 = profitserviceImpl.delGoodsById(map1);
						super.returnFailur("设备SN有误");
						return;
					}
					map.put("res_id", idss);
					String neHierarchy = commandPayService.selNeHierarchy(idss);
					map.put("hierarchy", neHierarchy);
					Integer mss = commandPayService.addGoodsRes(map);
					if (mss<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
			}else{
				String coHierarchy = commandPayService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				Integer mss = commandPayService.addGoodsRes(map);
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
		String banner_type =request.getParameter("banner_type"); //广告类型
		if (banner_type.equals("年卡入口")) {
			banner_type = "2";
		}
		if (banner_type.equals("广告")) {
			banner_type = "1";
		}
		if (banner_type == null || "".equals(banner_type)) {
			 banner_type =request.getParameter("U_u_banner_type"); //广告类型
		}
		String res_type = request.getParameter("res_type"); //设备&组织
		String banner_detail = request.getParameter("banner_detail"); //广告描述
		String banner_index =request.getParameter("banner_index");//广告位置描述
		String enable_status = request.getParameter("enable_status"); //广告状态
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			
			map = getParameterMap(request);
			
			//图片处理
			String scene_main_img_url="";
			try {
				scene_main_img_url = FileUtil.savePic(u_scene_main_img);
			} catch (Exception e) {
				this.returnFailur(e.getMessage());
				return;
			}
			
			//**
			String ne_id = MapUtils.getString(map, "ne_id");
			map.put("banner_img", scene_main_img_url);
			map.put("banner_name", banner_name);
			map.put("banner_url", banner_url);
			map.put("banner_type", banner_type);
			map.put("banner_detail", banner_detail);
			map.put("banner_index", banner_index);
			map.put("enable_status", enable_status); 
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("update_user", create_by);
			map.put("update_time", DateUtil.getCurrentTime());
			map.put("ne_id",ne_id);
			map.put("remark",remark);
			map.put("res_type",res_type);
			map.put("banner_id",banner_id);
			String msg = commandPayService.updBannerMag(map);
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
		if (goods_type.equals("套餐次数")) {
			goods_type = "2";
		}
		if (goods_type.equals("年卡")) {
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
				scene_main_img_url = FileUtil.savePic(u_scene_main_img);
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
			String msg = commandPayService.updGoodsMag(map);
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
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String banner_id = request.getParameter("banner_id");
		String banner_index = request.getParameter("banner_index");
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
	//		String[] noids = replaceSpecialStr(a_arrNeId).trim().replace("。",",").replace("，",",").split(",");
			map.put("company_id",MapUtils.getString(map, "left_company_id"));
			map.put("create_user", create_by);
			map.put("res_type", res_type);
			map.put("banner_id", banner_id);
			map.put("banner_index", banner_index);
			map.put("create_time", DateUtil.getCurrentTime());
			map.put("enable_status",enable_status);
			map.put("remark",remark);
			Integer msg = 0 ;
			String r_arrNeNo = request.getParameter("r_arrNeNo");
			String[] nenoids = replaceSpecialStr(r_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if (res_type.equals("2")) {
				for(int i=0; i<nenoids.length; i++){
					String neno = nenoids[i];
					String idss = commandPayService.selNeId(neno);
					if (idss == null) {
						super.returnFailur("设备SN有误");
						return;
					}
					map.put("res_id", idss);
					String neHierarchy = commandPayService.selNeHierarchy(idss);
					map.put("hierarchy", neHierarchy);
					msg = commandPayService.addBannerRes(map);
					if (msg<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
				}else{
				String coHierarchy = commandPayService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				msg = commandPayService.addBannerRes(map);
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
					String idss = commandPayService.selNeId(neno);
					if (idss == null) {
						super.returnFailur("设备SN有误");
						return;
					}
					map.put("res_id", idss);
					String neHierarchy = commandPayService.selNeHierarchy(idss);
					map.put("hierarchy", neHierarchy);
					msg = commandPayService.addGoodsRes(map);
					if (msg<0) {
						super.returnFailur("添加失败");
						return;
					}
				}
			}else{
				String coHierarchy = commandPayService.selComHierarchy(company_id);
				map.put("res_id",MapUtils.getString(map, "left_company_id"));
				map.put("hierarchy",coHierarchy);
				msg = commandPayService.addGoodsRes(map);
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
			msg = commandPayService.updBannerRes(map);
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
			msg = commandPayService.updGoodsRes(map);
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
			snList = this.commandPayService.findNeByCompanyHierarchy(map);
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
			String target_type = this.commandPayService.findTargerTypeByPasswd(map);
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
		thelogin = commandPayService.findGoodsList(map);
		Integer count = commandPayService.findGoodsListCut(map);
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
		mapList = commandPayService.findGoodsList(map);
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
        String msg = commandPayService.updGoodsEnableStatus(map);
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
			snList = this.commandPayService.findLeaseNeByCompanyId(map);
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
		
}
