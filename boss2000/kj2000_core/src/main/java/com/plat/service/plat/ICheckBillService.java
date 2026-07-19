package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface ICheckBillService {
    List<Map<String,Object>> getCheckBillErr(Map<String,String> map);
    Integer getCheckBillErrCnt(Map<String,String> map);
    String dealCheckBillErr(Map<String,String> map);
    List<Map<String,Object>> getCheckBatch(Map<String,String> map);
    Integer getCheckBatchCnt(Map<String,String> map);
    String judgeReCheck(Map<String,String> map);
    List<Map<String,Object>> findAllTenant();
	List<Map<String, Object>> findCheckDetail(Map<String, String> map);
	Integer findCheckDetailCount(Map<String, String> map);
	List<Map<String, Object>> findCheckDetailPriceSum(Map<String, String> map);
}
