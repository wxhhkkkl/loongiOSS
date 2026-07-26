package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.PlatResourceDao;
import com.plat.model.plat.PlatResource;
import com.plat.util.DataSourceType;
@Repository
public class PlatResourceDaoImpl extends SqlSessionDaoSupport implements PlatResourceDao {

	@Override
	public int deletePlatResourceByIds(List<String> ids) {
           
       return  this.getSqlSession().delete("platResource.deleteResourceById", ids);
		
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatResource> findPlatResource() {
		return this.getSqlSession().selectList("platResource.findAllPlatResource");
	}

	@Override
	public Integer findTotalCount(PlatResource pr) {
		return 0;
	}

	@Override
	public int savePlatResource(PlatResource pr) {
		
		return this.getSqlSession().insert("platResource.saveResource", pr);
	}

	@Override
	public int updatePlatResource(PlatResource pr) {
		
		return this.getSqlSession().update("platResource.updateResource", pr);
	
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatResource> findLeafResourceNoPage() {
		
		return 	this.getSqlSession().selectList("platResource.findLeafResource");
		
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatResource> findPlatResourceNoPage(PlatResource pr) {
		
		return this.getSqlSession().selectList("platResource.findPlatResource", pr);
	
	}

	@Override
	@DataSourceType(type="slavead")
	public List<PlatResource> findTopResource(Long userId) {
		if (userId != null) {
			return this.getSqlSession().selectList(
					"platResource.findTopResource", userId);
		} else {
			return this.getSqlSession().selectList(
					"platResource.findAllTopResource");
		}
	}
	@DataSourceType(type="slavead")
    public List<PlatResource> findLeftNavResource(Long userId) {
		
		return this.getSqlSession().selectList("platResource.findNavResource",userId);
	
	}
    
	/**
	 * @param key:isLeaf 叶子节点状态
	 *        key:resourceId 菜单id
	 */
	@Override
	public int updateResourceLeaf(Map<String,Object> map) {
		
		return this.getSqlSession().update("platResource.updateResourceLeaf",map);
	
	}

	@Override
	public List<PlatResource> findPlatResource(PlatResource pr, int[] row) {
		return null;
	}

	@Override
	public List<Map<String, Object>> findResourceSys(Map<String, String>  map) {
		return this.getSqlSession().selectList("platResource.findResourceSys", map);
	}

	@Override
	public Map<String, Object> findCompany(String company_id) {
		return this.getSqlSession().selectOne("platResource.findCompany", company_id);
	}

}
