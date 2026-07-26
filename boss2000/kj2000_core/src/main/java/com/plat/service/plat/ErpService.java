package com.plat.service.plat;

import java.util.Map;



public interface ErpService {


	void salesReturnDeliverService(String sessionCode);

	Map<String, String> sendDetail(String orderId, String sessionCode);

	String getSessionCode(String userName, String password);

	void logOutUser(String sessionCode);

	void payOrderDeliverService(String sessionCode, String fhbh);
	
	
}
