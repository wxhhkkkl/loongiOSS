package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.InsureCommandPayDao;
@Repository
public class InsureCommandPayDaoImpl extends SqlSessionDaoSupport implements InsureCommandPayDao {

	@Override
	public List<Map<String, Object>> findCommandPay(Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findCommandPay", map);
	}

	@Override
	public Integer findCommandPayCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("insureCommandPay.findCommandPayCount", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayDetail(
			Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findCommandPayDetail", map);
	}

	@Override
	public Integer findCommandPayDetailCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("insureCommandPay.findCommandPayDetailCount", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayNeRelation(
			Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findCommandPayNeRelation", map);
	}

	@Override
	public Integer findCommandPayNeRelationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("insureCommandPay.findCommandPayNeRelationCount", map);
	}

	@Override
	public Integer addPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().insert("insureCommandPay.addPromotionPasswd", map);
	}

//	@Override
//	public String findHierarchyByNeId(String ne_id) {
//		return this.getSqlSession().selectOne("insureCommandPay.findHierarchyByNeId", ne_id);
//	}

	@Override
	public Integer addPasswdResCommand(Map<String, Object> map) {
		return this.getSqlSession().insert("insureCommandPay.addPasswdResCommand", map);
	}

	@Override
	public List<String> findPromotionPasswdIdList(String create_date) {
		return this.getSqlSession().selectList("insureCommandPay.findPromotionPasswdIdList", create_date);
	}

	@Override
	public Integer addPasswdResNe(Map<String, Object> map) {
		return this.getSqlSession().insert("insureCommandPay.addPasswdResNe", map);
	}

	@Override
	public String getBatchNo(String passwd_id) {
		return this.getSqlSession().selectOne("insureCommandPay.getBatchNo", passwd_id);
	}

	@Override
	public String findBatchNoByPasswdVal(String passwd_val) {
		return this.getSqlSession().selectOne("insureCommandPay.findBatchNoByPasswdVal", passwd_val);
	}

	@Override
	public Integer addPromotionPasswdDetail(Map<String, Object> map) {
		return this.getSqlSession().insert("insureCommandPay.addPromotionPasswdDetail", map);
	}

	@Override
	public Integer cancellationPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.cancellationPromotionPasswd", map);
	}

	@Override
	public Integer updatePromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.updatePromotionPasswd", map);
	}

	@Override
	public Integer daletePromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().delete("insureCommandPay.daletePromotionPasswd", map);
	}

	@Override
	public Integer updatePromotionPasswdRes(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.updatePromotionPasswdRes", map);
	}

	@Override
	public List<String> getPasswdIdListByBatchNo(String batch_no) {
		return this.getSqlSession().selectList("insureCommandPay.getPasswdIdListByBatchNo", batch_no);
	}

	@Override
	public Integer distributionPromotionPasswd(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.distributionPromotionPasswd", map);
	}

	@Override
	public List<Map<String, Object>> findNeByCompanyHierarchy(Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findNeByCompanyHierarchy", map);
	}

	@Override
	public Integer passwdTimeoutInvalid() {
		return this.getSqlSession().update("insureCommandPay.passwdTimeoutInvalid");
	}

	@Override
	public String findTargerTypeByPasswd(Map<String, String> map) {
		return this.getSqlSession().selectOne("insureCommandPay.findTargerTypeByPasswd", map);
	}

	@Override
	public void updateTimeoutInvalid(Map<String, Object> map) {
		this.getSqlSession().update("insureCommandPay.updateTimeoutInvalid",map);
		this.getSqlSession().update("insureCommandPay.updateTimeoutInvalid",map);
	}

	@Override
	public void updatePromotionPasswdDetail(Map<String, Object> map) {
		this.getSqlSession().update("insureCommandPay.updatePromotionPasswdDetail",map);
	}

	@Override
	public List<Map<String, Object>> findBannerList(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("insureCommandPay.findBannerList", map);
	}

	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.findBannerListCut", map);
	}

	@Override
	public List<Map<String, Object>> findBannerRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("insureCommandPay.findBannerRelation", map);
	}

	@Override
	public Integer findBannerRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.findBannerRelationCut", map);
	}
	@Override
	public List<Map<String, Object>> findGoodsRelation(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("insureCommandPay.findGoodsRelation", map);
	}

	@Override
	public Integer findGoodsRelationCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.findGoodsRelationCut", map);
	}
	@Override
	public String selNeHierarchy(String idss) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.selNeHierarchy", idss);
	}
	@Override
	public String selNeId(String neno) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.selNeId", neno);
	}

	@Override
	public Integer addBannerRes(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("insureCommandPay.addBannerRes", map);
	}
	@Override
	public Integer addGoodsRes(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().insert("insureCommandPay.addGoodsRes", map);
	}
	@Override
	public String selComHierarchy(String company_id) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.selComHierarchy", company_id);
	}

	@Override
	public List<Map<String, Object>> findGoodsList(Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findGoodsList", map);
	}

	@Override
	public Integer findGoodsListCut(Map<String, String> map) {
		return this.getSqlSession().selectOne("insureCommandPay.findGoodsListCut", map);
	}

	@Override
	public Integer updGoodsEnableStatus(Map<String, String> map) {
		return this.getSqlSession().update("insureCommandPay.updGoodsEnableStatus", map);
	}

	@Override
	public Integer addBannerMag(Map<String, Object> map) {
		return this.getSqlSession().insert("insureCommandPay.addBannerMag", map);
	}
	@Override
	public Integer addGoodsMag(Map<String, Object> map) {
		return this.getSqlSession().insert("insureCommandPay.addGoodsMag", map);
	}
	@Override
	public String findByNextId(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.findByNextId", map);
	}
	@Override
	public String findByGoodsNextId(Map<String, Object> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.findByGoodsNextId", map);
	}
	@Override
	public Integer updBannerMag(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.updBannerMag", map);
	}
	@Override
	public Integer updGoodsMag(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.updGoodsMag", map);
	}

	@Override
	public Integer updBannerRes(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.updBannerRes", map);
	}

	@Override
	public Integer updGoodsRes(Map<String, Object> map) {
		return this.getSqlSession().update("insureCommandPay.updGoodsRes", map);
	}

	@Override
	public List<Map<String, Object>> findLeaseNeByCompanyId(Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findLeaseNeByCompanyId", map);
	}

	@Override
	public List<Map<String, Object>> findCommandPayCompanyRelation(Map<String, String> map) {
		return this.getSqlSession().selectList("insureCommandPay.findCommandPayCompanyRelation", map);
	}

	@Override
	public Integer findCommandPayCompanyRelationCount(Map<String, String> map) {
		return this.getSqlSession().selectOne("insureCommandPay.findCommandPayCompanyRelationCount", map);
	}

	@Override
	public int selebatchCnt(int batch_no) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("insureCommandPay.selebatchCnt", batch_no);
	}
}
