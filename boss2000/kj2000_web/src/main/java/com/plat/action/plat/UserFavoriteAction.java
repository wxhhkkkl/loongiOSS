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
import com.plat.dao.IUserFavoriteDao;
import com.plat.service.IUserFavoriteService;
import com.plat.util.Common;
import com.plat.util.DateUtil;
import com.plat.util.export.ExcelUtil;


@Controller
@Scope(value="prototype")
public class UserFavoriteAction extends BaseAction {

	@Resource
	private IUserFavoriteService service;
	@Resource
	private IUserFavoriteDao dao;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private ExcelUtil excelUtil;
	
	/**
	 * 
	 */
	public void findFavoriteCar() {
		HttpServletRequest request = this.getHttpServletRequest();
		 
		String restype = request.getParameter("ResType");
		if(restype ==null || "".equals(restype)){
			findFavoriteInfo(); 
		}else if("userfavorite".equals(restype)){
			findCarInfo();
		}else if("car".equals(restype)){
			findNeInfo();
		}
	}
	
	public void findFavoriteBySearchCnt(){
		Map<String, String> map = getQueryFavoriteMap();
	
		Integer cnt = service.findFavoriteBySearchCnt(map);
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();// carservice.findCarBySearch(map);
		this.returnJsonData(list, cnt);
	}
	
	/**
	 * 收藏夹
	 */
	public void findFavoriteInfo() {
		Map<String, String> map = getQueryFavoriteMap();
 
		//Integer cnt = service.findFavoriteBySearchCnt(map);
		List<Map<String, Object>> list = service.findFavoriteBySearch(map);
		//this.returnJsonData(nelist, cnt);
		this.returnObjectToJSONArray(list);
	}
	
	private Map<String, String> getQueryFavoriteMap(){
		Map<String, String> map = new HashMap<String, String>();
		
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object userIdobj = session.getAttribute("userId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		//String isQueryChildren = request.getParameter("isQueryChildren");
		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");
		String favorite_name = request.getParameter("favorite_name");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		
		map.put("user_id", user_id);
		map.put("hierarchy", hierarchy);
		map.put("company_id", company_id);
		map.put("company_name", StringUtils.isNotBlank(company_name) ? company_name : "");
		map.put("favorite_name", StringUtils.isNotBlank(favorite_name) ? favorite_name : "");
		map.put("start", start);
		map.put("limit", limit);
		
		return map;
	}
	
	private Map<String, String> getQueryCarNeMap(){
		Map<String, String> map = new HashMap<String, String>();
		
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object userIdobj = session.getAttribute("userId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		
		String favorite_id = request.getParameter("favorite_id");
		String company_id = request.getParameter("company_id");
		String car_id = request.getParameter("car_id");
		String company_name = request.getParameter("company_name");
		String ne_no = request.getParameter("ne_no");
		String car_number = request.getParameter("car_number");
		String nextPageType = request.getParameter("nextPageType");
		String isQueryChildren = request.getParameter("isQueryChildren");
		
		map.put("user_id", user_id);
		map.put("hierarchy", hierarchy);
		map.put("favorite_id", favorite_id);
		map.put("car_id", car_id);

		if ("search".equals(nextPageType)) {
			map.put("company_name", company_name);
			map.put("ne_no", ne_no);
			map.put("car_number", car_number);
		} else {
			if(isQueryChildren.equalsIgnoreCase("1")){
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
	
 
	private Map<String, String> getFavoriteParaMap(){
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		
		Object userNameobj = session.getAttribute("username");
		Object userIdobj = session.getAttribute("userId");
		Object hierarchyobj = session.getAttribute("hierarchy"); 

		String username = userNameobj != null ? userNameobj.toString() : "-1";
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";

		String favorite_id = request.getParameter("favorite_id");
		String favorite_name = request.getParameter("favorite_name");
		String isSystem = request.getParameter("isSystem");
		String isCompany = request.getParameter("isCompany");
		String isDefault = request.getParameter("isDefault");
		String isVisible = request.getParameter("isVisible");
		String remark = request.getParameter("remark");
		
		map.put("favorite_id", favorite_id);
		map.put("favorite_name", favorite_name);
		map.put("user_id", user_id);
		map.put("hierarchy", hierarchy);
		map.put("isSystem", isSystem);
		map.put("isCompany", isCompany);
		map.put("isDefault", isDefault);
		map.put("isVisible", isVisible);
		map.put("remark", remark);
		map.put("create_user", username);
		map.put("create_time", DateUtil.getCurrentTime());
		
		return map;
	}
	
	
	/**
	 * 
	 */
	public void findCarInfo() {
		Map<String, String> map = getQueryCarNeMap();
		List<Map<String, Object>> list = service.findCarBySearch(map);
		this.returnObjectToJSONArray(list);
	}
	
	
	/**
	 * 终端
	 */
	public void findNeInfo() {
		Map<String, String> map = getQueryCarNeMap();
		
		//Integer cnt = service.serviceCnt(map);
		List<Map<String, Object>> list = service.findNeBySearch(map);
		//this.returnJsonData(list, cnt);
		this.returnObjectToJSONArray(list);
	}
	

	public void addFavorite() {
		Map<String, String> map = getFavoriteParaMap();
		
		Map<String, String> msg = service.addFavorite(map);
		if(! msg.get("errorcode").equals("-1")){
			this.returnSuccess(Common.SUCCESS,"car_id:" + msg.get("errorcode"));
		} else {
			this.returnFailur(Common.FAILURE);
		}
 
	}

	/**
	 * 
	 */
	public void updateFavorite() {
		Map<String, String> map = getFavoriteParaMap();

		Map<String, String> msg = service.updateFavorite(map);
		if(msg.get("errorcode").equals("0")){
			this.returnSuccess(Common.SUCCESS);
		} else {
			this.returnFailur(Common.FAILURE);
		}
 
	}

	/**
	 * 根据终端id删除
	 */
	public void deleteFavorite() {
		Map<String, String> map = getFavoriteParaMap();
		String msg = service.deleteFavorite(map);
		
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
	
	
	public void addCartoFavorite() {
		Map<String, String> map = getFavoriteParaMap();
		HttpServletRequest request = this.getHttpServletRequest();
		String car_ids = request.getParameter("car_ids");
 
		map.put("car_ids", car_ids);
 
		String msg = service.addCartoFavorite(map);
		
		if (Common.SUCCESS.equals(msg)) {
			this.returnSuccess(msg);
		} else {
			this.returnFailur(msg);
		}
	}
 
	public void deleteCarsFromFavorite() {
		
		Map<String, String> map = getFavoriteParaMap();
		HttpServletRequest request = this.getHttpServletRequest();
		String car_ids = request.getParameter("car_ids");
		String favorite_car_ids = request.getParameter("favorite_car_ids");
		map.put("car_ids", car_ids);
		map.put("favorite_car_ids", favorite_car_ids);
		
		String msg = service.deleteCarsFromFavorite(map);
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
 
		Map<String, String>  map = getFavoriteParaMap();

		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");

		String ne_no = request.getParameter("ne_no");
		String device_status = request.getParameter("device_status");
		String owner_company = request.getParameter("owner_company");
		String owner = request.getParameter("owner");
		String mount_user = request.getParameter("mount_user");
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
			else{
				map.put("company_id", StringUtils.isNotBlank(company_id) ? new String(company_id.getBytes("iso-8859-1"),"UTF-8") : "");
			}
			
			map.put("company_name", StringUtils.isNotBlank(company_name) ? new String(company_name.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? new String(ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner_company", StringUtils.isNotBlank(owner_company) ? new String(owner_company.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner", StringUtils.isNotBlank(owner) ? new String(owner.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("mount_user", StringUtils.isNotBlank(mount_user) ? new String(mount_user.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("offlinetime", StringUtils.isNotBlank(offlinetime) ? new String(offlinetime.getBytes("iso-8859-1"),"UTF-8") : "");
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		map.put("device_status", device_status);

		
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = service.exportExcelFavoriteCar(map);
		
		String[] columnNames = {"车ID","收藏夹","编号","所属企业","地理位置",
								"定位时间","离线时间(天)","启停状态","启停时间(分)","定位方式",
								"设备状态","机主单位","车类型","发动机编号","车架号",
								"机主","机主电话","机主地址","创建人","创建时间"};
		Integer[] columnWidths = {2000,3500,3500,6000,9000,
								  4800,3000,3000,3000,3000,
								  3000,4000,3000,3000,3000,
								  3000,3000,4000,2000,4800};
		String[] columnFields = {"car_id","favorite_name","car_number","company_name","geographical_address",
								"device_locate_time","offline_time","move_status","stop_time","locate_way",
								"device_status","owner_company","car_model","motor_type","motor_number","owner",
								"owner_tel","owner_address","create_user","create_time"};				
 
		//String[] mergeFields ={"car_id","car_number","favorite_name"};
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, columnNames, columnFields, mergeFields, hiddenFields, 4, 1, "列表", "信息");
		this.returnExcel(workBook,"信息");
//		this.returnExcel(nelist, columnNames, columnFields,mergeFields, hiddenFields,
//				4, 1, "信息", "列表", "信息");
	}
	
	
	
	/**
	 * 导出
	 * pyt 2015-12-31
	 */
	public void exportExcelNe(){
		HttpServletRequest request = this.getHttpServletRequest();
		 
		Map<String, String>  map = getFavoriteParaMap();

		String company_id = request.getParameter("company_id");
		String company_name = request.getParameter("company_name");

		String ne_no = request.getParameter("ne_no");
		String device_status = request.getParameter("device_status");
		String owner_company = request.getParameter("owner_company");
		String owner = request.getParameter("owner");
		String mount_user = request.getParameter("mount_user");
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
			else{
				map.put("company_id", StringUtils.isNotBlank(company_id) ? new String(company_id.getBytes("iso-8859-1"),"UTF-8") : "");
			}
			
			map.put("company_name", StringUtils.isNotBlank(company_name) ? new String(company_name.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("ne_no", StringUtils.isNotBlank(ne_no) ? new String(ne_no.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner_company", StringUtils.isNotBlank(owner_company) ? new String(owner_company.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("owner", StringUtils.isNotBlank(owner) ? new String(owner.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("mount_user", StringUtils.isNotBlank(mount_user) ? new String(mount_user.getBytes("iso-8859-1"),"UTF-8") : "");
			map.put("offlinetime", StringUtils.isNotBlank(offlinetime) ? new String(offlinetime.getBytes("iso-8859-1"),"UTF-8") : "");
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		map.put("device_status", device_status);
		
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		List<Map<String, Object>> nelist = service.exportExcelFavoriteNe(map);
		

		String[] columnNames = {"车ID","收藏夹","编号","终端编号","所属企业","地理位置",
								"定位时间","离线时间(天)","启停状态","启停时间(分)","定位方式","终端型号",
								"设备状态","机主单位","车类型","发动机编号","车架号",
								"机主","机主电话","机主地址","创建人","创建时间"};
		Integer[] columnWidths = {2000,3500,3500,3500,6000,9000,
								  4800,3000,3000,3000,3000,3000,
								  3000,4000,3000,3000,3000,
								  3000,3000,4000,2000,4800};
		String[] columnFields = {"car_id","favorite_name","car_number","ne_no","company_name","geographical_address",
								"device_locate_time","offline_time","move_status","stop_time","locate_way","ne_model_id",
								"device_status","owner_company","car_model","motor_type","motor_number","owner",
								"owner_tel","owner_address","create_user","create_time"};	
		
		//String[] mergeFields ={"car_id","car_number","favorite_name"};
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		HSSFWorkbook workBook = excelUtil.exportExcel(nelist, columnNames, columnFields, mergeFields, hiddenFields, 4, 1, "列表", "信息");
		this.returnExcel(workBook,"信息");
//		this.returnExcel(nelist, columnNames, columnFields,mergeFields, hiddenFields,
//				4, 1, "信息", "列表", "信息");
				
	}
	
	
	
}
