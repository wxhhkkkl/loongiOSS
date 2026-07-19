package com.kangjia.modules.service.market.paymentGoodsDetail.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.market.paymentGoodsDetail.entity.PaymentGoodsDetail;
import com.kangjia.modules.service.market.paymentGoodsDetail.service.IPaymentGoodsDetailService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 商品子订单
 * @Author: jeecg-boot
 * @Date:   2022-01-19
 * @Version: V1.0
 */
@Slf4j
@Api(tags="商品子订单")
@RestController
@RequestMapping("/market/paymentGoodsDetail")
public class PaymentGoodsDetailController {
	@Autowired
	private IPaymentGoodsDetailService paymentGoodsDetailService;
	
	
	/**
	  * 通过order_id查询
	 * @param id
	 * @return
	 */
	@ApiOperation(value="商品子订单-通过order_id查询", notes="商品子订单-通过order_id查询")
	@PostMapping(value = "/queryByOrderId")
	public Result<List<PaymentGoodsDetail>> queryById(@RequestParam(name="goodsOrderId",required=true) Integer goodsOrderId) {
		Result<List<PaymentGoodsDetail>> result = new Result<List<PaymentGoodsDetail>>();
		LambdaQueryWrapper<PaymentGoodsDetail> query = Wrappers.lambdaQuery();
		query.eq(PaymentGoodsDetail::getGoodsOrderId, goodsOrderId);
		List<PaymentGoodsDetail> list = paymentGoodsDetailService.list(query);
		result.setResult(list);
		result.success("查询成功");
		return result;
	}
	
}
