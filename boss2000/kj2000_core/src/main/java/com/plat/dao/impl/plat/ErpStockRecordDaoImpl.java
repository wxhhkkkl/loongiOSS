package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.ErpStockRecordDao;

@Repository
public class ErpStockRecordDaoImpl extends SqlSessionDaoSupport implements ErpStockRecordDao {

	private Logger logger = LoggerFactory.getLogger(ErpStockRecordDaoImpl.class);

	@Override
	public void insertRecord(Map<String, String> stringMap) {
		this.getSqlSession().insert("device.insertRecord", stringMap);
		
	}

	@Override
	public Map<String, Object> selectSnDevice(Map<String, String> stringMap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.selectSnDevice", stringMap);
	}

	@Override
	public List<Map<String, Object>> selectCompanyId(Map<String, String> erpMap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.selectCompanyId", erpMap);
	}

	@Override
	public void insertCompany(Map<String, String> erpMap) {
		// TODO Auto-generated method stub
		this.getSqlSession().insert("device.insertCompany", erpMap);
	}
	@Override
	public void insertNe(Map<String, String> erpMap) {
		// TODO Auto-generated method stub
		this.getSqlSession().insert("device.insertNe", erpMap);
	}

	@Override
	public void updateNeCompany(Map<String, String> erpMap) {
		// TODO Auto-generated method stub
		this.getSqlSession().insert("device.updateNeCompany", erpMap);
	}

	@Override
	public int selectSnId() {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.selectSnId");
	}
	@Override
	public int selectComId() {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.selectComId");
	}
	@Override
	public int selectOrderNumCut(String orderNum) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.selectOrderNumCut",orderNum);
	}


	
}
