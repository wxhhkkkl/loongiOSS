package com.plat.service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IOrgUserService {

	 /**
	  * 加载公司树（带设备在线数量）
	 * @param map
	 * @return
	 */
	public  List<Map<String, String>>  loadOrgDeviceStatus(Map<String,String> map);
	/**
	 * 搜索公司树（带设备在线数量）
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, String>>  searchOrgTreeCnt(Map<String, String> map);
	/**
	 * 搜索公司树（带设备在线数量）
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, String>>  searchOrgDeviceStatus(String companyId, String userId);
	/**
	 *公司层级
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, Object>>  loadOrgHierarchyCmpId(String companyId);
	/**
	 * 加载公司树根节点
	 * @param map
	 * @return
	 */
	public  List<Map<String, String>>  loadOrgTreeRoot(Map<String, String> map);
	/**
	 * 加载子公司
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, String>>  loadOrgTree(String companyId);
	/**
	 * 公司树搜索
	 * @param 
	 * @return
	 */
	public  List<Map<String, String>>  searchCompayTree(Map<String, String> map);
	/**
	 * 
	 * 加载公司树和设备树
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, String>>  findOrgorCarById(String companyId);
	/**
	 * 加载公司下的成员
	 * @param companyId
	 * @return
	 */
	public  Integer  findUserByOrgidCnt(Map<String, String> map);
	/**
	 * 加载公司下的成员
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, Object>>  findUserByOrgid(Map<String, String> map);
	/**
	 * 加载公司下的子公司cnt
	 * @param companyId
	 * @return
	 */
	public  Integer  findOrgByPidCnt(Map<String, String> map);
	/**
	 * 加载公司下的子公司
	 * @param companyId
	 * @return
	 */
	public  List<Map<String, Object>>  findOrgByPid(Map<String, String> map);
	
	
	/**
	 * 
	 * 用户登录名是否存在
	 * @param usermap
	 * @return
	 */
	public boolean isExistUsername(String username);
	/**
	 * 
	 * 添加用户信息
	 * @param usermap
	 * @return
	 */
	public String addUserInfo(Map<String, String> usermap);
	/**
	 * 
	 * 修改用户信息
	 * @param usermap
	 * @return
	 */
	public String updateUserInfo(Map<String, String> usermap);
	
	/**
	 * 
	 * 添加组织信息
	 * @param orgmap
	 * @return
	 */
	public String addOrgInfo(Map<String, String> orgmap);
	/**
	 * 
	 * 修改组织信息
	 * @param orgmap
	 * @return
	 */
	public String updateOrgInfo(Map<String, String> orgmap);
	/**
	 * 搜索组织Cnt
	 * @param orgmap
	 * @return
	 */
	public Integer searchOrgInfoCnt(Map<String, String> orgmap);
	/**
	 * 搜索组织
	 * @param orgmap
	 * @return
	 */
	public List<Map<String, Object>> searchOrgInfo(Map<String, String> orgmap);
	/**
	 * 删除组织
	 * @param company_id
	 * @return
	 */
	public  String delCompanyById(Map<String,String> map);
	/**
	 * 加载组织信息
	 * @return
	 */
	public Map<String, Object> loadOrginfo(String company_id);
	/**
	 * 删除用户
	 * @param user_id
	 * @return
	 */
	public String delUserByUId(Map<String,String> map);
	/**
	 * 搜索用户cnt
	 * @param umap
	 * @return
	 */
	public Integer searchUserCnt(Map<String, String> umap);
	/**
	 * 搜索用户
	 * @param umap
	 * @return
	 */
	public List<Map<String, Object>> searchUser(Map<String, String> umap);
	/**
	 * 加载组织和设备
	 * @param companyId
	 * @return
	 */
	public List<Map<String, String>> loadOrgAndNeTree(String companyId); 
	/**
	 * 加载角色信息
	 * @return
	 */
	public List<Map<String, Object>> findRoleInfo(String user_id); 
	
	/**
	 * 加载登录用户信息
	 * @return
	 */
	public Map<String, Object> loadUserInfo(String userId);
	
	/**
	 * 加载logo
	 * @param serverName
	 * @return
	 */
	public String loadHeadImg(String serverName);
	
	List<Map<String, Object>> loadOrgTree(Map<String, String> map);
	
	/**
	 * 根据orgid加载所有用户
	 * @param map
	 * @return
	 */
	List<Map<String,Object>> findAllUserByOrgid(Map<String,String> map);
	
	/**
	 * 根据userid加载组织信息
	 * @param userId
	 * @return
	 */
	Map<String,Object> findCompanyInfo(String userId);
	/**
	 * 根据userId加载用户信息
	 * @param userId
	 * @return
	 */
	Map<String,Object> findUserInfoById(String userId);
	/**
	 * 加载分润页面组织树
	 * @param map
	 * @return
	 */
	List<Map<String,String>> loadRuleOrgTree(Map<String, String> map);
	
	List<Map<String,Object>> findUsersByOrg(Map<String,String> map);
	Integer findUsersByOrgCnt(Map<String,String> map);
	Map<String,Object> findUserByUID(String userId);
	Map<String,Object> findUserRole(String user_id);
	public String addCompanyInfo(Map<String, String> orgmap);
	public int seachCodeInfoCnt(String p_company_id);
	public Map<String, Object> findSeachCodeByPid(String p_company_id);
	public Map<String, Object> finddefaultCompany(String companyId);
	public String findUserOrg(String userId);
	public List<Map<String, Object>> findRoleInfoOrg(String userId);
	public Map<String, Object> findRoleById(String roleId);
	List<Map<String, String>> loadAllOrgTree(Map<String, String> map);
	public List<String> findAllCompanyNo();
	public int searchSaaSByIdCnt(Map<String, String> map);
	public List<Map<String, Object>> searchSaaSByIdInfo(Map<String, String> map);
	public List<Map<String, Object>> loadSaasInfo(Map<String, String> map);
	public Map<String, Object> findSeachTenantByPid(String p_company_id);
	public String addSaasTenant(Map<String, Object> orgmap);
	public String deleteSaaSById(Map<String, Object> map);
	public String updSaasTenant(Map<String, Object> usermap);
	public String selectSaasIdByCompanyId(String p_company_id);
	public String addSaasVerifyFile(Map<String, Object> orgmap);
	public String updSaasVerifyFile(Map<String, Object> usermap);
	public int selectSaasFileBySaasId(String saas_id);
	public String delSaasVerifyFile(Map<String, Object> usermap);
	List<Map<String, Object>> selectOrgis(Map<String, String> map);
	public List<Map<String, Object>> findCompanyByCode(Map<String, String> codeMap);
	public List<Map<String, Object>> getCustomers(Map<String, String> cmap);
	List<Map<String, String>> loadEbOrgTree(Map<String, String> map);
	public List<Map<String, Object>> findCompanyInfo(Map<String, String> map);
	public List<Map<String, Object>> findCompanyByName(Map<String, String> map);
	public Map<String, Object> findSeachTenantById(String saasId);
	public String updSaasTenantCompanyId(Map<String, Object> param);
	public Map<String, Object> findCompanyCode(String company_id);
}
