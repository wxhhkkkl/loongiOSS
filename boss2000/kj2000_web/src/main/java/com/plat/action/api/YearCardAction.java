package com.plat.action.api;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.plat.service.IOrgUserService;
import com.plat.service.impl.DeviceServiceImpl;
import com.plat.service.impl.OrgUserServiceImpl;
import com.plat.service.impl.StatMgrServiceImpl;
import com.plat.util.AppContextAware;
import com.plat.util.DateUtil;
import com.plat.util.JsonDateValueProcessor;

@Controller
@Scope(value = "prototype")
public class YearCardAction extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private Logger logger = Logger.getLogger(YearCardAction.class);
	
	
	
	public YearCardAction() {
		super();
	}

	// 以下
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		logger.info("YearCardAction");
		String username = request.getParameter("username");
		String target_type = request.getParameter("target_type");
		String hierarchy = request.getParameter("hierarchy");
		String yearcard_times = request.getParameter("yearcard_times");
		String valid_duration = request.getParameter("valid_duration");
		String start_time = request.getParameter("start_time");
		String end_time = request.getParameter("end_time");
		String create_date = DateUtil.getCurrentTime();// 创建时间（当前时间）
//		String remark = request.getParameter("remark");

		logger.info("导入参数为：username=" + username + "; target_type=" +target_type + "; hierarchy=" +hierarchy + "; yearcard_times=" +yearcard_times + "; valid_duration=" +valid_duration + "; start_time=" +start_time + "; end_time=" +end_time);
		
		Map<String, String> datas = new HashMap<String, String>();
		String create_by = ""; // 当前登陆账户名称
		// 判断接收参数是否为空
		if (username == null || username.trim() == "") {
			logger.error("当前登陆账户为空");
			datas.put("code", CODE._40001.getCode());
			datas.put("msg", CODE._40001.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		} else {
			Map<String,String> umap = new HashMap<String,String>();
			umap.put("username", username);
			umap.put("roleCode", "systemuser");
			umap.put("companyId", "0");
			umap.put("start", "0");
			umap.put("limit", "1");
			List<Map<String, Object>> userList = getOrgUserServiceImpl().findUsersByOrg(umap);
			if (userList==null || userList.size()==0) {
				logger.error("当前登陆账户非法：" + username);
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			} else {
				create_by=String.valueOf( userList.get(0).get("userid"));
			}
		};
		if (target_type == null || target_type.trim() == "") {
			logger.error("发放对象类型target_type为空,设置默认值1");
			target_type = "1";
		};
		if (StringUtils.isBlank(hierarchy)) {
			logger.error("发放对象(目标设备)的hierarchy为空");
			datas.put("code", CODE._40001.getCode());
			datas.put("msg", CODE._40001.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		};
		String[] ids = hierarchy.split(",");
		if(ids.length<2){
			logger.error("发放对象(目标设备)的hierarchy="+hierarchy+",不正确");
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		}
		if (yearcard_times == null || yearcard_times.trim() == "") {
			logger.error("年卡次数yearcard_times为空,设置默认值12");
			yearcard_times = "12";
		};
		if (valid_duration == null || valid_duration.trim() == "") {
			logger.error("年卡有效天数valid_duration为空,设置默认值365");
			valid_duration = "365";
		};

		if (start_time == null || start_time.trim() == "") {
			logger.error("开始时间start_time为空,设置默认值当前时间");
			Date date = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			sdf = new SimpleDateFormat("yyyy-MM-dd");
			start_time = sdf.format(date);
		};
		if (end_time == null || end_time.trim() == "") {
			logger.error("结束时间end_time为空,设置默认值为starttime加一年");
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date dt = null;
			try {
				dt = sdf.parse(start_time);
			} catch (ParseException e) {
				logger.error("时间转换出错。" + e.getMessage());
				
			}
			Calendar rightNow = Calendar.getInstance();
			rightNow.setTime(dt);
			rightNow.add(Calendar.YEAR, 1);// 日期加1年
			Date dt1 = rightNow.getTime();
			end_time = sdf.format(dt1);
		};
		//取消备注
//		if(remark == null || remark.trim() == "") {
//			remark = "";
//		};

		// 判断接收参数的格式和值范围
		if (!(isNumber(valid_duration))) {
			logger.error("有效天数valid_duration参数非法");
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		} else {
//			if (Integer.parseInt(valid_duration) > 365) {
//				logger.error("有效天数超过限制；有效天数最大为365天！");
//				datas.put("code", CODE._40002.getCode());
//				datas.put("msg", CODE._40002.getMsg());
//				returnJsonDataNoCount(response, datas);
//				return;
//			}
		};
		if (!(isNumber(yearcard_times))) {
			logger.error("年卡有效次数yearcard_times参数非法");
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		} else {
			if (Integer.parseInt(yearcard_times) > 365) {
				logger.error("年卡有效次数超过限制,最大为365次！");
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			}
		};
		//根据target_type 判断hierarchy是组织的还是设备的
		if (!"1".equals(target_type) && !"2".equals(target_type)) { // 组织hierarchy
			logger.error("target_type参数非法");
			datas.put(CODE._40002.getCode(), CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		}
		// String company_hierarchy = "";
		
		String ne_id = ids[ids.length-1];
		String company_id = ids[ids.length-2];
		Map<String, Object> companymap = getOrgUserServiceImpl().loadOrginfo(company_id);
		if (null == companymap || companymap.size() == 0) {
			logger.error("参数非法;hierarchy="+hierarchy+",不存在");
			datas.put("code", CODE._40002.getCode());
			datas.put("msg", CODE._40002.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		}
		List<Map<String,String>> resList = new ArrayList<Map<String,String>>();
		Map<String,String> resMap = new HashMap<String,String>();
		if("1".equals(target_type)){//组织
			resMap.put("res_id", company_id);
			resMap.put("hierarchy", companymap.get("hierarchy").toString());
		}else{//设备
			Map<String, Object> ne = getDeviceServiceImpl().findNeByNeId(ne_id);
			if (null == ne || ne.size() == 0) {
				logger.error("参数非法;hierarchy="+hierarchy+",不存在");
				datas.put("code", CODE._40002.getCode());
				datas.put("msg", CODE._40002.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			}
			resMap.put("res_id", ne_id);
			resMap.put("hierarchy", ne.get("hierarchy").toString());
		}
		resMap.put("target_type", target_type);
		resMap.put("create_by", create_by);
		resMap.put("create_date", create_date);
		resList.add(resMap);

		String batch_count = "1"; 	// 批次数量：钉死，只允许1次
		String batch_cnt = "1"; 	// 年卡个数：钉死，只允许1个
		String yearcard_type = "1"; // 年卡类型新增默认为1年卡：这个是年卡类型，目前只支持类型 "1"
		String enable_status = "1"; // 使能状态,0：禁止 ；1：使能 ：创建默认为"1"
		String left_times = yearcard_times; // 年卡剩余次数（创建时，默认等于年卡次数yearcard_times）
		

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("left_times", left_times);
		map.put("target_type", target_type);
		map.put("enable_status", enable_status);
		map.put("batch_count", batch_count);
		map.put("buyer_id", company_id);
		map.put("buyer_hierarchy", companymap.get("hierarchy").toString());
		map.put("batch_cnt", batch_cnt);
		map.put("yearcard_type", yearcard_type);
		map.put("create_by", create_by);
		map.put("create_date", create_date);
		map.put("start_time", start_time);
		map.put("end_time", end_time);
		map.put("yearcard_times", yearcard_times);
		map.put("valid_duration", valid_duration);
		map.put("remark", "接口创建");
		map.put("resList", resList);
		try {
			String msg = getStatMgrServiceImpl().addYearCard(map);
			logger.info("开始");
			String batch_no = "";
			
			List<Map<String, Object>> backList = (List<Map<String, Object>>) map.get("list");
			if (null == backList || backList.size() == 0) {
				logger.error("批次创建失败");
				datas.put("code", CODE._300.getCode());
				datas.put("msg", CODE._300.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			};
			batch_no = (String) backList.get(0).get("batch_no");
			
			List<Map<String,String>> detailMap = getStatMgrServiceImpl().getPasswdvalByBatchNo(batch_no);
			if(detailMap==null || detailMap.size()==0) {
				logger.error("该批次(" + batch_no + ")下未成功创建年卡码");
				datas.put("code", CODE._500.getCode());
				datas.put("msg", CODE._500.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			}
			detailMap.get(0).put("batch_no", batch_no);
			logger.info("结束");
			
			if (msg.equals("success")) {
				datas.put("code", CODE._200.getCode());
				datas.put("msg", CODE._200.getMsg());
				datas.putAll(detailMap.get(0));
				returnJsonDataNoCount(response, datas);
				return;
			} else {
				datas.put("code", CODE._300.getCode());
				datas.put("msg", CODE._300.getMsg());
				returnJsonDataNoCount(response, datas);
				return;
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			datas.put("code", CODE._500.getCode());
			datas.put("msg", CODE._500.getMsg());
			returnJsonDataNoCount(response, datas);
			return;
		}
	}

	/**
	 * 返回值方法
	 * @param response
	 * @param datas
	 */
	public void returnJsonDataNoCount(HttpServletResponse response, Map<String, String> datas) {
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

	private StatMgrServiceImpl getStatMgrServiceImpl() {
		StatMgrServiceImpl ss = (StatMgrServiceImpl) AppContextAware.getBean("statMgrServiceImpl");
		return ss;
	}

	private IOrgUserService getOrgUserServiceImpl() {
		IOrgUserService ps = (OrgUserServiceImpl) AppContextAware.getBean("orgUserServiceImpl");
		return ps;
	}

	private DeviceServiceImpl getDeviceServiceImpl() {
		DeviceServiceImpl ds = (DeviceServiceImpl) AppContextAware.getBean("deviceServiceImpl");
		return ds;
	}
}
