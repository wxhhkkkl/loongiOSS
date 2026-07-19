package com.kangjia.modules.service.market.marketCustomer.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;
import com.kangjia.modules.service.market.marketCustomer.mapper.MarketCustomerInfoMapper;
import com.kangjia.modules.service.market.marketCustomer.service.IMarketCustomerInfoService;

/**
 * @Description: 营销客户
 * @Author: jeecg-boot
 * @Date:   2021-09-13
 * @Version: V1.0
 */
@Service
public class MarketCustomerInfoServiceImpl extends ServiceImpl<MarketCustomerInfoMapper, MarketCustomerInfo> implements IMarketCustomerInfoService {
	
	@Override
	public MarketCustomerInfo getMarketCustomerInfoByName(MarketCustomerInfo mci) {
		LambdaQueryWrapper<MarketCustomerInfo> query = new LambdaQueryWrapper<MarketCustomerInfo>();
		query.eq(MarketCustomerInfo::getName,mci.getName());
		query.eq(MarketCustomerInfo::getPersonName,mci.getPersonName());
		query.eq(MarketCustomerInfo::getMobile,mci.getMobile());
		query.last("limit 1");
		MarketCustomerInfo ne = this.getOne(query);
		return ne;
	}

	@Override
	public List<MarketCustomerInfo> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return baseMapper.queryPageListCount(map);
	}
	
	
}
