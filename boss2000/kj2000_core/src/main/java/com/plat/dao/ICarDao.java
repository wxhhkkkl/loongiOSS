package com.plat.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface ICarDao {

	/**
	 * 装备拆卸
	 * @param ne_id
	 * @return
	 */
	public int dismount(String ne_id);
	/**
	 * 修改稿终端状态
	 * @param ne_id
	 * @return
	 */
	public int updateDeviceStatus(String ne_id);
	
	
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
	 * @param car_id
	 * @return
	 */
	public Integer findNeBySearchCnt(Map<String, String> map);
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map);
	
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> exportExcelCar(Map<String, String> map);
	
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> exportExcelNe(Map<String, String> map);
	
	
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> findNeCmdBySearch(Map<String, String> map);
	
	
	/**
	 * 添加
	 * @param nemap
	 * @return
	 */
	public Map<String,Object> addCar(Map<String, String> carmap);
	/**
	 * 修改
	 * @param nemap
	 * @return
	 */
	public Map<String,Object> updateCar(Map<String, String> carmap);
	/**
	 * 删除
	 * @param nemap
	 * @return
	 */
	public int deleteCar(Map<String, String> carmap);
	/**
	 * 添加终端
	 * @param nemap
	 * @return
	 */
	public int addNestoCar(Map<String, String> carmap);
	/**
	 * 解绑终端
	 * @param nemap
	 * @return
	 */
	public int deleteNesFromCar(Map<String, String> carmap);
	
}
