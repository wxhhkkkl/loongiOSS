package com.plat.action.plat;


import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.plat.service.plat.IOrderAbnormalRuleService;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.plat.IOrderAbnormalService;
import com.plat.util.DateUtil;
@Controller
public class OrderAbnormalAction extends BaseAction  {

	@Resource
	private IOrderAbnormalService orderAbnormalService;
	@Resource
	private IOrderAbnormalRuleService orderAbnormalRuleService;

	/**
	 * 异常订单
	 */
	public void getOrderAbnormal(){
		System.out.println("异常订单查询---start");
		Map<String, String> searchMap = getSearchMap();
		List<Map<String, Object>> abnormalList = orderAbnormalService.findOrderAbnormal(searchMap);
		Integer cnt = orderAbnormalService.findOrderAbnormalCnt(searchMap);
		this.returnJsonData(abnormalList, cnt);
		System.out.println("异常订单查询---end");
	}

	public void getHisOrderAbnormal(){
		Map<String, String> searchMap = getSearchMap();
		List<Map<String, Object>> mapList = orderAbnormalService.findHisOrderAbnormal(searchMap);
		Integer counts = orderAbnormalService.findHistOrderAbnormalCnt(searchMap);
		this.returnJsonData(mapList,counts);
	}

	public void getOrderAbnormalDC(){
		Map<String, String> searchMap = getSearchMap();
		searchMap.put("start","0");
		searchMap.put("limit","63353");
		List<Map<String, Object>> orderAbnormal = orderAbnormalService.findOrderAbnormal(searchMap);
		List<Map<String, Object>> mapList = changeReturnList(orderAbnormal);
		String[] columnNames = {"一级组织","组织","设备SN","hierarchy","订单号","支付流水号","支付金额","支付方式","支付通道","支付通道别名","支付时间","差异说明","处理措施"
		};

		String[] columnFields = {"first_company_name","company_name","ne_no","hierarchy","order_num","pay_num","pay_price","pay_type","pay_channel_name","pay_channel_aliasname","pay_time","check_rule_msg","deal_type"
		};

		String[] mergeFields ={""};

		String[] hiddenFields = {""};

		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "内部核查记录 ", "列表", "信息");
	}

	public void getHisOrderAbnormalDC(){
		Map<String, String> searchMap = getSearchMap();
		searchMap.put("start","0");
		searchMap.put("limit","63353");
		List<Map<String, Object>> hisOrderAbnormal = orderAbnormalService.findHisOrderAbnormal(searchMap);
		List<Map<String, Object>> mapList = changeReturnList(hisOrderAbnormal);
		String[] columnNames = {"一级组织","组织","设备SN","hierarchy","订单号","支付流水号","支付金额","支付方式","支付通道","支付通道别名","支付时间","差异说明","处理措施","处理结果","处理人","处理时间"
		};

		String[] columnFields = {"first_company_name","company_name","ne_no","hierarchy","order_num","pay_num","pay_price","pay_type","pay_channel_name","pay_channel_aliasname","pay_time","check_rule_msg","deal_type","ack_remark","realName","create_time"
		};

		String[] mergeFields ={""};

		String[] hiddenFields = {""};

		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
				3, 1, "内部核查历史记录 ", "列表", "信息");
	}

	public List<Map<String,Object>> changeReturnList(List<Map<String,Object>> maplist){
		for (Map<String,Object> map: maplist){
			Object pay_time = map.get("pay_time");
			Object create_time = map.get("create_time");
			String pay_time_s=pay_time.toString().substring(0,19);
			map.put("pay_time",pay_time_s);
			if(create_time!=null){
				String create_time_s = create_time.toString().substring(0,19);
				map.put("create_time",create_time_s);
			}
		}
		return maplist;
	}

	private Map<String,String> getSearchMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String pay_num = request.getParameter("pay_num");
		String pay_type = request.getParameter("pay_type");
		String ne_no = request.getParameter("ne_no");
		String order_num = request.getParameter("order_num");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		String abnormal_id = request.getParameter("abnormal_id");
		Map<String,String> searchMap = new HashMap<>();
		searchMap.put("start",start);
		searchMap.put("limit",limit);
		searchMap.put("pay_num",pay_num);
		searchMap.put("pay_type",pay_type);
		searchMap.put("ne_no",ne_no);
		searchMap.put("order_num",order_num);
		searchMap.put("starttime",starttime);
		searchMap.put("endtime",endtime);
		searchMap.put("check_rule_id",abnormal_id);
		return searchMap;

	}

	public void manualCheckOrder(){
		final Map<String, String> searchMap = getSearchMap();
		String starttime = searchMap.get("starttime");
		String endtime = searchMap.get("endtime");
		if("".equals(starttime)||"".equals(endtime)){
			this.returnSuccess("开始时间和结束时间不能为空");
			return;
		}
		long start = DateUtil.parseDateYmH(starttime).getTime();
		long end = DateUtil.parseDateYmH(endtime).getTime();
		long now = new Date().getTime();
		if(start<end&&end-start<(7*24*3600*1000)){
			Thread t1=new Thread(){
				@Override
				public void run(){
					System.out.println("手动核查开始");
					boolean b = orderAbnormalService.doCheckOrderAbnormal(searchMap);
					System.out.println("手动核查结束");
				}
			};
			t1.start();
			this.returnSuccess("已开始对账程序，请稍等。");
		}else{
			this.returnSuccess("结束时间早于起始时间或对账日期大于7天，未执行对账程序。");
		}

	}



	public void dealOrderAbnormal(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userId = session.getAttribute("userId");
		String user_id = userId!=null?userId.toString():"";
		String check_pay_order_id = request.getParameter("check_pay_order_id");
		String ack_remark = request.getParameter("ack_remark");
		Map<String,String> dealmap = new HashMap<>();
		dealmap.put("check_pay_order_id",check_pay_order_id);
		dealmap.put("ack_remark",ack_remark);
		dealmap.put("ack_user_id",user_id);
		boolean b = orderAbnormalService.dealOrderAbnormal(dealmap);
		if(b){
			this.returnSuccess("success");
		}else{
			this.returnSuccess("failure");
		}
	}

	public void findAllCheckRule(){
		List<Map<String, Object>> allOrderAbnormalRules = orderAbnormalRuleService.getAllOrderAbnormalRules();
		returnJsonDataNoCount(allOrderAbnormalRules);
	}

	
	
	
}
