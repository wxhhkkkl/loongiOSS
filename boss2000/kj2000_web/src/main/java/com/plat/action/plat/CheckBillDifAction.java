package com.plat.action.plat;


import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.service.plat.ICheckBillService;
import com.plat.service.plat.IPayChannelService;
import com.plat.util.DateUtil;


@Controller
public class CheckBillDifAction extends BaseAction  {

	//日志
	Logger log = Logger.getLogger(getClass());
	
	@Resource
	private IPayChannelService payChannelService;
	@Resource
	private ICheckBillService checkBillService;

	
	
	/**
	 * 所有通道
	 */
	public void getAllPayChannels() {
		List<Map<String, Object>> payChannelsList = payChannelService.getAllPayChannels();
		this.returnJsonDataNoCount(payChannelsList);
	}
	/**
	 * 所有银行商户号
	 */
	public void findAllTenant() {
		List<Map<String, Object>> tenantList = checkBillService.findAllTenant();
		this.returnJsonDataNoCount(tenantList);
	}
	/**
	 * 导出时，去除查询得得时间格式多余的两个字节   '.0' 
	 * @param str
	 * @return
	 */
	private String deal(Object str) {
		String string = str.toString();
		String newStr = string.substring(0,string.length()-2);
		return newStr;
	}
	
	/**
	 * 对账差错:公用map
	 * @return 
	 * 	searchMap
	 */
	private Map<String,String> getCheckBillDifSearchMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String order_num = request.getParameter("order_num");
		String pay_num = request.getParameter("pay_num");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		String ack_status = request.getParameter("ack_status");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		Map<String,String> searchMap = new HashMap<>();
		searchMap.put("start",start);
		searchMap.put("pageSize",limit);
		searchMap.put("order_num",order_num);
		searchMap.put("pay_num",pay_num);
		searchMap.put("pay_channel_id",pay_channel_id);
		searchMap.put("pay_tenant_no",pay_tenant_no);
		searchMap.put("ack_status",ack_status);
		searchMap.put("startDate",starttime);
		searchMap.put("endDate",endtime);
		return searchMap;
	}
	/**
	 * difList
	 */
	public void getCheckBillDif(){
		Map<String, String> searchMap = getCheckBillDifSearchMap();
		try {
			List<Map<String, Object>> difList = checkBillService.getCheckBillErr(searchMap);
			Integer cnt = checkBillService.getCheckBillErrCnt(searchMap);
			this.returnJsonData(difList, cnt);
		}catch(Exception e) {
			log.error(e.getMessage());
			this.returnFailur("查询出错！");
		}
	}
	/**
	 * 对账差错：导出
	 */
	public void getCheckDifDC(){
		Map<String, String> searchMap = getCheckBillDifSearchMap();
		searchMap.put("start","0");
		searchMap.put("pageSize","63353");
		List<Map<String, Object>> checkDifList = checkBillService.getCheckBillErr(searchMap);
		for (int i = 0; i < checkDifList.size(); i++) {//去除查询得得时间格式，多余得两个字节   '.0' 
			if (checkDifList.get(i).get("pay_time") != null) {
				checkDifList.get(i).put("pay_time", (deal(checkDifList.get(i).get("pay_time"))));
			}
			if (checkDifList.get(i).get("create_time") != null) {
				checkDifList.get(i).put("create_time", (deal(checkDifList.get(i).get("create_time"))));
			}
			if (checkDifList.get(i).get("ack_time") != null) {
				checkDifList.get(i).put("ack_time", (deal(checkDifList.get(i).get("ack_time"))));
			}
			if (checkDifList.get(i).get("settlement_amount") != null) {
				BigDecimal decimal = new BigDecimal((Float) checkDifList.get(i).get("settlement_amount"));
				String settlement_amount = decimal.toPlainString();
				checkDifList.get(i).put("settlement_amount", settlement_amount);
			}
		}
		
		String[] columnNames = {"对账单ID", "订单号", "流水号", "平台", "平台商户号","商户别名", "平台支付方式", "平台支付通道", "银行商户号", "银行通道类型", "银行支付金额", "银行手续费", "银行费率", "银行清算金额", "平台支付状态", "银行支付状态", "差错类型", "订单支付时间", "对账时间", "处理状态", "处理结果", "处理人", "处理时间"};
		String[] columnFields = {"check_bill_id", "order_num", "pay_num", "platform_type", "pay_tenant_p","pay_channel_aliasname", "pay_type_p", "pay_channel_p", "pay_channel_b", "pay_type_b", "pay_price_b", "service_charge", "service_rate", "settlement_amount", "pay_status_p", "pay_status_b", "check_rule_name", "pay_time", "create_time", "ack_status", "ack_remark", "realName", "ack_time"};
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(checkDifList, columnNames, columnFields,mergeFields, hiddenFields,	3, 1, "对账差异 ", "列表", "信息");
	}
	/**
	 * 对账差错：处理
	 */
	public void dealCheckBillErr(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String ack_user_id = userIdobj != null ? userIdobj.toString() : "-1";
		String check_bill_id = request.getParameter("check_bill_id");
		String ack_remark = request.getParameter("ack_remark");
		
		Map<String,String> searchMap = new HashMap<>();
		searchMap.put("ack_user_id",ack_user_id);
		searchMap.put("ack_time", DateUtil.getCurrentTime());
		searchMap.put("ack_remark",ack_remark);
		searchMap.put("check_bill_id",check_bill_id);
		
		try {
			checkBillService.dealCheckBillErr(searchMap);
			this.returnSuccess("处理成功!");
		}catch(Exception e) {
			log.error(e.getMessage());
			this.returnFailur("处理失败!");
		}
	}
	
	
	//对账结果
	/**
	 * 对账结果:公用map
	 * @return 
	 * 	searchMap
	 */
	private Map<String,String> getCheckBatchSearchMap(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String task_desc = request.getParameter("task_desc");
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		
		Map<String,String> searchMap = new HashMap<>();
		searchMap.put("start",start);
		searchMap.put("pageSize",limit);
		searchMap.put("pay_tenant_no",pay_tenant_no);
		searchMap.put("pay_channel_id",pay_channel_id);
		searchMap.put("task_desc",task_desc);
		searchMap.put("startDate",starttime);
		searchMap.put("endDate",endtime);
		
		return searchMap;
	}
	/**
	 * resultList
	 */
	public void getCheckBatch(){
		Map<String, String> searchMap = getCheckBatchSearchMap();
		try {
			List<Map<String, Object>> resultList = checkBillService.getCheckBatch(searchMap);
			Integer cnt = checkBillService.getCheckBatchCnt(searchMap);
			this.returnJsonData(resultList, cnt);
		}catch(Exception e) {
			log.error(e.getMessage());
			this.returnFailur("查询出错！");
		}
	}
	/**
	 * 对账结果：导出
	 */
	public void getCheckBatchDC(){
		Map<String, String> searchMap = getCheckBatchSearchMap();
		searchMap.put("start","0");
		searchMap.put("pageSize","63353");
		
		List<Map<String, Object>> resultList = checkBillService.getCheckBatch(searchMap);
		for (int i = 0; i < resultList.size(); i++) {//去除查询得得时间格式，多余得两个字节   '.0' 
			if (resultList.get(i).get("task_start_time") != null) {
				resultList.get(i).put("task_start_time", (deal(resultList.get(i).get("task_start_time"))));
			}
			if (resultList.get(i).get("task_end_time") != null) {
				resultList.get(i).put("task_end_time", (deal(resultList.get(i).get("task_end_time"))));
			}
			// 0 ：批次未开启操作   1：批次开始操作    2：对账单开始下载   3：对账单下载成功   4：对账单下载失败    5：对账单开始解析    6：对账单解析成功      7：对账单解析失败  8：对账成功   9：对账失败
			if(resultList.get(i).get("task_desc") != null){
				if (resultList.get(i).get("task_desc").toString().equals("0")) {
					resultList.get(i).put("task_desc", "未开启操作");
				}
				if (resultList.get(i).get("task_desc").toString().equals("1")) {
					resultList.get(i).put("task_desc", "开始操作");
				}
				if (resultList.get(i).get("task_desc").toString().equals("2")) {
					resultList.get(i).put("task_desc", "开始下载");
				}
				if (resultList.get(i).get("task_desc").toString().equals("3")) {
					resultList.get(i).put("task_desc", "下载成功");
				}
				if (resultList.get(i).get("task_desc").toString().equals("4")) {
					resultList.get(i).put("task_desc", "下载失败");
				}
				if (resultList.get(i).get("task_desc").toString().equals("5")) {
					resultList.get(i).put("task_desc", "开始解析");
				}
				if (resultList.get(i).get("task_desc").toString().equals("6")) {
					resultList.get(i).put("task_desc", "解析成功");
				}
				if (resultList.get(i).get("task_desc").toString().equals("7")) {
					resultList.get(i).put("task_desc", "解析失败");
				}
				if (resultList.get(i).get("task_desc").toString().equals("8")) {
					resultList.get(i).put("task_desc", "对账成功");
				}
				if (resultList.get(i).get("task_desc").toString().equals("9")) {
					resultList.get(i).put("task_desc", "对账失败");
				}
			}
		}
		
		String[] columnNames = {"对账批次ID", "银行商户号","商户别名", "对账开始时间", "对账结束时间", "对账执行状态", "订单数量", "对账单数量", "差错数量"};
		String[] columnFields = {"check_batch_id", "pay_tenant_no","pay_channel_aliasname", "task_start_time", "task_end_time", "task_desc", "order_count", "account_bill_count", "mistake_count"};
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(resultList, columnNames, columnFields,mergeFields, hiddenFields,	3, 1, "对账批次执行结果 ", "列表", "信息");
	}
	/**
	 * 对账结果：对账
	 */
	public void judgeReCheck(){
		HttpServletRequest request = this.getHttpServletRequest();
		String starttime = request.getParameter("starttime");
		String endtime = request.getParameter("endtime");
		
		Map<String,String> map = new HashMap<>();
		map.put("startDate",starttime);
		map.put("endDate",endtime);
		
		try {
			String flage = checkBillService.judgeReCheck(map);
			if("true".equals(flage)) {
				this.returnSuccess("验证成功，进行接口调用");
			}else {
				this.returnFailur(flage);
			}
		}catch(Exception e) {
			log.error(e.getMessage());
			this.returnFailur("系统内部错误。");
		}
		
	}
	
	/**
	 *  对账明细 
	 *  clong
	 */
	public void findCheckDetail(){
		Map<String, String> map = getFindCheckDetailMap();
		List<Map<String, Object>> mapList = checkBillService.findCheckDetail(map);
		Integer cnt =checkBillService.findCheckDetailCount(map);
		this.returnJsonData(mapList, cnt);
	}
	/**
	 * <pre>findCheckDetailPriceSum(查询对账金额汇总)   
	 * 创建人：LZB  
	 * 创建时间：2019年2月15日 下午2:05:17  
	 */
	public void findCheckDetailPriceSum(){
		Map<String, String> map = getFindCheckDetailMap();
		List<Map<String,Object>> mapList = checkBillService.findCheckDetailPriceSum(map);
		this.returnJsonDataNoCount(mapList);
	}
	
	private Map<String, String> getFindCheckDetailMap() {
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String company_id = request.getParameter("company_id");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String pay_channel_id = request.getParameter("pay_channel_id");
		String order_num = request.getParameter("order_num");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		String pay_num = request.getParameter("pay_num");
		String is_refund = request.getParameter("is_refund");
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		map.put("pay_channel_id", pay_channel_id);
		map.put("order_num", order_num);
		map.put("pay_tenant_no", pay_tenant_no);
		map.put("pay_num", pay_num);
		map.put("is_refund", is_refund);
		return map;
	}
	/**
	 *  对账明细 DC
	 *  clong
	 */
	public void findCheckDetailDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
		String order_num = request.getParameter("order_num");
		String pay_tenant_no = request.getParameter("pay_tenant_no");
		String pay_num = request.getParameter("pay_num");
		String nextPageType = request.getParameter("nextPageType");
		Map<String, String> map = new HashMap<String, String>();
		map.put("startDate", startDate);
		map.put("endDate", endDate);
		map.put("firstIndex", start);
		map.put("pageSize", limit);
		map.put("order_num", order_num);
		map.put("pay_tenant_no", pay_tenant_no);
		map.put("pay_num", pay_num);
		List<Map<String, Object>> mapList = checkBillService.findCheckDetail(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("pay_status") != null) {
				if(mapList.get(i).get("pay_status") != null){
					if (mapList.get(i).get("pay_status").toString().equals("1")) {
						mapList.get(i).put("pay_status", "未支付");
					}if (mapList.get(i).get("pay_status").toString().equals("2")) {
						mapList.get(i).put("pay_status", "已支付");
					}
				}
			}
		}
		String[] columnNames = {"对账批次", "订单号", "支付流水号","商户号","商户别名", "支付金额", "对方账号", "实付金额", "清算金额", "退款单号", "手续费", "费率", "备注", "支付时间", "支付完成时间", "是否退款", "支付状态"};
		String[] columnFields = {"check_batch_id", "order_num", "pay_num","pay_tenant_no","pay_channel_aliasname", "pay_price", "customer_bank_num", "customer_actual_amount", "settlement_amount", "refund_num", "service_charge", "service_rate", "remark", "pay_time", "settlement_time", "is_refund", "pay_status"};
		String[] mergeFields ={""};
		String[] hiddenFields = {""};
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,	3, 1, "对账 ", "列表", "信息");
	}

}
