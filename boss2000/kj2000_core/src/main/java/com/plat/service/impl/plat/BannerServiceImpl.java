package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.xwork.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IBannerDao;
import com.plat.dao.IDeviceDao;
import com.plat.dao.IOrgUserDao;
import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;
import com.plat.service.IBannerService;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;
import com.plat.util.PasswdYearcardUtil;

@Service
public class BannerServiceImpl implements IBannerService {
	
	@Resource
	private IOrgUserDao orgmgrDao;
	
	@Resource
	private IBannerDao bannerDao;
	
	@Resource
	private IDeviceDao deviceDao;
	
	@Override
	public List<Map<String, Object>> findCommandPay(Map<String, String> map) {
		return bannerDao.findCommandPay(map);
	}

	@Override
	public Integer findCommandPayCount(Map<String, String> map) {
		return bannerDao.findCommandPayCount(map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayDetail(
			Map<String, String> map) {
		return bannerDao.findCommandPayDetail(map);
	}

	@Override
	public Integer findCommandPayDetailCount(Map<String, String> map) {
		return bannerDao.findCommandPayDetailCount(map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayNeRelation(
			Map<String, String> map) {
		return bannerDao.findCommandPayNeRelation(map);
	}

	@Override
	public Integer findCommandPayNeRelationCount(Map<String, String> map) {
		return bannerDao.findCommandPayNeRelationCount(map);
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
		Integer pdmsg = bannerDao.addPromotionPasswd(hMap);
		String create_date = MapUtils.getString(map, "create_date");
		List<String> passwdIdList = new ArrayList<String>();
		hMap.clear();
		hMap.putAll(map);
		if(pdmsg <=0){
			return Common.FAILURE;
		}
		passwdIdList = bannerDao.findPromotionPasswdIdList(create_date);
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
		List<String> passwdIdList = bannerDao.findPromotionPasswdIdList(map.get("create_date").toString());
		Integer batch_cnt = MapUtils.getInteger(map, "batch_cnt");
		Integer msg = 0;
		for (String passwd_id : passwdIdList) {
			map.put("passwd_id", passwd_id);
			String batch_no = bannerDao.getBatchNo(passwd_id);
			for (int j = 1; j <= batch_cnt; j++) {
				map.put("batch_no", batch_no);
				map.put("passwd_val", PasswdYearcardUtil.generateShortUuid());
				msg = bannerDao.addPromotionPasswdDetail(map);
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
			prmsg = bannerDao.addPasswdResCommand(map);
		}else {
			String neId = map.get("ne_id").toString();
			String[] neIdList = neId.split(",");
			String ne_id = "";
			for (int i = 0; i < neIdList.length; i++) {
				ne_id = neIdList[i];
//				String neHierarchy = commandPayDao.findHierarchyByNeId(ne_id);
//				map.put("neHierarchy", neHierarchy);
				map.put("ne_id", ne_id);
				prmsg = bannerDao.addPasswdResNe(map);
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
		bannerDao.updateTimeoutInvalid(map);
		Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
		String hierarchy = MapUtils.getString(hMap, "hierarchy");
		map.put("hierarchy", hierarchy);
		List<String> passwdIdList = bannerDao.getPasswdIdListByBatchNo(map.get("batch_no").toString());
		map.put("passwdIdList", passwdIdList);
		Integer msg =  0 ;
		String target_type = MapUtils.getString(map, "target_type");
		if ( target_type.equals("2")) {
			if (!StringUtils.isNotBlank(neId)) {
				return Common.FAILURE;
			}
			bannerDao.updatePromotionPasswd(map);
			bannerDao.updatePromotionPasswdDetail(map);
			Integer m = bannerDao.daletePromotionPasswd(map);
			if (m > 0) {
				String[] neIdList = neId.split(",");
				String ne_id = "";
				for (int i = 0; i < neIdList.length; i++) {
					ne_id = neIdList[i];
//					String neHierarchy = commandPayDao.findHierarchyByNeId(ne_id);
//					map.put("hierarchy", neHierarchy);
					map.put("ne_id", ne_id);
					msg = bannerDao.addPasswdResNe(map);
				}
			}else{
				msg = 0;
			}
		}else {
			map.put("target_type", "1");
			bannerDao.updatePromotionPasswdDetail(map);
			msg = bannerDao.updatePromotionPasswd(map);
			msg = bannerDao.updatePromotionPasswdRes(map);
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
		Integer msg = bannerDao.cancellationPromotionPasswd(map);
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
		return bannerDao.findBatchNoByPasswdVal(passwd_val);
	}

	@Override
	public String distributionPromotionPasswd(Map<String, Object> map) {
		String company_id = MapUtils.getString(map, "company_id");
		Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
		String hierarchy = MapUtils.getString(hMap, "hierarchy");
		map.put("hierarchy", hierarchy);
		Integer msg = bannerDao.distributionPromotionPasswd(map);
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map) {
		return bannerDao.findNeByCompanyHierarchy(map);
	}

	@Override
	public Integer passwdTimeoutInvalid() {
		return bannerDao.passwdTimeoutInvalid();
	}

	@Override
	public String findTargerTypeByPasswd(Map<String, String> map) {
		return bannerDao.findTargerTypeByPasswd(map);
	}

	@Override
	public List<Map<String, Object>> findBannerList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findBannerList(map);
	}
	
	@Override
	public List<BannerPageCell> findBanners(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findBanners(map);
	}
	@Override
	public List<Map<String, Object>> findBannerListByNe(Map<String, String> map) {
		List<Map<String, Object>>  thelogin = new ArrayList<>();
		Map<String,Object> ne = deviceDao.findNeByNeNo(map);
		if(ne!=null){
			map.put("ne_hierarchy",ne.get("hierarchy").toString());
			
		}else{
			return thelogin;
		}
		
		
		
		// 先查询设备使用模板
		map.put("enable_status", "1");
		Map<String, Object> resMap = getOneBannerTemplateRes(map);
		//根据模板查询page
		if(resMap==null || resMap.size()==0){
			return thelogin;
		}
		String templateId = resMap.get("template_id").toString();//模板id
		map.put("template_id", templateId);
		List<Map<String,Object>> btPageMapList = getBannerTemplatePage(map);
		if(btPageMapList==null || btPageMapList.size()==0){
			return thelogin;
		}
		Set<String> bannerIds = new HashSet<String>();
		//遍历模板
		for(int i=0;i<btPageMapList.size();i++){
			Map<String, Object> btPageMap = btPageMapList.get(i);
			String banner_page = btPageMap.get("banner_page").toString();
			if(StringUtils.isBlank(banner_page)){
				continue;
			}
			int bannerPage = Integer.valueOf(banner_page);
			if(bannerPage<300 && btPageMap.get("banner_id")!=null){
				String banner_id = btPageMap.get("banner_id").toString();
				
				bannerIds.add(banner_id);
			}else{//根据page类型 继续查询metric
				List<Map<String,Object>> btmList = getBannerByTemplateMetric(map);
				if(btmList==null || btmList.size()==0){
					continue;
				}
				for(int j=0;j<btmList.size();j++){
					Map<String,Object> btm = btmList.get(j);
					String banner_id = btm.get("banner_id").toString();
					bannerIds.add(banner_id);
					
				}
			}
		}
		if(bannerIds.size()>0){
			String ids="";
			for(String id:bannerIds){
				ids+=(id+",");
			}
			map.put("bannerIds", ids.substring(0, ids.length()-1));
			thelogin.addAll(findBannerList(map));
		}
		
		return thelogin;
	}
	@Override
	public List<Map<String, Object>> getBannerByTemplateMetric(Map<String, String> map) {
		return bannerDao.getBannerByTemplateMetric(map);
	}

	@Override
	public List<Map<String, Object>> getBannerTemplateMetric(Map<String, String> map) {
		return bannerDao.getBannerTemplateMetric(map);
	}

	@Override
	public List<Map<String, Object>> getBannerTemplatePage(Map<String, String> map) {
		return bannerDao.getBannerTemplatePage(map);
	}
	
	@Override
	public Map<String, Object> getOneBannerTemplateRes(Map<String, String> map) {
		return bannerDao.getOneBannerTemplateRes(map);
	}
	
	
	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findBannerListCut(map);
	}

	@Override
	public List<Map<String, Object>> findBannerRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findBannerRelation(map);
	}

	@Override
	public Integer findBannerRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findBannerRelationCut(map);
	}
	@Override
	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findGoodsRelation(map);
	}

	@Override
	public Integer findGoodsRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerDao.findGoodsRelationCut(map);
	}

	@Override
	public String selNeHierarchy(String idss) {
		// TODO Auto-generated method stub
		return bannerDao.selNeHierarchy(idss);
	}
	@Override
	public String selNeId(String neno) {
		// TODO Auto-generated method stub
		return bannerDao.selNeId(neno);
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
				msg = bannerDao.addBannerRes(map);
				if (msg<=0) {
					return "适用范围：设备SN="+neno+",保存失败";
				}
			}
		}else{
			String coHierarchy = selComHierarchy(company_id);
			map.put("res_id",company_id);
			map.put("hierarchy",coHierarchy);
			msg = bannerDao.addBannerRes(map);
			if (msg<=0) {
				return "适用范围：机构id="+company_id+",保存失败";
			}
		}
		return "";
	}
	
	@Override
	@Transactional
	public String addBannerTemplateRes(Map<String,String> map){
		String res_type = map.get("res_type");
		Integer msg = 0 ;
		if (StringUtils.isNotBlank(res_type)&& res_type.equals("2")) {
			String a_arrNeNo = map.get("a_arrNeNo");
			String[] nenoids = replaceSpecialStr(a_arrNeNo).trim().replace("。",",").replace("，",",").split(",");
			for(int i=0; i<nenoids.length; i++){
				String neno = nenoids[i];
				if(StringUtils.isBlank(neno)){
					continue;
				}
				String idss = selNeId(neno);
				if (idss == null) {
					return "适用范围：设备SN="+neno+",未找到";
				}
				map.put("res_id", idss);
				String neHierarchy = selNeHierarchy(idss);
				map.put("hierarchy", neHierarchy);
				msg = bannerDao.addBannerTemplateRes(map);
				if (msg<=0) {
					return "适用范围：设备SN="+neno+",保存失败";
				}
			}
		}else{
			String company_id = map.get("company_id");
			String[] companyIdArr = replaceSpecialStr(company_id).trim().replace("。",",").replace("，",",").split(",");
			for(int i=0; i<companyIdArr.length; i++){
				String id = companyIdArr[i];
				if(StringUtils.isBlank(id)){
					continue;
				}
				String coHierarchy = selComHierarchy(id);
				if (coHierarchy == null) {
					return "适用范围：组织company_id="+id+",未找到";
				}
				map.put("res_id",id);
				map.put("hierarchy",coHierarchy);
				msg = bannerDao.addBannerTemplateRes(map);
				if (msg<=0) {
					return "适用范围：设备SN="+id+",保存失败";
				}
			}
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
		return bannerDao.addGoodsRes(map);
	}

	@Override
	public String selComHierarchy(String company_id) {
		// TODO Auto-generated method stub
		return bannerDao.selComHierarchy(company_id);
	}

	@Override
	public List<Map<String, Object>> findGoodsList(Map<String, String> map) {
		return bannerDao.findGoodsList(map);
	}

	@Override
	public Integer findGoodsListCut(Map<String, String> map) {
		return bannerDao.findGoodsListCut(map);
	}

	@Override
	public String updGoodsEnableStatus(Map<String, String> map) {
		Integer rows = bannerDao.updGoodsEnableStatus(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public String addBannerMag(Map<String, String> map) {
		Integer rows = bannerDao.addBannerMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public String addGoodsMag(Map<String, Object> map) {
		Integer rows = bannerDao.addGoodsMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	public String findByNextId(Map<String, String> map) {
		return bannerDao.findByNextId(map);
	}
	@Override
	public String findByGoodsNextId(Map<String, Object> map) {
		return bannerDao.findByGoodsNextId(map);
	}

	@Override
	public String updBannerMag(Map<String, Object> map) {
		Integer rows = bannerDao.updBannerMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	public String updGoodsMag(Map<String, Object> map) {
		Integer rows = bannerDao.updGoodsMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public Integer updBannerRes(Map<String, Object> map) {
		return bannerDao.updBannerRes(map);
	}
	@Override
	public Integer updGoodsRes(Map<String, Object> map) {
		return bannerDao.updGoodsRes(map);
	}

	@Override
	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map) {
		return bannerDao.findLeaseNeByCompanyId(map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map) {
		return bannerDao.findCommandPayCompanyRelation(map);
	}

	@Override
	public Integer findCommandPayCompanyRelationCount(Map<String, String> map) {
		return bannerDao.findCommandPayCompanyRelationCount(map);
	}

	@Override
	public String updEnableStatus(Map<String, String> map) {
		Integer rows = bannerDao.updEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}
	@Override
	public String updCommonEnableStatus(Map<String, String> map) {
		Integer rows = bannerDao.updCommonEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}
	
	
	@Override
	public List<Map<String, Object>> findBannerTemplateList(Map<String, String> map) {
		return bannerDao.findBannerTemplateList(map);
	}
	@Override
	public Integer findBannerTemplateListCut(Map<String, String> map) {
		return bannerDao.findBannerTemplateListCut(map);
	}
	
	@Override
	public String updTemplateEnableStatus(Map<String, String> map) {
		Integer rows = bannerDao.updTemplateEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}
	
	@Override
	public String delBannerById(Map<String, String> map) {
		  Integer rows = bannerDao.delBannerById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delBannerTemplateResById(Map<String, String> map) {
		  Integer rows = bannerDao.delBannerTemplateResById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delBannerTemplateById(Map<String, String> map) {
		  Integer rows = bannerDao.delBannerTemplateById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}

	@Override
	public List<Map<String, Object>> findAllTargets() {
		return bannerDao.findAllTargets();
	}

	@Override
	@Transactional
	public String addBannerTemplatePage(Map<String, Object> requestMap) throws Exception {
		String template_name = requestMap.get("template_name").toString();
		Object create_by = requestMap.get("create_by");
		Object create_date = requestMap.get("create_date");
		String hierarchy = requestMap.get("hierarchy").toString();
		Object template_idObj = requestMap.get("template_id");
		Map<String,String> btMap = new HashMap<String,String>();
		Integer rows = 0;
		String template_id = "";
		if(template_idObj!=null){//修改
			template_id = template_idObj.toString();
			btMap.put("template_id", template_idObj.toString());
			List<Map<String, Object>> btList = bannerDao.findBannerTemplate(btMap);
			if(btList==null || btList.size()==0){
				throw new Exception("模板不存在");
			}
			//保存bannerTemplate
			rows = bannerDao.updateBannerTemplate(requestMap);
			//根据template_id 查询page
			List<Map<String,Object>> obtpList = getBannerTemplatePage(btMap);
			if(obtpList!=null && obtpList.size()>0){
				List<String> obtpIdList = new ArrayList<String>();
				for(Map<String,Object> obtp:obtpList){
					if(obtp==null){
						continue;
					}
					String template_page_id = obtp.get("template_page_id").toString();
					obtpIdList.add(template_page_id);
				}
				if(obtpIdList.size()>0){
					String ids = ConvertUtil.transListToString(obtpIdList);
					btMap.put("template_page_ids", ids);
					//删除metric
					bannerDao.delBannerTemplateMetric(btMap);
					bannerDao.delBannerTemplatePage(btMap);
				}
			}
		}else{//新增
			btMap.put("template_name", template_name);
			List<Map<String, Object>> btList = bannerDao.findBannerTemplate(btMap);
			if(btList!=null && btList.size()>0){
				throw new Exception("保存模板失败:模板名称已占用");
			}
			//保存bannerTemplate
			rows = bannerDao.addBannerTemplate(requestMap);
		}
		if(rows<1){
			throw new Exception("保存模板失败");
		}
		template_id = requestMap.get("template_id").toString();
		//初始化 banner
		Map<String,String> bannerMap = new HashMap<String,String>();
		List<Map<String,Object>> bannerList = bannerDao.findBannerList(bannerMap);
		for(Map<String,Object> oneMap:bannerList){
			bannerMap.put(oneMap.get("banner_name").toString(), oneMap.get("banner_id").toString());
		}
		//初始化  指标
		Map<String,String> metricMap = new HashMap<String,String>();
		List<Map<String,Object>> metricList = bannerDao.findAllTargets();
		for(Map<String,Object> oneMap:metricList){
			metricMap.put(oneMap.get("metric_id").toString(), oneMap.get("metric_name").toString());
		}
		//解析map
		Map<String,Map<String, Object>> btpageMap = new HashMap<String,Map<String, Object>>();
		List<Map<String, Object>> btMetricList = new ArrayList<Map<String, Object>>();
		for(Entry<String,Object> entry:requestMap.entrySet()){
			String key = entry.getKey();
			Object value = entry.getValue();
			if(value==null || !key.startsWith("page-")){
				continue;
			}
			String bannerNameStr = value.toString();
			if(StringUtils.isBlank(bannerNameStr)){
				continue;
			}
			String banner_id = bannerMap.get(bannerNameStr);
			if(banner_id==null){
				continue;
			}
			String[] keys=key.split("-");//页面样式page-103-3 指标样式  page-300-3169-1  
			int type = keys.length;
			if(type<3){
				continue;
			}
			Integer banner_page = Integer.valueOf(keys[1]);
			String banner_index = keys[type-1];
			String pageIndex = banner_page+"";//索引
			if(type<4){//页面
				pageIndex = pageIndex+"-"+banner_index;
			}
			
			Map<String, Object> oneBTpage = btpageMap.get(pageIndex);
			
			if(oneBTpage==null){
				oneBTpage = getBannerTemplatePage(create_by,create_date, template_id, type>3?null:banner_id, banner_page,type>3?null:banner_index);
				rows=bannerDao.addBannerTemplatePage(oneBTpage);//保存 page
				if(rows<1){
					throw new Exception("保存模板失败：page保存失败");
				}
				btpageMap.put(pageIndex, oneBTpage);
			}
			String template_page_id = oneBTpage.get("template_page_id").toString();
			if(type>3){//指标
				String metric_id = keys[2];
				String metric_name = metricMap.get(metric_id);
				Integer metric_type = 1;
				if(banner_page==400){
					metric_type=2;
				}else if(banner_page==500){
					metric_type=3;
				}
				Map<String, Object> oneBTmetric = getBannerTemplateMetric(create_by,create_date, banner_id,metric_name,metric_id,metric_type,template_page_id,banner_index);
				btMetricList.add(oneBTmetric);
			}
		}
		if(rows<1){
			throw new Exception("保存模板失败：无可以广告");
		}
		//保存metric
		if(btMetricList.size()>0){
			rows = bannerDao.addBannerTemplateMetrics(btMetricList);
			if(rows<1){
				throw new Exception("保存模板失败：metric保存失败");
			}
		}
        if(rows>0){
            return "";
        }else{
            return Common.FAILURE;
        }
	}

	private Map<String, Object> getBannerTemplatePage(Object create_by,
			Object create_date, String template_id, String banner_id,
			Integer banner_page, String banner_index) {
		Map<String,Object> oneBTP = new HashMap<String,Object>();
		oneBTP.put("template_id", template_id);
		oneBTP.put("banner_page", banner_page);
		oneBTP.put("banner_index", banner_index);
		oneBTP.put("banner_id", banner_id);
		oneBTP.put("enable_status", 1);
		oneBTP.put("del_flag", 1);
		oneBTP.put("create_by", create_by);
		oneBTP.put("create_date", create_date);
		return oneBTP;
	}
	private Map<String, Object> getBannerTemplateMetric(Object create_by,
			Object create_date, String banner_id,String metric_name,
			String metric_id, Integer metric_type,String template_page_id,String banner_index) {
		Map<String,Object> oneBTm = new HashMap<String,Object>();
		oneBTm.put("template_page_id", template_page_id);
		oneBTm.put("metric_type", metric_type);
		oneBTm.put("metric_id", metric_id);
		oneBTm.put("banner_index", banner_index);
		oneBTm.put("metric_name", metric_name);
		oneBTm.put("banner_id", banner_id);
		oneBTm.put("enable_status", 1);
		oneBTm.put("del_flag", 1);
		oneBTm.put("create_by", create_by);
		oneBTm.put("create_date", create_date);
		return oneBTm;
	}

	@Override
	public List<BannerPage> getBannerPage(Map<String, String> tmap) {
		return bannerDao.getBannerPage(tmap);
	}
	
	@Override
	public List<Map<String, Object>> findBannerTemplateRes(Map<String, String> map) {
		return bannerDao.findBannerTemplateRes(map);
	}

	@Override
	public Integer findBannerTemplateResCut(Map<String, String> map) {
		return bannerDao.findBannerTemplateResCut(map);
	}
	
}
