package com.kangjia.modules.system.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.constant.CacheConstant;
import com.kangjia.common.constant.CommonConstant;
import com.kangjia.common.exception.JeecgBootException;
import com.kangjia.common.system.api.ISysBaseAPI;
import com.kangjia.common.system.vo.LoginUser;
import com.kangjia.common.system.vo.SysUserCacheInfo;
import com.kangjia.common.util.oConvertUtils;
import com.kangjia.modules.system.entity.SysDepart;
import com.kangjia.modules.system.entity.SysPermission;
import com.kangjia.modules.system.entity.SysUser;
import com.kangjia.modules.system.entity.SysUserDepart;
import com.kangjia.modules.system.entity.SysUserRole;
import com.kangjia.modules.system.mapper.SysDepartMapper;
import com.kangjia.modules.system.mapper.SysPermissionMapper;
import com.kangjia.modules.system.mapper.SysUserDepartMapper;
import com.kangjia.modules.system.mapper.SysUserMapper;
import com.kangjia.modules.system.mapper.SysUserRoleMapper;
import com.kangjia.modules.system.service.ISysUserService;

import lombok.extern.slf4j.Slf4j;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @Author: scott
 * @Date: 2018-12-20
 */
@Service
@Slf4j
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {
	
	@Autowired
	private SysUserMapper userMapper;
	@Autowired
	private SysPermissionMapper sysPermissionMapper;
	@Autowired
	private SysUserRoleMapper sysUserRoleMapper;
	@Autowired
	private SysUserDepartMapper sysUserDepartMapper;
	@Autowired
	private ISysBaseAPI sysBaseAPI;
	@Autowired
	private SysDepartMapper sysDepartMapper;
	
	
	@Override
	public SysUser getUserByName(String username) {
		return userMapper.getUserByName(username);
	}
	
	
	@Override
	@Transactional
	public void addUserWithRole(SysUser user, String roles) {
//		this.save(user);
		if(oConvertUtils.isNotEmpty(roles)) {
			String[] arr = roles.split(",");
			for (String roleId : arr) {
				SysUserRole userRole = new SysUserRole(user.getId(), roleId);
				sysUserRoleMapper.insert(userRole);
			}
		}
	}

	@Override
//	@CacheEvict(value= CacheConstant.LOGIN_USER_RULES_CACHE, allEntries=true)
	@Transactional
	public void editUserWithRole(SysUser user, String roles) {
//		this.updateById(user);
		//角色添加
		if(oConvertUtils.isNotEmpty(roles)) {
			String[] arr = roles.split(",");//用户单角色
			String roleId = arr[0];
			SysUserRole old = sysUserRoleMapper.selectOne(new QueryWrapper<SysUserRole>().lambda().eq(SysUserRole::getUserId, user.getId()));
			if(old!=null) {
				if(old.getRoleId().equals(roleId)) {
					return;
				}
				//先删后加
				sysUserRoleMapper.delete(new QueryWrapper<SysUserRole>().lambda().eq(SysUserRole::getUserId, user.getId()));
			}
			SysUserRole userRole = new SysUserRole(user.getId(), roleId);
			sysUserRoleMapper.insert(userRole);
		}
	}
	
	
	


	@Override
	public List<String> getRole(String username) {
		return sysUserRoleMapper.getRoleByUserName(username);
	}
	
	/**
	 * 通过用户名获取用户角色集合
	 * @param username 用户名
     * @return 角色集合
	 */
	@Override
	@Cacheable(value = CacheConstant.LOGIN_USER_RULES_CACHE,key = "'Roles_'+#username")
	public Set<String> getUserRolesSet(String username) {
		// 查询用户拥有的角色集合
		List<String> roles = sysUserRoleMapper.getRoleByUserName(username);
		log.info("-------通过数据库读取用户拥有的角色Rules------username： " + username + ",Roles size: " + (roles == null ? 0 : roles.size()));
		return new HashSet<>(roles);
	}

	/**
	 * 通过用户名获取用户权限集合
	 *
	 * @param username 用户名
	 * @return 权限集合
	 */
	@Override
	@Cacheable(value = CacheConstant.LOGIN_USER_RULES_CACHE,key = "'Permissions_'+#username")
	public Set<String> getUserPermissionsSet(String username) {
		Set<String> permissionSet = new HashSet<>();
		List<SysPermission> permissionList = sysPermissionMapper.queryByUser(username);
		for (SysPermission po : permissionList) {
//			// TODO URL规则有问题？
//			if (oConvertUtils.isNotEmpty(po.getUrl())) {
//				permissionSet.add(po.getUrl());
//			}
			if (oConvertUtils.isNotEmpty(po.getPerms())) {
				permissionSet.add(po.getPerms());
			}
		}
		log.info("-------通过数据库读取用户拥有的权限Perms------username： "+ username+",Perms size: "+ (permissionSet==null?0:permissionSet.size()) );
		return permissionSet;
	}

	@Override
	public SysUserCacheInfo getCacheUser(String username) {
		SysUserCacheInfo info = new SysUserCacheInfo();
		info.setOneDepart(true);
//		SysUser user = userMapper.getUserByName(username);
//		info.setSysUserCode(user.getUsername());
//		info.setSysUserName(user.getRealname());
		

		LoginUser user = sysBaseAPI.getUserByName(username);
		if(user!=null) {
			info.setSysUserCode(user.getUsername());
			info.setSysUserName(user.getRealname());
			info.setSysOrgCode(user.getOrgCode());
		}
		
		//多部门支持in查询
		List<SysDepart> list = sysDepartMapper.queryUserDeparts(user.getId());
		List<String> sysMultiOrgCode = new ArrayList<String>();
		if(list==null || list.size()==0) {
			//当前用户无部门
			//sysMultiOrgCode.add("0");
		}else if(list.size()==1) {
			sysMultiOrgCode.add(list.get(0).getOrgCode());
		}else {
			info.setOneDepart(false);
			for (SysDepart dpt : list) {
				sysMultiOrgCode.add(dpt.getOrgCode());
			}
		}
		info.setSysMultiOrgCode(sysMultiOrgCode);
		
		return info;
	}

	// 根据部门Id查询
	@Override
	public IPage<SysUser> getUserByDepId(Page<SysUser> page, String departId,String username) {
		return userMapper.getUserByDepId(page, departId,username);
	}


	// 根据角色Id查询
	@Override
	public IPage<SysUser> getUserByRoleId(Page<SysUser> page, String roleId, String username) {
		return userMapper.getUserByRoleId(page,roleId,username);
	}


	@Override
	public void updateUserDepart(String username,Integer deptId) {
		baseMapper.updateUserDepart(username, deptId);
	}


	@Override
	public SysUser getUserByPhone(String phone) {
		return userMapper.getUserByPhone(phone);
	}


	@Override
	public SysUser getUserByEmail(String email) {
		return userMapper.getUserByEmail(email);
	}

	@Override
	@Transactional
	@Deprecated
	public void addUserWithDepart(SysUser user, String selectedParts) {
//		this.save(user);  //保存角色的时候已经添加过一次了
		if(oConvertUtils.isNotEmpty(selectedParts)) {
			String[] arr = selectedParts.split(",");
			Integer deptId = Integer.valueOf(arr[0]);
//			for (String deaprtId : arr) {
				SysUserDepart userDeaprt = new SysUserDepart(user.getId(), deptId);
				sysUserDepartMapper.insert(userDeaprt);
//			}
		}
	}

	/**
	 * 保存用户
	 */
	@Override
	@Transactional
	public void addUser(SysUser user, String selectedParts,String roleIds) {
		if(oConvertUtils.isNotEmpty(selectedParts)) {
			String[] arr = selectedParts.split(",");//不支持多个组织
			String deaprtId = arr[0];
			Integer deptId = Integer.valueOf(deaprtId);
			if(oConvertUtils.isEmpty(deaprtId)) {
				throw new JeecgBootException("机构信息出现空值");
			}
			SysDepart depart = sysDepartMapper.selectById(deptId);
			if(depart==null) {
				throw new JeecgBootException("机构不存在：id="+deaprtId);
			}
			SysDepart configDepart = sysDepartMapper.getConfigUserSysDepart(depart.getHierarchy());
			if(configDepart!=null) {
				Integer accountFree = configDepart.getAccountFree();
				if(accountFree<1) {
					throw new JeecgBootException("可用账号数已到达上限,添加用户失败");
				}
				configDepart.setAccountFree(accountFree-1);
				sysDepartMapper.updateById(configDepart);
			}
			
			user.setDeptId(depart.getId());
			user.setHierarchy(depart.getHierarchy());
			user.setUserplatId(depart.getUserplatId());
			//以下没有用
			SysUserDepart userDeaprt = new SysUserDepart(user.getId(), deptId);
			sysUserDepartMapper.insert(userDeaprt);
		}else {
			throw new JeecgBootException("机构信息出现空值");
		}
		if(oConvertUtils.isNotEmpty(roleIds)) {
			String[] arr = roleIds.split(",");
			for (String roleId : arr) {
				SysUserRole userRole = new SysUserRole(user.getId(), roleId);
				sysUserRoleMapper.insert(userRole);
			}
		}else {
			throw new JeecgBootException("角色信息出现空值");
		}
		this.save(user);
	}

	

	@Override
	@Transactional
	@CacheEvict(value="loginUser_cacheRules", allEntries=true)
	public SysDepart editUserWithDepart(SysUser user, String departs) {
//		this.updateById(user);  //更新角色的时候已经更新了一次了，可以再跟新一次
		
		
			String[] arr = departs.split(",");
			Integer newDeptId = Integer.valueOf(arr[0]);
			SysDepart newSysDepart = sysDepartMapper.queryByDepartId(newDeptId);
			if(newSysDepart!=null) {
				
				user.setDeptId(newDeptId);
				user.setHierarchy(newSysDepart.getHierarchy());
				
				//先删后加,没啥用
				sysUserDepartMapper.delete(new QueryWrapper<SysUserDepart>().lambda().eq(SysUserDepart::getUserId, user.getId()));
				SysUserDepart userDepart = new SysUserDepart(user.getId(), newDeptId);
				sysUserDepartMapper.insert(userDepart);
				
			}else {
				throw new JeecgBootException("机构未找到，id="+arr[0]);
			}
			return newSysDepart;
			
//			}
	}


	/**
	   * 校验用户是否有效
	 * @param sysUser
	 * @return
	 */
	@Override
	public Result<?> checkUserIsEffective(SysUser sysUser) {
		Result<?> result = new Result<Object>();
		//情况1：根据用户信息查询，该用户不存在
		if (sysUser == null) {
			result.error500("该用户不存在");
			sysBaseAPI.addLog("用户登录失败，用户不存在！", CommonConstant.LOG_TYPE_1, null);
			return result;
		}
		//情况2：根据用户信息查询，该用户已注销,这种情况已经不存在
		if (CommonConstant.DEL_FLAG_1.equals(sysUser.getDelFlag())) {
			sysBaseAPI.addLog("用户登录失败，用户名:" + sysUser.getUsername() + "已注销！", CommonConstant.LOG_TYPE_1, null);
			result.error500("该用户已注销");
			return result;
		}
		//情况3：根据用户信息查询，该用户已冻结
		if (CommonConstant.USER_FREEZE.equals(sysUser.getStatus())) {
			sysBaseAPI.addLog("用户登录失败，用户名:" + sysUser.getUsername() + "已冻结！", CommonConstant.LOG_TYPE_1, null);
			result.error500("该用户已冻结");
			return result;
		}
		return result;
	}


	@Override
	public List<Map<String, Object>> queryPageList(Map<String, Object> map) {
		return baseMapper.queryPageList(map);
	}


	@Override
	public int queryPageListTotal(Map<String, Object> map) {
		return baseMapper.queryPageListTotal(map);
	}
	@Override
	public boolean deleteById(String userId) {
		int ok = baseMapper.deleteById(userId);
		return ok!=0;
	}
	
	
	@Override
	@Transactional
	public Result<SysUser> deleteUser(SysUser user) {
		Result<SysUser> result = new Result<SysUser>();
//		LambdaQueryWrapper<SysUserRole> query = new LambdaQueryWrapper<SysUserRole>();
		// 当某个用户被删除时,删除其ID下对应的角色数据
//		query.eq(SysUserRole::getUserId, id);
//		boolean ok = sysUserRoleService.remove(query);
//		if(!ok) {
//			result.error500("无法删除用户");
//			return result;
//		}
//		SysUser sysUser = new SysUser().setStatus(CommonConstant.USER_FREEZE).setDelFlag(CommonConstant.DEL_FLAG_1).setId(id);
		boolean ok = this.deleteById(user.getId());
		if(!ok) {
			result.error500("无法删除用户id="+user.getUsername());
			return result;
		}
		
		SysDepart configDepart = sysDepartMapper.getConfigUserSysDepart(user.getHierarchy());
		if(configDepart!=null) {
			Integer accountFree = configDepart.getAccountFree();
			configDepart.setAccountFree(accountFree+1);
			sysDepartMapper.updateById(configDepart);
		}
		sysBaseAPI.addLog("删除用户，id： " +user.getId() +",username="+user.getUsername(),CommonConstant.LOG_TYPE_2, CommonConstant.OPERATE_TYPE_4);
		result.success("删除成功!");
		return result;
	}
	@Override
	public List<SysUser> getUserListByHierarchy(String hierarchy){
		LambdaQueryWrapper<SysUser> query = new LambdaQueryWrapper<SysUser>();
		query.likeRight(SysUser::getHierarchy,hierarchy);
		query.eq(SysUser::getDelFlag, CommonConstant.DEL_FLAG_0);
		List<SysUser> userList = this.list(query);
		return userList;
	}
	
}
