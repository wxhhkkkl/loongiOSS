package com.plat.service.plat;

import java.util.List;

import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatResource;

public interface PlatRoleResourceService {
	
	List<TreeNode> getPlatResourceTree(List<PlatResource> platResource , long resourcePid , String roleId );
	
	List<PlatResource> getPlatResourcesByRoleId(long roleId);

	int addRoleResource(String roleId, String resourceIds) throws Exception;

}
