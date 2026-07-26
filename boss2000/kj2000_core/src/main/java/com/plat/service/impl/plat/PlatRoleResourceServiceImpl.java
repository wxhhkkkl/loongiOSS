package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatFunctionDao;
import com.plat.dao.plat.PlatResourceDao;
import com.plat.dao.plat.PlatRoleFunctionDao;
import com.plat.dao.plat.PlatRoleResourceDao;
import com.plat.model.helper.TreeCheckNode;
import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatFunction;
import com.plat.model.plat.PlatResource;
import com.plat.model.plat.PlatRoleFunction;
import com.plat.model.plat.PlatRoleResource;
import com.plat.service.plat.PlatRoleResourceService;
import com.plat.util.Common;

@Service
//@Transactional
public class PlatRoleResourceServiceImpl implements PlatRoleResourceService {
	@Resource
	private PlatResourceDao platResourceDao ;
	@Resource
	private PlatRoleResourceDao  platRoleResourceDao ;
	@Resource
	private PlatFunctionDao platFunctionDao;
	@Resource
	private PlatRoleFunctionDao platRoleFunctionDao;
	
	
	public List<PlatResource> findAll(){
		return platResourceDao.findPlatResource() ;
	}

	@Override
	public List<TreeNode> getPlatResourceTree(List<PlatResource> platResources,long resourcePid ,String roleId) {
		List<TreeNode> treeNodes = new ArrayList<TreeNode>();
		for(PlatResource platResource : platResources ){
			if(platResource.getResourcePid()==resourcePid){
			TreeCheckNode treeCheckNode  = new TreeCheckNode();
			treeCheckNode.setId(platResource.getResourceId());
			treeCheckNode.setText(platResource.getResourceName());
			//判断机构树是否为叶子节点,1--叶子
			if(platResource.getIsLeaf()==1){  
				treeCheckNode.setCls(Common.CLSFILE);
				treeCheckNode.setLeaf(true);
				treeCheckNode.setChildren(null);
			}else{
				treeCheckNode.setCls(Common.CLSFOLDER);
				treeCheckNode.setLeaf(false);
				treeCheckNode.setChildren(getPlatResourceTree(platResources ,platResource.getResourceId(),roleId));
			}
			//判断菜单是否已经被授权给该角色
			if(null!=roleId&&!roleId.equals("")){
				PlatRoleResource platRoleResource = new PlatRoleResource() ;
				platRoleResource.setRoleId(Long.parseLong(roleId));
				List<PlatRoleResource> checkedPlatRoleResources =  platRoleResourceDao.findRoleResource(platRoleResource);
				for(PlatRoleResource p : checkedPlatRoleResources){
					if(p.getResourceId()==(Long) treeCheckNode.getId()){
						treeCheckNode.setChecked(true);
					}
				}
			}
			treeNodes.add(treeCheckNode);
			}
		}
		return treeNodes ;
	}



	@Override
	public List<PlatResource> getPlatResourcesByRoleId(long roleId) {
		return null;
	}
	
	
	/**
	 * 添加角色与菜单的权限，主要逻辑是：
	 * 
	 * 1.先查出数据库已存在的角色菜单关联
	 * 2.过滤出前台传递过来的真正要添加的，和要删除的菜单ID
	 * 3.分辨添加和删除角色菜单权限（添加时，把该菜单下的功能权限全部关联;删除时，把该菜单下的功能权限全部解除）
	 */
	@Override
	@Transactional
	public int addRoleResource(String roleId, String resourceIds) throws Exception {
		List<PlatRoleResource> list = new ArrayList<PlatRoleResource>();
		List<String> addIds = new ArrayList<String>();
		List<Long> addResIds = new ArrayList<Long>();
		List<String> existIds = new ArrayList<String>();
		PlatFunction platFunction = new PlatFunction();
		List<PlatFunction> platFunctions = new ArrayList<PlatFunction>();
		List<PlatRoleResource> alreayExist =  platRoleResourceDao.findRoleResource(new PlatRoleResource(Long.parseLong(roleId))); //已存在授权
		
		for(PlatRoleResource prr : alreayExist){
			existIds.add(Long.toString(prr.getResourceId()));
		}
		if(roleId!=null&&StringUtils.isNotEmpty(resourceIds)){
			
			String [] ids = resourceIds.split(",");
			addIds = Arrays.asList(ids); //需要授权
			for(int i = 0 ; i < addIds.size() ; i++){
				if(!existIds.contains(addIds.get(i))){ //如果不包含 ，添加
					PlatRoleResource platrr = new PlatRoleResource();
					platrr.setRoleId(Long.parseLong(roleId));
					platrr.setResourceId(Long.parseLong(addIds.get(i)));
					list.add(platrr);
					addResIds.add(Long.parseLong(addIds.get(i)));
				}
			}
		}
		List<String> delIds = new ArrayList<String>();
		List<String> delResIds = new ArrayList<String>();//存储要删除的角色关联的菜单ID
		for(int j = 0 ; j < existIds.size() ; j++){
			if(!addIds.contains(existIds.get(j))){ 
				delResIds.add(existIds.get(j));
				List<PlatRoleResource> delPlatrr = platRoleResourceDao.findRoleResource(new PlatRoleResource(Long.parseLong(roleId),Long.parseLong(existIds.get(j))));
				if(delPlatrr!=null&&delPlatrr.size()>0){
					delIds.add(Long.toString(delPlatrr.get(0).getRoleResourceId()));
				}
			}
		}
		
		//解除角色和菜单页的权限，解除角色与功能按钮的权限
		Map<String,String> delResFunctionMap = new HashMap<String,String>();
		delResFunctionMap.put("roleId", roleId);
		if(delIds!=null&&delIds.size()>0){
			platRoleResourceDao.delRoleResource(delIds);
			//解除一个菜单页权限时，把菜单页下的所有功能权限全部解除
			for(String delId:delResIds){
				delResFunctionMap.put("resourceId", delId);
				this.platRoleFunctionDao.releaseResourceFunction(delResFunctionMap);
			}
			
		}
		List<PlatRoleFunction> platRoleFunctionList = new ArrayList<PlatRoleFunction>();
		Map<String, List<PlatRoleResource>> map = new HashMap<String, List<PlatRoleResource>>();
		if(list.size()==0){
			return 1;
		}else{
			map.put("roleResourceMap", list);
			int affect = platRoleResourceDao.addRoleResource(map);
			
			//把叶子节点也全部勾选
			Map<String,String> resFunctionMap = new HashMap<String,String>();
			resFunctionMap.put("roleId", roleId);
			//关联一个菜单页权限时，把菜单页下的所有功能权限全部关联
			for(Long resourceId:addResIds){
				resFunctionMap.put("resourceId", resourceId.toString());
				platRoleFunctionDao.releaseResourceFunction(resFunctionMap); //先清除该角色所有的已关联的菜单功能
				platFunction.setResourceId(resourceId);
				platFunctions = platFunctionDao.findPlatFunction(platFunction, null);
				for(PlatFunction p:platFunctions){
					PlatRoleFunction prf = new PlatRoleFunction();
					prf.setRoleId(Long.parseLong(roleId));
			     	prf.setFunctionId(p.getFunctionId());
			     	platRoleFunctionList.add(prf);        //装载要关联的功能ID和角色ID
				}
			}
			if(platRoleFunctionList.size()>0){
				Map<String, List<PlatRoleFunction>> platRoleFunctionmap = new HashMap<String, List<PlatRoleFunction>>();
				platRoleFunctionmap.put("resourceFunctionMap", platRoleFunctionList);
				platRoleFunctionDao.addResourceFunction(platRoleFunctionmap);
			}
			return  affect;
		}
		
		
	}

}
