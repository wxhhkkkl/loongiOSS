package com.plat.dao.plat;

import java.util.List;

import com.plat.model.plat.PlatRole;



public interface PlatRoleDao {
	
	 List<PlatRole> findPlatRoles(PlatRole pr,int[] row);
	 List<PlatRole> findPlatRoles(PlatRole pr);
	 PlatRole findPlatRoleById(Long roleId);
	 Integer findTotalCount(PlatRole pr);
	 int savePlatRole(PlatRole pr);
     int deletePlatRoleByIds(List<String> ids);
     int updatePlatRole(PlatRole pr);
	
}
