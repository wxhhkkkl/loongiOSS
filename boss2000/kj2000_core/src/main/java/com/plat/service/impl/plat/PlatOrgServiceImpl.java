package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plat.dao.plat.PlatOrgDao;
import com.plat.model.helper.TreeNode;
import com.plat.model.plat.PlatOrg;
import com.plat.service.plat.PlatOrgService;
import com.plat.util.Common;
@Service
//@Transactional
public class PlatOrgServiceImpl implements PlatOrgService {
	@Resource
	private PlatOrgDao platOrgDao ;
	
	@Override
	public List<PlatOrg> findAll() {
		return platOrgDao.findAll();
	}
	
	public List<PlatOrg> getPlatOrgByTreeId(PlatOrg po , int[]row , List<PlatOrg> platOrgs){
		if(po != null){
			platOrgs.add(po);
			List<PlatOrg> children = platOrgDao.getPlatOrgChildrenByPid(po,row);
			for(PlatOrg p : children){
				if(p.getIsLeaf()==1){
					platOrgs.add(p);
				}else{
					getPlatOrgByTreeId(p , row , platOrgs);
				}
			}
		}
		return platOrgs;
	}
	
	
	

	@Override
	public List<TreeNode> getPlatOrgTree(List<PlatOrg> platOrgs,long orgPid) {
		List<TreeNode> treeNodes = new ArrayList<TreeNode>();
		for(PlatOrg platOrg : platOrgs ){
			if(platOrg.getOrgPid()==orgPid){
			TreeNode treeNode  = new TreeNode();
			treeNode.setId(platOrg.getOrgId());
			treeNode.setText(platOrg.getOrgName());
			treeNode.setExpanded(true);
			//判断机构树是否为叶子节点,1--叶子
			if(platOrg.getIsLeaf() != null && platOrg.getIsLeaf()==1){  
				treeNode.setCls(Common.CLSFILE);
				treeNode.setLeaf(true);
				treeNode.setChildren(null);
			}else{
				treeNode.setCls(Common.CLSFOLDER);
				treeNode.setLeaf(false);
				treeNode.setChildren(getPlatOrgTree(platOrgs ,platOrg.getOrgId()));
			}
			treeNodes.add(treeNode);
			}
		}
		return treeNodes ;
	}

	@Override
	public Integer findTotalCount(PlatOrg platOrg) {
		return platOrgDao.findTotalCount(platOrg);
	}

	@Override
	
	public List<PlatOrg> queryAllPlatOrg(PlatOrg po) {
		return platOrgDao.queryAllPlatOrg(po);
	}

	@Override
	
	public PlatOrg getPlatOrgById(PlatOrg po) {
		return platOrgDao.getPlatOrgById(po);
	}

	@Override
	@Transactional
	public int updatePlatOrg(PlatOrg po) throws Exception {
		return platOrgDao.updatePlatOrg(po);
	}

	@Override
	@Transactional
	public int addPlatOrg(PlatOrg platOrg) throws Exception {
		//如果添加的不是一级组织
        if(platOrg!=null&&platOrg.getOrgPid()!=0){
        	PlatOrg  parentOrg = platOrgDao.getPlatOrgById(new PlatOrg(platOrg.getOrgPid()));
        		if(parentOrg.getIsLeaf()==Common.ISLEAF){ //如果添加的父机构为叶子节点，将该节点更新为非叶子节点
        			parentOrg.setIsLeaf(Common.ISNOTLEAF);
        			platOrgDao.updatePlatOrg(parentOrg);
        		}
        }
        platOrg.setIsLeaf(Common.ISLEAF);
	    platOrg.setCreateTime(new Date());
//	    platOrg.setStatus(1);
	    return platOrgDao.addPlatOrg(platOrg);
	}

	@Override
	@Transactional
	public int deletePlatOrg(PlatOrg platOrg) {
		int retInt = 0;
		platOrg = platOrgDao.getPlatOrgById(platOrg);
		PlatOrg parentPlatOrg = new PlatOrg(platOrg.getOrgPid());
		List<PlatOrg> platOrgs = platOrgDao.getPlatOrgChildrenByPid(platOrg, null);
		if(platOrgs!=null){
			if(platOrgs.size()>0){ //如果子节点大于1，不作处理
				return -1;
			}else{
				retInt = platOrgDao.deletePlatOrg(platOrg);
				List<PlatOrg> parentPlatOrgList = platOrgDao.getPlatOrgChildrenByPid(parentPlatOrg, null); //如果子节点不大于1，将此节点转化成叶子节点
				if(parentPlatOrgList==null || parentPlatOrgList.isEmpty()){
					parentPlatOrg.setIsLeaf(Common.ISLEAF);
					platOrgDao.updatePlatOrg(parentPlatOrg);
				}
			}
		}
		return retInt;
	}

}
