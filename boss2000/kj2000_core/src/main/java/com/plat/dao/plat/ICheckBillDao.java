package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

public interface ICheckBillDao {
    List<Map<String,Object>> getCheckBillErr(Map<String,String> map);
    Integer getChckBillErrCnt(Map<String,String> map);
    Integer dealCheckBillErr(Map<String,String> map);
    List<Map<String,Object>> getCheckBatch(Map<String,String> map);
    Integer getCheclBatchCnt(Map<String,String> map);
    Integer judgeReCheck(Map<String,String> map);
    List<Map<String,Object>> findAllTenant();
	List<Map<String, Object>> findCheckDetail(Map<String, String> map);
	Integer findCheckDetailCount(Map<String, String> map);
	List<Map<String, Object>> findCheckDetailPriceSum(Map<String, String> map);
}
