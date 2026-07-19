package com.kangjia.modules.service.market.paymentGoodsPayOrder.service.impl;

import com.kangjia.modules.service.market.paymentGoodsPayOrder.entity.PaymentGoodsPayOrder;
import com.kangjia.modules.service.market.paymentGoodsPayOrder.mapper.PaymentGoodsPayOrderMapper;
import com.kangjia.modules.service.market.paymentGoodsPayOrder.service.IPaymentGoodsPayOrderService;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 支付商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-12-17
 * @Version: V1.0
 */
@Service
public class PaymentGoodsPayOrderServiceImpl extends ServiceImpl<PaymentGoodsPayOrderMapper, PaymentGoodsPayOrder> implements IPaymentGoodsPayOrderService {

	@Override
	public List<Map<String, Object>> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return baseMapper.queryPageListCount(map);
	}

	@Override
	public Map<String, Object> totalCount(Map<String, Object> map) {
		return baseMapper.totalCount(map);
	}

}
