package com.plat.dao;

import java.util.List;
import java.util.Map;

public interface IPromotionDao {
	
	List<Map<String,Object>> findPromotionRule(Map<String, String> map);
	Integer findPromotionRuleCnt();
	Integer insertPromotionRule(Map<String, String> map);
	Integer updatePromtionRuleById(Map<String, String> map);
	Integer deletePromotionRule(String ruleId);
	Map<String,Object> findPromotionRuleByName(String rule_name);
	Integer existsRuleId(String ruleId);
	
	List<Map<String,Object>> findActivity(Map<String, String> map);
	Integer findActivityCnt(Map<String, String> map);
	List<Map<String,Object>> findAllActivity(Map<String, String> map);
	Integer insertActivity(Map<String, String> map);
	Integer updateActivityById(Map<String, String> map);
	Integer delActivityById(String activity_id);
	
	Map<String,Object> findTargetByActivityId(String avtivity_id);
	Integer addTarget(Map<String, String> map);
	Integer updateTarget(Map<String, String> map);

	List<Map<String,Object>> findAllDefaultTargetToChoose();
	Map<String,Object> findDefaultTargetById(String target_default_id);
	
	Integer addTargetDetail(Map<String, String> map);
	Integer removeTargetDetail(String detailId);
	Integer delTarDetByTarDetId(String target_detail_id);
	List<Map<String,Object>> findTargetDetailByTargetId(Map<String, String> map);
	Integer updateTgDetailStatusById(Map<String, String> map);
	
	List<Map<String, Object>> findActivityRuleById(Map<String, String> map);
	Integer findActivityRuleCnt(Map<String, String> map);
	Integer addActivityRule(Map<String, String> map);
	Integer updateActivityRule(Map<String, String> map);
	Integer removeActivityRule(String activity_rule_id);
	
	List<Map<String, Object>> findAcNameAndTaId(Map<String, String> map);
	List<Map<String, Object>> findNeByCompanyId(Map<String, String> map);
	
	//----------------------------------------------------------
	/**
	 * 搜索公司树节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> searchCompayTree(Map<String, String> map);
	/**
	 * 加载树根节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> loadOrgTreeRoot(Map<String, String> map);
	/**
	 * 加载父节点的所有的子节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> loadOrgTreeByPid(String p_company_id);
	//--------------------------------------------------------------
	
//	设为默认
	Map<String, Object> findTgDetailById(String target_detail_id);
	Integer insertDefaultDetail(Map<String, Object> tgDtailMap);
	Map<String, Object> findTargetById(String target_id);
	Integer setTargetToDefault(Map<String, Object> tgMap);
	
	
	List<Map<String, Object>> findDetailBytargetId(String targetId);
	List<Map<String, String>> findDetailDefByDefId(String target_default_id);
	String getTgIdByAcid(String activity_id);
	
	String getConIdByNeId(String res_id);
	List<Map<String, Object>> getTgDetByRid(Map<String, String> mapTest);
	String getPconIdByCid(String res_id);
	List<Map<String, Object>> getTgDetByTgIdRid(Map<String, String> mapTest);
	
	
	Integer delAcRuleByAcId(String activity_id);
	Integer delTargetByAcId(String activity_id);
	Integer delTgDetailByTgId(String tgId);
	
	
}
