package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IReportDao;
import com.plat.model.plat.Customer;
import com.plat.model.plat.InspectResultFirstView;
import com.plat.model.plat.PlatInspectBase;

@Repository
public class ReportDaoImpl extends SqlSessionDaoSupport implements IReportDao {

	
	@Override
	public PlatInspectBase findInspectBaseById(String reportId) {
		return (PlatInspectBase) this.getSqlSession().selectList("report.findInspectBaseById",reportId).get(0);
	}

	@Override
	public List<Map<String, Object>> findReportByCodeFull(String reportId) {
		return this.getSqlSession().selectList("report.findReportByCodeFull", reportId);
	}

	@Override
	public Customer findCustomerById(String userId) {
		return this.getSqlSession().selectOne("report.findCustomerById",userId);
	}

	@Override
	public List<InspectResultFirstView> findReportInit(String reportId) {
		return this.getSqlSession().selectList("report.findReportInit",reportId);
	}

	@Override
	public Integer find_Pay_statusByReport_code(String report_code) {
		return this.getSqlSession().selectOne("report.find_Pay_statusByReport_code",report_code);
	}
	
	
	
}
