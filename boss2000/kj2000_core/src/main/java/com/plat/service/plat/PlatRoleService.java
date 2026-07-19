package com.plat.service.plat;

import java.util.List;

import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatRole;



/**
 * @author juqifei
 *
 */
public interface PlatRoleService {
   
    Integer findTotalCount (PlatRole pr);
	List<PlatRole> findPlatRoles(PlatRole pr, int[] row);
	List<TreeNode> findPlatRoles(PlatRole pr);
	int savePlatRole(PlatRole pu) throws Exception;
	int updatePlatRole(PlatRole pu) throws Exception;
	int deletePlatRoleByIds(String delIds) throws Exception;

}
