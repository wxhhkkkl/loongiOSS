package com.plat.service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IStatMgrService {

	/**
	 * 低压统计cnt
	 * @return
	 */
	public Integer voltagestatcnt(Map<String, String> map);
	/**
	 * 低压统计
	 * @return
	 */
	public List<Map<String, Object>> voltagestat(Map<String, String> map);
	/**
	 * 工时统计cnt
	 * @return
	 */
	public Integer devicestatStoreCnt(Map<String, String> map);
	/**
	 * 工时统计
	 * @return
	 */
	public List<Map<String, Object>> devicestatStore(Map<String, String> map);
	
	/**
	 * 设备工时统计
	 * @return
	 */
	public List<Map<String, Object>> deviceStatWorkTime(Map<String, String> statmap);
	
	/**
	 * 设备停车时长统计
	 * @return
	 */
	public Integer deviceStatStopTimeCnt(Map<String, String> statmap);
	/**
	 * 设备停车时长统计
	 * @return
	 */
	public List<Map<String, Object>> deviceStatStopTime(Map<String, String> statmap);
	
	/**
	 * 设备收入汇总
	 * @return
	 */
	public List<Map<String, Object>> deviceStatEquipmentIncome(Map<String, String> statmap);
	
	/**
	 * 设备收入汇总   底部汇总
	 * @return
	 */
	public List<Map<String, Object>> deviceStatEquipmentIncomeSelect(Map<String, String> statmap);
	
	/**
	 * 组织场景汇总 ，查询条件：组织,场景,日期
	 * @return
	 */
	public List<Map<String, Object>> findSummaryCompanyForScene(Map<String, String> map);
	
	/**
	 * 组织场景汇总  分页统计
	 * @return
	 */
	public Integer findSummaryCompanyForSceneCount(Map<String, String> map);
	
	/**
	 * 设备场景汇总
	 * @return
	 */
	public List<Map<String, Object>> findSummaryDeviceForScene(Map<String, String> map);
	
	/**
	 * 设备场景汇总  分页统计
	 * @return
	 */
	public Integer findSummaryDeviceForSceneCount(Map<String, String> map);
	
	/**
	 * 组织汇总
	 * @return
	 */
	public List<Map<String, Object>> findSummayCompany(Map<String, String> map);
	
	/**
	 * 组织汇总  分页统计
	 * @return
	 */
	public Integer findSummayCompanyCount(Map<String, String> map);
	
	/**
	 * 收入明细
	 * @return
	 */
	public List<Map<String, Object>> findOrderPayDetail(Map<String, String> map);
	
	
	
	/**
	 * 设备停车时长统计
	 * @return
	 */
	public Integer findSummaryReportCount(Map<String, String> statmap);
	
	
	/**
	 * 工时统计cnt
	 * @return
	 */
	public Integer findOrderPayDetailCount(Map<String, String> map);
	
	/**
	 * 组织排名
	 * @return
	 */
	public List<Map<String, Object>> findCompanyRanking(Map<String, String> map);
	
	/**
	 * 组织排名  分页统计
	 * @return
	 */
	public Integer findCompanyRankingCount(Map<String, String> map);
	
	 /**
		 * 设备收入日分析
		 * @param map
		 * @return
		 */
		public List<Map<String, Object>> findDevicePayDetailByDay(Map<String, String> map);
		
		/**
		 * 设备收入日分析 总条数
		 * @param statmap
		 * @return
		 */
		public Integer findDevicePayDetailByDayCount(Map<String, String> statmap);
		
		
	/**
	 * 组织收入日分析
	 * @return
	 */
	public List<Map<String, Object>> findCompanyPaidByDay(Map<String, String> map);
	
	/**
	 * 组织收入日分析  数量统计
	 * @return
	 */
	public Integer findCompanyPaidByDayCount(Map<String, String> map);
	
	/**
	 * 平均收入日分析 
	 * @return
	 */
	public List<Map<String, Object>> findDeviceAveGet(Map<String, String> map);
	
	/**
	 * 平均收入日分析  数量 
	 * @return
	 */
	public Integer findDeviceAveGetCount(Map<String, String> map);
	
	
	/**
	 * 盈亏分析
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findDevicePayLossDetailByDay(Map<String, String> map);
	
	
	
	/**
	 * 盈亏分析 总条数
	 * @param statmap
	 * @return
	 */
	public Integer findDevicePayLossDetailByDayCount(Map<String, String> statmap);
	
	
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
	 *  口令统计 总条数
	 * @param map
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
	 *  年卡统计 总条数
	 * @param map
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
	 *  客户统计 总条数
	 * @param map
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
	 * 设备收入汇总（资源方）
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findResourceIncome(Map<String,String> map);
	
	/**
	 * 设备收入汇总总数(资源方）
	 * @param map
	 * @return
	 */
	public Integer findResourceIncomeCmp(Map<String,String> map);
	/**
	 * 设备收入底部汇总(资源方)
	 * @param map
	 * @return
	 */
	public Map<String,Object> findResourceCount(Map<String,String> map);
	
	public List<Map<String,Object>> findAreaSum(Map<String,String> map);
	
	public Integer findAreaSumCmt(Map<String,String> map);
	public List<Map<String, Object>> findAreaClientSum(Map<String, String> map);
	public List<Map<String, Object>> findAreaFacility(Map<String, String> searchMap);
	public Integer findAreaFacilityCnt(Map<String, String> searchMap);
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
	/**
	 * 设备收入日分析底部汇总
	 * @return
	 */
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
	/** <pre>addYearCard(创建年卡)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月21日 上午11:16:45     
	 * @param map
	 * @return</pre>    
	 * @throws Exception 
	 */
	public String addYearCard(Map<String, Object> map) throws Exception;
	/** <pre>findBatchNoByPasswdVal(根据口令码查询对应的批次号)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月21日 下午1:42:51     
	 * @param passwd_val
	 * @return</pre>    
	 */
	public String findBatchNoByPasswdVal(String passwd_val);
	/** <pre>findYearCardDetail(根据批次号查询详情)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月21日 下午2:07:39     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> findYearCardDetail(Map<String, String> map);
	/** <pre>findYearCardDetailCount(根据批次号查询详情数量)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月21日 下午2:08:03     
	 * @param map
	 * @return</pre>    
	 */
	public Integer findYearCardDetailCount(Map<String, String> map);
	/** <pre>findYearCardUseDetail(根据年卡口令查询使用记录)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:35:42     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> findYearCardUseDetail(Map<String, String> map);
	/** <pre>findYearCardUseDetailCount(根据年卡口令查询使用记录条数)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:36:16     
	 * @param map
	 * @return</pre>    
	 */
	public Integer findYearCardUseDetailCount(Map<String, String> map);
	/** <pre>cancellationYearCard(作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 上午10:59:06     
	 * @param map
	 * @return</pre>    
	 */
	public String cancellationYearCard(Map<String, Object> map);
	/** <pre>updateYearCard(年卡修改)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午2:59:55     
	 * @param map
	 * @return</pre>    
	 */
	public String updateYearCard(Map<String, Object> map);
	/** <pre>getNeByYearCardBatchNo(根根据年卡批id查询设备)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月22日 下午5:31:07     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> getNeByYearCardId(Map<String, String> map);
	/** <pre>distributionYearCardId(分销)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月23日 下午2:29:21     
	 * @param map
	 * @return</pre>    
	 */
	public String distributionYearCardId(Map<String, Object> map);
	/** <pre>findYearCardStatistics(年卡统计)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月28日 上午10:58:46     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> findYearCardStatistics(Map<String, String> map);
	/** <pre>findYearCardStatisticsCount(年卡统计)   
	 * 创建人：LZB  
	 * 创建时间：2018年11月28日 上午10:58:58     
	 * @param map
	 * @return</pre>    
	 */
	public Integer findYearCardStatisticsCount(Map<String, String> map);
	/** <pre>findYearCardScope(年卡所属范围)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月4日 下午4:39:36     
	 * @param map
	 * @return</pre>    
	 */
	public List<Map<String, Object>> findYearCardScope(Map<String, String> map);
	/** <pre>findYearCardScopeCount(年卡所属范围个数)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月4日 下午4:39:52     
	 * @param map
	 * @return</pre>    
	 */
	public Integer findYearCardScopeCount(Map<String, String> map);
	/** <pre>yearCardTimeoutInvalid(年卡过期作废)   
	 * 创建人：LZB  
	 * 创建时间：2018年12月10日 下午4:12:19     
	 * @return</pre>    
	 */
	public Integer yearCardTimeoutInvalid();

	public List<Map<String,Object>> findAreaSumSummary(Map<String,String> map);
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
	public String updateYearCardDetail(Map<String, Object> map);
	
	
}
