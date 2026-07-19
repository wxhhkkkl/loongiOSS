package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.xwork.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.ICommandPayDao;
import com.plat.dao.IOrgUserDao;
import com.plat.service.ICommandPayService;
import com.plat.util.Common;
import com.plat.util.PasswdYearcardUtil;

@Service
public class CommandPayServiceImpl implements ICommandPayService {
	
	@Resource
	private IOrgUserDao orgmgrDao;
	
	@Resource
	private ICommandPayDao commandPayDao;
	
	@Override
	public List<Map<String, Object>> findCommandPay(Map<String, String> map) {
		return commandPayDao.findCommandPay(map);
	}

	@Override
	public Integer findCommandPayCount(Map<String, String> map) {
		return commandPayDao.findCommandPayCount(map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayDetail(
			Map<String, String> map) {
		return commandPayDao.findCommandPayDetail(map);
	}

	@Override
	public Integer findCommandPayDetailCount(Map<String, String> map) {
		return commandPayDao.findCommandPayDetailCount(map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayNeRelation(
			Map<String, String> map) {
		return commandPayDao.findCommandPayNeRelation(map);
	}

	@Override
	public Integer findCommandPayNeRelationCount(Map<String, String> map) {
		return commandPayDao.findCommandPayNeRelationCount(map);
	}
	
	/**
	 * 创建批次
	 */
	@Transactional
	@Override
	public String addPromotionPasswd(Map<String, Object> map) {
		// 批次号
		String batch_no = String.valueOf(System.currentTimeMillis()) + Thread.currentThread().getId();
		String company_id = MapUtils.getString(map, "company_id");
		Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
		String hierarchy = MapUtils.getString(hMap, "hierarchy");
		map.put("hierarchy", hierarchy);
		// 批次数量
		Integer batch_count = MapUtils.getInteger(map, "batch_count");
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		Map<String, Object> paramMap = null;
		for (int i = 1; i <= batch_count; i++) {
			paramMap = new HashMap<String, Object>();
			paramMap.putAll(map);
			paramMap.put("batch_no", batch_no + i);
			list.add(paramMap);
		}
		hMap.clear();
		hMap.put("list", list);
		// 查询主键id
		Integer pdmsg = commandPayDao.addPromotionPasswd(hMap);
		String create_date = MapUtils.getString(map, "create_date");
		List<String> passwdIdList = new ArrayList<String>();
		hMap.clear();
		hMap.putAll(map);
		if(pdmsg <=0){
			return Common.FAILURE;
		}
		passwdIdList = commandPayDao.findPromotionPasswdIdList(create_date);
		map.put("passwdIdList", passwdIdList);
		Integer prmsg = addPasswdRes(map);
		if(prmsg <= 0){
			return Common.FAILURE;
		}
		Integer ppdmsg = addPromotionPasswdDetail(hMap);
		if(ppdmsg <= 0){
			return Common.FAILURE;
		}
		return Common.SUCCESS;
	}
	
	/**
	 * <pre>addPromotionPasswdDetail(添加PromotionPasswdDetail详情表)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月19日 下午12:43:37    
	 * @param map
	 * @return</pre>
	 */
	@Transactional
	public Integer addPromotionPasswdDetail (Map<String, Object> map){
		map.put("use_status", 0);
		//增加进去的批次id集合
		List<String> passwdIdList = commandPayDao.findPromotionPasswdIdList(map.get("create_date").toString());
		Integer batch_cnt = MapUtils.getInteger(map, "batch_cnt");
		Integer msg = 0;
		for (String passwd_id : passwdIdList) {
			map.put("passwd_id", passwd_id);
			String batch_no = commandPayDao.getBatchNo(passwd_id);
			for (int j = 1; j <= batch_cnt; j++) {
				map.put("batch_no", batch_no);
				map.put("passwd_val", PasswdYearcardUtil.generateShortUuid());
				msg = commandPayDao.addPromotionPasswdDetail(map);
			}
		}
		return msg;
	}
	
	/**
	 * <pre>addPasswdRes(添加PasswdRes表)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月16日 下午4:30:24    
	 * @param map
	 * @return</pre>
	 */
	@Transactional
	public Integer addPasswdRes(Map<String, Object> map){
		String target_type = map.get("target_type").toString();
		String company_id = map.get("company_id").toString();
		Integer prmsg = 0;
		if (target_type.equals("1")) {
			Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
			String hierarchy = hMap.get("hierarchy").toString();
			map.put("hierarchy", hierarchy);
			prmsg = commandPayDao.addPasswdResCommand(map);
		}else {
			String neId = map.get("ne_id").toString();
			String[] neIdList = neId.split(",");
			String ne_id = "";
			for (int i = 0; i < neIdList.length; i++) {
				ne_id = neIdList[i];
//				String neHierarchy = commandPayDao.findHierarchyByNeId(ne_id);
//				map.put("neHierarchy", neHierarchy);
				map.put("ne_id", ne_id);
				prmsg = commandPayDao.addPasswdResNe(map);
			}
		}
		return prmsg;
	}

	/**
	 * 修改
	 */
	@Transactional
	@Override
	public String updatePromotionPasswd(Map<String, Object> map) {
		String neId = MapUtils.getString(map, "ne_id");
		String company_id = MapUtils.getString(map, "company_id");
		commandPayDao.updateTimeoutInvalid(map);
		Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
		String hierarchy = MapUtils.getString(hMap, "hierarchy");
		map.put("hierarchy", hierarchy);
		List<String> passwdIdList = commandPayDao.getPasswdIdListByBatchNo(map.get("batch_no").toString());
		map.put("passwdIdList", passwdIdList);
		Integer msg =  0 ;
		String target_type = MapUtils.getString(map, "target_type");
		if ( target_type.equals("2")) {
			if (!StringUtils.isNotBlank(neId)) {
				return Common.FAILURE;
			}
			commandPayDao.updatePromotionPasswd(map);
			commandPayDao.updatePromotionPasswdDetail(map);
			Integer m = commandPayDao.daletePromotionPasswd(map);
			if (m > 0) {
				String[] neIdList = neId.split(",");
				String ne_id = "";
				for (int i = 0; i < neIdList.length; i++) {
					ne_id = neIdList[i];
//					String neHierarchy = commandPayDao.findHierarchyByNeId(ne_id);
//					map.put("hierarchy", neHierarchy);
					map.put("ne_id", ne_id);
					msg = commandPayDao.addPasswdResNe(map);
				}
			}else{
				msg = 0;
			}
		}else {
			map.put("target_type", "1");
			commandPayDao.updatePromotionPasswdDetail(map);
			msg = commandPayDao.updatePromotionPasswd(map);
			msg = commandPayDao.updatePromotionPasswdRes(map);
		//	msg = commandPayDao.addPasswdResCommand(map);
		}
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	/**
	 * 作废
	 */
	@Override
	public String cancellationPromotionPasswd(Map<String, Object> map) {
		Integer msg = commandPayDao.cancellationPromotionPasswd(map);
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	/**
	 * 根据口令码查询批次号
	 */
	@Override
	public String findBatchNoByPasswdVal(String passwd_val) {
		return commandPayDao.findBatchNoByPasswdVal(passwd_val);
	}

	@Override
	public String distributionPromotionPasswd(Map<String, Object> map) {
		String company_id = MapUtils.getString(map, "company_id");
		Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
		String hierarchy = MapUtils.getString(hMap, "hierarchy");
		map.put("hierarchy", hierarchy);
		Integer msg = commandPayDao.distributionPromotionPasswd(map);
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map) {
		return commandPayDao.findNeByCompanyHierarchy(map);
	}

	@Override
	public Integer passwdTimeoutInvalid() {
		return commandPayDao.passwdTimeoutInvalid();
	}

	@Override
	public String findTargerTypeByPasswd(Map<String, String> map) {
		return commandPayDao.findTargerTypeByPasswd(map);
	}

	@Override
	public List<Map<String, Object>> findBannerList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findBannerList(map);
	}
	@Override
	public List<Map<String, Object>> findBannerListByNe(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findBannerListByNe(map);
	}
	
	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findBannerListCut(map);
	}

	@Override
	public List<Map<String, Object>> findBannerRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findBannerRelation(map);
	}

	@Override
	public Integer findBannerRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findBannerRelationCut(map);
	}
	@Override
	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findGoodsRelation(map);
	}

	@Override
	public Integer findGoodsRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return commandPayDao.findGoodsRelationCut(map);
	}

	@Override
	public String selNeHierarchy(String idss) {
		// TODO Auto-generated method stub
		return commandPayDao.selNeHierarchy(idss);
	}
	@Override
	public String selNeId(String neno) {
		// TODO Auto-generated method stub
		return commandPayDao.selNeId(neno);
	}
	@Override
	@Transactional
	public String addBannerRes(Map<String,String> map){
		String res_type = map.get("res_type");
		String company_id = map.get("company_id");
		Integer msg = 0 ;
		String r_arrNeNo = map.get("r_arrNeNo");
		String[] nenoids = replaceSpecialStr(r_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
		if (res_type.equals("2")) {
			for(int i=0; i<nenoids.length; i++){
				String neno = nenoids[i];
				String idss = selNeId(neno);
				if (idss == null) {
					return "适用范围：设备SN="+neno+",未找到";
				}
				map.put("res_id", idss);
				String neHierarchy = selNeHierarchy(idss);
				map.put("hierarchy", neHierarchy);
				msg = commandPayDao.addBannerRes(map);
				if (msg<=0) {
					return "适用范围：设备SN="+neno+",保存失败";
				}
			}
		}else{
			String coHierarchy = selComHierarchy(company_id);
			map.put("res_id",company_id);
			map.put("hierarchy",coHierarchy);
			msg = commandPayDao.addBannerRes(map);
			if (msg<=0) {
				return "适用范围：机构id="+company_id+",保存失败";
			}
		}
		return "";
	}
	public static String replaceSpecialStr(String str) {
        String repl = "";
        if (str!=null) {
            Pattern p = Pattern.compile("\\s*|\t|\r|\n");
            Matcher m = p.matcher(str);
            repl = m.replaceAll("");
        }
        return repl;
    }
	
	
	@Override
	public Integer addGoodsRes(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return commandPayDao.addGoodsRes(map);
	}

	@Override
	public String selComHierarchy(String company_id) {
		// TODO Auto-generated method stub
		return commandPayDao.selComHierarchy(company_id);
	}

	@Override
	public List<Map<String, Object>> findGoodsList(Map<String, String> map) {
		return commandPayDao.findGoodsList(map);
	}

	@Override
	public Integer findGoodsListCut(Map<String, String> map) {
		return commandPayDao.findGoodsListCut(map);
	}

	@Override
	public String updGoodsEnableStatus(Map<String, String> map) {
		Integer rows = commandPayDao.updGoodsEnableStatus(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public String addBannerMag(Map<String, String> map) {
		Integer rows = commandPayDao.addBannerMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public String addGoodsMag(Map<String, Object> map) {
		Integer rows = commandPayDao.addGoodsMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	public String findByNextId(Map<String, String> map) {
		return commandPayDao.findByNextId(map);
	}
	@Override
	public String findByGoodsNextId(Map<String, Object> map) {
		return commandPayDao.findByGoodsNextId(map);
	}

	@Override
	public String updBannerMag(Map<String, Object> map) {
		Integer rows = commandPayDao.updBannerMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	public String updGoodsMag(Map<String, Object> map) {
		Integer rows = commandPayDao.updGoodsMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public Integer updBannerRes(Map<String, Object> map) {
		return commandPayDao.updBannerRes(map);
	}
	@Override
	public Integer updGoodsRes(Map<String, Object> map) {
		return commandPayDao.updGoodsRes(map);
	}

	@Override
	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map) {
		return commandPayDao.findLeaseNeByCompanyId(map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map) {
		return commandPayDao.findCommandPayCompanyRelation(map);
	}

	@Override
	public Integer findCommandPayCompanyRelationCount(Map<String, String> map) {
		return commandPayDao.findCommandPayCompanyRelationCount(map);
	}
	
	
}
