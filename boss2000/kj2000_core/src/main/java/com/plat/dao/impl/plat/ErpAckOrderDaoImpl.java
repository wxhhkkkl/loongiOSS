package com.plat.dao.impl.plat;

import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.IErpAckOrderDao;

@Repository
public class ErpAckOrderDaoImpl extends SqlSessionDaoSupport implements  IErpAckOrderDao{

	@Override
	public Map<String, Object> getByOrderNo(String orderNo) {
		return  getSqlSession().selectOne("erpAckOrder.getByOrderNo", orderNo); 
	}
}
