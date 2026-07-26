package com.plat.action.plat;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFHeader;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.web.multipart.MultipartFile;

import com.plat.action.BaseAction;
import com.plat.controller.DeviceControlUtils;
import com.plat.dao.IOrgUserDao;
import com.plat.model.plat.PlatRoleUser;
import com.plat.model.plat.TariffPackage;
import com.plat.service.ICommandPayService;
import com.plat.service.IDeviceService;
import com.plat.service.IProfitService;
import com.plat.service.plat.IErpAckOrderService;
import com.plat.service.plat.ISalePayOrderService;
import com.plat.service.plat.PlatResourceService;
import com.plat.service.plat.PlatRoleUserService;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;
import com.plat.util.DateUtil;
import com.plat.util.FileUtil;
import com.plat.util.XTBMUtil;
import com.plat.util.export.ExcelUtil;
import com.plat.util.sys.SysProperty;
 

@Controller
@Scope(value = "prototype")
public class DeviceAction extends BaseAction {

	private Logger logger = Logger.getLogger(DeviceAction.class);
	@Resource
	private IDeviceService deviceservice;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private XTBMUtil xTBMUtil;
	@Resource
	private ExcelUtil excelUtil;
	@Resource
	private DeviceControlUtils deviceControlUtils;
	@Resource
	private PlatResourceService platResourceService;
	@Resource
	private IProfitService profitServiceImpl;
	@Resource
	private ICommandPayService commandPayService;
	@Resource
	private PlatRoleUserService platRoleUserService;
	@Resource
	private CloudMapAction cloudMapAction;
	@Resource
	private ISalePayOrderService salePayOrderService;;
	@Resource
	private IErpAckOrderService erpAckOrderService;
	
	private File scene_main_img;
	private File scene_front_img;
	private File scene_side_img;
	private String scene_main_imgFileName;
	private String scene_front_imgFileName;
	private String scene_side_imgFileName;
	
	

	private String uploadContentType;

	public String getUploadContentType() {
		return uploadContentType;
	}

	public void setUploadContentType(String uploadContentType) {
		this.uploadContentType = uploadContentType;
	}
	public File getScene_main_img() {
		File file = new File(scene_main_imgFileName);
		try {
			FileUtils.copyFile(scene_main_img, file);
		} catch (IOException e) {
			logger.error(e);
		}
		if(file.exists()){
			return file;
		}
		
		
		return scene_main_img;
	}

	public void setScene_main_img(File scene_main_img) {
		this.scene_main_img = scene_main_img;
	}

	public File getScene_front_img() {
		File file = new File(scene_front_imgFileName);
		try {
			FileUtils.copyFile(scene_front_img, file);
		} catch (IOException e) {
			logger.error(e);
		}
		if(file.exists()){
			return file;
		}
		return scene_front_img;
	}

	public void setScene_front_img(File scene_front_img) {
		this.scene_front_img = scene_front_img;
	}

	public File getScene_side_img() {
		File file = new File(scene_side_imgFileName);
		try {
			FileUtils.copyFile(scene_side_img, file);
		} catch (IOException e) {
			logger.error(e);
		}
		if(file.exists()){
			return file;
		}
		return scene_side_img;
	}

	public void setScene_side_img(File scene_side_img) {
		this.scene_side_img = scene_side_img;
	}

	

	public String getScene_main_imgFileName() {
		return scene_main_imgFileName;
	}

	public void setScene_main_imgFileName(String scene_main_imgFileName) {
		this.scene_main_imgFileName = scene_main_imgFileName;
	}

	public String getScene_front_imgFileName() {
		return scene_front_imgFileName;
	}

	public void setScene_front_imgFileName(String scene_front_imgFileName) {
		this.scene_front_imgFileName = scene_front_imgFileName;
	}

	public String getScene_side_imgFileName() {
		return scene_side_imgFileName;
	}

	public void setScene_side_imgFileName(String scene_side_imgFileName) {
		this.scene_side_imgFileName = scene_side_imgFileName;
	}

	/**
	 * 公司设备
	 */
	public void findCarByCompanyId() {
		String companyId = this.getHttpServletRequest().getParameter(
				"companyId");
		List<Map<String, Object>> carlist = deviceservice
				.findCarByCompanyId(companyId);
		this.returnJsonDataNoCount(carlist);
	}

	/**
	 * 公司设备（带设备命令参数）
	 */
	public void findCarCmdByCompanyId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		String device_status = request.getParameter("device_status");
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String companyId = request.getParameter("companyId");
		String car_id = request.getParameter("car_id");
		String is_used = request.getParameter("is_used");
		
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		Map<String, Object> companymap=null;
		String select_hierarchy="";
		if(companyId!=null&&companyId!="") {
			 companymap = orgmgrDao.loadOrginfo(companyId);
		}else {
			 companymap = orgmgrDao.loadOrginfo("0");
		}
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		
		Map<String, String> map = new HashMap<String, String>();

		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", companyId);
		}
		map.put("hierarchy", hierarchy);
		map.put("ne_no", ne_no);
		map.put("is_used", is_used);
		map.put("device_status", device_status);
		map.put("car_id", car_id);
		map.put("start", start);
		map.put("limit", limit);
		List<Map<String, Object>> carlist = deviceservice.findCarCmdByCompanyId(map); 
		int cnt = deviceservice.findCarCmdByCompanyIdCnt(map); 
		this.returnJsonData(carlist,cnt);
	}

	/**
	 * 终端
	 */
	public void findCarByNeId() {
		String batch_ne_no = this.getHttpServletRequest().getParameter("neno");
		List<Map<String, Object>> nelist = deviceservice
				.findCarByNeId(batch_ne_no);
		this.returnJsonDataNoCount(nelist);
	}

	/**
	 * 根据设备ID查询设备
	 */
	public void findRentStatus() {
		Map<String, String> map = new HashMap<String, String>();
		List<Map<String, Object>> nelist = deviceservice.findRentStatus(map);
		this.returnJsonDataNoCount(nelist);
	}
	/**
	 * 查询设备
	 */
	public void findNeByNeId() {
		String neId = this.getHttpServletRequest().getParameter("neId");
		Map<String, Object> ne = deviceservice.findNeByNeId(neId);
		this.returnObjectToJSON(ne);
	}
	/**
	 * 分销和退货
	 */
	public void reverseNeToCmp() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String source_company_id = request.getParameter("company_id");
		String ack_order_no = request.getParameter("ack_order_no");
		String ne_id_batch = request.getParameter("ne_id_batch");
		String target_company_id = request.getParameter("target_company_id");
		String reason = request.getParameter("reason");
		String oper_type = request.getParameter("oper_type");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String u_company_id = session.getAttribute("u_companyId").toString();
		String ne_no_batch = request.getParameter("ne_no_batch");
		if(StringUtils.isNotBlank(ack_order_no) && StringUtils.isBlank(ne_id_batch)){//走确认单
			reason = (reason==null?"":(reason+","))+ack_order_no;
			try {
				Map<String,Object> eao = erpAckOrderService.getByOrderNo(ack_order_no);
				if(eao==null){
					this.returnFailur("确认单号不正确");
					return;
				}
				target_company_id = eao.get("shop_id")==null?(eao.get("company_id")==null?eao.get("belong_company_id").toString():eao.get("company_id").toString()):eao.get("shop_id").toString();
//				if("1".equals(oper_type) && "1".equals(eao.get("reverse_type"))){//退货
//					
//				}else if(!"1".equals(oper_type) && "3".equals(eao.get("reverse_type"))){//发货
//					
//				}
				
				String snNum = eao.get("sn_num").toString();
				Map<String,String> neMap = new HashMap<String,String>();
				neMap.put("ne_no", snNum);
				Map<String, Object> ne = deviceservice.findNeByNeNo(neMap);
				if(ne==null){
					this.returnFailur("无确认单信息,sn="+snNum);
					return;
				}
				ne_id_batch = ne.get("ne_id").toString();
				//原位置
				source_company_id = ne.get("company_id").toString();
				//退货位置
				Object u_orgNameobj = session.getAttribute("orgName");
				String orgName = u_orgNameobj != null ? u_orgNameobj.toString() : "KJ2000";
				Map<String,String> retOrg = getReturnPosition(u_company_id, orgName);
				target_company_id = retOrg.get("returnPositionId");
				
				
			} catch (Exception e) {
				logger.error("退货确认单异常",e);
				this.returnFailur("确认单处理异常");
				return;
			}
		}
		if(StringUtils.isBlank(ne_id_batch)){
			this.returnFailur("no ne");
			return;
		}
		if(StringUtils.isBlank(target_company_id)){
			this.returnFailur("no target company");
			return;
		}
		Object realnameobj = session.getAttribute("realname");
		String realname = realnameobj != null ? realnameobj.toString() : "";
		Map<String, String> map = new HashMap<String, String>();
		map.put("source_company_id", source_company_id);
	
		map.put("ne_id_batch", ne_id_batch);
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 String hierarchy  = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 map.put("hierarchy", hierarchy);
		}else{
			this.returnFailur("no user company");
			return;
		}
		Integer u_company_id_int = Integer.valueOf(u_company_id);
		map.put("is_hq", (u_company_id_int<10)+"");//总部用户
		map.put("target_company_id", target_company_id);
		map.put("oper_type", oper_type);
		map.put("update_by", user_id);
		map.put("realname", realname);
		map.put("remark", reason);
		map.put("ack_order_no", ack_order_no);
		map.put("update_date",  DateUtil.getCurrentTime());
		String msg = deviceservice.reverseNeToCmp(map);
		if (Common.SUCCESS.equals(msg)) {
			//没用了
			if(SysProperty.getInstance().getStatSyncFlag().equals("true")){
				String[] split = ne_id_batch.split(",");
				String company_name_t = companymap.get("company_name").toString();
				for (int i=0;i<split.length-1;i++){
					Map<String, Object> ne = deviceservice.findNeByNeId(split[i]);
					String ne_no= ne.get("ne_no").toString();
					deviceControlUtils.statSync(target_company_id,company_name_t,ne_no);
				}
			}
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	
	/**
	 * 获取查询设备列表的请求信息
	 * @author NIUZHEN
	 */
	private Map<String, String> getFindeNeInfoMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
//		String snNum = request.getParameter("snNum");
		HttpSession session = request.getSession();
		//用户信息
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String device_status = request.getParameter("device_status");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String device_type_id =request.getParameter("device_type_id");
		String select_hierarchy="";
		String startDate =  request.getParameter("startDate");
		String endDate =  request.getParameter("endDate");
		String mac_address=request.getParameter("mac_address");
		String ne_imei=request.getParameter("ne_imei");
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("ne_imei", ne_imei);
		map.put("user_id", user_id);
//		map.put("snNum", snNum);
		map.put("u_company_id", u_company_id);
//		map.put("company_id", company_id);
		map.put("hierarchy", hierarchy);
		map.put("device_status", device_status);
		map.put("start", start);
		map.put("limit", limit);
		map.put("mac_address", mac_address);
		String company_name = encodeString(request.getParameter("company_name"));
		String ne_no = request.getParameter("ne_no");
		String device_name = encodeString(request.getParameter("device_name"));
		String scene1_id = request.getParameter("scene1_id");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String online_status = request.getParameter("online_status");
		String netype_group=request.getParameter("netype_group");
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("online_status", StringUtils.isNotBlank(online_status) ? online_status : "");
		map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
		map.put("scene1_id", StringUtils.isNotBlank(scene1_id) ? scene1_id : "");
		map.put("netype_group", StringUtils.isNotBlank(netype_group) ? netype_group : "");
		map.put("device_status",device_status);
		map.put("device_type_id", StringUtils.isNotBlank(device_type_id) ? device_type_id : "");
		map.put("tariff_package_id", StringUtils.isNotBlank(tariff_package_id) ? tariff_package_id : "");
		String treeSearch = request.getParameter("treeSearch");
		map.put("treeSearch", treeSearch);
		if(StringUtils.isNotBlank(treeSearch) && "area".equals(treeSearch)){
			if (isQueryChildren.equalsIgnoreCase("1")) {//包含自身
				map.put("isHaveSelf", "1");
			}else{
				map.put("isHaveSelf", "0");
			}
			String lv1_company = request.getParameter("lv1_company");
			String proId = request.getParameter("province_id");
			String cityId = request.getParameter("city_id");
			String regId = request.getParameter("region_id");
			map.put("lv1_company", lv1_company);
			map.put("province_id", proId);
			map.put("city_id", cityId);
			map.put("region_id", regId);
		}else{//包含下级
			if (isQueryChildren.equalsIgnoreCase("1")) {
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("company_id", company_id);
			}
		}
		return map;
	}

	/**
	 * 查询设备列表
	 */
	public void findCarNeInfo() {
		Map<String, String> map = getFindeNeInfoMap();
		String treeSearch = map.get("treeSearch");
		Integer cnt = 0;
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();
		if(StringUtils.isNotBlank(treeSearch) && "area".equals(treeSearch)){
			cnt = deviceservice.findNeInfoByAreaCnt(map);
			nelist = deviceservice.findNeInfoByArea(map);
		}else{
			cnt = deviceservice.findCarNeInfoCnt(map);
			nelist = deviceservice.findCarNeInfo(map);
		}
		
		this.returnJsonData(nelist, cnt);
	}
	/**
	 * 查询设备列表
	 */
	public void findManagementNeInfo() {
		Map<String, String> map = getFindeNeInfoMap();
		Integer cnt = 0;
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();
		cnt = deviceservice.findCarNeInfoCnt(map);
		nelist = deviceservice.findManagementNeInfo(map);
		
		this.returnJsonData(nelist, cnt);
	}

	/**
	 * 查询设备列表
	 */
	public void findTenantryNeInfo() {
		Map<String, String> map = getFindeNeInfoMap();
		Integer cnt = deviceservice.findCarNeInfoCnt(map);
		List<Map<String, Object>> nelist = deviceservice.findTenantryNeInfo(map);
		
		this.returnJsonData(nelist, cnt);
	}
	
	/**
	 * 租赁设备列表 
	 * cl
	 */
	public void findRentVosNeInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		//用户信息
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String rent_status = request.getParameter("rent_status");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String rgdlatrent =request.getParameter("rgdlatrent");
		String rgdlonrent =request.getParameter("rgdlonrent");
		String distance_s =request.getParameter("distance_s");
		String ids = "" ;
		if(rgdlonrent != null && rgdlonrent !=""){
			List<Map<String, Object>> gpslist = deviceservice.findGpsNeInfo();
			for (int i = 0; i < gpslist.size(); i++) {
					String gps_lat = gpslist.get(i).get("gps_lat").toString();
					String gps_lon = gpslist.get(i).get("gps_lon").toString();
					if(gps_lat !="" && gps_lon !=""){
						double brgdlonrent = Double.parseDouble(rgdlonrent);
						double brgdlatrent = Double.parseDouble(rgdlatrent);
						double bgps_lat = Double.parseDouble(gps_lat);
						double bgps_lon = Double.parseDouble(gps_lon);
						double distance = getDistance(bgps_lat, bgps_lon,
								brgdlatrent, brgdlonrent);
						int sInteger = (int) (distance / 1000);
						if (distance_s == "") {
							distance_s = "50";
						}
						int distance_r = Integer.parseInt(distance_s);
						if (sInteger < distance_r) {
							String ne_id = gpslist.get(i).get("ne_id").toString();
							 ids += ne_id+",";
						}
					}
			}
		}
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		Map<String, String> map = new HashMap<String, String>();
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("limit", limit);
		String ne_no = request.getParameter("ne_no");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("rent_status",rent_status);
		
		Integer cnt = deviceservice.findRentVosNeInfoCnt(map);
		List<Map<String, Object>> 	nelist = deviceservice.findRentVosNeInfo(map);
		this.returnJsonData(nelist, cnt);
	}
	
	/**
	 * 租赁设备列表 
	 * cl
	 */
	public void findRentBusNeInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String rentendtime = request.getParameter("rentendtime");
		HttpSession session = request.getSession();
		//用户信息
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String rent_status = request.getParameter("rent_status");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String rgdlatrent =request.getParameter("rgdlatrent");
		String rgdlonrent =request.getParameter("rgdlonrent");
		String distance_s =request.getParameter("distance_s");
		String ne_no = request.getParameter("ne_no");
		Map<String, String> map = new HashMap<String, String>();
		Map<String, Object> addMap = new HashMap<String,Object>();
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("hierarchy", hierarchy);
		
		map.put("expiry_date", rentendtime);
		
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("rent_status",rent_status);
		Map<String, String> sdistanceMap = new HashMap<String,String>();
		Integer cnt = 0;
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> gpslist = deviceservice.findRentBusNeInfo(map);
		if(StringUtils.isNotBlank(rgdlonrent) && StringUtils.isNotBlank(rgdlatrent) ){
			for (int i = 0; i < gpslist.size(); i++) {
				Map<String, Object> neMap = gpslist.get(i);
				String gps_lat = neMap.get("gps_lat")==null ? "":neMap.get("gps_lat").toString();
				String gps_lon = neMap.get("gps_lon")==null?"":neMap.get("gps_lon").toString();
				if(StringUtils.isBlank(gps_lon)|| StringUtils.isBlank(gps_lat)){
					continue;
				}
				double brgdlonrent = Double.parseDouble(rgdlonrent);
				double brgdlatrent = Double.parseDouble(rgdlatrent);
				double bgps_lat = Double.parseDouble(gps_lat);
				double bgps_lon = Double.parseDouble(gps_lon);
				double distance = getDistance(bgps_lat, bgps_lon,
						brgdlatrent, brgdlonrent);
				int sInteger = (int) (distance / 1000);
				if (distance_s == "") {
					distance_s = "50";
				}
				int distance_r = Integer.parseInt(distance_s);
				if (sInteger < distance_r) {
					String sdistance = String.valueOf(sInteger);
					sdistanceMap.put(neMap.get("ne_id").toString(), sdistance);
				}
			}
			if(sdistanceMap.size()>0){
				Set<String> neIdSet = sdistanceMap.keySet();
				String neIds = StringUtils.join(neIdSet.toArray(), ",");
				map.put("neIds", neIds);
			}else{
				this.returnJsonData(nelist, cnt);
				return;
			}
		}
		map.put("start", start);
		map.put("limit", limit);
		cnt = deviceservice.findRentBusNeInfoCnt(map);
		nelist = deviceservice.findRentBusNeInfo(map);
		if(sdistanceMap.size()>0){
			for(Map<String,Object> ne:nelist){
				String neId = ne.get("ne_id").toString();
				ne.put("sdistance", sdistanceMap.get(neId));
			}
		}
		this.returnJsonData(nelist, cnt);
	}
	
	
	/**
	 * 查询租赁设备列表
	 */
	public void findRentNeInfo() {
		Map<String, String> map = getFindeNeInfoMap();
		List<Map<String, Object>> nelist =  deviceservice.findRentNeInfo(map);
			Integer cnt = deviceservice.findRentNeInfoCnt(map);
		this.returnJsonData(nelist, cnt);
	}
	/**
	 * 租赁设备供应商 导出
	 * 
	 */
	public void findRentNeInfDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		//用户信息
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String rent_status = request.getParameter("rent_status");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String ids = "" ;
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		Map<String, String> map = new HashMap<String, String>();
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("limit", limit);
		String ne_no = request.getParameter("ne_no");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("rent_status",rent_status);
		List<Map<String, Object>> thelogin = new ArrayList<Map<String, Object>>();
		thelogin = deviceservice.findRentVosNeInfo(map);
		for (int i = 0; i < thelogin.size(); i++) {
			if(thelogin.get(i).get("rent_status") != null){
				if (thelogin.get(i).get("rent_status").toString().equals("1")) {
					thelogin.get(i).put("rent_status", "待租赁");
				}if (thelogin.get(i).get("rent_status").toString().equals("2")) {
					thelogin.get(i).put("rent_status", "已租赁");
				}
			}
		}
		String[] columnNames = {"设备归属方","SN","别名","租赁状态","租期","开始时间",
				"结束时间"};
		
		String[] columnFields = {"company_name","ne_no","device_name","rent_status","rent_days","start_date",
				"end_date"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "租赁设备", "列表", "信息");
	}
	/**
	 * 租赁设备商务 导出
	 * 
	 */
	public void findRentBusNeInfDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String rentendtime = request.getParameter("rentendtime");
		HttpSession session = request.getSession();
		//用户信息
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String rent_status = request.getParameter("rent_status");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String rgdlatrent =request.getParameter("rgdlatrent");
		String rgdlonrent =request.getParameter("rgdlonrent");
		String distance_s =request.getParameter("distance_s");
		String ne_no = request.getParameter("ne_no");
		Map<String, String> map = new HashMap<String, String>();
		Map<String, Object> addMap = new HashMap<String,Object>();
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("hierarchy", hierarchy);
		
		map.put("expiry_date", rentendtime);
		
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("rent_status",rent_status);
		map.put("start", start);
		map.put("limit",  "65535");
		Map<String, String> sdistanceMap = new HashMap<String,String>();
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> gpslist = deviceservice.findRentBusNeInfo(map);
		if(StringUtils.isNotBlank(rgdlonrent) && StringUtils.isNotBlank(rgdlatrent) ){
			for (int i = 0; i < gpslist.size(); i++) {
				Map<String, Object> neMap = gpslist.get(i);
				String gps_lat = neMap.get("gps_lat")==null ? "":neMap.get("gps_lat").toString();
				String gps_lon = neMap.get("gps_lon")==null?"":neMap.get("gps_lon").toString();
				if(StringUtils.isBlank(gps_lon)|| StringUtils.isBlank(gps_lat)){
					continue;
				}
				double brgdlonrent = Double.parseDouble(rgdlonrent);
				double brgdlatrent = Double.parseDouble(rgdlatrent);
				double bgps_lat = Double.parseDouble(gps_lat);
				double bgps_lon = Double.parseDouble(gps_lon);
				double distance = getDistance(bgps_lat, bgps_lon,
						brgdlatrent, brgdlonrent);
				int sInteger = (int) (distance / 1000);
				if (distance_s == "") {
					distance_s = "50";
				}
				int distance_r = Integer.parseInt(distance_s);
				if (sInteger < distance_r) {
					String sdistance = String.valueOf(sInteger);
					neMap.put("sdistance", sdistance);
					nelist.add(neMap);
				}
			}
		}else{
			nelist = gpslist;
		}
		String[] columnNames = {"供应方","承租方","SN","别名","租赁状态","截止时间","附近设备距离(公里)","设备所在地"};
		
		String[] columnFields = {"belong_company_name","company_name","ne_no","device_name","rent_status","expiry_date","sdistance","address"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(nelist, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "租赁设备信息", "列表", "信息");
	}
	/**
	 * 租赁设备 导出
	 * 
	 */
	public void findRentNeInfoDC(){
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String, String> map = getFindeNeInfoMap();
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		thelogin =  deviceservice.findRentNeInfo(map);
		String[] columnNames = {"一级组织","客户编码","组织","sn码","别名","开始时间",
								"结束时间","租金","月租金","租期(天)","保证金","备注"};
		
		String[] columnFields = {"province_company_name","province_company_code","company_name","ne_no","device_name","start_time",
				"end_time","rent_price","rent_month_price","rent_days","deposit_price","remark"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
 
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "租赁设备", "列表", "信息");
	}
	/**
	 * 查询设备列表
	 */
	public void findNeByAreaInfo() {
		Map<String, String> map = getFindeNeInfoMap();
		Integer cnt = deviceservice.findNeInfoByAreaCnt(map);
		List<Map<String, Object>> nelist = deviceservice.findNeInfoByArea(map);
		this.returnJsonData(nelist, cnt);
	}

	public void addCarInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		String ne_id = request.getParameter("ne_id");
		String car_model = request.getParameter("car_model");
		String car_number = request.getParameter("car_number");
		String motor_type = request.getParameter("motor_type");
		String motor_number = request.getParameter("motor_number");
		String owner_company = request.getParameter("company_name");
		String owner_company_id = request.getParameter("company_id");
		String owner = request.getParameter("owner");
		String owner_tel = request.getParameter("owner_tel");
		String owner_address = request.getParameter("owner_address");
		String mount_time = request.getParameter("mount_time");
		String mount_user = request.getParameter("mount_user");
		String mount_address = request.getParameter("mount_address");
		String mount_location = request.getParameter("mount_location");
		String mount_remark = request.getParameter("mount_remark");
		Map<String, String> carmap = new HashMap<String, String>();
		carmap.put("ne_id", ne_id);
		carmap.put("car_model", car_model);
		carmap.put("car_number", car_number);
		carmap.put("motor_type", motor_type);
		carmap.put("motor_number", motor_number);
		carmap.put("owner_company", owner_company);
		carmap.put("owner", owner);
		carmap.put("owner_tel", owner_tel);
		carmap.put("owner_address", owner_address);
		carmap.put("mount_time", mount_time);
		carmap.put("mount_user", mount_user);
		carmap.put("mount_address", mount_address);
		carmap.put("mount_location", mount_location);
		carmap.put("remark", mount_remark);
		carmap.put("create_user", request.getSession().getAttribute("username")
				+ "");
		carmap.put("create_time", DateUtil.getCurrentTime());
		String msg = deviceservice.addCarInfo(carmap);
		this.returnSuccess(msg);
	}

	/**
	 * 
	 */
	public void updateCarInfo(MultipartFile file ) {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		String ne_id = request.getParameter("ne_id");
		String car_model = request.getParameter("car_model");
		String car_id = request.getParameter("car_id");
		String car_number = request.getParameter("car_number");
		String motor_type = request.getParameter("motor_type");
		String motor_number = request.getParameter("motor_number");
		String owner_company = request.getParameter("owner_company");
		String owner = request.getParameter("owner");
		String owner_tel = request.getParameter("owner_tel");
		String a_owner_address = request.getParameter("owner_address");
		String remark = request.getParameter("remark");
		Map<String, String> carmap = new HashMap<String, String>();
		carmap.put("ne_id", ne_no);
		carmap.put("ne_id", ne_id);
		carmap.put("car_model", car_model);
		carmap.put("car_id", car_id);
		carmap.put("car_number", car_number);
		carmap.put("motor_type", motor_type);
		carmap.put("motor_number", motor_number);
		carmap.put("owner_company", owner_company);
		carmap.put("owner", owner);
		carmap.put("owner_tel", owner_tel);
		carmap.put("owner_address", a_owner_address);
		carmap.put("mount_time", "");
		carmap.put("mount_user", "");
		carmap.put("mount_address", "");
		carmap.put("mount_location", "");
		carmap.put("remark", remark);
		carmap.put("create_user", request.getSession().getAttribute("username")
				+ "");
		carmap.put("create_time", DateUtil.getCurrentTime());
		String msg = "";
		if(StringUtils.isNotBlank(car_id)){
			msg = deviceservice.updateCarInfo(carmap);
		}else{
			msg = deviceservice.addCarInfo(carmap);
		}
		this.returnSuccess(msg);
	}

	public void findNeByCmpId() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString()
				: "-1";
		List<Map<String, Object>> netlist = deviceservice
				.findNeByCmpId(u_companyId);
		this.returnJsonDataNoCount(netlist);
	}

	/**
	 * 公司下的设备
	 */
	public void findNeByCompanyId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("user_id", userId);
		map.put("u_company_id", u_companyId );
		map.put("hierarchy", hierarchy);
		map.put("start",  start);
		map.put("limit",  limit);
		
		if ("search".equals(nextPageType)) {
			String ne_no = request.getParameter("ne_no");
			String ne_model = request.getParameter("ne_model");
			String simnumber = request.getParameter("simnumber");
			String device_status = request.getParameter("device_status");
			String comany_name = request.getParameter("comany_name");
			String is_used = request.getParameter("is_used");
			String starttime = request.getParameter("starttime");
			String endtime = request.getParameter("endtime");
			String car_id = request.getParameter("car_id");
			
			map.put("ne_no", ne_no);
			map.put("ne_simcard_no", simnumber);
			map.put("ne_model_id", ne_model);
			map.put("device_status", device_status);
			map.put("company_name", comany_name);
			map.put("is_used", is_used);

			map.put("starttime", starttime);
			map.put("endtime", endtime);
			map.put("car_id", car_id);
 
			Integer cnt = deviceservice.searchNeInfoCnt(map);
			List<Map<String, Object>> nelist = deviceservice.searchNeInfo(map);
			this.returnJsonData(nelist, cnt);
		} else {
			String company_id = request.getParameter("company_id");
			map.put("company_id",  company_id);

			Integer cnt = deviceservice.findNeByCompanyIdCnt(map);
			List<Map<String, Object>> netlist = deviceservice.findNeByCompanyId(map);
			this.returnJsonData(netlist, cnt);
		}
	}

	/**
	 * 设备添加
	 */
	public void addNeInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String ne_no = request.getParameter("ne_no");
		String ne_simcard_no = request.getParameter("ne_simcard_no");
		String ne_model_id = request.getParameter("ne_model_id");
		String max_locat_count = request.getParameter("max_locat_count");
		// String is_used = request.getParameter("is_used");
		String protocol_type = "1";
		String is_visible = request.getParameter("is_visible");
		String online_time = request.getParameter("online_time");
		String active_time = request.getParameter("active_time");
		String remark = request.getParameter("remark");
		String device_status = request.getParameter("device_status");
		Map<String, String> nemap = new HashMap<String, String>();
		nemap.put("company_id", company_id);
		nemap.put("ne_no", ne_no);
		nemap.put("ne_simcard_no", ne_simcard_no);
		nemap.put("ne_model_id", ne_model_id);
		nemap.put("max_locat_count", max_locat_count);
		nemap.put("is_used", "0");
		nemap.put("protocol_type", protocol_type);
		nemap.put("online_time", online_time);
		nemap.put("active_time", active_time);
		nemap.put("remark", remark);
		nemap.put("is_visible", is_visible);
		nemap.put("device_status", device_status);
		nemap.put("create_user", request.getSession().getAttribute("username") + "");
		nemap.put("create_time", DateUtil.getCurrentTime());
		String msg = deviceservice.addNeInfo(nemap);
		this.returnSuccess(msg);
	}
	
	/**
	 * 上传图片
	 */
	public void uploadImg() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		//保存图片，生成图片地址
		String scene_main_img_url="";
		if(scene_main_img!=null){
			try {
				scene_main_img_url = FileUtil.savePic(getScene_main_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			
		}
		this.returnSuccess(scene_main_img_url);
		return;
	}
	
	

	/**
	 * 设备修改
	 */
	public void updateNeInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_id = request.getParameter("ne_id");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//以下为修改内容
		String m_company_id = request.getParameter("m_company_id");
		String org_id = "";
		String all_device = "";
		 org_id = request.getParameter("org_id");
		 all_device = request.getParameter("all_device");
		String device_name = request.getParameter("device_name");
		String device_type = request.getParameter("device_type");
		String device_type_id = request.getParameter("device_type_id");
		String manager = request.getParameter("manager");
		String manager_phone = request.getParameter("manager_phone");
		String remark = request.getParameter("remark");
		String scene2_id = request.getParameter("scene2_id");
		String city_id = request.getParameter("city_id");
		String region_id = request.getParameter("region_id");
		String is_report_visible = request.getParameter("is_report_visible");
		String send_report_type = request.getParameter("send_report_type");
		String report_delaysecond = request.getParameter("report_delaysecond");
		String device_status = request.getParameter("device_status");
		String payment_type = request.getParameter("payment_type");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String is_vip = request.getParameter("is_vip");
		String is_blacklist = request.getParameter("is_blacklist");
		String is_age = request.getParameter("is_age");
		String delUrl1 = request.getParameter("delUrl1");
		String delUrl2 = request.getParameter("delUrl2");
		String delUrl3 = request.getParameter("delUrl3");
		String is_user_dimension = request.getParameter("is_user_dimension");
		String device_report = request.getParameter("device_report");
		String guide_type = request.getParameter("guide_type");
		String province_id = request.getParameter("province_id");
		String address = request.getParameter("address");
		String scene1_id = request.getParameter("scene1_id");
		String gps_lon = request.getParameter("gps_lon");
		String gps_lat = request.getParameter("gps_lat");
		String add_rent_count_str = request.getParameter("add_rent_count");
		String tariff_rent = request.getParameter("tariff_rent");
		String report_source =  request.getParameter("report_source");
		String daily_each_check_count =  request.getParameter("daily_each_check_count");
		String mac_address = request.getParameter("mac_address");
		String device_iccid = request.getParameter("device_iccid");
		String ne_imei = request.getParameter("ne_imei");
		String expiry_date = request.getParameter("expiry_date");
		String rent_start_date = request.getParameter("rent_start_date");
		String handle_mode = request.getParameter("handle_mode");
		String user_register_ver = request.getParameter("user_register_ver");
		Map<String, String> nemap = new HashMap<String, String>();
		
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		
		//保存图片，生成图片地址
		String scene_main_img_url="";
		String scene_front_img_url="";
		String scene_side_img_url = "";
		if(scene_main_img!=null){
			try {
				scene_main_img_url = FileUtil.savePic(getScene_main_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			boolean isCheck1 = checkMapInfo(neInfoInDb, nemap, "scene_main_img_url", scene_main_img_url);
			if(isCheck1){
				deleteOldPic(neInfoInDb,"scene_main_img_url");
			}
		}
		if(scene_front_img!=null){
			try {
				scene_front_img_url = FileUtil.savePic(getScene_front_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			boolean isCheck2 = checkMapInfo(neInfoInDb, nemap, "scene_front_img_url", scene_front_img_url);
			if(isCheck2){
				deleteOldPic(neInfoInDb,"scene_front_img_url");
			}
		}
		if(scene_side_img!=null){
			try {
				scene_side_img_url = FileUtil.savePic(getScene_side_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			boolean isCheck3 = checkMapInfo(neInfoInDb, nemap, "scene_side_img_url", scene_side_img_url);
			if(isCheck3){
				deleteOldPic(neInfoInDb,"scene_side_img_url");
			}
		}
		
		checkMapInfo(neInfoInDb, nemap, "device_name", device_name);
		checkMapInfo(neInfoInDb, nemap, "device_type", device_type);
		
		checkMapInfo(neInfoInDb, nemap, "manager", manager);
		checkMapInfo(neInfoInDb, nemap, "manager_phone", manager_phone);
		checkMapInfo(neInfoInDb, nemap, "remark", remark);
		checkMapInfo(neInfoInDb, nemap, "is_report_visible", is_report_visible);
		checkMapInfo(neInfoInDb, nemap, "send_report_type", send_report_type);
		checkMapInfo(neInfoInDb, nemap, "report_delaysecond", report_delaysecond);
		checkMapInfo(neInfoInDb, nemap, "scene1_id", scene1_id);
		checkMapInfo(neInfoInDb, nemap, "scene2_id", scene2_id);
		checkMapInfo(neInfoInDb, nemap, "province_id", province_id);
		checkMapInfo(neInfoInDb, nemap, "city_id", city_id);
		checkMapInfo(neInfoInDb, nemap, "region_id", region_id);
		checkMapInfo(neInfoInDb, nemap, "user_register_ver", user_register_ver);
		Map<String,Object> spo= new HashMap<String,Object>();
		
		//运营非运营
		boolean isChangeDti = checkMapInfo(neInfoInDb, nemap, "device_type_id", device_type_id);
		if(device_type_id!=null){//==null ignore
			
			if("1".equals(device_type_id)){//非运营
				
				
			}else if("2".equals(device_type_id)){//运营
				
			}
		}
		if(StringUtils.isNotBlank(add_rent_count_str)){
			spo.put("recharge_count", add_rent_count_str);//本次充值
		}
		boolean expiry_date_change = checkMapInfo(neInfoInDb, nemap, "expiry_date", expiry_date);
		if(expiry_date_change){
			if(StringUtils.isNotBlank(expiry_date)){//有值
				Date ed = DateUtil.parseDate(expiry_date);
				long minuteBet = DateUtil.getMinuteBetween( new Date(),ed);
				if(minuteBet>0){//
					nemap.put("rent_status", "2");
				}else{
					nemap.put("rent_status", "1");
				}
				
				if(neInfoInDb.get("expiry_date")==null){
					spo.put("recharge_day", DateUtil.getDayBetween( new Date(),ed)+"");
				}else{
					Date bed = DateUtil.parseDate(neInfoInDb.get("expiry_date").toString());
					spo.put("recharge_day", DateUtil.getDayBetween( bed,ed)+"");
				}
			}
		}
		if(StringUtils.isNotBlank(tariff_rent)){//租赁套餐
			nemap.put("tariff_rent", tariff_rent);
		}
		boolean rent_start_date_change = checkMapInfo(neInfoInDb, nemap, "rent_start_date", rent_start_date);
		if(rent_start_date_change){
			if(StringUtils.isNotBlank(rent_start_date)){
				Date rsd = DateUtil.parseDate(rent_start_date);
				long minuteBet = DateUtil.getMinuteBetween( new Date(),rsd);
				if(minuteBet>0){//
					nemap.put("rent_status", "1");
				}
				Object recharge_day_1=spo.get("recharge_day");
				long recharge_day_1_l = 0l;
				
				Date bt = new Date();
				long re_day_2_l=DateUtil.getDayBetween( new Date(),rsd);
				if(neInfoInDb.get("rent_start_date")!=null){
					bt  = DateUtil.parseDate(neInfoInDb.get("rent_start_date").toString());
				}
				 re_day_2_l=DateUtil.getDayBetween( bt,rsd);
				 
				if(recharge_day_1!=null){
						recharge_day_1_l = Long.valueOf(recharge_day_1.toString());
				}
				spo.put("recharge_day",(recharge_day_1_l -re_day_2_l)+"");
			}
		}
		
		checkMapInfo(neInfoInDb, nemap, "device_status", device_status);
		checkMapInfo(neInfoInDb, nemap, "payment_type", payment_type);
		checkMapInfo(neInfoInDb, nemap, "report_source", report_source);
		checkMapInfo(neInfoInDb, nemap, "daily_each_check_count", daily_each_check_count);
		checkMapInfo(neInfoInDb, nemap, "handle_mode", handle_mode);
		
		
		
		if(StringUtils.isNotBlank(add_rent_count_str)){//租赁充值
			int add_rent_count = Integer.valueOf(add_rent_count_str);
			Object recharge_insepect_count_obj=neInfoInDb.get("recharge_insepect_count");
			if(recharge_insepect_count_obj!=null){
				int recharge_insepect_count = (int)recharge_insepect_count_obj;
				add_rent_count+=recharge_insepect_count;
			}
			nemap.put("recharge_insepect_count", String.valueOf(add_rent_count));
		}
//		tariff_package_id =  StringUtils.isBlank(tariff_package_id)?tariff_rent:tariff_package_id;
		
		boolean packageStatus = checkMapInfo(neInfoInDb, nemap, "tariff_package_id", tariff_package_id);
		Object oldCum = neInfoInDb.get("tariff_package_id");
		boolean initRent = false;
		if(StringUtils.isBlank(tariff_rent) && "2".equals(device_type_id) && oldCum!=null){//非租赁套餐运营状态,清空计数和租期
			TariffPackage newTar = tariffPackageUtil.getTariffPackageById(oldCum.toString());
			if(newTar!=null && newTar.getTariff_package_type()!=null && "2".equals(newTar.getTariff_package_type().toString())){//1:按金额计费   2：按次数计费 
				initRent = true;
				nemap.put("recharge_insepect_count", "");
				nemap.put("inspected_count", "");
				nemap.put("rent_start_date", "");
				nemap.put("expiry_date", "");
				nemap.put("rent_status", "0");
			}
			
		}
		
		//大区经理不能修改零元套餐
		if(packageStatus){
			//获取用户角色
			PlatRoleUser pru = platRoleUserService.findePlatRoleUserByUserId(userId);
			if(pru==null){
				this.returnSuccess("用户无此权限，修改失败");
				return;
			}
			
			long roleId=pru.getRoleId();
			boolean isDQ = (roleId==12||roleId==46);//大区经理不能修改零元套餐
			if(isDQ){
				TariffPackage newTar = tariffPackageUtil.getTariffPackageById(tariff_package_id);
				if(newTar==null || newTar.getPrice()==null){
					this.returnSuccess("套餐不存在，修改失败");
					return;
				}
				Double newPrice = Double.valueOf(newTar.getPrice());
				if(newPrice<=0){
					this.returnSuccess("无权限修改0元套餐，修改失败");
					return;
				}
			}
			
		}
		
		if(SysProperty.getInstance().getProfitSwitch().equals("true")){
			if(packageStatus){
				Map<String,String> checkmap= new HashMap<>();
				checkmap.put("ne_id",ne_id);
				checkmap.put("tariff_package_id",tariff_package_id);
				Boolean aBoolean = profitServiceImpl.checkNewtariffPackage(checkmap);
				if(!aBoolean){
					this.returnSuccess("新的套餐不符合分润需求，修改失败");
					return;
				}
			}
		}
		checkMapInfo(neInfoInDb, nemap, "is_vip", is_vip);
		checkMapInfo(neInfoInDb, nemap, "is_blacklist", is_blacklist);
		checkMapInfo(neInfoInDb, nemap, "is_age", is_age);
		checkMapInfo(neInfoInDb, nemap, "is_user_dimension", is_user_dimension);
		checkMapInfo(neInfoInDb, nemap, "guide_type", guide_type);
		boolean addressChange = checkMapInfo(neInfoInDb, nemap, "address", address);
		checkMapInfo(neInfoInDb, nemap, "device_report", device_report);
		checkMapInfo(neInfoInDb, nemap, "gps_lon", gps_lon); 
		checkMapInfo(neInfoInDb, nemap, "gps_lat", gps_lat);
		if(StringUtils.isNotBlank(delUrl1)){
			nemap.put("delUrl1", delUrl1);
		}
		if(StringUtils.isNotBlank(delUrl2)){
			nemap.put("delUrl2", delUrl2);
		}
		if(StringUtils.isNotBlank(delUrl3)){
			nemap.put("delUrl3", delUrl3);
		}
		if(nemap.size()<1){
			this.returnFailur(Common.NO_DATA_CHANGE);
			return;
		}
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("USER_NAME", realname);
		
		nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
		String ne_no = neInfoInDb.get("ne_no").toString();
		String msg ="";
		if (all_device != null) {
			if(org_id.equals("1") || org_id.equals("0")){
				msg = "不可选择该组织!";
			}else{
				msg = updateAllNeInfoByMap(userId,  nemap,ne_no,all_device,org_id, neInfoInDb, spo,initRent );
			}
		}else {
			 msg = updateNeInfoByMap(userId, ne_id, nemap,ne_no);
			 saveSalePayOrder(nemap, neInfoInDb, spo,initRent );
		}
		if(addressChange){
			Map<String,String> searchMap = new HashMap<>();
			searchMap.put("neId", ne_id);
			cloudMapAction.updateCloudMapData(searchMap);
		}
		this.returnSuccess(msg);
	}

	private File import_file;
	private String import_fileFileName;

	public File getImport_file() {
		File file = new File(import_fileFileName);
		try {
			FileUtils.copyFile(import_file, file);
		} catch (IOException e) {
			logger.error(e);
		}
		if(file.exists()){
			return file;
		}
		return import_file;
	}

	public void setImport_file(File import_file) {
		this.import_file = import_file;
	}
	public String getImport_fileFileName() {
		return import_fileFileName;
	}

	public void setImport_fileFileName(String import_fileFileName) {
		this.import_fileFileName = import_fileFileName;
	}
	/**
	 * 批量上传设备激活信息
	 */
	public void uploadActiveNeInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = (String) session.getAttribute("hierarchy");
		Map<String,String> userMap = new HashMap<String,String>();
		userMap.put("userId", userId);
		userMap.put("type", "101");
//		userMap.put("hierarchy", hierarchy);
		if(import_file!=null){
			try {
//				JSONObject js = HttpUtils.httpClientUploadFile("http://localhost:9199/ne/ne/importNeActiveInfo", getImport_file(),userMap);
//				if(js!=null){
//					boolean isSuc = js.getBoolean("success");
//					if(isSuc){//成功
						returnSuccess("成功");
//					}else{
//						returnFailur(js.getString("code="+js.getIntValue("code")+",msg="+js.getString("message")));
//					}
//				}
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
		}else{
			returnFailur("文件不可为空");
		}
		return;
	}
	
	
	
	
	/**
	 * 设备套餐和报告
	 */
	public void updateNePackageAndReportInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_ids = request.getParameter("ne_ids");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		String org_id = request.getParameter("org_id");//适用范围
		String all_device = request.getParameter("all_device");
		String device_type_id = request.getParameter("device_type_id");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String device_report = request.getParameter("device_report");
		String report_source = request.getParameter("report_source");
		String payment_type = request.getParameter("payment_type");
		String roleCode = (String) session.getAttribute("roleCode");
		String user_register_ver = (String) session.getAttribute("user_register_ver");
		
		String msg ="";
		List<Map<String, Object>> neList = null;
		if (all_device != null && StringUtils.isNotBlank(org_id)) {//应用到代理商
			int orgId = Integer.valueOf(org_id);
			Map<String,Object> company = orgmgrDao.loadOrginfo(org_id);
			if(company==null || orgId<10){
				msg = "不可选择该组织!";
				this.returnFailur(msg);
				return;
			}else{
				Map<String, String> companyMap = new HashMap<String, String>();
				companyMap.put("hierarchy", company.get("hierarchy").toString());
				neList = deviceservice.findCarNeInfo(companyMap);
			}
		}else{//应用到设备
			List<String> neIdList = ConvertUtil.convertStringToList(ne_ids);
			if(neIdList==null|| neIdList.size()==0){
				msg = "请先指定设备!";
				this.returnFailur(msg);
				return;
			}else if(neIdList.size()>0){
				neList = deviceservice.findNeByNeIds(neIdList);
			}
		}
		
		
		StringBuffer returnSb = new StringBuffer();	
		for(int i=0;i<neList.size();i++){
			Map<String,Object> neInfoInDb = neList.get(i);
			String ne_no = neInfoInDb.get("ne_no").toString();
			String ne_id = neInfoInDb.get("ne_id").toString();
			Map<String, String> nemap = new HashMap<String, String>();
			
			if(checkMapInfo(neInfoInDb, nemap, "device_type_id", device_type_id)){
				if(device_type_id.equals("1")){//由运营改为非运营时判断分润
					if(SysProperty.getInstance().getProfitSwitch().equals("true")){
						Map<String,String> checkmap= new HashMap<>();
						checkmap.put("ne_id",ne_id);
						checkmap.put("tariff_package_id",null);
						Boolean aBoolean = profitServiceImpl.checkNewtariffPackage(checkmap);
						if(!aBoolean){
							logger.info(ne_no+"不符合分润需求，放弃修改");
							returnSb.append(ne_no+"不符合分润需求，放弃修改;</br>");
							continue;
						}
					}
					checkMapInfo(neInfoInDb, nemap, "tariff_package_id", "");
				}
				
			}
			if(!device_type_id.equals("1") && StringUtils.isNotBlank(tariff_package_id)){
				
				boolean ischange = checkMapInfo(neInfoInDb, nemap, "tariff_package_id", tariff_package_id);
				if(ischange){
					if(SysProperty.getInstance().getProfitSwitch().equals("true")){
						Map<String,String> checkmap= new HashMap<>();
						checkmap.put("ne_id",ne_id);
						checkmap.put("tariff_package_id",tariff_package_id);
						Boolean aBoolean = profitServiceImpl.checkNewtariffPackage(checkmap);
						if(!aBoolean){
							logger.info(ne_no+"新的套餐不符合分润需求，不支持修改");
							returnSb.append(ne_no+"不符合分润需求，放弃修改;</br>");
							continue;
						}
					}
					TariffPackage newTar = tariffPackageUtil.getTariffPackageById(tariff_package_id);
					if(newTar==null || newTar.getPrice()==null){
						this.returnFailur("套餐不存在，修改失败");
						return;
					}
					
					if(roleCode.equals("daqu") || roleCode.equals("zhiying")){
						Double newPrice = Double.valueOf(newTar.getPrice());
						if(newPrice<19.9){
							this.returnFailur("套餐不能低于19.9，修改失败");
							return;	
						}
					}
				}
					
			}
			
			if(StringUtils.isNotBlank(payment_type)){
				checkMapInfo(neInfoInDb, nemap, "payment_type", payment_type);
			}
			if(StringUtils.isNotBlank(report_source)){
				checkMapInfo(neInfoInDb, nemap, "report_source", report_source);
			}
			if(StringUtils.isNotBlank(device_report)){
				checkMapInfo(neInfoInDb, nemap, "device_report", device_report);
			}
			if(StringUtils.isNotBlank(user_register_ver)){
				checkMapInfo(neInfoInDb, nemap, "user_register_ver", user_register_ver);
			}
			if(nemap.size()<1){
				continue;
			}
			nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
			nemap.put("USER_NAME", realname);
			nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
			updateNeInfoByMap(userId, ne_id, nemap, ne_no);
		}
		if(neList.size()>1 && returnSb.length()>0){
			this.returnSuccess(returnSb.toString());
		}else{
			this.returnSuccess(Common.SUCCESS);
		}
		
	}
	

	/**
	 * 设备批量操作
	 */
	public void updateNeBatchInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_ids = request.getParameter("ne_ids");
		String device_type_id = request.getParameter("device_type_id");
		String device_report = request.getParameter("device_report");
		String report_source = request.getParameter("report_source");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String tariff_rent = request.getParameter("tariff_rent");
		String handle_mode = request.getParameter("handle_mode");
		String add_rent_count = request.getParameter("add_rent_count");
		String expiry_date = request.getParameter("expiry_date");
		String rent_start_date = request.getParameter("rent_start_date");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		String org_id = request.getParameter("org_id");//适用范围
		String all_device = "1";
		String roleCode = (String) session.getAttribute("roleCode");
		
		String msg ="";
		List<Map<String, Object>> neList = null;
		if (all_device != null && StringUtils.isNotBlank(org_id)) {//应用到代理商
			int orgId = Integer.valueOf(org_id);
			Map<String,Object> company = orgmgrDao.loadOrginfo(org_id);
			if(company==null || orgId<=10){
				msg = "不可选择该组织!";
				this.returnFailur(msg);
				return;
			}else{
				Map<String, String> companyMap = new HashMap<String, String>();
				companyMap.put("hierarchy", company.get("hierarchy").toString());
				neList = deviceservice.findCarNeInfo(companyMap);
			}
		}else{//应用到设备
			if(StringUtils.isBlank(ne_ids)){
				msg = "请先指定设备!";
				this.returnFailur(msg);
				return;
			}
			List<String> neIdList = ConvertUtil.convertStringToList(ne_ids);
			if(neIdList==null|| neIdList.size()==0){
				msg = "请先指定设备!";
				this.returnFailur(msg);
				return;
			}else if(neIdList.size()>0){
				neList = deviceservice.findNeByNeIds(neIdList);
			}
		}
		
		
			
		for(int i=0;i<neList.size();i++){
			Map<String,Object> neInfoInDb = neList.get(i);
			String ne_no = neInfoInDb.get("ne_no").toString();
			String ne_id = neInfoInDb.get("ne_id").toString();
			Map<String, String> nemap = new HashMap<String, String>();
			
			if(StringUtils.isNotBlank(report_source)){
				checkMapInfo(neInfoInDb, nemap, "report_source", report_source);
			}
			if(StringUtils.isNotBlank(device_report)){
				boolean isChange = checkMapInfo(neInfoInDb, nemap, "device_report", device_report);
				
			}
			if(StringUtils.isNotBlank(device_type_id)){
				checkMapInfo(neInfoInDb, nemap, "device_type_id", device_type_id);
			}
			if("2".equals(device_type_id)){
				if(StringUtils.isNotBlank(tariff_package_id)){
					if(SysProperty.getInstance().getProfitSwitch().equals("true")){
						Map<String,String> checkmap= new HashMap<>();
						checkmap.put("ne_id",ne_id);
						checkmap.put("tariff_package_id",tariff_package_id);
						Boolean aBoolean = profitServiceImpl.checkNewtariffPackage(checkmap);
						if(!aBoolean){
							logger.info(ne_no+"新的套餐不符合分润需求，不支持修改");
							continue;
						}
					}
					boolean ischange = checkMapInfo(neInfoInDb, nemap, "tariff_package_id", tariff_package_id);
					if(ischange){
						TariffPackage newTar = tariffPackageUtil.getTariffPackageById(tariff_package_id);
						if(newTar==null || newTar.getPrice()==null){
							this.returnFailur("套餐不存在，修改失败");
							return;
						}
						if(roleCode.equals("daqu") || roleCode.equals("zhiying")){
							Double newPrice = Double.valueOf(newTar.getPrice());
							if(newPrice<19.9){
								this.returnFailur("套餐不能低于19.9，修改失败");
								return;	
							}
						}
					}
					
					
					checkMapInfo(neInfoInDb, nemap, "tariff_package_id", tariff_package_id);
				}else{
					msg = "请指定设备套餐!";
					this.returnFailur(msg);
					return;
				}
			}else if ("1".equals(device_type_id)){
				checkMapInfo(neInfoInDb, nemap, "tariff_package_id", "");
			}
			
			
			if(StringUtils.isNotBlank(handle_mode)){
				checkMapInfo(neInfoInDb, nemap, "handle_mode", handle_mode);
			}
			Map<String,Object> spo= new HashMap<String,Object>();
			if(StringUtils.isNotBlank(add_rent_count)){
				checkMapInfo(neInfoInDb, nemap, "recharge_count", add_rent_count);
				spo.put("recharge_count", add_rent_count);
			}
			if(StringUtils.isNotBlank(expiry_date)){
				boolean expiry_date_change = checkMapInfo(neInfoInDb, nemap, "expiry_date", expiry_date);
				if(expiry_date_change){
					if(StringUtils.isNotBlank(expiry_date)){//有值
						Date ed = DateUtil.parseDate(expiry_date);
						long minuteBet = DateUtil.getMinuteBetween( new Date(),ed);
						if(minuteBet>0){//
							nemap.put("rent_status", "2");
						}else{
							nemap.put("rent_status", "1");
						}
						
						if(neInfoInDb.get("expiry_date")==null){
							spo.put("recharge_day", DateUtil.getDayBetween( new Date(),ed)+"");
						}else{
							Date bed = DateUtil.parseDate(neInfoInDb.get("expiry_date").toString());
							spo.put("recharge_day", DateUtil.getDayBetween( bed,ed)+"");
						}
					}
				}
			}
			if(StringUtils.isNotBlank(rent_start_date)){
				boolean rent_start_date_change = checkMapInfo(neInfoInDb, nemap, "rent_start_date", rent_start_date);
				if(rent_start_date_change){
					if(StringUtils.isNotBlank(rent_start_date)){
						Date rsd = DateUtil.parseDate(rent_start_date);
						long minuteBet = DateUtil.getMinuteBetween( new Date(),rsd);
						if(minuteBet>0){//
							nemap.put("rent_status", "1");
						}
						Object recharge_day_1=spo.get("recharge_day");
						long recharge_day_1_l = 0l;
						
						Date bt = new Date();
						long re_day_2_l=DateUtil.getDayBetween( new Date(),rsd);
						if(neInfoInDb.get("rent_start_date")!=null){
							bt  = DateUtil.parseDate(neInfoInDb.get("rent_start_date").toString());
						}
						 re_day_2_l=DateUtil.getDayBetween( bt,rsd);
						 
						if(recharge_day_1!=null){
								recharge_day_1_l = Long.valueOf(recharge_day_1.toString());
						}
						spo.put("recharge_day",(recharge_day_1_l -re_day_2_l)+"");
					}
				}
			}
			
			
			if(StringUtils.isNotBlank(add_rent_count)){//租赁充值
				int rent_count = Integer.valueOf(add_rent_count);
				Object recharge_insepect_count_obj=neInfoInDb.get("recharge_insepect_count");
				if(recharge_insepect_count_obj!=null){
					int recharge_insepect_count = (int)recharge_insepect_count_obj;
					rent_count+=recharge_insepect_count;
				}
				nemap.put("recharge_insepect_count", String.valueOf(add_rent_count));
			}
			Object oldCum = neInfoInDb.get("tariff_package_id");
			boolean initRent = false;
			if(StringUtils.isBlank(tariff_rent) && "2".equals(device_type_id) && oldCum!=null){//非租赁套餐运营状态,清空计数和租期
				TariffPackage newTar = tariffPackageUtil.getTariffPackageById(oldCum.toString());
				if(newTar!=null && newTar.getTariff_package_type()!=null && "2".equals(newTar.getTariff_package_type().toString())){//1:按金额计费   2：按次数计费 
					initRent = true;
					nemap.put("recharge_insepect_count", "");
					nemap.put("inspected_count", "");
					nemap.put("rent_start_date", "");
					nemap.put("expiry_date", "");
					nemap.put("rent_status", "0");
				}
				
			}
			if(StringUtils.isNotBlank(device_report)){
				checkMapInfo(neInfoInDb, nemap, "device_report", device_report);
			}
			if(nemap.size()<1){
				continue;
			}
			nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
			nemap.put("USER_NAME", realname);
			nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
			updateNeInfoByMap(userId, ne_id, nemap, ne_no);
			saveSalePayOrder(nemap, neInfoInDb, spo,initRent );
		}
		this.returnSuccess(Common.SUCCESS);
	}
	
	
	
	public void updateNeRentInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		String neIds = request.getParameter("neIds");
		String expiry_date = request.getParameter("expiry_date");
		String rent_status = request.getParameter("rent_status");
		List<String> neIdList = ConvertUtil.convertStringToList(neIds);
		if(neIdList==null || neIdList.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String msg ="";
		for(int i=0;i<neIdList.size();i++){
			Map<String, String> nemap = new HashMap<String, String>();
			String ne_id = neIdList.get(i);
			//查询设备信息
			Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
			if(neInfoInDb==null || neInfoInDb.size()<1){
				this.returnFailur(Common.EXCEPTION_DATA);
				return;
			}
			checkMapInfo(neInfoInDb, nemap, "rent_status", rent_status);
			nemap.put("expiry_date", expiry_date);
			nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
			String ne_no = neInfoInDb.get("ne_no").toString();
			nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
			nemap.put("USER_NAME", realname);
			msg = updateNeInfoByMap(userId, ne_id, nemap,ne_no);
		}
		this.returnSuccess(msg);
	}
	

	
	
	/**
	 * 设备维护
	 */
	public void managementNeInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String roleCode = (String) session.getAttribute("roleCode");
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_id = request.getParameter("ne_id");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//以下为修改内容
		String device_type = request.getParameter("device_type");
		String device_type_id = request.getParameter("device_type_id");
		String device_status = request.getParameter("device_status");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String device_report = request.getParameter("device_report");
		String mac_address = request.getParameter("mac_address");
		String device_iccid = request.getParameter("device_iccid");
		String ne_imei = request.getParameter("ne_imei");
		Map<String, String> nemap = new HashMap<String, String>();
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		checkMapInfo(neInfoInDb, nemap, "mac_address", mac_address);
		checkMapInfo(neInfoInDb, nemap, "device_iccid", device_iccid);
		checkMapInfo(neInfoInDb, nemap, "ne_imei", ne_imei);
		checkMapInfo(neInfoInDb, nemap, "device_type", device_type);
		checkMapInfo(neInfoInDb, nemap, "device_type_id", device_type_id);
		checkMapInfo(neInfoInDb, nemap, "device_status", device_status);
		checkMapInfo(neInfoInDb, nemap, "device_report", device_report);
		boolean packageStatus = StringUtils.isNotBlank(tariff_package_id);
//		boolean canEdit = false;
		if(packageStatus){
			TariffPackage newTar = tariffPackageUtil.getTariffPackageById(tariff_package_id);
			if(newTar==null || newTar.getPrice()==null){
				this.returnSuccess("套餐不存在，修改失败");
				return;
			}
			packageStatus = checkMapInfo(neInfoInDb, nemap, "tariff_package_id", tariff_package_id);
//			if(!"admin".equals(roleCode)){//不能维护组织的设备
//				String ne_hierarchy = neInfoInDb.get("hierarchy").toString();
//				if(ne_hierarchy.contains(",0,4,")){//生产下的可以
//					canEdit = true;
//				}else if(ne_hierarchy.contains(",0,1,208598")){//测试
//					canEdit = true;
//				}else if(ne_hierarchy.contains(",0,1,216549")){//saas测试
//					canEdit = true;
//				}
//			}else{
//				canEdit = true;
//			}
			
		}else if(neInfoInDb.get("tariff_package_id")!=null && StringUtils.isNotBlank(neInfoInDb.get("tariff_package_id").toString())){
			nemap.put("tariff_package_id", "");
		}
//		packageStatus = false;
//		if(!neInfoInDb.containsKey("device_type_id")){//参数值为空
//			if(StringUtils.isNotBlank(device_type_id)){
//				packageStatus = true;
//			}
//		}
//		canEdit = false;
//		if(packageStatus){
////			if(!"admin".equals(roleCode)){//不能维护组织的设备
////				String ne_hierarchy = neInfoInDb.get("hierarchy").toString();
////				if(ne_hierarchy.contains(",0,4")){//生产下的可以
////					canEdit = true;
////				}else if(ne_hierarchy.contains(",0,1,208598")){//测试
////					canEdit = true;
////				}else if(ne_hierarchy.contains(",0,1,216549")){//saas测试
////					canEdit = true;
////				}
////			}else{
////				canEdit = true;
////			}
////			if(canEdit){
//				nemap.put("device_type_id", device_type_id);
////			}
//		}
		if(nemap.size()<1){
			this.returnFailur(Common.NO_DATA_CHANGE);
			return;
		}
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("USER_NAME", realname);
		nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
		String ne_no = neInfoInDb.get("ne_no").toString();
		String  msg = updateNeInfoByMap(userId, ne_id, nemap,ne_no);
		this.returnSuccess(msg);
	}
	

	private void deleteOldPic(Map<String, Object> neInfoInDb,String id) {
		String imgUrlInDb = "";
		try {
			imgUrlInDb = neInfoInDb.get(id)==null?"":neInfoInDb.get(id).toString();
			if(StringUtils.isNotBlank(imgUrlInDb)){//删除原图片,删除有没有成功不影响逻辑判断
				FileUtil.deleteOssFile(imgUrlInDb);
			}
		} catch (Exception e) {
			logger.error("delete oss pic["+imgUrlInDb+"] error:"+e.getMessage());
		}
	}
	private String updateAllNeInfoByMap(String userId, 
			Map<String, String> nemap,String ne_no,String all_device,String org_id, Map<String, Object> neInfoInDb, Map<String, Object> spo,boolean initRent ) {
			String msg = "";
				Map<String, String> map = new HashMap<String, String>();
				map.put("company_id", org_id);
				List<Map<String, Object>> neIdList = deviceservice.findComNeInfo(map);
				String date =  DateUtil.getCurrentTime();
				if (neIdList.size() > 0) {
					Integer theloginSize = neIdList.size();
					for (int i = 0; i < theloginSize; i++) {
						String neId = neIdList.get(i).get("ne_id")==null?"":neIdList.get(i).get("ne_id").toString();
						String neNo = neIdList.get(i).get("ne_no")==null?"":neIdList.get(i).get("ne_no").toString();
						nemap.put("update_by", userId);
						nemap.put("update_date",date);
						nemap.put("ne_id", neId);//唯一标识
						nemap.put("ne_no", neNo);//唯一标识
						 msg = deviceservice.updateNeInfo(nemap);
						 nemap.put("FUN_NAME", "修改");
							nemap.put("ne_no", neNo);
							if(msg.equals("success")){
								nemap.put("IS_SUCCESS", "1");
							}else {
								nemap.put("IS_SUCCESS", "2");
								return msg;
							}
							deviceservice.addDeviceOpreLog(nemap);
							 saveSalePayOrder(nemap, neInfoInDb, spo,initRent);
					}
				}
				return msg;
	}
	private String updateNeInfoByMap(String userId, String ne_id,
			Map<String, String> nemap,String ne_no) {
		String msg = "";
		nemap.put("update_by", userId);
		nemap.put("update_date", DateUtil.getCurrentTime());
		nemap.put("ne_id", ne_id);//唯一标识
		 msg = deviceservice.updateNeInfo(nemap);
		nemap.put("FUN_NAME", "修改");
		nemap.put("ne_no", ne_no);
		if(msg.equals("success")){
			nemap.put("IS_SUCCESS", "1");
		}else {
			nemap.put("IS_SUCCESS", "2");
		}
		deviceservice.addDeviceOpreLog(nemap);
		return msg;
	}
	
	private String saveSalePayOrder(Map<String, String> neMap,Map<String, Object> neInDb,Map<String, Object> spo,boolean isInit){
		
		if(spo.size()==0 && neMap.get("expiry_date")==null && neMap.get("rent_start_date")==null &&neMap.get("recharge_insepect_count")==null &&neMap.get("inspected_count")==null){
			return "";
		}
		
		String msg = "";
		spo.put("company_id", neInDb.get("company_id").toString());
		spo.put("sn_num", neInDb.get("ne_no").toString());
		spo.put("hierarchy", neInDb.get("hierarchy").toString());
		spo.put("o_expiry_date", neInDb.get("expiry_date"));
		spo.put("o_rent_start_date", neInDb.get("rent_start_date"));
		spo.put("o_recharge_insepect_count", neInDb.get("recharge_insepect_count"));
		spo.put("o_inspected_count", neInDb.get("inspected_count"));
		spo.put("create_by", neMap.get("update_by"));
		spo.put("create_date", neMap.get("update_date"));
		if(isInit){//非租赁套餐运营状态,清空计数和租期
			spo.put("recharge_insepect_count", null);
			spo.put("inspected_count", null);
			spo.put("rent_start_date", null);
			spo.put("expiry_date", null);
			spo.put("remark", "初始化");
		}else{
			dealSpoParam(neMap, neInDb, spo,"expiry_date");
			dealSpoParam(neMap, neInDb, spo,"rent_start_date");
			dealSpoParam(neMap, neInDb, spo,"recharge_insepect_count");
			dealSpoParam(neMap, neInDb, spo,"inspected_count");
			spo.put("remark", "延期/充值");
		}
		salePayOrderService.saveSalePayOrder(spo);
		
		
		return msg;
	}

	private void dealSpoParam(Map<String, String> neMap,
			Map<String, Object> neInDb, Map<String, Object> spo,String key) {
		if(neMap.get(key)!=null){
			spo.put(key,  "".equals(neMap.get(key)) ?null:neMap.get(key));
		}else{
			spo.put(key,neInDb.get(key));
		}
	}
	
	public void getNeQRCode(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String hierarchy = (String) session.getAttribute("hierarchy");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_id = request.getParameter("ne_id");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		
		Map<String, String> nemap = new HashMap<String, String>();
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String company_id = neInfoInDb.get("company_id").toString();
		Map<String,String> searchMap = new HashMap<String,String>();
		searchMap.put("ne_id", ne_id);
		searchMap.put("company_id", company_id);
		List<Map<String, Object>> neCode = deviceservice.getNeQRCode(searchMap);
		if(neCode!=null && neCode.size()>0){
			Object qrObj = neCode.get(0).get("qr_url");
			if(qrObj!=null){
				this.returnSuccess(qrObj.toString());
				return;
			}
		}
		this.returnFailur("no qr_url");
	}
	
	
	/**
	 * 设备激活
	 */
	public void updateNeActiveInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String hierarchy = (String) session.getAttribute("hierarchy");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_id = request.getParameter("ne_id");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//以下为修改内容
		String device_name = request.getParameter("device_name");
		String manager = request.getParameter("manager");
		String manager_phone = request.getParameter("manager_phone");
		String scene2_id = request.getParameter("scene2_id");
		String city_id = request.getParameter("city_id");
		String region_id = request.getParameter("region_id");
		String province_id = request.getParameter("province_id");
		String address = request.getParameter("address");
		String scene1_id = request.getParameter("scene1_id");
		String gps_lon = request.getParameter("gps_lon");
		String gps_lat = request.getParameter("gps_lat");
		Map<String, String> nemap = new HashMap<String, String>();
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String device_status = neInfoInDb.get("device_status")==null?"":String.valueOf(neInfoInDb.get("device_status"));
		if("2".equals(device_status)){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		//保存图片，生成图片地址
		String scene_main_img_url="";
		String scene_front_img_url="";
		String scene_side_img_url = "";
		if(scene_main_img!=null){
			try {
				scene_main_img_url = FileUtil.savePic(getScene_main_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			boolean isCheck1 = checkMapInfo(neInfoInDb, nemap, "scene_main_img_url", scene_main_img_url);
			if(isCheck1){
				deleteOldPic(neInfoInDb,"scene_main_img_url");
			}
		}
		if(scene_front_img!=null){
			try {
				scene_front_img_url = FileUtil.savePic(getScene_front_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			boolean isCheck2 = checkMapInfo(neInfoInDb, nemap, "scene_front_img_url", scene_front_img_url);
			if(isCheck2){
				deleteOldPic(neInfoInDb,"scene_front_img_url");
			}
		}
		if(scene_side_img!=null){
			try {
				scene_side_img_url = FileUtil.savePic(getScene_side_img());
			} catch (Exception e) {
				logger.error(e);
				this.returnFailur(e.getMessage());
				return;
			}
			boolean isCheck3 = checkMapInfo(neInfoInDb, nemap, "scene_side_img_url", scene_side_img_url);
			if(isCheck3){
				deleteOldPic(neInfoInDb,"scene_side_img_url");
			}
		}
		String packageId = neInfoInDb.get("tariff_package_id")==null?"":String.valueOf(neInfoInDb.get("tariff_package_id"));
		
		checkMapInfo(neInfoInDb, nemap, "device_name", device_name);
		checkMapInfo(neInfoInDb, nemap, "manager", manager);
		checkMapInfo(neInfoInDb, nemap, "manager_phone", manager_phone);
		checkMapInfo(neInfoInDb, nemap, "scene1_id", scene1_id);
		checkMapInfo(neInfoInDb, nemap, "scene2_id", scene2_id);
		checkMapInfo(neInfoInDb, nemap, "province_id", province_id);
		checkMapInfo(neInfoInDb, nemap, "city_id", city_id);
		checkMapInfo(neInfoInDb, nemap, "region_id", region_id);
		checkMapInfo(neInfoInDb, nemap, "address", address);
		checkMapInfo(neInfoInDb, nemap, "gps_lon", gps_lon);
		checkMapInfo(neInfoInDb, nemap, "gps_lat", gps_lat);
//		if(StringUtils.isBlank(packageId)) {
//			nemap.put("tariff_package_id", "2");
//		}
		nemap.put("device_status", "2");//激活
//		nemap.put("device_type_id", "2");//租赁版
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("ne_no", neInfoInDb.get("ne_no").toString());
		nemap.put("update_by", userId);
		String nowtime =  DateUtil.getCurrentTime();
		nemap.put("active_time",nowtime);
		nemap.put("update_date", nowtime);
		nemap.put("hierarchy", (String)neInfoInDb.get("hierarchy"));
		nemap.put("ne_id", ne_id);//唯一标识
		Boolean flag=true;
		//激活时的分润规则验证
		if("true".equals(SysProperty.getInstance().getProfitSwitch())){
			flag = profitServiceImpl.checkActivity(nemap);

		}

		String msg="";
		if(flag){
			msg = deviceservice.updateNeInfo(nemap);

		}else{
			msg="outofprice";

		}

		nemap.put("USER_NAME", realname);
		nemap.put("FUN_NAME", "激活");
		if(msg.equals("success")){
			nemap.put("IS_SUCCESS", "1");
		}else {
			nemap.put("IS_SUCCESS", "2");
		}
		deviceservice.addDeviceOpreLog(nemap);
		Map<String,String> searchMap = new HashMap<>();
		searchMap.put("neId", ne_id);
		cloudMapAction.updateCloudMapData(searchMap);
		this.returnSuccess(msg);
	}
	public boolean checkMapInfo(Map<String, Object> neInfoInDb,Map<String, String> nemap,String key,String value){
		if(value==null){
			return false;
		}
		Object valueInDb = neInfoInDb.get(key);
		if(valueInDb==null){//参数值为空
			if(StringUtils.isNotBlank(value)){
				nemap.put(key, value);
				return true;
			}else{
				return false;
			}
		}
		if(!(valueInDb instanceof Date)){//非Date
			if(!valueInDb.toString().trim().equals(value.trim())){
				nemap.put(key, value);
				return true;
			}
		}else{//data
			String oldTime  = DateUtil.format((Date)valueInDb);
			if(!value.equals(oldTime)){
				nemap.put(key, value);
				return true;
			}else{
				return false;
			}
		}
		return false;
	}
	/**
	 * 设备开关机
	 */
	public void setNeTimeOnAndOff() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		String ne_id = request.getParameter("ne_id");
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String ne_no =  (String) neInfoInDb.get("ne_no");
		String device_status = neInfoInDb.get("online_status")==null?"":String.valueOf(neInfoInDb.get("online_status"));
		if(!"1".equals(device_status)){//不在线设备不支持
			this.returnFailur(Common.NE_OFFLINE);
			return;
		}
		String operator_type = request.getParameter("operator_type");
		Map<String, String> nemap = new HashMap<String, String>();
		String on_time = "";
		String off_time = "";
		if("1".equals(operator_type)){
			on_time = request.getParameter("on_time");
			off_time = request.getParameter("off_time");
			if(StringUtils.isBlank(on_time)||StringUtils.isBlank(off_time)){
				this.returnSuccess(Common.EXCEPTION_DATA);
			}
			//过去的流程，界面已经进行了校验
			if (on_time.length() == 2) {
				on_time = "00"+on_time;
			}
			if (on_time.length() == 3) {
				on_time = "0"+on_time;
			}
			if (off_time.length() == 2) {
				off_time = "00"+off_time;
			}
			if (off_time.length() == 3) {
				off_time = "0"+off_time;
			}
		}else if("0".equals(operator_type)){//取消开关机
			on_time = "ffff";
			off_time = "ffff";
		}else{
			this.returnSuccess(Common.EXCEPTION_DATA);
		}
		boolean isSetSuc = deviceControlUtils.onOrOff(ne_no, on_time, off_time);
		String msg = "";
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("ne_no", neInfoInDb.get("ne_no").toString());
		if(isSetSuc){
			nemap.put("update_by", userId);
			nemap.put("update_date", DateUtil.getCurrentTime());
			nemap.put("ne_id", ne_id);//唯一标识
			nemap.put("USER_NAME", realname);
			nemap.put("FUN_NAME", "定时开关机");
			nemap.put("hierarchy", hierarchy);
			if("0".equals(operator_type)){//取消开关机
				on_time = "";
				off_time = "";
				nemap.put("FUN_NAME", "取消定时开关机");
			}
			nemap.put("on_time", on_time);
			nemap.put("off_time", off_time);
			msg = deviceservice.updateNeInfo(nemap);
			if(msg.equals("success")){
				nemap.put("IS_SUCCESS", "1");
			}else {
				nemap.put("IS_SUCCESS", "2");
			}
			deviceservice.addDeviceOpreLog(nemap);
			this.returnSuccess(msg);
		}else{
			nemap.put("USER_NAME", realname);
			if("0".equals(operator_type)){//取消开关机
				nemap.put("FUN_NAME", "取消定时开关机");
			}else {
				nemap.put("FUN_NAME", "定时开关机");
			}
			nemap.put("FUN_NAME", "定时开关机");
			nemap.put("hierarchy", (String)neInfoInDb.get("hierarchy"));
			nemap.put("update_date", DateUtil.getCurrentTime());
			nemap.put("ne_id", ne_id);//唯一标识
			nemap.put("IS_SUCCESS", "2");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnFailur(Common.FAILURE);
		}
		
	}
	
	/**
	 * 设备重启
	 */
	public void setNeRestart() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String ne_no =  (String) neInfoInDb.get("ne_no");
		String device_status = neInfoInDb.get("online_status")==null?"":String.valueOf(neInfoInDb.get("online_status"));
		if(!"1".equals(device_status)){//不在线设备不支持
			this.returnFailur(Common.NE_OFFLINE);
			return;
		}
		
		boolean isSetSuc = deviceControlUtils.restart(ne_no);
		Map<String,String> nemap = new HashMap<String,String>();
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("ne_no", neInfoInDb.get("ne_no").toString());
		nemap.put("update_date", DateUtil.getCurrentTime());
		nemap.put("ne_id", ne_id);//唯一标识
		nemap.put("USER_NAME", realname);
		nemap.put("FUN_NAME", "设备重启");
		nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
		if(isSetSuc){
			nemap.put("IS_SUCCESS", "1");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnSuccess(Common.SUCCESS);
		}else{
			nemap.put("IS_SUCCESS", "2");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnFailur(Common.FAILURE);
		}
	}
	
	/**
	 * 设备日志
	 */
	public void setNeLog() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String ne_no =  (String) neInfoInDb.get("ne_no");
		String device_status = neInfoInDb.get("online_status")==null?"":String.valueOf(neInfoInDb.get("online_status"));
//		if(!"1".equals(device_status)){//不在线设备不支持
//			this.returnFailur(Common.NE_OFFLINE);
//			return;
//		}
//		
		boolean isSetSuc = deviceControlUtils.neLog(ne_no);
		Map<String,String> nemap = new HashMap<String,String>();
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("ne_no", neInfoInDb.get("ne_no").toString());
		nemap.put("update_date", DateUtil.getCurrentTime());
		nemap.put("ne_id", ne_id);//唯一标识
		nemap.put("USER_NAME", realname);
		nemap.put("FUN_NAME", "设备日志");
		nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
		if(isSetSuc){
			nemap.put("IS_SUCCESS", "1");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnSuccess(Common.SUCCESS);
		}else{
			nemap.put("IS_SUCCESS", "2");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnFailur(Common.FAILURE);
		}
	}
	
	
	
	public void setNeActiveStatus() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		HttpSession session = request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String ne_no =  (String) neInfoInDb.get("ne_no");
		Map<String,String> nemap = new HashMap<String,String>();
		nemap.put("ne_no", ne_no);
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("update_date", DateUtil.getCurrentTime());
		nemap.put("ne_id", ne_id);//唯一标识
		nemap.put("USER_NAME", realname);
		nemap.put("FUN_NAME", "设备去激活");
		nemap.put("hierarchy", hierarchy);
		String msg = deviceservice.reActive(ne_id);
		if(msg.equals("success")) {
			nemap.put("IS_SUCCESS", "1");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnSuccess(Common.SUCCESS);
		}else {
			nemap.put("IS_SUCCESS", "2");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnFailur(Common.FAILURE);
		}
	}

	/**
	 * 报警设备
	 */
	public void findAlarmNe() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String ne_no = request.getParameter("ne_no");
		String car_number = request.getParameter("car_number");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("ne_no", ne_no);
		map.put("car_number", car_number);
		map.put("start", start);
		map.put("limit", limit);
		map.put("hierarchy", hierarchyobj != null ? hierarchyobj.toString() : "-1");
		
		Integer cnt = deviceservice.findAlarmNeCnt(map);
		List<Map<String, Object>> alarmlist = deviceservice.findAlarmNe(map);
	 
		this.returnJsonData(alarmlist, cnt);
	}

	/**
	 * 确认报警
	 */
	public void confirmAlarm() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userNameobj = session.getAttribute("username");
		String username = userNameobj != null ? userNameobj.toString() : "-1";
		String batch_ne_no = request.getParameter("batch_ne_no");
		String msg = deviceservice.confirmAlarm(batch_ne_no, username);
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}

	/**
	 * 根据终端id删除终端
	 */
	public void deleteNeByNeId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		String msg = deviceservice.deleteNeByNeId(ne_id);
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	/**
	 * 根据图片1
	 */
	public void delSceneMainImgUrl() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("ne_id", ne_id);
		map.put("scene_main_img_url", "");
		String msg = deviceservice.delSceneMainImgUrl(map);
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	/**
	 * 根据图片2
	 */
	public void delSceneFrontImgUrl() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("ne_id", ne_id);
		map.put("scene_front_img_url", "");
		String msg = deviceservice.delSceneFrontImgUrl(map);
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	/**
	 * 根据图片3
	 */
	public void delSceneSideImgUrl() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		Map<String, String> map = new HashMap<String, String>();
		map.put("ne_id", ne_id);
		map.put("scene_side_img_url", "");
		String msg = deviceservice.delSceneSideImgUrl(map);
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}

	/**
	 * 根据终端id删除终端
	 */
	public void clearHistoryData() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String min_ne_no = request.getParameter("min_ne_no");
		String max_ne_no = request.getParameter("max_ne_no");
		String ne_no = request.getParameter("ne_no");
		String owner_company = request.getParameter("owner_company");
		String owner = request.getParameter("owner");
		String create_user = request.getParameter("create_user");
		String mount_user = request.getParameter("mount_user");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		try {
			map.put("company_id", StringUtils.isNotBlank(company_id) ? new String(company_id.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("company_name", StringUtils.isNotBlank(company_name) ? new String(company_name.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("min_ne_no", StringUtils.isNotBlank(min_ne_no) ? new String(min_ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("max_ne_no", StringUtils.isNotBlank(max_ne_no) ? new String(max_ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? new String(ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner_company", StringUtils.isNotBlank(owner_company) ? new String(owner_company.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner", StringUtils.isNotBlank(owner) ? new String(owner.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("mount_user", StringUtils.isNotBlank(mount_user) ? new String(mount_user.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("create_user", StringUtils.isNotBlank(create_user) ? new String(create_user.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("starttime", StringUtils.isNotBlank(starttime) ? new String(starttime.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("endtime", StringUtils.isNotBlank(endtime) ? new String(endtime.getBytes("iso-8859-1"),"UTF-8") : "");
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		map.put("user_id", user_id);
		map.put("u_company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		map.put("start", "0");
		map.put("limit", "65535");
		List<Map<String, Object>> nelist = deviceservice.findCarNeInfoBySearch(map);

		String neIDs= "-1";
		if(nelist != null && !nelist.isEmpty()) {
			for(int i = 0; i < nelist.size(); i++) {
				Map<String, Object> map2 = nelist.get(i);

				neIDs += ","+map2.get("ne_id");
			}
		}
		else{
			neIDs="";
		}
		
		Map<String, String> msg = deviceservice.clearHistoryData(neIDs);
		if(msg.get("errorcode").equals("0")){
			this.returnSuccess("sucess");
		} else {
			this.returnFailur("failed");
		}
	}
	
	/**
	 * 设置终端密码
	 */
	public void setNePassword() {
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId");
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String user_id = userIdobj != null ? userIdobj.toString() : "-1";
			String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
			Object hierarchyobj = session.getAttribute("hierarchy"); 
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
			Map<String, String> map = new HashMap<String, String>();
			String company_id = request.getParameter("company_id");
			String company_name = request.getParameter("company_name");
			String min_ne_no = request.getParameter("min_ne_no");
			String max_ne_no = request.getParameter("max_ne_no");
			String ne_no = request.getParameter("ne_no");
			String owner_company = request.getParameter("owner_company");
			String owner = request.getParameter("owner");
			String create_user = request.getParameter("create_user");
			String mount_user = request.getParameter("mount_user");
			String starttime = request.getParameter("starttime");
			String endtime = request.getParameter("endtime");
			try {
				map.put("company_id", StringUtils.isNotBlank(company_id) ? new String(company_id.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("company_name", StringUtils.isNotBlank(company_name) ? new String(company_name.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("min_ne_no", StringUtils.isNotBlank(min_ne_no) ? new String(min_ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("max_ne_no", StringUtils.isNotBlank(max_ne_no) ? new String(max_ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("ne_no", StringUtils.isNotBlank(ne_no) ? new String(ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("owner_company", StringUtils.isNotBlank(owner_company) ? new String(owner_company.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("owner", StringUtils.isNotBlank(owner) ? new String(owner.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("mount_user", StringUtils.isNotBlank(mount_user) ? new String(mount_user.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("create_user", StringUtils.isNotBlank(create_user) ? new String(create_user.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("starttime", StringUtils.isNotBlank(starttime) ? new String(starttime.getBytes("iso-8859-1"),"UTF-8") : "");
				map.put("endtime", StringUtils.isNotBlank(endtime) ? new String(endtime.getBytes("iso-8859-1"),"UTF-8") : "");
			} catch (UnsupportedEncodingException e1) {
				e1.printStackTrace();
			}
			map.put("user_id", user_id);
			map.put("u_company_id", u_company_id);
			map.put("hierarchy", hierarchy);
			map.put("start", "0");
			map.put("limit", "65535");//
			List<Map<String, Object>> nelist = deviceservice.findCarNeInfoBySearch(map);

			String neIDs= "-1";
			if(nelist != null && !nelist.isEmpty()) {
				for(int i = 0; i < nelist.size(); i++) {
					Map<String, Object> map2 = nelist.get(i);

					neIDs += ","+map2.get("ne_id");
				}
			}
			else{
				neIDs="";
			}
			
			Map<String, String> msg = deviceservice.setNePassword(user_id,neIDs,"a","1");
			if(msg.get("errorcode").equals("0")){
				this.returnSuccess("sucess");
			} else {
				this.returnFailur("failed");
			}
	}		
		 
 
	
	/**
	 * 设备状态图表
	 */
	public void findNeStatusChart() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> nemap = deviceservice.findNeStatusChart(u_company_id);
		String neTotalCount = nemap.get("neTotalCount");
		String neAlarmCount = nemap.get("neAlarmCount");
		int necount = (StringUtils.isNotBlank(neTotalCount) ? Integer.valueOf(neTotalCount) : 0) - (StringUtils.isNotBlank(neAlarmCount) ? Integer.valueOf(neAlarmCount) : 0); 
/*		String alarmstatus = nemap.get("alarmstatus");
		String devicesum = nemap.get("devicesum");*/
		StringBuffer sb = new StringBuffer();
		sb.append("<?xml version='1.0' encoding='utf-8'?>");
		sb.append("<graph baseFont='SunSim' baseFontSize='12' caption='在网:"	+ neTotalCount 
				+ "' subcaption='' yAxisMinValue='51650.1' yAxisMaxValue='71118.3' xaxisname='日期' yaxisname='数量' hovercapbg='FFFF00' hovercapborder='F47E00' formatNumberScale='0' decimalPrecision='0' showvalues='1' numdivlines='10' numVdivlines='0' shownames='1' rotateNames='1'>");
		sb.append("<set name='正常' value='" + necount + "' color='97F84E'/>");
		sb.append("<set name='报警' value='" + neAlarmCount + "' color='FF3200'/>");
		sb.append("</graph>");
		this.returnDirect(sb.toString());
	}
	
	
	public void findNeDetail(){
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		Map<String, Object> map = deviceservice.findNeDetailByNeNo(ne_no);
		this.returnObjectToJSON(map);
	}
	
	public String findNeDetailByNeNo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		Map<String, Object> map = deviceservice.findNeDetailByNeNo(ne_no);
		request.setAttribute("map", map);
		return "detailPage";
	}
	/**
	 * 根据设备NO查询设备信息
	 * @author NIUZHEN
	 * 增加根据查询用户所属组织权限查询
	 */
	public void findNeByNeNo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_no = request.getParameter("ne_no");
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("ne_no", ne_no);
		Map<String, Object> data =  deviceservice.findNeByNeNo(map);
		this.returnObjectToJSON(data);
	}
	@Deprecated
	public void returnNe(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String realname =  session.getAttribute("realname")+"";
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String reason =  request.getParameter("reason");
		String return_ne_id = request.getParameter("return_ne_id");
		Map<String, String> map = new HashMap<String, String>();
		String replace_time=DateUtil.getCurrentTime();
		map.put("ne_id", return_ne_id);
		map.put("reason", reason);
		map.put("create_date", replace_time);
		map.put("create_user", realname);
		map.put("create_by", user_id);
		String msg ="";
		try {
			msg = deviceservice.returnNe(map);
		}catch(Exception e) {
			e.printStackTrace();
			msg = Common.FAILURE;
		}
		this.returnSuccess(msg);
	}
	/**
	 * 换货
	 * @author NIUZHEN
	 */
	@Deprecated
	public void replaceNe(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String realname =  session.getAttribute("realname")+"";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String reason =  request.getParameter("reason");
		String replace_ne_id = request.getParameter("replace_ne_id");
		String replaced_ne_id = request.getParameter("replaced_ne_id");
		String replace_time=DateUtil.getCurrentTime();
		boolean isUpdateSuc = false;
		try {
			isUpdateSuc = replaceNeInfo(replace_ne_id,replaced_ne_id, user_id, reason, replace_time, realname);
		} catch (Exception e) {
			logger.error(e);
		}
		this.returnSuccess(isUpdateSuc? Common.SUCCESS: Common.FAILURE);
	}

	public boolean replaceNeInfo( String replace_ne_id,String replaced_ne_id,String user_id,String reason,String replace_time,String realname){
		Map<String, Object> replaceNeInDb = deviceservice.findNeByNeId(replace_ne_id);
		if(replaceNeInDb==null || replaceNeInDb.size()==0){
			throw new RuntimeException("ne_id="+replace_ne_id+",is not exist");
		}
		Map<String, Object> replacedNeInDb = deviceservice.findNeByNeId(replaced_ne_id);
		if(replacedNeInDb==null || replacedNeInDb.size()==0){
			throw new RuntimeException("ne_id="+replaced_ne_id+",is not exist");
		}
		boolean isUpdateSuc = false;
		try {
			isUpdateSuc = insertAfterSaleLog(replace_ne_id,replaceNeInDb.get("company_id")+"", replaced_ne_id, user_id,replaceNeInDb.get("hierarchy")+"", reason, replace_time, realname);
		} catch (Exception e) {
			logger.error(e);
			throw new RuntimeException("insertDeviceAfterSaleLog failure");
		}
		if(!isUpdateSuc){
			throw new RuntimeException("insertDeviceAfterSaleLog failure");
		}
		
		Map<String, String> replacedNe = new HashMap<String, String>();
		replacedNe.put("ne_id", replaced_ne_id);
		replacedNe.put("ne_no", replacedNeInDb.get("ne_no")+"换货");
		replacedNe.put("update_by", user_id);
		replacedNe.put("update_date", replace_time);
		deviceservice.updateNeInfo(replacedNe);
		try {
			isUpdateSuc = replaceNeUpdate(replace_ne_id,replaced_ne_id,user_id,replace_time,replacedNeInDb);
		} catch (Exception e) {
			logger.error(e);
			throw new RuntimeException("updateReplaceNe failure");
		}
		if(!isUpdateSuc){
			throw new RuntimeException("updateReplaceNe failure");
		}
		try {
			isUpdateSuc = replaceNeUpdate(replaced_ne_id,replace_ne_id,user_id,replace_time,replaceNeInDb);
		} catch (Exception e) {
			logger.error(e);
			throw new RuntimeException("updateReplacedNe failure");
		}
		if(!isUpdateSuc){
			throw new RuntimeException("updateReplacedNe failure");
		}
		return isUpdateSuc;
	}
	private boolean insertAfterSaleLog(String replace_ne_id,String company_id,String replaced_ne_id,String user_id,String hierarchy,String reason,String replace_time,String realname){
		Map<String, String> afterSalelog = new HashMap<String, String>();
		afterSalelog.put("ne_id", replace_ne_id);
		afterSalelog.put("company_id", company_id);
		afterSalelog.put("hierarchy", hierarchy);
		afterSalelog.put("oper_type", "2");//2换货
		afterSalelog.put("new_ne_id", replaced_ne_id);
		afterSalelog.put("reason", reason);
		afterSalelog.put("create_date", replace_time);
		afterSalelog.put("create_user", realname);
		afterSalelog.put("create_by", user_id);
		//插入记录
		return deviceservice.insertDeviceAfterSaleLog(afterSalelog);
	}
	
	private boolean  replaceNeUpdate(String replace_ne_id,String replaced_ne_id,String user_id,String date,Map<String, Object> replacedNeInDb) throws Exception{
		
		Map<String, String> replaceNe = new HashMap<String, String>();
		replaceNe.put("ne_id", replace_ne_id);
		replaceNe.put("ne_no", replacedNeInDb.get("ne_no")+"");
		replaceNe.put("ne_simcard_no", replacedNeInDb.get("ne_simcard_no")+"");
		replaceNe.put("device_iccid", replacedNeInDb.get("device_iccid")+"");
		replaceNe.put("ne_imei", replacedNeInDb.get("ne_imei")+"");
		replaceNe.put("mac_address", replacedNeInDb.get("mac_address")+"");
		replaceNe.put("kj_device_type", replacedNeInDb.get("kj_device_type")+"");
		replaceNe.put("device_status", "5");//5换货，换货后需激活才能使用
		replaceNe.put("update_by", user_id);
		replaceNe.put("update_date", date);
		String msg = deviceservice.updateNeInfo(replaceNe);
		return Common.SUCCESS.equals(msg);
	}
	

	//中文显示字段
	private static String[] NE_COLUNM_NAME = {"SN码","所属组织","别名","类型","版本","MAC地址","管理人", "管理人联系方式","省","市","区",
		"设备所在地","大场景","小场景","套餐","激活状态","首次免费","报告版本","支付界面版本","建议版本",
		"经度","纬度","MAC地址","备注"};
	private static String[] NE_COLUMN_BASE_NAME = {"一级组织","客户编码","所属组织","SN码","别名","管理人", "管理人联系方式","在线状态","套餐","激活状态","报告版本","支付界面版本","MAC地址","4G卡号","4G-IMEI","备注"};		
	private static String[] NE_COLUMN_POSITION_NAME = {"省","市","区","设备所在地","大场景","小场景","经度","纬度","设备开始时间","设备截止期"};
	private static String[] NE_COLUMN_MAINTAIN_NAME = {"型号","类型","版本","首次免费","建议版本",
		"激活时间"};
	//数据库映射字段，必须与NE_TItLE 长度一致
	private static String[] NE_COLUMN_FIELD = {"ne_no","company_name","device_name","device_type","device_type_id","mac_address","manager","manager_phone","province_id","city_id","region_id",
		"address","scene1_id","scene2_id","tariff_package_id","device_status","is_blacklist","report_name","payment_type","guide_type",
		"gps_lon","gps_lat","mac_address","device_iccid","ne_imei","remark"};
	private static String[] NE_COLUMN_BASE_FIELD = {"province_company_name","province_company_code","company_name","ne_no","device_name","manager","manager_phone","online_status","tariff_package_id","device_status","report_name","payment_type","mac_address","device_iccid","ne_imei","remark"};
	private static String[] NE_COLUMN_POSITION_FIELD = {"province_id","city_id","region_id","address","scene1_id","scene2_id","gps_lon","gps_lat","rent_start_date","expiry_date"};
	private static String[] NE_COLUMN_MAINTAIN_FIELD = {"kj_device_type","device_type","device_type_id","is_blacklist","guide_type",
		"active_time"};
	
	private static String[] concat(String[] a, String[] b) {
		  String[] c= new String[a.length+b.length];
		  System.arraycopy(a, 0, c, 0, a.length);
		  System.arraycopy(b, 0, c, a.length, b.length);
		  return c;
	}

	
	/**
	 * 导出设备信息
	 * 根据运营管理的表单查询条件导出
	 * @author NIUZHEN
	 */
	public void exportExcelNe(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
//		//用户信息
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String, String> map = getFindeNeInfoMap();
		map.remove("start");
		map.remove("limit");
		String snum =   map.get("ne_no");
		 if (StringUtils.isNotBlank(snum)) {
			String ne_no =  encodeString(snum);
			map.put("ne_no", ne_no);
		}
		String treeSearch = map.get("treeSearch");
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();
		if(StringUtils.isNotBlank(treeSearch) && "area".equals(treeSearch)){
			nelist = deviceservice.findNeInfoByArea(map);
		}else{
			nelist = deviceservice.findCarNeInfo(map);
		}
//		Object userIdobj = this.getSession().get("userId");
		HashMap<String, String>  resourceMap = new HashMap<String, String>();
		resourceMap.put("userId", user_id);
		resourceMap.put("resourceId", "109");
		List<Map<String, Object>> reslist = platResourceService.findResourceSys(resourceMap);
		String[] name = new String[]{};
		String[] field = new String[]{};
		name = concat(name, NE_COLUMN_BASE_NAME);
		field = concat(field, NE_COLUMN_BASE_FIELD);
		name = concat(name, NE_COLUMN_POSITION_NAME);
		field = concat(field, NE_COLUMN_POSITION_FIELD);
		for(int i=0;i<reslist.size();i++){
			Map<String, Object> mapRes = reslist.get(i);
			String url = mapRes.get("resourceurl")+"";
//			if("ne_base_info_tab".equals(url)){
//				name = concat(name, NE_COLUMN_BASE_NAME);
//				field = concat(field, NE_COLUMN_BASE_FIELD);
//			}else 
			if("ne_management_info_tab".equals(url)){
				name = concat(name, NE_COLUMN_MAINTAIN_NAME);
				field = concat(field, NE_COLUMN_MAINTAIN_FIELD);
			}
//			else if("ne_position_info_tab".equals(url)){
//				name = concat(name, NE_COLUMN_POSITION_NAME);
//				field = concat(field, NE_COLUMN_POSITION_FIELD);
//			}
		}
		for (Map<String,Object>  rmap: nelist) {
			int s = (int) rmap.get("online_status");
			if(s==1) {
				rmap.put("online_status", "在线");
			}else if(s==0) {
				rmap.put("online_status", "离线");
			}
		}		
		if(name==null || name.length==0){//异常，无权限
			return;
		}
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, name, field, mergeFields, hiddenFields, 4, 1, "列表", "设备信息");
		this.returnExcel(workBook,"设备信息");

		

	}
	
	
	
	/**
	 * 导出设备信息
	 * 根据运营管理的表单查询条件导出
	 * @author NIUZHEN
	 */
	public void exportExcelManagementNe(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
//		//用户信息
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String, String> map = getFindeNeInfoMap();
		map.remove("start");
		map.remove("limit");
		String snum =   map.get("ne_no");
		 if (StringUtils.isNotBlank(snum)) {
			String ne_no =  encodeString(snum);
			map.put("ne_no", ne_no);
		}
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();
		nelist = deviceservice.findManagementNeInfo(map);
		String[] name = new String[]{"一级组织","所属组织","SN码","MAC地址","型号","Bootloader 版本号","kangjia版本","res 版本号","硬件版本","固件版本",
				"长链接类型","在线状态","类型","版本","2G卡号","4G卡号","4G-IMEI","4G运营商","4G模块供应商","激活状态","套餐","报告版本","支付界面版本","开机时间","关机时间","维护地址","定位位置","设备二维码","备注"};
		String[] field = new String[]{"province_company_name","company_name","ne_no","mac_address","kj_device_type","system_ver","software_ver","resource_ver","hardware_ver","firmware_ver",
				"keepalive_ver","online_status","device_type","device_type_id","ne_simcard_no","device_iccid","ne_imei","ne_lte_isp","ne_lte_supplier","device_status","tariff_package_id","report_name","payment_type","on_time","off_time","address","geographical_address","qr_url",
				"remark",
		};
	
		for (Map<String,Object>  rmap: nelist) {
			int s = (int) rmap.get("online_status");
			if(s==1) {
				rmap.put("online_status", "在线");
			}else if(s==0) {
				rmap.put("online_status", "离线");
			}
		}		
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, name, field, mergeFields, hiddenFields, 4, 1, "列表", "设备维护信息");
		this.returnExcel(workBook,"设备维护信息");

		

	}
	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportxecelCar(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String nextPageType = request.getParameter("nextPageType");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String min_ne_no = request.getParameter("min_ne_no");
		String max_ne_no = request.getParameter("max_ne_no");
		String ne_no = request.getParameter("ne_no");
		String device_status = request.getParameter("device_status");
		String owner_company = request.getParameter("owner_company");
		String owner = request.getParameter("owner");
		String create_user = request.getParameter("create_user");
		String mount_user = request.getParameter("mount_user");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String offlinetime = request.getParameter("offlinetime");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		
		try {
			if(isQueryChildren.equalsIgnoreCase("1")){
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}
			else
			{
				map.put("company_id", StringUtils.isNotBlank(company_id) ? new String(company_id.getBytes("iso-8859-1"),"UTF-8") : "");
			}
			
			
			map.put("company_name", StringUtils.isNotBlank(company_name) ? new String(company_name.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("min_ne_no", StringUtils.isNotBlank(min_ne_no) ? new String(min_ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("max_ne_no", StringUtils.isNotBlank(max_ne_no) ? new String(max_ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? new String(ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner_company", StringUtils.isNotBlank(owner_company) ? new String(owner_company.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner", StringUtils.isNotBlank(owner) ? new String(owner.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("mount_user", StringUtils.isNotBlank(mount_user) ? new String(mount_user.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("create_user", StringUtils.isNotBlank(create_user) ? new String(create_user.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("starttime", StringUtils.isNotBlank(starttime) ? new String(starttime.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("endtime", StringUtils.isNotBlank(endtime) ? new String(endtime.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("offlinetime", StringUtils.isNotBlank(offlinetime) ? new String(offlinetime.getBytes("iso-8859-1"),"UTF-8") : "");
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		map.put("user_id", user_id);
		map.put("device_status", device_status);
		map.put("u_company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = deviceservice.findCarNeInfoBySearch(map);
		
		//获取问题列表
		 
				//创建一个新的Excel
				HSSFWorkbook workBook = new HSSFWorkbook();
				//创建sheet页
				HSSFSheet sheet = workBook.createSheet();
				//sheet页名称
				workBook.setSheetName(0, "列表");
				//创建header页
				HSSFHeader header = sheet.getHeader();
				//设置标题居中
				header.setCenter("信息");
 
 
				//设置第一行为Header
				HSSFRow row = sheet.createRow(0);
				HSSFCell cell0 = row.createCell(Short.valueOf("0"));
				HSSFCell cell1 = row.createCell(Short.valueOf("1"));
				HSSFCell cell2 = row.createCell(Short.valueOf("2"));
				HSSFCell cell3 = row.createCell(Short.valueOf("3"));
				HSSFCell cell4 = row.createCell(Short.valueOf("4"));
				HSSFCell cell5 = row.createCell(Short.valueOf("5"));
				HSSFCell cell6 = row.createCell(Short.valueOf("6"));
				HSSFCell cell7 = row.createCell(Short.valueOf("7"));
				HSSFCell cell8 = row.createCell(Short.valueOf("8"));
				HSSFCell cell9 = row.createCell(Short.valueOf("9"));
				HSSFCell cell10 = row.createCell(Short.valueOf("10"));
				HSSFCell cell11 = row.createCell(Short.valueOf("11"));
				HSSFCell cell12 = row.createCell(Short.valueOf("12"));
				HSSFCell cell13 = row.createCell(Short.valueOf("13"));
				HSSFCell cell14 = row.createCell(Short.valueOf("14"));
				HSSFCell cell15 = row.createCell(Short.valueOf("15"));
				HSSFCell cell16 = row.createCell(Short.valueOf("16"));
				HSSFCell cell17 = row.createCell(Short.valueOf("17"));
				HSSFCell cell18 = row.createCell(Short.valueOf("18"));
				HSSFCell cell19 = row.createCell(Short.valueOf("19"));
 
				HSSFCell cell20 = row.createCell(Short.valueOf("20"));
				HSSFCell cell21 = row.createCell(Short.valueOf("21"));
				HSSFCell cell22 = row.createCell(Short.valueOf("22"));
				HSSFCell cell23 = row.createCell(Short.valueOf("23"));
				
				//ne.geographical_address,ne.locate_way,ne.reply_time,ne.device_locate_time,ne.offline_time
				
				cell0.setCellValue("终端编号");
				cell1.setCellValue("sim卡号");
				cell2.setCellValue("车类型");
				cell3.setCellValue("车编号");
				cell4.setCellValue("发送机型号");
				cell5.setCellValue("系列号");
				cell6.setCellValue("所属企业");
				cell7.setCellValue("机主");
				cell8.setCellValue("备注");
				cell9.setCellValue("创建人");
				cell10.setCellValue("创建时间");
				cell11.setCellValue("设备状态");
				cell12.setCellValue("工作模式");
				cell13.setCellValue("定位信息");
				cell14.setCellValue("定位时间");
				cell15.setCellValue("定位方式");
				cell16.setCellValue("离线时间");
				
				cell17.setCellValue("启停状态");
				cell18.setCellValue("运动时间(分)");
				cell19.setCellValue("停止时间(分)");
				cell20.setCellValue("总工时(分)");
				cell21.setCellValue("电池电量");
				
				cell22.setCellValue("经度");
				cell23.setCellValue("纬度");
				
				
				if(nelist != null && !nelist.isEmpty()) {
					for(int i = 0; i < nelist.size(); i++) {
						Map<String, Object> map2 = nelist.get(i);
						row = sheet.createRow(i + 1);
						cell0 = row.createCell(Short.valueOf("0"));
						cell1 = row.createCell(Short.valueOf("1"));
						cell2 = row.createCell(Short.valueOf("2"));
						cell3 = row.createCell(Short.valueOf("3"));
						cell4 = row.createCell(Short.valueOf("4"));
						cell5 = row.createCell(Short.valueOf("5"));
						cell6 = row.createCell(Short.valueOf("6"));
						cell7 = row.createCell(Short.valueOf("7"));
						cell8 = row.createCell(Short.valueOf("8"));
						cell9 = row.createCell(Short.valueOf("9"));
						cell10 = row.createCell(Short.valueOf("10"));
						cell11 = row.createCell(Short.valueOf("11"));
						cell12 = row.createCell(Short.valueOf("12"));
						cell13 = row.createCell(Short.valueOf("13"));
						cell14 = row.createCell(Short.valueOf("14"));
						cell15 = row.createCell(Short.valueOf("15"));
						cell16 = row.createCell(Short.valueOf("16"));
						cell17 = row.createCell(Short.valueOf("17"));
						cell18 = row.createCell(Short.valueOf("18"));
						cell19 = row.createCell(Short.valueOf("19"));
						cell20 = row.createCell(Short.valueOf("20"));
						cell21 = row.createCell(Short.valueOf("21"));
						cell22 = row.createCell(Short.valueOf("22"));
						cell23 = row.createCell(Short.valueOf("23"));
						
						cell0.setCellValue(ConvertUtil.conertTOstring(map2.get("ne_no")));
						//cell1.setCellValue(ConvertUtil.conertTOstring(map2.get("ne_simcard_no")));
						cell2.setCellValue(ConvertUtil.conertTOstring(map2.get("car_model")));
						cell3.setCellValue(ConvertUtil.conertTOstring(map2.get("car_number")));
						cell4.setCellValue(ConvertUtil.conertTOstring(map2.get("motor_type")));
						cell5.setCellValue(ConvertUtil.conertTOstring(map2.get("motor_number")));
						cell6.setCellValue(ConvertUtil.conertTOstring(map2.get("company_name")));
						cell7.setCellValue(ConvertUtil.conertTOstring(map2.get("owner")));
						cell8.setCellValue(ConvertUtil.conertTOstring(map2.get("remark")));
						cell9.setCellValue(ConvertUtil.conertTOstring(map2.get("create_user")));
						cell10.setCellValue(ConvertUtil.conertTOstring(map2.get("create_time")));
						cell11.setCellValue(xTBMUtil.device_status_renderer(ConvertUtil.conertTOstring(map2.get("device_status"))));
						cell12.setCellValue(xTBMUtil.device_mode_renderer(ConvertUtil.conertTOstring(map2.get("device_mode"))));
						cell13.setCellValue(ConvertUtil.conertTOstring(map2.get("geographical_address")));
						cell14.setCellValue(ConvertUtil.conertTOstring(map2.get("reply_time")));
						cell15.setCellValue(xTBMUtil.locate_way_render(ConvertUtil.conertTOstring(map2.get("locate_way"))));
						cell16.setCellValue(ConvertUtil.conertTOstring(map2.get("offline_time")));
						
						cell17.setCellValue(xTBMUtil.move_status_render(ConvertUtil.conertTOstring(map2.get("move_status"))));
						cell18.setCellValue(ConvertUtil.conertTOstring(map2.get("move_time")));
						cell19.setCellValue(ConvertUtil.conertTOstring(map2.get("stop_time")));
						cell20.setCellValue(ConvertUtil.conertTOstring(map2.get("total_move_time")));
						cell21.setCellValue(xTBMUtil.device_batterypower_renderer(ConvertUtil.conertTOstring(map2.get("device_batterypower"))));

						//cell22.setCellValue(ConvertUtil.conertTOstring(map2.get("gps_lon")));
						//cell23.setCellValue(ConvertUtil.conertTOstring(map2.get("gps_lat")));
					
						sheet.setColumnWidth((short) 0, (short) 4000);
						sheet.setColumnWidth((short) 1, (short) 0);
						sheet.setColumnWidth((short) 2, (short) 4000);
						sheet.setColumnWidth((short) 3, (short) 3500);
						sheet.setColumnWidth((short) 4, (short) 3000);
						sheet.setColumnWidth((short) 5, (short) 4000);
						sheet.setColumnWidth((short) 6, (short) 6000);
						sheet.setColumnWidth((short) 7, (short) 4000);
						sheet.setColumnWidth((short) 8, (short) 4000);
						sheet.setColumnWidth((short) 9, (short) 3000);
						sheet.setColumnWidth((short) 10, (short) 4000);
						sheet.setColumnWidth((short) 11, (short) 3000);
						sheet.setColumnWidth((short) 12, (short) 3000);
						sheet.setColumnWidth((short) 13, (short) 9000);
						sheet.setColumnWidth((short) 14, (short) 3500);
						sheet.setColumnWidth((short) 15, (short) 3000);
						sheet.setColumnWidth((short) 16, (short) 3000);
						sheet.setColumnWidth((short) 17, (short) 3000);
						sheet.setColumnWidth((short) 18, (short) 3000);
						sheet.setColumnWidth((short) 19, (short) 3000);
						sheet.setColumnWidth((short) 20, (short) 3000);
						sheet.setColumnWidth((short) 21, (short) 3000);
						sheet.setColumnWidth((short) 22, (short) 0);
						sheet.setColumnWidth((short) 23, (short) 0);
					}
				}
				
				//通过Response把数据以Excel格式保存
				HttpServletResponse response = this.getHttpServletResponse();
				response.reset();
				response.setContentType("application/msexcel;charset=UTF-8");
				try {
					response.addHeader("Content-Disposition", "attachment;filename=\""
							+ new String(("信息" + ".xls").getBytes("GBK"),
									"ISO8859_1") + "\"");
					OutputStream out = response.getOutputStream();
					workBook.write(out);
					out.flush();
					out.close();
				} catch (Exception e) {
					e.printStackTrace();
				}

	}
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportxecelTerminal(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String u_companyId = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String ne_no = request.getParameter("ne_no");
		String ne_model = request.getParameter("ne_model");
		String simnumber = request.getParameter("simnumber");
		String device_status = request.getParameter("device_status");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("comany_name");
		String is_used = request.getParameter("is_used");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		Map<String, String> map = new HashMap<String, String>();
		try {
			map.put("company_id", StringUtils.isNotBlank(company_id) ? new String(company_id.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("company_name", StringUtils.isNotBlank(company_name) ? new String(company_name.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? new String(ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_simcard_no", StringUtils.isNotBlank(simnumber) ? new String(simnumber.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_model_id", StringUtils.isNotBlank(ne_model) ? new String(ne_model.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("device_status", device_status);
			map.put("starttime", StringUtils.isNotBlank(starttime) ? new String(starttime.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("endtime", StringUtils.isNotBlank(endtime) ? new String(endtime.getBytes("iso-8859-1"),"UTF-8") : "");
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		map.put("is_used", is_used);
		map.put("user_id", userId);
		map.put("u_company_id", u_companyId);
		map.put("hierarchy", hierarchy);
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = deviceservice.searchNeInfo(map);
		
		//获取问题列表
		
		//创建一个新的Excel
		HSSFWorkbook workBook = new HSSFWorkbook();
		//创建sheet页
		HSSFSheet sheet = workBook.createSheet();
		//sheet页名称
		workBook.setSheetName(0, "targetStockList");
		//创建header页
		HSSFHeader header = sheet.getHeader();
		//设置标题居中
		header.setCenter("终端信息");
		
		//设置第一行为Header
		HSSFRow row = sheet.createRow(0);
		HSSFCell cell0 = row.createCell(Short.valueOf("0"));
		HSSFCell cell1 = row.createCell(Short.valueOf("1"));
		HSSFCell cell2 = row.createCell(Short.valueOf("2"));
		HSSFCell cell3 = row.createCell(Short.valueOf("3"));
		HSSFCell cell4 = row.createCell(Short.valueOf("4"));
		HSSFCell cell5 = row.createCell(Short.valueOf("5"));
		HSSFCell cell6 = row.createCell(Short.valueOf("6"));
		HSSFCell cell7 = row.createCell(Short.valueOf("7"));
		HSSFCell cell8 = row.createCell(Short.valueOf("8"));
		HSSFCell cell9 = row.createCell(Short.valueOf("9"));
		
		
		cell0.setCellValue("所属企业");
		cell1.setCellValue("终端编号");
		cell2.setCellValue("SIM卡");
		cell3.setCellValue("服务期限");
		cell4.setCellValue("状态");
		cell5.setCellValue("入网时间");
		cell6.setCellValue("激活时间");
		cell7.setCellValue("备注");
		cell8.setCellValue("创建用户");
		cell9.setCellValue("创建时间");
		
		
		if(nelist != null && !nelist.isEmpty()) {
			for(int i = 0; i < nelist.size(); i++) {
				Map<String, Object> map2 = nelist.get(i);
				row = sheet.createRow(i + 1);
				cell0 = row.createCell(Short.valueOf("0"));
				cell1 = row.createCell(Short.valueOf("1"));
				cell2 = row.createCell(Short.valueOf("2"));
				cell3 = row.createCell(Short.valueOf("3"));
				cell4 = row.createCell(Short.valueOf("4"));
				cell5 = row.createCell(Short.valueOf("5"));
				cell6 = row.createCell(Short.valueOf("6"));
				cell7 = row.createCell(Short.valueOf("7"));
				cell8 = row.createCell(Short.valueOf("8"));
				cell9 = row.createCell(Short.valueOf("9"));
				
				
				cell0.setCellValue(ConvertUtil.conertTOstring(map2.get("company_name")));
				cell1.setCellValue(ConvertUtil.conertTOstring(map2.get("ne_no")));
				cell2.setCellValue(ConvertUtil.conertTOstring(map2.get("ne_simcard_no")));
				cell3.setCellValue(xTBMUtil.max_locate_count_render(ConvertUtil.conertTOstring(map2.get("max_locat_count"))));
				cell4.setCellValue(xTBMUtil.device_status_renderer(ConvertUtil.conertTOstring(map2.get("device_status"))));
				cell5.setCellValue(ConvertUtil.conertTOstring(map2.get("online_time")));
				cell6.setCellValue(ConvertUtil.conertTOstring(map2.get("active_time")));
				cell7.setCellValue(ConvertUtil.conertTOstring(map2.get("remark")));
				cell8.setCellValue(ConvertUtil.conertTOstring(map2.get("create_user")));
				cell9.setCellValue(ConvertUtil.conertTOstring(map2.get("create_time")));
				
				sheet.setColumnWidth((short) 0, (short) 6000);
				sheet.setColumnWidth((short) 1, (short) 4000);
				sheet.setColumnWidth((short) 2, (short) 4000);
				sheet.setColumnWidth((short) 3, (short) 3500);
				sheet.setColumnWidth((short) 4, (short) 3000);
				sheet.setColumnWidth((short) 5, (short) 4000);
				sheet.setColumnWidth((short) 6, (short) 4000);
				sheet.setColumnWidth((short) 7, (short) 4000);
				sheet.setColumnWidth((short) 8, (short) 4000);
				sheet.setColumnWidth((short) 9, (short) 4000);
			}
		}
		
		//通过Response把数据以Excel格式保存
		HttpServletResponse response = this.getHttpServletResponse();
		response.reset();
		response.setContentType("application/msexcel;charset=UTF-8");
		try {
			response.addHeader("Content-Disposition", "attachment;filename=\""
					+ new String(("终端信息" + ".xls").getBytes("GBK"),
							"ISO8859_1") + "\"");
			OutputStream out = response.getOutputStream();
			workBook.write(out);
			out.flush();
			out.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportxecelAlarm(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		//Object userIdobj = session.getAttribute("userId");
		//Object u_companyIdobj = session.getAttribute("u_companyId");
		//String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		//String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();

		String start = request.getParameter("start");
		String limit = request.getParameter("limit");

		map.put("ne_no", "");
		map.put("car_number", "");
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("limit", limit);
		
		List<Map<String, Object>> nelist = deviceservice.findAlarmNe(map);
		
		//获取问题列表
		 
				//创建一个新的Excel
				HSSFWorkbook workBook = new HSSFWorkbook();
				//创建sheet页
				HSSFSheet sheet = workBook.createSheet();
				//sheet页名称
				workBook.setSheetName(0, "告警列表");
				//创建header页
				HSSFHeader header = sheet.getHeader();
				//设置标题居中
				header.setCenter("告警");
				
				//设置第一行为Header
				HSSFRow row = sheet.createRow(0);
				HSSFCell cell0 = row.createCell(Short.valueOf("0"));
				HSSFCell cell1 = row.createCell(Short.valueOf("1"));
				HSSFCell cell2 = row.createCell(Short.valueOf("2"));
				HSSFCell cell3 = row.createCell(Short.valueOf("3"));
				HSSFCell cell4 = row.createCell(Short.valueOf("4"));
 	 
				
				cell0.setCellValue("终端编号");
				cell1.setCellValue("编号");
				cell2.setCellValue("所属企业");
				cell3.setCellValue("报警类型");
				cell4.setCellValue("报警时间");
 
 
				if(nelist != null && !nelist.isEmpty()) {
					for(int i = 0; i < nelist.size(); i++) {
						Map<String, Object> map2 = nelist.get(i);
						row = sheet.createRow(i + 1);
						cell0 = row.createCell(Short.valueOf("0"));
						cell1 = row.createCell(Short.valueOf("1"));
						cell2 = row.createCell(Short.valueOf("2"));
						cell3 = row.createCell(Short.valueOf("3"));
						cell4 = row.createCell(Short.valueOf("4"));


						cell0.setCellValue(ConvertUtil.conertTOstring(map2.get("ne_no")));
						cell1.setCellValue(ConvertUtil.conertTOstring(map2.get("car_number")));
						cell2.setCellValue(ConvertUtil.conertTOstring(map2.get("company_name")));
						cell3.setCellValue(ConvertUtil.conertTOstring("拆除"));
						cell4.setCellValue(ConvertUtil.conertTOstring(map2.get("reply_time")));

						
						sheet.setColumnWidth((short) 0, (short) 4000);
						sheet.setColumnWidth((short) 1, (short) 4000);
						sheet.setColumnWidth((short) 2, (short) 8000);
						sheet.setColumnWidth((short) 3, (short) 3000);
						sheet.setColumnWidth((short) 4, (short) 6000);
					}
				}
				
				//通过Response把数据以Excel格式保存
				HttpServletResponse response = this.getHttpServletResponse();
				response.reset();
				response.setContentType("application/msexcel;charset=UTF-8");
				try {
					response.addHeader("Content-Disposition", "attachment;filename=\""
							+ new String(("告警信息" + ".xls").getBytes("GBK"),
									"ISO8859_1") + "\"");
					OutputStream out = response.getOutputStream();
					workBook.write(out);
					out.flush();
					out.close();
				} catch (Exception e) {
					e.printStackTrace();
				}

	}
	
	
	public void findLogCirculationInfo() {

		Map<String,String> map = findLogCirculationInfoMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();


		thelogin = deviceservice.findLogCirculationInfo(map);

		Integer cnt = deviceservice.findLogCirculationInfoCnt(map);
		this.returnJsonData(thelogin, cnt);
		}
	
	private Map<String,String> findLogCirculationInfoMap(){
		HttpServletRequest request = this.getHttpServletRequest();

		List<Map<String, Object>>  thelogin = new ArrayList<>();

		HttpSession session = request.getSession();

		Map<String, String> map = new HashMap<String, String>();

		String nextPageType = request.getParameter("nextPageType");

		String start = request.getParameter("start");

		String limit = request.getParameter("limit");

		
		String company_id = request.getParameter("company_id");


		String ne_no = 	request.getParameter("ne_no");


		String starttime = 	request.getParameter("starttime");

		String endtime = 	request.getParameter("endtime");

		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";



			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");


			map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");

			map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");

			map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");

			map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");

			String isQueryChildren = request.getParameter("isQueryChildren");
			String select_hierarchy="";
			
			Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
			 if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 }
			 if (isQueryChildren.equalsIgnoreCase("1")) {
					map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
				}else{
					map.put("company_id", StringUtils.isNotBlank(company_id) ? company_id : "");
				}
			
	
		map.put("start", start);

		map.put("limit",limit);
		return map;
	}
	

	/**
	 * 
	 * 历史在线状态
	 */

	public void findLogOnlineInfo() {

		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findLogOnlineInfoMap();
		thelogin =	deviceservice.findLogOnlineInfo(map);

		Integer cnt = deviceservice.findLogOnlineInfoCnt(map);

		this.returnJsonData(thelogin, cnt);

		}

	private Map<String,String> findLogOnlineInfoMap(){
		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Map<String, String> map = new HashMap<String, String>();

		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String ne_no = 	request.getParameter("ne_no");
		String starttime = 	request.getParameter("starttime");

		String endtime = 	request.getParameter("endtime");

		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";

		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("company_id", StringUtils.isNotBlank(company_id) ? company_id : "");
			}
			
		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		


		map.put("start", start);

		map.put("limit",limit);
		
		return map;
	}
	

	/**

	 * 设备历史操作日志

	 */

	public void findLoggingOperation() {
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findLoggingOperationMap();
		thelogin =	deviceservice.findLoggingOperation(map);
		Integer cnt = deviceservice.findLoggingOperationCount(map);
		this.returnJsonData(thelogin, cnt);

		}
	
	private Map<String,String> findLoggingOperationMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Map<String, String> map = new HashMap<String, String>();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String operlog_id = request.getParameter("operlog_id");
		String funName = request.getParameter("funName");
		String resName = request.getParameter("resName");
		String resTypeName = request.getParameter("RES_TYPE_NAME");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("orgId", StringUtils.isNotBlank(company_id) ? company_id : "");
			}
		map.put("funName", StringUtils.isNotBlank(funName) ? funName : "");
		map.put("resName", StringUtils.isNotBlank(resName) ? resName : "");
		if(resTypeName.equals("0")) {
			resTypeName="";
		}
		map.put("operlog_id", StringUtils.isNotBlank(operlog_id) ? operlog_id : "");
		map.put("resTypeName", StringUtils.isNotBlank(resTypeName) ? resTypeName : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("start", start);
		map.put("limit",limit);
		return map;
	}
	

	/**
	 * 获取日志管理中登录日志数据 
	 */
	public void findLogInfo() {
		Map<String,String> map = getLogInfoMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		thelogin =  deviceservice.findLogInfoSelect(map);
		Integer cnt = deviceservice.findLogInfoSelectCnt(map);
		this.returnJsonData(thelogin, cnt);
	}
	
	private Map<String,String> getLogInfoMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		
		HttpSession session = request.getSession();
		Map<String, String> map = new HashMap<String, String>();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String telephone = request.getParameter("telephone");
		String username = 	request.getParameter("username");
		String realName = 	request.getParameter("realName");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("orgId", StringUtils.isNotBlank(company_id) ? company_id : "");
			}
			
		
			map.put("telephone", StringUtils.isNotBlank(telephone) ? telephone : "");
			map.put("username", StringUtils.isNotBlank(username) ? username : "");
			map.put("realName", StringUtils.isNotBlank(realName) ? realName : "");
			map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
			map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
			map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		
		
		map.put("start",start );
		map.put("limit",limit );
		return map;
	}
	

	/**
	 * 日志管理中登录日志数据 导出
	 * 
	 */
	public void findLogInfoDC(){
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String, String> map = getLogInfoMap();
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		String usename =   map.get("username");
		 if (StringUtils.isNotBlank(usename)) {
			String username =  encodeString(usename);
			map.put("username", username);
		}
		 String reaName =   map.get("realName");
		 if (StringUtils.isNotBlank(reaName)) {
			 String realName =  encodeString(reaName);
			 map.put("realName", realName);
		 }
		thelogin =  deviceservice.findLogInfoSelect(map);
		
		String[] columnNames = {"组织名称","用户名","用户别名","用户电话","登录时间",
								"登出时间","登录次数"};
		
		String[] columnFields = {"orgName","username","realName","userTel","logintime",
				"loginouttime","logincnt"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
 
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "登录日志", "列表", "信息");
				
	}
	
	
	/**
	 * 历史设备套餐 导出
	 * 
	 */
	public void findLoggingHistoryDC() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>> loggingHis = new ArrayList<>();
		HttpSession session = request.getSession();
		Map<String, String> map = new HashMap<String, String>();
		String nextPageType = request.getParameter("nextPageType");
		String company_id = request.getParameter("company_id");

		String device_name = encodeString(request.getParameter("device_name"));
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("orgId", StringUtils.isNotBlank(company_id) ? company_id : "");
			}
		map.put("device_name", StringUtils.isNotBlank(device_name) ? device_name : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		loggingHis = deviceservice.findLoggingHistory(map);
		
		String[] columnNames = {"组织名称","SN码","设备别名","操作类型","新套餐",
				"旧套餐","旧套餐创建时间","日志时间","创建人","备注"};

		String[] columnFields = {"company_name","ne_no","device_name","oper_type","tariff_package_name",
		"o_tariff_package_name","o_create_date","create_date","create_user","remark"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(loggingHis, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "历史设备套餐", "列表", "信息");
		
	}
	
	/**
	 * 设备操作历史 导出
	 */
	public void findLoggingOperationDC(){
		
		
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findLoggingOperationMap();
		String funName = map.get("funName");
		String RES_TYPE_NAME = map.get("RES_TYPE_NAME");
		String resName = map.get("resName");
		map.put("funName", encodeString(funName));
		map.put("RES_TYPE_NAME", encodeString(RES_TYPE_NAME));
		map.put("resName", encodeString(resName));
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		thelogin = deviceservice.findLoggingOperation(map);
		for (Map<String, Object> map2 : thelogin) {
			String type = (String) map2.get("RES_TYPE_NAME");
			if(type.equals("ne_c")||type.equals("ne")) {
				map2.put("RES_TYPE_NAME", "设备");
			}else if(type.equals("company")) {
				map2.put("RES_TYPE_NAME", "组织");
			}else if(type.equals("plat_user")) {
				map2.put("RES_TYPE_NAME", "用户");
			}
		}
		String[] columnNames = {"组织名称","操作对象类型","操作对象","操作类型","操作说明","操作时间",
								"操作人","操作状态"};
		
		String[] columnFields = {"company_name","RES_TYPE_NAME","RES_NAME","FUN_NAME","OPER_DESC","OPER_TIME",
				"USER_NAME","IS_SUCCESS"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
 
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "设备操作历史", "列表", "信息");
		
	}
	
	
	
	
	
	
	/**
	 * 历史在线状态 导出
	 * 
	 */
	public void findLogOnlineInfoDC()  {
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String, String> map = findLogOnlineInfoMap();
		String ne_no = map.get("ne_no");
		map.put("ne_no", encodeString(ne_no));
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		thelogin =	deviceservice.findLogOnlineInfo(map);
		String[] columnNames = {"组织名称","SN码","设备别名","大场景","小场景",
				"上线时间","离线时间","上线时长（分钟）"};
		
		String[] columnFields = {"company_name","ne_no","device_name","scene1_id","scene2_id",
		"online_time","offline_time","duration_time"};	
	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "历史在线状态", "列表", "信息");
	}
	
	
	public void findLogCirculationInfoDC() {
		Map<String, String> map = findLogCirculationInfoMap();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String ne_no = map.get("ne_no");
		map.put("ne_no", encodeString(ne_no));
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		thelogin = deviceservice.findLogCirculationInfo(map);

		String[] columnNames = {"组织名称","SN码","设备别名","操作类型","新组织",
				"旧组织","备注","创建人","日志时间"};
		
		String[] columnFields = {"company_name","ne_no","device_name","oper_type","company_name",
		"o_company_name","remark","create_user","create_date"};	
	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "历史流转日志", "列表", "信息");
		}

	//indexPage（start）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=

	/**

	 * 首页左侧数据

	 */

	public void getCompanyStaticInfo() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Object userIdobj = session.getAttribute("userId");

		Object u_companyIdobj = session.getAttribute("u_companyId");

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";

		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";

		List<Map<String, Object>> carlist = deviceservice.getCompanyStaticInfo(u_company_id);

		this.returnJsonDataNoCount(carlist);
		return;
	}

	/**

	 * 首页右侧数据一周过期

	 */

	public void getDeviceExpireCount() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();
		
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String expire_preiod  = request.getParameter("expire_preiod");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("expire_preiod", expire_preiod);
		Date date = new Date();
		String startDate = DateUtil.format(date);
		String endDate = startDate;
		List<Map<String, Object>> allList = new ArrayList();
		
		if(StringUtils.isBlank(expire_preiod)){//首页
			//0 已过期
			getWeekExpireCnt(map, allList,null,endDate);
			//1 一周内
			getWeekExpireCnt(map, allList,startDate,DateUtil.addDateFormat(date, 7));
			//2 俩周内
			getWeekExpireCnt(map, allList,startDate,DateUtil.addDateFormat(date, 14));
		}else if("0".equals(expire_preiod)){
			//0 已过期
			getWeekExpireCnt(map, allList,null,endDate);
		}else if("1".equals(expire_preiod)){
			//1 一周内
			getWeekExpireCnt(map, allList,startDate,DateUtil.addDateFormat(date, 7));
		}else if("2".equals(expire_preiod)){
			//2 俩周内
			getWeekExpireCnt(map, allList,startDate,DateUtil.addDateFormat(date, 14));
		}
		
		this.returnJsonDataNoCount(allList);
		
		return;
	}

	
	private void getWeekExpireCnt(Map<String, String> map,
			List<Map<String, Object>> allList,String startDate,String endDate) {
		if(startDate!=null){
			map.put("start_expiry_date", startDate);
		}
		if(endDate!=null){
			map.put("end_expiry_date", endDate);
		}
		Integer cnt= deviceservice.getDeviceWeekExpireCount(map);
		Map<String,Object> weekMap = new HashMap<String,Object>();
		weekMap.put("weekcut", cnt);
		allList.add(weekMap);
	}
	
	/**

	 * 首页右侧数据一周过期

	 */

	public void getDeviceExpire() {

		Map<String,String> map = getDeviceExpireMap();
		List allList =deviceservice.getDeviceWeekExpire(map);
		int cnt = deviceservice.getDeviceWeekExpireCount(map);
		this.returnJsonData(allList, cnt);
		return;
	}
	
	private Map<String,String> getDeviceExpireMap(){
		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();
		
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String expire_preiod  = request.getParameter("expire_preiod");
		String surplus_inspected_count  = request.getParameter("surplus_inspected_count");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("expire_preiod", expire_preiod);
		map.put("surplus_inspected_count", surplus_inspected_count);
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		map.put("start", start);
		map.put("limit", limit);
		//用户信息
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		String ne_no = request.getParameter("ne_no");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		Date date = new Date();
		String startDate = DateUtil.format(date);
		String endDate = startDate;
		if(StringUtils.isBlank(expire_preiod)){
			startDate=null;
			endDate=null;
		}else if("0".equals(expire_preiod)){
			//0 已过期
			startDate=null;
		}else if("1".equals(expire_preiod)){
			//1 一周内
			endDate = DateUtil.addDateFormat(date, 7);
		}else if("2".equals(expire_preiod)){
			//2 俩周内
			endDate = DateUtil.addDateFormat(date, 14);
		}
		map.put("start_expiry_date", startDate);
		map.put("end_expiry_date", endDate);
		String minCount=null;
		String maxCount=null;
		// [['', '全部'],['0', '0次'], ['1', '1~100次'],['2', '101~300次'],['3', '301~500次'],['4', '大于500次']]
		if(StringUtils.isBlank(surplus_inspected_count)){
		}else if("0".equals(surplus_inspected_count)){
			maxCount="0";
		}else if("1".equals(surplus_inspected_count)){
			minCount="1";
			maxCount="100";
		}else if("2".equals(surplus_inspected_count)){
			minCount="101";
			maxCount="300";
		}else if("3".equals(surplus_inspected_count)){
			minCount="301";
			maxCount="500";
		}else if("4".equals(surplus_inspected_count)){
			minCount="500";
		}
		map.put("minCount", minCount);
		map.put("maxCount", maxCount);
		return map;
	}
	
	
	public void getDeviceExpireDC() {
		Map<String,String> map = getDeviceExpireMap();
		map.put("start",  "0");
		map.put("limit",  "65535");
		List allList =deviceservice.getDeviceWeekExpire(map);

		String[] name = {"一级组织","客户编码","组织","SN","别名",
				"设备截止期","租赁状态","套餐次数","已用次数"};

		String[] field = {"province_company_name","province_company_code","company_name","ne_no","device_name",
		"expiry_date","rent_status","recharge_insepect_count","inspected_count"};	
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(allList, name, field, mergeFields, hiddenFields, 3, 1, "列表", "承租设备信息");
		this.returnExcel(workBook,"承租设备信息");
	}
	
	/**

	 * 设备状态占比  ne_offline_count:离线数量, total_ne_online_count:在线数量

	 */

	public void getCompanyNeOfflineCount() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Object userIdobj = session.getAttribute("userId");

		Object u_companyIdobj = session.getAttribute("u_companyId");

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String select_hierarchy = "";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		List<Map<String, Object>> carlist=null;
		try {
//			carlist = deviceservice.getCompanyNeOfflineCount("%"+hierarchy+"%");
			Integer ucompany_id = Integer.valueOf(u_company_id);
			if(ucompany_id ==0){
				carlist = deviceservice.getCompanyNeOfflineCount("%"+select_hierarchy+"%");
			}else{
				Map<String, Object> map = new HashMap<>();
				map.put("hierarchy", hierarchy);
				carlist = deviceservice.getCompanyNeOfflineCountagent(map);
			}
			
		} catch (Exception e) {
			logger.error(e);
		}

		this.returnJsonDataNoCount(carlist);

	}
	/**

	 * 保险环形图---
	 
	 * 设备状态占比  ne_offline_count:离线数量, total_ne_online_count:在线数量

	 */
	
	public void getRentCompanyNeOfflineCount() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		
		HttpSession session = request.getSession();
		
		Object userIdobj = session.getAttribute("userId");
		
		Object u_companyIdobj = session.getAttribute("u_companyId");
		
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String select_hierarchy = "";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		List<Map<String, Object>> carlist=null;
		try {
//			carlist = deviceservice.getCompanyNeOfflineCount("%"+hierarchy+"%");
			Integer ucompany_id = Integer.valueOf(u_company_id);
				Map<String, Object> map = new HashMap<>();
				map.put("hierarchy", hierarchy);
				carlist = deviceservice.getRentCompanyNeOfflineCountagent(map);
			
		} catch (Exception e) {
			logger.error(e);
		}
		
		this.returnJsonDataNoCount(carlist);
		
	}

	
	
	
	
	/**

	 * 今日top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数

	 */

	public void getCompanyTodayTop10() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Object hierarchyobj = session.getAttribute("hierarchy");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String select_hierarchy = "";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		List<Map<String, Object>> carlist = deviceservice.getCompanyTodayTop10("%"+select_hierarchy+"%");

		this.returnJsonDataNoCount(carlist);

	}
	
	/**

	 * 今日top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数

	 */
	
	public void getRentCompanyTodayTop10() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		
		HttpSession session = request.getSession();
		
		Object hierarchyobj = session.getAttribute("hierarchy");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		List<Map<String, Object>> carlist = deviceservice.getRentCompanyTodayTop10("%"+hierarchy+"%");
		
		this.returnJsonDataNoCount(carlist);
		
	}

	/**

	 * 本月top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数

	 */

	public void getCompanyTomonthTop10() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();


		Object hierarchyobj = session.getAttribute("hierarchy");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String select_hierarchy = "";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }

		List<Map<String, Object>> carlist = deviceservice.getCompanyTomonthTop10("%"+select_hierarchy+"%");

		this.returnJsonDataNoCount(carlist);

	}

	/**

	 * 获取每天检测数据  inspect_count:检测数量, pay_count:支付数量,trans：转换率

	 */

	public void getCompanyInspectDataByDay() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Object userIdobj = session.getAttribute("userId");

		Object u_companyIdobj = session.getAttribute("u_companyId");

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";

		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";

		List<Map<String, Object>> carlist = deviceservice.getCompanyInspectDataByDay(u_company_id);

		this.returnJsonDataNoCount(carlist);

	}

	/**

	 * 获取每月检测数据  inspect_count:检测数量, pay_count:支付数量,trans：转换率

	 */

	public void getCompanyInspectDataByMonth() {

		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Object userIdobj = session.getAttribute("userId");

		Object u_companyIdobj = session.getAttribute("u_companyId");

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";

		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";

		List<Map<String, Object>> carlist = deviceservice.getCompanyInspectDataByMonth(u_company_id);

		this.returnJsonDataNoCount(carlist);

	}

	/**
	 * 单台日产出  pay_day:日期,   pay_sum1:单台日产出,  pay_sum2：运营设备单台日产出
	 */
	public void getDevicePayedByDay() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		List<Map<String, Object>> carlist = deviceservice.getDevicePayedByDay(map);
		this.returnJsonDataNoCount(carlist);
	}
	
	/**
	 * 单台月产出  pay_month:月份,   pay_sum1:单台月产出,  pay_sum2：运营设备单台月产出
	 */
	public void getDevicePayedByMonth() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		List<Map<String, Object>> carlist = deviceservice.getDevicePayedByMonth(map);
		this.returnJsonDataNoCount(carlist);
	}
	/**
	 * 日主要场景走势对比  pay_day:月份,   scene1_id:场景,  pay_sum：单台日产出
	 */
	public void getScencePayedByDay() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		List<Map<String, Object>> carlist = deviceservice.getScencePayedByDay(u_company_id);
		this.returnJsonDataNoCount(carlist);
	}
	/**
	 * 月主要场景走势对比   pay_month:月份,   scene1_id:场景,  pay_sum：单台月产出
	 */
	public void getScencePayedByMonth() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		List<Map<String, Object>> carlist = deviceservice.getScencePayedByMonth(u_company_id);
		for (int i = 0; i < carlist.size(); i++) {
			if (carlist.get(i).get("pay_sum") != null) {
				String pay_sum = carlist.get(i).get("pay_sum").toString();
				DecimalFormat format = new DecimalFormat("0.00");
			       String paySum = format.format(new BigDecimal(pay_sum));
			       carlist.get(i).put("pay_sum", paySum);
			}
			
		}
		this.returnJsonDataNoCount(carlist);
	}

	/**
	 * 热力图    province_id:省,   ne_cnt:设备数量,  pay_sum：收入 
	 */
	public void getAreaStatic1() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String select_hierarchy = "";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		List<Map<String, Object>> carlist = deviceservice.getAreaStatic1("%"+select_hierarchy+"%");
		this.returnJsonDataNoCount(carlist);
	}
	/**
	 * 热力图     province_id:省, city_id:市  ,ne_cnt:设备数量,  pay_sum：收入
	 */
	public void getAreaStatic2() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object userIdobj = session.getAttribute("userId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String select_hierarchy = "";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		List<Map<String, Object>> carlist = deviceservice.getAreaStatic2("%"+select_hierarchy+"%");
		this.returnJsonDataNoCount(carlist);
	}

	//indexPage（end）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=


	
	/**
	 * 根据资源方用户id加载关联设备
	 */
	public void findNeByUserId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String userid = request.getParameter("userid");
		String company_id = request.getParameter("company_id");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("userid", userid);
		map.put("start",  start);
		map.put("limit",  limit);
		map.put("company_id",  company_id);
		
		if ("search".equals(nextPageType)) {
			String ne_no = request.getParameter("ne_no");
			String device_status = request.getParameter("device_status");
			String comany_name = request.getParameter("comany_name");
			String online_status = request.getParameter("online_status");
			map.put("ne_no", ne_no);
			map.put("device_status", device_status);
			map.put("online_status", online_status);
			map.put("company_name", comany_name);
			Integer cnt = deviceservice.searchNeByUserIdCnt(map);
			List<Map<String, Object>> nelist = deviceservice.searchNeByUserId(map);
			this.returnJsonData(nelist, cnt);
		} else {
			Integer cnt = deviceservice.findNeByUserIdCnt(map);
			List<Map<String, Object>> netlist = deviceservice.findNeByUserId(map);
			this.returnJsonData(netlist, cnt);
		}
		
		
	}
	/**
	 * 根据company_id查找设备
	 */
	public void findDevicesByOrgId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		Map<String,String> map = new HashMap<>();
		map.put("companyId",company_id);
		List<Map<String, Object>> nelist = deviceservice.findDevicesByOrgid(map);
		this.returnJsonDataNoCount(nelist);
	}
	

	/**
	 * 添加设备和资源方关系
	 */
	public void addNeAndUserReRelation() {
		HttpServletRequest request = this.getHttpServletRequest();
		String userid = request.getParameter("user_id");
		String ne_nos = request.getParameter("ne_id");
		try {
			if(!StringUtils.isNotBlank(ne_nos)) {//如果前台没有选择任何设备
					StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
					String a_arrNeNo = request.getParameter("a_arrNeNo");
					String company_id = request.getParameter("company_id");
					String select_hierarchy="";
					Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
					 if(companymap != null){
						 Object selecthierarchyobj = companymap.get("hierarchy");
						 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
					 }
					Map<String, String> map2 = new HashMap<String, String>();
					map2.put("select_hierarchy", select_hierarchy);
					List<Map<String, Object>> neList = commandPayService.findNeByCompanyHierarchy(map2);    //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
					List<Object> noList = new ArrayList<>();//把当前组织下的所有设备no放在集合内
					List<Object> idList = new ArrayList<>();//把当前组织下的所有设备no放在集合内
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
						ne_nos = ids.substring(0,ids.length() - 1);
					}
			}
			String[] split = ne_nos.split(",");
			for(int i=0;i<split.length;i++) {
				Map<String,String> searchmap = new HashMap<>();
//				searchmap.put("ne_no", split[i]);
//				String ne_id = deviceservice.findNeidByNeNo(searchmap);
				Map<String,String> map = new HashMap<>();
				map.put("user_id", userid);
				map.put("ne_id", split[i]);
				map.put("create_user", request.getSession().getAttribute("username") + "");
				map.put("create_time", DateUtil.getCurrentTime());
				String msg = deviceservice.addRelationNeAndUser(map);
			}
			this.returnSuccess("success");
		} catch (Exception e) {
			e.printStackTrace();
			this.returnFailur("failure");
		}
	}
	/**
	 * 删除设备和资源方关系
	 */
	public void deleRelationNeAndUser() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		String user_id = request.getParameter("user_id");
		Map<String,String> map = new HashMap<>();
		map.put("user_id", user_id);
		map.put("ne_id",ne_id);
		String msg = deviceservice.delRelationNeAndUser(map);
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	
	public void findReportPay() {
		HttpServletRequest request = this.getHttpServletRequest();
		String ne_id = request.getParameter("ne_id");
		List<Map<String, Object>> payDaySums = deviceservice.findPaySumByNeId(ne_id);
		float sum_day =0f;
		float sum_month=0f;
		float sum_all=0f;
		Date now =new Date();
		DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		String day = format.format(now);
		String device_name ="";
		String ne_no = "";
		if(payDaySums!=null&&payDaySums.size()>0) {
			for (Map<String, Object> map : payDaySums) {
				String date = (String)map.get("pay_day");
				if(date.equals(day)) {
					sum_day+=(Float)map.get("pay_sum");
				}
				if(day.substring(0,7).equals(date.substring(0, 7))) {
					sum_month+=(Float)map.get("pay_sum");
				}
				sum_all+=(Float)map.get("pay_sum");
				device_name = (String) map.get("device_name");
				ne_no = (String) map.get("sn_num");
			}
			Map<String,String> returnMap = new HashMap<>();
			returnMap.put("sum_day", String.valueOf((float)(Math.round(sum_day*100)/100)));
			returnMap.put("sum_month", String.valueOf((float)(Math.round(sum_month*100)/100)));
			returnMap.put("sum_all", String.valueOf((float)(Math.round(sum_all*100)/100)));
			if(device_name!=null) {
				returnMap.put("device_name", device_name);
			}else {
				returnMap.put("device_name", "");
			}
			returnMap.put("ne_no", ne_no);
			this.returnObjectToJSON(returnMap);
			
		}else {
			this.returnFailur("无数据");
		}
	}

	public void findCarByCompanyIdOffline() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, Object> companymap=null;
		String select_hierarchy="";
		if(company_id!=null&&company_id!="") {
			 companymap = orgmgrDao.loadOrginfo(company_id);
		}else {
			 companymap = orgmgrDao.loadOrginfo("0");
		}
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 String isQueryChildren = request.getParameter("isQueryChildren");
		 Map<String,String> map = new HashMap<String, String>();
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
//		map.put("company_id", company_id);
		map.put("hierarchy", hierarchy);
		List<Map<String, Object>> returnList = deviceservice.findCarByCompanyIdOffline(map);
		this.returnJsonDataNoCount(returnList);
	}
	
	/**
	 * 日检测
	 */
	public void getDeviceChart() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
		Map<String, String> map = new HashMap<String, String>();
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		map.put("company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		List<Map<String, Object>> carlist = deviceservice.getDeviceChart(map);
		this.returnJsonDataNoCount(carlist);
	}

	/**
	 * 日收入
	 */
	public void getCompanyIncomeByDay() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		List<Map<String, Object>> carlist = deviceservice.getCompanyIncomeByDay(map);
		this.returnJsonDataNoCount(carlist);
	}
	/**
	 * 月收入
	 */
	public void getCompanyIncomeByMonth() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("company_id", u_company_id);
		map.put("hierarchy", hierarchy);
		List<Map<String, Object>> carlist = deviceservice.getCompanyIncomeByMonth(map);
		this.returnJsonDataNoCount(carlist);
	}
	/**
	 * 设备资源方关联导出
	 */
	public void findNeByUserIdDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String userid = request.getParameter("userid");
		String company_id = request.getParameter("company_id");
		
		Map<String, String> map = new HashMap<String, String>();
		map.put("userid", userid);
		map.put("start",  "0");
		map.put("limit",  "65535");
		map.put("company_id",  company_id);
		List<Map<String, Object>> nelist = null;
		if ("search".equals(nextPageType)) {
			String ne_no = encodeString(request.getParameter("ne_no"));
			String device_status = request.getParameter("device_status");
			String comany_name = encodeString(request.getParameter("comany_name"));
			map.put("ne_no", ne_no);
			map.put("device_status", device_status);
			map.put("company_name", comany_name);
			nelist = deviceservice.searchNeByUserId(map);
		} else {
			nelist = deviceservice.findNeByUserId(map);
		}
//		if(nelist.size()>0) {
//			for (int i = 0; i < nelist.size(); i++) {
//				if (nelist.get(i).get("device_status").toString().equals("0")) {
//					nelist.get(i).put("device_status", "初始化");
//				}if (nelist.get(i).get("device_status").toString().equals("1")) {
//					nelist.get(i).put("device_status", "待激活");
//				}if (nelist.get(i).get("device_status").toString().equals("2")) {
//					nelist.get(i).put("device_status", "已激活");
//				}if (nelist.get(i).get("device_status").toString().equals("3")) {
//					nelist.get(i).put("device_status", "销毁");
//				}if (nelist.get(i).get("device_status").toString().equals("4")) {
//					nelist.get(i).put("device_status", "退货");
//				}
//			}
		String[] name = new String[]{};
		String[] field = new String[]{};
		name = concat(name, NE_COLUMN_BASE_NAME);
		field = concat(field, NE_COLUMN_BASE_FIELD);
		name = concat(name, NE_COLUMN_POSITION_NAME);
		field = concat(field, NE_COLUMN_POSITION_FIELD);
		if(name==null || name.length==0){//异常，无权限
			return;
		}
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, name, field, mergeFields, hiddenFields, 3, 1, "列表", "设备信息");
		this.returnExcel(workBook,"设备信息");
	}
	
	public void findDevicesByhierachy() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String,String> map = new HashMap<>();
		map.put("hierarchy",hierarchy);
		List<Map<String, Object>> nelist = deviceservice.findDevicesByhierachy(map);
		this.returnJsonDataNoCount(nelist);
	}
	/**
	 * 退货位置逻辑
	 */
	public void getReturnPosition(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object u_orgNameobj = session.getAttribute("orgName");
		String orgName = u_orgNameobj != null ? u_orgNameobj.toString() : "KJ2000";
		Map<String, String> map = getReturnPosition(u_company_id, orgName);
		this.returnObjectToJSON(map);
	}

	private Map<String, String> getReturnPosition(String u_company_id,
			String orgName) {
		String returnPositionId="";
		String returnPositionName="";
		Map<String,String> map = new HashMap<>();
		if(StringUtils.isNotBlank(u_company_id)){
			Map<String, Object> companymap = orgmgrDao.loadOrginfo(u_company_id);
			if(companymap!=null){
				 String pcidStr = companymap.get("p_company_id")+"";
				 Integer pcid = Integer.valueOf(pcidStr);
					if(pcid==0 || pcid==-1){
						returnPositionId="5";
						returnPositionName="库存-退货";
					}
			}
			
		}
		if(StringUtils.isBlank(returnPositionId)){
			returnPositionId=u_company_id;
			returnPositionName=orgName;
		}
		map.put("returnPositionId", returnPositionId);
		map.put("returnPositionName", returnPositionName);
		return map;
	}
	/**
	 * SN详细信息
	 */
	public void selectSnMessage(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("hierarchy",hierarchy);
		String neid = request.getParameter("neid");
		map.put("neid", neid);
		List<Map<String, Object>> reslist = deviceservice.selectSnMessage(map);
		this.returnJsonDataNoCount(reslist);
	}
	
	public void destoryNe() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String ne_id = request.getParameter("ne_id");
		Map<String, Object> ne = deviceservice.findNeByNeId(ne_id);
		String hierarchy = (String)ne.get("hierarchy");
		int i = hierarchy.indexOf(",0,4,");
		if(i>=0) {
			String user = (String)session.getAttribute("realname");
			String company_id = ne.get("company_id").toString();
			String ne_no = (String)ne.get("ne_no");
			Map<String,String> map = new HashMap<String,String>();
			map.put("ne_id", ne_id);
			map.put("company_id", "7");
			map.put("device_status", "1");
			int rows = deviceservice.destroyNe(map);
			if(rows>0) {
				this.returnSuccess(Common.SUCCESS);
			}else {
				this.returnSuccess(Common.FAILURE);
			}
		}else {
			this.returnSuccess("非库存设备不可销毁");
		}
	}
	/**
	 * 租赁设备添加及修改
	 */
	public void updateRentNe() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString() : "-1";
		String ne_id = request.getParameter("ne_id");
		String sn_num = request.getParameter("ne_no");
		String device_name = request.getParameter("device_name");
		String company1_id = request.getParameter("company1_id");
		String company_id = request.getParameter("company_id");
		String hierarchy = request.getParameter("hierarchy");
		String start_time = request.getParameter("start_time");
		String end_time = request.getParameter("end_time");
		String rent_price = request.getParameter("rent_price");
		String rent_month_price = request.getParameter("rent_month_price");
		String rent_days = request.getParameter("rent_days");
		String deposit_price = request.getParameter("deposit_price");
		String rent_status = request.getParameter("rent_status");
		String stop_date = request.getParameter("stop_date");
		String remark = request.getParameter("remark");
		Map<String,Object> map = new HashMap<String,Object>();
		map.put("ne_id", ne_id);
		map.put("sn_num", sn_num);
		map.put("device_name", device_name);
		map.put("company1_id", company1_id);
		map.put("company_id", company_id);
		map.put("hierarchy", hierarchy);
		map.put("rent_days", rent_days);
		map.put("rent_month_price", rent_month_price);
		map.put("start_time", start_time);
		map.put("end_time", end_time);
		map.put("rent_price", rent_price);
		map.put("deposit_price", deposit_price);
		if(remark == null || remark == ""){
			map.put("remark", remark);
		}
		List reslist = deviceservice.selectSncreate(map);
		int rows = 0;
		if(reslist == null || reslist.size() == 0){
			map.put("create_by", userId);
			map.put("create_date", DateUtil.getCurrentTime());
			rows = deviceservice.insertRentSn(map);
		}else{
			map.put("update_by", userId);
			map.put("update_date", DateUtil.getCurrentTime());
			rows = deviceservice.updateRentSn(map);
		}
		if(rows>0) {
			this.returnSuccess(Common.SUCCESS);
		}else {
			this.returnSuccess(Common.FAILURE);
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
	
	/**
	 * 委托租赁
	 * @author NIUZHEN
	 */
	public void entrustLease() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		Map<String, Object> companymap=null;
		
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String ne_id = request.getParameter("ne_id");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String ne_no =  (String) neInfoInDb.get("ne_no");
		String ne_company_id = String.valueOf( neInfoInDb.get("company_id"));
		String ne_hierarchy = String.valueOf(neInfoInDb.get("hierarchy"));
		//修改设备状态为可租赁设备 租赁状态 0：非租赁  1：待租赁 2：已租赁' AFTER `belong_hierarchy
		
		String rent_status = neInfoInDb.get("rent_status")==null?"":neInfoInDb.get("rent_status").toString();
		if(!"0".equals(rent_status)){
			this.returnFailur("处于租赁状态的设备无法二次委托租赁！");
			return;
		}
		Map<String,String> leaseMap = new HashMap<String,String>();
		leaseMap.put("ne_id", ne_id);//唯一标识
		leaseMap.put("rent_status", "1");
		leaseMap.put("belong_company_id", ne_company_id);
		leaseMap.put("belong_hierarchy", ne_hierarchy);
		leaseMap.put("expiry_date", null);
//		leaseMap.put("recharge_insepect_count", "0");
//		leaseMap.put("inspected_count", "0");
//		leaseMap.put("device_status", "1");//待激活user_id
		leaseMap.put("user_id", user_id);
		leaseMap.put("update_date", DateUtil.getCurrentTime());
		
		String isSetSuc = deviceservice.entrustLease(leaseMap);
		
		
		Map<String,String> nemap = new HashMap<String,String>();
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("ne_no", neInfoInDb.get("ne_no").toString());
		nemap.put("update_date", DateUtil.getCurrentTime());
		nemap.put("ne_id", ne_id);//唯一标识
		nemap.put("USER_NAME", realname);
		nemap.put("FUN_NAME", "委托租赁");
		nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
		if(StringUtils.isNotBlank(isSetSuc)&&Common.SUCCESS.equals(isSetSuc)){
			nemap.put("IS_SUCCESS", "1");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnSuccess(Common.SUCCESS);
		}else{
			nemap.put("IS_SUCCESS", "2");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnFailur(Common.FAILURE);
		}
	}
	/**
	 * 取消委托租赁
	 * @author cl
	 */
	public void offRentDeviceById() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		Map<String, Object> companymap=null;
		
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String ne_id = request.getParameter("ne_id");
		Object realnameObj = session.getAttribute("realname");
		String realname = realnameObj != null ? realnameObj.toString() : "-1";
		//查询设备信息
		Map<String, Object> neInfoInDb = deviceservice.findNeByNeId(ne_id);
		if(neInfoInDb==null || neInfoInDb.size()<1){
			this.returnFailur(Common.EXCEPTION_DATA);
			return;
		}
		String ne_no =  (String) neInfoInDb.get("ne_no");
		String ne_company_id = String.valueOf( neInfoInDb.get("company_id"));
		String ne_hierarchy = String.valueOf(neInfoInDb.get("hierarchy"));
		//修改设备状态为可租赁设备 租赁状态 0：非租赁  1：待租赁 2：已租赁' AFTER `belong_hierarchy
		
		String rent_status = neInfoInDb.get("rent_status")==null?"":neInfoInDb.get("rent_status").toString();
		if("0".equals(rent_status)){
			this.returnFailur("未处于租赁状态的设备无法二次取消委托租赁！");
			return;
		}
		Map<String,String> leaseMap = new HashMap<String,String>();
		leaseMap.put("ne_id", ne_id);//唯一标识
		leaseMap.put("rent_status", "0");
		leaseMap.put("belong_company_id", null);
		leaseMap.put("belong_hierarchy", null);
		leaseMap.put("expiry_date", null);
		leaseMap.put("recharge_insepect_count", "0");
		leaseMap.put("inspected_count", "0");
		leaseMap.put("device_status", "1");//待激活user_id
		leaseMap.put("user_id", user_id);
		leaseMap.put("update_date", DateUtil.getCurrentTime());
		
		String isSetSuc = deviceservice.offRentDeviceById(leaseMap);
		
		
		Map<String,String> nemap = new HashMap<String,String>();
		nemap.put("COMPANY_ID", neInfoInDb.get("company_id").toString());
		nemap.put("ne_no", neInfoInDb.get("ne_no").toString());
		nemap.put("update_date", DateUtil.getCurrentTime());
		nemap.put("ne_id", ne_id);//唯一标识
		nemap.put("USER_NAME", realname);
		nemap.put("FUN_NAME", "委托租赁");
		nemap.put("hierarchy",(String)neInfoInDb.get("hierarchy"));
		if(StringUtils.isNotBlank(isSetSuc)&&Common.SUCCESS.equals(isSetSuc)){
			nemap.put("IS_SUCCESS", "1");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnSuccess(Common.SUCCESS);
		}else{
			nemap.put("IS_SUCCESS", "2");
			deviceservice.addDeviceOpreLog(nemap);
			this.returnFailur(Common.FAILURE);
		}
	}

	private static double EARTH_RADIUS = 6378.137;
	 
	private static double rad(double d) {
		return d * Math.PI / 180.0;
	}
 
	/**
	 * 通过经纬度获取距离(单位：米)
	 * 
	 * @param lat1
	 * @param lng1
	 * @param lat2
	 * @param lng2
	 * @return 距离
	 */
	public static double getDistance(double lat1, double lng1, double lat2,
			double lng2) {
		double radLat1 = rad(lat1);
		double radLat2 = rad(lat2);
		double a = radLat1 - radLat2;
		double b = rad(lng1) - rad(lng2);
		double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2)
				+ Math.cos(radLat1) * Math.cos(radLat2)
				* Math.pow(Math.sin(b / 2), 2)));
		s = s * EARTH_RADIUS;
		s = Math.round(s * 10000d) / 10000d;
		s = s * 1000;
		return s;
	}
	
	/**
	 * 取消委托租赁
	 * @author cl
	 */
	public void getNeUploadConfigInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		Map<String, Object> companymap=null;
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		
		String ne_id = request.getParameter("ne_id");
		String msg = Common.FAILURE;
		Map<String, Object> neMap = deviceservice.findNeByNeId(ne_id);
		if(neMap==null){
			this.returnFailur(msg);
			return;
		}
		String ne_no = neMap.get("ne_no").toString();
		
		Object neTypeObj = neMap.get("kj_device_type");
		String neTYpe = neTypeObj!=null?neTypeObj.toString():"";
		if(neTYpe=="" || neTYpe=="0"){
			neTYpe = ne_no.substring(0, 5);
		}
		String mCPVersion = "";
		String hardwareType = "";
		if("KJ101".equals(neTYpe)||"KJ102".equals(neTYpe)){
			Object firmware_ver = neMap.get("firmware_ver");
			if(firmware_ver!=null){
				mCPVersion = firmware_ver.toString();
			}
			Object hardware_ver = neMap.get("hardware_ver");
			if(hardware_ver!=null){
				hardwareType = hardware_ver.toString();
			}
		}
		Map<String,Object> nemap = new HashMap<String,Object>();
		nemap.put("mcpversion", mCPVersion);
		nemap.put("deviceSN", ne_no);
		nemap.put("deviceType", neTYpe);
		nemap.put("hardwareType", hardwareType);
		nemap.put("timeStamp", String.valueOf(new Date().getTime()));
		
		try {
			String result = deviceControlUtils.getNeUploadConfigInfo(nemap);
			
			if(StringUtils.isNotBlank(result)){
				this.returnObjectToJSON(result);
				return;
			}
		} catch (Exception e) {
			logger.error(e);
		}
		this.returnFailur(msg);
	}
	
	/**
	 * 
	 * 历史在线状态
	 */

	public void findLoggingSaasReportSendHistory() {

		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findLoggingSaasReportSendHistoryMap();
		thelogin =	deviceservice.findLoggingSaasReportSendHistory(map);

		Integer cnt = deviceservice.findLoggingSaasReportSendHistoryCnt(map);

		this.returnJsonData(thelogin, cnt);

		}

	private Map<String,String> findLoggingSaasReportSendHistoryMap(){
		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Map<String, String> map = new HashMap<String, String>();

		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String ne_no = 	request.getParameter("device_name");
		String req_url = 	request.getParameter("req_url");
		String req_parameters = 	request.getParameter("req_parameters");
		String report_code = 	request.getParameter("report_code");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		String send_status = 	request.getParameter("send_status");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";

		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				map.put("company_id", StringUtils.isNotBlank(company_id) ? company_id : "");
			}
			
		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("report_code", StringUtils.isNotBlank(report_code) ? report_code : "");
		map.put("req_url", StringUtils.isNotBlank(req_url) ? req_url : "");
		map.put("req_parameters", StringUtils.isNotBlank(req_parameters) ? req_parameters : "");
		if(StringUtils.isNotBlank(send_status)){
			map.put("send_status", send_status);
		}
		map.put("start", start);
		map.put("limit",limit);
		
		return map;
	}
	

	/**
	 * 历史设备套餐 导出
	 * 
	 */
	public void findLoggingSaasReportSendHistoryDC() {
		

		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findLoggingSaasReportSendHistoryMap();
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		thelogin = deviceservice.findLoggingSaasReportSendHistory(map);
		for (Map<String, Object> map2 : thelogin) {
			if( map2.get("handle_mode")!=null){
				String type =  map2.get("handle_mode").toString();
				String name = "";
				if(type.equals("0")) {
					name = "默认模式";
				}else if(type.equals("1")) {
					name = "爱展业模式一";
				}else if(type.equals("2")) {
					name = "爱展业模式二";
				}else if(type.equals("3")) {
					name = "爱展业模式三";
				}else if(type.equals("4")) {
					name = "爱展业模式四";
				}else if(type.equals("5")) {
					name = "爱展业模式五";
				}else if(type.equals("6")) {
					name = "爱展业模式六";
				}else if(type.equals("7")) {
					name = "爱展业模式七";
				}
				map2.put("handle_mode", name);
			}
			if( map2.get("send_status")!=null){
				String type = map2.get("send_status").toString();
				String name = "";
				if(type.equals("1")) {
					name = "成功";
				}else  {
					name = "失败";
				}
				map2.put("send_status", name);
			}
			
		}
		String[] columnNames = {"组织名称","报告ID","模式","接口地址","接口入参",
				"接口出参","状态","接口时间","日志记录时间"};

		String[] columnFields = {"company_name","report_code","handle_mode","req_url","req_parameters",
		"res_data","send_status","send_time","create_time"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(thelogin, columnNames, columnFields,mergeFields, hiddenFields,
		1, 1, "SaaS接口日志", "列表", "信息");
		
	}
}
