package com.plat.dao.impl.plat;

import com.plat.dao.plat.IOrderAbnormalDao;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class OrderAbnormalDaoImpl extends SqlSessionDaoSupport implements IOrderAbnormalDao {
    @Override
    public List<Map<String, Object>> getOrderAbnormal(Map<String, String> orderAbnormalRule) {
        return this.getSqlSession().selectList("account.findOrdereAbnormal",orderAbnormalRule);
    }

    @Override
    public Integer updateOrderAbnormal(Map<String, String> orderAbnormalMap) {
        return this.getSqlSession().update("account.updateOrderAbnormal",orderAbnormalMap);
    }

    @Override
    public Integer delOrderAbnormal(Map<String, String> orderAbnormalMap) {
        return this.getSqlSession().delete("account.delOrderAbnormal",orderAbnormalMap);
    }

    @Override
    public List<Map<String, Object>> getHisOrderAbnormal(Map<String, String> searchMap) {
        return this.getSqlSession().selectList("account.getHisOrderAbnormal",searchMap);
    }

    @Override
    public Integer addHistOrderAbnormal(Map<String, String> hisOrderMap) {
        return this.getSqlSession().insert("account.addHisOrderAbnormal",hisOrderMap);
    }

    @Override
    public Integer addOrderAbnormal(Map<String, String> orderMap) {
        return this.getSqlSession().insert("account.addOrderAbnormal",orderMap);
    }

    @Override
    public Integer addCheckConfig(Map<String, String> map) {
        return this.getSqlSession().insert("account.addCheckConfig",map);
    }

    @Override
    public Map<String, Object> findLastSuccussCheck() {
        return this.getSqlSession().selectOne("account.findLastSuccussCheck");
    }

    @Override
    public Integer getOrderAbnormalCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("account.findOrdereAbnormalCnt",map);
    }

    @Override
    public Integer getHisOrderAbnormalCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("account.getHisOrderAbnormalCnt",map);
    }
}
