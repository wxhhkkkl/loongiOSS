package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface ImportFileService {

	public List<Map<String,Object>> findImportFile(Map<String,String> map);
	public Integer findImportFileCnt(Map<String,String> map);
	public Integer findImportFileDetailCnt(Map<String, String> map);
	public List<Map<String, Object>> findImportFileDetail(
			Map<String, String> map);


}
