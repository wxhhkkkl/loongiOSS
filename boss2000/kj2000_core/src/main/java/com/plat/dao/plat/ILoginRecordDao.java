package com.plat.dao.plat;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface ILoginRecordDao {

	/**
	 * @param userid
	 * @return
	 */
	public Map<String, Object> findLoginRecord(String userid); 
	
	/**
	 * @param userid
	 * @return
	 */
	public Map<String, Object> findLoginRecordByUserIdAndCnt(Map<String,String> map); 
	
	/**
	 * 添加登录记录
	 * @param recordmap
	 * @return
	 */
	public int insertLoginRecord(Map<String, String> recordmap);
	
	/**
	 * 查询用户的全部记录
	 * @param userid
	 * @return
	 */
	public List<Map<String, Object>> findAllReacord(String userid);

	public int updateLoginRecord(Map<String, String> map);
}
