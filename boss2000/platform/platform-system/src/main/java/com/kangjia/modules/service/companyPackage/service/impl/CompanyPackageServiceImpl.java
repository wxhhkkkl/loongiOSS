package com.kangjia.modules.service.companyPackage.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.modules.service.companyPackage.entity.CompanyPackage;
import com.kangjia.modules.service.companyPackage.mapper.CompanyPackageMapper;
import com.kangjia.modules.service.companyPackage.service.ICompanyPackageService;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;

/**
 * @Description: 机构套餐
 * @Author: nz
 * @Date:   2021-09-24
 * @Version: V1.0
 */
@Service
public class CompanyPackageServiceImpl extends ServiceImpl<CompanyPackageMapper, CompanyPackage> implements ICompanyPackageService {

	@Override
	public List<MarketCustomerInfo> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}

	@Override
	public int queryPageListCount(Map<String, Object> map) {
		return baseMapper.queryPageListCount(map);
	}

}
