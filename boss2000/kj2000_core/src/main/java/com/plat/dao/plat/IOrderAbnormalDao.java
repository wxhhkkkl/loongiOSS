package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

public interface IOrderAbnormalDao {
    List<Map<String,Object>> getOrderAbnormal(Map<String,String> orderAbnormalRule);
    Integer getOrderAbnormalCnt(Map<String,String> map);
    Integer updateOrderAbnormal(Map<String,String> orderAbnormalMap);
    Integer delOrderAbnormal(Map<String,String> orderAbnormalMap);
    List<Map<String,Object>> getHisOrderAbnormal(Map<String,String> searchMap);
    Integer getHisOrderAbnormalCnt(Map<String,String> map);
    Integer addHistOrderAbnormal(Map<String,String> hisOrderMap);
    Integer addOrderAbnormal(Map<String,String> orderMap);
    Integer addCheckConfig(Map<String,String> map);
    Map<String,Object> findLastSuccussCheck();
}
