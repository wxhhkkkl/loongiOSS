package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface ISalePayOrderDao {

	public List<Map<String, Object>> findSalePayOrderList(Map<String, String> map);

	public Integer findSalePayOrderListCnt(Map<String, String> map);

	public int saveSalePayOrder(Map<String, Object> spo);
	
	
}
