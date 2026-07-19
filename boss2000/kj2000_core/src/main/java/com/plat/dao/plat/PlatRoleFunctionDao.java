package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatRoleFunction;

public interface PlatRoleFunctionDao {
	
	List<PlatRoleFunction> findPlatResourceFunction(PlatRoleFunction prf);

	int addResourceFunction(Map<String, List<PlatRoleFunction>> params);
	int releaseResourceFunction(Map<String, String> params);
    List<Map<String,Object>> findUserFunctionPermission(Map<String, String> params);
	List<Map<String, Object>> findUserRole(Map<String, String> params);
	List<Map<String, Object>> findUserFunction(Map<String, String> params);
}
