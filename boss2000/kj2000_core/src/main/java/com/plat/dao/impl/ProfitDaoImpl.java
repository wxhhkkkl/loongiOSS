package com.plat.dao.impl;

import com.plat.dao.IProfitDao;
import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ProfitDaoImpl extends SqlSessionDaoSupport implements IProfitDao {
    @Override
    public List<Map<String, Object>> findFeeSplitRule(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findFeeSplitRule",map);
    }

    @Override
    public Integer findFeeSplitRuleCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findFeeSplitRuleCnt",map);
    }

    @Override
    public Integer insertFeeSplitRule(Map<String, String> map) {
        return this.getSqlSession().insert("profit.addFeeSplitRule",map);
    }

    @Override
    public Integer checkRuleUserOrNot(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.checkRuleUserOrNot",map);
    }

    @Override
    public Integer updateFeeSplitRule(Map<String, String> map) {
        return this.getSqlSession().update("profit.updateFeeSplitRule",map);
    }

    @Override
    public Integer updEnableStatus(Map<String, String> map) {
        return this.getSqlSession().update("profit.updEnableStatus",map);
    }
    @Override
    public Integer updGoodsEnableStatus(Map<String, String> map) {
        return this.getSqlSession().update("profit.updGoodsEnableStatus",map);
    }
    @Override
    public Integer delRuleById(Map<String, String> map) {
        return this.getSqlSession().delete("profit.delRuleById",map);
    }

    @Override
    public Integer switchStatus(Map<String, String> map) {
        return this.getSqlSession().update("profit.switchStatus",map);
    }

    @Override
    public List<Map<String, Object>> findNeAndRule(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findNeAndRule",map);
    }

    @Override
    public Integer findNeAndRuleCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findNeAndRuleCnt",map);
    }

    @Override
    public List<Map<String, Object>> findRuleByCompany(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findRuleByCompany",map);
    }

    @Override
    public Integer delAlterNeRule(Map<String, String> map) {
        return this.getSqlSession().delete("profit.delAlterNeRule",map);
    }

    @Override
    public Integer setRuleForNe(Map<String, String> map) {
        return this.getSqlSession().insert("profit.setRuleForNe",map);
    }

    @Override
    public Map<String, Object> findRuleById(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findRuleById",map);
    }

    @Override
    public List<Map<String, Object>> findRuleByNeId(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findRuleByNeId",map);
    }

    @Override
    public List<Map<String, Object>> findAllCheckData(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findAllCheckData",map);
    }

    @Override
    public List<Map<String, Object>> findFeePayOrder(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findFeePayOrder",map);
    }

    @Override
    public Integer findFeePayOrderCnt(Map<String,String> map) {
        return this.getSqlSession().selectOne("profit.findFeePayOrderCnt",map);
    }

    @Override
    public List<Map<String, Object>> findFeePayOrderRefund(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findFeePayOrderRefund",map);
    }

    @Override
    public Integer findFeePayOrderRefundCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findFeePayOrderRefundCnt",map);
    }

    @Override
    public Map<String,Object> findFeePayOrderSum(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findFeePayOrderSum",map);
    }

    @Override
    public Map<String,Object> findFeePayOrderRefundSum(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findFeePayOrderRefundSum",map);
    }

    @Override
    public List<Map<String, Object>> findLastSettleTime(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findLastSettleTime",map);
    }

    @Override
    public void addAccount(Map<String, Object> map) {
        this.getSqlSession().insert("profit.addFeeAccount",map);
    }

    @Override
    public Integer accountOrder(Map<String, String> map) {
        return this.getSqlSession().update("profit.accountOrder",map);
    }

    @Override
    public Integer accountRefund(Map<String, String> map) {
        return this.getSqlSession().update("profit.accountRefund",map);
    }

    @Override
    public List<Map<String, Object>> findHisAccount(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findHisAccount",map);
    }

    @Override
    public Integer findHisAccountCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findHisAccountCnt",map);
    }

    @Override
    public Integer delAccountById(Map<String, String> map) {
        return this.getSqlSession().delete("profit.delAccountById",map);
    }

    @Override
    public Integer clearAccountForPayOrder(Map<String, String> map) {
        return this.getSqlSession().update("profit.clearAccountForPayOrder",map);
    }

    @Override
    public Integer clearAccountForRefund(Map<String, String> map) {
        return this.getSqlSession().update("profit.clearAccountForRefund",map);
    }

    @Override
    public Map<String, Object> checkLastAccount(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.checkLastAccount",map);
    }
    @Override
    public Integer deleteAllFeeNeByNeId(Map<String, String> map) {
        return this.getSqlSession().delete("profit.deleteAllFeeNeByNeId",map);
    }

    @Override
    public Integer delFeeReverse(Map<String, String> map) {
        return this.getSqlSession().delete("profit.delFeeReverse",map);
    }

    @Override
    public List<Map<String, Object>> findNeRuleDetail(Map<String, String> map) {
        return this.getSqlSession().selectList("profit.findNeRuleDetail",map);
    }

    @Override
    public Integer findNeRuleDetailCnt(Map<String, String> map) {
        return this.getSqlSession().selectOne("profit.findNeRuleDetailCnt",map);
    }

	@Override
	public Integer delBannerById(Map<String, String> map) {
		return this.getSqlSession().delete("profit.delBannerById",map);
	}

	@Override
	public Integer delBannerResById(Map<String, String> map) {
		return this.getSqlSession().delete("profit.delBannerResById",map);
	}
	@Override
	public Integer delrBannerResById(Map<String, String> map) {
		return this.getSqlSession().delete("profit.delrBannerResById",map);
	}
	@Override
	public Integer delrGoodsResById(Map<String, String> map) {
		return this.getSqlSession().delete("profit.delrGoodsResById",map);
	}
	@Override
	public Integer delGoodsById(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().delete("profit.delGoodsById",map);
	}

	@Override
	public Integer delGoodsResById(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().delete("profit.delGoodsResById",map);
	}

	@Override
	public String findFeePayOrderPriceSum(Map<String, String> searhmap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("profit.findFeePayOrderPriceSum",searhmap);
	}
}
