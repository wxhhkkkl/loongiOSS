package com.kangjia.modules.service.erp.erpChangeNeOrder.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.erp.erpChangeNeOrder.entity.ErpChangeNeOrder;
import com.kangjia.modules.service.erp.erpChangeNeOrder.mapper.ErpChangeNeOrderMapper;
import com.kangjia.modules.service.erp.erpChangeNeOrder.service.IErpChangeNeOrderService;

/**
 * @Description: ERP设备分销记录单
 * @Author: jeecg-boot
 * @Date:   2021-07-08
 * @Version: V1.0
 */
@Service
public class ErpChangeNeOrderServiceImpl extends ServiceImpl<ErpChangeNeOrderMapper, ErpChangeNeOrder> implements IErpChangeNeOrderService {

	@Override
	public List<ErpChangeNeOrder> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return baseMapper.queryPageListCount(map);
	}
}
