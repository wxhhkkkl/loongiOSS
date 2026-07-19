package com.plat.dao;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 *
 */
public interface IOrgUserDao {

	/**
	 * 加载树根节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> loadOrgTreeRoot(Map<String, String> map);
	/**
	 * 加载父节点的所有的子节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> loadOrgTreeByPid(String  p_company_id);
	/**
	 * 查询公司
	 * @param hierarchy
	 * @return
	 */
	public  List<Map<String, Object>> findOrgByHierarchy(String  hierarchy);
	/**
	 * 搜索公司树节点(带设备数量)
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> searchOrgTreeCnt(Map<String, String>  map);
	/**
	 * 搜索公司树节点
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> searchCompayTree(Map<String, String>  map);
	/**
	 * 加载公司层级
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> loadOrgHierarchyCmpId(String  company_id);
	/**
	 * 加载用户的公司
	 * @param userId
	 * @return
	 */
	public  List<Map<String, Object>> loadOrgTreeRootByUserId(String  userId);
	/**
	 * 搜索加载用户的公司
	 * @param userId
	 * @return
	 */
	public  List<Map<String, Object>> searchOrgDeviceStatus(List<String> cplist);
	/**
	 * 加载组织下的用户cnt
	 * @param p_company_id
	 * @return
	 */
	public  Integer findUserByOrgidCnt(Map<String, String> map);
	/**
	 * 加载组织下的用户
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> findUserByOrgid(Map<String, String> map);
	/**
	 * 加载组织下的子公司cnt
	 * @param p_company_id
	 * @return
	 */
	public  Integer findOrgByPidCnt(Map<String, String> map);
	
	/**
	 * 加载组织下的子公司
	 * @param p_company_id
	 * @return
	 */
	public  List<Map<String, Object>> findOrgByPid(Map<String, String> map);
	
	
	/**
	 * 是否存在
	 * @param usermap
	 * @return
	 */
	public Integer isExistUsername(String user_id) ;
	/**
	 * 添加用户信息
	 * @param usermap
	 * @return
	 */
	public int addUserInfo(Map<String, String> usermap) ;
	/**
	 * 添加用户角色信息
	 * @param usermap
	 * @return
	 */
	public int addUserRole(Map<String, String> userrolemap) ;
	/**
	 * 修改用户信息
	 * @param usermap
	 * @return
	 */
	public int updateUserInfo(Map<String, String> usermap) ;
	
	/**
	 * 生成唯一序列
	 * @param seqmap
	 * @return
	 */
	public Map<String, Object> callprcGetSequence(Map<String, String> nextmapsss);
	/**
	 * 添加组织信息
	 * @param usermap
	 * @return
	 */
	public int addOrgInfo(Map<String, String> orgmap) ;
	/**
	 * 修改组织信息
	 * @param usermap
	 * @return
	 */
	public int updateOrgInfo(Map<String, String> orgmap) ;
	/**
	 * 查询组织信息cnt
	 * @return
	 */
	public  Integer searchOrgInfoCnt(Map<String, String> map);
	/**
	 * 查询组织信息
	 * @return
	 */
	public List<Map<String, Object>> searchOrgInfo(Map<String, String> map);
	/**
	 * 删除公司
	 * @param company_id
	 * @return
	 */
	public int delCompanyById(Map<String,String> map);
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
	public int delUserByUId(String user_id);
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
	 * 是否存在子组织
	 * @param company_id
	 * @return
	 */
	public Integer  isExistSubCompanyByPid(String company_id);
	/**
	 * 计算设备数量
	 * @param map
	 * @return
	 */
	public Integer countNes(Map<String, String> map);
	
	/**
	 * 搜索公司层级
	 * @param map
	 * @return
	 */
	public  Map<String, Object> searchHierarchy(Map<String, String> map);
	
	/**
	 * 加载角色信息
	 * @return
	 */
	public List<Map<String, Object>> findRoleInfo(String user_id);
	/**
	 * 加载角色信息
	 * @return
	 */
	public Map<String, Object> loadUserInfo(String userId);
	
	/**
	 * @param serverName
	 * @return
	 */
	public String loadHeadImg(String serverName);
	/**
	 * 全加载组织树
	 * @param map
	 * @return
	 * @author NIUZHEN
	 */
	public List<Map<String, Object>> loadOrgTree(String hierarchy);

	public int delUserResourceByUId(String user_id);

	/**
	 * 根据userid更新用户角色关系
	 * @param map
	 * @return
	 */
	public int updateUserRoleByUserId(Map<String,String> map);
	
	/**
	 * 根据userId删除用户角色关系
	 * @param userid
	 * @return
	 */
	public int delRoleUserByUserId(String userid);
	
	/**
	 * 根据orgid查询所有用户，不分页
	 * @param map
	 * @return
	 */
	public List<Map<String,Object>> findAllUserByOrgid(Map<String,String> map);
	
	/**
	 * 根据userid查询组织信息
	 * @param userId
	 * @return
	 */
	public Map<String,Object> findCompanyInfo(String userId);
	/**
	 * 根据userId查询用户信息
	 * @param userId
	 * @return
	 */
	public Map<String,Object> findUserInfoById(String userId);
	
	public List<Map<String,Object>> loadRuleOrgTree(Map<String,String> map);
	
	public List<Map<String,Object>> findUsersByOrg(Map<String,String> map);
	public Integer findUsersByOrgCnt(Map<String,String> map);
	
	public String findCreatorName(String creator);
	public Map<String,Object> findPlatROleUserByUID(String userId);
	public Map<String,Object> findUserByUID(String userId);
	public int insertUserOperLog(Map<String,String> map);
	public Map<String,Object> findUserRole(String user_id);
	public int addCompanyInfo(Map<String, String> orgmap);
	public int seachCodeInfoCnt(String p_company_id);
	public Map<String, Object> findSeachCodeByPid(String p_company_id);
	public Map<String, Object> finddefaultCompany(String companyId);
	public String findUserOrg(String userId);
	public List<Map<String, Object>> findRoleInfoOrg(String userId);
	public Map<String, Object> findRoleById(String roleId);
	public List<String> findAllCompanyNo();
	public int searchSaaSByIdCnt(Map<String, String> map);
	public List<Map<String, Object>> searchSaaSByIdInfo(Map<String, String> map);
	public List<Map<String, Object>> loadOrgHierarchyCmpId(
			Map<String, String> map);
	public List<Map<String, Object>> loadSaasInfo(Map<String, String> map);
	public Map<String, Object> findSeachTenantByPid(String p_company_id);
	public int addSaasTenant(Map<String, Object> orgmap);
	public int deleteSaaSById(Map<String, Object> map);
	public int updSaasTenant(Map<String, Object> usermap);
	public String selectSaasIdByCompanyId(String p_company_id);
	public String selectRnUrlByCompanyId(String p_company_id);//获取私有化部署智慧药师域名地址
	public int addSaasVerifyFile(Map<String, Object> orgmap);
	public int updSaasVerifyFile(Map<String, Object> usermap);
	public int selectSaasFileBySaasId(String saas_id);
	public int delSaasVerifyFile(Map<String, Object> usermap);
	List<Map<String, Object>> selectOrgis(Map<String, String> map);
	public Map<String, Object> loadCustomerInfo(String customer_id);
	public List<Map<String, Object>> findCompanyByCode(Map<String, String> map);
	public List<Map<String, Object>> getCustomers(Map<String, String> cmap);
	public Map<String, Object> findUserplatId(String company_id);
	public List<Map<String, Object>> loadEbOrgTree(String string);
	public List<Map<String, Object>> findCompanyInfo(Map<String, String> map);
	public List<Map<String, Object>> findCompanyByName(Map<String, String> map);
	public Map<String, Object> findSeachTenantById(String saasId);
	public int updSaasTenantCompanyId(Map<String, Object> usermap);
	public Map<String, Object> findCompanyCode(String company_id);
}
