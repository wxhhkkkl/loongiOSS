package com.plat.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface ISpreadDao {

	List<Map<String,Object>> findVoucherSpread(Map<String,String> map);
	Integer findVoucherSpreadCnt(Map<String,String> map);
	List<Map<String,Object>> findUser(Map<String,String> map);
	Integer findLastBatchNo();
	List<Map<String,Object>> findAllActivityRule(Map<String,String> map);
	Map<String,Object> addVoucherSpread(Map<String,String> map);
	List<Map<String,Object>> findLastInsertSpread(int batch_no);
	Map<String,Object> findUserById(String userId);
	Integer updateVoucherSpread(Map<String,String> map);
	List<Map<String,Object>> findVoucherSpreadDc(Map<String,String> map);
	List<Map<String, Object>> findSpreadByDay(Map<String, String> map);
	Integer findSpreadByDayCnt(Map<String, String> map);
	List<Map<String,Object>> findPromotionByDayCount(Map<String,String> map);
	List<Map<String,Object>> findSpreadUser(Map<String,String> map);
	Integer findSpreadUserCnt(Map<String,String> map);
	Integer setSpreadCode(Map<String,String> map);
	/** <pre>findCompanyHierarchyByCompanyId(根据组织ID查询Hierarchy)
	 * 创建人：LZB
	 * 创建时间：2018年11月9日 下午3:45:58
	 * 修改人：LZB
	 * 修改时间：2018年11月9日 下午3:45:58
	 * 修改备注：
	 * @param company_id
	 * @return</pre>
	 */
	String findCompanyHierarchyByCompanyId(String company_id);
	/** <pre>distribution(分发批次)
	 * 创建人：LZB
	 * 创建时间：2018年11月9日 下午3:46:26
	 * 修改人：LZB
	 * 修改时间：2018年11月9日 下午3:46:26
	 * 修改备注：
	 * @param map
	 * @return</pre>
	 */
	Integer distribution(HashMap<String, Object> map);
	List<Map<String,Object>> findActivityByCompany(Map<String,String> map);
	List<Map<String,Object>> findActivityRuleByActivity(Map<String,String> map);
	public Integer clearSpreadCode(Map<String,String> map);
	
	List<Map<String,Object>> findPromotionUserCounts(Map<String,String> map);
	//查所优惠券
	List<Map<String,Object>> findRules(Map<String,String> map);
	Integer findPromoyionUsercountsCnt(Map<String,String> map);
}
