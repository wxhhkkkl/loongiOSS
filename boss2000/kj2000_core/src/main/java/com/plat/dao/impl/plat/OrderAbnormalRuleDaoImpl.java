package com.plat.dao.impl.plat;

import com.plat.dao.plat.IOrderAbnormalRuleDao;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class OrderAbnormalRuleDaoImpl extends SqlSessionDaoSupport implements IOrderAbnormalRuleDao {
    @Override
    public List<Map<String, Object>> getAllOrderAbnormalRules() {
        return this.getSqlSession().selectList("account.findAllOrderRule");
    }

    @Override
    public List<Map<String, Object>> findRuleAdpter() {
        return this.getSqlSession().selectList("account.findRuleAdpter") ;
    }
}
