package com.plat.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.ISpreadDao;

@Repository
public class SpreadDaoImpl extends SqlSessionDaoSupport  implements ISpreadDao{

	@Override
	public List<Map<String, Object>> findVoucherSpread(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findVoucherSpread",map);
	}

	@Override
	public Integer findVoucherSpreadCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("spread.findVoucherSpreadCnt",map);
	}

	@Override
	public List<Map<String, Object>> findUser(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findUser",map);
	}

	@Override
	public Integer findLastBatchNo() {
		return this.getSqlSession().selectOne("spread.findLastBatchNo");
	}

	@Override
	public Map<String, Object> addVoucherSpread(Map<String, String> map) {
		return this.getSqlSession().selectOne("spread.addVoucherSpread",map);
	}

	@Override
	public List<Map<String, Object>> findLastInsertSpread(int batch_no) {
		return this.getSqlSession().selectList("spread.findLastInsertSpread",batch_no);
	}

	@Override
	public Map<String, Object> findUserById(String userId) {
		return this.getSqlSession().selectOne("spread.findUserById",userId);
	}

	@Override
	public Integer updateVoucherSpread(Map<String, String> map) {
		return this.getSqlSession().update("spread.updateVoucherSpread",map);
	}

	@Override
	public List<Map<String, Object>> findAllActivityRule(Map<String,String> map) {
		return this.getSqlSession().selectList("spread.findAllActivityRuleByCId",map);
	}

	@Override
	public List<Map<String, Object>> findVoucherSpreadDc(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findVoucherSpreadDc",map);
	}

	@Override
	public List<Map<String, Object>> findSpreadByDay(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findSpreadByDay",map);
	}

	@Override
	public Integer findSpreadByDayCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("spread.findSpreadByDayCnt",map);
	}

	@Override
	public List<Map<String, Object>> findPromotionByDayCount(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.finDownrewod",map);
	}

	@Override
	public List<Map<String, Object>> findSpreadUser(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findPromoyionUser",map);
	}

	@Override
	public Integer findSpreadUserCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("spread.findPromoyionUserCnt",map);
	}

	@Override
	public Integer setSpreadCode(Map<String, String> map) {
		return this.getSqlSession().update("spread.setSpreadCode",map);
	}

	@Override
	public String findCompanyHierarchyByCompanyId(String company_id) {
		return this.getSqlSession().selectOne("spread.findCompanyHierarchyByCompanyId",company_id);
	}

	@Override
	public Integer distribution(HashMap<String, Object> map) {
		return this.getSqlSession().update("spread.distribution",map);
	}

	@Override
	public List<Map<String, Object>> findActivityByCompany(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findActivityByCompany",map);
	}

	@Override
	public List<Map<String, Object>> findActivityRuleByActivity(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findAllActivityRule",map);
	}

	@Override
	public Integer clearSpreadCode(Map<String, String> map) {
		return this.getSqlSession().update("spread.clearSpreadCode",map);
	}
	
	@Override
	public List<Map<String, Object>> findPromotionUserCounts(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findPromotionUserCounts",map);
	}
	
	//查所优惠券
	@Override
	public List<Map<String, Object>> findRules(Map<String, String> map) {
		return this.getSqlSession().selectList("spread.findRules",map);
	}
	@Override
	public Integer findPromoyionUsercountsCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("spread.findPromoyionUsercountsCnt",map);
	}
	
}
