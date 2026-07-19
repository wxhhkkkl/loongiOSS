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
import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;
import com.plat.model.plat.PlatXTBM;
import com.plat.service.IBannerVideoService;
import com.plat.service.IDeviceService;
import com.plat.service.IOrgUserService;
import com.plat.service.IProfitService;
import com.plat.service.plat.PlatXTBMService;
import com.plat.util.Common;
import com.plat.util.DateUtil;
import com.plat.util.FileUtil;
import com.plat.util.export.ExcelUtil;

@Controller
public class BannerVideoAction extends BaseAction{

	@Resource
	private IBannerVideoService bannerVideService; 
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
		}
		
		map.put("enable_status", enable_status);
		map.put("template_name", template_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerVideService.findBannerTemplateList(map);
		count = bannerVideService.findBannerTemplateListCut(map);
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
		mapList = bannerVideService.findBannerList(map);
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
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",hierarchy);
		
		Integer count = 0;
		if(StringUtils.isNotBlank(ne_no)){//精准查询
			map.put("ne_no", ne_no);
			thelogin = bannerVideService.findBannerListByNe(map);
			count =thelogin.size();
			this.returnJsonData(thelogin,count);
			return;
		}
		
		map.put("enable_status", enable_status);
		map.put("banner_name", banner_name);
		map.put("start", start);
		map.put("limit", limit);
		thelogin = bannerVideService.findBannerList(map);
		count = bannerVideService.findBannerListCut(map);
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
		mapList = bannerVideService.findBannerList(map);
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
		thelogin = bannerVideService.findBannerRelation(map);
		Integer count = bannerVideService.findBannerRelationCut(map);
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
		mapList = bannerVideService.findBannerRelation(map);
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
	 * banner视频新增
	 */
	public void addBannerMag(){
		
		try {	
			Map<String, String> map = getAddBannerVideoMap();
			String msg = bannerVideService.addBannerMag(map);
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

	private Map<String, String> getAddBannerVideoMap() {
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		String remark = request.getParameter("remark");
		String banner_type = request.getParameter("banner_type");
		String banner_title = request.getParameter("banner_title");
		String banner_name = request.getParameter("banner_name");
		String banner_url = request.getParameter("banner_url");
		String banner_video = request.getParameter("banner_video");
		String banner_detail =request.getParameter("banner_detail"); //广告描述
		String enable_status =  request.getParameter("enable_status"); //广告状态
		String banner_id = request.getParameter("banner_id");
		if(StringUtils.isNotBlank(banner_id)){//修改
			map.put("banner_id", banner_id);
			map.put("update_user", create_by);
			map.put("update_time", DateUtil.getCurrentTime());
		}else{
			map.put("create_user", create_by);
			map.put("create_time", DateUtil.getCurrentTime());
		}
		//图片处理
		String scene_main_img_url="";
		try {
			scene_main_img_url = FileUtil.savePic(getScene_main_img());
		} catch (Exception e) {
			this.returnFailur(e.getMessage());
			log.error(e);
			return map;
		}
		map.put("banner_img", scene_main_img_url);
		map.put("banner_name", banner_name);
		map.put("banner_type", banner_type);
		map.put("banner_title", banner_title);
		map.put("banner_video", banner_video);
		map.put("banner_url", banner_url);
		map.put("banner_detail", banner_detail);
		map.put("enable_status", enable_status); 
		map.put("remark",remark);
		return map;
	}
	
	
	
	/**
	 * updBannerMag  修改
	 * 
	 */
	public void updBannerMag(){
		
		try {	
			Map<String, String> map = getAddBannerVideoMap();
			String msg = bannerVideService.updBannerMag(map);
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
			String msg = bannerVideService.addBannerRes(map);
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
			msg = bannerVideService.updBannerRes(map);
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
        String msg = bannerVideService.updEnableStatus(map);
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
        if("banner_video_template".equals(table)){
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
        String msg = bannerVideService.updCommonEnableStatus(map);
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
        map.put("update_user",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_time",time);
        String msg = bannerVideService.updTemplateEnableStatus(map);
        this.returnSuccess(msg);
    }
    /**
     *   状态开关 cl
     */
    public void updTemplateVideoEnableStatus(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String template_page_id = request.getParameter("template_page_id");
        String enable_status = request.getParameter("enable_status");
        Map<String,String> map = new HashMap<>();
        map.put("template_page_id",template_page_id);
        map.put("enable_status",enable_status);
        String msg = bannerVideService.updTemplatePageEnableStatus(map);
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
        String msg = bannerVideService.delBannerById(map);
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
        String msg = bannerVideService.delBannerTemplateResById(map);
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
        map.put("update_user",user_id);
        String time = DateUtil.getCurrentTime();
        map.put("update_time",time);
        String msg = bannerVideService.delBannerTemplateById(map);
        this.returnSuccess(msg);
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
			msg = bannerVideService.addBannerTemplatePage(requestMap);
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
    

	private Map<Integer, BannerPageCell> getAllBannerList() {
		List<BannerPageCell> bannerList = bannerVideService.findBanners(new HashMap<String,String>());
		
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
		List<Map<String, Object>>  btPageList = bannerVideService.getBannerTemplatePage(tmap);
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
		thelogin = bannerVideService.findBannerTemplateRes(map);
		count = bannerVideService.findBannerTemplateResCut(map);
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
			String msg = bannerVideService.addBannerTemplateRes(map);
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
	

	
	public void addBannerVideoTemplate(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		String template_name = request.getParameter("template_name");
		String reportver_id = request.getParameter("reportver_id");
		String res_id = request.getParameter("res_id");
		String enable_status = request.getParameter("enable_status");
		String create_date = DateUtil.getCurrentTime();
		//备注
		String remark = request.getParameter("remark");
		//设备id
		//发放对象类型：1：组织  2：设备
		String res_type = request.getParameter("res_type");
		String company_id = request.getParameter("company_id");
		List<Map<String,Object>> resList = new ArrayList<Map<String,Object>>();
		if(res_type.equals("2")) {//如果新增的是设备
			StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
			String a_arrNeNo = request.getParameter("a_arrNeNo");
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
					returnNos.append(ne_no+',');
				}else {
					Map<String,Object> resMap = new HashMap<String,Object>();
					resMap.put("res_id", ne.get("ne_id").toString());
					resMap.put("hierarchy", ne.get("hierarchy").toString());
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
			if(StringUtils.isBlank(company_id)) {
				super.returnFailur("添加失败,未选择组织范围。");
				return;
			}
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 Map<String,Object> resMap = new HashMap<String,Object>();
					resMap.put("res_id", company_id);
					resMap.put("hierarchy",select_hierarchy);
					resList.add(resMap);
			}else{
				super.returnFailur("添加失败,所选择组织不存在。");
				return;
			}
		}
		if(resList.size()>0){
			for(Map<String,Object> res : resList){
				res.put("template_name", template_name);
				res.put("reportver_id", reportver_id);
				res.put("res_type", res_type);
				res.put("enable_status", enable_status);
				res.put("create_user", create_by);
				res.put("create_time", create_date);
				res.put("remark", remark);
				try {	
					String msg = bannerVideService.addBannerVideoTemplate(res);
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
		}else{
			super.returnFailur("缺少信息");
		}
		
	}

	/**
	 * updBannerMag  修改
	 * 
	 */
	public void editBannerVideoTemplate(){
		
		try {	
			Map<String, String> map = getEditBannerVideoTemplate();
			String msg = bannerVideService.editBannerVideoTemplate(map);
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
	
	private Map<String, String> getEditBannerVideoTemplate() {
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		String remark = request.getParameter("remark");
		String enable_status = request.getParameter("enable_status");
		String reportver_id = request.getParameter("reportver_id");
		String template_name = request.getParameter("template_name");
		String template_id = request.getParameter("template_id");
		map.put("template_id", template_id);
		map.put("update_user", create_by);
		map.put("update_time", DateUtil.getCurrentTime());
		map.put("template_name", template_name);
		map.put("reportver_id", reportver_id);
		map.put("enable_status", enable_status); 
		map.put("remark",StringUtils.isBlank(remark)?"":remark);
		return map;
	}
	public void findBannerTemplatePage(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		String banner_id = request.getParameter("banner_id");
		String banner_name = request.getParameter("banner_name");
		String template_id = request.getParameter("template_id");
		String template_name = request.getParameter("template_name");
		String ne_no = request.getParameter("ne_no");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("template_id", template_id);
		map.put("banner_id", banner_id);
		map.put("banner_name", banner_name);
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
		thelogin = bannerVideService.findBannerTemplatePage(map);
		count = bannerVideService.findBannerTemplatePageCut(map);
		this.returnJsonData(thelogin,count);
	}	

	public void addBannerVideoTemplatePage(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		String template_id = request.getParameter("template_id");
		String banner_id = request.getParameter("banner_id");
		String banner_floor = request.getParameter("banner_floor");
		String banner_index = request.getParameter("banner_index");
		String enable_status = request.getParameter("enable_status");
		String create_date = DateUtil.getCurrentTime();
		//备注
		String remark = request.getParameter("remark");
		Map<String,Object> resMap = new HashMap<String,Object>();
		resMap.put("template_id", template_id);
		resMap.put("banner_id", banner_id);
		resMap.put("banner_floor", banner_floor);
		resMap.put("banner_index", banner_index);
		resMap.put("enable_status", enable_status);
		resMap.put("create_by", create_by);
		resMap.put("create_time", create_date);
		resMap.put("remark", remark);
		try {	
			String msg = bannerVideService.addBannerVideoTemplatePage(resMap);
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
	public void editBannerVideoTemplatePage(){
		
		try {	
			Map<String, String> map = getEditBannerVideoTemplatePage();
			String msg = bannerVideService.editBannerVideoTemplatePage(map);
			if (msg.equals(Common.SUCCESS)) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e);
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	private Map<String, String> getEditBannerVideoTemplatePage() {
		Map<String, String> map = new HashMap<String, String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		String remark = request.getParameter("remark");
		String enable_status = request.getParameter("enable_status");
		String template_page_id = request.getParameter("template_page_id");
		String banner_id = request.getParameter("banner_id");
		String template_id = request.getParameter("template_id");
		String banner_floor = request.getParameter("banner_floor");
		String banner_index = request.getParameter("banner_index");
		
		map.put("banner_floor", banner_floor);
		map.put("banner_index", banner_index);
		map.put("template_id", template_id);
		map.put("update_by", create_by);
		map.put("update_time", DateUtil.getCurrentTime());
		map.put("template_page_id", template_page_id);
		map.put("banner_id", banner_id);
		map.put("enable_status", enable_status); 
		map.put("remark",StringUtils.isBlank(remark)?"":remark);
		return map;
	}
	
	
	 
    public void delBannerTemplatePageById(){
        HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String template_page_id = request.getParameter("template_page_id");
        Map<String,String> map = new HashMap<>();
        map.put("template_page_id",template_page_id);
        String msg = bannerVideService.delBannerTemplatePageById(map);
        this.returnSuccess(msg);
    }
}
