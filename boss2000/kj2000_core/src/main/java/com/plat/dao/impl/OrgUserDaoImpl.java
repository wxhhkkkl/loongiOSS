package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.plat.dao.IOrgUserDao;

@Repository
public class OrgUserDaoImpl extends SqlSessionDaoSupport implements IOrgUserDao {

	private Logger logger = LoggerFactory.getLogger(OrgUserDaoImpl.class);
	/* (non-Javadoc)
	 * @see com.plat.dao.IOrgUserDao#loadOrgTreeByPid(java.lang.String)
	 */
	@Override
	public List<Map<String, Object>> loadOrgTreeRoot(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.loadOrgTreeRoot", map);
	}
	@Override
	public List<Map<String, Object>> loadOrgTreeByPid(String p_company_id) {
		return this.getSqlSession().selectList("orguser.loadOrgTreeByPid", p_company_id);
	}
	@Override
	public List<Map<String, Object>> findOrgByHierarchy(String  hierarchy){
		return this.getSqlSession().selectList("orguser.findOrgByHierarchy", hierarchy);
	}
	@Override
	public List<Map<String, Object>> searchCompayTree(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.searchCompayTree", map);
	}
	@Override
	public List<Map<String, Object>> loadOrgHierarchyCmpId(String company_id) {
		return this.getSqlSession().selectList("orguser.loadOrgHierarchyCmpId", company_id);
	}
	@Override
	public List<Map<String, Object>> loadOrgTreeRootByUserId(String userId) {
		return this.getSqlSession().selectList("orguser.loadOrgTreeRootByUserId", userId);
	}
	@Override
	public List<Map<String, Object>> searchOrgDeviceStatus(List<String> cplist) {
		return  this.getSqlSession().selectList("orguser.searchOrgDeviceStatus", cplist);
	}
	@Override
	public Integer findUserByOrgidCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("orguser.findUserByOrgidCnt", map);
	}
	@Override
	public List<Map<String, Object>> findUserByOrgid(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findUserByOrgid", map);
	}
	@Override
	public Integer searchUserCnt(Map<String, String> umap) {
		return this.getSqlSession().selectOne("orguser.searchUserCnt", umap);
	}
	@Override
	public List<Map<String, Object>> searchUser(Map<String, String> umap) {
		return this.getSqlSession().selectList("orguser.searchUser", umap);
	}

	@Override
	public Integer isExistUsername(String user_name) {
		return this.getSqlSession().selectOne("orguser.isExistUsername", user_name);
	}
	@Override
	public int addUserInfo(Map<String, String> usermap) {
		int rows = 0;
		try {
			rows = this.getSqlSession().insert("orguser.addUserInfo", usermap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addUserInfo  is exception," + usermap, e);
		}
		return rows;
	}

	@Override
	public int updateUserInfo(Map<String, String> usermap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("orguser.updateUserInfo", usermap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl updateUserInfo  is exception," + usermap, e);
		}
		return rows;
	}

	@Override
	public Integer findOrgByPidCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("orguser.findOrgByPidCnt",  map);
	}
	@Override
	public List<Map<String, Object>> findOrgByPid(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findOrgByPid", map);
	}
	@Override
	public Integer searchOrgInfoCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("orguser.searchOrgInfoCnt", map);
	}
	@Override
	public List<Map<String, Object>> searchOrgInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.searchOrgInfo", map);
	}

	@Override
	public int addOrgInfo(Map<String, String> orgmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("orguser.addOrgInfo", orgmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addOrgInfo  is exception," + orgmap, e);
		}
		return rows;
	}
	@Override
	public int addCompanyInfo(Map<String, String> orgmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("orguser.addCompanyInfo", orgmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addCompanyInfo  is exception," + orgmap, e);
		}
		return rows;
	}
	@Override
	public int updateOrgInfo(Map<String, String> orgmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().update("orguser.updateOrgInfo", orgmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl updateOrgInfo  is exception," + orgmap, e);
		}
		return rows;
	}

	@Override
	public Map<String, Object> callprcGetSequence(Map<String, String> nextmap) {
		return this.getSqlSession().selectOne("orguser.callprcGetSequence", nextmap);
	}

	
	@Override
	public int delCompanyById(Map<String,String> map){
			return this.getSqlSession().update("orguser.delCompanyById", map);
	}
	@Override
	public Map<String, Object> loadOrginfo(String company_id) {
		return this.getSqlSession().selectOne("orguser.loadOrginfo", company_id);
	}
	@Override
	public Integer isExistSubCompanyByPid(String company_id){
		return this.getSqlSession().selectOne("orguser.isExistSubCompanyByPid", company_id);
	}
	@Override
	public Integer countNes(Map<String,String> map){
		return  this.getSqlSession().selectOne("orguser.countNes", map);
	}
	
	@Override
	public int delUserByUId(String user_id){
		return this.getSqlSession().delete("orguser.delUserByUId", user_id);
	}
	@Override
	public Map<String, Object> searchHierarchy(Map<String, String> map) {
		return this.getSqlSession().selectOne("orguser.searchHierarchy", map);
	}
	@Override
	public List<Map<String, Object>> findRoleInfo(String user_id) {
			return this.getSqlSession().selectList("orguser.findRoleInfoadmin",user_id);
		
	}
	@Override
	public int addUserRole(Map<String, String> userrolemap) {
		int row = 0;
			try {
					row = this.getSqlSession().insert("orguser.addUserRole", userrolemap);
			} catch (Exception e) {
					logger.error("OrgUserDaoImpl addUserRole is exception", e);
			}
		return row;
	}

	@Override
	public Map<String, Object> loadUserInfo(String userId) {
		return this.getSqlSession().selectOne("orguser.loadUserInfo", userId);
	}
	@Override
	public List<Map<String, Object>> searchOrgTreeCnt(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.searchOrgTreeCnt", map);
	}
	@Override
	public String loadHeadImg(String serverName) {
		return this.getSqlSession().selectOne("orguser.loadHeadImg", serverName);
	}
	@Override
	public List<Map<String, Object>> loadOrgTree(String hierarchy) {
		return this.getSqlSession().selectList("orguser.loadOrgTree", hierarchy);
	}
	@Override
	public List<Map<String, Object>> loadEbOrgTree(String hierarchy) {
		return this.getSqlSession().selectList("orguser.loadEbOrgTree", hierarchy);
	}
	@Override
	public int delUserResourceByUId(String user_id) {
		return this.getSqlSession().delete("orguser.delUserResourceByUId", user_id);
	}

	public int updateUserRoleByUserId(Map<String, String> map) {
		return this.getSqlSession().update("orguser.updateUserRoleByUserId",map);
	}
	@Override
	public int delRoleUserByUserId(String userid) {
		return this.getSqlSession().delete("orguser.delRoleUserByUserId",userid);
	}
	@Override
	public List<Map<String, Object>> findAllUserByOrgid(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findAllUserByOrgid", map);
	}
	@Override
	public Map<String, Object> findCompanyInfo(String userId) {
		return this.getSqlSession().selectOne("orguser.loadComanpyInfo",userId);
	}

	@Override
	public Map<String, Object> findUserInfoById(String userId) {
		return this.getSqlSession().selectOne("orguser.findUserInfoById",userId);
	}
	@Override
	public List<Map<String, Object>> selectOrgis(Map<String, String> map) {
		return this.getSqlSession().selectOne("orguser.selectOrgis",  map);
	}
	@Override
	public List<Map<String, Object>> loadRuleOrgTree(Map<String,String> map) {
		return this.getSqlSession().selectList("orguser.loadRuleOrgTree",map);
	}
	@Override
	public List<Map<String, Object>> findUsersByOrg(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findUsersBySearch",map);
	}
	@Override
	public Integer findUsersByOrgCnt(Map<String, String> map) {
		return this.getSqlSession().selectOne("orguser.findUsersBySearchCnt",map);
	}
	@Override
	public String findCreatorName(String creator) {
		return this.getSqlSession().selectOne("orguser.findCreatorName",creator);
	}
	@Override
	public Map<String, Object> findPlatROleUserByUID(String userId) {
		return this.getSqlSession().selectOne("orguser.findPlatROleUserByUID",userId);
	}
	@Override
	public Map<String, Object> findUserByUID(String userId) {
		return this.getSqlSession().selectOne("orguser.findUserByUID",userId);
	}
	@Override
	public int insertUserOperLog(Map<String, String> map) {
		return this.getSqlSession().insert("orguser.insertOperLog",map);
	}
	@Override
	public Map<String, Object> findUserRole(String user_id) {
		return this.getSqlSession().selectOne("orguser.findUserRole",user_id);
	}
	@Override
	public int seachCodeInfoCnt(String p_company_id) {
		return this.getSqlSession().selectOne("orguser.seachCodeInfoCnt",p_company_id);
	}
	@Override
	public Map<String, Object> findSeachCodeByPid(String p_company_id) {
		return this.getSqlSession().selectOne("orguser.findSeachCodeByPid",p_company_id);
	}
	@Override
	public Map<String, Object> finddefaultCompany(String companyId) {
		return this.getSqlSession().selectOne("orguser.finddefaultCompany",companyId);
	}
	@Override
	public String findUserOrg(String userId) {
		return this.getSqlSession().selectOne("orguser.findUserOrg",userId);
	}
	@Override
	public List<Map<String, Object>> findRoleInfoOrg(String userId) {
		return this.getSqlSession().selectList("orguser.findRoleInfo",userId);
	}
	@Override
	public Map<String, Object> findRoleById(String roleId) {
		return this.getSqlSession().selectOne("orguser.findRoleById", roleId);
	}
	@Override
	public List<String> findAllCompanyNo() {
		return this.getSqlSession().selectList("orguser.findAllCompanyNo");
	}
	@Override
	public int searchSaaSByIdCnt(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("orguser.searchSaaSByIdCnt", map);
	}
	@Override
	public List<Map<String, Object>> searchSaaSByIdInfo(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("orguser.searchSaaSByIdInfo", map);
	}
	@Override
	public List<Map<String, Object>> loadOrgHierarchyCmpId(
			Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.loadOrgHierarchyCmpId", map);
	}
	@Override
	public List<Map<String, Object>> loadSaasInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.loadSaasInfo", map);
	}
	@Override
	public Map<String, Object> findSeachTenantByPid(String p_company_id) {
		return this.getSqlSession().selectOne("orguser.findSeachTenantByPid",p_company_id);
	}
	@Override
	public int addSaasTenant(Map<String, Object> orgmap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("orguser.addSaasTenant", orgmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addSaasTenant  is exception," + orgmap, e);
		}
		return rows;
	}
	@Override
	public int deleteSaaSById(Map<String, Object> map) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("orguser.deleteSaaSById", map);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl deleteSaaSById  is exception," + map, e);
		}
		return rows;
	}
	@Override
	public int updSaasTenant(Map<String, Object> usermap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().update("orguser.updSaasTenant", usermap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl updSaasTenant  is exception," + usermap, e);
		}
		return rows;
	}
	
	@Override
	public int updSaasTenantCompanyId(Map<String, Object> map) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().update("orguser.updSaasTenantCompanyId", map);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl updSaasTenantCompanyId  is exception," + map, e);
		}
		return rows;
	}
	@Override
	public String selectSaasIdByCompanyId(String p_company_id) {
		return this.getSqlSession().selectOne("orguser.selectSaasIdByCompanyId", p_company_id);
	}
	@Override
	public String selectRnUrlByCompanyId(String p_company_id) {
		return this.getSqlSession().selectOne("orguser.selectRnUrlByCompanyId", p_company_id);
	}
	@Override
	public int addSaasVerifyFile(Map<String, Object> orgmap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().insert("orguser.addSaasVerifyFile", orgmap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addSaasVerifyFile  is exception," + orgmap, e);
		}
		return rows;
	}
	@Override
	public int updSaasVerifyFile(Map<String, Object> usermap) {
		int rows = 0;
		 try {
			  rows = this.getSqlSession().update("orguser.updSaasVerifyFile", usermap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addOrgInfo  is exception," + usermap, e);
		}
		return rows;
	}
	@Override
	public int selectSaasFileBySaasId(String saas_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("orguser.selectSaasFileBySaasId", saas_id);
	}
	@Override
	public int delSaasVerifyFile(Map<String, Object> usermap) {
		 int rows = 0;
		 try {
			  rows = this.getSqlSession().delete("orguser.delSaasVerifyFile", usermap);
		} catch (Exception e) {
			rows = 0;
			logger.error("===========OrgUserDaoImpl addOrgInfo  is exception," + usermap, e);
		}
		return rows;
	}
	@Override
	public Map<String, Object> loadCustomerInfo(String customer_id) {
		return this.getSqlSession().selectOne("orguser.loadCustomerInfo", customer_id);
	}
	@Override
	public List<Map<String, Object>> findCompanyByCode(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findCompanyByCode", map);
	}
	@Override
	public List<Map<String, Object>> getCustomers(Map<String, String> cmap) {
		return this.getSqlSession().selectList("orguser.getCustomers", cmap);
	}
	@Override
	public Map<String, Object> findCompanyCode(String company_id) {
		return this.getSqlSession().selectOne("orguser.findCompanyCode", company_id);
	}
	
	@Override
	public Map<String, Object> findUserplatId(String company_id) {
		return this.getSqlSession().selectOne("orguser.findUserplatId", company_id);
	}
	@Override
	public List<Map<String, Object>> findCompanyInfo(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findCompanyInfo", map);
	}
	@Override
	public List<Map<String, Object>> findCompanyByName(Map<String, String> map) {
		return this.getSqlSession().selectList("orguser.findCompanyByName", map);
	}
	@Override
	public Map<String, Object> findSeachTenantById(String saasId) {
		return this.getSqlSession().selectOne("orguser.findSeachTenantById", saasId);
	}
	
	
}
