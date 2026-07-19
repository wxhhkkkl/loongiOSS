package com.plat.service.impl.plat;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.IOrderAbnormalRuleDao;
import com.plat.service.plat.IOrderAbnormalRuleService;

@Service
public class OrderAbnormalRuleServiceImpl implements IOrderAbnormalRuleService {

    @Autowired
    private IOrderAbnormalRuleDao orderAbnormalRuleDao;

    @Override
    public List<Map<String, Object>> getAllOrderAbnormalRules() {
        return orderAbnormalRuleDao.getAllOrderAbnormalRules();
    }

    @Override
    public List<Map<String, Object>> findAdpter() {
        return orderAbnormalRuleDao.findRuleAdpter();
    }
}
