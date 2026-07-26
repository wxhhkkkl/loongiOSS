/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:LeaseAction.java 
 * 包名:com.plat.action.plat 
 * 创建日期:2019年3月19日下午6:39:18 
 * Copyright (c) 2019, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.action.plat;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;

import com.plat.action.BaseAction;
import com.plat.dao.IOrgUserDao;
import com.plat.service.ICommandPayService;
import com.plat.service.ILeaseService;
import com.plat.util.DateUtil;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：LeaseAction    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2019年3月19日 下午6:39:18           
 * @version </pre>    
 */
@Controller
public class LeaseAction extends BaseAction{
	Logger log = Logger.getLogger(getClass());
	@Resource
	private ICommandPayService commandPayService; 
	@Resource
	private ILeaseService leaseService;
	@Resource
	private IOrgUserDao orgmgrDao;
	/**
	 * <pre>findCompanyCodeByCompanyId(根据组织id查询编码)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:54:17     </pre>
	 */
	public void findCompanyCodeByCompanyId(){
		HttpServletRequest request = this.getHttpServletRequest();
		String companyId = request.getParameter("companyId");
		Map<String, String> map = leaseService.findCompanyCodeByCompanyId(companyId);
		 this.returnObjectToJSON(map);
	}
	
	/**
	 * <pre>selectLeaseOrder(查询商务审核订单)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:55:06     </pre>
	 */
	public void selectLeaseOrderBusinessAffairs(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String order_num = request.getParameter("order_num");
		String tenant_company = request.getParameter("tenant_company");
		String contract_code = request.getParameter("contract_code");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("order_num", order_num);
			map.put("tenant_company", tenant_company);
			map.put("contract_code", contract_code);
			map.put("start", start);
			map.put("limit", limit);
			thelogin = leaseService.selectLeaseOrderBusinessAffairs(map);
			Integer count = leaseService.selectLeaseOrderBusinessAffairsCount(map);
			this.returnJsonData(thelogin,count);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void selectLeaseOrderBusinessAffairsDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = leaseService.selectLeaseOrderBusinessAffairs(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("audit_status") != null) {
					mapList.get(i).put("audit_status", mapList.get(i).get("audit_status").toString());
				}
				if (mapList.get(i).get("order_type") != null) {
					mapList.get(i).put("order_type", mapList.get(i).get("order_type").toString());
				}
				if(mapList.get(i).get("order_type") != null){
					if (mapList.get(i).get("order_type").toString().equals("1")) {
						mapList.get(i).put("type", "租赁");
					}
					if (mapList.get(i).get("order_type").toString().equals("2")) {
						mapList.get(i).put("type", "续租");
					}
				}
				if(mapList.get(i).get("audit_status") != null){
					if (mapList.get(i).get("audit_status").toString().equals("10")) {
						mapList.get(i).put("status", "商务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("20")) {
						mapList.get(i).put("status", "财务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("30")) {
						mapList.get(i).put("status", "待发货");
					}
					if (mapList.get(i).get("audit_status").toString().equals("40")) {
						mapList.get(i).put("status", "已完成");
					}
					if (mapList.get(i).get("audit_status").toString().equals("50")) {
						mapList.get(i).put("status", "已取消");
					}
				}
			}
			String[] columnNames = {"订单号","合同号","承租方","承租方编码","租期","合同开始时间",
					"合同结束时间","合作方","合作方编码","支付价格","租赁数量","订单类型","状态","备注"};

			String[] columnFields = {"order_num","contract_code","tenant_company_name","tenant_company_code","rent_days","start_date",
									"end_date","partner_company_name","partner_company_code","pay_price","pay_count","type","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "租赁订单", "列表", "信息");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderDeliverDC(发货单导出)   
	 * 创建人：LZB  
	 * 创建时间：2019年4月8日 上午11:45:25     </pre>
	 */
	public void selectLeaseOrderDeliverDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = leaseService.selectLeaseOrderDeliver(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("audit_status") != null) {
					mapList.get(i).put("audit_status", mapList.get(i).get("audit_status").toString());
				}
				if(mapList.get(i).get("audit_status") != null){
					if (mapList.get(i).get("audit_status").toString().equals("10")) {
						mapList.get(i).put("status", "商务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("20")) {
						mapList.get(i).put("status", "财务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("30")) {
						mapList.get(i).put("status", "待发货");
					}
					if (mapList.get(i).get("audit_status").toString().equals("40")) {
						mapList.get(i).put("status", "已完成");
					}
					if (mapList.get(i).get("audit_status").toString().equals("50")) {
						mapList.get(i).put("status", "已取消");
					}
				}
			}
			String[] columnNames = {"订单号","合同号","SN/别名","承租方","承租方编码","承租方联系电话","承租方联系人","租期","合同开始时间",
					"合同结束时间","供应方","供应方编码","合作方","合作方编码","支付价格","收货地址","收货人姓名","收货人电话","状态","备注"};

			String[] columnFields = {"order_num","contract_code","sn_num","tenant_company_name","tenant_company_code","tenant_mobile","tenant_username","rent_days","start_date",
									"end_date","supplier_company_name","supplier_company_code","partner_company_name","partner_company_code","pay_price","receipt_address","receipt_username","receipt_mobile","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "发货订单", "列表", "信息");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderFinance(查询财务审核订单)   
	 * 创建人：LZB  
	 * 创建时间：2019年4月3日 上午11:17:00     </pre>
	 */
	public void selectLeaseOrderFinance(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String sn_num = request.getParameter("sn_num");
		String order_num = request.getParameter("order_num");
		String partner_company = request.getParameter("partner_company");
		String supplier_company = request.getParameter("supplier_company");
		String tenant_company = request.getParameter("tenant_company");
		String contract_code = request.getParameter("contract_code");
		String start_date = request.getParameter("start_date");
		String end_date = request.getParameter("end_date");
		String order_type = request.getParameter("order_type");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map.put("sn_num", sn_num);
			map.put("order_num", order_num);
			map.put("partner_company", partner_company);
			map.put("supplier_company", supplier_company);
			map.put("tenant_company", tenant_company);
			map.put("contract_code", contract_code);
			map.put("start_date", start_date);
			map.put("end_date", end_date);
			map.put("order_type", order_type);
			map.put("start", start);
			map.put("limit", limit);
			thelogin = leaseService.selectLeaseOrderFinance(map);
			Integer count = leaseService.selectLeaseOrderFinanceCount(map);
			this.returnJsonData(thelogin,count);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderDeliver(查询发货单)   
	 * 创建人：LZB  
	 * 创建时间：2019年4月3日 下午1:24:58     </pre>
	 */
	public void selectLeaseOrderDeliver(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("start", start);
			map.put("limit", limit);
			thelogin = leaseService.selectLeaseOrderDeliver(map);
			Integer count = leaseService.selectLeaseOrderDeliverCount(map);
			this.returnJsonData(thelogin,count);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderAll(查询所有订单)   
	 * 创建人：LZB  
	 * 创建时间：2019年4月8日 上午11:38:09     </pre>
	 */
	public void selectLeaseOrderAll(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String sn_num = request.getParameter("sn_num");
		String order_num = request.getParameter("order_num");
		String partner_company = request.getParameter("partner_company");
		String supplier_company = request.getParameter("supplier_company");
		String tenant_company = request.getParameter("tenant_company");
		String audit_status = request.getParameter("audit_status");
		String group = request.getParameter("group");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("sn_num", sn_num);
			map.put("order_num", order_num);
			map.put("partner_company", partner_company);
			map.put("supplier_company", supplier_company);
			map.put("tenant_company", tenant_company);
			map.put("audit_status", audit_status);
			map.put("group", group);
			map.put("start", start);
			map.put("limit", limit);
			thelogin = leaseService.selectLeaseOrderAll(map);
			Integer count = leaseService.selectLeaseOrderAllCount(map);
			this.returnJsonData(thelogin,count);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderAllDC(所有订单导出)   
	 * 创建人：LZB  
	 * 创建时间：2019年4月8日 下午1:13:02     </pre>
	 */
	public void selectLeaseOrderAllDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String sn_num = request.getParameter("sn_num");
		String order_num = request.getParameter("order_num");
		String partner_company = request.getParameter("partner_company");
		String supplier_company = request.getParameter("supplier_company");
		String tenant_company = request.getParameter("tenant_company");
		String audit_status = request.getParameter("audit_status");
		String group = request.getParameter("group");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("sn_num", sn_num);
			map.put("order_num", order_num);
			map.put("partner_company", partner_company);
			map.put("supplier_company", supplier_company);
			map.put("tenant_company", tenant_company);
			map.put("audit_status", audit_status);
			map.put("group", group);
			map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = leaseService.selectLeaseOrderAll(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("audit_status") != null) {
					mapList.get(i).put("audit_status", mapList.get(i).get("audit_status").toString());
				}
				if (mapList.get(i).get("send_status") != null) {
					mapList.get(i).put("send_status", mapList.get(i).get("send_status").toString());
				}
				if(mapList.get(i).get("send_status") != null){
					if (mapList.get(i).get("send_status").toString().equals("0")) {
						mapList.get(i).put("send_status", "未发货");
					}
					if (mapList.get(i).get("send_status").toString().equals("1")) {
						mapList.get(i).put("send_status", "发货中");
					}
					if (mapList.get(i).get("send_status").toString().equals("2")) {
						mapList.get(i).put("send_status", "发货完成");
					}
					if (mapList.get(i).get("send_status").toString().equals("3")) {
						mapList.get(i).put("send_status", "发货取消");
					}
				}
				if(mapList.get(i).get("audit_status") != null){
					if (mapList.get(i).get("audit_status").toString().equals("10")) {
						mapList.get(i).put("status", "商务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("20")) {
						mapList.get(i).put("status", "财务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("30")) {
						mapList.get(i).put("status", "待发货");
					}
					if (mapList.get(i).get("audit_status").toString().equals("40")) {
						mapList.get(i).put("status", "已完成");
					}
					if (mapList.get(i).get("audit_status").toString().equals("50")) {
						mapList.get(i).put("status", "已取消");
					}
				}
			}
			String[] columnNames = {"订单号","合同号","承租方","承租方编码","供应方","供应方编码","合作方","合作方编码","租期","合同开始时间",
					"合同结束时间","合作方","合作方编码","支付价格","发货状态","审核状态","备注"};

			String[] columnFields = {"order_num","contract_code","tenant_company_name","tenant_company_code","supplier_company_name","supplier_company_code","partner_company_name","partner_company_code","rent_days","start_date",
									"end_date","partner_company_name","partner_company_code","pay_price","send_status","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "全部订单", "列表", "信息");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderAllByNeDC(按设备导出全部订单)   
	 * 创建人：LZB  
	 * 创建时间：2019年4月8日 下午2:43:08     </pre>
	 */
	public void selectLeaseOrderAllByNeDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		String sn_num = request.getParameter("sn_num");
		String order_num = request.getParameter("order_num");
		String partner_company = request.getParameter("partner_company");
		String supplier_company = request.getParameter("supplier_company");
		String tenant_company = request.getParameter("tenant_company");
		String audit_status = request.getParameter("audit_status");
		String group = "pord.order_detail_id";
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("sn_num", sn_num);
			map.put("order_num", order_num);
			map.put("partner_company", partner_company);
			map.put("supplier_company", supplier_company);
			map.put("tenant_company", tenant_company);
			map.put("audit_status", audit_status);
			map.put("group", group);
			map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = leaseService.selectLeaseOrderAll(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("audit_status") != null) {
					mapList.get(i).put("audit_status", mapList.get(i).get("audit_status").toString());
				}
				if (mapList.get(i).get("send_status") != null) {
					mapList.get(i).put("send_status", mapList.get(i).get("send_status").toString());
				}
				if(mapList.get(i).get("send_status") != null){
					if (mapList.get(i).get("send_status").toString().equals("0")) {
						mapList.get(i).put("send_status", "未发货");
					}
					if (mapList.get(i).get("send_status").toString().equals("1")) {
						mapList.get(i).put("send_status", "发货中");
					}
					if (mapList.get(i).get("send_status").toString().equals("2")) {
						mapList.get(i).put("send_status", "发货完成");
					}
					if (mapList.get(i).get("send_status").toString().equals("3")) {
						mapList.get(i).put("send_status", "发货取消");
					}
				}
				if(mapList.get(i).get("audit_status") != null){
					if (mapList.get(i).get("audit_status").toString().equals("10")) {
						mapList.get(i).put("status", "商务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("20")) {
						mapList.get(i).put("status", "财务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("30")) {
						mapList.get(i).put("status", "待发货");
					}
					if (mapList.get(i).get("audit_status").toString().equals("40")) {
						mapList.get(i).put("status", "已完成");
					}
					if (mapList.get(i).get("audit_status").toString().equals("50")) {
						mapList.get(i).put("status", "已取消");
					}
				}
			}
			String[] columnNames = {"订单号","合同号","SN","承租方","承租方编码","供应方","供应方编码","合作方","合作方编码","租期","合同开始时间",
					"合同结束时间","合作方","合作方编码","支付价格","发货状态","审核状态","备注"};

			String[] columnFields = {"order_num","contract_code","sn_num","tenant_company_name","tenant_company_code","supplier_company_name","supplier_company_code","partner_company_name","partner_company_code","rent_days","start_date",
									"end_date","partner_company_name","partner_company_code","pay_price","send_status","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "全部订单", "列表", "信息");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>selectLeaseOrderDC(订单财务审核导出)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:55:28     </pre>
	 */
	public void selectLeaseOrderDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("start", "0");
			map.put("limit", "65535"); 
			List<Map<String, Object>> mapList = leaseService.selectLeaseOrderFinance(map);
			for (int i = 0; i < mapList.size(); i++) {
				if (mapList.get(i).get("audit_status") != null) {
					mapList.get(i).put("audit_status", mapList.get(i).get("audit_status").toString());
				}
				if(mapList.get(i).get("audit_status") != null){
					if (mapList.get(i).get("audit_status").toString().equals("10")) {
						mapList.get(i).put("status", "商务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("20")) {
						mapList.get(i).put("status", "财务审核");
					}
					if (mapList.get(i).get("audit_status").toString().equals("30")) {
						mapList.get(i).put("status", "待发货");
					}
					if (mapList.get(i).get("audit_status").toString().equals("40")) {
						mapList.get(i).put("status", "已完成");
					}
					if (mapList.get(i).get("audit_status").toString().equals("50")) {
						mapList.get(i).put("status", "已取消");
					}
				}
			}
			String[] columnNames = {"订单号","合同号","承租方","承租方编码","租期","合同开始时间",
					"合同结束时间","合作方","合作方编码","支付价格","状态","备注"};

			String[] columnFields = {"order_num","contract_code","tenant_company_name","tenant_company_code","rent_days","start_date",
									"end_date","partner_company_name","partner_company_code","pay_price","status","remark"};	
			
			String[] mergeFields ={""};
			
			String[] hiddenFields = {""};
			
			this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
			3, 1, "租赁订单", "列表", "信息");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>addLeaseOrder(商务下单)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:55:44     </pre>
	 */
	public void addLeaseOrder(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			map.put("create_by", create_by);
			map.put("audit_status",10);
			map.put("pay_type",3);
			map.put("pay_status",1);
			map.put("del_flag",1);
			map.put("remark",remark);
			map.put("order_num", new Date().getTime());
			String msg = leaseService.addLeaseOrder(map);
			if (msg.equals("success")) {
				super.returnSuccess("添加成功！");
			}else {
				super.returnFailur("添加失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	/**
	 * <pre>addLeaseOrderDetail(订单添加设备明细)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:56:01     </pre>
	 */
	public void addLeaseOrderDetail(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String receipt_address = request.getParameter("receipt_address");
		String tenant_username = request.getParameter("tenant_username");
		String receipt_username = request.getParameter("receipt_username");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String create_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			String ne_id = MapUtils.getString(map, "ne_id");
			String company_id = MapUtils.getString(map, "supplier_company_id");
			
			StringBuffer returnNos = new StringBuffer();//前台用户输入的不属于当前组织下的设备，返回前台用作提示
			String a_arrNeNo = request.getParameter("a_arrNeNo");
			String select_hierarchy="";
			Map<String, Object> companymap = orgmgrDao.loadOrginfo(company_id);
			 if(companymap != null){
				 Object selecthierarchyobj = companymap.get("hierarchy");
				 select_hierarchy = selecthierarchyobj!= null ? selecthierarchyobj.toString() : "";
			 }
			Map<String, String> map2 = new HashMap<String, String>();
			map2.put("select_hierarchy", select_hierarchy);
			List<Map<String, Object>> neList = commandPayService.findNeByCompanyHierarchy(map2);  //TODO 根据hericay查询当前组织下所有设备ne_id和ne_no
			
			List<Object> noList = new ArrayList<>();//把当前组织下的所有设备no放在集合内
			List<Object> idList = new ArrayList<>();//把当前组织下的所有设备id放在集合内
			
			for (Map<String, Object> neListmap : neList) {
				String no = MapUtils.getString(neListmap, "ne_no");
				String lm = MapUtils.getString(neListmap, "ne_id");
				noList.add(no);
				idList.add(lm);
			}
			String ids = "";
			String[] nos = replaceSpecialStr(a_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			if(nos.length == 0) {
				super.returnFailur("添加失败,未选择设备。");
				return;
			}
			for(int i=0;i<nos.length;i++) {//前台传来的no集合跟arraylist做比较，判断是否存在，如果不存在放在buffer中，准备返回前台
				if(!noList.contains(nos[i])) {
					returnNos.append(nos[i]+',');
				}else {
					int indexOf = noList.indexOf(nos[i]);
					ids+=idList.get(indexOf)+",";
				}
			}
			String m = returnNos.toString();
			if(StringUtils.isNotBlank(m)) {
				super.returnFailur("添加失败,"+m.substring(0,m.length() - 1)+"不是当前组织下设备。");
				return;
			}else {
				ne_id = ids.substring(0,ids.length() - 1);
			}
			
			
			
			
			
			map.put("create_by", create_by);
			map.put("ne_sn",a_arrNeNo);
			map.put("ne_id",ne_id);
			map.put("remark",remark);
			map.put("receipt_address",receipt_address);
			map.put("order_num", new Date().getTime());
			map.put("tenant_username", tenant_username);
			map.put("receipt_username", receipt_username);
			String msg = leaseService.addLeaseOrderDetail(map);
			if (msg.equals("success")) {
				super.returnSuccess("成功！");
			}else {
				super.returnFailur("失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	public static String replaceSpecialStr(String str) {
        String repl = "";
        if (str!=null) {
            Pattern p = Pattern.compile("\\s*|\t|\r|\n");
            Matcher m = p.matcher(str);
            repl = m.replaceAll("");
        }
        return repl;
    }
	public void leaseOrderToexamine(){
		HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String order_id = request.getParameter("order_id");
        String audit_status = request.getParameter("audit_status");
        Map<String,String> map = new HashMap<>();
        map.put("order_id",order_id);
        map.put("audit_status",audit_status);
        map.put("update_by",user_id);
        String update_date = DateUtil.getCurrentTime();
        map.put("update_date",update_date);
        String msg = leaseService.leaseOrderToexamine(map);
        this.returnSuccess(msg);
	}
	/**
	 * 修改设备合同开始结束时间 pay_order_rent_detail ne
	 * */
	public void updOrderRentDetail(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session = request.getSession();
		Object userId = session.getAttribute("userId");
		String user_id = userId!=null?userId.toString():"";
		String order_detail_id = request.getParameter("order_detail_id");
		String sn_num = request.getParameter("sn_num");
		String rent_days = request.getParameter("rent_days");
		String end_date = request.getParameter("end_date");
		String start_date = request.getParameter("start_date");
		Map<String,String> map = new HashMap<>();
		map.put("order_detail_id",order_detail_id);
		map.put("sn_num",sn_num);
		map.put("rent_days",rent_days);
		map.put("end_date",end_date);
		map.put("start_date",start_date);
		map.put("update_by",user_id);
		String update_date = DateUtil.getCurrentTime();
		map.put("update_date",update_date);
		String msg = leaseService.updOrderRentDetail(map);
		this.returnSuccess(msg);
	}
	
	/**
	 * <pre>leaseOrderDeliver(跟踪修改状态)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:56:52     </pre>
	 */
	public void leaseOrderDeliver(){
		HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String order_detail_id = request.getParameter("order_detail_id");
        String send_status = request.getParameter("send_status");
        String sn_num = request.getParameter("sn_num");
        String end_date = request.getParameter("end_date");
        String order_id = request.getParameter("order_id");
        String tenant_company_id = request.getParameter("tenant_company_id");
        String u_company_id = session.getAttribute("u_companyId").toString();
        Object realnameobj = session.getAttribute("realname");
		String realname = realnameobj != null ? realnameobj.toString() : "";
		Integer u_company_id_int = Integer.valueOf(u_company_id);
        Map<String,String> map = new HashMap<>();
        map.put("order_detail_id",order_detail_id);
        map.put("send_status",send_status);
        map.put("realname",realname);
        map.put("order_id",order_id);
        map.put("end_date",end_date);
        map.put("company_id",u_company_id);
		map.put("is_hq", (u_company_id_int<10)+"");
        map.put("ne_no",sn_num);
        map.put("tenant_company_id",tenant_company_id);
        map.put("update_by",user_id);
        String update_date = DateUtil.getCurrentTime();
        map.put("update_date",update_date);
        String msg = leaseService.leaseOrderDeliver(map);
        this.returnSuccess(msg);
	}
	
	/**
	 * <pre>selectLeaseMonthReportFrom(月度报表)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:57:15     </pre>
	 */
	public void selectLeaseMonthReportFrom(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		String sn_num = request.getParameter("sn_num");
		String charge_num = request.getParameter("charge_num");
		String partner_company = request.getParameter("partner_company");
		String supplier_company = request.getParameter("supplier_company");
		String tenant_company = request.getParameter("tenant_company");
		String rent_status = request.getParameter("rent_status");
		Map<String, String> map = new HashMap<String, String>();
		map.put("start", start);
		map.put("limit", limit);
		map.put("sn_num", sn_num);
		map.put("charge_num", charge_num);
		map.put("partner_company", partner_company);
		map.put("supplier_company", supplier_company);
		map.put("tenant_company", tenant_company);
		map.put("rent_status", rent_status);
		thelogin = leaseService.selectLeaseMonthReportFrom(map);
		Integer count = leaseService.selectLeaseMonthReportFromCount(map);
		this.returnJsonData(thelogin,count);
	
	}
	
	/**
	 * <pre>selectLeaseMonthReportFromDC(月度报表导出)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:57:32     </pre>
	 */
	public void selectLeaseMonthReportFromDC(){
		HttpServletRequest request = this.getHttpServletRequest();
		Map<String, String> map = new HashMap<String, String>();
	    map.put("start", "0");
		map.put("limit", "65535"); 
		List<Map<String, Object>> mapList = leaseService.selectLeaseMonthReportFrom(map);
		for (int i = 0; i < mapList.size(); i++) {
			if (mapList.get(i).get("rent_status") != null) {
				mapList.get(i).put("rent_status", mapList.get(i).get("rent_status").toString());
			}
			if(mapList.get(i).get("rent_status") != null){
				if (mapList.get(i).get("rent_status").toString().equals("0")) {
					mapList.get(i).put("status", "未开始");
				}
				if (mapList.get(i).get("rent_status").toString().equals("1")) {
					mapList.get(i).put("status", "租赁中");
				}
				if (mapList.get(i).get("rent_status").toString().equals("2")) {
					mapList.get(i).put("status", "合同完成");
				}
				if (mapList.get(i).get("rent_status").toString().equals("3")) {
					mapList.get(i).put("status", "已退租");
				}
			}
		}
		String[] columnNames = {"账期（自然月）","应收账款","SN","实收账款","供应方","供应方客户编码","供应方应付","合作方",
				"合作方客户编码","合作方应付","承租方","承租客户编码","承租方应付","收货人姓名","状态","备注"};

		String[] columnFields = {"charge_num","debt_receive","sn_num","debt_true_receive","supplier_company_name","supplier_company_code","supplier_debt_pay","partner_company_name","partner_company_code","partner_debt_pay","tenant_company_name","tenant_company_code","receipt_address",
				"status","remark"};	
		
		String[] mergeFields ={""};
		
		String[] hiddenFields = {""};
		
		this.returnExcel(mapList, columnNames, columnFields,mergeFields, hiddenFields,
		3, 1, "月度报表", "列表", "信息");
	}
	
	//财务审核通过
	public void leaseOrderToexamineTrue(){
		HttpServletRequest request = this.getHttpServletRequest();
        HttpSession session = request.getSession();
        Object userId = session.getAttribute("userId");
        String user_id = userId!=null?userId.toString():"";
        String order_id = request.getParameter("order_id");
        String audit_status = request.getParameter("audit_status");
        String collection_time = request.getParameter("collection_time");
        String collection_amount = request.getParameter("collection_amount");
        String remittance_number = request.getParameter("remittance_number");
        String depreciation_price = request.getParameter("depreciation_price");
        String remark = request.getParameter("remark");
        String order_type = request.getParameter("order_type");
        String tenant_company_id = request.getParameter("tenant_company_id");
        Object realnameobj = session.getAttribute("realname");
		String realname = realnameobj != null ? realnameobj.toString() : "";
        Map<String,String> map = new HashMap<String,String>();
        map.put("realname",realname);
        map.put("tenant_company_id",tenant_company_id);
        map.put("order_id",order_id);
        map.put("order_type",order_type);
        map.put("audit_status",audit_status);
        map.put("collection_time",collection_time);
        map.put("collection_amount",collection_amount);
        map.put("remittance_number",remittance_number);
        map.put("depreciation_price","0");
        map.put("remark",remark);
        map.put("update_by",user_id);
        String update_date = DateUtil.getCurrentTime();
        map.put("update_date",update_date);
        String msg = leaseService.leaseOrderToexamineTrue(map);
        if (msg.equals("success")) {
			super.returnSuccess("成功！");
		}else {
			super.returnFailur("失败");
		}
	}
	
	/**
	 * <pre>selectLeaseOrderDetail(查询明细)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 上午11:59:06     </pre>
	 */
	public void selectLeaseOrderDetail(){
		HttpServletRequest request = this.getHttpServletRequest();
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		String order_id = request.getParameter("order_id");
		String sn_num = request.getParameter("sn_num");
		String start = request.getParameter("start");
		String limit = request.getParameter("limit");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			map = getParameterMap(request);
			map.put("order_id", order_id);
			map.put("sn_num", sn_num);
			map.put("start", start);
			map.put("limit", limit);
			thelogin = leaseService.selectLeaseOrderDetail(map);
			Integer count = leaseService.selectLeaseOrderDetailCount(map);
			this.returnJsonData(thelogin,count);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * <pre>delLeaseOrderNeById(根据detauk_id删除订单设备信息)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 下午1:29:44     </pre>
	 */
	public void delLeaseOrderNeById(){
		HttpServletRequest request = this.getHttpServletRequest();
        String order_detail_id = request.getParameter("order_detail_id");
        String order_id = request.getParameter("order_id");
        Map<String,String> map = new HashMap<String,String>();
        map.put("order_detail_id",order_detail_id);
        map.put("order_id",order_id);
        String msg = leaseService.delLeaseOrderNeById(map);
        String msg1 = leaseService.updPayOrderRentPayCut(map);
        this.returnSuccess(msg);
	}
	
	/**
	 * <pre>delLeaseOrder(订单删除)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 下午1:34:41     </pre>
	 */
	public void delLeaseOrder(){
		HttpServletRequest request = this.getHttpServletRequest();
		String order_id = request.getParameter("order_id");
		Map<String,String> map = new HashMap<String,String>();
		map.put("order_id",order_id);
		String msg = leaseService.delLeaseOrder(map);
		this.returnSuccess(msg);
	}
	
	/**
	 * <pre>selectDetailCountById(根据order—id  查询存在设备数量)   
	 * 创建人：LZB  
	 * 创建时间：2019年3月29日 下午12:00:00     </pre>
	 */
	public void selectDetailCountById(){
		HttpServletRequest request = this.getHttpServletRequest();
		String order_id = request.getParameter("order_id");
		Map<String,String> map = new HashMap<String,String>();
		map.put("order_id",order_id);
		Integer msg = leaseService.selectDetailCountById(map);
		this.returnSuccess(msg.toString());
	}
	
	public void updateLeaseOrderDetail(){
		Map<String, Object> map = new HashMap<String, Object>();
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		String remark = request.getParameter("remark");
		String receipt_address = request.getParameter("receipt_address");
		String tenant_username = request.getParameter("tenant_username");
		String receipt_username = request.getParameter("receipt_username");
		try {	
			//当前登录人（创建人ID）
			Object userIdobj = session.getAttribute("userId");
			String update_by = userIdobj != null ? userIdobj.toString() : "-1";
			map = getParameterMap(request);
			map.put("update_by", update_by);
			map.put("receipt_address",receipt_address);
			map.put("tenant_username",tenant_username);
			map.put("receipt_username",receipt_username);
			map.put("remark",remark);
			String msg = leaseService.updateLeaseOrderDetail(map);
			if (msg.equals("success")) {
				super.returnSuccess("修改成功！");
			}else {
				super.returnFailur("修改失败");
			}
		} catch (Exception e) {
			log.error(e.getMessage());
			super.returnFailur("系统内部出现问题。");
		}
	}
	
	
	
	public void LeaseOrderRentWithdrawal(){
		HttpServletRequest request = this.getHttpServletRequest();
		HttpSession session =request.getSession();
		//当前登录人（创建人ID）
		Object userIdobj = session.getAttribute("userId");
		String update_by = userIdobj != null ? userIdobj.toString() : "-1";
		String order_detail_id = request.getParameter("order_detail_id");
		String sn_num = request.getParameter("sn_num");
		Map<String,String> map = new HashMap<String,String>();
		map.put("order_detail_id",order_detail_id);
		map.put("sn_num",sn_num);
		map.put("update_by",update_by);
		String msg = leaseService.LeaseOrderRentWithdrawal(map);
		this.returnSuccess(msg);
	}
	
	
}
