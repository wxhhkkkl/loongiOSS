package com.plat.dao.impl.plat;

import com.plat.dao.plat.ICheckBillDao;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class CheckBillDaoImpl extends SqlSessionDaoSupport implements ICheckBillDao {



    @Override
    public List<Map<String, Object>> getCheckBillErr(Map<String, String> map) {
        return this.getSqlSession().selectList("account.findCheckBillErr",map);
    }

    @Override
    public Integer getChckBillErrCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("account.findCheckBillErrCnt",map);
    }

    @Override
    public Integer dealCheckBillErr(Map<String, String> map) {
        return this.getSqlSession().update("account.dealCheckBillErr",map);
    }

    @Override
    public List<Map<String, Object>> getCheckBatch(Map<String, String> map) {
        return this.getSqlSession().selectList("account.findCheckBatch",map);
    }

    @Override
    public Integer getCheclBatchCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("account.findCheckBatchCnt",map);
    }

    @Override
    public Integer judgeReCheck(Map<String, String> map) {
        return this.getSqlSession().selectOne("account.judgeReCheck",map);
    }

    @Override
    public List<Map<String, Object>> findAllTenant() {
        return this.getSqlSession().selectList("account.findAllPayTenantNo");
    }

	@Override
	public List<Map<String, Object>> findCheckDetail(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("account.findCheckDetail",map);
	}

	@Override
	public Integer findCheckDetailCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("account.findCheckDetailCount",map);
	}

	@Override
	public List<Map<String, Object>> findCheckDetailPriceSum(Map<String, String> map) {
		return this.getSqlSession().selectList("account.findCheckDetailPriceSum",map);
	}
}
