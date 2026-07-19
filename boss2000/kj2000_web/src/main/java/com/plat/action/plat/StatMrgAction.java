package com.plat.action.plat;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import net.sf.json.JSONObject;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.stereotype.Controller;

import com.github.binarywang.wxpay.bean.result.WxPayOrderQueryResult;
import com.github.binarywang.wxpay.exception.WxPayException;
import com.github.binarywang.wxpay.service.WxPayService;
import com.plat.action.BaseAction;
import com.plat.service.ICommandPayService;
import com.plat.service.ICommandService;
import com.plat.service.IDeviceService;
import com.plat.service.IOrgUserService;
import com.plat.service.IPayOrderService;
import com.plat.service.IStatMgrService;
import com.plat.util.DateUtil;
import com.plat.util.WxUtil;
import com.plat.util.export.ExcelUtil;

@Controller
public class StatMrgAction extends BaseAction{

	@Resource
	private ICommandService cmdservice;
	@Resource
	private IStatMgrService statService; 
	@Resource
	private IOrgUserService orgUserService;
	@Resource
	private ExcelUtil excelUtil;
	@Resource
	private IPayOrderService payOrderServiceImpl;
	@Resource
	private ICommandPayService commandPayService;
	@Resource
	private IDeviceService deviceService;
	
	private Logger logger = Logger.getLogger(StatMrgAction.class);
		
	
	
	public void voltagestat(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String nextPageType = request.getParameter("nextPageType");
		String company_name = request.getParameter("company_name");
		String starttime  = request.getParameter("starttime");
		String endtime  = request.getParameter("endtime");
		String  device_voltage = request.getParameter("device_voltage");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("company_name", company_name);
		map.put("starttime", starttime);
		map.put("endtime", endtime);
		map.put("device_voltage", device_voltage);
		map.put("start", start);
		map.put("limit", limit);
		Integer cnt = statService.voltagestatcnt(map);
		List<Map<String, Object>> statlist = statService.voltagestat(map );
		this.returnJsonData(statlist,cnt);
	}
	
	
	public void devicestatStore(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String nextPageType = request.getParameter("nextPageType");
		String company_name = request.getParameter("company_name");
		String starttime  = request.getParameter("starttime");
		String endtime  = request.getParameter("endtime");
		String  work_hour = request.getParameter("work_hour");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("company_name", company_name);
		map.put("starttime", starttime);
		map.put("endtime", endtime);
		map.put("work_hour", work_hour);
		map.put("start", start);
		map.put("limit", limit);
		Integer cnt = statService.devicestatStoreCnt(map);
		List<Map<String, Object>> devicelist = statService.devicestatStore(map);
		this.returnJsonData(devicelist,cnt);
	}
	
	
	
	/**
	 * 设备统计报表
	 */
	public void devicetimestat(){
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		String startime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		StringBuffer datasb = new StringBuffer();
		datasb.append("<?xml version='1.0' encoding='utf-8'?>");
		datasb.append("<chart caption='time stat' yaxisname='hour' numberprefix='$' yaxismaxvalue='250000' showborder='0' theme='fint'>");
		datasb.append( "<set label='" + ne_no + "' value='150000' tooltext='Occupancy: 77%{br}Revenue:$250k{br}3 conferences hosted!' />");
		datasb.append( "<set label='Dev2' value='130000' tooltext='Occupancy: 64%{br}Revenue:$130k{br}Lean summer period!' />");
		datasb.append( "<set label='Dev3' tooltext='Occupancy: 44%{br}Revenue: $80k{br}Reason: Renovating the Lobby' value='95000' />");
		datasb.append( "<set label='Dev4' value='170000' tooltext='Occupancy: 73%{br}Revenue:$170k{br}Anniversary Discount: 25%' />");
		datasb.append( "<set label='Dev5' value='155000' tooltext='Occupancy: 70%{br}Revenue:$155k{br}2 conferences cancelled!' />");
		datasb.append( "<set label='Dev6' value='230000' tooltext='Occupancy: 95%{br}Revenue:$230k{br}Crossed last year record!' />");
		datasb.append( "</chart>");
		this.returnXmlDirect(datasb.toString());
	}
	
	
	/**
	 * 设备工时统计
	 */
	public void deviceTimeStatStore(){
		HttpServletRequest request = this.getHttpServletRequest();

		
		String ne_no = request.getParameter("ne_no");
		String startime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		Map<String, String> statmap = new HashMap<String, String>();
		statmap.put("ne_no", ne_no);
		statmap.put("starttime", startime);
		statmap.put("endtime", endtime);
		List<Map<String, Object>> timelist = statService.deviceStatWorkTime(statmap );
		this.returnJsonDataNoCount(timelist);
	}
	
	
	/**
	 * 设备工时统计
	 */
	public void deviceStatStopime(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		
		String company_name = request.getParameter("company_name");
		String company_id = request.getParameter("company_id");
		String stop_time = request.getParameter("stop_time");
		String startime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		
		if(company_id !=null && ! "".equals(company_id)){
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			 if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : hierarchy;
			 }
		} 
		
		Map<String, String> statmap = new HashMap<String, String>();
		
		statmap.put("company_name", company_name);
		statmap.put("hierarchy", hierarchy);
		statmap.put("stop_time", stop_time);
		statmap.put("starttime", startime);
		statmap.put("endtime", endtime);
		statmap.put("start", start);
		statmap.put("limit", limit);
		
		Integer cnt = statService.deviceStatStopTimeCnt(statmap);

		List<Map<String, Object>> timelist = statService.deviceStatStopTime(statmap );
		this.returnJsonData(timelist,cnt);
	}
	
	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportExcelNe(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		
		String company_id = request.getParameter("company_id");
		String stop_time = request.getParameter("stop_time");
		String startime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");

		
		if(company_id !=null && ! "".equals(company_id)){
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			 if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : hierarchy;
			 }
		} 
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("stop_time", stop_time);
		map.put("starttime", startime);
		map.put("endtime", endtime);
		
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = statService.deviceStatStopTime(map);
		
		
		String[] columnNames = {"车ID","编号","终端编号","所属企业","地理位置",
								"定位时间","停车时间(分)","终端型号",
								"车类型","发动机编号","车架号",
								"机主","机主单位","机主电话","机主地址",
								"最新定位时间","最新设备状态","最新运动状态","最新停车时间(分)","最新位置"};
		String[] columnFields = {"car_id","car_number","ne_no","company_name","geographical_address",
				"device_locate_time","stop_time","ne_model_id",
				"car_model","motor_type","motor_number",
				"owner","owner_company","owner_tel","owner_address",
			    "ndevice_locate_time","ndevice_status","nmove_status","nstop_time","ngeographical_address"};	
		
		//String[] mergeFields ={"car_id","car_number"};
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = new ExcelUtil().exportExcel(nelist, columnNames, columnFields, mergeFields, hiddenFields, 3, 1, "列表", "信息");
		this.returnExcel(workBook,"信息");
	}
	/**
	 * 组织场景汇总  底部汇总，废弃
	 */
	public void findSumCompanyForScene(){
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpServletRequest request = this.getHttpServletRequest();
		String company = request.getParameter("company");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String company_id = request.getParameter("company_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("company", company);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		getSelectHierarchy(company_id, map);//add by nz
		map.put("hierarchy", hierarchy);
		thelogin = statService.findSumCompanyForScene(map);
		
		this.returnJsonDataNoCount(thelogin);
		
		
		
	}
	
	
	/**
	 * 组织场景汇总 ，查询条件：组织,场景,日期
	 */
	public void agentCollect(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company = request.getParameter("company");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String company_id = request.getParameter("company_id");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("levelSum", isQueryChildren);
		}
		map.put("company", company);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findSummaryCompanyForScene(map);
		Integer count = statService.findSummaryCompanyForSceneCount(map);
		this.returnJsonData(thelogin, count);
		
	}
	
	/**
	 * 组织场景汇总 ，查询条件：组织,场景,日期
	 */
	public void agentCollectDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company = request.getParameter("company");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String company_id = request.getParameter("company_id");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("levelSum", isQueryChildren);
		}
		map.put("company", company);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
	    map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findSummaryCompanyForScene(map);
		String[] columnNames = {"组织名称","客户编码","设备台数","场景","总检测数","净检测数","现金支付数","免费支付数","口令支付数","年卡支付数",
		"支付金额","转化率","客单价","单台日产出"};
		String[] columnFields = {"company_name","company_code","device_cnt","name","inspect_count","valid_inspect_count","wxpay_count","firstfree_count","password_count","yearcard_count",
		"pay_sum","trans","singlePrice","output"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "组织场景汇总", "列表", "信息");
	}
	
	/**
	 *统计管理的设备收入汇总（支付方式）
	 */
	public void devicestatEquipmentIncomeDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_id = request.getParameter("company_id");
		String company_name = encodeString(request.getParameter("company_name"));
		String sn_num = 	encodeString(request.getParameter("sn_num"));
		String pay_type = 	request.getParameter("pay_type");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String endPrice = 	request.getParameter("endPrice");
		    if(company_id == null||company_id.equals("undefined")){
		    	company_id = "";
              }
			
		    String isQueryChildren = request.getParameter("isQueryChildren");
			Map<String, String> map = new HashMap<String, String>();
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
			map.put("hierarchy", hierarchy);
			map.put("endPrice", endPrice);
			map.put("company", StringUtils.isNotBlank(company_name) ? company_name : "");
			map.put("snNum", StringUtils.isNotBlank(sn_num) ? sn_num : "");
			map.put("payType", StringUtils.isNotBlank(pay_type) ? pay_type : "");
			map.put("startPayDate", StringUtils.isNotBlank(starttime) ? starttime : "");
			map.put("endPayDate", StringUtils.isNotBlank(endtime) ? endtime : "");
			map.put("firstIndex", "0");
			map.put("pageSize", "65535");//最多导出65535（一个sheet页）
			thelogin = statService.deviceStatEquipmentIncome(map);
			List<Map<String, Object>> sumList = statService.deviceStatEquipmentIncomeSelect(map);
			Map<String, Object> SumMap = sumList.get(0);
			Object je= SumMap.get("priceSum");
			Object dd= SumMap.get("countSum");
			Object tj = "本次导出金额总计："+je+"元,订单总计："+dd+"单";
			Map<String, Object> addMap = new HashMap<String,Object>();
			addMap.put("gather", tj);
			thelogin.add(addMap);
			String[] columnNames = {"一级组织","客户编码","组织名称","SN码","设备别名","支付方式","金额",
					"订单数量",""};
			
			String[] columnFields = {"province_company_name","province_company_code","company_name","sn_num","alias","pay_type","pay_sum",
			"pay_count","gather"};	
		
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "设备收入汇总", "列表", "信息");
			
	}
	
	
	
	/**
	 *统计管理的设备收入汇总（支付方式）
	 */
	public void devicestatEquipmentIncome(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			String company_id = request.getParameter("company_id");
			String endPrice = request.getParameter("endPrice");
			String company_name = request.getParameter("company_name");
			String sn_num = 	request.getParameter("sn_num");
			String pay_type = 	request.getParameter("pay_type");
			String starttime = 	request.getParameter("starttime");
			String endtime = 	request.getParameter("endtime");
			if(company_id == null||company_id.equals("undefined")){
		    	company_id = "";
              }
			String isQueryChildren = request.getParameter("isQueryChildren");
			Map<String, String> map = new HashMap<String, String>();
			
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
			map.put("company", StringUtils.isNotBlank(company_name) ? company_name : "");
			map.put("snNum", StringUtils.isNotBlank(sn_num) ? sn_num : "");
			map.put("payType", StringUtils.isNotBlank(pay_type) ? pay_type : "");
			map.put("startPayDate", StringUtils.isNotBlank(starttime) ? starttime : "");
			map.put("endPayDate", StringUtils.isNotBlank(endtime) ? endtime : "");
			map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
			map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
			map.put("endPrice", endPrice);
			thelogin = statService.deviceStatEquipmentIncome(map);
			Integer cnt =	statService.findSummaryReportCount(map);
		this.returnJsonData(thelogin, cnt);
	}
	/**
	 *区域设备收入汇总
	 */
	public void devicestatFacilityIncome(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String province_id = request.getParameter("province_id");
		String city_id= request.getParameter("city_id");
		String region_id = request.getParameter("region_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String nextPageType = request.getParameter("nextPageType");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String sn_num = 	request.getParameter("sn_num");
		String pay_type = 	request.getParameter("pay_type");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		if(company_id == null||company_id.equals("undefined")){
			company_id = "";
		}
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
		}
			if(nextPageType.equals("search")){
				map.put("company_name", company_name);
			}
			map.put("province_id", province_id);
			map.put("city_id", city_id);
			map.put("region_id", region_id);
		map.put("company", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("snNum", StringUtils.isNotBlank(sn_num) ? sn_num : "");
		map.put("payType", StringUtils.isNotBlank(pay_type) ? pay_type : "");
		map.put("startPayDate", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endPayDate", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
		map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
		thelogin = statService.deviceStatEquipmentIncome(map);
		Integer cnt =	statService.findSummaryReportCount(map);
		this.returnJsonData(thelogin, cnt);
	}

	/**
	 *统计管理的设备收入汇总（支付方式） 底部汇总
	 */
	public void deviceStatEquipmentIncomeSelect(){
			HttpServletRequest request = this.getHttpServletRequest();
			List<Map<String, Object>>  thelogin = new ArrayList<>();
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		    String company_id = request.getParameter("company_id");
			String company_name = request.getParameter("company_name");
			String sn_num = 	request.getParameter("sn_num");
			String endPrice = 	request.getParameter("endPrice");
			String pay_type = 	request.getParameter("pay_type");
			String starttime = 	request.getParameter("starttime");
			String endtime = 	request.getParameter("endtime");
			
			if(company_id == null||company_id.equals("undefined")){
		    	company_id = "";
              }
			String isQueryChildren = request.getParameter("isQueryChildren");
			Map<String, String> map = new HashMap<String, String>();
			
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
			map.put("company", StringUtils.isNotBlank(company_name) ? company_name : "");
			map.put("snNum", StringUtils.isNotBlank(sn_num) ? sn_num : "");
			map.put("payType", StringUtils.isNotBlank(pay_type) ? pay_type : "");
			map.put("startPayDate", StringUtils.isNotBlank(starttime) ? starttime : "");
			map.put("endPayDate", StringUtils.isNotBlank(endtime) ? endtime : "");
			map.put("endPrice", endPrice);
			getSelectHierarchy(company_id, map);//add by nz
			map.put("hierarchy",hierarchy);
			thelogin = statService.deviceStatEquipmentIncomeSelect(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	
	/**
	 *设备场景汇总  底部汇总，
	 */
	public void findSumDeviceForScene(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = request.getParameter("snNum");
		String device_type_id = request.getParameter("device_type_id");
		String company_id = request.getParameter("company_id");
		if (company_id == null ||company_id.equals("undefined")) {
			company_id = "";
		}
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String endPrice = request.getParameter("endPrice");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("snNum", snNum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
		map.put("device_type_id", device_type_id);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findSumDeviceForScene(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	/**
	 * 设备场景汇总
	 */
	public void findSummaryDeviceForScene(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = request.getParameter("snNum");
		String company_id = request.getParameter("company_id");
		if (company_id == null ||company_id.equals("undefined")) {
			company_id = "";
		}
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String device_type_id = request.getParameter("device_type_id");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String endPrice = request.getParameter("endPrice");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("snNum", snNum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		map.put("device_type_id", device_type_id);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findSummaryDeviceForScene(map);
		Integer count = statService.findSummaryDeviceForSceneCount(map);
		this.returnJsonData(thelogin,count);
		
	}
	
	/**
	 * 资源方设备场景汇总DC
	 */
	public void findResourceDeviceForSceneDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String snNum = encodeString(request.getParameter("ne_no"));
		String endPrice = request.getParameter("endPrice");
		String device_type_id = request.getParameter("device_type_id");
		String company = encodeString(request.getParameter("company_name"));
		String startDate  = request.getParameter("starttime");
		String endDate  = request.getParameter("endtime");
		String sceneId = request.getParameter("sceneId");
		Map<String, String> map = new HashMap<String, String>();
		map.put("company", company);
		map.put("snNum", snNum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		map.put("endPrice", endPrice);
		map.put("device_type_id", device_type_id);
	    map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findResourceDeviceForScene(map);
		//导出汇总
				List<Map<String, Object>> sumList  = statService.findResourceDeviceForSceneSum(map);
				Map<String, Object> SumMap = sumList.get(0);
					Object pn= SumMap.get("priceSum");
					Object pc= SumMap.get("countSum");
				Object tj = "本次导出金额总计："+pn+"元,支付数总计"+pc+"单";
				Map<String, Object> addMap = new HashMap<String,Object>();
				addMap.put("gather", tj);
				thelogin.add(addMap);
		String[] columnNames = {"组织名称","SN码","设备别名","设备场景","总检测数","净检测数",
		"支付金额","现金支付数","免费支付数","口令支付数","年卡支付数","转化率","客单价","单台日产出","日活跃台数累计",""};
		String[] columnFields = {"company_name","sn_num","device_name","scene1_id","reportNum","valid_inspect_count",
		"totalFee","wxPay","firstfree_count","password_count","yearcard_count","trans","singlePrice","output","check_day_count","gather"};	
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "设备场景汇总", "列表", "信息");
			
	}
	
	/**
	 * 资源方设备场景汇总
	 */
	public void findResourceDeviceForScene(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = request.getParameter("ne_no");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String device_type_id = request.getParameter("device_type_id");
		String company = request.getParameter("company_name");
		String sceneId = request.getParameter("sceneId");
		String startDate  = request.getParameter("starttime");
		String endDate  = request.getParameter("endtime");
		String endPrice = request.getParameter("endPrice");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("snNum", snNum);
		map.put("company", company);
		map.put("sceneId", sceneId);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("device_type_id", device_type_id);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
		map.put("user_id", user_id);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		List<Map<String, Object>>  thelogin  = statService.findResourceDeviceForScene(map);
		Integer count = statService.findResourceDeviceForSceneCount(map);
		this.returnJsonData(thelogin,count);
	}
	/**
	 * 资源方设备场景底部汇总
	 */
	public void findResourceDeviceForSceneSum(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = request.getParameter("snNum");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String device_type_id = request.getParameter("device_type_id");
		String startDate  = request.getParameter("starttime");
		String endDate  = request.getParameter("endtime");
		String sceneId = request.getParameter("sceneId");
		String endPrice = request.getParameter("endPrice");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("snNum", snNum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		map.put("device_type_id", device_type_id);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
		map.put("user_id", user_id);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findResourceDeviceForSceneSum(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	/**
	 * 无营收设备场景汇总
	 */
	public void findNoSummaryDeviceForScene(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = request.getParameter("snNum");
		String company_id = request.getParameter("company_id");
		String device_type_id = request.getParameter("device_type_id");
		if (company_id == null ||company_id.equals("undefined")) {
			company_id = "";
		}
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String endPrice = request.getParameter("endPrice");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("snNum", snNum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("device_type_id", device_type_id);
		map.put("sceneId", sceneId);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		try {
			thelogin = statService.findNoSummaryDeviceForScene(map);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		Integer count = statService.findNoSummaryDeviceForSceneCount(map);
		
		this.returnJsonData(thelogin,count);
		
	}
	
	/**
	 * 设备场景汇总
	 */
	public void findSummaryDeviceForScenefindCMp(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = encodeString(request.getParameter("snNum"));
		String company_id = request.getParameter("company_id");
		String endPrice = request.getParameter("endPrice");
		String device_type_id = request.getParameter("device_type_id");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company = encodeString(request.getParameter("company"));
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}

		map.put("company", company);
		map.put("snNum", snNum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		map.put("endPrice", endPrice);
		map.put("device_type_id", device_type_id);
	    map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findSummaryDeviceForScene(map);
		//导出汇总
				List<Map<String, Object>> sumList  = statService.findSumDeviceForScene(map);
				Map<String, Object> SumMap = sumList.get(0);
				Object pn= SumMap.get("paySum");
				Object pc= SumMap.get("payCount");
				Object isn= SumMap.get("inspectCount");
				Object tj = "本次导出金额总计："+pn+"元,检测数总计："+isn+"单,支付数总计"+pc+"单";
				Map<String, Object> addMap = new HashMap<String,Object>();
				addMap.put("gather", tj);
				thelogin.add(addMap);
		String[] columnNames = {"一级组织","组织名称","SN码","设备别名","设备场景","总检测数","净检测数",
		"支付金额","现金支付数","免费支付数","口令支付数","年卡支付数","转化率","客单价","单台日产出","日活跃台数累计",""};

		String[] columnFields = {"province_company_name","company_name","sn_num","device_name","scene1_id","reportNum","valid_inspect_count",
		"totalFee","wxPay","firstfree_count","password_count","yearcard_count","trans","singlePrice","output","check_day_count","gather"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "设备场景汇总", "列表", "信息");
			
	}
	
	/**
	 * 无营收设备场景汇总导出
	 */
	public void findNoSummaryDeviceForScenefindCMp(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snum = request.getParameter("snNum");
		String company_id = request.getParameter("company_id");
		String device_type_id = request.getParameter("device_type_id");
		if (company_id == null ||company_id.equals("undefined")) {
			company_id = "";
		}
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String endPrice = request.getParameter("endPrice");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("snum", snum);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("device_type_id", device_type_id);
		map.put("sceneId", sceneId);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
		map.put("firstIndex","0");
		map.put("pageSize", "65535");
		String sum =   map.get("snum");
		 if (StringUtils.isNotBlank(snum)) {
			String snNum =  encodeString(sum);
			map.put("snNum", snNum);
		}
		thelogin = statService.findNoSummaryDeviceForScene(map);

		List<Map<String, Object>> forScene = statService.findNoSumDeviceForScene(map);
		Map<String,Object> addmap = new HashMap<>();
		Map<String, Object> objectMap = forScene.get(0);
		if(objectMap!=null){
			String countSum = objectMap.get("countSum").toString();
			String priceSum = objectMap.get("priceSum").toString();
			addmap.put("gather","本次查询设备总计："+countSum+"个，检测数总计："+priceSum+"个");
		}else{
			addmap.put("gather","本次查询设备总计：0个，检测数总计：0个");
		}
		thelogin.add(addmap);
		String[] columnNames = {"一级组织","组织名称","SN码","设备别名","设备场景","总检测数","年卡次数","首次免费","口令数","版本",""
				};
		
		String[] columnFields = {"province_company_name","company_name","ne_no","device_name","scene_name","inspect_count","yearcard_count","firstfree_count","password_count","device_type_id","gather"
				};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "无营收设备汇总", "列表", "信息");
		
	}
	
	/**
	 * 组织汇总 底部汇总
	 */
	public void findSumCompany(){ 
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company = request.getParameter("company");
		String company_id = request.getParameter("company_id");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("levelSum", isQueryChildren);
		}
		
		map.put("company", company);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		thelogin = statService.findSumCompany(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	/**
	 * 无营收设备的底部汇总
	 */
	public void findNoSumDeviceForScene(){ 
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String snNum = request.getParameter("snNum");
		String company_id = request.getParameter("company_id");
		String device_type_id = request.getParameter("device_type_id");
		if (company_id == null ||company_id.equals("undefined")) {
			company_id = "";
		}
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String sceneId = request.getParameter("sceneId");
		String endPrice = request.getParameter("endPrice");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
//		map.put("company", company);
		map.put("snNum", snNum);
	//	map.put("noRevenue", noRevenue);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("device_type_id", device_type_id);
		map.put("sceneId", sceneId);
		map.put("endPrice", endPrice);
		map.put("hierarchy", hierarchy);
	    map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findNoSumDeviceForScene(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	/**
	 * 运营汇总
	 */
	public void findSummayCompanyDC(){
		List<Map<String, Object>> thelogin;
		Map<String, String> map = getFindSummayCompanyMap();
	    map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findSummayCompany(map);
		
	    String[] columnNames = {"组织名称","客户编码","设备台数","总检测数","净检测数","现金支付数","免费支付数","口令支付数","年卡支付数","支付金额",
		"转化率","客单价","单台日产出","日活跃台数累计"};

		String[] columnFields = {"company_name","company_code","device_cnt","inspect_count","valid_inspect_count","wxpay_count","pay_count2","pay_count3","pay_count4","pay_sum",
		"trans","singlePrice","output","check_day_count"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "组织汇总", "列表", "信息");
		
	}
	/**
	 * 机构汇总导出
	 */
	public void findSummayOrganDC(){
		List<Map<String, Object>> thelogin;
		Map<String, String> map = getFindSummayCompanyMap();
	    map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findSummayCompany(map);
		
	    String[] columnNames = {"机构名称","设备台数","总检测数","口令/检测码支付数"};

		String[] columnFields = {"company_name","device_cnt","inspect_count","pay_count3"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "机构汇总", "列表", "信息");
		
	}
	
	private Map<String, String> getFindSummayCompanyMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company = encodeString(request.getParameter("company"));
		String company_id = request.getParameter("company_id");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String sceneId = request.getParameter("sceneId");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("levelSum", isQueryChildren);
		}
		map.put("company", company);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("sceneId", sceneId);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		return map;
	}
	
	
	
	/**
	 * 运营汇总
	 */
	public void findSummayCompany(){
		List<Map<String, Object>> thelogin;
		Map<String, String> map = getFindSummayCompanyMap();
		thelogin = statService.findSummayCompany(map);
		Integer count = statService.findSummayCompanyCount(map);
		this.returnJsonData(thelogin,count);
		
	}
	/**
	 * 业务经理汇总
	 */
	public void findSalesmanSummay(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company_id = request.getParameter("company_id");
		String salesman_code = request.getParameter("salesman_code");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> thelogin;
		
		Map<String, String> map = new HashMap<String, String>();
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("salesman_code", salesman_code);
		map.put("hierarchy", hierarchy);
		map.put("endDate", endDate);
		map.put("startDate", startDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findSalesmanSummay(map);
		Integer count = statService.findSalesmanSummayCount(map);
		this.returnJsonData(thelogin,count);
	}
	/**
	 * 业务经理日分析
	 */
	public void findSalesmanSummayDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company_id = request.getParameter("company_id");
		String salesman_code = request.getParameter("salesman_code");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> thelogin;
		Map<String, String> map = new HashMap<String, String>();
		map.put("endDate", endDate);
		map.put("startDate", startDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		map.put("hierarchy", hierarchy);
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("salesman_code", salesman_code);
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
		}
		
		thelogin = statService.findSalesmanSummayDay(map);
		Integer count = statService.findSalesmanSummayDayCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * 经理日分析 导出
	 */
	public void findSalesmanSummayDayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company_id = request.getParameter("company_id");
		String salesman_code = request.getParameter("salesman_code");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> thelogin;
		Map<String, String> map = new HashMap<String, String>();
		map.put("endDate", endDate);
		map.put("startDate", startDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		map.put("hierarchy", hierarchy);
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("salesman_code", salesman_code);
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
		}
		thelogin = statService.findSalesmanSummayDay(map);
		
		//导出汇总
		List<Map<String,Object>> mapList = statService.findSalesmanSummaySumDay(map);
		Map<String, Object> SumMap = mapList.get(0);
		Object je= SumMap.get("inspect_count");
		Object dd= SumMap.get("customer_count");
		Object tj = "本次导出检测数总计："+je+"单,用户数总计："+dd+"名";
		Map<String, Object> addMap = new HashMap<String,Object>();
		addMap.put("gather", tj);
		thelogin.add(addMap);
		
		String[] columnNames = {"机构","日期","业务经理号","业务经理名称","检测总数","用户总数",""};
		
		String[] columnFields = {"company_name","createday","salesman_code","username","inspect_count","customer_count","gather"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "业务经理汇总", "列表", "信息");
		
		
	}
	/**
	 * 业务经理汇总 导出
	 */
	public void findSalesmanSummayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company_id = request.getParameter("company_id");
		String salesman_code = request.getParameter("salesman_code");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> thelogin;
		
		Map<String, String> map = new HashMap<String, String>();
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("salesman_code", salesman_code);
		map.put("hierarchy", hierarchy);
		map.put("endDate", endDate);
		map.put("startDate", startDate);
		map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findSalesmanSummay(map);
		
		//导出汇总
				List<Map<String,Object>> mapList = statService.findSalesmanSummaySum(map);
				Map<String, Object> SumMap = mapList.get(0);
				Object je= SumMap.get("inspect_count");
				Object dd= SumMap.get("customer_count");
				Object tj = "本次导出检测数总计："+je+"单,用户数总计："+dd+"名";
				Map<String, Object> addMap = new HashMap<String,Object>();
				addMap.put("gather", tj);
				thelogin.add(addMap);
		
		String[] columnNames = {"机构","日期","业务经理号","业务经理名称","检测总数","用户总数",""};

		String[] columnFields = {"company_name","inspect_date","salesman_code","username","inspect_count","customer_count","gather"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "业务经理汇总", "列表", "信息");
					
		
	}
	
	/**
	 * 经理底部汇总
	 */
	public void findSalesmanSummaySum(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company_id = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> thelogin;
		String select_hierarchy="";
		Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		Map<String, String> map = new HashMap<String, String>();
		map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		map.put("hierarchy", hierarchy);
		map.put("endDate", endDate);
		map.put("startDate", startDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		thelogin = statService.findSalesmanSummaySum(map);
		this.returnJsonDataNoCount(thelogin);
	}
	/**
	 * 经理底部汇总 日
	 */
	public void findSalesmanSummaySumDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company_id = request.getParameter("company_id");
		String salesman_code = request.getParameter("salesman_code");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> thelogin;
		Map<String, String> map = new HashMap<String, String>();
		map.put("endDate", endDate);
		map.put("startDate", startDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String roleCode = session.getAttribute("roleCode")==null?"":session.getAttribute("roleCode").toString();
		if("yewujingli".equals(roleCode)) {
			map.put("user_id", user_id);
		}else{
			map.put("salesman_code", salesman_code);
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
		}
		map.put("hierarchy", hierarchy);
		map.put("salesman_code", salesman_code);
		thelogin = statService.findSalesmanSummaySumDay(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	
	/**
	 * 机构汇总底部汇总
	 */
	public void findSummayOrganCut(){
		List<Map<String, Object>> thelogin;
		Map<String, String> map = getFindSummayCompanyMap();
		thelogin = statService.findSummayOrganCut(map);
		this.returnJsonDataNoCount(thelogin);
	}

	
	/**
	 * 收入明细
	 */
	public void findOrderPayDetail(){
		Map<String, String> map = getFindOrderPayDetailMap();
		List<Map<String, Object>> mapList = statService.findOrderPayDetail(map);
		Integer cnt = statService.findOrderPayDetailCount(map);
		this.returnJsonData(mapList, cnt);
	}
	
	public void findOrderPayDetailSum() {
		Map<String, String> map = getFindOrderPayDetailMap();
		List<Map<String,Object>> mapList = statService.findOrderPayDetailSum(map);
		this.returnJsonDataNoCount(mapList);
	}

	private Map<String, String> getFindOrderPayDetailMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String snNum = request.getParameter("snNum");
		String payType = request.getParameter("payType");
		String payNum = request.getParameter("payNum");
		String mobile = request.getParameter("mobile");
		String deviceId = request.getParameter("deviceId");
		String firstIndex = request.getParameter("start");
		String pageSize = request.getParameter("limit");
		String pay_channel_id = request.getParameter("pay_channel_id");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company = request.getParameter("company");
		String company_id = request.getParameter("company_id");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		
		String isQueryChildren = StringUtils.isBlank(request.getParameter("isQueryChildren"))?"1":request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		if (deviceId != null && deviceId !="" && !deviceId.endsWith("undefined")) {
		    map.put("deviceId", deviceId);
		}
		if(!payType.endsWith("undefined")) {
			map.put("payType", payType);
		}
		map.put("company", company);
		map.put("snNum", snNum);
		map.put("payNum", payNum);
		map.put("mobile", mobile);
		map.put("pay_channel_id", pay_channel_id);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
	    map.put("firstIndex", firstIndex);
		map.put("pageSize", pageSize);
		return map;
	}
	
	
	/**
	 * 收入明细
	 */
	public void findOrderPayDetailDC(){
		Map<String, String> map = getFindOrderPayDetailMap();
	    map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		String snum =   map.get("snNum");
		 if (StringUtils.isNotBlank(snum)) {
			String snNum =  encodeString(snum);
			map.put("snNum", snNum);
		}
		List<Map<String, Object>> thelogin = statService.findOrderPayDetail(map);
		
		//导出汇总
				List<Map<String,Object>> mapList = statService.findOrderPayDetailSum(map);
				Map<String, Object> SumMap = mapList.get(0);
				Object je= SumMap.get("priceSum");
				Object dd= SumMap.get("countSum");
				Object tj = "本次导出金额总计："+je+"元,订单总计："+dd+"单";
				Map<String, Object> addMap = new HashMap<String,Object>();
				addMap.put("gather", tj);
				thelogin.add(addMap);
		
		String[] columnNames = {"一级组织","客户编码","组织名称","SN","设备别名","支付流水号","金额",
					"支付方式","支付通道","支付通道别名","手机号","支付时间","是否退款",""};

		String[] columnFields = {"province_company_name","province_company_code","company_name","sn_num","alias","pay_num","pay_price",
		"pay_type","pay_channel_name","pay_channel_aliasname","mobile","pay_time","is_refund","gather"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "支付明细", "列表", "信息");
					
		
	}
	
	/**
	 * 运营排名
	 */
	public void findCompanyRanking(){
		Map<String, String> map =findCompanyRankingMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		thelogin = statService.findCompanyRanking(map);
		Integer count = statService.findCompanyRankingCount(map);
        this.returnJsonData(thelogin,count);
	}
	

	/**
	 * 运营排名首页用
	 */
	public void findCompanyTopRanking(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String firstIndex = request.getParameter("start");
		String pageSize = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_id = request.getParameter("company_id");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String sort= request.getParameter("sort");//要排序的列名--无需定义，ext自动后传
		String dir= request.getParameter("dir");//要排序的方式--无需定义，ext自动后传
		Map<String, String> map = new HashMap<String, String>();
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
	    map.put("startDate", startDate);
		map.put("endDate", endDate);
	    getSelectHierarchy(company_id, map);//add by nz
	    if (sort == null ) {
	    	 map.put("sort", "pay_sum");
	 		map.put("dir", "DESC");
		}else {
			map.put("sort", sort);
			map.put("dir", dir);
		}

	    map.put("hierarchy", hierarchy);
		map.put("firstIndex", firstIndex);
		map.put("pageSize", pageSize);
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		map.put("sort", "inspect_count");
 		map.put("dir", "DESC");
		thelogin = statService.findCompanyTopRanking(map);
		this.returnJsonDataNoCount(thelogin);
	}
	/**
	 * 运营排名首页用 每天
	 */
	public void findCompanyToDayRanking(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			String firstIndex = request.getParameter("start");
			String pageSize = request.getParameter("limit");
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			String company_id = request.getParameter("company_id");
			String startDate  = request.getParameter("startDate");
			String endDate  = request.getParameter("endDate");
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			String sort= request.getParameter("sort");//要排序的列名--无需定义，ext自动后传
			String dir= request.getParameter("dir");//要排序的方式--无需定义，ext自动后传
			Map<String, String> map = new HashMap<String, String>();
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		    map.put("startDate", startDate);
			map.put("endDate", endDate);
		    getSelectHierarchy(company_id, map);//add by nz
		    if (sort == null ) {
		    	 map.put("sort", "pay_sum");
		 		map.put("dir", "DESC");
			}else {
				map.put("sort", sort);
				map.put("dir", dir);
			}

		    map.put("hierarchy", hierarchy);
			map.put("firstIndex", firstIndex);
			map.put("pageSize", pageSize);
			List<Map<String, Object>>  thelogin  = statService.findCompanyTopDayRanking(map);
		this.returnJsonDataNoCount(thelogin);
	}
	
	/**
	 * 运营排名
	 */
	public void findCompanyRankingDC(){
		Map<String, String> map =findCompanyRankingMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
	
		map.put("firstIndex", "0");
		map.put("pageSize", "65535");
		thelogin = statService.findCompanyRanking(map);
		String[] columnNames = {"一级组织","客户编码","组织名称","检测数","净检测数","现金支付数","支付金额","设备数","转化率"
				};

		String[] columnFields = {"province_company_name","province_company_code","company_name","inspect_count","valid_inspect_count","wxpay_count","pay_sum","device_cnt","trans"
		};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "运营排名", "列表", "信息");
	}
	public Map<String,String> findCompanyRankingMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String firstIndex = request.getParameter("start");
		String pageSize = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String sort= request.getParameter("sort");//要排序的列名--无需定义，ext自动后传
		String dir= request.getParameter("dir");//要排序的方式--无需定义，ext自动后传
		Map<String, String> map = new HashMap<String, String>();
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
	    map.put("startDate", startDate);
		map.put("endDate", endDate);
	    getSelectHierarchy(company_id, map);//add by nz
	    if (sort == null ) {
	    	 map.put("sort", "pay_sum");
	 		map.put("dir", "DESC");
		}else {
			map.put("sort", sort);
			map.put("dir", dir);
		}

		map.put("firstIndex", firstIndex);
		map.put("pageSize", pageSize);
		return map;
	}
	/**
	 * 设备收入日分析
	 * 
	 */
	public void findDevicePayDetailByDayDC(){
		Map<String, String> map = getDevicePayDetailByDayMap();
		 map.put("firstIndex", "0");
		 map.put("pageSize", "65535");
		 String snum =   map.get("snNum");
		 if (StringUtils.isNotBlank(snum)) {
			String snNum =  encodeString(snum);
			map.put("snNum", snNum);
		}
		 List<Map<String, Object>> mapList = statService.findDevicePayDetailByDay(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("daycost") != null) {
				String string = mapList.get(i).get("daycost").toString();
				 string = string.substring(string.indexOf("."));
				
				 if (string.length()>2) {
					 int dd =  mapList.get(i).get("daycost").toString().indexOf(".");
					 int cd = dd + 2;
					 mapList.get(i).put("daycost", mapList.get(i).get("daycost").toString().substring(0,cd));
				}
			}
		}
		List<Map<String, Object>> daySum = statService.findDevicePayDetailByDaySum(map);
		Map<String, Object> stringObjectMap = daySum.get(0);
		Map<String,Object> addmap = new HashMap<>();
		if(stringObjectMap!=null){
			String priceSum = stringObjectMap.get("priceSum").toString();
			String countSum = stringObjectMap.get("countSum").toString();
			String inspectSum = stringObjectMap.get("inspectSum").toString();
			addmap.put("gather","本次查询金额总计"+priceSum+"元，订单总计"+countSum+"单，检测数总计"+inspectSum+"个");
		}else{
			addmap.put("gather","本次查询金额总计0元，订单总计0单，检测数总计0个");
		}
		mapList.add(addmap);
		/*List<Map<String, Object>> sumList = statService.findDevicePayDetailByDaySum(map);
		Map<String, Object> SumMap = sumList.get(0);
		Object pn= SumMap.get("paySum");
		Object pc= SumMap.get("payCount");
		Object isn= SumMap.get("inspectCount");
		Object tj = "本次导出金额总计："+pn+"元,检测数总计："+isn+"单,支付数总计"+pc+"单";
		Map<String, Object> addMap = new HashMap<String,Object>();
		addMap.put("gather", tj);
		mapList.add(addMap);*/
		String[] columnNames = {"一级组织","组织名称","sn","别名","检测数","支付数","收入",
				"支付时间","大场景","小场景",""};

		String[] columnFields = {"province_company_name","company_name","sn_num","device_name","inspect_count","pay_count","pay_sum",
		"pay_day","scene1_id","scene2_id","gather"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "设备收入日分析", "列表", "信息");
	
	 }
	/**
	 * 设备收入日分析
	 * 
	 */
	public void findDevicePayDetailByDay(){
		Map<String, String> map = getDevicePayDetailByDayMap();
		List<Map<String, Object>> mapList = statService.findDevicePayDetailByDay(map);
		Integer cnt = statService.findDevicePayDetailByDayCount(map);
		this.returnJsonData(mapList, cnt);
	 }
	
	
	
	private Map<String, String> getDevicePayDetailByDayMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		
		String deviceId = request.getParameter("deviceId");
		String endPrice = request.getParameter("endPrice");
		
		String scene1_id = request.getParameter("scene1_id");
		
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		
		String sn_num = request.getParameter("sn_num");
		
		String company = request.getParameter("company");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("snNum", sn_num);
		map.put("company", company);
		map.put("scene1_id", scene1_id);
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("endPrice", endPrice);
		if(deviceId!=null&&deviceId!=""&&!deviceId.endsWith("undefined")){
			map.put("deviceId", deviceId);
		}
		map.put("firstIndex", start);
		 map.put("pageSize", limit);
		return map;
	}
	
	/**
	 * 设备收入日分析（底部汇总）
	 */
	public void findDevicePayDetailByDayCount() {
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		if("undefined".equals(company_id)) {
			company_id="";
		}
		String deviceId = request.getParameter("deviceId");
		if("undefined".equals(deviceId)) {
			deviceId="";
		}
		String scene1_id = request.getParameter("scene1_id");
		if("undefined".equals(scene1_id)) {
			scene1_id="";
		}
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String endPrice = request.getParameter("endPrice");
		
		String sn_num = request.getParameter("sn_num");
		String company = request.getParameter("company");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			getSelectHierarchy(company_id, map);//add by nz
		}else{
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			if(StringUtils.isNotBlank(company_id)){
				map.put("company_id", company_id);
			}else{
				map.put("company_id", u_company_id);
			}
		}
		map.put("snNum", sn_num);
		map.put("company", company);
		map.put("scene1_id", scene1_id);
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("endPrice", endPrice);
		map.put("deviceId", deviceId);
		map.put("firstIndex", start);
		 map.put("pageSize", limit);
		 
		List<Map<String, Object>> mapList = statService.findDevicePayDetailByDaySum(map);
		this.returnJsonDataNoCount(mapList);
	}
	/**
	 * 支付通道
	 * 
	 */
	public void findPaymentChannelByDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		map.put("pay_tenant_no", pay_tenant_no);
		List<Map<String, Object>> mapList = statService.findPaymentChannelByDay(map);
		Integer cnt = statService.findPaymentChannelByDayCnt(map);
		this.returnJsonData(mapList, cnt);
	}
	/**
	 * 支付通道底部汇总
	 * 
	 */
	public void findPaymentChannelByDayCount(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		map.put("pay_tenant_no", pay_tenant_no);
		List<Map<String, Object>> mapList = statService.findPaymentChannelByDayCount(map);
		this.returnJsonDataNoCount(mapList);
	}
	/**
	 *  支付通道导出
	 */
	public void findPaymentChannelByDayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("firstIndex","0");
		map.put("pageSize", "65535");
		map.put("pay_channel_id", pay_tenant_no);
		List<Map<String, Object>> mapList = statService.findPaymentChannelByDay(map);
		String[] columnNames = {"商户号","商户名","日期","平台总金额","支付数","银行总金额","对账差错数","对账差错总金额","差异（平台总金额-银行总金额）"};

		String[] columnFields = {"pay_tenant_no","pay_channel_aliasname","pay_time","pay_sum","pay_count","bark_payPriceSum","check_err_count","check_err_priceSum","err_price"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "组织收入日分析 ", "列表", "信息");
	
		}
	
	/**
	 * 促销卷分析
	 * 
	 */
	public void findpromotionByDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String activity_id = request.getParameter("activity_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		if(!"0".equals(company_id) && !"1".equals(company_id)){
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
		}
		
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("firstIndex", start);
		 map.put("pageSize", limit);
		 map.put("activity_id", activity_id);
		List<Map<String, Object>> mapList = statService.findPromotionByDay(map);
		Integer cnt = statService.findPromotionByDayCnt(map);
		this.returnJsonData(mapList, cnt);
	}
	
	
	/**
	 * 组织日分析导出
	 */
	public void findCompanyPaidByDayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company = request.getParameter("company");
		if(company_id == null|| company_id.equals("undefined")){
			company_id = "";
		}
		Map<String, String> map = new HashMap<String, String>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是层级汇总
		if("1".equals(isQueryChildren)){
			map.put("levelSum",isQueryChildren);
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		getSelectHierarchy(company_id, map);//add by nz
		
		map.put("company", StringUtils.isNotBlank(company) ? company : "");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
		map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		getSelectHierarchy(company_id, map);//add by nz
		map.put("firstIndex","0");
		map.put("pageSize", "65535");
		
		List<Map<String, Object>> thelogin = statService.findCompanyPaidByDay(map);

		String[] columnNames = {"一级组织","客户编码","组织名称","组织日收入","设备台数","运营设备台数","日总检测数","净检测数",
                "日现金支付数","日免费支付数","日口令支付数","日年卡支付数","转化率","客单价",
                "单台日产出","日活跃台数累计","支付时间"};

		String[] columnFields = {"province_company_name","province_company_code","company_name","pay_sum","device_cnt","operation_device_cnt","inspect_count",
		"valid_inspect_count","pay_count","pay_count2","pay_count3","pay_count4","trans","singlePrice",
        "output","check_day_count","pay_day"};
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "组织收入日分析 ", "列表", "信息");
	
		}
	/**
	 * 机构日分析导出
	 */
	public void findOrganByDayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company = request.getParameter("company");
		if(company_id == null|| company_id.equals("undefined")){
			company_id = "";
		}
		Map<String, String> map = new HashMap<String, String>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是层级汇总
		if("1".equals(isQueryChildren)){
			map.put("levelSum",isQueryChildren);
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		getSelectHierarchy(company_id, map);//add by nz
		
		map.put("company", StringUtils.isNotBlank(company) ? company : "");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
		map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		getSelectHierarchy(company_id, map);//add by nz
		map.put("firstIndex","0");
		map.put("pageSize", "65535");
		
		List<Map<String, Object>> thelogin = statService.findCompanyByDay(map);

		String[] columnNames = {"机构名称","日期","当天设备数","当天总检测数","当天口令/检测码支付数"};

		String[] columnFields = {"company_name","pay_day","device_cnt","inspect_count",
		"pay_count3"};
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "组织收入日分析 ", "列表", "信息");
	
		}
	
	/**
	 * 促销卷（底部汇总）
	 */
	public void findPromotionByDayCount() {
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String activity_id = request.getParameter("activity_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		if(!"0".equals(company_id) && !"1".equals(company_id)){
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
		}
		
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("firstIndex", start);
		 map.put("pageSize", limit);
		 map.put("activity_id", activity_id);
		List<Map<String, Object>> mapList = statService.findPromotionByDayCount(map);
		this.returnJsonDataNoCount(mapList);
	}
	
	
	/**
	 * 促销卷活动	
	 */
	public void findpoList(){
		List<Map<String, Object>> mapList = statService.findpoList();
		this.returnJsonDataNoCount(mapList);
	}
	/**
	 * 支付通道名称	
	 */
	public void findPaytypeList(){
		List<Map<String, Object>> mapList = statService.findPaytypeList();
		this.returnJsonDataNoCount(mapList);
	}
	/**
	 * 促销卷分析导出
	 * 
	 */
	public void findpromotionByDayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String activity_id = request.getParameter("activity_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		if(!"0".equals(company_id) && !"1".equals(company_id)){
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
			if (isQueryChildren.equalsIgnoreCase("1")) {
				getSelectHierarchy(company_id, map);//add by nz
			}else{
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				if(StringUtils.isNotBlank(company_id)){
					map.put("company_id", company_id);
				}else{
					map.put("company_id", u_company_id);
				}
			}
		}
		
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("firstIndex","0");
		map.put("pageSize", "65535");
		map.put("activity_id", activity_id);
		List<Map<String, Object>> mapList = statService.findPromotionByDay(map);
		Map<String,Object> addmap = new HashMap<>();
		List<Map<String, Object>> dayCount = statService.findPromotionByDayCount(map);
		Map<String, Object> stringObjectMap = dayCount.get(0);
		if(stringObjectMap!=null){
			String priceSum = stringObjectMap.get("priceSum").toString();
			String countSum = stringObjectMap.get("countSum").toString();
			addmap.put("gather","本次查询发放数总计："+countSum+"个，使用数总计："+priceSum+"个");
		}else{
			addmap.put("gather","本次查询发放数总计：0个，使用数总计：0个");
		}
		mapList.add(addmap);
		String[] columnNames = {"一级组织","活动名称","优惠券名称","时间",
				"发放数","使用数",""};

		String[] columnFields = {"province_company_name","activity_name","discount_name","date",
		"daycreate","dayuse","gather"};
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "组织收入日分析 ", "列表", "信息");
	
		}
	
	
	/**
	 * 组织收入日分析 
	 */
	public void findCompanyPaidByDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company = request.getParameter("company");
		Map<String, String> map = new HashMap<String, String>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是层级汇总
		if("1".equals(isQueryChildren)){
			map.put("levelSum",isQueryChildren);
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		getSelectHierarchy(company_id, map);//add by nz
		
		map.put("company", StringUtils.isNotBlank(company) ? company : "");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
		map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		getSelectHierarchy(company_id, map);//add by nz
		map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
		map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
		
		List<Map<String, Object>> thelogin = statService.findCompanyPaidByDay(map);
		Integer cnt = statService.findCompanyPaidByDayCount(map);
		
		this.returnJsonData(thelogin, cnt);
		}
	/**
	 * 机构日分析 
	 */
	public void findCompanyByDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company = request.getParameter("company");
		
		Map<String, String> map = new HashMap<String, String>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是层级汇总
		if("1".equals(isQueryChildren)){
			map.put("levelSum",isQueryChildren);
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		getSelectHierarchy(company_id, map);//add by nz
		
		map.put("company", StringUtils.isNotBlank(company) ? company : "");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
		map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		getSelectHierarchy(company_id, map);//add by nz
		map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
		map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
		
		List<Map<String, Object>> thelogin = statService.findCompanyByDay(map);
		Integer cnt = statService.findCompanyPaidByDayCount(map);
		
		this.returnJsonData(thelogin, cnt);
	}
	/**
	 * 机构汇总
	 */
	@Deprecated
	public void findCompanyPaid(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company = request.getParameter("company");
		
		Map<String, String> map = new HashMap<String, String>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是层级汇总
		if("1".equals(isQueryChildren)){
			map.put("levelSum",isQueryChildren);
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		getSelectHierarchy(company_id, map);//add by nz
		
		map.put("company", StringUtils.isNotBlank(company) ? company : "");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
		map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		getSelectHierarchy(company_id, map);//add by nz
		map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
		map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
		
		List<Map<String, Object>> thelogin = statService.findCompanyPaid(map);
		Integer cnt = statService.findCompanyPaidByDayCount(map);
		
		this.returnJsonData(thelogin, cnt);
	}
	/**
	 * jigou dibu
	 */
	public void findOrganByDayCut(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String company = request.getParameter("company");
		
		Map<String, String> map = new HashMap<String, String>();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是层级汇总
		if("1".equals(isQueryChildren)){
			map.put("levelSum",isQueryChildren);
		}
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		getSelectHierarchy(company_id, map);//add by nz
		
		map.put("company", StringUtils.isNotBlank(company) ? company : "");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			map.put("company_id", company_id);
		}else{
			map.put("company_id", u_company_id);
		}
		map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
		map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		getSelectHierarchy(company_id, map);//add by nz
		map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
		map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
		
		List<Map<String, Object>> mapList = statService.findOrganByDayCut(map);
		
		this.returnJsonDataNoCount(mapList);
	}
	
	/**
	 * 平均收入日分析 
	 */
	public void findDeviceAveGetDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String avePaid = request.getParameter("avePaid");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String nextPageType = request.getParameter("nextPageType");
		String company_id = request.getParameter("company_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		if (nextPageType.equals("treesearch")) {
			map.put("company_id", StringUtils.isNotBlank(company_id) ? company_id : "");
		}else {
			
			map.put("avePaid", StringUtils.isNotBlank(avePaid) ? avePaid : "");
			map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
			map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		}
		getSelectHierarchy(company_id, map);//add by nz
		map.put("hierarchy", hierarchy);
		map.put("firstIndex","0");
		map.put("pageSize","65535");
		
		List<Map<String, Object>> thelogin = statService.findDeviceAveGet(map);
		String[] columnNames = {"SN","别名","场景","平均收入"};

		String[] columnFields = {"sn_num","device_name","scene_name","avePaid"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "平均收入日分析  ", "列表", "信息");
		}
	
	
	/**
	 * 平均收入日分析 
	 */
	public void findDeviceAveGet(){
		HttpServletRequest request = this.getHttpServletRequest();
		String avePaid = request.getParameter("avePaid");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String nextPageType = request.getParameter("nextPageType");
		String company_id = request.getParameter("company_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		if (nextPageType.equals("treesearch")) {
			map.put("company_id", StringUtils.isNotBlank(company_id) ? company_id : "");
		}else {
			
			map.put("avePaid", StringUtils.isNotBlank(avePaid) ? avePaid : "");
			map.put("startDate", StringUtils.isNotBlank(startDate) ? startDate : "");
			map.put("endDate", StringUtils.isNotBlank(endDate) ? endDate : "");
		}
		getSelectHierarchy(company_id, map);//add by nz
		map.put("hierarchy", hierarchy);
		map.put("firstIndex", StringUtils.isNotBlank(start) ? start : "");
		map.put("pageSize", StringUtils.isNotBlank(limit) ? limit : "");
		
		List<Map<String, Object>> thelogin = statService.findDeviceAveGet(map);
		Integer cnt = statService.findDeviceAveGetCount(map);
		this.returnJsonData(thelogin, cnt);
		}
	
	
	/**
	 * 盈亏分析
	 * 
	 */
	public void findDevicePayLossDetailByDay(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String dayloss = 	request.getParameter("dayloss");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String nextPageType = 	request.getParameter("nextPageType");
		String company_id = 	request.getParameter("company_id");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		if (nextPageType.endsWith("treesearch")) {
			map.put("company_id", company_id);
		}else {
			
			map.put("dayloss", dayloss);
			map.put("startDate", starttime);
			map.put("endDate", endtime);
		}
		getSelectHierarchy(company_id, map);//add by nz
		map.put("hierarchy", hierarchy);
	    map.put("firstIndex", start);
		map.put("pageSize", limit); 
		List<Map<String, Object>> mapList = statService.findDevicePayLossDetailByDay(map);
		Integer cnt = statService.findDevicePayLossDetailByDayCount(map);
		this.returnJsonData(mapList, cnt);
	 }
		
	/**
	 * 口令统计
	 */
	public void findPasswordStatistics(){
			HttpServletRequest request = this.getHttpServletRequest();
			String start = request.getParameter("start");
			String limit = request.getParameter("limit");
			String company_name = 	request.getParameter("company_name");
			String nextPageType = 	request.getParameter("nextPageType");
			String company_id = 	request.getParameter("company_id");
			Map<String, String> map = new HashMap<String, String>();
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			if (nextPageType.equals("treesearch")) {
				map.put("company_id", company_id);
			}else {
				
				map.put("company_name", company_name);
			}
			getSelectHierarchy(company_id, map);//add by nz
			map.put("hierarchy", hierarchy);
		    map.put("firstIndex", start);
			map.put("pageSize", limit); 
			List<Map<String, Object>> mapList = statService.findPasswordStatistics(map);
			Integer cnt = statService.findPasswordStatisticsCount(map);
			this.returnJsonData(mapList, cnt);
	}
	
	
	/**
	 * 口令统计
	 */
	public void findPasswordStatisticsDC(){
			HttpServletRequest request = this.getHttpServletRequest();
			String company_name = 	encodeString(request.getParameter("company_name"));
			String nextPageType = 	request.getParameter("nextPageType");
			String company_id = 	request.getParameter("company_id");
			Map<String, String> map = new HashMap<String, String>();
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			if (nextPageType.equals("treesearch")) {
				map.put("company_id", company_id);
			}else {
				
				map.put("company_name", company_name);
			}
			getSelectHierarchy(company_id, map);//add by nz
			map.put("hierarchy", hierarchy);
		    map.put("firstIndex", "0");
			map.put("pageSize", "65535"); 
			List<Map<String, Object>> mapList = statService.findPasswordStatistics(map);
			String[] columnNames = {"组织名称","批次号","总数","已使用","未使用","已过期"};

			String[] columnFields = {"company_name","batch_no","total_cnt","cnt_used","cnt_unused","cnt_expired"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "口令统计 ", "列表", "信息");
	}
	
	/**
	 * 年卡统计导出
	 * 
	 */
	public void findYearCardStatisticsDC() {
			HttpServletRequest request = this.getHttpServletRequest();
			String company_name = 	request.getParameter("company_name");
			String nextPageType = 	request.getParameter("nextPageType");
			String company_id = 	request.getParameter("company_id");
			String mobile = request.getParameter("mobile");
			Map<String, String> map = new HashMap<String, String>();
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			if (nextPageType.equals("treesearch")) {
				map.put("company_id", company_id);
			}else {
				
				map.put("company_name", company_name);
			}
			getSelectHierarchy(company_id, map);//add by nz
			map.put("hierarchy", hierarchy);
			map.put("mobile", mobile);
			map.put("firstIndex", "0");
			map.put("pageSize", "65535"); 
			List<Map<String, Object>> mapList = statService.findYearCardStatistics(map);
			String[] columnNames = {"组织名称","用户名","手机号","总数","已使用","未使用"};

			String[] columnFields = {"company_name","user_name","mobile","batch_cnt","use_times","unused_num"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "年卡统计", "列表", "信息");
	}
	
	/**
	 * 年卡统计
	 */
	public void findYearCardStatistics(){
			HttpServletRequest request = this.getHttpServletRequest();
			String start = request.getParameter("start");
			String limit = request.getParameter("limit");
			String company_name = 	request.getParameter("company_name");
			String nextPageType = 	request.getParameter("nextPageType");
			String company_id = 	request.getParameter("company_id");
			String mobile = request.getParameter("mobile");
			Map<String, String> map = new HashMap<String, String>();
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			if (nextPageType.equals("treesearch")) {
				map.put("company_id", company_id);
			}else {
				
				map.put("company_name", company_name);
			}
			getSelectHierarchy(company_id, map);//add by nz
			map.put("hierarchy", hierarchy);
		    map.put("firstIndex", start);
			map.put("pageSize", limit); 
			map.put("mobile", mobile);
			List<Map<String, Object>> mapList = statService.findYearCardStatistics(map);
			Integer cnt = statService.findYearCardStatisticsCount(map);
			this.returnJsonData(mapList, cnt);
	}
	
	

	/**
	 * 客户统计
	 */
	public void findCustomerStatisticsDC(){
			HttpServletRequest request = this.getHttpServletRequest();
			String sex = 	request.getParameter("sex");
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			Map<String, String> map = new HashMap<String, String>();
			map.put("hierarchy", hierarchy);
			map.put("sex", sex);
			List<Map<String, Object>> mapList = statService.findCustomerStatistics(map);
			String[] columnNames = {"年龄范围","性别","数量"};

			String[] columnFields = {"ageRange","sex","cnt"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "客户统计", "列表", "信息");
	}
	
	/**
	 * 客户统计
	 */
	public void findCustomerStatistics(){
			HttpServletRequest request = this.getHttpServletRequest();
			String sex = 	request.getParameter("sex");
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			Map<String, String> map = new HashMap<String, String>();
			map.put("hierarchy", hierarchy);
			map.put("sex", sex);
			List<Map<String, Object>> mapList = statService.findCustomerStatistics(map);
			Integer cnt = statService.findCustomerStatisticsCount(map);
			this.returnJsonData(mapList, cnt);
	}
	
	/**
	 * 口令日分析
	 */
	public void findDeviceCommendDetailByDay(){
			HttpServletRequest request = this.getHttpServletRequest();
			String start = request.getParameter("start");
			String limit = request.getParameter("limit");
			String starttime = 	request.getParameter("starttime");
			String endtime = 	request.getParameter("endtime");
			String company_id = 	request.getParameter("company_id");
			String nextPageType = 	request.getParameter("nextPageType");
			
			String company_name = 	request.getParameter("company_name");
			String sn_num = 	request.getParameter("sn_num");
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			Map<String, String> map = new HashMap<String, String>();
			if (nextPageType.equals("treesearch")) {
				map.put("company_id", company_id);
			}else {
				
				map.put("startDate", starttime);
				map.put("endDate", endtime);
				map.put("company", company_name);
				map.put("snNum", sn_num);
			}
			getSelectHierarchy(company_id, map);//add by nz
			map.put("hierarchy", hierarchy);
		    map.put("firstIndex", start);
			map.put("pageSize", limit); 
			List<Map<String, Object>> mapList = statService.findDeviceCommendDetailByDay(map);
			Integer cnt = statService.findDeviceCommendDetailByDayCount(map);
			this.returnJsonData(mapList, cnt);
	}
	
	/**
	 * 口令日分析底部
	 */
	public void findDeviceCommendDetailByDayCut(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String company_id = 	request.getParameter("company_id");
		String nextPageType = 	request.getParameter("nextPageType");
		
		String company_name = 	request.getParameter("company_name");
		String sn_num = 	request.getParameter("sn_num");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		if (nextPageType.equals("treesearch")) {
			map.put("company_id", company_id);
		}else {
			
			map.put("startDate", starttime);
			map.put("endDate", endtime);
			map.put("company", company_name);
			map.put("snNum", sn_num);
		}
		getSelectHierarchy(company_id, map);//add by nz
		map.put("hierarchy", hierarchy);
		map.put("firstIndex", start);
		map.put("pageSize", limit); 
		List<Map<String, Object>> mapList = statService.findDeviceCommendDetailByDayCut(map);
		this.returnJsonDataNoCount(mapList);
	}
	/**
	 * 口令日分析
	 *  
	 */
	public void findDeviceCommendDetailByDayDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String company_id = 	request.getParameter("company_id");
		String nextPageType = 	request.getParameter("nextPageType");
		
		String company_name = encodeString(request.getParameter("company_name"));
		String sn_num = 	encodeString(request.getParameter("sn_num"));
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		if (nextPageType.equals("treesearch")) {
			map.put("company_id", company_id);
		}else {
			
			map.put("startDate", starttime);
			map.put("endDate", endtime);
			map.put("company", company_name);
			map.put("snNum", sn_num);
		}
		getSelectHierarchy(company_id, map);//add by nz
		map.put("hierarchy", hierarchy);
		    map.put("firstIndex", "0");
			map.put("pageSize", "65535"); 
			List<Map<String, Object>> mapList = statService.findDeviceCommendDetailByDay(map);
			
			
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("daycost") != null) {
					String string = mapList.get(i).get("daycost").toString();
					 string = string.substring(string.indexOf("."));
					
					 if (string.length()>2) {
						 int dd =  mapList.get(i).get("daycost").toString().indexOf(".");
						 int cd = dd + 2;
						 mapList.get(i).put("daycost", mapList.get(i).get("daycost").toString().substring(0,cd));
					}
				}
				
			}
		List<Map<String, Object>> byDayCut = statService.findDeviceCommendDetailByDayCut(map);
		Map<String, Object> stringObjectMap = byDayCut.get(0);
		Map<String,Object> addmap =new HashMap<>();
		if(stringObjectMap!=null){
			String priceSum = stringObjectMap.get("priceSum").toString();
			String countSum = stringObjectMap.get("countSum").toString();
			addmap.put("gether","本次查询口令数总计："+priceSum+"个，订单总计"+countSum+"单");
		}else{
			addmap.put("gether","本次查询口令数总计：0 个，订单总计0单");
		}
		mapList.add(addmap);
		String[] columnNames = {"组织名称","SN码","设备别名",
					"时间","大场景","小场景","口令数","成本","收入",""};

			String[] columnFields = {"company_name","sn_num","device_name","pay_day",
					"scene1_id","scene2_id","pay_count","daycost","dayget","gether"};
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "口令日分析", "列表", "信息");
	}
	
	/**
	 * 增加 select_hierarchy
	 * @param company_id
	 * @param map
	 */
	private void getSelectHierarchy(String company_id,Map<String, String> map){
		if(StringUtils.isBlank(company_id)){
			return;
		}
		String select_hierarchy="";
		Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
	}
	
	/**
	 * 资源方设备收入汇总
	 */
	public void findResourceIncome() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_name = request.getParameter("company_name");
		String ne_no = request.getParameter("ne_no");
		String pay_type = request.getParameter("pay_type");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String,String> searchmap = new HashMap<String,String>();
		searchmap.put("start", start);
		searchmap.put("pageSize", limit);
		searchmap.put("user_id", user_id);
		searchmap.put("startDate", starttime);
		searchmap.put("endDate", endtime);
		searchmap.put("ne_no", ne_no);
		searchmap.put("pay_type", pay_type);
		searchmap.put("company_name", company_name);
		List<Map<String,Object>> returnlist = statService.findResourceIncome(searchmap);
		Integer count = statService.findResourceIncomeCmp(searchmap);
		this.returnJsonData(returnlist, count);
	}
	public void findResourceIncomeDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  returnlist = new ArrayList<>();
		String company_name =encodeString(request.getParameter("company_name"));
		String ne_no = encodeString(request.getParameter("ne_no"));
		String pay_type = request.getParameter("pay_type");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String,String> searchmap = new HashMap<String,String>();
		searchmap.put("start", "0");
		searchmap.put("pageSize", "65535");
		searchmap.put("user_id", user_id);
		searchmap.put("startDate", starttime);
		searchmap.put("endDate", endtime);
		searchmap.put("ne_no", ne_no);
		searchmap.put("pay_type", pay_type);
		searchmap.put("company_name", company_name);
		returnlist = statService.findResourceIncome(searchmap);
		Map<String,Object> addmap = new HashMap<>();
		Map<String, Object> resourceCount = statService.findResourceCount(searchmap);
		if(resourceCount!=null){
			String priceSum = resourceCount.get("priceSum").toString();
			String countSum = resourceCount.get("countSum").toString();
			addmap.put("gather","本次查询金额总计："+priceSum+"元，订单总计："+countSum+"单");
		}else{
			addmap.put("gather","本次查询金额总计：0元，订单总计：0单");
		}
		returnlist.add(addmap);
		String[] columnNames = {"组织名称","SN码","设备别名","支付方式","金额",
				"订单数量","设备所属",""};
		
		String[] columnFields = {"company_name","ne_no","device_name","pay_type","income",
		"pay_count","hierarchy","gather"};
	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(returnlist, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "设备收入汇总", "列表", "信息");
	}


//	private void putPayTypeToList(List<Map<String, Object>> returnlist) {
//		if (returnlist.size() > 0) {
//			int theloginSize = returnlist.size();
//			for (int i = 0; i < theloginSize; i++) {
//				String payType = returnlist.get(i).get("pay_type")==null?"":returnlist.get(i).get("pay_type").toString();
//				String is_refund = returnlist.get(i).get("is_refund")==null?"":returnlist.get(i).get("is_refund").toString();
//				if (payType.toString().equals("1")) {
//					returnlist.get(i).put("pay_type", "现金支付");
//				}else if (payType.equals("2")) {
//					returnlist.get(i).put("pay_type", "限时免费");
//				}else if (payType.equals("3")) {
//					returnlist.get(i).put("pay_type", "口令支付");
//				}else if (payType.equals("4")) {
//					returnlist.get(i).put("pay_type", "首次免费");
//				}else if (payType.equals("5")) {
//					returnlist.get(i).put("pay_type", "支付宝支付");
//				}else if (payType.equals("6")) {
//					returnlist.get(i).put("pay_type", "康加年卡");
//				}else{
//					returnlist.get(i).put("pay_type", payType);
//				} 
//				if (is_refund.equals("0")) {
//					returnlist.get(i).put("is_refund", "否");
//				}else if (is_refund.equals("1")) {
//					returnlist.get(i).put("is_refund", "是");
//				}else{
//					returnlist.get(i).put("is_refund", is_refund);
//				}
//			}
//	    }
//	}
//	private void putIsRefundToList(List<Map<String, Object>> returnlist) {
//		if (returnlist.size() > 0) {
//			int theloginSize = returnlist.size();
//			for (int i = 0; i < theloginSize; i++) {
//				String is_refund = returnlist.get(i).get("is_refund")==null?"":returnlist.get(i).get("is_refund").toString();
//				 if (is_refund.equals("0")) {
//					returnlist.get(i).put("is_refund", "否");
//				}else if (is_refund.equals("1")) {
//					returnlist.get(i).put("is_refund", "是");
//				}else{
//					returnlist.get(i).put("is_refund", is_refund);
//				}
//			}
//	    }
//	}
	public void findResourceCount() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_name = request.getParameter("company_name");
		String ne_no = request.getParameter("ne_no");
		String pay_type = request.getParameter("pay_type");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String,String> searchmap = new HashMap<String,String>();
		searchmap.put("user_id", user_id);
		searchmap.put("startDate", starttime);
		searchmap.put("endDate", endtime);
		searchmap.put("ne_no", ne_no);
		searchmap.put("pay_type", pay_type);
		searchmap.put("company_name", company_name);
		Map<String,Object> returnmap = statService.findResourceCount(searchmap);
		this.returnObjectToJSON(returnmap);
	}
	
	/**
	 * 区域组织收入汇总
	 */
	public void findAreaSum() {
		Map<String, String> searchMap = getAreaSumMap();
		List<Map<String, Object>> list = statService.findAreaSum(searchMap);
		Integer count = statService.findAreaSumCmt(searchMap);
		this.returnJsonData(list, count);
	}

	public void findAreaSumSummary(){
		Map<String, String> searchMap = getAreaSumMap();
		List<Map<String, Object>> areaSumSummary = statService.findAreaSumSummary(searchMap);
		this.returnJsonDataNoCount(areaSumSummary);
	}

	public Map<String,String> getAreaSumMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String company_name = request.getParameter("company_name");
		String province_id = request.getParameter("province_id");
		String city_id= request.getParameter("city_id");
		String region_id = request.getParameter("region_id");
		String endtime = request.getParameter("endtime");
		String starttime = request.getParameter("starttime");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String nextPageType = request.getParameter("nextPageType");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
        String u_companyId = session.getAttribute("u_companyId").toString();
        Map<String,String> searchMap = new HashMap<String,String>();
		if(nextPageType.equals("search")){
			searchMap.put("company_name", company_name);
		}
		searchMap.put("company_name", company_name);
		searchMap.put("province_id", province_id);
		searchMap.put("city_id", city_id);
		searchMap.put("region_id", region_id);
		if(isQueryChildren.equals("0")){
			searchMap.put("isHaveSelf", "0");
            searchMap.put("u_company_id", u_companyId);
		}
		searchMap.put("hierarchy_o",hierarchy);
		searchMap.put("endDate", endtime);
		searchMap.put("startDate", starttime);
		searchMap.put("start", start);
		searchMap.put("pageSize", limit);
		return searchMap;
	}
/*
 * cl - 设备区域组织lb
 * */
	public void findAreaClientSum() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_name = request.getParameter("company_name");
		String province_id = request.getParameter("province_id");
		String city_id= request.getParameter("city_id");
		String region_id = request.getParameter("region_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String nextPageType = request.getParameter("nextPageType");
		Map<String,String> searchMap = new HashMap<String,String>();
		if(nextPageType.equals("search")){
			searchMap.put("company_name", company_name);
		}
		searchMap.put("province_id", province_id);
		searchMap.put("city_id", city_id);
		searchMap.put("region_id", region_id);
		searchMap.put("start", start);
		searchMap.put("pageSize", limit);
		List<Map<String, Object>> list = statService.findAreaClientSum(searchMap);
		Integer count = statService.findAreaSumCmt(searchMap);
		this.returnJsonData(list, count);
	}
	/*
	 * cl - 设备区域组织汇总
	 * */
	public void findAreaFacility() {
		Map<String, String> searchMap = getAreaFacilityMap();
		List<Map<String, Object>> list = statService.findAreaFacility(searchMap);
		Integer count = statService.findAreaFacilityCnt(searchMap);
		this.returnJsonData(list, count);
	}
/*
 * cl - 底部汇总 区域设备收入List<Map<String, Object>> list = statService.findAreaFacilitySum(searchMap);
 * */
	public void findAreaFacilitySum() {
		Map<String, String> searchMap = getAreaFacilityMap();
		List<Map<String, Object>> list = statService.findAreaFacilitySum(searchMap);
		this.returnJsonDataNoCount(list);
	}
	
	private Map<String, String> getAreaFacilityMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_name = request.getParameter("company_name");
		String province_id = request.getParameter("province_id");
		String city_id= request.getParameter("city_id");
		String snNum= request.getParameter("snNum");
		String payType= request.getParameter("payType");
		String region_id = request.getParameter("region_id");
		String start = request.getParameter("start");
		String endPrice = request.getParameter("endPrice");
		String endPayDate = request.getParameter("endtime");
		String starttime = request.getParameter("starttime");
		String limit = request.getParameter("limit");
		String lv1_company = request.getParameter("lv1_company");
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是包含下级
		Map<String,String> searchMap = new HashMap<String,String>();
		if("1".equals(isQueryChildren)){
			searchMap.put("isHaveSelf","1");
		}else{
			searchMap.put("isHaveSelf","0");
		}
		searchMap.put("hierarchy", hierarchy);
		searchMap.put("company_name", company_name);
		searchMap.put("province_id", province_id);
		searchMap.put("city_id", city_id);
		searchMap.put("snNum", snNum);
		searchMap.put("lv1_company", lv1_company);
		searchMap.put("payType", payType);
		searchMap.put("endPrice", endPrice);
		searchMap.put("company_name", company_name);
		searchMap.put("startPayDate", starttime);
		searchMap.put("endPayDate", endPayDate);
		searchMap.put("region_id", region_id);
		searchMap.put("firstIndex", start);
		searchMap.put("pageSize", limit);
		return searchMap;
	}
	/*
	 * 导出 设备区域 - cl
	 * */
	public void findAreaFacilityDC() throws UnsupportedEncodingException {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_name =encodeString(request.getParameter("company_name"));
		String province_id = request.getParameter("province_id");
		String city_id= request.getParameter("city_id");
		String snNum= encodeString(request.getParameter("snNum"));
		String payType= request.getParameter("payType");
		String region_id = request.getParameter("region_id");
		String start = request.getParameter("start");
		String endPrice = request.getParameter("endPrice");
		String endPayDate = request.getParameter("endtime");
		String starttime = request.getParameter("starttime");
		String limit = request.getParameter("limit");
		String isQueryChildren = request.getParameter("isQueryChildren");//这里是包含下级
		Map<String,String> searchMap = new HashMap<String,String>();
		if("1".equals(isQueryChildren)){
			searchMap.put("isHaveSelf","1");
		}else{
			searchMap.put("isHaveSelf","0");
		}
		searchMap.put("hierarchy", hierarchy);
		searchMap.put("company_name", company_name);
		searchMap.put("province_id", province_id);
		searchMap.put("city_id", city_id);
		searchMap.put("snNum", snNum);
		searchMap.put("payType", payType);
		searchMap.put("endPrice", endPrice);
		searchMap.put("company_name", company_name);
		searchMap.put("startPayDate", starttime);
		searchMap.put("endPayDate", endPayDate);
		searchMap.put("region_id", region_id);
		searchMap.put("firstIndex", start);
		searchMap.put("pageSize", limit);
		searchMap.put("firstIndex", "0");
		searchMap.put("pageSize", "65535");
		List<Map<String, Object>> list = statService.findAreaFacility(searchMap);
		
		//导出汇总
		List<Map<String, Object>> sumList = statService.findAreaFacilitySum(searchMap);
		Map<String, Object> SumMap = sumList.get(0);
		Object je= SumMap.get("priceSum");
		Object dd= SumMap.get("countSum");
		Object tj = "本次导出金额总计："+je+"元,订单总计："+dd+"单";
		Map<String, Object> addMap = new HashMap<String,Object>();
		addMap.put("gather", tj);
		list.add(addMap);
		
		String[] columnNames = {"省","市","区","一级组织","客户编码","组织","SN码","别名","支付方式","金额","订单数量",""};
		String[] columnFields = {"province","city","region","province_company_name","province_company_code","company_name","sn_num","alias","pay_type","pay_sum","pay_count"
		,"gather"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(list, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "区域行业客户收入汇总", "列表", "信息");
	}
	public void findAreaClientSumDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_name = encodeString(request.getParameter("company_name"));
		String province_id = request.getParameter("province_id");
		String city_id= request.getParameter("city_id");
		String region_id = request.getParameter("region_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String nextPageType = request.getParameter("nextPageType");
		Map<String,String> searchMap = new HashMap<String,String>();
		if(nextPageType.equals("search")){
			searchMap.put("company_name", company_name);
		}
		searchMap.put("province_id", province_id);
		searchMap.put("city_id", city_id);
		searchMap.put("region_id", region_id);
		searchMap.put("start", start);
		searchMap.put("pageSize", limit);
		List<Map<String, Object>> list = statService.findAreaClientSum(searchMap);
		
		String[] columnNames = {"省","市","区","组织","投放设备台数"};

		String[] columnFields = {"province","city","region","company_name","device_cnt",
		};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(list, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "区域行业客户收入汇总", "列表", "信息");
	}
	
	/*
	 * 区域组织收入导出
	 * */
	public void findAreaSumDC()  {
		Map<String, String> searchMap = getAreaSumMap();
		searchMap.put("pageSize", "65535");
		List<Map<String, Object>> list = statService.findAreaSum(searchMap);
		List<Map<String, Object>> areaSumSummary = statService.findAreaSumSummary(searchMap);
		Map<String, Object> stringObjectMap = areaSumSummary.get(0);
		Map<String,Object> addmap=new HashMap<>();
		if(stringObjectMap!=null){
			String neCount = stringObjectMap.get("neCount").toString();
            BigDecimal sum = new BigDecimal(stringObjectMap.get("paySum").toString());
            String paySum = sum.toPlainString();
            addmap.put("gather","本次查询设备总计"+neCount+"台，总支付金额"+paySum+"元");
		}else{
			addmap.put("gather","本次查询设备总计0台，总支付金额0元");
		}
		list.add(addmap);
		String[] columnNames = {"省","市","区","一级组织","组织","设备台数","总检测数","净检测数","现金支付数","免费支付数","口令支付数","年卡支付数","支付金额","汇总"};

		String[] columnFields = {"province","city","region","company_name_lv1","company_name","device_cnt",
		"inspect_count","valid_inspect_count","wxpay_count","pay_count2","pay_count3","pay_count4","pay_sum","gather"};
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(list, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "区域行业客户收入汇总", "列表", "信息");
	}
	
	
	public void findPayOrder() {
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String order_num = request.getParameter("order_num");
		String pay_num = request.getParameter("pay_num");
		String limit = request.getParameter("limit");
		String start = request.getParameter("start");
		String startDate = request.getParameter("startDate");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String endDate = request.getParameter("endDate");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String,String> map = new HashMap<String,String>();
		if(nextPageType.equals("search")) {
			map.put("order_num", order_num);
			map.put("pay_num",pay_num);
		}
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("pay_channel_id", pay_channel_id);
		map.put("pageSize", limit);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		List<Map<String, Object>> returnList = statService.findPayOrder(map);
		Integer count = statService.findPayOrderCnt(map);
		this.returnJsonData(returnList, count);
	}
	
	public void checkOrder() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String u_company_id = session.getAttribute("u_companyId").toString();
		String order_num = request.getParameter("order_num");
		List<Map<String,Object>> payChanel = payOrderServiceImpl.findPayChanel();
		WxPayService wxPayService=null;
		int count=0;
		for (Map<String, Object> map : payChanel) {
			String company_id = map.get("company_id").toString();
			
			if(u_company_id.equals(company_id)) {
				count++;
				Map<String,String> wxmap = new HashMap<String,String>();
				wxmap.put("wxAppId", map.get("wx_app_id").toString());
				wxmap.put("wxMchId", map.get("pay_tenant_no").toString());
				wxmap.put("wxMchKey", map.get("pay_secret").toString());
				wxPayService = WxUtil.getInstince(wxmap);
			}
		}
		if(count==0) {
			for (Map<String, Object> map : payChanel) {
				if("1".endsWith(map.get("company_id").toString())) {
					Map<String,String> wxmap = new HashMap<String,String>();
					wxmap.put("wxAppId", map.get("wx_app_id").toString());
					wxmap.put("wxMchId", map.get("pay_tenant_no").toString());
					wxmap.put("wxMchKey", map.get("pay_secret").toString());
					wxPayService = WxUtil.getInstince(wxmap);
				}
			}
		}
		JSONObject jsonObject = new JSONObject();
		try {
			WxPayOrderQueryResult wxresult = wxPayService.queryOrder("",order_num);
			jsonObject.put("result", wxresult);
			logger.info(wxresult.toString());
		}catch(WxPayException e) {
			logger.error(e);
		}
		this.returnObjectToJSON(jsonObject);
	}
	
	public void findrefundOrderList() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String companyId = request.getParameter("company_id");
		String query = request.getParameter("isQueryChildren");
		String order_num = request.getParameter("order_num");
		String pay_num = request.getParameter("payNum");
		String mobile = request.getParameter("mobile");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String start = request.getParameter("start");
		String pageSize = request.getParameter("limit");
		Map<String,String> searchmap = new HashMap<String,String>();
		if(query.equals("1")) {
			searchmap.put("query", query);
		}
		searchmap.put("order_num", order_num);
		searchmap.put("pay_num", pay_num);
		searchmap.put("userTel", mobile);
		searchmap.put("startDate", startDate);
		searchmap.put("endDate", endDate);
		searchmap.put("pay_channel_id", pay_channel_id);
		searchmap.put("start",start);
		searchmap.put("pageSize", pageSize);
		if(companyId!=null&&companyId!="") {
			searchmap.put("company_id", companyId);
		}else {
			searchmap.put("company_id",u_company_id);
		}
		int count = payOrderServiceImpl.findrefundOrderListCnt(searchmap);
		List<Map<String,Object>> returnlist = payOrderServiceImpl.findrefundOrderList(searchmap);
		this.returnJsonData(returnlist, count);
		
	}
	
	public void findrefundOrderListDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String companyId = request.getParameter("company_id");
		String query = request.getParameter("isQueryChildren");
		String order_num = request.getParameter("order_num");
		String pay_num = request.getParameter("payNum");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String mobile = request.getParameter("mobile");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		Map<String,String> searchmap = new HashMap<String,String>();
		if(query.equals("1")) {
			searchmap.put("query", query);
		}
		searchmap.put("order_num", order_num);
		searchmap.put("pay_num", pay_num);
		searchmap.put("userTel", mobile);
		searchmap.put("pay_channel_id", pay_channel_id);
		searchmap.put("startDate", startDate);
		searchmap.put("endDate", endDate);
		searchmap.put("start","0");
		searchmap.put("pageSize", "65535");
		if(companyId!=null&&companyId!="") {
			if(companyId.equals("undefined")){
				searchmap.put("company_id",u_company_id);
			}else {
				searchmap.put("company_id", companyId);
			}
		}else {
			searchmap.put("company_id",u_company_id);
		}
		List<Map<String,Object>> returnlist = payOrderServiceImpl.findrefundOrderList(searchmap);
		
		String[] columnNames = {"一级组织","客户编码","所属组织","设备SN","设备别名","订单号","支付流水号","金额","套餐","支付通道","支付通道别名","退单时间"};

		String[] columnFields = {"province_company_name","province_company_code","company_name","sn_num","device_name","order_num","pay_num","pay_price",
		"commodity_name","pay_channel_name","pay_channel_aliasname","tradeTime"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(returnlist, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "微信退单列表", "列表", "信息");
		
		
	}
	
	public void findRefundCount() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String companyId = request.getParameter("company_id");
		String query = request.getParameter("isQueryChildren");
		String order_num = request.getParameter("order_num");
		String pay_num = request.getParameter("payNum");
		String mobile = request.getParameter("mobile");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String start = request.getParameter("start");
		String pageSize = request.getParameter("limit");
		Map<String,String> searchmap = new HashMap<String,String>();
		if(query.equals("1")) {
			searchmap.put("query", query);
		}
		searchmap.put("order_num", order_num);
		searchmap.put("pay_num", pay_num);
		searchmap.put("userTel", mobile);
		searchmap.put("startDate", startDate);
		searchmap.put("endDate", endDate);
		searchmap.put("pay_channel_id", pay_channel_id);
		searchmap.put("start",start);
		searchmap.put("pageSize", pageSize);
		if(companyId!=null&&companyId!="") {
			searchmap.put("company_id", companyId);
		}else {
			searchmap.put("company_id",u_company_id);
		}
		List<Map<String,Object>> count = statService.findRefundCount(searchmap);
		this.returnJsonDataNoCount(count);
	}
	
	
	
	
	
	/**
	 * 修改年卡详情
	 */
	public void updateYearCardDetail(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（修改人ID）
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
	
		String yearcard_id = request.getParameter("yearcard_detail_id");
		
		String remark = request.getParameter("remark");
		map.put("update_by", update_by);
		map.put("update_date", new Date());
		map.put("yearcard_detail_id", yearcard_id);
		map.put("remark", remark);
		try {	
			String msg = statService.updateYearCardDetail(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	
	
	/**
	 * <pre>addYearCard(创建年卡)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月21日 上午11:15:50     </pre>
	 */
	public void addYearCard(){
		
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		//批次数量
		String batch_count = request.getParameter("batch_count");
		//年卡个数
		String batch_cnt = request.getParameter("batch_cnt");
		//年卡类型新增默认为1年卡
		String yearcard_type = request.getParameter("yearcard_type");
		//开始时间
		String start_time = request.getParameter("start_time");
		//结束时间
		String end_time = request.getParameter("end_time");
		
		
		//备注
		String remark = request.getParameter("remark");
		//设备id
		String ne_id = request.getParameter("ne_id").toString();
		//发放对象类型：1：组织  2：设备
		String target_type = request.getParameter("target_type");
		//使能状态,0：禁止 ；1：使能 创建默认为1
		String enable_status = "1";
		//年卡次数
		String yearcard_times = request.getParameter("yearcard_times");
		if("3".equals(yearcard_type)&& StringUtils.isBlank(yearcard_times)){
			yearcard_times = "-1";//无限卡
		}
		//年卡剩余次数
		String left_times = yearcard_times;
		//年卡有天数
		String valid_duration = request.getParameter("valid_duration");
		String neNos = request.getParameter("a_arrNeNo");
		
		String buyer_id = request.getParameter("buyer_id");
		Map<String, Object> buyerMap = orgUserService.loadOrginfo(buyer_id);
		String buyer_hierarchy = "";
		if(buyerMap != null){
			 Object selecthierarchyobj = buyerMap.get("hierarchy");
			 buyer_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		//创建时间（当前时间）
		String create_date = DateUtil.getCurrentTime();
		
		List<Map<String,String>> resList = new ArrayList<Map<String,String>>();
		
		if(target_type.equals("2")) {//如果新增的是设备
			StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
			String[] nos = replaceSpecialStr(neNos).trim().replace("。",",").replace("，",",").split(",");
			if(nos.length == 0) {
				super.returnFailur("添加失败,未选择设备。");
				return;
			}
			for(int i=0;i<nos.length;i++) {
				String ne_no = nos[i];
				Map<String, String> map2 = new HashMap<String, String>();
				map2.put("ne_no", ne_no);
				map2.put("hierarchy", hierarchy);
				Map<String, Object> ne = deviceService.findNeByNeNo(map2);
				if(ne==null) {
					returnNos.append(ne_no+',');
				}else {
					Map<String,String> resMap = new HashMap<String,String>();
					resMap.put("target_type", target_type);
					resMap.put("res_id", ne.get("ne_id").toString());
					resMap.put("hierarchy", ne.get("hierarchy").toString());
					resMap.put("create_by", create_by);
					resMap.put("create_date", create_date);
					resMap.put("remark", remark);
					resList.add(resMap);
				}
			}
			String m = returnNos.toString();
			if(StringUtils.isNotBlank(m)) {
				super.returnFailur("添加失败："+m.substring(0,m.length() - 1)+"不存在。");
				return;
			}
		}else{
			//组织id
			String company_id = request.getParameter("company_id");
			if(StringUtils.isBlank(company_id)) {
				super.returnFailur("添加失败,未选择组织范围。");
				return;
			}
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 Map<String,String> resMap = new HashMap<String,String>();
					resMap.put("target_type", target_type);
					resMap.put("res_id", company_id);
					resMap.put("hierarchy",select_hierarchy);
					resMap.put("create_by", create_by);
					resMap.put("create_date", create_date);
					resMap.put("remark", remark);
					resList.add(resMap);
			}else{
				super.returnFailur("添加失败,所选择组织不存在。");
				return;
			}
		}
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("buyer_id", buyer_id);
		map.put("buyer_hierarchy", buyer_hierarchy);
		map.put("left_times", left_times);
		map.put("target_type", target_type);
		map.put("enable_status", enable_status);
		map.put("batch_count", batch_count);
		map.put("batch_cnt", batch_cnt);
		map.put("yearcard_type", yearcard_type);
		map.put("create_by", create_by);
		map.put("create_date", create_date);
		map.put("start_time", start_time);
		map.put("end_time", end_time);
		map.put("remark", remark);
		map.put("yearcard_times", yearcard_times);
		if(StringUtils.isBlank(valid_duration)){
			try {
				valid_duration = DateUtil.daysBetween(start_time, end_time)+"";
			} catch (ParseException e) {
				logger.error("计算日期出错", e);
				super.returnFailur("添加失败,计算日期出错。");
				return;
			}
		}
		map.put("valid_duration", valid_duration);
		map.put("resList", resList);
		try {	
			String msg = statService.addYearCard(map);
			if (msg.equals("success")) {
				super.returnSuccess("添加成功！");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>cancellationYearCard(作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:58:57     </pre>
	 */
	public void cancellationYearCard(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String yearcard_id  = request.getParameter("yearcard_id");
		String enable_status  = request.getParameter("enable_status");
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		map.put("yearcard_id", yearcard_id);
		map.put("enable_status", enable_status);
		map.put("update_by", update_by);
		map.put("update_date", DateUtil.getCurrentTime());
		try {	
			String msg = statService.cancellationYearCard(map);
			if (msg.equals("success")) {
				statService.updateYearCardDetail(map);
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>updatePromotionPasswd(年卡修改)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午2:52:05     </pre>
	 */
	public void updateYearCard(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（修改人ID）
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		
		//开始时间
		String start_time = request.getParameter("start_time");
		//结束时间
		String end_time = request.getParameter("end_time");
		
		//创建时间（当前时间）
		String update_date = DateUtil.getCurrentTime();
		//批次id
		String yearcard_id = request.getParameter("yearcard_id");
		//设备id
		String ne_ids = request.getParameter("ne_Wid");
		//发放对象类型：1：组织  2：设备
		String target_type = request.getParameter("target_type");
		String remark = request.getParameter("remark");
		String buyer_id = request.getParameter("u_buyer_id");
		Map<String, Object> buyerMap = orgUserService.loadOrginfo(buyer_id);
		String buyer_hierarchy = "";
		if(buyerMap != null){
			 Object selecthierarchyobj = buyerMap.get("hierarchy");
			 buyer_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		List<Map<String,String>> resList = new ArrayList<Map<String,String>>();
		if(target_type.equals("2")) {//如果新增的是设备
			StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
			String a_arrNeNo = request.getParameter("m_arrNeNo");
			String[] nos = replaceSpecialStr(a_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if(nos.length == 0) {
				super.returnFailur("添加失败,未选择设备。");
				return;
			}
			for(int i=0;i<nos.length;i++) {
				String ne_no = nos[i];
				Map<String, String> map2 = new HashMap<String, String>();
				map2.put("ne_no", ne_no);
				map2.put("hierarchy", hierarchy);
				Map<String, Object> ne = deviceService.findNeByNeNo(map2);
				if(ne==null) {
					returnNos.append(nos[i]+',');
				}else {
					Map<String,String> resMap = new HashMap<String,String>();
					resMap.put("yearcard_id", yearcard_id);
					resMap.put("target_type", target_type);
					resMap.put("res_id", ne.get("ne_id").toString());
					resMap.put("hierarchy", ne.get("hierarchy").toString());
					resMap.put("create_by", update_by);
					resMap.put("remark", remark);
					resList.add(resMap);
				}
			}
			String m = returnNos.toString();
			if(StringUtils.isNotBlank(m)) {
				super.returnFailur("添加失败："+m.substring(0,m.length() - 1)+"不存在。");
				return;
			}
		}else{
			//组织id
			String company_id = request.getParameter("company_id");
			if(StringUtils.isBlank(company_id)) {
				super.returnFailur("添加失败,未选择组织范围。");
				return;
			}
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 Map<String,String> resMap = new HashMap<String,String>();
					resMap.put("yearcard_id", yearcard_id);
					resMap.put("target_type", target_type);
					resMap.put("res_id", company_id);
					resMap.put("hierarchy",select_hierarchy);
					resMap.put("create_by", update_by);
					resMap.put("remark", remark);
					resList.add(resMap);
			}else{
				super.returnFailur("添加失败,所选择组织不存在。");
			}
		}
		map.put("buyer_id", buyer_id);
		map.put("buyer_hierarchy", buyer_hierarchy);
		map.put("target_type", target_type);
		map.put("start_time", start_time);
		map.put("end_time", end_time);
		map.put("update_by", update_by);
		map.put("update_date", update_date);
		map.put("yearcard_id", yearcard_id);
		map.put("remark", remark);
		map.put("resList", resList);
		try {	
			String msg = statService.updateYearCard(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	/**
	 * <pre>findYearCard(年卡主页查询)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月28日 上午10:33:07     </pre>
	 */
	public void findYearCard(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String start = request.getParameter("start");
			String limit = request.getParameter("limit");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			String company_id = 	request.getParameter("company_id");
			String batch_no = request.getParameter("batch_no");
			String enable_status = request.getParameter("enable_status");
			String use_status = request.getParameter("use_status");
			String passwd_val = request.getParameter("passwd_val");
			String userTel = request.getParameter("userTel");
			String isQueryChildren = request.getParameter("isQueryChildren");
			String select_hierarchy="";
			Map<String, String> map = new HashMap<String, String>();
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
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
			map.put("passwd_val", passwd_val);
			map.put("batch_no", batch_no);
			map.put("use_status", use_status);
			map.put("enable_status", enable_status);
			map.put("hierarchy", hierarchy);
			map.put("start", start);
			map.put("limit", limit); 
			List<Map<String, Object>> mapList = statService.findYearCard(map);
			Integer cnt = statService.findYearCardCount(map);
			this.returnJsonData(mapList, cnt);
	}
	
	/**
	 * <pre>findYearCardDetail(根据批次号查询详情)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:22:59     </pre>
	 */
	public void findYearCardDetail(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String batch_no = request.getParameter("batch_no");
		String use_status = request.getParameter("use_status");
		String passwd_val = request.getParameter("passwd_val");
		String remark = request.getParameter("remark");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("start", start);
		map.put("limit", limit);
		map.put("use_status", use_status);
		map.put("batch_no", batch_no);
		map.put("passwd_val", passwd_val);
		map.put("hierarchy", hierarchy);
		map.put("remark", remark);
		thelogin = statService.findYearCardDetail(map);
		Integer count = statService.findYearCardDetailCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * <pre>findYearCardUseDetail(根据年卡口令查询使用记录)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:34:16     </pre>
	 */
	public void findYearCardUseDetail(){
		Map<String, String> map = getYearCardUseDetailMap();
		List<Map<String, Object>> thelogin = statService.findYearCardUseDetail(map);
		Integer count = statService.findYearCardUseDetailCount(map);
		this.returnJsonData(thelogin,count);
	}


	private Map<String, String> getYearCardUseDetailMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String yearcard_detail_id = request.getParameter("yearcard_detail_id");
		String ne_no = request.getParameter("ne_no");
		String userTel = request.getParameter("userTel");
		String startDate  = request.getParameter("startDate");
		String endDate  = request.getParameter("endDate");
		Map<String, String> map = new HashMap<String, String>();
		map.put("start", start);
		map.put("limit", limit);
		map.put("ne_no", ne_no);
		map.put("userTel", userTel);
		map.put("yearcard_detail_id", yearcard_detail_id);
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		return map;
	}
	/**
	 * <pre>findYearCardUseDetailDC(根据年卡口令查询使用记录导出)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:34:16     </pre>
	 */
	public void findYearCardUseDetailDC(){
		Map<String, String> map = getYearCardUseDetailMap();
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>> thelogin = statService.findYearCardUseDetail(map);
		
		String[] columnNames = {"组织名称","使用设备SN","设备别名","年卡密钥","用户昵称",
								"用户手机号","使用时间","报告ID"};
		
		String[] columnFields = {"company_name","ne_no","device_name","passwd_val","nick_name",
				"userTel","use_date","inspect_code"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
 
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "年卡使用记录", "列表", "信息");
				
	}
	/**
	 * <pre>exportYearCard(年卡主页导出)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午4:02:08     </pre>
	 */
	public void exportYearCard(){
		Map<String, String> map = getFindYearCard();
		map.put("start", "0");
		map.put("limit", "65535"); 
		List<Map<String, Object>> mapList = statService.findYearCard(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("enable_status") != null) {
				mapList.get(i).put("enable_status", mapList.get(i).get("enable_status").toString());
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("status", "可用");
				}if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("status", "不可用");
				}
			}
			if (mapList.get(i).get("target_type") != null) {
				if(mapList.get(i).get("target_type") != null){
					if (mapList.get(i).get("target_type").toString().equals("1")) {
						mapList.get(i).put("target_type", "组织");
					}if (mapList.get(i).get("target_type").toString().equals("2")) {
						mapList.get(i).put("target_type", "设备");
					}
				}
			}
			if (mapList.get(i).get("yearcard_type") != null) {
				if(mapList.get(i).get("yearcard_type") != null){
					if (mapList.get(i).get("yearcard_type").toString().equals("1")) {
						mapList.get(i).put("yearcard_type", "记名计次卡");
					}if (mapList.get(i).get("yearcard_type").toString().equals("2")) {
						mapList.get(i).put("yearcard_type", "不记名计次卡");
					}if (mapList.get(i).get("yearcard_type").toString().equals("3")) {
						mapList.get(i).put("yearcard_type", "无限卡");
					}
				}
			}
		}
		String[] columnNames = {"买家名称","年卡类型","批次号","适用范围","年卡个数","状态","有效期","备注"};

		String[] columnFields = {"buyer_company_name","yearcard_type","batch_no","target_type","batch_cnt","status","validity_period","remark"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "年卡批次", "列表", "信息");
	}


	/** <pre>getFindYearCard(这里用一句话描述这个方法的作用)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月6日 上午2:52:14     
	 * @return</pre>    
	 */
	private Map<String, String> getFindYearCard() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_id = 	request.getParameter("company_id");
		String batch_no = request.getParameter("batch_no");
		String enable_status = request.getParameter("enable_status");
		String use_status = request.getParameter("use_status");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		Map<String, String> map = new HashMap<String, String>();
		Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
			 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("company_id", company_id);
			}
		map.put("batch_no", batch_no);
		map.put("use_status", use_status);
		map.put("enable_status", enable_status);
		map.put("hierarchy", hierarchy);
		return map;
	}
	
	/**
	 * <pre>getNeByYearCardBatchNo(根据年卡批id查询设备)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午5:30:44     </pre>
	 */
	public void getNeByYearCardId(){
		HttpServletRequest request = this.getHttpServletRequest();
		String yearcard_id = request.getParameter("yearcard_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("yearcard_id", yearcard_id);
		List<Map<String, Object>> mapList = statService.getNeByYearCardId(map);
		this.returnJsonDataNoCount(mapList);
	}
	
	/**
	 * <pre>distributionYearCardId(分发)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月23日 下午2:29:05     </pre>
	 */
	public void distributionYearCardId(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String company_id = 	request.getParameter("company_id");
		String batch_no = request.getParameter("batch_no");
		//当前登录人（修改人ID）
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		//修改时间（当前时间）
		String update_date = DateUtil.getCurrentTime();
		map.put("batch_no", batch_no);
		map.put("update_by", update_by);
		map.put("update_date", update_date);
		map.put("company_id", company_id);
		try {	
			String msg = statService.distributionYearCardId(map);
			if (msg.equals("success")) {
				super.returnSuccess("分发成功！");
			}else {
				super.returnFailur("分发失败");
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>exportYearCardDetail(详情导出)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月27日 下午2:42:22     </pre>
	 */
	public void exportYearCardDetail(){
		Map<String, String> map = getFindYearCardDetail();
		map.put("start", "0");
		map.put("limit", "65535");
		//先查卡类型
		List<Map<String, Object>> ycList = statService.findYearCard(map);
		if(ycList==null || ycList.size()==0){
			super.returnFailur("导出失败，数据不存在");
			return;
		}
		Object type = ycList.get(0).get("yearcard_type");
		List<Map<String, Object>> mapList = statService.findYearCardDetail(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("use_status") != null) {
				mapList.get(i).put("use_status", mapList.get(i).get("use_status").toString());
			}
			if(mapList.get(i).get("use_status") != null){
				if (mapList.get(i).get("use_status").toString().equals("0")) {
					mapList.get(i).put("status", "未绑定");
				}if (mapList.get(i).get("use_status").toString().equals("1")) {
					mapList.get(i).put("status", "已绑定");
				}
			}
		}
		String[] columnNames = {"年卡秘钥","状态","已用次数","卡总次数","卡剩余次数","截止日期","绑定人姓名","绑定人手机号","绑定时间","备注"};
		String[] columnFields = {"passwd_val","status","usedCount","yearcard_times","left_times","end_time","nick_name","userTel","use_date","remark"};	
		if(type!=null && "2".equals(type.toString())){
			 columnNames = new String[]{"年卡秘钥","状态","已用次数","卡总次数","卡剩余次数","截止日期","备注"};
			 columnFields =  new String[]{"passwd_val","status","usedCount","yearcard_times","left_times","end_time","remark"};	
			 
		}else if(type!=null && "3".equals(type.toString())){
			columnNames = new String[]{"年卡秘钥","状态","已用次数","截止日期","备注"};
			 columnFields =  new String[]{"passwd_val","status","usedCount","end_time","remark"};	
		}
		
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "年卡统计", "列表", "信息");
	}


	/** <pre>getFindYearCardDetail  
	 * 创建人：LZB  
	 * 创建时间：2018年12月6日 上午2:51:43     
	 * @return</pre>    
	 */
	private Map<String, String> getFindYearCardDetail() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String batch_no = request.getParameter("batch_no");
		String use_status = request.getParameter("use_status");
		String passwd_val = request.getParameter("passwd_val");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("use_status", use_status);
		map.put("batch_no", batch_no);
		map.put("passwd_val", passwd_val);
		map.put("hierarchy", hierarchy);
		return map;
	}
	
	/**
	 * <pre>findYearCardScope(年卡所属范围)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月4日 下午4:39:06     </pre>
	 */
	public void findYearCardScope(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String yearcard_id = request.getParameter("yearcard_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("yearcard_id", yearcard_id);
		map.put("hierarchy", hierarchy);
		map.put("ne_no", ne_no);
		map.put("device_name", device_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = statService.findYearCardScope(map);
		Integer count = statService.findYearCardScopeCount(map);
		this.returnJsonData(thelogin,count);
	}
	
	/**
	 * <pre>exportfindYearCardScope(导出年卡所属范围)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月4日 下午4:45:26     </pre>
	 */
	public void exportfindYearCardScope(){
		Map<String, String> map = getFindYearCardScope();
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>> mapList = statService.findYearCardScope(map);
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
		3, 1, "年卡所属范围", "列表", "信息");
	}


	/** <pre>getFindYearCardScope  
	 * 创建人：LZB  
	 * 创建时间：2018年12月6日 上午2:49:00     
	 * @return</pre>    
	 */
	private Map<String, String> getFindYearCardScope() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String yearcard_id = request.getParameter("yearcard_id");
		String ne_no = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		Map<String, String> map = new HashMap<String, String>();
		map.put("yearcard_id", yearcard_id);
		map.put("hierarchy", hierarchy);
		map.put("ne_no", ne_no);
		map.put("device_name", device_name);
		return map;
	}
	
	/**
	 * 正则：去掉字符串空格/换行符/回车
	 * @param str
	 * @return
	 */
	public static String replaceSpecialStr(String str) {
        String repl = "";
        if (str!=null) {
            Pattern p = Pattern.compile("\\s*|\t|\r|\n");
            Matcher m = p.matcher(str);
            repl = m.replaceAll("");
        }
        return repl;
    }
	
	public void findYearCardReportform(){
		Map<String, String> map = getFindYearcardReportformMap();
		List<Map<String, Object>> thelogin = statService.findYearCardReportform(map);
		Integer count = statService.findYearCardReportformCount(map);
		this.returnJsonData(thelogin,count);
	}


	private Map<String, String> getFindYearcardReportformMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_id = request.getParameter("company_id");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String remark = 	request.getParameter("remark");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String yearcard_type = 	request.getParameter("yearcard_type");
		String enable_status = 	request.getParameter("enable_status");
		String batch_no = 	request.getParameter("batch_no");
		String passwd_val = 	request.getParameter("passwd_val");
		String isQueryChildren = request.getParameter("isQueryChildren");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		String select_hierarchy="";
		Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("yearcard_type", yearcard_type);
		map.put("enable_status", enable_status);
		map.put("batch_no", batch_no);
		map.put("passwd_val", passwd_val);
		map.put("starttime", starttime);
		map.put("endtime", endtime);
		map.put("remark", remark);
		map.put("start", start);
		map.put("limit", limit);
		return map;
	}
	
	public void findYearCardReportformDC(){
		Map<String, String> map = getFindYearcardReportformMap();
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>> mapList = statService.findYearCardReportform(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("yearcard_type") != null) {
				mapList.get(i).put("yearcard_type", mapList.get(i).get("yearcard_type").toString());
			}
			if(mapList.get(i).get("yearcard_type") != null){
				if (mapList.get(i).get("yearcard_type").toString().equals("1")) {
					mapList.get(i).put("yearcard_type", "记名计次卡");
				}if (mapList.get(i).get("yearcard_type").toString().equals("2")) {
					mapList.get(i).put("yearcard_type", "不记名计次卡");
				}if (mapList.get(i).get("yearcard_type").toString().equals("3")) {
					mapList.get(i).put("yearcard_type", "无限卡");
				}
			}
			if(mapList.get(i).get("enable_status") != null){
				if (mapList.get(i).get("enable_status").toString().equals("1")) {
					mapList.get(i).put("enable_status", "可用");
				}if (mapList.get(i).get("enable_status").toString().equals("0")) {
					mapList.get(i).put("enable_status", "不可用");
				}
			}
		}
		String[] columnNames = {"组织","年卡","年卡批次","备注","状态","年卡次数","年卡剩余次数","使用次数","年卡类型"};

		String[] columnFields = {"company_name","passwd_val","batch_no","remark","enable_status","yearcard_times","left_times","used_count","yearcard_type"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "年卡使用情况", "列表", "信息");
	}
	
	public void findYearcrdByDay(){
		Map<String, String> map = getFindYearcardByDayMap();
		List<Map<String, Object>> thelogin = statService.findYearcrdByDay(map);
		Integer cnt = statService.findYearcrdByDayCount(map);
		this.returnJsonData(thelogin, cnt);
		}


	private Map<String, String> getFindYearcardByDayMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String company_id = request.getParameter("company_id");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String remark = request.getParameter("remark");
		String yearcard_type = 	request.getParameter("yearcard_type");
		String yearcard_detail_id = request.getParameter("yearcard_detail_id");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String enable_status = 	request.getParameter("enable_status");
		String batch_no = 	request.getParameter("batch_no");
		String passwd_val = 	request.getParameter("passwd_val");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		String select_hierarchy="";
		Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("yearcard_type", yearcard_type);
		map.put("yearcard_detail_id", yearcard_detail_id);
		map.put("enable_status", enable_status);
		map.put("batch_no", batch_no);
		map.put("passwd_val", passwd_val);
		map.put("starttime", starttime);
		map.put("endtime", endtime);
		map.put("remark", remark);
		map.put("start", start);
		map.put("limit", limit);
		return map;
	}
	
	public void findYearcardDetailSum(){
		Map<String, String> map = getFindYearcardReportformMap();
		List<Map<String,Object>> mapList = statService.findYearcardDetailSum(map);
		this.returnJsonDataNoCount(mapList);
	}
	
	public void findYearcrdByDayDC(){
		
		Map<String, String> map =getFindYearcardByDayMap();
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>> mapList = statService.findYearcrdByDay(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("yearcard_type") != null) {
				mapList.get(i).put("yearcard_type", mapList.get(i).get("yearcard_type").toString());
			}
			if(mapList.get(i).get("yearcard_type") != null){
				if (mapList.get(i).get("yearcard_type").toString().equals("1")) {
					mapList.get(i).put("yearcard_type", "记名计次卡");
				}if (mapList.get(i).get("yearcard_type").toString().equals("2")) {
					mapList.get(i).put("yearcard_type", "不记名计次卡");
				}if (mapList.get(i).get("yearcard_type").toString().equals("3")) {
					mapList.get(i).put("yearcard_type", "无限卡");
				}
			}
		}
		String[] columnNames = {"年卡","买家","使用次数","年卡类型","使用时间"};

		String[] columnFields = {"passwd_val","buyer_name","used_count","yearcard_type","use_date"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "年卡日分析", "列表", "信息");
	}
	
}
