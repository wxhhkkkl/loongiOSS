/** 
 * <pre>项目名称:kj2000_web 
 * 文件名称:LeaseOrderJob.java 
 * 包名:com.plat.action.quantz 
 * 创建日期:2019年3月26日下午3:40:30 
 * Copyright (c) 2019, yuxy123@gmail.com All Rights Reserved.</pre> 
 */  
package com.plat.action.quantz;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;

import com.plat.service.IDeviceService;
import com.plat.service.ILeaseService;
import com.plat.util.DateUtil;

/** 
 * <pre>项目名称：kj2000_web    
 * 类名称：LeaseOrderJob    
 * 类描述：    定时统计租赁订单月度报表
 * 创建人：LZB
 * 创建时间：2019年3月26日 下午3:40:30           
 * @version </pre>    
 */
public class LeaseOrderJob {
	
	Logger logger = Logger.getLogger(LeaseOrderJob.class);
	
	@Resource
	private ILeaseService leaseService;
	@Resource
	private IDeviceService deviceService;
	
	public void leaseOrderJobTimeoutInvalid(){
		try {
			Date date = new Date();
			SimpleDateFormat smf = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat monthsmf = new SimpleDateFormat("yyyyMMdd");
			String month = smf.format(date);
			String charge_num = monthsmf.format(date);
			Map<String,Object> map = new HashMap<String,Object>();
			map.put("month", month);
			List<Map<String, Object>> orderList = leaseService.selectMonthLeaseOrder(map);
			List<Map<String, Object>> monthOrder = new ArrayList<Map<String, Object>>();
			for (Map<String, Object> ordermap : orderList) {
				Map<String,Object> lmap = new HashMap<String,Object>();
				lmap.put("charge_num", charge_num);
				lmap.putAll(ordermap);
				monthOrder.add(lmap);
			}
			leaseService.addLeaseOrderMonth(monthOrder);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
	}
	
	public synchronized void leaseOrderJobBeOverdueRentWithdrawal(Date date){
		String msg = leaseService.leaseOrderJobBeOverdueRentWithdrawal();
		if (msg.equals("success")) {
			logger.info("租赁订单过期退租执行成功");
		}else {
			logger.info("租赁订单过期退租执行失败");
		}
	}
	
	public void leaseOrderJobBeOverdueRentWithdrawal(){
		Date now = new Date();
		long ni = now.getTime();
		logger.info(DateUtil.format(new Date(ni)));
		Date findDate = new Date(ni);
		leaseOrderJobBeOverdueRentWithdrawal(findDate);
	}
	
	
	public void changeNeStatus(){
		String date = DateUtil.getCurrentDate();
		logger.info(date);
		Map<String, String> map = new HashMap<String, String>();
		map.put("rent_status", "2");
		map.put("expiry_date", date);
		List<Map<String,Object>> neList = deviceService.findRentBusNeInfo(map);
		if(neList==null || neList.size()==0){
			logger.info("changeNeStatus："+date+",no ne change rent_status");
		}
		for(int i=0;i<neList.size();i++){
			Map<String,Object> ne = neList.get(i);
			String ne_id = ne.get("ne_id").toString();
			Map<String,String> nemap = new HashMap<String,String>();
			nemap.put("ne_id", ne_id);
			nemap.put("ne_no", ne.get("ne_no").toString());
			nemap.put("hierarchy", ne.get("hierarchy").toString());
			nemap.put("update_time", DateUtil.getCurrentTime());
			nemap.put("company_id", ne.get("company_id").toString());
			nemap.put("rent_status", "1");
			String msg = deviceService.updateNeInfo(nemap);
			nemap.put("COMPANY_ID", ne.get("company_id").toString());
			nemap.put("USER_NAME", "system");
			nemap.put("FUN_NAME", "定时退租");
			nemap.put("FUN_ID", "0802");
			if(msg.equals("success")){
				nemap.put("IS_SUCCESS", "1");
			}else {
				nemap.put("IS_SUCCESS", "2");
			}
			deviceService.addDeviceOpreLog(nemap);
		}
	}
	
	
	public void changeNeStatus_old(){
		String date = DateUtil.getCurrentDate();
		logger.info(date);
		Map<String, String> map = new HashMap<String, String>();
		map.put("rent_status", "2");
		map.put("expiry_date", date);
		List<Map<String,Object>> neList = deviceService.findRentBusNeInfo(map);
		if(neList==null || neList.size()==0){
			logger.info("changeNeStatus："+date+",no ne change rent_status");
		}
		for(int i=0;i<neList.size();i++){
			Map<String,Object> ne = neList.get(i);
			String ne_id = ne.get("ne_id").toString();
			Map<String,String> nemap = new HashMap<String,String>();
			nemap.put("ne_id", ne_id);
			nemap.put("ne_no", ne.get("ne_no").toString());
			nemap.put("hierarchy", ne.get("hierarchy").toString());
			nemap.put("update_time", DateUtil.getCurrentTime());
			nemap.put("company_id", ne.get("company_id").toString());
			nemap.put("rent_status", "1");
			String msg = deviceService.updateNeInfo(nemap);
			nemap.put("COMPANY_ID", ne.get("company_id").toString());
			nemap.put("USER_NAME", "system");
			nemap.put("FUN_NAME", "定时退租");
			nemap.put("FUN_ID", "0802");
			if(msg.equals("success")){
				nemap.put("IS_SUCCESS", "1");
			}else {
				nemap.put("IS_SUCCESS", "2");
			}
			deviceService.addDeviceOpreLog(nemap);
		}
		
		
		
		
	}
}
