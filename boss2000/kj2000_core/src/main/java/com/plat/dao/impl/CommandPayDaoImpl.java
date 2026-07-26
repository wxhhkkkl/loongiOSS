package com.plat.dao.impl;

import java.util.List;
import java.util.Map;

import org.mybatis.spring.support.SqlSessionDaoSupport;
import org.springframework.stereotype.Repository;

import com.plat.dao.ICommandPayDao;
@Repository
public class CommandPayDaoImpl extends SqlSessionDaoSupport implements ICommandPayDao {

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
		return this.getSqlSession().selectList("commandPay.findBannerList", map);
	}
	@Override
	public List<Map<String, Object>> findBannerListByNe(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectList("commandPay.findBannerListByNe", map);
	}
	

	@Override
	public Integer findBannerListCut(Map<String, String> map) {
		// TODO Auto-generated method stub
		return this.getSqlSession().selectOne("commandPay.findBannerListCut", map);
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
		return this.getSqlSession().insert("commandPay.addGoodsMag", map);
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
		return this.getSqlSession().update("commandPay.updGoodsMag", map);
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
}
