package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.helper.TreeCheckNode;
import com.plat.model.plat.PlatFunction;



/**
 * @author juqifei
 *
 */
public interface PlatFunctionService {
   
    Integer findTotalCount (PlatFunction pr);
	List<PlatFunction> findPlatFunction(PlatFunction pr, int[] row);
	List<TreeCheckNode> findPlatFunctionByRoleId(Map<String,String> params);
	int savePlatFunction(PlatFunction pu) throws Exception;
	int updatePlatFunction(PlatFunction pu) throws Exception;
	int deletePlatFunctionByIds(String delIds) throws Exception;

}
