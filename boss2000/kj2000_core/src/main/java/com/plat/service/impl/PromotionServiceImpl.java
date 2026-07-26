package com.plat.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import com.plat.util.Common;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.plat.dao.IPromotionDao;
import com.plat.service.IPromotionService;


import net.sf.json.JSONArray;

@Service
public class PromotionServiceImpl implements IPromotionService {
	private Logger logger = Logger.getLogger(PromotionServiceImpl.class);

	@Resource
	private IPromotionDao promotionDaoImpl;
	
	@Override
	public List<Map<String, Object>> findPromotionRule(Map<String, String> map) {
		return promotionDaoImpl.findPromotionRule(map);
	}
	
	@Override
	public Integer findPromotionRuleCnt() {
		return promotionDaoImpl.findPromotionRuleCnt();
	}


	@Override
	public String insertPromotionRule(Map<String, String> map) {
		String rule_name = map.get("rule_name");
		Map<String, Object> promotionRule = promotionDaoImpl.findPromotionRuleByName(rule_name);
		if(promotionRule!=null&&promotionRule.get("rule_name")!=null&&StringUtils.isNotBlank((String)promotionRule.get("rule_name"))) {
				logger.error("新增发放规则"+map.get("rule_name")+"，规则名重复，失败");
				return "规则名已存在";
		}else {
			Integer rows = promotionDaoImpl.insertPromotionRule(map);
			if(rows>0) {
				return Common.SUCCESS;
			}else {
				return Common.FAILURE;
			}
		}
	}

	@Override
	public String updatePromtionRuleById(Map<String, String> map) {
		Integer rows = promotionDaoImpl.updatePromtionRuleById(map);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	@Override
	public String deletePromotionRule(String ruleId) {
		
		//判定是否已绑定优惠券
		Integer cnt = promotionDaoImpl.existsRuleId(ruleId);
		
		if(!(cnt>0)) {
			Integer rows = promotionDaoImpl.deletePromotionRule(ruleId);
			if(rows>0) {
				return Common.SUCCESS;
			}else {
				return Common.FAILURE;
			}
		}else {
			return "bad";
		}
		
	}

	@Override
	public List<Map<String, Object>> findActivity(Map<String, String> map) {
		return promotionDaoImpl.findActivity(map);
	}

	@Override
	public Integer findActivityCnt(Map<String, String> map) {
		return promotionDaoImpl.findActivityCnt(map);
	}

	@Override
	public List<Map<String, Object>> findAllActivity(Map<String, String> map) {
		return promotionDaoImpl.findAllActivity(map);
	}

	@Override
	public String updateActivityById(Map<String, String> map) {
		int rows = promotionDaoImpl.updateActivityById(map);
		
//		String target_name = map.get("target_name");
//		String target_id = map.get("target_id");
		
		int sign = promotionDaoImpl.updateTarget(map);
		
		String msg = null;
		if(rows>0) {
			msg=Common.SUCCESS;
		}else {
			msg=Common.FAILURE;
		}
		return msg;
	}

	@Override
	public String delActivityById(String activity_id) {
		String msg = null;
		try {
			//根据AcId删除activity
			int rows = promotionDaoImpl.delActivityById(activity_id);
			//根据AcId删除activityRule
			int rows1 = promotionDaoImpl.delAcRuleByAcId(activity_id);
			//根据AcId删除target
			int rows2 = promotionDaoImpl.delTargetByAcId(activity_id);
			//根绝AcId获得TgId
			String TgId = promotionDaoImpl.getTgIdByAcid(activity_id);
			//根据TgId删除target_detail
			int rows3 = promotionDaoImpl.delTgDetailByTgId(TgId);
			
			msg=Common.SUCCESS;
		}catch(Exception e) {
			logger.error(e.getMessage());
			msg=Common.FAILURE;
		}
		return msg;
	}
	/**
	 * 修改发放对象规则
	 */
	@Override
	public String updateTargetById(Map<String, String> map) {
		int rows = promotionDaoImpl.updateTarget(map);
		
		String target_id = map.get("target_id");
		String target_default_id = map.get("target_default_id");
		
		if(target_default_id != null && target_default_id != ""){
			//根据target_default_id，查detail_default表，获得集合
			List<Map<String,String>> detDefList = promotionDaoImpl.findDetailDefByDefId(target_default_id);
			//将集合循环并添加进detail表中(加上target_id)
			for(Map<String,String> map2 : detDefList) {
				map2.put("target_id", target_id);
				//判断该target下是不是已经有了这个机器或组织
				List<Map<String,Object>> tgDetByTgIdRidList = promotionDaoImpl.getTgDetByTgIdRid(map2);
				if(tgDetByTgIdRidList == null || tgDetByTgIdRidList.size() == 0) {
					//添加到detail表中
					Integer row = promotionDaoImpl.addTargetDetail(map2);
				}
			}
		}
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	};
	
//	@Override
//	public void defaToDetDefToDet(String activity_id, String target_default_id) {
//		//根据target_default_id，查detail_default表，获得集合
//		List<Map<String,String>> detDefList = promotionDaoImpl.findDetailDefByDefId(target_default_id);
//		
//		//根据activity_id，查询target表，获得target_id
//		String target_id = promotionDaoImpl.getTgIdByAcid(activity_id);
//		
//		//将集合循环并添加进detail表中(加上target_id)
//		for(Map<String,String> map : detDefList) {
//			map.put("target_id", target_id);
//			//添加到detail表中
//			Integer rows = promotionDaoImpl.addTargetDetail(map);
//		}
//	}

	@Override
	public Map<String, Object> findTargetByActivityId(String activityId) {
		return promotionDaoImpl.findTargetByActivityId(activityId);
	};

	@Override
	public List<Map<String, Object>> findTargetDetailByTarget(Map<String, String> map) {
		return promotionDaoImpl.findTargetDetailByTargetId(map);
	};

	@Override
	public List<Map<String, Object>> findAllDefaultTarget() {
		return promotionDaoImpl.findAllDefaultTargetToChoose();
	};

	@Override
	public String setDefaultTargetForActivity(String targetId) {
		// TODO Auto-generated method stub
		return null;
	};

	@Override
	public String addTargetDetail(Map<String, String> map) {
		 int rows = promotionDaoImpl.addTargetDetail(map);
		 if(rows>0) {
			 return Common.SUCCESS;
		 }else {
			 return Common.FAILURE;
		 }
	};

	@Override
	public String removeTargetDetail(String detailId) {
		int rows = promotionDaoImpl.removeTargetDetail(detailId);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	};


	@Override
	public List<Map<String, Object>> findActivityRuleById(Map<String, String> map) {
		return promotionDaoImpl.findActivityRuleById(map);
	};

	@Override
	public String addActivityRule(Map<String, String> map) {
		int rows = promotionDaoImpl.addActivityRule(map);
		 if(rows>0) {
			 return Common.SUCCESS;
		 }else {
			 return Common.FAILURE;
		 }
	};

	@Override
	public String updateActivityRule(Map<String, String> map) {
		int rows = promotionDaoImpl.updateActivityRule(map);
		 if(rows>0) {
			 return Common.SUCCESS;
		 }else {
			 return Common.FAILURE;
		 }
	};

	@Override
	public String removeActivityRule(String activity_rule_id) {
		int rows = promotionDaoImpl.removeActivityRule(activity_rule_id);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	@Override
	public Integer findActivityRuleCnt(Map<String, String> map) {
		return promotionDaoImpl.findActivityRuleCnt(map);
	}

	@Override
	public List<Map<String, Object>> findAcNameAndTaId(Map<String, String> map) {
		return promotionDaoImpl.findAcNameAndTaId(map);
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyId(Map<String, String> map) {
		return promotionDaoImpl.findNeByCompanyId(map);
	};
	
	//----------------------------------------------------------------------
	@Override
	public List<Map<String, String>> searchCompayTree(Map<String, String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = promotionDaoImpl.searchCompayTree(map);	//TODO
		Map<String,String> cmpmap = new HashMap<String, String>();
		
		if(orglist != null && orglist.size() > 0){
			for (Map<String, Object> orgmap : orglist) {
				cmpmap.put(orgmap.get("company_id")+"", orgmap.get("company_name") + ""); //保存公司key-vaue(id:name)
			}
			for (Map<String, Object> orgmap : orglist) {
				Object hierarchyobj = orgmap.get("hierarchy");
				if(hierarchyobj != null && StringUtils.isNotBlank(hierarchyobj.toString())){//
					String[] h_arr = hierarchyobj.toString().split(",");
					int count = h_arr.length;
					Map<String, String> treemap = null;
					for(int j = count; j>0; j--){
						treemap = new HashMap<String, String>(); 
						String orgid = h_arr[j-1];
						if(StringUtils.isNotBlank(orgid) && cmpmap.get(orgid) != null){
							
							treemap.put("hierarchy", hierarchyobj.toString());//测试
							
							treemap.put("id", orgid);
							treemap.put("text", cmpmap.get(orgid));
							treemap.put("checked", "false");
							if(treelist.size() > 0){
								treemap.put("children", JSONArray.fromObject(treelist).toString());
								treelist.remove(0);
							}else{
								treemap.put("children","[]");
							}
							treelist.add(0,treemap);
						}
					}
				}
				break;
			}
		}
		return treelist;
	}
	
	@Override
	public List<Map<String, String>> loadOrgTreeRoot(Map<String, String> map) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = promotionDaoImpl.loadOrgTreeRoot(map);
		if(orglist != null && orglist.size() > 0){
			Map<String, String> retmap = null;
			for (Map<String, Object> orgmap : orglist) {
				retmap = new HashMap<String, String>();
				retmap.put("id",  orgmap.get("company_id")  + "");
				retmap.put("text",  orgmap.get("company_name")+"");
				Object cntobj = orgmap.get("cnt");
				if(cntobj != null && Integer.valueOf(cntobj.toString()) <1){
					retmap.put("leaf","true" );
				}
				treelist.add(retmap);
			}
		}
		return treelist;
	}
	
	@Override
	public List<Map<String, String>> loadOrgTree(String companyId) {
		List<Map<String, String>> treelist = new ArrayList<Map<String, String>>();
		List<Map<String, Object>> orglist = promotionDaoImpl.loadOrgTreeByPid(StringUtils.isNotBlank(companyId) ? companyId : "-1");
		if(orglist != null && orglist.size() > 0){
			Map<String, String> map = null;
			for (Map<String, Object> orgmap : orglist) {
				map = new HashMap<String, String>();
				map.put("id",  orgmap.get("company_id")  + "");
				map.put("text",  orgmap.get("company_name")+"");
				
				map.put("c_hierarchy",  orgmap.get("hierarchy")+"");//测试
				
				Object cntobj = orgmap.get("cnt");
				if(cntobj != null && Integer.valueOf(cntobj.toString()) <1){
					map.put("leaf","true" );
				}
				treelist.add(map);
			}
		}
		return treelist;
	}

	@Override
	public String delTarDetByTarDetId(String target_detail_id) {
		int rows = promotionDaoImpl.delTarDetByTarDetId(target_detail_id);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	
	@Override
	public String setTgDefaultDetailFromTgDetail(String target_id) {
		try {
			//1、findTgDetailById：根据target_detail_id获得target_detail数据
//			Map<String,Object> TgDtailMap = promotionDaoImpl.findTgDetailById(target_detail_id);
			
			//2.1、根据target_id 获得target数据
//			Integer target_id =  (Integer) TgDtailMap.get("target_id");
//			Map<String,Object> TgMap = promotionDaoImpl.findTargetById(target_id.toString());
			Map<String,Object> TgMap = promotionDaoImpl.findTargetById(target_id);
			//2.2、并将TgMap存放在target_default表中，并返回新添加的主键 target_default_id
			int row = promotionDaoImpl.setTargetToDefault(TgMap);
			long target_default_id = (long) TgMap.get("target_default_id");
			
			//-------------------以上，存到target_default表中,并返回新增加的id------------------------
			
			//根据target_id 获得target_detail集合数据，然后将其循环，添加进target_default_detail表中
			List<Map<String, Object>> detailList =  promotionDaoImpl.findDetailBytargetId(target_id);
			for(Map<String, Object> map :detailList) {
				map.put("target_default_id",target_default_id);
				int rows = promotionDaoImpl.insertDefaultDetail(map);
			}
			
//			TgDtailMap.put("target_default_id",target_default_id);
//			//4、添加进target_default_detail表中
//			int rows = promotionDaoImpl.insertDefaultDetail(TgDtailMap);
			
//			if(!(rows>0)||!(row>0)) {
//				return Common.FAILURE;
//			}
			return Common.SUCCESS;
		}catch(Exception e) {
			logger.error(e.getMessage());
			return Common.FAILURE;
		}
	}

	@Override
	public String updateTgDetailStatusById(Map<String, String> map) {
		Integer rows = promotionDaoImpl.updateTgDetailStatusById(map);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}


	@Override
	public String getConIdByNeId(String res_id) {
		return promotionDaoImpl.getConIdByNeId(res_id);
	}
	@Override
	public List<Map<String, Object>> getTgDetByRid(Map<String, String> mapTest) {
		return promotionDaoImpl.getTgDetByRid(mapTest);
	}

	@Override
	public String getPconIdByCid(String res_id) {
		return promotionDaoImpl.getPconIdByCid(res_id);
	}

	@Override
	public List<Map<String, Object>> getTgDetByTgIdRid(Map<String, String> mapTest) {
		return promotionDaoImpl.getTgDetByTgIdRid(mapTest);
	}
	
//---------------------------------------------------------------------------------------
//	@Override
//	public String insertActivity(Map<String, String> map) {
//		int rows = promotionDaoImpl.insertActivity(map);
//		String msg = null;
//		if(rows>0) {
//			msg=Common.SUCCESS;
//		}else {
//			msg=Common.FAILURE;
//		}
//		return msg;
//	}
//	@Override
//	public String setTargetForActivity(Map<String, String> map) {
//		int rows = promotionDaoImpl.addTarget(map);
//		
//		String target_id = map.get("target_id");
//		String target_default_id = map.get("target_default_id");
//		
//		if(target_default_id != null && target_default_id != ""){
//			//根据target_default_id，查detail_default表，获得集合
//			List<Map<String,String>> detDefList = promotionDaoImpl.findDetailDefByDefId(target_default_id);
//			//将集合循环并添加进detail表中(加上target_id)
//			for(Map<String,String> map2 : detDefList) {
//				map2.put("target_id", target_id);
//				//添加到detail表中
//				Integer row = promotionDaoImpl.addTargetDetail(map2);
//			}
//		}
//		if(rows>0) {
//			return Common.SUCCESS;
//		}else {
//			return Common.FAILURE;
//		}
//	}

	/**
	 * 新增活动
	 */
	@Override
	public String insertActivity(Map<String, String> map) {
		//1、添加活动
		int rows = promotionDaoImpl.insertActivity(map);
		//返回活动id(map中已经存在了，不用单独提出来了)
//		String activity_id = map.get("activity_id");
		
		//2、添加target，返回targetid
		int sign = promotionDaoImpl.addTarget(map);
		Object pp = map.get("target_id");
		String target_id = pp.toString();
		
		//3、添加到target_detail
		String target_default_id = map.get("target_default_id");
		if(target_default_id != null && target_default_id != ""){
			//根据target_default_id，查detail_default表，获得集合
			List<Map<String,String>> detDefList = promotionDaoImpl.findDetailDefByDefId(target_default_id);
			//将集合循环并添加进detail表中(加上target_id)
			for(Map<String,String> map2 : detDefList) {
				map2.put("target_id", target_id);
				//添加到detail表中
				Integer row = promotionDaoImpl.addTargetDetail(map2);
			}
		}
		
		String msg = null;
		if(rows>0) {
			msg=Common.SUCCESS;
		}else {
			msg=Common.FAILURE;
		}
		return msg;
	}
	
	/**
	 * 新增target和targetdetail（回头删除了，可能没用了）
	 */
	@Override
	public String setTargetForActivity(Map<String, String> map) {
		int rows = promotionDaoImpl.addTarget(map);
		
		String target_id = map.get("target_id");
		String target_default_id = map.get("target_default_id");
		
		if(target_default_id != null && target_default_id != ""){
			//根据target_default_id，查detail_default表，获得集合
			List<Map<String,String>> detDefList = promotionDaoImpl.findDetailDefByDefId(target_default_id);
			//将集合循环并添加进detail表中(加上target_id)
			for(Map<String,String> map2 : detDefList) {
				map2.put("target_id", target_id);
				//添加到detail表中
				Integer row = promotionDaoImpl.addTargetDetail(map2);
			}
		}
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}
}
