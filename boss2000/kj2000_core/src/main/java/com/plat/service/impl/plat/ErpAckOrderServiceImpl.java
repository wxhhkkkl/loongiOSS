package com.plat.service.impl.plat;

import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.plat.dao.plat.IErpAckOrderDao;
import com.plat.service.plat.IErpAckOrderService;

@Service
public class ErpAckOrderServiceImpl implements IErpAckOrderService {
	@Resource
	private IErpAckOrderDao erpAckOrderDao;
	
	
	@Override
	public Map<String, Object> getByOrderNo(String orderNo) {
		return this.erpAckOrderDao.getByOrderNo(orderNo);
	}

	
}
