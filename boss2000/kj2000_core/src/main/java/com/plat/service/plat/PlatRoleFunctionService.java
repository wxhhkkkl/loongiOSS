package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface PlatRoleFunctionService {

	int addResourceFunction(Map<String,String> params) throws Exception;
	List<Map<String,Object>> findResourceFunctionPermission(Map<String,String> params);

}
