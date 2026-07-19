package com.kangjia.modules.system.mapper;

import java.util.List;
import java.util.Map;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kangjia.modules.system.entity.SysDepart;

/**
 * <p>
 * 部门 Mapper 接口
 * <p>
 * 
 * @Author: Steve
 * @Since：   2019-01-22
 */
@Component
public interface SysDepartMapper extends BaseMapper<SysDepart> {
	
	/**
	 * 根据用户ID查询部门集合
	 */
	public List<SysDepart> queryUserDeparts(@Param("userId") String userId);

	public void callprcGetSequence(Map<String, String> nextmap);

	public SysDepart queryByDepartId(Integer departId);

	public Integer deleteByUpdateStatus(@Param(value="list") List<SysDepart> sysDepartList);

	public SysDepart getConfigSysDepart(String hierarchy);
	
	public SysDepart getConfigUserSysDepart(String hierarchy);
}
