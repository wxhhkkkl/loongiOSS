package com.kangjia.modules.service.company.mapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.service.company.entity.Company;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

/**
 * @Description: 机构
 * @Author: jeecg-boot
 * @Date:   2020-12-08
 * @Version: V1.0
 */
@Component
public interface CompanyMapper extends BaseMapper<Company> {

	List<Company> getCompanyByMap(Map<String, Object> map);
	/**
	 * 往上找 companycode相同的机构
	 * @param map
	 * @return
	 */
	List<Company> getCompanyByCode(Map<String, Object> map);

	Company getCompanyByNameAndHierarchy(@Param("hierarchy") String hierarchy, @Param("companyName") String companyName);

	public void callprcGetSequence(Map<String, String> nextMap);

	Company findUserplatId(@Param("hierarchy")String hierarchy);
}
