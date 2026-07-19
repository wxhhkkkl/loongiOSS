package com.plat.service;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.CommandModel;

/**
 * @author Administrator
 *
 */
public interface ICommandService {

	/**
	 * 历史命令查询
	 * @param ne_id
	 * @param company_id
	 * @return
	 */
	public Integer findCommandHisCnt(Map<String, String> cmdmap);
	/**
	 * 历史命令查询
	 * @param ne_id
	 * @param company_id
	 * @return
	 */
	public List<Map<String, Object>> findCommandHis(Map<String, String> cmdmap);
	/**
	 * 公司下的终端
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findCarInfo(Map<String, String> map);
	/**
	 * 历史轨迹查询cnt
	 * @param map
	 * @return
	 */
	public Integer findCarStrackCnt(Map<String, String> map);
	
	/**
	 * 历史轨迹查询
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findCarYXStrack(Map<String, String> map);
	
	/**
	 * 历史轨迹查询cnt
	 * @param map
	 * @return
	 */
	public Integer findCarYXStrackCnt(Map<String, String> map);
	
	/**
	 * 历史轨迹查询
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findCarStrack(Map<String, String> map);
	
	
	/**
	 * 下发命令
	 * @return
	 */
	public String updateCommand(CommandModel cmd);
	/**
	 * 下发命令
	 * @return
	 */
	public String insertCommand(CommandModel cmd);
	
	/**
	 * 批量下发命令
	 * @param cmd
	 * @return
	 */
	public String updateBatchCommand(CommandModel cmd);

	
	/**
	 * 搜索历史命令cnt
	 * @param cmdmap
	 * @return
	 */
	public Integer searchCmdHisCnt(Map<String, String> cmdmap);
	/**
	 * 搜索历史命令
	 * @param cmdmap
	 * @return
	 */
	public List<Map<String, Object>> searchCmdHis(Map<String, String> cmdmap);
	
	/**
	 * 历史报告查询
	 * @param cmdmap
	 * @return
	 */
	public List<Map<String, Object>> findInspectReport(Map<String, String> cmdmap);
	
	/**
	 * 历史报告查询cnt
	 * @param cmdmap
	 * @return
	 */
	public Integer findInspectReportCnt(Map<String, String> cmdmap);
	
	/**
	 * 检测客户管理
	 * @param cmdmap
	 * @return
	 */
	public List<Map<String, Object>> findCustomerManagement(Map<String, String> cmdmap);
	
	/**
	 * 检测客户管理cnt
	 * @param cmdmap
	 * @return
	 */
	public Integer findCustomerManagementCnt(Map<String, String> cmdmap);
	/**
	 * 查询报告
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findSpecificReport(Map<String, String> map);
	
	public Integer findSpecificReportCnt(Map<String, String> map);
	/**
	 * 提供可查询报告信息的API接口
	 * @param map
	 * @return
	 */
	public List<Map<String, Object>> findInspectReportForApi(Map<String, String> map);
	public Integer findInspectReportForApiCnt(Map<String, String> map);
	public String addSpecificCus(Map<String, String> map);
	public String updSpecificCus(Map<String, String> map);
	public Map<String, Object> findHierarchyByCid(String company_id);
	public Integer findAddSpecificCnt(Map<String, String> map);
	public List<Map<String, Object>> findSalesmanRelation(Map<String, String> map);
	public Integer findSalesmanRelationCnt(Map<String, String> map);
	public List<Map<String, Object>> findRentSalesmanHis(Map<String, String> map);
	public Integer findRentSalesmanHisCnt(Map<String, String> map);
	
}
