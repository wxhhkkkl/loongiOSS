package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

public interface IOrderAbnormalRuleDao {
    List<Map<String,Object>> getAllOrderAbnormalRules();
    List<Map<String,Object>> findRuleAdpter();

}
