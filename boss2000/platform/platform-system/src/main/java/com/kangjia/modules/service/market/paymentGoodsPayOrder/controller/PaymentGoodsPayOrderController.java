package com.kangjia.modules.service.market.paymentGoodsPayOrder.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kangjia.common.api.vo.PageData;
import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.service.ICompanyService;
import com.kangjia.modules.service.market.paymentGoodsPayOrder.entity.PaymentGoodsPayOrder;
import com.kangjia.modules.service.market.paymentGoodsPayOrder.service.IPaymentGoodsPayOrderService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

 /**
 * @Description: 支付商品订单表
 * @Author: jeecg-boot
 * @Date:   2021-12-17
 * @Version: V1.0
 */
@Slf4j
@Api(tags="支付商品订单表")
@RestController
@RequestMapping("/market/paymentGoodsPayOrder")
public class PaymentGoodsPayOrderController {
	@Autowired
	private IPaymentGoodsPayOrderService paymentGoodsPayOrderService;
	@Autowired
	private ICompanyService companyService;
	/**
	  * 分页列表查询
	 * @param paymentGoodsPayOrder
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="支付商品订单表-分页列表查询", notes="支付商品订单表-分页列表查询")
	@PostMapping(value = "/list")
	public Result<PageData> queryPageList(PaymentGoodsPayOrder paymentGoodsPayOrder,
									 	@RequestParam(name="start", defaultValue="1") Integer pageNo,
									  @RequestParam(name="limit", defaultValue="10") Integer pageSize,
									  HttpServletRequest req) {
		Result<PageData> result = new Result<PageData>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.putAll(BeanMap.create(paymentGoodsPayOrder));
		map.put("start", pageNo);
		map.put("limit", pageSize);
		map.put("startDate", paymentGoodsPayOrder.getStartDate());
		map.put("endDate", paymentGoodsPayOrder.getEndDate());
		Company company = companyService.getById(paymentGoodsPayOrder.getDeptId());
		if(company==null){
			return result.error500("机构不存在");
		}
		map.put("hierarchy", company.getHierarchy());
		List<Map<String, Object>> pageList = paymentGoodsPayOrderService.queryPageList(map);
		int queryTotal =paymentGoodsPayOrderService.queryPageListCount(map);
		
		PageData pd = new PageData(pageList,queryTotal);
		result.setResult(pd);
		result.setSuccess(true);
		return result;
	}
	
	/**
	  * 分页列表查询
	 * @param paymentGoodsPayOrder
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	@ApiOperation(value="支付商品订单表-汇总查询", notes="支付商品订单表-汇总查询")
	@PostMapping(value = "/totalCount")
	public Result<Object> totalCount(PaymentGoodsPayOrder paymentGoodsPayOrder,
									  HttpServletRequest req) {
		Result<Map<String,Object>> result = new Result<Map<String,Object>>();
		Map<String,Object> map = new HashMap<String,Object>();
		map.putAll(BeanMap.create(paymentGoodsPayOrder));
		map.put("startDate", paymentGoodsPayOrder.getStartDate());
		map.put("endDate", paymentGoodsPayOrder.getEndDate());
		Company company = companyService.getById(paymentGoodsPayOrder.getDeptId());
		if(company==null){
			return Result.error("机构不存在");
		}
		map.put("hierarchy", company.getHierarchy());
		Map<String, Object> pageList = paymentGoodsPayOrderService.totalCount(map);
		return Result.ok(pageList);
	}

}
