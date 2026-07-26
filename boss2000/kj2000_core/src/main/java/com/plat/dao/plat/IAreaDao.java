package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatArea;

/**
 * @author Administrator
 *
 */
public interface IAreaDao {

	/**
	 * 加载所有的节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> loadAreaTreeRoot(String  u_company_id);
	List<Map<String, Object>> loadAreaTreeByProvince(Map<String, String> map);
	public List<Map<String, Object>> loadAreaTreeByCity(Map<String, String> map);
	public List<Map<String, Object>> findAreaTreeName(Map<String, String> map);
	List<Map<String, Object>> loadAreaTree(String company_id);
	public List<PlatArea> findAllAreas();
	public PlatArea findAreaById(String area_id);
	public int delCompanyArea(String company_id);
	public int insertBatchCompanyArea(List<Map<String, String>> list);
	List<PlatArea> findCompanyArea(String company_id);
	public List<Map<String, Object>> loadAreaTreeWithoutRegion(
			String company_id);
	
}
