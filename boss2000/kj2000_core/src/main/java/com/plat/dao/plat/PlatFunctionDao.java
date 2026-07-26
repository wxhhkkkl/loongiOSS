package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatFunction;

public interface PlatFunctionDao {
	
	 List<PlatFunction> findPlatFunction(PlatFunction pr,int[] row);
	 Integer findTotalCount(PlatFunction pr);
	 int savePlatFunction(PlatFunction pr);
     int deletePlatFunctionByIds(List<String> ids);
     int updatePlatFunction(PlatFunction pr);
	 List<Map<String,Object>> findPlatFunctionByRoleId(Map<String,String> pr);
	
}
