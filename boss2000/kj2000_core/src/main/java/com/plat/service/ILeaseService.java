/** 
 * <pre>项目名称:kj2000_core 
 * 文件名称:ILeaseService.java 
 * 包名:com.plat.service 
 * 创建日期:2019年3月19日下午6:45:31 
 * Copyright (c) 2019, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.service;

import java.util.List;
import java.util.Map;

/** 
 * <pre>项目名称：kj2000_core    
 * 类名称：ILeaseService    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2019年3月19日 下午6:45:31           
 * @version </pre>    
 */
public interface ILeaseService {

	Map<String, String> findCompanyCodeByCompanyId(String companyId);

	List<Map<String, Object>> selectLeaseOrderBusinessAffairs(Map<String, Object> map);

	Integer selectLeaseOrderBusinessAffairsCount(Map<String, Object> map);

	String addLeaseOrder(Map<String, Object> map);

	String leaseOrderToexamine(Map<String, String> map);

	List<Map<String, Object>> selectLeaseMonthReportFrom(Map<String, String> map);

	Integer selectLeaseMonthReportFromCount(Map<String, String> map);

	String leaseOrderDeliver(Map<String, String> map);

	String addLeaseOrderDetail(Map<String, Object> map);

	String leaseOrderToexamineTrue(Map<String, String> map);

//	List<Map<String, Object>> selectMonthLeaseOrder(String month);

	void addLeaseOrderMonth(List<Map<String, Object>> monthOrderList);

	List<Map<String, Object>> selectLeaseOrderDetail(Map<String, Object> map);

	Integer selectLeaseOrderDetailCount(Map<String, Object> map);

	String delLeaseOrderNeById(Map<String, String> map);

	String delLeaseOrder(Map<String, String> map);

	Integer selectDetailCountById(Map<String, String> map);

	String leaseOrderJobBeOverdueRentWithdrawal();

	String updateLeaseOrderDetail(Map<String, Object> map);

	List<Map<String, Object>> selectLeaseOrderFinance(Map<String, Object> map);

	Integer selectLeaseOrderFinanceCount(Map<String, Object> map);

	List<Map<String, Object>> selectLeaseOrderDeliver(Map<String, Object> map);

	Integer selectLeaseOrderDeliverCount(Map<String, Object> map);

	List<Map<String, Object>> selectLeaseOrderAll(Map<String, Object> map);

	Integer selectLeaseOrderAllCount(Map<String, Object> map);

	String LeaseOrderRentWithdrawal(Map<String, String> map);

	List<Map<String, Object>> selectMonthLeaseOrder(Map<String, Object> map);

	String updOrderRentDetail(Map<String, String> map);

	String updPayOrderRentPayCut(Map<String, String> map);

}
