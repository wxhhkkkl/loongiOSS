package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.IBannerVideoDao;
import com.plat.model.plat.BannerPage;
import com.plat.model.plat.BannerPageCell;
@Repository
public class BannerVideoDaoImpl extends SqlSessionDaoSupport implements IBannerVideoDao {

	@Override
	public List<Map<String, Object>> findCommandPay(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findCommandPay", map);
	}

	@Override
	public Integer findCommandPayCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findCommandPayCount", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayDetail(
			Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findCommandPayDetail", map);
	}

	@Override
	public Integer findCommandPayDetailCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findCommandPayDetailCount", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayNeRelation(
			Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findCommandPayNeRelation", map);
	}

	@Override
	public Integer findCommandPayNeRelationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findCommandPayNeRelationCount", map);
	}

	@Override
	public Integer addPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addPromotionPasswd", map);
	}

//	@Override
//	public String findHierarchyByNeId(String ne_id) {
//		return this.getSqlSession().selectOne("bannerVideo.findHierarchyByNeId", ne_id);
//	}

	@Override
	public Integer addPasswdResCommand(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addPasswdResCommand", map);
	}

	@Override
	public List<String> findPromotionPasswdIdList(String create_date) {
		return this.getSqlSession().selectList("bannerVideo.findPromotionPasswdIdList", create_date);
	}

	@Override
	public Integer addPasswdResNe(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addPasswdResNe", map);
	}

	@Override
	public String getBatchNo(String passwd_id) {
		return this.getSqlSession().selectOne("bannerVideo.getBatchNo", passwd_id);
	}

	@Override
	public String findBatchNoByPasswdVal(String passwd_val) {
		return this.getSqlSession().selectOne("bannerVideo.findBatchNoByPasswdVal", passwd_val);
	}

	@Override
	public Integer addPromotionPasswdDetail(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addPromotionPasswdDetail", map);
	}

	@Override
	public Integer cancellationPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.cancellationPromotionPasswd", map);
	}

	@Override
	public Integer updatePromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.updatePromotionPasswd", map);
	}

	@Override
	public Integer daletePromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().delete("bannerVideo.daletePromotionPasswd", map);
	}

	@Override
	public Integer updatePromotionPasswdRes(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.updatePromotionPasswdRes", map);
	}

	@Override
	public List<String> getPasswdIdListByBatchNo(String batch_no) {
		return this.getSqlSession().selectList("bannerVideo.getPasswdIdListByBatchNo", batch_no);
	}

	@Override
	public Integer distributionPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.distributionPromotionPasswd", map);
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findNeByCompanyHierarchy", map);
	}

	@Override
	public Integer passwdTimeoutInvalid() {
		return this.getSqlSession().update("bannerVideo.passwdTimeoutInvalid");
	}

	@Override
	public String findTargerTypeByPasswd(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findTargerTypeByPasswd", map);
	}

	@Override
	public void updateTimeoutInvalid(Map<String, Object> map) {
		this.getSqlSession().update("bannerVideo.updateTimeoutInvalid",map);
		this.getSqlSession().update("bannerVideo.updateTimeoutInvalid",map);
	}

	@Override
	public void updatePromotionPasswdDetail(Map<String, Object> map) {
		this.getSqlSession().update("bannerVideo.updatePromotionPasswdDetail",map);
	}

	@Override
	public List<Map<String, Object>> findBannerList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("bannerVideo.findBannerList", map);
	}
	@Override
	public List<Map<String, Object>> findBannerListByNe(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("bannerVideo.findBannerListByNe", map);
	}
	

	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.findBannerListCut", map);
	}

	@Override
	public List<Map<String, Object>> findBannerRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("bannerVideo.findBannerRelation", map);
	}

	@Override
	public Integer findBannerRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.findBannerRelationCut", map);
	}
	@Override
	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("bannerVideo.findGoodsRelation", map);
	}

	@Override
	public Integer findGoodsRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.findGoodsRelationCut", map);
	}
	@Override
	public String selNeHierarchy(String idss) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.selNeHierarchy", idss);
	}
	@Override
	public String selNeId(String neno) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.selNeId", neno);
	}

	@Override
	public Integer addBannerRes(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("bannerVideo.addBannerRes", map);
	}
	@Override
	public Integer addBannerTemplateRes(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("bannerVideo.addBannerTemplateRes", map);
	}
	@Override
	public Integer addGoodsRes(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("bannerVideo.addGoodsRes", map);
	}
	@Override
	public String selComHierarchy(String company_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.selComHierarchy", company_id);
	}

	@Override
	public List<Map<String, Object>> findGoodsList(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findGoodsList", map);
	}

	@Override
	public Integer findGoodsListCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findGoodsListCut", map);
	}

	@Override
	public Integer updGoodsEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.updGoodsEnableStatus", map);
	}

	@Override
	public Integer addBannerMag(Map<String, String> map) {
		return this.getSqlSession().insert("bannerVideo.addBannerMag", map);
	}
	@Override
	public Integer addGoodsMag(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addGoodsMag", map);
	}
	@Override
	public String findByNextId(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.findByNextId", map);
	}
	@Override
	public String findByGoodsNextId(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("bannerVideo.findByGoodsNextId", map);
	}
	@Override
	public Integer updBannerMag(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.updBannerMag", map);
	}
	@Override
	public Integer updGoodsMag(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.updGoodsMag", map);
	}

	@Override
	public Integer updBannerRes(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.updBannerRes", map);
	}

	@Override
	public Integer updGoodsRes(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.updGoodsRes", map);
	}

	@Override
	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findLeaseNeByCompanyId", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findCommandPayCompanyRelation", map);
	}

	@Override
	public Integer findCommandPayCompanyRelationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findCommandPayCompanyRelationCount", map);
	}

	@Override
	public Integer updEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.updEnableStatus", map);
	}
	
	@Override
	public Integer updCommonEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.updCommonEnableStatus", map);
	}

	@Override
	public Map<String, Object> getOneBannerTemplateRes(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.getOneBannerTemplateRes", map);
	}

	@Override
	public List<Map<String, Object>> getBannerTemplatePage(
			Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.getBannerTemplatePage", map);
	}
	
	@Override
	public List<Map<String, Object>> getBannerTemplateMetric(
			Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.getBannerTemplateMetric", map);
	}
	@Override
	public List<Map<String, Object>> getBannerByTemplateMetric(
			Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.getBannerByTemplateMetric", map);
	}
	
	@Override
	public List<Map<String, Object>> findBannerTemplateList(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findBannerTemplateList", map);
	}
	@Override
	public List<Map<String, Object>> findBannerTemplate(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findBannerTemplate", map);
	}
//	@Override
//	public List<Map<String, Object>> findBannerTemplateListByNe(Map<String, String> map) {
//		// TODO Auto-generated method stub
//		return this.getSqlSession().selectList("bannerVideo.findBannerTemplateListByNe", map);
//	}
	

	@Override
	public Integer findBannerTemplateListCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findBannerTemplateListCut", map);
	}
	
	@Override
	public Integer updTemplateEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.updTemplateEnableStatus", map);
	}
	@Override
	public Integer updTemplatePageEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.updTemplatePageEnableStatus", map);
	}

	@Override
	public Integer delBannerById(Map<String, String> map) {
		return this.getSqlSession().delete("bannerVideo.delBannerById",map);
	}
	@Override
	public Integer delBannerTemplateResById(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.delBannerTemplateResById",map);
	}
	@Override
	public Integer delBannerTemplatePageById(Map<String, String> map) {
		return this.getSqlSession().delete("bannerVideo.delBannerTemplatePageById",map);
	}
	@Override
	public Integer delBannerTemplateById(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.delBannerTemplateById",map);
	}
	@Override
	public Integer delBannerTemplatePage(Map<String, String> map) {
		return this.getSqlSession().delete("bannerVideo.delBannerTemplatePage",map);
	}
	@Override
	public Integer delBannerTemplateMetric(Map<String, String> map) {
		return this.getSqlSession().delete("bannerVideo.delBannerTemplateMetric",map);
	}
	@Override
	public List<Map<String, Object>> findAllTargets() {
		return this.getSqlSession().selectList("bannerVideo.findAllTargets");
	}

	@Override
	public Integer addBannerTemplate(Map<String, Object> requestMap) {
		return this.getSqlSession().insert("bannerVideo.addBannerTemplate", requestMap);
	}
	@Override
	public Integer updateBannerTemplate(Map<String, Object> map) {
		return this.getSqlSession().update("bannerVideo.updateBannerTemplate", map);
	}
	@Override
	public Integer addBannerTemplatePage(Map<String, Object> requestMap) {
		return this.getSqlSession().insert("bannerVideo.addBannerTemplatePage", requestMap);
	}
	@Override
	public Integer addBannerTemplateMetric(Map<String, Object> requestMap) {
		return this.getSqlSession().insert("bannerVideo.addBannerTemplateMetric", requestMap);
	}
	@Override
	public Integer addBannerTemplateMetrics(List<Map<String, Object>> btMetricList) {
		return this.getSqlSession().insert("bannerVideo.addBannerTemplateMetrics", btMetricList);
	}

	@Override
	public List<BannerPage> getBannerPage(Map<String, String> tmap) {
		return this.getSqlSession().selectList("bannerVideo.getBannerPage",tmap);
	}

	@Override
	public List<BannerPageCell> findBanners(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findBanners",map);
	}
	@Override
	public List<Map<String, Object>> findBannerTemplateRes(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findBannerTemplateRes", map);
	}

	@Override
	public Integer findBannerTemplateResCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findBannerTemplateResCut", map);
	}

	@Override
	public int addBannerVideoTemplate(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addBannerVideoTemplate", map);
	}
	@Override
	public int addBannerVideoTemplatePage(Map<String, Object> map) {
		return this.getSqlSession().insert("bannerVideo.addBannerVideoTemplatePage", map);
	}

	@Override
	public Integer editBannerVideoTemplate(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.editBannerVideoTemplate",map);
	}
	
	@Override
	public Integer editBannerVideoTemplatePage(Map<String, String> map) {
		return this.getSqlSession().update("bannerVideo.editBannerVideoTemplatePage",map);
	}
	
	@Override
	public List<Map<String, Object>> findBannerTemplatePage(Map<String, String> map) {
		return this.getSqlSession().selectList("bannerVideo.findBannerTemplatePage", map);
	}

	@Override
	public Integer findBannerTemplatePageCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("bannerVideo.findBannerTemplatePageCut", map);
	}

}
