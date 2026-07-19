package com.plat.dao.plat;

import java.util.List;
import java.util.Map;


/**
 * @author Administrator
 *
 */
public interface IImportFileDao {

	List<Map<String, Object>> findImportFile(Map<String, String> map);

	Integer findImportFileCnt(Map<String, String> map);

	List<Map<String, Object>> findImportFileDetail(Map<String, String> map);

	Integer findImportFileDetailCnt(Map<String, String> map);
	
}
