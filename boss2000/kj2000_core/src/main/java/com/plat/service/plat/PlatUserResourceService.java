package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatUserResource;



/**
 * @author juqifei
 *
 */
public interface PlatUserResourceService {

	List<PlatUserResource> findResourceByUserId(String user_id);

	public String saveUserResource(Map<String, String> usermap);

	String delUserResourceByUserId(String userId);

	String delUserResourceByResourceId(String resourceId);

	void delSalesmanCustomerByUserId(String user_id);
   
   

}
