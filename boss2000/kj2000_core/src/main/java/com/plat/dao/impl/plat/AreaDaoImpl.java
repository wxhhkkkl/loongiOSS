package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.IAreaDao;
import com.plat.model.plat.PlatArea;

@Repository
public class AreaDaoImpl extends SqlSessionDaoSupport implements IAreaDao {

	private Logger logger = LoggerFactory.getLogger(AreaDaoImpl.class);
	
	@Override
	public List<Map<String, Object>> loadAreaTreeRoot(String company_id) {
		return this.getSqlSession().selectList("area.loadAreaTreeRoot", company_id);
	}
	@Override
	public List<Map<String, Object>> loadAreaTree(String company_id) {
		return this.getSqlSession().selectList("area.loadAreaTree", company_id);
	}
	@Override
	public List<Map<String, Object>> loadAreaTreeByProvince(Map<String, String> map) {
		return this.getSqlSession().selectList("area.loadAreaTreeByProvince", map);
	}
	@Override
	public List<Map<String, Object>> loadAreaTreeByCity(Map<String, String> map) {
		return this.getSqlSession().selectList("area.loadAreaTreeByCity", map);
	}
	@Override
	public List<Map<String, Object>> findAreaTreeName(Map<String, String> map) {
		return this.getSqlSession().selectList("area.findAreaTreeName", map);
	}
	@Override
	public List<PlatArea> findAllAreas() {
		return this.getSqlSession().selectList("area.findAllAreas");
	}
	@Override
	public PlatArea findAreaById(String area_id) {
		return this.getSqlSession().selectOne("area.findAreaById",area_id);
	}
	@Override
	public int delCompanyArea(String company_id) {
		return this.getSqlSession().delete("area.delCompanyArea",company_id);
	}
	@Override
	public int insertBatchCompanyArea(List<Map<String, String>> list) {
		int rows = 0;
		try {
			rows = this.getSqlSession().insert("area.insertBatchCompanyArea", list);
		} catch (Exception e) {
		}
		return rows;
	}
	@Override
	public List<PlatArea> findCompanyArea(String company_id) {
		return this.getSqlSession().selectList("area.findCompanyArea",company_id);
	}
	@Override
	public List<Map<String, Object>> loadAreaTreeWithoutRegion(
			String company_id) {
		return this.getSqlSession().selectList("area.loadAreaTree", company_id);
	}
}
