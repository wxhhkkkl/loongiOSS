package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IPayOrderDao;

@Repository
public class PayOrderDao extends SqlSessionDaoSupport implements IPayOrderDao {

	@Override
	public void refundInsert(Map<String, Object> map) {
		this.getSqlSession().insert("payOrder.refundInsert",map);
	}

	@Override
	public List<Map<String, Object>> findNoPayOrderByList(List<String> list) {
		return this.getSqlSession().selectList("payOrder.findNoPayOrderByList",list);
	}

	@Override
	public void payOrderUpdate(Map<String, Object> map) {
		this.getSqlSession().update("payOrder.payOrderUpdate",map);
	}

	@Override
	public List<Map<String, Object>> findrefundOrderList(Map<String, String> map) {
		return this.getSqlSession().selectList("payOrder.findrefundOrderList",map);
	}

	@Override
	public Integer findrefundOrderListCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("payOrder.findrefundOrderListCnt",map);
	}

	@Override
	public List<Map<String, Object>> findPayChannel() {
		return this.getSqlSession().selectList("payOrder.findPayChannel");
	}

	@Override
	public List<Map<String, Object>> findAllPayChennel() {
		return this.getSqlSession().selectList("payOrder.findAllPayChannel");
	}

	@Override
	public List<Map<String, Object>> findAllPayOrderToCheck(Map<String, String> map) {
		return this.getSqlSession().selectList("payOrder.findPayOrderToCheck",map);
	}

	@Override
	public List<Map<String, Object>> findDevicePayChannel() {
		return this.getSqlSession().selectList("payOrder.findDevicePayChannel");
	}

	@Override
	public List<Map<String, Object>> findAllSaasInfo() {
		return this.getSqlSession().selectList("payOrder.findAllSaasInfo");
	}
}
