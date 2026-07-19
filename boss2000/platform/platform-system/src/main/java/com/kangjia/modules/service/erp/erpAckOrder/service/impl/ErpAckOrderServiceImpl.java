package com.kangjia.modules.service.erp.erpAckOrder.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.erp.erpAckOrder.entity.ErpAckOrder;
import com.kangjia.modules.service.erp.erpAckOrder.mapper.ErpAckOrderMapper;
import com.kangjia.modules.service.erp.erpAckOrder.service.IErpAckOrderService;

/**
 * @Description: 设备流确认单
 * @Author: jeecg-boot
 * @Date:   2021-06-25
 * @Version: V1.0
 */
@Service
public class ErpAckOrderServiceImpl extends ServiceImpl<ErpAckOrderMapper, ErpAckOrder> implements IErpAckOrderService {

	@Override
	public List<ErpAckOrder> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return baseMapper.queryPageListCount(map);
	}
	@Override
	public boolean addErpAckOrder(ErpAckOrder erpAckOrder) {
		Date date = new Date();
		String reverseTypeStr ="BFH_";
		if(erpAckOrder.getReverseType()==1) {
			reverseTypeStr ="BTH_";
		}
		String orderNum = reverseTypeStr+date.getTime();
		erpAckOrder.setOrderNo(orderNum);
		erpAckOrder.setCreateDate(date);
		if(erpAckOrder.getOrderTime()==null) {
			erpAckOrder.setOrderTime(date);
		}
		return this.save(erpAckOrder);
	}
	
}
