/** 
 * <pre>项目名称:kj2000_core 
 * 文件名称:LeaseDaoImpl.java 
 * 包名:com.plat.dao.impl 
 * 创建日期:2019年3月19日下午6:50:44 
 * Copyright (c) 2019, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.ILeaseDao;

/** 
 * <pre>项目名称：kj2000_core    
 * 类名称：LeaseDaoImpl    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2019年3月19日 下午6:50:44           
 * @version </pre>    
 */
@Repository
public class LeaseDaoImpl extends SqlSessionDaoSupport implements ILeaseDao {

	@Override
	public Map<String, String> findCompanyCodeByCompanyId(String companyId) {
		return this.getSqlSession().selectOne("lease.findCompanyCodeByCompanyId", companyId);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderBusinessAffairs(Map<String, Object> map) {
		return this.getSqlSession().selectList("lease.selectLeaseOrderBusinessAffairs",map);
	}

	@Override
	public Integer selectLeaseOrderBusinessAffairsCount(Map<String, Object> map) {
		return this.getSqlSession().selectOne("lease.selectLeaseOrderBusinessAffairsCount",map);
	}

	@Override
	public Integer addLeaseOrder(Map<String, Object> map) {
		return this.getSqlSession().insert("lease.addLeaseOrder",map);
	}

	@Override
	public Integer leaseOrderToexamine(Map<String, String> map) {
		return this.getSqlSession().update("lease.leaseOrderToexamine",map);
	}
	@Override
	public Integer updOrderRentDetail(Map<String, String> map) {
		return this.getSqlSession().update("lease.updOrderRentDetail",map);
	}
	@Override
	public Integer updDeviceExpiryDate(Map<String, String> map) {
		return this.getSqlSession().update("lease.updDeviceExpiryDate",map);
	}
	@Override
	public Integer updPayOrderRentPayCut(Map<String, String> map) {
		return this.getSqlSession().update("lease.updPayOrderRentPayCut",map);
	}

	@Override
	public Integer addLeaseOrderDetail(List<Map<String, Object>> list) {
		return this.getSqlSession().insert("lease.addLeaseOrderDetail",list);
	}

	@Override
	public List<Map<String, Object>> selectLeaseMonthReportFrom(Map<String, String> map) {
		return this.getSqlSession().selectList("lease.selectLeaseMonthReportFrom",map);
	}

	@Override
	public Integer selectLeaseMonthReportFromCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("lease.selectLeaseMonthReportFromCount",map);
	}

	@Override
	public Integer leaseOrderDeliver(Map<String, String> map) {
		return this.getSqlSession().update("lease.leaseOrderDeliver",map);
	}

	@Override
	public Integer leaseOrderToexamineTrue(Map<String, String> map) {
		return this.getSqlSession().update("lease.leaseOrderToexamineTrue",map);
	}

//	@Override
//	public List<Map<String, Object>> selectMonthLeaseOrder(String month) {
//		return this.getSqlSession().selectList("lease.selectMonthLeaseOrder",month);
//	}

	@Override
	public void addLeaseOrderMonth(List<Map<String, Object>> monthOrderList) {
		this.getSqlSession().insert("lease.addLeaseOrderMonth",monthOrderList);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderDetail(Map<String, Object> map) {
		return this.getSqlSession().selectList("lease.selectLeaseOrderDetail",map);
	}

	@Override
	public Integer selectLeaseOrderDetailCount(Map<String, Object> map) {
		return this.getSqlSession().selectOne("lease.selectLeaseOrderDetailCount",map);
	}

	@Override
	public Integer delLeaseOrderNeById(Map<String, String> map) {
		return this.getSqlSession().delete("lease.delLeaseOrderNeById",map);
	}

	@Override
	public Integer delLeaseOrder(Map<String, String> map) {
		return this.getSqlSession().delete("lease.delLeaseOrder",map);
	}

	@Override
	public Integer selectDetailCountById(Map<String, String> map) {
		return this.getSqlSession().selectOne("lease.selectDetailCountById",map);
	}

	@Override
	public void delLeaseOrderNe(Map<String, String> map) {
		this.getSqlSession().delete("lease.delLeaseOrderNe",map);
	}

	@Override
	public List<Map<String, Object>> selectBeOverdueLeaseOrder() {
		return this.getSqlSession().selectList("lease.selectBeOverdueLeaseOrder");
	}

	@Override
	public Integer leaseOrderDetailBeOverdue(String order_detail_id) {
		return this.getSqlSession().update("lease.leaseOrderDetailBeOverdue",order_detail_id);
	}

	@Override
	public Integer updateLeaseOrderDetail(Map<String, Object> map) {
		return this.getSqlSession().update("lease.updateLeaseOrderDetail",map);
	}

	@Override
	public Integer updateLeaseOrderStatus(Map<String, String> map) {
		return this.getSqlSession().update("lease.updateLeaseOrderStatus",map);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderFinance(Map<String, Object> map) {
		return this.getSqlSession().selectList("lease.selectLeaseOrderFinance",map);
	}

	@Override
	public Integer selectLeaseOrderFinanceCount(Map<String, Object> map) {
		return this.getSqlSession().selectOne("lease.selectLeaseOrderFinanceCount",map);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderDeliver(Map<String, Object> map) {
		return this.getSqlSession().selectList("lease.selectLeaseOrderDeliver",map);
	}

	@Override
	public Integer selectLeaseOrderDeliverCount(Map<String, Object> map) {
		return this.getSqlSession().selectOne("lease.selectLeaseOrderDeliverCount",map);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderAll(Map<String, Object> map) {
		return this.getSqlSession().selectList("lease.selectLeaseOrderAll",map);
	}

	@Override
	public Integer selectLeaseOrderAllCount(Map<String, Object> map) {
		return this.getSqlSession().selectOne("lease.selectLeaseOrderAllCount",map);
	}

	@Override
	public Integer LeaseOrderRentWithdrawal(Map<String, String> map) {
		return this.getSqlSession().update("lease.LeaseOrderRentWithdrawal",map);
	}

	@Override
	public Integer updateLeaseOrder(Map<String, Object> map) {
		return this.getSqlSession().update("lease.updateLeaseOrder",map);
	}

	@Override
	public List<Map<String, Object>> selectMonthLeaseOrder(Map<String, Object> map) {
		return this.getSqlSession().selectList("lease.selectMonthLeaseOrder",map);
	}

	@Override
	public List<Map<String, String>> selectLeaseNeRenewal(Map<String, String> map) {
		return this.getSqlSession().selectList("lease.selectLeaseNeRenewal",map);
	}

	@Override
	public Map<String, String> selectorderDetailIdByOrderId(String order_id) {
		return this.getSqlSession().selectOne("lease.selectorderDetailIdByOrderId",order_id);
	}

	@Override
	public Integer selectLeaseOrderDetailCutByOrderId(String order_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("lease.selectLeaseOrderDetailCutByOrderId",order_id);
	}


}
