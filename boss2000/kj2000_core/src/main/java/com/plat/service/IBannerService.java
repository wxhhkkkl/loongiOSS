package com.plat.service;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;

public interface IBannerService {

	public List<Map<String, Object>> findCommandPay(Map<String, String> map);

	public Integer findCommandPayCount(Map<String, String> map);

	public List<Map<String, Object>> findCommandPayDetail(
			Map<String, String> map);

	public Integer findCommandPayDetailCount(Map<String, String> map);

	public List<Map<String, Object>> findCommandPayNeRelation(
			Map<String, String> map);

	public Integer findCommandPayNeRelationCount(Map<String, String> map);

	/** <pre>addPromotionPasswd(创建批次)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月14日 下午3:43:18    
	 * @param map
	 * @return 
	 * @return</pre>    
	 */
	public String addPromotionPasswd(Map<String, Object> map);

	/** <pre>updatePromotionPasswd(修改口令)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月19日 下午3:29:14    
	 * @param map
	 * @return</pre>    
	 */
	public String updatePromotionPasswd(Map<String, Object> map);

	/** <pre>cancellationPromotionPasswd(作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 下午1:45:37    
	 * @param map
	 * @return</pre>    
	 */
	public String cancellationPromotionPasswd(Map<String, Object> map);

	/** <pre>findBatchNoByPasswdVal(根据口令码查询批次号)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 下午8:41:24    
	 * @param passwd_val
	 * @return</pre>    
	 */
	public String findBatchNoByPasswdVal(String passwd_val);

	/** <pre>distributionPromotionPasswd(分销)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月23日 下午2:37:20     
	 * @param map
	 * @return</pre>    
	 */
	public String distributionPromotionPasswd(Map<String, Object> map);

	/** <pre>findNeByCompanyHierarchy(根据组织查询设备)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月6日 上午3:50:02     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map);

	/** <pre>passwdTimeoutInvalid(口令过期作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月10日 下午4:07:10     
	 * @return</pre>    
	 */
	public Integer passwdTimeoutInvalid();

	/** <pre>findTargerTypeByPasswd(根据批次id查询target_type)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月11日 下午1:42:15     

	 * @param map
	 * @return</pre>    
	 */
	public String findTargerTypeByPasswd(Map<String, String> map);

	public List<Map<String, Object>> findBannerList(Map<String, String> map);

	public Integer findBannerListCut(Map<String, String> map);

	public List<Map<String, Object>> findBannerRelation(Map<String, String> map);

	public Integer findBannerRelationCut(Map<String, String> map);

	public String selNeHierarchy(String idss);

	public String addBannerRes(Map<String, String> map);

	public String selComHierarchy(String company_id);

	public List<Map<String, Object>> findGoodsList(Map<String, String> map);

	public Integer findGoodsListCut(Map<String, String> map);

	public String updGoodsEnableStatus(Map<String, String> map);

	public String addBannerMag(Map<String, String> map);

	public String findByNextId(Map<String, String> map);

	public String updBannerMag(Map<String, Object> map);

	public String findByGoodsNextId(Map<String, Object> map);

	public Integer addGoodsRes(Map<String, Object> map);

	public String addGoodsMag(Map<String, Object> map);

	public String updGoodsMag(Map<String, Object> map);

	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map);

	public Integer findGoodsRelationCut(Map<String, String> map);

	public Integer updBannerRes(Map<String, Object> map);

	public Integer updGoodsRes(Map<String, Object> map);

	public String selNeId(String neno);

	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map);

	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map);

	public Integer findCommandPayCompanyRelationCount(Map<String, String> map);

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

	public List<Map<String, Object>> findAllTargets();

	public String addBannerTemplatePage(Map<String, Object> requestMap) throws Exception;

	public List<BannerPage> getBannerPage(Map<String, String> tmap);

	public List<BannerPageCell> findBanners(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplateRes(
			Map<String, String> map);

	public Integer findBannerTemplateResCut(Map<String, String> map);

	String addBannerTemplateRes(Map<String, String> map);

	String delBannerTemplateResById(Map<String, String> map);

	String updCommonEnableStatus(Map<String, String> map);


}
