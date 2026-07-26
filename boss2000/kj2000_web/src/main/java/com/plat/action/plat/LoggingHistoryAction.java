package com.plat.action.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.IDeviceService;

@Controller
@Scope(value="prototype")
public class LoggingHistoryAction extends BaseAction{
	
	@Resource
	private IDeviceService deviceService;
	@Resource
	private IOrgUserDao orgmgrDao;

	/**
	 * 历史设备套餐查询
	 */
	public void findLoggingHistory(){
		
		List<Map<String, Object>> loggingHis = new ArrayList<>();
		Map<String,String> map = findLoggingHistoryMap();
		loggingHis = deviceService.findLoggingHistory(map);
		//历史设备套餐分页总条数
		Integer cnt = deviceService.findLoggingHistoryCount(map);
		
		this.returnJsonData(loggingHis, cnt);
		
		
	}
	
	private Map<String,String> findLoggingHistoryMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		
		HttpSession session = request.getSession();
		Map<String, String> map = new HashMap<String, String>();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");

		String device_name = 	request.getParameter("device_name");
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
		
		map.put("start",start );
		map.put("limit",limit );
		return map;
	}
}
