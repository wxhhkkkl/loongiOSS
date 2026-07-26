package com.kangjia.modules.service.company.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.util.HttpUtils;
import com.kangjia.modules.service.company.entity.Company;
import com.kangjia.modules.service.company.mapper.CompanyMapper;
import com.kangjia.modules.service.company.service.ICompanyService;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 机构
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Service
@Slf4j
public class CompanyServiceImpl extends ServiceImpl<CompanyMapper, Company> implements ICompanyService {
	@Value("${api.zhys.sendAddCompanyMsg}")
	private String sendAddCompanyMsg;
	@Autowired
	private CompanyMapper companyMapper;
	@Override
	public List<Company> getCompanyByMap(Map<String, Object> map) {
		return companyMapper.getCompanyByMap(map);
	}
	@Override
	public List<Company> getCompanyByCode(Map<String, Object> map) {
		return companyMapper.getCompanyByCode(map);
	}
	@Override
	public List<Company> getCompanyByName(String companyName){
		LambdaQueryWrapper<Company> queryC = new LambdaQueryWrapper<Company>();
		queryC.eq(Company::getCompanyName,companyName);
		queryC.eq(Company::getDelStatus, 0);
		List<Company> cList = this.list(queryC);
		return cList;
	}

	@Override
	public Company getCompanyByNameAndHierarchy(String hierarchy, String companyName) {
		return companyMapper.getCompanyByNameAndHierarchy(hierarchy,companyName);
	}

	@Override
	public Integer callprcGetSequence() {
		// 获取自增ID
		String nextid = "";
		Map<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		companyMapper.callprcGetSequence(nextmap);
		return Integer.valueOf(nextmap.get("nextid"));
	}
	/**
	 * 增加机构 业务逻辑
	 */
	@Override
	public boolean addCompany(Company company) throws Exception {
		if(company.getCompanyId()==null) {
			 Integer companyId = this.callprcGetSequence();
			 company.setCompanyId(companyId);
		}
		Company pCompany = this.getById(company.getPCompanyId());
		if(pCompany==null) {
			throw new Exception("未找到父机构："+company.getPCompanyId());
		}
		//搜索码
		company.setCompanySeachcode(pCompany.getCompanySeachcode());
		//邀请码
		if(company.getInsuranceCompanyNo()!=null) {
			List<Company> ArrNoCompany = getCompanyByInsuranceCompanyNo(company.getInsuranceCompanyNo());
			if(ArrNoCompany!=null && ArrNoCompany.size()>0) {
				throw new Exception("邀请码重复");
			}
		}
		company.setDelStatus(0);
		if(company.getCreateDate()==null) {
			company.setCreateDate(new Date());
		}
		dealUserplatId(company,pCompany.getHierarchy());
		return this.save(company);
	}
	
	public void dealUserplatId(Company company,String hierarchy) {
		if(company==null) {
			return;
		}
		Company uCompany = findUserplatId(hierarchy);
		if(uCompany==null) {//跨平台
			log.info("无跨平台信息");
			return;
		}
		company.setUserplatId(uCompany.getUserplatId());
		//1同步平台数据
		sendAddCompany2Zhys(company);
	}
	/**
	   * 将机构信息同步到智慧药师平台
	 * @param company
	 */
	@Override
	public void sendAddCompany2Zhys(Company company) {
		Map<String,Object> sysDepart =new HashMap<String,Object>();
		sysDepart.put("companyId", company.getCompanyId());
		sysDepart.put("departName", company.getCompanyName());
//		sysDepart.put("userplatId", company.getUserplatId()); 
		sysDepart.put("departLogo", company.getCompanyLogo());
		sysDepart.put("address", company.getCompanyAddress());
		sysDepart.put("connectUser", company.getConnectUser());
		sysDepart.put("mobile", company.getConnectMobile()); 
		sysDepart.put("parentId", company.getPCompanyId());
		HttpUtils.sendPostCard(sendAddCompanyMsg, JSONObject.toJSONString(sysDepart));
	}
	
	public Company findUserplatId(String hierarchy) {
		return companyMapper.findUserplatId(hierarchy);
	}
	
	public List<Company> getCompanyByInsuranceCompanyNo(String no) {
		LambdaQueryWrapper<Company> query =  Wrappers.lambdaQuery();
		query.eq(Company::getInsuranceCompanyNo, no);
		return this.list(query);
	}
	
}
