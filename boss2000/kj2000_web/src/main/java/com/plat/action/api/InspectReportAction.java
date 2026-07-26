package com.plat.action.api;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.common.CODE;
import com.plat.model.plat.PlatUser;
import com.plat.service.ICommandService;
import com.plat.service.IOrgUserService;
import com.plat.service.impl.CommandServiceImpl;
import com.plat.service.impl.OrgUserServiceImpl;
import com.plat.service.impl.plat.InspectDdsScoreServiceImpl;
import com.plat.service.impl.plat.NeReportverServiceImpl;
import com.plat.service.impl.plat.PlatUserServiceImpl;
import com.plat.service.plat.INeReportverService;
import com.plat.service.plat.InspectDdsScoreService;
import com.plat.service.plat.PlatUserService;
import com.plat.util.AppContextAware;
import com.plat.util.JsonDateValueProcessor;

@Controller
@Scope(value = "prototype")
public class InspectReportAction extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private Logger logger = Logger.getLogger(InspectReportAction.class);
	
	
	
	public InspectReportAction() {
		super();
	}

	// 以下
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		logger.info("InspectReportAction");
		Map<String, String> map = new HashMap<String, String>();
		//获取参数
		boolean getFlag = getRequestParam(request, response, map);
		if(!getFlag){
			return;
		}
		Map<String, Object> datas = new HashMap<String, Object>();
		try {
			Integer cnt = getCommandServiceImpl().findInspectReportForApiCnt(map);
			datas.put("count", cnt);
			List<Map<String, Object>>  backList = new ArrayList<>();
			datas.put("data", backList);
			if(cnt<1){
				logger.info("查询报告结果为空");
				datas.put("code", CODE._200.getCode());
				datas.put("msg", CODE._200.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			}
			backList = getCommandServiceImpl().findInspectReportForApi(map);
			if (null == backList || backList.size() == 0) {
				logger.info("查询报告结果为空");
				datas.put("code", CODE._200.getCode());
				datas.put("msg", CODE._200.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			};
			//查询三级指标
			Map<String,String> selectMap = new HashMap<String,String>();
			selectMap.put("inspect_level", "1,2,3");
			List<Map<String,Object>> targets = getInspectDdsScoreService().getInspectTarget(selectMap);
			Map<String,Map<String,Object>> targetMap = new HashMap<String,Map<String,Object>>();
			for(int i=0;i<targets.size();i++){
				Map<String,Object> oneTarget = targets.get(i);
				String key = getTargetRow(oneTarget.get("level").toString(),oneTarget.get("id").toString());
				targetMap.put(key, oneTarget);
			}
			//查询指标对应的数值
//			List<Map<String,Object>> scores = getInspectDdsScoreService().getInspectScore(map);
//			Map<String,Map<String,Object>> scoreMap = new HashMap<String,Map<String,Object>>();
//			for(int i=0;i<scores.size();i++){
//				Map<String,Object> oneScore = scores.get(i);
//				String inspect_code = oneScore.get("inspect_code").toString();
//				scoreMap.put(inspect_code, oneScore);
//			}
			for(int i=0;i<backList.size();i++){
				Map<String, Object> oneIns = backList.get(i);
				List<Map<String,Object>> list = getNeReportverService().getNeReportByReportId(Integer.valueOf(oneIns.get("report_type").toString()));
				if(list!=null && list.size()>0){
					oneIns.put("report_print_url", list.get(0).get("print_url"));
				}
				
				//三级指标数据
				String report_code = oneIns.get("report_code").toString();
//				Map<String, Object> score = scoreMap.get(report_code);
				Map<String,Object> score = getInspectDdsScoreService().getInspectScoreById(report_code);
				if(score==null || score.size()==0){
					continue;
				}
				List<Map<String,Object>> oneInsTargetScore = new ArrayList<Map<String,Object>>();
				for(Entry<String,Object> entry:score.entrySet()){
					String key = entry.getKey();
					Map<String, Object> target = targetMap.get(key);
					if(target==null){
						continue;
					}
					Map<String,Object> oneTarget = new HashMap<String,Object>();
					oneTarget.put("id", key.replaceAll("\\D+",""));
					oneTarget.put("name", target.get("name"));
					oneTarget.put("value", entry.getValue());
					oneTarget.put("pid", target.get("pid")==null?"":target.get("pid"));
					oneInsTargetScore.add(oneTarget);
				}
				oneIns.put("report_target_score", oneInsTargetScore);
			}
			datas.put("code", CODE._200.getCode());
			datas.put("msg", CODE._200.getMsg());
			datas.put("data", backList);
			returnJsonDataNoCount(response, datas);
		} catch (Exception e) {
			logger.error(e);
			datas.put("code", CODE._500.getCode());
			datas.put("msg", CODE._500.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		}
	}
	
	private String getTargetRow(String level,String value){
		String key = "A"+value;
		if(StringUtils.isNotBlank(level)){
			Integer levelInt = Integer.valueOf(level);
			if(levelInt==1){// 1级指标
				key = "A"+value;
			}else if(levelInt==2){
				key = "B"+value;
			}else if(levelInt==3){
				key = "C"+value;
			}
		}
		return key;
	}

	private boolean getRequestParam(HttpServletRequest request,HttpServletResponse response, Map<String, String> map) {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String company_id = request.getParameter("company_id");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String device_name = request.getParameter("device_name");
		String idcard_no = request.getParameter("idcard_no");
		String mobile = request.getParameter("mobile");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");

		//logger.info("导入参数为：username=" + username + "; target_type=" +target_type + "; hierarchy=" +hierarchy + "; yearcard_times=" +yearcard_times + "; valid_duration=" +valid_duration + "; start_time=" +start_time + "; end_time=" +end_time);
		String hierarchy = "";
		String create_by = ""; // 当前登陆账户名称
		// 判断接收参数是否为空
		Map<String, Object> datas = new HashMap<String, Object>();
		if (username == null || username.trim() == "") {
			logger.error("当前登陆账户为空");
			datas.put("code", CODE._40001.getCode());
			datas.put("msg", CODE._40001.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		}
		PlatUser user1 = new PlatUser();
		user1.setUsername(username);
		user1.setPassword(password);
		PlatUser platUser=getPlatUserServiceImpl().findByUserName(user1);
		if (platUser==null) {
			logger.error("当前登陆账户非法：" + username);
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		}
		create_by=String.valueOf(platUser.getUserId());
		Map<String,Object> userInfo = getOrgUserServiceImpl().loadUserInfo(create_by);
		if(userInfo==null){
			logger.error("当前登陆账户非法：" + username);
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		}
		String roleCode = userInfo.get("roleCode").toString();
		if(!"dailishang".equals(roleCode) && !"systemuser".equals(roleCode) && !"admin".equals(roleCode)){
			logger.error("当前登陆账户权限不够：" + username);
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		}
		hierarchy = ","+platUser.getOrgId().toString()+",";
		String select_hierarchy = "";
		if(StringUtils.isNotBlank(company_id)){
			Map<String, Object> companymap = getOrgUserServiceImpl().loadOrginfo(company_id);
			if(companymap == null){
				logger.error("company_id非法：" + company_id);
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			if(!select_hierarchy.contains(hierarchy)){
				logger.error("company_id,超出范围非法：" + company_id);
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
		}else{
			company_id = ","+platUser.getOrgId().toString()+",";
			select_hierarchy = platUser.getHierarchy();
		}
		
		if (isQueryChildren == null || isQueryChildren.trim() == "") {
			logger.error("发放对象类型isQueryChildren为空,设置默认值1");
			isQueryChildren = "1";
		}else if(!"0".equals(isQueryChildren) && !"1".equals(isQueryChildren)){
			logger.error("isQueryChildren="+isQueryChildren+",参数错误");
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		};
		if (StringUtils.isBlank(starttime)) {
			logger.error("查询开始时间starttime为空");
			datas.put("code", CODE._40001.getCode());
			datas.put("msg", CODE._40001.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		}else{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			try {
				sdf.parse(starttime);
			} catch (ParseException e) {
				logger.error(starttime+",时间转换出错。" + e.getMessage());
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
		};
		if (StringUtils.isBlank(endtime)) {
			logger.error("查询结束时间endtime为空");
			datas.put("code", CODE._40001.getCode());
			datas.put("msg", CODE._40001.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		}else{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			try {
				sdf.parse(endtime);
			} catch (ParseException e) {
				logger.error(endtime+",时间转换出错。" + e.getMessage());
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
		};
		// 判断接收参数的格式和值范围
		if (StringUtils.isBlank(start)||StringUtils.isBlank(limit)) {
			logger.error("start="+start+",limit="+limit+",参数为空");
			datas.put("code", CODE._40001.getCode());
			datas.put("msg", CODE._40001.getMsg());
			returnJsonDataNoCount(response, datas);
			return false;
		} else {
			if (!(isNumber(start))) {
				logger.error("start参数非法");
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			};
			if (!(isNumber(limit))) {
				logger.error("limit参数非法");
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
			Integer limitInt = Integer.valueOf(limit);
			if(limitInt>100){
				logger.error("limit查询范围过大");
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
		};
		
		
		
		
		// 因为接口文档中规定，传过来的hierarchy必须是设备的，所以这里其他的注释掉了，只会传来设备的hierarchy
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy",StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
		}
		
		if(StringUtils.isNotBlank(idcard_no)){
			Map<String, String> cmap = new HashMap<String, String>();
			cmap.put("idcard_no", idcard_no);
			List<Map<String,Object>> customerList =  getOrgUserServiceImpl().getCustomers(cmap);
			if(customerList==null){
				logger.info("身份证查询报告结果为空");
				datas.put("code", CODE._200.getCode());
				datas.put("msg", CODE._200.getMsg());
				returnJsonDataNoCount(response, datas);
				return false;
			}
			StringBuffer strSb = new StringBuffer();
			for(int i=0;i<customerList.size();i++){
				String cusId = customerList.get(0).get("customer_id").toString();
				strSb.append(cusId).append(",");
			}
			String customer_ids = strSb.toString();
			if(customer_ids.length()>1){
				customer_ids = customer_ids.substring(0, customer_ids.length()-1);
			}
			map.put("customer_ids", customer_ids);
		}
		
		
		map.put("startInspectDate", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endInspectDate", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
		map.put("mobile", StringUtils.isNotBlank(mobile) ? mobile : "");
		map.put("related_no", "");
		map.put("company_name", "");
		map.put("number", "");
		map.put("start", start);
		map.put("limit", limit);
		return true;
	}

	/**
	 * 返回值方法
	 * @param response
	 * @param datas
	 */
	public void returnJsonDataNoCount(HttpServletResponse response, Map<String, Object> datas) {
		try {
			JsonConfig jsonConfig = new JsonConfig();
			jsonConfig.registerJsonValueProcessor(Timestamp.class, new JsonDateValueProcessor());
			String jsonStr = JSONObject.fromObject(datas, jsonConfig).toString();
			response.setContentType("application/json;charset=utf-8");
			response.getWriter().write(jsonStr);
		} catch (Exception e) {
			logger.error("返回值方法出错！");
		}
	}

	/**
	 * 判断string组成是否为数字
	 * 
	 * @param str
	 * @return
	 */
	private boolean isNumber(String str) {
		try {
			Integer.parseInt(str);
			return true;
		} catch (NumberFormatException e) {
			logger.error("异常：\"" + str + "\"不是数字/整数...");
			return false;
		}
	}
	private IOrgUserService getOrgUserServiceImpl() {
		IOrgUserService ps = (OrgUserServiceImpl) AppContextAware.getBean("orgUserServiceImpl");
		return ps;
	}
	
	private PlatUserService getPlatUserServiceImpl() {
		PlatUserService ps = (PlatUserServiceImpl) AppContextAware.getBean("platUserServiceImpl");
		return ps;
	}
	private ICommandService getCommandServiceImpl() {
		ICommandService ps = (CommandServiceImpl) AppContextAware.getBean("commandServiceImpl");
		return ps;
	}
	private INeReportverService getNeReportverService() {
		INeReportverService ps = (NeReportverServiceImpl) AppContextAware.getBean("neReportverServiceImpl");
		return ps;
	}
	private InspectDdsScoreService getInspectDdsScoreService() {
		InspectDdsScoreService ps = (InspectDdsScoreServiceImpl) AppContextAware.getBean("inspectDdsScoreServiceImpl");
		return ps;
	}
}
