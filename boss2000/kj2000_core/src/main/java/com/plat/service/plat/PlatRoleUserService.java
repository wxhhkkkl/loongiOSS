package com.plat.service.plat;

import java.util.List;

import com.plat.model.helper.TreeCheckNode;
import com.plat.model.plat.PlatRoleUser;

public interface PlatRoleUserService {

	List<TreeCheckNode> getUserTree(PlatRoleUser pru);

	int addRoleUser(long roleId, String userIds) throws Exception;

	PlatRoleUser findePlatRoleUserByUserId(String userId);

}
