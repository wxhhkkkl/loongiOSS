package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.PlatArea;

/**
 * @author cl
 *
 */
public interface ErpStockRecordDao {

	void insertRecord(Map<String, String> stringMap);

	Map<String, Object> selectSnDevice(Map<String, String> stringMap);

	List<Map<String, Object>> selectCompanyId(Map<String, String> erpMap);

	void insertCompany(Map<String, String> erpMap);

	void updateNeCompany(Map<String, String> erpMap);

	void insertNe(Map<String, String> erpMap);

	int selectSnId();

	int selectComId();

	int selectOrderNumCut(String orderNum);


	
}
