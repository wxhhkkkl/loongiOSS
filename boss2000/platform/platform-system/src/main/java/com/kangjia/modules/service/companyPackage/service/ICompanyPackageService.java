package com.kangjia.modules.service.companyPackage.service;

import com.kangjia.modules.service.companyPackage.entity.CompanyPackage;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 机构套餐
 * @Author: nz
 * @Date:   2021-09-24
 * @Version: V1.0
 */
public interface ICompanyPackageService extends IService<CompanyPackage> {

	List<MarketCustomerInfo> queryPageList(Map<String, Object> map);

	int queryPageListCount(Map<String, Object> map);

}
