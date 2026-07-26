package com.plat.dao;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.InspectResultFirstView;
import com.plat.model.plat.PlatInspectBase;
import com.plat.model.plat.Customer;

public interface IReportDao {
	
	public PlatInspectBase findInspectBaseById(String id);
	
	
	public List<Map<String,Object>> findReportByCodeFull(String reportId);
	
	public  Customer findCustomerById(String userId);
	
	List<InspectResultFirstView> findReportInit(String reportId);


	public Integer find_Pay_statusByReport_code(String report_code);
}
