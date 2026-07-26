package com.plat.service.plat;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface ILoginRecordService {

	/**
	 * 登录记录
	 * @return
	 */
	public Map<String, String> LoginRecord(String userid);
	/**
	 * 查询用户的所有登录记录
	 * @param userid
	 * @return
	 */
	public List<Map<String, Object>> findAllReacord(String userid);
	public void LoginOutRecord(Map<String, String> map);
}
