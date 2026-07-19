package com.kangjia.modules.system.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kangjia.common.api.vo.Result;
import com.kangjia.common.constant.CacheConstant;
import com.kangjia.common.constant.CommonConstant;
import com.kangjia.common.system.api.ISysBaseAPI;
import com.kangjia.common.util.YouBianCodeUtil;
import com.kangjia.modules.system.entity.SysDepart;
import com.kangjia.modules.system.entity.SysUser;
import com.kangjia.modules.system.mapper.SysDepartMapper;
import com.kangjia.modules.system.model.DepartIdModel;
import com.kangjia.modules.system.model.SysDepartTreeModel;
import com.kangjia.modules.system.service.ISysDepartService;
import com.kangjia.modules.system.service.ISysUserService;
import com.kangjia.modules.system.util.FindsDepartsChildrenUtil;

import io.netty.util.internal.StringUtil;

/**
 * <p>
 * 部门表 服务实现类
 * <p>
 * 
 * @Author Steve
 * @Since 2019-01-22
 */
@Service
public class SysDepartServiceImpl extends ServiceImpl<SysDepartMapper, SysDepart> implements ISysDepartService {
	
	@Autowired
	private ISysBaseAPI sysBaseAPI;
	@Autowired
	private ISysUserService sysUserService;
	/**
	 * queryTreeList 对应 queryTreeList 查询所有的部门数据,以树结构形式响应给前端
	 */
//	@Cacheable(value = CacheConstant.DEPART_INFO_CACHE)
	@Override
	public List<SysDepartTreeModel> queryTreeList(String hierarchy) {
		List<SysDepart> list = getSysDepartListByHierarchy(hierarchy);
		// 调用wrapTreeDataToTreeList方法生成树状数据
		List<SysDepartTreeModel> listResult = FindsDepartsChildrenUtil.wrapTreeDataToTreeList(list,hierarchy);
		return listResult;
	}

	private List<SysDepart> getSysDepartListByHierarchy(String hierarchy) {
		LambdaQueryWrapper<SysDepart> query = new LambdaQueryWrapper<SysDepart>();
		query.eq(SysDepart::getDelFlag, CommonConstant.DEL_FLAG_0.toString());
		query.likeRight(SysDepart::getHierarchy, hierarchy);
		query.orderByAsc(SysDepart::getHierarchy);
		query.orderByAsc(SysDepart::getDepartOrder);
		List<SysDepart> list = this.list(query);
		if(list==null || list.size()==0) {
			return null;
		}
		return list;
	}

	@Cacheable(value = CacheConstant.DEPART_IDMODEL_CACHE)
	@Override
	public List<DepartIdModel> queryDepartIdTreeList(String hierarchy) {
		List<SysDepart> list = getSysDepartListByHierarchy(hierarchy);
		// 调用wrapTreeDataToTreeList方法生成树状数据
		List<DepartIdModel> listResult = FindsDepartsChildrenUtil.wrapTreeDataToDepartIdTreeList(list,hierarchy);
		return listResult;
	}
	
	public SysDepart getConfigSysDepart(String hierarchy) {
		return baseMapper.getConfigSysDepart(hierarchy);
	}


	/**
	 * saveDepartData 对应 add 保存用户在页面添加的新的部门对象数据
	 */
	@Override
	@Transactional
	public Result<Object> saveDepartData(SysDepart sysDepart) {
		Result<Object> result = new Result<Object>();
		SysDepart parentSd = this.getById(sysDepart.getParentId());
		if(parentSd==null) {
			return result.error500("未找到上级机构！");
		}
		//先判断是否配置了机构数量限制
		SysDepart configSd = getConfigSysDepart(parentSd.getHierarchy());
		if(configSd!=null) {//有数量控制
			Integer departFree = configSd.getDepartFree();
			if(departFree<1) {
				return result.error500("可用门店数已到达上限，添加失败！");
			}
		}
		
//		String s = UUID.randomUUID().toString().replace("-", "");
		Integer id = createUserDepartId();
		sysDepart.setId(id);
		// 先判断该对象有无父级ID,有则意味着不是最高级,否则意味着是最高级
		// 获取父级ID
//		Integer parentId = sysDepart.getParentId();
//		String[] codeArray = generateOrgCode(parentId+"");
		sysDepart.setOrgCode(id+"");
//		String orgType = codeArray[1];
//		sysDepart.setOrgType(String.valueOf(orgType));
		sysDepart.setCreateTime(new Date());
		sysDepart.setDepartOrder(id);
		sysDepart.setDelFlag(CommonConstant.DEL_FLAG_0);
		boolean isSave = this.save(sysDepart);
		if(configSd!=null && isSave) {//有数量控制
			configSd.setDepartFree(configSd.getDepartFree()-1);
			this.updateById(configSd);
		}
		return result.success("添加成功！");
	}
	

	
	/**
	 * saveDepartData 的调用方法,生成部门编码和部门类型
	 * 
	 * @param parentId
	 * @return
	 */
	private String[] generateOrgCode(String parentId) {	
		//update-begin--Author:Steve  Date:20190201 for：组织机构添加数据代码调整
				LambdaQueryWrapper<SysDepart> query = new LambdaQueryWrapper<SysDepart>();
				LambdaQueryWrapper<SysDepart> query1 = new LambdaQueryWrapper<SysDepart>();
				String[] strArray = new String[2];
		        // 创建一个List集合,存储查询返回的所有SysDepart对象
		        List<SysDepart> departList = new ArrayList<>();
				// 定义新编码字符串
				String newOrgCode = "";
				// 定义旧编码字符串
				String oldOrgCode = "";
				// 定义部门类型
				String orgType = "";		
				// 如果是最高级,则查询出同级的org_code, 调用工具类生成编码并返回                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   
				if (StringUtil.isNullOrEmpty(parentId)) {
					// 线判断数据库中的表是否为空,空则直接返回初始编码
					query1.eq(SysDepart::getParentId, "");
					query1.orderByDesc(SysDepart::getOrgCode);
					departList = this.list(query1);
					if(departList == null || departList.size() == 0) {
						strArray[0] = YouBianCodeUtil.getNextYouBianCode(null);
						strArray[1] = "1";
						return strArray;
					}else {
					SysDepart depart = departList.get(0);
//					oldOrgCode = depart.getOrgCode();
//					orgType = depart.getOrgType();
//					newOrgCode = YouBianCodeUtil.getNextYouBianCode(oldOrgCode);
					}
				} else { // 反之则查询出所有同级的部门,获取结果后有两种情况,有同级和没有同级
					// 封装查询同级的条件
					query.eq(SysDepart::getParentId, parentId);
					// 降序排序
					query.orderByDesc(SysDepart::getOrgCode);
					// 查询出同级部门的集合
					List<SysDepart> parentList = this.list(query);
					// 查询出父级部门
					SysDepart depart = this.getById(parentId);
					// 获取父级部门的Code
					String parentCode = depart.getOrgCode();
					// 根据父级部门类型算出当前部门的类型
					orgType = String.valueOf(Integer.valueOf(depart.getOrgType()) + 1);
					// 处理同级部门为null的情况
					if (parentList == null || parentList.size() == 0) {
						// 直接生成当前的部门编码并返回
						newOrgCode = YouBianCodeUtil.getSubYouBianCode(parentCode, null);
					} else { //处理有同级部门的情况
						// 获取同级部门的编码,利用工具类
						String subCode = parentList.get(0).getOrgCode();
						// 返回生成的当前部门编码
						newOrgCode = YouBianCodeUtil.getSubYouBianCode(parentCode, subCode);
					}
				}
				// 返回最终封装了部门编码和部门类型的数组
				strArray[0] = newOrgCode;
				strArray[1] = orgType;
				return strArray;
		//update-end--Author:Steve  Date:20190201 for：组织机构添加数据代码调整
	} 

	
	/**
	 * removeDepartDataById 对应 delete方法 根据ID删除相关部门数据
	 * 
	 */
	/*
	 * @Override
	 * 
	 * @Transactional public boolean removeDepartDataById(String id) {
	 * System.out.println("要删除的ID 为=============================>>>>>"+id); boolean
	 * flag = this.removeById(id); return flag; }
	 */

	/**
	 * updateDepartDataById 对应 edit 根据部门主键来更新对应的部门数据
	 */
	@Override
	@Transactional
	public Boolean updateDepartDataById(SysDepart sysDepart, String username) {
		if (sysDepart != null && username != null) {
			sysDepart.setUpdateTime(new Date());
			sysDepart.setUpdateBy(username);
			this.updateById(sysDepart);
			return true;
		} else {
			return false;
		}

	}
	
//	@Override
//	@Transactional
//	public void deleteBatchWithChildren(List<Integer> ids) {
//		List<Integer> idList = new ArrayList<Integer>();
//		for(Integer id: ids) {
//			idList.add(id);
//			this.checkChildrenExists(id, idList);
//		}
//		this.removeByIds(idList);
//
//	}
	/**
	 * <p>
	 * 根据关键字搜索相关的部门数据
	 * </p>
	 */
	@Override
	public List<SysDepartTreeModel> searhBy(String keyWord) {
		LambdaQueryWrapper<SysDepart> query = new LambdaQueryWrapper<SysDepart>();
		query.like(SysDepart::getDepartName, keyWord);
		//update-begin--Author:huangzhilin  Date:20140417 for：[bugfree号]组织机构搜索回显优化--------------------
		SysDepartTreeModel model = new SysDepartTreeModel();
		List<SysDepart> departList = this.list(query);
		List<SysDepartTreeModel> newList = new ArrayList<>();
		if(departList.size() > 0) {
			for(SysDepart depart : departList) {
				model = new SysDepartTreeModel(depart);
				model.setChildren(null);
	    //update-end--Author:huangzhilin  Date:20140417 for：[bugfree号]组织机构搜索功回显优化----------------------
				newList.add(model);
			}
			return newList;
		}
		return null;
	}

	/**
	 * 根据部门id禁用机构并且禁用其可能存在的子级以及机构下的所有账户信息
	 */
	@Override
	@Transactional
	public Result<Object> delete(SysDepart sysDepart) {
		Result<Object> result = new Result<Object>();

		//判断机构下是否有设备
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("hierarchy", sysDepart.getHierarchy());
		List<Map<String, Object>> pageList = null;//neService.queryPageList(map);
		if(pageList!=null && pageList.size()>0) {
			result.error500("该机构名下存在设备，无法删除，请先将设备投放到其他机构名下");
			return result;
		}
		//计算并删除机构下的用户，释放剩余数
		List<SysUser> userList = sysUserService.getUserListByHierarchy(sysDepart.getHierarchy());
		if(userList!=null && userList.size()>0) {
			int userCount = userList.size();
			for(SysUser user:userList) {
//				Result<SysUser> userDelResult = sysUserService.deleteUser(user);
				boolean ok = sysUserService.deleteById(user.getId());//逻辑删除
				if(!ok) {
					result.error500("该机构名下存在无法删除的用户:"+user.getUsername());
					return result;
				}
			}
			SysDepart configDepart = baseMapper.getConfigUserSysDepart(sysDepart.getHierarchy());
			if(configDepart!=null) {
				Integer accountFree = configDepart.getAccountFree();
				configDepart.setAccountFree(accountFree+userCount);
				this.updateById(configDepart);
			}
			
		}
		//计算下级机构数量，释放剩余数
		List<SysDepart> sonSysDepart = getSysDepartListByHierarchy(sysDepart.getHierarchy());
		int departFreeCount = 0;
		if(sonSysDepart!=null && sonSysDepart.size()>0) {
			departFreeCount = sonSysDepart.size();
		}
//		List<SysDepart> sysDepartList = new ArrayList<SysDepart>();
//		sysDepartList.add(sysDepart);
//		//判断机构下是否有子机构
//		this.checkChildrenExists(sysDepart,sysDepartList);
		
		//清空部门树内存
		//FindsDepartsChildrenUtil.clearDepartIdModel();
//		this.removeByIds(sysDepartList);
		SysDepart sqlSysDepart = new SysDepart();
		sqlSysDepart.setDelFlag(CommonConstant.DEL_FLAG_1);
//		sqlSysDepart.setStatus(CommonConstant.STATUS_DISABLE);
		sqlSysDepart.setUpdateBy(sysDepart.getUpdateBy());
		sqlSysDepart.setUpdateTime(sysDepart.getUpdateTime());
		boolean ok = this.update(sqlSysDepart,
				new UpdateWrapper<SysDepart>().lambda().likeRight(SysDepart::getHierarchy,sysDepart.getHierarchy()));
//		ok = SqlHelper.retBool(baseMapper.deleteByUpdateStatus(sysDepartList));
		if(ok) {
			updateConfigSysDepart(sysDepart,departFreeCount);
			sysBaseAPI.addLog("用户禁用机构[id="+sysDepart.getId()+";name="+sysDepart.getDepartName()+"]成功", CommonConstant.LOG_TYPE_2, CommonConstant.OPERATE_TYPE_4);
			result.success("成功删除");
		}else {
			sysBaseAPI.addLog("用户删除机构[id="+sysDepart.getId()+";name="+sysDepart.getDepartName()+"]失败", CommonConstant.LOG_TYPE_2, CommonConstant.OPERATE_TYPE_4);
			result.error500("删除失败");
		}
		return result;
	}
	
	private void updateConfigSysDepart(SysDepart sysDepart,int number) {
		//先判断是否配置了机构数量限制
		SysDepart configSd = getConfigSysDepart(sysDepart.getHierarchy());
		if (configSd != null) {// 有数量控制
			Integer departFree = configSd.getDepartFree();
			configSd.setDepartFree(departFree+number);
			this.updateById(configSd);
		}
	}
	
	/**
	 * delete 方法调用
	 * @param id
	 * @param idList
	 */
	private void checkChildrenExists(SysDepart pSysDepart, List<SysDepart> idList) {	
		LambdaQueryWrapper<SysDepart> query = new LambdaQueryWrapper<SysDepart>();
		query.eq(SysDepart::getParentId,pSysDepart.getId());
		List<SysDepart> departList = this.list(query);
		if(departList != null && departList.size() > 0) {
			for(SysDepart depart : departList) {
				depart.setUpdateBy(pSysDepart.getUpdateBy());
				depart.setUpdateTime(pSysDepart.getUpdateTime());
				idList.add(depart);
				this.checkChildrenExists(depart, idList);
			}
		}
	}

	@Override
	public List<SysDepart> queryUserDeparts(String userId) {
		return baseMapper.queryUserDeparts(userId);
	}
	/**
	 * add by nz
	 * @param 
	 * @return
	 */
	@Override
	public Integer createUserDepartId() {
		// 获取自增ID
		String nextid = "";
		Map<String, String> nextmap = new HashMap<String, String>();
		nextmap.put("nextid", nextid);
		baseMapper.callprcGetSequence(nextmap);
		return Integer.valueOf(nextmap.get("nextid"));
	}
	
}
