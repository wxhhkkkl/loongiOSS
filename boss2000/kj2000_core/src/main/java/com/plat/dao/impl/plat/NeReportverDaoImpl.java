package com.plat.dao.impl.plat;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.INeReportverDao;

@Repository
public class NeReportverDaoImpl extends SqlSessionDaoSupport implements  INeReportverDao{

	@Override
	public List<Map<String, Object>> getNeReportList(Map<String, Object> map) {
		return  getSqlSession().selectList("neReportver.getNeReportList", map); 
	}
}
