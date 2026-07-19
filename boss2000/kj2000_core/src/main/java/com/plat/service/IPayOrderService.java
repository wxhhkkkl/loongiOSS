package com.plat.service;

import java.util.List;
import java.util.Map;

public interface IPayOrderService {

	public void refundInsert(Map<String,Object> map);
	
	public List<Map<String,Object>> findNoPayOrderByList(List<String> list);
	
	public void payOrderUpdate(Map<String,Object> map);
	
	public List<Map<String,Object>> findrefundOrderList(Map<String,String> map);
	
	public int findrefundOrderListCnt(Map<String,String> map);
	public List<Map<String,Object>> findPayChanel(); 

}
