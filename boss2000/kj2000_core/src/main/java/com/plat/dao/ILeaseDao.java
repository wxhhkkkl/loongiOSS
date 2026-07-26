/** 
 * <pre>项目名称:kj2000_core 
 * 文件名称:ILeaseDao.java 
 * 包名:com.plat.dao 
 * 创建日期:2019年3月19日下午6:50:08 
 * Copyright (c) 2019, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.dao;

import java.util.List;
import java.util.Map;

/** 
 * <pre>项目名称：kj2000_core    
 * 类名称：ILeaseDao    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2019年3月19日 下午6:50:08           
 * @version </pre>    
 */
public interface ILeaseDao {

	Map<String, String> findCompanyCodeByCompanyId(String companyId);

	List<Map<String, Object>> selectLeaseOrderBusinessAffairs(Map<String, Object> map);

	Integer selectLeaseOrderBusinessAffairsCount(Map<String, Object> map);

	Integer addLeaseOrder(Map<String, Object> map);

	Integer leaseOrderToexamine(Map<String, String> map);

	Integer addLeaseOrderDetail(List<Map<String, Object>> list);

	List<Map<String, Object>> selectLeaseMonthReportFrom(Map<String, String> map);

	Integer selectLeaseMonthReportFromCount(Map<String, String> map);

	Integer leaseOrderDeliver(Map<String, String> map);

	Integer leaseOrderToexamineTrue(Map<String, String> map);

//	List<Map<String, Object>> selectMonthLeaseOrder(String month);

	void addLeaseOrderMonth(List<Map<String, Object>> monthOrderList);

	List<Map<String, Object>> selectLeaseOrderDetail(Map<String, Object> map);

	Integer selectLeaseOrderDetailCount(Map<String, Object> map);

	Integer delLeaseOrderNeById(Map<String, String> map);

	Integer delLeaseOrder(Map<String, String> map);

	Integer selectDetailCountById(Map<String, String> map);

	void delLeaseOrderNe(Map<String, String> map);

	List<Map<String, Object>> selectBeOverdueLeaseOrder();

	Integer leaseOrderDetailBeOverdue(String order_detail_id);

	Integer updateLeaseOrderDetail(Map<String, Object> map);

	Integer updateLeaseOrderStatus(Map<String, String> map);

	List<Map<String, Object>> selectLeaseOrderFinance(Map<String, Object> map);

	Integer selectLeaseOrderFinanceCount(Map<String, Object> map);

	List<Map<String, Object>> selectLeaseOrderDeliver(Map<String, Object> map);

	Integer selectLeaseOrderDeliverCount(Map<String, Object> map);

	List<Map<String, Object>> selectLeaseOrderAll(Map<String, Object> map);

	Integer selectLeaseOrderAllCount(Map<String, Object> map);

	Integer LeaseOrderRentWithdrawal(Map<String, String> map);

	Integer updateLeaseOrder(Map<String, Object> map);

	List<Map<String, Object>> selectMonthLeaseOrder(Map<String, Object> map);

	List<Map<String, String>> selectLeaseNeRenewal(Map<String, String> map);

	Map<String, String> selectorderDetailIdByOrderId(String order_id);

	Integer updOrderRentDetail(Map<String, String> map);

	Integer updDeviceExpiryDate(Map<String, String> map);

	Integer selectLeaseOrderDetailCutByOrderId(String order_id);

	Integer updPayOrderRentPayCut(Map<String, String> map);

}
