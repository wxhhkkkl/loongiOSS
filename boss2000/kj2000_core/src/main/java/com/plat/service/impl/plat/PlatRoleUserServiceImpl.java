package com.plat.service.impl.plat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import com.plat.dao.plat.PlatRoleDao;
import com.plat.dao.plat.PlatRoleUserDao;
import com.plat.dao.plat.PlatUserDao;
import com.plat.model.helper.TreeCheckNode;
import com.plat.model.plat.PlatRole;
import com.plat.model.plat.PlatRoleUser;
import com.plat.model.plat.PlatUser;
import com.plat.service.plat.PlatRoleUserService;
import com.plat.util.Common;

@Service
//@Transactional
public class PlatRoleUserServiceImpl implements PlatRoleUserService {
	@Resource
    private PlatUserDao platUserDao ;
	@Resource
    private PlatRoleDao platRoleDao ;
	@Resource
    private PlatRoleUserDao platRoleUserDao ;
    
	@Override
	public List<TreeCheckNode> getUserTree(PlatRoleUser pru) {
		List<TreeCheckNode> usersTree = new ArrayList<TreeCheckNode>();
		if(pru!=null&&pru.getRoleId()!=0){
			PlatRole platr = (PlatRole)platRoleDao.findPlatRoleById(pru.getRoleId());
			if(platr!=null){
				long orgId = platr.getOrgId();
				PlatUser pu = new PlatUser();
				pu.setOrgId(orgId);
				List<PlatUser> puList = platUserDao.findPlatUsers(pu);
                for(PlatUser user : puList){
                	TreeCheckNode tcn = new TreeCheckNode();
                	tcn.setId(user.getUserId());
                	tcn.setText(user.getUsername());
                	tcn.setCls(Common.CLSFILE);
                	tcn.setLeaf(true);
                	List<PlatRoleUser> checkedPlatRoleUsers =  platRoleUserDao.findRoleUser(pru);
                	for(PlatRoleUser pruser : checkedPlatRoleUsers){
                		if(pruser.getUserId()==user.getUserId()){
                			tcn.setChecked(true);
                		}
                	}
                	usersTree.add(tcn);
                }
			}
		}
		return usersTree;
	}
	@Override
	//@Transactional
	public int addRoleUser(long roleId, String userIds) throws Exception {
		List<PlatRoleUser> list = new ArrayList<PlatRoleUser>();
		List<PlatRoleUser> alreayExist =  platRoleUserDao.findRoleUser(new PlatRoleUser(roleId));
		List<String> addIds = new ArrayList<String>();
		List<String> existIds = new ArrayList<String>();
		for(PlatRoleUser pru : alreayExist){
			existIds.add(Long.toString(pru.getUserId()));
		}
		if(roleId!=0&&StringUtils.isNotEmpty(userIds)){
			String [] ids = userIds.split(",");
			
			addIds = Arrays.asList(ids); //需要授权
			for(int i = 0 ; i < addIds.size() ; i++){
				if(!existIds.contains(addIds.get(i))){
				  PlatRoleUser pru = new PlatRoleUser();
				  pru.setRoleId(roleId);
				  pru.setUserId(Long.parseLong(ids[i]));
				  list.add(pru);
				}
			}
		}
		List<String> delIds = new ArrayList<String>();
		for(int j = 0 ; j < existIds.size() ; j++){
			if(!addIds.contains(existIds.get(j))){ 
				List<PlatRoleUser> delPlatru = platRoleUserDao.findRoleUser(new PlatRoleUser(roleId,Long.parseLong(existIds.get(j))));
				if(delPlatru!=null&&delPlatru.size()>0){
					delIds.add(Long.toString(delPlatru.get(0).getRoleUserId()));
				}
			}
		}
		if(delIds!=null&&delIds.size()>0){
			platRoleUserDao.delRoleUser(delIds);
		}
		Map<String, List<PlatRoleUser>> map = new HashMap<String, List<PlatRoleUser>>();
		if(list.size()==0){
			return 1;
		}else{
			map.put("roleUserMap", list);
			return platRoleUserDao.addRoleUser(map);
		}
		
	}
	@Override
	public PlatRoleUser findePlatRoleUserByUserId(String userId){
		PlatRoleUser pru = new PlatRoleUser();
		pru.setUserId(Long.valueOf(userId));
		List<PlatRoleUser> list = platRoleUserDao.findRoleUser(pru);
		if(list==null || list.size()==0){
			return null;
		}else{
			return list.get(0);
		}
	}

}
