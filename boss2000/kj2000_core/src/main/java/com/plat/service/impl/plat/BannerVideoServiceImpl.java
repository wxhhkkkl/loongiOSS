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

import org.apache.commons.lang.xwork.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.IBannerVideoDao;
import com.plat.dao.IDeviceDao;
import com.plat.dao.IOrgUserDao;
import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;
import com.plat.service.IBannerVideoService;
import com.plat.util.Common;
import com.plat.util.ConvertUtil;

@Service
public class BannerVideoServiceImpl implements IBannerVideoService {
	
	@Resource
	private IOrgUserDao orgmgrDao;
	
	@Resource
	private IBannerVideoDao bannerVideoDao;
	
	@Resource
	private IDeviceDao deviceDao;
	
	
	@Override
	public List<Map<String, Object>> findBannerList(Map<String, String> map) {
		return bannerVideoDao.findBannerList(map);
	}
	
	@Override
	public List<BannerPageCell> findBanners(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerVideoDao.findBanners(map);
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
			String banner_id = btPageMap.get("banner_id").toString();
			if(StringUtils.isBlank(banner_id)){
				continue;
			}
			bannerIds.add(banner_id);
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
		return bannerVideoDao.getBannerByTemplateMetric(map);
	}

	@Override
	public List<Map<String, Object>> getBannerTemplateMetric(Map<String, String> map) {
		return bannerVideoDao.getBannerTemplateMetric(map);
	}

	@Override
	public List<Map<String, Object>> getBannerTemplatePage(Map<String, String> map) {
		return bannerVideoDao.getBannerTemplatePage(map);
	}
	
	@Override
	public Map<String, Object> getOneBannerTemplateRes(Map<String, String> map) {
		return bannerVideoDao.getOneBannerTemplateRes(map);
	}
	
	
	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerVideoDao.findBannerListCut(map);
	}

	@Override
	public List<Map<String, Object>> findBannerRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerVideoDao.findBannerRelation(map);
	}

	@Override
	public Integer findBannerRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return bannerVideoDao.findBannerRelationCut(map);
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
				msg = bannerVideoDao.addBannerRes(map);
				if (msg<=0) {
					return "适用范围：设备SN="+neno+",保存失败";
				}
			}
		}else{
			String coHierarchy = selComHierarchy(company_id);
			map.put("res_id",company_id);
			map.put("hierarchy",coHierarchy);
			msg = bannerVideoDao.addBannerRes(map);
			if (msg<=0) {
				return "适用范围：机构id="+company_id+",保存失败";
			}
		}
		return "";
	}
	@Override
	public String selNeHierarchy(String idss) {
		// TODO Auto-generated method stub
		return bannerVideoDao.selNeHierarchy(idss);
	}
	
	@Override
	public String selComHierarchy(String company_id) {
		// TODO Auto-generated method stub
		return bannerVideoDao.selComHierarchy(company_id);
	}

	@Override
	public String selNeId(String neno) {
		// TODO Auto-generated method stub
		return bannerVideoDao.selNeId(neno);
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
				msg = bannerVideoDao.addBannerTemplateRes(map);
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
				msg = bannerVideoDao.addBannerTemplateRes(map);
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
	public String addBannerMag(Map<String, String> map) {
		Integer rows = bannerVideoDao.addBannerMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}


	@Override
	public String updBannerMag(Map<String, String> map) {
		Integer rows = bannerVideoDao.updBannerMag(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}

	@Override
	public Integer updBannerRes(Map<String, Object> map) {
		return bannerVideoDao.updBannerRes(map);
	}
	
	@Override
	public String updEnableStatus(Map<String, String> map) {
		Integer rows = bannerVideoDao.updEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}
	@Override
	public String updCommonEnableStatus(Map<String, String> map) {
		Integer rows = bannerVideoDao.updCommonEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}
	
	
	@Override
	public List<Map<String, Object>> findBannerTemplateList(Map<String, String> map) {
		return bannerVideoDao.findBannerTemplateList(map);
	}
	@Override
	public Integer findBannerTemplateListCut(Map<String, String> map) {
		return bannerVideoDao.findBannerTemplateListCut(map);
	}
	
	@Override
	public String updTemplateEnableStatus(Map<String, String> map) {
		Integer rows = bannerVideoDao.updTemplateEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}
	
	@Override
	public String delBannerById(Map<String, String> map) {
		  Integer rows = bannerVideoDao.delBannerById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delBannerTemplateResById(Map<String, String> map) {
		  Integer rows = bannerVideoDao.delBannerTemplateResById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String delBannerTemplateById(Map<String, String> map) {
		  Integer rows = bannerVideoDao.delBannerTemplateById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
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
			List<Map<String, Object>> btList = bannerVideoDao.findBannerTemplate(btMap);
			if(btList==null || btList.size()==0){
				throw new Exception("模板不存在");
			}
			//保存bannerTemplate
			rows = bannerVideoDao.updateBannerTemplate(requestMap);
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
					bannerVideoDao.delBannerTemplateMetric(btMap);
					bannerVideoDao.delBannerTemplatePage(btMap);
				}
			}
		}else{//新增
			btMap.put("template_name", template_name);
			List<Map<String, Object>> btList = bannerVideoDao.findBannerTemplate(btMap);
			if(btList!=null && btList.size()>0){
				throw new Exception("保存模板失败:模板名称已占用");
			}
			//保存bannerTemplate
			rows = bannerVideoDao.addBannerTemplate(requestMap);
		}
		if(rows<1){
			throw new Exception("保存模板失败");
		}
		template_id = requestMap.get("template_id").toString();
		//初始化 banner
		Map<String,String> bannerMap = new HashMap<String,String>();
		List<Map<String,Object>> bannerList = bannerVideoDao.findBannerList(bannerMap);
		for(Map<String,Object> oneMap:bannerList){
			bannerMap.put(oneMap.get("banner_name").toString(), oneMap.get("banner_id").toString());
		}
		//初始化  指标
		Map<String,String> metricMap = new HashMap<String,String>();
		List<Map<String,Object>> metricList = bannerVideoDao.findAllTargets();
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
				rows=bannerVideoDao.addBannerTemplatePage(oneBTpage);//保存 page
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
			rows = bannerVideoDao.addBannerTemplateMetrics(btMetricList);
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
		return bannerVideoDao.getBannerPage(tmap);
	}
	
	@Override
	public List<Map<String, Object>> findBannerTemplateRes(Map<String, String> map) {
		return bannerVideoDao.findBannerTemplateRes(map);
	}

	@Override
	public Integer findBannerTemplateResCut(Map<String, String> map) {
		return bannerVideoDao.findBannerTemplateResCut(map);
	}

	@Override
	public String addBannerVideoTemplate(Map<String, Object> map) {
		 int rows=bannerVideoDao.addBannerVideoTemplate(map);
		 if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String addBannerVideoTemplatePage(Map<String, Object> map) {
		 int rows=bannerVideoDao.addBannerVideoTemplatePage(map);
		 if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
	@Override
	public String editBannerVideoTemplate(Map<String, String> map) {
		Integer rows = bannerVideoDao.editBannerVideoTemplate(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	public String editBannerVideoTemplatePage(Map<String, String> map) {
		Integer rows = bannerVideoDao.editBannerVideoTemplatePage(map);
    	if(rows>0){
    		return Common.SUCCESS;
    	}else{
    		return Common.FAILURE;
    	}
	}
	@Override
	public List<Map<String, Object>> findBannerTemplatePage(Map<String, String> map) {
		return bannerVideoDao.findBannerTemplatePage(map);
	}

	@Override
	public Integer findBannerTemplatePageCut(Map<String, String> map) {
		return bannerVideoDao.findBannerTemplatePageCut(map);
	}

	@Override
	public String updTemplatePageEnableStatus(Map<String, String> map) {
		Integer rows = bannerVideoDao.updTemplatePageEnableStatus(map);
		if (rows > 0) {
			return Common.SUCCESS;
		} else {
			return Common.FAILURE;
		}
	}

	@Override
	public String delBannerTemplatePageById(Map<String, String> map) {
		 Integer rows = bannerVideoDao.delBannerTemplatePageById(map);
	        if(rows>0){
	            return Common.SUCCESS;
	        }else{
	            return Common.FAILURE;
	        }
	}
}
