/** 
 * <pre>项目名称:kj2000_core 
 * 文件名称:LeaseServiceImpl.java 
 * 包名:com.plat.service.impl.plat 
 * 创建日期:2019年3月19日下午6:47:07 
 * Copyright (c) 2019, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.xwork.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.ILeaseDao;
import com.plat.dao.IOrgUserDao;
import com.plat.service.IDeviceService;
import com.plat.service.ILeaseService;
import com.plat.util.Common;
import com.plat.util.DateUtil;

/** 
 * <pre>项目名称：kj2000_core    
 * 类名称：LeaseServiceImpl    
 * 类描述：    
 * 创建人：LZB
 * 创建时间：2019年3月19日 下午6:47:07           
 * @version </pre>    
 */
@Service
public class LeaseServiceImpl implements ILeaseService {
	
	Logger log = Logger.getLogger(getClass());
	
	@Resource
	private ILeaseDao leaseDao;
	@Resource
	private IOrgUserDao orgmgrDao;
	@Resource
	private IDeviceService deviceservice;

	@Override
	public Map<String, String> findCompanyCodeByCompanyId(String companyId) {
		Map<String, String> map = leaseDao.findCompanyCodeByCompanyId(companyId);
		String company_code = MapUtils.getString(map, "company_code");
		if (StringUtils.isBlank(company_code)) {
			company_code = "null";
			map.put("company_code", company_code);
		}
		return map;
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderBusinessAffairs(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderBusinessAffairs(map);
	}

	@Override
	public Integer selectLeaseOrderBusinessAffairsCount(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderBusinessAffairsCount(map);
	}

	@Override
	@Transactional
	public String addLeaseOrder(Map<String, Object> map) {
		String order_id = MapUtils.getString(map, "order_id");
		String partner_company_id = MapUtils.getString(map, "partner_company_id");
		String up_partner_company_id = MapUtils.getString(map, "up_partner_company_id");
		if (StringUtils.isBlank(partner_company_id)) {
			map.put("partner_company_id", up_partner_company_id);
		}
		String tenant_company_id = MapUtils.getString(map, "tenant_company_id");
		String up_tenant_company_id = MapUtils.getString(map, "up_tenant_company_id");
		if (StringUtils.isBlank(tenant_company_id)) {
			map.put("tenant_company_id", up_tenant_company_id);
		}
		Integer msg = 0;
		if (StringUtils.isNotBlank(order_id)) {
			msg = leaseDao.updateLeaseOrder(map);
		}else {
			msg = leaseDao.addLeaseOrder(map);
		}
		if(msg > 0){
			return Common.SUCCESS;
		}else{
			return Common.FAILURE;
		}
	}

	@Override
	@Transactional
	public String leaseOrderToexamine(Map<String, String> map) {
		Integer rows = leaseDao.leaseOrderToexamine(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	@Transactional
	public String updOrderRentDetail(Map<String, String> map) {
		Integer rows = leaseDao.updOrderRentDetail(map);
		Integer rows1 = leaseDao.updDeviceExpiryDate(map);
		if(rows1>0 && rows>0){
			return Common.SUCCESS;
		}else{
			return Common.FAILURE;
		}
	}
	@Override
	@Transactional
	public String updPayOrderRentPayCut(Map<String, String> map) {
		Integer rows = leaseDao.updPayOrderRentPayCut(map);
		if(rows>0){
			return Common.SUCCESS;
		}else{
			return Common.FAILURE;
		}
	}

	@Override
	public List<Map<String, Object>> selectLeaseMonthReportFrom(Map<String, String> map) {
		return leaseDao.selectLeaseMonthReportFrom(map);
	}

	@Override
	public Integer selectLeaseMonthReportFromCount(Map<String, String> map) {
		return leaseDao.selectLeaseMonthReportFromCount(map);
	}

	@Override
	@Transactional
	public String leaseOrderDeliver(Map<String, String> map) {
		//发货
		Integer rows = leaseDao.leaseOrderDeliver(map);
		String send_status = MapUtils.getString(map, "send_status");
		String end_date = MapUtils.getString(map, "end_date");
		Map<String,Object> ne = deviceservice.findNeByNeNo(map);
		if(ne==null){
			return Common.FAILURE;
		}
		String ne_id=ne.get("ne_id").toString();
		map.put("ne_id", ne_id);
		map.put("end_date", end_date);
		map.put("rent_status", "2");
		if (send_status.equals("2")) {
			//确认收货后更改状态
			Map<String,String> newMap = new HashMap<String,String>();
			newMap.put("ne_id_batch", ne_id);
			newMap.put("oper_type", "2");
			newMap.put("update_date", MapUtils.getString(map, "update_date"));
			newMap.put("create_user", MapUtils.getString(map, "realname"));
			newMap.put("update_by", MapUtils.getString(map, "update_by"));
			newMap.put("target_company_id", MapUtils.getString(map, "tenant_company_id"));
			newMap.put("source_company_id", ne.get("company_id").toString());
			//调用设备分销
			deviceservice.reverseNeToCmp(newMap);
			//修改收货后状态
			rows = leaseDao.updateLeaseOrderStatus(map);
		}
		//修改设备租赁状态
		deviceservice.updateNeLeaseStatus(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	
	@Override
	public String addLeaseOrderDetail(Map<String, Object> map) {
		String ne_sn = MapUtils.getString(map, "ne_sn");
		String order_id = MapUtils.getString(map, "order_id");
		String order_price = MapUtils.getString(map, "order_price");
		map.put("order_id", order_id);
		String[] snList = ne_sn.split(",");
		Integer sn_count = leaseDao.selectLeaseOrderDetailCutByOrderId(order_id);
		Integer snListCut = snList.length;
		Integer pay_count = 0;
		if (sn_count!=null) {
			 pay_count = sn_count+snListCut;
		}else {
			pay_count=snListCut;
		}
		map.put("pay_count", pay_count);
		map.put("pay_price", order_price);
		leaseDao.updateLeaseOrder(map);
		List<Map<String, Object>> list = new ArrayList<Map<String,Object>>();
		for (String sn_num : snList) {
			Map<String, Object> newMap = new HashMap<String, Object>();
			newMap.putAll(map);
			newMap.put("sn_num", sn_num);
			newMap.put("rent_status", 0);
			newMap.put("send_status", 0);
			list.add(newMap);
		}
		Integer msg = leaseDao.addLeaseOrderDetail(list);
		if(msg > 0){
			return Common.SUCCESS;
		}else{
			return Common.FAILURE;
		}
	}

	@Override
	public String leaseOrderToexamineTrue(Map<String, String> map) {
		String order_type = MapUtils.getString(map, "order_type");
		String order_id = MapUtils.getString(map, "order_id");
		Map<String, String> orderIdMap = leaseDao.selectorderDetailIdByOrderId(order_id);
		String order_detail_id = MapUtils.getString(orderIdMap, "order_detail_id");
		map.put("order_detail_id", order_detail_id);
		List<Map<String, String>> leaseNeMap = leaseDao.selectLeaseNeRenewal(map);
		if (order_type.equals("2")) {
			map.put("send_status", "2");
			for (Map<String, String> neMap : leaseNeMap) {
				map.put("ne_no", MapUtils.getString(neMap, "sn_num"));
				leaseOrderDeliver(map);
			}
		}
		Integer rows = leaseDao.leaseOrderToexamineTrue(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

//	@Override
//	public List<Map<String, Object>> selectMonthLeaseOrder(String month) {
//		return leaseDao.selectMonthLeaseOrder(month);
//	}

	@Override
	public void addLeaseOrderMonth(List<Map<String, Object>> monthOrderList) {
		leaseDao.addLeaseOrderMonth(monthOrderList);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderDetail(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderDetail(map);
	}

	@Override
	public Integer selectLeaseOrderDetailCount(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderDetailCount(map);
	}

	@Override
	public String delLeaseOrderNeById(Map<String, String> map) {
		Integer rows = leaseDao.delLeaseOrderNeById(map);
		if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	@Transactional
	public String delLeaseOrder(Map<String, String> map) {
		leaseDao.delLeaseOrderNe(map);
		Integer rows = leaseDao.delLeaseOrder(map);
		if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public Integer selectDetailCountById(Map<String, String> map) {
		return leaseDao.selectDetailCountById(map);
	}

	@Override
	public String leaseOrderJobBeOverdueRentWithdrawal() {
		List<Map<String,Object>> lmap = leaseDao.selectBeOverdueLeaseOrder();
		Integer rows = null;
		String sn_num = "";
		for (Map<String, Object> map : lmap) {
			String order_detail_id = MapUtils.getString(map, "order_detail_id");
			sn_num += MapUtils.getString(map, "sn_num")+",";
			rows = leaseDao.leaseOrderDetailBeOverdue(order_detail_id);
		}
		rows = deviceservice.leaseOrderJobRentWithdrawal(sn_num);
		if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public String updateLeaseOrderDetail(Map<String, Object> map) {
		Integer rows = leaseDao.updateLeaseOrderDetail(map);
		if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderFinance(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderFinance(map);
	}

	@Override
	public Integer selectLeaseOrderFinanceCount(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderFinanceCount(map);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderDeliver(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderDeliver(map);
	}

	@Override
	public Integer selectLeaseOrderDeliverCount(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderDeliverCount(map);
	}

	@Override
	public List<Map<String, Object>> selectLeaseOrderAll(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderAll(map);
	}

	@Override
	public Integer selectLeaseOrderAllCount(Map<String, Object> map) {
		return leaseDao.selectLeaseOrderAllCount(map);
	}

	@Override
	public String LeaseOrderRentWithdrawal(Map<String, String> map) {
		String ne_no = MapUtils.getString(map, "sn_num");
		String update_by = MapUtils.getString(map, "update_by");
		String neid = deviceservice.selectNeIdBySnNum(ne_no);
		deviceservice.updateLeaseNeRentWithdrawal(neid);
		Integer msg = leaseDao.LeaseOrderRentWithdrawal(map);
		String update_date = DateUtil.getCurrentTime();
		log.info(update_date+","+neid+"  退租，操作人："+update_by);
		if(msg > 0){
			return Common.SUCCESS;
		}else{
			return Common.FAILURE;
		}
	}

	@Override
	public List<Map<String, Object>> selectMonthLeaseOrder(Map<String, Object> map) {
		return leaseDao.selectMonthLeaseOrder(map);
	}

}
