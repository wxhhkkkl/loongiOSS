package com.plat.service;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;

public interface IBannerVideoService {


	public List<Map<String, Object>> findBannerList(Map<String, String> map);

	public Integer findBannerListCut(Map<String, String> map);

	public List<Map<String, Object>> findBannerRelation(Map<String, String> map);

	public Integer findBannerRelationCut(Map<String, String> map);

	

	public String addBannerRes(Map<String, String> map);

	

	public String addBannerMag(Map<String, String> map);


	public String updBannerMag(Map<String, String> map);


	public Integer updBannerRes(Map<String, Object> map);

	public String selNeHierarchy(String idss);

	public String selComHierarchy(String company_id);
	
	public String selNeId(String neno);
	
	public List<Map<String, Object>> findBannerListByNe(
			Map<String, String> neMap);
	
	public String updEnableStatus(Map<String, String> map);

	Map<String, Object> getOneBannerTemplateRes(Map<String, String> map);

	List<Map<String, Object>> getBannerTemplatePage(Map<String, String> map);

	List<Map<String, Object>> getBannerTemplateMetric(Map<String, String> map);

	List<Map<String, Object>> getBannerByTemplateMetric(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplateList(
			Map<String, String> map);

	public Integer findBannerTemplateListCut(Map<String, String> map);

	public String updTemplateEnableStatus(Map<String, String> map);

	public String delBannerById(Map<String, String> map);

	public String delBannerTemplateById(Map<String, String> map);


	public String addBannerTemplatePage(Map<String, Object> requestMap) throws Exception;

	public List<BannerPage> getBannerPage(Map<String, String> tmap);

	public List<BannerPageCell> findBanners(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplateRes(
			Map<String, String> map);

	public Integer findBannerTemplateResCut(Map<String, String> map);

	String addBannerTemplateRes(Map<String, String> map);

	String delBannerTemplateResById(Map<String, String> map);

	String updCommonEnableStatus(Map<String, String> map);

	public String addBannerVideoTemplate(Map<String, Object> map);

	public String editBannerVideoTemplate(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplatePage(
			Map<String, String> map);

	public Integer findBannerTemplatePageCut(Map<String, String> map);

	public String addBannerVideoTemplatePage(Map<String, Object> resMap);

	public String editBannerVideoTemplatePage(Map<String, String> map);


	String updTemplatePageEnableStatus(Map<String, String> map);

	public String delBannerTemplatePageById(Map<String, String> map);


}
