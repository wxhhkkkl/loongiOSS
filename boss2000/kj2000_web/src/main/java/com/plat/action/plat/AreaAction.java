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
import com.plat.model.plat.PlatArea;
//import com.plat.model.plat.Area;
import com.plat.service.plat.AreaService;
import com.plat.util.DateUtil;

/**
 * 枚举action
 */
@Controller
@Scope("prototype")
public class AreaAction extends BaseAction {
	private Logger logger = Logger.getLogger(AreaAction.class);
	@Resource
	private AreaService areaService;

	/**
	 * 区域供应商树
	 */
	public void loadAreasTree(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId"); 
			Object u_companyIdobj = session.getAttribute("u_companyId");
			//用户id
			String user_id = userIdobj != null ? userIdobj.toString() : "-1";
			
			//用户所属公司
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			//选中的区域节点id
			String area_id = request.getParameter("area_id");
			Map<String,String> map = new HashMap<String, String>();
			map.put("area_id", area_id);
			String tree_search = request.getParameter("tree_search");
			List<Map<String, Object>> treelist =  new ArrayList<Map<String, Object>>();
			map.put("company_id", u_company_id);
//			if("search".equals(tree_search)){
//				String area_name = request.getParameter("area_name");
//				map.put("area_name", area_name);
//				treelist = areaService.searchAreaTree(map);
//			}else if("root".equals(area_id)){//加载根节点
				 treelist = areaService.loadAreaTreeRoot(u_company_id);
//			}else{//根据点击的节点，加载节点下的子节点
//				map.put("company_id", u_company_id);
//				String area_type = request.getParameter("area_type");
//				if(StringUtils.isBlank(area_type)){
//					if(area_id.length()==2){
//						area_type="1";
//					}else if(area_id.length()==4){
//						area_type="2";
//					}else if(area_id.length()==6){
//						area_type="3";
//					}
//				}
//				map.put("area_type", area_type);
//				treelist = areaService.loadAreaTree(map);
//			}
			this.returnObjectToJSONArray(treelist);
	}
	/**
	 * 区域供应商树-带复选框
	 * 
	 */
	public void loadAreasTreeWithCheck(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId"); 
			Object u_companyIdobj = session.getAttribute("u_companyId");
			//用户id
			String user_id = userIdobj != null ? userIdobj.toString() : "-1";
			//用户所属公司
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			//选中的区域节点id
			String company_id = request.getParameter("company_id");
			//加载的区域
			List<Map<String, Object>> u_treelist  = areaService.loadAreasTreeWithCheck(u_company_id,company_id);
			//已经被选中的区域
//			List<Map<String, String>> treelist  = areaService.loadAreaTreeRoot(company_id);
//			//添加check状态
//			for(Map<String, String> u_area:u_treelist){
//				String u_id=u_area.get("id");
//				u_area.put("checked", "false");  //先设定为false
//				for(Map<String, String> area:treelist){
//					String id = area.get("id");
//					if(id.equals(u_id)){
//						u_area.put("checked", "true");
//					}
//				}
//			}

			this.returnObjectToJSONArray(u_treelist);
	}
	/**
	 * 区域供应商树-带复选框
	 * 
	 * 只能查询到市
	 */
	public void loadAreasTreeWithoutRegionWithCheck(){
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session = request.getSession();
			Object userIdobj = session.getAttribute("userId"); 
			Object u_companyIdobj = session.getAttribute("u_companyId");
			//用户id
			String user_id = userIdobj != null ? userIdobj.toString() : "-1";
			//用户所属公司
			String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
			//选中的区域节点id
			String company_id = request.getParameter("company_id");
			//加载的区域
			List<Map<String, Object>> u_treelist  = areaService.loadAreasTreeWithoutRegionWithCheck(u_company_id,company_id);
			this.returnObjectToJSONArray(u_treelist);
	}
	public void findAreas() {
		List<PlatArea> treelist =  new ArrayList<PlatArea>();
		treelist = areaService.findAllAreas();
		this.returnJsonDataNoCount(treelist);
	}
	
	public void updateCompanyArea(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userIdobj = session.getAttribute("userId"); 
		Object u_companyIdobj = session.getAttribute("u_companyId");
		//用户id
		String user_id = userIdobj != null ? userIdobj.toString() : "-1";
		//用户名
		Object userNameobj = session.getAttribute("userName"); 
		String userName = userNameobj!=null?userNameobj.toString():"";
		//用户所属公司
		String u_company_id = u_companyIdobj != null ? u_companyIdobj.toString() : "-1";
		//选中的区域节点id
		String company_id = request.getParameter("company_id");
		String areaIds = request.getParameter("areaIds");
		List<Map<String,String>> companyAreaList = new ArrayList<Map<String,String>>();
		if(StringUtils.isNotBlank(areaIds)){
			
			String[] areasArr = areaIds.split(",");
			for(String areaId:areasArr){
				if(StringUtils.isBlank(areaId)){
					continue;
				}
				areaId = areaId.trim();
				int length = areaId.length();
				String areaType="";
				if(length==2){
					 areaType="1";
				}else if(length==4){
					 areaType="2";
				}
				else if(length==6){
					 areaType="3";
				}
				Map<String,String> map = new HashMap<String,String>();
				map.put("company_id", company_id);
				map.put("create_by", user_id);
				map.put("create_user", userName);
				map.put("create_time", DateUtil.getCurrentTime());
				map.put("area_id", areaId);
				map.put("area_type", areaType);
				companyAreaList.add(map);
			}
					
		}
		String msg = areaService.updateCompanyArea(companyAreaList,company_id);
		this.returnSuccess(msg) ;
	}

}
