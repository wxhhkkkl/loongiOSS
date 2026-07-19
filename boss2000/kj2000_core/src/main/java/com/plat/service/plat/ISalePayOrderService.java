package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface ISalePayOrderService {

	/**
	 * 查询公司下的设备数量
	 * @param company_id
	 * @return
	 */
	public Integer findSalePayOrderListCnt(Map<String, String> map);
	/**
	 * 查询公司下的设备
	 * @param company_id
	 * @return
	 */
	public List<Map<String, Object>> findSalePayOrderList (Map<String, String> map);
	public String saveSalePayOrder(Map<String, Object> spo);
	
}
