package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IStatMgrDao;

@Repository
public class StatMgrDaoImpl extends  SqlSessionDaoSupport implements IStatMgrDao {

	@Override
	public  List<Map<String, Object>> voltagestat(Map<String, String> map) {
			return this.getSqlSession().selectList("statmgr.voltagestat",map);
	}
	@Override
	public  Integer voltagestatcnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.voltagestatcnt",map);
	}

	@Override
	public List<Map<String, Object>> deviceStatWorkTime(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.deviceStatWorkTime", statmap);
	}

	@Override
	public Integer devicestatStoreCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.devicestatStoreCnt",map);
	}
	@Override
	public List<Map<String, Object>> devicestatStore(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.devicestatStore",map);
	}
	@Override
	public Integer deviceStatStopTimeCnt(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.deviceStatStopTimeCnt", statmap);
	}
	@Override
	public List<Map<String, Object>> deviceStatStopTime(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.deviceStatStopTime", statmap);
	}
	@Override
	public List<Map<String, Object>> deviceStatEquipmentIncome(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.deviceStatEquipmentIncome", statmap);
	}
	@Override
	public List<Map<String, Object>> deviceStatEquipmentIncomeSelect(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.deviceStatEquipmentIncomeSelect", statmap);
	}
	@Override
	public List<Map<String, Object>> findSummaryCompanyForScene(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findSummaryCompanyForScene", map);
	}
	@Override
	public Integer findSummaryCompanyForSceneCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findSummaryCompanyForSceneCount", map);
	}
	@Override
	public List<Map<String, Object>> findSummaryDeviceForScene(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findSummaryDeviceForScene", map);
	}
	@Override
	public Integer findSummaryDeviceForSceneCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findSummaryDeviceForSceneCount", map);
	}
	@Override
	public List<Map<String, Object>> findSummayCompany(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findSummayCompany", map);
	}
	@Override
	public Integer findSummayCompanyCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findSummayCompanyCount", map);
	}
	@Override
	public List<Map<String, Object>> findOrderPayDetail(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findOrderPayDetail", map);
	}
	@Override
	public Integer findSummaryReportCount(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.findSummaryReportCount",statmap);
	}
	@Override
	public Integer findOrderPayDetailCount(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.findOrderPayDetailCount",statmap);
	}
	@Override
	public List<Map<String, Object>> findCompanyRanking(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.findCompanyRanking",statmap);
	}
	@Override
	public Integer findCompanyRankingCount(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.findCompanyRankingCount",statmap);
	}
	@Override
	public List<Map<String, Object>> findDevicePayDetailByDay(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findDevicePayDetailByDay", map);
	}
	@Override
	public Integer findDevicePayDetailByDayCount(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.findDevicePayDetailByDayCount",statmap);
	}
	@Override
	public List<Map<String, Object>> findCompanyPaidByDay(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.findCompanyPaidByDay",statmap);
	}
	@Override
	public Integer findCompanyPaidByDayCount(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.findCompanyPaidByDayCount",statmap);
	}
	@Override
	public List<Map<String, Object>> findDeviceAveGet(Map<String, String> statmap) {
		return this.getSqlSession().selectList("statmgr.findDeviceAveGet",statmap);
	}
	@Override
	public Integer findDeviceAveGetCount(Map<String, String> statmap) {
		return this.getSqlSession().selectOne("statmgr.findDeviceAveGetCount",statmap);
	}
	
	@Override
	public List<Map<String, Object>> findDevicePayLossDetailByDay(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findDevicePayLossDetailByDay", map);
	}
	@Override
	public Integer findDevicePayLossDetailByDayCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findDevicePayLossDetailByDayCount",map);
	}
	@Override
	public List<Map<String, Object>> findSumDeviceForScene(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findSumDeviceForScene", map);
	}
	@Override
	public List<Map<String, Object>> findSumCompanyForScene(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findSumCompanyForScene", map);
	}
	@Override
	public List<Map<String, Object>> findSumCompany(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findSumCompany", map);
	}
	@Override
	public List<Map<String, Object>> findPasswordStatistics(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findPasswordStatistics", map);
	}
	@Override
	public Integer findPasswordStatisticsCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findPasswordStatisticsCount",map);
	}
	@Override
	public List<Map<String, Object>> findYearCard(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearCard", map);
	}
	@Override
	public Integer findYearCardCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearCardCount",map);
	}
	@Override
	public List<Map<String, Object>> findCustomerStatistics(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findCustomerStatistics", map);
	}
	@Override
	public Integer findCustomerStatisticsCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findCustomerStatisticsCount",map);
	}
	@Override
	public List<Map<String, Object>> findDeviceCommendDetailByDay(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findDeviceCommendDetailByDay", map);
	}
	@Override
	public Integer findDeviceCommendDetailByDayCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findDeviceCommendDetailByDayCount",map);
	}
	@Override
	public List<Map<String, Object>> findResourceIncome(Map<String,String> map) {
		return this.getSqlSession().selectList("statmgr.findResourceIncome",map);
	}
	@Override
	public Integer findResourceIncomeCmp(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findResourceIncomeCmp",map);
	}
	@Override
	public Map<String, Object> findResourceCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findResourceCount",map);
	}
	@Override
	public List<Map<String, Object>> findAreaSum(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findAreaSum",map);
	}
	
	@Override
	public Integer findAreaSumCmt(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findAreaSumCmt",map);
	}
	@Override
	public List<Map<String, Object>> findAreaClientSum(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findAreaClientSum",map);
	}
	@Override
	public List<Map<String, Object>> findAreaFacility(Map<String, String> searchMap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findAreaFacility",searchMap);
	}
	@Override
	public Integer findAreaFacilityCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findAreaFacilityCnt",map);
	}
	@Override
	public List<Map<String, Object>> findPayOrder(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findPayOrder",map);
	}
	@Override
	public Integer findPayOrderCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findPayOrderCnt",map);
	}
	@Override
	public List<Map<String, Object>> findDevicePayDetailByDaySum(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findDevicePayDetailByDaySum",map);
	}
	@Override
	public List<Map<String, Object>> findOrderPayDetailSum(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findOrderPayDetailSum",map);
	}
	@Override
	public List<Map<String, Object>> findAreaFacilitySum(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findAreaFacilitySum",map);
	}
	@Override
	public List<Map<String, Object>> findRefundCount(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findRefundCount",map);
	}
	@Override
	public List<Map<String, Object>> findPromotionByDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findPromotionByDay",map);
	}
	@Override
	public Integer findpromotionByDayCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findPayOrderCnt",map);
	}
	@Override
	public List<Map<String, Object>> findPromotionByDayCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findPromotionByDayCount",map);
	}
	@Override
	public List<Map<String, Object>> findpoList() {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findpoList");
	}
	@Override
	public Integer findPromotionByDayCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findPromotionByDayCnt",map);
	}
	@Override
	public List<Map<String, Object>> findPaymentChannelByDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findPaymentChannelByDay",map);
	}
	@Override
	public List<Map<String, Object>> findPaytypeList() {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findPaytypeList");
	}
	@Override
	public List<Map<String, Object>> findPaymentChannelByDayCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findPaymentChannelByDayCount",map);
	}
	@Override
	public Integer findPaymentChannelByDayCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findPaymentChannelByDayCnt",map);
	}
	@Override
	public List<Map<String, Object>> findNoSummaryDeviceForScene(Map<String, String> map) {
		// TODO Auto-generated method stub
		return  this.getSqlSession().selectList("statmgr.findNoSummaryDeviceForScene",map);
	}
	@Override
	public Integer findNoSummaryDeviceForSceneCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findNoSummaryDeviceForSceneCount",map);
	}
	@Override
	public List<Map<String, Object>> findDeviceCommendDetailByDayCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findDeviceCommendDetailByDayCut",map);
	}
	@Override
	public List<Map<String, Object>> findNoSumDeviceForScene(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findNoSumDeviceForScene",map);
	}
	@Override
	public Integer addYearCard(Map<String, Object> map) {
		return this.getSqlSession().insert("statmgr.addYearCard", map);
	}
	@Override
	public List<String> findYearCardByBatchNos(List<String> batchNos) {
		return this.getSqlSession().selectList("statmgr.findYearCardByBatchNos", batchNos);
	}
	
	@Override
	public Integer addPromotionYearcardRes(Map<String, String> map) {
		return this.getSqlSession().insert("statmgr.addPromotionYearcardRes", map);
	}
	@Override
	public String getBatchNo(String yearcard_id) {
		return this.getSqlSession().selectOne("statmgr.getBatchNo", yearcard_id);
	}
	@Override
	public String findBatchNoByPasswdVal(String passwd_val) {
		return this.getSqlSession().selectOne("statmgr.findBatchNoByPasswdVal", passwd_val);
	}
	@Override
	public List<Map<String, Object>> findYearCardDetail(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearCardDetail", map);
	}
	@Override
	public Integer findYearCardDetailCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearCardDetailCount", map);
	}
	@Override
	public Integer addPromotionYearcardDetailCompany(Map<String, Object> map) {
		return this.getSqlSession().insert("statmgr.addPromotionYearcardDetailCompany", map);
	}
	/*@Override
	public Integer addPromotionYearcardDetailNe(Map<String, Object> map) {
		return this.getSqlSession().insert("statmgr.addPromotionYearcardDetailNe", map);
	}*/
	@Override
	public List<Map<String, Object>> findYearCardUseDetail(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearCardUseDetail", map);
	}
	@Override
	public Integer findYearCardUseDetailCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearCardUseDetailCount", map);
	}
	@Override
	public Integer cancellationYearCard(Map<String, Object> map) {
		return this.getSqlSession().update("statmgr.cancellationYearCard", map);
	}
	@Override
	public Integer updateYearCard(Map<String, Object> map) {
		return this.getSqlSession().update("statmgr.updateYearCard", map);
	}
/*	@Override
	public Integer updateYearCardDetailCompany(Map<String, Object> map) {
		return this.getSqlSession().update("statmgr.updateYearCardDetailCompany", map);
	}*/
	@Override
	public Integer updateYearCardResCompany(Map<String, Object> map) {
		return this.getSqlSession().update("statmgr.updateYearCardResCompany", map);
	}
	@Override
	public List<Map<String, Object>> getNeByYearCardId(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.getNeByYearCardId", map);
	}
	@Override
	public Integer distributionYearCardId(Map<String, Object> map) {
		return this.getSqlSession().update("statmgr.distributionYearCardId", map);
	}
	@Override
	public Integer queryYearCardUnusedDetail(String yearcard_id) {
		return this.getSqlSession().selectOne("statmgr.queryYearCardUnusedDetail", yearcard_id);
	}
	@Override
	public List<Map<String, Object>> findYearCardStatistics(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearCardStatistics", map);
	}
	@Override
	public Integer findYearCardStatisticsCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearCardStatisticsCount",map);
	}
	@Override
	public List<Map<String, Object>> findYearCardScope(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearCardScope", map);
	}
	@Override
	public Integer findYearCardScopeCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearCardScopeCount",map);
	}
	@Override
	public Integer yearCardTimeoutInvalid() {
		return this.getSqlSession().update("statmgr.yearCardTimeoutInvalid");
	}
	@Override
	public List<Map<String, Object>> findAreaSumSummary(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findAreaSumSummary",map);
	}
	@Override
	public void deletePromotionYearcardRes(Map<String, Object> map) {
		this.getSqlSession().delete("statmgr.deletePromotionYearcardRes",map);
	}
	@Override
	public void updateTimeoutInvalid(Map<String, Object> map) {
		this.getSqlSession().update("statmgr.updateTimeoutInvalid",map);
	}
	@Override
	public int updateYearCardDetail(Map<String, Object> map) {
		return this.getSqlSession().update("statmgr.updateYearCardDetail",map);
	}
	
	
	
	//以下：年卡接口新增查询年卡码方法
	@Override
	public String findYearCardDetailById(String yearcard_detail_id) {
		return this.getSqlSession().selectOne("statmgr.findYearCardDetailById", yearcard_detail_id);
	}
	//根据年卡批次号查询年卡密码
	@Override
	public List<Map<String, String>> getPasswdvalByBatchNo(String batch_no) {
		return this.getSqlSession().selectList("statmgr.getPasswdvalByBatchNo", batch_no);
	}
	@Override
	public List<Map<String, Object>> findResourceDeviceForScene(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findResourceDeviceForScene", map);
	}
	@Override
	public List<Map<String, Object>> findResourceDeviceForSceneSum(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findResourceDeviceForSceneSum", map);
	}
	@Override
	public Integer findResourceDeviceForSceneCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findResourceDeviceForSceneCount", map);
	}
	@Override
	public Integer findSalesmanSummayCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findSalesmanSummayCount", map);
	}
	@Override
	public Integer findSalesmanSummayDayCount(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("statmgr.findSalesmanSummayDayCount", map);
	}
	@Override
	public List<Map<String, Object>> findSummayOrganCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findSummayOrganCut", map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findSalesmanSummay", map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummaySum(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findSalesmanSummaySum", map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummayDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findSalesmanSummayDay", map);
	}
	@Override
	public List<Map<String, Object>> findOrganByDayCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findOrganByDayCut", map);
	}
	@Override
	public List<Map<String, Object>> findSalesmanSummaySumDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findSalesmanSummaySumDay", map);
	}
	@Override
	public List<Map<String, Object>> findCompanyTopRanking(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findCompanyTopRanking", map);
	}
	@Override
	public List<Map<String, Object>> findCompanyTopDayRanking(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findCompanyTopDayRanking", map);
	}
	@Override
	public List<Map<String, Object>> findCompanyPaid(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findCompanyPaid", map);
	}
	@Override
	public List<Map<String, Object>> findCompanyByDay(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("statmgr.findCompanyByDay", map);
	}
	@Override
	public List<Map<String, Object>> findYearCardReportform(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearCardReportform", map);
	}
	@Override
	public Integer findYearCardReportformCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearCardReportformCount", map);
	}
	@Override
	public List<Map<String, Object>> findYearcrdByDay(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearcrdByDay", map);
	}
	@Override
	public Integer findYearcrdByDayCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("statmgr.findYearcrdByDayCount", map);
	}
	@Override
	public List<Map<String, Object>> findYearcardDetailSum(Map<String, String> map) {
		return this.getSqlSession().selectList("statmgr.findYearcardDetailSum", map);
	}
}
