package com.plat.action.plat;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import net.sf.json.JSONObject;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.apache.struts2.interceptor.validation.SkipValidation;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.model.plat.PlatUser;
import com.plat.model.plat.PlatUserResource;
import com.plat.service.IOrgUserService;
import com.plat.service.plat.PlatUserResourceService;
import com.plat.service.plat.PlatUserService;
import com.plat.util.CipherUtil;
import com.plat.util.CipherUtil.EncryptionException;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;
import com.plat.util.DateUtil;
import com.plat.util.FileUtil;
@Controller
@Scope(value="prototype")
public class OrgUserAction  extends BaseAction{

	private Logger logger = Logger.getLogger(OrgUserAction.class);
	@Resource
	private IOrgUserService orgUserservice;
	@Resource
	private PlatUserResourceService platUserResourceService;
	@Resource
	private PlatUserService platUserService;
	
	private File upload;
	private String uploadContentType;
	private String uploadFileName; // fileName 前面必須和uplaod一致,不然找不到文件
	
	private File add_saas_logo;
	private String add_saas_logoFileName;
	
	private File add_welcome_img;
	private String add_welcome_imgFileName;
	private File upload_saas_logo;
	private String upload_saas_logoFileName;
	private File upload_welcome_img;
	private String upload_welcome_imgFileName;
	
	public File getAdd_saas_logo() {
		return add_saas_logo;
	}

	public void setAdd_saas_logo(File add_saas_logo) {
		this.add_saas_logo = add_saas_logo;
	}
	public File getAdd_welcome_img() {
		if(StringUtils.isNotBlank(add_welcome_imgFileName)){
			File file = new File(add_welcome_imgFileName);
			try {
				FileUtils.copyFile(add_welcome_img, file);
			} catch (IOException e) {
				logger.error("",e);
			}
			if(file.exists()){
				return file;
			}
		}
		return add_welcome_img;
	}

	public void setAdd_welcome_img(File add_welcome_img) {
		this.add_welcome_img = add_welcome_img;
	}
	public File getUpload_saas_logo() {
		if(StringUtils.isNotBlank(upload_saas_logoFileName)){
			File file = new File(upload_saas_logoFileName);
			try {
				FileUtils.copyFile(upload_saas_logo, file);
			} catch (IOException e) {
				logger.error("",e);
			}
			if(file.exists()){
				return file;
			}
		}
		return upload_saas_logo;
	}

	public void setUpload_saas_logo(File upload_saas_logo) {
		this.upload_saas_logo = upload_saas_logo;
	}
	public File getUpload_welcome_img() {
		if(StringUtils.isNotBlank(upload_welcome_imgFileName)){
			File file = new File(upload_welcome_imgFileName);
			try {
				FileUtils.copyFile(upload_welcome_img, file);
			} catch (IOException e) {
				logger.error("",e);
			}
			if(file.exists()){
				return file;
			}
		}
		return upload_welcome_img;
	}

	public void setUpload_welcome_img(File upload_welcome_img) {
		this.upload_welcome_img = upload_welcome_img;
	}
	

	public File getUpload() {
		if(StringUtils.isNotBlank(uploadFileName)){
			File file = new File(uploadFileName);
			try {
				FileUtils.copyFile(upload, file);
			} catch (IOException e) {
				logger.error("",e);
			}
			if(file.exists()){
				return file;
			}
		}
		return upload;
	}

	public void setUpload(File upload) {
		this.upload = upload;
	}

	public String getUploadContentType() {
		return uploadContentType;
	}

	public void setUploadContentType(String uploadContentType) {
		this.uploadContentType = uploadContentType;
	}

	public String getUploadFileName() {
		return uploadFileName;
	}

	public void setUploadFileName(String uploadFileName) {
		this.uploadFileName = uploadFileName;
	}
	

	// 上传文件的文件名

	public String getAdd_saas_logoFileName() {
		return add_saas_logoFileName;
	}

	public void setAdd_saas_logoFileName(String add_saas_logoFileName) {
		this.add_saas_logoFileName = add_saas_logoFileName;
	}

	public String getAdd_welcome_imgFileName() {
		return add_welcome_imgFileName;
	}

	public void setAdd_welcome_imgFileName(String add_welcome_imgFileName) {
		this.add_welcome_imgFileName = add_welcome_imgFileName;
	}

	public String getUpload_saas_logoFileName() {
		return upload_saas_logoFileName;
	}

	public void setUpload_saas_logoFileName(String upload_saas_logoFileName) {
		this.upload_saas_logoFileName = upload_saas_logoFileName;
	}

	public String getUpload_welcome_imgFileName() {
		return upload_welcome_imgFileName;
	}

	public void setUpload_welcome_imgFileName(String upload_welcome_imgFileName) {
		this.upload_welcome_imgFileName = upload_welcome_imgFileName;
	}

	private String getFileExp(String name) {
		int pos = name.lastIndexOf(".");

		return name.substring(pos);
	}

	private static final int BUFFER_SIZE = 16 * 1024;
	
	/**
	 * 有设备状态的组织树
	 */
	public void loadOrgDeviceStatus(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object mgrCompanyIdsObj = session.getAttribute("mgrCompanyIds");
		String mgrCompanyIds = mgrCompanyIdsObj==null?"":mgrCompanyIdsObj.toString();
		String companyId = request.getParameter("companyId");
		String tree_search = request.getParameter("tree_search");
		Object  hierarchyojb  = session.getAttribute("hierarchy");
		String hierarchy = hierarchyojb != null ? hierarchyojb.toString() : "-1";
		List<Map<String, String>> treelist =  new ArrayList<Map<String, String>>();
		Map<String,String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("mgrCompanyIds", mgrCompanyIds);
		if("search".equals(tree_search)){
			String company_name = request.getParameter("company_name");
			map.put("company_name", company_name);
			
			treelist = orgUserservice.searchOrgTreeCnt(map);
		}else {
			map.put("u_company_id", u_company_id);
			map.put("p_companyId", companyId);
			 treelist = orgUserservice.loadOrgDeviceStatus(map);
		}
		 this.returnObjectToJSONArray(treelist);
	}
	/**
	 * 搜索有设备状态的组织树
	 */
	public void searchOrgDeviceStatus(){
		HttpServletRequest request = this.getHttpServletRequest();
		String userId = request.getParameter("userId");
		String searchValue = request.getParameter("searchValue");
		List<Map<String, String>> treelist = orgUserservice.searchOrgDeviceStatus(searchValue, userId);
		this.returnJsonDataNoCount(treelist);
	}
	
	/**
	 * 用户层级企业
	 */
	public void loadOrgHierarchyCmpId(){
			  	HttpServletRequest request = this.getHttpServletRequest();
				HttpSession session = request.getSession();
				Object userIdobj = session.getAttribute("userId");
				Object u_companyIdobj = session.getAttribute("u_companyId");
				String user_id = userIdobj != null ? userIdobj.toString() : "-1";
				String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
				Object hierarchyobj = session.getAttribute("hierarchy"); 
				String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
				List<Map<String, Object>> treelist = orgUserservice.loadOrgHierarchyCmpId(hierarchy);
				this.returnJsonDataNoCount(treelist);
	}
	
	
	/**
	 * 组织树
	 */
	public void loadOrgTree(){
		  HttpServletRequest request = this.getHttpServletRequest();
		  String companyId = request.getParameter("companyId");
		  List<Map<String, String>> treelist = orgUserservice.loadOrgTree(companyId);
		 this.returnObjectToJSONArray(treelist);
	}
	
	/**
	 * 组织和
	 */
	public void loadOrgStatCarTree(){
		HttpServletRequest request = this.getHttpServletRequest();
		String companyId = request.getParameter("companyId");
		List<Map<String, String>> treelist = orgUserservice.findOrgorCarById(companyId);
		 this.returnObjectToJSONArray(treelist);
	}
	
	/**
	 * 组织和终端设备
	 */
	public void loadOrgAndNeTree(){
		long startT = new Date().getTime();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object mgrCompanyIdsObj = session.getAttribute("mgrCompanyIds");
		String mgrCompanyIds = mgrCompanyIdsObj==null?"":mgrCompanyIdsObj.toString();
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String companyId = request.getParameter("companyId");
		String tree_search = request.getParameter("tree_search");
		String company_name = request.getParameter("company_name");
		List<Map<String, String>> treelist =  new ArrayList<Map<String, String>>();
		Map<String,String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("mgrCompanyIds", mgrCompanyIds);
		map.put("company_name", company_name);
		if("search".equals(tree_search)){
			treelist = orgUserservice.searchCompayTree(map);
		}else if("root".equals(companyId)){
			map.put("u_company_id", u_company_id);
//			treelist = orgUserservice.loadOrgTreeRoot(map);
			List<Map<String, String>> list =orgUserservice.loadAllOrgTree(map);
			this.returnObjectToJSONArray(list);
			long endT = new Date().getTime();
			logger.info("查询左侧树耗时"+(endT-startT));
			return;
		}else{
			 treelist = orgUserservice.loadOrgTree(companyId);
		}
//		else{//全加载
//			List<Map<String, Object>> treelist1 = orgUserservice.loadOrgTree(map);
//			this.returnObjectToJSONArray(treelist1);
//			return;
//		}
		this.returnObjectToJSONArray(treelist);
		long endT1 = new Date().getTime();
		logger.info("查询左侧树耗时"+(endT1-startT));
	}
	
	/**
	 * 配置了企业大脑的组织结构
	 */
	public void loadEbOrgTree(){
		long startT = new Date().getTime();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object mgrCompanyIdsObj = session.getAttribute("mgrCompanyIds");
		String mgrCompanyIds = mgrCompanyIdsObj==null?"":mgrCompanyIdsObj.toString();
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String companyId = request.getParameter("companyId");
		String tree_search = request.getParameter("tree_search");
		String company_name = request.getParameter("company_name");
		List<Map<String, String>> treelist =  new ArrayList<Map<String, String>>();
		Map<String,String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("mgrCompanyIds", mgrCompanyIds);
		map.put("company_name", company_name);
		map.put("u_company_id", u_company_id);
		List<Map<String, String>> list =orgUserservice.loadEbOrgTree(map);
		this.returnObjectToJSONArray(list);
		long endT = new Date().getTime();
		logger.info("查询左侧树耗时"+(endT-startT));
		return;
	}
	
	
	
	
	
	
	/**
	 * 组织和终端设备，具有组织授权的用户，只能是总部用户，授权的组织为一级组织
	 */
	public void loadOrgAndNeTreeChecked(){
		
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		/*String user_id = userIdobj != null ? userIdobj.toString() : "-1";*/
		String user_id = request.getParameter("userId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String companyId = request.getParameter("companyId");
		String tree_search = request.getParameter("tree_search");
		
		//根据userId 查询账户下是否有子组织记录
		List<PlatUserResource> list = platUserResourceService.findResourceByUserId(user_id);
		
		
		
		List<Map<String, String>> treelist =  new ArrayList<Map<String, String>>();
		Map<String,String> map = new HashMap<String, String>();
		List<Map<String,Object>> mapoblist = new ArrayList<Map<String, Object>>();
		map.put("hierarchy", hierarchy);
		if("search".equals(tree_search)){
			String company_name = request.getParameter("company_name");
			map.put("company_name", company_name);
			treelist = orgUserservice.searchCompayTree(map);
		}
//		else if("root".equals(companyId)){
//			map.put("u_company_id", u_company_id);
//			 treelist = orgUserservice.loadOrgTreeRoot(map);
//		}
		else{
			 treelist = orgUserservice.loadOrgTree(companyId);//只会传过来 的值为0
		}
		
		for(Map<String, String> sMap : treelist){
			Map<String, Object> sMap2 = new HashMap<String, Object>();

			for(Entry<String, String> entry : sMap.entrySet()){
				sMap2.put(entry.getKey(), entry.getValue());
			}
			
			sMap2.put("checked", false);  //先设定为false
			for(PlatUserResource p:list){
				if (StringUtils.equals(p.getResourceId().trim(), sMap.get("id").trim())) {
					sMap2.put("checked", true);
					break;
				}
			}
			mapoblist.add(sMap2);
			
		}
		
		
		
//		else{//全加载
//			List<Map<String, Object>> treelist1 = orgUserservice.loadOrgTree(map);
//			this.returnObjectToJSONArray(treelist1);
//			return;
//		}
		this.returnObjectToJSONArray(mapoblist);
	}
	
	
	/**
	 * 人员信息
	 */
	public void findUserByOrgid(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String type =  request.getParameter("type");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		List<Map<String, Object>> userlist = new ArrayList<Map<String, Object>>();
		int cnt = 0;
		 if("search".equals(nextPageType)){
			 Map<String, String> orgmap = new HashMap<String, String>();
			 String  company_name = request.getParameter("company_name");
			 String realname  = request.getParameter("realname");
			 String roleId= request.getParameter("roleId");
			 orgmap.put("company_name", company_name);
			 orgmap.put("hierarchy", hierarchy);      
			 orgmap.put("roleId", roleId);
			 orgmap.put("realname", realname);
//			 orgmap.put("u_company_id",  u_company_id);
			 orgmap.put("start", start );
			 orgmap.put("limit",  limit);
			 orgmap.put("type", type);
			 cnt =  orgUserservice.searchUserCnt(orgmap);
			 userlist =  orgUserservice.searchUser(orgmap);
		 }else if("sousearch".equals(nextPageType)) {
			 Map<String, String> orgmap = new HashMap<String, String>();
			 String  company_name = request.getParameter("company_name");
			 String realname  = request.getParameter("realname");
			 orgmap.put("company_name", company_name);
			 orgmap.put("hierarchy", hierarchy);                                                  
			 orgmap.put("realname", realname);
			 orgmap.put("company_id",  u_company_id);
			 orgmap.put("start", start );
			 orgmap.put("limit",  limit);
			 orgmap.put("type", type);
			 cnt =  orgUserservice.searchUserCnt(orgmap);
			 userlist =  orgUserservice.searchUser(orgmap);
		 }else if("orgsearch".equals(nextPageType)) {
			Map<String,String> orgmap = new HashMap<String,String>();
			String realname = request.getParameter("realname");
			 String companyId = request.getParameter("companyId");
			 String username = request.getParameter("username");
			 String telephone = request.getParameter("telephone");
			String isQueryChildren = request.getParameter("isQueryChildren");
			String select_hierarchy="";
			 Map<String, Object> companymap = orgUserservice.loadOrginfo(companyId);
			 if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 }else{
				 this.returnFailur("组织不存在或已删除");
				 return;
			 }
			 if (isQueryChildren.equalsIgnoreCase("1")) {
				 orgmap.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
				}else{
					 orgmap.put("companyId", companyId);
				}
			 orgmap.put("hierarchy", hierarchy);                            
			 orgmap.put("realname", realname);
			 orgmap.put("username", username);
			 orgmap.put("telephone", telephone);
			 orgmap.put("start", start );
			 orgmap.put("limit",  limit);
			 orgmap.put("type", type);
			 userlist = orgUserservice.findUsersByOrg(orgmap);
			 cnt = orgUserservice.findUsersByOrgCnt(orgmap);
		 }else{
			 String companyId = request.getParameter("companyId");
			 Map<String,String> map = new HashMap<String, String>();
			 map.put("company_id", companyId);
			 map.put("start", start);
			 map.put("limit", limit);
			 map.put("type", type);
			 cnt = orgUserservice.findUserByOrgidCnt(map);
			 userlist = orgUserservice.findUserByOrgid(map);
		 }
		this.returnJsonData(userlist, cnt);
	}
	
	/**
	 * 根据orgid加载所有用户
	 */
	public void findAllUserByOrgId() {
		HttpServletRequest request = this.getHttpServletRequest();
		String companyId = request.getParameter("company_id");
		String type = request.getParameter("type");
		String nextPageType = request.getParameter("nextPageType");
		List<Map<String,Object>> userList = new ArrayList<Map<String,Object>>();
		if(nextPageType.equals("treeSearch")) {
			Map <String,String> orgmap = new HashMap<String,String>();
			orgmap.put("type",type);
			orgmap.put("company_id", companyId);
			userList = orgUserservice.findAllUserByOrgid(orgmap);
		}else if(nextPageType.equals("firstload")) {
			HttpSession session = request.getSession();
			Object u_companyIdobj = session.getAttribute("u_companyId");
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			Map <String,String> orgmap = new HashMap<String,String>();
			orgmap.put("type",type);
			orgmap.put("company_id", u_company_id);
			userList = orgUserservice.findAllUserByOrgid(orgmap);
		}else {
			String realName = request.getParameter("realName");
			Map <String,String> orgmap = new HashMap<String,String>();
			orgmap.put("type",type);
			orgmap.put("company_id", companyId);
			orgmap.put("realName", realName);
			userList = orgUserservice.findAllUserByOrgid(orgmap);
		}
		this.returnJsonDataNoCount(userList);
	}
	
	/**
	 * 添加用户信息
	 */
	public void addUserInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String  orgid = request.getParameter("orgid");
		String  orgname = request.getParameter("orgname");
		String  username = request.getParameter("username");
		String realname  = request.getParameter("realname");
		String password  = request.getParameter("password");
		String  roleid = request.getParameter("roleid");
		String address = request.getParameter("address");
		String useremail = request.getParameter("useremail");
		String usertel = request.getParameter("usertel");
		String remark = request.getParameter("remark");
		String type = request.getParameter("type");
		String msg = "";
		
		if(orgUserservice.isExistUsername(username)){
			Map<String, String> usermap = new HashMap<String, String>();
			try {
				CipherUtil cu = new CipherUtil();
				String pw = cu.encryptMd5Hash(password,username);
				usermap.put("password", pw);
			} catch (EncryptionException e) {
					logger.error("OrgUserAction addUserInfo is exception,", e);
					 this.returnFailur("系统内部错误");
					 return;
			}
			usermap.put("orgid", orgid);
			usermap.put("orgname", orgname);
			usermap.put("username", username);
			usermap.put("realname", realname);
			usermap.put("roleid", roleid);
			usermap.put("address", address);
			usermap.put("useremail",  useremail);
			usermap.put("usertel", usertel );
			usermap.put("creator", request.getSession().getAttribute("username")+"" );
			usermap.put("createtime", DateUtil.getCurrentTime());
			usermap.put("remark", remark );
			if(type!=null&&type!="") {
				usermap.put("type",type);

			}
			msg = orgUserservice.addUserInfo(usermap);
		}else{
			msg = "用户名已存在，添加失败！";
		}
		
		
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg) ;
		}else{
			 this.returnFailur(msg);
		}
	}
	
	
//	String userId = session.getAttribute("userId").toString();
//	String  saas_id = request.getParameter("saas_id");
//	String wx_app_id  = request.getParameter("wx_app_id");
//	String wx_app_secret  = request.getParameter("wx_app_secret");
//	String domain_name  = request.getParameter("domain_name");
//	String icp_no  = request.getParameter("icp_no");
//	String file_name  = request.getParameter("file_name");
//	String file_context  = request.getParameter("file_context");
//	String copyright  = request.getParameter("copyright");
//	String host_url  = request.getParameter("host_url");
//	String welcome_msg  = request.getParameter("welcome_msg");
//	String welcome_img  = request.getParameter("welcome_img");
//	String saas_logo  = request.getParameter("saas_logo");
//	String access_token  = request.getParameter("access_token");
//	String saas_type  = request.getParameter("saas_type");
//	String saas_name  = request.getParameter("saas_name");
//	String wx_qr_url  = request.getParameter("wx_qr_url");
//	String if_status_url  = request.getParameter("if_status_url");
//	String if_qr_url  = request.getParameter("if_qr_url");
//	String if_report_url  = request.getParameter("if_report_url");
//	String saas_tel  = request.getParameter("saas_tel");
//	String user_notice  = request.getParameter("user_notice");
//	String user_help  = request.getParameter("user_help");
//	String enable_status  = request.getParameter("enable_status");
//	String company_id = request.getParameter("company_id");
//	String status = request.getParameter("status");
//	String remark = request.getParameter("remark");
	
	/**
	 * 修改SaaS信息
	 */
	public void updSaasTenant(){
		HttpServletRequest request = this.getHttpServletRequest();
		//图片处理
		String upload_saas_logo_url = "";
		String welcome_img_url = "";

		try {
			if (add_saas_logo != null) {
				upload_saas_logo_url = FileUtil.savePic(getAdd_saas_logo());
			}
			if (add_welcome_img != null) {
				welcome_img_url = FileUtil.savePic(getAdd_welcome_img());
			}
		} catch (Exception e) {
			this.returnFailur(e.getMessage());
			logger.error(e);
			this.returnFailur("图片保存失败");
			return;
		}
		
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		Map<String, Object> usermap = new HashMap<String, Object>();
		try {
			usermap = getParameterMap(request);
		} catch (Exception e1) {
			logger.error("参数错误", e1);
		}
		String msg = "";
		if (add_saas_logo != null) {
			usermap.put("saas_logo", upload_saas_logo_url);
		}
		if (add_welcome_img != null) {
			usermap.put("welcome_img", welcome_img_url);
		}
		Object company_idObj=usermap.get("company_id");
		if(company_idObj==null || StringUtils.isBlank(company_idObj.toString())){
			this.returnFailur("缺少组织ID");
			return;
		}
		String company_id=company_idObj.toString();
		Map<String, Object> saasTenantMap = orgUserservice.findSeachTenantByPid(company_idObj.toString());
		String saas_id = "";
		if(saasTenantMap!=null){
			saas_id = saasTenantMap.get("saas_id").toString();
//			usermap.put("saas_id", saas_id);
			usermap.put("update_by", userId.toString());
			usermap.put("update_date", DateUtil.getCurrentTime());
		}else{//新增
			usermap.put("company_id", company_id);
			usermap.put("create_by", userId.toString());
			usermap.put("create_date", DateUtil.getCurrentTime());
			//默认值
			if(usermap.get("saas_logo")==null || StringUtils.isBlank(usermap.get("saas_logo").toString())){
				usermap.put("saas_logo", "http://image.jiankangzhan.com/kangjia/1/20190613/d4439b5e-6728-4015-ae1b-2bdaee37ecf3.tmp");//默认值
			}
			if(usermap.get("host_url")==null || StringUtils.isBlank(usermap.get("host_url").toString())){
				usermap.put("host_url", "http://saas.jiankangzhan.com/");//默认值
			}
			if(usermap.get("domain_name")==null || StringUtils.isBlank(usermap.get("domain_name").toString())){
				usermap.put("domain_name", "dm.jiankangzhan.com");//默认值
			}
			msg = orgUserservice.addSaasTenant(usermap);
		}
		logger.info("usermap="+ConvertUtil.map2jsonstr(usermap));
		msg = orgUserservice.updSaasTenant(usermap);
		if(msg.equals(Common.SUCCESS)){
			Object saas_type =usermap.get("saas_type");
			saasTenantMap = orgUserservice.findSeachTenantByPid(company_id);
			saas_id = saasTenantMap.get("saas_id").toString();
			//SaaS文件
			if (saas_type!=null && "1".equals(saas_type.toString())) {//普通SaaS类型
				//查询是否有记录
				int saasFileCnt = orgUserservice.selectSaasFileBySaasId(saas_id);
				if(saasFileCnt >0){
					msg = orgUserservice.updSaasVerifyFile(usermap);
				}else {
					usermap.put("sales_id", saas_id);
					usermap.put("create_by", userId);
					usermap.put("create_date", DateUtil.getCurrentTime());
					msg = orgUserservice.addSaasVerifyFile(usermap);
				}
			}else {
				//查询是否有记录
				int saasFileCnt = orgUserservice.selectSaasFileBySaasId(saas_id);
				if(saasFileCnt >0){
					usermap.put("sales_id", saas_id);
					msg = orgUserservice.delSaasVerifyFile(usermap);
				}
			}
			//智慧药师 更新用户体系
			Object reportTypeObj = usermap.get("if_report_type");
			Map<String,String> cmap =new HashMap<String,String>();
			cmap.put("company_id", company_id);
			if(reportTypeObj!=null && "5".equals(reportTypeObj.toString())){
				cmap.put("userplat_id", company_id);
			}else{
				cmap.put("userplat_id", "");
			}
			cmap.put("update_date",  DateUtil.getCurrentTime());
			cmap.put("update_by",  userId);
			msg = orgUserservice.updateOrgInfo(cmap);
			
			this.returnSuccess(msg) ;
		}else{
			this.returnFailur(msg);
		}
	}
	/**
	 * 修改SaaS状态
	 */
	public void updSaasTenantStatus(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		String  saas_id = request.getParameter("saas_id");
		String  enable_status = request.getParameter("enable_status");
		String msg = "";
		//修改前 ，需要先判断用户是否存在
		Map<String, Object> usermap = new HashMap<String, Object>();
		usermap.put("update_by", userId);
		usermap.put("saas_id", saas_id);
		usermap.put("enable_status", enable_status);
		usermap.put("update_date", DateUtil.getCurrentTime());
		msg = orgUserservice.updSaasTenant(usermap);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg) ;
		}else{
			this.returnFailur(msg);
		}
	}
	/**
	 * 修改用户信息
	 */
	public void updateUserInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String USER_NAME= (String) session.getAttribute("realname");
		
		String  orgid = request.getParameter("orgid");
		String  userid = request.getParameter("userid");
		//查询库中的用户信息
		Map<String, Object> userInfomap = orgUserservice.findUserByUID(userid);
		String hierarchy = (String) userInfomap.get("hierarchy");
		String COMPANY_ID= userInfomap.get("orgId").toString();
		String  orgname = request.getParameter("orgname");
		String realname  = request.getParameter("realname");
		String username  = request.getParameter("username");
		String  roleId = request.getParameter("roleid");
		String address = request.getParameter("address");
		String useremail = request.getParameter("useremail");
		String usertel = request.getParameter("usertel");
		String remark = request.getParameter("remark");
		String salesman_code = request.getParameter("salesman_code");
		String msg = "";
		//修改前 ，需要先判断用户是否存在
		PlatUser user = platUserService.findPlatUserById(userid);
		if(user==null){
			msg = "用户不存在，请刷新！";
			this.returnFailur(msg);
		}
		if(username!=null && orgUserservice.isExistUsername(username)){
			msg = "用户名已存在，修改失败！";
			this.returnFailur(msg);
		}
		Map<String, String> usermap = new HashMap<String, String>();
		usermap.put("orgid", orgid);
		usermap.put("userid", userid);
		usermap.put("orgname", orgname);
		if(StringUtils.isNotBlank(username)){
			usermap.put("username", username);
			usermap.put("RES_NAME", username);
		}else {
			usermap.put("RES_NAME",user.getUsername());
		}
		checkMapInfo(userInfomap, usermap,"realname",realname);
		checkMapInfo(userInfomap, usermap,"address",address);
		checkMapInfo(userInfomap, usermap,"roleId",roleId);
		checkMapInfo(userInfomap, usermap,"useremail",useremail);
		checkMapInfo(userInfomap, usermap,"usertel",usertel);
		checkMapInfo(userInfomap, usermap,"remark",remark);
		usermap.put("creator", request.getSession().getAttribute("username")+"" );
		usermap.put("createtime", DateUtil.getCurrentTime());
		usermap.put("hierarchy", hierarchy);
		usermap.put("COMPANY_ID", COMPANY_ID);
		usermap.put("USER_NAME", USER_NAME);
		usermap.put("RES_ID", userid);
		usermap.put("salesman_code", salesman_code);
		msg = orgUserservice.updateUserInfo(usermap);
		
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg) ;
		}else{
			this.returnFailur(msg);
		}
	}
	/**
	 * 更新用户管理组织授权
	 */
	public void saveUserResource(){
		String msg = "";
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		if(!"0".equals(u_company_id)){//总部用户具有权限
			msg = "没有权限，请联系管理员！";
			this.returnSuccess(msg);
		}
		String  userid = request.getParameter("userid");
		//获取关联的组织ID
		String functionIds = request.getParameter("functionIds");
		Map<String, String> usermap = new HashMap<String, String>();
		usermap.put("userid", userid);	
		usermap.put("creator", user_id);
		usermap.put("functionIds", functionIds);
		msg = platUserResourceService.saveUserResource(usermap);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg) ;
		}else{
			this.returnFailur(msg);
		}
	}
	
	/**
	 * 删除用户
	 */
	public void delUserByUId(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String USER_NAME= session.getAttribute("realname").toString();
		
		String user_id = request.getParameter("user_id");
		Map<String, Object> userInfomap = orgUserservice.findUserByUID(user_id);
		String hierarchy = (String) userInfomap.get("hierarchy");
		String COMPANY_ID= userInfomap.get("orgId").toString();
		Map<String,String> map = new HashMap<String,String>();
		map.put("user_id", user_id);
		map.put("USER_NAME", USER_NAME);
		map.put("hierarchy", hierarchy);
		map.put("COMPANY_ID", COMPANY_ID);
		String msg = orgUserservice.delUserByUId(map);
		if(Common.SUCCESS.equals(msg)){
			platUserResourceService.delUserResourceByUserId(user_id);
			platUserResourceService.delSalesmanCustomerByUserId(user_id);
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
	}
	
	/**
	 * 查询组织下的子公司
	 */
	public void findOrgByPid(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		int cnt = 0;
		List<Map<String, Object>> orglist = new ArrayList<Map<String, Object>>();
		Map<String,String> map = new HashMap<String,String>();
		if("search".equals(nextPageType)){
			String company_name = request.getParameter("company_name");
			String p_company_name = request.getParameter("p_company_name");
			String connect_user = request.getParameter("connect_user");
			map.put("u_company_id", u_company_id);
			map.put("company_name", company_name);
			map.put("p_company_name", p_company_name);
			map.put("connect_user", connect_user);
		}else{
			String companyId =request.getParameter("companyId");
			map.put("p_company_id", companyId);
		}
		map.put("hierarchy", hierarchy);
		map.put("start", start);
		map.put("limit", limit);
		cnt = orgUserservice.searchOrgInfoCnt(map);
		orglist = orgUserservice.searchOrgInfo(map);
		this.returnJsonData(orglist, cnt);
	}
	
	/**
	 * 查询saas配置
	 */
	public void findSaaSById(){
		HttpServletRequest request = this.getHttpServletRequest();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		String pcompanyId =request.getParameter("company_id");
		String enable_status =request.getParameter("enable_status");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		int cnt = 0;
		List<Map<String, Object>> orglist = new ArrayList<Map<String, Object>>();
			String company_name = request.getParameter("company_name");
			String p_company_name = request.getParameter("p_company_name");
			String connect_user = request.getParameter("connect_user");
			Map<String,String> map = new HashMap<String,String>();
			map.put("u_company_id", u_company_id);
			map.put("hierarchy", hierarchy);
			map.put("p_company_id", pcompanyId);
			map.put("enable_status", enable_status);
			map.put("company_name", company_name);
			map.put("p_company_name", p_company_name);
			map.put("connect_user", connect_user);
			map.put("start", start);
			map.put("limit", limit);
			orglist = orgUserservice.searchSaaSByIdInfo(map);
			cnt = orgUserservice.searchSaaSByIdCnt(map);
			this.returnJsonData(orglist, cnt);
	}
	
	/**
	 * 查询saas配置
	 */
	public void findSaaSByCompanyId(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String companyId =request.getParameter("company_id");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("company_id", companyId);
		List<Map<String, Object>> orglist = orgUserservice.searchSaaSByIdInfo(map);
		Map<String, Object> re = new HashMap<String, Object>();
		if (orglist.size() > 0) {
			re.put("success", true);
			re.put("data", orglist.get(0));
		} else {
			re.put("success", true);
			re.put("data",  new HashMap<String, Object>());
		}
		this.returnObjectToJSON(re);
	}
	
	
	public void updateSaaSCompanyId(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String companyId =request.getParameter("target_company_id");
		String saasId =request.getParameter("saas_id");
		Object userIdobj = session.getAttribute("userId"); 
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String, Object> saasMap = orgUserservice.findSeachTenantById(saasId);
		
		if(saasMap==null){
			this.returnFailur("未找到SaaS配置数据，saasid="+saasId);
			return;
		}
		Map<String,Object> param = new HashMap<String,Object>();
		param.put("saas_id", saasId);
		param.put("company_id", companyId);
		param.put("update_by", user_id);
		param.put("update_date", DateUtil.getCurrentTime());
		String msg = orgUserservice.updSaasTenantCompanyId(param);
		if(msg.equals(Common.SUCCESS)){
			this.returnSuccess("变更成功");
		}else{
			this.returnFailur("变更失败");
		}
		
	}
	
	
	
	/**
	 * 添加组织信息
	 */
	public void addOrgInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		String p_company_id  = request.getParameter("p_company_id");
		String p_company_name  = request.getParameter("p_company_name");
		String  company_name = request.getParameter("company_name");
		String  company_address = request.getParameter("company_address");
		String  company_logo = request.getParameter("company_logo");
		String connect_user  = request.getParameter("connect_user");
		String domain_name = request.getParameter("domain_name");
		String  remark = request.getParameter("remark");
		String is_manage_area = request.getParameter("is_manage_area");
		String company_type = StringUtils.isBlank(request.getParameter("company_type"))?"0":request.getParameter("company_type");
		String company_code = request.getParameter("company_code");
		String insurance_company_no = request.getParameter("company_no");
		String tariff_package_id = request.getParameter("tariff_package_id");
		String device_report = request.getParameter("device_report");
		Map<String, String> orgmap = new HashMap<String, String>();
		//父组织
		Map<String, Object> pCompanyMap = orgUserservice.loadOrginfo(p_company_id);
		if (pCompanyMap !=null) {
			String company_seachcode = pCompanyMap.get("company_seachcode")==null?"":pCompanyMap.get("company_seachcode").toString();	
			orgmap.put("company_seachcode", company_seachcode );
		}else{
			String msg1 = p_company_name+",父组织未找到";
			this.returnFailur(msg1);
			return;
		}
		if(StringUtils.isNotBlank(company_code)){
			String p_hierarchy = pCompanyMap.get("hierarchy").toString();
			//,0,1,
			String two_level_hierarchy = p_hierarchy.substring(0, 5);
			Map<String,String> codeMap = new HashMap<String,String>();
			codeMap.put("company_code", company_code );
			codeMap.put("hierarchy", two_level_hierarchy );
			List<Map<String, Object>> codeCompany = orgUserservice.findCompanyByCode(codeMap);
			if(codeCompany.size()>0){
				String msg1 = company_code+",客户编码重复";
				this.returnFailur(msg1);
				return;
			}
			orgmap.put("company_code", company_code );
		}
		orgmap.put("p_company_id", p_company_id );
		orgmap.put("userId", userId);
		orgmap.put("p_company_name", p_company_name );
		orgmap.put("company_name", company_name );
		orgmap.put("company_address", company_address );
		orgmap.put("company_logo", company_logo );
		orgmap.put("connect_user",  connect_user);
		orgmap.put("domain_name",  domain_name );
		orgmap.put("default_tariff_package_id", tariff_package_id);
		orgmap.put("default_device_report",  device_report );
		//获取邀请码
		orgmap.put("insurance_company_no",  insurance_company_no);
		orgmap.put("company_type",  company_type );
		orgmap.put("remark",  remark );
		orgmap.put("is_manage_area",   is_manage_area==null?"0":is_manage_area );
		orgmap.put("create_user",  request.getSession().getAttribute("username")  + "");
		orgmap.put("create_time",  DateUtil.getCurrentTime() );
//		orgmap.put("company_logo",  "img/" + this.uploadFileName);
		
		if(StringUtils.isNotBlank(company_type)){
			if("0".equals(company_type)){//代理商
			}else{//保险
				List<String> cnoList = orgUserservice.findAllCompanyNo();
				if(!cnoList.contains(insurance_company_no)){
				}else{
					String msg1 = "邀请码重复";
					this.returnFailur(msg1);
					return;
				}
			}
		}
		String msg = orgUserservice.addOrgInfo(orgmap);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
//		Date d = new Date();
//		System.out.println("uploadFileName = " + this.uploadFileName);
		// upload -- wapps 下面的文件夹,用来存放图片
//		String toSrc = ServletActionContext.getServletContext().getRealPath("upload") + "/" + d.getTime() + getFileExp(this.uploadFileName); // 
//		String toSrc = ServletActionContext.getServletContext().getRealPath("img") + "/" + uploadFileName; // 
//		System.out.println("toFile= " + toSrc);
//		File toFile = new File(toSrc);
//		writeFile(this.upload, toFile);
	}
	
	/**
	 * 添加addSaasTenant信息
	 */
	public void addSaasTenant(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		String p_company_id  = request.getParameter("left_company_id");
		String wx_app_id  = request.getParameter("wx_app_id");
		String wx_app_secret  = request.getParameter("wx_app_secret");
		String domain_name  = request.getParameter("domain_name");
		String icp_no  = request.getParameter("icp_no");
		String file_name  = request.getParameter("file_name");
		String file_context  = request.getParameter("file_context");
		String copyright  = request.getParameter("copyright");
		String host_url  = request.getParameter("host_url");
		String welcome_msg  = request.getParameter("welcome_msg");
		String welcome_img  = request.getParameter("welcome_img");
		String saas_logo = request.getParameter("saas_logo");
		String access_token  = request.getParameter("access_token");
		String saas_type  = request.getParameter("saas_type");
		String saas_name  = request.getParameter("saas_name");
		String wx_qr_url  = request.getParameter("wx_qr_url");
		String if_status_url  = request.getParameter("if_status_url");
		String if_qr_url  = request.getParameter("if_qr_url");
		String if_report_url  = request.getParameter("if_report_url");
		String saas_tel  = request.getParameter("saas_tel");
		String user_notice  = request.getParameter("user_notice");
		String user_help  = request.getParameter("user_help");
		String enable_status  = request.getParameter("enable_status");
		String remark  = request.getParameter("remark");
		String status  = request.getParameter("status");
		Map<String, Object> orgmap = new HashMap<String, Object>();
		orgmap.put("p_company_id", p_company_id);
		Map<String, Object> tenantMap = orgUserservice.findSeachTenantByPid(p_company_id);
		if (tenantMap !=null) {
			String msgs = "该组织已配置SaaS!";
			this.returnFailur(msgs);
		}else{
		String add_saas_logo_url="";
		String add_welcome_img_url="";
		try {
			add_welcome_img_url = FileUtil.savePic(getAdd_welcome_img());
			add_saas_logo_url = FileUtil.savePic(getAdd_saas_logo());
		} catch (Exception e) {
			this.returnFailur(e.getMessage());
			logger.error(e);
			return;
		}
		orgmap.put("company_id", p_company_id );//comid
		orgmap.put("create_by", userId);
		orgmap.put("wx_app_id", wx_app_id);
		orgmap.put("wx_app_secret", wx_app_secret);
		orgmap.put("domain_name", domain_name);
		orgmap.put("icp_no", icp_no);
		orgmap.put("file_name", file_name);
		orgmap.put("file_context", file_context);
		orgmap.put("copyright", copyright);
		orgmap.put("host_url", host_url);
		orgmap.put("welcome_msg", welcome_msg);
		orgmap.put("welcome_img", add_welcome_img_url);
		if(add_saas_logo_url!=""&&add_saas_logo_url!=null){
			orgmap.put("saas_logo", add_saas_logo_url);
		}else {
			orgmap.put("saas_logo", saas_logo);
		}
		orgmap.put("access_token", access_token);
		orgmap.put("saas_type", saas_type);
		orgmap.put("saas_name", saas_name);
		orgmap.put("wx_qr_url", wx_qr_url);
		orgmap.put("if_status_url", if_status_url);
		orgmap.put("if_qr_url", if_qr_url);
		orgmap.put("if_report_url", if_report_url);
		orgmap.put("saas_tel", saas_tel);
		orgmap.put("user_notice", user_notice);
		orgmap.put("user_help", user_help);
		orgmap.put("enable_status", enable_status);
		if(StringUtils.isNotBlank(status)){
			orgmap.put("status", status);
		}else{
			orgmap.put("status", null);
		}
		orgmap.put("remark", remark);
		orgmap.put("create_date",  DateUtil.getCurrentTime() );
			String msg = orgUserservice.addSaasTenant(orgmap);
			if ("1".equals(saas_type)) {
				String saasId = orgUserservice.selectSaasIdByCompanyId(p_company_id);
				orgmap.put("sales_id", saasId);
				String saasMsg = orgUserservice.addSaasVerifyFile(orgmap);
				if(Common.SUCCESS.equals(saasMsg)){
				}else{
					this.returnFailur(saasMsg);
				}
			}
			if(Common.SUCCESS.equals(msg)){
				this.returnSuccess(msg);
			}else{
				this.returnFailur(msg);
			}
		}
	}
	
	private String getCompanyNo(){
		String companyNo = "";
		List<String> cnoList = orgUserservice.findAllCompanyNo();
		int company_no = 10000;
		for(int i=0;i<10000;i++){
			company_no = (int)((Math.random()*9+1)*10000);
			companyNo = String.valueOf(company_no);
			if(!cnoList.contains(companyNo)){
				if(companyNo.indexOf("4")<0){
				break;
				}
			}
		}
		return companyNo;
	}
	public void getCompanyNoJson(){
		String companyNo = "";
		List<String> cnoList = orgUserservice.findAllCompanyNo();
		int company_no = 10000;
		for(int i=0;i<10000;i++){
			company_no = (int)((Math.random()*9+1)*10000);
			companyNo = String.valueOf(company_no);
			if(!cnoList.contains(companyNo)){
				if(companyNo.indexOf("4")<0){
					break;
				}
			}
		}
		Map<String, Object> map = new HashMap<String, Object>() ;
		map.put("companyNo", companyNo);
		this.returnObjectToJSON(map);
	}
	
	/**
	 * 添加企业信息
	 */
	public void addCompanyInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		Object u_companyIdobj = session.getAttribute("u_companyId");//用户comID 添加为company_seachcode
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		String p_company_id  = request.getParameter("p_company_id");
		String p_company_name  = request.getParameter("p_company_name");
		String  company_name = request.getParameter("company_name");
		String  company_address = request.getParameter("company_address");
		String  company_logo = request.getParameter("company_logo");
		String connect_user  = request.getParameter("connect_user");
		String domain_name = request.getParameter("domain_name");
		String  company_code =   request.getParameter("company_code");
		String  remark = request.getParameter("remark");
		Map<String, String> orgmap = new HashMap<String, String>();
		orgmap.put("p_company_id", p_company_id );
		orgmap.put("userId", userId);
		orgmap.put("p_company_name", p_company_name );
		orgmap.put("company_name", company_name );
		orgmap.put("company_code", company_code );
		orgmap.put("company_address", company_address );
		orgmap.put("connect_user",  connect_user);
		orgmap.put("domain_name",  domain_name );
		orgmap.put("company_type",  "2" );
		orgmap.put("remark",  remark );
		orgmap.put("create_user",  request.getSession().getAttribute("username")  + "");
		orgmap.put("create_time",  DateUtil.getCurrentTime() );
		String msg = orgUserservice.addCompanyInfo(orgmap);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
		
	}
	
	
	/**
	 * 修改组织信息
	 */
	public void updateOrgInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		String company_id  = request.getParameter("company_id");
		String p_company_id  = request.getParameter("p_company_id");
		String  company_name =   request.getParameter("company_name");
		String  company_code =   request.getParameter("company_code");
		String  company_type =   request.getParameter("company_type")==null?"0":request.getParameter("company_type");
		String  company_address = request.getParameter("company_address");
		String  company_logo = request.getParameter("company_logo");
		String connect_user  = request.getParameter("connect_user");
		String insurance_company_no = request.getParameter("insurance_company_no");
		String domain_name = request.getParameter("domain_name");
		String  remark = request.getParameter("remark");
		String is_manage_area = request.getParameter("is_manage_area");
		
		if(StringUtils.isBlank(company_id)){
			String msg1 = "组织信息缺失";
			this.returnFailur(msg1);
			return;
		}
		Map<String,Object> company = orgUserservice.loadOrginfo(company_id);
		
		
		
		Map<String, String> orgmap = new HashMap<String, String>();
		orgmap.put("company_id", company_id );
		orgmap.put("p_company_id", p_company_id );
		orgmap.put("insurance_company_no", insurance_company_no );
		orgmap.put("company_name", company_name );
		orgmap.put("company_code", company_code );
		orgmap.put("company_type", company_type );
		orgmap.put("company_address", company_address );
//		orgmap.put("company_logo", company_logo );
		orgmap.put("connect_user",  connect_user);
		orgmap.put("domain_name",  domain_name );
		orgmap.put("remark",  remark );
		orgmap.put("update_by", userId);
		orgmap.put("update_date", DateUtil.getCurrentTime());
		orgmap.put("is_manage_area",  is_manage_area==null?"0":is_manage_area );
		orgmap.put("create_user",  request.getSession().getAttribute("username")  + "");
		orgmap.put("create_time",  DateUtil.getCurrentTime() );
		String tariff_package_id = request.getParameter("default_tariff_package_id");
		String device_report = request.getParameter("default_device_report");
		if(StringUtils.isNotBlank(tariff_package_id)){
			orgmap.put("default_tariff_package_id", tariff_package_id);
		}
		if(StringUtils.isNotBlank(device_report)){
			orgmap.put("default_device_report",  device_report );
		}
		if(!"0".equals(company_type)){//保险
			if(StringUtils.isBlank(insurance_company_no)){
				String msg1 = "邀请码不能为空";
				this.returnFailur(msg1);
				return;
			}
			String oldInsuranceCompanyNo = company.get("insurance_company_no")==null?"":company.get("insurance_company_no").toString();
			if(!oldInsuranceCompanyNo.equals(insurance_company_no)){
				List<String> cnoList = orgUserservice.findAllCompanyNo();
				if(cnoList.contains(insurance_company_no)){
					String msg1 = "邀请码重复,请重新填写一个邀请码";
					this.returnFailur(msg1);
					return;
				}
			}
		}else{
			orgmap.put("insurance_company_no", "" );
		}
		String oldCompanyCode = company.get("company_code")==null ?"":company.get("company_code").toString();
		if(StringUtils.isNotBlank(company_code) && !oldCompanyCode.equals(company_code)){
			
			String hierarchy = company.get("hierarchy").toString();
			//,0,1,
			String two_level_hierarchy = hierarchy.substring(0, 5);
			Map<String,String> codeMap = new HashMap<String,String>();
			codeMap.put("company_code", company_code );
			codeMap.put("hierarchy", two_level_hierarchy );
			List<Map<String, Object>> codeCompany = new ArrayList<Map<String, Object>>();
			try {
				codeCompany = orgUserservice.findCompanyByCode(codeMap);
			} catch (Exception e) {
				logger.error("",e);
			}
			if(codeCompany.size()>0){
				String msg1 = company_code+",客户编码重复";
				this.returnFailur(msg1);
				return;
			}
			orgmap.put("company_code", company_code );
		}
		
		
//		orgmap.put("company_logo",  this.uploadFileName);
		String msg = orgUserservice.updateOrgInfo(orgmap);
//		if(this.uploadFileName != null){
//			Date d = new Date();
//			System.out.println("uploadFileName = " + this.uploadFileName);
//			// upload -- wapps 下面的文件夹,用来存放图片
//			String toSrc = ServletActionContext.getServletContext().getRealPath("img") + "/" + uploadFileName; // 
//			System.out.println("toFile= " + toSrc);
//			File toFile = new File(toSrc);
//			writeFile(this.upload, toFile);
//		}
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}
	}
	
	/**
	 * 删除组织
	 */
	public void deleteOrgInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		Map<String,String> map = new HashMap<String,String>();
		map.put("update_by", userId);
		String company_id  = request.getParameter("company_id");
		map.put("company_id", company_id);
		map.put("update_date", DateUtil.getCurrentTime());
		String msg = orgUserservice.delCompanyById(map);
		if(Common.SUCCESS.equals(msg)){
			platUserResourceService.delUserResourceByResourceId(company_id);
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}  
	}
	/**
	 * 删除SaaS
	 */
	public void deleteSaaSById(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String userId = session.getAttribute("userId").toString();
		Map<String,Object> map = new HashMap<String,Object>();
		String saas_id  = request.getParameter("saas_id");
		map.put("saas_id", saas_id);
		map.put("sales_id", saas_id);
		String msg = orgUserservice.deleteSaaSById(map);
		if(Common.SUCCESS.equals(msg)){
			this.returnSuccess(msg);
		}else{
			this.returnFailur(msg);
		}  
	}
	//加载是否为组织
	public void selectOrgis(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id  = request.getParameter("company_id");
		List<Map<String, Object>> orglist = new ArrayList<Map<String, Object>>();
			Map<String,String> map = new HashMap<String,String>();
			map.put("company_id", company_id);
			orglist = orgUserservice.selectOrgis(map);
			System.out.println(orglist);
		this.returnJsonDataNoCount(orglist);
		System.out.println(orglist);
		
	}
	 
	public void loadOrginfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id  = request.getParameter("company_id");
		Map<String, Object> companymap = orgUserservice.loadOrginfo(company_id);
		JSONObject jsondata = new JSONObject();
		if(companymap != null && companymap.size() > 0){
			jsondata = JSONObject.fromObject(companymap);
		}
		this.returnObjectToJSON(jsondata.toString());
	}
	
	
	/**  
	 * 加载角色信息
	 */
	public void findRoleInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId");
		String userId = userIdobj != null ? userIdobj.toString()  : "-1";
		String orgId = orgUserservice.findUserOrg(userId);
		if("0".equals(orgId)){
			List<Map<String,Object>>  rolelist = orgUserservice.findRoleInfo(userId);
			this.returnJsonDataNoCount(rolelist);
		}else{
			List<Map<String,Object>>  rolelist = orgUserservice.findRoleInfoOrg(userId);
			this.returnJsonDataNoCount(rolelist);
		}
		
	}
	
	public void loadUserInfo(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId");
			String userId = userIdobj != null ? userIdobj.toString()  : "-1";
			Map<String, Object> jsondata = orgUserservice.loadUserInfo(userId);
			this.returnObjectToJSON(jsondata);
	}
	
	@SkipValidation 
	public void loadHeadImg(){
		HttpServletRequest request = this.getHttpServletRequest();
		String serverName = request.getServerName();
		String logo = orgUserservice.loadHeadImg(serverName);
		this.returnObjectToJSON("{'logoPath' : '"+ logo+"'}");
		
	}
	
	
	private static void writeFile(File src, File dst) {

		System.out.println(" == 文件寫入 == ");
		try {
			InputStream in = null;
			OutputStream out = null;
			try {
				in = new BufferedInputStream(new FileInputStream(src), BUFFER_SIZE);
				out = new BufferedOutputStream(new FileOutputStream(dst), BUFFER_SIZE);
				byte[] buffer = new byte[BUFFER_SIZE];
				while (in.read(buffer) > 0) {
					out.write(buffer);
				}
			} finally {
				if (null != in) {
					in.close();
				}
				if (null != out) {
					out.close();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("写入成功！");
	}
	
	public void checkUserRole() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String,Object> map = orgUserservice.findUserInfoById(user_id);
		this.returnObjectToJSON(map);
	}
	

	public void loadCompanyInfo() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String, Object> map = orgUserservice.findCompanyInfo(user_id);
		this.returnObjectToJSON(map);
	}
	public void defaultCompany() {
		HttpServletRequest request = this.getHttpServletRequest();
		String companyId = request.getParameter("company_id");
		Map<String, Object> map = orgUserservice.finddefaultCompany(companyId);
		this.returnObjectToJSON(map);
	}
	public void loadRuleOrgTree(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		Object mgrCompanyIdsObj = session.getAttribute("mgrCompanyIds");
		String mgrCompanyIds = mgrCompanyIdsObj==null?"":mgrCompanyIdsObj.toString();
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		Object company_name_obj = request.getParameter("company_name");
		List<Map<String, String>> treelist =  new ArrayList<Map<String, String>>();
		Map<String,String> map = new HashMap<String, String>();
		map.put("hierarchy", hierarchy);
		map.put("company_id", u_company_id);
		map.put("mgrCompanyIds", mgrCompanyIds);
		if(company_name_obj!=null){
			map.put("company_name", company_name_obj.toString());
		}
		//全加载
		treelist = orgUserservice.loadRuleOrgTree(map);
		this.returnObjectToJSONArray(treelist);
	}
	
	public boolean checkMapInfo(Map<String, Object> neInfoInDb,Map<String, String> nemap,String key,String value){
		if(value==null){
			return false;
		}
		if(!neInfoInDb.containsKey(key)){//参数值为空
			if(StringUtils.isNotBlank(value)){
				nemap.put(key, value);
				return true;
			}else{
				return false;
			}
		}
		Object valueInDb = neInfoInDb.get(key);
		if(StringUtils.isBlank(value)){
			if(valueInDb==null || ((valueInDb instanceof String) && valueInDb=="")){//一致
				return false;
			}else{
				nemap.put(key, value);
				return true;
			}
		}
		if(!value.equals(String.valueOf(valueInDb))){//时间格式会有问题，需在SQL中定义好格式
			nemap.put(key, value);
			return true;
		}
		return false;
	}
	
	public void findUserRole() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String user_id = session.getAttribute("userId").toString();
		Map<String, Object> userRole = orgUserservice.findUserRole(user_id);
		this.returnObjectToJSON(userRole);
	}

	public void switchStatus(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
        String status = request.getParameter("status");
        String user_id = request.getParameter("user_id");
        Map<String,String> map = new HashMap<>();
        map.put("status",status);
        map.put("userid",user_id);
        String msg = orgUserservice.updateUserInfo(map);
        this.returnSuccess(msg);
    }
	
	/**
	 * 查询角色对应描述
	 */
	public void findRoleById() {
		String roleId = this.getHttpServletRequest().getParameter("roleId");
		Map<String, Object> memo = orgUserservice.findRoleById(roleId);
		this.returnObjectToJSON(memo);
	}
	
}
