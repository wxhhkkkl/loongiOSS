package com.plat.action.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.IOrgUserService;
import com.plat.service.plat.ImportFileService;
//import com.plat.model.plat.Area;

/**
 * 文件导入记录
 */
@Controller
@Scope("prototype")
public class ImportFileAction extends BaseAction {
	private Logger logger = Logger.getLogger(ImportFileAction.class);
	@Resource
	private ImportFileService importFileService;
	@Resource
	private IOrgUserService orgUserService;
	/**
	 * 
	 * 导入文件
	 */

	public void findImportFile() {

		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findImportFileMap();
		thelogin =	importFileService.findImportFile(map);
		Integer cnt = importFileService.findImportFileCnt(map);
		this.returnJsonData(thelogin, cnt);

	}
	private Map<String,String> findImportFileMap(){
		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Map<String, String> map = new HashMap<String, String>();

		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String ne_no = 	request.getParameter("ne_no");
		String file_name = 	request.getParameter("file_name");
		String operate_result = request.getParameter("operate_result");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";

		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("file_name", StringUtils.isNotBlank(file_name) ? file_name : "");
		if(StringUtils.isNotBlank(operate_result)){
			map.put("operate_result", operate_result);
		}
		map.put("start", start);
		map.put("limit",limit);
		
		return map;
	}
	
	
	/**
	 * 
	 * 导入文件详情
	 */

	public void findImportFileDetail() {
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,String> map = findImportFileDetailMap();
		thelogin =	importFileService.findImportFileDetail(map);
		Integer cnt = importFileService.findImportFileDetailCnt(map);
		this.returnJsonData(thelogin, cnt);

	}
	private Map<String,String> findImportFileDetailMap(){
		HttpServletRequest request = this.getHttpServletRequest();

		HttpSession session = request.getSession();

		Map<String, String> map = new HashMap<String, String>();
		String company_id  = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String ne_no = 	request.getParameter("ne_no");
		String operate_result = request.getParameter("operate_result");
		String starttime = 	request.getParameter("starttime");
		String endtime = 	request.getParameter("endtime");
		Object hierarchyobj = session.getAttribute("hierarchy"); 
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() : "-1";
		String import_file_id = 	request.getParameter("import_file_id");
		
		String isQueryChildren = request.getParameter("isQueryChildren");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			if (StringUtils.isNotBlank(company_id)) {
				Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
				if (companymap != null) {
					 Object selecthierarchyobj = companymap.get("hierarchy");
					 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
					 map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
				}
			}
		} else {
			map.put("company_id", company_id);
		}
		
		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("ne_no", StringUtils.isNotBlank(ne_no) ? ne_no : "");
		map.put("starttime", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endtime", StringUtils.isNotBlank(endtime) ? endtime : "");
		if(StringUtils.isNotBlank(operate_result)){
			map.put("operate_result", operate_result);
		}
		map.put("start", start);
		map.put("limit",limit);
		map.put("import_file_id",import_file_id);
		return map;
	}

}
