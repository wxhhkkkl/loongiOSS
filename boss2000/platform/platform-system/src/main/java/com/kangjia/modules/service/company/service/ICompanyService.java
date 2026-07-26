package com.kangjia.modules.service.company.service;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kangjia.modules.service.company.entity.Company;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 机构
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
public interface ICompanyService extends IService<Company> {

	List<Company> getCompanyByMap(Map<String, Object> map);

	List<Company> getCompanyByCode(Map<String, Object> map);

	List<Company> getCompanyByName(String companyName);

	Company getCompanyByNameAndHierarchy(@Param("hierarchy") String hierarchy, @Param("companyName") String companyName);

	Integer callprcGetSequence();

	boolean addCompany(Company company) throws Exception;

	void sendAddCompany2Zhys(Company company);
}
