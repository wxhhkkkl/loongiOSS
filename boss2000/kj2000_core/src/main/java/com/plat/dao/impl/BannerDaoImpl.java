package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IBannerDao;
import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;
@Repository
public class BannerDaoImpl extends SqlSessionDaoSupport implements IBannerDao {

	@Override
	public List<Map<String, Object>> findCommandPay(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findCommandPay", map);
	}

	@Override
	public Integer findCommandPayCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findCommandPayCount", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayDetail(
			Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findCommandPayDetail", map);
	}

	@Override
	public Integer findCommandPayDetailCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findCommandPayDetailCount", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayNeRelation(
			Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findCommandPayNeRelation", map);
	}

	@Override
	public Integer findCommandPayNeRelationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findCommandPayNeRelationCount", map);
	}

	@Override
	public Integer addPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().insert("banner.addPromotionPasswd", map);
	}

//	@Override
//	public String findHierarchyByNeId(String ne_id) {
//		return this.getSqlSession().selectOne("banner.findHierarchyByNeId", ne_id);
//	}

	@Override
	public Integer addPasswdResCommand(Map<String, Object> map) {
		return this.getSqlSession().insert("banner.addPasswdResCommand", map);
	}

	@Override
	public List<String> findPromotionPasswdIdList(String create_date) {
		return this.getSqlSession().selectList("banner.findPromotionPasswdIdList", create_date);
	}

	@Override
	public Integer addPasswdResNe(Map<String, Object> map) {
		return this.getSqlSession().insert("banner.addPasswdResNe", map);
	}

	@Override
	public String getBatchNo(String passwd_id) {
		return this.getSqlSession().selectOne("banner.getBatchNo", passwd_id);
	}

	@Override
	public String findBatchNoByPasswdVal(String passwd_val) {
		return this.getSqlSession().selectOne("banner.findBatchNoByPasswdVal", passwd_val);
	}

	@Override
	public Integer addPromotionPasswdDetail(Map<String, Object> map) {
		return this.getSqlSession().insert("banner.addPromotionPasswdDetail", map);
	}

	@Override
	public Integer cancellationPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("banner.cancellationPromotionPasswd", map);
	}

	@Override
	public Integer updatePromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updatePromotionPasswd", map);
	}

	@Override
	public Integer daletePromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().delete("banner.daletePromotionPasswd", map);
	}

	@Override
	public Integer updatePromotionPasswdRes(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updatePromotionPasswdRes", map);
	}

	@Override
	public List<String> getPasswdIdListByBatchNo(String batch_no) {
		return this.getSqlSession().selectList("banner.getPasswdIdListByBatchNo", batch_no);
	}

	@Override
	public Integer distributionPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("banner.distributionPromotionPasswd", map);
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findNeByCompanyHierarchy", map);
	}

	@Override
	public Integer passwdTimeoutInvalid() {
		return this.getSqlSession().update("banner.passwdTimeoutInvalid");
	}

	@Override
	public String findTargerTypeByPasswd(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findTargerTypeByPasswd", map);
	}

	@Override
	public void updateTimeoutInvalid(Map<String, Object> map) {
		this.getSqlSession().update("banner.updateTimeoutInvalid",map);
		this.getSqlSession().update("banner.updateTimeoutInvalid",map);
	}

	@Override
	public void updatePromotionPasswdDetail(Map<String, Object> map) {
		this.getSqlSession().update("banner.updatePromotionPasswdDetail",map);
	}

	@Override
	public List<Map<String, Object>> findBannerList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("banner.findBannerList", map);
	}
	@Override
	public List<Map<String, Object>> findBannerListByNe(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("banner.findBannerListByNe", map);
	}
	

	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.findBannerListCut", map);
	}

	@Override
	public List<Map<String, Object>> findBannerRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("banner.findBannerRelation", map);
	}

	@Override
	public Integer findBannerRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.findBannerRelationCut", map);
	}
	@Override
	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("banner.findGoodsRelation", map);
	}

	@Override
	public Integer findGoodsRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.findGoodsRelationCut", map);
	}
	@Override
	public String selNeHierarchy(String idss) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.selNeHierarchy", idss);
	}
	@Override
	public String selNeId(String neno) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.selNeId", neno);
	}

	@Override
	public Integer addBannerRes(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("banner.addBannerRes", map);
	}
	@Override
	public Integer addBannerTemplateRes(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("banner.addBannerTemplateRes", map);
	}
	@Override
	public Integer addGoodsRes(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("banner.addGoodsRes", map);
	}
	@Override
	public String selComHierarchy(String company_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.selComHierarchy", company_id);
	}

	@Override
	public List<Map<String, Object>> findGoodsList(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findGoodsList", map);
	}

	@Override
	public Integer findGoodsListCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findGoodsListCut", map);
	}

	@Override
	public Integer updGoodsEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("banner.updGoodsEnableStatus", map);
	}

	@Override
	public Integer addBannerMag(Map<String, String> map) {
		return this.getSqlSession().insert("banner.addBannerMag", map);
	}
	@Override
	public Integer addGoodsMag(Map<String, Object> map) {
		return this.getSqlSession().insert("banner.addGoodsMag", map);
	}
	@Override
	public String findByNextId(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.findByNextId", map);
	}
	@Override
	public String findByGoodsNextId(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("banner.findByGoodsNextId", map);
	}
	@Override
	public Integer updBannerMag(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updBannerMag", map);
	}
	@Override
	public Integer updGoodsMag(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updGoodsMag", map);
	}

	@Override
	public Integer updBannerRes(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updBannerRes", map);
	}

	@Override
	public Integer updGoodsRes(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updGoodsRes", map);
	}

	@Override
	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findLeaseNeByCompanyId", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findCommandPayCompanyRelation", map);
	}

	@Override
	public Integer findCommandPayCompanyRelationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findCommandPayCompanyRelationCount", map);
	}

	@Override
	public Integer updEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("banner.updEnableStatus", map);
	}
	
	@Override
	public Integer updCommonEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("banner.updCommonEnableStatus", map);
	}

	@Override
	public Map<String, Object> getOneBannerTemplateRes(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.getOneBannerTemplateRes", map);
	}

	@Override
	public List<Map<String, Object>> getBannerTemplatePage(
			Map<String, String> map) {
		return this.getSqlSession().selectList("banner.getBannerTemplatePage", map);
	}
	
	@Override
	public List<Map<String, Object>> getBannerTemplateMetric(
			Map<String, String> map) {
		return this.getSqlSession().selectList("banner.getBannerTemplateMetric", map);
	}
	@Override
	public List<Map<String, Object>> getBannerByTemplateMetric(
			Map<String, String> map) {
		return this.getSqlSession().selectList("banner.getBannerByTemplateMetric", map);
	}
	
	@Override
	public List<Map<String, Object>> findBannerTemplateList(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findBannerTemplateList", map);
	}
	@Override
	public List<Map<String, Object>> findBannerTemplate(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findBannerTemplate", map);
	}
//	@Override
//	public List<Map<String, Object>> findBannerTemplateListByNe(Map<String, String> map) {
//		// TODO Auto-generated method stub
//		return this.getSqlSession().selectList("banner.findBannerTemplateListByNe", map);
//	}
	

	@Override
	public Integer findBannerTemplateListCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findBannerTemplateListCut", map);
	}
	
	@Override
	public Integer updTemplateEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("banner.updTemplateEnableStatus", map);
	}

	@Override
	public Integer delBannerById(Map<String, String> map) {
		return this.getSqlSession().delete("banner.delBannerById",map);
	}
	@Override
	public Integer delBannerTemplateResById(Map<String, String> map) {
		return this.getSqlSession().update("banner.delBannerTemplateResById",map);
	}
	@Override
	public Integer delBannerTemplateById(Map<String, String> map) {
		return this.getSqlSession().update("banner.delBannerTemplateById",map);
	}
	@Override
	public Integer delBannerTemplatePage(Map<String, String> map) {
		return this.getSqlSession().delete("banner.delBannerTemplatePage",map);
	}
	@Override
	public Integer delBannerTemplateMetric(Map<String, String> map) {
		return this.getSqlSession().delete("banner.delBannerTemplateMetric",map);
	}
	@Override
	public List<Map<String, Object>> findAllTargets() {
		return this.getSqlSession().selectList("banner.findAllTargets");
	}

	@Override
	public Integer addBannerTemplate(Map<String, Object> requestMap) {
		return this.getSqlSession().insert("banner.addBannerTemplate", requestMap);
	}
	@Override
	public Integer updateBannerTemplate(Map<String, Object> map) {
		return this.getSqlSession().update("banner.updateBannerTemplate", map);
	}
	@Override
	public Integer addBannerTemplatePage(Map<String, Object> requestMap) {
		return this.getSqlSession().insert("banner.addBannerTemplatePage", requestMap);
	}
	@Override
	public Integer addBannerTemplateMetric(Map<String, Object> requestMap) {
		return this.getSqlSession().insert("banner.addBannerTemplateMetric", requestMap);
	}
	@Override
	public Integer addBannerTemplateMetrics(List<Map<String, Object>> btMetricList) {
		return this.getSqlSession().insert("banner.addBannerTemplateMetrics", btMetricList);
	}

	@Override
	public List<BannerPage> getBannerPage(Map<String, String> tmap) {
		return this.getSqlSession().selectList("banner.getBannerPage",tmap);
	}

	@Override
	public List<BannerPageCell> findBanners(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findBanners",map);
	}
	@Override
	public List<Map<String, Object>> findBannerTemplateRes(Map<String, String> map) {
		return this.getSqlSession().selectList("banner.findBannerTemplateRes", map);
	}

	@Override
	public Integer findBannerTemplateResCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("banner.findBannerTemplateResCut", map);
	}
	
	
	
}
