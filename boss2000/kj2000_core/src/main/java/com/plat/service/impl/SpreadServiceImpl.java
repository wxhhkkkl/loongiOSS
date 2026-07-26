package com.plat.service.impl;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.plat.dao.ISpreadDao;
import com.plat.service.ISpreadService;
import com.plat.util.Common;

@Service
public class SpreadServiceImpl implements ISpreadService {
	private Logger logger =  Logger.getLogger(SpreadServiceImpl.class); 
	@Resource
	private ISpreadDao spreadDaoImpl;
	
	@Override
	public List<Map<String, Object>> findVoucherSpread(Map<String, String> map) {
		List<Map<String,Object>> voucherSpread = spreadDaoImpl.findVoucherSpread(map);
		for (Map<String, Object> map2 : voucherSpread) {
			String start="";
			if(map2.get("start_time")!=null) {
				 start =map2.get("start_time").toString();
			}
			String end="";
			if(map2.get("end_time")!=null) {
				 end =map2.get("end_time").toString();
			}
			map2.put("able_time", start+"--"+end);
		}
		return voucherSpread;
	}

	@Override
	public Integer findVoucherSpreadCnt(Map<String, String> map) {
		return spreadDaoImpl.findVoucherSpreadCnt(map);
	}

	@Override
	public List<Map<String, Object>> findUser(Map<String, String> map) {
		return spreadDaoImpl.findUser(map);
	}

	@Override
	public Integer findLastBatchNo() {
		return spreadDaoImpl.findLastBatchNo();
	}
	

	@Override
	public List<Map<String, Object>> findAllActivityRule(Map<String,String> map) {
		return spreadDaoImpl.findAllActivityRule(map);
	}

	@Override
	public String addVoucheSpread(Map<String, String> map) {
		try {
			spreadDaoImpl.addVoucherSpread(map);
			String user_id = map.get("user_id");
			if(user_id==null || user_id.equals("")) {
				return Common.SUCCESS;
			}else {
				List<Map<String,Object>> list = spreadDaoImpl.findLastInsertSpread(Integer.valueOf(map.get("batch_no")));
				Map<String, Object> user = spreadDaoImpl.findUserById(user_id);
				for (Map<String, Object> map2 : list) {
					String spread_id = map2.get("spread_id").toString();
					Map<String,String> map3 = new HashMap<String,String>();
					map3.put("user_id",Long.toString((long)user.get("user_id")));
					map3.put("user_name", (String)user.get("realName"));
					map3.put("user_mobile", (String)user.get("userTel")!=null?(String)user.get("userTel"):"");
					map3.put("spread_id",spread_id);
					spreadDaoImpl.updateVoucherSpread(map3);
				}
			}
			return Common.SUCCESS;
		}catch(Exception e) {
			logger.error(e);
			return Common.FAILURE;
		}
		
	}

	@Override
	public String updateVoucherSpread(Map<String, String> map) {
		Map<String, Object> user = spreadDaoImpl.findUserById(map.get("user_id"));
		map.put("user_name", (String)user.get("realName"));
		map.put("user_mobile", (String)user.get("userTel"));
		Integer rows = spreadDaoImpl.updateVoucherSpread(map);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}


    @Override
	public List<Map<String, Object>> findVoucherSpreadDc(Map<String, String> map) {
		return spreadDaoImpl.findVoucherSpreadDc(map);
	}

	@Override
	public List<Map<String, Object>> findSpreadByDay(Map<String, String> map) {
		return spreadDaoImpl.findSpreadByDay(map);
	}

	@Override
	public Integer findSpreadByDayCnt(Map<String, String> map) {
		return spreadDaoImpl.findSpreadByDayCnt(map);
	}

	@Override
	public List<Map<String, Object>> findPromotionByDayCount(Map<String, String> map) {
		List<Map<String,Object>> list =null;
		try {
			list =  spreadDaoImpl.findPromotionByDayCount(map);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<Map<String, Object>> findPromotionUser(Map<String, String> map) {
		return spreadDaoImpl.findSpreadUser(map);
	}

	@Override
	public Integer findPromotionUserCnt(Map<String, String> map) {
		return spreadDaoImpl.findSpreadUserCnt(map);
	}

	@Override
	public String setSpreadCode(Map<String, String> map) {
        Integer rows = spreadDaoImpl.setSpreadCode(map);
        if(rows>0){
            return Common.SUCCESS;
        }else{
            return Common.FAILURE;
        }
    }
	@Override
	public String findCompanyHierarchyByCompanyId(String company_id) {
		// TODO Auto-generated method stub
		return spreadDaoImpl.findCompanyHierarchyByCompanyId(company_id);
	}

	@Override
	public String distribution(String hierarchy, String[] batch_nos, String company_id, Object userId, String remark,
			String currentTime) {
		List<String> batchList = Arrays.asList(batch_nos);
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("hierarchy", hierarchy);
		map.put("batchList", batchList);
		map.put("company_id", company_id);
		map.put("userId", userId);
		map.put("remark", remark);
		map.put("currentTime", currentTime);
		Integer rows = spreadDaoImpl.distribution(map);
		if(rows>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	@Override
	public List<Map<String, Object>> findActivityByCompany(Map<String, String> map) {
		return spreadDaoImpl.findActivityByCompany(map);
	}

	@Override
	public List<Map<String, Object>> findActivityRuleByActivity(Map<String, String> map) {
		return spreadDaoImpl.findActivityRuleByActivity(map);
	}

	@Override
	public String clearSpreadCode(Map<String, String> map) {
		Integer integer = spreadDaoImpl.clearSpreadCode(map);
		if(integer>0){
			return Common.SUCCESS;
		}else{
			return Common.FAILURE;
		}

	}
	
	@Override
	public List<Map<String, Object>> findPromotionUserCounts(Map<String, String> map) {
		return spreadDaoImpl.findPromotionUserCounts(map);
	}
	
	//查所优惠券
	@Override
	public List<Map<String, Object>> findRules(Map<String, String> map) {
		return spreadDaoImpl.findRules(map);
	}
	@Override
	public Integer findPromoyionUsercountsCnt(Map<String, String> map) {
		return spreadDaoImpl.findPromoyionUsercountsCnt(map);
	}
	
}
