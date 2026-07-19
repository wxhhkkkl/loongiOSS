package com.plat.dao.plat;

import java.util.Map;

import org.apache.ibatis.annotations.Param;
 

public interface IErpAckOrderDao {

	Map<String, Object> getByOrderNo(@Param(value = "order_no") String orderNo);
	
}
