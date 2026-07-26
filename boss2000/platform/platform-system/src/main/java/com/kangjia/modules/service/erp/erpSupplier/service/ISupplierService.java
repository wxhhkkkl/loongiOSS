package com.kangjia.modules.service.erp.erpSupplier.service;

import java.util.Map;

import com.kangjia.common.api.vo.Result;
import com.kangjia.modules.service.market.marketCustomer.entity.MarketCustomerInfo;

/**
 * @Description: 设备流确认单
 * @Author: jeecg-boot
 * @Date:   2021-06-25
 * @Version: V1.0
 */
public interface ISupplierService {

	void logOutUser();

	String login();

	String getCustomerAreaList();

	Result<Object> getCustomerHyList();

	Map<String, String> getCustomerId();

	String saveCustomer(MarketCustomerInfo mci);

	Result<Object> getCustomerLyList();
}
