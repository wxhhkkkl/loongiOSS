package com.plat.service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface ICarService {

	
	/**
	 * 拆卸装备
	 * @param ne_id
	 * @return
	 */
	public String dismount(String ne_id);
	/**
	 * 根据公司和设备号查询终端的数量
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	
	public Integer findCarCnt(Map<String, String> map);
	/**
	 * 根据公司和设备号查询终端
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> findCar(Map<String, String> map);
	/**
	 * 搜索终端设备信息的数量
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public Integer findCarBySearchCnt(Map<String, String> map);
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> findCarBySearch(Map<String, String> map);
	
	/**
	 * 搜索终端设备信息的数量
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public Integer findNeBySearchCnt(Map<String, String> map);
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map);
	
	
	public List<Map<String, Object>> exportExcelCar(Map<String, String> map);
	
	
	public List<Map<String, Object>> exportExcelNe(Map<String, String> map);
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> findNeCmdBySearch(Map<String, String> map);
	
	/**
	 * 添加
	 * @param nemap
	 * @return
	 */
	public Map<String, String> addCar(Map<String, String> carmap);
	/**
	 * 修改
	 * @param nemap
	 * @return
	 */
	public Map<String, String> updateCar(Map<String, String> carmap);
	/**
	 * 删除
	 * @param nemap
	 * @return
	 */
	public String deleteCar(Map<String, String> carmap);
	/**
	 * 添加终端
	 * @param nemap
	 * @return
	 */
	public String addNestoCar(Map<String, String> carmap);
	/**
	 * 解绑终端
	 * @param nemap
	 * @return
	 */
	public String deleteNesFromCar(Map<String, String> carmap);
	
	
}
