package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.IPromotionDao;

@Repository
public class PromotionDaoImpl extends SqlSessionDaoSupport implements IPromotionDao {
	private Logger logger = LoggerFactory.getLogger(PromotionDaoImpl.class);

	@Override
	public List<Map<String, Object>> findPromotionRule(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findPromotionRule",map);
	}

	@Override
	public Integer insertPromotionRule(Map<String, String> map) {
		return this.getSqlSession().insert("promotion.insertPromotionRule",map);
	}

	@Override
	public Integer updatePromtionRuleById(Map<String, String> map) {
		return this.getSqlSession().update("promotion.updatePromtionRuleById",map);
	}

	@Override
	public Integer deletePromotionRule(String ruleId) {
		return this.getSqlSession().delete("promotion.deletePromotionRule",ruleId);
	}

	@Override
	public Map<String, Object> findPromotionRuleByName(String rule_name) {
		return this.getSqlSession().selectOne("promotion.findPromotionRuleByName",rule_name);
	}

	@Override
	public Integer findPromotionRuleCnt() {
		return this.getSqlSession().selectOne("promotion.findPromotionRuleCnt");
	}

	@Override
	public List<Map<String, Object>> findActivity(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findActivity",map);
	}

	@Override
	public Integer findActivityCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("promotion.findActivityCnt",map);
	}

	@Override
	public List<Map<String, Object>> findAllActivity(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findAllActivity",map);
	}

	@Override
	public Integer insertActivity(Map<String, String> map) {
		return this.getSqlSession().insert("promotion.insertActivity",map);
	}

	@Override
	public Integer updateActivityById(Map<String, String> map) {
		return this.getSqlSession().update("promotion.updateActivityById",map);
	}

	@Override
	public Integer delActivityById(String activity_id) {
		return this.getSqlSession().delete("promotion.delActivityById",activity_id);
	}

	@Override
	public Map<String, Object> findTargetByActivityId(String avtivity_id) {
		return this.getSqlSession().selectOne("promotion.findTargetByActivityId",avtivity_id);
	}

	@Override
	public Integer addTarget(Map<String, String> map) {
		return this.getSqlSession().insert("promotion.addTarget",map);
	}

	@Override
	public Integer updateTarget(Map<String, String> map) {
		return this.getSqlSession().update("promotion.updateTarget",map);
	}

	@Override
	public List<Map<String, Object>> findAllDefaultTargetToChoose() {
		return this.getSqlSession().selectList("promotion.findAllDefaultTargetToChoose");
	}

	@Override
	public Map<String, Object> findDefaultTargetById(String target_default_id) {
		return this.getSqlSession().selectOne("promotion.findDefaultTargetById",target_default_id);
	}

	@Override
	public Integer addTargetDetail(Map<String, String> map) {
		return this.getSqlSession().insert("promotion.insertTargetDetail",map);
	}

	@Override
	public Integer removeTargetDetail(String detailId) {
		return this.getSqlSession().delete("promotion.removeTargetDetailById",detailId);
	}

	@Override
	public List<Map<String, Object>> findTargetDetailByTargetId(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findTargetDetail",map);
	}

	@Override
	public List<Map<String, Object>> findActivityRuleById(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findActivityRuleById",map);
	}

	@Override
	public Integer findActivityRuleCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("promotion.findActivityRuleCnt",map);
	}

	@Override
	public Integer addActivityRule(Map<String, String> map) {
		return this.getSqlSession().insert("promotion.addActivityRule",map);
	}

	@Override
	public Integer updateActivityRule(Map<String, String> map) {
		return this.getSqlSession().update("promotion.updateActivityRule",map);
	}

	@Override
	public Integer removeActivityRule(String activity_rule_id) {
		return this.getSqlSession().delete("promotion.removeActivityRule",activity_rule_id);
	}

	@Override
	public List<Map<String, Object>> findAcNameAndTaId(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findAcNameAndTaId",map);
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyId(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.findNeByCompanyId",map);
	}
	
	//-----------------------------------------------------
	@Override
	public List<Map<String, Object>> searchCompayTree(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.searchCompayTree", map);
	}
	@Override
	public List<Map<String, Object>> loadOrgTreeRoot(Map<String, String> map) {
		return this.getSqlSession().selectList("promotion.loadOrgTreeRoot", map);
	}
	@Override
	public List<Map<String, Object>> loadOrgTreeByPid(String p_company_id) {
		return this.getSqlSession().selectList("promotion.loadOrgTreeByPid", p_company_id);
	}

	@Override
	public Integer delTarDetByTarDetId(String target_detail_id) {
		return this.getSqlSession().delete("promotion.delTarDetByTarDetId",target_detail_id);
	}

	@Override
	public Map<String, Object> findTgDetailById(String target_detail_id) {
		return this.getSqlSession().selectOne("promotion.findTgDetailById",target_detail_id);
	}

	@Override
	public Integer insertDefaultDetail(Map<String, Object> map) {
		return this.getSqlSession().insert("promotion.insertDefaultDetail",map);
	}

	@Override
	public Map<String, Object> findTargetById(String target_id) {
		return this.getSqlSession().selectOne("promotion.findTargetById",target_id);
	}
	
	@Override
	public Integer setTargetToDefault(Map<String, Object> tgMap) {
		return this.getSqlSession().insert("promotion.setTargetToDefault",tgMap);
	}
	@Override
	public Integer existsRuleId(String ruleId) {
		return this.getSqlSession().selectOne("promotion.existsRuleIdInAcRule",ruleId);
	}
	@Override
	public List<Map<String, Object>> findDetailBytargetId(String targetId) {
		return this.getSqlSession().selectList("promotion.findDetailBytargetId", targetId);
	}

	@Override
	public Integer updateTgDetailStatusById(Map<String, String> map) {
		return this.getSqlSession().update("promotion.updateTgDetailStatusById",map);
	}

	@Override
	public List<Map<String, String>> findDetailDefByDefId(String target_default_id) {
		return this.getSqlSession().selectList("promotion.findDetailDefByDefId", target_default_id);
	}

	@Override
	public String getTgIdByAcid(String activity_id) {
		return this.getSqlSession().selectOne("promotion.getTgIdByAcid",activity_id);
	}

	@Override
	public String getConIdByNeId(String res_id) {
		return this.getSqlSession().selectOne("promotion.getConIdByNeId",res_id);
	}

	@Override
	public List<Map<String, Object>> getTgDetByRid(Map<String, String> mapTest) {
		return this.getSqlSession().selectList("promotion.getTgDetByRid",mapTest);
	}

	@Override
	public String getPconIdByCid(String res_id) {
		return this.getSqlSession().selectOne("promotion.getPconIdByCid",res_id);
	}

	@Override
	public List<Map<String, Object>> getTgDetByTgIdRid(Map<String, String> mapTest) {
		return this.getSqlSession().selectList("promotion.getTgDetByTgIdRid",mapTest);
	}

	
	
	
	@Override
	public Integer delAcRuleByAcId(String activity_id) {
		return this.getSqlSession().delete("promotion.delAcRuleByAcId",activity_id);
	}

	@Override
	public Integer delTargetByAcId(String activity_id) {
		return this.getSqlSession().delete("promotion.delTargetByAcId",activity_id);
	}

	@Override
	public Integer delTgDetailByTgId(String tgId) {
		return this.getSqlSession().delete("promotion.delTgDetailByTgId",tgId);
	}
	

}
