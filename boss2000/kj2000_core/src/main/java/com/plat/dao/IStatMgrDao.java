package com.plat.dao;

import java.util.List;
import java.util.Map;

public interface IStatMgrDao {

	/**
	 * 低压统计cnt
	 */
	public Integer voltagestatcnt(Map<String, String> map);
	/**
	 * 低压统计
	 */
	public List<Map<String, Object>> voltagestat(Map<String, String> map);
	/**
	 * 工时统计cnt
	 */
	public Integer devicestatStoreCnt(Map<String, String> map);
	/**
	 * 工时统计
	 */
	public List<Map<String, Object>> devicestatStore(Map<String, String> map);
	/**
	 * 设备工时统计
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> deviceStatWorkTime(Map<String, String> statmap);
	/**
	 * 停车时长统计
	 * @param statmap
	 * @return
	 */
	public Integer deviceStatStopTimeCnt(Map<String, String> statmap);
	/**
	 * 停车时长统计
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> deviceStatStopTime(Map<String, String> statmap);
	
	/**
	 * 设备收入汇总
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> deviceStatEquipmentIncome(Map<String, String> statmap);
	
	/**
	 * 设备收入汇总 底部汇总
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> deviceStatEquipmentIncomeSelect(Map<String, String> statmap);
	
	/**
	 * 组织场景汇总 ，查询条件：组织,场景,日期
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> findSummaryCompanyForScene(Map<String, String> map);
	
	/**
	 * 组织场景汇总 分页统计
	 * @param statmap
	 * @return
	 */
	public Integer findSummaryCompanyForSceneCount(Map<String, String> map);
	
	/**
	 * 设备场景汇总
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findSummaryDeviceForScene(Map<String, String> map);
	
	/**
	 * 设备场景汇总  分页统计
	 * @param map
	 * @return
	 */
	public Integer findSummaryDeviceForSceneCount(Map<String, String> map);
	
	/**
	 * 组织汇总
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findSummayCompany(Map<String, String> map);
	
	/**
	 * 组织汇总  分页统计
	 * @param map
	 * @return
	 */
	public Integer findSummayCompanyCount(Map<String, String> map);
	
	/**
	 * 收入明细
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findOrderPayDetail(Map<String, String> map);
	
	
	public Integer findSummaryReportCount(Map<String, String> statmap);
	
	/**
	 * 收入明细 总条数
	 * @param statmap
	 * @return
	 */
	public Integer findOrderPayDetailCount(Map<String, String> statmap);
	
	/**
	 * 组织排名
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> findCompanyRanking(Map<String, String> statmap);
	
	/**
	 * 组织排名  分页统计
	 * @param statmap
	 * @return
	 */
	public Integer findCompanyRankingCount(Map<String, String> statmap);
	

	/**
 * 设备收入日分析
 * @return
 */
 public List<Map<String, Object>> findDevicePayDetailByDay(Map<String, String> map);


/**
 * 设备收入日分析cnt
 * @return
 */
	public Integer findDevicePayDetailByDayCount(Map<String, String> map);
	
	/**
	 *组织收入日分析
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> findCompanyPaidByDay(Map<String, String> statmap);
	
	/**
	 *组织收入日分析  数量统计
	 * @param statmap
	 * @return
	 */
	public Integer findCompanyPaidByDayCount(Map<String, String> statmap);
	
	/**
	 * 平均收入日分析
	 * @param statmap
	 * @return
	 */
	public List<Map<String, Object>> findDeviceAveGet(Map<String, String> statmap);
	
	/**
	 * 平均收入日分析  数量
	 * @param statmap
	 * @return
	 */
	public Integer findDeviceAveGetCount(Map<String, String> statmap);
	
	
	 
	 /**
* 盈亏分析
* @return
*/
public List<Map<String, Object>> findDevicePayLossDetailByDay(Map<String, String> map);

/**
* 盈亏分析cnt
* @return
*/
public Integer findDevicePayLossDetailByDayCount(Map<String, String> map);

/**
 * 设备场景汇总  底部汇总
 * @param map
 * @return
 */
public List<Map<String, Object>> findSumDeviceForScene(Map<String, String> map);
/**
 * 组织场景汇总  底部汇总
 * @param map
 * @return
 */
public List<Map<String, Object>> findSumCompanyForScene(Map<String, String> map);
/**
 * 组织汇总  底部汇总
 * @param map
 * @return
 */
public List<Map<String, Object>> findSumCompany(Map<String, String> map);


/**
 * 口令统计
 * @param map
 * @return
 */
public List<Map<String, Object>> findPasswordStatistics(Map<String, String> map);


/**
* 口令统计 cnt
* @return
*/
public Integer findPasswordStatisticsCount(Map<String, String> map);


/**
 * 年卡统计
 * @param map
 * @return
 */
public List<Map<String, Object>> findYearCard(Map<String, String> map);


/**
* 年卡统计 cnt
* @return
*/
public Integer findYearCardCount(Map<String, String> map);

/**
 * 客户统计
 * @param map
 * @return
 */
public List<Map<String, Object>> findCustomerStatistics(Map<String, String> map);


/**
* 客户统计 cnt
* @return
*/
public Integer findCustomerStatisticsCount(Map<String, String> map);


/**
 * 口令日分析
 * @param map
 * @return
 */
public List<Map<String, Object>> findDeviceCommendDetailByDay(Map<String, String> map);


/**
 *  口令日分析 总条数
 * @param map
 * @return
 */
public Integer findDeviceCommendDetailByDayCount(Map<String, String> map);

/**
 * 设备收入汇总（资源方相关）
 * @param user_id
 * @return
 */
public List<Map<String,Object>> findResourceIncome(Map<String,String> map);
/**
 * 设备收入汇总数（资源发相关）
 * @param map
 * @return
 */
public Integer findResourceIncomeCmp(Map<String,String> map);
/**
 * 设备收入汇总底部汇总
 * @param map
 * @return
 */
public Map<String,Object> findResourceCount(Map<String,String> map);

public List<Map<String, Object>> findAreaSum(Map<String,String> map);

public Integer findAreaSumCmt(Map<String,String> map);
public List<Map<String, Object>> findAreaClientSum(Map<String, String> map);
public List<Map<String, Object>> findAreaFacility(Map<String, String> searchMap);
public Integer findAreaFacilityCnt(Map<String, String> map);
/**
 * 收入对账，订单列表
 * @param map
 * @return
 */
public List<Map<String,Object>> findPayOrder(Map<String,String> map);
/**
 * 收入对账，订单列表计数
 * @param map
 * @return
 */
public Integer findPayOrderCnt(Map<String,String> map);

public List<Map<String,Object>> findDevicePayDetailByDaySum(Map<String,String> map);

public List<Map<String,Object>> findOrderPayDetailSum(Map<String,String> map);
public List<Map<String,Object>> findAreaFacilitySum(Map<String,String> map);
public List<Map<String,Object>> findRefundCount(Map<String,String> map);
public List<Map<String, Object>> findPromotionByDay(Map<String, String> map);
public Integer findpromotionByDayCount(Map<String, String> map);
public List<Map<String, Object>> findPromotionByDayCount(Map<String, String> map);
public List<Map<String, Object>> findpoList();
public Integer findPromotionByDayCnt(Map<String, String> map);
public List<Map<String, Object>> findPaymentChannelByDay(Map<String, String> map);
public List<Map<String, Object>> findPaytypeList();
public List<Map<String, Object>> findPaymentChannelByDayCount(Map<String, String> map);
public Integer findPaymentChannelByDayCnt(Map<String, String> map);
public List<Map<String, Object>> findNoSummaryDeviceForScene(Map<String, String> map);
public Integer findNoSummaryDeviceForSceneCount(Map<String, String> map);
public List<Map<String, Object>> findDeviceCommendDetailByDayCut(Map<String, String> map);
public List<Map<String, Object>> findNoSumDeviceForScene(Map<String, String> map);
/** <pre>addPromotionPasswd(添加批次)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 上午11:34:16     
 * @param ma
 * @return</pre>    
 */
public Integer addYearCard(Map<String, Object> ma);


/** <pre>addPromotionYearcardResNe(年卡绑定设备)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午12:56:47     
 * @param map
 * @return</pre>    
 */
public Integer addPromotionYearcardRes(Map<String, String> map);
/** <pre>getBatchNo(根据年卡批次id查询批次号)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午1:08:27     
 * @param yearcard_id
 * @return</pre>    
 */
public String getBatchNo(String yearcard_id);
/** <pre>findBatchNoByPasswdVal(根据口令码查询批次号)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午1:44:12     
 * @param passwd_val
 * @return</pre>    
 */
public String findBatchNoByPasswdVal(String passwd_val);
/** <pre>findYearCardDetail(根据批次号查询详情)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午2:09:29     
 * @param map
 * @return</pre>    
 */
public List<Map<String, Object>> findYearCardDetail(Map<String, String> map);
/** <pre>findYearCardDetailCount(根据批次号查询详情数量)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午2:09:57     
 * @param map
 * @return</pre>    
 */
public Integer findYearCardDetailCount(Map<String, String> map);
/** <pre>addPromotionYearcardDetailCompany(根据类型为组织的增加详情)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午3:21:21     
 * @param map
 * @return</pre>    
 */
public Integer addPromotionYearcardDetailCompany(Map<String, Object> map);
/** <pre>addPromotionYearcardDetailNe(根据类型为设备的增加详情)   
 * 创建人：LZB  
 * 创建时间：2018年11月21日 下午3:40:37     
 * @param map
 * @return</pre>    
 
public Integer addPromotionYearcardDetailNe(Map<String, Object> map);*/
/** <pre>findYearCardUseDetail(根据年卡口令查询使用记录)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 上午10:37:42     
 * @param map
 * @return</pre>    
 */
public List<Map<String, Object>> findYearCardUseDetail(Map<String, String> map);
/** <pre>findYearCardUseDetailCount(根据年卡口令查询使用记录条数)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 上午10:37:58     
 * @param map
 * @return</pre>    
 */
public Integer findYearCardUseDetailCount(Map<String, String> map);
/** <pre>cancellationYearCard(作废)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 上午11:02:06     
 * @param map
 * @return</pre>    
 */
public Integer cancellationYearCard(Map<String, Object> map);
/** <pre>updateYearCard(年卡修改)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 下午3:22:44     
 * @param map
 * @return</pre>    
 */
public Integer updateYearCard(Map<String, Object> map);
/** <pre>updateYearCardDetailCompany(修改类型为组织的年卡详情表)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 下午3:35:05     
 * @param map
 * @return</pre>    

public Integer updateYearCardDetailCompany(Map<String, Object> map); */
/** <pre>updateYearCardResCompany(修改类型为组织的年卡res关联表)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 下午3:41:19     
 * @param map
 * @return</pre>    
 */
public Integer updateYearCardResCompany(Map<String, Object> map);
/** <pre>getNeByYearCardBatchNo(根据年卡批id查询设备)   
 * 创建人：LZB  
 * 创建时间：2018年11月22日 下午5:32:03     
 * @param map
 * @return</pre>    
 */
public List<Map<String, Object>> getNeByYearCardId(Map<String, String> map);
/** <pre>distributionYearCardId(分销)   
 * 创建人：LZB  
 * 创建时间：2018年11月23日 下午2:30:17     
 * @param map
 * @return</pre>    
 */
public Integer distributionYearCardId(Map<String, Object> map);

/** <pre>emptyYearCardUnusedDetail(根据批次id查询未用年卡个数)   
 * 创建人：LZB  
 * 创建时间：2018年11月27日 上午10:08:49     
 * @param yearcard_id
 * @return</pre>    
 */
public Integer queryYearCardUnusedDetail(String yearcard_id);
/** <pre>findYearCardStatistics(这里用一句话描述这个方法的作用)   
 * 创建人：LZB  
 * 创建时间：2018年11月28日 上午11:22:33     
 * @param map
 * @return</pre>    
 */
public List<Map<String, Object>> findYearCardStatistics(Map<String, String> map);
/** <pre>findYearCardStatisticsCount(这里用一句话描述这个方法的作用)   
 * 创建人：LZB  
 * 创建时间：2018年11月28日 上午11:23:50     
 * @param map
 * @return</pre>    
 */
public Integer findYearCardStatisticsCount(Map<String, String> map);
/** <pre>findYearCardScope(年卡所属范围)   
 * 创建人：LZB  
 * 创建时间：2018年12月4日 下午4:41:03     
 * @param map
 * @return</pre>    
 */
public List<Map<String, Object>> findYearCardScope(Map<String, String> map);
/** <pre>findYearCardScopeCount(年卡所属范围个数)   
 * 创建人：LZB  
 * 创建时间：2018年12月4日 下午4:41:34     
 * @param map
 * @return</pre>    
 */
public Integer findYearCardScopeCount(Map<String, String> map);
/** <pre>yearCardTimeoutInvalid(年卡过期作废)   
 * 创建人：LZB  
 * 创建时间：2018年12月10日 下午4:13:32     
 * @return</pre>    
 */
public Integer yearCardTimeoutInvalid();

public List<Map<String,Object>> findAreaSumSummary(Map<String,String> map);
/** <pre>deletePromotionYearcardRes(清空关联关系)   
 * 创建人：LZB  
 * 创建时间：2018年12月19日 下午2:40:16     
 * @param map</pre>    
 */
public void deletePromotionYearcardRes(Map<String, Object> map);
/** <pre>updateTimeoutInvalid(延期可用)   
 * 创建人：LZB  
 * 创建时间：2018年12月28日 下午3:08:50     
 * @param map</pre>    
 */
public void updateTimeoutInvalid(Map<String, Object> map);
/** <pre>updateYearCardDetail(修改明细)   
 * 创建人：LZB  
 * 创建时间：2019年1月2日 上午9:42:22     
 * @param paramMap</pre>    
 * @return 
 */
public int updateYearCardDetail(Map<String, Object> paramMap);


//以下：年卡接口新增查询年卡码方法
public String findYearCardDetailById(String yearcard_detail_id);
//根据年卡批次号查询年卡密码
public List<Map<String, String>> getPasswdvalByBatchNo(String batch_no);
public List<Map<String, Object>> findResourceDeviceForScene(Map<String, String> map);
public List<Map<String, Object>> findResourceDeviceForSceneSum(Map<String, String> map);
public Integer findResourceDeviceForSceneCount(Map<String, String> map);
public List<Map<String, Object>> findSummayOrganCut(Map<String, String> map);
public List<Map<String, Object>> findSalesmanSummay(Map<String, String> map);
public Integer findSalesmanSummayCount(Map<String, String> map);
public List<Map<String, Object>> findSalesmanSummaySum(Map<String, String> map);
public List<Map<String, Object>> findOrganByDayCut(Map<String, String> map);
public List<Map<String, Object>> findSalesmanSummayDay(Map<String, String> map);
public Integer findSalesmanSummayDayCount(Map<String, String> map);
public List<Map<String, Object>> findSalesmanSummaySumDay(Map<String, String> map);
public List<Map<String, Object>> findCompanyTopRanking(Map<String, String> map);
public List<Map<String, Object>> findCompanyTopDayRanking(Map<String, String> map);
public List<Map<String, Object>> findCompanyPaid(Map<String, String> map);
public List<Map<String, Object>> findCompanyByDay(Map<String, String> map);
public List<Map<String, Object>> findYearCardReportform(Map<String, String> map);
public Integer findYearCardReportformCount(Map<String, String> map);
public List<Map<String, Object>> findYearcrdByDay(Map<String, String> map);
public Integer findYearcrdByDayCount(Map<String, String> map);
public List<Map<String, Object>> findYearcardDetailSum(Map<String, String> map);
public List<String> findYearCardByBatchNos(List<String> batchNoGroups);


}
