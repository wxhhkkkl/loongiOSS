package com.plat.service;

import java.util.List;
import java.util.Map;

public interface IPromotionService {
	
//	PromotionRule
	List<Map<String,Object>> findPromotionRule(Map<String, String> map);
	Integer findPromotionRuleCnt();
	String insertPromotionRule(Map<String, String> map);
	String updatePromtionRuleById(Map<String, String> map);
	String deletePromotionRule(String ruleId);
	
//	Activity
	List<Map<String,Object>> findActivity(Map<String, String> map);
	Integer findActivityCnt(Map<String, String> map);
	List<Map<String,Object>> findAllActivity(Map<String, String> map);
	String insertActivity(Map<String, String> map);
	String updateActivityById(Map<String, String> map);
	String delActivityById(String activity_id);
	
//	DefaultTarget
	Map<String,Object> findTargetByActivityId(String activityId);	
	String updateTargetById(Map<String, String> map);
	List<Map<String,Object>> findAllDefaultTarget();				
	String setTargetForActivity(Map<String, String> map);
	String setDefaultTargetForActivity(String targetId);
	
//	target_detail
	List<Map<String,Object>> findTargetDetailByTarget(Map<String, String> map);
	String addTargetDetail(Map<String, String> map);
	String removeTargetDetail(String detailId);
	String delTarDetByTarDetId(String target_detail_id);
	String setTgDefaultDetailFromTgDetail(String target_id);
	String updateTgDetailStatusById(Map<String, String> map);
	
//	activity_rule
	List<Map<String,Object>> findActivityRuleById(Map<String, String> map);//根据activityID查询activity_rule表,找到所有对应的促销券
	Integer findActivityRuleCnt(Map<String, String> map);
	String addActivityRule(Map<String, String> map);
	String updateActivityRule(Map<String, String> map);
	String removeActivityRule(String activity_rule_id);
	
//	活动参与规则详情
	List<Map<String, Object>> findAcNameAndTaId(Map<String, String> map);
	List<Map<String, Object>> findNeByCompanyId(Map<String, String> map);
	
	//------------------------------------------------------------
//	公司树搜索
	public  List<Map<String, String>>  searchCompayTree(Map<String, String> map);
//	 加载公司树根节点
	public  List<Map<String, String>>  loadOrgTreeRoot(Map<String, String> map);
//	加载子公司
	public  List<Map<String, String>>  loadOrgTree(String companyId);
	
	
	String getConIdByNeId(String res_id);
	List<Map<String, Object>> getTgDetByRid(Map<String, String> mapTest);
	String getPconIdByCid(String res_id);
	List<Map<String, Object>> getTgDetByTgIdRid(Map<String, String> mapTest);
}
