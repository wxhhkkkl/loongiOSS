package com.plat.dao.impl;
import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.IDeviceDao;

/**
 * @author Administrator
 *
 */
@Repository
public class DeviceDaoImpl extends SqlSessionDaoSupport implements IDeviceDao {
	private Logger logger = LoggerFactory.getLogger(DeviceDaoImpl.class);

	/* (non-Javadoc)
	 * @see com.plat.dao.IDeviceDao#findCarByCompanyId(java.lang.String)
	 */
	@Override
	public List<Map<String, Object>> findCarByCompanyId(String companyId) {
		return this.getSqlSession().selectList("device.findCarByCompanyId", companyId);
	}
	@Override
	public Integer findCarCmdByCompanyIdCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findCarCmdByCompanyIdCnt", map);
	}
	@Override
	public List<Map<String, Object>> findCarCmdByCompanyId(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findCarCmdByCompanyId", map);
	}

	@Override
	public List<Map<String, Object>> findCarByNeId(List<String> list) {
		return  this.getSqlSession().selectList("device.findCarByNeId", list);
	}

	@Override
	public Map<String, Object> findNeByNeId(String neId) {
		return this.getSqlSession().selectOne("device.findNeByNeId", neId);
	}

	@Override
	public Integer findNeByCompanyIdCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findNeByCompanyIdCnt", map);
	}
	@Override
	public List<Map<String, Object>> findNeByCompanyId(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findNeByCompanyId", map);
	}
	@Override
	public List<Map<String, Object>> findNeByCmpId(String company_id) {
		return this.getSqlSession().selectList("device.findNeByCmpId", company_id);
	}

	@Override
	public int addNeInfo(Map<String, String> nemap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("device.addNeInfo", nemap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl addNeInfo  is exception," + nemap, e);
		}
		return rows;
	}

	@Override
	public int updateNeInfo(Map<String, String> nemap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("device.updateNeInfo", nemap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl updateNeInfo  is exception," + nemap, e);
		}
		return rows;
	}
	@Override
	public int sendNe(Map<String, String> nemap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("device.sendNe", nemap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl sendNe  is exception," + nemap, e);
		}
		return rows;
	}
	
	@Override
	public int addCarInfo(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("device.addCarInfo", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl addCarInfo  is exception," + carmap, e);
		}
		return rows;
	}

	@Override
	public int updateCarInfo(Map<String, String> carmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("device.updateCarInfo", carmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl updateCarInfo  is exception," + carmap, e);
		}
		return rows;
	}

	@Override
	public Integer findAlarmNeCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findAlarmNeCnt",map);
	}
	@Override
	public List<Map<String, Object>> findAlarmNe(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findAlarmNe",map);
	}

	@Override
	public Integer findCarNeInfoCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findCarNeInfoCnt", map);
	}
	@Override
	public List<Map<String, Object>> findCarNeInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findCarNeInfo", map);
	}
	@Override
	public Integer findNeInfoByAreaCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findNeInfoByAreaCnt", map);
	}
	@Override
	public List<Map<String, Object>> findNeInfoByArea(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findNeInfoByArea", map);
	}

	@Override
	public Integer findCarNeInfoBySearchCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findCarNeInfoBySearchCnt", map);
	}
	@Override
	public List<Map<String, Object>> findCarNeInfoBySearch(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findCarNeInfoBySearch", map);
	}
	@Override
	public Integer searchNeInfoCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.searchNeInfoCnt", map);
	}
	@Override
	public List<Map<String, Object>> searchNeInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("device.searchNeInfo", map);
	}

	@Override
	public int deleteNeByNeId(String ne_id) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("device.deleteNeByNeId", ne_id);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl deleteNeByNeId  is exception," + ne_id, e);
		}
		return rows;
	}
	
	@Override
	public Map<String, String> clearHistoryData(Map<String,String> map) {
 		return this.getSqlSession().selectOne("device.clearHistoryData", map);
	}
	
 

	@Override
	public int confirmAlarm(Map<String, Object> map) {
			 int rows = 0;
			 try {
				 	rows = this.getSqlSession().delete("device.confirmAlarm", map);
			} catch (Exception e) {
					rows = 0;
					logger.error("===========DeviceDaoImpl confirmAlarm  is exception," + map, e);
			}
			return rows;
	}

	@Override
	public List<Map<String, Object>> findNeStatusChart() {
		return this.getSqlSession().selectList("device.findNeStatusChart");
	}
	@Override
	public Map<String, Object> setNePassword(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.setNePassword",map);
	}
	@Override
	public Map<String, Object> prcGetCompanyNeAlarmCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.prcGetCompanyNeAlarmCount",map);
	}
	@Override
	public int updateNeCompanyId(Map<String, String> map) {
		 int rows = 0;
		 try {
			 	rows = this.getSqlSession().update("device.updateNeCompanyId", map);
		} catch (Exception e) {
				rows = 0;
				logger.error("===========DeviceDaoImpl updateNeCompanyId  is exception," + map, e);
		}
		return rows;
	}
	@Override
	public int insertBatchNe(List<Map<String, String>> list) {
		int rows = 0;
		try {
			rows = this.getSqlSession().insert("device.insertBatchNe", list);
		} catch (Exception e) {
		}
		return rows;
	}
	@Override
	public int delImportNe() {
		return this.getSqlSession().delete("device.delImportNe");
	}
	@Override
	public Map<String, Object> prcImportNe(Map<String, String> map) {
		return  this.getSqlSession().selectOne("device.prcImportNe",map);
	}
	@Override
	public Map<String, Object> findNeDetailByNeNo(String ne_no) {
		return this.getSqlSession().selectOne("device.findNeDetailByNeNo", ne_no);
	}
	@Override
	public Map<String, Object> findNeByNeNo(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findNeDetailByNeNo", map);
	}
	@Override
	public int insertDeviceAfterSaleLog(Map<String, String> map) {
		int rows = 0;
		try {
			rows = this.getSqlSession().insert("device.insertDeviceAfterSaleLog", map);
		} catch (Exception e) {
		}
		return rows;
	}
	@Override
	public Map<String, Object> findNeDetailByNeId(String ne_id) {
		return this.getSqlSession().selectOne("device.findNeDetailByNeId", ne_id);
	}
	
	

	public List<Map<String, Object>> findNeByUserId(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findNeByUserId",map);
	}
	@Override
	public Integer findNeByUserIdCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findNeByUserIdCnt",map);
	}
	@Override
	public List<Map<String, Object>> searchNeByUserId(Map<String, String> map) {
		return this.getSqlSession().selectList("device.searchNeByUserId",map);
	}
	@Override
	public Integer searchNeByUserIdCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.searchNeByUserIdCnt",map);
	}
	@Override
	public List<Map<String, Object>> findDevicesByOrgid(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findDevicesByOrgid",map);
	}
	@Override
	public int addRelationNeAndUser(Map<String, String> map) {
		return this.getSqlSession().insert("device.addRelationNeAndUser",map);
	}
	@Override
	public String findNeidByNeNo(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findNeidByNeNo",map);
	}
	@Override
	public int delRelationNeAndUser(Map<String, String> map) {
		return this.getSqlSession().delete("device.delRelationNeAndUser",map);
	}
	@Override
	public List<Map<String, Object>> findPaySumByNeId(String ne_id) {
		return this.getSqlSession().selectList("device.findPaySumByNeId",ne_id);
	}
	@Override
	public List<Map<String, Object>> findCarByCompanyIdOffline(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findCarByCompanyIdOffline",map);
	}
	
	

	public List<Map<String, Object>> findLogInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findLogInfo", map);
	}
	@Override
	public List<Map<String, Object>> findLogInfoSelect(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findLogInfoSelect", map);
	}
	@Override
	public List<Map<String, Object>> findLoggingHistory(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findLoggingHistory", map);
	}
	@Override
	public Integer findLoggingHistoryCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findLoggingHistoryCount", map);
	}

	public List<Map<String, Object>> findLogCirculationInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findLogCirculationInfo", map);
	}
	@Override
	public List<Map<String, Object>> findLogOnlineInfo(Map<String, String> map) {
		
		return this.getSqlSession().selectList("device.findLogOnlineInfo", map);
	}
	@Override
	public Integer findLogInfoSelectCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findLogInfoSelectCnt", map);
	}
	
	@Override
	public Integer findLogOnlineInfoCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findLogOnlineInfoCnt", map);
	}
	@Override
	public Integer findLogCirculationInfoCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findLogCirculationInfoCnt", map);
	}
	@Override
	public List<Map<String, Object>> findLoggingOperation(Map<String, String> map) {
		
		return this.getSqlSession().selectList("device.findLoggingOperation", map);
	}
	@Override
	public Integer findLoggingOperationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findLoggingOperationCount", map);
	}

	//indexPage（start）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
	@Override
	public List<Map<String, Object>> getCompanyStaticInfo(String companyId) {
		return this.getSqlSession().selectList("device.getCompanyStaticInfo", companyId);
	}
	@Override
	public List<Map<String, Object>> getCompanyNeOfflineCount(String hierarchy) {
		return this.getSqlSession().selectList("device.getCompanyNeOfflineCount", hierarchy);
	}
	@Override
	public List<Map<String, Object>> getCompanyTodayTop10(String hierarchy) {
		return this.getSqlSession().selectList("device.getCompanyTodayTop10", hierarchy);
	}
	@Override
	public List<Map<String, Object>> getCompanyTomonthTop10(String hierarchy) {
		return this.getSqlSession().selectList("device.getCompanyTomonthTop10", hierarchy);
	}
	@Override
	public List<Map<String, Object>> getCompanyInspectDataByDay(String companyId) {
		return this.getSqlSession().selectList("device.getCompanyInspectDataByDay", companyId);
	}
	@Override
	public List<Map<String, Object>> getCompanyInspectDataByMonth(String companyId) {
		return this.getSqlSession().selectList("device.getCompanyInspectDataByMonth", companyId);
	}
	@Override
	public List<Map<String, Object>> getDevicePayedByDay(Map<String, String> map) {
		return this.getSqlSession().selectList("device.getDevicePayedByDay", map);
	}
	@Override
	public List<Map<String, Object>> getDevicePayedByMonth(Map<String, String> map) {
		return this.getSqlSession().selectList("device.getDevicePayedByMonth", map);
	}
	@Override
	public List<Map<String, Object>> getScencePayedByDay(String companyId) {
		return this.getSqlSession().selectList("device.getScencePayedByDay", companyId);
	}
	@Override
	public List<Map<String, Object>> getScencePayedByMonth(String companyId) {
		return this.getSqlSession().selectList("device.getScencePayedByMonth", companyId);
	}
	@Override
	public List<Map<String, Object>> getAreaStatic1(String hierarchy) {
		return this.getSqlSession().selectList("device.getAreaStatic1", hierarchy);
	}
	@Override
	public List<Map<String, Object>> getAreaStatic2(String hierarchy) {
		return this.getSqlSession().selectList("device.getAreaStatic2", hierarchy);
	}
	//indexPage（end）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
	@Override
	public int delRelationNeAndUserByUserId(Integer userId) {
		return this.getSqlSession().delete("device.delRelationNeAndUserByUserId",userId);
	}
	@Override
	public List<Map<String, Object>> findRelationByUserId(String user_id) {
		return this.getSqlSession().selectList("device.findRelationByUserId",user_id);
	}
	@Override
	public Integer updateNeReverse(Map<String, String> map) {
		return this.getSqlSession().update("device.updateNeReverse",map);
	}
	@Override
	public List<Map<String, Object>> getCompanyIncomeByDay(
			Map<String, String> map) {
		return this.getSqlSession().selectList("device.getCompanyIncomeByDay", map);
	}
	@Override
	public List<Map<String, Object>> getCompanyIncomeByMonth(
			Map<String, String> map) {
		return this.getSqlSession().selectList("device.getCompanyIncomeByMonth", map);
	}
	@Override
	public Integer deleteRelationByNeId(Map<String,String> map) {
		return this.getSqlSession().delete("device.deleteRelationByNeId",map);
	}
	@Override
	public List<Map<String, Object>> findDevicesByhierachy(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findDevicesByhierachy",map);
	}
	@Override
	public int activeNeStatus(Map<String, String> map) {
		return this.getSqlSession().update("device.activeNeStatus",map);
	}
	@Override
	public void addDeviceOpreLog(Map<String, String> map) {
		this.getSqlSession().insert("device.addDeviceOpreLog",map);
	}
	@Override
	public Integer reActive(String ne_id) {
		return this.getSqlSession().update("device.reActive",ne_id);
	}
	@Override
	public List<Map<String, Object>> getCompanyNeOfflineCountagent(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.getCompanyNeOfflineCountagent",map);
	}
	@Override
	public List<Map<String, Object>> selectSnMessage(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.selectSnMessage",map);
	}
	@Override
	public List<Map<String, Object>> findRentNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findRentNeInfo",map);
	}
	@Override
	public Integer findRentNeInfoCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.findRentNeInfoCnt", map);
	}
	@Override
	public Integer findRentVosNeInfoCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.findRentVosNeInfoCnt", map);
	}
	@Override
	public Integer findRentBusNeInfoCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.findRentBusNeInfoCnt", map);
	}
	@Override
	public List<Map<String, Object>> findRentStatus(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findRentStatus", map);
	}
	@Override
	public List selectSncreate(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.selectSncreate", map);
	}
	@Override
	public int insertRentSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("device.insertRentSn", map);
	}
	@Override
	public int insertRentHisSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("device.insertRentHisSn", map);
	}
	@Override
	public int updateRentSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("device.updateRentSn", map);
	}
	@Override
	public int updateRentHisSn(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("device.updateRentHisSn", map);
	}
	@Override
	public List rentNeList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.rentNeList", map);
	}
	@Override
	public int findRentNe(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.findRentNe", map);
	}
	@Override
	public List<Map<String, Object>> findcomList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findcomList", map);
	}
	@Override
	public List<Map<String, String>> selectRentById(Map<String, String> rentlog) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.selectRentById", rentlog);
	}
	@Override
	public int insertRentHis(Map<String, String> rentMap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("device.insertRentHis", rentMap);
	}
	@Override
	public int deleteRentById(List<String> rentIdList) {
		// TODO Auto-generated method stub
		return this.getSqlSession().delete("device.deleteRentById", rentIdList);

	}
	@Override
	public int findRentByNeId(Map<String, String> rent) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("device.findRentByNeId", rent);
	}
	@Override
	public List<Map<String, Object>> findComHirById(Map<String, String> compmap) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findComHirById", compmap);
	}

	@Override
	public Integer delUserNeForReturn(Map<String, String> map) {
		return this.getSqlSession().delete("device.delUserNeForReturn",map);
	}

	@Override
	public Integer delUserNeForRevers(Map<String, String> map) {
		return this.getSqlSession().delete("device.delUserNeForRevers",map);
	}
	@Override
	public List<Map<String, Object>> findComNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findComNeInfo", map);
	}
	@Override
	public String selectNeIdBySnNum(String ne_no) {
		return this.getSqlSession().selectOne("device.selectNeIdBySnNum", ne_no);
	}
	@Override
	public List<Map<String, Object>> getDeviceWeekExpire(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.getDeviceWeekExpire", map);
	}
	@Override
	public List<Map<String, Object>> getDeviceChart(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.getDeviceChart", map);
	}
	@Override
	public int entrustLease(Map<String, String> leaseMap) {
		return this.getSqlSession().update("device.entrustLease", leaseMap);
	}
	@Override
	public int offRentDeviceById(Map<String, String> leaseMap) {
		return this.getSqlSession().update("device.offRentDeviceById", leaseMap);
	}
	public List<Map<String, Object>> findRentVosNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findRentVosNeInfo", map);
	}
	@Override
	public List<Map<String, Object>> findRentBusNeInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findRentBusNeInfo", map);
	}
	@Override
	public List<Map<String, Object>> getRentCompanyNeOfflineCount(String string) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.getRentCompanyNeOfflineCount", string);
	}
	@Override
	public List<Map<String, Object>> getRentCompanyTodayTop10(String string) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.getRentCompanyTodayTop10", string);
	}
	@Override
	public List<Map<String, Object>> findGpsNeInfo() {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.findGpsNeInfo");
	}
	@Override
	public Integer leaseOrderJobRentWithdrawal(String sn_num) {
		return this.getSqlSession().update("device.leaseOrderJobRentWithdrawal",sn_num);
	}
	@Override
	public void updateNeLeaseStatus(Map<String, String> map) {
		this.getSqlSession().update("device.updateNeLeaseStatus",map);
	}
	@Override
	public List<Map<String, Object>> getRentCompanyNeOfflineCountagent(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("device.getRentCompanyNeOfflineCountagent", map);
	}
	@Override
	public void updateLeaseNeRentWithdrawal(String neid) {
		this.getSqlSession().update("device.updateLeaseNeRentWithdrawal",neid);
	}
	@Override
	public List<Map<String, Object>> findTenantryNeInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("device.findTenantryNeInfo", map);
	}
	@Override
	public Integer getDeviceWeekExpireCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.getDeviceWeekExpireCount", map);
	}
	@Override
	public List<Map<String, Object>> getNeQRCode(Map<String, String> map) {
		return this.getSqlSession().selectList("device.getNeQRCode", map);
	}
	@Override
	public List<Map<String, Object>> findManagementNeInfo(
			Map<String, String> map) {
		return this.getSqlSession().selectList("device.findManagementNeInfo", map);
	}
	@Override
	public int delSceneMainImgUrl(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().update("device.delSceneMainImgUrl",map);
	}
	@Override
	public int delSceneFrontImgUrl(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().update("device.delSceneFrontImgUrl",map);
	}
	@Override
	public int delSceneSideImgUrl(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().update("device.delSceneSideImgUrl",map);
	}
	@Override
	public List<Map<String, Object>> findNeByNeIds(List<String> neIdList) {
		return this.getSqlSession().selectList("device.findNeByNeIds", neIdList);
	}
	@Override
	public int deleteRentInfo(Map<String, String> map) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("device.deleteRentInfo", map);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========DeviceDaoImpl deleteRentInfo  is exception," + map, e);
		}
		return rows;
	}
	
	@Override
	public int updateRentNeStatus(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().update("device.delSceneMainImgUrl",map);
	}
	@Override
	public List<Map<String, Object>> findLoggingSaasReportSendHistory(
			Map<String, String> map) {
		return this.getSqlSession().selectList("device.findLoggingSaasReportSendHistory", map);
	}
	@Override
	public Integer findLoggingSaasReportSendHistoryCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("device.findLoggingSaasReportSendHistoryCnt", map);
	}
}
