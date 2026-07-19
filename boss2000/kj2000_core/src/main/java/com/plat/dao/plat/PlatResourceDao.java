package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatResource;



public interface PlatResourceDao {
	
	 List<PlatResource> findPlatResource();
	 List<PlatResource> findPlatResource(PlatResource pr,int[] row);
	 List<PlatResource> findPlatResourceNoPage(PlatResource pr);
	 List<PlatResource> findLeafResourceNoPage();
	 List<PlatResource> findTopResource(Long userId);
	 List<PlatResource> findLeftNavResource(Long userId);
	 Integer findTotalCount(PlatResource pr);
	 int savePlatResource(PlatResource pr);
     int deletePlatResourceByIds(List<String> ids);
     int updatePlatResource(PlatResource pr);
     int updateResourceLeaf(Map<String,Object> map);
     
     /**
      * 查询系统资源
     * @return
     */
    public List<Map<String, Object>> findResourceSys(Map<String, String>  map);
    /**
     * 查询公司信息
     * @param company_id
     * @return
     */
    public Map<String, Object> findCompany(String company_id);
	
}
