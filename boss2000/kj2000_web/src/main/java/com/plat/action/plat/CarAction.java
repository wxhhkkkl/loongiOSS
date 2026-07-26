package com.plat.action.plat;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.ICarService;
import com.plat.util.Common;
import com.plat.util.export.ExcelUtil;


 
@Controller
@Scope(value="prototype")
public class CarAction extends BaseAction {

	@Resource
	private ICarService carservice;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private ExcelUtil excelUtil;
	
	/**
	 * 拆装
	 */
	public void dismount(){
				HttpServletRequest request = this.getHttpServletRequest();
				String ne_id = request.getParameter("ne_id");
				String msg = carservice.dismount(ne_id);
				if(Common.SUCCESS.equals(msg)){
					this.returnSuccess(msg);
				}else{
					this.returnFailur(msg);
				}
	}
	
	/**
	 * 
	 */
	public void findCarNeInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		 
		String car_id = request.getParameter("car_id");
		if(car_id == null || car_id.equals("") || car_id.equals("0")){
			findCarInfo(); 
		}else{
			findNeInfo();
		}
	}
	
	public void findCarNeCmdInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		String car_id = request.getParameter("car_id");
		if(car_id == null || car_id.equals("") || car_id.equals("0")){
			findCarInfo(); 
		}else{
			findNeCmdInfo();
		}
	}
	

	private Map<String, String> getFindCarNeMap(){
		Map<String, String> map = new HashMap<String, String>();
		
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object userIdobj = session.getAttribute("userId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		
		String company_id = request.getParameter("company_id");
		String nextPageType = request.getParameter("nextPageType");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String car_id = request.getParameter("car_id");
		String car_number = request.getParameter("car_number");
		String is_used = request.getParameter("is_used");
		
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");

		map.put("user_id", user_id);
		map.put("is_used", is_used);
		//if(car_id !=null && !"0".equals(car_id)){
			map.put("car_id", car_id);
		//}else{
		//	map.put("car_id", "");
		//}
		
		map.put("car_number", car_number);
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("limit", limit);
		
		if ("search".equals(nextPageType)) {
			String company_name = request.getParameter("company_name");
			String ne_no = request.getParameter("ne_no");
			String owner_company = request.getParameter("owner_company");
			String owner = request.getParameter("owner");
			String create_user = request.getParameter("create_user");
			String mount_user = request.getParameter("mount_user");
			String starttime = request.getParameter("starttime");
			String endtime = request.getParameter("endtime");
			String device_status = request.getParameter("device_status");
			String move_status = request.getParameter("move_status");
			String stop_time = request.getParameter("stop_time");
			String offlinetime = request.getParameter("offlinetime");

			map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
			map.put("owner_company", StringUtils.isNotBlank(owner_company) ? owner_company : "");
			map.put("owner", StringUtils.isNotBlank(owner) ? owner : "");
			map.put("create_user", StringUtils.isNotBlank(create_user) ? create_user : "");
			map.put("mount_user", StringUtils.isNotBlank(mount_user) ? mount_user : "");
			map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
			map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
			map.put("device_status", StringUtils.isNotBlank(device_status) ? device_status : "");
			map.put("move_status", StringUtils.isNotBlank(move_status) ? move_status : "");
			map.put("stop_time", StringUtils.isNotBlank(stop_time) ? stop_time : "");
			map.put("offlinetime", StringUtils.isNotBlank(offlinetime) ? offlinetime : "");
		} else {
			if("1".equalsIgnoreCase(isQueryChildren)){
				String select_hierarchy="";
				Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
				if(companymap != null){
					 Object selecthierarchyobj = companymap.get("hierarchy");
					 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				}
				map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}
			else
			{
				map.put("company_id", company_id);
			}
		}
		
		return map;
	}
	
	public void findCarNeCnt(){
		Map<String, String> map = getFindCarNeMap();
	
		Integer cnt = carservice.findCarBySearchCnt(map);
		List<Map<String, Object>> nelist = new ArrayList<Map<String, Object>>();// carservice.findCarBySearch(map);
		this.returnJsonData(nelist, cnt);
	}
	
	
	/**
	 * 
	 */
	public void findCarInfo() {
		Map<String, String> map = getFindCarNeMap();
		List<Map<String, Object>> nelist = carservice.findCarBySearch(map);
		this.returnObjectToJSONArray(nelist);
	}
	
	
	
	/**
	 * 终端
	 */
	public void findNeInfo() {
		Map<String, String> map = getFindCarNeMap();
		
		//Integer cnt = carservice.findCarBySearchCnt(map);
		List<Map<String, Object>> nelist = carservice.findNeBySearch(map);
		//this.returnJsonData(nelist, cnt);
		this.returnObjectToJSONArray(nelist);
	}

	/**
	 * 终端命令
	 */
	public void findNeCmdInfo() {
		Map<String, String> map = getFindCarNeMap();
		
		//Integer cnt = carservice.findCarBySearchCnt(map);
		List<Map<String, Object>> nelist = carservice.findNeCmdBySearch(map);
		//this.returnJsonData(nelist, cnt);
		this.returnObjectToJSONArray(nelist);
	}
	
	
	/**
	 * 终端
	 */
	public void findNe() {
		Map<String, String> map = getFindCarNeMap();
		
		//Integer cnt = carservice.findCarBySearchCnt(map);
		List<Map<String, Object>> nelist = carservice.findNeBySearch(map);
		//this.returnJsonData(nelist, cnt);
		this.returnJsonDataNoCount(nelist);
	}
	
	
	public void addCar() {
		
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object userNameobj = session.getAttribute("username");
		Object userIdobj = session.getAttribute("userId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String username = userNameobj != null ? userNameobj.toString() : "-1";
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		

		String ne_ids = request.getParameter("ne_ids");//ne_id用,连接
		String car_model = request.getParameter("car_model");
		String car_number = request.getParameter("car_number");
		String motor_type = request.getParameter("motor_type");
		String motor_number = request.getParameter("motor_number");
		String owner_company = request.getParameter("owner_company");
		String company_id = request.getParameter("company_id");
		String owner = request.getParameter("owner");
		String owner_tel = request.getParameter("owner_tel");
		String owner_address = request.getParameter("owner_address");
		String mount_time = request.getParameter("mount_time");
		String mount_user = request.getParameter("mount_user");
		String mount_address = request.getParameter("mount_address");
		String mount_location = request.getParameter("mount_location");
		String mount_remark = request.getParameter("mount_remark");
		
		Map<String, String> carmap = new HashMap<String, String>();
		carmap.put("company_id", company_id);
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
		carmap.put("neIDs", ne_ids);
		carmap.put("remark", mount_remark);
		carmap.put("create_user", request.getSession().getAttribute("username")
				+ "");
		//carmap.put("create_time", DateUtil.getCurrentTime());
		
		Map<String, String> msg = carservice.addCar(carmap);
		if(! msg.get("errorcode").equals("-1")){
			this.returnSuccess(Common.SUCCESS,"car_id:" + msg.get("errorcode"));
		} else {
			this.returnFailur(Common.FAILURE);
		}
 
	}

	/**
	 * 
	 */
	public void updateCar() {
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		String ne_ids = request.getParameter("ne_ids");
		String car_model = request.getParameter("car_model");
		String car_id = request.getParameter("car_id");
		String car_number = request.getParameter("car_number");
		String motor_type = request.getParameter("motor_type");
		String motor_number = request.getParameter("motor_number");
		String mount_time = request.getParameter("mount_time");
		String mount_user = request.getParameter("mount_user");
		String mount_address = request.getParameter("mount_address");
		String mount_location = request.getParameter("mount_location");
		String owner_company = request.getParameter("owner_company");
		String owner = request.getParameter("owner");
		String owner_tel = request.getParameter("owner_tel");
		String a_owner_address = request.getParameter("owner_address");
		String remark = request.getParameter("remark");
		Map<String, String> carmap = new HashMap<String, String>();
 
		carmap.put("company_id", company_id);
		carmap.put("car_model", car_model);
		carmap.put("car_id", car_id);
		carmap.put("car_number", car_number);
		carmap.put("motor_type", motor_type);
		carmap.put("motor_number", motor_number);
		carmap.put("owner_company", owner_company);
		carmap.put("owner", owner);
		carmap.put("owner_tel", owner_tel);
		carmap.put("owner_address", a_owner_address);
		carmap.put("mount_time", mount_time);
		carmap.put("mount_user", mount_user);
		carmap.put("mount_address", mount_address);
		carmap.put("mount_location", mount_location);
		carmap.put("neIDs", ne_ids);
		carmap.put("remark", remark);
		//carmap.put("create_user", request.getSession().getAttribute("username")	+ "");
		//carmap.put("create_time", DateUtil.getCurrentTime());
		
		Map<String, String> msg = carservice.updateCar(carmap);
		if(msg.get("errorcode").equals("0")){
			this.returnSuccess(Common.SUCCESS);
		} else {
			this.returnFailur(Common.FAILURE);
		}
 
	}

	/**
	 * 根据终端id删除终端
	 */
	public void deleteCar() {
		HttpServletRequest request = this.getHttpServletRequest();
		Map<String, String> carmap = new HashMap<String, String>();
		String car_id = request.getParameter("car_id");
		carmap.put("car_id", car_id);
		String msg = carservice.deleteCar(carmap);
		
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	
	
	public void addNestoCar() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object userNameobj = session.getAttribute("username");
		Object userIdobj = session.getAttribute("userId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String username = userNameobj != null ? userNameobj.toString() : "-1";
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		
		Map<String, String> carmap = new HashMap<String, String>();
		String car_id = request.getParameter("car_id");
		String company_id = request.getParameter("company_id");
		String ne_ids = request.getParameter("ne_ids");
		carmap.put("company_id", company_id);
		carmap.put("hierarchy", hierarchy);
		carmap.put("car_id", car_id);
		carmap.put("neIDs", ne_ids);
		
		
		String msg = carservice.addNestoCar(carmap);
		
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
 
	public void deleteNesFromCar() {
		HttpServletRequest request = this.getHttpServletRequest();
		Map<String, String> carmap = new HashMap<String, String>();
		String car_id = request.getParameter("car_id");
		String ne_ids = request.getParameter("ne_ids");
		carmap.put("car_id", car_id);
		carmap.put("neIDs", ne_ids);
		String msg = carservice.deleteNesFromCar(carmap);
		
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}

	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportExcelCar(){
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
		String is_used = request.getParameter("is_used");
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
		map.put("is_used", "1");
		//map.put("is_used", is_used);
		
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = carservice.exportExcelCar(map);
		

		
		
		
		
		
		String[] columnNames = {"车ID","编号","所属企业","地理位置",
								"定位时间","离线时间(天)","启停状态","启停时间(分)","定位方式",
								"设备状态","机主单位","车类型","发动机编号","车架号",
								"机主","机主电话","机主地址","创建人","创建时间"};
		Integer[] columnWidths = {2000,3500,6000,9000,
								  4800,3000,3000,3000,3000,
								  3000,4000,3000,3000,3000,
								  3000,3000,4000,2000,4800};
		String[] columnFields = {"car_id","car_number","company_name","geographical_address",
								"device_locate_time","offline_time","move_status","stop_time","locate_way",
								"device_status","owner_company","car_model","motor_type","motor_number","owner",
								"owner_tel","owner_address","create_user","create_time"};				
 
		//String[] mergeFields ={"car_id","car_number"};
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, columnNames, columnFields, mergeFields, hiddenFields, 3, 1, "列表", "信息");
		this.returnExcel(workBook,"信息");
				
	}
	


	
	
	
}
