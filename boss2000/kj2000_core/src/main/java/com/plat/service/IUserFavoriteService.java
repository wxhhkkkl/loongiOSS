package com.plat.service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IUserFavoriteService {
	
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
	
	
	public List<Map<String, Object>> exportExcelFavoriteCar(Map<String, String> map);
	
	
	public List<Map<String, Object>> exportExcelFavoriteNe(Map<String, String> map);

	/**
	 * 添加
	 * @param nemap
	 * @return
	 */
	public Map<String, String> addFavorite(Map<String, String> map);
	/**
	 * 修改
	 * @param nemap
	 * @return
	 */
	public Map<String, String> updateFavorite(Map<String, String> map);
	/**
	 * 删除
	 * @param nemap
	 * @return
	 */
	public String deleteFavorite(Map<String, String> map);
	/**
	 * 添加
	 * @param nemap
	 * @return
	 */
	public String addCartoFavorite(Map<String, String> map);
	/**
	 * 解绑终端
	 * @param nemap
	 * @return
	 */
	public String deleteCarsFromFavorite(Map<String, String> map);
	
	
}
