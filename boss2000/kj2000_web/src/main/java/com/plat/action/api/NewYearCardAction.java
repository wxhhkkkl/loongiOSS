package com.plat.action.api;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.alibaba.fastjson.JSON;
import com.plat.common.CODE;
import com.plat.model.plat.PlatUser;
import com.plat.service.IOrgUserService;
import com.plat.service.impl.DeviceServiceImpl;
import com.plat.service.impl.OrgUserServiceImpl;
import com.plat.service.impl.StatMgrServiceImpl;
import com.plat.service.plat.PlatUserService;
import com.plat.util.AppContextAware;
import com.plat.util.CipherUtil;
import com.plat.util.ConvertUtil;
import com.plat.util.DataUtil;
import com.plat.util.DateUtil;
import com.plat.util.HttpUtil;
import com.plat.util.JsonDateValueProcessor;
import com.plat.util.sys.SysProperty;
import com.plat.util.vo.Result;

@Controller
@Scope(value = "prototype")
public class NewYearCardAction extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private Logger logger = Logger.getLogger(YearCardAction.class);

	public NewYearCardAction() {
		super();
	}

	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) {
		logger.info("NewYearCardAction.doPost");
		Result<Map<String, String>> result = new Result<Map<String, String>>();
		result.success("操作成功!");
		Map<String, Object> params = changeJson(request,response,result);
		if(params==null){
			return;
		}
		dealYearCardOrder(response, params,result);
	}

	// 以下
	@Override
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		logger.info("NewYearCardAction.doGet");
//		Map<String, String> params = getParameterFormUrlEncoded(request
//				.getParameterMap());
//		dealYearCardOrder(response, params);
	}

	private void dealYearCardOrder(HttpServletResponse response,
			Map<String, Object> params,Result<Map<String, String>> result) {
		logger.info("NewYearCardAction 导入参数为："+ ConvertUtil.map2jsonstr(params));
		
		Map<String, Object> order = new HashMap<String, Object>();//订单信息
		Map<String, Object> map = verifiesParams(response, params, result,order);
		if(map==null){
			logger.info("NewYearCardAction.buyYearCard 校验不通过，结束");
			return;
		}
		
		String batchNo = checkOrderNum(response, result, order);
		if(batchNo!=null){
			List<String> passwdList = getDetailByBatchNo(response, result,batchNo);
			logger.info("结束执行购买VIP卡逻辑:订单号已存在");
			result.setMessage("订单已存在");
			Map<String, String> data = sendData(response, result, batchNo,passwdList);
			return;
		}
		
		Map<String, String> resultMap = buyYearCard(response, result, map);
		//订单信息
		createMarketGoodsPayOrder(result, order, resultMap);
	}

	private String checkOrderNum(HttpServletResponse response, Result<Map<String, String>> result,
			Map<String, Object> order) {
		//判断是否订单已存在
		try {
			Map<String, Object> orderSearch = new HashMap<String, Object>();//订单信息
			//订单数据
			orderSearch.put("orderNum", order.get("orderNum"));
			orderSearch.put("buyerCompanyId", order.get("buyerCompanyId"));
			orderSearch.put("payStatus", 2);
			orderSearch.put("orderStatus", 2);
			String urlPath = SysProperty.getInstance().getValue("platboot.marketGoodsPayOrder");
			String resultJson = HttpUtil.sendSyncPostCard(urlPath+"queryByGoodsNo",  JSONObject.fromObject(orderSearch));
			if(StringUtils.isNotBlank(resultJson)){
				Result object  = JSON.parseObject(resultJson,Result.class);
				if(object!=null && object.isSuccess()){
					com.alibaba.fastjson.JSONArray mgpoArr = (com.alibaba.fastjson.JSONArray) object.getResult();
					if(mgpoArr==null || mgpoArr.size()==0){//已有订单 发回原数据
						return null;		
					}
//				if(order.get("payNum")!=null && !"".equals(order.get("payNum").toString().trim())){
//				for(int i=0;i<mgpoArr.size();i++) {
//					com.alibaba.fastjson.JSONObject jo = mgpoArr.getJSONObject(i);
//					//判断支付流水号是否一致
//					if(jo.containsKey("payNum")){
//						String payNum = jo.getString("payNum");
//						if(StringUtils.isNotBlank(payNum)){
//							if(order.get("payNum").toString().equals(payNum)){
//								if(jo.containsKey("goodsNo")){
//									return jo.getString("goodsNo");
//								}
//								
//							};
//						}else{//库里订单为空
//							
//						}
//						
//					}
//				}
					return mgpoArr.getJSONObject(0).getString("goodsNo");	
				}
			}
		} catch (Exception e) {
			logger.error("订单异常",e);
			result.error500("订单异常，请联系管理员");
			returnJsonDataNoCount(response, result);
			return null;
		}
		logger.error("订单异常，请联系管理员");
		result.error500("订单异常，请联系管理员");
		returnJsonDataNoCount(response, result);
		return null;
	}

	private void createMarketGoodsPayOrder(Result<Map<String, String>> result,
			Map<String, Object> order, Map<String, String> resultMap) {
		//写入VIP卡批次号
		if(result.isSuccess()){
			order.put("goodsNo", resultMap.get("batchNo"));
			order.put("orderStatus", 2);
		}else{
			order.put("orderStatus", 1);
			order.put("orderResultDesc", result.getMessage());
		}
		String urlPath = SysProperty.getInstance().getValue("platboot.marketGoodsPayOrder");
		HttpUtil.sendAsyncPostCard(urlPath+"add", order);
	}

	private Map<String, String> buyYearCard(HttpServletResponse response, Result<Map<String, String>> result,
			Map<String, Object> map) {
		try {
			logger.info("开始执行购买VIP卡逻辑");
			String msg = getStatMgrServiceImpl().addYearCard(map);
			if (!"success".equals(msg)) {
				logger.error("msg=" + msg);
				result.error500("购买失败，未知错误，msg=" + msg);
				returnJsonDataNoCount(response, result);
				return null;
			}
			String batch_no = "";
			List<Map<String, Object>> backList = (List<Map<String, Object>>) map.get("list");
			if (null == backList || backList.size() == 0) {
				logger.error("批次购买失败");
				result.error500("购买失败：未知错误，batch=0");
				returnJsonDataNoCount(response, result);
				return null;
			}
			;
			batch_no = (String) backList.get(0).get("batch_no");

			List<String> passwdList = getDetailByBatchNo(response, result,batch_no);
			logger.info("结束执行购买VIP卡逻辑");
			Map<String, String> data = sendData(response, result, batch_no,passwdList);
			return data;
		} catch (Exception e) {
			logger.error("购买VIP卡失败", e);
			result.error500("购买失败：未知错误," + e.getMessage());
			returnJsonDataNoCount(response, result);
			return null;
		}
	}

	private Map<String, String> sendData(HttpServletResponse response,
			Result<Map<String, String>> result, String batch_no, List<String> passwdList) {
		Map<String, String> data = new HashMap<String, String>();
		data.put("batchNo", batch_no);
		data.put("passwdVal", ConvertUtil.transListToString(passwdList));
		result.setResult(data);
		
		returnJsonDataNoCount(response, result);
		return data;
	}

	private List<String> getDetailByBatchNo(HttpServletResponse response,
			Result<Map<String, String>> result, String batch_no) {
		List<Map<String, String>> detailMap = getStatMgrServiceImpl().getPasswdvalByBatchNo(batch_no);
		if (detailMap == null || detailMap.size() == 0) {
			logger.error("该批次(" + batch_no + ")下未成功购买VIP卡");
			result.error500("购买失败：未知错误，detail");
			returnJsonDataNoCount(response, result);
			return null;
		}
		List<String> passwdList = new ArrayList<String>();
		for (Map<String, String> detail : detailMap) {
			passwdList.add(detail.get("passwd_val"));
		}
		return passwdList;
	}

	private Map<String, Object> verifiesParams(HttpServletResponse response,
			Map<String, Object> params, Result<Map<String, String>> result,Map<String, Object> order) {
		Map<String, Object> map;
		try {
			String username = (String) params.get("username");
			// 判断接收参数是否为空
			if (username == null || username.trim() == "") {
				logger.error("当前登陆账户为空");
				result.error500(CODE._40001.getMsg());
				returnJsonDataNoCount(response, result);
				return null;
			}
			//校验空值
			if (params.get("sign") == null ||params.get("timestamp") == null ||params.get("batchCnt") == null ||params.get("orderNum") == null ) {
				logger.error("缺少必要参数");
				result.error500(CODE._40001.getMsg());
				returnJsonDataNoCount(response, result);
				return null;
			};
			Integer target_type =  MapUtils.getInteger(params, "targetType");//发放对象类型target_type为空,设置默认值1
			if(target_type==null){
				target_type=1;
			}
			if (target_type!=1 && target_type!=2) {// 组织
				logger.error("不支持的targetType类型");
				result.error500("不支持的targetType类型");
				returnJsonDataNoCount(response, result);
				return null;
			}
			Integer yearcard_type =  MapUtils.getInteger(params, "yearcardType",1);//VIP卡类型,1：VIP卡 
			
			if (yearcard_type!=1) {// 组织
				logger.error("不支持的yearcardType类型");
				result.error500("不支持的yearcardType类型");
				returnJsonDataNoCount(response, result);
				return null;
			}
			
			Integer yearcard_times =  MapUtils.getInteger(params, "yearcardTimes",12);//VIP卡次数yearcard_times为空,设置默认值12
			
			if (yearcard_times>1001||yearcard_times<1) {// 组织
				logger.error("不支持的validDuration值范围[1,1000]");
				result.error500("不支持的validDuration值范围[1,1000]");
				returnJsonDataNoCount(response, result);
				return null;
			}
			Integer valid_duration =  MapUtils.getInteger(params, "validDuration",365);
			
			if (valid_duration<0) {
				logger.error("不支持的validDuration值范围");
				result.error500("不支持的validDuration值范围");
				returnJsonDataNoCount(response, result);
				return null;
			}
			String start_time =null ;
			String end_time = null;
			Integer batch_cnt =MapUtils.getInteger(params, "batchCnt",1);
			if (batch_cnt < 1) {
				logger.error("购买卡数量范围不正确");
				result.error500("购买卡数量范围不正确");
				returnJsonDataNoCount(response, result);
				return null;
			}
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date sDate = null;
			start_time = MapUtils.getString(params, "startTime");
			if (StringUtils.isBlank(start_time)) {
				logger.info("开始时间start_time为空,设置默认值当前时间");
				sDate = new Date();
				start_time = sdf.format(sDate);
			}else{
				sDate = sdf.parse(start_time);
			};
			end_time = MapUtils.getString(params, "endTime");
			Date eDate = null;
			if (StringUtils.isBlank(end_time)) {
				logger.info("结束时间end_time为空,设置默认值为starttime加一年");
				Calendar rightNow = Calendar.getInstance();
				rightNow.setTime(new Date());
				rightNow.add(Calendar.YEAR, 1);// 日期加1年
				eDate = rightNow.getTime();
				end_time = sdf.format(eDate);
			}else{
				eDate = sdf.parse(end_time);
			};
			if(DateUtil.diffDate(eDate, sDate)<0){
				logger.error("绑卡有效期范围不正确");
				result.error500("绑卡有效期范围不正确");
				returnJsonDataNoCount(response, result);
				return null;
			}
			PlatUser platUser = getPlatUserService().findByUserName(username);
			if (platUser == null) {
				logger.error("账号或密码不正确");
				result.error500("账号或密码不正确");
				returnJsonDataNoCount(response, result);
				return null;
			}
			Object timestamp = params.get("timestamp");
			String sign = (String) params.get("sign");
			String md5 = "";
			try {
				md5 = CipherUtil.md5(username + "#" + platUser.getPassword() + "#"+ timestamp);
			} catch (Exception e1) {
				logger.error("解析sign失败", e1);
			}
			if (!md5.equals(sign)) {
				logger.error("账号或密码不正确");
				result.error500("账号或密码不正确");
				returnJsonDataNoCount(response, result);
				return null;
			}
			String hierarchy = platUser.getHierarchy();
			String buyer_hierarchy = hierarchy;
			String res_id = platUser.getOrgId().toString();//有可能是设备
			String buyer_id = res_id;
			if (params.get("companyId")!=null) {
				res_id = params.get("companyId").toString();
				Map<String, String> searchmap = new HashMap<String, String>();
				searchmap.put("hierarchy", hierarchy);
				Map<String, Object> resMap = null;
				if(target_type==1){
					searchmap.put("company_id", buyer_id);
					List<Map<String, Object>> resMapList = getOrgUserServiceImpl().findCompanyInfo(searchmap);
					if(resMapList==null || resMapList.size()==0){
						logger.error("参数非法;companyId=" + buyer_id + ",不存在");
						result.error500("参数非法;companyId=" + buyer_id + "");
						returnJsonDataNoCount(response, result);
						return null;
					}
					resMap = resMapList.get(0);
					buyer_hierarchy = resMap.get("hierarchy").toString();
					buyer_id = resMap.get("company_id").toString();
				}else{
					if(DataUtil.isStr2Num(buyer_id)){
						resMap = getDeviceServiceImpl().findNeByNeId(buyer_id);
					}else{
						searchmap.put("ne_no", buyer_id);
						resMap = getDeviceServiceImpl().findNeByNeNo(searchmap);
					}
					Map<String, Object> companyMap = getOrgUserServiceImpl().loadOrginfo(resMap.get("company_id").toString());
					if (null == resMap || resMap.size() == 0) {
						logger.error("参数非法;companyId=" + buyer_id + ",不存在");
						result.error500("参数非法;companyId=" + buyer_id + "");
						returnJsonDataNoCount(response, result);
						return null;
					}
					buyer_hierarchy = companyMap.get("hierarchy").toString();
					buyer_id = companyMap.get("company_id").toString();
					res_id = resMap.get("ne_id").toString();
				}
				hierarchy = resMap.get("hierarchy").toString();
			}
			
			String create_date = DateUtil.getCurrentTime();// 购买时间（当前时间）
			
			List<Map<String, Object>> resList = new ArrayList<Map<String, Object>>();
			Map<String, Object> resMap = new HashMap<String, Object>();
			resMap.put("res_id", res_id);
			resMap.put("hierarchy", hierarchy);
			resMap.put("target_type", target_type);
			resMap.put("create_by", platUser.getUserId().toString());
			resMap.put("create_date", create_date);
			resList.add(resMap);
			int batch_count =1; // 批次数量：钉死，只允许1次
			int enable_status = 1; // 使能状态,0：禁止 ；1：使能 ：购买默认为"1"
			int left_times = yearcard_times; // VIP卡剩余次数（购买时，默认等于VIP卡次数yearcard_times）
			
			map = new HashMap<String, Object>();
			map.put("left_times", left_times);
			map.put("target_type", target_type);
			map.put("enable_status", enable_status);
			map.put("batch_count", batch_count);
			map.put("batch_cnt", batch_cnt);
			map.put("buyer_id", buyer_id);
			map.put("buyer_hierarchy", buyer_hierarchy);
			map.put("yearcard_type", yearcard_type);
			map.put("create_by", platUser.getUserId().toString());
			map.put("create_date", create_date);
			map.put("start_time", start_time+" 00:00:00");
			map.put("end_time", end_time+" 23:59:59");
			map.put("yearcard_times", yearcard_times);
			map.put("valid_duration", valid_duration);
			map.put("remark", "API购买,来自：" + platUser.getOrgName());
			map.put("resList", resList);
			
			
			//订单数据
			order.put("orderNum", params.get("orderNum"));
			order.put("buyerCompanyId", map.get("buyer_id"));
			order.put("buyerHierarchy", map.get("buyer_hierarchy"));
			order.put("payStatus", 2);
			order.put("orderStatus", 2);
			
			order.put("goodsCnt", map.get("batch_cnt"));
			order.put("goodsType", 1);//类型：1VIP卡/记名计次卡
			order.put("salesChannel", 1);//销售渠道 1 第三方API渠道
			order.put("payPrice", params.get("payPrice"));
			order.put("shopName", params.get("shopName"));
			order.put("salesman", params.get("salesman"));
			order.put("salemanTel", params.get("salemanTel"));
			
			order.put("payNum", params.get("payNum"));
			order.put("orderTime", params.get("orderTime"));
			order.put("payTime", params.get("orderTime"));
			order.put("commodityName","VIP卡");
			order.put("payType", 100);
			
			order.put("orderInfo", JSONObject.fromObject(params).toString());
			//		order.put("orderResultDesc", 100);
			order.put("createDate", create_date);
			order.put("createBy", platUser.getUserId().toString());
		} catch (Exception e) {
			logger.error("参数解析错误:",e);
			result.error500("参数解析错误:" + e.getMessage());
			returnJsonDataNoCount(response, result);
			return null;
		}
		
		
		
		
		return map;
	}

	/**
	 * Servlet获取参数Map,支持GET请求，支持POST表单提交
	 * 
	 * @param request
	 * @return
	 */
	private static Map<String, String> getParameterFormUrlEncoded(Map properties) {
		Map<String, String> returnMap = new HashMap<String, String>();
		Iterator entries = properties.entrySet().iterator();
		Entry entry;
		String key = "";
		String value = "";

		while (entries.hasNext()) {
			entry = (Entry) entries.next();
			key = (String) entry.getKey();
			value = getStrValue(entry.getValue());
			returnMap.put(key, value);
		}
		return returnMap;
	}

	private static String getStrValue(Object valueObj) {
		String value = "";
		if (null == valueObj) {
			value = "";
		} else if (valueObj instanceof String[]) {
			String[] values = (String[]) valueObj;
			for (int i = 0; i < values.length; i++) {
				value = values[i] + ",";
			}
			value = value.substring(0, value.length() - 1);
		} else {
			value = valueObj.toString().trim();
		}
		return value;
	}

	/**
	 * 返回值方法
	 * 
	 * @param response
	 * @param datas
	 */
	public void returnJsonDataNoCount(HttpServletResponse response, Object datas) {
		try {
			JsonConfig jsonConfig = new JsonConfig();
			jsonConfig.registerJsonValueProcessor(Timestamp.class,
					new JsonDateValueProcessor());
			String jsonStr = JSONObject.fromObject(datas, jsonConfig)
					.toString();
			response.setContentType("application/json;charset=utf-8");
			response.getWriter().write(jsonStr);
		} catch (Exception e) {
			logger.error("返回值方法出错！");
		}
	}

	private Map<String, Object> changeJson(HttpServletRequest request,HttpServletResponse response,Result<Map<String, String>> result) {
		JSONObject json = new JSONObject();
		BufferedReader br;
		Map<String, Object> map = new HashMap<>();
		try {
			br = new BufferedReader(new InputStreamReader(
					(ServletInputStream) request.getInputStream()));
			String line = null;
			StringBuilder sb = new StringBuilder();

			while ((line = br.readLine()) != null) {
				sb.append(line);
			}
			logger.warn("json:" + sb.toString());
			json = JSONObject.fromObject(sb.toString());
			map = JsonToMap(json);
		} catch (Exception e) {
			logger.error("参数解析错误:",e);
			result.error500("参数解析错误:" + e.getMessage());
			returnJsonDataNoCount(response, result);
			return null;
		}
		return map;
	}

	public Map<String, Object> JsonToMap(JSONObject j) {
		Map<String, Object> map = new HashMap<>();
		Iterator<String> iterator = j.keys();
		while (iterator.hasNext()) {
			String key = (String) iterator.next();
			Object value = j.get(key);
			map.put(key, value);
		}
		return map;
	}
	
	
	
	private PlatUserService getPlatUserService() {
		PlatUserService ss = (PlatUserService) AppContextAware.getBean("platUserServiceImpl");
		return ss;
	}

	private StatMgrServiceImpl getStatMgrServiceImpl() {
		StatMgrServiceImpl ss = (StatMgrServiceImpl) AppContextAware
				.getBean("statMgrServiceImpl");
		return ss;
	}

	private IOrgUserService getOrgUserServiceImpl() {
		IOrgUserService ps = (OrgUserServiceImpl) AppContextAware
				.getBean("orgUserServiceImpl");
		return ps;
	}

	private DeviceServiceImpl getDeviceServiceImpl() {
		DeviceServiceImpl ds = (DeviceServiceImpl) AppContextAware
				.getBean("deviceServiceImpl");
		return ds;
	}
}
