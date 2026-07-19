package com.plat.dao;

import java.util.List;
import java.util.Map;

import com.plat.model.plat.CommandModel;

/**
 * @author Administrator
 *
 */
public interface ICommandDao {

	/**
	 * 查询历史命令
	 * @param ne_no
	 * @return
	 */
	public Integer findCommandHisCnt(Map<String, String> ne_no);
	/**
	 * 查询历史命令
	 * @param ne_no
	 * @return
	 */
	public List<Map<String, Object>> findCommandHis(Map<String, String> ne_no);
	/**
	 * 查询企业
	 * @param  map
	 * @return
	 */
	public List<Map<String, Object>> findCarInfo(Map<String, String> map);
	
	/**
	 * 查询历史轨迹cnt
	 * @param  map
	 * @return
	 */
	public Integer findCarStrackCnt(Map<String, String> map);
	
	/**
	 * 查询历史轨迹
	 * @param  map
	 * @return
	 */
	public List<Map<String, Object>> findCarStrack(Map<String, String> map);
	
	/**
	 * 查询历史轨迹cnt
	 * @param  map
	 * @return
	 */
	public Integer findCarYXStrackCnt(Map<String, String> map);
	
	/**
	 * 查询历史轨迹
	 * @param  map
	 * @return
	 */
	public List<Map<String, Object>> findCarYXStrack(Map<String, String> map);
	
	
	
	/**
	 * 发送命令
	 * @param cmd
	 * @return
	 */
	public int updateCommand(CommandModel cmd);
	
	/**
	 * 删除命令
	 * @param cmd
	 * @return
	 */
	public int delCommand(List<CommandModel> list);
	/**
	 * 批量发送命令
	 * @param cmd
	 * @return
	 */
	public int updateBatchCommand(CommandModel cmd);
	/**
	 * 批量发送命令
	 * @param cmd
	 * @return
	 */
	public int insertCommand(List<CommandModel> list);
	/**
	 * 
	 * 搜索历史命令cnt
	 * @param cmd
	 * @return
	 */
	public  Integer  searchCmdHisCnt(Map<String, String> cmd);
	/**
	 * 
	 * 搜索历史命令
	 * @param cmd
	 * @return
	 */
	public List<Map<String, Object>> searchCmdHis(Map<String, String> cmd);
	
	/**
	 * 
	 * 历史报告查询cnt
	 * @param cmd
	 * @return
	 */
	public  Integer  findInspectReportCnt(Map<String, String> cmd);
	/**
	 * 
	 * 历史报告查询
	 * @param cmd
	 * @return
	 */
	public List<Map<String, Object>> findInspectReport(Map<String, String> cmd);
	/**
	 * 
	 * 提供查询报告的API接口
	 * @param cmd
	 * @return
	 */
	public List<Map<String, Object>> findInspectReportForApi(
			Map<String, String> cmdmap);
	/**
	 * 
	 * 历史报告查询cnt
	 * @param cmd
	 * @return
	 */
	public  Integer  findInspectReportForApiCnt(Map<String, String> cmd);
	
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
	public List<Map<String, Object>> findSpecificReport(Map<String, String> map);
	public Integer findSpecificReportCnt(Map<String, String> map);
	public int addSpecificCus(Map<String, String> map);
	public int updSpecificCus(Map<String, String> map);
	public Map<String, Object> findHierarchyByCid(String company_id);
	public Integer findAddSpecificCnt(Map<String, String> map);
	public List<Map<String, Object>> findSalesmanRelation(Map<String, String> map);
	public Integer findSalesmanRelationCnt(Map<String, String> map);
	public List<Map<String, Object>> findRentSalesmanHis(Map<String, String> map);
	public Integer findRentSalesmanHisCnt(Map<String, String> map);
	
	
	
}
