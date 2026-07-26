package com.kangjia.modules.service.market.paymentGoodsPayOrder.service;

import com.kangjia.modules.service.market.paymentGoodsPayOrder.entity.PaymentGoodsPayOrder;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 支付商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-12-17
 * @Version: V1.0
 */
public interface IPaymentGoodsPayOrderService extends IService<PaymentGoodsPayOrder> {

	List<Map<String, Object>> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

	Map<String, Object> totalCount(Map<String, Object> map);

}
