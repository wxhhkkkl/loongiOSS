package com.plat.action.plat;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.plat.service.IDeviceService;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.ICommandPayService;
import com.plat.service.IPromotionService;
import com.plat.util.DateUtil;


 
@Controller
@Scope(value="prototype")
public class PromotionAction extends BaseAction {

	@Resource
	private IPromotionService promotionService;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private ICommandPayService commandPayService;
	@Resource
	IDeviceService deviceService;
	//日志
	Logger log = Logger.getLogger(getClass());
	
	/* 规则 */
	/**
	 * 查询规则
	 */
	public void findPromotionRule (){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Map<String,String> map = new HashMap<String , String>();
		map.put("start", start);
		map.put("limit", limit);
		
		List<Map<String, Object>> ruleList=null;
		try {
			ruleList = this.promotionService.findPromotionRule(map);
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		Integer count = promotionService.findPromotionRuleCnt();
		this.returnJsonData(ruleList, count);
	}
	/**
	 * 增加规则： rule_name,grant_type,rule_type,rule_class
	 */
	public void insertPromotionRule() {
		HttpServletRequest request = this.getHttpServletRequest();
		
		String rule_name  = request.getParameter("rule_name");
		String rule_class = request.getParameter("rule_class");
		String grant_type = request.getParameter("grant_type");
		String rule_type  = request.getParameter("rule_type");
		Map<String, String> map = new HashMap<>();
		map.put("rule_name",  rule_name);
		map.put("grant_type", grant_type);
		map.put("rule_type",  rule_type);
		map.put("rule_class", rule_class);
		
		try {	
			String flag = promotionService.insertPromotionRule(map);
			if (flag.equals("success")) {
				super.returnSuccess("添加成功！");
			}else if(flag.equals("用户名已存在")) {
				super.returnFailur("用户名已存在");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	/**
	 * 修改规则
	 * 需求参数：rule_name grant_type rule_type rule_class rule_id(条件)
	 */
	public void updatePromtionRuleById() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		String rule_id    = request.getParameter("rule_id");
		String rule_name  = request.getParameter("rule_name");
		String rule_class = request.getParameter("rule_class");
		String grant_type = request.getParameter("grant_type");
		String rule_type  = request.getParameter("rule_type");
		Map<String, String> map = new HashMap<>();
		map.put("rule_id",    rule_id);
		map.put("rule_name",  rule_name);
		map.put("grant_type", grant_type);
		map.put("rule_type",  rule_type);
		map.put("rule_class", rule_class);
		
		try {
			String flag = promotionService.updatePromtionRuleById(map);
			if(flag.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
//			e.printStackTrace();
			super.returnFailur("系统内部错误！");
		}
	}
	/**
	 * 删除规则
	 * @return String
	 * @param  String ruleId
	 */
	public void deletePromotionRule() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ruleId  = request.getParameter("rule_id");
		
		try {	
			String flag = promotionService.deletePromotionRule(ruleId);
			if (flag.equals("success")) {
				super.returnSuccess("删除成功！");
			}else if(flag.equals("failure")){
				super.returnFailur("删除失败！");
			}else {
				super.returnFailur("已绑定优惠券，不可删除！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("内部代码错误！");
		}
	}

	
	
	/* 活动 */
	/**
 	 * 查询活动	
	 */
	public void findActivity (){
		
		String startDate = "";
		
		HttpServletRequest request = this.getHttpServletRequest();
		String activityName = request.getParameter("activityName");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String endDate = request.getParameter("endDate");
		String stime = request.getParameter("startDate");
		if(stime != null && stime != "") {
			startDate = stime;
		}
//		else {
//			startDate = DateUtil.getCurrentDate();
//		}// edit by nz 在前台做逻辑，别在后台做
		
		
		Map<String,String> map = new HashMap<String , String>();
		map.put("activity_name", activityName);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("start", start);
		map.put("limit", limit);
		
		List<Map<String, Object>> ruleList=null;
		try {
			ruleList = this.promotionService.findActivity(map);
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		Integer count = promotionService.findActivityCnt(map);
		this.returnJsonData(ruleList, count);
	}
	/**
	 * 增加活动	
	 */
	public void insertActivity() {
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_name = request.getParameter("activity_name");
		String activity_type = request.getParameter("activity_type");
		String start_time = request.getParameter("startTime");
		String end_time = request.getParameter("endTime");
		String create_date = DateUtil.getCurrentTime();		
		
		String activity_status = request.getParameter("activity_status");
		String active_time = "";
		
		
		//用户ID
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		
		//---------------------------------以下整合添加活动规则-------------------------------------------
		String target_name = request.getParameter("activity_name");	//促销名称由 活动名称代替
		String rule_type = request.getParameter("rule_type");
		String target_default_id = request.getParameter("target_default_id");
		
		//11.14 组长要求：弱化关于规则的选项，所以新增活动的enable_status设置为默认的1（可用），修改也不再对此作用
//		String enable_status = request.getParameter("enable_status");
		String enable_status = "1";
		//---------------------------------以上整合添加活动规则-------------------------------------------
		
		Map<String, String> map = new HashMap<>();
		map.put("activity_name", activity_name);
		map.put("activity_type", activity_type);
		map.put("start_time", start_time);
		map.put("end_time", end_time);
		map.put("create_date", create_date);
		map.put("create_by", create_by);
		map.put("activity_status", activity_status);
		
		//---------------------------------以下整合添加活动规则-------------------------------------------
		map.put("target_name", target_name);
		map.put("rule_type", rule_type);
		map.put("enable_status", enable_status);
		map.put("target_default_id", target_default_id);
		//---------------------------------以上整合添加活动规则-------------------------------------------
		
		if(activity_status.equals("1")) {
			active_time = DateUtil.getCurrentTime();	
			map.put("active_time", active_time);
		}
		
		
		try {	
			String flag = promotionService.insertActivity(map);
			if (flag.equals("success")) {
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
	 * 修改活动
	 */
	public void updateActivityById() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		
		String rule_type = request.getParameter("rule_type");
		String target_id = request.getParameter("target_id");
		String target_name = request.getParameter("target_name");
		//组长要求，弱化有关规则的选项，所以此处设置为永久开启（1）
//		String enable_status = request.getParameter("enable_status");
		String enable_status = "1";
		
		String activity_status = request.getParameter("activity_status");
		String active_time = "";
		if(activity_status.equals("1")) {
			active_time = DateUtil.getCurrentTime();		
		}
		
		String activity_id = request.getParameter("activity_id");
		String activity_name = request.getParameter("activity_name");
		String activity_type = request.getParameter("activity_type");
		String start_time = request.getParameter("startTime");
		String end_time = request.getParameter("endTime");
		String update_date = DateUtil.getCurrentTime();		
		//用户ID
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		
		Map<String, String> map = new HashMap<>();
		map.put("activity_id",activity_id);
		map.put("activity_name",activity_name);
		map.put("activity_type",activity_type);
		map.put("start_time",start_time);
		map.put("end_time",end_time);
		map.put("update_date",update_date);
		map.put("update_by",update_by);
		
		map.put("target_name",target_name);
		map.put("target_id",target_id);
		map.put("rule_type",rule_type);
		map.put("enable_status",enable_status);
		
		map.put("active_time",active_time);

		
		try {
			String flag = promotionService.updateActivityById(map);
			if(flag.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部错误！");
		}
	}
	/**
	 * 删除活动
	 */
	public void delActivityById() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_id  = request.getParameter("activity_id");
		
		try {	
			String flag = promotionService.delActivityById(activity_id);
			if (flag.equals("success")) {
				super.returnSuccess("删除成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("删除失败！");
		}
	}
	/**
	 * 修改活动状态		
	 */
	public void updateActivityStatusById() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_id = request.getParameter("activity_id");
		String update_date = DateUtil.getCurrentTime();		
		String active_time = DateUtil.getCurrentTime();		
		//状态得转换
		String status = request.getParameter("activity_status");
		String activity_status = ("1".equals(status)?"0":"1");
		//用户ID
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		
		Map<String, String> map = new HashMap<>();
		map.put("activity_id",activity_id);
		map.put("activity_status",activity_status);
		map.put("update_date",update_date);
		map.put("update_by",update_by);
		map.put("active_time",active_time);
		
		try {
			String flag = promotionService.updateActivityById(map);
			if(flag.equals("success")) {
				super.returnSuccess("设置成功！");
			}else {
				super.returnFailur("设置失败！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部错误！");
		}
	}
	
	
	
	/* 活动模块*/
	/**
	 * 增加：发放对象规则
	 * @param activity_id  target_name  rule_type  enable_status  create_by  create_date  remark	66
	 */
	public void setTargetForActivity() {
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_id = request.getParameter("activity_id");
		String target_id = request.getParameter("target_id");//如果是已经有了，那么这个id不会为空
		String target_name = request.getParameter("target_name");
		String rule_type = request.getParameter("rule_type");
		String enable_status = request.getParameter("enable_status");
		//用户ID
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		String create_date = DateUtil.getCurrentTime();		
		
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		String update_date = DateUtil.getCurrentTime();		
		String target_default_id = request.getParameter("target_default_id");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("activity_id", activity_id);
		map.put("target_id", target_id);
		map.put("target_name", target_name);
		map.put("rule_type", rule_type);
		map.put("enable_status", enable_status);
		map.put("update_date", create_date);
		map.put("update_by", create_by);
		map.put("target_default_id", target_default_id);
		
		if(target_id!=null && target_id!="") {//如果有targetid，那么就修改target表
			try {
				String flag = promotionService.updateTargetById(map);
				if (flag.equals("success")) {
					super.returnSuccess("规则发放成功！");
				}else {
					super.returnFailur("规则发放失败");
				}
			}catch (Exception e) {
				log.error(e.getMessage());
				super.returnFailur("系统内部出现问题。");
			}
		}else {//如果没有targetid，那么就新增target表
			try {	
				map.put("create_date", create_date);
				map.put("create_by", create_by);
				String flag = promotionService.setTargetForActivity(map);
				if (flag.equals("success")) {
					super.returnSuccess("规则发放成功！");
				}else {
					super.returnFailur("规则发放失败");
				}
			} catch (Exception e) {
				log.error(e.getMessage());
				super.returnFailur("系统内部出现问题。");
			}
		}
	}
	/**
	 * 查询target表,根据活动id 获得对应发放规则
	 * @param String activityId
	 * @return targetList
	 */
	public void findTargetByActivityId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String activityId  = request.getParameter("activity_id");
		List<Map<String, Object>> targetList = new ArrayList<Map<String, Object>>();
		try {
			Map<String, Object> map = promotionService.findTargetByActivityId(activityId);
			targetList.add(map);
			this.returnJsonDataNoCount(targetList);
		}catch(Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	/**
	 * 查询target_default表中，所有模板数据
	 * @return allDefaultTarget
	 */
	public void findAllDefaultTarget() {
		try {
			List<Map<String, Object>> allDefaultTarget = promotionService.findAllDefaultTarget();
			this.returnJsonDataNoCount(allDefaultTarget);
		}catch(Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}

	
	
	/* 优惠券 */
	/**
	 * 查询所有活动
	 */
	public void findAllActivity() {
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_name = request.getParameter("activity_name");
		
		Map<String, String> map = new HashMap<>();
		map.put("activity_name", activity_name);
		
		List<Map<String, Object>> ruleList=null;
		try {
			ruleList = this.promotionService.findAllActivity(map);
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		this.returnJsonDataNoCount(ruleList);
	}
	/**
	 * 查询 activity_rule 列表 
	 */
	public void findActivityRuleById(){

		HttpServletRequest request = this.getHttpServletRequest();
		String activity_id = request.getParameter("activityId");
		String limit = request.getParameter("limit");
		String start = request.getParameter("start");
		
		Map<String, String> map = new HashMap<>();
		map.put("activity_id", activity_id);
		map.put("limit", limit);
		map.put("start", start);
		
		List<Map<String, Object>> activityRuleList = promotionService.findActivityRuleById(map);//根据促销券id查询
		Integer count = promotionService.findActivityRuleCnt(map);
		this.returnJsonData(activityRuleList, count);
	}
	/**
	 * 新增 activity_rule 列表
	 * @param activity_id及其他
	 */
	public void addActivityRule(){

		HttpServletRequest request = this.getHttpServletRequest();
		String activity_id = request.getParameter("activity_id");
		String discount_name = request.getParameter("discount_name");
		String discount_type = request.getParameter("discount_type");
		String discount_num = request.getParameter("discount_num");
		String rule_id = request.getParameter("rule_id");
		String valid_duration = request.getParameter("valid_duration");
		String remark = request.getParameter("remark");
		String imgUrl = request.getParameter("imgUrl");
		
		String create_date = DateUtil.getCurrentTime();	//创建时间	
		//用户ID
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";//创建人
		
		
		Map<String, String> map = new HashMap<>();
		map.put("activity_id", activity_id);
		map.put("discount_name", discount_name);
		map.put("discount_type", discount_type);
		map.put("discount_num", discount_num);
		map.put("rule_id", rule_id);
		map.put("valid_duration", valid_duration);
		map.put("remark", remark);
		map.put("create_date", create_date);
		map.put("create_by", create_by);
		map.put("imgUrl", imgUrl);
		
		try {
			String flag = promotionService.addActivityRule(map);
			if (flag.equals("success")) {
				super.returnSuccess("新增优惠券成功！");
			}else {
				super.returnFailur("新增优惠券失败");
			}
		}catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	/**
	 * 修改 activity_rule 列表
	 * @param activity_id及其他
	 */
	public void updateActivityRule(){
	  
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_rule_id = request.getParameter("activity_rule_id");
		String activity_id = request.getParameter("activity_id");
		String discount_name = request.getParameter("discount_name");
		String discount_type = request.getParameter("discount_type");
		String discount_num = request.getParameter("discount_num");
		String rule_id = request.getParameter("rule_id");
		String valid_duration = request.getParameter("valid_duration");
		String remark = request.getParameter("remark");
		String imgUrl = request.getParameter("imgUrl");
	  
		String update_date = DateUtil.getCurrentTime();	//创建时间	
		//登陆ID
		HttpSession session = request.getSession();   
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";//创建人
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("activity_rule_id", activity_rule_id);
		map.put("activity_id", activity_id);
		map.put("discount_name", discount_name);
		map.put("discount_type", discount_type);
		map.put("discount_num", discount_num);
		map.put("rule_id", rule_id);
		map.put("valid_duration", valid_duration);
		map.put("remark", remark);
		map.put("update_date", update_date);
		map.put("update_by", update_by);
		map.put("imgUrl", imgUrl);
	  
		try {
			String flag = promotionService.updateActivityRule(map);
			if (flag.equals("success")) {
				super.returnSuccess("修改优惠券成功！");
			}else {
				super.returnFailur("修改优惠券失败");
			}
		}catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	/**
	 * 删除 activity_rule 列表
	 * @param activity_rule_id及其他
	 */
	public void removeActivityRule() {
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_rule_id  = request.getParameter("activity_rule_id");
		  
		try {	
			String flag = promotionService.removeActivityRule(activity_rule_id);
			if (flag.equals("success")) {
				super.returnSuccess("删除成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("删除失败！");
		}
	}


	/* 活动参与规则详情 	
	 * target_detail表 
	 * */
	/**
	 * 查询所有活动及对应的规则名和id
	 * @return ruleList (activity_name , target_id)
	 */
	public void updateTgDetailStatusById() {
		HttpServletRequest request = this.getHttpServletRequest();
		String target_detail_id  = request.getParameter("target_detail_id");
		String enable_status  = request.getParameter("enable_status");
		
		Map<String, String> map = new HashMap<>();
		map.put("target_detail_id", target_detail_id);
		map.put("enable_status", enable_status);
		
		try {
			String flag = this.promotionService.updateTgDetailStatusById(map);
			if (flag.equals("success")) {
				super.returnSuccess("设置成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("设置失败！");
		}
	}
	/**
	 * 查询所有活动及对应的规则名和id
	 * @return ruleList (activity_name , target_id)
	 */
	public void findAcNameAndTaId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String activity_name  = request.getParameter("activity_name");

		Map<String, String> map = new HashMap<>();
		map.put("activity_name", activity_name);
		
		List<Map<String, Object>> list=null;
		try {
			list = this.promotionService.findAcNameAndTaId(map);
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		this.returnJsonDataNoCount(list);
	}
	/**
	 * 查询target_detail表（及其他联查表）
	 * 根据targetID查询
	 */
	public void findTargetDetailByTargetId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String target_id  = request.getParameter("target_id");
		String company_name  = request.getParameter("company_name");
		String ne_no  = request.getParameter("ne_no");
		
		Map<String, String> map = new HashMap<>();
		map.put("target_id", target_id);
		map.put("company_name", company_name);
		map.put("ne_no", ne_no);
		
		List<Map<String, Object>> targetDetailList=null;
		try {
			targetDetailList = this.promotionService.findTargetDetailByTarget(map);
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		this.returnJsonDataNoCount(targetDetailList);
	}
	/**
	 * 查询所有的设备
	 * 根据设备sn码、公司id查询
	 * @param ,company_id
	 * @return snList
	 */
	public void findNeByCompanyId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String start  = request.getParameter("start");
		String limit  = request.getParameter("limit");
		String sn_no  = request.getParameter("sn_no");
		String company_id  = request.getParameter("companyId");
		
		
		Map<String, String> map = new HashMap<>();
		map.put("start", start);
		map.put("limit", limit);
		map.put("sn_no", sn_no);
		map.put("company_id", company_id);
		
		List<Map<String, Object>> snList=null;
		try {
			snList = this.promotionService.findNeByCompanyId(map);
//			int size = snList.size();
			Map<String, Object> map2 = snList.get(0);
			if(map2==null) {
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
	 * 新增target_detail
	 */
	public void addTargetDetail() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		String target_id  = request.getParameter("target_id");
		String target_type  = request.getParameter("target_type");
		String c_res_id  = request.getParameter("c_res_id");	//前台将公司company_id以c_res_id形式存储
		String n_res_id  = request.getParameter("n_res_id");	//前台将机器sn_no码 以n_res_id形式存储
		String enable_status  = request.getParameter("enable_status");	//前台将公司id  company_id或者机器sn  sn_no码 以res_id形式存储
		
		
		//需要做逻辑判断，传过来的是公司hierarchy还是设备的
//		String ne_hierarchy  = request.getParameter("ne_hierarchy");	
//		String c_hierarchy  = request.getParameter("c_hierarchy");	
//		String hierarchy = (ne_hierarchy.equals("")?c_hierarchy:ne_hierarchy);
//		Object hierarchyobj = session.getAttribute("hierarchy");
//		String hier = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String hier = "";
		if("1".equals(target_type)){
			Map<String, Object> objectMap = orgmgrDao.loadOrginfo(c_res_id);
			Object hierarchy = objectMap.get("hierarchy");
			hier=hierarchy!=null?hierarchy.toString():"";
		}
		
		String create_date = DateUtil.getCurrentTime();		
		//用户ID
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		//新增，状态默认设置为"2" 禁止
		
		Map<String, Object> c_hierarchy = orgmgrDao.loadOrginfo(c_res_id);
		String[] resIds = MapUtils.getString(c_hierarchy, "hierarchy").split(",");
		//1、 判断上级
		Map<String ,String> mapTest = new HashMap<>();
		mapTest.put("target_id", target_id);
		for(int i=0;i<resIds.length;i++) {
			mapTest.put("res_id", resIds[i]);
			List<Map<String,Object>> list = promotionService.getTgDetByTgIdRid(mapTest);//查detail表
			if(list != null && list.size() != 0) {
				super.returnFailur("添加失败..该设备/组织本身或所属的上级组织已参与过该活动.");
				return;
			}
		};
		
		Map<String, String> map = new HashMap<>();
		map.put("target_id", target_id);
		map.put("target_type", target_type);
		map.put("create_by", create_by);
		map.put("create_date", create_date);
		map.put("enable_status", enable_status);
		
		String res_id = "";
		if(target_type.equals("2")) {//如果新增的是设备
			if(!StringUtils.isNotBlank(n_res_id)) {//如果前台没有选择任何设备
				StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
				String a_arrNeNo = request.getParameter("a_arrNeNo");
				String select_hierarchy="";
				Map<String, Object> companymap = orgmgrDao.loadOrginfo(c_res_id);
				 if(companymap != null){
					 Object selecthierarchyobj = companymap.get("hierarchy");
					 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 }
				Map<String, String> map2 = new HashMap<String, String>();
				map2.put("select_hierarchy", select_hierarchy);
				List<Map<String, Object>> neList = commandPayService.findNeByCompanyHierarchy(map2); //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
				List<Object> noList = new ArrayList<>();//把当前组织下的所有设备no放在集合内
				List<Object> idList = new ArrayList<>();//把当前组织下的所有设备id放在集合内
				for (Map<String, Object> neListmap : neList) {
					String lm = MapUtils.getString(neListmap, "ne_id");
					if(!lm.toString().equals("0")) {
					String no = MapUtils.getString(neListmap, "ne_no");
					noList.add(no);
					idList.add(lm);
					}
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
					n_res_id = ids.substring(0,ids.length() - 1);
					String[] split = n_res_id.split(",");
					try {
						for(int i=0;i<split.length;i++) {
							res_id = split[i];
							mapTest.put("res_id", res_id);
							Map<String, Object> neByNeId = deviceService.findNeByNeId(res_id);
							Object hierarchy = neByNeId.get("hierarchy");
							String hierarchy_o=hierarchy!=null?hierarchy.toString():"";
							List<Map<String,Object>> list = promotionService.getTgDetByTgIdRid(mapTest);//查detail表
							if(list != null && list.size() != 0) {
								super.returnFailur("添加失败..该设备/组织本身或所属的上级组织已参与过该活动.");
								return;
							}
							map.put("res_id", res_id);
							map.put("hierarchy",hierarchy_o);
							String flag = promotionService.addTargetDetail(map);
						}
						super.returnSuccess("新增成功！");
					} catch (Exception e) {
						log.error(e.getMessage());
						super.returnFailur("新增失败");
					}
				}
			}else {
				String[] split = n_res_id.split(",");
				try {
					for(int i=0;i<split.length;i++) {
						res_id = split[i];
						mapTest.put("res_id", res_id);
						Map<String, Object> neByNeId = deviceService.findNeByNeId(res_id);
						Object hierarchy = neByNeId.get("hierarchy");
						String hierarchy_o=hierarchy!=null?hierarchy.toString():"";
						map.put("hierarchy",hierarchy_o);
						List<Map<String,Object>> list = promotionService.getTgDetByTgIdRid(mapTest);//查detail表
						if(list != null && list.size() != 0) {
							super.returnFailur("添加失败..该设备/组织本身或所属的上级组织已参与过该活动.");
							return;
						}
						map.put("res_id", res_id);
						String flag = promotionService.addTargetDetail(map);
					}
					super.returnSuccess("新增成功！");
				} catch (Exception e) {
					log.error(e.getMessage());
					super.returnFailur("新增失败");
				}
			}

		}else {
			res_id = c_res_id;
			map.put("hierarchy", hier);
			map.put("res_id", res_id);
			try {
				String flag = promotionService.addTargetDetail(map);
				super.returnSuccess("新增成功！");
			} catch (Exception e) {
				log.error(e.getMessage());
				super.returnFailur("新增失败");
			}
		}
	}
	
	/**
	 * 删除 target_detail 列表
	 * @param detail_id
	 */
	public void delTarDetByTarDetId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String target_detail_id  = request.getParameter("target_detail_id");
		  
		try {	
			String flag = promotionService.delTarDetByTarDetId(target_detail_id);
			if (flag.equals("success")) {
				super.returnSuccess("删除成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("删除失败！");
		}
	}
	/**
	 * 设为默认:target_detail_default
	 * @param target_detail_id
	 */
	public void setTgDefaultDetailFromTgDetail () {
		HttpServletRequest request = this.getHttpServletRequest();
		String target_id  = request.getParameter("target_id");
		
		try {	
			String flag = promotionService.setTgDefaultDetailFromTgDetail(target_id);
			if (flag.equals("success")) {
				super.returnSuccess("设置成功！");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("设置失败！");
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
	
}
