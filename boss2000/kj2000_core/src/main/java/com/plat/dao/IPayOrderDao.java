package com.plat.dao;

import java.util.List;
import java.util.Map;

public interface IPayOrderDao {
	public void refundInsert(Map<String,Object> map);
	
	public List<Map<String,Object>> findNoPayOrderByList(List<String> list);
	
	public void payOrderUpdate(Map<String,Object> map);
	
	public List<Map<String,Object>> findrefundOrderList(Map<String,String> map);	
	
	public Integer findrefundOrderListCnt(Map<String,String> map);
	
	public List<Map<String,Object>> findPayChannel();

	public List<Map<String,Object>> findAllPayChennel();

	public List<Map<String,Object>> findAllPayOrderToCheck(Map<String,String> map);

	public List<Map<String,Object>> findDevicePayChannel();

	public List<Map<String,Object>> findAllSaasInfo();
}
