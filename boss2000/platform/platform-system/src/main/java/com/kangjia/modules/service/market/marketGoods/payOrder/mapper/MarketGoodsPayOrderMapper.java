package com.kangjia.modules.service.market.marketGoods.payOrder.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.market.marketGoods.payOrder.entity.MarketGoodsPayOrder;

/**
 * @Description: 营销商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-06-21
 * @Version: V1.0
 */
public interface MarketGoodsPayOrderMapper extends BaseMapper<MarketGoodsPayOrder> {

	List<Map<String, Object>> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

	Map<String, Object> totalCount(Map<String, Object> map);

}
