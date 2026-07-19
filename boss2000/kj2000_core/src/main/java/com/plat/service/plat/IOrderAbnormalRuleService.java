package com.plat.service.plat;

import java.util.List;
import java.util.Map;

public interface IOrderAbnormalRuleService {
    List<Map<String,Object>> getAllOrderAbnormalRules();
    List<Map<String,Object>> findAdpter();
}
