package com.plat.action.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.model.plat.PlatRoleUser;
import com.plat.service.ISpreadService;
import com.plat.service.plat.PlatRoleUserService;
import com.plat.util.Common;
import com.plat.util.DateUtil;
import com.plat.util.sys.SysProperty;

@Controller
public class SpreadAction extends BaseAction {

	
	@Resource
	private ISpreadService spreadServiceImpl;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private PlatRoleUserService platRoleUserService;
	
	public void findPromotionSpread() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String hierarchy = (String) session.getAttribute("hierarchy");
		String company_id = request.getParameter("company_id");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String batch_no = request.getParameter("batch_no");
		String user_name = request.getParameter("user_name");
		Map<String,String> serchMap = new HashMap<String,String>();
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		 if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		 }
		 if (isQueryChildren.equalsIgnoreCase("1")) {
			 serchMap.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
			}else{
				serchMap.put("company_id", company_id);
			}
		
		serchMap.put("start", start);
		serchMap.put("pageSize", limit);
		serchMap.put("batch_no", batch_no);
		serchMap.put("user_name", user_name);
		serchMap.put("hierarchy", hierarchy);
		List<Map<String,Object>> list = spreadServiceImpl.findVoucherSpread(serchMap);
		Integer count = spreadServiceImpl.findVoucherSpreadCnt(serchMap);
		this.returnJsonData(list, count);
	}
	
	public void findActivityRule() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String companyId = request.getParameter("company_id");
		Object uCompanyId = session.getAttribute("u_companyId");
		String company_id = companyId!=null?companyId:uCompanyId.toString();
		Map<String,String> searchMap = new HashMap<String, String>();
		searchMap.put("company_id",company_id);
		List<Map<String,Object>> activity = spreadServiceImpl.findAllActivityRule(searchMap);
		this.returnJsonDataNoCount(activity);
	}
	
	public void findUser() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String company_id = request.getParameter("company_id");
		String hierarchy = session.getAttribute("hierarchy").toString();
		Map<String,String> map = new HashMap<String,String>();
		map.put("company_id", company_id);
		List<Map<String,Object>> user = spreadServiceImpl.findUser(map);
		this.returnJsonDataNoCount(user);
	}
	
	public void addBatch() {
		Map<String,String> map = new HashMap<String,String>();
		String msg = addBatchByPararms(map);
		this.returnSuccess(msg);
		
	}
	
	/**
	 * <pre>addBatchAndDC(新增批次保存并导出)
	 * 创建人：LZB
	 * 创建时间：2018年11月9日 下午1:56:05
	 * 修改人：LZB
	 * 修改时间：2018年11月9日 下午1:56:05
	 * 修改备注： </pre>
	 */
	public void addBatchAndDC(){
		Map<String,String> map = new HashMap<String,String>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String userId = session.getAttribute("userId").toString();
		String activity_id = request.getParameter("activity_rule_id");
		String user_id = request.getParameter("user_id");
		String start_date = request.getParameter("start_time");
		String end_date = request.getParameter("end_time");
		String batchNum=request.getParameter("batch_no_num");
		int batchNo = spreadServiceImpl.findLastBatchNo();
		map.put("mobile", "12345678987654");
		map.put("activity_id", activity_id);
		map.put("start_date", start_date);
		map.put("end_date", end_date);
		map.put("batchNo", Integer.toString(batchNo+1));
		map.put("batch_no", batchNum);
		map.put("userId", userId);
		map.put("user_id", user_id);
		String msg = addBatchByPararms(map);
		String batchs = "";
		//判断msg 是否成功
		if (Common.SUCCESS.equals(msg)) {
			batchNo = spreadServiceImpl.findLastBatchNo();
			for (int i = 1; i <= Integer.parseInt(batchNum); i++) {
				batchs += String.valueOf(batchNo)+",";
				batchNo--;
				if (Integer.parseInt(batchNum) == i) {
					break;
				}
			}
			batchs = batchs.substring(0,batchs.length() - 1);
			//导出
			this.returnSuccess(msg);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			exportVoucherSpread(batchs);
		} else {
			this.returnFailur(msg);
		}
	}

	private String addBatchByPararms(Map<String,String> map) {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String userId = session.getAttribute("userId").toString();
		String activity_id = request.getParameter("activity_rule_id");
		String user_id = request.getParameter("user_id");
		String start_date = request.getParameter("start_time");
		String end_date = request.getParameter("end_time");
		String batch_no=request.getParameter("batch_no_num");
		int batchNo = spreadServiceImpl.findLastBatchNo();
		map.put("mobile", "12345678987654");
		map.put("activity_id", activity_id);
		map.put("start_date", start_date);
		map.put("end_date", end_date);
		map.put("batchNo", Integer.toString(batchNo+1));
		map.put("batch_no", batch_no);
		map.put("userId", userId);
		map.put("user_id", user_id);
		String msg = spreadServiceImpl.addVoucheSpread(map);
		return msg;
	};
	
	public void updateBatch() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
	
		String spread_id = request.getParameter("spread_id");
		String user_id = request.getParameter("user_id");
		Map<String,String> map = new HashMap<String,String>();
		map.put("spread_id",spread_id);
		map.put("user_id", user_id);
		String msg = spreadServiceImpl.updateVoucherSpread(map);
		this.returnSuccess(msg);
		
	};
	
	public void voucherSpreadDC() {
		HttpServletRequest request = this.getHttpServletRequest();
		String batchs = request.getParameter("batchs");
		exportVoucherSpread(batchs);
		
	}

	private void exportVoucherSpread(String batchs) {
		Map<String,String> map = new HashMap<String,String>();
		map.put("batchs", batchs);
		List<Map<String,Object>> resultMap = spreadServiceImpl.findVoucherSpreadDc(map);
		String urlPath=SysProperty.getInstance().getSpreadRul();
		for (Map<String, Object> map2 : resultMap) {
			String url = (String)map2.get("url");
			map2.put("url",urlPath+url);
		}
		String[] columnNames = {"批次号","促销员","优惠券","优惠券id","url"};

		String[] columnFields = {"batch_no","user_name","discount_name","voucher_id","url"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(resultMap, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "优惠券批次详情", "列表", "信息");
	}
	
	public void findSpreadByDay(){
//		HttpServletRequest request = this.getHttpServletRequest();
//		String start = request.getParameter("start");
//		String limit = request.getParameter("limit");
//		String company_id = request.getParameter("company_id");
//		String starttime = request.getParameter("starttime");
//		String endtime = request.getParameter("endtime");
//		String activity_rule_id = request.getParameter("activity_rule_id");
//		String user_name = request.getParameter("user_name");
//		HttpSession session = request.getSession();
//		Object hierarchyobj = session.getAttribute("hierarchy");
//		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
//		Map<String, String> map = new HashMap<String, String>();
//		map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
//	
//		map.put("company_id", company_id);
//		map.put("startDate", starttime);
//		map.put("endDate", endtime);
//		map.put("user_name", user_name);
//		map.put("start", start);
//		map.put("pageSize", limit);
//		map.put("activity_rule_id", activity_rule_id);
		Map<String,String> map = getPromotionDayCountMap();
		List<Map<String, Object>> mapList=null;
		Integer cnt=0;
		mapList = spreadServiceImpl.findSpreadByDay(map);
		cnt = spreadServiceImpl.findSpreadByDayCnt(map);
		this.returnJsonData(mapList, cnt);
	}
	
	private Map<String,String> getPromotionDayCountMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String starttime = request.getParameter("starttime");
		String searchType= request.getParameter("searchType");
		String endtime = request.getParameter("endtime");
		String activity_rule_id = request.getParameter("activity_rule_id");
		String user_name = request.getParameter("user_name");
		HttpSession session = request.getSession();
		String user_id = session.getAttribute("userId").toString();
		Object hierarchyobj = session.getAttribute("hierarchy");
		String hierarchy = hierarchyobj != null ? hierarchyobj.toString() :"-1";
		Map<String, String> map = new HashMap<String, String>();
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		if(searchType.equals("2")) {
			map.put("user_id", user_id);
		}else {
			map.put("hierarchy",StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		}
		String isQueryChildren = request.getParameter("isQueryChildren");
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("startDate", starttime);
		map.put("endDate", endtime);
		map.put("user_name", user_name);
		map.put("start", start);
		map.put("pageSize", limit);
		map.put("activity_rule_id", activity_rule_id);
		return map;
	}
	
	public void findSpreadByDayCount() {
		Map<String,String> map = getPromotionDayCountMap();
		List<Map<String,Object>> list = spreadServiceImpl.findPromotionByDayCount(map);
		
		this.returnJsonDataNoCount(list);
		
	}
	
	public void findSpreadCountByDayDC() {
		Map<String,String> map = getPromotionDayCountMap();
		map.put("pageSize", "66350");
		List<Map<String,Object>> list = spreadServiceImpl.findSpreadByDay(map);
		String[] columnNames = {"组织","促销员","批次号","优惠券名称","时间","发放数","使用数"};

		String[] columnFields = {"company_name","realName","batch_no","discount_name","date","send_count","use_count"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(list, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "优惠券推广统计", "列表", "信息");
	}
	
	/**
	 * 增加 select_hierarchy
	 * @param company_id
	 * @param map
	 */
	private void getSelectHierarchy(String company_id,Map<String, String> map){
		if(StringUtils.isBlank(company_id)){
			return;
		}
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		if(companymap != null){
			 Object selecthierarchyobj = companymap.get("hierarchy");
			 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
	}

	public void findPromotionUser(){
		Map<String,String> map = getPromotionUserMap();
		List<Map<String, Object>> mapList = spreadServiceImpl.findPromotionUser(map);
		Integer counts = spreadServiceImpl.findPromotionUserCnt(map);
//		for (Map<String,Object> map1:mapList) {
//			String userId= map1.get("userId").toString();
//			Object spreadCode = map1.get("spread_code");
//			if(spreadCode!=null&&spreadCode!=""){
//				String spread_code = spreadCode.toString();
//				map1.put("spread_code","http://wx-tt.jiankangzhan.com/wxUser/wxUserReport?jumpUrl=uiSendCoupon&reportId="+userId+","+spread_code);
//			}
//		}
		this.returnJsonData(mapList,counts);

	}
	public Map<String,String> getPromotionUserMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();

		String company_id = request.getParameter("company_id");
		String user_name = request.getParameter("user_name");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String isQueryChildren = request.getParameter("isQueryChildren");
		String select_hierarchy="";
		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
		Map<String,String> map = new HashMap<>();
		if(companymap != null){
			Object selecthierarchyobj = companymap.get("hierarchy");
			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
		}
		if (isQueryChildren.equalsIgnoreCase("1")) {
			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
		}else{
			map.put("company_id", company_id);
		}
		map.put("isQueryChildren",isQueryChildren);
		map.put("user_name",user_name);
		map.put("start",start);
		map.put("limit",limit);
		return map;
	}

	public void setSpreadCode(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String user_id = request.getParameter("user_id");
		String activity_rule_id = request.getParameter("activity_rule_id");
		Map<String,String> map = new HashMap<>();
		map.put("userId",user_id);
		map.put("activity_rule_id",activity_rule_id);
		String msg = spreadServiceImpl.setSpreadCode(map);
		this.returnSuccess(msg);

	}

	/**
	 * <pre>distribution(分发批次)
	 * 创建人：LZB
	 * 创建时间：2018年11月8日 下午12:01:58
	 * 修改人：LZB
	 * 修改时间：2018年11月8日 下午12:01:58
	 * 修改备注： </pre>
	 */
	public void distribution() {
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userId = session.getAttribute("userId");
		String company_id = request.getParameter("target_company_id");
		String hierarchy = spreadServiceImpl.findCompanyHierarchyByCompanyId(company_id);
		String remark = request.getParameter("remark");
		String batch_no = request.getParameter("batch_no");
		String currentTime = DateUtil.getCurrentTime();
		String[] batch_nos = batch_no.split(",");
		String msg = spreadServiceImpl.distribution(hierarchy,batch_nos,company_id,userId,remark,currentTime);
		this.returnSuccess(msg);
	};

	public void findActivityByCompany(){
		HttpServletRequest request = this.getHttpServletRequest();
		String company_id = request.getParameter("company_id");
		Map<String,String> map= new HashMap<>();
		map.put("company_id",company_id);
		List<Map<String, Object>> activity = spreadServiceImpl.findActivityByCompany(map);
		this.returnJsonDataNoCount(activity);

	}
	public void findActivityRuleByActivity(){

		HttpServletRequest request = this.getHttpServletRequest();
		String activity_id = request.getParameter("activity_id");
		String company_id = request.getParameter("company_id");
		Map<String,String> map = new HashMap<>();
		map.put("activity_id",activity_id);
		map.put("company_id",company_id);
		List<Map<String, Object>> returnlist = spreadServiceImpl.findActivityRuleByActivity(map);
		this.returnJsonDataNoCount(returnlist);
	}

	public void findPromotionUserDC(){
        Map<String, String> userMap = getPromotionUserMap();
        userMap.put("limit","63365");
        List<Map<String, Object>> promotionUser = spreadServiceImpl.findPromotionUser(userMap);
        for (Map<String,Object> map:promotionUser) {
            Object spread_code = map.get("spread_code");
            if(spread_code!=null){
                String userId = map.get("userId").toString();
                map.put("code_url","http://wx.jiankangzhan.com/wxUser/wxUserReport?jumpUrl=uiSendCoupon&reportId="+userId+","+spread_code.toString());
            }
            String status = map.get("status").toString();
            if("0".equals(status)){
                map.put("status","禁用");
            }else if("1".equals(status)){
                map.put("status","启用");
            }
        }
        String[] columnNames = {"组织","促销员","促销员电话","活动名称","优惠券名称","发放数","使用数","用户状态","二维码地址"};

        String[] columnFields = {"company_name","realName","userTel","activity_name","discount_name","send_count","use_count","status","code_url"};

        String[] mergeFields ={""};

        String[] hiddenFields = {""};

        this.returnExcel(promotionUser, columnNames, columnFields,mergeFields, hiddenFields,
                3, 1, "渠道优惠券", "列表", "信息");
    }

    public void clearSpreadCode(){
        HttpServletRequest request = this.getHttpServletRequest();
        String user_id = request.getParameter("user_id");
        Map<String,String> setmap = new HashMap<>();
        setmap.put("user_id",user_id);
        String msg = spreadServiceImpl.clearSpreadCode(setmap);
        this.returnSuccess(msg);
    }
    
  //渠道优惠券报表
  	public void findPromotionUserCounts(){
  		Map<String,String> map = getPromotionUserCountsMap();
  		if(map==null){
      	  return;
        }
  		List<Map<String, Object>> mapList = spreadServiceImpl.findPromotionUserCounts(map);
  		Integer counts = spreadServiceImpl.findPromoyionUsercountsCnt(map);
  		this.returnJsonData(mapList,counts);
  	}
  	//渠道优惠券查所有规则
  	public void findRules(){
  		HttpServletRequest request = this.getHttpServletRequest();
  		String activity_id = request.getParameter("activity_id");
  		String company_id = request.getParameter("company_id");
  		Map<String,String> map = new HashMap<>();
  		map.put("activity_id",activity_id);
  		map.put("company_id",company_id);
  		List<Map<String, Object>> returnlist = spreadServiceImpl.findRules(map);
  		this.returnJsonDataNoCount(returnlist);
  	}
  	//渠道优惠券导出
  	public void findPromotionUserCountsDC(){
          Map<String, String> userMap = getPromotionUserCountsMap();
          if(userMap==null){
        	  return;
          }
          userMap.put("limit","63365");
          List<Map<String, Object>> promotionUser = spreadServiceImpl.findPromotionUserCounts(userMap);
//          for (Map<String,Object> map:promotionUser) {
//              Object spread_code = map.get("spread_code");
//              if(spread_code!=null){
//                  String userId = map.get("userId").toString();
//                  map.put("code_url","http://wx.jiankangzhan.com/wxUser/wxUserReport?jumpUrl=uiSendCoupon&reportId="+userId+","+spread_code.toString());
//              }
////              String status = map.get("status").toString();
////              if("0".equals(status)){
////                  map.put("status","禁用");
////              }else if("1".equals(status)){
////                  map.put("status","启用");
////              }
//          }
          String[] columnNames = {"组织","促销员","优惠券名称","发放数","使用数"};

          String[] columnFields = {"company_name","realName","discount_name","send_count","use_count"};

          String[] mergeFields ={""};

          String[] hiddenFields = {""};

          this.returnExcel(promotionUser, columnNames, columnFields,mergeFields, hiddenFields,
                  3, 1, "渠道优惠券报表", "列表", "信息");
      }
  	private Map<String,String> getPromotionUserCountsMap(){
  		HttpServletRequest request = this.getHttpServletRequest();
  		HttpSession session = request.getSession();

  		String company_id = request.getParameter("company_id");
  		String isQueryChildren = request.getParameter("isQueryChildren");
  		String activityRuleId = request.getParameter("activity_rule_id");//原来也没有
  		String starttime = request.getParameter("starttime");//原来也没有
  		String endtime = request.getParameter("endtime");//原来也没有
  		String user_name = request.getParameter("realName");
  		String start = request.getParameter("start");
  		String limit = request.getParameter("limit");
  		//登陆用户
  		String userId = session.getAttribute("userId").toString();
  		//判断登陆用户是否为促销员
  		//获取用户角色
		PlatRoleUser pru = platRoleUserService.findePlatRoleUserByUserId(userId);
		if(pru==null){//TODO 没权限不应该走到这
			this.returnSuccess("用户无此权限，修改失败");
			return null;
		}
		long roleId=pru.getRoleId();
		boolean isCXY = (roleId==44);//大区经理不能修改零元套餐
  		String select_hierarchy="";
  		Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
  		Map<String,String> map = new HashMap<>();
  		if(companymap != null){
  			Object selecthierarchyobj = companymap.get("hierarchy");
  			select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
  		}
  		if (isQueryChildren.equalsIgnoreCase("1")) {
  			map.put("select_hierarchy", StringUtils.isNotBlank(select_hierarchy) ? select_hierarchy : "");
  		}else{
  			map.put("company_id", company_id);
  		}
  		map.put("isQueryChildren",isQueryChildren);
  		map.put("activityRuleId",activityRuleId);
  		map.put("user_name",user_name);
  		if(isCXY){
  			map.put("userId", userId);
  		}
  		map.put("starttime",starttime);
  		map.put("endtime",endtime);
  		map.put("start",start);
  		map.put("limit",limit);
  		return map;
  	}

}
