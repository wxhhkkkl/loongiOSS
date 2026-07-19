package com.plat.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IUserFavoriteDao {


	/**
	 * 搜索终端设备信息的数量
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public Integer findFavoriteBySearchCnt(Map<String, String> map);
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public List<Map<String, Object>> findFavoriteBySearch(Map<String, String> map);
	
 
	/**
	 * 搜索终端设备信息的数量
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public Integer findCarBySearchCnt(Map<String, String> map);
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> findCarBySearch(Map<String, String> map);
	
	/**
	 * 根据公司和设备号查询终端的数量
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	public Integer findNeBySearchCnt(Map<String, String> map);
	/**
	 * 根据公司和设备号查询终端
	 * @param company_id
	 * @param ne_id
	 * @return
	 */
	
	public List<Map<String, Object>> findNeBySearch(Map<String, String> map);
	
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> exportExcelFavoriteCar(Map<String, String> map);
	
	/**
	 * 搜索终端设备信息
	 * @param company_id
	 * @param car_id
	 * @return
	 */
	public List<Map<String, Object>> exportExcelFavoriteNe(Map<String, String> map);
	

	
	/**
	 * 添加
	 * @param nemap
	 * @return
	 */
	public Map<String,Object> addFavorite(Map<String, String> carmap);
	/**
	 * 修改
	 * @param nemap
	 * @return
	 */
	public Map<String,Object> updateFavorite(Map<String, String> carmap);
	/**
	 * 删除
	 * @param nemap
	 * @return
	 */
	public int deleteFavorite(Map<String, String> carmap);
	/**
	 * 添加终端
	 * @param nemap
	 * @return
	 */
	public int addCartoFavorite(Map<String, String> carmap);
	/**
	 * 解绑终端
	 * @param nemap
	 * @return
	 */
	public int deleteCarsFromFavorite(Map<String, String> carmap);
	
	
}
