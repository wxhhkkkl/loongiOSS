package com.kangjia.modules.service.market.marketCustomer.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;

/**
 * @Description: 营销客户
 * @Author: jeecg-boot
 * @Date:   2021-09-13
 * @Version: V1.0
 */
public interface MarketCustomerInfoMapper extends BaseMapper<MarketCustomerInfo> {

	List<MarketCustomerInfo> queryPageList(Map<String, Object> map);
	int queryPageListCount(Map<String, Object> map);

}
