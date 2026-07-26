package com.plat.action.plat;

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

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.model.plat.EnterpriseBrainRequest;
import com.plat.service.IDeviceService;
import com.plat.service.IEnterpriseBrainService;
import com.plat.service.IOrgUserService;
import com.plat.util.ConvertUtil;
import com.plat.util.DataUtil;
import com.plat.util.DateUtil;
import com.plat.util.export.ExcelUtil;
import com.plat.util.redis.RedisUtil;
 

@Controller
@Scope(value = "prototype")
public class EnterpriseBrainAction extends BaseAction {

	private Logger logger = Logger.getLogger(EnterpriseBrainAction.class);

	@Resource
	private IEnterpriseBrainService enterpriseBrainService; 
	@Resource
	private IOrgUserService orgUserService;
	@Resource
	private ExcelUtil excelUtil;
	@Resource
	private IDeviceService deviceService;
	@Resource
	private RedisUtil redisUtil;
	
	
	public void updateEbStatus(){
		try {
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session =request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			String enterpriseBrain_status = request.getParameter("enterpriseBrain_status");
			String company_id = request.getParameter("company_id");
			Map<String,String> map = new HashMap<String,String>();
			map.put("is_auto_create_cc", enterpriseBrain_status);
			map.put("is_customer_statis", enterpriseBrain_status);
			map.put("company_id", company_id);
			map.put("update_by", create_by);
			map.put("update_date", DateUtil.getCurrentDate());
			String msg = orgUserService.updateOrgInfo(map);
			this.returnSuccess(msg);
		} catch (Exception e) {
			this.returnFailur("更新失败："+e.getMessage());
			logger.error("更新失败：",e);
		}
	}
	

	public void delEnterpriseBrainConfig(){
		try {
			List<EnterpriseBrainRequest> ebList = new ArrayList<EnterpriseBrainRequest>();
			HttpServletRequest request = this.getHttpServletRequest();
			HttpSession session =request.getSession();
			Object hierarchyobj = session.getAttribute("hierarchy");
			String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			Date create_date=new Date();
			String ebq_ids = request.getParameter("ebq_ids");
			logger.info(ebq_ids);
			int del =enterpriseBrainService.delEnterpriseBrainConfig(ebq_ids);
			
			
			this.returnSuccess("删除成功");
		} catch (Exception e) {
			this.returnFailur("生成失败："+e.getMessage());
			logger.error("生成文件失败：",e);
		}
	}
	
	public void getEbSearchKey(){
		try {
			List<EnterpriseBrainRequest> ebList = getSearchKey();
			int flag = enterpriseBrainService.insertEnterpriseBrainRequest(ebList);
			this.returnSuccess("提交成功");
		} catch (Exception e) {
			this.returnFailur("生成失败："+e.getMessage());
			logger.error("生成文件失败：",e);
		}
	}
	
	private List<EnterpriseBrainRequest> getSearchKey() throws Exception{
		List<EnterpriseBrainRequest> ebList = new ArrayList<EnterpriseBrainRequest>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String create_by = userIdobj != null ? userIdobj.toString() : "-1";
		Date create_date=new Date();
		//发放对象类型：1：组织  2：设备
		String scope_type = request.getParameter("ne_scope_type");
		String company_id = request.getParameter("company_id");
		String neNos ="";
		String select_hierarchy ="";
		if(StringUtils.isNotBlank(scope_type)&&scope_type.equals("2")) {//如果新增的是设备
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
				neIdList.add(ne.get("ne_no").toString());
			}
			neNos =ConvertUtil.transListToString(neIdList);
		}else{
			scope_type="1";//补默认值
			if(StringUtils.isBlank(company_id)) {
				throw new Exception("未选择组织范围");
			}
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			}else{
				throw new Exception("所选择组织不存在。");
			}
		}
		String granularity_scopeStr = request.getParameter("granularity_scope");//粒度
		if(StringUtils.isNotBlank(granularity_scopeStr)){//不为空
			Integer granularity_scope = Integer.valueOf(granularity_scopeStr);
			if(2==granularity_scope){
				String start =request.getParameter("start_time_month");
				String end = request.getParameter("end_time_month");
				if(StringUtils.isBlank(start)){
					throw new Exception("没有选择时间");
				}
				if(StringUtils.isBlank(end)){
					end = DateUtil.getCurrentMonth();
				}
				List<String> moList = DateUtil.getMonthBetween(start, end,DateUtil.DATE_FORMAT_2);
				for(String month:moList){
					String search_key = DataUtil.getRandomChar();
					EnterpriseBrainRequest eb = new EnterpriseBrainRequest(granularity_scope,company_id,hierarchy,select_hierarchy,month,month
							,neNos,scope_type,create_by,create_date,search_key);
//					redisUtil.set(Common.REDIS_EB_KEY_NAME+search_key, eb);
					ebList.add(eb);
				}
			}else if(3==granularity_scope){
				String year = request.getParameter("start_time_quarter");
				String quarter = request.getParameter("end_time_quarter");
				if(StringUtils.isBlank(year)|| StringUtils.isBlank(quarter)){
					throw new Exception("没有选择时间");
				}
				int qu = Integer.valueOf(quarter);
				String start =year+"-"+ConvertUtil.zeroize((3*qu-2), 2);
				String end = year+"-"+ConvertUtil.zeroize(3*qu, 2);
				String search_key = DataUtil.getRandomChar();
				EnterpriseBrainRequest eb = new EnterpriseBrainRequest(granularity_scope,company_id,hierarchy,select_hierarchy,start,end
						,neNos,scope_type,create_by,create_date,search_key);
				ebList.add(eb);
				logger.info(eb);
			}else if(4==granularity_scope){
				if(StringUtils.isBlank(request.getParameter("start_time_year"))){
					throw new Exception("没有选择时间");
				}
				String start =request.getParameter("start_time_year")+"-01";
				String end = request.getParameter("start_time_year")+"-12";
				String search_key = DataUtil.getRandomChar();
				EnterpriseBrainRequest eb = new EnterpriseBrainRequest(granularity_scope,company_id,hierarchy,select_hierarchy,start,end
						,neNos,scope_type,create_by,create_date,search_key);
				ebList.add(eb);
			}else{
				throw new Exception("不支持此查询粒度");
			}
		}else{
			throw new Exception("没有选择时间粒度");
		}
		
		
		return ebList;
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
	
	public void getEnterpriseBrainConfig() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		Map<String, String> map = new HashMap<String, String>();
		String granularity_scope = request.getParameter("granularity_scope");
		if(StringUtils.isNotBlank(granularity_scope) && !"0".equals(granularity_scope)){
			map.put("granularity_scope", granularity_scope);
		}
		//组织id
		String company_id = request.getParameter("company_id");
		Object u_companyIdobj = session.getAttribute("u_companyId");
		String u_company_id = u_companyIdobj != null ? u_companyIdobj .toString() : "-1";
		if(StringUtils.isNotBlank(company_id)){
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			Object selecthierarchyobj = companymap.get("hierarchy");
			String select_hierarchy = selecthierarchyobj != null ? selecthierarchyobj.toString() : "";
			map.put("hierarchy", select_hierarchy);
		}else{
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		}
		
		map.put("startDate", request.getParameter("starttime"));
		map.put("endDate", request.getParameter("endtime"));
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		map.put("start", start);
		map.put("limit", limit);
		List<Map<String,Object>> taskMaps = enterpriseBrainService.getEnterpriseBrainConfig(map);
		Integer cnt = enterpriseBrainService.getEnterpriseBrainConfigCnt(map); 
		this.returnJsonData(taskMaps,cnt);
	}
	
	public void findCompanyEbInfo(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		Map<String, String> map = new HashMap<String, String>();
		
		//组织id
		String company_id = request.getParameter("company_id");
		
		if(StringUtils.isNotBlank(company_id)){
			Map<String, Object> companymap = orgUserService.loadOrginfo(company_id);
			Object selecthierarchyobj = companymap.get("hierarchy");
			String select_hierarchy = selecthierarchyobj != null ? selecthierarchyobj.toString() : "";
			map.put("hierarchy", select_hierarchy);
		}else{
			
		}
		map.put("startDate", request.getParameter("starttime"));
		map.put("endDate", request.getParameter("endtime"));
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		map.put("start", start);
		map.put("limit", limit);
		List<Map<String,Object>> taskMaps = enterpriseBrainService.getEnterpriseBrainConfig(map);
		Integer cnt = enterpriseBrainService.getEnterpriseBrainConfigCnt(map); 
		this.returnJsonData(taskMaps,cnt);
	}
	
	
}
