package com.plat.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IDeviceDao {
	/**
	 * 根据公司下的
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>> findCarByCompanyId(String companyId);
	/**
	 * 根据公司下的设备命令Cnt
	 * @param companyId
	 * @return
	 */
	public Integer findCarCmdByCompanyIdCnt(Map<String, String> map);
	/**
	 * 根据公司下的设备命令
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>> findCarCmdByCompanyId(Map<String, String> map);
	/**
	 * 查询设备信息
	 * @param neId
	 * @return
	 */
	public List<Map<String, Object>> findCarByNeId(List<String> list);
	
	/**
	 * 设备查询
	 * @param neId
	 * @return
	 * @author NIUZHEN
	 */
	public Map<String, Object> findNeByNeId(String neId);
	/**
	 * 查询终端信息数量
	 * @param map
	 * @return
	 */
	public Integer findCarNeInfoCnt(Map<String, String> map );
	/**
	 * 查询终端信息
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findCarNeInfo(Map<String, String> map );
	/**
	 * 查询终端信息
	 * @param map
	 * @return
	 */
	public Integer findCarNeInfoBySearchCnt(Map<String, String> map );
	/**
	 * 查询终端信息
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findCarNeInfoBySearch(Map<String, String> map );
	/**
	 * 公司设备查询总数
	 * @param neId
	 * @return
	 */
	public Integer findNeByCompanyIdCnt(Map<String, String> map);
	/**
	 * 公司设备查询
	 * @param neId
	 * @return
	 */
	public List<Map<String, Object>> findNeByCompanyId(Map<String, String> map);
	/**
	 * 登录用户公司和子公司下的设备
	 * @param neId
	 * @return
	 */
	public List<Map<String, Object>>  findNeByCmpId(String companyId);
	
	/**
	 * 搜索设备总条数
	 * @param map
	 * @return
	 */
	public Integer searchNeInfoCnt(Map<String, String> map);
	/**
	 * 搜索设备
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> searchNeInfo(Map<String, String> map);
	
	/**
	 * 设备的添加
	 * @param nemap
	 * @return
	 */
	public int addNeInfo(Map<String, String> nemap);
	
	/**
	 * 设备修改
	 * @param nemap
	 * @return
	 */
	public int updateNeInfo(Map<String, String> nemap);
	
	/**
	 * 添加
	 * @param carmap
	 * @return
	 */
	public int addCarInfo(Map<String, String> carmap);
	/**
	 * 修改
	 * @param carmap
	 * @return
	 */
	public int updateCarInfo(Map<String, String> carmap);
	
	
	public Integer findAlarmNeCnt(Map<String, String> map);
	/**
	 * 查询报警设备
	 * @return
	 */
	public List<Map<String, Object>> findAlarmNe(Map<String, String> map);
	
	
	/**
	 * 删除终端数据neids
	 * @param neids
	 * @return
	 */
	public Map<String, String> clearHistoryData(Map<String, String> map);
	
	
	/**
	 * 删除终端根据ne_id
	 * @param ne_id
	 * @return
	 */
	public int deleteNeByNeId(String ne_id);
	
	/**
	 * 确认报警
	 * @param ne_no_list
	 * @return
	 */
	public int confirmAlarm(Map<String, Object> map);
	
	/**
	 * 查询设备状态图表
	 * @return
	 */
	public List<Map<String, Object>> findNeStatusChart();
	/**
	 * 存储过程查询设备状态图表
	 * @return
	 */
	public  Map<String, Object> prcGetCompanyNeAlarmCount(Map<String, String> map);
	
	public  Map<String, Object> setNePassword(Map<String, String> map);
	
	/**
	 * 修改终端的公司
	 * @param map
	 * @return
	 */
	public int updateNeCompanyId(Map<String, String> map);
	
	
	
	/**
	 * 批量导入设备信息
	 * @param list
	 * @return
	 */
	public int insertBatchNe(List<Map<String, String>> list);
	
	/**
	 * 清空导入表
	 * @return
	 */
	public int delImportNe();
	
	/**
	 * 调用存储过程
	 * @param map
	 * @return
	 */
	public Map<String, Object> prcImportNe(Map<String, String> map);
	
	
	/**
	 * 终端详细
	 * @param ne_no
	 * @return
	 */
	public Map<String, Object> findNeDetailByNeNo(String ne_no);

	/**
	 * 根据指定的完整SN码和权限查询设备
	 * @param map
	 * @return
	 * @author NIUZHEN
	 */
	public Map<String, Object> findNeByNeNo(Map<String, String> map);
	/**
	 * 插入售后记录
	 * @param map
	 * @return
	 */
	public int insertDeviceAfterSaleLog(Map<String, String> map);
	/**
	 * 根据id查询设备所有信息
	 * @author NIUZHEN
	 * @param ne_id
	 * @return
	 */
	public Map<String, Object> findNeDetailByNeId(String ne_id);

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
	 * 查询和资源方关联的设备Cnt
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
	 * 新增设备和资源方关联
	 * @param map
	 * @return
	 */
	public int addRelationNeAndUser(Map<String,String> map);
	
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
	public int delRelationNeAndUser(Map<String,String> map);
	/**
	 * 根据设备查询收入数据
	 * @param neId
	 * @return
	 */
	public List<Map<String,Object>> findPaySumByNeId(String neId);
	
	/**
	 * 根据组织查询离线设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findCarByCompanyIdOffline(Map<String,String> map);
	
	
	
	
	
	/**
	 * 登录日志查询
	 */
	public List<Map<String, Object>> findLogInfoSelect(Map<String, String> map);
	
	/**
	 * 设备历史套餐日志
	 * @param
	 * @return
	 */
	public List<Map<String, Object>> findLoggingHistory(Map<String, String> map);
	
	/**
	 * 设备历史套餐日志 总条数
	 */
	public Integer findLoggingHistoryCount(Map<String, String> map);
	
	/**
	 *历时流转日志
	 */
	public List<Map<String, Object>> findLogCirculationInfo(Map<String, String> map);
	List<Map<String, Object>> findLogOnlineInfo(Map<String, String> map);
	
	
	/**
	 * 登录日志查询 总条数
	 */
	public Integer findLogInfoSelectCnt(Map<String, String> map);
	
	/**
	 * 历史在线状态 总条数
	 */
	public Integer findLogOnlineInfoCnt(Map<String, String> map);
	
	
	/**
	 * 历时流转日志 总条数
	 */
	public Integer findLogCirculationInfoCnt(Map<String, String> map);
	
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
	public List<Map<String, Object>> getCompanyStaticInfo(String companyId);
	
	/**
	 * 设备状态占比  ne_offline_count:离线数量, total_ne_online_count:在线数量
	 * @param hierarchy
	 * @return
	 */
	public List<Map<String, Object>> getCompanyNeOfflineCount(String hierarchy);
	
	/**
	 * 今日top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> getCompanyTodayTop10(String hierarchy);
	
	/**
	 * 本月top10 device_name:别名, pay_sum:支付金额,inspect_count：检测数
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> getCompanyTomonthTop10(String hierarchy);
	
	/**
	 * 获取每天检测数据  inspect_count:检测数量, pay_count:支付数量,trans：转换率
	 * @param companyId
	 * @return
	 */
	public List<Map<String, Object>> getCompanyInspectDataByDay(String companyId);
	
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
	//indexPage（end）-=-=-=-=-=--=0-0-0--=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
	/**
	 * 删除一个资源方的所有设备关联
	 * @param userId
	 * @return
	 */
	public int delRelationNeAndUserByUserId(Integer userId);
	/**
	 * 根据user_id查询资源方和设备关联
	 * @param user_id
	 * @return
	 */
	public List<Map<String,Object>> findRelationByUserId(String user_id);
	
	/**
	 * 分销，退货
	 * @param map
	 * @return
	 */
	public Integer updateNeReverse(Map<String,String> map);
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
	/**
	 * 根据设备id解除设备资源方关系
	 * @param id
	 * @return
	 */
	public Integer deleteRelationByNeId(Map<String,String> map);
	/**
	 * 查询当前登陆用户权限下的设备
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findDevicesByhierachy(Map<String,String> map);
	public int activeNeStatus(Map<String, String> nemap);
	
	public void addDeviceOpreLog(Map<String,String> map);
	
	public Integer reActive(String ne_id);
	public List<Map<String, Object>> getCompanyNeOfflineCountagent(Map<String, Object> map);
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
	public List<Map<String, String>> selectRentById(Map<String, String> rentlog);
	public int insertRentHis(Map<String, String> rentMap);
	public int deleteRentById(List<String> rentIdList);
	public int deleteRentInfo(Map<String, String> map);
	public int findRentByNeId(Map<String, String> rent);
	public List<Map<String, Object>> findComHirById(Map<String, String> compmap);
	public Integer delUserNeForReturn(Map<String,String> map);
	public Integer delUserNeForRevers(Map<String,String> map);
	public List<Map<String, Object>> findComNeInfo(Map<String, String> map);
	public String selectNeIdBySnNum(String ne_no);
	public List<Map<String, Object>> getDeviceWeekExpire(Map<String, String> map);
	public List<Map<String, Object>> getDeviceChart(Map<String, String> map);
	public int entrustLease(Map<String, String> leaseMap);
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
	public int offRentDeviceById(Map<String, String> leaseMap);
	public void updateLeaseNeRentWithdrawal(String neid);
	public List<Map<String, Object>> findTenantryNeInfo(Map<String, String> map);
	public Integer getDeviceWeekExpireCount(Map<String, String> map);
	public List<Map<String, Object>> getNeQRCode(Map<String, String> map);
	public List<Map<String, Object>> findManagementNeInfo(
			Map<String, String> map);
	public int delSceneMainImgUrl(Map<String, String> map);
	public int delSceneFrontImgUrl(Map<String, String> map);
	public int delSceneSideImgUrl(Map<String, String> map);
	/**
	 * 设备发货
	 * @param nemap
	 * @return
	 */
	public int sendNe(Map<String, String> nemap);
	public List<Map<String, Object>> findNeByNeIds(List<String> neIdList);
	public int updateRentNeStatus(Map<String, String> map);
	public List<Map<String, Object>> findLoggingSaasReportSendHistory(
			Map<String, String> map);
	public Integer findLoggingSaasReportSendHistoryCnt(Map<String, String> map);
	
}
