package com.plat.service.impl.plat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.ISalePayOrderDao;
import com.plat.service.plat.ISalePayOrderService;
import com.plat.util.Common;

@Service
public class SalePayOrderServiceImpl implements ISalePayOrderService {
	private Logger logger = Logger.getLogger(SalePayOrderServiceImpl.class);
	@Resource
	private ISalePayOrderDao salePayOrderDao;
	
	@Override
	public List<Map<String, Object>> findSalePayOrderList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return  salePayOrderDao.findSalePayOrderList(map);
	}
	@Override
	public Integer findSalePayOrderListCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return salePayOrderDao.findSalePayOrderListCnt(map);
	}
	@Override
	public String saveSalePayOrder(Map<String, Object> spo) {
		int rows = salePayOrderDao.saveSalePayOrder(spo);
		return rows > 0 ? Common.SUCCESS : Common.FAILURE;
	}
	
}
