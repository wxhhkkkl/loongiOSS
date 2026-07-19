package com.kangjia.modules.service.market.marketCustomer.service;

import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 营销客户
 * @Author: jeecg-boot
 * @Date:   2021-09-13
 * @Version: V1.0
 */
public interface IMarketCustomerInfoService extends IService<MarketCustomerInfo> {

	MarketCustomerInfo getMarketCustomerInfoByName(MarketCustomerInfo mci);

	List<MarketCustomerInfo> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
