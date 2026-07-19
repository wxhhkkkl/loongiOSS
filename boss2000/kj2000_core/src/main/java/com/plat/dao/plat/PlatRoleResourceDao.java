package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatRoleResource;

public interface PlatRoleResourceDao {
	
	int addRoleResource(Map<String, List<PlatRoleResource>> platRoleResourceMap);
	
	List<PlatRoleResource> findRoleResource(PlatRoleResource platRoleResource);

	void delRoleResource(List<String> ids);

}
