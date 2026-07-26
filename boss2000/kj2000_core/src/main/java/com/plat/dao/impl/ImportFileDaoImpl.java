package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.plat.IImportFileDao;
@Repository
public class ImportFileDaoImpl extends SqlSessionDaoSupport implements IImportFileDao {

	@Override
	public List<Map<String, Object>> findImportFile(Map<String, String> map) {
		return this.getSqlSession().selectList("importFile.findImportFile", map);
	}

	@Override
	public Integer findImportFileCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("importFile.findImportFileCnt", map);
	}

	@Override
	public List<Map<String, Object>> findImportFileDetail(Map<String, String> map) {
		return this.getSqlSession().selectList("importFile.findImportFileDetail", map);
	}

	@Override
	public Integer findImportFileDetailCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("importFile.findImportFileDetailCnt", map);
	}

	
	
}
