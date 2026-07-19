package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface IOrderAbnormalService {
    boolean checkPayOrderAbnormal(Map<String,Object> searchMap);
    List<Map<String,Object>> getPayOrder(Map<String,String> searchMap);
    boolean dealOrderAbnormal(Map<String,String> dealMap);
    String addCheckConfig(Map<String,String> map);
    Map<String,Object> findLastSuccussCheck();
    List<Map<String,Object>> findOrderAbnormal(Map<String,String> map);
    Integer findOrderAbnormalCnt(Map<String,String> map);
    List<Map<String,Object>> findHisOrderAbnormal(Map<String,String> map);
    Integer findHistOrderAbnormalCnt(Map<String,String> map);
    boolean doCheckOrderAbnormal(Map<String,String> map);
}
