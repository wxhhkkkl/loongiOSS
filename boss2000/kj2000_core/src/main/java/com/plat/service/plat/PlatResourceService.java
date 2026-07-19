package com.plat.service.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatResource;
import com.plat.model.plat.PlatUser;



/**
 * @author juqifei
 *
 */
public interface PlatResourceService {
   
    Integer findTotalCount (PlatResource pr);
    List<PlatResource> findPlatResource();
	List<PlatResource> findPlatResource(PlatResource pr, int[] row);
	List<PlatResource> findLeafResourceNoPage();
	List<PlatResource> findTopResource(PlatUser pu);
	List<PlatResource> findLeftNavResource(Long userId) ;
	int savePlatResource(PlatResource pr) throws Exception;
	int updatePlatResource(PlatResource pr) throws Exception;
	int deletePlatResourceByIds(String delIds);
	void updateResourceLeaf(long pid);
	List<PlatResource> findPlatResourceNopage(PlatResource pr);
	
	/**
	 * 查询系统资源
	 * @return
	 */
	public List<Map<String, Object>> findResourceSys(Map<String,String>map);
	/**
	 * 公司层级关系
	 * @param company_id
	 * @return
	 */
	public Map<String, Object> findCompany(String company_id);

}
