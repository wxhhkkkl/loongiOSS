package com.plat.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.plat.dao.IPayOrderDao;
import com.plat.service.IPayOrderService;

@Service
public class PayOrderServiceImpl implements IPayOrderService {

	@Autowired
	private IPayOrderDao payOrderDaoImpl;
	
	@Override
	public void refundInsert(Map<String, Object> map) {
		payOrderDaoImpl.refundInsert(map);
	}

	@Override
	public List<Map<String, Object>> findNoPayOrderByList(List<String> list) {
		return payOrderDaoImpl.findNoPayOrderByList(list);
	}

	@Override
	public void payOrderUpdate(Map<String, Object> map) {
		payOrderDaoImpl.payOrderUpdate(map);
	}

	@Override
	public List<Map<String, Object>> findrefundOrderList(Map<String, String> map) {
		return payOrderDaoImpl.findrefundOrderList(map);
	}

	@Override
	public int findrefundOrderListCnt(Map<String, String> map) {
		return payOrderDaoImpl.findrefundOrderListCnt(map);
	}

	@Override
	public List<Map<String, Object>> findPayChanel() {
		return payOrderDaoImpl.findPayChannel();
	}
	
}
