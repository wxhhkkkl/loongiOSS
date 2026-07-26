package com.plat.dao.plat;

import java.util.List;

import com.plat.model.plat.PlatUserResource;

public interface PlatUserResourceDao {

	List<PlatUserResource> findResourceByUserId(String user_id);

	int addUserResourcesBatch(List<PlatUserResource> platlist);

	int delUserResourceByUserId(String userId);

	int delUserResourceByResourceId(String resourceId);

	void delSalesmanCustomerByUserId(String user_id);

}
