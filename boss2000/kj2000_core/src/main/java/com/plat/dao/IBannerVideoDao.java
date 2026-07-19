package com.plat.dao;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;

public interface IBannerVideoDao {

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
	 * 创建时间：2018年11月14日 下午3:44:52    
	 * @param ma
	 * @return</pre>    
	 */
	public Integer addPromotionPasswd(Map<String, Object> ma);

//	/** <pre>findHierarchyByNeId(查询设备Hierarchy)   
//	 * 创建人：LZB  
//	 * 创建时间：2018年11月16日 下午4:35:36    
//	 * @param ne_id
//	 * @return</pre>    
//	 */
//	public String findHierarchyByNeId(String ne_id);

	/** <pre>addPasswdResCommand(创建选择组织的)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月16日 下午5:27:12    
	 * @param map</pre>    
	 * @return 
	 */
	public Integer addPasswdResCommand(Map<String, Object> map);

	/** <pre>findPromotionPasswdIdList(查询新增的主键)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月16日 下午5:42:56    
	 * @param create_date
	 * @return</pre>    
	 */
	public List<String> findPromotionPasswdIdList(String create_date);

	/** <pre>addPasswdResNe(添加PasswdRes表)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月17日 下午1:18:40    
	 * @param map</pre>    
	 * @return 
	 */
	public Integer addPasswdResNe(Map<String, Object> map);

	/** <pre>getBatchNo(根据passwd_id查询批次号)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月17日 下午2:46:54    
	 * @param passwd_id
	 * @return</pre>    
	 */
	public String getBatchNo(String passwd_id);



	/** <pre>findBatchNoByPasswdVal(根据口令码查询批次号)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月17日 下午3:49:52    
	 * @param passwd_val 
	 * @return</pre>    
	 */
	public String findBatchNoByPasswdVal(String passwd_val);



	/** <pre>addPromotionPasswdDetail(添加PromotionPasswdDetail详情表)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 上午11:21:31    
	 * @param map
	 * @return</pre>    
	 */
	public Integer addPromotionPasswdDetail(Map<String, Object> map);

	/** <pre>cancellationPromotionPasswd(作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 下午1:50:29    
	 * @param map
	 * @return</pre>    
	 */
	public Integer cancellationPromotionPasswd(Map<String, Object> map);

	/** <pre>updatePromotionPasswd(根据批次id修改口令组织)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 下午3:21:34    
	 * @param map
	 * @return</pre>    
	 */
	public Integer updatePromotionPasswd(Map<String, Object> map);

	/** <pre>daletePromotionPasswd(清空口令批次与设备关系)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月20日 下午3:32:18    
	 * @param map</pre>    
	 * @return 
	 */
	public Integer daletePromotionPasswd(Map<String, Object> map);

	/** <pre>updatePromotionPasswdRes(修改res关联表)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午1:22:05     
	 * @param map
	 * @return</pre>    
	*/ 
	public Integer updatePromotionPasswdRes(Map<String, Object> map);

	/** <pre>getPasswdIdListByBatchNo(根据批次号查询口令id集合)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午1:45:21     
	 * @param string
	 * @return</pre>    
	 */
	public List<String> getPasswdIdListByBatchNo(String batch_no);

	/** <pre>distributionPromotionPasswd(分销)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月23日 下午2:38:09     
	 * @param map
	 * @return</pre>    
	 */
	public Integer distributionPromotionPasswd(Map<String, Object> map);

	/** <pre>findNeByCompanyHierarchy(根据组织查询所属设备)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月6日 上午3:51:13     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map);

	/** <pre>passwdTimeoutInvalid(口令过期作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月10日 下午4:09:31     
	 * @return</pre>    
	 */
	public Integer passwdTimeoutInvalid();

	/** <pre>findTargerTypeByPasswd(根据批次id查询targertype)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月11日 下午1:43:14     
	 * @param map
	 * @return</pre>    
	 */
	public String findTargerTypeByPasswd(Map<String, String> map);

	/** <pre>updateTimeoutInvalid(根据修改时间更改作废状态)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月12日 上午11:49:50     
	 * @param end_time</pre>    
	 */
	public void updateTimeoutInvalid(Map<String, Object> map);

	/** <pre>updatePromotionPasswdDetail(修改明细表)   
	 * 创建人：LZB  
	 * 创建时间：2019年1月2日 上午9:32:22     
	 * @param map</pre>    
	 */
	public void updatePromotionPasswdDetail(Map<String, Object> map);

	public List<Map<String, Object>> findBannerList(Map<String, String> map);

	public Integer findBannerListCut(Map<String, String> map);

	public List<Map<String, Object>> findBannerRelation(Map<String, String> map);

	public Integer findBannerRelationCut(Map<String, String> map);

	public String selNeHierarchy(String idss);

	public Integer addBannerRes(Map<String, String> map);

	public String selComHierarchy(String company_id);

	public List<Map<String, Object>> findGoodsList(Map<String, String> map);

	public Integer findGoodsListCut(Map<String, String> map);

	public Integer updGoodsEnableStatus(Map<String, String> map);

	public Integer addBannerMag(Map<String, String> map);

	public String findByNextId(Map<String, String> map);

	public Integer updBannerMag(Map<String, String> map);

	public String findByGoodsNextId(Map<String, Object> map);

	public Integer addGoodsRes(Map<String, Object> map);

	public Integer addGoodsMag(Map<String, Object> map);

	public Integer updGoodsMag(Map<String, Object> map);

	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map);

	public Integer findGoodsRelationCut(Map<String, String> map);

	public Integer updBannerRes(Map<String, Object> map);

	public Integer updGoodsRes(Map<String, Object> map);

	public String selNeId(String neno);

	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map);

	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map);

	public Integer findCommandPayCompanyRelationCount(Map<String, String> map);

	public List<Map<String, Object>> findBannerListByNe(Map<String, String> map);

	public Integer updEnableStatus(Map<String, String> map);

	public Map<String, Object> getOneBannerTemplateRes(Map<String, String> map);

	public List<Map<String, Object>> getBannerTemplatePage( Map<String, String> map);

	public List<Map<String, Object>> getBannerTemplateMetric(
			Map<String, String> map);

	List<Map<String, Object>> getBannerByTemplateMetric(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplateList(
			Map<String, String> map);

	public Integer findBannerTemplateListCut(Map<String, String> map);

	public Integer updTemplateEnableStatus(Map<String, String> map);

	public Integer delBannerById(Map<String, String> map);

	public Integer delBannerTemplateById(Map<String, String> map);

	public List<Map<String, Object>> findAllTargets();

	public Integer addBannerTemplate(Map<String, Object> requestMap);

	public Integer addBannerTemplatePage(Map<String, Object> requestMap);

	public Integer addBannerTemplateMetric(Map<String, Object> requestMap);

	public Integer addBannerTemplateMetrics(
			List<Map<String, Object>> btMetricList);

	public List<BannerPage> getBannerPage(Map<String, String> tmap);

	public List<BannerPageCell> findBanners(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplateRes(
			Map<String, String> map);

	public Integer findBannerTemplateResCut(Map<String, String> map);

	Integer addBannerTemplateRes(Map<String, String> map);

	Integer delBannerTemplateResById(Map<String, String> map);

	public Integer updCommonEnableStatus(Map<String, String> map);

	Integer delBannerTemplatePage(Map<String, String> map);

	List<Map<String, Object>> findBannerTemplate(Map<String, String> map);

	Integer updateBannerTemplate(Map<String, Object> map);

	Integer delBannerTemplateMetric(Map<String, String> map);

	public int addBannerVideoTemplate(Map<String, Object> map);

	public Integer editBannerVideoTemplate(Map<String, String> map);

	public List<Map<String, Object>> findBannerTemplatePage(
			Map<String, String> map);

	public Integer findBannerTemplatePageCut(Map<String, String> map);

	public int addBannerVideoTemplatePage(Map<String, Object> map);

	Integer editBannerVideoTemplatePage(Map<String, String> map);

	Integer updTemplatePageEnableStatus(Map<String, String> map);

	Integer delBannerTemplatePageById(Map<String, String> map);


}
