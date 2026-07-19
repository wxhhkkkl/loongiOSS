package com.kangjia.modules.service.market.marketGoods.payOrder.service.impl;

import com.kangjia.modules.service.market.marketGoods.payOrder.entity.MarketGoodsPayOrder;
import com.kangjia.modules.service.market.marketGoods.payOrder.mapper.MarketGoodsPayOrderMapper;
import com.kangjia.modules.service.market.marketGoods.payOrder.service.IMarketGoodsPayOrderService;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 营销商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-06-21
 * @Version: V1.0
 */
@Service
public class MarketGoodsPayOrderServiceImpl extends ServiceImpl<MarketGoodsPayOrderMapper, MarketGoodsPayOrder> implements IMarketGoodsPayOrderService {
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
