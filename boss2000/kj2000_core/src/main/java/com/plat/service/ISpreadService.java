package com.plat.service;

import java.util.List;
import java.util.Map;

public interface ISpreadService {

	List<Map<String,Object>> findVoucherSpread(Map<String,String> map);
	
	Integer findVoucherSpreadCnt(Map<String,String> map);
	List<Map<String,Object>> findUser(Map<String,String> map);
	Integer findLastBatchNo();
	String addVoucheSpread(Map<String,String> map);
	String updateVoucherSpread(Map<String,String> map);
	List<Map<String,Object>> findAllActivityRule(Map<String,String> map);
	List<Map<String,Object>> findVoucherSpreadDc(Map<String,String> map);

	List<Map<String, Object>> findSpreadByDay(Map<String, String> map);

	Integer findSpreadByDayCnt(Map<String, String> map);
	List<Map<String,Object>> findPromotionByDayCount(Map<String,String> map);
	List<Map<String,Object>> findPromotionUser(Map<String,String> map);
	Integer findPromotionUserCnt(Map<String,String> map);
	String setSpreadCode(Map<String,String> map);

	/** <pre>findCompanyHierarchyByCompanyId(根据组织ID查询hierarchy)
	 * 创建人：LZB
	 * 创建时间：2018年11月9日 下午3:43:31
	 * 修改人：LZB
	 * 修改时间：2018年11月9日 下午3:43:31
	 * 修改备注：
	 * @param company_id
	 * @return</pre>
	 */
	String findCompanyHierarchyByCompanyId(String company_id);

	/** <pre>distribution(分发批次)
	 * 创建人：LZB
	 * 创建时间：2018年11月9日 下午3:44:11
	 * 修改人：LZB
	 * 修改时间：2018年11月9日 下午3:44:11
	 * 修改备注：
	 * @param hierarchy
	 * @param batch_nos
	 * @param company_id
	 * @param userId
	 * @param remark
	 * @param currentTime
	 * @return</pre>
	 */
	String distribution(String hierarchy, String[] batch_nos, String company_id, Object userId, String remark,
			String currentTime);
	public List<Map<String,Object>> findActivityByCompany(Map<String,String> map);
	public List<Map<String,Object>> findActivityRuleByActivity(Map<String,String> map);
	public String clearSpreadCode(Map<String,String> map);

	//以下
	List<Map<String,Object>> findPromotionUserCounts(Map<String,String> map);
	//查所优惠券
	public List<Map<String,Object>> findRules(Map<String,String> map);
	Integer findPromoyionUsercountsCnt(Map<String,String> map);
}
