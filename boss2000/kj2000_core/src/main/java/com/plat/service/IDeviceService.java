package com.plat.service;

import java.util.List;
import java.util.Map;

public interface IDeviceService {

	/**
	 * 公司下设备
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>>findCarByCompanyId(String companyId);
	/**
	 * 设备命令信息Cnt
	 * @param companyId
	 * @return
	 */
	public Integer findCarCmdByCompanyIdCnt(Map<String, String> map);
	/**
	 * 设备命令信息
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>>findCarCmdByCompanyId(Map<String, String> map);
	/**
	 * @param neId
	 * @return
	 */
	public List<Map<String, Object>> findCarByNeId(String neId);
	/**
	 * 根据设备id查询
	 * @param neId
	 * @return
	 * @author NIUZHEN 
	 */
	public Map<String, Object> findNeByNeId(String neId);
	/**
	 * 根据公司和设备号查询终端数量
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public Integer findCarNeInfoCnt(Map<String, String> map);
	/**
	 * 根据公司和设备号查询终端
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> findCarNeInfo(Map<String, String> map);
	
	/**
	 * 搜索设备信息的总条数
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	
	
	
	/**
	 * 查询设备信息
	 * @return
	 */
	public Integer findCarNeInfoBySearchCnt(Map<String, String> map);
	/**
	 * 查询设备信息
	 * @return
	 */
	public List<Map<String, Object>> findCarNeInfoBySearch(Map<String, String> map);
	public Integer searchNeInfoCnt(Map<String, String> map);
	/**
	 * 搜索设备信息
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> searchNeInfo(Map<String, String> map);
	/**
	 * 查询公司下的设备数量
	 * @param company_id
	 * @return
	 */
	public Integer findNeByCompanyIdCnt(Map<String, String> map);
	/**
	 * 查询公司下的设备
	 * @param company_id
	 * @return
	 */
	public List<Map<String, Object>>findNeByCompanyId(Map<String, String> map);
	/**
	 * 查询登录用户公司下和子公司下的设备
	 * @param company_id
	 * @return
	 */
	public List<Map<String, Object>>findNeByCmpId(String u_companyId);
	
	/**
	 * 设备添加
	 * @param nemap
	 * @return
	 */
	public String addNeInfo(Map<String, String> nemap);
	
	/**
	 * 设备修改
	 * @param nemap
	 * @return
	 */
	public String updateNeInfo(Map<String, String> nemap);
	/**
	 * 添加
	 * @param nemap
	 * @return
	 */
	public String addCarInfo(Map<String, String> carmap);
	/**
	 * 修改
	 * @param nemap
	 * @return
	 */
	public String updateCarInfo(Map<String, String> carmap);
	
	
	public Integer findAlarmNeCnt(Map<String, String> map);
	/**
	 * 报警设备
	 * @return
	 */
	public List<Map<String, Object>> findAlarmNe(Map<String, String> map);
	
	
	/**
	 * 删除终端
	 * @param ne_id
	 * @return
	 */
	public String deleteNeByNeId(String ne_id);
	
	
	
	/**
	 * 删除设备历史
	 * @return
	 */
	public Map<String, String> clearHistoryData(String neIDs);
	
	/**
	 * 确认报警
	 * @param ne_no_list
	 * @return
	 */

	public String confirmAlarm(String batch_ne_no, String username);
	
	/**
	 * 查询设备状态图表
	 * @return
	 */
	public Map<String, String> findNeStatusChart(String compay_id);
	
	
	public Map<String, String> setNePassword(String platUserID,String neID,String NEPassword,String isDefaultPassword);
	/**
	 * 设备分销和退货
	 * @return
	 * @throws Exception 
	 */
	public String reverseNeToCmp(Map<String, String> map);

	
	
	/**
	 * 批量导入设备
	 * @param listne
	 * @return
	 */
	public String importNeBatch(List<Map<String, String>> listne);
	
	/**
	 * 终端详情
	 * @param ne_no
	 * @return
	 */
	public Map<String, Object> findNeDetailByNeNo(String ne_no);
	/**
	 * 根据指定的完整SN码和权限查询设备
	 * @param map
	 * @return
	 */
	public Map<String, Object> findNeByNeNo(Map<String, String> map);
	/**
	 * 插入售后记录
	 * @param afterSalelog
	 * @return
	 */
	public boolean insertDeviceAfterSaleLog(Map<String, String> map);
	/**
	 * 退货
	 * @author NIUZHEN
	 * @param map
	 * @return
	 */
	public String returnNe(Map<String, String> map);
	/**
	 * 获取和资源方关联的设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findNeByUserId(Map<String,String> map);
	/**
	 * 获取和资源方关联的设备cnt
	 * @param map
	 * @return
	 */
	public Integer findNeByUserIdCnt(Map<String,String> map);
	
	/**
	 * 查询和资源方关联的设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> searchNeByUserId(Map<String,String> map);
	/**
	 * 查询
	 * @param map
	 * @return
	 */
	public Integer searchNeByUserIdCnt(Map<String,String> map);
	
	/**
	 * 根据company_id查询设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findDevicesByOrgid(Map<String,String> map);
	
	/**
	 * 新增设备和资源方关系
	 * @param map
	 * @return
	 */
	public String addRelationNeAndUser(Map<String,String> map);
	
	/**
	 * 根据ne_no查询ne_id
	 * @param map
	 * @return
	 */
	public String findNeidByNeNo(Map<String,String> map);
	
	/**
	 * 根据ne_id和user_id删除设备和资源方关联
	 * @param map
	 * @return
	 */
	public String delRelationNeAndUser(Map<String,String> map);
	
	/**
	 * 根据ne_id查找该设备的收入汇总
	 * @param ne_id
	 * @return
	 */
	public List<Map<String,Object>> findPaySumByNeId(String ne_id);
	
	/**
	 * 根据组织id查询离线设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findCarByCompanyIdOffline(Map<String,String> map);
	/**

	 *历史在线日志

	 */

	public List<Map<String, Object>> findLogOnlineInfo(Map<String, String> map);

	
	/**

	 * 登录日志查询

	 * 

	 */

	public List<Map<String, Object>> findLogInfoSelect(Map<String, String> map);

	


	/**

	 * 历史套餐日志

	 * @param 

	 * @return

	 */

	public List<Map<String, Object>> findLoggingHistory(Map<String, String> map);

	

	/**

	 * 历史套餐日志 总条数

	 * 

	 */

	public Integer findLoggingHistoryCount(Map<String, String> map);

	

	/**

	 *历史流转日志

	 */

	public List<Map<String, Object>> findLogCirculationInfo(Map<String, String> map);

	/**

	 *历史流转日志总条数

	 */

	public Integer findLogCirculationInfoCnt(Map<String, String> map);


	

	/**

	 * 登录日志查询 总条数

	 * 

	 */

	public Integer findLogInfoSelectCnt(Map<String, String> map);


	

	/**

	 * 历时在线日志 总条数

	 */

	public Integer findLogOnlineInfoCnt(Map<String, String> map);

	

	/**

	 * 设备历史操作日志

	 */

	public List<Map<String, Object>> findLoggingOperation(Map<String, String> map);

	

	

	/**

	 * 设备历史操作日志 总条数

	 */

	public Integer findLoggingOperationCount(Map<String, String> map);

	

	

	

	//indexPage（start）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=

	/**

	 * 首页左侧数据， payedNeCnt：支付网元数量，today_pay_sum：单日支付金额，today_pay_count：今日支付数，today_inspect_count：今日检测数

	 * @param companyId

	 * @return

	 */

	public List<Map<String, Object>>getCompanyStaticInfo(String companyId);

	/**

	 * 设备状态占比  ne_offline_count:离线数量, total_ne_online_count:在线数量

	 * @param hierarchy

	 * @return

	 */

	public List<Map<String, Object>>getCompanyNeOfflineCount(String hierarchy);
	/**

	 * 今日top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数

	 * @param hierarchy

	 * @return

	 */

	public List<Map<String, Object>>getCompanyTodayTop10(String hierarchy);


	/**

	 * 本月top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数

	 * @param hierarchy

	 * @return

	 */

	public List<Map<String, Object>>getCompanyTomonthTop10(String hierarchy);


	/**

	 * 获取每天检测数据  inspect_count:检测数量, pay_count:支付数量,trans：转换率

	 * @param companyId

	 * @return

	 */


	public List<Map<String, Object>>getCompanyInspectDataByDay(String companyId);


	/**

	 * 获取每月检测数据  inspect_count:检测数量, pay_count:支付数量,trans：转换率

	 * @param companyId

	 * @return

	 */



	public List<Map<String, Object>> getCompanyInspectDataByMonth(String companyId);
	/**
	 * 单台日产出  pay_day:日期,   pay_sum1:单台日产出,  pay_sum2：运营设备单台日产出
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> getDevicePayedByDay(Map<String, String> map);
	/**
	 * 单台月产出  pay_month:月份,   pay_sum1:单台月产出,  pay_sum2：运营设备单台月产出
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> getDevicePayedByMonth(Map<String, String> map);
	/**
	 * 日主要场景走势对比  pay_day:月份,   scene1_id:场景,  pay_sum：单台日产出
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>> getScencePayedByDay(String companyId);
	/**
	 * 月主要场景走势对比   pay_month:月份,   scene1_id:场景,  pay_sum：单台月产出
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>> getScencePayedByMonth(String companyId);
	/**
	 * 热力图    province_id:省,   ne_cnt:设备数量,  pay_sum：收入 
	 * @param hierarchy
	 * @return
	 */
	public List<Map<String, Object>> getAreaStatic1(String hierarchy);
	/**
	 * 热力图     province_id:省, city_id:市  ,ne_cnt:设备数量,  pay_sum：收入
	 * @param hierarchy
	 * @return
	 */
	public List<Map<String, Object>> getAreaStatic2(String hierarchy);
	/**
	 * 日收入
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> getCompanyIncomeByDay(
			Map<String, String> map);
	/**
	 * 月收入
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> getCompanyIncomeByMonth(
			Map<String, String> map);
	/**
	 * 按区域查询设备
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findNeInfoByArea(Map<String, String> map);
	public Integer findNeInfoByAreaCnt(Map<String, String> map);
	
//	public void deleteRelationByNeId(String id);
	/**
	 * 根据当前登陆用户查询权限内设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findDevicesByhierachy(Map<String,String> map);
	
	public void addDeviceOpreLog(Map<String,String> map);
	
	public String reActive(String ne_id);
	public List<Map<String, Object>> getCompanyNeOfflineCountagent(Map<String, Object> map);
	
	public Integer destroyNe(Map<String,String> map);
	public List<Map<String, Object>> selectSnMessage(Map<String, Object> map);
	public List<Map<String, Object>> findRentNeInfo(Map<String, String> map);
	public Integer findRentNeInfoCnt(Map<String, String> map);
	public List<Map<String, Object>> findRentStatus(Map<String, String> map);
	public List selectSncreate(Map<String, Object> map);
	public int insertRentSn(Map<String, Object> map);
	public int insertRentHisSn(Map<String, Object> map);
	public int updateRentSn(Map<String, Object> map);
	public int updateRentHisSn(Map<String, Object> map);
	public List rentNeList(Map<String, String> map);
	public int findRentNe(Map<String, String> map);
	public List<Map<String, Object>> findcomList(Map<String, String> map);
	public List<Map<String, Object>> findComNeInfo(Map<String, String> map);
	public String selectNeIdBySnNum(String ne_no);
	public List<Map<String, Object>> getDeviceWeekExpire(Map<String, String> map);
	public List<Map<String, Object>> getDeviceChart(Map<String, String> map);
	public String entrustLease(Map<String, String> leaseMap);
	public List<Map<String, Object>> findGpsNeInfo();
	public List<Map<String, Object>> findRentVosNeInfo(Map<String, String> map);
	public Integer findRentVosNeInfoCnt(Map<String, String> map);
	public List<Map<String, Object>> findRentBusNeInfo(Map<String, String> map);
	public Integer findRentBusNeInfoCnt(Map<String, String> map);
	public Integer leaseOrderJobRentWithdrawal(String sn_num);
	public void updateNeLeaseStatus(Map<String, String> map);
	public List<Map<String, Object>> getRentCompanyNeOfflineCount(String string);
	public List<Map<String, Object>> getRentCompanyNeOfflineCountagent(Map<String, Object> map);
	public List<Map<String, Object>> getRentCompanyTodayTop10(String string);
	public String offRentDeviceById(Map<String, String> leaseMap);
	public void updateLeaseNeRentWithdrawal(String neid);
	public List<Map<String, Object>> findTenantryNeInfo(Map<String, String> map);
	public Integer getDeviceWeekExpireCount(Map<String, String> map);
	public List<Map<String, Object>> getNeQRCode(Map<String, String> searchMap);
	public List<Map<String, Object>> findManagementNeInfo(
			Map<String, String> map);
	public String delSceneMainImgUrl(Map<String, String> map);
	public String delSceneFrontImgUrl(Map<String, String> map);
	public String delSceneSideImgUrl(Map<String, String> map);
	/**
	 * 设备发货
	 * @param nemap
	 * @return
	 */
	public String sendNe(Map<String, String> nemap);
	public List<Map<String, Object>> findNeByNeIds(List<String> neIdList);
	int updateRentNeStatus(Map<String, String> map);
	public List<Map<String, Object>> findLoggingSaasReportSendHistory(
			Map<String, String> map);
	public Integer findLoggingSaasReportSendHistoryCnt(Map<String, String> map);
}
