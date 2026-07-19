package com.plat.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.collections.MapUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.ICommandPayDao;
import com.plat.dao.IOrgUserDao;
import com.plat.dao.IStatMgrDao;
import com.plat.service.IStatMgrService;
import com.plat.util.CipherUtil;
import com.plat.util.Common;
import com.plat.util.PasswdYearcardUtil;

@Service
public class StatMgrServiceImpl  implements IStatMgrService{
	
	@Resource
	private IOrgUserDao orgmgrDao;
	
	@Resource
	private IStatMgrDao statmgrDao;
	
	@Resource
	private ICommandPayDao commandPayDao;
	@Autowired
	private CipherUtil cipherUtil;
	
	private Logger logger = Logger.getLogger(StatMgrServiceImpl.class);
	
	@Override
	public Integer voltagestatcnt(Map<String, String> map) {
		return statmgrDao.voltagestatcnt(map);
	}
	@Override
	public List<Map<String, Object>> voltagestat(Map<String, String> map) {
		return statmgrDao.voltagestat(map);
	}

	@Override
	public List<Map<String, Object>> deviceStatWorkTime(Map<String, String> statmap) {
		return statmgrDao.deviceStatWorkTime(statmap);
	}

	@Override
	public Integer devicestatStoreCnt(Map<String, String> map) {
		return statmgrDao.devicestatStoreCnt(map);
	}
	@Override
	public List<Map<String, Object>> devicestatStore(Map<String, String> map) {
		return statmgrDao.devicestatStore(map);
	}
	@Override
	public Integer deviceStatStopTimeCnt(Map<String, String> statmap) {
		return statmgrDao.deviceStatStopTimeCnt(statmap);
	}
	@Override
	public List<Map<String, Object>> deviceStatStopTime(Map<String, String> statmap) {
		return statmgrDao.deviceStatStopTime(statmap);
	}
	@Override
	public List<Map<String, Object>> deviceStatEquipmentIncome(Map<String, String> statmap) {
		return statmgrDao.deviceStatEquipmentIncome(statmap);
	}
	@Override
	public List<Map<String, Object>> deviceStatEquipmentIncomeSelect(Map<String, String> statmap) {
		return statmgrDao.deviceStatEquipmentIncomeSelect(statmap);
	}
	
	/**
	 * 组织场景汇总 ，查询条件：组织,场景,日期
	 */
	@Override
	public List<Map<String, Object>> findSummaryCompanyForScene(Map<String, String> map) {
		return statmgrDao.findSummaryCompanyForScene(map);
	}
	
	/**
	 * 组织场景汇总
	 */
	@Override
	public Integer findSummaryCompanyForSceneCount(Map<String, String> map) {
		return statmgrDao.findSummaryCompanyForSceneCount(map);
	}
	
	/**
	 * 设备场景汇总
	 */
	@Override
	public List<Map<String, Object>> findSummaryDeviceForScene(Map<String, String> map) {
		return statmgrDao.findSummaryDeviceForScene(map);
	}
	
	/**
	 * 设备场景汇总  分页统计
	 */
	@Override
	public Integer findSummaryDeviceForSceneCount(Map<String, String> map) {
		return statmgrDao.findSummaryDeviceForSceneCount(map);
	}
	
	/**
	 * 组织汇总
	 */
	@Override
	public List<Map<String, Object>> findSummayCompany(Map<String, String> map) {
		return statmgrDao.findSummayCompany(map);
	}
	
	/**
	 * 组织汇总  分页统计
	 */
	@Override
	public Integer findSummayCompanyCount(Map<String, String> map) {
		return statmgrDao.findSummayCompanyCount(map);
	}
	
	/**
	 * 收入明细
	 */
	@Override
	public List<Map<String, Object>> findOrderPayDetail(Map<String, String> map) {
		return statmgrDao.findOrderPayDetail(map);
	}
	@Override
	public Integer findSummaryReportCount(Map<String, String> statmap) {
		return statmgrDao.findSummaryReportCount(statmap);
	}
	@Override
	public Integer findOrderPayDetailCount(Map<String, String> map) {
		
		return statmgrDao.findOrderPayDetailCount(map);
	}
	/**
	 * 组织排名
	 */
	@Override
	public List<Map<String, Object>> findCompanyRanking(Map<String, String> map) {
		return statmgrDao.findCompanyRanking(map);
	}
	/**
	 * 组织排名  分页统计
	 */
	@Override
	public Integer findCompanyRankingCount(Map<String, String> map) {
		return statmgrDao.findCompanyRankingCount(map);
	}
	@Override
	public List<Map<String, Object>> findDevicePayDetailByDay(Map<String, String> map) {
		return statmgrDao.findDevicePayDetailByDay(map);
	}
	@Override
	public Integer findDevicePayDetailByDayCount(Map<String, String> map) {
		return statmgrDao.findDevicePayDetailByDayCount(map);
	}
	/**
	 * 组织收入日分析
	 */
	@Override
	public List<Map<String, Object>> findCompanyPaidByDay(Map<String, String> map) {
		return statmgrDao.findCompanyPaidByDay(map);
	}
	/**
	 * 组织收入日分析  数量统计
	 */
	@Override
	public Integer findDeviceAveGetCount(Map<String, String> map) {
		return statmgrDao.findDeviceAveGetCount(map);
	}
	/**
	 * 组织收入日分析
	 */
	@Override
	public List<Map<String, Object>> findDeviceAveGet(Map<String, String> map) {
		return statmgrDao.findDeviceAveGet(map);
	}
	/**
	 * 组织收入日分析  数量统计
	 */
	@Override
	public Integer findCompanyPaidByDayCount(Map<String, String> map) {
		return statmgrDao.findCompanyPaidByDayCount(map);
	}
	
 	@Override
	public List<Map<String, Object>> findDevicePayLossDetailByDay(Map<String, String> map) {
		return statmgrDao.findDevicePayLossDetailByDay(map);
	}
	@Override
	public Integer findDevicePayLossDetailByDayCount(Map<String, String> statmap) {
		return statmgrDao.findDevicePayLossDetailByDayCount(statmap);
	}
	@Override
	public List<Map<String, Object>> findSumDeviceForScene(Map<String, String> map) {
		return statmgrDao.findSumDeviceForScene(map);
	}
	@Override
	public List<Map<String, Object>> findSumCompanyForScene(Map<String, String> map) {
		return statmgrDao.findSumCompanyForScene(map);
	}
	@Override
	public List<Map<String, Object>> findSumCompany(Map<String, String> map) {
		return statmgrDao.findSumCompany(map);
	}
	@Override
	public List<Map<String, Object>> findPasswordStatistics(Map<String, String> map) {
		return statmgrDao.findPasswordStatistics(map);
	}
	@Override
	public Integer findPasswordStatisticsCount(Map<String, String> map) {
		return statmgrDao.findPasswordStatisticsCount(map);
	}
	@Override
	public List<Map<String, Object>> findYearCard(Map<String, String> map) {
		return statmgrDao.findYearCard(map);
	}
	@Override
	public Integer findYearCardCount(Map<String, String> map) {
		return statmgrDao.findYearCardCount(map);
	}
	@Override
	public List<Map<String, Object>> findCustomerStatistics(Map<String, String> map) {
		return statmgrDao.findCustomerStatistics(map);
	}
	@Override
	public Integer findCustomerStatisticsCount(Map<String, String> map) {
		return statmgrDao.findCustomerStatisticsCount(map);
	}
	@Override
	public List<Map<String, Object>> findDeviceCommendDetailByDay(Map<String, String> map) {
		return statmgrDao.findDeviceCommendDetailByDay(map);
	}
	@Override
	public Integer findDeviceCommendDetailByDayCount(Map<String, String> map) {
		return statmgrDao.findDeviceCommendDetailByDayCount(map);
	}
	@Override
	public List<Map<String, Object>> findResourceIncome(Map<String, String> map) {
		return statmgrDao.findResourceIncome(map);
	}
	@Override
	public Integer findResourceIncomeCmp(Map<String, String> map) {
		return statmgrDao.findResourceIncomeCmp(map);
	}
	@Override
	public Map<String, Object> findResourceCount(Map<String, String> map) {
		return statmgrDao.findResourceCount(map);
	}
	@Override
	public List<Map<String, Object>> findAreaSum(Map<String,String> map) {
		return statmgrDao.findAreaSum(map);
	}
	@Override
	public Integer findAreaSumCmt(Map<String, String> map) {
		return statmgrDao.findAreaSumCmt(map);
	}
	@Override
	public List<Map<String, Object>> findAreaClientSum(Map<String, String> map) {
		return statmgrDao.findAreaClientSum(map);
	}
	@Override
	public List<Map<String, Object>> findAreaFacility(Map<String, String> searchMap) {
		return statmgrDao.findAreaFacility(searchMap);
	}
	@Override
	public Integer findAreaFacilityCnt(Map<String, String> map) {
		return statmgrDao.findAreaFacilityCnt(map);
	}
	@Override
	public List<Map<String, Object>> findPayOrder(Map<String, String> map) {
		return statmgrDao.findPayOrder(map);
	}
	@Override
	public Integer findPayOrderCnt(Map<String, String> map) {
		return statmgrDao.findPayOrderCnt(map);
	}
	@Override
	public List<Map<String, Object>> findDevicePayDetailByDaySum(Map<String,String> map) {
		return statmgrDao.findDevicePayDetailByDaySum(map);
	}
	@Override
	public List<Map<String, Object>> findOrderPayDetailSum(Map<String, String> map) {
		return statmgrDao.findOrderPayDetailSum(map);
	}
	@Override
	public List<Map<String, Object>> findAreaFacilitySum(Map<String, String> map) {
		return statmgrDao.findAreaFacilitySum(map);
	}
	@Override
	public List<Map<String, Object>> findRefundCount(Map<String, String> map) {
		return statmgrDao.findRefundCount(map);
	}
	@Override
	public List<Map<String, Object>> findPromotionByDay(Map<String, String> map) {
		return statmgrDao.findPromotionByDay(map);
	}
	@Override
	public Integer findpromotionByDayCount(Map<String, String> map) {
		return statmgrDao.findpromotionByDayCount(map);
	}
	@Override
	public List<Map<String, Object>> findPromotionByDayCount(Map<String, String> map) {
		return statmgrDao.findPromotionByDayCount(map);
	}
	@Override
	public List<Map<String, Object>> findpoList() {
		return statmgrDao.findpoList();
	}
	@Override
	public Integer findPromotionByDayCnt(Map<String, String> map) {
		return statmgrDao.findPromotionByDayCnt(map);
	}
	@Override
	public List<Map<String, Object>> findPaymentChannelByDay(Map<String, String> map) {
		return statmgrDao.findPaymentChannelByDay(map);
	}
	@Override
	public List<Map<String, Object>> findPaytypeList() {
		return statmgrDao.findPaytypeList();
	}
	@Override
	public List<Map<String, Object>> findPaymentChannelByDayCount(Map<String, String> map) {
		return statmgrDao.findPaymentChannelByDayCount(map);
	}
	@Override
	public Integer findPaymentChannelByDayCnt(Map<String, String> map) {
		return statmgrDao.findPaymentChannelByDayCnt(map);
	}
	@Override
	public List<Map<String, Object>> findNoSummaryDeviceForScene(Map<String, String> map) {
		return statmgrDao.findNoSummaryDeviceForScene(map);
	}
	@Override
	public Integer findNoSummaryDeviceForSceneCount(Map<String, String> map) {
		return statmgrDao.findNoSummaryDeviceForSceneCount(map);
	}
	@Override
	public List<Map<String, Object>> findDeviceCommendDetailByDayCut(Map<String, String> map) {
		return statmgrDao.findDeviceCommendDetailByDayCut(map);
	}
	@Override
	public List<Map<String, Object>> findNoSumDeviceForScene(Map<String, String> map) {
		return statmgrDao.findNoSumDeviceForScene(map);
	}
	
	/**
	 * 创建年卡批次
	 */
	@Transactional
	@Override
	public String addYearCard(Map<String, Object> map) throws Exception{
		// 批次号
		String batch_no = String.valueOf(System.currentTimeMillis())+ Thread.currentThread().getId();
		// 批次数量
		Integer batch_count = MapUtils.getInteger(map, "batch_count");
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		List<String> batchNoGroups = new ArrayList<String>();
		for (int i = 1; i <= batch_count; i++) {
			Map<String, Object> map1 = new HashMap<String, Object>();
			map1.putAll(map);
			String batchNo = batch_no + i;
			map1.put("batch_no", batchNo);
			batchNoGroups.add(batchNo);
			list.add(map1);
		}
		Map<String, Object> ma = new HashMap<String, Object>();
		ma.put("list", list);
		//添加 年卡批次
		statmgrDao.addYearCard(ma);
		// 查询添加后主键id
		List<String> ycIdList = statmgrDao.findYearCardByBatchNos(batchNoGroups);
		if(ycIdList==null || ycIdList.size()==0){
			logger.error("年卡入库失败");
			return Common.FAILURE;
		}
		String card = "20";
		List<Map<String,String>> resList = (List<Map<String,String>>)map.get("resList");
		Integer batch_cnt = MapUtils.getInteger(map, "batch_cnt");
		if(resList!=null &&resList.size()>0){
			for (String ycId : ycIdList) {
				//适用范围
				for(int i=0;i<resList.size();i++){
					Map<String,String> oneRes = resList.get(i);
					oneRes.put("yearcard_id", ycId);
					statmgrDao.addPromotionYearcardRes(oneRes);
				}
				//每个批次的明细
				for (int i = 0; i < batch_cnt; i++) {
					String passwd_val = PasswdYearcardUtil.generateMasterCardNumber(card);
					map.put("use_status", "0");
					map.put("yearcard_id", ycId);
					map.put("passwd_val",passwd_val);
					if (!"1".equals(map.get("yearcard_type").toString())) {
						map.put("qrcode_url", cipherUtil.encrypt(passwd_val));
					}
					statmgrDao.addPromotionYearcardDetailCompany(map);						
				}
			}
		}
		map.put("list", list);
		return Common.SUCCESS;
	}
	
	
	@Override
	public String findBatchNoByPasswdVal(String passwd_val) {
		return statmgrDao.findBatchNoByPasswdVal(passwd_val);
	}
	@Override
	public List<Map<String, Object>> findYearCardDetail(Map<String, String> map) {
		return statmgrDao.findYearCardDetail(map);
	}
	@Override
	public Integer findYearCardDetailCount(Map<String, String> map) {
		return statmgrDao.findYearCardDetailCount(map);
	}
	@Override
	public List<Map<String, Object>> findYearCardUseDetail(Map<String, String> map) {
		return statmgrDao.findYearCardUseDetail(map);
	}
	@Override
	public Integer findYearCardUseDetailCount(Map<String, String> map) {
		return statmgrDao.findYearCardUseDetailCount(map);
	}
	@Override
	public String cancellationYearCard(Map<String, Object> map) {
		Integer msg = statmgrDao.cancellationYearCard(map);
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}
	
	@Transactional
	@Override
	public String updateYearCard(Map<String, Object> map) {
		try {
			List<Map<String,String>> resList = (List<Map<String,String>>)map.get("resList");
			statmgrDao.updateTimeoutInvalid(map);
			map.put("use_status", 0);
			statmgrDao.updateYearCardDetail(map);
			statmgrDao.updateYearCard(map);
			if(resList!=null &&resList.size()>0){
				statmgrDao.deletePromotionYearcardRes(map);
				for(int i=0;i<resList.size();i++){
					statmgrDao.addPromotionYearcardRes(resList.get(i));
				}
			}
		} catch (Exception e) {
			logger.error(e);
			return Common.FAILURE;
		}
		return Common.SUCCESS;
	}
	@Override
	public List<Map<String, Object>> getNeByYearCardId(Map<String, String> map) {
		return statmgrDao.getNeByYearCardId(map);
	}
	@Override
	public String distributionYearCardId(Map<String, Object> map) {
		String company_id = MapUtils.getString(map, "company_id");
		Map<String, Object> hMap = orgmgrDao.loadOrginfo(company_id);
		String hierarchy = MapUtils.getString(hMap, "hierarchy");
		map.put("hierarchy", hierarchy);
		Integer msg = statmgrDao.distributionYearCardId(map);
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}
	@Override
	public List<Map<String, Object>> findYearCardStatistics(Map<String, String> map) {
		return statmgrDao.findYearCardStatistics(map);
	}
	@Override
	public Integer findYearCardStatisticsCount(Map<String, String> map) {
		return statmgrDao.findYearCardStatisticsCount(map);
	}
	@Override
	public List<Map<String, Object>> findYearCardScope(Map<String, String> map) {
		return statmgrDao.findYearCardScope(map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummaySum(Map<String, String> map) {
		return statmgrDao.findSalesmanSummaySum(map);
	}
	@Override
	public List<Map<String, Object>> findOrganByDayCut(Map<String, String> map) {
		return statmgrDao.findOrganByDayCut(map);
	}
	@Override
	public Integer findYearCardScopeCount(Map<String, String> map) {
		return statmgrDao.findYearCardScopeCount(map);
	}
	@Override
	public Integer findSalesmanSummayCount(Map<String, String> map) {
		return statmgrDao.findSalesmanSummayCount(map);
	}
	@Override
	public Integer findSalesmanSummayDayCount(Map<String, String> map) {
		return statmgrDao.findSalesmanSummayDayCount(map);
	}
	@Override
	public Integer yearCardTimeoutInvalid() {
		return statmgrDao.yearCardTimeoutInvalid();
	}

	@Override
	public List<Map<String, Object>> findAreaSumSummary(Map<String, String> map) {
		return statmgrDao.findAreaSumSummary(map);
	}
		
	public List<Map<String, String>> getPasswdvalByBatchNo(String batch_no) {
		return statmgrDao.getPasswdvalByBatchNo(batch_no);
	}
	@Override
	public List<Map<String, Object>> findResourceDeviceForScene(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findResourceDeviceForScene(map);
	}
	@Override
	public List<Map<String, Object>> findResourceDeviceForSceneSum(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findResourceDeviceForSceneSum(map);
	}
	@Override
	public Integer findResourceDeviceForSceneCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findResourceDeviceForSceneCount(map);
	}
	@Override
	public List<Map<String, Object>> findSummayOrganCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findSummayOrganCut(map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findSalesmanSummay(map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummayDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findSalesmanSummayDay(map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummaySumDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findSalesmanSummaySumDay(map);
	}
	@Override
	public List<Map<String, Object>> findCompanyTopRanking(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findCompanyTopRanking(map);
	}
	@Override
	public List<Map<String, Object>> findCompanyTopDayRanking(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findCompanyTopDayRanking(map);
	}
	@Override
	public List<Map<String, Object>> findCompanyPaid(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findCompanyPaid(map);
	}
	@Override
	public List<Map<String, Object>> findCompanyByDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return statmgrDao.findCompanyByDay(map);
	}
	@Override
	public List<Map<String, Object>> findYearCardReportform(Map<String, String> map) {
		return statmgrDao.findYearCardReportform(map);
	}
	@Override
	public Integer findYearCardReportformCount(Map<String, String> map) {
		return statmgrDao.findYearCardReportformCount(map);
	}
	@Override
	public List<Map<String, Object>> findYearcrdByDay(Map<String, String> map) {
		return statmgrDao.findYearcrdByDay(map);
	}
	@Override
	public Integer findYearcrdByDayCount(Map<String, String> map) {
		return statmgrDao.findYearcrdByDayCount(map);
	}
	@Override
	public List<Map<String, Object>> findYearcardDetailSum(Map<String, String> map) {
		return statmgrDao.findYearcardDetailSum(map);
	}
	@Override
	public String updateYearCardDetail(Map<String, Object> map) {
		int msg = statmgrDao.updateYearCardDetail(map);
		if(msg>0) {
			return Common.SUCCESS;
		}else {
			return Common.FAILURE;
		}
	}

}
