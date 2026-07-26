package com.plat.service.impl.plat;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.IImportFileDao;
import com.plat.service.plat.ImportFileService;

/**
 * 区域树
 * @author nz
 *
 */
@Service
public class ImportFileServiceImpl implements ImportFileService {
	private Logger logger = LoggerFactory.getLogger(ImportFileServiceImpl.class);
	@Resource
	private IImportFileDao importFileDao;
	@Override
	public List<Map<String, Object>> findImportFile(Map<String, String> map) {
		return importFileDao.findImportFile(map);
	}
	@Override
	public Integer findImportFileCnt(Map<String, String> map) {
		return importFileDao.findImportFileCnt(map);
	}
	@Override
	public List<Map<String, Object>> findImportFileDetail(Map<String, String> map) {
		return importFileDao.findImportFileDetail(map);
	}
	@Override
	public Integer findImportFileDetailCnt(Map<String, String> map) {
		return importFileDao.findImportFileDetailCnt(map);
	}
}
