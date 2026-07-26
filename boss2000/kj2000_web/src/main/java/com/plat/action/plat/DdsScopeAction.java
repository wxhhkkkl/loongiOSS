package com.plat.action.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.IDdsScopeService;
import com.plat.service.IDeviceService;
import com.plat.service.IOrgUserService;
import com.plat.service.plat.InspectDdsScoreService;
import com.plat.util.ConvertUtil;
import com.plat.util.DateUtil;
import com.plat.util.export.ExcelUtil;

@Controller
@Scope("prototype")
public class DdsScopeAction  extends BaseAction{

	@Resource
	private IDdsScopeService ddsScopeService; 
	@Resource
	private IOrgUserService orgUserService;
	@Resource
	private ExcelUtil excelUtil;
	@Resource
	private IDeviceService deviceService;
	@Resource
	private InspectDdsScoreService inspectDdsScoreService;
	
	private Logger logger = Logger.getLogger(DdsScopeAction.class);
	
	
	
	public void getInspectTarget() {
		try {
			Map<String,String> selectMap = new HashMap<String,String>();
			selectMap.put("inspect_level", "3");
			List<Map<String,Object>> targets = inspectDdsScoreService.getInspectTarget(selectMap);
			this.returnJsonDataNoCount(targets);
		} catch (Exception e) {
			logger.error("查询指标异常：",e);
		}
		
	}
	
	
	public void exportDdsScopeExcel(){
		Map<String, String> map = null;
		try {
			map = getExportDdsScopeMap();
			String jsonStr = ConvertUtil.map2jsonstr(map);
			map.put("query_json", jsonStr);
			map.put("process_status", "1");
			map.put("process_desc", "生成文件中");
			int flag = ddsScopeService.insertTargetReportTaskConfig(map);
			logger.info(flag);
			this.returnSuccess("开始生成文件");
		} catch (Exception e) {
			this.returnFailur("生成文件失败："+e.getMessage());
			logger.error("生成文件失败：",e);
		}
	}


	
	
	private Map<String, String> getExportDdsScopeMap() throws Exception{
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		Map<String, String> map = new HashMap<String, String>();
		map.put("create_by", create_by);
		map.put("create_date", DateUtil.getCurrentTime());
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		String table_type = request.getParameter("table_type");//统计维度
		map.put("table_type", table_type);
		String granularity_scope = request.getParameter("granularity_scope");//粒度
		if(StringUtils.isNotBlank(granularity_scope)){//不为空
			if("1".equals(granularity_scope)){
				map.put("startDate", request.getParameter("start_time_day"));
				map.put("endDate", request.getParameter("end_time_day"));
			}else{
				map.put("startDate", request.getParameter("start_time_month"));
				map.put("endDate", request.getParameter("end_time_month"));
			}
		}else{
			throw new Exception("没有选择时间粒度");
		}
		map.put("granularity_scope", granularity_scope);
		String gender = request.getParameter("gender");//性别
		if(StringUtils.isNotBlank(gender) && !"-1".equals(gender)){
			map.put("gender", gender);
		}
		
		//发放对象类型：1：组织  2：设备
		String ne_scope_type = request.getParameter("ne_scope_type");
		if(ne_scope_type.equals("2")) {//如果新增的是设备
			String a_arrNeNo = request.getParameter("a_arrNeNo");
			String[] nos = replaceSpecialStr(a_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if(nos.length == 0) {
				throw new Exception("没有选择设备范围");
			}
			List<String> neIdList = new ArrayList<String>();
			for(int i=0;i<nos.length;i++) {
				String ne_no = nos[i];
				Map<String, String> map2 = new HashMap<String, String>();
				map2.put("ne_no", ne_no);
				map2.put("hierarchy", hierarchy);
				Map<String, Object> ne = deviceService.findNeByNeNo(map2);
				if(ne==null) {
					throw new Exception(ne_no+",不存在");
				}
				neIdList.add(ne.get("ne_id").toString());
			}
			String neIds =ConvertUtil.transListToString(neIdList);
			map.put("ne_id", neIds);
		}else{
			//组织id
			String company_id = request.getParameter("company_id");
			if(StringUtils.isBlank(company_id)) {
				throw new Exception("未选择组织范围");
			}
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
				 map.put("select_hierarchy", select_hierarchy);
			}else{
				throw new Exception("所选择组织不存在。");
			}
		}
		String target_scope_type = request.getParameter("target_scope_type");
		String order_by = "0";
		map.put("order_by", order_by);
		if (target_scope_type.equals("2")) {// 如果选择指定指标
			String a_targetId = request.getParameter("a_targetId");
			if(StringUtils.isNotBlank(a_targetId)){//指定部分
				 map.put("target_id", a_targetId);
			}
		} else {
			// 组织id
			String target_scope = request.getParameter("target_scope");
			map.put("target_scope", target_scope);
			String limit = "";
			switch (target_scope) {
				case "1":
					limit = "5";
					break;
				case "2":
					limit = "10";
					break;
				case "3":
					limit = "20";
					break;
				case "4":
					limit = "50";
					break;
				default:
					break;
			}
			
			if(!"".equals(limit)){
				map.put("limit", limit);
				if(!"1".equals(table_type)){
					List<Map<String,Object>> ddsList = ddsScopeService.getDdsScope(map);
					List<String> targetIdList = new ArrayList<String>();
					if(ddsList!=null && ddsList.size()>0){
						for(int i=0;i<ddsList.size();i++){
							Map<String,Object> oneTarget = ddsList.get(i);
							targetIdList.add(oneTarget.get("target_id").toString());
						}
						 map.put("target_id", ConvertUtil.transListToString(targetIdList));
					}
					
				}
				
			}
			
			
		}
		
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
	
	public void getTargetReportTaskConfig() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		Map<String, String> map = new HashMap<String, String>();
		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		String table_type = request.getParameter("table_type");//统计维度
		map.put("table_type", table_type);
		
		//组织id
//		String company_id = request.getParameter("company_id");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		Map<String, Object> companymap = orgUserService.loadOrginfo(u_company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 String select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 map.put("select_hierarchy", select_hierarchy);
		}else{
			return;
		}
		map.put("startDate", request.getParameter("starttime"));
		map.put("endDate", request.getParameter("endtime"));
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		map.put("start", start);
		map.put("limit", limit);
		List<Map<String,Object>> taskMaps = ddsScopeService.getTargetReportTaskConfig(map);
		Integer cnt = ddsScopeService.getTargetReportTaskConfigCnt(map); 
		this.returnJsonData(taskMaps,cnt);
	}
}
