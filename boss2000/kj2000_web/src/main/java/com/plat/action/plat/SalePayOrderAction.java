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
import com.plat.service.plat.ISalePayOrderService;

@Controller
@Scope(value="prototype")
public class SalePayOrderAction extends BaseAction{
	
	@Resource
	private ISalePayOrderService salePayOrderService;
	@Resource
	private IOrgUserDao orgmgrDao;

	/**
	 * 历史设备计数日志查询
	 */
	public void findSalePayOrderList(){
		
		List<Map<String, Object>> loggingHis = new ArrayList<>();
		Map<String,String> map = dealRequestMap();
		loggingHis = salePayOrderService.findSalePayOrderList(map);
		//历史设备套餐分页总条数
		Integer cnt = salePayOrderService.findSalePayOrderListCnt(map);
		
		this.returnJsonData(loggingHis, cnt);
		
		
	}
	
	/**
	 * 历史设备计数日志查询
	 */
	public void findSalePayOrderListDC(){
		
		List<Map<String, Object>> loggingHis = new ArrayList<>();
		Map<String,String> map = dealRequestMap();
		map.put("start", "0");
		map.put("limit", "65535");//最多导出65535（一个sheet页）
		loggingHis = salePayOrderService.findSalePayOrderList(map);
		String[] columnNames = {"组织名称","设备SN","来源","订单号","订单时间","原检测总次数","原已检测次数","原开始时间","原设备截止期",
								"新检测总次数","新已使用次数","新开始时间","新设备截至期","本次充值次数","本次充值天数",
								"支付流水号","支付状态","是否退款","支付时间","记录时间","创建人","备注"};
		
		String[] columnFields = {"company_name","sn_num","pay_source","order_num","order_time","o_recharge_insepect_count","o_inspected_count","o_rent_start_date","o_expiry_date",
				"recharge_insepect_count","inspected_count","rent_start_date","expiry_date","recharge_count","recharge_day",
				"pay_num","pay_status","is_refund","pay_time","create_date","username","remark"};	
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
 
		this.returnExcel(loggingHis, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "设备计数套餐变更记录", "列表", "信息");
	}
	
	private Map<String,String> dealRequestMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		
		HttpSession session = request.getSession();
		Map<String, String> map = new HashMap<String, String>();
		String nextPageType = request.getParameter("nextPageType");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String order_id = request.getParameter("order_id");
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
		} else {
			map.put("company_id",StringUtils.isNotBlank(company_id) ? company_id : "");
		}
		map.put("device_name",StringUtils.isNotBlank(device_name) ? device_name : "");
		map.put("startDate", StringUtils.isNotBlank(starttime) ? starttime : "");
		map.put("endDate", StringUtils.isNotBlank(endtime) ? endtime : "");
		map.put("hierarchy", StringUtils.isNotBlank(hierarchy) ? hierarchy : "");
		map.put("order_id",order_id );
		map.put("start",start );
		map.put("limit",limit );
		return map;
	}
}
